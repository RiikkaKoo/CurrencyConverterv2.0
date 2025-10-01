package application;

import dao.CurrencyDao;
import dao.TransactionDao;
import entity.CurrencyConverter;
import entity.CurrencyType;
import entity.Transaction;
import org.checkerframework.checker.units.qual.C;
import view.CurrencyConverterView;

import java.util.ArrayList;
import java.util.List;

public class CurrencyConverterController {

    private ArrayList<CurrencyType> currencies;
    private CurrencyConverterView view;
    private CurrencyConverter converter = new CurrencyConverter();
    private CurrencyDao dao = new CurrencyDao();
    private TransactionDao transactionDao = new TransactionDao();

    public CurrencyConverterController(CurrencyConverterView view) {
        this.view = view;
        fillChoiceBoxes();
    }

    private void fillChoiceBoxes() {
        dao.persist(new CurrencyType("EUR", "Euro", 1.0000));
        dao.persist(new CurrencyType("USD", "United States dollar", 0.8504));
        dao.persist(new CurrencyType("GBP", "British pound", 1.1459));
        dao.persist(new CurrencyType("JPY", "Japanese yen", 0.0057));
        dao.persist(new CurrencyType("KRW", "South Korean won", 0.0006));
        dao.persist(new CurrencyType("SEK", "Swedish krona", 0.0907));
        dao.persist(new CurrencyType("AUD", "Australian dollar", 0.5619));
        dao.persist(new CurrencyType("CHF", "Swiss franc", 1.0699));
        getCurrencies();
    }

    public void getCurrencies() {
        try {
            List<CurrencyType> currencyTypes = dao.findAll();
            ArrayList<String> currencyAbbs = new ArrayList<>();
            for (CurrencyType ct : currencyTypes) {
                currencyAbbs.add(ct.getAbbrevation());
            }
            view.updateChoiceBoxes(currencyAbbs);
        } catch (Exception e) {
            view.displayMessage("Could not retrieve data.");
            view.disableConvertButton();
        }
    }

    public void showFromCurrencyName() {
        String abb = view.getFromCurrency();
        if (abb != null) {
            String name = dao.getName(abb);
            view.setTooltipForSelector1(name);
        }
    }

    public void showToCurrencyName() {
        String abb = view.getToCurrency();
        if (abb != null) {
            String name = dao.getName(abb);
            view.setTooltipForSelector2(name);
        }
    }

    private boolean checkIfDouble(String input) {
        try {
            String string = input;
            if (input.indexOf(',') != -1) {
                //System.out.println("Replacing...");
                string = string.replace(',','.');
            }
            //System.out.println("Converting " + string);
            double convert = Double.parseDouble(string);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private double fixDouble(String amount) {
        if (amount.indexOf(',') != -1) {
            //System.out.println("Replacing...");
            String fixed = amount.replace(',','.');
            return Double.parseDouble(fixed);
        } else {
            return Double.parseDouble(amount);
        }
    }

    public void doTheConversion() {
        try {
            String amount = view.getAmount();
            String t1 = view.getFromCurrency();
            String t2 = view.getToCurrency();

            //System.out.println("Amount: " + amount + ", t1: " + t1 + ", t2: " + t2);

            if (t1 == null || t2 == null) {
                throw new Exception("Select currencies.");
            } else if (!checkIfDouble(amount)) {
                throw new Exception("Incorrect amount input.");
            }else if (amount == null || amount.isEmpty() || fixDouble(amount) <= 0) {
                throw new Exception("Given amount must be a positive number.");
            } else if (dao.getRate(t1) == 0 || dao.getRate(t2) == 0) {
                throw new Exception("Data not found");
            }else {
                double convertedAmount = converter.convert(dao.getRate(t1), dao.getRate(t2), fixDouble(amount));
                String str = "%.3f";
                //System.out.println(convertedAmount);
                String formatted = String.format(str, convertedAmount);
                view.setTextInField2(formatted);
                transactionDao.persist(new Transaction(fixDouble(amount), dao.findByAbbreviation(t1), dao.findByAbbreviation(t2))); // Save the transaction into the database
            }
        } catch (Exception e) {
            e.printStackTrace();
            view.setTextInField2("");
            view.displayMessage(e.getMessage());
        }
    }

    public void addCurrency() throws Exception{
        try {
            String rate = view.getCurrencyRate();
            String name = view.getCurrencyName();
            String abb = view.getCurrencyAbbreviation();
            if (name == null || name.isEmpty()) {
                throw new Exception("Give a name.");
            }
            if (abb.isEmpty() || abb.isEmpty()) {
                throw new Exception("Give an abbreviation.");
            }
            if (abb.length() != 3) {
                throw new Exception("Abbreviation must be three characters long.");
            }
            if (!checkIfDouble(rate)) {
                throw new Exception("Not a proper number input");
            }
            if (!dao.getName(abb.toUpperCase()).isEmpty()) {
                throw new Exception("Currency already in the database");
            }
            double fixRate = fixDouble(rate);
            String nameFix = name.substring(0,1).toUpperCase() + name.substring(1).toLowerCase();
            dao.persist(new CurrencyType(abb.toUpperCase(), nameFix, fixRate));
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e.getMessage());
        }
    }
}
