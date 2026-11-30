package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import android.app.Activity;
import android.net.Uri;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionDetailsResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ErrorContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.Header;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.TermsAndConditionsSection;
import com.disney.wdpro.eservices_ui.olci.manager.CheckInManager;
import com.disney.wdpro.eservices_ui.olci.manager.OlciStaticContentManager;
import com.disney.wdpro.eservices_ui.olci.mvp.model.ReviewModel;
import com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView;
import com.disney.wdpro.eservices_ui.olci.mvp.view.ReviewView;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.AddressAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.CreditCardAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.PetPolicyAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.PinsRecyclerAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.ReviewViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewArrivalAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewMagicBandsAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewNotificationsAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewRequestsAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewServiceYourWayAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewTermsAdapter;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.disney.wdpro.eservices_ui.olci.utils.ResortCacheUtils;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.itinerary_cache.domain.interactor.UpdateItineraryItemInteractor;
import com.disney.wdpro.itinerary_cache.domain.interactor.transaction.UpdateItineraryItemTransaction;
import com.disney.wdpro.itinerary_cache.domain.model.UpdateItineraryItemEvent;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.sticky.StickyEventListener;
import com.disney.wdpro.support.dialog.p;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import gp.x;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 |2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f:\u0001|B1\b\u0007\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010#\u001a\u00020*2\b\u0010\u001f\u001a\u0004\u0018\u00010+H\u0016J\b\u0010,\u001a\u00020*H\u0016J\b\u0010-\u001a\u00020*H\u0016J\u0010\u0010.\u001a\u00020*2\u0006\u0010/\u001a\u000200H\u0016J\u0010\u00101\u001a\u00020*2\u0006\u0010/\u001a\u000200H\u0016J\b\u00102\u001a\u00020*H\u0016J\u0012\u00103\u001a\u00020*2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u00106\u001a\u00020*H\u0016J\u0012\u00107\u001a\u00020*2\b\u00108\u001a\u0004\u0018\u000109H\u0012J\b\u0010:\u001a\u00020*H\u0016J\b\u0010;\u001a\u00020*H\u0016J\b\u0010<\u001a\u00020*H\u0016J\b\u0010=\u001a\u00020*H\u0016J\b\u0010>\u001a\u00020*H\u0016J\b\u0010?\u001a\u00020*H\u0016J\b\u0010@\u001a\u00020*H\u0016J\u0012\u0010A\u001a\u00020&2\b\u00108\u001a\u0004\u0018\u000109H\u0012J\b\u0010B\u001a\u00020*H\u0016J\b\u0010C\u001a\u00020*H\u0016J\b\u0010D\u001a\u00020*H\u0016J\b\u0010E\u001a\u00020*H\u0016J\b\u0010F\u001a\u00020*H\u0016J\u0010\u0010G\u001a\u00020*2\u0006\u0010H\u001a\u00020IH\u0017J\u0010\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020KH\u0016J\u0018\u0010M\u001a\u00020K2\u0006\u0010N\u001a\u00020K2\u0006\u0010L\u001a\u00020KH\u0016J\u0012\u0010O\u001a\u00020*2\b\u00108\u001a\u0004\u0018\u000109H\u0012J\u0012\u0010P\u001a\u00020*2\b\u0010H\u001a\u0004\u0018\u00010QH\u0017J\u001c\u0010R\u001a\u00020*2\b\b\u0001\u0010S\u001a\u00020T2\b\b\u0001\u0010U\u001a\u00020TH\u0012J\b\u0010V\u001a\u00020*H\u0016J\b\u0010W\u001a\u00020*H\u0016J\b\u0010X\u001a\u00020*H\u0016J\b\u0010Y\u001a\u00020*H\u0016J\b\u0010Z\u001a\u00020*H\u0016J\b\u0010[\u001a\u00020*H\u0016J\u0012\u0010\\\u001a\u00020*2\b\u0010]\u001a\u0004\u0018\u00010KH\u0016J\u0012\u0010^\u001a\u00020*2\b\u0010_\u001a\u0004\u0018\u00010KH\u0016J\b\u0010`\u001a\u00020KH\u0016J\u0010\u0010a\u001a\u00020*2\u0006\u0010H\u001a\u00020bH\u0017J\u0010\u0010c\u001a\u00020*2\u0006\u0010H\u001a\u00020dH\u0017J\u0010\u0010e\u001a\u00020*2\u0006\u0010H\u001a\u00020fH\u0017J\u0010\u0010g\u001a\u00020*2\u0006\u0010H\u001a\u00020hH\u0017J\u0012\u0010i\u001a\u00020*2\b\u0010j\u001a\u0004\u0018\u00010KH\u0016J\u0010\u0010k\u001a\u00020*2\u0006\u0010l\u001a\u00020&H\u0016J\b\u0010m\u001a\u00020*H\u0016J\b\u0010n\u001a\u00020*H\u0016J\b\u0010o\u001a\u00020*H\u0016J\u0010\u0010p\u001a\u00020*2\u0006\u0010H\u001a\u00020qH\u0017J\b\u0010r\u001a\u00020*H\u0016J\b\u0010s\u001a\u00020*H\u0016J\b\u0010t\u001a\u00020*H\u0016J\u0010\u0010u\u001a\u00020*2\u0006\u0010H\u001a\u00020vH\u0017J\b\u0010w\u001a\u00020*H\u0016J\u0010\u0010x\u001a\u00020*2\u0006\u0010H\u001a\u00020yH\u0017J\u0012\u0010z\u001a\u00020*2\b\u0010U\u001a\u0004\u0018\u00010KH\u0016J\b\u0010{\u001a\u00020*H\u0016R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000f\u001a\u00020\u0010X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u0011\u001a\u00020\u0012X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0092\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010%\u001a\u00020&X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010'\"\u0004\b(\u0010)¨\u0006}"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/ReviewPresenter;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/OlciBasePresenter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewTermsAdapter$TermsConditionsListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/AddressAdapter$AddressAdapterListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter$CreditCardAdapterListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewArrivalAdapter$ResortArrivalAdapterListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewRequestsAdapter$RequestsListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewNotificationsAdapter$NotificationsListener;", "Lcom/disney/wdpro/sticky/StickyEventListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewMagicBandsAdapter$EditMagicBandsListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewServiceYourWayAdapter$ReviewServiceYourWayListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PinsRecyclerAdapter$PinAdapterListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PetPolicyAdapter$PetPolicyAdapterListener;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/ReviewModel;", "adapter", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewAdapter;", "updateItineraryItemInteractor", "Lcom/disney/wdpro/itinerary_cache/domain/interactor/UpdateItineraryItemInteractor;", "resortCacheUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/ResortCacheUtils;", "accessManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/model/ReviewModel;Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewAdapter;Lcom/disney/wdpro/itinerary_cache/domain/interactor/UpdateItineraryItemInteractor;Lcom/disney/wdpro/eservices_ui/olci/utils/ResortCacheUtils;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;)V", "getModel", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/model/ReviewModel;", "getAdapter", "()Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewAdapter;", "setAdapter", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/review/ReviewAdapter;)V", "view", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/ReviewView;", "getView", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/view/ReviewView;", "setView", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/view/ReviewView;)V", "isUserReachedBottomScreen", "", "()Z", "setUserReachedBottomScreen", "(Z)V", "", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/OlciView;", "addListeners", "removeListeners", "register", "bus", "Lcom/squareup/otto/StickyEventBus;", "unregister", "setPaymentFragmentNull", "updateHeader", "header", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Header;", "updateAdapter", "setupAdapter", "activity", "Landroid/app/Activity;", "onTermsConditionsTap", "onEditArrivalTimeSelected", "onAddAddressPressed", "onEditAddressTap", "onEditNotificationsTap", "onPrivacyPolicyTap", "onEditMagicBandsTap", "shouldShowDpayView", "bottomScreenReached", "validateCreditCard", "onUseDifferentCard", "onViewPaymentDetailsExpanded", "onEditRequestSelected", "onCheckInDataSent", MMEConstants.CUSTOM_INFO_LOG, "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$PostCheckInEvent;", "getPostSaveErrorTitle", "", "postSaveError", "getPostSaveErrorMessage", "postSaveErrorTitle", "updateResortItem", "onReservationCacheUpdated", "Lcom/disney/wdpro/itinerary_cache/domain/model/UpdateItineraryItemEvent;", "hideContentAndShowErrorMessageRetry", "title", "", CallDialogFragment.MESSAGE_ARGS, "onAgreeButtonPressed", "startNetworkMonitoring", "stopNetworkMonitoring", "trackState", "trackReviewDismissButton", "trackReviewBackButton", "setListenerId", "stickyListenerId", "onUpdateSection", "section", "getStickyListenerId", "onResortReservationFetched", "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager$ResortEvent;", "onCheckInInfoFetched", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$CheckInEvent;", "onProfileFetched", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "onOlciStaticContentFetched", "Lcom/disney/wdpro/eservices_ui/olci/manager/OlciStaticContentManager$OlciStaticContentEvent;", "onLearnMoreAboutServiceYourWayTap", "url", "onAdditionalDetailsTap", "isExpanded", "onAddPetPolicyTap", "onEditPetPolicyTap", "onEditServiceYourWayTap", "onFinderItemRetrieved", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager$FinderItemEvent;", "onAddPin", "requestFocusOnCardView", "requestFocusOnPinView", "onPaymentSessionEstablished", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$PaymentSessionEvent;", "retrievePaymentSessionDetails", "onRetrievedSessionDetails", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$PaymentSessionDetailsEvent;", "trackOnCardsProcessedError", "updateCreditCardNorgi", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReviewPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewPresenter.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/presenter/ReviewPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,604:1\n1740#2,3:605\n1#3:608\n*S KotlinDebug\n*F\n+ 1 ReviewPresenter.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/presenter/ReviewPresenter\n*L\n236#1:605,3\n*E\n"})
public class ReviewPresenter extends OlciBasePresenter implements ReviewTermsAdapter.TermsConditionsListener, AddressAdapter.AddressAdapterListener, CreditCardAdapter.CreditCardAdapterListener, ReviewArrivalAdapter.ResortArrivalAdapterListener, ReviewRequestsAdapter.RequestsListener, ReviewNotificationsAdapter.NotificationsListener, StickyEventListener, ReviewMagicBandsAdapter.EditMagicBandsListener, ReviewServiceYourWayAdapter.ReviewServiceYourWayListener, PinsRecyclerAdapter.PinAdapterListener, PetPolicyAdapter.PetPolicyAdapterListener {

    @NotNull
    public static final String EDIT_ADDRESS = "address";

    @NotNull
    public static final String EDIT_ARRIVAL_TIME = "arrival_time";

    @NotNull
    public static final String EDIT_HOUSEKEEPING = "housekeeping";

    @NotNull
    public static final String EDIT_MAGICBANDS = "magicbands";

    @NotNull
    public static final String EDIT_MESSAGES = "messages";

    @NotNull
    public static final String EDIT_ROOM_LOCATION = "room_location";

    @NotNull
    private ReviewAdapter adapter;
    private boolean isUserReachedBottomScreen;

    @NotNull
    private final ReviewModel model;

    @NotNull
    private final ResortCacheUtils resortCacheUtils;

    @NotNull
    private final UpdateItineraryItemInteractor updateItineraryItemInteractor;

    @Nullable
    private ReviewView view;
    public static final int $stable = 8;

    @JvmField
    @NotNull
    public static final OlciAnalyticsUtils.SYWCategory TRACK_CATEGORY = OlciAnalyticsUtils.SYWCategory.REVIEW;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ReviewPresenter(@NotNull ReviewModel reviewModel, @NotNull ReviewAdapter reviewAdapter, @NotNull UpdateItineraryItemInteractor updateItineraryItemInteractor, @NotNull ResortCacheUtils resortCacheUtils, @NotNull AccessManager accessManager) {
        super(reviewModel, accessManager);
        Intrinsics.checkNotNullParameter(reviewModel, MMEConstants.ML_MODEL);
        Intrinsics.checkNotNullParameter(reviewAdapter, "adapter");
        Intrinsics.checkNotNullParameter(updateItineraryItemInteractor, "updateItineraryItemInteractor");
        Intrinsics.checkNotNullParameter(resortCacheUtils, "resortCacheUtils");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        this.model = reviewModel;
        this.adapter = reviewAdapter;
        this.updateItineraryItemInteractor = updateItineraryItemInteractor;
        this.resortCacheUtils = resortCacheUtils;
    }

    private void hideContentAndShowErrorMessageRetry(int title, int message) {
        ReviewView view = getView();
        if (view != null) {
            view.showErrorRetryWithContent(title, message, new p.d() { // from class: com.disney.wdpro.eservices_ui.olci.mvp.presenter.ReviewPresenter.hideContentAndShowErrorMessageRetry.1
                public void onErrorBannerDismiss(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                }

                public void onErrorBannerRetry(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    ReviewPresenter.this.onAgreeButtonPressed();
                }
            });
        }
    }

    private void setupAdapter(Activity activity) {
        if (!getModel().hasProfileInfos(activity)) {
            getAdapter().removeRequestsAdapter();
        }
        if (getAdapter().isSYWSectionVisible() && !getModel().isServiceYourWayEnabled(activity)) {
            getAdapter().removeSYWSection();
        }
        if (!getModel().hasShowOlciEtaEnabled(activity)) {
            getAdapter().removeArrivalTimeSection();
        }
        if (getModel().resortAllowPets(activity)) {
            return;
        }
        getAdapter().removePetPolicySection();
    }

    private boolean shouldShowDpayView(Activity activity) {
        return !getModel().getShouldShowDpayView(activity).booleanValue() || getModel().hasDpayCard(activity);
    }

    private void updateResortItem(Activity activity) {
        ResortItem resortItem = getModel().getResortItem(activity != null ? activity.getIntent() : null);
        if (resortItem != null) {
            this.updateItineraryItemInteractor.execute(new UpdateItineraryItemTransaction.Builder(resortItem, this.resortCacheUtils.updateResortItemOlciStatus(resortItem)).build());
        }
    }

    public void addListeners() {
        getAdapter().setTermsConditionsListener(this);
        getAdapter().setResortArrivalAdapterListener(this);
        getAdapter().setAddressListener(this);
        getAdapter().setPetPolicyListener(this);
        getAdapter().setCreditCardAdapterListener(this);
        getAdapter().setRequestsListener(this);
        getAdapter().setNotificationsListener(this);
        getAdapter().setEditMagicBandsListener(this);
        getAdapter().setServiceYourWayListener(this);
        getAdapter().setPinAdapterListener(this);
    }

    public void bottomScreenReached() {
        ReviewView view = getView();
        if (view != null) {
            List listListOf = CollectionsKt.listOf(new Boolean[]{Boolean.valueOf(!view.agreeButtonIsEnabled()), Boolean.valueOf(shouldShowDpayView(getActivity())), Boolean.valueOf(getModel().isAddressDataValid(view.getActivity())), Boolean.valueOf(getModel().hasPinsEstablished(view.getActivity()) || !getModel().hasPinsToSetForTwoYearsAndOlder(view.getActivity()))});
            if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
                Iterator it = listListOf.iterator();
                while (it.hasNext()) {
                    if (!((Boolean) it.next()).booleanValue()) {
                        return;
                    }
                }
            }
            setUserReachedBottomScreen(true);
            view.enableCtaButton();
        }
    }

    @NotNull
    public ReviewAdapter getAdapter() {
        return this.adapter;
    }

    @NotNull
    public ReviewModel getModel() {
        return this.model;
    }

    @NotNull
    public String getPostSaveErrorMessage(@NotNull String postSaveErrorTitle, @NotNull String postSaveError) {
        Intrinsics.checkNotNullParameter(postSaveErrorTitle, "postSaveErrorTitle");
        Intrinsics.checkNotNullParameter(postSaveError, "postSaveError");
        String strSubstring = postSaveError.substring(postSaveErrorTitle.length() + 2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    public String getPostSaveErrorTitle(@NotNull String postSaveError) {
        Intrinsics.checkNotNullParameter(postSaveError, "postSaveError");
        String strSubstring = postSaveError.substring(0, StringsKt.indexOf$default(postSaveError, ".", 0, false, 6, (Object) null));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @NotNull
    public String getStickyListenerId() {
        return getModel().getStickyListenerId();
    }

    @Nullable
    public ReviewView getView() {
        return this.view;
    }

    /* JADX INFO: renamed from: isUserReachedBottomScreen, reason: from getter */
    public boolean getIsUserReachedBottomScreen() {
        return this.isUserReachedBottomScreen;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.AddressAdapter.AddressAdapterListener
    public void onAddAddressPressed() {
        getView();
        ReviewModel model = getModel();
        ReviewView view = getView();
        model.trackEditAddress(view != null ? view.getActivity() : null);
        ReviewView view2 = getView();
        if (view2 != null) {
            view2.navigateToAddressEditScreen();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.PetPolicyAdapter.PetPolicyAdapterListener
    public void onAddPetPolicyTap() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.PinsRecyclerAdapter.PinAdapterListener
    public void onAddPin() {
        ReviewView view = getView();
        if (view != null) {
            view.navigateToPinsScreen();
            getModel().trackSetPinsButton(view.getActivity());
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.ServiceYourWayListener
    public void onAdditionalDetailsTap(boolean isExpanded) {
        ReviewView view = getView();
        if (view != null) {
            if (isExpanded) {
                getModel().trackServiceYourWayEvent(view.getActivity(), OlciAnalyticsUtils.SYWEvent.ADDITIONAL_COL_TAP, TRACK_CATEGORY);
            } else {
                getModel().trackServiceYourWayEvent(view.getActivity(), OlciAnalyticsUtils.SYWEvent.ADDITIONAL_EXP_TAP, TRACK_CATEGORY);
            }
        }
    }

    public void onAgreeButtonPressed() {
        ReviewView view = getView();
        if (view != null) {
            getModel().trackSubmit(view.getActivity());
            if (getModel().hasNetworkConnection()) {
                view.hideContent();
                if (getModel().getShouldShowDpayView(getActivity()).booleanValue()) {
                    getAdapter().processCards();
                } else {
                    getModel().sendCheckInData(view.getActivity());
                }
            }
        }
    }

    @Subscribe
    public void onCheckInDataSent(@NotNull CheckInManager.PostCheckInEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        ReviewView view = getView();
        if (view != null) {
            Activity activity = view.getActivity();
            CheckInStaticContent olciStaticContent = getModel().getOlciStaticContent(activity);
            ErrorContent errorContent = olciStaticContent != null ? olciStaticContent.getErrorContent() : null;
            if (event.isSuccess()) {
                getModel().trackStateOnSuccessfulCheckIn(activity);
                updateResortItem(activity);
                getModel().trackCheckInSourceProcess(Boolean.TRUE, getModel().getReservationNumber(activity.getIntent()), getModel().getCheckInSourceProcess(activity.getIntent()));
                return;
            }
            if (getModel().isFolioError(event.getThrowable())) {
                view.showContent();
                String folioError = getModel().getFolioError(event.getThrowable());
                if (folioError != null) {
                    view.showErrorBanner(folioError);
                }
                getModel().trackCheckInSourceProcess(Boolean.FALSE, getModel().getReservationNumber(activity.getIntent()), getModel().getCheckInSourceProcess(activity.getIntent()));
                return;
            }
            if (getModel().isRoomCheckInGDSError(event.getThrowable())) {
                view.showContent();
                getModel().trackCheckInSourceProcess(Boolean.FALSE, getModel().getReservationNumber(activity.getIntent()), getModel().getCheckInSourceProcess(activity.getIntent()));
                return;
            }
            view.showContent();
            if (errorContent != null) {
                String postSaveError = errorContent.getPostSaveError();
                String postSaveErrorTitle = getPostSaveErrorTitle(postSaveError);
                view.showFatalErrorBanner(postSaveErrorTitle, getPostSaveErrorMessage(postSaveErrorTitle, postSaveError));
            }
            getModel().trackCheckInSourceProcess(Boolean.FALSE, getModel().getReservationNumber(activity.getIntent()), getModel().getCheckInSourceProcess(activity.getIntent()));
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.presenter.OlciBasePresenter
    @Subscribe
    public void onCheckInInfoFetched(@NotNull CheckInManager.CheckInEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        super.onCheckInInfoFetched(event);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.AddressAdapter.AddressAdapterListener
    public void onEditAddressTap() {
        getView();
        ReviewModel model = getModel();
        ReviewView view = getView();
        model.trackEditAddress(view != null ? view.getActivity() : null);
        ReviewView view2 = getView();
        if (view2 != null) {
            view2.navigateToAddressEditScreen();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewArrivalAdapter.ResortArrivalAdapterListener
    public void onEditArrivalTimeSelected() {
        ReviewView view = getView();
        if (view != null) {
            getModel().trackReviewEditResortArrival(view.getActivity());
            view.navigateToEditArrivalTime();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewMagicBandsAdapter.EditMagicBandsListener
    public void onEditMagicBandsTap() {
        ReviewView view = getView();
        if (view != null) {
            getModel().trackMagicBandsEditOrder(view.getActivity());
            view.navigateToEditMagicBandsScreen();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewNotificationsAdapter.NotificationsListener
    public void onEditNotificationsTap() {
        getView();
        ReviewModel model = getModel();
        ReviewView view = getView();
        model.trackReviewEditRoomNotification(view != null ? view.getActivity() : null);
        ReviewView view2 = getView();
        if (view2 != null) {
            view2.navigateToEditNotificationsScreen();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.PetPolicyAdapter.PetPolicyAdapterListener
    public void onEditPetPolicyTap() {
        ReviewView view = getView();
        if (view != null) {
            view.navigateToEditPetPolicyScreen();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewRequestsAdapter.RequestsListener
    public void onEditRequestSelected() {
        ReviewView view = getView();
        if (view != null) {
            getModel().trackReviewEditRoomLocationRequest(view.getActivity());
            view.navigateToRoomLocationRequestScreen();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewServiceYourWayAdapter.ReviewServiceYourWayListener
    public void onEditServiceYourWayTap() {
        ReviewView view = getView();
        if (view != null) {
            view.navigateToEditServiceYourWay();
            getModel().trackServiceYourWayEvent(view.getActivity(), OlciAnalyticsUtils.SYWEvent.EDIT_TAP, TRACK_CATEGORY);
        }
    }

    @Subscribe
    public void onFinderItemRetrieved(@NotNull CommonsManager.FinderItemEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        ReviewView view = getView();
        if (view != null) {
            Object payload = event.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            view.navigateToFinderDetailWithFacility((x) payload);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.ServiceYourWayListener
    public void onLearnMoreAboutServiceYourWayTap(@Nullable String url) {
        ReviewView view = getView();
        if (view != null) {
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            view.openWebPage(uri);
            getModel().trackServiceYourWayEvent(view.getActivity(), OlciAnalyticsUtils.SYWEvent.LEARN_MORE_TAP, TRACK_CATEGORY);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.presenter.OlciBasePresenter
    @Subscribe
    public void onOlciStaticContentFetched(@NotNull OlciStaticContentManager.OlciStaticContentEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        super.onOlciStaticContentFetched(event);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.presenter.OlciBasePresenter
    @Subscribe
    public void onPaymentSessionEstablished(@NotNull CheckInManager.PaymentSessionEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        super.onPaymentSessionEstablished(event);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewNotificationsAdapter.NotificationsListener
    public void onPrivacyPolicyTap() {
        ReviewView view = getView();
        if (view != null) {
            Uri privacyUrl = getModel().getPrivacyUrl(view.getActivity());
            if (privacyUrl == null) {
                privacyUrl = Uri.parse("");
            }
            Intrinsics.checkNotNull(privacyUrl);
            view.openWebPage(privacyUrl);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.presenter.OlciBasePresenter
    @Subscribe
    public void onProfileFetched(@NotNull ProfileManager.ProfileDataEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        super.onProfileFetched(event);
        ReviewView view = getView();
        if (view != null) {
            view.checkUpdateSection();
        }
    }

    @Subscribe
    public void onReservationCacheUpdated(@Nullable UpdateItineraryItemEvent event) {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.presenter.OlciBasePresenter
    @Subscribe
    public void onResortReservationFetched(@NotNull ResortManager.ResortEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        super.onResortReservationFetched(event);
    }

    @Subscribe
    public void onRetrievedSessionDetails(@NotNull CheckInManager.PaymentSessionDetailsEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        ReviewView view = getView();
        if (view != null) {
            setActivity(view.getActivity());
            if (!event.isSuccess()) {
                view.showContent();
                getActivity();
            } else {
                getModel().saveSessionDetails(getActivity(), (PaymentSessionDetailsResponse) event.getPayload());
                getModel().saveSessionDetailsCard(getActivity());
                getModel().sendCheckInData(getActivity());
            }
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.review.ReviewTermsAdapter.TermsConditionsListener
    public void onTermsConditionsTap() {
        ReviewView view = getView();
        if (view != null) {
            getModel().trackTermsAndConditions(view.getActivity());
            view.navigateToTermsConditionsScreen();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void onUpdateSection(@Nullable String section) {
        ReviewModel model = getModel();
        ReviewView view = getView();
        ReviewViewModel reviewViewModel = model.getReviewViewModel(view != null ? view.getActivity() : null);
        if (section != null) {
            switch (section.hashCode()) {
                case -1786571111:
                    if (section.equals(EDIT_ROOM_LOCATION) && getModel().hasProfileInfos(getActivity())) {
                        onEditRequestSelected();
                    }
                    break;
                case -1177422051:
                    if (section.equals(EDIT_HOUSEKEEPING) && getModel().isServiceYourWayEnabled(getActivity())) {
                        onEditServiceYourWayTap();
                    }
                    break;
                case -1147692044:
                    if (section.equals("address")) {
                        onEditAddressTap();
                    }
                    break;
                case -462094004:
                    if (section.equals("messages")) {
                        onEditNotificationsTap();
                    }
                    break;
                case 1572674385:
                    if (section.equals(EDIT_MAGICBANDS) && reviewViewModel.getIsAllowedMagicBandsOrderModification()) {
                        onEditMagicBandsTap();
                    }
                    break;
                case 2075179859:
                    if (section.equals(EDIT_ARRIVAL_TIME) && !reviewViewModel.getIsDmeAccommodation()) {
                        onEditArrivalTimeSelected();
                    }
                    break;
            }
        }
        ReviewView view2 = getView();
        if (view2 != null) {
            view2.clearUpdateSection();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.CreditCardAdapter.CreditCardAdapterListener
    public void onUseDifferentCard() {
        ReviewView view = getView();
        if (view != null) {
            getModel().trackUseDifferentCard(view.getActivity());
            view.disableCtaButton();
            getModel().setShouldShowDpayView(view.getActivity(), true);
            if (getModel().hasEstablishSessionParameters(getActivity())) {
                getAdapter().showDpayView();
            } else {
                getModel().establishPaymentSession(view.getActivity());
            }
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.CreditCardAdapter.CreditCardAdapterListener
    public void onViewPaymentDetailsExpanded() {
        ReviewView view = getView();
        if (view != null) {
            getModel().trackReviewViewPaymentDetails(view.getActivity());
        }
    }

    public void register(@NotNull StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        bus.register(this);
    }

    public void removeListeners() {
        getAdapter().setTermsConditionsListener(null);
        getAdapter().setResortArrivalAdapterListener(null);
        getAdapter().setAddressListener(null);
        getAdapter().setPetPolicyListener(null);
        getAdapter().setCreditCardAdapterListener(null);
        getAdapter().setRequestsListener(null);
        getAdapter().setNotificationsListener(null);
        getAdapter().setEditMagicBandsListener(null);
        getAdapter().setServiceYourWayListener(null);
        getAdapter().setPinAdapterListener(null);
    }

    public void requestFocusOnCardView() {
        getAdapter().requestFocusOnCardView();
    }

    public void requestFocusOnPinView() {
        getAdapter().requestFocusOnPinView();
    }

    public void retrievePaymentSessionDetails() {
        ReviewView view = getView();
        if (view != null) {
            setActivity(view.getActivity());
            getModel().retrievePaymentSessionDetails(getActivity());
        }
    }

    public void setAdapter(@NotNull ReviewAdapter reviewAdapter) {
        Intrinsics.checkNotNullParameter(reviewAdapter, "<set-?>");
        this.adapter = reviewAdapter;
    }

    public void setListenerId(@Nullable String stickyListenerId) {
        getModel().setStickyListenerId(stickyListenerId);
    }

    public void setPaymentFragmentNull() {
        getAdapter().setPaymentFragment(null);
    }

    public void setUserReachedBottomScreen(boolean z) {
        this.isUserReachedBottomScreen = z;
    }

    public void setView(@Nullable ReviewView reviewView) {
        this.view = reviewView;
    }

    public void startNetworkMonitoring() {
        getModel().startNetworkMonitoring();
    }

    public void stopNetworkMonitoring() {
        getModel().stopNetworkMonitoring();
    }

    public void trackOnCardsProcessedError(@Nullable String message) {
        ReviewView view = getView();
        if (view != null) {
            setActivity(view.getActivity());
            view.showContent();
            ReviewModel model = getModel();
            ReviewModel model2 = getModel();
            Activity activity = getActivity();
            model.trackDPayError(OlciNewRelicUtils.DPAY_CARD_ERROR, model2.getReservationNumber(activity != null ? activity.getIntent() : null), getModel().getSessionId(getActivity()), message);
        }
    }

    public void trackReviewBackButton() {
        ReviewView view = getView();
        if (view != null) {
            getModel().trackReviewBackButton(view.getActivity());
        }
    }

    public void trackReviewDismissButton() {
        ReviewView view = getView();
        if (view != null) {
            getModel().trackReviewDismissButton(view.getActivity());
        }
    }

    public void trackState() {
        ReviewView view = getView();
        if (view != null) {
            getModel().trackState(view.getActivity());
        }
    }

    public void unregister(@NotNull StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        bus.unregister(this);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.presenter.OlciBasePresenter
    public void updateAdapter() {
        String accept;
        ReviewView view = getView();
        if (view != null) {
            Activity activity = view.getActivity();
            ReviewViewModel reviewViewModel = getModel().getReviewViewModel(activity);
            Header header = reviewViewModel.getHeader();
            getAdapter().setFragmentManager(view.retrieveFragmentManager());
            getAdapter().setPaymentFragment(view.getPaymentFragment(getModel().getEstablishPaymentSessionDetails(activity)));
            getAdapter().setReviewViewModel(reviewViewModel);
            setupAdapter(activity);
            view.setRecyclerAdapter(getAdapter());
            updateHeader(header);
            TermsAndConditionsSection termsAndConditionsSection = reviewViewModel.getTermsAndConditionsSection();
            if (termsAndConditionsSection == null || (accept = termsAndConditionsSection.getAccept()) == null) {
                accept = "";
            }
            view.setButtonText(accept);
            view.showForm();
            if (getModel().hasPinsEstablished(activity) && !getModel().isPinScrolled(activity)) {
                view.requestFocusOnPinView();
                getModel().setPinScrolled(activity);
            }
            if (getModel().hasCardExtra(activity) && !getModel().isCardScrolled(activity)) {
                view.requestFocusOnCardView();
                getModel().setCardScrolled(activity);
            }
            if (!getModel().getShouldShowDpayView(activity).booleanValue() || getModel().hasDpayCard(activity)) {
                return;
            }
            view.disableCtaButton();
        }
    }

    public void updateCreditCardNorgi() {
        getAdapter().updateCreditCardNorgi();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.presenter.OlciBasePresenter
    public void updateHeader(@Nullable Header header) {
        String titleVacation;
        String titleVacationAccessibility;
        ReviewView view = getView();
        String str = "";
        if (view != null) {
            view.setTitleAndContentDescription("", "");
        }
        ReviewView view2 = getView();
        if (view2 != null) {
            if (header == null || (titleVacation = header.getTitleVacation()) == null) {
                titleVacation = "";
            }
            if (header != null && (titleVacationAccessibility = header.getTitleVacationAccessibility()) != null) {
                str = titleVacationAccessibility;
            }
            view2.setTitleAndContentDescription(titleVacation, str);
        }
    }

    public void validateCreditCard() {
        ReviewView view = getView();
        if (view != null) {
            if (shouldShowDpayView(getActivity()) && getIsUserReachedBottomScreen()) {
                view.enableCtaButton();
            } else {
                view.disableCtaButton();
            }
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.presenter.OlciBasePresenter
    public void setView(@Nullable OlciView view) {
        super.setView(view);
        setView(view instanceof ReviewView ? (ReviewView) view : null);
        if (view == null) {
            removeListeners();
        } else {
            addListeners();
        }
    }
}
