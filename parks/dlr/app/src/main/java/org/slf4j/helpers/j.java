package org.slf4j.helpers;

import java.io.ObjectStreamException;
import java.io.Serializable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
abstract class j implements Logger, Serializable {
    private static final long serialVersionUID = 7535258609338176893L;
    protected String a;

    j() {
    }

    @Override // org.slf4j.Logger
    public String getName() {
        return this.a;
    }

    protected Object readResolve() throws ObjectStreamException {
        return LoggerFactory.getLogger(getName());
    }
}
