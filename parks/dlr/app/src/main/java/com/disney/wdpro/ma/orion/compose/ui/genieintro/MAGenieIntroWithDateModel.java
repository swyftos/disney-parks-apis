package com.disney.wdpro.ma.orion.compose.ui.genieintro;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u000278B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\t\u0010,\u001a\u00020\rHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010#Jv\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0002\u00100J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#¨\u00069"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel;", "", "heroAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "heroAssetAccessibility", "", "heroAssetPlaceholder", "pullToRefreshAccessibility", "dateSectionModel", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateSelectionSectionModel;", "learnMore", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel$MAGenieIntroLearnMoreModel;", "primaryCTA", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderText", "elapsedLoaderText", "elapsedThresholdSeconds", "", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateSelectionSectionModel;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel$MAGenieIntroLearnMoreModel;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Long;)V", "getHeroAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getHeroAssetAccessibility", "()Ljava/lang/String;", "getHeroAssetPlaceholder", "getPullToRefreshAccessibility", "getDateSectionModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateSelectionSectionModel;", "getLearnMore", "()Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel$MAGenieIntroLearnMoreModel;", "getPrimaryCTA", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLoaderText", "getElapsedLoaderText", "getElapsedThresholdSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroDateSelectionSectionModel;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel$MAGenieIntroLearnMoreModel;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Long;)Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel;", "equals", "", "other", "hashCode", "", "toString", "MAGenieIntroLearnMoreModel", "MAGenieIntroLearnMoreState", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAGenieIntroWithDateModel {
    public static final int $stable = 8;

    @NotNull
    private final MAGenieIntroDateSelectionSectionModel dateSectionModel;

    @Nullable
    private final TextWithAccessibility elapsedLoaderText;

    @Nullable
    private final Long elapsedThresholdSeconds;

    @NotNull
    private final MAAssetType heroAsset;

    @NotNull
    private final String heroAssetAccessibility;

    @NotNull
    private final String heroAssetPlaceholder;

    @NotNull
    private final MAGenieIntroLearnMoreModel learnMore;

    @NotNull
    private final TextWithAccessibility loaderText;

    @NotNull
    private final TextWithAccessibility primaryCTA;

    @NotNull
    private final String pullToRefreshAccessibility;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\u001b\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\fHÆ\u0003JW\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\fHÆ\u0001J\u0013\u0010$\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR#\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel$MAGenieIntroLearnMoreModel;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "collapsed", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel$MAGenieIntroLearnMoreState;", "expanded", "infoCollapsed", "", "informationModel", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroInformationModel;", "linkAction", "Lkotlin/Function2;", "Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/GenieIntroLinkType;", "", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel$MAGenieIntroLearnMoreState;Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel$MAGenieIntroLearnMoreState;ZLcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroInformationModel;Lkotlin/jvm/functions/Function2;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCollapsed", "()Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel$MAGenieIntroLearnMoreState;", "getExpanded", "getInfoCollapsed", "()Z", "getInformationModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroInformationModel;", "getLinkAction", "()Lkotlin/jvm/functions/Function2;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAGenieIntroLearnMoreModel {
        public static final int $stable = 8;

        @NotNull
        private final MAGenieIntroLearnMoreState collapsed;

        @NotNull
        private final MAGenieIntroLearnMoreState expanded;
        private final boolean infoCollapsed;

        @NotNull
        private final MAGenieIntroInformationModel informationModel;

        @NotNull
        private final Function2<GenieIntroLinkType, String, Unit> linkAction;

        @NotNull
        private final TextWithAccessibility text;

        /* JADX WARN: Multi-variable type inference failed */
        public MAGenieIntroLearnMoreModel(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAGenieIntroLearnMoreState mAGenieIntroLearnMoreState, @NotNull MAGenieIntroLearnMoreState mAGenieIntroLearnMoreState2, boolean z, @NotNull MAGenieIntroInformationModel mAGenieIntroInformationModel, @NotNull Function2<? super GenieIntroLinkType, ? super String, Unit> function2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(mAGenieIntroLearnMoreState, "collapsed");
            Intrinsics.checkNotNullParameter(mAGenieIntroLearnMoreState2, "expanded");
            Intrinsics.checkNotNullParameter(mAGenieIntroInformationModel, "informationModel");
            Intrinsics.checkNotNullParameter(function2, "linkAction");
            this.text = textWithAccessibility;
            this.collapsed = mAGenieIntroLearnMoreState;
            this.expanded = mAGenieIntroLearnMoreState2;
            this.infoCollapsed = z;
            this.informationModel = mAGenieIntroInformationModel;
            this.linkAction = function2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MAGenieIntroLearnMoreModel copy$default(MAGenieIntroLearnMoreModel mAGenieIntroLearnMoreModel, TextWithAccessibility textWithAccessibility, MAGenieIntroLearnMoreState mAGenieIntroLearnMoreState, MAGenieIntroLearnMoreState mAGenieIntroLearnMoreState2, boolean z, MAGenieIntroInformationModel mAGenieIntroInformationModel, Function2 function2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = mAGenieIntroLearnMoreModel.text;
            }
            if ((i & 2) != 0) {
                mAGenieIntroLearnMoreState = mAGenieIntroLearnMoreModel.collapsed;
            }
            if ((i & 4) != 0) {
                mAGenieIntroLearnMoreState2 = mAGenieIntroLearnMoreModel.expanded;
            }
            if ((i & 8) != 0) {
                z = mAGenieIntroLearnMoreModel.infoCollapsed;
            }
            if ((i & 16) != 0) {
                mAGenieIntroInformationModel = mAGenieIntroLearnMoreModel.informationModel;
            }
            if ((i & 32) != 0) {
                function2 = mAGenieIntroLearnMoreModel.linkAction;
            }
            MAGenieIntroInformationModel mAGenieIntroInformationModel2 = mAGenieIntroInformationModel;
            Function2 function3 = function2;
            return mAGenieIntroLearnMoreModel.copy(textWithAccessibility, mAGenieIntroLearnMoreState, mAGenieIntroLearnMoreState2, z, mAGenieIntroInformationModel2, function3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAGenieIntroLearnMoreState getCollapsed() {
            return this.collapsed;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAGenieIntroLearnMoreState getExpanded() {
            return this.expanded;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getInfoCollapsed() {
            return this.infoCollapsed;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MAGenieIntroInformationModel getInformationModel() {
            return this.informationModel;
        }

        @NotNull
        public final Function2<GenieIntroLinkType, String, Unit> component6() {
            return this.linkAction;
        }

        @NotNull
        public final MAGenieIntroLearnMoreModel copy(@NotNull TextWithAccessibility text, @NotNull MAGenieIntroLearnMoreState collapsed, @NotNull MAGenieIntroLearnMoreState expanded, boolean infoCollapsed, @NotNull MAGenieIntroInformationModel informationModel, @NotNull Function2<? super GenieIntroLinkType, ? super String, Unit> linkAction) {
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(collapsed, "collapsed");
            Intrinsics.checkNotNullParameter(expanded, "expanded");
            Intrinsics.checkNotNullParameter(informationModel, "informationModel");
            Intrinsics.checkNotNullParameter(linkAction, "linkAction");
            return new MAGenieIntroLearnMoreModel(text, collapsed, expanded, infoCollapsed, informationModel, linkAction);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAGenieIntroLearnMoreModel)) {
                return false;
            }
            MAGenieIntroLearnMoreModel mAGenieIntroLearnMoreModel = (MAGenieIntroLearnMoreModel) other;
            return Intrinsics.areEqual(this.text, mAGenieIntroLearnMoreModel.text) && Intrinsics.areEqual(this.collapsed, mAGenieIntroLearnMoreModel.collapsed) && Intrinsics.areEqual(this.expanded, mAGenieIntroLearnMoreModel.expanded) && this.infoCollapsed == mAGenieIntroLearnMoreModel.infoCollapsed && Intrinsics.areEqual(this.informationModel, mAGenieIntroLearnMoreModel.informationModel) && Intrinsics.areEqual(this.linkAction, mAGenieIntroLearnMoreModel.linkAction);
        }

        @NotNull
        public final MAGenieIntroLearnMoreState getCollapsed() {
            return this.collapsed;
        }

        @NotNull
        public final MAGenieIntroLearnMoreState getExpanded() {
            return this.expanded;
        }

        public final boolean getInfoCollapsed() {
            return this.infoCollapsed;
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
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return (((((((((this.text.hashCode() * 31) + this.collapsed.hashCode()) * 31) + this.expanded.hashCode()) * 31) + Boolean.hashCode(this.infoCollapsed)) * 31) + this.informationModel.hashCode()) * 31) + this.linkAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "MAGenieIntroLearnMoreModel(text=" + this.text + ", collapsed=" + this.collapsed + ", expanded=" + this.expanded + ", infoCollapsed=" + this.infoCollapsed + ", informationModel=" + this.informationModel + ", linkAction=" + this.linkAction + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/genieintro/MAGenieIntroWithDateModel$MAGenieIntroLearnMoreState;", "", "asset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;)V", "getAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDescription", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAGenieIntroLearnMoreState {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType asset;

        @Nullable
        private final String description;

        public MAGenieIntroLearnMoreState(@NotNull MAAssetType mAAssetType, @Nullable String str) {
            Intrinsics.checkNotNullParameter(mAAssetType, "asset");
            this.asset = mAAssetType;
            this.description = str;
        }

        public static /* synthetic */ MAGenieIntroLearnMoreState copy$default(MAGenieIntroLearnMoreState mAGenieIntroLearnMoreState, MAAssetType mAAssetType, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = mAGenieIntroLearnMoreState.asset;
            }
            if ((i & 2) != 0) {
                str = mAGenieIntroLearnMoreState.description;
            }
            return mAGenieIntroLearnMoreState.copy(mAAssetType, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final MAGenieIntroLearnMoreState copy(@NotNull MAAssetType asset, @Nullable String description) {
            Intrinsics.checkNotNullParameter(asset, "asset");
            return new MAGenieIntroLearnMoreState(asset, description);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAGenieIntroLearnMoreState)) {
                return false;
            }
            MAGenieIntroLearnMoreState mAGenieIntroLearnMoreState = (MAGenieIntroLearnMoreState) other;
            return Intrinsics.areEqual(this.asset, mAGenieIntroLearnMoreState.asset) && Intrinsics.areEqual(this.description, mAGenieIntroLearnMoreState.description);
        }

        @NotNull
        public final MAAssetType getAsset() {
            return this.asset;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        public int hashCode() {
            int iHashCode = this.asset.hashCode() * 31;
            String str = this.description;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "MAGenieIntroLearnMoreState(asset=" + this.asset + ", description=" + this.description + ")";
        }
    }

    public MAGenieIntroWithDateModel(@NotNull MAAssetType mAAssetType, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModel, @NotNull MAGenieIntroLearnMoreModel mAGenieIntroLearnMoreModel, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable TextWithAccessibility textWithAccessibility3, @Nullable Long l) {
        Intrinsics.checkNotNullParameter(mAAssetType, "heroAsset");
        Intrinsics.checkNotNullParameter(str, "heroAssetAccessibility");
        Intrinsics.checkNotNullParameter(str2, "heroAssetPlaceholder");
        Intrinsics.checkNotNullParameter(str3, "pullToRefreshAccessibility");
        Intrinsics.checkNotNullParameter(mAGenieIntroDateSelectionSectionModel, "dateSectionModel");
        Intrinsics.checkNotNullParameter(mAGenieIntroLearnMoreModel, "learnMore");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "primaryCTA");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "loaderText");
        this.heroAsset = mAAssetType;
        this.heroAssetAccessibility = str;
        this.heroAssetPlaceholder = str2;
        this.pullToRefreshAccessibility = str3;
        this.dateSectionModel = mAGenieIntroDateSelectionSectionModel;
        this.learnMore = mAGenieIntroLearnMoreModel;
        this.primaryCTA = textWithAccessibility;
        this.loaderText = textWithAccessibility2;
        this.elapsedLoaderText = textWithAccessibility3;
        this.elapsedThresholdSeconds = l;
    }

    public static /* synthetic */ MAGenieIntroWithDateModel copy$default(MAGenieIntroWithDateModel mAGenieIntroWithDateModel, MAAssetType mAAssetType, String str, String str2, String str3, MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModel, MAGenieIntroLearnMoreModel mAGenieIntroLearnMoreModel, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            mAAssetType = mAGenieIntroWithDateModel.heroAsset;
        }
        if ((i & 2) != 0) {
            str = mAGenieIntroWithDateModel.heroAssetAccessibility;
        }
        if ((i & 4) != 0) {
            str2 = mAGenieIntroWithDateModel.heroAssetPlaceholder;
        }
        if ((i & 8) != 0) {
            str3 = mAGenieIntroWithDateModel.pullToRefreshAccessibility;
        }
        if ((i & 16) != 0) {
            mAGenieIntroDateSelectionSectionModel = mAGenieIntroWithDateModel.dateSectionModel;
        }
        if ((i & 32) != 0) {
            mAGenieIntroLearnMoreModel = mAGenieIntroWithDateModel.learnMore;
        }
        if ((i & 64) != 0) {
            textWithAccessibility = mAGenieIntroWithDateModel.primaryCTA;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            textWithAccessibility2 = mAGenieIntroWithDateModel.loaderText;
        }
        if ((i & 256) != 0) {
            textWithAccessibility3 = mAGenieIntroWithDateModel.elapsedLoaderText;
        }
        if ((i & 512) != 0) {
            l = mAGenieIntroWithDateModel.elapsedThresholdSeconds;
        }
        TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
        Long l2 = l;
        TextWithAccessibility textWithAccessibility5 = textWithAccessibility;
        TextWithAccessibility textWithAccessibility6 = textWithAccessibility2;
        MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModel2 = mAGenieIntroDateSelectionSectionModel;
        MAGenieIntroLearnMoreModel mAGenieIntroLearnMoreModel2 = mAGenieIntroLearnMoreModel;
        return mAGenieIntroWithDateModel.copy(mAAssetType, str, str2, str3, mAGenieIntroDateSelectionSectionModel2, mAGenieIntroLearnMoreModel2, textWithAccessibility5, textWithAccessibility6, textWithAccessibility4, l2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAAssetType getHeroAsset() {
        return this.heroAsset;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getElapsedThresholdSeconds() {
        return this.elapsedThresholdSeconds;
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
    public final String getPullToRefreshAccessibility() {
        return this.pullToRefreshAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MAGenieIntroDateSelectionSectionModel getDateSectionModel() {
        return this.dateSectionModel;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final MAGenieIntroLearnMoreModel getLearnMore() {
        return this.learnMore;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getPrimaryCTA() {
        return this.primaryCTA;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final TextWithAccessibility getLoaderText() {
        return this.loaderText;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextWithAccessibility getElapsedLoaderText() {
        return this.elapsedLoaderText;
    }

    @NotNull
    public final MAGenieIntroWithDateModel copy(@NotNull MAAssetType heroAsset, @NotNull String heroAssetAccessibility, @NotNull String heroAssetPlaceholder, @NotNull String pullToRefreshAccessibility, @NotNull MAGenieIntroDateSelectionSectionModel dateSectionModel, @NotNull MAGenieIntroLearnMoreModel learnMore, @NotNull TextWithAccessibility primaryCTA, @NotNull TextWithAccessibility loaderText, @Nullable TextWithAccessibility elapsedLoaderText, @Nullable Long elapsedThresholdSeconds) {
        Intrinsics.checkNotNullParameter(heroAsset, "heroAsset");
        Intrinsics.checkNotNullParameter(heroAssetAccessibility, "heroAssetAccessibility");
        Intrinsics.checkNotNullParameter(heroAssetPlaceholder, "heroAssetPlaceholder");
        Intrinsics.checkNotNullParameter(pullToRefreshAccessibility, "pullToRefreshAccessibility");
        Intrinsics.checkNotNullParameter(dateSectionModel, "dateSectionModel");
        Intrinsics.checkNotNullParameter(learnMore, "learnMore");
        Intrinsics.checkNotNullParameter(primaryCTA, "primaryCTA");
        Intrinsics.checkNotNullParameter(loaderText, "loaderText");
        return new MAGenieIntroWithDateModel(heroAsset, heroAssetAccessibility, heroAssetPlaceholder, pullToRefreshAccessibility, dateSectionModel, learnMore, primaryCTA, loaderText, elapsedLoaderText, elapsedThresholdSeconds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAGenieIntroWithDateModel)) {
            return false;
        }
        MAGenieIntroWithDateModel mAGenieIntroWithDateModel = (MAGenieIntroWithDateModel) other;
        return Intrinsics.areEqual(this.heroAsset, mAGenieIntroWithDateModel.heroAsset) && Intrinsics.areEqual(this.heroAssetAccessibility, mAGenieIntroWithDateModel.heroAssetAccessibility) && Intrinsics.areEqual(this.heroAssetPlaceholder, mAGenieIntroWithDateModel.heroAssetPlaceholder) && Intrinsics.areEqual(this.pullToRefreshAccessibility, mAGenieIntroWithDateModel.pullToRefreshAccessibility) && Intrinsics.areEqual(this.dateSectionModel, mAGenieIntroWithDateModel.dateSectionModel) && Intrinsics.areEqual(this.learnMore, mAGenieIntroWithDateModel.learnMore) && Intrinsics.areEqual(this.primaryCTA, mAGenieIntroWithDateModel.primaryCTA) && Intrinsics.areEqual(this.loaderText, mAGenieIntroWithDateModel.loaderText) && Intrinsics.areEqual(this.elapsedLoaderText, mAGenieIntroWithDateModel.elapsedLoaderText) && Intrinsics.areEqual(this.elapsedThresholdSeconds, mAGenieIntroWithDateModel.elapsedThresholdSeconds);
    }

    @NotNull
    public final MAGenieIntroDateSelectionSectionModel getDateSectionModel() {
        return this.dateSectionModel;
    }

    @Nullable
    public final TextWithAccessibility getElapsedLoaderText() {
        return this.elapsedLoaderText;
    }

    @Nullable
    public final Long getElapsedThresholdSeconds() {
        return this.elapsedThresholdSeconds;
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
    public final MAGenieIntroLearnMoreModel getLearnMore() {
        return this.learnMore;
    }

    @NotNull
    public final TextWithAccessibility getLoaderText() {
        return this.loaderText;
    }

    @NotNull
    public final TextWithAccessibility getPrimaryCTA() {
        return this.primaryCTA;
    }

    @NotNull
    public final String getPullToRefreshAccessibility() {
        return this.pullToRefreshAccessibility;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.heroAsset.hashCode() * 31) + this.heroAssetAccessibility.hashCode()) * 31) + this.heroAssetPlaceholder.hashCode()) * 31) + this.pullToRefreshAccessibility.hashCode()) * 31) + this.dateSectionModel.hashCode()) * 31) + this.learnMore.hashCode()) * 31) + this.primaryCTA.hashCode()) * 31) + this.loaderText.hashCode()) * 31;
        TextWithAccessibility textWithAccessibility = this.elapsedLoaderText;
        int iHashCode2 = (iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31;
        Long l = this.elapsedThresholdSeconds;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MAGenieIntroWithDateModel(heroAsset=" + this.heroAsset + ", heroAssetAccessibility=" + this.heroAssetAccessibility + ", heroAssetPlaceholder=" + this.heroAssetPlaceholder + ", pullToRefreshAccessibility=" + this.pullToRefreshAccessibility + ", dateSectionModel=" + this.dateSectionModel + ", learnMore=" + this.learnMore + ", primaryCTA=" + this.primaryCTA + ", loaderText=" + this.loaderText + ", elapsedLoaderText=" + this.elapsedLoaderText + ", elapsedThresholdSeconds=" + this.elapsedThresholdSeconds + ")";
    }

    public /* synthetic */ MAGenieIntroWithDateModel(MAAssetType mAAssetType, String str, String str2, String str3, MAGenieIntroDateSelectionSectionModel mAGenieIntroDateSelectionSectionModel, MAGenieIntroLearnMoreModel mAGenieIntroLearnMoreModel, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mAAssetType, str, str2, str3, mAGenieIntroDateSelectionSectionModel, mAGenieIntroLearnMoreModel, textWithAccessibility, textWithAccessibility2, (i & 256) != 0 ? null : textWithAccessibility3, (i & 512) != 0 ? null : l);
    }
}
