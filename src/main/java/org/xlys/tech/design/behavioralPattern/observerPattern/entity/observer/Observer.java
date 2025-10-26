package org.xlys.tech.design.behavioralPattern.observerPattern.entity.observer;

import org.xlys.tech.design.behavioralPattern.observerPattern.entity.subject.Subject;

public abstract class Observer {

    protected Subject subject;

    public abstract void update(Object arg);

}
