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
import androidx.fragment.app.n0;
import com.disney.wdpro.payments.models.SubContent.ContentCopyData;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsAnalyticsEvent;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.fragments.StoredValueFragment;
import com.disney.wdpro.paymentsui.model.DisplayCard;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.utils.ContentCopyHelperKt;
import com.disney.wdpro.paymentsui.utils.PaymentCopyTextKt;
import com.disney.wdpro.paymentsui.utils.PaymentsAnalyticsExtensionsKt;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000w\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0005*\u0001>\u0018\u0000 A2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001AB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0010\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010\u001eR\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\"\u00104\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020;0:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010?\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/AddStoredValueActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lj70/b;", "Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment$OnPaymentAddEditStoredValueNavigationListener;", "<init>", "()V", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "analyticsService", "", "startAnalyticsService", "(Ljava/lang/Class;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Landroid/view/MotionEvent;", "event", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "card", "addStoredValue", "(Lcom/disney/wdpro/paymentsui/model/DisplayCard;)V", "displayCard", "onAddStoredValueCard", "shouldDisplay", "onShowWarningDialog", "(Z)V", "onYesCancel", "onNoReturn", "onPanelOpened", "onPanelClosed", "showWarning", "onScannerTimeout", "Lrm/d;", "binding", "Lrm/d;", "Lrm/b;", "subBinding", "Lrm/b;", "Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment;", "storedValueFrag", "Lcom/disney/wdpro/paymentsui/fragments/StoredValueFragment;", "Ljava/lang/Class;", "aService", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "mBound", "Z", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "", "", "analyticsContextMap", "Ljava/util/Map;", "com/disney/wdpro/paymentsui/activities/AddStoredValueActivity$dpayAnalyticsConnection$1", "dpayAnalyticsConnection", "Lcom/disney/wdpro/paymentsui/activities/AddStoredValueActivity$dpayAnalyticsConnection$1;", "Companion", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddStoredValueActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddStoredValueActivity.kt\ncom/disney/wdpro/paymentsui/activities/AddStoredValueActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,244:1\n1#2:245\n*E\n"})
public final class AddStoredValueActivity extends com.disney.wdpro.support.activities.f implements j70.b, StoredValueFragment.OnPaymentAddEditStoredValueNavigationListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private DpayAnalyticsService aService;

    @Nullable
    private Class<DpayAnalyticsService> analyticsService;
    private rm.d binding;
    private boolean mBound;
    private StoredValueFragment storedValueFrag;

    @Nullable
    private rm.b subBinding;

    @Inject
    public PaymentViewModelFactory viewModelFactory;

    @NotNull
    private Map<String, String> analyticsContextMap = new LinkedHashMap();

    @NotNull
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

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JH\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007J4\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007J<\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/AddStoredValueActivity$Companion;", "", "<init>", "()V", "createPreSelectedStoredValueIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "images", "", "", "analyticsService", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "cardType", "Lcom/disney/wdpro/payments/models/enums/CardTypeEnum;", "restrict", "", "createAddStoredValueIntent", "createEditStoredValueIntent", "card", "Lcom/disney/wdpro/paymentsui/model/DisplayCard;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Intent createPreSelectedStoredValueIntent$default(Companion companion, Context context, Map map, Class cls, CardTypeEnum cardTypeEnum, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                cls = null;
            }
            Class cls2 = cls;
            if ((i & 16) != 0) {
                z = false;
            }
            return companion.createPreSelectedStoredValueIntent(context, map, cls2, cardTypeEnum, z);
        }

        @JvmStatic
        @NotNull
        public final Intent createAddStoredValueIntent(@NotNull Context context, @NotNull Map<String, String> images, @Nullable Class<DpayAnalyticsService> analyticsService) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(images, "images");
            Intent intent = new Intent(context, (Class<?>) AddStoredValueActivity.class);
            intent.putExtra(PaymentsConstants.EXTRA_GIFT_ICON_URL, images.get(PaymentsConstants.GC));
            intent.putExtra(PaymentsConstants.EXTRA_REWARDS_ICON_URL, images.get("REWARDS_CARD"));
            intent.putExtra(PaymentsConstants.CLIENT_INTERFACE, analyticsService);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            intent.setFlags(67108864);
            return intent;
        }

        @JvmStatic
        @NotNull
        public final Intent createEditStoredValueIntent(@NotNull Context context, @NotNull DisplayCard card, @NotNull Map<String, String> images, @Nullable Class<DpayAnalyticsService> analyticsService) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(images, "images");
            Intent intent = new Intent(context, (Class<?>) AddStoredValueActivity.class);
            intent.putExtra(PaymentsConstants.EXTRA_CARD_DETAILS, card);
            intent.putExtra(PaymentsConstants.EXTRA_GIFT_ICON_URL, images.get(PaymentsConstants.GC));
            intent.putExtra(PaymentsConstants.EXTRA_REWARDS_ICON_URL, images.get("REWARDS_CARD"));
            intent.putExtra(PaymentsConstants.CLIENT_INTERFACE, analyticsService);
            intent.putExtra(PaymentsConstants.EXTRA_EDIT_MODE, true);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            intent.setFlags(67108864);
            return intent;
        }

        @JvmStatic
        @NotNull
        public final Intent createPreSelectedStoredValueIntent(@NotNull Context context, @NotNull Map<String, String> images, @Nullable Class<DpayAnalyticsService> analyticsService, @NotNull CardTypeEnum cardType, boolean restrict) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(images, "images");
            Intrinsics.checkNotNullParameter(cardType, "cardType");
            Intent intent = new Intent(context, (Class<?>) AddStoredValueActivity.class);
            intent.putExtra(PaymentsConstants.EXTRA_GIFT_ICON_URL, images.get(PaymentsConstants.GC));
            intent.putExtra(PaymentsConstants.EXTRA_REWARDS_ICON_URL, images.get("REWARDS_CARD"));
            intent.putExtra(PaymentsConstants.CLIENT_INTERFACE, analyticsService);
            intent.putExtra(PaymentsConstants.PRE_SELECTED_RADIO, cardType.value());
            intent.putExtra(PaymentsConstants.PRE_SELECTED_LOCK, restrict);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            intent.setFlags(67108864);
            return intent;
        }

        private Companion() {
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent createAddStoredValueIntent(@NotNull Context context, @NotNull Map<String, String> map, @Nullable Class<DpayAnalyticsService> cls) {
        return INSTANCE.createAddStoredValueIntent(context, map, cls);
    }

    @JvmStatic
    @NotNull
    public static final Intent createEditStoredValueIntent(@NotNull Context context, @NotNull DisplayCard displayCard, @NotNull Map<String, String> map, @Nullable Class<DpayAnalyticsService> cls) {
        return INSTANCE.createEditStoredValueIntent(context, displayCard, map, cls);
    }

    @JvmStatic
    @NotNull
    public static final Intent createPreSelectedStoredValueIntent(@NotNull Context context, @NotNull Map<String, String> map, @Nullable Class<DpayAnalyticsService> cls, @NotNull CardTypeEnum cardTypeEnum, boolean z) {
        return INSTANCE.createPreSelectedStoredValueIntent(context, map, cls, cardTypeEnum, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void startAnalyticsService(Class<DpayAnalyticsService> analyticsService) {
        bindService(new Intent((Context) this, (Class<?>) analyticsService), this.dpayAnalyticsConnection, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void addStoredValue(@NotNull DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        DpayAnalyticsService dpayAnalyticsService = this.aService;
        if (dpayAnalyticsService != null) {
            Map<String, String> map = this.analyticsContextMap;
            IssuerNameEnum issuer = card.getIssuer();
            PaymentsAnalyticsExtensionsKt.trackAnalyticsAddPaymentSave(map, issuer != null ? issuer.name() : null, dpayAnalyticsService);
        }
        Intent intent = new Intent();
        intent.putExtra(PaymentsConstants.EXTRA_PAY_WITH_CARD, card);
        setResult(PaymentsConstants.ACTION_ADD_STORED_VALUE, intent);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(@NotNull MotionEvent event) {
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

    @NotNull
    public final PaymentViewModelFactory getViewModelFactory() {
        PaymentViewModelFactory paymentViewModelFactory = this.viewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.StoredValueFragment.OnPaymentAddEditStoredValueNavigationListener
    public void onAddStoredValueCard(@Nullable DisplayCard displayCard) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        String storedValueTitle;
        Fragment fragment = null;
        super.onCreate((Bundle) null);
        if (savedInstanceState != null) {
            finish();
            return;
        }
        getWindow().setFlags(8192, 8192);
        ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
        if (contentCopyData == null || (storedValueTitle = ContentCopyHelperKt.getStoredValueTitle(contentCopyData)) == null) {
            getStackComponent().setTitleAndContentDescription(PaymentCopyTextKt.paymentCopy((Context) this, "payment_add_header"), PaymentCopyTextKt.paymentCopy((Context) this, "payment_add_header"));
        } else {
            getStackComponent().setTitleAndContentDescription(storedValueTitle, storedValueTitle);
        }
        getStackComponent().setNavigationIcon(com.disney.wdpro.d.ic_close_btn);
        getStackComponent().showHeader();
        rm.d dVarC = rm.d.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(dVarC, "inflate(...)");
        this.binding = dVarC;
        if (dVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dVarC = null;
        }
        setContentView(dVarC.b());
        getStackComponent().attachActionListener(this);
        if (getIntent().hasExtra(PaymentsConstants.CLIENT_INTERFACE)) {
            Serializable serializableExtra = getIntent().getSerializableExtra(PaymentsConstants.CLIENT_INTERFACE);
            Class<DpayAnalyticsService> cls = serializableExtra instanceof Class ? (Class) serializableExtra : null;
            if (cls != null) {
                this.analyticsService = cls;
                startAnalyticsService(cls);
            }
        }
        String stringExtra = getIntent().getStringExtra(PaymentsConstants.EXTRA_GIFT_ICON_URL);
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra(PaymentsConstants.EXTRA_REWARDS_ICON_URL);
        this.storedValueFrag = new StoredValueFragment(stringExtra, stringExtra2 != null ? stringExtra2 : "", false, this.analyticsService);
        if (getIntent().hasExtra(PaymentsConstants.PRE_SELECTED_RADIO)) {
            Fragment fragment2 = this.storedValueFrag;
            if (fragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("storedValueFrag");
                fragment2 = null;
            }
            Bundle bundle = new Bundle();
            bundle.putString(PaymentsConstants.PRE_SELECTED_RADIO, getIntent().getStringExtra(PaymentsConstants.PRE_SELECTED_RADIO));
            bundle.putBoolean(PaymentsConstants.PRE_SELECTED_LOCK, getIntent().getBooleanExtra(PaymentsConstants.PRE_SELECTED_LOCK, false));
            fragment2.setArguments(bundle);
        }
        n0 n0VarR = getSupportFragmentManager().r();
        int i = com.disney.wdpro.f.sv_wrapper_fragment;
        Fragment fragment3 = this.storedValueFrag;
        if (fragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storedValueFrag");
        } else {
            fragment = fragment3;
        }
        n0VarR.b(i, fragment).k();
    }

    @Override // com.disney.wdpro.paymentsui.utils.DpayListener
    public /* bridge */ void onError(@NotNull String str, @NotNull String str2, @Nullable Throwable th) {
        super.onError(str, str2, th);
    }

    public void onNoReturn() {
        DpayAnalyticsService dpayAnalyticsService = this.aService;
        if (dpayAnalyticsService != null) {
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(this.analyticsContextMap, PaymentsAnalyticsEvent.Leave_Cancel, dpayAnalyticsService);
        }
    }

    public void onPanelClosed() {
    }

    public void onPanelOpened() {
    }

    protected void onResume() {
        String mobileContentByKey;
        rm.b bVar;
        TextView textView;
        super/*com.disney.wdpro.commons.d*/.onResume();
        StoredValueFragment storedValueFragment = this.storedValueFrag;
        if (storedValueFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storedValueFrag");
            storedValueFragment = null;
        }
        this.subBinding = storedValueFragment.getBinding$dpay_ui_release();
        ContentCopyData contentCopyData = CardValidator.INSTANCE.getContentCopyData();
        if (contentCopyData == null || (mobileContentByKey = ContentCopyHelperKt.getMobileContentByKey(contentCopyData, PaymentsConstants.GC_SCAN_TIMEOUT)) == null || (bVar = this.subBinding) == null || (textView = bVar.barcodeScannerUsage) == null) {
            return;
        }
        textView.setText(mobileContentByKey);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.StoredValueFragment.OnPaymentAddEditStoredValueNavigationListener
    public void onScannerTimeout(boolean showWarning) {
        LinearLayout linearLayout;
        TextView textView;
        LinearLayout linearLayout2;
        if (!showWarning) {
            rm.b bVar = this.subBinding;
            if (bVar == null || (linearLayout = bVar.barcodeScannerUsageLayout) == null) {
                return;
            }
            linearLayout.setVisibility(8);
            return;
        }
        rm.b bVar2 = this.subBinding;
        if (bVar2 != null && (linearLayout2 = bVar2.barcodeScannerUsageLayout) != null) {
            linearLayout2.setVisibility(0);
        }
        rm.b bVar3 = this.subBinding;
        if (bVar3 == null || (textView = bVar3.barcodeScannerUsage) == null) {
            return;
        }
        textView.announceForAccessibility((bVar3 == null || textView == null) ? null : textView.getText());
    }

    @Override // com.disney.wdpro.paymentsui.fragments.StoredValueFragment.OnPaymentAddEditStoredValueNavigationListener
    public void onShowWarningDialog(boolean shouldDisplay) {
        getStackComponent().disableConfirmPanel();
    }

    public void onYesCancel() {
        DpayAnalyticsService dpayAnalyticsService = this.aService;
        if (dpayAnalyticsService != null) {
            PaymentsAnalyticsExtensionsKt.analyticsTrackActionWithGenericLinkCatGiftCard(this.analyticsContextMap, PaymentsAnalyticsEvent.Leave_Confirm, dpayAnalyticsService);
        }
    }

    public final void setViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.viewModelFactory = paymentViewModelFactory;
    }
}
