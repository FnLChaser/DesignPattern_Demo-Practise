package org.xlys.tech.design.behavioralPattern.observerPattern.entity.observer;

import org.xlys.tech.design.behavioralPattern.observerPattern.entity.subject.Subject;

public class PhoneObserver extends Observer {

    public Subject subject;

    public PhoneObserver(Subject subject) {
        this.subject = subject;
        this.subject.addObserver(this);
    }

    @Override
    public void update(Object arg) {
        System.out.println("PhoneObserver ===>>> gets notification");
        if (arg instanceof Integer && ((Integer) arg).equals(2)) {
            System.out.println("PhoneObserver ===>>> Detect state: "+arg+", Phone will be triggered to verify your QR code");
        }
    }
}
