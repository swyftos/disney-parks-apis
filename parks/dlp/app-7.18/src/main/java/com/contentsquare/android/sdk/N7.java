package com.contentsquare.android.sdk;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class N7 extends AbstractC0164e {

    @NotNull
    public final String m;

    public static final class a extends AbstractC0164e.a<N7> {

        @NotNull
        public String k;

        public a() {
            super(22);
            this.k = "";
        }

        @Override // com.contentsquare.android.sdk.AbstractC0164e.a
        public final AbstractC0164e a() {
            return new N7(this);
        }
    }

    public N7(a aVar) {
        super(aVar);
        this.m = aVar.k;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0164e
    public final void a() {
        AbstractC0164e.l.i("User identifier hashed sent " + this.m);
    }
}
