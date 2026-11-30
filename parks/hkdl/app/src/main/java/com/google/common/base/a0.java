package com.google.common.base;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class a0 {
    private static final a0 a = new a();

    class a extends a0 {
        a() {
        }

        @Override // com.google.common.base.a0
        public long a() {
            return System.nanoTime();
        }
    }

    protected a0() {
    }

    public static a0 b() {
        return a;
    }

    public abstract long a();
}
