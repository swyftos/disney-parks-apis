package com.bumptech.glide;

import com.bumptech.glide.l;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class l<CHILD extends l<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
    private qh.c<? super TranscodeType> a = qh.a.b();

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    final qh.c<? super TranscodeType> b() {
        return this.a;
    }
}
