package com.disney.wdpro.mmdp.data.dynamic_data.exception;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/exception/MmdpThemeMappingException;", "Ljava/lang/Exception;", "additionalInfo", "", "<init>", "(Ljava/lang/String;)V", "Companion", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpThemeMappingException extends Exception {

    @NotNull
    private static final String ERROR_MESSAGE = "Error mapping a theme";

    /* JADX WARN: Illegal instructions before constructor call */
    public MmdpThemeMappingException() {
        String str = null;
        this(str, 1, str);
    }

    public /* synthetic */ MmdpThemeMappingException(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MmdpThemeMappingException(@Nullable String str) {
        String str2;
        if (str == null || str.length() == 0) {
            str2 = ERROR_MESSAGE;
        } else {
            str2 = "Error mapping a theme, additional stack info: " + str;
        }
        super(str2);
    }
}
