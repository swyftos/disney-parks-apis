package com.contentsquare.android.sdk;

import com.amplitude.android.migration.DatabaseConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.o3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0268o3 {

    @NotNull
    public final H1 a;

    public C0268o3(@NotNull H1 h1) {
        Intrinsics.checkNotNullParameter(h1, "eventsProvidersManager");
        this.a = h1;
    }

    public final void a(@NotNull C0307s3 c0307s3) {
        Intrinsics.checkNotNullParameter(c0307s3, "newEvent");
        StringBuilder sb = new StringBuilder();
        sb.append("API Error Details - " + c0307s3.a.getHttpMethod() + ' ' + c0307s3.a.getStatusCode() + ' ' + c0307s3.a.getUrl());
        C0307s3.a(", Request Headers", sb, c0307s3.a.getCustomRequestHeaders(), c0307s3.a.getPlainCustomRequestHeaders());
        C0307s3.a(", Response Headers", sb, c0307s3.a.getCustomResponseHeaders(), c0307s3.a.getPlainCustomResponseHeaders());
        C0307s3.a(", Request Body Attributes", sb, c0307s3.a.getRequestBodyAttributes(), c0307s3.a.getPlainRequestBodyAttributes());
        C0307s3.a(", Response Body Attributes", sb, c0307s3.a.getResponseBodyAttributes(), c0307s3.a.getPlainResponseBodyAttributes());
        if (c0307s3.a.getRequestBody() != null) {
            sb.append(", Request Body: (encrypted)");
        }
        if (c0307s3.a.getResponseBody() != null) {
            sb.append(", Response Body: (encrypted)");
        }
        if (c0307s3.a.getQueryParameters() != null) {
            sb.append(", Query Parameters (encrypted)");
        }
        c0307s3.b.d(sb.toString());
        H1 h1 = this.a;
        synchronized (h1) {
            Intrinsics.checkNotNullParameter(c0307s3, DatabaseConstants.EVENT_FIELD);
            h1.a.add(c0307s3);
        }
    }
}
