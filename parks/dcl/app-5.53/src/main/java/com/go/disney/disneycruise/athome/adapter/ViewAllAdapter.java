package com.go.disney.disneycruise.athome.adapter;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.adapter.delegate.AirCardDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.DynamicSpaceDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.OCICardDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardAcknowledgmentDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardMakePaymentDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.PrimaryCardOLCIDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.ProhibitedItemsCardDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.SecondaryCardDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.ViewAllHeaderDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.ViewAllLottieDelegate;
import com.go.disney.disneycruise.athome.adapter.delegate.ViewAllSecondaryCardDelegate;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.cards.Card;
import com.go.disney.disneycruise.athome.dashboard.jounrneytool.listeners.SecondaryCardListener;
import com.go.disney.disneycruise.athome.data.primarycard.OCICardModel;
import com.go.disney.disneycruise.athome.data.primarycard.OLCICardModel;
import com.go.disney.disneycruise.athome.data.primarycard.PaymentCardModel;
import com.go.disney.disneycruise.athome.model.ProhibitedItemsCardModel;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.OnlineCheckIn;
import com.go.disney.disneycruise.athome.model.reservation.ResProfile;
import com.go.disney.disneycruise.athome.model.secondarycard.CustomCardData;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.ReservationUtils;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ViewAllAdapter extends MultiViewTypeAdapter {
    private AtHomeAnalytics atHomeAnalytics;
    private AtHomeConfigPreference atHomeConfigPreference;
    private CustomCardData cardData;
    private Context context;
    private int[] cruiseEssentials = {R.string.icon_cruise_essentials, R.string.cruise_essentials};
    private int[] cruiseOptions = {R.string.icon_cruise_options, R.string.cruise_options};
    private boolean isOlciEnabled;
    private boolean isOlciUKEnabled;
    private PrimaryCardAcknowledgmentDelegate primaryCardAcknowledgmentDelegate;
    private PrimaryCardMakePaymentDelegate primaryCardMakePaymentDelegate;
    private List<ResProfile> profiles;
    private Item selectedItem;

    public ViewAllAdapter(CustomCardData customCardData, Item item, List<ResProfile> profiles, PrimaryCardMakePaymentDelegate.PrimaryCardPaymentListener primaryCardPaymentListener, PrimaryCardAcknowledgmentDelegate.PrimaryCardAcknowledgmentListener primaryCardAcknowledgmentListener, PrimaryCardOLCIDelegate.PrimaryCardCheckInListener primaryCardCheckInListener, SecondaryCardListener secondaryCardListener, AtHomeAnalytics atHomeAnalytics, AtHomeConfigPreference atHomeConfigPreference, DelegateClickEventListener delegateClickEventListener, Context context) {
        this.cardData = customCardData;
        this.selectedItem = item;
        this.profiles = profiles;
        this.isOlciEnabled = atHomeConfigPreference.isOlciEnabled();
        this.isOlciUKEnabled = atHomeConfigPreference.isOlciUKEnabled();
        this.atHomeAnalytics = atHomeAnalytics;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.primaryCardMakePaymentDelegate = new PrimaryCardMakePaymentDelegate(this.cardData, this.selectedItem, this.profiles, primaryCardPaymentListener);
        this.primaryCardAcknowledgmentDelegate = new PrimaryCardAcknowledgmentDelegate(this.selectedItem, this.profiles, primaryCardAcknowledgmentListener);
        this.context = context;
        putDelegate(29, new ViewAllLottieDelegate());
        putDelegate(30, new ViewAllHeaderDelegate());
        putDelegate(9, this.primaryCardMakePaymentDelegate);
        putDelegate(11, new PrimaryCardOLCIDelegate(primaryCardCheckInListener, atHomeConfigPreference.isOlciUKEnabled()));
        putDelegate(44, new ProhibitedItemsCardDelegate(item.getProhibitedItemsModel(), this.selectedItem.getSailingAsset().getResShip().getName(), delegateClickEventListener));
        putDelegate(10, this.primaryCardAcknowledgmentDelegate);
        putDelegate(19, new SecondaryCardDelegate(this.cardData, secondaryCardListener));
        putDelegate(17, new AirCardDelegate(this.cardData, secondaryCardListener));
        putDelegate(14, new ViewAllSecondaryCardDelegate(this.cardData, secondaryCardListener));
        putDelegate(12, new DynamicSpaceDelegate());
        putDelegate(40, new ViewAllSecondaryCardDelegate(this.cardData, secondaryCardListener));
        putDelegate(51, new OCICardDelegate(delegateClickEventListener, atHomeConfigPreference.getOciUrl()));
    }

    public void addItems(List<Card> secondaryCards, boolean isProhibitedItemsCardAcknowledged) {
        clearItemList();
        addItem(29, null);
        addItem(30, this.cruiseEssentials);
        PaymentCardModel paymentCardModel = new PaymentCardModel(this.cardData.isFreezeWindow(), this.cardData.getDirectBooking(), this.cardData.getDueBalance(), this.cardData.getDueDate(), this.cardData.getForeignCurrency(), this.cardData.isPaymentModifiable(), this.atHomeAnalytics);
        if (paymentCardModel.isAcknowledged()) {
            addItem(10, paymentCardModel);
        } else {
            addItem(9, paymentCardModel);
        }
        OnlineCheckIn onlineCheckin = this.selectedItem.getOnlineCheckin();
        if (this.atHomeConfigPreference.isFeatureOciEnabled()) {
            addItem(51, new OCICardModel(this.selectedItem.getMyOnlineCheckIn(), this.selectedItem.getOnlineCheckin()));
        } else if (onlineCheckin != null) {
            OLCICardModel oLCICardModel = new OLCICardModel(onlineCheckin, ReservationUtils.getReasonIfActivityBookIsNotNull(this.selectedItem), this.isOlciEnabled, this.atHomeAnalytics, this.isOlciUKEnabled);
            if (oLCICardModel.isAcknowledged()) {
                addItem(10, oLCICardModel);
            } else {
                addItem(11, oLCICardModel);
            }
        }
        if (this.selectedItem.getProhibitedItemsModel() != null) {
            addItem(44, new ProhibitedItemsCardModel(isProhibitedItemsCardAcknowledged, true));
        }
        addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, com.disney.wdpro.R.dimen.margin_small));
        addItem(30, this.cruiseOptions);
        for (Card card : secondaryCards) {
            int cardType = card.getCardType();
            int i = 14;
            if (cardType != 14 || !this.atHomeConfigPreference.isDiningWaitlistFeatureEnabled() || card.getCardRules().getDashboardCardDetails() == null) {
                i = 40;
                if (cardType != 40 || !this.atHomeConfigPreference.isPrePaidGratuitiesFeatureEnabled() || card.getCardRules().getDashboardCardDetails() == null) {
                    i = 17;
                    if (cardType != 17) {
                        i = 19;
                    }
                }
            }
            addItem(i, card);
        }
        addItem(12, new DynamicSpaceDelegate.Dimension(Constants.HEIGHT, 0, R$dimen.height40));
    }

    public void setSelectedItem(Item selectedItem) {
        this.selectedItem = selectedItem;
        this.primaryCardMakePaymentDelegate.setItem(selectedItem);
        this.primaryCardAcknowledgmentDelegate.setItem(selectedItem);
    }

    public void setCardData(CustomCardData cardData) {
        this.cardData = cardData;
    }

    public void setProfiles(List<ResProfile> profiles) {
        this.profiles = profiles;
    }

    public void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        if (holder instanceof SecondaryCardDelegate.ViewHolder) {
            ((SecondaryCardDelegate.ViewHolder) holder).resumeAnimation();
        }
        if (holder instanceof AirCardDelegate.ViewHolder) {
            ((AirCardDelegate.ViewHolder) holder).resumeAnimation();
        }
    }
}
