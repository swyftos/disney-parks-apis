package com.google.common.base;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public abstract class d0 {
    private static final d0 a = new a();

    class a extends d0 {
        a() {
        }

        @Override // com.google.common.base.d0
        public long a() {
            return System.nanoTime();
        }
    }

    protected d0() {
    }

    public static d0 b() {
        return a;
    }

    public abstract long a();
}
