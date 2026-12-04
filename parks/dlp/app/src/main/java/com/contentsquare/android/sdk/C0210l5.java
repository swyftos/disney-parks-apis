package com.contentsquare.android.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.l5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0210l5 extends AbstractC0134e {
    public final int m;
    public final int n;
    public final long o;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.l5$a */
    public static final class a extends AbstractC0134e.a<C0210l5> {
        public int k;
        public int l;
        public long m;

        public a() {
            super(23);
            this.m = 250L;
        }

        @Override // com.contentsquare.android.sdk.AbstractC0134e.a
        public final AbstractC0134e a() {
            return new C0210l5(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0210l5(@NotNull a aVar) {
        super(aVar);
        Intrinsics.checkNotNullParameter(aVar, "builder");
        this.m = aVar.k;
        this.n = aVar.l;
        this.o = aVar.m;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0134e
    public final void a() {
        AbstractC0134e.l.i("Scroll - deltaX: " + this.m + " - deltaY: " + this.n + " - Duration: " + this.o);
    }
}
