package com.couchbase.lite.internal.utils;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.logging.Log;
import java.lang.Enum;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.EnumSet;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class StateMachine<T extends Enum<T>> {
    private final LogDomain domain;
    private final T failureState;
    private T state;
    private final EnumMap<T, EnumSet<T>> transitions;

    public static class Builder<S extends Enum<S>> {
        private final LogDomain domain;
        private final S failureState;
        private final S initialState;
        private final EnumMap<S, EnumSet<S>> transitions;

        public Builder(Class<S> cls, LogDomain logDomain, S s, S s2) {
            this.transitions = new EnumMap<>(cls);
            this.domain = logDomain;
            this.initialState = s;
            this.failureState = s2;
        }

        @SafeVarargs
        public final Builder<S> addTransition(S s, S s2, S... sArr) {
            if (s == this.failureState) {
                throw new IllegalArgumentException("transitions from the failure state are illegal");
            }
            this.transitions.put(s, EnumSet.of(s2, sArr));
            return this;
        }

        public StateMachine<S> build() {
            return new StateMachine<>(this.domain, this.initialState, this.failureState, this.transitions);
        }
    }

    private StateMachine(LogDomain logDomain, T t, T t2, EnumMap<T, EnumSet<T>> enumMap) {
        this.domain = logDomain;
        this.state = t;
        this.failureState = t2;
        this.transitions = enumMap;
    }

    public String toString() {
        return ClassUtils.objId(this);
    }

    @SafeVarargs
    public final boolean assertState(T... tArr) {
        Preconditions.assertPositive(tArr.length, "expected states length");
        for (T t : tArr) {
            if (t == this.state) {
                return true;
            }
        }
        if (this.state != this.failureState) {
            Log.d(this.domain, "StateMachine%s: unexpected state %s %s", new Exception(), this, this.state, Arrays.toString(tArr));
        }
        return false;
    }

    public boolean setState(T t) {
        EnumSet<T> enumSet = this.transitions.get(this.state);
        if (t == this.failureState || (enumSet != null && enumSet.contains(t))) {
            Log.d(this.domain, "StateMachine%s: transition %s => %s", this, this.state, t);
            this.state = t;
            return true;
        }
        if (this.state == this.failureState) {
            return false;
        }
        Log.d(this.domain, "StateMachine%s: no transition: %s => %s %s", this, new Exception(), this.state, t, enumSet);
        return false;
    }

    public T getCurrentState() {
        return this.state;
    }
}
