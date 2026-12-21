package com.contentsquare.android.sdk;

import com.contentsquare.android.api.model.CustomVar;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.c5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0150c5 extends AbstractC0164e {
    public final int m;

    @Nullable
    public final String n;

    @Nullable
    public final CustomVar[] o;
    public final boolean p;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.c5$a */
    public static final class a extends AbstractC0164e.a<C0150c5> {
        public int k;

        @Nullable
        public String l;

        @Nullable
        public CustomVar[] m;
        public boolean n;

        public a() {
            super(4);
        }

        @Override // com.contentsquare.android.sdk.AbstractC0164e.a
        public final AbstractC0164e a() {
            return new C0150c5(this);
        }
    }

    public C0150c5(a aVar) {
        super(aVar);
        this.m = aVar.k;
        this.n = aVar.l;
        this.o = aVar.m;
        this.p = aVar.n;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0164e
    public final void a() {
        CustomVar[] customVarArr = this.o;
        if (customVarArr == null || customVarArr.length == 0) {
            AbstractC0164e.l.i("ScreenView - Screen name: " + this.n + " - Screen number: " + this.d);
            return;
        }
        AbstractC0164e.l.i("ScreenView - Screen name: " + this.n + " - Screen number: " + this.d + " - cVars " + CustomVar.INSTANCE.generateCustomVarsLogMessage(this.o));
    }
}
