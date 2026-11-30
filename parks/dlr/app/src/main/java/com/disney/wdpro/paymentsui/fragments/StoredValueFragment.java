package com.disney.wdpro.paymentsui.fragments;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.activities.AddStoredValueActivity;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEventKt;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DpayButtonExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.FinancialSettingsHelperKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000µ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0006*\u0001m\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001qB1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J'\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0011H\u0016¢\u0006\u0004\b%\u0010\u0017J-\u0010*\u001a\u0004\u0018\u00010\u001b2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b*\u0010+J!\u0010,\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00112\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J!\u00108\u001a\u00020\u00112\b\u00106\u001a\u0004\u0018\u00010\u00072\u0006\u00107\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u00109J!\u0010;\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u00010\u00072\u0006\u00107\u001a\u00020\u0007H\u0016¢\u0006\u0004\b;\u00109J\u0017\u0010=\u001a\u00020\u00112\u0006\u0010<\u001a\u00020\u0007H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u00112\u0006\u0010?\u001a\u00020\u0007H\u0016¢\u0006\u0004\b@\u0010>J\u0017\u0010B\u001a\u00020\u00112\u0006\u0010A\u001a\u00020\u000eH\u0016¢\u0006\u0004\bB\u0010CJ\u0011\u0010G\u001a\u0004\u0018\u00010DH\u0000¢\u0006\u0004\bE\u0010FR\u0018\u0010H\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010K\u001a\u00020J8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bK\u0010LR\u0016\u0010N\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\"\u0010Q\u001a\u00020P8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010WR\u0016\u0010Y\u001a\u00020X8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\"\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040^8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b_\u0010`R\"\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010`R\u0016\u0010d\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010fR\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010fR\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010gR\u0018\u0010h\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010j\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010l\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010gR\u0014\u0010n\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010p\u001a\u0004\u0018\u00010D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010F¨\u0006r"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment$OnNewGiftCardEvent;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment$OnNewRewardsCardEvent;", "", "giftIconUrl", "rewardsIconUrl", "", "inLineView", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "analyticsService", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Class;)V", "", "gift", "rewards", "", "getBackupMultiStoredValueDisclaimer", "(II)V", "startAnalyticsService", "(Ljava/lang/Class;)V", "selectRewardsRadioBtn", "()V", "selectGiftRadioBtn", "preSel", "lock", "Landroid/view/View;", "view", "selectRadioBtn", "(Ljava/lang/String;ZLandroid/view/View;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroyView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "addStoredValueEvent", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "shouldLock", "showDeleteWarning", "shouldLockRewardsRadio", "(Ljava/lang/Boolean;Z)V", "shouldBeLocked", "shouldLockGiftRadio", "isReady", "readyToAdd", "(Z)V", "showWarning", "onScannerTimeout", "height", "scrollToCardNumberField", "(I)V", "Lrm/b;", "getBinding$dpay_ui_release", "()Lrm/b;", "getBinding", "_binding", "Lrm/b;", "Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment$OnPaymentAddEditStoredValueNavigationListener;", "onPaymentAddEditStoredValueNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment$OnPaymentAddEditStoredValueNavigationListener;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment;", "giftFrag", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment;", "rewardsFrag", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment;", "", "images", "Ljava/util/Map;", "", "analyticsContextMap", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment;", "currentFragment", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment;", "Ljava/lang/String;", "Z", "aService", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "mBound", "Ljava/lang/Boolean;", "maxLimitLock", "com/disney/wdpro/paymentsui/fragments/StoredValueFragment$dpayAnalyticsConnection$1", "dpayAnalyticsConnection", "Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment$dpayAnalyticsConnection$1;", "binding", "OnPaymentAddEditStoredValueNavigationListener", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoredValueFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoredValueFragment.kt\ncom/disney/wdpro/paymentsui/fragments/StoredValueFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,375:1\n1#2:376\n*E\n"})
public final class StoredValueFragment extends com.disney.wdpro.commons.f implements AddEditGiftCardFragment.OnNewGiftCardEvent, AddEditRewardsCardFragment.OnNewRewardsCardEvent {

    @Nullable
    private rm.b _binding;

    @Nullable
    private DpayAnalyticsService aService;

    @NotNull
    private Map<String, String> analyticsContextMap;

    @Nullable
    private Class<DpayAnalyticsService> analyticsService;
    private AddEditSVCardFragment currentFragment;

    @NotNull
    private final StoredValueFragment$dpayAnalyticsConnection$1 dpayAnalyticsConnection;
    private AddEditGiftCardFragment giftFrag;

    @NotNull
    private String giftIconUrl;
    private Map<String, String> images;
    private boolean inLineView;

    @Nullable
    private Boolean mBound;
    private boolean maxLimitLock;
    private OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener;
    private AddEditRewardsCardFragment rewardsFrag;

    @NotNull
    private String rewardsIconUrl;
    private PaymentViewModel viewModel;

    @Inject
    public PaymentViewModelFactory viewModelFactory;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\bH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment$OnPaymentAddEditStoredValueNavigationListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "onAddStoredValueCard", "", "displayCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onShowWarningDialog", "shouldBeShown", "", "onScannerTimeout", "showWarning", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OnPaymentAddEditStoredValueNavigationListener extends DpayListener {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onError(@NotNull OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener, @NotNull String str, @NotNull String str2, @Nullable Throwable th) {
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "subtitle");
                OnPaymentAddEditStoredValueNavigationListener.super.onError(str, str2, th);
            }
        }

        static /* synthetic */ void onAddStoredValueCard$default(OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener, DisplayCard displayCard, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAddStoredValueCard");
            }
            if ((i & 1) != 0) {
                displayCard = null;
            }
            onPaymentAddEditStoredValueNavigationListener.onAddStoredValueCard(displayCard);
        }

        void onAddStoredValueCard(@Nullable DisplayCard displayCard);

        void onScannerTimeout(boolean showWarning);

        void onShowWarningDialog(boolean shouldBeShown);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CardTypeEnum.values().length];
            try {
                iArr[CardTypeEnum.GIFT_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CardTypeEnum.REWARDS_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.disney.wdpro.paymentsui.fragments.StoredValueFragment$dpayAnalyticsConnection$1] */
    public StoredValueFragment(@NotNull String str, @NotNull String str2, boolean z, @Nullable Class<DpayAnalyticsService> cls) {
        Intrinsics.checkNotNullParameter(str, "giftIconUrl");
        Intrinsics.checkNotNullParameter(str2, "rewardsIconUrl");
        this.analyticsService = cls;
        this.analyticsContextMap = new LinkedHashMap();
        this.giftIconUrl = str;
        this.rewardsIconUrl = str2;
        this.inLineView = z;
        this.mBound = Boolean.FALSE;
        this.dpayAnalyticsConnection = new ServiceConnection() { // from class: com.disney.wdpro.paymentsui.fragments.StoredValueFragment$dpayAnalyticsConnection$1
            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName className, IBinder service) {
                Intrinsics.checkNotNullParameter(className, "className");
                Intrinsics.checkNotNullParameter(service, "service");
                this.this$0.aService = ((DpayAnalyticsService.DpayAnalyticsBinder) service).getThis$0();
                this.this$0.mBound = Boolean.TRUE;
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName arg0) {
                Intrinsics.checkNotNullParameter(arg0, "arg0");
                this.this$0.mBound = Boolean.FALSE;
            }
        };
    }

    private final void getBackupMultiStoredValueDisclaimer(int gift, int rewards) {
        TextView textView;
        String strReplaceFirst$default;
        rm.b bVar = get_binding();
        if (bVar == null || (textView = bVar.storedValueCardUsage) == null) {
            return;
        }
        String strPaymentCopy = PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_stored_multi_card_disclaimer");
        textView.setText((strPaymentCopy == null || (strReplaceFirst$default = StringsKt.replaceFirst$default(strPaymentCopy, PaymentsConstants.ARG_TWO_REPLACE, String.valueOf(gift), false, 4, (Object) null)) == null) ? null : StringsKt.replaceFirst$default(strReplaceFirst$default, PaymentsConstants.ARG_TWO_REPLACE, String.valueOf(rewards), false, 4, (Object) null));
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final rm.b get_binding() {
        return this._binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0(StoredValueFragment storedValueFragment, RadioGroup radioGroup, int i) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        RadioGroup radioGroup2;
        Button button;
        Intrinsics.checkNotNullParameter(radioGroup, "<unused var>");
        OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener = storedValueFragment.onPaymentAddEditStoredValueNavigationListener;
        if (onPaymentAddEditStoredValueNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            onPaymentAddEditStoredValueNavigationListener = null;
        }
        onPaymentAddEditStoredValueNavigationListener.onScannerTimeout(false);
        androidx.fragment.app.r activity = storedValueFragment.getActivity();
        RadioButton radioButton = activity != null ? (RadioButton) activity.findViewById(i) : null;
        if (radioButton != null && Intrinsics.areEqual(radioButton.getTag(), storedValueFragment.getString(com.disney.wdpro.j.payment_gift_tag))) {
            storedValueFragment.selectGiftRadioBtn();
            return;
        }
        if (radioButton != null && Intrinsics.areEqual(radioButton.getTag(), storedValueFragment.getString(com.disney.wdpro.j.payment_rewards_tag))) {
            storedValueFragment.selectRewardsRadioBtn();
            return;
        }
        rm.b bVar = storedValueFragment.get_binding();
        if (bVar != null && (button = bVar.svSavePaymentCard) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.e9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StoredValueFragment.onCreateView$lambda$0$1(view);
                }
            });
        }
        rm.b bVar2 = storedValueFragment.get_binding();
        if (bVar2 != null && (radioGroup2 = bVar2.storedValueRadioGroup) != null) {
            radioGroup2.requestFocus();
        }
        androidx.fragment.app.r activity2 = storedValueFragment.getActivity();
        if (activity2 != null) {
            com.disney.wdpro.support.util.u.b(activity2);
        }
        rm.b bVar3 = storedValueFragment.get_binding();
        if (bVar3 != null && (frameLayout2 = bVar3.addGiftCardFragmentContainer) != null) {
            frameLayout2.setVisibility(8);
        }
        rm.b bVar4 = storedValueFragment.get_binding();
        if (bVar4 == null || (frameLayout = bVar4.addRewardsCardFragmentContainer) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0$1(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateView$lambda$1(StoredValueFragment storedValueFragment, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !(view instanceof EditText)) {
            return true;
        }
        Rect rect = new Rect();
        EditText editText = (EditText) view;
        editText.getGlobalVisibleRect(rect);
        if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return true;
        }
        editText.clearFocus();
        androidx.fragment.app.r activity = storedValueFragment.getActivity();
        if (activity == null) {
            return true;
        }
        Object systemService = activity.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scrollToCardNumberField$lambda$0(StoredValueFragment storedValueFragment, int i) {
        ScrollView scrollView;
        Button button;
        rm.b bVar = storedValueFragment.get_binding();
        if (bVar == null || (scrollView = bVar.storedValueScrollView) == null) {
            return;
        }
        rm.b bVar2 = storedValueFragment.get_binding();
        scrollView.scrollTo(0, i + ((bVar2 == null || (button = bVar2.svSavePaymentCard) == null) ? 50 : button.getHeight()));
    }

    private final void selectGiftRadioBtn() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        Button button;
        AddEditGiftCardFragment addEditGiftCardFragment = this.giftFrag;
        if (addEditGiftCardFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftFrag");
            addEditGiftCardFragment = null;
        }
        this.currentFragment = addEditGiftCardFragment;
        rm.b bVar = get_binding();
        if (bVar != null && (button = bVar.svSavePaymentCard) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.b9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StoredValueFragment.selectGiftRadioBtn$lambda$0(this.a, view);
                }
            });
        }
        rm.b bVar2 = get_binding();
        if (bVar2 != null && (frameLayout2 = bVar2.addRewardsCardFragmentContainer) != null) {
            frameLayout2.setVisibility(8);
        }
        rm.b bVar3 = get_binding();
        if (bVar3 != null && (frameLayout = bVar3.addGiftCardFragmentContainer) != null) {
            frameLayout.setVisibility(0);
        }
        DpayAnalyticsService dpayAnalyticsService = this.aService;
        if (dpayAnalyticsService != null) {
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(this.analyticsContextMap, PaymentsAnalyticsEvent.DisneyGiftorDineCard, dpayAnalyticsService);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void selectGiftRadioBtn$lambda$0(StoredValueFragment storedValueFragment, View view) {
        AddEditGiftCardFragment addEditGiftCardFragment = storedValueFragment.giftFrag;
        if (addEditGiftCardFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftFrag");
            addEditGiftCardFragment = null;
        }
        addEditGiftCardFragment.saveCard();
    }

    private final void selectRadioBtn(String preSel, boolean lock, View view) {
        RadioButton radioButton;
        RadioButton radioButton2;
        RadioGroup radioGroup;
        RadioButton radioButton3;
        RadioButton radioButton4;
        RadioGroup radioGroup2;
        CharSequence text = null;
        if (Intrinsics.areEqual(preSel, CardTypeEnum.GIFT_CARD.value())) {
            rm.b bVar = get_binding();
            if (bVar != null && (radioGroup2 = bVar.storedValueRadioGroup) != null) {
                radioGroup2.check(com.disney.wdpro.f.giftCardRadioButton);
            }
            rm.b bVar2 = get_binding();
            if (bVar2 != null && (radioButton3 = bVar2.giftCardRadioButton) != null) {
                rm.b bVar3 = get_binding();
                if (bVar3 != null && (radioButton4 = bVar3.giftCardRadioButton) != null) {
                    text = radioButton4.getText();
                }
                radioButton3.announceForAccessibility(text);
            }
            selectGiftRadioBtn();
            shouldLockGiftRadio(Boolean.valueOf(lock), false);
        } else if (Intrinsics.areEqual(preSel, CardTypeEnum.REWARDS_CARD.value())) {
            rm.b bVar4 = get_binding();
            if (bVar4 != null && (radioGroup = bVar4.storedValueRadioGroup) != null) {
                radioGroup.check(com.disney.wdpro.f.rewardsCardRadioButton);
            }
            rm.b bVar5 = get_binding();
            if (bVar5 != null && (radioButton = bVar5.rewardsCardRadioButton) != null) {
                rm.b bVar6 = get_binding();
                if (bVar6 != null && (radioButton2 = bVar6.giftCardRadioButton) != null) {
                    text = radioButton2.getText();
                }
                radioButton.announceForAccessibility(text);
            }
            selectRewardsRadioBtn();
            shouldLockRewardsRadio(Boolean.valueOf(lock), false);
        }
        this.maxLimitLock = lock;
    }

    private final void selectRewardsRadioBtn() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        Button button;
        AddEditRewardsCardFragment addEditRewardsCardFragment = this.rewardsFrag;
        if (addEditRewardsCardFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsFrag");
            addEditRewardsCardFragment = null;
        }
        this.currentFragment = addEditRewardsCardFragment;
        rm.b bVar = get_binding();
        if (bVar != null && (button = bVar.svSavePaymentCard) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.d9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StoredValueFragment.selectRewardsRadioBtn$lambda$0(this.a, view);
                }
            });
        }
        rm.b bVar2 = get_binding();
        if (bVar2 != null && (frameLayout2 = bVar2.addGiftCardFragmentContainer) != null) {
            frameLayout2.setVisibility(8);
        }
        rm.b bVar3 = get_binding();
        if (bVar3 != null && (frameLayout = bVar3.addRewardsCardFragmentContainer) != null) {
            frameLayout.setVisibility(0);
        }
        DpayAnalyticsService dpayAnalyticsService = this.aService;
        if (dpayAnalyticsService != null) {
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(this.analyticsContextMap, PaymentsAnalyticsEvent.DisneyRewardsCard, dpayAnalyticsService);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void selectRewardsRadioBtn$lambda$0(StoredValueFragment storedValueFragment, View view) {
        AddEditRewardsCardFragment addEditRewardsCardFragment = storedValueFragment.rewardsFrag;
        if (addEditRewardsCardFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsFrag");
            addEditRewardsCardFragment = null;
        }
        addEditRewardsCardFragment.saveCard();
    }

    private final void startAnalyticsService(Class<DpayAnalyticsService> analyticsService) {
        requireActivity().bindService(new Intent(requireContext(), analyticsService), this.dpayAnalyticsConnection, 1);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment.OnNewGiftCardEvent, com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment.OnNewRewardsCardEvent
    public void addStoredValueEvent(@NotNull DisplayCard card) {
        String nickname;
        DpayAnalyticsService dpayAnalyticsService;
        Intrinsics.checkNotNullParameter(card, "card");
        CardTypeEnum type = card.getDetails().getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            DpayAnalyticsService dpayAnalyticsService2 = this.aService;
            if (dpayAnalyticsService2 != null) {
                PaymentsAnalyticsExtensionsKt.trackAnalyticsAddPaymentSave(this.analyticsContextMap, PaymentsAnalyticsEventKt.GC_PAYMENT_TYPE, dpayAnalyticsService2);
            }
        } else if (i == 2 && (dpayAnalyticsService = this.aService) != null) {
            PaymentsAnalyticsExtensionsKt.trackAnalyticsAddPaymentSave(this.analyticsContextMap, PaymentsAnalyticsEventKt.RC_PAYMENT_TYPE, dpayAnalyticsService);
        }
        OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener = null;
        if (card.getDetails().isSaveToProfile() && (nickname = card.getDetails().getNickname()) != null && nickname.length() == 0) {
            card.getDetails().setNickname(null);
        }
        if (this.inLineView) {
            OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener2 = this.onPaymentAddEditStoredValueNavigationListener;
            if (onPaymentAddEditStoredValueNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            } else {
                onPaymentAddEditStoredValueNavigationListener = onPaymentAddEditStoredValueNavigationListener2;
            }
            onPaymentAddEditStoredValueNavigationListener.onAddStoredValueCard(card);
            return;
        }
        AddStoredValueActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.activities.AddStoredValueActivity");
        AddStoredValueActivity addStoredValueActivity = activity;
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        PaymentViewModel.validateStoredValueCard$default(paymentViewModel, card, false, 2, null);
        addStoredValueActivity.addStoredValue(card);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Nullable
    public final rm.b getBinding$dpay_ui_release() {
        return get_binding();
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

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (!this.inLineView) {
            if (context instanceof OnPaymentAddEditStoredValueNavigationListener) {
                this.onPaymentAddEditStoredValueNavigationListener = (OnPaymentAddEditStoredValueNavigationListener) context;
                return;
            }
            throw new RuntimeException(context + " must implement onPaymentReadyListener");
        }
        OnPaymentAddEditStoredValueNavigationListener parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof OnPaymentAddEditStoredValueNavigationListener) {
                this.onPaymentAddEditStoredValueNavigationListener = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement OnPaymentAddEditStoredValueNavigationListener");
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getActivity() != null) {
            this.viewModel = (PaymentViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(PaymentViewModel.class);
            Class<DpayAnalyticsService> cls = this.analyticsService;
            if (cls != null) {
                startAnalyticsService(cls);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        String storedValueDisclaimer;
        rm.b bVar;
        TextView textView;
        rm.b bVar2;
        TextView textView2;
        TextView textView3;
        String multiStoredValueDisclaimer;
        TextView textView4;
        String storedValueRadioLabelRewards;
        rm.b bVar3;
        RadioButton radioButton;
        String storedValueRadioLabelGift;
        rm.b bVar4;
        RadioButton radioButton2;
        String globalByKey;
        rm.b bVar5;
        Button button;
        RadioGroup radioGroup;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = rm.b.c(getLayoutInflater(), container, false);
        rm.b bVar6 = get_binding();
        CharSequence text = null;
        RelativeLayout relativeLayoutB = bVar6 != null ? bVar6.b() : null;
        this.images = MapsKt.mapOf(new Pair[]{TuplesKt.to(PaymentsConstants.GC, this.giftIconUrl), TuplesKt.to("REWARDS_CARD", this.rewardsIconUrl)});
        CardValidator cardValidator = CardValidator.INSTANCE;
        Boolean bool = (Boolean) cardValidator.getFinancialSettingsHelper().getFinancialSettings().get(FinancialSettingsHelperKt.REQUIRE_GIFT_CARD_EAN);
        Map<String, String> map = this.images;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("images");
            map = null;
        }
        this.giftFrag = new AddEditGiftCardFragment(bool, String.valueOf(map.get(PaymentsConstants.GC)), this.analyticsService);
        androidx.fragment.app.n0 n0VarR = getChildFragmentManager().r();
        int i = com.disney.wdpro.f.addGiftCardFragmentContainer;
        Fragment fragment = this.giftFrag;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftFrag");
            fragment = null;
        }
        n0VarR.b(i, fragment).k();
        Boolean bool2 = (Boolean) cardValidator.getFinancialSettingsHelper().getFinancialSettings().get(FinancialSettingsHelperKt.REQUIRE_REWARDS_CARD_SECURITY_CODE);
        Map<String, String> map2 = this.images;
        if (map2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("images");
            map2 = null;
        }
        this.rewardsFrag = new AddEditRewardsCardFragment(bool2, String.valueOf(map2.get("REWARDS_CARD")), this.analyticsService);
        androidx.fragment.app.n0 n0VarR2 = getChildFragmentManager().r();
        int i2 = com.disney.wdpro.f.addRewardsCardFragmentContainer;
        Fragment fragment2 = this.rewardsFrag;
        if (fragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsFrag");
            fragment2 = null;
        }
        n0VarR2.b(i2, fragment2).k();
        rm.b bVar7 = get_binding();
        if (bVar7 != null && (radioGroup = bVar7.storedValueRadioGroup) != null) {
            radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.z8
                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup2, int i3) {
                    StoredValueFragment.onCreateView$lambda$0(this.a, radioGroup2, i3);
                }
            });
        }
        if (relativeLayoutB != null) {
            relativeLayoutB.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.paymentsui.fragments.a9
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return StoredValueFragment.onCreateView$lambda$1(this.a, view, motionEvent);
                }
            });
        }
        ContentCopyData contentCopyData = cardValidator.getContentCopyData();
        if (contentCopyData != null && (globalByKey = ContentCopyHelperKt.getGlobalByKey(contentCopyData, PaymentsConstants.CONTINUE)) != null && (bVar5 = get_binding()) != null && (button = bVar5.svSavePaymentCard) != null) {
            button.setText(globalByKey);
        }
        ContentCopyData contentCopyData2 = cardValidator.getContentCopyData();
        if (contentCopyData2 != null && (storedValueRadioLabelGift = ContentCopyHelperKt.getStoredValueRadioLabelGift(contentCopyData2)) != null && (bVar4 = get_binding()) != null && (radioButton2 = bVar4.giftCardRadioButton) != null) {
            radioButton2.setText(storedValueRadioLabelGift);
        }
        ContentCopyData contentCopyData3 = cardValidator.getContentCopyData();
        if (contentCopyData3 != null && (storedValueRadioLabelRewards = ContentCopyHelperKt.getStoredValueRadioLabelRewards(contentCopyData3)) != null && (bVar3 = get_binding()) != null && (radioButton = bVar3.rewardsCardRadioButton) != null) {
            radioButton.setText(storedValueRadioLabelRewards);
        }
        boolean z = cardValidator.getCardCountLimits().getSvTotal() > 1;
        if (z) {
            ContentCopyData contentCopyData4 = cardValidator.getContentCopyData();
            if (contentCopyData4 == null || (multiStoredValueDisclaimer = ContentCopyHelperKt.getMultiStoredValueDisclaimer(contentCopyData4, cardValidator.getCardCountLimits().getGift(), cardValidator.getCardCountLimits().getRewards())) == null) {
                getBackupMultiStoredValueDisclaimer(cardValidator.getCardCountLimits().getGift(), cardValidator.getCardCountLimits().getRewards());
            } else {
                rm.b bVar8 = get_binding();
                if (bVar8 != null && (textView4 = bVar8.storedValueCardUsage) != null) {
                    textView4.setText(multiStoredValueDisclaimer);
                }
            }
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            ContentCopyData contentCopyData5 = cardValidator.getContentCopyData();
            if (contentCopyData5 != null && (storedValueDisclaimer = ContentCopyHelperKt.getStoredValueDisclaimer(contentCopyData5)) != null && (bVar = get_binding()) != null && (textView = bVar.storedValueCardUsage) != null) {
                textView.setText(storedValueDisclaimer);
            }
        }
        rm.b bVar9 = get_binding();
        if (bVar9 != null && (textView3 = bVar9.barcodeScannerUsage) != null) {
            text = textView3.getText();
        }
        if ((text == null || StringsKt.isBlank(text)) && (bVar2 = get_binding()) != null && (textView2 = bVar2.barcodeScannerUsage) != null) {
            textView2.setText(PaymentCopyTextKt.paymentCopy((Fragment) this, "payment_barcode_scanner_usage"));
        }
        return relativeLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment.OnNewGiftCardEvent
    public void onScannerTimeout(boolean showWarning) {
        OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener = this.onPaymentAddEditStoredValueNavigationListener;
        if (onPaymentAddEditStoredValueNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            onPaymentAddEditStoredValueNavigationListener = null;
        }
        onPaymentAddEditStoredValueNavigationListener.onScannerTimeout(showWarning);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(PaymentsConstants.PRE_SELECTED_RADIO)) == null) {
            return;
        }
        selectRadioBtn(string, arguments.getBoolean(PaymentsConstants.PRE_SELECTED_LOCK), view);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment.OnNewGiftCardEvent, com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment.OnNewRewardsCardEvent
    public void readyToAdd(boolean isReady) throws NoWhenBranchMatchedException {
        rm.b bVar;
        Button button;
        if (getView() == null || (bVar = get_binding()) == null || (button = bVar.svSavePaymentCard) == null) {
            return;
        }
        DpayButtonExtensionsKt.setEnablePaymentButton(button, isReady);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment.OnNewGiftCardEvent
    public void scrollToCardNumberField(final int height) {
        ScrollView scrollView;
        rm.b bVar = get_binding();
        if (bVar == null || (scrollView = bVar.storedValueScrollView) == null) {
            return;
        }
        scrollView.post(new Runnable() { // from class: com.disney.wdpro.paymentsui.fragments.c9
            @Override // java.lang.Runnable
            public final void run() {
                StoredValueFragment.scrollToCardNumberField$lambda$0(this.a, height);
            }
        });
    }

    public final void setViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.viewModelFactory = paymentViewModelFactory;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment.OnNewGiftCardEvent
    public void shouldLockGiftRadio(@Nullable Boolean shouldBeLocked, boolean showDeleteWarning) {
        rm.b bVar;
        if (this.maxLimitLock || (bVar = get_binding()) == null) {
            return;
        }
        OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener = null;
        if (shouldBeLocked == null) {
            bVar.rewardsCardRadioButton.setEnabled(true);
            bVar.rewardsCardRadioButton.setClickable(true);
            bVar.storedValueRadioGroup.clearCheck();
            bVar.rewardsCardRadioButton.setButtonDrawable(com.disney.wdpro.d.payments_green_selector_radio_btn);
            bVar.rewardsCardRadioButton.setTextColor(getResources().getColor(com.disney.wdpro.b.payment_primary_header));
            OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener2 = this.onPaymentAddEditStoredValueNavigationListener;
            if (onPaymentAddEditStoredValueNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            } else {
                onPaymentAddEditStoredValueNavigationListener = onPaymentAddEditStoredValueNavigationListener2;
            }
            onPaymentAddEditStoredValueNavigationListener.onShowWarningDialog(false);
            return;
        }
        if (shouldBeLocked.booleanValue()) {
            bVar.rewardsCardRadioButton.setEnabled(false);
            bVar.rewardsCardRadioButton.setClickable(false);
            bVar.rewardsCardRadioButton.setButtonDrawable(com.disney.wdpro.d.payments_ic_radio_disabled);
            bVar.rewardsCardRadioButton.setTextColor(getResources().getColor(com.disney.wdpro.b.payment_disabled_radio_btn_text));
            OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener3 = this.onPaymentAddEditStoredValueNavigationListener;
            if (onPaymentAddEditStoredValueNavigationListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            } else {
                onPaymentAddEditStoredValueNavigationListener = onPaymentAddEditStoredValueNavigationListener3;
            }
            onPaymentAddEditStoredValueNavigationListener.onShowWarningDialog(showDeleteWarning);
            return;
        }
        bVar.rewardsCardRadioButton.setEnabled(true);
        bVar.rewardsCardRadioButton.setClickable(true);
        bVar.rewardsCardRadioButton.setButtonDrawable(com.disney.wdpro.d.payments_green_selector_radio_btn);
        bVar.rewardsCardRadioButton.setTextColor(getResources().getColor(com.disney.wdpro.b.payment_primary_header));
        OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener4 = this.onPaymentAddEditStoredValueNavigationListener;
        if (onPaymentAddEditStoredValueNavigationListener4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
        } else {
            onPaymentAddEditStoredValueNavigationListener = onPaymentAddEditStoredValueNavigationListener4;
        }
        onPaymentAddEditStoredValueNavigationListener.onShowWarningDialog(showDeleteWarning);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment.OnNewRewardsCardEvent
    public void shouldLockRewardsRadio(@Nullable Boolean shouldLock, boolean showDeleteWarning) {
        rm.b bVar;
        if (this.maxLimitLock || (bVar = get_binding()) == null) {
            return;
        }
        OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener = null;
        if (shouldLock == null) {
            bVar.giftCardRadioButton.setEnabled(true);
            bVar.giftCardRadioButton.setClickable(true);
            bVar.storedValueRadioGroup.clearCheck();
            bVar.giftCardRadioButton.setButtonDrawable(com.disney.wdpro.d.payments_green_selector_radio_btn);
            bVar.giftCardRadioButton.setTextColor(getResources().getColor(com.disney.wdpro.b.payment_primary_header));
            OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener2 = this.onPaymentAddEditStoredValueNavigationListener;
            if (onPaymentAddEditStoredValueNavigationListener2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            } else {
                onPaymentAddEditStoredValueNavigationListener = onPaymentAddEditStoredValueNavigationListener2;
            }
            onPaymentAddEditStoredValueNavigationListener.onShowWarningDialog(false);
            return;
        }
        if (shouldLock.booleanValue()) {
            bVar.giftCardRadioButton.setEnabled(false);
            bVar.giftCardRadioButton.setClickable(false);
            bVar.giftCardRadioButton.setButtonDrawable(com.disney.wdpro.d.payments_ic_radio_disabled);
            bVar.giftCardRadioButton.setTextColor(getResources().getColor(com.disney.wdpro.b.payment_disabled_radio_btn_text));
            OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener3 = this.onPaymentAddEditStoredValueNavigationListener;
            if (onPaymentAddEditStoredValueNavigationListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            } else {
                onPaymentAddEditStoredValueNavigationListener = onPaymentAddEditStoredValueNavigationListener3;
            }
            onPaymentAddEditStoredValueNavigationListener.onShowWarningDialog(showDeleteWarning);
            return;
        }
        bVar.giftCardRadioButton.setEnabled(true);
        bVar.giftCardRadioButton.setClickable(true);
        bVar.giftCardRadioButton.setButtonDrawable(com.disney.wdpro.d.payments_green_selector_radio_btn);
        bVar.giftCardRadioButton.setTextColor(getResources().getColor(com.disney.wdpro.b.payment_primary_header));
        OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener4 = this.onPaymentAddEditStoredValueNavigationListener;
        if (onPaymentAddEditStoredValueNavigationListener4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
        } else {
            onPaymentAddEditStoredValueNavigationListener = onPaymentAddEditStoredValueNavigationListener4;
        }
        onPaymentAddEditStoredValueNavigationListener.onShowWarningDialog(showDeleteWarning);
    }

    public /* synthetic */ StoredValueFragment(String str, String str2, boolean z, Class cls, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z, cls);
    }
}
