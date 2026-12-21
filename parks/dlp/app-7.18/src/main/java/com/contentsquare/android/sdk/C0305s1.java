package com.contentsquare.android.sdk;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0305s1 extends AbstractC0164e {

    @Nullable
    public final String m;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.s1$a */
    public static final class a extends AbstractC0164e.a<C0305s1> {

        @Nullable
        public String k;

        public a() {
            super(28);
        }

        @Override // com.contentsquare.android.sdk.AbstractC0164e.a
        public final AbstractC0164e a() {
            return new C0305s1(this);
        }
    }

    public C0305s1(a aVar) {
        super(aVar);
        this.m = aVar.k;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0164e
    public final void a() {
        AbstractC0164e.l.i("EtrSessionEvent - " + this.m);
    }
}
