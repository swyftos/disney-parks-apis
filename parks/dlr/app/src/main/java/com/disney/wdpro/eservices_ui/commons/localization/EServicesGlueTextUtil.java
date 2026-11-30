package com.disney.wdpro.eservices_ui.commons.localization;

import com.disney.wdpro.commons.repository.b;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.eservices_ui.key.BuildConfig;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007J/\u0010\u0007\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\t\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/localization/EServicesGlueTextUtil;", "", "<init>", "()V", "asGlueText", "", BuildConfig.FLAVOR, "asGlueTextFormatted", "formatArgs", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EServicesGlueTextUtil {

    @NotNull
    public static final EServicesGlueTextUtil INSTANCE = new EServicesGlueTextUtil();

    private EServicesGlueTextUtil() {
    }

    @JvmStatic
    @NotNull
    public static final String asGlueText(@Nullable String key) {
        String strB = key != null ? m.b(key, b.Companion.b()) : null;
        return strB == null ? "" : strB;
    }

    @JvmStatic
    @NotNull
    public static final String asGlueTextFormatted(@Nullable String key, @NotNull Object... formatArgs) {
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        String strD = key != null ? m.d(key, b.Companion.b(), Arrays.copyOf(formatArgs, formatArgs.length)) : null;
        return strD == null ? "" : strD;
    }
}
