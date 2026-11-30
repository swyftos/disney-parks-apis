package com.disney.wdpro.ma.view_commons;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J0\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "", "textWithAccessibility", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textStyle", "", "paddingConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig$PaddingConfig;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Integer;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig$PaddingConfig;)V", "getTextWithAccessibility", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTextStyle", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPaddingConfig", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig$PaddingConfig;", "component1", "component2", "component3", "copy", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Integer;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig$PaddingConfig;)Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "equals", "", "other", "hashCode", "toString", "", "PaddingConfig", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MATextStyleConfig {

    @Nullable
    private final PaddingConfig paddingConfig;

    @Nullable
    private final Integer textStyle;

    @NotNull
    private final TextWithAccessibility textWithAccessibility;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig$PaddingConfig;", "", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "padding", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;)V", "getDimensionTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "getPadding", "()Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PaddingConfig {

        @NotNull
        private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;

        @NotNull
        private final MAPadding padding;

        public PaddingConfig(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer, @NotNull MAPadding mAPadding) {
            Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "dimensionTransformer");
            Intrinsics.checkNotNullParameter(mAPadding, "padding");
            this.dimensionTransformer = mADimensionSpecTransformer;
            this.padding = mAPadding;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PaddingConfig copy$default(PaddingConfig paddingConfig, MADimensionSpecTransformer mADimensionSpecTransformer, MAPadding mAPadding, int i, Object obj) {
            if ((i & 1) != 0) {
                mADimensionSpecTransformer = paddingConfig.dimensionTransformer;
            }
            if ((i & 2) != 0) {
                mAPadding = paddingConfig.padding;
            }
            return paddingConfig.copy(mADimensionSpecTransformer, mAPadding);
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
        public final PaddingConfig copy(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer, @NotNull MAPadding padding) {
            Intrinsics.checkNotNullParameter(dimensionTransformer, "dimensionTransformer");
            Intrinsics.checkNotNullParameter(padding, "padding");
            return new PaddingConfig(dimensionTransformer, padding);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaddingConfig)) {
                return false;
            }
            PaddingConfig paddingConfig = (PaddingConfig) other;
            return Intrinsics.areEqual(this.dimensionTransformer, paddingConfig.dimensionTransformer) && Intrinsics.areEqual(this.padding, paddingConfig.padding);
        }

        @NotNull
        public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getDimensionTransformer() {
            return this.dimensionTransformer;
        }

        @NotNull
        public final MAPadding getPadding() {
            return this.padding;
        }

        public int hashCode() {
            return (this.dimensionTransformer.hashCode() * 31) + this.padding.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaddingConfig(dimensionTransformer=" + this.dimensionTransformer + ", padding=" + this.padding + ")";
        }
    }

    public MATextStyleConfig(@NotNull TextWithAccessibility textWithAccessibility, @Nullable Integer num, @Nullable PaddingConfig paddingConfig) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        this.textWithAccessibility = textWithAccessibility;
        this.textStyle = num;
        this.paddingConfig = paddingConfig;
    }

    public static /* synthetic */ MATextStyleConfig copy$default(MATextStyleConfig mATextStyleConfig, TextWithAccessibility textWithAccessibility, Integer num, PaddingConfig paddingConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = mATextStyleConfig.textWithAccessibility;
        }
        if ((i & 2) != 0) {
            num = mATextStyleConfig.textStyle;
        }
        if ((i & 4) != 0) {
            paddingConfig = mATextStyleConfig.paddingConfig;
        }
        return mATextStyleConfig.copy(textWithAccessibility, num, paddingConfig);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTextStyle() {
        return this.textStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PaddingConfig getPaddingConfig() {
        return this.paddingConfig;
    }

    @NotNull
    public final MATextStyleConfig copy(@NotNull TextWithAccessibility textWithAccessibility, @Nullable Integer textStyle, @Nullable PaddingConfig paddingConfig) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        return new MATextStyleConfig(textWithAccessibility, textStyle, paddingConfig);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MATextStyleConfig)) {
            return false;
        }
        MATextStyleConfig mATextStyleConfig = (MATextStyleConfig) other;
        return Intrinsics.areEqual(this.textWithAccessibility, mATextStyleConfig.textWithAccessibility) && Intrinsics.areEqual(this.textStyle, mATextStyleConfig.textStyle) && Intrinsics.areEqual(this.paddingConfig, mATextStyleConfig.paddingConfig);
    }

    @Nullable
    public final PaddingConfig getPaddingConfig() {
        return this.paddingConfig;
    }

    @Nullable
    public final Integer getTextStyle() {
        return this.textStyle;
    }

    @NotNull
    public final TextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }

    public int hashCode() {
        int iHashCode = this.textWithAccessibility.hashCode() * 31;
        Integer num = this.textStyle;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        PaddingConfig paddingConfig = this.paddingConfig;
        return iHashCode2 + (paddingConfig != null ? paddingConfig.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MATextStyleConfig(textWithAccessibility=" + this.textWithAccessibility + ", textStyle=" + this.textStyle + ", paddingConfig=" + this.paddingConfig + ")";
    }

    public /* synthetic */ MATextStyleConfig(TextWithAccessibility textWithAccessibility, Integer num, PaddingConfig paddingConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : paddingConfig);
    }
}
