package com.example.gymapp;

import java.util.ArrayList;

public class Utils {

    private static ArrayList<Training> trainings;
    private static ArrayList<Plan> plans;

    public static void initTrainings() {
        if (null == trainings) {
            trainings = new ArrayList<>();
        }

        Training pushup = new Training(1, "Liegestütze", "Liegestützen sind eine sportliche Eigengewichtübung zur Kräfigung der Muskeln.",
                "Liegestützen sind eine sportliche Eigengewichtübung zur Kräfigung der Muskeln.Hierbei speziell Schulter-, Arm- und Brustmuskulatur. Der gestreckte Körper wird hoch und nach unten gesenkt, dabei ist auf eine gerade Haltung zu achten",
                "https://t4.ftcdn.net/jpg/04/53/57/35/360_F_453573575_5tzstcLsgJqlXjbc7XIP7a3q0dZrXeyS.jpg");
        trainings.add(pushup);

        Training squat = new Training(2, "Kniebeuge", "Ein Squat ist eine Übung mit dem eigenene Körpergewicht, mit dem du vor allem deinen Unterkörper trainierst",
                "Der Name „Kniebeuge“ beschreibt die Übung im Grund schon adäquat: Man steht aufrecht und beugt dann die Knie, um in die Hocke zu gehen. Dabei wird der Rücken nicht gerundet oder überstreckt. Das erreicht man, indem man die Hüfte beugt und den Oberkörper nach vorne neigt.",
                "https://t3.ftcdn.net/jpg/04/37/32/50/360_F_437325084_Ug4x7sOUEtfr56qy2nCfTN8zYKLZbbuw.jpg");
        trainings.add(squat);

        Training legPress = new Training(3, "Beinpresse", "Standard-horizontaler Leg-Press und 45-Grad-Leg-Press, bei dem ein Kipp-Sitz verwendet werden kann, während die Beine diagonal nach oben drücken.",
                "Es gibt zwei Arten von Leg-Press, die Sie im Fitnessstudio häufig finden: Standard-horizontaler Leg-Press und 45-Grad-Leg-Press, bei dem ein Kipp-Sitz verwendet werden kann, während die Beine diagonal nach oben drücken. Beide werden zur Entwicklung von Quadrizeps und Oberschenkelmuskeln sowie Gesässmuskeln verwendet.",
                "https://www.shutterstock.com/shutterstock/photos/1438270019/display_1500/stock-vector-woman-using-flat-leg-press-machine-for-leg-exercise-flat-vector-illustration-1438270019.jpg");
        trainings.add(legPress);

        Training shoulderPress = new Training(4, "Schulterpresse", "Der Shoulder Press, auch Überkopfpresse, Schulterdrücken oder Strict Press genannt, ist eine der grundlegenden Crossfit-Übungen und maßgeblich am Aufbau eines starken Oberkörpers beteiligt",
                "Der Shoulder Press, auch Überkopfpresse, Schulterdrücken oder Strict Press genannt, ist eine der grundlegenden Crossfit-Übungen und maßgeblich am Aufbau eines starken Oberkörpers beteiligt. Sie ist offensichtlich eine extremst effektive Übung für den oberen Rücken, die Schultern und Arme. Aber -ob du es glaubst oder nicht – auch der gesamte Core wird enorm gefordert, zumindest wenn du Wert auf die richtige Shoulder Press Ausführung legst.",
                "https://as1.ftcdn.net/v2/jpg/04/43/06/76/1000_F_443067694_AWWPcTkY6UAkmiINCZfvJSOo6jh2OtY2.jpg");
        trainings.add(shoulderPress);

        Training pullUps = new Training(5, "Klimmzug", "Ziehe deinen gesamten Körper nach oben, bis sich dein Kopf auf der Höhe der Stange befindet. Bei der Aufwärtsbewegung atmest du aus.",
                "Ziehe deinen gesamten Körper nach oben, bis sich dein Kopf auf der Höhe der Stange befindet. Bei der Aufwärtsbewegung atmest du aus. Deine Arme sind gebeugt und zeigen etwas zur Seite. Nach einer kurzen Pause senkst du den Körper wieder ab, bis deine Arme fast vollständig gestreckt sind.",
                "https://modusx.de/wp-content/uploads/klimmzuege-mit-breitem-griff-pull-up-1536x864.jpg");
        trainings.add(pullUps);


    }

    public static void initPlans() {

    }

    public static boolean addPlan(Plan plan) {
        if(null == plans) {
            plans = new ArrayList<>();
        }

        return plans.add(plan);
    }

    public static ArrayList<Training> getTrainings() {
        return trainings;
    }

    public static ArrayList<Plan> getPlans() {
        return plans;
    }

    public static boolean removePlan(Plan plan) {
        return plans.remove(plan);
    }
}