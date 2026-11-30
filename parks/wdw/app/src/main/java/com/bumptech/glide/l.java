package com.bumptech.glide;

import com.bumptech.glide.l;

/* JADX INFO: loaded from: classes13.dex */
public abstract class l<CHILD extends l<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
    private qh.e<? super TranscodeType> a = qh.c.c();

    private CHILD c() {
        return this;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    final qh.e<? super TranscodeType> b() {
        return this.a;
    }

    public final CHILD d(qh.e<? super TranscodeType> eVar) {
        this.a = (qh.e) sh.k.d(eVar);
        return (CHILD) c();
    }
}
