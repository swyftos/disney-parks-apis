package com.google.ar.core;

import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;

/* JADX INFO: compiled from: ArCoreApk.java */
/* JADX INFO: loaded from: classes6.dex */
final enum f extends ArCoreApk.Availability {
    /* synthetic */ f() {
        super("SUPPORTED_APK_TOO_OLD", 5, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT, null);
    }

    @Override // com.google.ar.core.ArCoreApk.Availability
    public final boolean isSupported() {
        return true;
    }
}
