package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.payments.models.BaseCardDetails;
import com.disney.wdpro.payments.models.CardToken;
import com.disney.wdpro.payments.models.Guest;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.model.DpayDeclineError;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DoubleExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayAlertDialog;
import com.disney.wdpro.paymentsui.utils.ErrorExentionsKt;
import com.disney.wdpro.paymentsui.utils.EventObserver;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.photopass_plus.analytics.PhotoPassAnalyticsConstants;
import com.disney.wdpro.support.widget.Loader;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\t\u0018\u0000 V2\u00020\u0001:\u0002WVB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u0019\u0010\u001b\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b(\u0010\bJ\u0015\u0010(\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020)¢\u0006\u0004\b(\u0010*J\r\u0010+\u001a\u00020\u0006¢\u0006\u0004\b+\u0010\u0003R\u0018\u0010-\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\"\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00106\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\"\u0010@\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0016\u0010G\u001a\u00020F8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010KR\u0016\u0010M\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010KR\u0016\u0010N\u001a\u00020I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010KR\"\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u00104R\u0018\u0010Q\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010U\u001a\u0004\u0018\u00010,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006X"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_PRICE, "", "internalUpdatePrice", "(D)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "notifyOneClickPaymentEvent", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "", "cards", "loadCreditCardData", "(Ljava/util/List;)V", "Lcom/disney/wdpro/payments/models/Session;", PaymentsConstants.EXTRA_SESSION, "loadClientConfig", "(Lcom/disney/wdpro/payments/models/Session;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "updatePrice", "", "(I)V", "hideKeyboard", "Lrm/o;", "_binding", "Lrm/o;", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "", "images", "Ljava/util/Map;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/payments/models/Session;", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$OnPaymentOneClickListener;", "onPaymentOneClickListener", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$OnPaymentOneClickListener;", "Lcom/disney/wdpro/support/util/u;", "keyboardUtil", "Lcom/disney/wdpro/support/util/u;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "deleteWarning", "Lcom/disney/wdpro/paymentsui/utils/DpayAlertDialog;", "", "canModifyPrice", "Z", "wasCreditDeclined", "isNestedFlow", "isRetry", "", "analyticsContextMap", "lastStagedCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "getBinding", "()Lrm/o;", "binding", "Companion", "OnPaymentOneClickListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nPaymentOneClickFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentOneClickFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,376:1\n1#2:377\n1869#3,2:378\n*S KotlinDebug\n*F\n+ 1 PaymentOneClickFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment\n*L\n264#1:378,2\n*E\n"})
public final class PaymentOneClickFragment extends com.disney.wdpro.commons.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private rm.o _binding;
    private boolean canModifyPrice;
    private DpayAlertDialog deleteWarning;
    private Map<String, String> images;
    private boolean isNestedFlow;
    private boolean isRetry;
    private com.disney.wdpro.support.util.u keyboardUtil;

    @Nullable
    private DisplayCard lastStagedCard;
    private OnPaymentOneClickListener onPaymentOneClickListener;
    private Session session;
    private PaymentViewModel viewModel;

    @Inject
    public PaymentViewModelFactory viewModelFactory;
    private boolean wasCreditDeclined;

    @NotNull
    private PaymentDisplayType displayStyle = PaymentDisplayType.HYPERION;

    @NotNull
    private Map<String, String> analyticsContextMap = new LinkedHashMap();

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JL\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0007H\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment;", "sessionToken", "", "paymentClient", "authToken", "hmac", "useLoader", "", "displayAsNested", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "hmacVersion", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ PaymentOneClickFragment newInstance$default(Companion companion, String str, String str2, String str3, String str4, boolean z, boolean z2, PaymentDisplayType paymentDisplayType, String str5, int i, Object obj) {
            if ((i & 16) != 0) {
                z = false;
            }
            if ((i & 32) != 0) {
                z2 = false;
            }
            return companion.newInstance(str, str2, str3, str4, z, z2, paymentDisplayType, str5);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentOneClickFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull PaymentDisplayType paymentDisplayType, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, "sessionToken");
            Intrinsics.checkNotNullParameter(str2, "paymentClient");
            Intrinsics.checkNotNullParameter(str3, "authToken");
            Intrinsics.checkNotNullParameter(str4, "hmac");
            Intrinsics.checkNotNullParameter(paymentDisplayType, "displayStyle");
            Intrinsics.checkNotNullParameter(str5, "hmacVersion");
            return newInstance$default(this, str, str2, str3, str4, false, false, paymentDisplayType, str5, 48, null);
        }

        private Companion() {
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentOneClickFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @NotNull PaymentDisplayType paymentDisplayType, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, "sessionToken");
            Intrinsics.checkNotNullParameter(str2, "paymentClient");
            Intrinsics.checkNotNullParameter(str3, "authToken");
            Intrinsics.checkNotNullParameter(str4, "hmac");
            Intrinsics.checkNotNullParameter(paymentDisplayType, "displayStyle");
            Intrinsics.checkNotNullParameter(str5, "hmacVersion");
            return newInstance$default(this, str, str2, str3, str4, z, false, paymentDisplayType, str5, 32, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final PaymentOneClickFragment newInstance(@NotNull String sessionToken, @NotNull String paymentClient, @NotNull String authToken, @NotNull String hmac, boolean useLoader, boolean displayAsNested, @NotNull PaymentDisplayType displayStyle, @NotNull String hmacVersion) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
            Intrinsics.checkNotNullParameter(authToken, "authToken");
            Intrinsics.checkNotNullParameter(hmac, "hmac");
            Intrinsics.checkNotNullParameter(displayStyle, "displayStyle");
            Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
            PaymentOneClickFragment paymentOneClickFragment = new PaymentOneClickFragment();
            Bundle bundle = new Bundle();
            bundle.putString("token", sessionToken);
            bundle.putString("clientId", paymentClient);
            bundle.putString("authToken", authToken);
            bundle.putString("hmacToken", hmac);
            bundle.putBoolean("useLoader", useLoader);
            bundle.putBoolean("displayAsNested", displayAsNested);
            bundle.putSerializable(PaymentsConstants.DISPLAY_STYLE, displayStyle);
            bundle.putString("hmacVersion", hmacVersion);
            paymentOneClickFragment.setArguments(bundle);
            return paymentOneClickFragment;
        }
    }

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH&J,\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00102\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0011\u001a\u00020\u0005H&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J$\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u0017H\u0016J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment$OnPaymentOneClickListener;", "", "onReadyToProcess", "", "ready", "", "cards", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "onCanModifyAmount", "onSessionLoaded", "loaded", "error", "", "onCardsProcessed", "processed", "Lcom/disney/wdpro/payments/models/ProcessedCards;", "canRetry", "onUserEvent", "event", "Lcom/disney/wdpro/paymentsui/constants/PaymentsAnalyticsEvent;", "trackAction", "contextMap", "", "", "onOneClickPaymentEvent", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnPaymentOneClickListener {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onUserEvent(@NotNull OnPaymentOneClickListener onPaymentOneClickListener, @NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent) {
                Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "event");
                OnPaymentOneClickListener.super.onUserEvent(paymentsAnalyticsEvent);
            }

            @Deprecated
            public static void trackAction(@NotNull OnPaymentOneClickListener onPaymentOneClickListener, @NotNull PaymentsAnalyticsEvent paymentsAnalyticsEvent, @NotNull Map<String, String> map) {
                Intrinsics.checkNotNullParameter(paymentsAnalyticsEvent, "event");
                Intrinsics.checkNotNullParameter(map, "contextMap");
                OnPaymentOneClickListener.super.trackAction(paymentsAnalyticsEvent, map);
            }
        }

        static /* synthetic */ void onSessionLoaded$default(OnPaymentOneClickListener onPaymentOneClickListener, boolean z, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSessionLoaded");
            }
            if ((i & 2) != 0) {
                th = null;
            }
            onPaymentOneClickListener.onSessionLoaded(z, th);
        }

        void onCanModifyAmount(boolean ready);

        void onCardsProcessed(boolean processed, @Nullable ProcessedCards cards, @Nullable Throwable error, boolean canRetry);

        void onOneClickPaymentEvent(@NotNull DisplayCard card);

        void onReadyToProcess(boolean ready, @Nullable List<BasicCardDetails> cards);

        void onSessionLoaded(boolean loaded, @Nullable Throwable error);

        default void onUserEvent(@NotNull PaymentsAnalyticsEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
        }

        default void trackAction(@NotNull PaymentsAnalyticsEvent event, @NotNull Map<String, String> contextMap) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        }
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final rm.o get_binding() {
        return this._binding;
    }

    private final void internalUpdatePrice(double price) {
        CardValidator.INSTANCE.setOrderTotal(DoubleExtensionsKt.round(price, 2));
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.updatePrice(price);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
    private final void loadClientConfig(Session session) {
        rm.o oVar;
        OnPaymentOneClickListener onPaymentOneClickListener;
        Button button;
        Loader loader;
        LinkedHashMap<String, Integer> walletCardCount;
        Integer num;
        Guest user = session.getUser();
        int iIntValue = (user == null || (walletCardCount = user.getWalletCardCount()) == null || (num = walletCardCount.get(PaymentsConstants.CC)) == null) ? 0 : num.intValue();
        OnPaymentOneClickListener onPaymentOneClickListener2 = null;
        if (!CardValidator.INSTANCE.getFinancialSettingsHelper().getOneClickEligible() || iIntValue <= 0) {
            oVar = get_binding();
            if (oVar != null && (button = oVar.paymentOneClickBtn) != null) {
                button.setVisibility(8);
            }
            onPaymentOneClickListener = this.onPaymentOneClickListener;
            if (onPaymentOneClickListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
            } else {
                onPaymentOneClickListener2 = onPaymentOneClickListener;
            }
            onPaymentOneClickListener2.onSessionLoaded(false, new Throwable("OneClick Not Available for this session"));
        } else {
            List<CardToken> cardsOnFile = session.getUser().getCardsOnFile();
            if ((cardsOnFile != null ? cardsOnFile.size() : 0) > 0) {
                OnPaymentOneClickListener onPaymentOneClickListener3 = this.onPaymentOneClickListener;
                if (onPaymentOneClickListener3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                    onPaymentOneClickListener3 = null;
                }
                OnPaymentOneClickListener.onSessionLoaded$default(onPaymentOneClickListener3, true, null, 2, null);
                this.canModifyPrice = true;
                OnPaymentOneClickListener onPaymentOneClickListener4 = this.onPaymentOneClickListener;
                if (onPaymentOneClickListener4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                    onPaymentOneClickListener4 = null;
                }
                onPaymentOneClickListener4.onCanModifyAmount(this.canModifyPrice);
                Map<String, String> map = this.analyticsContextMap;
                OnPaymentOneClickListener onPaymentOneClickListener5 = this.onPaymentOneClickListener;
                if (onPaymentOneClickListener5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                } else {
                    onPaymentOneClickListener2 = onPaymentOneClickListener5;
                }
                PaymentsAnalyticsExtensionsKt.trackAnalyticsOneClickLoadSuccess(map, onPaymentOneClickListener2);
            } else {
                oVar = get_binding();
                if (oVar != null) {
                    button.setVisibility(8);
                }
                onPaymentOneClickListener = this.onPaymentOneClickListener;
                if (onPaymentOneClickListener == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                } else {
                    onPaymentOneClickListener2 = onPaymentOneClickListener;
                }
                onPaymentOneClickListener2.onSessionLoaded(false, new Throwable("OneClick Not Available for this session"));
            }
        }
        rm.o oVar2 = get_binding();
        if (oVar2 == null || (loader = oVar2.loadingCardSpinner) == null) {
            return;
        }
        loader.setVisibility(8);
    }

    private final void loadCreditCardData(List<DisplayCard> cards) {
        String cardNameFromIssuer;
        Button button;
        Button button2;
        Button button3;
        String cardProductName;
        PaymentViewModel paymentViewModel = null;
        if (cards != null && !cards.isEmpty()) {
            for (final DisplayCard displayCard : cards) {
                IssuerNameEnum issuer = displayCard.getIssuer();
                if (issuer != null) {
                    ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
                    cardNameFromIssuer = contentCopyData != null ? ContentCopyHelperKt.getCardNameFromIssuer(contentCopyData, issuer, displayCard.isDisneyVisa()) : null;
                } else {
                    cardNameFromIssuer = null;
                }
                rm.o oVar = get_binding();
                if (oVar != null && (button3 = oVar.paymentOneClickBtn) != null) {
                    if (cardNameFromIssuer == null || (cardProductName = StringsKt.replace$default(cardNameFromIssuer, PaymentsConstants.TRADE_MARK, "", false, 4, (Object) null)) == null) {
                        cardProductName = displayCard.getDetails().getCardProductName();
                    }
                    button3.setContentDescription(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_purchase_with_visa", String.valueOf(cardProductName), String.valueOf(StringsKt.replace$default(displayCard.getDisplayNumber(), "*", "", false, 4, (Object) null))));
                }
                rm.o oVar2 = get_binding();
                if (oVar2 != null && (button2 = oVar2.paymentOneClickBtn) != null) {
                    button2.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_purchase"));
                }
                rm.o oVar3 = get_binding();
                if (oVar3 != null && (button = oVar3.paymentOneClickBtn) != null) {
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.p8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            this.a.notifyOneClickPaymentEvent(displayCard);
                        }
                    });
                }
            }
        }
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel2;
        }
        paymentViewModel.isReadyToPay();
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentOneClickFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull PaymentDisplayType paymentDisplayType, @NotNull String str5) {
        return INSTANCE.newInstance(str, str2, str3, str4, paymentDisplayType, str5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyOneClickPaymentEvent(DisplayCard card) {
        OnPaymentOneClickListener onPaymentOneClickListener = this.onPaymentOneClickListener;
        if (onPaymentOneClickListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
            onPaymentOneClickListener = null;
        }
        onPaymentOneClickListener.onOneClickPaymentEvent(card);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0073  */
    /* JADX WARN: Code duplicated, block: B:33:0x0082  */
    /* JADX WARN: Code duplicated, block: B:35:0x008d  */
    /* JADX WARN: Code duplicated, block: B:37:0x009a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:69:0x010d  */
    /* JADX WARN: Code duplicated, block: B:71:0x011a  */
    /* JADX WARN: Code duplicated, block: B:75:0x012c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0132  */
    /* JADX WARN: Code duplicated, block: B:78:0x0137  */
    /* JADX WARN: Code duplicated, block: B:81:0x013c  */
    /* JADX WARN: Code duplicated, block: B:84:0x014c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0159  */
    /* JADX WARN: Code duplicated, block: B:91:0x0161  */
    /* JADX WARN: Code duplicated, block: B:92:0x0165  */
    public static final Unit onCreateView$lambda$2(PaymentOneClickFragment paymentOneClickFragment, ProcessedCards processedCards) {
        Map<String, BaseCardDetails> failed;
        Error suggestedErrorMessage;
        OnPaymentOneClickListener onPaymentOneClickListener;
        String message;
        PaymentViewModel paymentViewModel;
        PaymentViewModel paymentViewModel2;
        String paymentErrorCode;
        OnPaymentOneClickListener onPaymentOneClickListener2;
        PaymentViewModel paymentViewModel3;
        OnPaymentOneClickListener onPaymentOneClickListener3;
        Map<String, BaseCardDetails> failed2;
        Error suggestedErrorMessage2;
        OnPaymentOneClickListener onPaymentOneClickListener4;
        String message2;
        PaymentViewModel paymentViewModel4;
        PaymentViewModel paymentViewModel5;
        String paymentErrorCode2;
        OnPaymentOneClickListener onPaymentOneClickListener5;
        PaymentViewModel paymentViewModel6;
        Map<String, BaseCardDetails> declined;
        Button button;
        if (processedCards != null) {
            rm.o oVar = paymentOneClickFragment.get_binding();
            if (oVar != null && (button = oVar.paymentOneClickBtn) != null) {
                button.setVisibility(8);
            }
            Object obj = processedCards.getErrors().get("code");
            boolean zAreEqual = obj != null ? Intrinsics.areEqual(obj, Double.valueOf(1.0d)) : false;
            OnPaymentOneClickListener onPaymentOneClickListener6 = null;
            if ((processedCards.getDeclined() == null || (declined = processedCards.getDeclined()) == null || declined.isEmpty()) && (processedCards.getFailed() == null || (failed = processedCards.getFailed()) == null || failed.isEmpty())) {
                OnPaymentOneClickListener onPaymentOneClickListener7 = paymentOneClickFragment.onPaymentOneClickListener;
                if (onPaymentOneClickListener7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                    onPaymentOneClickListener7 = null;
                }
                onPaymentOneClickListener7.onCardsProcessed(true, processedCards, null, !zAreEqual);
                Map<String, String> map = paymentOneClickFragment.analyticsContextMap;
                PaymentViewModel paymentViewModel7 = paymentOneClickFragment.viewModel;
                if (paymentViewModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    paymentViewModel7 = null;
                }
                int size = paymentViewModel7.getPayWithCards().size();
                OnPaymentOneClickListener onPaymentOneClickListener8 = paymentOneClickFragment.onPaymentOneClickListener;
                if (onPaymentOneClickListener8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                } else {
                    onPaymentOneClickListener6 = onPaymentOneClickListener8;
                }
                PaymentsAnalyticsExtensionsKt.trackAnalyticsPurchase(map, size, onPaymentOneClickListener6);
            } else {
                Map<String, BaseCardDetails> declined2 = processedCards.getDeclined();
                String str = PaymentsAnalyticsEventKt.E500;
                if (declined2 != null) {
                    Map<String, BaseCardDetails> declined3 = processedCards.getDeclined();
                    Intrinsics.checkNotNullExpressionValue(declined3, "getDeclined(...)");
                    if (declined3.isEmpty()) {
                        if (processedCards.getFailed() != null) {
                            failed2 = processedCards.getFailed();
                            Intrinsics.checkNotNullExpressionValue(failed2, "getFailed(...)");
                            if (!failed2.isEmpty()) {
                                suggestedErrorMessage2 = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                                if (suggestedErrorMessage2 == null) {
                                    DpayDeclineError dpayDeclineError = new DpayDeclineError(null, null, 3, null);
                                    Context context = paymentOneClickFragment.getContext();
                                    paymentViewModel6 = paymentOneClickFragment.viewModel;
                                    if (paymentViewModel6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                        paymentViewModel6 = null;
                                    }
                                    suggestedErrorMessage2 = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError, context, processedCards, paymentViewModel6.getPayWithCards(), null);
                                }
                                Map<String, String> map2 = paymentOneClickFragment.analyticsContextMap;
                                onPaymentOneClickListener4 = paymentOneClickFragment.onPaymentOneClickListener;
                                if (onPaymentOneClickListener4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                                    onPaymentOneClickListener4 = null;
                                }
                                if (suggestedErrorMessage2 != null) {
                                    message2 = suggestedErrorMessage2.getMessage();
                                } else {
                                    message2 = null;
                                }
                                paymentViewModel4 = paymentOneClickFragment.viewModel;
                                if (paymentViewModel4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    paymentViewModel4 = null;
                                }
                                int size2 = paymentViewModel4.getPayWithCards().size();
                                paymentViewModel5 = paymentOneClickFragment.viewModel;
                                if (paymentViewModel5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    paymentViewModel5 = null;
                                }
                                paymentErrorCode2 = paymentViewModel5.getPaymentErrorCode(zAreEqual, paymentOneClickFragment.wasCreditDeclined);
                                if (paymentErrorCode2 != null) {
                                    str = paymentErrorCode2;
                                }
                                PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map2, onPaymentOneClickListener4, message2, size2, str);
                                onPaymentOneClickListener5 = paymentOneClickFragment.onPaymentOneClickListener;
                                if (onPaymentOneClickListener5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                                } else {
                                    onPaymentOneClickListener6 = onPaymentOneClickListener5;
                                }
                                onPaymentOneClickListener6.onCardsProcessed(false, processedCards, suggestedErrorMessage2, !zAreEqual);
                            }
                        }
                        if (!zAreEqual && processedCards.getErrors() != null) {
                            paymentOneClickFragment.canModifyPrice = false;
                            onPaymentOneClickListener3 = paymentOneClickFragment.onPaymentOneClickListener;
                            if (onPaymentOneClickListener3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                                onPaymentOneClickListener3 = null;
                            }
                            onPaymentOneClickListener3.onCanModifyAmount(false);
                        }
                        suggestedErrorMessage = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                        if (suggestedErrorMessage == null) {
                            DpayDeclineError dpayDeclineError2 = new DpayDeclineError(null, null, 3, null);
                            Context context2 = paymentOneClickFragment.getContext();
                            paymentViewModel3 = paymentOneClickFragment.viewModel;
                            if (paymentViewModel3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel3 = null;
                            }
                            suggestedErrorMessage = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError2, context2, processedCards, paymentViewModel3.getPayWithCards(), null);
                        }
                        Map<String, String> map3 = paymentOneClickFragment.analyticsContextMap;
                        onPaymentOneClickListener = paymentOneClickFragment.onPaymentOneClickListener;
                        if (onPaymentOneClickListener == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                            onPaymentOneClickListener = null;
                        }
                        if (suggestedErrorMessage != null) {
                            message = suggestedErrorMessage.getMessage();
                        } else {
                            message = null;
                        }
                        paymentViewModel = paymentOneClickFragment.viewModel;
                        if (paymentViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel = null;
                        }
                        int size3 = paymentViewModel.getPayWithCards().size();
                        paymentViewModel2 = paymentOneClickFragment.viewModel;
                        if (paymentViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel2 = null;
                        }
                        paymentErrorCode = paymentViewModel2.getPaymentErrorCode(zAreEqual, paymentOneClickFragment.wasCreditDeclined);
                        if (paymentErrorCode != null) {
                            str = paymentErrorCode;
                        }
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map3, onPaymentOneClickListener, message, size3, str);
                        onPaymentOneClickListener2 = paymentOneClickFragment.onPaymentOneClickListener;
                        if (onPaymentOneClickListener2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                        } else {
                            onPaymentOneClickListener6 = onPaymentOneClickListener2;
                        }
                        onPaymentOneClickListener6.onCardsProcessed(false, processedCards, suggestedErrorMessage, !zAreEqual);
                    } else {
                        suggestedErrorMessage2 = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                        if (suggestedErrorMessage2 == null) {
                            DpayDeclineError dpayDeclineError3 = new DpayDeclineError(null, null, 3, null);
                            Context context3 = paymentOneClickFragment.getContext();
                            paymentViewModel6 = paymentOneClickFragment.viewModel;
                            if (paymentViewModel6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel6 = null;
                            }
                            suggestedErrorMessage2 = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError3, context3, processedCards, paymentViewModel6.getPayWithCards(), null);
                        }
                        Map<String, String> map4 = paymentOneClickFragment.analyticsContextMap;
                        onPaymentOneClickListener4 = paymentOneClickFragment.onPaymentOneClickListener;
                        if (onPaymentOneClickListener4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                            onPaymentOneClickListener4 = null;
                        }
                        if (suggestedErrorMessage2 != null) {
                            message2 = suggestedErrorMessage2.getMessage();
                        } else {
                            message2 = null;
                        }
                        paymentViewModel4 = paymentOneClickFragment.viewModel;
                        if (paymentViewModel4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel4 = null;
                        }
                        int size4 = paymentViewModel4.getPayWithCards().size();
                        paymentViewModel5 = paymentOneClickFragment.viewModel;
                        if (paymentViewModel5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel5 = null;
                        }
                        paymentErrorCode2 = paymentViewModel5.getPaymentErrorCode(zAreEqual, paymentOneClickFragment.wasCreditDeclined);
                        if (paymentErrorCode2 != null) {
                            str = paymentErrorCode2;
                        }
                        PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map4, onPaymentOneClickListener4, message2, size4, str);
                        onPaymentOneClickListener5 = paymentOneClickFragment.onPaymentOneClickListener;
                        if (onPaymentOneClickListener5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                        } else {
                            onPaymentOneClickListener6 = onPaymentOneClickListener5;
                        }
                        onPaymentOneClickListener6.onCardsProcessed(false, processedCards, suggestedErrorMessage2, !zAreEqual);
                    }
                } else {
                    if (processedCards.getFailed() != null) {
                        failed2 = processedCards.getFailed();
                        Intrinsics.checkNotNullExpressionValue(failed2, "getFailed(...)");
                        if (!failed2.isEmpty()) {
                            suggestedErrorMessage2 = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                            if (suggestedErrorMessage2 == null) {
                                DpayDeclineError dpayDeclineError4 = new DpayDeclineError(null, null, 3, null);
                                Context context4 = paymentOneClickFragment.getContext();
                                paymentViewModel6 = paymentOneClickFragment.viewModel;
                                if (paymentViewModel6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    paymentViewModel6 = null;
                                }
                                suggestedErrorMessage2 = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError4, context4, processedCards, paymentViewModel6.getPayWithCards(), null);
                            }
                            Map<String, String> map5 = paymentOneClickFragment.analyticsContextMap;
                            onPaymentOneClickListener4 = paymentOneClickFragment.onPaymentOneClickListener;
                            if (onPaymentOneClickListener4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                                onPaymentOneClickListener4 = null;
                            }
                            if (suggestedErrorMessage2 != null) {
                                message2 = suggestedErrorMessage2.getMessage();
                            } else {
                                message2 = null;
                            }
                            paymentViewModel4 = paymentOneClickFragment.viewModel;
                            if (paymentViewModel4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel4 = null;
                            }
                            int size5 = paymentViewModel4.getPayWithCards().size();
                            paymentViewModel5 = paymentOneClickFragment.viewModel;
                            if (paymentViewModel5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                paymentViewModel5 = null;
                            }
                            paymentErrorCode2 = paymentViewModel5.getPaymentErrorCode(zAreEqual, paymentOneClickFragment.wasCreditDeclined);
                            if (paymentErrorCode2 != null) {
                                str = paymentErrorCode2;
                            }
                            PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map5, onPaymentOneClickListener4, message2, size5, str);
                            onPaymentOneClickListener5 = paymentOneClickFragment.onPaymentOneClickListener;
                            if (onPaymentOneClickListener5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                            } else {
                                onPaymentOneClickListener6 = onPaymentOneClickListener5;
                            }
                            onPaymentOneClickListener6.onCardsProcessed(false, processedCards, suggestedErrorMessage2, !zAreEqual);
                        }
                    }
                    if (!zAreEqual) {
                        paymentOneClickFragment.canModifyPrice = false;
                        onPaymentOneClickListener3 = paymentOneClickFragment.onPaymentOneClickListener;
                        if (onPaymentOneClickListener3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                            onPaymentOneClickListener3 = null;
                        }
                        onPaymentOneClickListener3.onCanModifyAmount(false);
                    }
                    suggestedErrorMessage = ErrorExentionsKt.getSuggestedErrorMessage(new DpayDeclineError(null, null, 3, null), processedCards, null);
                    if (suggestedErrorMessage == null) {
                        DpayDeclineError dpayDeclineError5 = new DpayDeclineError(null, null, 3, null);
                        Context context5 = paymentOneClickFragment.getContext();
                        paymentViewModel3 = paymentOneClickFragment.viewModel;
                        if (paymentViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            paymentViewModel3 = null;
                        }
                        suggestedErrorMessage = ErrorExentionsKt.getDeclinedCardError(dpayDeclineError5, context5, processedCards, paymentViewModel3.getPayWithCards(), null);
                    }
                    Map<String, String> map6 = paymentOneClickFragment.analyticsContextMap;
                    onPaymentOneClickListener = paymentOneClickFragment.onPaymentOneClickListener;
                    if (onPaymentOneClickListener == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                        onPaymentOneClickListener = null;
                    }
                    if (suggestedErrorMessage != null) {
                        message = suggestedErrorMessage.getMessage();
                    } else {
                        message = null;
                    }
                    paymentViewModel = paymentOneClickFragment.viewModel;
                    if (paymentViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel = null;
                    }
                    int size6 = paymentViewModel.getPayWithCards().size();
                    paymentViewModel2 = paymentOneClickFragment.viewModel;
                    if (paymentViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        paymentViewModel2 = null;
                    }
                    paymentErrorCode = paymentViewModel2.getPaymentErrorCode(zAreEqual, paymentOneClickFragment.wasCreditDeclined);
                    if (paymentErrorCode != null) {
                        str = paymentErrorCode;
                    }
                    PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map6, onPaymentOneClickListener, message, size6, str);
                    onPaymentOneClickListener2 = paymentOneClickFragment.onPaymentOneClickListener;
                    if (onPaymentOneClickListener2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                    } else {
                        onPaymentOneClickListener6 = onPaymentOneClickListener2;
                    }
                    onPaymentOneClickListener6.onCardsProcessed(false, processedCards, suggestedErrorMessage, !zAreEqual);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$3(PaymentOneClickFragment paymentOneClickFragment, Throwable th) {
        if (th != null) {
            PaymentViewModel paymentViewModel = paymentOneClickFragment.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            paymentViewModel.setRetry(true);
            paymentOneClickFragment.canModifyPrice = false;
            OnPaymentOneClickListener onPaymentOneClickListener = paymentOneClickFragment.onPaymentOneClickListener;
            if (onPaymentOneClickListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                onPaymentOneClickListener = null;
            }
            onPaymentOneClickListener.onCanModifyAmount(false);
            Map<String, String> map = paymentOneClickFragment.analyticsContextMap;
            OnPaymentOneClickListener onPaymentOneClickListener2 = paymentOneClickFragment.onPaymentOneClickListener;
            if (onPaymentOneClickListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                onPaymentOneClickListener2 = null;
            }
            Error error = new Error();
            Context context = paymentOneClickFragment.getContext();
            ProcessedCards processedCards = (ProcessedCards) new androidx.lifecycle.r0().getValue();
            PaymentViewModel paymentViewModel2 = paymentOneClickFragment.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            Error declinedCardError = ErrorExentionsKt.getDeclinedCardError(error, context, processedCards, paymentViewModel2.getPayWithCards(), th);
            String message = declinedCardError != null ? declinedCardError.getMessage() : null;
            PaymentViewModel paymentViewModel3 = paymentOneClickFragment.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel3 = null;
            }
            int size = paymentViewModel3.getPayWithCards().size();
            PaymentViewModel paymentViewModel4 = paymentOneClickFragment.viewModel;
            if (paymentViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel4 = null;
            }
            PaymentsAnalyticsExtensionsKt.trackAnalyticsUnsuccessfulPayment(map, onPaymentOneClickListener2, message, size, paymentViewModel4.getErrorCodeFromBackend());
            OnPaymentOneClickListener onPaymentOneClickListener3 = paymentOneClickFragment.onPaymentOneClickListener;
            if (onPaymentOneClickListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                onPaymentOneClickListener3 = null;
            }
            Error error2 = new Error();
            Context context2 = paymentOneClickFragment.getContext();
            ProcessedCards processedCards2 = (ProcessedCards) new androidx.lifecycle.r0().getValue();
            PaymentViewModel paymentViewModel5 = paymentOneClickFragment.viewModel;
            if (paymentViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel5 = null;
            }
            onPaymentOneClickListener3.onCardsProcessed(false, null, ErrorExentionsKt.getDeclinedCardError(error2, context2, processedCards2, paymentViewModel5.getPayWithCards(), th), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$4(PaymentOneClickFragment paymentOneClickFragment, Session session) {
        PaymentViewModel paymentViewModel = paymentOneClickFragment.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            Intrinsics.checkNotNull(session);
            paymentOneClickFragment.loadClientConfig(session);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Bundle arguments = paymentOneClickFragment.getArguments();
        linkedHashMap.put("SESSION_TOKEN", arguments != null ? arguments.getString("token") : null);
        Bundle arguments2 = paymentOneClickFragment.getArguments();
        linkedHashMap.put("CLIENT_ID", arguments2 != null ? arguments2.getString("clientId") : null);
        ((com.disney.wdpro.commons.f) paymentOneClickFragment).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$5(PaymentOneClickFragment paymentOneClickFragment, List list) {
        PaymentViewModel paymentViewModel = paymentOneClickFragment.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            paymentOneClickFragment.loadCreditCardData(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$6(PaymentOneClickFragment paymentOneClickFragment, Throwable th) {
        Loader loader;
        if (th != null) {
            LogInstrumentation.e("Payment Loading", "Error setting up the payment sheet", th);
            rm.o oVar = paymentOneClickFragment.get_binding();
            if (oVar != null && (loader = oVar.loadingCardSpinner) != null) {
                loader.setVisibility(8);
            }
            OnPaymentOneClickListener onPaymentOneClickListener = paymentOneClickFragment.onPaymentOneClickListener;
            if (onPaymentOneClickListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                onPaymentOneClickListener = null;
            }
            onPaymentOneClickListener.onSessionLoaded(false, th);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle arguments = paymentOneClickFragment.getArguments();
            linkedHashMap.put("SESSION_TOKEN", arguments != null ? arguments.getString("token") : null);
            Bundle arguments2 = paymentOneClickFragment.getArguments();
            linkedHashMap.put("CLIENT_ID", arguments2 != null ? arguments2.getString("clientId") : null);
            ((com.disney.wdpro.commons.f) paymentOneClickFragment).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$7(PaymentOneClickFragment paymentOneClickFragment, Boolean bool) {
        if (bool != null) {
            OnPaymentOneClickListener onPaymentOneClickListener = paymentOneClickFragment.onPaymentOneClickListener;
            PaymentViewModel paymentViewModel = null;
            if (onPaymentOneClickListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                onPaymentOneClickListener = null;
            }
            boolean zBooleanValue = bool.booleanValue();
            PaymentViewModel paymentViewModel2 = paymentOneClickFragment.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                paymentViewModel = paymentViewModel2;
            }
            onPaymentOneClickListener.onReadyToProcess(zBooleanValue, paymentViewModel.basicCardDetails());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$8(PaymentOneClickFragment paymentOneClickFragment, List list) {
        PaymentViewModel paymentViewModel = paymentOneClickFragment.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        if (paymentViewModel.getSessionLoaded()) {
            paymentOneClickFragment.loadCreditCardData(list);
        }
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final PaymentViewModelFactory getViewModelFactory() {
        PaymentViewModelFactory paymentViewModelFactory = this.viewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void hideKeyboard() {
        Object systemService = requireActivity().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        View view = getView();
        inputMethodManager.hideSoftInputFromWindow(view != null ? view.getWindowToken() : null, 0);
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        OnPaymentOneClickListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof OnPaymentOneClickListener) {
                this.onPaymentOneClickListener = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement OnPaymentOneClickListener");
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        PaymentViewModel paymentViewModel;
        super.onCreate(savedInstanceState);
        this.viewModel = (PaymentViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(PaymentViewModel.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            PaymentViewModel paymentViewModel2 = this.viewModel;
            if (paymentViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel2 = null;
            }
            paymentViewModel2.setDisplayExpiredCard(true);
            PaymentViewModel paymentViewModel3 = this.viewModel;
            if (paymentViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            } else {
                paymentViewModel = paymentViewModel3;
            }
            String string = arguments.getString("token");
            String str = string == null ? "" : string;
            String string2 = arguments.getString("clientId");
            String str2 = string2 == null ? "" : string2;
            String string3 = arguments.getString("authToken");
            String str3 = string3 == null ? "" : string3;
            String string4 = arguments.getString("hmacToken");
            String str4 = string4 == null ? "" : string4;
            String string5 = arguments.getString("hmacVersion");
            if (string5 == null) {
                string5 = "1";
            }
            paymentViewModel.loadSession(str, str2, str3, str4, string5);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Loader loader;
        Loader loader2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        PaymentViewModel paymentViewModel = null;
        Serializable serializable = arguments != null ? arguments.getSerializable(PaymentsConstants.DISPLAY_STYLE) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.constants.PaymentDisplayType");
        this.displayStyle = (PaymentDisplayType) serializable;
        this._binding = rm.o.c(inflater, container, false);
        rm.o oVar = get_binding();
        LinearLayout linearLayoutB = oVar != null ? oVar.b() : null;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            this.isNestedFlow = arguments2.getBoolean("displayAsNested");
            boolean z = arguments2.getBoolean("useLoader");
            if (z) {
                rm.o oVar2 = get_binding();
                if (oVar2 != null && (loader2 = oVar2.loadingCardSpinner) != null) {
                    loader2.setVisibility(0);
                }
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                rm.o oVar3 = get_binding();
                if (oVar3 != null && (loader = oVar3.loadingCardSpinner) != null) {
                    loader.setVisibility(4);
                }
            }
        }
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel2 = null;
        }
        paymentViewModel2.getProcessedCards().observe(getViewLifecycleOwner(), new EventObserver(new Function1() { // from class: com.disney.wdpro.paymentsui.fragments.i8
            public final Object invoke(Object obj) {
                return PaymentOneClickFragment.onCreateView$lambda$2(this.a, (ProcessedCards) obj);
            }
        }));
        PaymentViewModel paymentViewModel3 = this.viewModel;
        if (paymentViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel3 = null;
        }
        paymentViewModel3.getProcessError().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.j8
            public final void onChanged(Object obj) {
                PaymentOneClickFragment.onCreateView$lambda$3(this.a, (Throwable) obj);
            }
        });
        CardValidator.INSTANCE.setYearLength(4);
        PaymentViewModel paymentViewModel4 = this.viewModel;
        if (paymentViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel4 = null;
        }
        paymentViewModel4.getSession().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.k8
            public final void onChanged(Object obj) {
                PaymentOneClickFragment.onCreateView$lambda$4(this.a, (Session) obj);
            }
        });
        PaymentViewModel paymentViewModel5 = this.viewModel;
        if (paymentViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel5 = null;
        }
        paymentViewModel5.getDisplayCreditCards().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.l8
            public final void onChanged(Object obj) {
                PaymentOneClickFragment.onCreateView$lambda$5(this.a, (List) obj);
            }
        });
        PaymentViewModel paymentViewModel6 = this.viewModel;
        if (paymentViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel6 = null;
        }
        paymentViewModel6.getSessionError().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.m8
            public final void onChanged(Object obj) {
                PaymentOneClickFragment.onCreateView$lambda$6(this.a, (Throwable) obj);
            }
        });
        PaymentViewModel paymentViewModel7 = this.viewModel;
        if (paymentViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel7 = null;
        }
        paymentViewModel7.getReadyStatus().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.n8
            public final void onChanged(Object obj) {
                PaymentOneClickFragment.onCreateView$lambda$7(this.a, (Boolean) obj);
            }
        });
        PaymentViewModel paymentViewModel8 = this.viewModel;
        if (paymentViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel8;
        }
        paymentViewModel.getDisplayCreditCards().observe(getViewLifecycleOwner(), new androidx.lifecycle.s0() { // from class: com.disney.wdpro.paymentsui.fragments.o8
            public final void onChanged(Object obj) {
                PaymentOneClickFragment.onCreateView$lambda$8(this.a, (List) obj);
            }
        });
        return linearLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final void setViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.viewModelFactory = paymentViewModelFactory;
    }

    public final void updatePrice(double price) {
        if (this.canModifyPrice) {
            internalUpdatePrice(price);
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentOneClickFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @NotNull PaymentDisplayType paymentDisplayType, @NotNull String str5) {
        return INSTANCE.newInstance(str, str2, str3, str4, z, paymentDisplayType, str5);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final PaymentOneClickFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, boolean z2, @NotNull PaymentDisplayType paymentDisplayType, @NotNull String str5) {
        return INSTANCE.newInstance(str, str2, str3, str4, z, z2, paymentDisplayType, str5);
    }

    public final void updatePrice(int price) {
        updatePrice(DoubleExtensionsKt.toDoubleAndShift(price));
    }
}
