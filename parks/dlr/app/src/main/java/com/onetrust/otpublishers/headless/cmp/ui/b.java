package com.onetrust.otpublishers.headless.cmp.ui;

import android.graphics.Color;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@SourceDebugExtension({"SMAP\nOTCMPUIUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPUIUtils.kt\ncom/onetrust/otpublishers/headless/cmp/ui/OTCMPUIUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
public final class b {
    public static final int a(int i) {
        if (i != -1) {
            return (i == 0 || i == 1) ? 0 : 8;
        }
        return 8;
    }

    public static final int b(int i, @Nullable String str) {
        if (str == null) {
            return i;
        }
        try {
            if (str.length() <= 0) {
                str = null;
            }
            return str != null ? Color.parseColor(str) : i;
        } catch (IllegalArgumentException unused) {
            return i;
        }
    }
}
