package org.xlys.tech.design.behavioralPattern.observerPattern.entity.subject;

import org.xlys.tech.design.behavioralPattern.observerPattern.entity.observer.Observer;

import java.util.Objects;
import java.util.Vector;

public class ConcreteSubject implements Subject {

    private final Vector<Observer> observers = new Vector<>();

    private int state = Integer.MIN_VALUE;

    public int getState() {
        return state;
    }

    public void setState(int state) {
        this.state = state;
        notifyObservers(state);
    }

    @Override
    public void addObserver(Observer observer) {
        this.observers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        this.observers.remove(observer);
    }

    @Override
    public void notifyObservers(Object arg) {
        // basic implementation, what if given one gets crashed and influence others  ?
        this.observers.forEach(obs-> obs.update(arg));
    }
}
