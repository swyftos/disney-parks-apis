package com.contentsquare.android.sdk;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.n1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0226n1 extends AbstractC0134e {

    @Nullable
    public final String m;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.n1$a */
    public static final class a extends AbstractC0134e.a<C0226n1> {

        @Nullable
        public String k;

        public a() {
            super(29);
        }

        @Override // com.contentsquare.android.sdk.AbstractC0134e.a
        public final AbstractC0134e a() {
            return new C0226n1(this);
        }
    }

    public C0226n1(a aVar) {
        super(aVar);
        this.m = aVar.k;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0134e
    public final void a() {
        AbstractC0134e.l.i("EtrScreenEvent - " + this.m);
    }
}
