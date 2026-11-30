package com.disney.wdpro.commons.monitor;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.service.business.DestinationCode;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002¨\u0006\u0003"}, d2 = {"toDestinationCodeForWalkUp", "Lcom/disney/wdpro/service/business/DestinationCode;", "", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class DestinationCodeStringExtKt {
    @NotNull
    public static final DestinationCode toDestinationCodeForWalkUp(@Nullable String str) {
        String upperCase;
        if (str != null) {
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, CheckInConstantsKt.DEFAULT_COUNTRY_CODE);
            upperCase = str.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        if (upperCase == null) {
            upperCase = "";
        }
        return StringsKt.contains$default(upperCase, "DLR", false, 2, (Object) null) ? DestinationCode.DLR : DestinationCode.WDW;
    }
}
