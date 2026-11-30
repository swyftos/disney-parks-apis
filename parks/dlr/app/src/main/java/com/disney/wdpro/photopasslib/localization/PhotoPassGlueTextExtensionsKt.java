package com.disney.wdpro.photopasslib.localization;

import com.disney.wdpro.commons.repository.b;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facility.localization.GlueTextDataMap;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0001\u001a)\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0004\"\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"asPhotoPassGlueText", "", "asPhotoPassGlueTextFormatted", "formatArgs", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassGlueTextExtensionsKt {
    @NotNull
    public static final String asPhotoPassGlueText(@Nullable String str) {
        String str2 = str == null ? "" : str;
        if (str2.length() == 0) {
            return "";
        }
        try {
            GlueTextDataMap glueTextDataMapD = b.Companion.d();
            return glueTextDataMapD == null ? str2 : m.b(str, glueTextDataMapD);
        } catch (Throwable unused) {
            return str2;
        }
    }

    @NotNull
    public static final String asPhotoPassGlueTextFormatted(@Nullable String str, @NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        String str2 = str == null ? "" : str;
        if (str2.length() == 0) {
            return "";
        }
        try {
            GlueTextDataMap glueTextDataMapD = b.Companion.d();
            return glueTextDataMapD == null ? str2 : m.d(str, glueTextDataMapD, Arrays.copyOf(objArr, objArr.length));
        } catch (Throwable unused) {
            return str2;
        }
    }
}
