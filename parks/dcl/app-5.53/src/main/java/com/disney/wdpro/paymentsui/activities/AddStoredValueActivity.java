package com.disney.wdpro.paymentsui.activities;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.disney.wdpro.R;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.fragments.StoredValueFragment;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import com.disney.wdpro.support.activities.StackActivity;
import com.disney.wdpro.support.activities.confirm_panel.ConfirmPanelListener;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddStoredValueActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000g\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0005*\u00017\u0018\u0000 :2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001:B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u0005J\u0017\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010\u001dR\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010'R\u0018\u0010(\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\"\u0010-\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u00105\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000204038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/AddStoredValueActivity;", "Lcom/disney/wdpro/support/activities/StackActivity;", "Lcom/disney/wdpro/support/activities/confirm_panel/ConfirmPanelListener;", "Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment$OnPaymentAddEditStoredValueNavigationListener;", "<init>", "()V", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "analyticsService", "", "startAnalyticsService", "(Ljava/lang/Class;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/MotionEvent;", "event", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "addStoredValue", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "displayCard", "onAddStoredValueCard", "shouldDisplay", "onShowWarningDialog", "(Z)V", "onYesCancel", "onNoReturn", "onPanelOpened", "onPanelClosed", "showWarning", "onScannerTimeout", "Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment;", "storedValueFrag", "Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment;", "Ljava/lang/Class;", "aService", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "mBound", "Z", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "", "", "analyticsContextMap", "Ljava/util/Map;", "com/disney/wdpro/paymentsui/activities/AddStoredValueActivity$dpayAnalyticsConnection$1", "dpayAnalyticsConnection", "Lcom/disney/wdpro/paymentsui/activities/AddStoredValueActivity$dpayAnalyticsConnection$1;", "Companion", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AddStoredValueActivity extends StackActivity implements ConfirmPanelListener, StoredValueFragment.OnPaymentAddEditStoredValueNavigationListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private DpayAnalyticsService aService;
    private Class<DpayAnalyticsService> analyticsService;
    private boolean mBound;
    private StoredValueFragment storedValueFrag;

    @Inject
    public PaymentViewModelFactory viewModelFactory;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    private Map<String, String> analyticsContextMap = new LinkedHashMap();
    private final AddStoredValueActivity$dpayAnalyticsConnection$1 dpayAnalyticsConnection = new ServiceConnection() { // from class: com.disney.wdpro.paymentsui.activities.AddStoredValueActivity$dpayAnalyticsConnection$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName className, IBinder service) {
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(service, "service");
            this.this$0.aService = ((DpayAnalyticsService.DpayAnalyticsBinder) service).getThis$0();
            this.this$0.mBound = true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName arg0) {
            Intrinsics.checkNotNullParameter(arg0, "arg0");
            this.this$0.mBound = false;
        }
    };

    public View _$_findCachedViewById(int i) {
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.StoredValueFragment.OnPaymentAddEditStoredValueNavigationListener
    public void onAddStoredValueCard(DisplayCard displayCard) {
    }

    public void onPanelClosed() {
    }

    public void onPanelOpened() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) throws UninitializedPropertyAccessException {
        Unit unit;
        TextView textView;
        Fragment fragment = null;
        super.onCreate((Bundle) null);
        if (savedInstanceState != null) {
            finish();
            return;
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        String storedValueTitle = ContentCopyHelperKt.getStoredValueTitle(cardValidator.getContentCopyData());
        if (storedValueTitle != null) {
            setTitle(storedValueTitle);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            setTitle(R.string.payment_add_header);
        }
        setContentView(R.layout.activity_sv_wrapper);
        attachActionListener(this);
        if (getIntent().hasExtra("clientInterface")) {
            Serializable serializableExtra = getIntent().getSerializableExtra("clientInterface");
            Class<DpayAnalyticsService> cls = serializableExtra instanceof Class ? (Class) serializableExtra : null;
            if (cls != null) {
                this.analyticsService = cls;
                startAnalyticsService(cls);
            }
        }
        String stringExtra = getIntent().getStringExtra("iconUrlsGift");
        if (stringExtra == null) {
            stringExtra = "";
        }
        Intrinsics.checkNotNullExpressionValue(stringExtra, "intent.getStringExtra(Pa…EXTRA_GIFT_ICON_URL)?: \"\"");
        String stringExtra2 = getIntent().getStringExtra("iconUrlsRewards");
        String str = stringExtra2 != null ? stringExtra2 : "";
        Intrinsics.checkNotNullExpressionValue(str, "intent.getStringExtra(Pa…RA_REWARDS_ICON_URL)?: \"\"");
        this.storedValueFrag = new StoredValueFragment(stringExtra, str, false, this.analyticsService);
        if (getIntent().hasExtra("preSelectedRadioBtn")) {
            Fragment fragment2 = this.storedValueFrag;
            if (fragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("storedValueFrag");
                fragment2 = null;
            }
            Bundle bundle = new Bundle();
            bundle.putString("preSelectedRadioBtn", getIntent().getStringExtra("preSelectedRadioBtn"));
            bundle.putBoolean("preSelectedLock", getIntent().getBooleanExtra("preSelectedLock", false));
            fragment2.setArguments(bundle);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        int i = R.id.sv_wrapper_fragment;
        Fragment fragment3 = this.storedValueFrag;
        if (fragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storedValueFrag");
        } else {
            fragment = fragment3;
        }
        fragmentTransactionBeginTransaction.add(i, fragment).commit();
        String mobileContentByKey = ContentCopyHelperKt.getMobileContentByKey(cardValidator.getContentCopyData(), "giftScanTimeout");
        if (mobileContentByKey == null || (textView = (TextView) _$_findCachedViewById(R.id.barcodeScannerUsage)) == null) {
            return;
        }
        textView.setText(mobileContentByKey);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void startAnalyticsService(Class<DpayAnalyticsService> analyticsService) {
        bindService(new Intent((Context) this, (Class<?>) analyticsService), this.dpayAnalyticsConnection, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super/*android.app.Activity*/.dispatchTouchEvent(event);
        if (event.getAction() != 0) {
            return true;
        }
        View currentFocus = getCurrentFocus();
        if (!(currentFocus instanceof EditText)) {
            return true;
        }
        Rect rect = new Rect();
        EditText editText = (EditText) currentFocus;
        editText.getGlobalVisibleRect(rect);
        if (rect.contains((int) event.getRawX(), (int) event.getRawY())) {
            return true;
        }
        editText.clearFocus();
        Object systemService = getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void addStoredValue(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        DpayAnalyticsService dpayAnalyticsService = this.aService;
        if (dpayAnalyticsService != null) {
            Map<String, String> map = this.analyticsContextMap;
            IssuerNameEnum issuer = card.getIssuer();
            PaymentsAnalyticsExtensionsKt.trackAnalyticsAddPaymentSave(map, issuer != null ? issuer.name() : null, dpayAnalyticsService);
        }
        Intent intent = new Intent();
        intent.putExtra("paymentCard", card);
        setResult(2319, intent);
        finish();
    }

    /* JADX INFO: compiled from: AddStoredValueActivity.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/AddStoredValueActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "", "images", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "analyticsService", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "cardType", "", "restrict", "Landroid/content/Intent;", "createPreSelectedStoredValueIntent", "(Landroid/content/Context;Ljava/util/Map;Ljava/lang/Class;Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;Z)Landroid/content/Intent;", "createAddStoredValueIntent", "(Landroid/content/Context;Ljava/util/Map;Ljava/lang/Class;)Landroid/content/Intent;", "dpay-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final Intent createPreSelectedStoredValueIntent(Context context, Map<String, String> images, Class<DpayAnalyticsService> analyticsService, CardTypeEnum cardType, boolean restrict) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(images, "images");
            Intrinsics.checkNotNullParameter(cardType, "cardType");
            Intent intent = new Intent(context, (Class<?>) AddStoredValueActivity.class);
            intent.putExtra("iconUrlsGift", images.get("GIFT_CARD"));
            intent.putExtra("iconUrlsRewards", images.get("REWARDS_CARD"));
            intent.putExtra("clientInterface", analyticsService);
            intent.putExtra("preSelectedRadioBtn", cardType.value());
            intent.putExtra("preSelectedLock", restrict);
            intent.setFlags(67108864);
            return intent;
        }

        @JvmStatic
        public final Intent createAddStoredValueIntent(Context context, Map<String, String> images, Class<DpayAnalyticsService> analyticsService) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(images, "images");
            Intent intent = new Intent(context, (Class<?>) AddStoredValueActivity.class);
            intent.putExtra("iconUrlsGift", images.get("GIFT_CARD"));
            intent.putExtra("iconUrlsRewards", images.get("REWARDS_CARD"));
            intent.putExtra("clientInterface", analyticsService);
            intent.setFlags(67108864);
            return intent;
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.StoredValueFragment.OnPaymentAddEditStoredValueNavigationListener
    public void onShowWarningDialog(boolean shouldDisplay) {
        if (shouldDisplay) {
            enableConfirmPanel();
        } else {
            if (shouldDisplay) {
                return;
            }
            disableConfirmPanel();
        }
    }

    public void onYesCancel() {
        DpayAnalyticsService dpayAnalyticsService = this.aService;
        if (dpayAnalyticsService != null) {
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(this.analyticsContextMap, PaymentsAnalyticsEvent.Leave_Confirm, dpayAnalyticsService);
        }
    }

    public void onNoReturn() {
        DpayAnalyticsService dpayAnalyticsService = this.aService;
        if (dpayAnalyticsService != null) {
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(this.analyticsContextMap, PaymentsAnalyticsEvent.Leave_Cancel, dpayAnalyticsService);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.StoredValueFragment.OnPaymentAddEditStoredValueNavigationListener
    public void onScannerTimeout(boolean showWarning) {
        if (showWarning) {
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.barcodeScannerUsageLayout);
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            ((TextView) _$_findCachedViewById(R.id.barcodeScannerUsage)).announceForAccessibility(((TextView) _$_findCachedViewById(R.id.barcodeScannerUsage)).getText());
            return;
        }
        LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.barcodeScannerUsageLayout);
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setVisibility(8);
    }
}
