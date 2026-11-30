package com.disney.wdpro.recommender.ui.itinerary.genie_plus.factory;

import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderPreArrivalGpPurchaseReminderSection;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpPurchasePreArrivalReminderUiItemFactory;", "Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpPurchaseReminderUiItemFactory;", "reminderType", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPreArrivalGpPurchaseReminderSection;", "trackingInfo", "Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpReminderUiItemFactoryProvider$ReminderCardTrackingInfo;", "<init>", "(Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPreArrivalGpPurchaseReminderSection;Lcom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpReminderUiItemFactoryProvider$ReminderCardTrackingInfo;)V", "create", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderGeniePlusReminderUiItemFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGeniePlusReminderUiItemFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpPurchasePreArrivalReminderUiItemFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1563#2:118\n1634#2,3:119\n*S KotlinDebug\n*F\n+ 1 RecommenderGeniePlusReminderUiItemFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/genie_plus/factory/RecommenderGpPurchasePreArrivalReminderUiItemFactory\n*L\n77#1:118\n77#1:119,3\n*E\n"})
public final class RecommenderGpPurchasePreArrivalReminderUiItemFactory implements RecommenderGpPurchaseReminderUiItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final RecommenderPreArrivalGpPurchaseReminderSection reminderType;

    @Nullable
    private final RecommenderGpReminderUiItemFactoryProvider.ReminderCardTrackingInfo trackingInfo;

    public RecommenderGpPurchasePreArrivalReminderUiItemFactory(@NotNull RecommenderPreArrivalGpPurchaseReminderSection recommenderPreArrivalGpPurchaseReminderSection, @Nullable RecommenderGpReminderUiItemFactoryProvider.ReminderCardTrackingInfo reminderCardTrackingInfo) {
        Intrinsics.checkNotNullParameter(recommenderPreArrivalGpPurchaseReminderSection, "reminderType");
        this.reminderType = recommenderPreArrivalGpPurchaseReminderSection;
        this.trackingInfo = reminderCardTrackingInfo;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    @Override // com.disney.wdpro.recommender.ui.itinerary.genie_plus.factory.RecommenderGpPurchaseReminderUiItemFactory
    @org.jetbrains.annotations.NotNull
    public java.util.List<com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem> create() {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.recommender.ui.itinerary.genie_plus.factory.RecommenderGpPurchasePreArrivalReminderUiItemFactory.create():java.util.List");
    }
}
