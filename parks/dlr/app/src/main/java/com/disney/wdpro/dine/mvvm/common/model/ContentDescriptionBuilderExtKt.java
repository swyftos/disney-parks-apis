package com.disney.wdpro.dine.mvvm.common.model;

import android.content.Context;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.service.utils.Currency;
import com.disney.wdpro.support.accessibility.d;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\u001a+\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a3\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\f\u001a!\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/accessibility/d;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/service/utils/Currency;", AnalyticsContextData.KEY_PRICE, "", "withSeparator", "appendPriceDescription", "(Lcom/disney/wdpro/support/accessibility/d;Landroid/content/Context;Lcom/disney/wdpro/service/utils/Currency;Z)Lcom/disney/wdpro/support/accessibility/d;", "minPrice", "maxPrice", "appendPriceRangeDescription", "(Lcom/disney/wdpro/support/accessibility/d;Landroid/content/Context;Lcom/disney/wdpro/service/utils/Currency;Lcom/disney/wdpro/service/utils/Currency;Z)Lcom/disney/wdpro/support/accessibility/d;", "", "itemPosition", "totalItems", "appendPositionWithSeparator", "(Lcom/disney/wdpro/support/accessibility/d;II)Lcom/disney/wdpro/support/accessibility/d;", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ContentDescriptionBuilderExtKt {
    @NotNull
    public static final d appendPositionWithSeparator(@NotNull d dVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        dVar.a(R.string.accessibility_label_separator);
        dVar.j(i, i2);
        return dVar;
    }

    @NotNull
    public static final d appendPriceDescription(@NotNull d dVar, @NotNull Context context, @NotNull Currency currency, boolean z) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currency, AnalyticsContextData.KEY_PRICE);
        Pair<Integer, Integer> dollarsAndCents = CurrencyExtensionsKt.getDollarsAndCents(currency);
        int iIntValue = ((Number) dollarsAndCents.component1()).intValue();
        int iIntValue2 = ((Number) dollarsAndCents.component2()).intValue();
        if (z) {
            dVar.a(R.string.accessibility_label_separator);
        }
        if (currency.getCents() < 0) {
            dVar.a(R.string.dine_accessibility_cart_minus_sign);
        }
        dVar.f(String.valueOf(iIntValue));
        dVar.f(context.getResources().getQuantityString(R.plurals.dine_accessibility_dollars_suffix, iIntValue));
        if (iIntValue2 > 0) {
            dVar.a(R.string.dine_accessibility_and).f(String.valueOf(iIntValue2)).f(context.getResources().getQuantityString(R.plurals.dine_accessibility_cents_suffix, iIntValue2));
        }
        return dVar;
    }

    public static /* synthetic */ d appendPriceDescription$default(d dVar, Context context, Currency currency, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return appendPriceDescription(dVar, context, currency, z);
    }

    @NotNull
    public static final d appendPriceRangeDescription(@NotNull d dVar, @NotNull Context context, @NotNull Currency currency, @NotNull Currency currency2, boolean z) {
        Intrinsics.checkNotNullParameter(dVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currency, "minPrice");
        Intrinsics.checkNotNullParameter(currency2, "maxPrice");
        appendPriceDescription(dVar, context, currency, z);
        if (currency.getCents() == currency2.getCents()) {
            return dVar;
        }
        dVar.a(R.string.dine_accessibility_price_range_separator);
        appendPriceDescription$default(dVar, context, currency2, false, 4, null);
        return dVar;
    }

    public static /* synthetic */ d appendPriceRangeDescription$default(d dVar, Context context, Currency currency, Currency currency2, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        return appendPriceRangeDescription(dVar, context, currency, currency2, z);
    }
}
