package javaassignment;

//Class that simulates a button
class ButtonSimulator {
 private ClickListener listener;  // listener reference

 // Inner interface to define listener
 interface ClickListener {
     void onClick();
 }

 // Method to set the listener
 public void setClickListener(ClickListener listener) {
     this.listener = listener;
 }

 // Simulate button click
 public void click() {
     if (listener != null) {
         listener.onClick();
     } else {
         System.out.println("No listener attached!");
     }
 }
}

//Main class
public class EventDemo {
 public static void main(String[] args) {
     // Create a button
     ButtonSimulator button = new ButtonSimulator();

     // Attach listener using inner class
     class ButtonHandler implements ButtonSimulator.ClickListener {
         @Override
         public void onClick() {
             System.out.println("Button Clicked! Event handled successfully.");
         }
     }

     // Set listener to button
     button.setClickListener(new ButtonHandler());

     // Simulate click
     System.out.println("Simulating button click...");
     button.click();
 }
}

