package com.disney.wdpro.dinecheckin.services.checkin.model;

import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.service.utils.Currency;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0006\u001a\u0016\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\b*\u00020\u0002\u001a\u0014\u0010\t\u001a\u00020\u0001*\u00020\n2\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a\u0016\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b*\u00020\n\u001a\u0015\u0010\f\u001a\u00020\r*\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0006H\u0086\u0002\u001a\u0015\u0010\f\u001a\u00020\r*\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0002H\u0086\u0002\u001a\u0015\u0010\f\u001a\u00020\r*\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0086\u0002\u001a\u0015\u0010\u0011\u001a\u00020\r*\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0006H\u0086\u0002\u001a\u0015\u0010\u0011\u001a\u00020\r*\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0002H\u0086\u0002\u001a\u0015\u0010\u0012\u001a\u00020\r*\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0006H\u0086\u0002¨\u0006\u0014"}, d2 = {"toDollarAmountString", "", "", "withDollarSign", "", "toCentString", "", "toDollarAndCents", "Lkotlin/Pair;", "getDollarAmountString", "Lcom/disney/wdpro/service/utils/Currency;", "getDollarsAndCents", "plusAssign", "", "cents", "dollarAmount", PassesResourceConstants.BrickConstants.CURRENCY, "minusAssign", "timesAssign", "multiplier", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CurrencyExtensionsKt {
    @NotNull
    public static final String getDollarAmountString(@NotNull Currency currency, boolean z) {
        Intrinsics.checkNotNullParameter(currency, "<this>");
        return toDollarAmountString(currency.getDollarAmount(), z);
    }

    public static /* synthetic */ String getDollarAmountString$default(Currency currency, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return getDollarAmountString(currency, z);
    }

    @NotNull
    public static final Pair<Integer, Integer> getDollarsAndCents(@NotNull Currency currency) {
        Intrinsics.checkNotNullParameter(currency, "<this>");
        return TuplesKt.to(Integer.valueOf(currency.getCents() / 100), Integer.valueOf(currency.getCents() % 100));
    }

    public static final void minusAssign(@NotNull Currency currency, int i) {
        Intrinsics.checkNotNullParameter(currency, "<this>");
        currency.setCents(currency.getCents() - i);
    }

    public static final void plusAssign(@NotNull Currency currency, int i) {
        Intrinsics.checkNotNullParameter(currency, "<this>");
        currency.setCents(currency.getCents() + i);
    }

    public static final void timesAssign(@NotNull Currency currency, int i) {
        Intrinsics.checkNotNullParameter(currency, "<this>");
        currency.setCents(currency.getCents() * i);
    }

    @NotNull
    public static final String toCentString(int i) {
        if (i < 10) {
            return ".0" + i;
        }
        return APCommerceConstants.POINT + i;
    }

    @NotNull
    public static final String toDollarAmountString(double d, boolean z) {
        List listSplit = new Regex(APCommerceConstants.POINT_SPLIT).split(String.valueOf(d), 0);
        String str = (String) listSplit.get(0);
        String str2 = (String) listSplit.get(1);
        if (str2.length() == 1) {
            str2 = str2 + APCommerceConstants.STD_GST;
        }
        return (z ? APCommerceConstants.DOLLAR_SIGN : "") + str + toCentString(Integer.parseInt(str2));
    }

    public static /* synthetic */ String toDollarAmountString$default(double d, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return toDollarAmountString(d, z);
    }

    @NotNull
    public static final Pair<String, String> toDollarAndCents(double d) {
        List listSplit = new Regex(APCommerceConstants.POINT_SPLIT).split(String.valueOf(d), 0);
        String str = (String) listSplit.get(0);
        String str2 = (String) listSplit.get(1);
        if (str2.length() == 1) {
            str2 = str2 + APCommerceConstants.STD_GST;
        }
        return TuplesKt.to(str, str2);
    }

    public static final void minusAssign(@NotNull Currency currency, double d) {
        Intrinsics.checkNotNullParameter(currency, "<this>");
        currency.setCents(currency.getCents() - ((int) (d * ((double) 100))));
    }

    public static final void plusAssign(@NotNull Currency currency, double d) {
        Intrinsics.checkNotNullParameter(currency, "<this>");
        currency.setCents(currency.getCents() + ((int) (d * ((double) 100))));
    }

    public static final void plusAssign(@NotNull Currency currency, @NotNull Currency currency2) {
        Intrinsics.checkNotNullParameter(currency, "<this>");
        Intrinsics.checkNotNullParameter(currency2, PassesResourceConstants.BrickConstants.CURRENCY);
        currency.setCents(currency.getCents() + currency2.getCents());
    }
}
