package com.assaabloy.mobilekeys.common.c.e;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class f implements Closeable {

    @NotNull
    public List<Closeable> b = new ArrayList();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        List<Closeable> list = this.b;
        Throwable th2 = null;
        if (!list.isEmpty()) {
            ListIterator<Closeable> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                try {
                    listIterator.previous().close();
                } catch (Throwable th3) {
                    if (th2 == null) {
                        th2 = th3;
                    }
                }
            }
        }
        if (th2 != null) {
            throw th2;
        }
    }
}
