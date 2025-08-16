/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package finaloopcoursework;
/**;
 *
 * @author Dell
 */
public class FinalOOPCoursework {
    public static void main(String[] args) {
    DefenceObserverble ob = new DefenceObserverble();
    MainControler main = new MainControler(ob);
    
    Helicopter helicopter = new Helicopter(main);
    Submarine submarine = new Submarine(main);
    Tank tank = new Tank(main);
    
    
    ob.addToDefenceArray(helicopter);
    ob.addToDefenceArray(submarine);
    ob.addToDefenceArray(tank);
  

    }
}

