package org.xlys.tech.design.behavioralPattern.observerPattern.entity.observer;

import org.xlys.tech.design.behavioralPattern.observerPattern.entity.subject.Subject;

public class EmailObserver extends Observer {

    public Subject subject;

    public EmailObserver(Subject subject) {
        this.subject = subject;
        this.subject.addObserver(this);
    }

    @Override
    public void update(Object arg) {
        System.out.println("EmailObserver ===>>> gets notification");
        if (arg instanceof Integer && ((Integer) arg).equals(1)) {
            System.out.println("EmailObserver ===>>> Detect state: "+arg+", Email has been sent to your email address");
        }
    }
}
