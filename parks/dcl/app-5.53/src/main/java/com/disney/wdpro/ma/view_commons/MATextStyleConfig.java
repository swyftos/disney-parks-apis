package com.disney.wdpro.ma.view_commons;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MATextStyleConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001cB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textWithAccessibility", "", "textStyle", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig$PaddingConfig;", "paddingConfig", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Integer;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig$PaddingConfig;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTextWithAccessibility", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/lang/Integer;", "getTextStyle", "()Ljava/lang/Integer;", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig$PaddingConfig;", "getPaddingConfig", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig$PaddingConfig;", "PaddingConfig", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class MATextStyleConfig {
    private final PaddingConfig paddingConfig;
    private final Integer textStyle;
    private final TextWithAccessibility textWithAccessibility;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MATextStyleConfig)) {
            return false;
        }
        MATextStyleConfig mATextStyleConfig = (MATextStyleConfig) other;
        return Intrinsics.areEqual(this.textWithAccessibility, mATextStyleConfig.textWithAccessibility) && Intrinsics.areEqual(this.textStyle, mATextStyleConfig.textStyle) && Intrinsics.areEqual(this.paddingConfig, mATextStyleConfig.paddingConfig);
    }

    public int hashCode() {
        int iHashCode = this.textWithAccessibility.hashCode() * 31;
        Integer num = this.textStyle;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        PaddingConfig paddingConfig = this.paddingConfig;
        return iHashCode2 + (paddingConfig != null ? paddingConfig.hashCode() : 0);
    }

    public String toString() {
        return "MATextStyleConfig(textWithAccessibility=" + this.textWithAccessibility + ", textStyle=" + this.textStyle + ", paddingConfig=" + this.paddingConfig + ")";
    }

    public MATextStyleConfig(TextWithAccessibility textWithAccessibility, Integer num, PaddingConfig paddingConfig) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textWithAccessibility");
        this.textWithAccessibility = textWithAccessibility;
        this.textStyle = num;
        this.paddingConfig = paddingConfig;
    }

    public /* synthetic */ MATextStyleConfig(TextWithAccessibility textWithAccessibility, Integer num, PaddingConfig paddingConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : paddingConfig);
    }

    public final TextWithAccessibility getTextWithAccessibility() {
        return this.textWithAccessibility;
    }

    public final Integer getTextStyle() {
        return this.textStyle;
    }

    public final PaddingConfig getPaddingConfig() {
        return this.paddingConfig;
    }

    /* JADX INFO: compiled from: MATextStyleConfig.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig$PaddingConfig;", "", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "dimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "padding", "<init>", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "getDimensionTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "getPadding", "()Lcom/disney/wdpro/ma/view_commons/dimension/MAPadding;", "ma-view-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class PaddingConfig {
        private final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer;
        private final MAPadding padding;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaddingConfig)) {
                return false;
            }
            PaddingConfig paddingConfig = (PaddingConfig) other;
            return Intrinsics.areEqual(this.dimensionTransformer, paddingConfig.dimensionTransformer) && Intrinsics.areEqual(this.padding, paddingConfig.padding);
        }

        public int hashCode() {
            return (this.dimensionTransformer.hashCode() * 31) + this.padding.hashCode();
        }

        public String toString() {
            return "PaddingConfig(dimensionTransformer=" + this.dimensionTransformer + ", padding=" + this.padding + ")";
        }

        public PaddingConfig(MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer, MAPadding padding) {
            Intrinsics.checkNotNullParameter(dimensionTransformer, "dimensionTransformer");
            Intrinsics.checkNotNullParameter(padding, "padding");
            this.dimensionTransformer = dimensionTransformer;
            this.padding = padding;
        }

        public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getDimensionTransformer() {
            return this.dimensionTransformer;
        }

        public final MAPadding getPadding() {
            return this.padding;
        }
    }
}
