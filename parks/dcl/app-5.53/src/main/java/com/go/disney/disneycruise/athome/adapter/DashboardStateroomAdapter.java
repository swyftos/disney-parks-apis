package com.go.disney.disneycruise.athome.adapter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.athome.adapter.delegate.ConnectToOnboardDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.ConnectToOnboardRM;
import com.go.disney.disneycruise.athome.adapter.delegate.DashboardActivitiesDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.DashboardConnectToNetworkDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.DashboardKeepUpToDateDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.DashboardMyPlansDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.DashboardSectionHeaderDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.DashboardStateroomDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.DynamicSpaceDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.OCICardDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.PortArrivalCardDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardAcknowledgmentDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardMakePaymentDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardOLCIDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.ProhibitedItemsCardDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.SingleCardDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.StackedCardsDelegate;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.StackedCardsManager;
import com.go.disney.disneycruise.athome.data.DashboardActivityModel;
import com.go.disney.disneycruise.athome.data.primarycard.OCICardModel;
import com.go.disney.disneycruise.athome.data.primarycard.OLCICardModel;
import com.go.disney.disneycruise.athome.data.primarycard.PaymentCardModel;
import com.go.disney.disneycruise.athome.model.ProhibitedItemsCardModel;
import com.go.disney.disneycruise.athome.model.SingleCardItem;
import com.go.disney.disneycruise.athome.model.athomeentry.AtHomeEntryItem;
import com.go.disney.disneycruise.athome.model.gifts.GiftAndAmenitiesItem;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.OnlineCheckIn;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.AtHomeDateUtils;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.MagicBandHelper;
import com.go.disney.disneycruise.athome.utils.ReservationUtils;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.athome.views.LoadLottieAnimationView;
import com.go.disney.disneycruise.common.adapter.BiteSizeSquaredCardDA;
import com.go.disney.disneycruise.common.adapter.SquaredCardWithCTAsDA;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.sdui.templates.Template453;
import com.go.disney.disneycruise.common.model.sdui.templates.Template454;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapperUtilsKt;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.vo.NotificationsPermissionStatus;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DashboardStateroomAdapter extends MultiViewTypeAdapter implements StackedCardsManager.OnStackItemChangeListener {
    private LoadLottieAnimationView acknowledgementLottie;
    private AtHomeAnalytics atHomeAnalytics;
    private AtHomeConfigPreference atHomeConfigPreference;
    private AtHomeEntryItem atHomeEntryItem;
    private CustomCardData cardData;
    private Context context;
    private DashboardMyPlansDelegate dashboardMyPlansDelegate = new DashboardMyPlansDelegate();
    private SingleCardItem disneyPlusCardItem;
    private GiftAndAmenitiesItem giftAndAmenitiesItem;
    private SingleCardItem healthFormCardItem;
    private boolean isAtHomeOnBoardTransitionFeatureEnabled;
    private boolean isDashboardHealthCardEnabled;
    private boolean isDashboardKnowBeforeYouGoCardEnabled;
    private boolean isDisneyPlusCardFeatureEnabled;
    private boolean isOlciEnabled;
    private boolean isOlciUKEnabled;
    private SingleCardItem knowBeforeYouGoItem;
    private SingleCardDelegate singleCardDelegate;
    private StackedCardsDelegate stackedCardDelegate;
    private int stackedCardPosition;
    private int totalCountCards;

    public DashboardStateroomAdapter(StackedCardsManager.SecondaryCardListener secondaryCardListener, List<ResProfile> profiles, CustomCardData cardData, List<Card> stackedCards, int ackCardListSize, Item itemData, GiftAndAmenitiesItem giftAndAmenitiesItem, AtHomeEntryItem atHomeEntryItem, SingleCardItem disneyPlusCardItem, SingleCardItem healthFormCardItem, SingleCardItem knowBeforeYouGoItem, boolean isDisneyPlusCardFeatureEnabled, AtHomeConfigPreference atHomeConfigPreference, LifecycleOwner lifecycleOwner, SingleCardDelegate.SingleCardListener singleCardListener, DashboardStateroomDelegate.DashboardStateRoomListener dashboardStateRoomListener, DashboardSectionHeaderDelegate.ViewAllListener dashboardViewAllListener, PrimaryCardMakePaymentDelegate.PrimaryCardPaymentListener primaryCardPaymentListener, PrimaryCardAcknowledgmentDelegate.PrimaryCardAcknowledgmentListener primaryCardAcknowledgmentListener, DashboardActivitiesDelegate.DashboardActivitiesListener dashboardActivitiesListener, PrimaryCardOLCIDelegate.PrimaryCardCheckInListener primaryCardCheckInListener, DashboardKeepUpToDateDelegate.GoToSettingsListener goToSettingsListener, AtHomeAnalytics atHomeAnalytics, DelegateClickEventListener delegateClickEventListener, int totalCountCards) {
        this.cardData = cardData;
        this.giftAndAmenitiesItem = giftAndAmenitiesItem;
        this.atHomeEntryItem = atHomeEntryItem;
        this.isDisneyPlusCardFeatureEnabled = isDisneyPlusCardFeatureEnabled;
        this.isOlciEnabled = atHomeConfigPreference.isOlciEnabled();
        this.atHomeAnalytics = atHomeAnalytics;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.isDashboardHealthCardEnabled = atHomeConfigPreference.isDashboardHealthCardEnabled();
        this.isDashboardKnowBeforeYouGoCardEnabled = atHomeConfigPreference.isDashboardKnowBeforeYouGoCardEnabled();
        this.knowBeforeYouGoItem = knowBeforeYouGoItem;
        this.healthFormCardItem = healthFormCardItem;
        this.disneyPlusCardItem = disneyPlusCardItem;
        this.isOlciUKEnabled = atHomeConfigPreference.isOlciUKEnabled();
        this.totalCountCards = totalCountCards;
        this.isAtHomeOnBoardTransitionFeatureEnabled = atHomeConfigPreference.isAtHomeOnBoardTransitionFeatureEnabled();
        SingleCardDelegate singleCardDelegate = new SingleCardDelegate(singleCardListener);
        this.singleCardDelegate = singleCardDelegate;
        singleCardDelegate.setLifecycleOwner(lifecycleOwner);
        this.stackedCardDelegate = new StackedCardsDelegate(this, secondaryCardListener, stackedCards, ackCardListSize, totalCountCards);
        putDelegate(7, new DashboardStateroomDelegate(profiles, dashboardStateRoomListener));
        putDelegate(8, new DashboardSectionHeaderDelegate(cardData, itemData, profiles, dashboardViewAllListener));
        putDelegate(31, new DashboardConnectToNetworkDelegate());
        putDelegate(32, new DashboardKeepUpToDateDelegate(goToSettingsListener));
        putDelegate(9, new PrimaryCardMakePaymentDelegate(cardData, itemData, profiles, primaryCardPaymentListener));
        putDelegate(11, new PrimaryCardOLCIDelegate(primaryCardCheckInListener, this.isOlciUKEnabled));
        putDelegate(44, new ProhibitedItemsCardDelegate(itemData.getProhibitedItemsModel(), itemData.getSailingAsset().getResShip().getName(), delegateClickEventListener));
        putDelegate(10, new PrimaryCardAcknowledgmentDelegate(itemData, profiles, primaryCardAcknowledgmentListener));
        putDelegate(20, this.stackedCardDelegate);
        putDelegate(12, new DynamicSpaceDelegate());
        putDelegate(21, this.dashboardMyPlansDelegate);
        putDelegate(27, new DashboardActivitiesDelegate(itemData.getBookActivities(), atHomeAnalytics, dashboardActivitiesListener, this.isOlciUKEnabled, itemData.getSailingAsset().getResShip().getCode(), atHomeConfigPreference));
        putDelegate(38, new SquaredCardWithCTAsDA(delegateClickEventListener));
        putDelegate(39, new BiteSizeSquaredCardDA(delegateClickEventListener));
        putDelegate(34, this.singleCardDelegate);
        putDelegate(35, this.singleCardDelegate);
        putDelegate(36, this.singleCardDelegate);
        putDelegate(37, this.singleCardDelegate);
        putDelegate(41, new ConnectToOnboardDelegate(delegateClickEventListener, atHomeConfigPreference, itemData.getSailingAsset().getResShip().getName()));
        putDelegate(51, new OCICardDelegate(delegateClickEventListener, atHomeConfigPreference.getOciUrl()));
        putDelegate(52, new PortArrivalCardDelegate(delegateClickEventListener, itemData.getSailingAsset().getResShip().getName()));
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.context = recyclerView.getContext();
    }

    public void setItem(Item selectedItem, boolean hasStackedCards, boolean isProhibitedItemsCardAcknowledged) {
        clearItemList();
        this.dashboardMyPlansDelegate.setItem(selectedItem);
        this.singleCardDelegate.setShipName(selectedItem.getSailingAsset().getResShip().getName());
        addItem(7, selectedItem);
        Object portArrivalModel = selectedItem.getPortArrivalModel();
        if (portArrivalModel != null) {
            addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R.dimen.margin_xxlarge));
            addItem(52, portArrivalModel);
        }
        if (this.cardData.isFreezeWindow()) {
            if (isSailingDay(selectedItem)) {
                addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R.dimen.margin_xxlarge));
                addItem(41, new ConnectToOnboardRM());
            }
            if ((selectedItem.isCanViewHealthCard() && this.isDashboardHealthCardEnabled) || !this.isAtHomeOnBoardTransitionFeatureEnabled) {
                addItem(8, this.context.getString(com.go.disney.disneycruise.athome.R.string.header_before_setting_sail));
                addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R.dimen.margin_xlarge));
                if (selectedItem.isCanViewHealthCard() && this.isDashboardHealthCardEnabled) {
                    addItem(37, this.healthFormCardItem);
                    addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R.dimen.margin_normal));
                }
                if (!this.isAtHomeOnBoardTransitionFeatureEnabled) {
                    addItem(31, null);
                    addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R.dimen.margin_normal));
                }
            }
        }
        if (this.cardData.isAdult()) {
            addItem(8, this.context.getString(com.go.disney.disneycruise.athome.R.string.header_next_steps));
            PaymentCardModel paymentCardModel = new PaymentCardModel(this.cardData.isFreezeWindow(), this.cardData.getDirectBooking(), this.cardData.getDueBalance(), this.cardData.getDueDate(), this.cardData.getForeignCurrency(), this.cardData.isPaymentModifiable(), this.atHomeAnalytics);
            if (paymentCardModel.isAcknowledged()) {
                addItem(10, paymentCardModel);
            } else {
                addItem(9, paymentCardModel);
            }
            OnlineCheckIn onlineCheckin = selectedItem.getOnlineCheckin();
            if (this.atHomeConfigPreference.isFeatureOciEnabled()) {
                addItem(51, new OCICardModel(selectedItem.getMyOnlineCheckIn(), selectedItem.getOnlineCheckin()));
            } else if (onlineCheckin != null) {
                OLCICardModel oLCICardModel = new OLCICardModel(onlineCheckin, ReservationUtils.getReasonIfActivityBookIsNotNull(selectedItem), this.isOlciEnabled, this.atHomeAnalytics, this.isOlciUKEnabled);
                if (oLCICardModel.isAcknowledged()) {
                    addItem(10, oLCICardModel);
                } else {
                    addItem(11, oLCICardModel);
                }
            }
            if (selectedItem.getProhibitedItemsModel() != null) {
                addItem(44, new ProhibitedItemsCardModel(isProhibitedItemsCardAcknowledged, false));
            }
            if (hasStackedCards) {
                addItem(20, null);
                this.stackedCardPosition = getItemCount() - 1;
            }
        }
        if (selectedItem.isCanViewKnowGo() && this.isDashboardKnowBeforeYouGoCardEnabled) {
            addItem(8, this.context.getString(com.go.disney.disneycruise.athome.R.string.header_know_before_you_go));
            addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R.dimen.margin_xlarge));
            addItem(36, this.knowBeforeYouGoItem);
        }
        addItem(8, this.context.getString(com.go.disney.disneycruise.athome.R.string.header_my_disney_cruise));
        addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R.dimen.margin_xlarge));
        if (this.atHomeEntryItem.isEnabled()) {
            addItem(34, this.atHomeEntryItem.getSingleCardItem());
            addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R.dimen.margin_xlarge));
        }
        addItem(21, null);
        if (DashboardActivityModel.getActivitiesVisibility(selectedItem.isClosed(), selectedItem.getBookActivities().getReason(), selectedItem.isCanViewActivities())) {
            addItem(27, null);
        }
        if (this.giftAndAmenitiesItem.isOnboardGiftFeatureEnabled() || this.isDisneyPlusCardFeatureEnabled) {
            addItem(8, this.context.getString(com.go.disney.disneycruise.athome.R.string.header_more_magic));
            addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R.dimen.margin_xlarge));
            Template453 template453 = MagicBandHelper.getTemplate453(selectedItem.getMagicBand(), this.context);
            if (template453 != null) {
                addItem(38, GenericSectionsMapperUtilsKt.toRm(template453));
                addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R.dimen.margin_xlarge));
            }
            Template454 template454 = MagicBandHelper.getTemplate454(selectedItem.getMagicBand(), this.context);
            if (template454 != null) {
                addItem(39, GenericSectionsMapperUtilsKt.toRM(template454));
                addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R.dimen.margin_xlarge));
            }
            if (this.giftAndAmenitiesItem.isOnboardGiftFeatureEnabled()) {
                addItem(34, this.giftAndAmenitiesItem.getSingleCardItem());
                addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R.dimen.margin_xlarge));
            }
            if (this.isDisneyPlusCardFeatureEnabled) {
                addItem(35, this.disneyPlusCardItem);
                addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R.dimen.margin_xlarge));
            }
        }
    }

    public void updateStackList(List<Integer> stackedCards) {
        if (getItemViewType(this.stackedCardPosition) == 20) {
            this.stackedCardDelegate.updateList(stackedCards);
        }
    }

    @Override // com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.StackedCardsManager.OnStackItemChangeListener
    public void onAllCardsFinished() {
        if (getItemViewType(this.stackedCardPosition) == 20) {
            removeItem(this.stackedCardPosition);
        }
    }

    public void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        if (holder instanceof StackedCardsDelegate.ViewHolder) {
            ((StackedCardsDelegate.ViewHolder) holder).resumeAnimation();
        }
        if (holder instanceof SingleCardDelegate.ViewHolder) {
            ((SingleCardDelegate.ViewHolder) holder).resumeAnimation();
        }
    }

    public void setNotificationsPermissionStatus(NotificationsPermissionStatus notificationsPermissionStatus) {
        Constants.reloadDashboardAdapter = false;
        if (notificationsPermissionStatus == NotificationsPermissionStatus.ENABLED || getViewType(5) == 32) {
            return;
        }
        insertItem(32, null, 5);
        Constants.reloadDashboardAdapter = true;
    }

    public void removeCard(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, -Utils.getDeviceWidth());
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.setDuration(350L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.adapter.DashboardStateroomAdapter.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator anim) {
                super.onAnimationEnd(anim);
                DashboardStateroomAdapter.this.removeItem(5);
            }
        });
        objectAnimatorOfFloat.start();
    }

    public void showLottie(final View view) {
        final ViewGroup viewGroup = (ViewGroup) view;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup.getChildAt(0), (Property<View, Float>) View.ALPHA, 0.0f);
        objectAnimatorOfFloat.setDuration(350L);
        objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.adapter.DashboardStateroomAdapter.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                DashboardStateroomAdapter.this.acknowledgementLottie = new LoadLottieAnimationView(viewGroup.getContext());
                viewGroup.addView(DashboardStateroomAdapter.this.acknowledgementLottie);
                DashboardStateroomAdapter.this.acknowledgementLottie.playLottie("Acknowledgement_Android.json", true);
                DashboardStateroomAdapter.this.acknowledgementLottie.addAnimatorListener(new AnimatorListenerAdapter() { // from class: com.go.disney.disneycruise.athome.adapter.DashboardStateroomAdapter.2.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animation2) {
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        DashboardStateroomAdapter.this.removeCard(view);
                    }
                });
            }
        });
        objectAnimatorOfFloat.start();
    }

    public void doAcknowledgeCard(int cardType) {
        StackedCardsDelegate stackedCardsDelegate = this.stackedCardDelegate;
        if (stackedCardsDelegate != null) {
            stackedCardsDelegate.doAcknowledgeCard(this.cardData.getConfirmationNo(), cardType);
        }
    }

    private boolean isSailingDay(Item selectedItem) {
        return DateUtils.parseLocalDate(selectedItem.getStartDate()).equals(AtHomeDateUtils.getCurrentDateNoTime()) && this.isAtHomeOnBoardTransitionFeatureEnabled;
    }
}
