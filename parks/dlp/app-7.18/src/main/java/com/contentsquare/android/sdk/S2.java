package com.contentsquare.android.sdk;

import ch.qos.logback.core.CoreConstants;
import com.ReactNativeBlobUtil.ReactNativeBlobUtilConst;
import com.contentsquare.android.core.features.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class S2 extends AbstractC0164e {

    @NotNull
    public final String m;

    public static final class a extends AbstractC0164e.a<S2> {

        @NotNull
        public String k;

        public a() {
            super(8);
            this.k = "";
        }

        @Override // com.contentsquare.android.sdk.AbstractC0164e.a
        public final AbstractC0164e a() {
            return new S2(this);
        }
    }

    public S2(a aVar) {
        super(aVar);
        this.m = aVar.k;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0164e
    public final void a() {
        Logger logger = AbstractC0164e.l;
        StringBuilder sb = new StringBuilder("Long press - Target: {Last view info: ");
        String str = this.m;
        Intrinsics.checkNotNullParameter(str, ReactNativeBlobUtilConst.RNFB_RESPONSE_PATH);
        String strSubstring = str.substring(StringsKt.lastIndexOf$default(str, ">", 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        sb.append(strSubstring);
        sb.append(CoreConstants.CURLY_RIGHT);
        logger.i(sb.toString());
    }
}
