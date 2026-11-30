package com.disney.wdpro.ma.orion.compose.models.party;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyCTAData;", "", "ctaText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "enabled", "", "onClickListener", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLkotlin/jvm/functions/Function0;)V", "getCtaText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getEnabled", "()Z", "getOnClickListener", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAPartyCTAData {
    public static final int $stable = 8;

    @NotNull
    private final TextWithAccessibility ctaText;
    private final boolean enabled;

    @NotNull
    private final Function0<Unit> onClickListener;

    public MAPartyCTAData(@NotNull TextWithAccessibility textWithAccessibility, boolean z, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "ctaText");
        Intrinsics.checkNotNullParameter(function0, "onClickListener");
        this.ctaText = textWithAccessibility;
        this.enabled = z;
        this.onClickListener = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAPartyCTAData copy$default(MAPartyCTAData mAPartyCTAData, TextWithAccessibility textWithAccessibility, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = mAPartyCTAData.ctaText;
        }
        if ((i & 2) != 0) {
            z = mAPartyCTAData.enabled;
        }
        if ((i & 4) != 0) {
            function0 = mAPartyCTAData.onClickListener;
        }
        return mAPartyCTAData.copy(textWithAccessibility, z, function0);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final Function0<Unit> component3() {
        return this.onClickListener;
    }

    @NotNull
    public final MAPartyCTAData copy(@NotNull TextWithAccessibility ctaText, boolean enabled, @NotNull Function0<Unit> onClickListener) {
        Intrinsics.checkNotNullParameter(ctaText, "ctaText");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        return new MAPartyCTAData(ctaText, enabled, onClickListener);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAPartyCTAData)) {
            return false;
        }
        MAPartyCTAData mAPartyCTAData = (MAPartyCTAData) other;
        return Intrinsics.areEqual(this.ctaText, mAPartyCTAData.ctaText) && this.enabled == mAPartyCTAData.enabled && Intrinsics.areEqual(this.onClickListener, mAPartyCTAData.onClickListener);
    }

    @NotNull
    public final TextWithAccessibility getCtaText() {
        return this.ctaText;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final Function0<Unit> getOnClickListener() {
        return this.onClickListener;
    }

    public int hashCode() {
        return (((this.ctaText.hashCode() * 31) + Boolean.hashCode(this.enabled)) * 31) + this.onClickListener.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAPartyCTAData(ctaText=" + this.ctaText + ", enabled=" + this.enabled + ", onClickListener=" + this.onClickListener + ")";
    }

    public /* synthetic */ MAPartyCTAData(TextWithAccessibility textWithAccessibility, boolean z, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, (i & 2) != 0 ? true : z, (i & 4) != 0 ? new Function0() { // from class: com.disney.wdpro.ma.orion.compose.models.party.a
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0);
    }
}
