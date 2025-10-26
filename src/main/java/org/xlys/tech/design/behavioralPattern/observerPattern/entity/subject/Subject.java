package org.xlys.tech.design.behavioralPattern.observerPattern.entity.subject;

import org.xlys.tech.design.behavioralPattern.observerPattern.entity.observer.Observer;

/**
 * represent the observable item
 *
 *
 */
public interface Subject {

//    public Vector<Observer> observers = new Vector<>();

    public void addObserver(Observer observer);
    public void removeObserver(Observer observer);

    public void notifyObservers(Object arg);
}
