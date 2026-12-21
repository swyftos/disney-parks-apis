package com.disney.wdpro.paymentsui.fragments;

import android.content.ComponentCallbacks2;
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
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.paymentsui.activities.AddStoredValueActivity;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.DpayButtonExtensionsKt;
import com.disney.wdpro.paymentsui.utils.DpayListener;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.support.util.KeyboardUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: StoredValueFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000«\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0005*\u0001c\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001fB1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00132\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J'\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J-\u0010)\u001a\u0004\u0018\u00010\u000e2\u0006\u0010&\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b)\u0010*J!\u0010+\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020\u00132\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u00132\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J!\u00107\u001a\u00020\u00132\b\u00105\u001a\u0004\u0018\u00010\u00072\u0006\u00106\u001a\u00020\u0007H\u0016¢\u0006\u0004\b7\u00108J!\u0010:\u001a\u00020\u00132\b\u00109\u001a\u0004\u0018\u00010\u00072\u0006\u00106\u001a\u00020\u0007H\u0016¢\u0006\u0004\b:\u00108J\u0017\u0010<\u001a\u00020\u00132\u0006\u0010;\u001a\u00020\u0007H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\u0007H\u0016¢\u0006\u0004\b?\u0010=R\u0016\u0010A\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010G\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010MR\u0016\u0010O\u001a\u00020N8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\"\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\"\u0010X\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010VR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\\R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\\R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010]R\u0018\u0010^\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010`\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010]R\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010e¨\u0006g"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment;", "Lcom/disney/wdpro/commons/BaseFragment;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment$OnNewGiftCardEvent;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment$OnNewRewardsCardEvent;", "", "giftIconUrl", "rewardsIconUrl", "", "inLineView", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "analyticsService", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Class;)V", "Landroid/view/View;", "view", "", "gift", "rewards", "", "getBackupMultiStoredValueDisclaimer", "(Landroid/view/View;II)V", "startAnalyticsService", "(Ljava/lang/Class;)V", "selectRewardsRadioBtn", "(Landroid/view/View;)V", "selectGiftRadioBtn", "preSel", "lock", "selectRadioBtn", "(Ljava/lang/String;ZLandroid/view/View;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "addStoredValueEvent", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "shouldLock", "showDeleteWarning", "shouldLockRewardsRadio", "(Ljava/lang/Boolean;Z)V", "shouldBeLocked", "shouldLockGiftRadio", "isReady", "readyToAdd", "(Z)V", "showWarning", "onScannerTimeout", "Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment$OnPaymentAddEditStoredValueNavigationListener;", "onPaymentAddEditStoredValueNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment$OnPaymentAddEditStoredValueNavigationListener;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment;", "giftFrag", "Lcom/disney/wdpro/paymentsui/fragments/AddEditGiftCardFragment;", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment;", "rewardsFrag", "Lcom/disney/wdpro/paymentsui/fragments/AddEditRewardsCardFragment;", "", "images", "Ljava/util/Map;", "", "analyticsContextMap", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment;", "currentFragment", "Lcom/disney/wdpro/paymentsui/fragments/AddEditSVCardFragment;", "Ljava/lang/String;", "Z", "aService", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "mBound", "Ljava/lang/Boolean;", "maxLimitLock", "com/disney/wdpro/paymentsui/fragments/StoredValueFragment$dpayAnalyticsConnection$1", "dpayAnalyticsConnection", "Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment$dpayAnalyticsConnection$1;", "OnPaymentAddEditStoredValueNavigationListener", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StoredValueFragment extends BaseFragment implements AddEditGiftCardFragment.OnNewGiftCardEvent, AddEditRewardsCardFragment.OnNewRewardsCardEvent {
    public Map<Integer, View> _$_findViewCache;
    private DpayAnalyticsService aService;
    private Map<String, String> analyticsContextMap;
    private Class<DpayAnalyticsService> analyticsService;
    private AddEditSVCardFragment currentFragment;
    private final StoredValueFragment$dpayAnalyticsConnection$1 dpayAnalyticsConnection;
    private AddEditGiftCardFragment giftFrag;
    private String giftIconUrl;
    private Map<String, String> images;
    private boolean inLineView;
    private Boolean mBound;
    private boolean maxLimitLock;
    private OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener;
    private AddEditRewardsCardFragment rewardsFrag;
    private String rewardsIconUrl;
    private PaymentViewModel viewModel;

    @Inject
    public PaymentViewModelFactory viewModelFactory;

    /* JADX INFO: compiled from: StoredValueFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\bH&¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment$OnPaymentAddEditStoredValueNavigationListener;", "Lcom/disney/wdpro/paymentsui/utils/DpayListener;", "onAddStoredValueCard", "", "displayCard", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "onScannerTimeout", "showWarning", "", "onShowWarningDialog", "shouldBeShown", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface OnPaymentAddEditStoredValueNavigationListener extends DpayListener {
        void onAddStoredValueCard(DisplayCard displayCard);

        void onScannerTimeout(boolean showWarning);

        void onShowWarningDialog(boolean shouldBeShown);
    }

    /* JADX INFO: compiled from: StoredValueFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$5$lambda$3(View view) {
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.disney.wdpro.paymentsui.fragments.StoredValueFragment$dpayAnalyticsConnection$1] */
    public StoredValueFragment(String giftIconUrl, String rewardsIconUrl, boolean z, Class<DpayAnalyticsService> cls) {
        Intrinsics.checkNotNullParameter(giftIconUrl, "giftIconUrl");
        Intrinsics.checkNotNullParameter(rewardsIconUrl, "rewardsIconUrl");
        this._$_findViewCache = new LinkedHashMap();
        this.analyticsService = cls;
        this.analyticsContextMap = new LinkedHashMap();
        this.giftIconUrl = giftIconUrl;
        this.rewardsIconUrl = rewardsIconUrl;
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public final PaymentViewModelFactory getViewModelFactory() throws UninitializedPropertyAccessException {
        PaymentViewModelFactory paymentViewModelFactory = this.viewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ComponentCallbacks2 application = activity.getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
            ((PaymentsComponentProvider) application).getPaymentsComponent().inject(this);
            this.viewModel = (PaymentViewModel) ViewModelProviders.of(requireActivity(), getViewModelFactory()).get(PaymentViewModel.class);
            Class<DpayAnalyticsService> cls = this.analyticsService;
            if (cls != null) {
                startAnalyticsService(cls);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        String storedValueDisclaimer;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        final View view = inflater.inflate(R.layout.activity_add_stored_value, container, false);
        this.images = MapsKt.mapOf(TuplesKt.to("GIFT_CARD", this.giftIconUrl), TuplesKt.to("REWARDS_CARD", this.rewardsIconUrl));
        CardValidator cardValidator = CardValidator.INSTANCE;
        Boolean bool = (Boolean) cardValidator.getFinancialSettingsHelper().getFinancialSettings().get("REQUIRE_GIFT_CARD_EAN");
        Map<String, String> map = this.images;
        Unit unit = null;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("images");
            map = null;
        }
        this.giftFrag = new AddEditGiftCardFragment(bool, String.valueOf(map.get("GIFT_CARD")), this.analyticsService);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        int i = R.id.addGiftCardFragmentContainer;
        Fragment fragment = this.giftFrag;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftFrag");
            fragment = null;
        }
        fragmentTransactionBeginTransaction.add(i, fragment).commit();
        Boolean bool2 = (Boolean) cardValidator.getFinancialSettingsHelper().getFinancialSettings().get("REQUIRE_REWARDS_CARD_SECURITY_CODE");
        Map<String, String> map2 = this.images;
        if (map2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("images");
            map2 = null;
        }
        this.rewardsFrag = new AddEditRewardsCardFragment(bool2, String.valueOf(map2.get("REWARDS_CARD")), this.analyticsService);
        FragmentTransaction fragmentTransactionBeginTransaction2 = getChildFragmentManager().beginTransaction();
        int i2 = R.id.addRewardsCardFragmentContainer;
        Fragment fragment2 = this.rewardsFrag;
        if (fragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsFrag");
            fragment2 = null;
        }
        fragmentTransactionBeginTransaction2.add(i2, fragment2).commit();
        ((RadioGroup) view.findViewById(R.id.storedValueRadioGroup)).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.disney.wdpro.paymentsui.fragments.StoredValueFragment$$ExternalSyntheticLambda0
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i3) throws UninitializedPropertyAccessException {
                StoredValueFragment.onCreateView$lambda$5(this.f$0, view, radioGroup, i3);
            }
        });
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.disney.wdpro.paymentsui.fragments.StoredValueFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return StoredValueFragment.onCreateView$lambda$7(this.f$0, view2, motionEvent);
            }
        });
        String globalByKey = ContentCopyHelperKt.getGlobalByKey(cardValidator.getContentCopyData(), "continue");
        if (globalByKey != null) {
            ((Button) view.findViewById(R.id.svSavePaymentCard)).setText(globalByKey);
        }
        String storedValueRadioLabelGift = ContentCopyHelperKt.getStoredValueRadioLabelGift(cardValidator.getContentCopyData());
        if (storedValueRadioLabelGift != null) {
            ((RadioButton) view.findViewById(R.id.giftCardRadioButton)).setText(storedValueRadioLabelGift);
        }
        String storedValueRadioLabelRewards = ContentCopyHelperKt.getStoredValueRadioLabelRewards(cardValidator.getContentCopyData());
        if (storedValueRadioLabelRewards != null) {
            ((RadioButton) view.findViewById(R.id.rewardsCardRadioButton)).setText(storedValueRadioLabelRewards);
        }
        boolean z = cardValidator.getCardCountLimits().getSvTotal() > 1;
        if (z) {
            String multiStoredValueDisclaimer = ContentCopyHelperKt.getMultiStoredValueDisclaimer(cardValidator.getContentCopyData(), cardValidator.getCardCountLimits().getGift(), cardValidator.getCardCountLimits().getRewards());
            if (multiStoredValueDisclaimer != null) {
                ((TextView) view.findViewById(R.id.storedValueCardUsage)).setText(multiStoredValueDisclaimer);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                Intrinsics.checkNotNullExpressionValue(view, "view");
                getBackupMultiStoredValueDisclaimer(view, cardValidator.getCardCountLimits().getGift(), cardValidator.getCardCountLimits().getRewards());
                return view;
            }
        } else if (!z && (storedValueDisclaimer = ContentCopyHelperKt.getStoredValueDisclaimer(cardValidator.getContentCopyData())) != null) {
            ((TextView) view.findViewById(R.id.storedValueCardUsage)).setText(storedValueDisclaimer);
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void onCreateView$lambda$5(StoredValueFragment this$0, View view, RadioGroup radioGroup, int i) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener = this$0.onPaymentAddEditStoredValueNavigationListener;
        if (onPaymentAddEditStoredValueNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            onPaymentAddEditStoredValueNavigationListener = null;
        }
        onPaymentAddEditStoredValueNavigationListener.onScannerTimeout(false);
        FragmentActivity activity = this$0.getActivity();
        RadioButton radioButton = activity != null ? (RadioButton) activity.findViewById(i) : null;
        if (radioButton != null && Intrinsics.areEqual(radioButton.getTag(), this$0.getString(R.string.payment_gift_tag))) {
            Intrinsics.checkNotNullExpressionValue(view, "view");
            this$0.selectGiftRadioBtn(view);
            return;
        }
        if (radioButton != null && Intrinsics.areEqual(radioButton.getTag(), this$0.getString(R.string.payment_rewards_tag))) {
            Intrinsics.checkNotNullExpressionValue(view, "view");
            this$0.selectRewardsRadioBtn(view);
            return;
        }
        ((Button) view.findViewById(R.id.svSavePaymentCard)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.StoredValueFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StoredValueFragment.onCreateView$lambda$5$lambda$3(view2);
            }
        });
        ((RadioGroup) view.findViewById(R.id.storedValueRadioGroup)).requestFocus();
        FragmentActivity activity2 = this$0.getActivity();
        if (activity2 != null) {
            KeyboardUtil.hideKeyboard(activity2);
        }
        ((FrameLayout) view.findViewById(R.id.addGiftCardFragmentContainer)).setVisibility(8);
        ((FrameLayout) view.findViewById(R.id.addRewardsCardFragmentContainer)).setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateView$lambda$7(StoredValueFragment this$0, View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (motionEvent.getAction() != 0 || !(view instanceof EditText)) {
            return true;
        }
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
            return true;
        }
        view.clearFocus();
        FragmentActivity activity = this$0.getActivity();
        if (activity == null) {
            return true;
        }
        Object systemService = activity.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(((EditText) view).getWindowToken(), 0);
        return true;
    }

    private final void getBackupMultiStoredValueDisclaimer(View view, int gift, int rewards) {
        String strReplaceFirst$default;
        TextView textView = (TextView) view.findViewById(R.id.storedValueCardUsage);
        String string = getString(R.string.payment_stored_multi_card_disclaimer);
        textView.setText((string == null || (strReplaceFirst$default = StringsKt.replaceFirst$default(string, "{{arg}}", String.valueOf(gift), false, 4, (Object) null)) == null) ? null : StringsKt.replaceFirst$default(strReplaceFirst$default, "{{arg}}", String.valueOf(rewards), false, 4, (Object) null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public void onViewCreated(View view, Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        String preSel;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (preSel = arguments.getString("preSelectedRadioBtn")) == null) {
            return;
        }
        boolean z = arguments.getBoolean("preSelectedLock");
        Intrinsics.checkNotNullExpressionValue(preSel, "preSel");
        selectRadioBtn(preSel, z, view);
    }

    private final void startAnalyticsService(Class<DpayAnalyticsService> analyticsService) {
        requireActivity().bindService(new Intent(requireContext(), analyticsService), this.dpayAnalyticsConnection, 1);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void selectRewardsRadioBtn(View view) throws UninitializedPropertyAccessException {
        AddEditRewardsCardFragment addEditRewardsCardFragment = this.rewardsFrag;
        if (addEditRewardsCardFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsFrag");
            addEditRewardsCardFragment = null;
        }
        this.currentFragment = addEditRewardsCardFragment;
        ((Button) view.findViewById(R.id.svSavePaymentCard)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.StoredValueFragment$$ExternalSyntheticLambda2
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws UninitializedPropertyAccessException {
                StoredValueFragment.selectRewardsRadioBtn$lambda$18(this.f$0, view2);
            }
        });
        ((FrameLayout) view.findViewById(R.id.addGiftCardFragmentContainer)).setVisibility(8);
        ((FrameLayout) view.findViewById(R.id.addRewardsCardFragmentContainer)).setVisibility(0);
        DpayAnalyticsService dpayAnalyticsService = this.aService;
        if (dpayAnalyticsService != null) {
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(this.analyticsContextMap, PaymentsAnalyticsEvent.DisneyRewardsCard, dpayAnalyticsService);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void selectRewardsRadioBtn$lambda$18(StoredValueFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AddEditRewardsCardFragment addEditRewardsCardFragment = this$0.rewardsFrag;
        if (addEditRewardsCardFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsFrag");
            addEditRewardsCardFragment = null;
        }
        addEditRewardsCardFragment.saveCard();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void selectGiftRadioBtn(View view) throws UninitializedPropertyAccessException {
        AddEditGiftCardFragment addEditGiftCardFragment = this.giftFrag;
        if (addEditGiftCardFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftFrag");
            addEditGiftCardFragment = null;
        }
        this.currentFragment = addEditGiftCardFragment;
        ((Button) view.findViewById(R.id.svSavePaymentCard)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.paymentsui.fragments.StoredValueFragment$$ExternalSyntheticLambda3
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws UninitializedPropertyAccessException {
                StoredValueFragment.selectGiftRadioBtn$lambda$20(this.f$0, view2);
            }
        });
        ((FrameLayout) view.findViewById(R.id.addRewardsCardFragmentContainer)).setVisibility(8);
        ((FrameLayout) view.findViewById(R.id.addGiftCardFragmentContainer)).setVisibility(0);
        DpayAnalyticsService dpayAnalyticsService = this.aService;
        if (dpayAnalyticsService != null) {
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(this.analyticsContextMap, PaymentsAnalyticsEvent.DisneyGiftorDineCard, dpayAnalyticsService);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    public static final void selectGiftRadioBtn$lambda$20(StoredValueFragment this$0, View view) throws UninitializedPropertyAccessException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AddEditGiftCardFragment addEditGiftCardFragment = this$0.giftFrag;
        if (addEditGiftCardFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftFrag");
            addEditGiftCardFragment = null;
        }
        addEditGiftCardFragment.saveCard();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final void selectRadioBtn(String preSel, boolean lock, View view) throws UninitializedPropertyAccessException {
        if (Intrinsics.areEqual(preSel, CardTypeEnum.GIFT_CARD.value())) {
            ((RadioGroup) view.findViewById(R.id.storedValueRadioGroup)).check(R.id.giftCardRadioButton);
            ((RadioButton) _$_findCachedViewById(R.id.giftCardRadioButton)).announceForAccessibility(((RadioButton) _$_findCachedViewById(R.id.giftCardRadioButton)).getText());
            selectGiftRadioBtn(view);
            shouldLockGiftRadio(Boolean.valueOf(lock), false);
        } else if (Intrinsics.areEqual(preSel, CardTypeEnum.REWARDS_CARD.value())) {
            ((RadioGroup) view.findViewById(R.id.storedValueRadioGroup)).check(R.id.rewardsCardRadioButton);
            ((RadioButton) _$_findCachedViewById(R.id.rewardsCardRadioButton)).announceForAccessibility(((RadioButton) _$_findCachedViewById(R.id.giftCardRadioButton)).getText());
            selectRewardsRadioBtn(view);
            shouldLockRewardsRadio(Boolean.valueOf(lock), false);
        }
        this.maxLimitLock = lock;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (this.inLineView) {
            OnPaymentAddEditStoredValueNavigationListener parentFragment = getParentFragment();
            if (parentFragment != null) {
                if (parentFragment instanceof OnPaymentAddEditStoredValueNavigationListener) {
                    this.onPaymentAddEditStoredValueNavigationListener = parentFragment;
                    return;
                }
                throw new RuntimeException(context + " must implement OnPaymentAddEditStoredValueNavigationListener");
            }
            return;
        }
        if (context instanceof OnPaymentAddEditStoredValueNavigationListener) {
            this.onPaymentAddEditStoredValueNavigationListener = (OnPaymentAddEditStoredValueNavigationListener) context;
            return;
        }
        throw new RuntimeException(context + " must implement onPaymentReadyListener");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment.OnNewGiftCardEvent, com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment.OnNewRewardsCardEvent
    public void addStoredValueEvent(DisplayCard card) throws UninitializedPropertyAccessException {
        DpayAnalyticsService dpayAnalyticsService;
        Intrinsics.checkNotNullParameter(card, "card");
        CardTypeEnum type = card.getDetails().getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            DpayAnalyticsService dpayAnalyticsService2 = this.aService;
            if (dpayAnalyticsService2 != null) {
                PaymentsAnalyticsExtensionsKt.trackAnalyticsAddPaymentSave(this.analyticsContextMap, "GC", dpayAnalyticsService2);
            }
        } else if (i == 2 && (dpayAnalyticsService = this.aService) != null) {
            PaymentsAnalyticsExtensionsKt.trackAnalyticsAddPaymentSave(this.analyticsContextMap, "RC", dpayAnalyticsService);
        }
        if (this.inLineView) {
            OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener = this.onPaymentAddEditStoredValueNavigationListener;
            if (onPaymentAddEditStoredValueNavigationListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
                onPaymentAddEditStoredValueNavigationListener = null;
            }
            onPaymentAddEditStoredValueNavigationListener.onAddStoredValueCard(card);
            return;
        }
        AddStoredValueActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.activities.AddStoredValueActivity");
        activity.addStoredValue(card);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment.OnNewRewardsCardEvent
    public void shouldLockRewardsRadio(Boolean shouldLock, boolean showDeleteWarning) throws UninitializedPropertyAccessException {
        if (this.maxLimitLock) {
            return;
        }
        View viewRequireView = requireView();
        OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener = null;
        if (shouldLock == null) {
            ((RadioButton) viewRequireView.findViewById(R.id.giftCardRadioButton)).setEnabled(true);
            ((RadioButton) viewRequireView.findViewById(R.id.giftCardRadioButton)).setClickable(true);
            ((RadioGroup) viewRequireView.findViewById(R.id.storedValueRadioGroup)).clearCheck();
            ((RadioButton) viewRequireView.findViewById(R.id.giftCardRadioButton)).setButtonDrawable(R.drawable.payments_green_selector_radio_btn);
            ((RadioButton) viewRequireView.findViewById(R.id.giftCardRadioButton)).setTextColor(getResources().getColor(R.color.payment_primary_header));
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
            ((RadioButton) viewRequireView.findViewById(R.id.giftCardRadioButton)).setEnabled(false);
            ((RadioButton) viewRequireView.findViewById(R.id.giftCardRadioButton)).setClickable(false);
            ((RadioButton) viewRequireView.findViewById(R.id.giftCardRadioButton)).setButtonDrawable(R.drawable.payments_ic_radio_disabled);
            ((RadioButton) viewRequireView.findViewById(R.id.giftCardRadioButton)).setTextColor(getResources().getColor(R.color.payment_disabled_radio_btn_text));
            OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener3 = this.onPaymentAddEditStoredValueNavigationListener;
            if (onPaymentAddEditStoredValueNavigationListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            } else {
                onPaymentAddEditStoredValueNavigationListener = onPaymentAddEditStoredValueNavigationListener3;
            }
            onPaymentAddEditStoredValueNavigationListener.onShowWarningDialog(showDeleteWarning);
            return;
        }
        ((RadioButton) viewRequireView.findViewById(R.id.giftCardRadioButton)).setEnabled(true);
        ((RadioButton) viewRequireView.findViewById(R.id.giftCardRadioButton)).setClickable(true);
        ((RadioButton) viewRequireView.findViewById(R.id.giftCardRadioButton)).setButtonDrawable(R.drawable.payments_green_selector_radio_btn);
        ((RadioButton) viewRequireView.findViewById(R.id.giftCardRadioButton)).setTextColor(getResources().getColor(R.color.payment_primary_header));
        OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener4 = this.onPaymentAddEditStoredValueNavigationListener;
        if (onPaymentAddEditStoredValueNavigationListener4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
        } else {
            onPaymentAddEditStoredValueNavigationListener = onPaymentAddEditStoredValueNavigationListener4;
        }
        onPaymentAddEditStoredValueNavigationListener.onShowWarningDialog(showDeleteWarning);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment.OnNewGiftCardEvent
    public void shouldLockGiftRadio(Boolean shouldBeLocked, boolean showDeleteWarning) throws UninitializedPropertyAccessException {
        if (this.maxLimitLock) {
            return;
        }
        View viewRequireView = requireView();
        OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener = null;
        if (shouldBeLocked == null) {
            ((RadioButton) viewRequireView.findViewById(R.id.rewardsCardRadioButton)).setEnabled(true);
            ((RadioButton) viewRequireView.findViewById(R.id.rewardsCardRadioButton)).setClickable(true);
            ((RadioGroup) viewRequireView.findViewById(R.id.storedValueRadioGroup)).clearCheck();
            ((RadioButton) viewRequireView.findViewById(R.id.rewardsCardRadioButton)).setButtonDrawable(R.drawable.payments_green_selector_radio_btn);
            ((RadioButton) viewRequireView.findViewById(R.id.rewardsCardRadioButton)).setTextColor(getResources().getColor(R.color.payment_primary_header));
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
            ((RadioButton) viewRequireView.findViewById(R.id.rewardsCardRadioButton)).setEnabled(false);
            ((RadioButton) viewRequireView.findViewById(R.id.rewardsCardRadioButton)).setClickable(false);
            ((RadioButton) viewRequireView.findViewById(R.id.rewardsCardRadioButton)).setButtonDrawable(R.drawable.payments_ic_radio_disabled);
            ((RadioButton) viewRequireView.findViewById(R.id.rewardsCardRadioButton)).setTextColor(getResources().getColor(R.color.payment_disabled_radio_btn_text));
            OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener3 = this.onPaymentAddEditStoredValueNavigationListener;
            if (onPaymentAddEditStoredValueNavigationListener3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            } else {
                onPaymentAddEditStoredValueNavigationListener = onPaymentAddEditStoredValueNavigationListener3;
            }
            onPaymentAddEditStoredValueNavigationListener.onShowWarningDialog(showDeleteWarning);
            return;
        }
        ((RadioButton) viewRequireView.findViewById(R.id.rewardsCardRadioButton)).setEnabled(true);
        ((RadioButton) viewRequireView.findViewById(R.id.rewardsCardRadioButton)).setClickable(true);
        ((RadioButton) viewRequireView.findViewById(R.id.rewardsCardRadioButton)).setButtonDrawable(R.drawable.payments_green_selector_radio_btn);
        ((RadioButton) viewRequireView.findViewById(R.id.rewardsCardRadioButton)).setTextColor(getResources().getColor(R.color.payment_primary_header));
        OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener4 = this.onPaymentAddEditStoredValueNavigationListener;
        if (onPaymentAddEditStoredValueNavigationListener4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
        } else {
            onPaymentAddEditStoredValueNavigationListener = onPaymentAddEditStoredValueNavigationListener4;
        }
        onPaymentAddEditStoredValueNavigationListener.onShowWarningDialog(showDeleteWarning);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment.OnNewGiftCardEvent, com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment.OnNewRewardsCardEvent
    public void readyToAdd(boolean isReady) throws NoWhenBranchMatchedException {
        View view = getView();
        if (view != null) {
            Button button = (Button) view.findViewById(R.id.svSavePaymentCard);
            Intrinsics.checkNotNullExpressionValue(button, "it.svSavePaymentCard");
            DpayButtonExtensionsKt.setEnablePaymentButton(button, isReady);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment.OnNewGiftCardEvent
    public void onScannerTimeout(boolean showWarning) throws UninitializedPropertyAccessException {
        OnPaymentAddEditStoredValueNavigationListener onPaymentAddEditStoredValueNavigationListener = this.onPaymentAddEditStoredValueNavigationListener;
        if (onPaymentAddEditStoredValueNavigationListener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            onPaymentAddEditStoredValueNavigationListener = null;
        }
        onPaymentAddEditStoredValueNavigationListener.onScannerTimeout(showWarning);
    }
}
