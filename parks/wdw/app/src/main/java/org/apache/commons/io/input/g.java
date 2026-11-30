package org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.UUID;

/* JADX INFO: loaded from: classes8.dex */
public class g extends f {
    private final Serializable tag;

    public g(InputStream inputStream) {
        super(inputStream);
        this.tag = UUID.randomUUID();
    }

    @Override // org.apache.commons.io.input.f
    protected void handleIOException(IOException iOException) throws IOException {
        throw new qp0.i(iOException, this.tag);
    }

    public boolean isCauseOf(Throwable th) {
        return qp0.i.b(th, this.tag);
    }

    public void throwIfCauseOf(Throwable th) throws IOException {
        qp0.i.c(th, this.tag);
    }
}
