package com.contentsquare.android.sdk;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class N7 extends AbstractC0134e {

    @NotNull
    public final String m;

    public static final class a extends AbstractC0134e.a<N7> {

        @NotNull
        public String k;

        public a() {
            super(22);
            this.k = "";
        }

        @Override // com.contentsquare.android.sdk.AbstractC0134e.a
        public final AbstractC0134e a() {
            return new N7(this);
        }
    }

    public N7(a aVar) {
        super(aVar);
        this.m = aVar.k;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0134e
    public final void a() {
        AbstractC0134e.l.i("User identifier hashed sent " + this.m);
    }
}
