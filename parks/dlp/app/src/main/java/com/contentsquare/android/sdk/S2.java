package com.contentsquare.android.sdk;

import ch.qos.logback.core.CoreConstants;
import com.ReactNativeBlobUtil.ReactNativeBlobUtilConst;
import com.contentsquare.android.core.features.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class S2 extends AbstractC0134e {

    @NotNull
    public final String m;

    public static final class a extends AbstractC0134e.a<S2> {

        @NotNull
        public String k;

        public a() {
            super(8);
            this.k = "";
        }

        @Override // com.contentsquare.android.sdk.AbstractC0134e.a
        public final AbstractC0134e a() {
            return new S2(this);
        }
    }

    public S2(a aVar) {
        super(aVar);
        this.m = aVar.k;
    }

    @Override // com.contentsquare.android.sdk.AbstractC0134e
    public final void a() {
        Logger logger = AbstractC0134e.l;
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
