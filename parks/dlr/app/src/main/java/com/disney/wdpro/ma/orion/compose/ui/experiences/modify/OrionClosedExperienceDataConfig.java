package com.disney.wdpro.ma.orion.compose.ui.experiences.modify;

import androidx.compose.ui.graphics.k0;
import com.disney.wdpro.ma.orion.compose.OrionExperienceDetailsContentConfiguration;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001!B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionClosedExperienceDataConfig;", "", "detailsContent", "Lcom/disney/wdpro/ma/orion/compose/OrionExperienceDetailsContentConfiguration;", "assetInfo", "Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionClosedExperienceDataConfig$OrionClosedExperienceAssetInfo;", "closedReason", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "clickHandler", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/OrionExperienceDetailsContentConfiguration;Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionClosedExperienceDataConfig$OrionClosedExperienceAssetInfo;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getDetailsContent", "()Lcom/disney/wdpro/ma/orion/compose/OrionExperienceDetailsContentConfiguration;", "getAssetInfo", "()Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionClosedExperienceDataConfig$OrionClosedExperienceAssetInfo;", "getClosedReason", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getClickHandler", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "OrionClosedExperienceAssetInfo", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionClosedExperienceDataConfig {
    public static final int $stable = 8;

    @NotNull
    private final OrionClosedExperienceAssetInfo assetInfo;

    @NotNull
    private final Function0<Unit> clickHandler;

    @NotNull
    private final TextWithAccessibility closedReason;

    @NotNull
    private final OrionExperienceDetailsContentConfiguration detailsContent;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionClosedExperienceDataConfig$OrionClosedExperienceAssetInfo;", "", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetType", "<init>", "(JLcom/disney/wdpro/ma/support/assets/MAAssetType;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-0d7_KjU", "()J", "component1", "component2", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "copy-DxMtmZc", "(JLcom/disney/wdpro/ma/support/assets/MAAssetType;)Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionClosedExperienceDataConfig$OrionClosedExperienceAssetInfo;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getBackgroundColor-0d7_KjU", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getAssetType", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionClosedExperienceAssetInfo {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType assetType;
        private final long backgroundColor;

        public /* synthetic */ OrionClosedExperienceAssetInfo(long j, MAAssetType mAAssetType, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, mAAssetType);
        }

        /* JADX INFO: renamed from: copy-DxMtmZc$default, reason: not valid java name */
        public static /* synthetic */ OrionClosedExperienceAssetInfo m287copyDxMtmZc$default(OrionClosedExperienceAssetInfo orionClosedExperienceAssetInfo, long j, MAAssetType mAAssetType, int i, Object obj) {
            if ((i & 1) != 0) {
                j = orionClosedExperienceAssetInfo.backgroundColor;
            }
            if ((i & 2) != 0) {
                mAAssetType = orionClosedExperienceAssetInfo.assetType;
            }
            return orionClosedExperienceAssetInfo.m289copyDxMtmZc(j, mAAssetType);
        }

        /* JADX INFO: renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
        public final long getBackgroundColor() {
            return this.backgroundColor;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-DxMtmZc, reason: not valid java name */
        public final OrionClosedExperienceAssetInfo m289copyDxMtmZc(long backgroundColor, @NotNull MAAssetType assetType) {
            Intrinsics.checkNotNullParameter(assetType, "assetType");
            return new OrionClosedExperienceAssetInfo(backgroundColor, assetType, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionClosedExperienceAssetInfo)) {
                return false;
            }
            OrionClosedExperienceAssetInfo orionClosedExperienceAssetInfo = (OrionClosedExperienceAssetInfo) other;
            return androidx.compose.ui.graphics.i0.s(this.backgroundColor, orionClosedExperienceAssetInfo.backgroundColor) && Intrinsics.areEqual(this.assetType, orionClosedExperienceAssetInfo.assetType);
        }

        @NotNull
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        /* JADX INFO: renamed from: getBackgroundColor-0d7_KjU, reason: not valid java name */
        public final long m290getBackgroundColor0d7_KjU() {
            return this.backgroundColor;
        }

        public int hashCode() {
            return (androidx.compose.ui.graphics.i0.y(this.backgroundColor) * 31) + this.assetType.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionClosedExperienceAssetInfo(backgroundColor=" + androidx.compose.ui.graphics.i0.z(this.backgroundColor) + ", assetType=" + this.assetType + ")";
        }

        private OrionClosedExperienceAssetInfo(long j, MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
            this.backgroundColor = j;
            this.assetType = mAAssetType;
        }

        public /* synthetic */ OrionClosedExperienceAssetInfo(long j, MAAssetType mAAssetType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? k0.d(4294498815L) : j, mAAssetType, null);
        }
    }

    public OrionClosedExperienceDataConfig(@NotNull OrionExperienceDetailsContentConfiguration orionExperienceDetailsContentConfiguration, @NotNull OrionClosedExperienceAssetInfo orionClosedExperienceAssetInfo, @NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(orionExperienceDetailsContentConfiguration, "detailsContent");
        Intrinsics.checkNotNullParameter(orionClosedExperienceAssetInfo, "assetInfo");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "closedReason");
        Intrinsics.checkNotNullParameter(function0, "clickHandler");
        this.detailsContent = orionExperienceDetailsContentConfiguration;
        this.assetInfo = orionClosedExperienceAssetInfo;
        this.closedReason = textWithAccessibility;
        this.clickHandler = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionClosedExperienceDataConfig copy$default(OrionClosedExperienceDataConfig orionClosedExperienceDataConfig, OrionExperienceDetailsContentConfiguration orionExperienceDetailsContentConfiguration, OrionClosedExperienceAssetInfo orionClosedExperienceAssetInfo, TextWithAccessibility textWithAccessibility, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            orionExperienceDetailsContentConfiguration = orionClosedExperienceDataConfig.detailsContent;
        }
        if ((i & 2) != 0) {
            orionClosedExperienceAssetInfo = orionClosedExperienceDataConfig.assetInfo;
        }
        if ((i & 4) != 0) {
            textWithAccessibility = orionClosedExperienceDataConfig.closedReason;
        }
        if ((i & 8) != 0) {
            function0 = orionClosedExperienceDataConfig.clickHandler;
        }
        return orionClosedExperienceDataConfig.copy(orionExperienceDetailsContentConfiguration, orionClosedExperienceAssetInfo, textWithAccessibility, function0);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final OrionExperienceDetailsContentConfiguration getDetailsContent() {
        return this.detailsContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionClosedExperienceAssetInfo getAssetInfo() {
        return this.assetInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getClosedReason() {
        return this.closedReason;
    }

    @NotNull
    public final Function0<Unit> component4() {
        return this.clickHandler;
    }

    @NotNull
    public final OrionClosedExperienceDataConfig copy(@NotNull OrionExperienceDetailsContentConfiguration detailsContent, @NotNull OrionClosedExperienceAssetInfo assetInfo, @NotNull TextWithAccessibility closedReason, @NotNull Function0<Unit> clickHandler) {
        Intrinsics.checkNotNullParameter(detailsContent, "detailsContent");
        Intrinsics.checkNotNullParameter(assetInfo, "assetInfo");
        Intrinsics.checkNotNullParameter(closedReason, "closedReason");
        Intrinsics.checkNotNullParameter(clickHandler, "clickHandler");
        return new OrionClosedExperienceDataConfig(detailsContent, assetInfo, closedReason, clickHandler);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionClosedExperienceDataConfig)) {
            return false;
        }
        OrionClosedExperienceDataConfig orionClosedExperienceDataConfig = (OrionClosedExperienceDataConfig) other;
        return Intrinsics.areEqual(this.detailsContent, orionClosedExperienceDataConfig.detailsContent) && Intrinsics.areEqual(this.assetInfo, orionClosedExperienceDataConfig.assetInfo) && Intrinsics.areEqual(this.closedReason, orionClosedExperienceDataConfig.closedReason) && Intrinsics.areEqual(this.clickHandler, orionClosedExperienceDataConfig.clickHandler);
    }

    @NotNull
    public final OrionClosedExperienceAssetInfo getAssetInfo() {
        return this.assetInfo;
    }

    @NotNull
    public final Function0<Unit> getClickHandler() {
        return this.clickHandler;
    }

    @NotNull
    public final TextWithAccessibility getClosedReason() {
        return this.closedReason;
    }

    @NotNull
    public final OrionExperienceDetailsContentConfiguration getDetailsContent() {
        return this.detailsContent;
    }

    public int hashCode() {
        return (((((this.detailsContent.hashCode() * 31) + this.assetInfo.hashCode()) * 31) + this.closedReason.hashCode()) * 31) + this.clickHandler.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionClosedExperienceDataConfig(detailsContent=" + this.detailsContent + ", assetInfo=" + this.assetInfo + ", closedReason=" + this.closedReason + ", clickHandler=" + this.clickHandler + ")";
    }
}
