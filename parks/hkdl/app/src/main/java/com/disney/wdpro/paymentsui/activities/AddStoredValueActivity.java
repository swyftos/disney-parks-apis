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
import androidx.fragment.app.m0;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.paymentsui.fragments.s;
import com.disney.wdpro.support.activities.f;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n30.c;
import np.d;
import r30.DisplayCard;
import t30.e;
import t30.f0;
import t30.g0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0006*\u00017\u0018\u0000 :2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001;B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0010\u0010\u0005J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\u0005J\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u0005J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u0005J\u0017\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010\u001eR\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00101\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\"\u00105\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000204038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00108\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006<"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/AddStoredValueActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lm70/b;", "Lcom/disney/wdpro/paymentsui/fragments/s$a;", "<init>", "()V", "Ljava/lang/Class;", "Ls30/a;", "analyticsService", "", "U1", "(Ljava/lang/Class;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Landroid/view/MotionEvent;", "event", "", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "Lr30/b;", "card", "T1", "(Lr30/b;)V", "displayCard", "T0", "shouldDisplay", "J0", "(Z)V", "onYesCancel", "onNoReturn", "onPanelOpened", "onPanelClosed", "showWarning", "D", "Lnp/d;", "binding", "Lnp/d;", "Lnp/b;", "subBinding", "Lnp/b;", "Lcom/disney/wdpro/paymentsui/fragments/s;", "storedValueFrag", "Lcom/disney/wdpro/paymentsui/fragments/s;", "Ljava/lang/Class;", "aService", "Ls30/a;", "mBound", "Z", "", "", "analyticsContextMap", "Ljava/util/Map;", "com/disney/wdpro/paymentsui/activities/AddStoredValueActivity$b", "dpayAnalyticsConnection", "Lcom/disney/wdpro/paymentsui/activities/AddStoredValueActivity$b;", "Companion", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddStoredValueActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddStoredValueActivity.kt\ncom/disney/wdpro/paymentsui/activities/AddStoredValueActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,244:1\n1#2:245\n*E\n"})
public final class AddStoredValueActivity extends f implements m70.b, s.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private s30.a aService;
    private Class<s30.a> analyticsService;
    private d binding;
    private boolean mBound;
    private s storedValueFrag;
    private np.b subBinding;
    private Map<String, String> analyticsContextMap = new LinkedHashMap();
    private final b dpayAnalyticsConnection = new b();

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.activities.AddStoredValueActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/AddStoredValueActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "", "images", "Ljava/lang/Class;", "Ls30/a;", "analyticsService", "Lg30/a;", "cardType", "", "restrict", "Landroid/content/Intent;", "b", "(Landroid/content/Context;Ljava/util/Map;Ljava/lang/Class;Lg30/a;Z)Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/util/Map;Ljava/lang/Class;)Landroid/content/Intent;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Intent a(Context context, Map<String, String> images, Class<s30.a> analyticsService) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(images, "images");
            Intent intent = new Intent(context, (Class<?>) AddStoredValueActivity.class);
            intent.putExtra("iconUrlsGift", images.get("GIFT_CARD"));
            intent.putExtra("iconUrlsRewards", images.get("REWARDS_CARD"));
            intent.putExtra("clientInterface", analyticsService);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            intent.setFlags(67108864);
            return intent;
        }

        @JvmStatic
        public final Intent b(Context context, Map<String, String> images, Class<s30.a> analyticsService, g30.a cardType, boolean restrict) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(images, "images");
            Intrinsics.checkNotNullParameter(cardType, "cardType");
            Intent intent = new Intent(context, (Class<?>) AddStoredValueActivity.class);
            intent.putExtra("iconUrlsGift", images.get("GIFT_CARD"));
            intent.putExtra("iconUrlsRewards", images.get("REWARDS_CARD"));
            intent.putExtra("clientInterface", analyticsService);
            intent.putExtra("preSelectedRadioBtn", cardType.value());
            intent.putExtra("preSelectedLock", restrict);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            intent.setFlags(67108864);
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/paymentsui/activities/AddStoredValueActivity$b", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "className", "Landroid/os/IBinder;", "service", "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "arg0", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b implements ServiceConnection {
        b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName className, IBinder service) {
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(service, "service");
            AddStoredValueActivity.this.aService = ((s30.a.BinderC0072a) service).getThis$0();
            AddStoredValueActivity.this.mBound = true;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName arg0) {
            Intrinsics.checkNotNullParameter(arg0, "arg0");
            AddStoredValueActivity.this.mBound = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void U1(Class<s30.a> analyticsService) {
        bindService(new Intent((Context) this, (Class<?>) analyticsService), this.dpayAnalyticsConnection, 1);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.s.a
    public void D(boolean showWarning) {
        LinearLayout linearLayout;
        TextView textView;
        LinearLayout linearLayout2;
        if (!showWarning) {
            np.b bVar = this.subBinding;
            if (bVar == null || (linearLayout = bVar.barcodeScannerUsageLayout) == null) {
                return;
            }
            linearLayout.setVisibility(8);
            return;
        }
        np.b bVar2 = this.subBinding;
        if (bVar2 != null && (linearLayout2 = bVar2.barcodeScannerUsageLayout) != null) {
            linearLayout2.setVisibility(0);
        }
        np.b bVar3 = this.subBinding;
        if (bVar3 == null || (textView = bVar3.barcodeScannerUsage) == null) {
            return;
        }
        textView.announceForAccessibility((bVar3 == null || textView == null) ? null : textView.getText());
    }

    @Override // com.disney.wdpro.paymentsui.fragments.s.a
    public void J0(boolean shouldDisplay) {
        getStackComponent().disableConfirmPanel();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.s.a
    public void T0(DisplayCard displayCard) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T1(DisplayCard card) {
        Intrinsics.checkNotNullParameter(card, "card");
        s30.a aVar = this.aService;
        if (aVar != null) {
            Map<String, String> map = this.analyticsContextMap;
            g30.b issuer = card.getIssuer();
            g0.u(map, issuer != null ? issuer.name() : null, aVar);
        }
        Intent intent = new Intent();
        intent.putExtra("paymentCard", card);
        setResult(2319, intent);
        finish();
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
    protected void onCreate(Bundle savedInstanceState) {
        Fragment fragment = null;
        super.onCreate((Bundle) null);
        if (savedInstanceState != null) {
            finish();
            return;
        }
        getWindow().setFlags(8192, 8192);
        e.INSTANCE.p();
        getStackComponent().setTitleAndContentDescription(f0.d(this, "payment_add_header"), f0.d(this, "payment_add_header"));
        getStackComponent().setNavigationIcon(pm.d.ic_close_btn);
        getStackComponent().showHeader();
        d dVarC = d.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(dVarC, "inflate(...)");
        this.binding = dVarC;
        if (dVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dVarC = null;
        }
        setContentView(dVarC.b());
        getStackComponent().attachActionListener(this);
        if (getIntent().hasExtra("clientInterface")) {
            Serializable serializableExtra = getIntent().getSerializableExtra("clientInterface");
            Class<s30.a> cls = serializableExtra instanceof Class ? (Class) serializableExtra : null;
            if (cls != null) {
                this.analyticsService = cls;
                U1(cls);
            }
        }
        String stringExtra = getIntent().getStringExtra("iconUrlsGift");
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = getIntent().getStringExtra("iconUrlsRewards");
        this.storedValueFrag = new s(stringExtra, stringExtra2 != null ? stringExtra2 : "", false, this.analyticsService);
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
        m0 m0VarR = getSupportFragmentManager().r();
        int i = pm.f.sv_wrapper_fragment;
        Fragment fragment3 = this.storedValueFrag;
        if (fragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storedValueFrag");
        } else {
            fragment = fragment3;
        }
        m0VarR.b(i, fragment).k();
    }

    public void onNoReturn() {
        s30.a aVar = this.aService;
        if (aVar != null) {
            g0.a(this.analyticsContextMap, c.Leave_Cancel, aVar);
        }
    }

    public void onPanelClosed() {
    }

    public void onPanelOpened() {
    }

    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        s sVar = this.storedValueFrag;
        if (sVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("storedValueFrag");
            sVar = null;
        }
        this.subBinding = sVar.z2();
        e.INSTANCE.p();
    }

    public void onYesCancel() {
        s30.a aVar = this.aService;
        if (aVar != null) {
            g0.a(this.analyticsContextMap, c.Leave_Confirm, aVar);
        }
    }
}
