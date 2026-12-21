package com.contentsquare.android.sdk;

import ch.qos.logback.core.CoreConstants;
import com.ReactNativeBlobUtil.ReactNativeBlobUtilConst;
import com.contentsquare.android.core.features.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0176f1 extends AbstractC0164e {

    @NotNull
    public final String m;
    public final int n;
    public final int o;
    public final int p;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.f1$a */
    public static final class a extends AbstractC0164e.a<C0176f1> {

        @NotNull
        public String k;
        public int l;
        public int m;
        public int n;

        public a() {
            super(9);
            this.k = "";
        }

        @Override // com.contentsquare.android.sdk.AbstractC0164e.a
        public final AbstractC0164e a() {
            return new C0176f1(this);
        }
    }

    public C0176f1(a aVar) {
        super(aVar);
        this.m = aVar.k;
        this.n = aVar.l;
        this.o = aVar.m;
        this.p = aVar.n;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0164e
    public final void a() {
        String str;
        Logger logger = AbstractC0164e.l;
        StringBuilder sb = new StringBuilder("Swipe ");
        int i = this.n;
        if (i == 1) {
            str = "Up";
        } else if (i == 2) {
            str = "Down";
        } else if (i != 3) {
            str = i != 4 ? "Complex" : "Right";
        } else {
            str = "Left";
        }
        sb.append(str);
        sb.append(" Slow - Target: {Last view info: ");
        String str2 = this.m;
        Intrinsics.checkNotNullParameter(str2, ReactNativeBlobUtilConst.RNFB_RESPONSE_PATH);
        String strSubstring = str2.substring(StringsKt.lastIndexOf$default(str2, ">", 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        sb.append(strSubstring);
        sb.append(CoreConstants.CURLY_RIGHT);
        logger.i(sb.toString());
    }
}
