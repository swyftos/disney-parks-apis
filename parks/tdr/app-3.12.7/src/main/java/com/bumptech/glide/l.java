package com.bumptech.glide;

import com.bumptech.glide.l;

/* JADX INFO: compiled from: TransitionOptions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class l<CHILD extends l<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private O3.e<? super TranscodeType> f25100a = O3.c.c();

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    final O3.e<? super TranscodeType> d() {
        return this.f25100a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof l) {
            return Q3.l.e(this.f25100a, ((l) obj).f25100a);
        }
        return false;
    }

    public final CHILD f(O3.e<? super TranscodeType> eVar) {
        this.f25100a = (O3.e) Q3.k.d(eVar);
        return (CHILD) e();
    }

    public int hashCode() {
        O3.e<? super TranscodeType> eVar = this.f25100a;
        if (eVar != null) {
            return eVar.hashCode();
        }
        return 0;
    }

    private CHILD e() {
        return this;
    }
}
