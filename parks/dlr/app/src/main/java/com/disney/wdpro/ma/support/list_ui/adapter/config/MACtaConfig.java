package com.disney.wdpro.ma.support.list_ui.adapter.config;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J9\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "", "ctaText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ctaTextStyle", "", "isClickable", "", "performTask", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;IZLkotlin/jvm/functions/Function0;)V", "getCtaText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCtaTextStyle", "()I", "()Z", "getPerformTask", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MACtaConfig {

    @Nullable
    private final TextWithAccessibility ctaText;
    private final int ctaTextStyle;
    private final boolean isClickable;

    @NotNull
    private final Function0<Unit> performTask;

    public MACtaConfig(@Nullable TextWithAccessibility textWithAccessibility, int i, boolean z, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "performTask");
        this.ctaText = textWithAccessibility;
        this.ctaTextStyle = i;
        this.isClickable = z;
        this.performTask = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MACtaConfig copy$default(MACtaConfig mACtaConfig, TextWithAccessibility textWithAccessibility, int i, boolean z, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textWithAccessibility = mACtaConfig.ctaText;
        }
        if ((i2 & 2) != 0) {
            i = mACtaConfig.ctaTextStyle;
        }
        if ((i2 & 4) != 0) {
            z = mACtaConfig.isClickable;
        }
        if ((i2 & 8) != 0) {
            function0 = mACtaConfig.performTask;
        }
        return mACtaConfig.copy(textWithAccessibility, i, z, function0);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getCtaText() {
        return this.ctaText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCtaTextStyle() {
        return this.ctaTextStyle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsClickable() {
        return this.isClickable;
    }

    @NotNull
    public final Function0<Unit> component4() {
        return this.performTask;
    }

    @NotNull
    public final MACtaConfig copy(@Nullable TextWithAccessibility ctaText, int ctaTextStyle, boolean isClickable, @NotNull Function0<Unit> performTask) {
        Intrinsics.checkNotNullParameter(performTask, "performTask");
        return new MACtaConfig(ctaText, ctaTextStyle, isClickable, performTask);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MACtaConfig)) {
            return false;
        }
        MACtaConfig mACtaConfig = (MACtaConfig) other;
        return Intrinsics.areEqual(this.ctaText, mACtaConfig.ctaText) && this.ctaTextStyle == mACtaConfig.ctaTextStyle && this.isClickable == mACtaConfig.isClickable && Intrinsics.areEqual(this.performTask, mACtaConfig.performTask);
    }

    @Nullable
    public final TextWithAccessibility getCtaText() {
        return this.ctaText;
    }

    public final int getCtaTextStyle() {
        return this.ctaTextStyle;
    }

    @NotNull
    public final Function0<Unit> getPerformTask() {
        return this.performTask;
    }

    public int hashCode() {
        TextWithAccessibility textWithAccessibility = this.ctaText;
        return ((((((textWithAccessibility == null ? 0 : textWithAccessibility.hashCode()) * 31) + Integer.hashCode(this.ctaTextStyle)) * 31) + Boolean.hashCode(this.isClickable)) * 31) + this.performTask.hashCode();
    }

    public final boolean isClickable() {
        return this.isClickable;
    }

    @NotNull
    public String toString() {
        return "MACtaConfig(ctaText=" + this.ctaText + ", ctaTextStyle=" + this.ctaTextStyle + ", isClickable=" + this.isClickable + ", performTask=" + this.performTask + ")";
    }

    public /* synthetic */ MACtaConfig(TextWithAccessibility textWithAccessibility, int i, boolean z, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textWithAccessibility, (i2 & 2) != 0 ? R.style.TWDCFont_Heavy_B1_B : i, (i2 & 4) != 0 ? true : z, function0);
    }
}
