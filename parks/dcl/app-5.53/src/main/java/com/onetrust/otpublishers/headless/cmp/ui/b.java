package com.onetrust.otpublishers.headless.cmp.ui;

import android.graphics.Color;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@SourceDebugExtension({"SMAP\nOTCMPUIUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPUIUtils.kt\ncom/onetrust/otpublishers/headless/cmp/ui/OTCMPUIUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
public final class b {
    public static final int a(int i) {
        if (i != -1) {
            return (i == 0 || i == 1) ? 0 : 8;
        }
        return 8;
    }

    public static final int a(int i, String str) {
        if (str == null) {
            return i;
        }
        try {
            if (str.length() <= 0) {
                str = null;
            }
            return str != null ? Color.parseColor(str) : i;
        } catch (Exception unused) {
            return i;
        }
    }
}
