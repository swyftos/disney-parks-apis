package com.contentsquare.android.sdk;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0206i1 extends AbstractC0164e {

    @NotNull
    public final String m;

    @NotNull
    public final String n;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.i1$a */
    public static final class a extends AbstractC0164e.a<C0206i1> {

        @NotNull
        public String k;

        @NotNull
        public String l;

        public a() {
            super(18);
            this.k = "";
            this.l = "";
        }

        @Override // com.contentsquare.android.sdk.AbstractC0164e.a
        public final AbstractC0164e a() {
            return new C0206i1(this);
        }
    }

    public C0206i1(a aVar) {
        super(aVar);
        this.m = aVar.k;
        this.n = aVar.l;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0164e
    public final void a() {
        AbstractC0164e.l.i("Dynamic variable - Key: " + this.n + " - Value: " + this.m);
    }
}
