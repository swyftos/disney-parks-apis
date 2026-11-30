package org.slf4j.helpers;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
abstract class j implements dq0.c, Serializable {
    private static final long serialVersionUID = 7535258609338176893L;
    protected String a;

    j() {
    }

    @Override // dq0.c
    public String getName() {
        return this.a;
    }

    protected Object readResolve() throws ObjectStreamException {
        return dq0.e.m(getName());
    }
}
