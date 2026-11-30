package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensUriDataHandler;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class q43 {
    public static final ja2 a(LensUriDataHandler.Response response, wb0 wb0Var) {
        return response.getResponseCode() < 400 ? new g02(new tb0(response.getRequestId()), response.getUri(), response.getDescription(), response.getData(), response.getContentType(), response.getMetadata(), 64, 0) : new eg1(wb0Var, response.getResponseCode(), response.getDescription(), response.getData(), response.getMetadata(), 32);
    }

    public static final LensUriDataHandler.Request c(wb0 wb0Var) {
        return new LensUriDataHandler.Request(wb0Var.c().a(), wb0Var.f(), wb0Var.b(), wb0Var.e(), wb0Var.a(), wb0Var.d());
    }
}
