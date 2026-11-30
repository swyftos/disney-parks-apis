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
import androidx.fragment.app.m0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.paymentsui.activities.AddStoredValueActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import p30.z5;
import r30.DisplayCard;
import t30.f0;
import t30.g0;
import t30.v;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000µ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b*\u0001e\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001qB1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00112\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J'\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0011H\u0016¢\u0006\u0004\b%\u0010\u0017J-\u0010*\u001a\u0004\u0018\u00010\u001b2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b*\u0010+J!\u0010,\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00112\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J!\u00108\u001a\u00020\u00112\b\u00106\u001a\u0004\u0018\u00010\u00072\u0006\u00107\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u00109J!\u0010;\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u00010\u00072\u0006\u00107\u001a\u00020\u0007H\u0016¢\u0006\u0004\b;\u00109J\u0017\u0010=\u001a\u00020\u00112\u0006\u0010<\u001a\u00020\u0007H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u00112\u0006\u0010?\u001a\u00020\u0007H\u0016¢\u0006\u0004\b@\u0010>J\u0017\u0010B\u001a\u00020\u00112\u0006\u0010A\u001a\u00020\u000eH\u0016¢\u0006\u0004\bB\u0010CJ\u0011\u0010E\u001a\u0004\u0018\u00010DH\u0000¢\u0006\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010OR\u0016\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\"\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\"\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010XR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010^R\u0016\u0010\u0006\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010^R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010_R\u0018\u0010`\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010d\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010_R\u0014\u0010f\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010i\u001a\u0004\u0018\u00010D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010FR\"\u0010k\u001a\u00020j8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010p¨\u0006r"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/s;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/paymentsui/fragments/f$a;", "Lcom/disney/wdpro/paymentsui/fragments/h$a;", "", "giftIconUrl", "rewardsIconUrl", "", "inLineView", "Ljava/lang/Class;", "Ls30/a;", "analyticsService", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Class;)V", "", "gift", "rewards", "", "x2", "(II)V", "K2", "(Ljava/lang/Class;)V", "I2", "()V", "F2", "preSel", "lock", "Landroid/view/View;", "view", "H2", "(Ljava/lang/String;ZLandroid/view/View;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroyView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lr30/b;", "card", "p", "(Lr30/b;)V", "shouldLock", "showDeleteWarning", "Y", "(Ljava/lang/Boolean;Z)V", "shouldBeLocked", "C1", "isReady", "x", "(Z)V", "showWarning", "D", "height", "o0", "(I)V", "Lnp/b;", "z2", "()Lnp/b;", "_binding", "Lnp/b;", "Lcom/disney/wdpro/paymentsui/fragments/s$a;", "onPaymentAddEditStoredValueNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/s$a;", "Lv30/c;", "viewModel", "Lv30/c;", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/fragments/f;", "giftFrag", "Lcom/disney/wdpro/paymentsui/fragments/f;", "Lcom/disney/wdpro/paymentsui/fragments/h;", "rewardsFrag", "Lcom/disney/wdpro/paymentsui/fragments/h;", "", "images", "Ljava/util/Map;", "", "analyticsContextMap", "Lp30/z5;", "currentFragment", "Lp30/z5;", "Ljava/lang/String;", "Z", "aService", "Ls30/a;", "mBound", "Ljava/lang/Boolean;", "maxLimitLock", "com/disney/wdpro/paymentsui/fragments/s$c", "dpayAnalyticsConnection", "Lcom/disney/wdpro/paymentsui/fragments/s$c;", "y2", "binding", "Lv30/d;", "viewModelFactory", "Lv30/d;", "A2", "()Lv30/d;", "setViewModelFactory", "(Lv30/d;)V", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoredValueFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoredValueFragment.kt\ncom/disney/wdpro/paymentsui/fragments/StoredValueFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,375:1\n1#2:376\n*E\n"})
public final class s extends com.disney.wdpro.commons.f implements f.a, h.a {
    private np.b _binding;
    private s30.a aService;
    private Map<String, String> analyticsContextMap;
    private Class<s30.a> analyticsService;
    private z5 currentFragment;
    private final c dpayAnalyticsConnection;
    private f giftFrag;
    private String giftIconUrl;
    private Map<String, String> images;
    private boolean inLineView;
    private Boolean mBound;
    private boolean maxLimitLock;
    private a onPaymentAddEditStoredValueNavigationListener;
    private h rewardsFrag;
    private String rewardsIconUrl;
    private v30.c viewModel;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H&¢\u0006\u0004\b\f\u0010\n¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/s$a;", "Lt30/v;", "Lr30/b;", "displayCard", "", "T0", "(Lr30/b;)V", "", "shouldBeShown", "J0", "(Z)V", "showWarning", "D", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a extends v {
        void D(boolean showWarning);

        void J0(boolean shouldBeShown);

        void T0(DisplayCard displayCard);
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[g30.a.values().length];
            try {
                iArr[g30.a.GIFT_CARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g30.a.REWARDS_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/paymentsui/fragments/s$c", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "className", "Landroid/os/IBinder;", "service", "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "arg0", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class c implements ServiceConnection {
        c() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName className, IBinder service) {
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(service, "service");
            s.this.aService = ((s30.a.BinderC0072a) service).getThis$0();
            s.this.mBound = Boolean.TRUE;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName arg0) {
            Intrinsics.checkNotNullParameter(arg0, "arg0");
            s.this.mBound = Boolean.FALSE;
        }
    }

    public s(String str, String str2, boolean z, Class<s30.a> cls) {
        Intrinsics.checkNotNullParameter(str, "giftIconUrl");
        Intrinsics.checkNotNullParameter(str2, "rewardsIconUrl");
        this.analyticsService = cls;
        this.analyticsContextMap = new LinkedHashMap();
        this.giftIconUrl = str;
        this.rewardsIconUrl = str2;
        this.inLineView = z;
        this.mBound = Boolean.FALSE;
        this.dpayAnalyticsConnection = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B2(s sVar, RadioGroup radioGroup, int i) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        RadioGroup radioGroup2;
        Button button;
        Intrinsics.checkNotNullParameter(radioGroup, "<unused var>");
        a aVar = sVar.onPaymentAddEditStoredValueNavigationListener;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            aVar = null;
        }
        aVar.D(false);
        androidx.fragment.app.r activity = sVar.getActivity();
        RadioButton radioButton = activity != null ? (RadioButton) activity.findViewById(i) : null;
        if (radioButton != null && Intrinsics.areEqual(radioButton.getTag(), sVar.getString(pm.j.payment_gift_tag))) {
            sVar.F2();
            return;
        }
        if (radioButton != null && Intrinsics.areEqual(radioButton.getTag(), sVar.getString(pm.j.payment_rewards_tag))) {
            sVar.I2();
            return;
        }
        np.b bVar = sVar.get_binding();
        if (bVar != null && (button = bVar.svSavePaymentCard) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: p30.c9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.s.C2(view);
                }
            });
        }
        np.b bVar2 = sVar.get_binding();
        if (bVar2 != null && (radioGroup2 = bVar2.storedValueRadioGroup) != null) {
            radioGroup2.requestFocus();
        }
        androidx.fragment.app.r activity2 = sVar.getActivity();
        if (activity2 != null) {
            v80.s.b(activity2);
        }
        np.b bVar3 = sVar.get_binding();
        if (bVar3 != null && (frameLayout2 = bVar3.addGiftCardFragmentContainer) != null) {
            frameLayout2.setVisibility(8);
        }
        np.b bVar4 = sVar.get_binding();
        if (bVar4 == null || (frameLayout = bVar4.addRewardsCardFragmentContainer) == null) {
            return;
        }
        frameLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C2(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D2(s sVar, View view, MotionEvent motionEvent) {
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
        androidx.fragment.app.r activity = sVar.getActivity();
        if (activity == null) {
            return true;
        }
        Object systemService = activity.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E2(s sVar, int i) {
        ScrollView scrollView;
        Button button;
        np.b bVar = sVar.get_binding();
        if (bVar == null || (scrollView = bVar.storedValueScrollView) == null) {
            return;
        }
        np.b bVar2 = sVar.get_binding();
        scrollView.scrollTo(0, i + ((bVar2 == null || (button = bVar2.svSavePaymentCard) == null) ? 50 : button.getHeight()));
    }

    private final void F2() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        Button button;
        f fVar = this.giftFrag;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftFrag");
            fVar = null;
        }
        this.currentFragment = fVar;
        np.b bVar = get_binding();
        if (bVar != null && (button = bVar.svSavePaymentCard) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: p30.a9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.s.G2(this.a, view);
                }
            });
        }
        np.b bVar2 = get_binding();
        if (bVar2 != null && (frameLayout2 = bVar2.addRewardsCardFragmentContainer) != null) {
            frameLayout2.setVisibility(8);
        }
        np.b bVar3 = get_binding();
        if (bVar3 != null && (frameLayout = bVar3.addGiftCardFragmentContainer) != null) {
            frameLayout.setVisibility(0);
        }
        s30.a aVar = this.aService;
        if (aVar != null) {
            g0.a(this.analyticsContextMap, n30.c.DisneyGiftorDineCard, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G2(s sVar, View view) {
        f fVar = sVar.giftFrag;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftFrag");
            fVar = null;
        }
        fVar.W3();
    }

    private final void H2(String preSel, boolean lock, View view) {
        RadioButton radioButton;
        RadioButton radioButton2;
        RadioGroup radioGroup;
        RadioButton radioButton3;
        RadioButton radioButton4;
        RadioGroup radioGroup2;
        CharSequence text = null;
        if (Intrinsics.areEqual(preSel, g30.a.GIFT_CARD.value())) {
            np.b bVar = get_binding();
            if (bVar != null && (radioGroup2 = bVar.storedValueRadioGroup) != null) {
                radioGroup2.check(pm.f.giftCardRadioButton);
            }
            np.b bVar2 = get_binding();
            if (bVar2 != null && (radioButton3 = bVar2.giftCardRadioButton) != null) {
                np.b bVar3 = get_binding();
                if (bVar3 != null && (radioButton4 = bVar3.giftCardRadioButton) != null) {
                    text = radioButton4.getText();
                }
                radioButton3.announceForAccessibility(text);
            }
            F2();
            C1(Boolean.valueOf(lock), false);
        } else if (Intrinsics.areEqual(preSel, g30.a.REWARDS_CARD.value())) {
            np.b bVar4 = get_binding();
            if (bVar4 != null && (radioGroup = bVar4.storedValueRadioGroup) != null) {
                radioGroup.check(pm.f.rewardsCardRadioButton);
            }
            np.b bVar5 = get_binding();
            if (bVar5 != null && (radioButton = bVar5.rewardsCardRadioButton) != null) {
                np.b bVar6 = get_binding();
                if (bVar6 != null && (radioButton2 = bVar6.giftCardRadioButton) != null) {
                    text = radioButton2.getText();
                }
                radioButton.announceForAccessibility(text);
            }
            I2();
            Y(Boolean.valueOf(lock), false);
        }
        this.maxLimitLock = lock;
    }

    private final void I2() {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        Button button;
        h hVar = this.rewardsFrag;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsFrag");
            hVar = null;
        }
        this.currentFragment = hVar;
        np.b bVar = get_binding();
        if (bVar != null && (button = bVar.svSavePaymentCard) != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: p30.b9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.s.J2(this.a, view);
                }
            });
        }
        np.b bVar2 = get_binding();
        if (bVar2 != null && (frameLayout2 = bVar2.addGiftCardFragmentContainer) != null) {
            frameLayout2.setVisibility(8);
        }
        np.b bVar3 = get_binding();
        if (bVar3 != null && (frameLayout = bVar3.addRewardsCardFragmentContainer) != null) {
            frameLayout.setVisibility(0);
        }
        s30.a aVar = this.aService;
        if (aVar != null) {
            g0.a(this.analyticsContextMap, n30.c.DisneyRewardsCard, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J2(s sVar, View view) {
        h hVar = sVar.rewardsFrag;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsFrag");
            hVar = null;
        }
        hVar.w3();
    }

    private final void K2(Class<s30.a> analyticsService) {
        requireActivity().bindService(new Intent(requireContext(), analyticsService), this.dpayAnalyticsConnection, 1);
    }

    private final void x2(int gift, int rewards) {
        TextView textView;
        String strReplaceFirst$default;
        np.b bVar = get_binding();
        if (bVar == null || (textView = bVar.storedValueCardUsage) == null) {
            return;
        }
        String strF = f0.f(this, "payment_stored_multi_card_disclaimer");
        textView.setText((strF == null || (strReplaceFirst$default = StringsKt.replaceFirst$default(strF, "{{arg}}", String.valueOf(gift), false, 4, (Object) null)) == null) ? null : StringsKt.replaceFirst$default(strReplaceFirst$default, "{{arg}}", String.valueOf(rewards), false, 4, (Object) null));
    }

    /* JADX INFO: renamed from: y2, reason: from getter */
    private final np.b get_binding() {
        return this._binding;
    }

    public final v30.d A2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.f.a
    public void C1(Boolean shouldBeLocked, boolean showDeleteWarning) {
        np.b bVar;
        if (this.maxLimitLock || (bVar = get_binding()) == null) {
            return;
        }
        a aVar = null;
        if (shouldBeLocked == null) {
            bVar.rewardsCardRadioButton.setEnabled(true);
            bVar.rewardsCardRadioButton.setClickable(true);
            bVar.storedValueRadioGroup.clearCheck();
            bVar.rewardsCardRadioButton.setButtonDrawable(pm.d.payments_green_selector_radio_btn);
            bVar.rewardsCardRadioButton.setTextColor(getResources().getColor(pm.b.payment_primary_header));
            a aVar2 = this.onPaymentAddEditStoredValueNavigationListener;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            } else {
                aVar = aVar2;
            }
            aVar.J0(false);
            return;
        }
        if (shouldBeLocked.booleanValue()) {
            bVar.rewardsCardRadioButton.setEnabled(false);
            bVar.rewardsCardRadioButton.setClickable(false);
            bVar.rewardsCardRadioButton.setButtonDrawable(pm.d.payments_ic_radio_disabled);
            bVar.rewardsCardRadioButton.setTextColor(getResources().getColor(pm.b.payment_disabled_radio_btn_text));
            a aVar3 = this.onPaymentAddEditStoredValueNavigationListener;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            } else {
                aVar = aVar3;
            }
            aVar.J0(showDeleteWarning);
            return;
        }
        bVar.rewardsCardRadioButton.setEnabled(true);
        bVar.rewardsCardRadioButton.setClickable(true);
        bVar.rewardsCardRadioButton.setButtonDrawable(pm.d.payments_green_selector_radio_btn);
        bVar.rewardsCardRadioButton.setTextColor(getResources().getColor(pm.b.payment_primary_header));
        a aVar4 = this.onPaymentAddEditStoredValueNavigationListener;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
        } else {
            aVar = aVar4;
        }
        aVar.J0(showDeleteWarning);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.f.a
    public void D(boolean showWarning) {
        a aVar = this.onPaymentAddEditStoredValueNavigationListener;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            aVar = null;
        }
        aVar.D(showWarning);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.h.a
    public void Y(Boolean shouldLock, boolean showDeleteWarning) {
        np.b bVar;
        if (this.maxLimitLock || (bVar = get_binding()) == null) {
            return;
        }
        a aVar = null;
        if (shouldLock == null) {
            bVar.giftCardRadioButton.setEnabled(true);
            bVar.giftCardRadioButton.setClickable(true);
            bVar.storedValueRadioGroup.clearCheck();
            bVar.giftCardRadioButton.setButtonDrawable(pm.d.payments_green_selector_radio_btn);
            bVar.giftCardRadioButton.setTextColor(getResources().getColor(pm.b.payment_primary_header));
            a aVar2 = this.onPaymentAddEditStoredValueNavigationListener;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            } else {
                aVar = aVar2;
            }
            aVar.J0(false);
            return;
        }
        if (shouldLock.booleanValue()) {
            bVar.giftCardRadioButton.setEnabled(false);
            bVar.giftCardRadioButton.setClickable(false);
            bVar.giftCardRadioButton.setButtonDrawable(pm.d.payments_ic_radio_disabled);
            bVar.giftCardRadioButton.setTextColor(getResources().getColor(pm.b.payment_disabled_radio_btn_text));
            a aVar3 = this.onPaymentAddEditStoredValueNavigationListener;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            } else {
                aVar = aVar3;
            }
            aVar.J0(showDeleteWarning);
            return;
        }
        bVar.giftCardRadioButton.setEnabled(true);
        bVar.giftCardRadioButton.setClickable(true);
        bVar.giftCardRadioButton.setButtonDrawable(pm.d.payments_green_selector_radio_btn);
        bVar.giftCardRadioButton.setTextColor(getResources().getColor(pm.b.payment_primary_header));
        a aVar4 = this.onPaymentAddEditStoredValueNavigationListener;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
        } else {
            aVar = aVar4;
        }
        aVar.J0(showDeleteWarning);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.paymentsui.fragments.f.a
    public void o0(final int height) {
        ScrollView scrollView;
        np.b bVar = get_binding();
        if (bVar == null || (scrollView = bVar.storedValueScrollView) == null) {
            return;
        }
        scrollView.post(new Runnable() { // from class: p30.d9
            @Override // java.lang.Runnable
            public final void run() {
                com.disney.wdpro.paymentsui.fragments.s.E2(this.a, height);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (!this.inLineView) {
            if (context instanceof a) {
                this.onPaymentAddEditStoredValueNavigationListener = (a) context;
                return;
            }
            throw new RuntimeException(context + " must implement onPaymentReadyListener");
        }
        a parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof a) {
                this.onPaymentAddEditStoredValueNavigationListener = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement OnPaymentAddEditStoredValueNavigationListener");
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getActivity() != null) {
            androidx.fragment.app.r rVarRequireActivity = requireActivity();
            A2();
            this.viewModel = (v30.c) v1.d(rVarRequireActivity, (u1.c) null).a(v30.c.class);
            Class<s30.a> cls = this.analyticsService;
            if (cls != null) {
                K2(cls);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        np.b bVar;
        TextView textView;
        TextView textView2;
        RadioGroup radioGroup;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = np.b.c(getLayoutInflater(), container, false);
        np.b bVar2 = get_binding();
        CharSequence text = null;
        RelativeLayout relativeLayoutB = bVar2 != null ? bVar2.b() : null;
        this.images = MapsKt.mapOf(new Pair[]{TuplesKt.to("GIFT_CARD", this.giftIconUrl), TuplesKt.to("REWARDS_CARD", this.rewardsIconUrl)});
        t30.e eVar = t30.e.INSTANCE;
        Boolean bool = (Boolean) eVar.x().f().get("REQUIRE_GIFT_CARD_EAN");
        Map<String, String> map = this.images;
        if (map == null) {
            Intrinsics.throwUninitializedPropertyAccessException("images");
            map = null;
        }
        this.giftFrag = new f(bool, String.valueOf(map.get("GIFT_CARD")), this.analyticsService);
        m0 m0VarR = getChildFragmentManager().r();
        int i = pm.f.addGiftCardFragmentContainer;
        Fragment fragment = this.giftFrag;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftFrag");
            fragment = null;
        }
        m0VarR.b(i, fragment).k();
        Boolean bool2 = (Boolean) eVar.x().f().get("REQUIRE_REWARDS_CARD_SECURITY_CODE");
        Map<String, String> map2 = this.images;
        if (map2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("images");
            map2 = null;
        }
        this.rewardsFrag = new h(bool2, String.valueOf(map2.get("REWARDS_CARD")), this.analyticsService);
        m0 m0VarR2 = getChildFragmentManager().r();
        int i2 = pm.f.addRewardsCardFragmentContainer;
        Fragment fragment2 = this.rewardsFrag;
        if (fragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rewardsFrag");
            fragment2 = null;
        }
        m0VarR2.b(i2, fragment2).k();
        np.b bVar3 = get_binding();
        if (bVar3 != null && (radioGroup = bVar3.storedValueRadioGroup) != null) {
            radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: p30.y8
                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup2, int i3) {
                    com.disney.wdpro.paymentsui.fragments.s.B2(this.a, radioGroup2, i3);
                }
            });
        }
        if (relativeLayoutB != null) {
            relativeLayoutB.setOnTouchListener(new View.OnTouchListener() { // from class: p30.z8
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return com.disney.wdpro.paymentsui.fragments.s.D2(this.a, view, motionEvent);
                }
            });
        }
        eVar.p();
        eVar.p();
        eVar.p();
        boolean z = eVar.l().d() > 1;
        if (z) {
            eVar.p();
            x2(eVar.l().b(), eVar.l().c());
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            eVar.p();
        }
        np.b bVar4 = get_binding();
        if (bVar4 != null && (textView2 = bVar4.barcodeScannerUsage) != null) {
            text = textView2.getText();
        }
        if ((text == null || StringsKt.isBlank(text)) && (bVar = get_binding()) != null && (textView = bVar.barcodeScannerUsage) != null) {
            textView.setText(f0.f(this, "payment_barcode_scanner_usage"));
        }
        return relativeLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("preSelectedRadioBtn")) == null) {
            return;
        }
        H2(string, arguments.getBoolean("preSelectedLock"), view);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.f.a, com.disney.wdpro.paymentsui.fragments.h.a
    public void p(DisplayCard card) {
        String strR;
        s30.a aVar;
        Intrinsics.checkNotNullParameter(card, "card");
        g30.a aVarE = card.getDetails().e();
        int i = aVarE == null ? -1 : b.$EnumSwitchMapping$0[aVarE.ordinal()];
        if (i == 1) {
            s30.a aVar2 = this.aService;
            if (aVar2 != null) {
                g0.u(this.analyticsContextMap, "GC", aVar2);
            }
        } else if (i == 2 && (aVar = this.aService) != null) {
            g0.u(this.analyticsContextMap, "RC", aVar);
        }
        a aVar3 = null;
        if (card.getDetails().f() && (strR = card.getDetails().r()) != null && strR.length() == 0) {
            card.getDetails().R(null);
        }
        if (this.inLineView) {
            a aVar4 = this.onPaymentAddEditStoredValueNavigationListener;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentAddEditStoredValueNavigationListener");
            } else {
                aVar3 = aVar4;
            }
            aVar3.T0(card);
            return;
        }
        AddStoredValueActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.activities.AddStoredValueActivity");
        AddStoredValueActivity addStoredValueActivity = activity;
        v30.c cVar = this.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        v30.c.E1(cVar, card, false, 2, null);
        addStoredValueActivity.T1(card);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.paymentsui.fragments.f.a, com.disney.wdpro.paymentsui.fragments.h.a
    public void x(boolean isReady) throws NoWhenBranchMatchedException {
        np.b bVar;
        Button button;
        if (getView() == null || (bVar = get_binding()) == null || (button = bVar.svSavePaymentCard) == null) {
            return;
        }
        t30.q.a(button, isReady);
    }

    public final np.b z2() {
        return get_binding();
    }
}
