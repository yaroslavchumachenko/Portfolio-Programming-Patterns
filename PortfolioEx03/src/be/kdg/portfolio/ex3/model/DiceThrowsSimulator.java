package be.kdg.portfolio.ex3.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DiceThrowsSimulator {
    private MultiSidedDice dice;
    private DiceDAO diceDAO = new DiceDAO();
    private ThrowsArchive throwsArchive;
    public DiceThrowsSimulator () {
        this(1,6);
    }
    public DiceThrowsSimulator (int minimum, int maximum) {
        dice = new MultiSidedDice(minimum,maximum);
        throwsArchive = new ThrowsArchive();
    }
    public int getMultiSidedDiceValue () {
        return dice.getCurrentDiceValue();
    }
    public void multiSidedDiceThrow (int minimum, int maximum) throws SQLException {
        dice.setDiceMinimum(minimum);
        dice.setDiceMaximum(maximum);
        dice.throwDice();
        throwsArchive.addValueToArchive (dice);
        diceDAO.addThrow(minimum,maximum,getMultiSidedDiceValue());
    }

    public void recreateDiceTable() throws SQLException {
        diceDAO.recreateDiceTable();
    }





    public MultiSidedDice getDice(){return dice;}
    public ThrowsArchive getThrowsArchive () {return throwsArchive;}

}
