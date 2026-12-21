package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class I2 implements s4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ U2 f29625a;

    I2(U2 u10) {
        this.f29625a = u10;
    }

    @Override // com.google.android.gms.measurement.internal.s4
    public final void a(String str, String str2, Bundle bundle) {
        if (TextUtils.isEmpty(str)) {
            this.f29625a.r("auto", "_err", bundle);
        } else {
            this.f29625a.t("auto", "_err", bundle, str);
        }
    }
}
