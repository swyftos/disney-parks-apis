package com.google.ar.core;

import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;

/* JADX INFO: compiled from: ArCoreApk.java */
/* JADX INFO: loaded from: classes6.dex */
final enum e extends ArCoreApk.Availability {
    /* synthetic */ e() {
        super("SUPPORTED_NOT_INSTALLED", 4, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_GEO_RULE_ENABLED, null);
    }

    @Override // com.google.ar.core.ArCoreApk.Availability
    public final boolean isSupported() {
        return true;
    }
}
