package com.bumptech.glide;

import com.bumptech.glide.p;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public abstract class p<CHILD extends p<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
    private nh.c<? super TranscodeType> a = nh.a.b();

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    final nh.c<? super TranscodeType> b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof p) {
            return ph.l.d(this.a, ((p) obj).a);
        }
        return false;
    }

    public int hashCode() {
        nh.c<? super TranscodeType> cVar = this.a;
        if (cVar != null) {
            return cVar.hashCode();
        }
        return 0;
    }
}
