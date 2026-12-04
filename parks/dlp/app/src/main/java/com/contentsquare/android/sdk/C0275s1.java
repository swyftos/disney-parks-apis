package com.contentsquare.android.sdk;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0275s1 extends AbstractC0134e {

    @Nullable
    public final String m;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.s1$a */
    public static final class a extends AbstractC0134e.a<C0275s1> {

        @Nullable
        public String k;

        public a() {
            super(28);
        }

        @Override // com.contentsquare.android.sdk.AbstractC0134e.a
        public final AbstractC0134e a() {
            return new C0275s1(this);
        }
    }

    public C0275s1(a aVar) {
        super(aVar);
        this.m = aVar.k;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0134e
    public final void a() {
        AbstractC0134e.l.i("EtrSessionEvent - " + this.m);
    }
}
