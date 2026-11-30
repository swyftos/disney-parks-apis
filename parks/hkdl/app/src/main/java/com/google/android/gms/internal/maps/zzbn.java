package com.google.android.gms.internal.maps;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
final class zzbn extends zzbx {
    private final Object zza;
    private boolean zzb;

    zzbn(Object obj) {
        this.zza = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.zzb;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.zzb) {
            throw new NoSuchElementException();
        }
        this.zzb = true;
        return this.zza;
    }
}
