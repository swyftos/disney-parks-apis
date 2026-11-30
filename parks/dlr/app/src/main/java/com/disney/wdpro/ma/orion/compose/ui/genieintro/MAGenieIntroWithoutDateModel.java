package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\n\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\u001b\u0010$\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\nHÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003J\t\u0010&\u001a\u00020\u0010HÆ\u0003Ja\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R#\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006."}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithoutDateModel;", "", "heroAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "heroAssetAccessibility", "", "heroAssetPlaceholder", "informationModel", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroInformationModel;", "linkAction", "Lkotlin/Function2;", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/GenieIntroLinkType;", "", "primaryCTA", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "primaryCTAStateColors", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroInformationModel;Lkotlin/jvm/functions/Function2;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors;)V", "getHeroAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getHeroAssetAccessibility", "()Ljava/lang/String;", "getHeroAssetPlaceholder", "getInformationModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroInformationModel;", "getLinkAction", "()Lkotlin/jvm/functions/Function2;", "getPrimaryCTA", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getPrimaryCTAStateColors", "()Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/PrimaryCTAStateColors;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAGenieIntroWithoutDateModel {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetType heroAsset;

    @NotNull
    private final String heroAssetAccessibility;

    @NotNull
    private final String heroAssetPlaceholder;

    @NotNull
    private final MAGenieIntroInformationModel informationModel;

    @NotNull
    private final Function2<GenieIntroLinkType, String, Unit> linkAction;

    @NotNull
    private final TextWithAccessibility primaryCTA;

    @NotNull
    private final PrimaryCTAStateColors primaryCTAStateColors;

    /* JADX WARN: Multi-variable type inference failed */
    public MAGenieIntroWithoutDateModel(@NotNull MAAssetType mAAssetType, @NotNull String str, @NotNull String str2, @NotNull MAGenieIntroInformationModel mAGenieIntroInformationModel, @NotNull Function2<? super GenieIntroLinkType, ? super String, Unit> function2, @NotNull TextWithAccessibility textWithAccessibility, @NotNull PrimaryCTAStateColors primaryCTAStateColors) {
        Intrinsics.checkNotNullParameter(mAAssetType, "heroAsset");
        Intrinsics.checkNotNullParameter(str, "heroAssetAccessibility");
        Intrinsics.checkNotNullParameter(str2, "heroAssetPlaceholder");
        Intrinsics.checkNotNullParameter(mAGenieIntroInformationModel, "informationModel");
        Intrinsics.checkNotNullParameter(function2, "linkAction");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "primaryCTA");
        Intrinsics.checkNotNullParameter(primaryCTAStateColors, "primaryCTAStateColors");
        this.heroAsset = mAAssetType;
        this.heroAssetAccessibility = str;
        this.heroAssetPlaceholder = str2;
        this.informationModel = mAGenieIntroInformationModel;
        this.linkAction = function2;
        this.primaryCTA = textWithAccessibility;
        this.primaryCTAStateColors = primaryCTAStateColors;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAGenieIntroWithoutDateModel copy$default(MAGenieIntroWithoutDateModel mAGenieIntroWithoutDateModel, MAAssetType mAAssetType, String str, String str2, MAGenieIntroInformationModel mAGenieIntroInformationModel, Function2 function2, TextWithAccessibility textWithAccessibility, PrimaryCTAStateColors primaryCTAStateColors, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = mAGenieIntroWithoutDateModel.heroAsset;
        }
        if ((i & 2) != 0) {
            str = mAGenieIntroWithoutDateModel.heroAssetAccessibility;
        }
        if ((i & 4) != 0) {
            str2 = mAGenieIntroWithoutDateModel.heroAssetPlaceholder;
        }
        if ((i & 8) != 0) {
            mAGenieIntroInformationModel = mAGenieIntroWithoutDateModel.informationModel;
        }
        if ((i & 16) != 0) {
            function2 = mAGenieIntroWithoutDateModel.linkAction;
        }
        if ((i & 32) != 0) {
            textWithAccessibility = mAGenieIntroWithoutDateModel.primaryCTA;
        }
        if ((i & 64) != 0) {
            primaryCTAStateColors = mAGenieIntroWithoutDateModel.primaryCTAStateColors;
        }
        TextWithAccessibility textWithAccessibility2 = textWithAccessibility;
        PrimaryCTAStateColors primaryCTAStateColors2 = primaryCTAStateColors;
        Function2 function3 = function2;
        String str3 = str2;
        return mAGenieIntroWithoutDateModel.copy(mAAssetType, str, str3, mAGenieIntroInformationModel, function3, textWithAccessibility2, primaryCTAStateColors2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getHeroAsset() {
        return this.heroAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHeroAssetAccessibility() {
        return this.heroAssetAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeroAssetPlaceholder() {
        return this.heroAssetPlaceholder;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAGenieIntroInformationModel getInformationModel() {
        return this.informationModel;
    }

    @NotNull
    public final Function2<GenieIntroLinkType, String, Unit> component5() {
        return this.linkAction;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getPrimaryCTA() {
        return this.primaryCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PrimaryCTAStateColors getPrimaryCTAStateColors() {
        return this.primaryCTAStateColors;
    }

    @NotNull
    public final MAGenieIntroWithoutDateModel copy(@NotNull MAAssetType heroAsset, @NotNull String heroAssetAccessibility, @NotNull String heroAssetPlaceholder, @NotNull MAGenieIntroInformationModel informationModel, @NotNull Function2<? super GenieIntroLinkType, ? super String, Unit> linkAction, @NotNull TextWithAccessibility primaryCTA, @NotNull PrimaryCTAStateColors primaryCTAStateColors) {
        Intrinsics.checkNotNullParameter(heroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(heroAssetAccessibility, "heroAssetAccessibility");
        Intrinsics.checkNotNullParameter(heroAssetPlaceholder, "heroAssetPlaceholder");
        Intrinsics.checkNotNullParameter(informationModel, "informationModel");
        Intrinsics.checkNotNullParameter(linkAction, "linkAction");
        Intrinsics.checkNotNullParameter(primaryCTA, "primaryCTA");
        Intrinsics.checkNotNullParameter(primaryCTAStateColors, "primaryCTAStateColors");
        return new MAGenieIntroWithoutDateModel(heroAsset, heroAssetAccessibility, heroAssetPlaceholder, informationModel, linkAction, primaryCTA, primaryCTAStateColors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAGenieIntroWithoutDateModel)) {
            return false;
        }
        MAGenieIntroWithoutDateModel mAGenieIntroWithoutDateModel = (MAGenieIntroWithoutDateModel) other;
        return Intrinsics.areEqual(this.heroAsset, mAGenieIntroWithoutDateModel.heroAsset) && Intrinsics.areEqual(this.heroAssetAccessibility, mAGenieIntroWithoutDateModel.heroAssetAccessibility) && Intrinsics.areEqual(this.heroAssetPlaceholder, mAGenieIntroWithoutDateModel.heroAssetPlaceholder) && Intrinsics.areEqual(this.informationModel, mAGenieIntroWithoutDateModel.informationModel) && Intrinsics.areEqual(this.linkAction, mAGenieIntroWithoutDateModel.linkAction) && Intrinsics.areEqual(this.primaryCTA, mAGenieIntroWithoutDateModel.primaryCTA) && Intrinsics.areEqual(this.primaryCTAStateColors, mAGenieIntroWithoutDateModel.primaryCTAStateColors);
    }

    @NotNull
    public final MAAssetType getHeroAsset() {
        return this.heroAsset;
    }

    @NotNull
    public final String getHeroAssetAccessibility() {
        return this.heroAssetAccessibility;
    }

    @NotNull
    public final String getHeroAssetPlaceholder() {
        return this.heroAssetPlaceholder;
    }

    @NotNull
    public final MAGenieIntroInformationModel getInformationModel() {
        return this.informationModel;
    }

    @NotNull
    public final Function2<GenieIntroLinkType, String, Unit> getLinkAction() {
        return this.linkAction;
    }

    @NotNull
    public final TextWithAccessibility getPrimaryCTA() {
        return this.primaryCTA;
    }

    @NotNull
    public final PrimaryCTAStateColors getPrimaryCTAStateColors() {
        return this.primaryCTAStateColors;
    }

    public int hashCode() {
        return (((((((((((this.heroAsset.hashCode() * 31) + this.heroAssetAccessibility.hashCode()) * 31) + this.heroAssetPlaceholder.hashCode()) * 31) + this.informationModel.hashCode()) * 31) + this.linkAction.hashCode()) * 31) + this.primaryCTA.hashCode()) * 31) + this.primaryCTAStateColors.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAGenieIntroWithoutDateModel(heroAsset=" + this.heroAsset + ", heroAssetAccessibility=" + this.heroAssetAccessibility + ", heroAssetPlaceholder=" + this.heroAssetPlaceholder + ", informationModel=" + this.informationModel + ", linkAction=" + this.linkAction + ", primaryCTA=" + this.primaryCTA + ", primaryCTAStateColors=" + this.primaryCTAStateColors + ")";
    }
}
