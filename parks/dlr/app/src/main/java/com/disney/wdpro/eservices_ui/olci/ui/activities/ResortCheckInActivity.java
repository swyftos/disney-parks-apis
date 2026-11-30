package com.disney.wdpro.eservices_ui.olci.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.t1;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.commons.utils.k;
import com.disney.wdpro.eservices_ui.commons.business.RoomDetailsApiClientImpl;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardManager;
import com.disney.wdpro.eservices_ui.commons.utils.DeepLinkUriParserUtils;
import com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider;
import com.disney.wdpro.eservices_ui.olci.config.OlciConfig;
import com.disney.wdpro.eservices_ui.olci.data.PaymentManagerImpl;
import com.disney.wdpro.eservices_ui.olci.databinding.ActivityCheckinBinding;
import com.disney.wdpro.eservices_ui.olci.ui.components.CheckInFragmentContainerKt;
import com.disney.wdpro.eservices_ui.olci.ui.components.utils.LocalViewModelFactoryKt;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.ResortCheckInFragment;
import com.disney.wdpro.eservices_ui.olci.viewmodels.CreditCardViewModel;
import com.disney.wdpro.eservices_ui.olci.viewmodels.ResortCheckInViewmodel;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.fragments.PaymentFragment;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.service.model.Phone;
import d.n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.h0;
import n1.m;
import n1.w;
import n1.x2;
import n1.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 R2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001RB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u0006J\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\r2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010#\u001a\u00020\t2\u0006\u0010 \u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010!2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\"\u001a\u00020\rH\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\tH\u0016¢\u0006\u0004\b&\u0010\u0006J\u0017\u0010)\u001a\u00020\t2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J+\u0010-\u001a\u00020\t2\u0006\u0010(\u001a\u00020'2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b0+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\t2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\t2\u0006\u00103\u001a\u00020\rH\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\tH\u0016¢\u0006\u0004\b6\u0010\u0006R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P¨\u0006S"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/activities/ResortCheckInActivity;", "Lcom/disney/wdpro/commons/d;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentFragment$OnPaymentReadyListener;", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ResortCheckInFragment$NavigationReviewHandler;", "Lcom/disney/wdpro/eservices_ui/olci/ui/activities/DPayProcessBridge;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "goBack", "", "isThirdLevelActivity", "()Z", "loaded", "", "error", "onSessionLoaded", "(ZLjava/lang/Throwable;)V", "ready", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "cards", "onReadyToProcess", "(ZLjava/util/List;)V", "", "title", "subtitle", "onError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "canRetry", "onCardsProcessed", "(ZLcom/disney/wdpro/payments/models/ProcessedCards;Ljava/lang/Throwable;Z)V", "processDPayCards", "retainDPayFragmentDataSingleReload", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "event", "onUserEvent", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;)V", "", "contextMap", "trackAction", "(Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;Ljava/util/Map;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "onAppliedAmountChange", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "canModify", "onCanModifyAmount", "(Z)V", "finishOLCIFlow", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ActivityCheckinBinding;", "binding", "Lcom/disney/wdpro/eservices_ui/olci/databinding/ActivityCheckinBinding;", "getBinding", "()Lcom/disney/wdpro/eservices_ui/olci/databinding/ActivityCheckinBinding;", "setBinding", "(Lcom/disney/wdpro/eservices_ui/olci/databinding/ActivityCheckinBinding;)V", "Lcom/disney/wdpro/eservices_ui/olci/config/OlciConfig;", "olciConfig", "Lcom/disney/wdpro/eservices_ui/olci/config/OlciConfig;", "getOlciConfig", "()Lcom/disney/wdpro/eservices_ui/olci/config/OlciConfig;", "setOlciConfig", "(Lcom/disney/wdpro/eservices_ui/olci/config/OlciConfig;)V", "Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel;", "checkInViewModel$delegate", "Lkotlin/Lazy;", "getCheckInViewModel", "()Lcom/disney/wdpro/eservices_ui/olci/viewmodels/ResortCheckInViewmodel;", "checkInViewModel", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortCheckInActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortCheckInActivity.kt\ncom/disney/wdpro/eservices_ui/olci/ui/activities/ResortCheckInActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,315:1\n70#2,11:316\n*S KotlinDebug\n*F\n+ 1 ResortCheckInActivity.kt\ncom/disney/wdpro/eservices_ui/olci/ui/activities/ResortCheckInActivity\n*L\n55#1:316,11\n*E\n"})
public final class ResortCheckInActivity extends d implements PaymentFragment.OnPaymentReadyListener, ResortCheckInFragment.NavigationReviewHandler, DPayProcessBridge {

    @NotNull
    public static final String CATEGORY_RESORT_CHECKIN = "OLCI";

    @NotNull
    public static final String DIGITAL_KEY = "DigitalKey";

    @NotNull
    public static final String EXTRA_ADDRESS_DATA = "extra_address";

    @NotNull
    public static final String EXTRA_ADDRESS_SESSION_DETAILS = "extra_address_session_details";

    @NotNull
    public static final String EXTRA_ALREADY_CHECKED_IN = "extra_already_checked_in";

    @NotNull
    public static final String EXTRA_ANALYTICS_DATA = "extra_analytics_data";

    @NotNull
    public static final String EXTRA_CARD = "extra_card";

    @NotNull
    public static final String EXTRA_CARD_SCROLLED = "extra_card_scrolled";

    @NotNull
    public static final String EXTRA_CHECK_IN_DATA = "extra_check_in_data";

    @NotNull
    public static final String EXTRA_DPAY_CARD = "extra_dpay_card";

    @NotNull
    public static final String EXTRA_EDITION_MODE = "extra_edition_mode";

    @NotNull
    public static final String EXTRA_ESTABLISH_SESSION_DETAILS = "extra_establish_session_details";

    @NotNull
    public static final String EXTRA_LOBBY_CHECK_IN = "extra_lobby_check_in";

    @NotNull
    public static final String EXTRA_OLCI_STATIC_CONTENT = "extra_olci_static_content";

    @NotNull
    public static final String EXTRA_PAGE_KEY = "extra_page_key";

    @NotNull
    public static final String EXTRA_PAYMENT_METHOD_ID = "extra_payment_method_id";

    @NotNull
    public static final String EXTRA_PIN_SCROLLED = "extra_pin_scrolled";

    @NotNull
    public static final String EXTRA_PROFILE = "extra_profile";

    @NotNull
    public static final String EXTRA_PROFILE_ADDRESS = "extra_profile_address";

    @NotNull
    public static final String EXTRA_QR_SCAN_TIME = "extra_qr_scan_time";

    @NotNull
    public static final String EXTRA_RESERVATION_NUMBER = "extra_reservation_number";

    @NotNull
    public static final String EXTRA_RESORT_ITEM = "extra_resort_item";

    @NotNull
    public static final String EXTRA_ROOM_CHECK_IN_DETAILS = "extra_check_in_details";

    @NotNull
    public static final String EXTRA_SERVICE_YOUR_WAY_GIFT_CARD_VALUE = "extra_service_your_way_gift_card_value";

    @NotNull
    public static final String EXTRA_SESSION_DETAILS = "extra_session_details";

    @NotNull
    public static final String EXTRA_SHOULD_SHOW_DPAY_VIEW = "extra_should_show_dpay_view";

    @NotNull
    public static final String EXTRA_UPDATE_CHECK_IN_SECTION = "extra_update_check_in_section";

    @NotNull
    public static final String FINISH_OLCI_FLOW = "finisOlciFlow";

    @NotNull
    public static final String LOBBY_CHECK_IN = "lobby_check_in";

    @Nullable
    private static final Phone MISSING_BILLING_PHONE = null;

    @NotNull
    public static final String PAYMENT_CLIENT_ID = "MDXOLCIWDWAND02590820a50a4d26986a3b277590a7aa";

    @NotNull
    public static final String PUSH_NOTIFICATION = "PushNotification";

    @NotNull
    public static final String QR_SCAN_TIME = "qr_scan_time";

    @NotNull
    public static final String REQUIRED_LIST_STATE_KEY = "required_list_state_key";

    @NotNull
    public static final String RESORT_DETAILS_ID = "com.disney.wdpro.eservices_ui.resort.mvp.presenter.ActivityPresenter";

    @NotNull
    public static final String REVIEW_LIST_STATE_KEY = "review_list_state_key";

    @NotNull
    public static final String WEB_LINK = "Weblink";
    public ActivityCheckinBinding binding;

    /* JADX INFO: renamed from: checkInViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy checkInViewModel;

    @Inject
    public OlciConfig olciConfig;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u00018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0005H\u0007J \u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00103\u001a\u0002042\u0006\u00102\u001a\u00020\u0005H\u0007J\u001e\u00105\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0005J\u001e\u00105\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00103\u001a\u0002042\u0006\u00102\u001a\u00020\u0005J\u0018\u00106\u001a\u0002072\u0006\u00102\u001a\u00020\u00052\u0006\u00103\u001a\u000204H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/activities/ResortCheckInActivity$Companion;", "", "<init>", "()V", "EXTRA_PIN_SCROLLED", "", "EXTRA_CARD_SCROLLED", "EXTRA_CARD", "EXTRA_PAYMENT_METHOD_ID", "EXTRA_PROFILE", "EXTRA_PROFILE_ADDRESS", "EXTRA_ADDRESS_DATA", "EXTRA_RESERVATION_NUMBER", "EXTRA_RESORT_ITEM", "EXTRA_OLCI_STATIC_CONTENT", "EXTRA_ROOM_CHECK_IN_DETAILS", "EXTRA_CHECK_IN_DATA", "EXTRA_ANALYTICS_DATA", "EXTRA_PAGE_KEY", "EXTRA_EDITION_MODE", "EXTRA_LOBBY_CHECK_IN", "EXTRA_ALREADY_CHECKED_IN", "MISSING_BILLING_PHONE", "Lcom/disney/wdpro/service/model/Phone;", "getMISSING_BILLING_PHONE", "()Lcom/disney/wdpro/service/model/Phone;", "LOBBY_CHECK_IN", "CATEGORY_RESORT_CHECKIN", "REQUIRED_LIST_STATE_KEY", "REVIEW_LIST_STATE_KEY", "RESORT_DETAILS_ID", "EXTRA_SERVICE_YOUR_WAY_GIFT_CARD_VALUE", "EXTRA_UPDATE_CHECK_IN_SECTION", "EXTRA_ESTABLISH_SESSION_DETAILS", "EXTRA_SHOULD_SHOW_DPAY_VIEW", "EXTRA_SESSION_DETAILS", "EXTRA_ADDRESS_SESSION_DETAILS", "EXTRA_DPAY_CARD", "EXTRA_QR_SCAN_TIME", "QR_SCAN_TIME", "PAYMENT_CLIENT_ID", "FINISH_OLCI_FLOW", "WEB_LINK", "PUSH_NOTIFICATION", "DIGITAL_KEY", "createIntentForCheckIn", "Landroid/content/Intent;", "context", "Landroid/content/Context;", RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER, "pageKey", "uri", "Landroid/net/Uri;", "createIntentToUpdateCheckIn", "isLobbyCheckInFromWeblinkDeepLink", "", "PageKey", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/activities/ResortCheckInActivity$Companion$PageKey;", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @Retention(RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
        public @interface PageKey {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean isLobbyCheckInFromWeblinkDeepLink(String pageKey, Uri uri) {
            if (!Intrinsics.areEqual(pageKey, ResortCheckInActivity.WEB_LINK)) {
                return false;
            }
            String reservationNumberFromUri = DeepLinkUriParserUtils.getReservationNumberFromUri(uri);
            return reservationNumberFromUri == null || StringsKt.isBlank(reservationNumberFromUri);
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentForCheckIn(@NotNull Context context, @NotNull String reservationNumber, @NotNull String pageKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(reservationNumber, RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER);
            Intrinsics.checkNotNullParameter(pageKey, "pageKey");
            Intent intent = new Intent(context, (Class<?>) ResortCheckInActivity.class);
            intent.putExtra("extra_reservation_number", reservationNumber);
            intent.putExtra(ResortCheckInActivity.EXTRA_PAGE_KEY, pageKey);
            intent.putExtra(ResortCheckInActivity.EXTRA_EDITION_MODE, false);
            intent.putExtra(ResortCheckInActivity.EXTRA_LOBBY_CHECK_IN, false);
            return intent;
        }

        @NotNull
        public final Intent createIntentToUpdateCheckIn(@NotNull Context context, @NotNull String reservationNumber, @NotNull String pageKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(reservationNumber, RoomDetailsApiClientImpl.QUERY_PARAM_RESERVATION_NUMBER);
            Intrinsics.checkNotNullParameter(pageKey, "pageKey");
            Intent intent = new Intent(context, (Class<?>) ResortCheckInActivity.class);
            intent.putExtra("extra_reservation_number", reservationNumber);
            intent.putExtra(ResortCheckInActivity.EXTRA_PAGE_KEY, pageKey);
            intent.putExtra(ResortCheckInActivity.EXTRA_EDITION_MODE, true);
            intent.putExtra(ResortCheckInActivity.EXTRA_LOBBY_CHECK_IN, false);
            return intent;
        }

        @Nullable
        public final Phone getMISSING_BILLING_PHONE() {
            return ResortCheckInActivity.MISSING_BILLING_PHONE;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final Intent createIntentForCheckIn(@NotNull Context context, @NotNull Uri uri, @NotNull String pageKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(pageKey, "pageKey");
            Intent intent = new Intent(context, (Class<?>) ResortCheckInActivity.class);
            intent.putExtra("extra_reservation_number", DeepLinkUriParserUtils.getReservationNumberFromUri(uri));
            intent.putExtra(ResortCheckInActivity.EXTRA_PAGE_KEY, pageKey);
            intent.putExtra(ResortCheckInActivity.EXTRA_EDITION_MODE, false);
            intent.putExtra(ResortCheckInActivity.EXTRA_LOBBY_CHECK_IN, isLobbyCheckInFromWeblinkDeepLink(pageKey, uri));
            return intent;
        }

        @NotNull
        public final Intent createIntentToUpdateCheckIn(@NotNull Context context, @NotNull Uri uri, @NotNull String pageKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(pageKey, "pageKey");
            Intent intent = new Intent(context, (Class<?>) ResortCheckInActivity.class);
            String reservationNumberFromUri = DeepLinkUriParserUtils.getReservationNumberFromUri(uri);
            String screenFromUri = DeepLinkUriParserUtils.getScreenFromUri(uri);
            intent.putExtra("extra_reservation_number", reservationNumberFromUri);
            intent.putExtra(ResortCheckInActivity.EXTRA_PAGE_KEY, pageKey);
            intent.putExtra(ResortCheckInActivity.EXTRA_EDITION_MODE, true);
            intent.putExtra(ResortCheckInActivity.EXTRA_UPDATE_CHECK_IN_SECTION, screenFromUri);
            intent.putExtra(ResortCheckInActivity.EXTRA_LOBBY_CHECK_IN, isLobbyCheckInFromWeblinkDeepLink(pageKey, uri));
            return intent;
        }
    }

    public ResortCheckInActivity() {
        final Function0 function0 = null;
        this.checkInViewModel = new t1(Reflection.getOrCreateKotlinClass(ResortCheckInViewmodel.class), new Function0<w1>() { // from class: com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity$special$$inlined$viewModels$default$2
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m270invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.activities.c
            public final Object invoke() {
                return this.a.getViewModelFactory();
            }
        }, new Function0<z5.a>() { // from class: com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity$special$$inlined$viewModels$default$3
            public final z5.a invoke() {
                z5.a aVar;
                Function0 function1 = function0;
                return (function1 == null || (aVar = (z5.a) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : aVar;
            }
        });
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentForCheckIn(@NotNull Context context, @NotNull Uri uri, @NotNull String str) {
        return INSTANCE.createIntentForCheckIn(context, uri, str);
    }

    private final ResortCheckInViewmodel getCheckInViewModel() {
        return (ResortCheckInViewmodel) this.checkInViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(final ResortCheckInActivity resortCheckInActivity, final String str, final String str2, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(356871983, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity.onCreate.<anonymous> (ResortCheckInActivity.kt:72)");
            }
            h0.d(new x2[]{LocalViewModelFactoryKt.getLocalPaymentBridge().d(resortCheckInActivity), LocalViewModelFactoryKt.getLocalFragmentActivity().d(resortCheckInActivity), LocalViewModelFactoryKt.getLocalOlciViewModelFactory().d(resortCheckInActivity.getViewModelFactory())}, v.e(636941295, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.activities.a
                public final Object invoke(Object obj, Object obj2) {
                    return ResortCheckInActivity.onCreate$lambda$0$0(this.a, str, str2, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, x2.i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0(ResortCheckInActivity resortCheckInActivity, String str, String str2, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(636941295, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity.onCreate.<anonymous>.<anonymous> (ResortCheckInActivity.kt:76)");
            }
            CheckInFragmentContainerKt.OlciFragmentContainerComponent(null, resortCheckInActivity.getCheckInViewModel(), resortCheckInActivity.getBinding(), str, str2, mVar, 0, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    public /* bridge */ void canUseNavLink(boolean z, @Nullable CardTypeEnum cardTypeEnum) {
        super.canUseNavLink(z, cardTypeEnum);
    }

    public /* bridge */ void displayErrorMessage(@NotNull String str) {
        super.displayErrorMessage(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.olci.ui.fragments.ResortCheckInFragment.NavigationReviewHandler
    public void finishOLCIFlow() {
        if (getIntent().hasExtra("extra_reservation_number")) {
            OlciConfig olciConfig = getOlciConfig();
            com.disney.wdpro.aligator.c cVar = ((d) this).navigator;
            Intrinsics.checkNotNullExpressionValue(cVar, "navigator");
            olciConfig.finishOLCIFlow(cVar, getIntent().getStringExtra("extra_reservation_number"));
        }
        finish();
    }

    @NotNull
    public final ActivityCheckinBinding getBinding() {
        ActivityCheckinBinding activityCheckinBinding = this.binding;
        if (activityCheckinBinding != null) {
            return activityCheckinBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @NotNull
    public final OlciConfig getOlciConfig() {
        OlciConfig olciConfig = this.olciConfig;
        if (olciConfig != null) {
            return olciConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("olciConfig");
        return null;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void goBack() {
        ((d) this).navigator.j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isThirdLevelActivity() {
        return ResortCardManager.PAGE_MY_RESORT_DETAIL.equals(getIntent().getStringExtra(EXTRA_PAGE_KEY));
    }

    public /* bridge */ void isViewCompact(boolean z) {
        super.isViewCompact(z);
    }

    public void onAppliedAmountChange(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
    }

    public /* bridge */ void onCameraRequest() {
        super.onCameraRequest();
    }

    public void onCanModifyAmount(boolean canModify) {
    }

    public void onCardsProcessed(boolean processed, @Nullable ProcessedCards cards, @Nullable Throwable error, boolean canRetry) {
        getCheckInViewModel().sendPaymentEvent(new PaymentManagerImpl.PaymentEvent.OnCardsProcessed(processed, cards, error, canRetry));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityCheckinBinding activityCheckinBindingInflate = ActivityCheckinBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityCheckinBindingInflate, "inflate(...)");
        setBinding(activityCheckinBindingInflate);
        Bundle extras = getIntent().getExtras();
        final String string = extras != null ? extras.getString(EXTRA_PAGE_KEY) : null;
        if (string == null) {
            string = "";
        }
        Bundle extras2 = getIntent().getExtras();
        String string2 = extras2 != null ? extras2.getString("extra_reservation_number") : null;
        final String str = string2 != null ? string2 : "";
        Bundle extras3 = getIntent().getExtras();
        if (extras3 != null) {
            extras3.getBoolean(EXTRA_LOBBY_CHECK_IN);
        }
        Bundle extras4 = getIntent().getExtras();
        if (extras4 != null) {
            extras4.getLong(EXTRA_QR_SCAN_TIME);
        }
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.component.ResortOlciComponentProvider");
        ((ResortOlciComponentProvider) application).getResortOlciComponentProvider().inject(this);
        k.d(this, false, 1, (Object) null);
        n.b(this, (y) null, v.c(356871983, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.activities.b
            public final Object invoke(Object obj, Object obj2) {
                return ResortCheckInActivity.onCreate$lambda$0(this.a, string, str, (m) obj, ((Integer) obj2).intValue());
            }
        }), 1, (Object) null);
    }

    public void onError(@NotNull String title, @NotNull String subtitle, @Nullable Throwable error) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        getCheckInViewModel().sendPaymentEvent(new PaymentManagerImpl.PaymentEvent.OnError(title, subtitle, error));
    }

    public /* bridge */ void onLoading(boolean z) {
        super.onLoading(z);
    }

    public /* bridge */ void onOneClickPaymentEvent(@NotNull DisplayCard displayCard) {
        super.onOneClickPaymentEvent(displayCard);
    }

    public void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> cards) {
        getCheckInViewModel().sendPaymentEvent(new PaymentManagerImpl.PaymentEvent.OnReadyToProcess(ready, cards));
    }

    public void onSessionLoaded(boolean loaded, @Nullable Throwable error) {
        getCheckInViewModel().sendPaymentEvent(new PaymentManagerImpl.PaymentEvent.OnSessionLoaded(loaded, error));
    }

    public /* bridge */ void onTimerStarted(double d) {
        super.onTimerStarted(d);
    }

    public void onUserEvent(@NotNull PaymentsAnalyticsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getCheckInViewModel().sendPaymentEvent(new PaymentManagerImpl.PaymentEvent.OnUserEvent(event));
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.activities.DPayProcessBridge
    public void processDPayCards() {
        PaymentFragment paymentFragmentO0 = getSupportFragmentManager().o0(CreditCardViewModel.DPAY_FRAGMENT_TAG);
        PaymentFragment paymentFragment = paymentFragmentO0 instanceof PaymentFragment ? paymentFragmentO0 : null;
        if (paymentFragment != null) {
            paymentFragment.processCards(new FraudParameter[0]);
        } else {
            getCheckInViewModel().sendPaymentEvent(PaymentManagerImpl.PaymentEvent.NotFragmentFoundError.INSTANCE);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.activities.DPayProcessBridge
    public void retainDPayFragmentDataSingleReload() {
        PaymentFragment paymentFragmentO0 = getSupportFragmentManager().o0(CreditCardViewModel.DPAY_FRAGMENT_TAG);
        PaymentFragment paymentFragment = paymentFragmentO0 instanceof PaymentFragment ? paymentFragmentO0 : null;
        if (paymentFragment != null) {
            paymentFragment.retainDataSingleReload();
        }
    }

    public /* bridge */ void sessionNeedsExtending() {
        super.sessionNeedsExtending();
    }

    public final void setBinding(@NotNull ActivityCheckinBinding activityCheckinBinding) {
        Intrinsics.checkNotNullParameter(activityCheckinBinding, "<set-?>");
        this.binding = activityCheckinBinding;
    }

    public final void setOlciConfig(@NotNull OlciConfig olciConfig) {
        Intrinsics.checkNotNullParameter(olciConfig, "<set-?>");
        this.olciConfig = olciConfig;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
    }

    public /* bridge */ void updatePaymentHeader(@NotNull String str) {
        super.updatePaymentHeader(str);
    }

    @JvmStatic
    @NotNull
    public static final Intent createIntentForCheckIn(@NotNull Context context, @NotNull String str, @NotNull String str2) {
        return INSTANCE.createIntentForCheckIn(context, str, str2);
    }
}
