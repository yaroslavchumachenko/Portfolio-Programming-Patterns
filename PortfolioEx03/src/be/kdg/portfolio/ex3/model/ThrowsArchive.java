package be.kdg.portfolio.ex3.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collection;
import java.util.HashMap; import java.util.LinkedList;
import java.util.List;
import java.util.Map;
public class ThrowsArchive { Map<Integer, List> archiveOfThrows;
    public ThrowsArchive () { archiveOfThrows = new HashMap<Integer, List>(); }
    void addValueToArchive (MultiSidedDice dice) {
        Integer key = dice.getNumberOfSides();
        List<Integer> listOfValues;
        if (!archiveOfThrows.containsKey(key)) {
            listOfValues = new LinkedList<>();
            archiveOfThrows.put(key,listOfValues);
        }
        listOfValues = archiveOfThrows.get(key);
        listOfValues.add(dice.getCurrentDiceValue()-
                dice.getDiceMinimum()+1);
        archiveOfThrows.put(key,listOfValues);
    }


    @Override
    public String toString () {
        String text = "";
        for (Map.Entry<Integer, List> entry : archiveOfThrows.entrySet()) {
            text += entry.getKey() + " sides: " + entry.getValue() + "\n";
        }
        /*String string = this.archiveOfThrows.toString();*/
        return text;
    }
}
