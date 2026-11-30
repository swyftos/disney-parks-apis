package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import android.app.Activity;
import android.content.Intent;
import android.telephony.PhoneNumberUtils;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.commons.utils.adapters.DisneyResortItem;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PreArrivalDepartureInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PreArrivalInfo;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.RoomCheckInDetails;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckInStaticContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CheckedInContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ErrorContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.Header;
import com.disney.wdpro.eservices_ui.olci.manager.CheckInManager;
import com.disney.wdpro.eservices_ui.olci.manager.OlciStaticContentManager;
import com.disney.wdpro.eservices_ui.olci.mvp.model.OlciModel;
import com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.utils.OlciNewRelicUtils;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.dialog.p;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H&J\u0012\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H&J\u0012\u0010\u0017\u001a\u00020\u00132\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\u0018\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0006\u0010\u001b\u001a\u00020\u0013J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u001c\u0010\u001f\u001a\u00020\u00132\b\b\u0001\u0010 \u001a\u00020!2\b\b\u0001\u0010\"\u001a\u00020!H\u0002J\u0012\u0010#\u001a\u00020\u00132\b\b\u0001\u0010\"\u001a\u00020!H\u0002J\u0010\u0010#\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020\u0013H\u0002J\u0010\u0010&\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020)H\u0016J\u001a\u0010*\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020)2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010+\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020,H\u0016J\u001c\u0010-\u001a\u00020\u00132\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010.\u001a\u0004\u0018\u00010$H\u0002J\u001a\u0010/\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020,2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\u0010\u00100\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u000201H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u00062"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/OlciBasePresenter;", "", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/OlciModel;", "accessManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/model/OlciModel;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;)V", "getAccessManager", "()Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "view", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/OlciView;", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "updateAdapter", "", "updateHeader", "header", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Header;", "setView", "setResortItem", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "loadData", "onResortReservationFetched", MMEConstants.CUSTOM_INFO_LOG, "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager$ResortEvent;", "hideContentAndShowErrorMessageRetry", "title", "", CallDialogFragment.MESSAGE_ARGS, "hideContentAndShowErrorMessage", "", "hideContent", "onOlciStaticContentFetched", "Lcom/disney/wdpro/eservices_ui/olci/manager/OlciStaticContentManager$OlciStaticContentEvent;", "onCheckInInfoFetched", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$CheckInEvent;", "loadProfileData", "onProfileFetched", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "saveProfileEmail", "emailNotification", "modelHasNetworkConnectionOnProfileFetched", "onPaymentSessionEstablished", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$PaymentSessionEvent;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOlciBasePresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OlciBasePresenter.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/presenter/OlciBasePresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,350:1\n1761#2,3:351\n1740#2,3:354\n*S KotlinDebug\n*F\n+ 1 OlciBasePresenter.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/presenter/OlciBasePresenter\n*L\n72#1:351,3\n197#1:354,3\n*E\n"})
public abstract class OlciBasePresenter {
    public static final int $stable = 8;

    @NotNull
    private final AccessManager accessManager;

    @Nullable
    private Activity activity;

    @NotNull
    private final OlciModel model;

    @Nullable
    private OlciView view;

    public OlciBasePresenter(@NotNull OlciModel olciModel, @NotNull AccessManager accessManager) {
        Intrinsics.checkNotNullParameter(olciModel, MMEConstants.ML_MODEL);
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        this.model = olciModel;
        this.accessManager = accessManager;
    }

    private final void hideContent() {
        OlciView olciView = this.view;
        if (olciView != null) {
            olciView.hideForm();
        }
    }

    private final void hideContentAndShowErrorMessage(int message) {
        hideContent();
        OlciView olciView = this.view;
        if (olciView != null) {
            olciView.showError(message);
        }
    }

    private final void hideContentAndShowErrorMessageRetry(int title, int message) {
        hideContent();
        OlciView olciView = this.view;
        if (olciView != null) {
            olciView.showErrorRetry(title, message, new p.d() { // from class: com.disney.wdpro.eservices_ui.olci.mvp.presenter.OlciBasePresenter.hideContentAndShowErrorMessageRetry.1
                public void onErrorBannerDismiss(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                }

                public void onErrorBannerRetry(String tag) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    OlciBasePresenter.this.loadData();
                }
            });
        }
    }

    private final void loadProfileData(CheckInManager.CheckInEvent event, Activity activity) {
        this.model.saveCheckInDetails(activity, (RoomCheckInDetails) event.getPayload());
        this.model.setRoomLocationRequestsOnCheckInData(activity);
        RoomCheckInDetails roomCheckInDetails = (RoomCheckInDetails) event.getPayload();
        String arrivalTime = null;
        PreArrivalInfo preArrivalInfo = roomCheckInDetails != null ? roomCheckInDetails.getPreArrivalInfo() : null;
        if (event.getPayload() != null && preArrivalInfo != null) {
            PreArrivalDepartureInfo preArrivalDepartureInfo = preArrivalInfo.getPreArrivalDepartureInfo();
            arrivalTime = preArrivalDepartureInfo != null ? preArrivalDepartureInfo.getArrivalTime() : null;
            preArrivalInfo.getEmailAddress();
            if (preArrivalInfo.getMobilePhoneNumber() != null) {
                this.model.setNotificationMobile(PhoneNumberUtils.formatNumber(preArrivalInfo.getMobilePhoneNumber(), Locale.US.getCountry()), activity);
            }
        }
        this.model.setArrivalTimeOnCheckInData(arrivalTime, activity);
        this.model.loadProfileData();
    }

    private final void modelHasNetworkConnectionOnProfileFetched(ProfileManager.ProfileDataEvent event, ResortItem resortItem) {
        Activity activity = this.activity;
        Intent intent = activity != null ? activity.getIntent() : null;
        if (intent != null) {
            intent.putExtra(ResortCheckInActivity.EXTRA_PROFILE, (Serializable) event.getPayload());
        }
        if (intent != null) {
            intent.putExtra(ResortCheckInActivity.EXTRA_PROFILE_ADDRESS, (Serializable) ((Profile) event.getPayload()).getBillingAddress());
        }
        saveProfileEmail(resortItem, this.model.getEmailNotification(this.activity));
        if (!this.model.getShouldShowDpayView(this.activity).booleanValue() || this.model.hasEstablishSessionParameters(this.activity)) {
            updateAdapter();
        } else {
            this.model.establishPaymentSession(this.activity);
        }
    }

    private final void saveProfileEmail(ResortItem resortItem, String emailNotification) {
        if (resortItem == null || resortItem.isOlciFlowCompleted(resortItem.getOlciEligibility())) {
            return;
        }
        if (emailNotification == null || emailNotification.length() == 0) {
            this.model.saveProfileEmail(this.activity);
        }
    }

    @NotNull
    public final AccessManager getAccessManager() {
        return this.accessManager;
    }

    @Nullable
    public final Activity getActivity() {
        return this.activity;
    }

    public final void loadData() {
        if (this.model.isFetchingData()) {
            return;
        }
        if (!this.model.isUserAuthenticated()) {
            OlciView olciView = this.view;
            if (olciView != null) {
                olciView.loginUser();
                return;
            }
            return;
        }
        OlciView olciView2 = this.view;
        this.activity = olciView2 != null ? olciView2.getActivity() : null;
        if (this.model.isLobbyCheckInValid().booleanValue()) {
            this.model.setLobbyCheckInExtra(this.activity);
        } else {
            this.model.resetLobbyCheckInExtra(this.activity);
        }
        OlciModel olciModel = this.model;
        Activity activity = this.activity;
        Boolean boolValueOf = Boolean.valueOf(!olciModel.hasResortItemExtra(activity != null ? activity.getIntent() : null));
        OlciModel olciModel2 = this.model;
        Activity activity2 = this.activity;
        List listListOf = CollectionsKt.listOf(new Boolean[]{boolValueOf, Boolean.valueOf(!olciModel2.isRoomCheckInDetailsLoaded(activity2 != null ? activity2.getIntent() : null)), Boolean.valueOf(!this.model.hasProfileExtra(this.activity)), Boolean.valueOf(!this.model.hasEstablishSessionParameters(this.activity) && this.model.getShouldShowDpayView(this.activity).booleanValue())});
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                if (((Boolean) it.next()).booleanValue()) {
                    if (!this.model.hasNetworkConnection()) {
                        OlciView olciView3 = this.view;
                        if (olciView3 != null) {
                            olciView3.hideForm();
                        }
                        OlciView olciView4 = this.view;
                        if (olciView4 != null) {
                            olciView4.showNetworkError();
                            return;
                        }
                        return;
                    }
                    OlciView olciView5 = this.view;
                    if (olciView5 != null) {
                        olciView5.hideForm();
                    }
                    OlciView olciView6 = this.view;
                    if (olciView6 != null) {
                        olciView6.hidePageAlert();
                    }
                    OlciModel olciModel3 = this.model;
                    Activity activity3 = this.activity;
                    if (olciModel3.getResortItem(activity3 != null ? activity3.getIntent() : null) != null) {
                        OlciModel olciModel4 = this.model;
                        Activity activity4 = this.activity;
                        olciModel4.fetchOlciStaticContent(activity4 != null ? activity4.getIntent() : null);
                        return;
                    } else {
                        OlciModel olciModel5 = this.model;
                        Activity activity5 = this.activity;
                        olciModel5.loadReservation(activity5 != null ? activity5.getIntent() : null);
                        return;
                    }
                }
            }
        }
        updateAdapter();
    }

    public void onCheckInInfoFetched(@NotNull CheckInManager.CheckInEvent event) {
        String wrongGuestError;
        String wrongGuestError2;
        String cancelError;
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        this.model.setFetchingData(false);
        OlciView olciView = this.view;
        if (olciView != null) {
            Activity activity = olciView.getActivity();
            if (this.model.getOlciStaticContent(activity) == null) {
                loadData();
                return;
            }
            CheckInStaticContent olciStaticContent = this.model.getOlciStaticContent(activity);
            ErrorContent errorContent = olciStaticContent != null ? olciStaticContent.getErrorContent() : null;
            CheckInStaticContent olciStaticContent2 = this.model.getOlciStaticContent(activity);
            CheckedInContent checkedInContent = olciStaticContent2 != null ? olciStaticContent2.getCheckedInContent() : null;
            ResortItem resortItem = this.model.getResortItem(activity.getIntent());
            List listListOf = CollectionsKt.listOf(new Boolean[]{Boolean.valueOf(event.isSuccess()), Boolean.valueOf(this.accessManager.currentUserHasOLCIAccess(resortItem)), Boolean.valueOf(this.model.isRoomCheckInDetailsValid((RoomCheckInDetails) event.getPayload())), Boolean.valueOf(!this.model.isReservationCancelled((RoomCheckInDetails) event.getPayload()))});
            if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
                Iterator it = listListOf.iterator();
                while (it.hasNext()) {
                    if (!((Boolean) it.next()).booleanValue()) {
                        String str = "";
                        if (event.isSuccess() && this.model.isReservationCancelled((RoomCheckInDetails) event.getPayload())) {
                            if (errorContent != null && (cancelError = errorContent.getCancelError()) != null) {
                                str = cancelError;
                            }
                            hideContentAndShowErrorMessage(str);
                            return;
                        }
                        if (event.isSuccess() && !this.accessManager.currentUserHasOLCIAccess(resortItem)) {
                            if (errorContent != null && (wrongGuestError2 = errorContent.getWrongGuestError()) != null) {
                                str = wrongGuestError2;
                            }
                            hideContentAndShowErrorMessage(str);
                            return;
                        }
                        if (this.model.isRoomCheckInGDSError(event.getThrowable())) {
                            if (errorContent != null && (wrongGuestError = errorContent.getWrongGuestError()) != null) {
                                str = wrongGuestError;
                            }
                            hideContentAndShowErrorMessage(str);
                            return;
                        }
                        if (!this.model.isReservationCheckedIn(event.getThrowable())) {
                            if (this.model.isRoomCheckTravelPlanError(event.getThrowable())) {
                                return;
                            }
                            this.model.isRoomCheckInDetailsValid((RoomCheckInDetails) event.getPayload());
                            return;
                        } else {
                            Intent intent = activity.getIntent();
                            if (intent != null) {
                                intent.putExtra(ResortCheckInActivity.EXTRA_ALREADY_CHECKED_IN, true);
                            }
                            olciView.showCheckedInError(checkedInContent);
                            this.model.trackOLCIError(OlciNewRelicUtils.OLCI_ERROR_TYPE_E3, resortItem != null ? resortItem.getReservationNumber() : null);
                            return;
                        }
                    }
                }
            }
            loadProfileData(event, activity);
        }
    }

    public void onOlciStaticContentFetched(@NotNull OlciStaticContentManager.OlciStaticContentEvent event) {
        String genericError;
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        this.model.setFetchingData(false);
        OlciView olciView = this.view;
        if (olciView != null) {
            if (!event.isSuccess()) {
                int i = R.string.general_service_error_banner_message;
                hideContentAndShowErrorMessageRetry(i, i);
                this.model.trackOLCIStaticContentError(olciView.getActivity(), event.getThrowable());
            } else {
                if (!this.model.hasNetworkConnection()) {
                    olciView.hideForm();
                    olciView.showNetworkError();
                    return;
                }
                CheckInStaticContent checkInStaticContent = (CheckInStaticContent) event.getPayload();
                this.model.setOlciStaticContent(olciView.getActivity(), checkInStaticContent);
                ErrorContent errorContent = checkInStaticContent.getErrorContent();
                if (errorContent == null || (genericError = errorContent.getGenericError()) == null) {
                    genericError = "";
                }
                olciView.setPageAlertErrorMessage(genericError);
                updateHeader(checkInStaticContent.getHeader());
                this.model.loadCheckInData(olciView.getActivity().getIntent());
            }
        }
    }

    public void onPaymentSessionEstablished(@NotNull CheckInManager.PaymentSessionEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        this.model.setFetchingData(false);
        OlciView olciView = this.view;
        if (olciView != null) {
            this.activity = olciView.getActivity();
            if (event.isSuccess()) {
                olciView.showForm();
                if (this.model.hasNetworkConnection()) {
                    this.model.saveEstablishSessionDetails(this.activity, (PaymentSessionResponse) event.getPayload());
                    updateAdapter();
                } else {
                    olciView.hideForm();
                    olciView.showNetworkError();
                }
            }
        }
    }

    public void onProfileFetched(@NotNull ProfileManager.ProfileDataEvent event) {
        String reservationNumber;
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        this.model.setFetchingData(false);
        OlciView olciView = this.view;
        if (olciView != null) {
            Activity activity = olciView.getActivity();
            this.activity = activity;
            ResortItem resortItem = this.model.getResortItem(activity != null ? activity.getIntent() : null);
            if (event.isSuccess()) {
                olciView.showForm();
                if (this.model.hasNetworkConnection()) {
                    modelHasNetworkConnectionOnProfileFetched(event, resortItem);
                    return;
                } else {
                    olciView.hideForm();
                    olciView.showNetworkError();
                    return;
                }
            }
            if (resortItem == null || (reservationNumber = resortItem.getReservationNumber()) == null) {
                OlciModel olciModel = this.model;
                Activity activity2 = this.activity;
                reservationNumber = olciModel.getReservationNumber(activity2 != null ? activity2.getIntent() : null);
            }
            this.model.trackOLCIError(OlciNewRelicUtils.OLCI_ERROR_TYPE_E2, reservationNumber);
        }
    }

    public void onResortReservationFetched(@NotNull ResortManager.ResortEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        this.model.setFetchingData(false);
        OlciView olciView = this.view;
        if (olciView != null) {
            Activity activity = olciView.getActivity();
            if (event.isSuccess() && ((DisneyResortItem) event.getPayload()).getResortItem() != null) {
                ResortItem resortItem = ((DisneyResortItem) event.getPayload()).getResortItem();
                if ((resortItem != null ? resortItem.getFacilityId() : null) != null) {
                    if (!this.model.hasNetworkConnection()) {
                        olciView.hideForm();
                        olciView.showNetworkError();
                        return;
                    } else {
                        this.model.setResortItem(olciView.getActivity(), ((DisneyResortItem) event.getPayload()).getResortItem());
                        this.model.trackState(olciView.getActivity());
                        this.model.fetchOlciStaticContent(olciView.getActivity().getIntent());
                        return;
                    }
                }
            }
            int i = R.string.general_service_error_banner_message;
            hideContentAndShowErrorMessageRetry(i, i);
            OlciModel olciModel = this.model;
            olciModel.trackOLCIError(OlciNewRelicUtils.OLCI_ERROR_TYPE_E1, olciModel.getReservationNumber(activity.getIntent()));
        }
    }

    public final void setActivity(@Nullable Activity activity) {
        this.activity = activity;
    }

    public final void setResortItem(@Nullable ResortItem resortItem) {
        OlciView olciView = this.view;
        if (olciView != null) {
            this.model.setResortItem(olciView != null ? olciView.getActivity() : null, resortItem);
        }
    }

    public void setView(@Nullable OlciView view) {
        this.view = view;
    }

    public abstract void updateAdapter();

    public abstract void updateHeader(@Nullable Header header);

    private final void hideContentAndShowErrorMessage(String message) {
        hideContent();
        OlciView olciView = this.view;
        if (olciView != null) {
            olciView.showError(message);
        }
    }
}
