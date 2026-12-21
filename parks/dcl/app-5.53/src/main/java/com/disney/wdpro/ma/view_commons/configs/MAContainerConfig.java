package com.disney.wdpro.ma.view_commons.configs;

import android.graphics.drawable.Drawable;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAContainerConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\u0014R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b\f\u0010#R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "padding", "", "contentDescription", "", "importantForAccessibility", "", "isFocusable", "Landroid/graphics/drawable/Drawable;", "background", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;Ljava/lang/String;IZLandroid/graphics/drawable/Drawable;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "getDimensionTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "getPadding", "()Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "Ljava/lang/String;", "getContentDescription", "I", "getImportantForAccessibility", "Z", "()Z", "Landroid/graphics/drawable/Drawable;", "getBackground", "()Landroid/graphics/drawable/Drawable;", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MAContainerConfig {
    private final Drawable background;
    private final String contentDescription;
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;
    private final int importantForAccessibility;
    private final boolean isFocusable;
    private final MAPadding padding;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAContainerConfig)) {
            return false;
        }
        MAContainerConfig mAContainerConfig = (MAContainerConfig) other;
        return Intrinsics.areEqual(this.dimensionTransformer, mAContainerConfig.dimensionTransformer) && Intrinsics.areEqual(this.padding, mAContainerConfig.padding) && Intrinsics.areEqual(this.contentDescription, mAContainerConfig.contentDescription) && this.importantForAccessibility == mAContainerConfig.importantForAccessibility && this.isFocusable == mAContainerConfig.isFocusable && Intrinsics.areEqual(this.background, mAContainerConfig.background);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int iHashCode = ((((((this.dimensionTransformer.hashCode() * 31) + this.padding.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + Integer.hashCode(this.importantForAccessibility)) * 31;
        boolean z = this.isFocusable;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + this.background.hashCode();
    }

    public String toString() {
        return "MAContainerConfig(dimensionTransformer=" + this.dimensionTransformer + ", padding=" + this.padding + ", contentDescription=" + this.contentDescription + ", importantForAccessibility=" + this.importantForAccessibility + ", isFocusable=" + this.isFocusable + ", background=" + this.background + ")";
    }

    public MAContainerConfig(MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer, MAPadding padding, String contentDescription, int i, boolean z, Drawable background) {
        Intrinsics.checkNotNullParameter(dimensionTransformer, "dimensionTransformer");
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(background, "background");
        this.dimensionTransformer = dimensionTransformer;
        this.padding = padding;
        this.contentDescription = contentDescription;
        this.importantForAccessibility = i;
        this.isFocusable = z;
        this.background = background;
    }

    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getDimensionTransformer() {
        return this.dimensionTransformer;
    }

    public final MAPadding getPadding() {
        return this.padding;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final int getImportantForAccessibility() {
        return this.importantForAccessibility;
    }

    /* JADX INFO: renamed from: isFocusable, reason: from getter */
    public final boolean getIsFocusable() {
        return this.isFocusable;
    }

    public final Drawable getBackground() {
        return this.background;
    }
}
