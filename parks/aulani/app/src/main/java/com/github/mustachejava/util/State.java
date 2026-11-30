package com.github.mustachejava.util;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public interface State<T> {
    T getState();

    void nextState(char[] cArr, int i, int i2);
}
