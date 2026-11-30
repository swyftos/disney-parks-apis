package com.disney.wdpro.ma.support.jam.models;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.hyperion.button.MAHyperionButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/support/jam/models/MAJamConflictResolution;", "", "type", "Lcom/disney/wdpro/ma/support/jam/models/MAJamResolutionType;", "ctaCopy", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ctaStyle", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "<init>", "(Lcom/disney/wdpro/ma/support/jam/models/MAJamResolutionType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;)V", "getType", "()Lcom/disney/wdpro/ma/support/jam/models/MAJamResolutionType;", "getCtaCopy", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCtaStyle", "()Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionButton$Style;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAJamConflictResolution {

    @NotNull
    private final TextWithAccessibility ctaCopy;

    @NotNull
    private final MAHyperionButton.Style ctaStyle;

    @NotNull
    private final MAJamResolutionType type;

    public MAJamConflictResolution(@NotNull MAJamResolutionType mAJamResolutionType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull MAHyperionButton.Style style) {
        Intrinsics.checkNotNullParameter(mAJamResolutionType, "type");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "ctaCopy");
        Intrinsics.checkNotNullParameter(style, "ctaStyle");
        this.type = mAJamResolutionType;
        this.ctaCopy = textWithAccessibility;
        this.ctaStyle = style;
    }

    public static /* synthetic */ MAJamConflictResolution copy$default(MAJamConflictResolution mAJamConflictResolution, MAJamResolutionType mAJamResolutionType, TextWithAccessibility textWithAccessibility, MAHyperionButton.Style style, int i, Object obj) {
        if ((i & 1) != 0) {
            mAJamResolutionType = mAJamConflictResolution.type;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = mAJamConflictResolution.ctaCopy;
        }
        if ((i & 4) != 0) {
            style = mAJamConflictResolution.ctaStyle;
        }
        return mAJamConflictResolution.copy(mAJamResolutionType, textWithAccessibility, style);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAJamResolutionType getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getCtaCopy() {
        return this.ctaCopy;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAHyperionButton.Style getCtaStyle() {
        return this.ctaStyle;
    }

    @NotNull
    public final MAJamConflictResolution copy(@NotNull MAJamResolutionType type, @NotNull TextWithAccessibility ctaCopy, @NotNull MAHyperionButton.Style ctaStyle) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(ctaCopy, "ctaCopy");
        Intrinsics.checkNotNullParameter(ctaStyle, "ctaStyle");
        return new MAJamConflictResolution(type, ctaCopy, ctaStyle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAJamConflictResolution)) {
            return false;
        }
        MAJamConflictResolution mAJamConflictResolution = (MAJamConflictResolution) other;
        return Intrinsics.areEqual(this.type, mAJamConflictResolution.type) && Intrinsics.areEqual(this.ctaCopy, mAJamConflictResolution.ctaCopy) && this.ctaStyle == mAJamConflictResolution.ctaStyle;
    }

    @NotNull
    public final TextWithAccessibility getCtaCopy() {
        return this.ctaCopy;
    }

    @NotNull
    public final MAHyperionButton.Style getCtaStyle() {
        return this.ctaStyle;
    }

    @NotNull
    public final MAJamResolutionType getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.ctaCopy.hashCode()) * 31) + this.ctaStyle.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAJamConflictResolution(type=" + this.type + ", ctaCopy=" + this.ctaCopy + ", ctaStyle=" + this.ctaStyle + ")";
    }
}
