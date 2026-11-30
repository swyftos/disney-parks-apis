package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.paymentsui.view.CardLineItem;
import com.disney.wdpro.support.widget.Loader;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import r30.BasicCardDetails;
import r30.DisplayCard;
import t30.b0;
import t30.f0;
import t30.g0;
import t30.v;
import t30.x;
import t30.z;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 m2\u00020\u0001:\u0002noB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u00152\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0003J-\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00062\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\u0003J\u000f\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0003J)\u0010=\u001a\u00020\u00062\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u0002082\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010>J\u0015\u0010A\u001a\u00020\u00062\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u0015\u0010C\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\bE\u0010DJ\u000f\u0010F\u001a\u00020\u0006H\u0000¢\u0006\u0004\bF\u0010\u0003R\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010J\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\"\u0010M\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0L8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010RR\u0016\u0010T\u001a\u00020S8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010Y\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010KR\u0016\u0010Z\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010KR\u0016\u0010[\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010KR\"\u0010]\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010NR\"\u0010^\u001a\u00020?8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010BR\u0016\u0010e\u001a\u0004\u0018\u00010G8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\"\u0010g\u001a\u00020f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010l¨\u0006p"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/m;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Lcom/disney/wdpro/payments/models/m;", "processedCards", "", "P2", "(Lcom/disney/wdpro/payments/models/m;)V", "N2", "Lcom/disney/wdpro/payments/models/n;", "session", "O2", "(Lcom/disney/wdpro/payments/models/n;)V", "b3", "c3", "Lr30/b;", "card", "", "rewardsCardPresent", "isSingleCredit", "Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "E2", "(Lr30/b;ZZ)Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "", "giftCardList", "H2", "(Ljava/util/List;)Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "displayCard", "J2", "(Lr30/b;)Lcom/disney/wdpro/paymentsui/view/CardLineItem;", "cvvRequired", "a3", "(ZLr30/b;)Z", "g3", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onDestroyView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onPause", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Ln30/b;", "newState", "h3", "(Ln30/b;)V", "i3", "(Lr30/b;)V", "Y2", "f3", "Lnp/q;", "_binding", "Lnp/q;", "isLoggedInUser", "Z", "", "images", "Ljava/util/Map;", "Lv30/c;", "viewModel", "Lv30/c;", "Lcom/disney/wdpro/payments/models/n;", "Lcom/disney/wdpro/paymentsui/fragments/m$b;", "onPaymentCheckoutNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/m$b;", "Lv80/s;", "keyboardUtil", "Lv80/s;", "canModifyPrice", "isNestedFlow", "wasCreditDeclined", "", "analyticsContextMap", "currentState", "Ln30/b;", "getCurrentState$dpay_ui_release", "()Ln30/b;", "Z2", "L2", "()Lnp/q;", "binding", "Lv30/d;", "viewModelFactory", "Lv30/d;", "M2", "()Lv30/d;", "setViewModelFactory", "(Lv30/d;)V", "Companion", "b", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nPaymentCompactFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,699:1\n1#2:700\n536#3:701\n521#3,6:702\n1869#4,2:708\n1869#4,2:710\n1761#4,3:712\n774#4:715\n865#4,2:716\n3106#4,5:718\n*S KotlinDebug\n*F\n+ 1 PaymentCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentCompactFragment\n*L\n321#1:701\n321#1:702,6\n443#1:708,2\n452#1:710,2\n545#1:712,3\n546#1:715\n546#1:716,2\n549#1:718,5\n*E\n"})
public final class m extends com.disney.wdpro.commons.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private np.q _binding;
    private boolean canModifyPrice;
    private Map<String, String> images;
    private boolean isLoggedInUser;
    private boolean isNestedFlow;
    private v80.s keyboardUtil;
    private b onPaymentCheckoutNavigationListener;
    private com.disney.wdpro.payments.models.n session;
    private v30.c viewModel;
    private boolean wasCreditDeclined;
    private Map<String, String> analyticsContextMap = new LinkedHashMap();
    private n30.b currentState = n30.b.Loading;

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.m$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/m$a;", "", "<init>", "()V", "", "sessionToken", "paymentClient", "authToken", "hmac", "", "useLoader", "displayAsNested", "Ln30/a;", "displayStyle", "hmacVersion", "Lcom/disney/wdpro/paymentsui/fragments/m;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLn30/a;Ljava/lang/String;)Lcom/disney/wdpro/paymentsui/fragments/m;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        public final m a(String sessionToken, String paymentClient, String authToken, String hmac, boolean useLoader, boolean displayAsNested, n30.a displayStyle, String hmacVersion) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
            Intrinsics.checkNotNullParameter(authToken, "authToken");
            Intrinsics.checkNotNullParameter(hmac, "hmac");
            Intrinsics.checkNotNullParameter(displayStyle, "displayStyle");
            Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
            m mVar = new m();
            Bundle bundle = new Bundle();
            bundle.putString("token", sessionToken);
            bundle.putString("clientId", paymentClient);
            bundle.putString("authToken", authToken);
            bundle.putString("hmacToken", hmac);
            bundle.putBoolean("useLoader", useLoader);
            bundle.putBoolean("displayAsNested", displayAsNested);
            bundle.putSerializable("displayStlye", displayStyle);
            bundle.putString("hmacVersion", hmacVersion);
            mVar.setArguments(bundle);
            return mVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H&¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H&¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0007H&¢\u0006\u0004\b#\u0010!J\u000f\u0010$\u001a\u00020\u0007H&¢\u0006\u0004\b$\u0010!J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0002H&¢\u0006\u0004\b&\u0010\u000b¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/m$b;", "Lt30/v;", "", "ready", "", "Lr30/a;", "cards", "", "e", "(ZLjava/util/List;)V", "g", "(Z)V", "loaded", "", "error", "f", "(ZLjava/lang/Throwable;)V", "processed", "Lcom/disney/wdpro/payments/models/m;", "canRetry", "d", "(ZLcom/disney/wdpro/payments/models/m;Ljava/lang/Throwable;Z)V", "Ln30/c;", "event", "", "", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "title", "b", "(Ljava/lang/String;)V", "E", "()V", "h0", "n", "u", "compact", "c", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b extends v {
        void E();

        default void a(n30.c event, Map<String, String> contextMap) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        }

        default void b(String title) {
            Intrinsics.checkNotNullParameter(title, "title");
        }

        void c(boolean compact);

        void d(boolean processed, com.disney.wdpro.payments.models.m cards, Throwable error, boolean canRetry);

        void e(boolean ready, List<BasicCardDetails> cards);

        void f(boolean loaded, Throwable error);

        void g(boolean ready);

        void h0();

        void n();

        void u();
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[g30.b.values().length];
            try {
                iArr[g30.b.SV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g30.b.GC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[n30.b.values().length];
            try {
                iArr2[n30.b.Loading.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[n30.b.Review.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[n30.b.UnReview.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {
        d(Object obj) {
            super(0, obj, m.class, "unReviewOrShowWallet", "unReviewOrShowWallet()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m299invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m299invoke() {
            ((m) ((CallableReference) this).receiver).g3();
        }
    }

    private final CardLineItem E2(final DisplayCard card, boolean rewardsCardPresent, boolean isSingleCredit) {
        boolean cvvRequired;
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        final CardLineItem cardLineItem = new CardLineItem(rVarRequireActivity);
        v30.c cVar = this.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        cardLineItem.i(card, cVar.b1(), rewardsCardPresent && t30.e.INSTANCE.x().p(), isSingleCredit);
        v30.c cVar2 = this.viewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar2 = null;
        }
        if (!cVar2.b1()) {
            cardLineItem.e();
        }
        if (card.getIsCardOnFile()) {
            cvvRequired = t30.e.INSTANCE.x().v();
        } else {
            v30.c cVar3 = this.viewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar3 = null;
            }
            cvvRequired = cVar3.getCvvRequired();
        }
        if (a3(cvvRequired, card)) {
            cardLineItem.n();
            cardLineItem.setOnCvvTextChange(new Function1() { // from class: p30.l7
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.m.F2(cardLineItem, card, this, (String) obj);
                }
            });
        }
        v30.c cVar4 = this.viewModel;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar4 = null;
        }
        v30.c.B1(cVar4, card, false, 2, null);
        cardLineItem.setOnCardClickListener(new Function0() { // from class: p30.m7
            public final Object invoke() {
                return com.disney.wdpro.paymentsui.fragments.m.G2(this.a);
            }
        });
        return cardLineItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F2(CardLineItem cardLineItem, DisplayCard displayCard, m mVar, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        cardLineItem.f();
        if (str.length() == 0) {
            cardLineItem.m();
        }
        v30.c cVar = null;
        if (t30.e.INSTANCE.F0(str, displayCard.getIssuer())) {
            b0.a(mVar);
            displayCard.getDetails().Z(str);
            v30.c cVar2 = mVar.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar2 = null;
            }
            v30.c.B1(cVar2, displayCard, false, 2, null);
        } else {
            v30.c cVar3 = mVar.viewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                cVar = cVar3;
            }
            cVar.K0(displayCard);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G2(m mVar) {
        b bVar = mVar.onPaymentCheckoutNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar = null;
        }
        bVar.a(n30.c.EditPayment, MapsKt.emptyMap());
        mVar.g3();
        return Unit.INSTANCE;
    }

    private final CardLineItem H2(List<DisplayCard> giftCardList) {
        List<DisplayCard> list = giftCardList;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (DisplayCard displayCard : list) {
                if (displayCard.getIsLocked() || t30.k.b(Double.valueOf(displayCard.getBalance()))) {
                    z = true;
                    break;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!t30.k.b(Double.valueOf(((DisplayCard) obj).getBalance()))) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() <= 1) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            CardLineItem cardLineItem = new CardLineItem(contextRequireContext);
            cardLineItem.setGiftCard((DisplayCard) CollectionsKt.first(arrayList));
            cardLineItem.setOnCardClickListener(new d(this));
            if (z) {
                cardLineItem.g();
            }
            return cardLineItem;
        }
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        CardLineItem cardLineItem2 = new CardLineItem(contextRequireContext2);
        int size = arrayList.size();
        Iterator<T> it = list.iterator();
        double appliedAmount = 0.0d;
        while (it.hasNext()) {
            appliedAmount += ((DisplayCard) it.next()).getAppliedAmount();
        }
        cardLineItem2.h(size, appliedAmount);
        cardLineItem2.setOnCardClickListener(new Function0() { // from class: p30.n7
            public final Object invoke() {
                return com.disney.wdpro.paymentsui.fragments.m.I2(this.a);
            }
        });
        if (z) {
            cardLineItem2.g();
        }
        return cardLineItem2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I2(m mVar) {
        b bVar = mVar.onPaymentCheckoutNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar = null;
        }
        bVar.a(n30.c.EditPayment, MapsKt.emptyMap());
        mVar.g3();
        return Unit.INSTANCE;
    }

    private final CardLineItem J2(DisplayCard displayCard) {
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        CardLineItem cardLineItem = new CardLineItem(rVarRequireActivity);
        cardLineItem.setRewardsCard(displayCard);
        cardLineItem.setOnCardClickListener(new Function0() { // from class: p30.k7
            public final Object invoke() {
                return com.disney.wdpro.paymentsui.fragments.m.K2(this.a);
            }
        });
        return cardLineItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K2(m mVar) {
        b bVar = mVar.onPaymentCheckoutNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar = null;
        }
        bVar.a(n30.c.EditPayment, MapsKt.emptyMap());
        mVar.g3();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: L2, reason: from getter */
    private final np.q get_binding() {
        return this._binding;
    }

    private final void N2() {
        int i = c.$EnumSwitchMapping$1[this.currentState.ordinal()];
        if (i == 1 || i == 2) {
            this.currentState = n30.b.Review;
            t30.e.INSTANCE.Z();
            c3();
        } else if (i == 3) {
            b3();
        }
        v30.c cVar = this.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        cVar.X0();
    }

    private final void O2(com.disney.wdpro.payments.models.n session) {
        Loader loader;
        this.session = session;
        v30.c cVar = null;
        if (session == null) {
            Intrinsics.throwUninitializedPropertyAccessException("session");
            session = null;
        }
        String strH = session.d().h();
        this.isLoggedInUser = !(strH == null || StringsKt.isBlank(strH));
        v30.c cVar2 = this.viewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            cVar = cVar2;
        }
        v30.c.Companion companionB0 = cVar.b0();
        if (companionB0.b() >= 1 || companionB0.c() >= 1) {
            try {
                this.images = t30.e.INSTANCE.m("m");
            } catch (NullPointerException e) {
                ((com.disney.wdpro.commons.f) this).crashHelper.recordHandledException(e);
            }
        }
        np.q qVar = get_binding();
        if (qVar == null || (loader = qVar.loadingCardSpinner) == null) {
            return;
        }
        loader.setVisibility(8);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008e  */
    /* JADX WARN: Code duplicated, block: B:68:0x010f  */
    private final void P2(com.disney.wdpro.payments.models.m processedCards) {
        DisplayCard lineCard;
        LinkedHashMap linkedHashMap;
        com.disney.wdpro.payments.models.b bVar;
        boolean z;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        np.q qVar = get_binding();
        int childCount = (qVar == null || (linearLayout2 = qVar.creditCardReviewContainer) == null) ? 0 : linearLayout2.getChildCount();
        boolean z2 = false;
        for (int i = 0; i < childCount; i++) {
            np.q qVar2 = get_binding();
            b bVar2 = null;
            View childAt = (qVar2 == null || (linearLayout = qVar2.creditCardReviewContainer) == null) ? null : linearLayout.getChildAt(i);
            CardLineItem cardLineItem = childAt instanceof CardLineItem ? (CardLineItem) childAt : null;
            if (processedCards != null && cardLineItem != null && (lineCard = cardLineItem.getLineCard()) != null) {
                Map<String, com.disney.wdpro.payments.models.b> mapA = processedCards.a();
                if (mapA != null) {
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, com.disney.wdpro.payments.models.b> entry : mapA.entrySet()) {
                        if (Intrinsics.areEqual(entry.getKey(), lineCard.getDetails().o())) {
                            Boolean boolA = entry.getValue().a();
                            if ((boolA != null ? boolA.booleanValue() : false) && entry.getValue().e() == g30.a.GIFT_CARD) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        if (z) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                } else {
                    linkedHashMap = null;
                }
                if (linkedHashMap != null && (bVar = (com.disney.wdpro.payments.models.b) linkedHashMap.get(lineCard.getDetails().o())) != null) {
                    cardLineItem.g();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    Map<String, String> mapC = bVar.c();
                    if (mapC != null) {
                        linkedHashMap2.putAll(mapC);
                    }
                    lineCard.getDetails().h(linkedHashMap2);
                    this.canModifyPrice = false;
                    this.wasCreditDeclined = false;
                    b bVar3 = this.onPaymentCheckoutNavigationListener;
                    if (bVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        bVar2 = bVar3;
                    }
                    bVar2.g(this.canModifyPrice);
                    z2 = true;
                }
                Map<String, com.disney.wdpro.payments.models.b> mapB = processedCards.b();
                if (mapB != null && mapB.containsKey(lineCard.getDetails().o())) {
                    lineCard.v(true);
                } else {
                    Map<String, com.disney.wdpro.payments.models.b> mapD = processedCards.d();
                    if (mapD != null && mapD.containsKey(lineCard.getDetails().o())) {
                        lineCard.v(true);
                    }
                }
            }
        }
        if (z2) {
            return;
        }
        c3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f  */
    /* JADX WARN: Code duplicated, block: B:32:0x008c  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x00be  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:66:0x010c  */
    /* JADX WARN: Code duplicated, block: B:70:0x011e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0124  */
    /* JADX WARN: Code duplicated, block: B:73:0x0129  */
    /* JADX WARN: Code duplicated, block: B:76:0x012e  */
    /* JADX WARN: Code duplicated, block: B:79:0x013e  */
    /* JADX WARN: Code duplicated, block: B:83:0x014b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0153  */
    /* JADX WARN: Code duplicated, block: B:87:0x0157  */
    public static final Unit Q2(m mVar, com.disney.wdpro.payments.models.m mVar2) {
        Map<String, com.disney.wdpro.payments.models.b> mapD;
        Error errorB;
        b bVar;
        String message;
        v30.c cVar;
        v30.c cVar2;
        b bVar2;
        v30.c cVar3;
        b bVar3;
        Map<String, com.disney.wdpro.payments.models.b> mapD2;
        Error errorB2;
        b bVar4;
        String message2;
        v30.c cVar4;
        v30.c cVar5;
        b bVar5;
        v30.c cVar6;
        Map<String, com.disney.wdpro.payments.models.b> mapB;
        if (mVar2 != null) {
            Object obj = mVar2.c().get("code");
            boolean zAreEqual = obj != null ? Intrinsics.areEqual(obj, 1) : false;
            b bVar6 = null;
            if ((mVar2.b() == null || (mapB = mVar2.b()) == null || mapB.isEmpty()) && (mVar2.d() == null || (mapD = mVar2.d()) == null || mapD.isEmpty())) {
                b bVar7 = mVar.onPaymentCheckoutNavigationListener;
                if (bVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    bVar7 = null;
                }
                bVar7.d(true, mVar2, null, !zAreEqual);
                Map<String, String> map = mVar.analyticsContextMap;
                v30.c cVar7 = mVar.viewModel;
                if (cVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar7 = null;
                }
                int size = cVar7.r0().size();
                b bVar8 = mVar.onPaymentCheckoutNavigationListener;
                if (bVar8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    bVar6 = bVar8;
                }
                g0.E(map, size, bVar6);
            } else {
                if (mVar2.b() != null) {
                    Map<String, com.disney.wdpro.payments.models.b> mapB2 = mVar2.b();
                    Intrinsics.checkNotNullExpressionValue(mapB2, "getDeclined(...)");
                    if (mapB2.isEmpty()) {
                        if (mVar2.d() != null) {
                            mapD2 = mVar2.d();
                            Intrinsics.checkNotNullExpressionValue(mapD2, "getFailed(...)");
                            if (!mapD2.isEmpty()) {
                                mVar.P2(mVar2);
                                errorB2 = x.b(new r30.c(null, null, 3, null), mVar2, null);
                                if (errorB2 == null) {
                                    r30.c cVar8 = new r30.c(null, null, 3, null);
                                    Context context = mVar.getContext();
                                    cVar6 = mVar.viewModel;
                                    if (cVar6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                        cVar6 = null;
                                    }
                                    errorB2 = x.a(cVar8, context, mVar2, cVar6.r0(), null);
                                }
                                Map<String, String> map2 = mVar.analyticsContextMap;
                                bVar4 = mVar.onPaymentCheckoutNavigationListener;
                                if (bVar4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                    bVar4 = null;
                                }
                                if (errorB2 != null) {
                                    message2 = errorB2.getMessage();
                                } else {
                                    message2 = null;
                                }
                                cVar4 = mVar.viewModel;
                                if (cVar4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    cVar4 = null;
                                }
                                int size2 = cVar4.r0().size();
                                cVar5 = mVar.viewModel;
                                if (cVar5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    cVar5 = null;
                                }
                                String strU0 = cVar5.u0(zAreEqual, mVar.wasCreditDeclined);
                                g0.K(map2, bVar4, message2, size2, strU0 != null ? strU0 : "500");
                                bVar5 = mVar.onPaymentCheckoutNavigationListener;
                                if (bVar5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                } else {
                                    bVar6 = bVar5;
                                }
                                bVar6.d(false, mVar2, errorB2, !zAreEqual);
                            }
                        }
                        if (!zAreEqual && mVar2.c() != null) {
                            mVar.canModifyPrice = false;
                            bVar3 = mVar.onPaymentCheckoutNavigationListener;
                            if (bVar3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                bVar3 = null;
                            }
                            bVar3.g(false);
                        }
                        errorB = x.b(new r30.c(null, null, 3, null), mVar2, null);
                        if (errorB == null) {
                            r30.c cVar9 = new r30.c(null, null, 3, null);
                            Context context2 = mVar.getContext();
                            cVar3 = mVar.viewModel;
                            if (cVar3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar3 = null;
                            }
                            errorB = x.a(cVar9, context2, mVar2, cVar3.r0(), null);
                        }
                        Map<String, String> map3 = mVar.analyticsContextMap;
                        bVar = mVar.onPaymentCheckoutNavigationListener;
                        if (bVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            bVar = null;
                        }
                        if (errorB != null) {
                            message = errorB.getMessage();
                        } else {
                            message = null;
                        }
                        cVar = mVar.viewModel;
                        if (cVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar = null;
                        }
                        int size3 = cVar.r0().size();
                        cVar2 = mVar.viewModel;
                        if (cVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar2 = null;
                        }
                        String strU1 = cVar2.u0(zAreEqual, mVar.wasCreditDeclined);
                        g0.K(map3, bVar, message, size3, strU1 != null ? strU1 : "500");
                        bVar2 = mVar.onPaymentCheckoutNavigationListener;
                        if (bVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            bVar6 = bVar2;
                        }
                        bVar6.d(false, mVar2, errorB, !zAreEqual);
                    } else {
                        mVar.P2(mVar2);
                        errorB2 = x.b(new r30.c(null, null, 3, null), mVar2, null);
                        if (errorB2 == null) {
                            r30.c cVar10 = new r30.c(null, null, 3, null);
                            Context context3 = mVar.getContext();
                            cVar6 = mVar.viewModel;
                            if (cVar6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar6 = null;
                            }
                            errorB2 = x.a(cVar10, context3, mVar2, cVar6.r0(), null);
                        }
                        Map<String, String> map4 = mVar.analyticsContextMap;
                        bVar4 = mVar.onPaymentCheckoutNavigationListener;
                        if (bVar4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            bVar4 = null;
                        }
                        if (errorB2 != null) {
                            message2 = errorB2.getMessage();
                        } else {
                            message2 = null;
                        }
                        cVar4 = mVar.viewModel;
                        if (cVar4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar4 = null;
                        }
                        int size4 = cVar4.r0().size();
                        cVar5 = mVar.viewModel;
                        if (cVar5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar5 = null;
                        }
                        String strU2 = cVar5.u0(zAreEqual, mVar.wasCreditDeclined);
                        g0.K(map4, bVar4, message2, size4, strU2 != null ? strU2 : "500");
                        bVar5 = mVar.onPaymentCheckoutNavigationListener;
                        if (bVar5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            bVar6 = bVar5;
                        }
                        bVar6.d(false, mVar2, errorB2, !zAreEqual);
                    }
                } else {
                    if (mVar2.d() != null) {
                        mapD2 = mVar2.d();
                        Intrinsics.checkNotNullExpressionValue(mapD2, "getFailed(...)");
                        if (!mapD2.isEmpty()) {
                            mVar.P2(mVar2);
                            errorB2 = x.b(new r30.c(null, null, 3, null), mVar2, null);
                            if (errorB2 == null) {
                                r30.c cVar11 = new r30.c(null, null, 3, null);
                                Context context4 = mVar.getContext();
                                cVar6 = mVar.viewModel;
                                if (cVar6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    cVar6 = null;
                                }
                                errorB2 = x.a(cVar11, context4, mVar2, cVar6.r0(), null);
                            }
                            Map<String, String> map5 = mVar.analyticsContextMap;
                            bVar4 = mVar.onPaymentCheckoutNavigationListener;
                            if (bVar4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                                bVar4 = null;
                            }
                            if (errorB2 != null) {
                                message2 = errorB2.getMessage();
                            } else {
                                message2 = null;
                            }
                            cVar4 = mVar.viewModel;
                            if (cVar4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar4 = null;
                            }
                            int size5 = cVar4.r0().size();
                            cVar5 = mVar.viewModel;
                            if (cVar5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar5 = null;
                            }
                            String strU3 = cVar5.u0(zAreEqual, mVar.wasCreditDeclined);
                            g0.K(map5, bVar4, message2, size5, strU3 != null ? strU3 : "500");
                            bVar5 = mVar.onPaymentCheckoutNavigationListener;
                            if (bVar5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            } else {
                                bVar6 = bVar5;
                            }
                            bVar6.d(false, mVar2, errorB2, !zAreEqual);
                        }
                    }
                    if (!zAreEqual) {
                        mVar.canModifyPrice = false;
                        bVar3 = mVar.onPaymentCheckoutNavigationListener;
                        if (bVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                            bVar3 = null;
                        }
                        bVar3.g(false);
                    }
                    errorB = x.b(new r30.c(null, null, 3, null), mVar2, null);
                    if (errorB == null) {
                        r30.c cVar12 = new r30.c(null, null, 3, null);
                        Context context5 = mVar.getContext();
                        cVar3 = mVar.viewModel;
                        if (cVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar3 = null;
                        }
                        errorB = x.a(cVar12, context5, mVar2, cVar3.r0(), null);
                    }
                    Map<String, String> map6 = mVar.analyticsContextMap;
                    bVar = mVar.onPaymentCheckoutNavigationListener;
                    if (bVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        bVar = null;
                    }
                    if (errorB != null) {
                        message = errorB.getMessage();
                    } else {
                        message = null;
                    }
                    cVar = mVar.viewModel;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar = null;
                    }
                    int size6 = cVar.r0().size();
                    cVar2 = mVar.viewModel;
                    if (cVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar2 = null;
                    }
                    String strU4 = cVar2.u0(zAreEqual, mVar.wasCreditDeclined);
                    g0.K(map6, bVar, message, size6, strU4 != null ? strU4 : "500");
                    bVar2 = mVar.onPaymentCheckoutNavigationListener;
                    if (bVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                    } else {
                        bVar6 = bVar2;
                    }
                    bVar6.d(false, mVar2, errorB, !zAreEqual);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R2(m mVar, Throwable th) {
        if (th != null) {
            v30.c cVar = mVar.viewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            }
            cVar.r1(true);
            mVar.canModifyPrice = false;
            b bVar = mVar.onPaymentCheckoutNavigationListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar = null;
            }
            bVar.g(false);
            Map<String, String> map = mVar.analyticsContextMap;
            b bVar2 = mVar.onPaymentCheckoutNavigationListener;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar2 = null;
            }
            Error error = new Error();
            Context context = mVar.getContext();
            com.disney.wdpro.payments.models.m mVar2 = (com.disney.wdpro.payments.models.m) new r0().getValue();
            v30.c cVar2 = mVar.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar2 = null;
            }
            Error errorA = x.a(error, context, mVar2, cVar2.r0(), th);
            String message = errorA != null ? errorA.getMessage() : null;
            v30.c cVar3 = mVar.viewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar3 = null;
            }
            int size = cVar3.r0().size();
            v30.c cVar4 = mVar.viewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar4 = null;
            }
            g0.K(map, bVar2, message, size, cVar4.getErrorCodeFromBackend());
            b bVar3 = mVar.onPaymentCheckoutNavigationListener;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar3 = null;
            }
            Error error2 = new Error();
            Context context2 = mVar.getContext();
            com.disney.wdpro.payments.models.m mVar3 = (com.disney.wdpro.payments.models.m) new r0().getValue();
            v30.c cVar5 = mVar.viewModel;
            if (cVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar5 = null;
            }
            bVar3.d(false, null, x.a(error2, context2, mVar3, cVar5.r0(), th), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S2(m mVar, com.disney.wdpro.payments.models.n nVar) {
        v30.c cVar = mVar.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (!cVar.getSessionLoaded()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle arguments = mVar.getArguments();
            linkedHashMap.put("SESSION_TOKEN", arguments != null ? arguments.getString("token") : null);
            Bundle arguments2 = mVar.getArguments();
            linkedHashMap.put("CLIENT_ID", arguments2 != null ? arguments2.getString("clientId") : null);
            ((com.disney.wdpro.commons.f) mVar).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
            return;
        }
        Intrinsics.checkNotNull(nVar);
        mVar.O2(nVar);
        mVar.canModifyPrice = true;
        if (t30.e.INSTANCE.G()) {
            mVar.b3();
        }
        b bVar = mVar.onPaymentCheckoutNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar = null;
        }
        bVar.g(mVar.canModifyPrice);
        b bVar2 = mVar.onPaymentCheckoutNavigationListener;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar2 = null;
        }
        bVar2.f(true, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T2(m mVar, Double d2) {
        v30.c cVar = mVar.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (cVar.getSessionLoaded()) {
            mVar.N2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U2(m mVar, List list) {
        v30.c cVar = mVar.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (cVar.getSessionLoaded()) {
            mVar.N2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V2(m mVar, List list) {
        v30.c cVar = mVar.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (cVar.getSessionLoaded()) {
            mVar.N2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W2(m mVar, Throwable th) {
        Loader loader;
        if (th != null) {
            LogInstrumentation.e("Payment Loading", "Error setting up the payment sheet", th);
            np.q qVar = mVar.get_binding();
            if (qVar != null && (loader = qVar.loadingCardSpinner) != null) {
                loader.setVisibility(8);
            }
            b bVar = mVar.onPaymentCheckoutNavigationListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar = null;
            }
            bVar.f(false, th);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle arguments = mVar.getArguments();
            linkedHashMap.put("SESSION_TOKEN", arguments != null ? arguments.getString("token") : null);
            Bundle arguments2 = mVar.getArguments();
            linkedHashMap.put("CLIENT_ID", arguments2 != null ? arguments2.getString("clientId") : null);
            ((com.disney.wdpro.commons.f) mVar).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X2(m mVar, Boolean bool) {
        if (bool != null) {
            b bVar = mVar.onPaymentCheckoutNavigationListener;
            v30.c cVar = null;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar = null;
            }
            boolean zBooleanValue = bool.booleanValue();
            v30.c cVar2 = mVar.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                cVar = cVar2;
            }
            bVar.e(zBooleanValue, cVar.T());
        }
    }

    private final boolean a3(boolean cvvRequired, DisplayCard card) {
        if (!cvvRequired) {
            return false;
        }
        String strX = card.getDetails().x();
        return (strX == null || strX.length() == 0) && card.getDetails().e() != g30.a.DVIC;
    }

    private final void b3() {
        b bVar = this.onPaymentCheckoutNavigationListener;
        b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar = null;
        }
        bVar.b("Payment Details");
        b bVar3 = this.onPaymentCheckoutNavigationListener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
        } else {
            bVar2 = bVar3;
        }
        bVar2.E();
    }

    private final void c3() {
        List listSortedWith;
        v30.c cVar = this.viewModel;
        b bVar = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        List<DisplayCard> listZ0 = cVar.z0();
        v30.c cVar2 = this.viewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar2 = null;
        }
        List<DisplayCard> listL0 = cVar2.l0();
        v30.c cVar3 = this.viewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar3 = null;
        }
        List list = (List) cVar3.h0().getValue();
        List listListOf = CollectionsKt.listOf((list == null || (listSortedWith = CollectionsKt.sortedWith(list, new t30.i(false, 1, null))) == null) ? null : (DisplayCard) CollectionsKt.firstOrNull(listSortedWith));
        List<DisplayCard> list2 = listZ0;
        List<DisplayCard> list3 = listListOf;
        List listPlus = CollectionsKt.plus(CollectionsKt.plus(list2, listL0), list3);
        boolean zIsEmpty = listL0.isEmpty();
        boolean z = zIsEmpty && listZ0.isEmpty() && !listListOf.isEmpty();
        np.q qVar = get_binding();
        if (qVar != null) {
            if (listPlus.isEmpty()) {
                t30.e.INSTANCE.Y();
                if (this.isLoggedInUser) {
                    v30.c cVar4 = this.viewModel;
                    if (cVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar4 = null;
                    }
                    List list4 = (List) cVar4.I0().getValue();
                    if (list4 != null && (!list4.isEmpty())) {
                        b bVar2 = this.onPaymentCheckoutNavigationListener;
                        if (bVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                        } else {
                            bVar = bVar2;
                        }
                        bVar.n();
                        return;
                    }
                }
                b bVar3 = this.onPaymentCheckoutNavigationListener;
                if (bVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    bVar = bVar3;
                }
                bVar.h0();
                return;
            }
            qVar.creditCardReviewContainer.removeAllViews();
            Iterator<T> it = listZ0.iterator();
            while (it.hasNext()) {
                qVar.creditCardReviewContainer.addView(J2((DisplayCard) it.next()));
            }
            if (!zIsEmpty) {
                qVar.creditCardReviewContainer.addView(H2(listL0));
            }
            boolean z2 = false;
            for (DisplayCard displayCard : list3) {
                if (displayCard != null) {
                    if (t30.d.v(displayCard)) {
                        z2 = true;
                    }
                    if (!(t30.k.b(Double.valueOf(displayCard.getAppliedAmount())) || zIsEmpty) || t30.e.INSTANCE.x().l()) {
                        qVar.creditCardReviewContainer.addView(E2(displayCard, !list2.isEmpty(), false));
                    } else if (zIsEmpty) {
                        qVar.creditCardReviewContainer.addView(E2(displayCard, !list2.isEmpty(), z));
                    }
                }
            }
            qVar.creditCardReviewSlideRightButton.setOnClickListener(new View.OnClickListener() { // from class: p30.v7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.m.d3(this.a, view);
                }
            });
            RelativeLayout relativeLayout = qVar.creditCardReviewLayout;
            qVar.paymentSectionTitle.setText(f0.f(this, "payment_payment_section_title"));
            qVar.paymentSectionTitle.setContentDescription(f0.f(this, "payment_edit_pay_method"));
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: p30.w7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.m.e3(this.a, view);
                }
            });
            relativeLayout.setVisibility(0);
            b bVar4 = this.onPaymentCheckoutNavigationListener;
            if (bVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                bVar4 = null;
            }
            bVar4.c(true);
            if (z2) {
                b bVar5 = this.onPaymentCheckoutNavigationListener;
                if (bVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
                } else {
                    bVar = bVar5;
                }
                bVar.a(n30.c.CheckoutReviewExpired, MapsKt.emptyMap());
                return;
            }
            b bVar6 = this.onPaymentCheckoutNavigationListener;
            if (bVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            } else {
                bVar = bVar6;
            }
            bVar.a(n30.c.CheckoutReview, MapsKt.emptyMap());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d3(m mVar, View view) {
        mVar.g3();
        b bVar = mVar.onPaymentCheckoutNavigationListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
            bVar = null;
        }
        bVar.a(n30.c.EditPayment, MapsKt.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e3(m mVar, View view) {
        mVar.f3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g3() {
        t30.e.INSTANCE.Y();
        v30.c cVar = this.viewModel;
        b bVar = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (!cVar.v1()) {
            h3(n30.b.UnReview);
            return;
        }
        b bVar2 = this.onPaymentCheckoutNavigationListener;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentCheckoutNavigationListener");
        } else {
            bVar = bVar2;
        }
        bVar.u();
    }

    public final v30.d M2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void Y2(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        v30.c cVar = this.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        cVar.j1();
        i3(displayCard);
    }

    public final void Z2(n30.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.currentState = bVar;
    }

    public final void f3() {
        g3();
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final void h3(n30.b newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.currentState = newState;
        if (getView() != null) {
            N2();
        }
    }

    public final void i3(DisplayCard displayCard) {
        v30.c cVar;
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        this.currentState = n30.b.UnReview;
        g30.b issuer = displayCard.getIssuer();
        int i = issuer == null ? -1 : c.$EnumSwitchMapping$0[issuer.ordinal()];
        v30.c cVar2 = null;
        if (i == 1) {
            v30.c cVar3 = this.viewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                cVar2 = cVar3;
            }
            cVar2.N(displayCard);
            return;
        }
        if (i == 2) {
            v30.c cVar4 = this.viewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                cVar2 = cVar4;
            }
            cVar2.N(displayCard);
            return;
        }
        v30.c cVar5 = this.viewModel;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        } else {
            cVar = cVar5;
        }
        v30.c.L(cVar, displayCard, false, false, 6, null);
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 626) {
            if (data != null) {
                Serializable serializableExtra = data.getSerializableExtra("paymentCard");
                Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.model.DisplayCard");
                i3((DisplayCard) serializableExtra);
                return;
            }
            return;
        }
        if (requestCode == 2319 && data != null) {
            Serializable serializableExtra2 = data.getSerializableExtra("paymentCard");
            Intrinsics.checkNotNull(serializableExtra2, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.model.DisplayCard");
            i3((DisplayCard) serializableExtra2);
        }
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        b parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof b) {
                this.onPaymentCheckoutNavigationListener = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement onPaymentCheckoutNavigationListener");
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        v30.c cVar;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        M2();
        v30.c cVar2 = (v30.c) v1.d(rVarRequireActivity, (u1.c) null).a(v30.c.class);
        this.viewModel = cVar2;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        } else {
            cVar = cVar2;
        }
        Bundle arguments = getArguments();
        String str = (arguments == null || (string5 = arguments.getString("token")) == null) ? "" : string5;
        Bundle arguments2 = getArguments();
        String str2 = (arguments2 == null || (string4 = arguments2.getString("clientId")) == null) ? "" : string4;
        Bundle arguments3 = getArguments();
        String str3 = (arguments3 == null || (string3 = arguments3.getString("authToken")) == null) ? "" : string3;
        Bundle arguments4 = getArguments();
        String str4 = (arguments4 == null || (string2 = arguments4.getString("hmacToken")) == null) ? "" : string2;
        Bundle arguments5 = getArguments();
        if (arguments5 == null || (string = arguments5.getString("hmacVersion")) == null) {
            string = "1";
        }
        cVar.c1(str, str2, str3, str4, string);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Loader loader;
        Loader loader2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = np.q.c(inflater, container, false);
        np.q qVar = get_binding();
        v30.c cVar = null;
        LinearLayout linearLayoutB = qVar != null ? qVar.b() : null;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.isNestedFlow = arguments.getBoolean("displayAsNested");
            boolean z = arguments.getBoolean("useLoader");
            if (z) {
                np.q qVar2 = get_binding();
                if (qVar2 != null && (loader2 = qVar2.loadingCardSpinner) != null) {
                    loader2.setVisibility(0);
                }
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                np.q qVar3 = get_binding();
                if (qVar3 != null && (loader = qVar3.loadingCardSpinner) != null) {
                    loader.setVisibility(4);
                }
            }
        }
        v30.c cVar2 = this.viewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar2 = null;
        }
        cVar2.x0().observe(getViewLifecycleOwner(), new z(new Function1() { // from class: p30.j7
            public final Object invoke(Object obj) {
                return com.disney.wdpro.paymentsui.fragments.m.Q2(this.a, (com.disney.wdpro.payments.models.m) obj);
            }
        }));
        v30.c cVar3 = this.viewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar3 = null;
        }
        cVar3.w0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.o7
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.m.R2(this.a, (Throwable) obj);
            }
        });
        t30.e.INSTANCE.n0(4);
        v30.c cVar4 = this.viewModel;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar4 = null;
        }
        cVar4.A0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.p7
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.m.S2(this.a, (com.disney.wdpro.payments.models.n) obj);
            }
        });
        v30.c cVar5 = this.viewModel;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar5 = null;
        }
        cVar5.q0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.q7
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.m.T2(this.a, (Double) obj);
            }
        });
        v30.c cVar6 = this.viewModel;
        if (cVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar6 = null;
        }
        cVar6.h0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.r7
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.m.U2(this.a, (List) obj);
            }
        });
        v30.c cVar7 = this.viewModel;
        if (cVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar7 = null;
        }
        cVar7.i0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.s7
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.m.V2(this.a, (List) obj);
            }
        });
        v30.c cVar8 = this.viewModel;
        if (cVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar8 = null;
        }
        cVar8.B0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.t7
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.m.W2(this.a, (Throwable) obj);
            }
        });
        v30.c cVar9 = this.viewModel;
        if (cVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            cVar = cVar9;
        }
        cVar.y0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.u7
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.m.X2(this.a, (Boolean) obj);
            }
        });
        return linearLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public void onPause() {
        super.onPause();
        v80.s sVar = this.keyboardUtil;
        if (sVar != null) {
            if (sVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyboardUtil");
                sVar = null;
            }
            sVar.j();
        }
    }

    public void onResume() {
        super.onResume();
        v80.s sVar = this.keyboardUtil;
        if (sVar != null) {
            if (sVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyboardUtil");
                sVar = null;
            }
            sVar.f();
        }
    }
}
