package com.contentsquare.android.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.l5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0240l5 extends AbstractC0164e {
    public final int m;
    public final int n;
    public final long o;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.l5$a */
    public static final class a extends AbstractC0164e.a<C0240l5> {
        public int k;
        public int l;
        public long m;

        public a() {
            super(23);
            this.m = 250L;
        }

        @Override // com.contentsquare.android.sdk.AbstractC0164e.a
        public final AbstractC0164e a() {
            return new C0240l5(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0240l5(@NotNull a aVar) {
        super(aVar);
        Intrinsics.checkNotNullParameter(aVar, "builder");
        this.m = aVar.k;
        this.n = aVar.l;
        this.o = aVar.m;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0164e
    public final void a() {
        AbstractC0164e.l.i("Scroll - deltaX: " + this.m + " - deltaY: " + this.n + " - Duration: " + this.o);
    }
}
