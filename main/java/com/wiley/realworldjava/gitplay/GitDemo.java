package com.wiley.realworldjava.gitplay;

public class GitDemo {
    private String description;

   public GitDemo(String description) {
      this.description = description;
   }

   public void displayDescription() {
        System.out.println("Description: " + description);
    }

    public static void main(String[] args) {
       GitDemo demo = new GitDemo("Hello, Git!");

        // Display the initial description
        demo.displayDescription();

        //haz mas cambios y commit
        demo.description = "control de versiones con git es divertido y facil";
        demo.displayDescription();
    }
}
