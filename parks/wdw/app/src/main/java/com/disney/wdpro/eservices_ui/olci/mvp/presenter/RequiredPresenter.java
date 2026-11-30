package com.disney.wdpro.eservices_ui.olci.mvp.presenter;

import android.app.Activity;
import android.net.Uri;
import com.coroutines.MMEConstants;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.domain.ProfileUserInfoManager;
import com.disney.wdpro.eservices_ui.commons.manager.CommonsManager;
import com.disney.wdpro.eservices_ui.commons.manager.ResortManager;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.CommonContent;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.Header;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.ResortCommunicationSection;
import com.disney.wdpro.eservices_ui.olci.manager.CheckInManager;
import com.disney.wdpro.eservices_ui.olci.manager.OlciStaticContentManager;
import com.disney.wdpro.eservices_ui.olci.mvp.model.RequiredModel;
import com.disney.wdpro.eservices_ui.olci.mvp.view.OlciView;
import com.disney.wdpro.eservices_ui.olci.mvp.view.RequiredView;
import com.disney.wdpro.eservices_ui.olci.ui.UIUtils;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.AddressAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.CreditCardAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.common.PinsRecyclerAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.RequiredViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.TimeSliderItem;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredArrivalAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredIntroAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredMagicBandsAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredNotificationsAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredServiceYourWayAdapter;
import com.disney.wdpro.eservices_ui.olci.ui.views.LabelTextFieldWithCheckbox;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.sticky.StickyEventListener;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import gp.x;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 n2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n:\u0001nB!\b\u0001\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0019\u001a\u00020\u001d2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001dH\u0012J\b\u0010 \u001a\u00020\u001dH\u0012J\b\u0010!\u001a\u00020\u001dH\u0016J\u0012\u0010\"\u001a\u00020\u001d2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010%\u001a\u00020\u001dH\u0016J&\u0010&\u001a\u00020\u001d2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010*\u001a\u0004\u0018\u00010+H\u0012J\u0012\u0010&\u001a\u00020,2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0010\u0010-\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020/H\u0016J\u0010\u00100\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020/H\u0016J\b\u00101\u001a\u00020\u001dH\u0016J\b\u00102\u001a\u00020\u001dH\u0016J\u0012\u00103\u001a\u00020\u001d2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u00106\u001a\u00020\u001dH\u0016J\b\u00107\u001a\u00020\u001dH\u0016J\b\u00108\u001a\u00020\u001dH\u0016J\b\u00109\u001a\u00020\u001dH\u0016J\u0010\u0010:\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020,H\u0016J\u0012\u0010<\u001a\u00020\u001d2\b\u0010=\u001a\u0004\u0018\u00010>H\u0016J&\u0010?\u001a\u00020\u001d2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J&\u0010B\u001a\u00020\u001d2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J&\u0010C\u001a\u00020\u001d2\b\u0010D\u001a\u0004\u0018\u00010(2\b\u0010E\u001a\u0004\u0018\u00010(2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J&\u0010F\u001a\u00020\u001d2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010@\u001a\u0004\u0018\u00010AH\u0012J&\u0010G\u001a\u00020\u001d2\b\u0010D\u001a\u0004\u0018\u00010(2\b\u0010E\u001a\u0004\u0018\u00010(2\b\u0010@\u001a\u0004\u0018\u00010AH\u0016J\u001c\u0010&\u001a\u00020\u001d2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016J\b\u0010H\u001a\u00020\u001dH\u0016J\b\u0010I\u001a\u00020\u001dH\u0016J\b\u0010J\u001a\u00020\u001dH\u0016J\u0012\u0010K\u001a\u00020\u001d2\b\u0010L\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010M\u001a\u00020\u001dH\u0016J\b\u0010N\u001a\u00020\u001dH\u0016J\u0010\u0010O\u001a\u00020\u001d2\u0006\u0010;\u001a\u00020,H\u0016J\b\u0010P\u001a\u00020\u001dH\u0016J\u0010\u0010Q\u001a\u00020\u001d2\u0006\u0010R\u001a\u00020,H\u0016J\b\u0010S\u001a\u00020\u001dH\u0016J\b\u0010T\u001a\u00020\u001dH\u0012J\b\u0010U\u001a\u00020\u001dH\u0016J\b\u0010V\u001a\u00020\u001dH\u0016J\b\u0010W\u001a\u00020\u001dH\u0016J\b\u0010X\u001a\u00020\u001dH\u0016J\b\u0010Y\u001a\u00020\u001dH\u0016J\b\u0010Z\u001a\u00020\u001dH\u0016J\b\u0010[\u001a\u00020\u001cH\u0016J\u0010\u0010\\\u001a\u00020\u001d2\u0006\u0010]\u001a\u00020^H\u0017J\u0010\u0010_\u001a\u00020\u001d2\u0006\u0010]\u001a\u00020`H\u0017J\u0010\u0010a\u001a\u00020\u001d2\u0006\u0010]\u001a\u00020bH\u0017J\u0010\u0010c\u001a\u00020\u001d2\u0006\u0010]\u001a\u00020dH\u0017J\u0010\u0010e\u001a\u00020\u001d2\u0006\u0010f\u001a\u00020,H\u0016J\u0010\u0010g\u001a\u00020\u001d2\u0006\u0010]\u001a\u00020hH\u0017J\b\u0010i\u001a\u00020\u001dH\u0016J\b\u0010j\u001a\u00020\u001dH\u0016J\u0010\u0010k\u001a\u00020\u001d2\u0006\u0010]\u001a\u00020lH\u0017J\b\u0010m\u001a\u00020\u001dH\u0016R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\r\u001a\u00020\u000eX\u0092\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006o"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/RequiredPresenter;", "Lcom/disney/wdpro/eservices_ui/olci/mvp/presenter/OlciBasePresenter;", "Lcom/disney/wdpro/sticky/StickyEventListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/PinsRecyclerAdapter$PinAdapterListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/CreditCardAdapter$CreditCardAdapterListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/common/AddressAdapter$AddressAdapterListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredArrivalAdapter$ArrivalTimeListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredNotificationsAdapter$RequiredNotificationsListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredIntroAdapter$RequiredIntroListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredMagicBandsAdapter$MagicBandsOptOutListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredServiceYourWayAdapter$RequiredServiceYourWayListener;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/eservices_ui/olci/mvp/model/RequiredModel;", "adapter", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredAdapter;", "accessManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/model/RequiredModel;Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredAdapter;Lcom/disney/wdpro/eservices_ui/commons/domain/AccessManager;)V", "getModel", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/model/RequiredModel;", "view", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/RequiredView;", "getView", "()Lcom/disney/wdpro/eservices_ui/olci/mvp/view/RequiredView;", "setView", "(Lcom/disney/wdpro/eservices_ui/olci/mvp/view/RequiredView;)V", "stickyListenerId", "", "", "Lcom/disney/wdpro/eservices_ui/olci/mvp/view/OlciView;", "addListeners", "removeListeners", "setPaymentFragmentNull", "updateHeader", "header", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Header;", "updateAdapter", "validateForm", OlciAnalyticsUtils.NOTIFICATIONS_KEY_EMAIL_VALUE, "Lcom/disney/wdpro/eservices_ui/olci/ui/views/LabelTextFieldWithCheckbox;", OlciAnalyticsUtils.MOBILE_KEY, "activity", "Landroid/app/Activity;", "", "register", "bus", "Lcom/squareup/otto/StickyEventBus;", "unregister", "goToReviewScreen", "onAddPin", "setAuthenticationManager", "profileUserInfoManager", "Lcom/disney/wdpro/eservices_ui/commons/domain/ProfileUserInfoManager;", "onUseDifferentCard", "onViewPaymentDetailsExpanded", "onAddAddressPressed", "onEditAddressTap", "onSkipFrontDeskToggleChange", "isExpanded", "onArrivalTimeChanged", "timeSliderItem", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/TimeSliderItem;", "validateNotificationEmailEntry", "resortCommunicationSection", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/ResortCommunicationSection;", "validateNotificationMobileEntry", "emailTextFieldLostFocus", "emailTextField", "mobileTextField", "validate", "mobileTextFieldLostFocus", "onCheckboxUnchecked", "clearFocusAndHideKeyboardOnDoneAction", "onPrivacyPolicyTap", "onLearnMoreAboutServiceYourWayTap", "url", "onStandardServiceTap", "onNoHouseKeepingTap", "onAdditionalDetailsTap", "onServiceYourWayVisible", "onServiceYourWayOptInChanged", "optIn", "saveNotification", "setNotificationEmail", "trackContinueAction", "trackRequiredBackButton", "trackLocation", "startNetworkMonitoring", "stopNetworkMonitoring", "trackRequiredScanCreditCard", "getStickyListenerId", "onResortReservationFetched", MMEConstants.CUSTOM_INFO_LOG, "Lcom/disney/wdpro/eservices_ui/commons/manager/ResortManager$ResortEvent;", "onCheckInInfoFetched", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$CheckInEvent;", "onProfileFetched", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$ProfileDataEvent;", "onOlciStaticContentFetched", "Lcom/disney/wdpro/eservices_ui/olci/manager/OlciStaticContentManager$OlciStaticContentEvent;", "onMagicBandsCheckBoxToggled", "newState", "onFinderItemRetrieved", "Lcom/disney/wdpro/eservices_ui/commons/manager/CommonsManager$FinderItemEvent;", "requestFocusOnCardView", "requestFocusOnPinView", "onPaymentSessionEstablished", "Lcom/disney/wdpro/eservices_ui/olci/manager/CheckInManager$PaymentSessionEvent;", "updateCreditCardNorgi", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRequiredPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequiredPresenter.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/presenter/RequiredPresenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,590:1\n1761#2,3:591\n1740#2,3:594\n1#3:597\n*S KotlinDebug\n*F\n+ 1 RequiredPresenter.kt\ncom/disney/wdpro/eservices_ui/olci/mvp/presenter/RequiredPresenter\n*L\n204#1:591,3\n205#1:594,3\n*E\n"})
public class RequiredPresenter extends OlciBasePresenter implements StickyEventListener, PinsRecyclerAdapter.PinAdapterListener, CreditCardAdapter.CreditCardAdapterListener, AddressAdapter.AddressAdapterListener, RequiredArrivalAdapter.ArrivalTimeListener, RequiredNotificationsAdapter.RequiredNotificationsListener, RequiredIntroAdapter.RequiredIntroListener, RequiredMagicBandsAdapter.MagicBandsOptOutListener, RequiredServiceYourWayAdapter.RequiredServiceYourWayListener {
    public static final int CREDIT_CARD_OR_PIN_POSITION = 3;
    public static final int CREDIT_CARD_OR_PIN_POSITION_WITHOUT_ARRIVAL = 2;
    public static final int PINS_POSITION = 4;

    @NotNull
    private final RequiredAdapter adapter;

    @NotNull
    private final RequiredModel model;

    @NotNull
    private final String stickyListenerId;

    @Nullable
    private RequiredView view;
    public static final int $stable = 8;

    @JvmField
    @NotNull
    public static final OlciAnalyticsUtils.SYWCategory TRACK_CATEGORY = OlciAnalyticsUtils.SYWCategory.LANDING;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public RequiredPresenter(@NotNull RequiredModel requiredModel, @NotNull RequiredAdapter requiredAdapter, @NotNull AccessManager accessManager) {
        super(requiredModel, accessManager);
        Intrinsics.checkNotNullParameter(requiredModel, MMEConstants.ML_MODEL);
        Intrinsics.checkNotNullParameter(requiredAdapter, "adapter");
        Intrinsics.checkNotNullParameter(accessManager, "accessManager");
        this.model = requiredModel;
        this.adapter = requiredAdapter;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%s,%s", Arrays.copyOf(new Object[]{getClass().getSimpleName(), Long.valueOf(System.currentTimeMillis())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        this.stickyListenerId = str;
    }

    private void addListeners() {
        this.adapter.setIntroAdapterListener(this);
        this.adapter.setPinAdapterListener(this);
        this.adapter.setCreditCardAdapterListener(this);
        this.adapter.setAddAddressListener(this);
        this.adapter.setArrivalTimeListener(this);
        this.adapter.setRequiredNotificationsListener(this);
        this.adapter.setMagicBandsOptOutListener(this);
        this.adapter.setServiceYourWayListener(this);
    }

    private void removeListeners() {
        this.adapter.setIntroAdapterListener(null);
        this.adapter.setPinAdapterListener(null);
        this.adapter.setCreditCardAdapterListener(null);
        this.adapter.setAddAddressListener(null);
        this.adapter.setArrivalTimeListener(null);
        this.adapter.setRequiredNotificationsListener(null);
        this.adapter.setMagicBandsOptOutListener(null);
        this.adapter.setServiceYourWayListener(null);
    }

    private void setNotificationEmail() {
        RequiredView view = getView();
        if (view != null) {
            this.adapter.setNotificationEmail(getModel().getProfileEmail(view.getActivity()));
        }
    }

    private void validate(LabelTextFieldWithCheckbox email, LabelTextFieldWithCheckbox mobile, ResortCommunicationSection resortCommunicationSection) {
        String invalidEmail;
        String invalidPhone;
        String invalidEmail2;
        String invalidPhone2;
        String emptyError;
        String emptyError2;
        RequiredView view = getView();
        if (view != null) {
            String str = "";
            if (getModel().hasEmptyNotificationFields(email != null ? email.getText() : null, mobile != null ? mobile.getText() : null)) {
                if (mobile != null) {
                    if (resortCommunicationSection == null || (emptyError2 = resortCommunicationSection.getEmptyError()) == null) {
                        emptyError2 = "";
                    }
                    view.showError(mobile, emptyError2);
                }
                if (email != null) {
                    if (resortCommunicationSection != null && (emptyError = resortCommunicationSection.getEmptyError()) != null) {
                        str = emptyError;
                    }
                    view.showError(email, str);
                    return;
                }
                return;
            }
            String text = mobile != null ? mobile.getText() : null;
            if (text != null && text.length() != 0) {
                String text2 = email != null ? email.getText() : null;
                if (text2 != null && text2.length() != 0) {
                    if (!getModel().isValidMobile(mobile != null ? mobile.getText() : null, view.getActivity())) {
                        if (!getModel().isValidEmail(email != null ? email.getText() : null, view.getActivity())) {
                            if (mobile != null) {
                                if (resortCommunicationSection == null || (invalidPhone2 = resortCommunicationSection.getInvalidPhone()) == null) {
                                    invalidPhone2 = "";
                                }
                                view.showError(mobile, invalidPhone2);
                            }
                            if (email != null) {
                                if (resortCommunicationSection != null && (invalidEmail2 = resortCommunicationSection.getInvalidEmail()) != null) {
                                    str = invalidEmail2;
                                }
                                view.showError(email, str);
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            String text3 = mobile != null ? mobile.getText() : null;
            if (text3 != null && text3.length() != 0) {
                if (!getModel().isValidMobile(mobile != null ? mobile.getText() : null, view.getActivity())) {
                    if (mobile != null) {
                        if (resortCommunicationSection != null && (invalidPhone = resortCommunicationSection.getInvalidPhone()) != null) {
                            str = invalidPhone;
                        }
                        view.showError(mobile, str);
                        return;
                    }
                    return;
                }
            }
            String text4 = email != null ? email.getText() : null;
            if (text4 != null && text4.length() != 0) {
                if (!getModel().isValidEmail(email != null ? email.getText() : null, view.getActivity())) {
                    if (email != null) {
                        if (resortCommunicationSection != null && (invalidEmail = resortCommunicationSection.getInvalidEmail()) != null) {
                            str = invalidEmail;
                        }
                        view.showError(email, str);
                        return;
                    }
                    return;
                }
            }
            if (email != null) {
                view.removeError(email);
            }
            if (mobile != null) {
                view.removeError(mobile);
            }
        }
    }

    private void validateForm(LabelTextFieldWithCheckbox email, LabelTextFieldWithCheckbox mobile, Activity activity) {
        if (validateForm(activity)) {
            RequiredView view = getView();
            if (view != null) {
                view.removeError(email);
            }
            RequiredView view2 = getView();
            if (view2 != null) {
                view2.removeError(mobile);
            }
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredNotificationsAdapter.RequiredNotificationsListener
    public void clearFocusAndHideKeyboardOnDoneAction() {
        RequiredView view = getView();
        if (view != null) {
            view.clearFocusAndHideKeyboard();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredNotificationsAdapter.RequiredNotificationsListener
    public void emailTextFieldLostFocus(@Nullable LabelTextFieldWithCheckbox emailTextField, @Nullable LabelTextFieldWithCheckbox mobileTextField, @Nullable ResortCommunicationSection resortCommunicationSection) {
        if (getView() != null) {
            validate(emailTextField, mobileTextField, resortCommunicationSection);
        }
    }

    @NotNull
    public RequiredModel getModel() {
        return this.model;
    }

    @NotNull
    public String getStickyListenerId() {
        return this.stickyListenerId;
    }

    @Nullable
    public RequiredView getView() {
        return this.view;
    }

    public void goToReviewScreen() {
        RequiredView view = getView();
        if (view != null) {
            view.navigateToReviewScreen();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredNotificationsAdapter.RequiredNotificationsListener
    public void mobileTextFieldLostFocus(@Nullable LabelTextFieldWithCheckbox emailTextField, @Nullable LabelTextFieldWithCheckbox mobileTextField, @Nullable ResortCommunicationSection resortCommunicationSection) {
        RequiredView view = getView();
        if (view != null) {
            view.closeKeyboard();
            validate(emailTextField, mobileTextField, resortCommunicationSection);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.AddressAdapter.AddressAdapterListener
    public void onAddAddressPressed() {
        RequiredView view = getView();
        if (view != null) {
            getModel().saveAddress(view.getActivity());
            getModel().trackRequiredAddAddressButton(view.getActivity());
            view.navigateToAddressScreen();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.PinsRecyclerAdapter.PinAdapterListener
    public void onAddPin() {
        RequiredView view = getView();
        if (view != null) {
            view.navigateToPinsScreen();
            getModel().trackSetPinsButton(view.getActivity());
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.ServiceYourWayListener
    public void onAdditionalDetailsTap(boolean isExpanded) {
        RequiredView view = getView();
        if (view != null) {
            if (isExpanded) {
                getModel().trackServiceYourWayEvent(view.getActivity(), OlciAnalyticsUtils.SYWEvent.ADDITIONAL_COL_TAP, TRACK_CATEGORY);
            } else {
                getModel().trackServiceYourWayEvent(view.getActivity(), OlciAnalyticsUtils.SYWEvent.ADDITIONAL_EXP_TAP, TRACK_CATEGORY);
            }
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredArrivalAdapter.ArrivalTimeListener
    public void onArrivalTimeChanged(@Nullable TimeSliderItem timeSliderItem) {
        RequiredView view = getView();
        if (view != null) {
            this.adapter.setArrivalTime(timeSliderItem != null ? timeSliderItem.getKey() : null);
            getModel().saveArrivalTime(view.getActivity(), timeSliderItem);
            validateForm(getActivity());
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.presenter.OlciBasePresenter
    @Subscribe
    public void onCheckInInfoFetched(@NotNull CheckInManager.CheckInEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        super.onCheckInInfoFetched(event);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredNotificationsAdapter.RequiredNotificationsListener
    public void onCheckboxUnchecked() {
        RequiredView view = getView();
        if (view != null) {
            view.clearFocusAndHideKeyboard();
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.AddressAdapter.AddressAdapterListener
    public void onEditAddressTap() {
        RequiredView view = getView();
        if (view != null) {
            getModel().trackEditAddress(view.getActivity());
            view.navigateToAddressScreen();
        }
    }

    @Subscribe
    public void onFinderItemRetrieved(@NotNull CommonsManager.FinderItemEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        RequiredView view = getView();
        if (view != null) {
            Object payload = event.getPayload();
            Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
            view.navigateToFinderDetailWithFacility((x) payload);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.ServiceYourWayListener
    public void onLearnMoreAboutServiceYourWayTap(@Nullable String url) {
        RequiredView view = getView();
        if (view != null) {
            Uri uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            view.openWebPage(uri);
            getModel().trackServiceYourWayEvent(view.getActivity(), OlciAnalyticsUtils.SYWEvent.LEARN_MORE_TAP, TRACK_CATEGORY);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredMagicBandsAdapter.MagicBandsOptOutListener
    public void onMagicBandsCheckBoxToggled(boolean newState) {
        RequiredView view = getView();
        if (view != null) {
            getModel().setMagicBandsOptedOut(newState, view.getActivity());
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredServiceYourWayAdapter.RequiredServiceYourWayListener
    public void onNoHouseKeepingTap() {
        RequiredView view = getView();
        if (view != null) {
            getModel().trackServiceYourWayEvent(view.getActivity(), OlciAnalyticsUtils.SYWEvent.REDUCED_TAP, TRACK_CATEGORY);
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

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredNotificationsAdapter.RequiredNotificationsListener
    public void onPrivacyPolicyTap() {
        RequiredView view = getView();
        if (view != null) {
            RequiredModel model = getModel();
            RequiredView view2 = getView();
            Uri privacyUrl = model.getPrivacyUrl(view2 != null ? view2.getActivity() : null);
            Intrinsics.checkNotNullExpressionValue(privacyUrl, "getPrivacyUrl(...)");
            view.openWebPage(privacyUrl);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.presenter.OlciBasePresenter
    @Subscribe
    public void onProfileFetched(@NotNull ProfileManager.ProfileDataEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        super.onProfileFetched(event);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.presenter.OlciBasePresenter
    @Subscribe
    public void onResortReservationFetched(@NotNull ResortManager.ResortEvent event) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        super.onResortReservationFetched(event);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredServiceYourWayAdapter.RequiredServiceYourWayListener
    public void onServiceYourWayOptInChanged(boolean optIn) {
        RequiredView view = getView();
        if (view != null) {
            getModel().saveDailyHousekeeping(optIn, view.getActivity());
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredServiceYourWayAdapter.RequiredServiceYourWayListener
    public void onServiceYourWayVisible() {
        RequiredView view = getView();
        if (view != null) {
            getModel().trackServiceYourWayEvent(view.getActivity(), OlciAnalyticsUtils.SYWEvent.MODULE_SYW_VIEW, TRACK_CATEGORY);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredIntroAdapter.RequiredIntroListener
    public void onSkipFrontDeskToggleChange(boolean isExpanded) {
        RequiredView view = getView();
        if (view != null) {
            if (isExpanded) {
                getModel().trackSkipFrontDeskExpanded(view.getActivity());
            }
            UIUtils.clearFocusAndHideKeyboard(view.getActivity());
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredServiceYourWayAdapter.RequiredServiceYourWayListener
    public void onStandardServiceTap() {
        getView();
        RequiredModel model = getModel();
        RequiredView view = getView();
        model.trackServiceYourWayEvent(view != null ? view.getActivity() : null, OlciAnalyticsUtils.SYWEvent.STANDARD_TAP, TRACK_CATEGORY);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.CreditCardAdapter.CreditCardAdapterListener
    public void onUseDifferentCard() {
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.common.CreditCardAdapter.CreditCardAdapterListener
    public void onViewPaymentDetailsExpanded() {
    }

    public void register(@NotNull StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        bus.register(this);
    }

    public void requestFocusOnCardView() {
        this.adapter.requestFocusOnCardView();
    }

    public void requestFocusOnPinView() {
        this.adapter.requestFocusOnPinView();
    }

    public void saveNotification() {
        RequiredView view = getView();
        if (view != null) {
            Activity activity = view.getActivity();
            getModel().setNotificationEmail(this.adapter.getEmailNotification(), activity);
            getModel().setNotificationMobile(this.adapter.getMobileNotification(), activity);
        }
    }

    public void setAuthenticationManager(@Nullable ProfileUserInfoManager profileUserInfoManager) {
        if (profileUserInfoManager != null) {
            getModel().setProfileUserInfoManager(profileUserInfoManager);
        }
    }

    public void setPaymentFragmentNull() {
        this.adapter.setPaymentFragment(null);
    }

    public void setView(@Nullable RequiredView requiredView) {
        this.view = requiredView;
    }

    public void startNetworkMonitoring() {
        getModel().startNetworkMonitoring();
    }

    public void stopNetworkMonitoring() {
        getModel().stopNetworkMonitoring();
    }

    public void trackContinueAction() {
        RequiredView view = getView();
        if (view != null) {
            getModel().trackContinueAction(view.getActivity(), this.adapter.getIsAddressSectionVisible(), this.adapter.getIsPaymentMethodSectionVisible(), this.adapter.getIsMagicBandSectionVisible());
        }
    }

    public void trackLocation() {
        if (getModel().getLocationTracked()) {
            return;
        }
        getModel().trackLocation();
    }

    public void trackRequiredBackButton() {
        RequiredView view = getView();
        if (view != null) {
            getModel().trackRequiredBackButton(view.getActivity());
        }
    }

    public void trackRequiredScanCreditCard() {
        RequiredView view = getView();
        if (view != null) {
            getModel().trackRequiredScanCreditCard(view.getActivity());
        }
    }

    public void unregister(@NotNull StickyEventBus bus) {
        Intrinsics.checkNotNullParameter(bus, "bus");
        bus.unregister(this);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.presenter.OlciBasePresenter
    public void updateAdapter() {
        String nextLabel;
        RequiredViewModel requiredViewModel;
        RequiredView view = getView();
        if (view != null) {
            RequiredViewModel requiredViewModel2 = getModel().getRequiredViewModel(getActivity());
            CommonContent commonContent = requiredViewModel2.getCommonContent();
            Header header = requiredViewModel2.getHeader();
            this.adapter.setFragmentManager(view.retrieveFragmentManager());
            this.adapter.setPaymentFragment(view.getPaymentFragment(getModel().getEstablishPaymentSessionDetails(getActivity())));
            this.adapter.setRequiredViewModel(requiredViewModel2);
            if (getModel().hasCardExtra(getActivity())) {
                getModel().updateCardInViewModel(getActivity(), this.adapter.getRequiredViewModel());
            }
            if (getModel().isDmeAccommodation(getActivity()) || !getModel().hasShowOlciEtaEnabled(getActivity())) {
                this.adapter.removeArrivalTimeSection();
            }
            if (getModel().isAddressDataValid(getActivity())) {
                this.adapter.removeAddressSection();
            }
            if (!getModel().hasPinsToSetForTwoYearsAndOlder(getActivity())) {
                this.adapter.removePinsSection();
            }
            if (getModel().hasCreditCardInResponse(getActivity())) {
                this.adapter.removeCardSection();
            }
            if (getModel().hasPinsEstablished(getActivity()) && (requiredViewModel = this.adapter.getRequiredViewModel()) != null) {
                requiredViewModel.setPinsEstablished(true);
            }
            if (this.adapter.getIsSYWSectionVisible() && !getModel().isServiceYourWayEnabled(getActivity())) {
                this.adapter.removeSYWSection();
            }
            if (commonContent == null || (nextLabel = commonContent.getNextLabel()) == null) {
                nextLabel = "";
            }
            view.setButtonText(nextLabel);
            updateHeader(header);
            view.setRecyclerAdapter(this.adapter);
            view.showForm();
            if (getModel().hasPinsEstablished(getActivity()) && !getModel().isPinScrolled(getActivity())) {
                if (getModel().isDmeAccommodation(getActivity())) {
                    view.requestFocusOnPinView(2);
                } else if (getModel().hasCreditCardInResponse(getActivity())) {
                    view.requestFocusOnPinView(3);
                } else {
                    view.requestFocusOnPinView(4);
                }
                getModel().setPinScrolled(getActivity());
            }
            if (getModel().hasCardExtra(getActivity()) && !getModel().isCardScrolled(getActivity())) {
                if (getModel().isDmeAccommodation(getActivity())) {
                    view.requestFocusOnCardView(2);
                } else {
                    view.requestFocusOnCardView(3);
                }
                getModel().setCardScrolled(getActivity());
            }
            validateForm(getActivity());
        }
    }

    public void updateCreditCardNorgi() {
        if (getModel().hasCreditCardInResponse(getActivity())) {
            return;
        }
        this.adapter.updateCreditCardNorgi();
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.presenter.OlciBasePresenter
    public void updateHeader(@Nullable Header header) {
        String title;
        String titleAccessibility;
        RequiredView view = getView();
        String str = "";
        if (view != null) {
            view.setTitleAndContentDescription("", "");
        }
        RequiredView view2 = getView();
        if (view2 != null) {
            if (header == null || (title = header.getTitle()) == null) {
                title = "";
            }
            if (header != null && (titleAccessibility = header.getTitleAccessibility()) != null) {
                str = titleAccessibility;
            }
            view2.setTitleAndContentDescription(title, str);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredNotificationsAdapter.RequiredNotificationsListener
    public void validateNotificationEmailEntry(@Nullable LabelTextFieldWithCheckbox email, @Nullable LabelTextFieldWithCheckbox mobile, @Nullable ResortCommunicationSection resortCommunicationSection) {
        RequiredView view = getView();
        if (view != null) {
            String text = email != null ? email.getText() : null;
            if ((text == null || text.length() == 0) && email != null && email.isChecked()) {
                setNotificationEmail();
            }
            validate(email, mobile, resortCommunicationSection);
            validateForm(email, mobile, view.getActivity());
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredNotificationsAdapter.RequiredNotificationsListener
    public void validateNotificationMobileEntry(@Nullable LabelTextFieldWithCheckbox email, @Nullable LabelTextFieldWithCheckbox mobile, @Nullable ResortCommunicationSection resortCommunicationSection) {
        RequiredView view = getView();
        if (view != null) {
            validate(email, mobile, resortCommunicationSection);
            validateForm(email, mobile, view.getActivity());
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.mvp.presenter.OlciBasePresenter
    public void setView(@Nullable OlciView view) {
        super.setView(view);
        setView(view instanceof RequiredView ? (RequiredView) view : null);
        if (view == null) {
            removeListeners();
        } else {
            addListeners();
        }
    }

    public boolean validateForm(@Nullable Activity activity) {
        boolean z;
        Boolean boolValueOf = Boolean.valueOf(getModel().isCreditCardInfoValid(activity));
        Boolean boolValueOf2 = Boolean.valueOf(getModel().isPinsDataValid(activity));
        Boolean boolValueOf3 = Boolean.valueOf(getModel().isAddressDataValid(activity));
        Boolean boolValueOf4 = Boolean.valueOf(getModel().hasValidNotification(activity, this.adapter.getEmailNotification(), this.adapter.getMobileNotification()));
        List listListOf = CollectionsKt.listOf(new Boolean[]{Boolean.valueOf(getModel().isDmeAccommodation(activity)), Boolean.valueOf(getModel().hasPreselectedArrivalTime(activity)), Boolean.valueOf(!getModel().hasShowOlciEtaEnabled(activity))});
        if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
            Iterator it = listListOf.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (((Boolean) it.next()).booleanValue()) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        List listListOf2 = CollectionsKt.listOf(new Boolean[]{boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, Boolean.valueOf(z)});
        if (!(listListOf2 instanceof Collection) || !listListOf2.isEmpty()) {
            Iterator it2 = listListOf2.iterator();
            while (it2.hasNext()) {
                if (!((Boolean) it2.next()).booleanValue()) {
                    RequiredView view = getView();
                    if (view != null) {
                        view.disableCtaButton();
                    }
                    return false;
                }
            }
        }
        RequiredView view2 = getView();
        if (view2 != null) {
            view2.enableCtaButton();
        }
        return true;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredNotificationsAdapter.RequiredNotificationsListener
    public void validateForm(@Nullable LabelTextFieldWithCheckbox email, @Nullable LabelTextFieldWithCheckbox mobile) {
        RequiredView view = getView();
        if (view != null) {
            validateForm(email, mobile, view.getActivity());
        }
    }
}
