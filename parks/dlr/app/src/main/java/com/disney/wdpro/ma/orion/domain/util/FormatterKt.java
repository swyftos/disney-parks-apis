package com.disney.wdpro.ma.orion.domain.util;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0001¨\u0006\u0005"}, d2 = {"formattedPrice", "", "showDollarText", "", "currencyCode", "orion-domain_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class FormatterKt {
    @NotNull
    public static final String formattedPrice(@NotNull String str, boolean z, @NotNull String str2) {
        String value;
        Double doubleOrNull;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "currencyCode");
        try {
            MatchResult matchResultFind$default = Regex.find$default(new Regex("[0-9.]+"), str, 0, 2, (Object) null);
            if (matchResultFind$default == null || (value = matchResultFind$default.getValue()) == null || (doubleOrNull = StringsKt.toDoubleOrNull(value)) == null) {
                return str;
            }
            if (z) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str3 = String.format("$%.2f %s", Arrays.copyOf(new Object[]{doubleOrNull, str2}, 2));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                return str3;
            }
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str4 = String.format("$%.2f", Arrays.copyOf(new Object[]{doubleOrNull}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            return str4;
        } catch (Exception unused) {
            return "$0.00";
        }
    }

    public static /* synthetic */ String formattedPrice$default(String str, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            str2 = "USD";
        }
        return formattedPrice(str, z, str2);
    }
}
