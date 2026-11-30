package com.disney.wdpro.eservices_ui.commons.localization;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0001\u001a)\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0004\"\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006\u001a)\u0010\u0007\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0004\"\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"asEServicesGlueText", "", "asEServicesGlueTextFormatted", "formatArgs", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "asEServicesGlueTextFormattedAndroid", "resort-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class GlueTextUtilKt {
    @NotNull
    public static final String asEServicesGlueText(@Nullable String str) {
        return EServicesGlueTextUtil.asGlueText(str);
    }

    @NotNull
    public static final String asEServicesGlueTextFormatted(@Nullable String str, @NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        return EServicesGlueTextUtil.asGlueTextFormatted(str, Arrays.copyOf(objArr, objArr.length));
    }

    @NotNull
    public static final String asEServicesGlueTextFormattedAndroid(@Nullable String str, @NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        String strReplace = new Regex("%(\\d+\\$)?i").replace(new Regex("%(\\d+\\$)?@").replace(EServicesGlueTextUtil.asGlueText(str), "%$1s"), "%$1d");
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(strReplace, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }
}
