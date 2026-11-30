package com.disney.wdpro.ma.view_commons.configs;

import android.graphics.drawable.Drawable;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.mblecore.services.AppLifecycleObserver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003J\t\u0010!\u001a\u00020\u000eHÆ\u0003JK\u0010\"\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010#\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\nHÖ\u0001J\t\u0010&\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfig;", "", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "padding", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "contentDescription", "", "importantForAccessibility", "", "isFocusable", "", AppLifecycleObserver.BACKGROUND, "Landroid/graphics/drawable/Drawable;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;Ljava/lang/String;IZLandroid/graphics/drawable/Drawable;)V", "getDimensionTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "getPadding", "()Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "getContentDescription", "()Ljava/lang/String;", "getImportantForAccessibility", "()I", "()Z", "getBackground", "()Landroid/graphics/drawable/Drawable;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "toString", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAContainerConfig {

    @NotNull
    private final Drawable background;

    @NotNull
    private final String contentDescription;

    @NotNull
    private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;
    private final int importantForAccessibility;
    private final boolean isFocusable;

    @NotNull
    private final MAPadding padding;

    public MAContainerConfig(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, @NotNull MAPadding mAPadding, @NotNull String str, int i, boolean z, @NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionTransformer");
        Intrinsics.checkNotNullParameter(mAPadding, "padding");
        Intrinsics.checkNotNullParameter(str, "contentDescription");
        Intrinsics.checkNotNullParameter(drawable, AppLifecycleObserver.BACKGROUND);
        this.dimensionTransformer = mADimensionSpecTransformer;
        this.padding = mAPadding;
        this.contentDescription = str;
        this.importantForAccessibility = i;
        this.isFocusable = z;
        this.background = drawable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAContainerConfig copy$default(MAContainerConfig mAContainerConfig, MADimensionSpecTransformer mADimensionSpecTransformer, MAPadding mAPadding, String str, int i, boolean z, Drawable drawable, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mADimensionSpecTransformer = mAContainerConfig.dimensionTransformer;
        }
        if ((i2 & 2) != 0) {
            mAPadding = mAContainerConfig.padding;
        }
        if ((i2 & 4) != 0) {
            str = mAContainerConfig.contentDescription;
        }
        if ((i2 & 8) != 0) {
            i = mAContainerConfig.importantForAccessibility;
        }
        if ((i2 & 16) != 0) {
            z = mAContainerConfig.isFocusable;
        }
        if ((i2 & 32) != 0) {
            drawable = mAContainerConfig.background;
        }
        boolean z2 = z;
        Drawable drawable2 = drawable;
        return mAContainerConfig.copy(mADimensionSpecTransformer, mAPadding, str, i, z2, drawable2);
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> component1() {
        return this.dimensionTransformer;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAPadding getPadding() {
        return this.padding;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getImportantForAccessibility() {
        return this.importantForAccessibility;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsFocusable() {
        return this.isFocusable;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Drawable getBackground() {
        return this.background;
    }

    @NotNull
    public final MAContainerConfig copy(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer, @NotNull MAPadding padding, @NotNull String contentDescription, int importantForAccessibility, boolean isFocusable, @NotNull Drawable background) {
        Intrinsics.checkNotNullParameter(dimensionTransformer, "dimensionTransformer");
        Intrinsics.checkNotNullParameter(padding, "padding");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(background, AppLifecycleObserver.BACKGROUND);
        return new MAContainerConfig(dimensionTransformer, padding, contentDescription, importantForAccessibility, isFocusable, background);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAContainerConfig)) {
            return false;
        }
        MAContainerConfig mAContainerConfig = (MAContainerConfig) other;
        return Intrinsics.areEqual(this.dimensionTransformer, mAContainerConfig.dimensionTransformer) && Intrinsics.areEqual(this.padding, mAContainerConfig.padding) && Intrinsics.areEqual(this.contentDescription, mAContainerConfig.contentDescription) && this.importantForAccessibility == mAContainerConfig.importantForAccessibility && this.isFocusable == mAContainerConfig.isFocusable && Intrinsics.areEqual(this.background, mAContainerConfig.background);
    }

    @NotNull
    public final Drawable getBackground() {
        return this.background;
    }

    @NotNull
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getDimensionTransformer() {
        return this.dimensionTransformer;
    }

    public final int getImportantForAccessibility() {
        return this.importantForAccessibility;
    }

    @NotNull
    public final MAPadding getPadding() {
        return this.padding;
    }

    public int hashCode() {
        return (((((((((this.dimensionTransformer.hashCode() * 31) + this.padding.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + Integer.hashCode(this.importantForAccessibility)) * 31) + Boolean.hashCode(this.isFocusable)) * 31) + this.background.hashCode();
    }

    public final boolean isFocusable() {
        return this.isFocusable;
    }

    @NotNull
    public String toString() {
        return "MAContainerConfig(dimensionTransformer=" + this.dimensionTransformer + ", padding=" + this.padding + ", contentDescription=" + this.contentDescription + ", importantForAccessibility=" + this.importantForAccessibility + ", isFocusable=" + this.isFocusable + ", background=" + this.background + ")";
    }
}
