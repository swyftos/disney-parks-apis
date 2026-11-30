package com.disney.wdpro.recommender.ui.peek_views;

import android.annotation.SuppressLint;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.common.RecommenderAdapterViewTypes;
import com.disney.wdpro.recommender.ui.common.RecommenderPartySectionSubMenuItemAdapter;
import com.disney.wdpro.recommender.ui.common.SubMenuItemAdapter;
import com.disney.wdpro.recommender.ui.interfaces.PeekViewSubMenuActions;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderLLBundleContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderPremierPassBannerContent;
import com.disney.wdpro.recommender.ui.model.SubMenuItem;
import com.disney.wdpro.recommender.ui.utils.SubMenuType;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.manual_enter_barcode.ManualEnterCodeViewModel;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ'\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0016H\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020$2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0016H\u0016¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010-R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00101R\u0014\u00103\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00101R\u0014\u00104\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00101R\u0014\u00105\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00101R\u0014\u00106\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00101R\u0014\u00107\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00101R\u0014\u00108\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00101R\u0014\u00109\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00101R\u0014\u0010:\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00101R\u0014\u0010;\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00101R\u0014\u0010<\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00101R\u0014\u0010=\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00101R\u0014\u0010>\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00101R\u0014\u0010?\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00101R\u0014\u0010@\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u00101R\u0014\u0010A\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00101R\u0014\u0010B\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u00101R\u0014\u0010C\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u00101R\u0014\u0010D\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u00101¨\u0006E"}, d2 = {"Lcom/disney/wdpro/recommender/ui/peek_views/PeekViewSubMenuAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/ui/interfaces/PeekViewSubMenuActions;", "submenuActions", "<init>", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/recommender/ui/interfaces/PeekViewSubMenuActions;)V", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "selectedItem", "", "populatePremierPassBannerSubMenu", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "populateBundleBannerSubMenu", "", "menuType", "itineraryId", "populateSubMenu", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Ljava/lang/String;)V", "dataSetChanged", "()V", "", "position", "itemChanged", "(I)V", "itemRemoved", "itemInserted", "fromPosition", "toPosition", "itemMoved", "(II)V", "getItemCount", "()I", "getItemViewType", "(I)I", "Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/recommender/ui/interfaces/PeekViewSubMenuActions;", "Lcom/disney/wdpro/recommender/ui/common/SubMenuItemAdapter$SubMenuItemAdapterViewType;", "cancelWalkUp", "Lcom/disney/wdpro/recommender/ui/common/SubMenuItemAdapter$SubMenuItemAdapterViewType;", "changeRecommendation", "getDirections", "modifyParty", "viewMenu", "viewParty", "redeem", "removeExperience", "removeReminder", "removeGenieReminder", "viewExperienceDetails", "viewReservationDetails", "viewVirtualQueues", "viewUpdateCheckIn", "viewDigitalKey", "viewStartCheckIn", "editMustDos", "changeGuests", "markRecommendationComplete", "modifyPlan", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPeekViewSubMenuAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PeekViewSubMenuAdapter.kt\ncom/disney/wdpro/recommender/ui/peek_views/PeekViewSubMenuAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,301:1\n1869#2,2:302\n1563#2:304\n1634#2,3:305\n1563#2:308\n1634#2,3:309\n*S KotlinDebug\n*F\n+ 1 PeekViewSubMenuAdapter.kt\ncom/disney/wdpro/recommender/ui/peek_views/PeekViewSubMenuAdapter\n*L\n156#1:302,2\n216#1:304\n216#1:305,3\n232#1:308\n232#1:309,3\n*E\n"})
public final class PeekViewSubMenuAdapter extends e<g> {
    public static final int $stable = 8;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType cancelWalkUp;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType changeGuests;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType changeRecommendation;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType editMustDos;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType getDirections;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType markRecommendationComplete;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType modifyParty;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType modifyPlan;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType redeem;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType removeExperience;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType removeGenieReminder;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType removeReminder;

    @NotNull
    private final PeekViewSubMenuActions submenuActions;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType viewDigitalKey;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType viewExperienceDetails;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType viewMenu;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType viewParty;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType viewReservationDetails;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType viewStartCheckIn;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType viewUpdateCheckIn;

    @NotNull
    private final SubMenuItemAdapter.SubMenuItemAdapterViewType viewVirtualQueues;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SubMenuType.values().length];
            try {
                iArr[SubMenuType.CANCEL_WALKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SubMenuType.CHANGE_RECOMMENDATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SubMenuType.EXPERIENCE_DETAILS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SubMenuType.GET_DIRECTIONS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SubMenuType.MODIFY_PARTY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SubMenuType.REDEEM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SubMenuType.REMOVE_REMINDER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SubMenuType.REMOVE_GENIE_REMINDER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SubMenuType.REMOVE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[SubMenuType.RESERVATION_DETAILS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[SubMenuType.VIEW_PARTY.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[SubMenuType.VIEW_VIRTUAL_QUEUES.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[SubMenuType.VIEW_MENU.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[SubMenuType.UPDATE_CHECK_IN.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[SubMenuType.DIGITAL_KEY.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[SubMenuType.START_CHECK_IN.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[SubMenuType.EDIT_MUST_DOS.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[SubMenuType.CHANGE_GUESTS.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[SubMenuType.MARK_RECOMMENDATION_COMPLETE.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[SubMenuType.MODIFY_PLAN.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[SubMenuType.AUDIO_TALES.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[SubMenuType.PHOTO_PASS_LENSES.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[SubMenuType.PHOTO_PASS_PHOTOS.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[SubMenuType.REMOVE_FROM_MY_DAY.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[SubMenuType.PARTY_SECTION.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[SubMenuType.MODIFY.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[SubMenuType.AUGMENTED_REALITY.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[SubMenuType.PHOTO_ACCESS.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[SubMenuType.SHOW_PARTY.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PeekViewSubMenuAdapter(@NotNull RecommenderThemer recommenderThemer, @NotNull PeekViewSubMenuActions peekViewSubMenuActions) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(peekViewSubMenuActions, "submenuActions");
        this.recommenderThemer = recommenderThemer;
        this.submenuActions = peekViewSubMenuActions;
        this.cancelWalkUp = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItinerarySubmenuCancelWalkUpDescription)).icon(recommenderThemer.getPeptasiaIcon(MerlinIconType.ItinerarySubmenuCancelWalkUpIcon).toString()).type(SubMenuType.CANCEL_WALKUP).build(), peekViewSubMenuActions);
        this.changeRecommendation = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItinerarySubmenuSwapPlanDescription)).icon(recommenderThemer.getPeptasiaIcon(MerlinIconType.ItinerarySubmenuSwapPlanIcon).toString()).type(SubMenuType.CHANGE_RECOMMENDATION).build(), peekViewSubMenuActions);
        this.getDirections = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItinerarySubmenuGetDirectionsDescription)).icon(recommenderThemer.getPeptasiaIcon(MerlinIconType.ItinerarySubmenuGetDirectionsIcon).toString()).type(SubMenuType.GET_DIRECTIONS).build(), peekViewSubMenuActions);
        this.modifyParty = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItinerarySubmenuModifyPartyDescription)).icon(recommenderThemer.getPeptasiaIcon(MerlinIconType.ItinerarySubmenuModifyPartyIcon).toString()).type(SubMenuType.MODIFY_PARTY).build(), peekViewSubMenuActions);
        this.viewMenu = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItinerarySubmenuViewMenuDescription)).icon(recommenderThemer.getPeptasiaIcon(MerlinIconType.ItinerarySubmenuViewMenuIcon).toString()).type(SubMenuType.VIEW_MENU).build(), peekViewSubMenuActions);
        this.viewParty = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItinerarySubmenuViewPartyDescription)).icon(recommenderThemer.getPeptasiaIcon(MerlinIconType.ItinerarySubmenuViewPartyIcon).toString()).type(SubMenuType.VIEW_PARTY).build(), peekViewSubMenuActions);
        this.redeem = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItinerarySubmenuRedeemDescription)).icon(recommenderThemer.getPeptasiaIcon(MerlinIconType.ItinerarySubmenuRedeemIcon).toString()).type(SubMenuType.REDEEM).build(), peekViewSubMenuActions);
        this.removeExperience = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItinerarySubmenuRemovePlanDescription)).icon(recommenderThemer.getPeptasiaIcon(MerlinIconType.ItinerarySubmenuRemovePlanIcon).toString()).type(SubMenuType.REMOVE).build(), peekViewSubMenuActions);
        SubMenuItem.Builder builder = new SubMenuItem.Builder();
        MerlinStringType merlinStringType = MerlinStringType.ItinerarySubmenuRemoveReminderDescription;
        SubMenuItem.Builder builderName = builder.name(recommenderThemer.getString(merlinStringType));
        MerlinIconType merlinIconType = MerlinIconType.ItinerarySubmenuRemoveReminderIcon;
        this.removeReminder = new SubMenuItemAdapter.SubMenuItemAdapterViewType(builderName.icon(recommenderThemer.getPeptasiaIcon(merlinIconType).toString()).type(SubMenuType.REMOVE_REMINDER).build(), peekViewSubMenuActions);
        this.removeGenieReminder = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(merlinStringType)).icon(recommenderThemer.getPeptasiaIcon(merlinIconType).toString()).type(SubMenuType.REMOVE_GENIE_REMINDER).build(), peekViewSubMenuActions);
        this.viewExperienceDetails = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItinerarySubmenuViewDetailsDescription)).icon(recommenderThemer.getPeptasiaIcon(MerlinIconType.ItinerarySubmenuViewDetailsIcon).toString()).type(SubMenuType.EXPERIENCE_DETAILS).build(), peekViewSubMenuActions);
        this.viewReservationDetails = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItinerarySubmenuViewReservationDetailsDescription)).icon(recommenderThemer.getPeptasiaIcon(MerlinIconType.ItinerarySubmenuViewReservationDetailsIcon).toString()).type(SubMenuType.RESERVATION_DETAILS).build(), peekViewSubMenuActions);
        this.viewVirtualQueues = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItinerarySubmenuViewVirtualQueuesDescription)).icon(recommenderThemer.getPeptasiaIcon(MerlinIconType.ItinerarySubmenuViewVirtualQueuesIcon).toString()).type(SubMenuType.VIEW_VIRTUAL_QUEUES).build(), peekViewSubMenuActions);
        SubMenuItem.Builder builderName2 = new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItinerarySubmenuViewUpdateCheckInDescription));
        MerlinIconType merlinIconType2 = MerlinIconType.ItinerarySubmenuResortCheckInIcon;
        this.viewUpdateCheckIn = new SubMenuItemAdapter.SubMenuItemAdapterViewType(builderName2.icon(recommenderThemer.getPeptasiaIcon(merlinIconType2).toString()).type(SubMenuType.UPDATE_CHECK_IN).build(), peekViewSubMenuActions);
        this.viewDigitalKey = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItinerarySubmenuViewDigitalKeyDescription)).icon(recommenderThemer.getPeptasiaIcon(MerlinIconType.ItinerarySubmenuDigitalKeyIcon).toString()).type(SubMenuType.DIGITAL_KEY).build(), peekViewSubMenuActions);
        this.viewStartCheckIn = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItineraryMustDosStartCheckIn)).icon(recommenderThemer.getPeptasiaIcon(merlinIconType2).toString()).type(SubMenuType.START_CHECK_IN).build(), peekViewSubMenuActions);
        this.editMustDos = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItineraryEditPreferencesCta)).icon(recommenderThemer.getPeptasiaIcon(MerlinIconType.ItineraryEditPreferencesIcon).toString()).type(SubMenuType.EDIT_MUST_DOS).build(), peekViewSubMenuActions);
        this.changeGuests = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItinerarySubmenuChangeGuestsDescription)).icon(recommenderThemer.getPeptasiaIcon(MerlinIconType.ItinerarySubmenuChangeGuestsIcon).toString()).type(SubMenuType.CHANGE_GUESTS).build(), peekViewSubMenuActions);
        this.markRecommendationComplete = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItinerarySubmenuMarkRecommendationCompleteDescription)).icon(recommenderThemer.getPeptasiaIcon(MerlinIconType.ItinerarySubmenuMarkRecommendationCompleteIcon).toString()).type(SubMenuType.MARK_RECOMMENDATION_COMPLETE).build(), peekViewSubMenuActions);
        this.modifyPlan = new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(recommenderThemer.getString(MerlinStringType.ItinerarySubmenuModifyPlanDescription)).icon(recommenderThemer.getPeptasiaIcon(MerlinIconType.ItinerarySubmenuModifyPlanIcon).toString()).type(SubMenuType.MODIFY_PLAN).build(), peekViewSubMenuActions);
        ((e) this).delegateAdapters.k(SubMenuItemAdapter.SUBMENU_ITEM_VIEW_TYPE, new SubMenuItemAdapter(recommenderThemer));
        ((e) this).delegateAdapters.k(RecommenderAdapterViewTypes.PARTY_SECTION_SUBMENU_VIEW_TYPE, new RecommenderPartySectionSubMenuItemAdapter(recommenderThemer));
    }

    private final void populateBundleBannerSubMenu(UIRecommenderItem selectedItem) {
        RecommenderLLBundleContent bundleBannerContent;
        List<RecommenderLLBundleContent.BundleBannerPeekMenuOption> peekMenuOptions;
        if (selectedItem == null || (bundleBannerContent = selectedItem.getBundleBannerContent()) == null || (peekMenuOptions = bundleBannerContent.getPeekMenuOptions()) == null) {
            return;
        }
        List<RecommenderLLBundleContent.BundleBannerPeekMenuOption> list = peekMenuOptions;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (RecommenderLLBundleContent.BundleBannerPeekMenuOption bundleBannerPeekMenuOption : list) {
            arrayList.add(Boolean.valueOf(((e) this).items.add(bundleBannerPeekMenuOption.getType() == SubMenuType.PARTY_SECTION ? new RecommenderPartySectionSubMenuItemAdapter.ViewType(this.submenuActions, bundleBannerPeekMenuOption.getOnClick(), bundleBannerPeekMenuOption) : new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(bundleBannerPeekMenuOption.getTitle().getText()).icon(bundleBannerPeekMenuOption.getHeaderIcon()).type(bundleBannerPeekMenuOption.getType()).deeplink(bundleBannerPeekMenuOption.getCtaDeepLink()).build(), this.submenuActions))));
        }
    }

    private final void populatePremierPassBannerSubMenu(UIRecommenderItem selectedItem) {
        RecommenderPremierPassBannerContent premierBannerUIContent;
        if (selectedItem == null || (premierBannerUIContent = selectedItem.getPremierBannerUIContent()) == null) {
            return;
        }
        List<RecommenderPremierPassBannerContent.PremierPassBannerPeekMenuOption> peekMenuOptions = premierBannerUIContent.getPeekMenuOptions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(peekMenuOptions, 10));
        for (RecommenderPremierPassBannerContent.PremierPassBannerPeekMenuOption premierPassBannerPeekMenuOption : peekMenuOptions) {
            arrayList.add(Boolean.valueOf(((e) this).items.add(new SubMenuItemAdapter.SubMenuItemAdapterViewType(new SubMenuItem.Builder().name(premierPassBannerPeekMenuOption.getTitle().getText()).icon(premierPassBannerPeekMenuOption.getHeaderIcon()).type(premierPassBannerPeekMenuOption.getType()).deeplink(premierPassBannerPeekMenuOption.getDeepLink()).build(), this.submenuActions))));
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void dataSetChanged() {
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return ((e) this).items.size();
    }

    public int getItemViewType(int position) {
        return ((g) ((e) this).items.get(position)).getViewType();
    }

    public final void itemChanged(int position) {
        notifyItemChanged(position);
    }

    public final void itemInserted(int position) {
        notifyItemInserted(position);
    }

    public final void itemMoved(int fromPosition, int toPosition) {
        notifyItemMoved(fromPosition, toPosition);
    }

    public final void itemRemoved(int position) {
        notifyItemRemoved(position);
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        g gVar = (g) ((e) this).items.get(position);
        c cVar = (c) ((e) this).delegateAdapters.e(gVar.getViewType());
        if (cVar != null) {
            cVar.onBindViewHolder(holder, gVar);
        }
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = ((e) this).delegateAdapters.e(viewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.g0 g0VarOnCreateViewHolder = ((c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(g0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return g0VarOnCreateViewHolder;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void populateSubMenu(@NotNull String menuType, @Nullable UIRecommenderItem selectedItem, @NotNull String itineraryId) throws NoWhenBranchMatchedException {
        List submenuTypes;
        Intrinsics.checkNotNullParameter(menuType, "menuType");
        Intrinsics.checkNotNullParameter(itineraryId, "itineraryId");
        ((e) this).items.clear();
        if (selectedItem == null && SubMenuType.valueOf(menuType) == SubMenuType.EDIT_MUST_DOS) {
            ((e) this).items.add(this.editMustDos);
        }
        if (selectedItem != null && (submenuTypes = selectedItem.getSubmenuTypes()) != null) {
            Iterator it = submenuTypes.iterator();
            while (it.hasNext()) {
                switch (WhenMappings.$EnumSwitchMapping$0[((SubMenuType) it.next()).ordinal()]) {
                    case MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX /* 1 */:
                        ((e) this).items.add(this.cancelWalkUp);
                        break;
                    case ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS /* 2 */:
                        ((e) this).items.add(this.changeRecommendation);
                        break;
                    case 3:
                        ((e) this).items.add(this.viewExperienceDetails);
                        break;
                    case 4:
                        ((e) this).items.add(this.getDirections);
                        break;
                    case ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS /* 5 */:
                        ((e) this).items.add(this.modifyParty);
                        break;
                    case 6:
                        ((e) this).items.add(this.redeem);
                        break;
                    case 7:
                        ((e) this).items.add(this.removeReminder);
                        break;
                    case 8:
                        ((e) this).items.add(this.removeGenieReminder);
                        break;
                    case 9:
                        ((e) this).items.add(this.removeExperience);
                        break;
                    case 10:
                        ((e) this).items.add(this.viewReservationDetails);
                        break;
                    case 11:
                        ((e) this).items.add(this.viewParty);
                        break;
                    case 12:
                        ((e) this).items.add(this.viewVirtualQueues);
                        break;
                    case 13:
                        ((e) this).items.add(this.viewMenu);
                        break;
                    case 14:
                        ((e) this).items.add(this.viewUpdateCheckIn);
                        break;
                    case 15:
                        ((e) this).items.add(this.viewDigitalKey);
                        break;
                    case 16:
                        ((e) this).items.add(this.viewStartCheckIn);
                        break;
                    case 17:
                        ((e) this).items.add(this.editMustDos);
                        break;
                    case 18:
                        ((e) this).items.add(this.changeGuests);
                        break;
                    case 19:
                        ((e) this).items.add(this.markRecommendationComplete);
                        break;
                    case ManualEnterCodeViewModel.BARCODE_MAX_CHARS_LENGTH /* 20 */:
                        ((e) this).items.add(this.modifyPlan);
                        break;
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        }
        populateBundleBannerSubMenu(selectedItem);
        populatePremierPassBannerSubMenu(selectedItem);
        dataSetChanged();
    }
}
