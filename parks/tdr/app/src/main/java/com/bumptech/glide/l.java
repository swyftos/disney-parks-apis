package com.bumptech.glide;

import com.bumptech.glide.l;

/* JADX INFO: compiled from: TransitionOptions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class l<CHILD extends l<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private P3.e<? super TranscodeType> f15622a = P3.c.c();

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e5) {
            throw new RuntimeException(e5);
        }
    }

    final P3.e<? super TranscodeType> d() {
        return this.f15622a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof l) {
            return R3.l.e(this.f15622a, ((l) obj).f15622a);
        }
        return false;
    }

    public final CHILD f(P3.e<? super TranscodeType> eVar) {
        this.f15622a = (P3.e) R3.k.d(eVar);
        return (CHILD) e();
    }

    public int hashCode() {
        P3.e<? super TranscodeType> eVar = this.f15622a;
        if (eVar != null) {
            return eVar.hashCode();
        }
        return 0;
    }

    private CHILD e() {
        return this;
    }
}
