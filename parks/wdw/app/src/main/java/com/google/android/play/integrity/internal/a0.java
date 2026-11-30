package com.google.android.play.integrity.internal;

/* JADX INFO: loaded from: classes30.dex */
public final class a0 implements z {
    private final Object a;

    private a0(Object obj) {
        this.a = obj;
    }

    public static z b(Object obj) {
        if (obj != null) {
            return new a0(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // com.google.android.play.integrity.internal.e0
    public final Object a() {
        return this.a;
    }
}
