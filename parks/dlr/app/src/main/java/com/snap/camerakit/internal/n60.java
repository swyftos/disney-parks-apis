package com.snap.camerakit.internal;

import com.looksery.sdk.exception.LookserySdkException;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class n60 {
    public static nu5 a(LookserySdkException lookserySdkException) {
        String lensId = lookserySdkException.getLensId();
        vc0.i(lensId, "exception.lensId");
        String upcomingLensId = lookserySdkException.getUpcomingLensId();
        vc0.i(upcomingLensId, "exception.upcomingLensId");
        if (lensId.equals("<null>")) {
            lensId = null;
        }
        String str = upcomingLensId.equals("<null>") ? null : upcomingLensId;
        if (lensId == null && str == null) {
            lensId = "original";
        }
        String exceptionName = lookserySdkException.getExceptionName();
        vc0.i(exceptionName, "exception.exceptionName");
        String exceptionReason = lookserySdkException.getExceptionReason();
        vc0.i(exceptionReason, "exception.exceptionReason");
        return new nu5(exceptionName, exceptionReason, lookserySdkException.getNativeBacktrace(), lensId, str);
    }
}
