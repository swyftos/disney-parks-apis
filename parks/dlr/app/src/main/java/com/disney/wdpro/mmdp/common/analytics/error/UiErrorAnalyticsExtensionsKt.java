package com.disney.wdpro.mmdp.common.analytics.error;

import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\n\u001a\u0004\u0018\u00010\u0001*\u00020\tH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\"\u0010\u0006\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"LOAD_ERROR", "", "NO_ONE_SELECTED_ERROR", "CANT_CHANGE_THEME_ERROR", "WEAK_OR_NO_CONNECTION_ERROR", "MAX_PARTY_SELECTED", "uiErrorAnalyticsConstants", "", "Lkotlin/reflect/KClass;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "toAnalyticsConstant", "mmdp-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class UiErrorAnalyticsExtensionsKt {

    @NotNull
    private static final String LOAD_ERROR = "LoadError";

    @NotNull
    private static final String NO_ONE_SELECTED_ERROR = "NoOneSelected";

    @NotNull
    private static final String CANT_CHANGE_THEME_ERROR = "CantChangeDesign";

    @NotNull
    private static final String WEAK_OR_NO_CONNECTION_ERROR = "WeakOrNoConnection";

    @NotNull
    private static final String MAX_PARTY_SELECTED = "MaxPartySelected";

    @NotNull
    private static final Map<KClass<? extends MmdpUiErrors>, String> uiErrorAnalyticsConstants = MapsKt.mapOf(new Pair[]{TuplesKt.to(Reflection.getOrCreateKotlinClass(MmdpUiErrors.General.class), LOAD_ERROR), TuplesKt.to(Reflection.getOrCreateKotlinClass(MmdpUiErrors.NoGuestSelected.class), NO_ONE_SELECTED_ERROR), TuplesKt.to(Reflection.getOrCreateKotlinClass(MmdpUiErrors.CantChangeDesign.class), CANT_CHANGE_THEME_ERROR), TuplesKt.to(Reflection.getOrCreateKotlinClass(MmdpUiErrors.ConnectionError.class), WEAK_OR_NO_CONNECTION_ERROR), TuplesKt.to(Reflection.getOrCreateKotlinClass(MmdpUiErrors.MaxPartySelected.class), MAX_PARTY_SELECTED)});

    @Nullable
    public static final String toAnalyticsConstant(@NotNull MmdpUiErrors mmdpUiErrors) {
        Intrinsics.checkNotNullParameter(mmdpUiErrors, "<this>");
        return uiErrorAnalyticsConstants.get(Reflection.getOrCreateKotlinClass(mmdpUiErrors.getClass()));
    }
}
