/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finaloopcoursework;
/**
 *
 * @author HP
 */
public class DefenceObserverble implements DefenceCaller {
    private DefenceObserver[] DefenceArray = new DefenceObserver[0];
    private boolean isChecked = false;
    private int value;
    private String message;
    
    private void extendDefenceArray() {
        DefenceObserver[] tempArray = new DefenceObserver[DefenceArray.length + 1];
        System.arraycopy(DefenceArray, 0, tempArray, 0, DefenceArray.length);
        DefenceArray = tempArray;
    }

    public void addToDefenceArray(DefenceObserver ob) {
        extendDefenceArray();
        DefenceArray[DefenceArray.length - 1] = ob;
    }

    @Override
    public void areaClear(boolean isChecked) {
        if (this.isChecked != isChecked) {
            this.isChecked = isChecked;
            areaClearing();
        }
    }
    
    private void areaClearing() {
        for (DefenceObserver observer : DefenceArray) {
            observer.setAreaClear(isChecked);
        }
    }
    
    @Override
    public void activeButtons(int value) {
        if (value != 0) {
            this.value = value;
            activatingButtons();
        }
    }
    
    private void activatingButtons() {
        for (DefenceObserver observer : DefenceArray) {
            observer.setActivateButtons(value);
        }
    }
    
    @Override
    public void messageFromMainController(String message) {
        if (message != null) {
            this.message = message;
            messageSending();
        }
    }
    
    private void messageSending() {
        for (DefenceObserver observer : DefenceArray) {
            observer.setMessageFromMainController(message);
        }
    }
    
    public DefenceObserver getDefenceObserver(int index) {
    if (index >= 0 && index < DefenceArray.length) {
        return DefenceArray[index];
    }
    return null;
 }
}