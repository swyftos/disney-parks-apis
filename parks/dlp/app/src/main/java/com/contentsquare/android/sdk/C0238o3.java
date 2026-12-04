package com.contentsquare.android.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.o3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0238o3 {

    @NotNull
    public final H1 a;

    public C0238o3(@NotNull H1 h1) {
        Intrinsics.checkNotNullParameter(h1, "eventsProvidersManager");
        this.a = h1;
    }

    public final void a(@NotNull C0277s3 c0277s3) {
        Intrinsics.checkNotNullParameter(c0277s3, "newEvent");
        StringBuilder sb = new StringBuilder();
        sb.append("API Error Details - " + c0277s3.a.getHttpMethod() + ' ' + c0277s3.a.getStatusCode() + ' ' + c0277s3.a.getUrl());
        C0277s3.a(", Request Headers", sb, c0277s3.a.getCustomRequestHeaders(), c0277s3.a.getPlainCustomRequestHeaders());
        C0277s3.a(", Response Headers", sb, c0277s3.a.getCustomResponseHeaders(), c0277s3.a.getPlainCustomResponseHeaders());
        C0277s3.a(", Request Body Attributes", sb, c0277s3.a.getRequestBodyAttributes(), c0277s3.a.getPlainRequestBodyAttributes());
        C0277s3.a(", Response Body Attributes", sb, c0277s3.a.getResponseBodyAttributes(), c0277s3.a.getPlainResponseBodyAttributes());
        if (c0277s3.a.getRequestBody() != null) {
            sb.append(", Request Body: (encrypted)");
        }
        if (c0277s3.a.getResponseBody() != null) {
            sb.append(", Response Body: (encrypted)");
        }
        if (c0277s3.a.getQueryParameters() != null) {
            sb.append(", Query Parameters (encrypted)");
        }
        c0277s3.b.d(sb.toString());
        H1 h1 = this.a;
        synchronized (h1) {
            Intrinsics.checkNotNullParameter(c0277s3, "event");
            h1.a.add(c0277s3);
        }
    }
}
