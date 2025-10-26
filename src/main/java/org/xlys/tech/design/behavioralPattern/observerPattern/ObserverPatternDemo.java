package org.xlys.tech.design.behavioralPattern.observerPattern;

import org.xlys.tech.design.behavioralPattern.observerPattern.entity.observer.EmailObserver;
import org.xlys.tech.design.behavioralPattern.observerPattern.entity.observer.PhoneObserver;
import org.xlys.tech.design.behavioralPattern.observerPattern.entity.observer.TRSObserver;
import org.xlys.tech.design.behavioralPattern.observerPattern.entity.subject.ConcreteSubject;

import java.util.Random;
import java.util.concurrent.TimeUnit;

public class ObserverPatternDemo {

    public static void main(String[] args) throws InterruptedException {
        // case 1:
        ConcreteSubject subject = new ConcreteSubject();
        PhoneObserver phoneObserver = new PhoneObserver(subject);
        EmailObserver emailObserver = new EmailObserver(subject);
        TRSObserver trsObserver = new TRSObserver(subject);

        int batchSize = 3;
        while (batchSize > 0) {
            int currentState = new Random().nextInt(4);
            System.out.println("Current batch:" + batchSize + ", Current state: " + currentState);
            switch (currentState) {
                case 0:
                    subject.setState(0);
                    break;
                case 1:
                    subject.setState(1);
                    break;
                case 2:
                    subject.setState(2);
                    break;
                default:
                    subject.setState(3);
                    break;
            }
            batchSize--;
            if (batchSize == 0) {
                System.out.println("Batch has been terminated");
            }
            Thread.sleep(2000);
        }

    }
}
