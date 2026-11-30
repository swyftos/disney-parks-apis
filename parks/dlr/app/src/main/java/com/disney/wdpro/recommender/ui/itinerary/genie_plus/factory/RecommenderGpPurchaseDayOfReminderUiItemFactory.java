package com.disney.wdpro.recommender.ui.itinerary.genie_plus.factory;

import android.text.SpannableStringBuilder;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.genie_plus.RecommenderGeniePlusReminderDayOfAdapter;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderDayOfGpPurchaseReminderSection;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderGpPurchaseReminderSectionContent;
import com.disney.wdpro.recommender.ui.utils.SubMenuType;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpPurchaseDayOfReminderUiItemFactory;", "Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpPurchaseReminderUiItemFactory;", "reminderType", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderDayOfGpPurchaseReminderSection;", "trackingInfo", "Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpReminderUiItemFactoryProvider$ReminderCardTrackingInfo;", "<init>", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderDayOfGpPurchaseReminderSection;Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpReminderUiItemFactoryProvider$ReminderCardTrackingInfo;)V", "create", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderGeniePlusReminderUiItemFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGeniePlusReminderUiItemFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpPurchaseDayOfReminderUiItemFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1563#2:118\n1634#2,3:119\n*S KotlinDebug\n*F\n+ 1 RecommenderGeniePlusReminderUiItemFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpPurchaseDayOfReminderUiItemFactory\n*L\n30#1:118\n30#1:119,3\n*E\n"})
public final class RecommenderGpPurchaseDayOfReminderUiItemFactory implements RecommenderGpPurchaseReminderUiItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderDayOfGpPurchaseReminderSection reminderType;

    @Nullable
    private final RecommenderGpReminderUiItemFactoryProvider.ReminderCardTrackingInfo trackingInfo;

    public RecommenderGpPurchaseDayOfReminderUiItemFactory(@NotNull RecommenderDayOfGpPurchaseReminderSection recommenderDayOfGpPurchaseReminderSection, @Nullable RecommenderGpReminderUiItemFactoryProvider.ReminderCardTrackingInfo reminderCardTrackingInfo) {
        Intrinsics.checkNotNullParameter(recommenderDayOfGpPurchaseReminderSection, "reminderType");
        this.reminderType = recommenderDayOfGpPurchaseReminderSection;
        this.trackingInfo = reminderCardTrackingInfo;
    }

    @Override // com.disney.wdpro.recommender.ui.itinerary.genie_plus.factory.RecommenderGpPurchaseReminderUiItemFactory
    @NotNull
    public List<MADiffUtilAdapterItem> create() {
        RecommenderTrackingContent.ReminderCardTrackingContent trackingContent;
        RecommenderGpReminderUiItemFactoryProvider.ReminderCardTrackingInfo reminderCardTrackingInfo = this.trackingInfo;
        int currentOrder = reminderCardTrackingInfo != null ? reminderCardTrackingInfo.getCurrentOrder() : 0;
        List<RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard> reminders = this.reminderType.getReminders();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(reminders, 10));
        for (RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard gpPurchaseReminderCard : reminders) {
            int i = currentOrder + 1;
            UIRecommenderItem.Builder builderSpannableName = new UIRecommenderItem.Builder().id("GenieReminderCard").spannableName(new SpannableStringBuilder(gpPurchaseReminderCard.getTitle().getText()));
            TextWithAccessibility helperHeader = gpPurchaseReminderCard.getHelperHeader();
            RecommenderTrackingContent.ReminderCardTrackingContent reminderCardTrackingContentCopy$default = null;
            UIRecommenderItem.Builder builderSpannableHelperHeader = builderSpannableName.spannableHelperHeader(new SpannableStringBuilder(helperHeader != null ? helperHeader.getText() : null));
            RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard.CtaContent cta = gpPurchaseReminderCard.getCta();
            if (cta != null) {
                builderSpannableHelperHeader = builderSpannableHelperHeader.primaryCTA(cta.getLabel().getText(), new Action.MethodCall(cta.getAction()));
            }
            UIRecommenderItem.Builder builderWithThumbnail = builderSpannableHelperHeader.withThumbnail(gpPurchaseReminderCard.getThumbnail());
            TextWithAccessibility description = gpPurchaseReminderCard.getDescription();
            UIRecommenderItem uIRecommenderItemBuild = builderWithThumbnail.statusDescription(description != null ? description.getText() : null).submenuTypes(CollectionsKt.listOf(SubMenuType.REMOVE_GENIE_REMINDER)).itemType(ItineraryItem.ItemType.GENIE_REMINDER.getValue()).build();
            Function2<RecommenderTrackingContent, RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTrackAction = gpPurchaseReminderCard.getAnalyticsTrackAction();
            RecommenderGpReminderUiItemFactoryProvider.ReminderCardTrackingInfo reminderCardTrackingInfo2 = this.trackingInfo;
            if (reminderCardTrackingInfo2 != null && (trackingContent = reminderCardTrackingInfo2.getTrackingContent()) != null) {
                reminderCardTrackingContentCopy$default = RecommenderTrackingContent.ReminderCardTrackingContent.copy$default(trackingContent, null, null, false, null, i, 0, gpPurchaseReminderCard.getAnalyticsArguments().getCardType(), gpPurchaseReminderCard.getAnalyticsArguments().getSaleWindowTime(), null, 303, null);
            }
            arrayList.add(new RecommenderGeniePlusReminderDayOfAdapter.ViewType(uIRecommenderItemBuild, analyticsTrackAction, reminderCardTrackingContentCopy$default));
            currentOrder = i;
        }
        return arrayList;
    }
}
