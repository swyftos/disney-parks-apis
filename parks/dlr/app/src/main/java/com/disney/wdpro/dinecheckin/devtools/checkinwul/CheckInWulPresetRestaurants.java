package com.disney.wdpro.dinecheckin.devtools.checkinwul;

import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/CheckInWulPresetRestaurants;", "", "<init>", "()V", "wdwFallback", "", "Lcom/disney/wdpro/dinecheckin/devtools/checkinwul/WulPresetRestaurant;", "dlrFallback", "fallbackPresets", "destinationCode", "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInWulPresetRestaurants {

    @NotNull
    public static final CheckInWulPresetRestaurants INSTANCE = new CheckInWulPresetRestaurants();

    @NotNull
    private static final List<WulPresetRestaurant> wdwFallback = CollectionsKt.listOf(new WulPresetRestaurant[]{new WulPresetRestaurant("Be Our Guest Restaurant", "28.4196,-81.5831"), new WulPresetRestaurant("Cinderella's Royal Table", "28.4190,-81.5814"), new WulPresetRestaurant("Space 220 Restaurant", "28.3559,-81.5589"), new WulPresetRestaurant("Chef Mickey's", "28.4137,-81.5756"), new WulPresetRestaurant("'Ohana", "28.4047,-81.5833"), new WulPresetRestaurant("California Grill", "28.4112,-81.5870"), new WulPresetRestaurant("Yachtsman Steakhouse", "28.3852,-81.5538")});

    @NotNull
    private static final List<WulPresetRestaurant> dlrFallback = CollectionsKt.listOf(new WulPresetRestaurant[]{new WulPresetRestaurant("Blue Bayou Restaurant", "33.8112,-117.9206"), new WulPresetRestaurant("Carnation Café", "33.8122,-117.9192"), new WulPresetRestaurant("Lamplight Lounge", "33.8088,-117.9230"), new WulPresetRestaurant("Carthay Circle Restaurant", "33.8156,-117.9224"), new WulPresetRestaurant("Oga's Cantina", "33.8144,-117.9185"), new WulPresetRestaurant("Plaza Inn", "33.8125,-117.9195"), new WulPresetRestaurant("Café Orleans", "33.8114,-117.9210")});
    public static final int $stable = 8;

    private CheckInWulPresetRestaurants() {
    }

    @JvmStatic
    @NotNull
    public static final List<WulPresetRestaurant> fallbackPresets(@Nullable String destinationCode) {
        String upperCase;
        if (destinationCode != null) {
            Locale locale = Locale.US;
            Intrinsics.checkNotNullExpressionValue(locale, CheckInConstantsKt.DEFAULT_COUNTRY_CODE);
            upperCase = destinationCode.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        if (upperCase == null) {
            upperCase = "";
        }
        if (StringsKt.contains$default(upperCase, "HKDL", false, 2, (Object) null) || StringsKt.contains$default(upperCase, "HONG", false, 2, (Object) null)) {
            return CollectionsKt.emptyList();
        }
        return StringsKt.contains$default(upperCase, "DLR", false, 2, (Object) null) ? dlrFallback : wdwFallback;
    }
}
