package org.mozilla.javascript;

import java.io.Serializable;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public class Undefined implements Serializable {
    public static final Object instance = new Undefined();
    static final long serialVersionUID = 9195680630202616767L;

    private Undefined() {
    }

    public Object readResolve() {
        return instance;
    }
}
