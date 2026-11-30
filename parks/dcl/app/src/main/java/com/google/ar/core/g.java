package com.google.ar.core;

import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;

/* JADX INFO: compiled from: ArCoreApk.java */
/* JADX INFO: loaded from: classes6.dex */
final enum g extends ArCoreApk.Availability {
    /* synthetic */ g() {
        super("SUPPORTED_INSTALLED", 6, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED, null);
    }

    @Override // com.google.ar.core.ArCoreApk.Availability
    public final boolean isSupported() {
        return true;
    }
}
