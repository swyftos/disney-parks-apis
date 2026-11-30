package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes5.dex */
abstract class zzpv implements zzpz {
    zzpv() {
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public /* synthetic */ Byte next() {
        return Byte.valueOf(nextByte());
    }
}
