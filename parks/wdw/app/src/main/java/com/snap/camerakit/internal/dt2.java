package com.snap.camerakit.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: classes31.dex */
public abstract class dt2 extends cy3 {
    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new oe1(this);
    }
}
