package com.disney.wdpro.recommender.ui.itinerary.model;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent;", "", "<init>", "()V", "reminders", "", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard;", "getReminders", "()Ljava/util/List;", "GpPurchaseReminderCard", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderDayOfGpPurchaseReminderSection;", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPreArrivalGpPurchaseReminderSection;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public abstract class RecommenderGpPurchaseReminderSectionContent {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u000389:Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u001a\u0010\u000e\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\rHÆ\u0003J\u001d\u0010.\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u000fHÆ\u0003J\t\u0010/\u001a\u00020\u0014HÆ\u0003J\u007f\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0014HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u000207HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R%\u0010\u000e\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006;"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard;", "", "cardTypeContent", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard$CardTypeContent;", "helperHeader", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "menu", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard$CardMenu;", "title", "description", "thumbnail", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "cta", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard$CtaContent;", "analyticsTrackAction", "Lkotlin/Function2;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "", "analyticsArguments", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpReminderAnalyticsArguments;", "<init>", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard$CardTypeContent;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard$CardMenu;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard$CtaContent;Lkotlin/jvm/functions/Function2;Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpReminderAnalyticsArguments;)V", "getCardTypeContent", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard$CardTypeContent;", "getHelperHeader", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMenu", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard$CardMenu;", "getTitle", "getDescription", "getThumbnail", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getCta", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard$CtaContent;", "getAnalyticsTrackAction", "()Lkotlin/jvm/functions/Function2;", "getAnalyticsArguments", "()Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpReminderAnalyticsArguments;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "CardMenu", "CardTypeContent", "CtaContent", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class GpPurchaseReminderCard {
        public static final int $stable = 8;

        @NotNull
        private final RecommenderGpReminderAnalyticsArguments analyticsArguments;

        @NotNull
        private final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTrackAction;

        @Nullable
        private final CardTypeContent cardTypeContent;

        @Nullable
        private final CtaContent cta;

        @Nullable
        private final TextWithAccessibility description;

        @Nullable
        private final TextWithAccessibility helperHeader;

        @NotNull
        private final CardMenu menu;

        @NotNull
        private final MAAssetType thumbnail;

        @NotNull
        private final TextWithAccessibility title;

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard$CardMenu;", "", "menuIconAccessibility", "", "removeAction", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getMenuIconAccessibility", "()Ljava/lang/String;", "getRemoveAction", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* data */ class CardMenu {
            public static final int $stable = 0;

            @NotNull
            private final String menuIconAccessibility;

            @NotNull
            private final Function0<Unit> removeAction;

            public CardMenu(@NotNull String str, @NotNull Function0<Unit> function0) {
                Intrinsics.checkNotNullParameter(str, "menuIconAccessibility");
                Intrinsics.checkNotNullParameter(function0, "removeAction");
                this.menuIconAccessibility = str;
                this.removeAction = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CardMenu copy$default(CardMenu cardMenu, String str, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = cardMenu.menuIconAccessibility;
                }
                if ((i & 2) != 0) {
                    function0 = cardMenu.removeAction;
                }
                return cardMenu.copy(str, function0);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMenuIconAccessibility() {
                return this.menuIconAccessibility;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.removeAction;
            }

            @NotNull
            public final CardMenu copy(@NotNull String menuIconAccessibility, @NotNull Function0<Unit> removeAction) {
                Intrinsics.checkNotNullParameter(menuIconAccessibility, "menuIconAccessibility");
                Intrinsics.checkNotNullParameter(removeAction, "removeAction");
                return new CardMenu(menuIconAccessibility, removeAction);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CardMenu)) {
                    return false;
                }
                CardMenu cardMenu = (CardMenu) other;
                return Intrinsics.areEqual(this.menuIconAccessibility, cardMenu.menuIconAccessibility) && Intrinsics.areEqual(this.removeAction, cardMenu.removeAction);
            }

            @NotNull
            public final String getMenuIconAccessibility() {
                return this.menuIconAccessibility;
            }

            @NotNull
            public final Function0<Unit> getRemoveAction() {
                return this.removeAction;
            }

            public int hashCode() {
                return (this.menuIconAccessibility.hashCode() * 31) + this.removeAction.hashCode();
            }

            @NotNull
            public String toString() {
                return "CardMenu(menuIconAccessibility=" + this.menuIconAccessibility + ", removeAction=" + this.removeAction + ")";
            }
        }

        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard$CardTypeContent;", "", "icon", "", "label", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getIcon", "()Ljava/lang/String;", "getLabel", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* data */ class CardTypeContent {
            public static final int $stable = 8;

            @NotNull
            private final String icon;

            @NotNull
            private final TextWithAccessibility label;

            public CardTypeContent(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility) {
                Intrinsics.checkNotNullParameter(str, "icon");
                Intrinsics.checkNotNullParameter(textWithAccessibility, "label");
                this.icon = str;
                this.label = textWithAccessibility;
            }

            public static /* synthetic */ CardTypeContent copy$default(CardTypeContent cardTypeContent, String str, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = cardTypeContent.icon;
                }
                if ((i & 2) != 0) {
                    textWithAccessibility = cardTypeContent.label;
                }
                return cardTypeContent.copy(str, textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getIcon() {
                return this.icon;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final TextWithAccessibility getLabel() {
                return this.label;
            }

            @NotNull
            public final CardTypeContent copy(@NotNull String icon, @NotNull TextWithAccessibility label) {
                Intrinsics.checkNotNullParameter(icon, "icon");
                Intrinsics.checkNotNullParameter(label, "label");
                return new CardTypeContent(icon, label);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CardTypeContent)) {
                    return false;
                }
                CardTypeContent cardTypeContent = (CardTypeContent) other;
                return Intrinsics.areEqual(this.icon, cardTypeContent.icon) && Intrinsics.areEqual(this.label, cardTypeContent.label);
            }

            @NotNull
            public final String getIcon() {
                return this.icon;
            }

            @NotNull
            public final TextWithAccessibility getLabel() {
                return this.label;
            }

            public int hashCode() {
                return (this.icon.hashCode() * 31) + this.label.hashCode();
            }

            @NotNull
            public String toString() {
                return "CardTypeContent(icon=" + this.icon + ", label=" + this.label + ")";
            }
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard$CtaContent;", "", "label", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "action", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getLabel", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAction", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* data */ class CtaContent {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> action;

            @NotNull
            private final TextWithAccessibility label;

            public CtaContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> function0) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, "label");
                Intrinsics.checkNotNullParameter(function0, "action");
                this.label = textWithAccessibility;
                this.action = function0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CtaContent copy$default(CtaContent ctaContent, TextWithAccessibility textWithAccessibility, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = ctaContent.label;
                }
                if ((i & 2) != 0) {
                    function0 = ctaContent.action;
                }
                return ctaContent.copy(textWithAccessibility, function0);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getLabel() {
                return this.label;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.action;
            }

            @NotNull
            public final CtaContent copy(@NotNull TextWithAccessibility label, @NotNull Function0<Unit> action) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(action, "action");
                return new CtaContent(label, action);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CtaContent)) {
                    return false;
                }
                CtaContent ctaContent = (CtaContent) other;
                return Intrinsics.areEqual(this.label, ctaContent.label) && Intrinsics.areEqual(this.action, ctaContent.action);
            }

            @NotNull
            public final Function0<Unit> getAction() {
                return this.action;
            }

            @NotNull
            public final TextWithAccessibility getLabel() {
                return this.label;
            }

            public int hashCode() {
                return (this.label.hashCode() * 31) + this.action.hashCode();
            }

            @NotNull
            public String toString() {
                return "CtaContent(label=" + this.label + ", action=" + this.action + ")";
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public GpPurchaseReminderCard(@Nullable CardTypeContent cardTypeContent, @Nullable TextWithAccessibility textWithAccessibility, @NotNull CardMenu cardMenu, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable TextWithAccessibility textWithAccessibility3, @NotNull MAAssetType mAAssetType, @Nullable CtaContent ctaContent, @NotNull Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> function2, @NotNull RecommenderGpReminderAnalyticsArguments recommenderGpReminderAnalyticsArguments) {
            Intrinsics.checkNotNullParameter(cardMenu, "menu");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "title");
            Intrinsics.checkNotNullParameter(mAAssetType, "thumbnail");
            Intrinsics.checkNotNullParameter(function2, "analyticsTrackAction");
            Intrinsics.checkNotNullParameter(recommenderGpReminderAnalyticsArguments, "analyticsArguments");
            this.cardTypeContent = cardTypeContent;
            this.helperHeader = textWithAccessibility;
            this.menu = cardMenu;
            this.title = textWithAccessibility2;
            this.description = textWithAccessibility3;
            this.thumbnail = mAAssetType;
            this.cta = ctaContent;
            this.analyticsTrackAction = function2;
            this.analyticsArguments = recommenderGpReminderAnalyticsArguments;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GpPurchaseReminderCard copy$default(GpPurchaseReminderCard gpPurchaseReminderCard, CardTypeContent cardTypeContent, TextWithAccessibility textWithAccessibility, CardMenu cardMenu, TextWithAccessibility textWithAccessibility2, TextWithAccessibility textWithAccessibility3, MAAssetType mAAssetType, CtaContent ctaContent, Function2 function2, RecommenderGpReminderAnalyticsArguments recommenderGpReminderAnalyticsArguments, int i, Object obj) {
            if ((i & 1) != 0) {
                cardTypeContent = gpPurchaseReminderCard.cardTypeContent;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = gpPurchaseReminderCard.helperHeader;
            }
            if ((i & 4) != 0) {
                cardMenu = gpPurchaseReminderCard.menu;
            }
            if ((i & 8) != 0) {
                textWithAccessibility2 = gpPurchaseReminderCard.title;
            }
            if ((i & 16) != 0) {
                textWithAccessibility3 = gpPurchaseReminderCard.description;
            }
            if ((i & 32) != 0) {
                mAAssetType = gpPurchaseReminderCard.thumbnail;
            }
            if ((i & 64) != 0) {
                ctaContent = gpPurchaseReminderCard.cta;
            }
            if ((i & 128) != 0) {
                function2 = gpPurchaseReminderCard.analyticsTrackAction;
            }
            if ((i & 256) != 0) {
                recommenderGpReminderAnalyticsArguments = gpPurchaseReminderCard.analyticsArguments;
            }
            Function2 function3 = function2;
            RecommenderGpReminderAnalyticsArguments recommenderGpReminderAnalyticsArguments2 = recommenderGpReminderAnalyticsArguments;
            MAAssetType mAAssetType2 = mAAssetType;
            CtaContent ctaContent2 = ctaContent;
            TextWithAccessibility textWithAccessibility4 = textWithAccessibility3;
            CardMenu cardMenu2 = cardMenu;
            return gpPurchaseReminderCard.copy(cardTypeContent, textWithAccessibility, cardMenu2, textWithAccessibility2, textWithAccessibility4, mAAssetType2, ctaContent2, function3, recommenderGpReminderAnalyticsArguments2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CardTypeContent getCardTypeContent() {
            return this.cardTypeContent;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getHelperHeader() {
            return this.helperHeader;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final CardMenu getMenu() {
            return this.menu;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final MAAssetType getThumbnail() {
            return this.thumbnail;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final CtaContent getCta() {
            return this.cta;
        }

        @NotNull
        public final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> component8() {
            return this.analyticsTrackAction;
        }

        @NotNull
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final RecommenderGpReminderAnalyticsArguments getAnalyticsArguments() {
            return this.analyticsArguments;
        }

        @NotNull
        public final GpPurchaseReminderCard copy(@Nullable CardTypeContent cardTypeContent, @Nullable TextWithAccessibility helperHeader, @NotNull CardMenu menu, @NotNull TextWithAccessibility title, @Nullable TextWithAccessibility description, @NotNull MAAssetType thumbnail, @Nullable CtaContent cta, @NotNull Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTrackAction, @NotNull RecommenderGpReminderAnalyticsArguments analyticsArguments) {
            Intrinsics.checkNotNullParameter(menu, "menu");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
            Intrinsics.checkNotNullParameter(analyticsTrackAction, "analyticsTrackAction");
            Intrinsics.checkNotNullParameter(analyticsArguments, "analyticsArguments");
            return new GpPurchaseReminderCard(cardTypeContent, helperHeader, menu, title, description, thumbnail, cta, analyticsTrackAction, analyticsArguments);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GpPurchaseReminderCard)) {
                return false;
            }
            GpPurchaseReminderCard gpPurchaseReminderCard = (GpPurchaseReminderCard) other;
            return Intrinsics.areEqual(this.cardTypeContent, gpPurchaseReminderCard.cardTypeContent) && Intrinsics.areEqual(this.helperHeader, gpPurchaseReminderCard.helperHeader) && Intrinsics.areEqual(this.menu, gpPurchaseReminderCard.menu) && Intrinsics.areEqual(this.title, gpPurchaseReminderCard.title) && Intrinsics.areEqual(this.description, gpPurchaseReminderCard.description) && Intrinsics.areEqual(this.thumbnail, gpPurchaseReminderCard.thumbnail) && Intrinsics.areEqual(this.cta, gpPurchaseReminderCard.cta) && Intrinsics.areEqual(this.analyticsTrackAction, gpPurchaseReminderCard.analyticsTrackAction) && Intrinsics.areEqual(this.analyticsArguments, gpPurchaseReminderCard.analyticsArguments);
        }

        @NotNull
        public final RecommenderGpReminderAnalyticsArguments getAnalyticsArguments() {
            return this.analyticsArguments;
        }

        @NotNull
        public final Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> getAnalyticsTrackAction() {
            return this.analyticsTrackAction;
        }

        @Nullable
        public final CardTypeContent getCardTypeContent() {
            return this.cardTypeContent;
        }

        @Nullable
        public final CtaContent getCta() {
            return this.cta;
        }

        @Nullable
        public final TextWithAccessibility getDescription() {
            return this.description;
        }

        @Nullable
        public final TextWithAccessibility getHelperHeader() {
            return this.helperHeader;
        }

        @NotNull
        public final CardMenu getMenu() {
            return this.menu;
        }

        @NotNull
        public final MAAssetType getThumbnail() {
            return this.thumbnail;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            CardTypeContent cardTypeContent = this.cardTypeContent;
            int iHashCode = (cardTypeContent == null ? 0 : cardTypeContent.hashCode()) * 31;
            TextWithAccessibility textWithAccessibility = this.helperHeader;
            int iHashCode2 = (((((iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + this.menu.hashCode()) * 31) + this.title.hashCode()) * 31;
            TextWithAccessibility textWithAccessibility2 = this.description;
            int iHashCode3 = (((iHashCode2 + (textWithAccessibility2 == null ? 0 : textWithAccessibility2.hashCode())) * 31) + this.thumbnail.hashCode()) * 31;
            CtaContent ctaContent = this.cta;
            return ((((iHashCode3 + (ctaContent != null ? ctaContent.hashCode() : 0)) * 31) + this.analyticsTrackAction.hashCode()) * 31) + this.analyticsArguments.hashCode();
        }

        @NotNull
        public String toString() {
            return "GpPurchaseReminderCard(cardTypeContent=" + this.cardTypeContent + ", helperHeader=" + this.helperHeader + ", menu=" + this.menu + ", title=" + this.title + ", description=" + this.description + ", thumbnail=" + this.thumbnail + ", cta=" + this.cta + ", analyticsTrackAction=" + this.analyticsTrackAction + ", analyticsArguments=" + this.analyticsArguments + ")";
        }
    }

    public /* synthetic */ RecommenderGpPurchaseReminderSectionContent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract List<GpPurchaseReminderCard> getReminders();

    private RecommenderGpPurchaseReminderSectionContent() {
    }
}
