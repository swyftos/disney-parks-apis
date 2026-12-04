package com.contentsquare.android.sdk;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0176i1 extends AbstractC0134e {

    @NotNull
    public final String m;

    @NotNull
    public final String n;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.i1$a */
    public static final class a extends AbstractC0134e.a<C0176i1> {

        @NotNull
        public String k;

        @NotNull
        public String l;

        public a() {
            super(18);
            this.k = "";
            this.l = "";
        }

        @Override // com.contentsquare.android.sdk.AbstractC0134e.a
        public final AbstractC0134e a() {
            return new C0176i1(this);
        }
    }

    public C0176i1(a aVar) {
        super(aVar);
        this.m = aVar.k;
        this.n = aVar.l;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0134e
    public final void a() {
        AbstractC0134e.l.i("Dynamic variable - Key: " + this.n + " - Value: " + this.m);
    }
}
