package org.xlys.tech.design.behavioralPattern.observerPattern.entity.observer;

import org.xlys.tech.design.behavioralPattern.observerPattern.entity.subject.Subject;

public class TRSObserver extends Observer {

    public Subject subject;

    public TRSObserver(Subject subject) {
        this.subject = subject;
        this.subject.addObserver(this);
    }

    @Override
    public void update(Object arg) {
        System.out.println("TRSObserver ===>>> gets notification");
        if (arg instanceof Integer && ((Integer) arg).equals(0)) {
            System.out.println("TRSObserver ===>>> Detect state: "+arg+", TRS Alert system has been triggered!");
        }
    }
}
