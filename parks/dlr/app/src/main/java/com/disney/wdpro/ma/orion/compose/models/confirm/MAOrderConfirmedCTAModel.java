package com.disney.wdpro.ma.orion.compose.models.confirm;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAOrderConfirmedCTAModel;", "", "ctaText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ctaAction", "Lkotlin/Function0;", "", "ctaEnabled", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;Z)V", "getCtaText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCtaAction", "()Lkotlin/jvm/functions/Function0;", "getCtaEnabled", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAOrderConfirmedCTAModel {
    public static final int $stable = 8;

    @NotNull
    private final Function0<Unit> ctaAction;
    private final boolean ctaEnabled;

    @NotNull
    private final TextWithAccessibility ctaText;

    public MAOrderConfirmedCTAModel(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> function0, boolean z) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "ctaText");
        Intrinsics.checkNotNullParameter(function0, "ctaAction");
        this.ctaText = textWithAccessibility;
        this.ctaAction = function0;
        this.ctaEnabled = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAOrderConfirmedCTAModel copy$default(MAOrderConfirmedCTAModel mAOrderConfirmedCTAModel, TextWithAccessibility textWithAccessibility, Function0 function0, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = mAOrderConfirmedCTAModel.ctaText;
        }
        if ((i & 2) != 0) {
            function0 = mAOrderConfirmedCTAModel.ctaAction;
        }
        if ((i & 4) != 0) {
            z = mAOrderConfirmedCTAModel.ctaEnabled;
        }
        return mAOrderConfirmedCTAModel.copy(textWithAccessibility, function0, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getCtaText() {
        return this.ctaText;
    }

    @NotNull
    public final Function0<Unit> component2() {
        return this.ctaAction;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getCtaEnabled() {
        return this.ctaEnabled;
    }

    @NotNull
    public final MAOrderConfirmedCTAModel copy(@NotNull TextWithAccessibility ctaText, @NotNull Function0<Unit> ctaAction, boolean ctaEnabled) {
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        Intrinsics.checkNotNullParameter(ctaAction, "ctaAction");
        return new MAOrderConfirmedCTAModel(ctaText, ctaAction, ctaEnabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAOrderConfirmedCTAModel)) {
            return false;
        }
        MAOrderConfirmedCTAModel mAOrderConfirmedCTAModel = (MAOrderConfirmedCTAModel) other;
        return Intrinsics.areEqual(this.ctaText, mAOrderConfirmedCTAModel.ctaText) && Intrinsics.areEqual(this.ctaAction, mAOrderConfirmedCTAModel.ctaAction) && this.ctaEnabled == mAOrderConfirmedCTAModel.ctaEnabled;
    }

    @NotNull
    public final Function0<Unit> getCtaAction() {
        return this.ctaAction;
    }

    public final boolean getCtaEnabled() {
        return this.ctaEnabled;
    }

    @NotNull
    public final TextWithAccessibility getCtaText() {
        return this.ctaText;
    }

    public int hashCode() {
        return (((this.ctaText.hashCode() * 31) + this.ctaAction.hashCode()) * 31) + Boolean.hashCode(this.ctaEnabled);
    }

    @NotNull
    public String toString() {
        return "MAOrderConfirmedCTAModel(ctaText=" + this.ctaText + ", ctaAction=" + this.ctaAction + ", ctaEnabled=" + this.ctaEnabled + ")";
    }

    public /* synthetic */ MAOrderConfirmedCTAModel(TextWithAccessibility textWithAccessibility, Function0 function0, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, function0, (i & 4) != 0 ? true : z);
    }
}
