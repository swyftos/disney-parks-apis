package com.contentsquare.android.sdk;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0154g extends AbstractC0134e {

    @Nullable
    public final String m;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.g$a */
    public static final class a extends AbstractC0134e.a<C0154g> {

        @Nullable
        public String k;

        public a() {
            super(30);
        }

        @Override // com.contentsquare.android.sdk.AbstractC0134e.a
        public final AbstractC0134e a() {
            return new C0154g(this);
        }
    }

    public C0154g(a aVar) {
        super(aVar);
        this.m = aVar.k;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0134e
    public final void a() {
        AbstractC0134e.l.i("ActivityEvent - name " + this.m);
    }
}
