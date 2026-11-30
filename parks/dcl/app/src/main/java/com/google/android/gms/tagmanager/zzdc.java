package com.google.android.gms.tagmanager;

import android.util.LruCache;

/* JADX INFO: loaded from: classes5.dex */
final class zzdc extends LruCache {
    private final /* synthetic */ zzs zzahz;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzdc(zzdb zzdbVar, int i, zzs zzsVar) {
        super(i);
        this.zzahz = zzsVar;
    }

    @Override // android.util.LruCache
    protected final int sizeOf(Object obj, Object obj2) {
        return this.zzahz.sizeOf(obj, obj2);
    }
}
