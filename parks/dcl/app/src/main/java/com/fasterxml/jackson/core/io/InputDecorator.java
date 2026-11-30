package com.fasterxml.jackson.core.io;

import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class InputDecorator implements Serializable {
    private static final long serialVersionUID = 1;

    public abstract Reader decorate(IOContext iOContext, Reader reader) throws IOException;
}
