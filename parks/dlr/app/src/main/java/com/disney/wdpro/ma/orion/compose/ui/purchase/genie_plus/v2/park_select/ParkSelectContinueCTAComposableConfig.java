package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/ParkSelectContinueCTAComposableConfig;", "", "ctaText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "onClickListener", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getCtaText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getOnClickListener", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ParkSelectContinueCTAComposableConfig {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility ctaText;

    @NotNull
    private final Function0<Unit> onClickListener;

    public ParkSelectContinueCTAComposableConfig(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "ctaText");
        Intrinsics.checkNotNullParameter(function0, "onClickListener");
        this.ctaText = textWithAccessibility;
        this.onClickListener = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParkSelectContinueCTAComposableConfig copy$default(ParkSelectContinueCTAComposableConfig parkSelectContinueCTAComposableConfig, TextWithAccessibility textWithAccessibility, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = parkSelectContinueCTAComposableConfig.ctaText;
        }
        if ((i & 2) != 0) {
            function0 = parkSelectContinueCTAComposableConfig.onClickListener;
        }
        return parkSelectContinueCTAComposableConfig.copy(textWithAccessibility, function0);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getCtaText() {
        return this.ctaText;
    }

    @NotNull
    public final Function0<Unit> component2() {
        return this.onClickListener;
    }

    @NotNull
    public final ParkSelectContinueCTAComposableConfig copy(@NotNull TextWithAccessibility ctaText, @NotNull Function0<Unit> onClickListener) {
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        return new ParkSelectContinueCTAComposableConfig(ctaText, onClickListener);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParkSelectContinueCTAComposableConfig)) {
            return false;
        }
        ParkSelectContinueCTAComposableConfig parkSelectContinueCTAComposableConfig = (ParkSelectContinueCTAComposableConfig) other;
        return Intrinsics.areEqual(this.ctaText, parkSelectContinueCTAComposableConfig.ctaText) && Intrinsics.areEqual(this.onClickListener, parkSelectContinueCTAComposableConfig.onClickListener);
    }

    @NotNull
    public final TextWithAccessibility getCtaText() {
        return this.ctaText;
    }

    @NotNull
    public final Function0<Unit> getOnClickListener() {
        return this.onClickListener;
    }

    public int hashCode() {
        return (this.ctaText.hashCode() * 31) + this.onClickListener.hashCode();
    }

    @NotNull
    public String toString() {
        return "ParkSelectContinueCTAComposableConfig(ctaText=" + this.ctaText + ", onClickListener=" + this.onClickListener + ")";
    }

    public /* synthetic */ ParkSelectContinueCTAComposableConfig(TextWithAccessibility textWithAccessibility, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, (i & 2) != 0 ? new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select.s
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0);
    }
}
