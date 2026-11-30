package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.support.widget.Loader;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import r30.BasicCardDetails;
import r30.DisplayCard;
import t30.f0;
import t30.g0;
import t30.x;
import t30.z;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 B2\u00020\u0001:\u0002CDB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00102R\u0016\u00104\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\"\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u0004\u0018\u00010$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\"\u0010<\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006E"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/p;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Lr30/b;", "card", "", "C2", "(Lr30/b;)V", "", "cards", "A2", "(Ljava/util/List;)V", "Lcom/disney/wdpro/payments/models/n;", "session", "z2", "(Lcom/disney/wdpro/payments/models/n;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lnp/o;", "_binding", "Lnp/o;", "Ln30/a;", "displayStyle", "Ln30/a;", "Lv30/c;", "viewModel", "Lv30/c;", "Lcom/disney/wdpro/paymentsui/fragments/p$b;", "onPaymentOneClickListener", "Lcom/disney/wdpro/paymentsui/fragments/p$b;", "", "canModifyPrice", "Z", "wasCreditDeclined", "isNestedFlow", "", "analyticsContextMap", "Ljava/util/Map;", "x2", "()Lnp/o;", "binding", "Lv30/d;", "viewModelFactory", "Lv30/d;", "y2", "()Lv30/d;", "setViewModelFactory", "(Lv30/d;)V", "Companion", "b", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nPaymentOneClickFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaymentOneClickFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,376:1\n1#2:377\n1869#3,2:378\n*S KotlinDebug\n*F\n+ 1 PaymentOneClickFragment.kt\ncom/disney/wdpro/paymentsui/fragments/PaymentOneClickFragment\n*L\n264#1:378,2\n*E\n"})
public final class p extends com.disney.wdpro.commons.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private np.o _binding;
    private boolean canModifyPrice;
    private boolean isNestedFlow;
    private b onPaymentOneClickListener;
    private v30.c viewModel;
    private boolean wasCreditDeclined;
    private n30.a displayStyle = n30.a.HYPERION;
    private Map<String, String> analyticsContextMap = new LinkedHashMap();

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.p$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/p$a;", "", "<init>", "()V", "", "sessionToken", "paymentClient", "authToken", "hmac", "", "useLoader", "displayAsNested", "Ln30/a;", "displayStyle", "hmacVersion", "Lcom/disney/wdpro/paymentsui/fragments/p;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLn30/a;Ljava/lang/String;)Lcom/disney/wdpro/paymentsui/fragments/p;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        public final p a(String sessionToken, String paymentClient, String authToken, String hmac, boolean useLoader, boolean displayAsNested, n30.a displayStyle, String hmacVersion) {
            Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
            Intrinsics.checkNotNullParameter(paymentClient, "paymentClient");
            Intrinsics.checkNotNullParameter(authToken, "authToken");
            Intrinsics.checkNotNullParameter(hmac, "hmac");
            Intrinsics.checkNotNullParameter(displayStyle, "displayStyle");
            Intrinsics.checkNotNullParameter(hmacVersion, "hmacVersion");
            p pVar = new p();
            Bundle bundle = new Bundle();
            bundle.putString("token", sessionToken);
            bundle.putString("clientId", paymentClient);
            bundle.putString("authToken", authToken);
            bundle.putString("hmacToken", hmac);
            bundle.putBoolean("useLoader", useLoader);
            bundle.putBoolean("displayAsNested", displayAsNested);
            bundle.putSerializable("displayStlye", displayStyle);
            bundle.putString("hmacVersion", hmacVersion);
            pVar.setArguments(bundle);
            return pVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 ¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/p$b;", "", "", "ready", "", "Lr30/a;", "cards", "", "e", "(ZLjava/util/List;)V", "g", "(Z)V", "loaded", "", "error", "f", "(ZLjava/lang/Throwable;)V", "processed", "Lcom/disney/wdpro/payments/models/m;", "canRetry", "d", "(ZLcom/disney/wdpro/payments/models/m;Ljava/lang/Throwable;Z)V", "Ln30/c;", "event", "", "", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "Lr30/b;", "card", "v", "(Lr30/b;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
        static /* synthetic */ void d0(b bVar, boolean z, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSessionLoaded");
            }
            if ((i & 2) != 0) {
                th = null;
            }
            bVar.f(z, th);
        }

        default void a(n30.c event, Map<String, String> contextMap) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        }

        void d(boolean processed, com.disney.wdpro.payments.models.m cards, Throwable error, boolean canRetry);

        void e(boolean ready, List<BasicCardDetails> cards);

        void f(boolean loaded, Throwable error);

        void g(boolean ready);

        void v(DisplayCard card);
    }

    private final void A2(List<DisplayCard> cards) {
        Button button;
        Button button2;
        Button button3;
        v30.c cVar = null;
        if (cards != null && !cards.isEmpty()) {
            for (final DisplayCard displayCard : cards) {
                if (displayCard.getIssuer() != null) {
                    t30.e.INSTANCE.p();
                }
                np.o oVar = get_binding();
                if (oVar != null && (button3 = oVar.paymentOneClickBtn) != null) {
                    button3.setContentDescription(f0.g(this, "payment_purchase_with_visa", String.valueOf(displayCard.getDetails().n()), String.valueOf(StringsKt.replace$default(displayCard.getDisplayNumber(), "*", "", false, 4, (Object) null))));
                }
                np.o oVar2 = get_binding();
                if (oVar2 != null && (button2 = oVar2.paymentOneClickBtn) != null) {
                    button2.setText(f0.f(this, "payment_purchase"));
                }
                np.o oVar3 = get_binding();
                if (oVar3 != null && (button = oVar3.paymentOneClickBtn) != null) {
                    button.setOnClickListener(new View.OnClickListener() { // from class: p30.o8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            com.disney.wdpro.paymentsui.fragments.p.B2(this.a, displayCard, view);
                        }
                    });
                }
            }
        }
        v30.c cVar2 = this.viewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            cVar = cVar2;
        }
        cVar.X0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B2(p pVar, DisplayCard displayCard, View view) {
        pVar.C2(displayCard);
    }

    private final void C2(DisplayCard card) {
        b bVar = this.onPaymentOneClickListener;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
            bVar = null;
        }
        bVar.v(card);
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
    public static final Unit D2(p pVar, com.disney.wdpro.payments.models.m mVar) {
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
        Button button;
        if (mVar != null) {
            np.o oVar = pVar.get_binding();
            if (oVar != null && (button = oVar.paymentOneClickBtn) != null) {
                button.setVisibility(8);
            }
            Object obj = mVar.c().get("code");
            boolean zAreEqual = obj != null ? Intrinsics.areEqual(obj, Double.valueOf(1.0d)) : false;
            b bVar6 = null;
            if ((mVar.b() == null || (mapB = mVar.b()) == null || mapB.isEmpty()) && (mVar.d() == null || (mapD = mVar.d()) == null || mapD.isEmpty())) {
                b bVar7 = pVar.onPaymentOneClickListener;
                if (bVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                    bVar7 = null;
                }
                bVar7.d(true, mVar, null, !zAreEqual);
                Map<String, String> map = pVar.analyticsContextMap;
                v30.c cVar7 = pVar.viewModel;
                if (cVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    cVar7 = null;
                }
                int size = cVar7.r0().size();
                b bVar8 = pVar.onPaymentOneClickListener;
                if (bVar8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                } else {
                    bVar6 = bVar8;
                }
                g0.F(map, size, bVar6);
            } else {
                if (mVar.b() != null) {
                    Map<String, com.disney.wdpro.payments.models.b> mapB2 = mVar.b();
                    Intrinsics.checkNotNullExpressionValue(mapB2, "getDeclined(...)");
                    if (mapB2.isEmpty()) {
                        if (mVar.d() != null) {
                            mapD2 = mVar.d();
                            Intrinsics.checkNotNullExpressionValue(mapD2, "getFailed(...)");
                            if (!mapD2.isEmpty()) {
                                errorB2 = x.b(new r30.c(null, null, 3, null), mVar, null);
                                if (errorB2 == null) {
                                    r30.c cVar8 = new r30.c(null, null, 3, null);
                                    Context context = pVar.getContext();
                                    cVar6 = pVar.viewModel;
                                    if (cVar6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                        cVar6 = null;
                                    }
                                    errorB2 = x.a(cVar8, context, mVar, cVar6.r0(), null);
                                }
                                Map<String, String> map2 = pVar.analyticsContextMap;
                                bVar4 = pVar.onPaymentOneClickListener;
                                if (bVar4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                                    bVar4 = null;
                                }
                                if (errorB2 != null) {
                                    message2 = errorB2.getMessage();
                                } else {
                                    message2 = null;
                                }
                                cVar4 = pVar.viewModel;
                                if (cVar4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    cVar4 = null;
                                }
                                int size2 = cVar4.r0().size();
                                cVar5 = pVar.viewModel;
                                if (cVar5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    cVar5 = null;
                                }
                                String strU0 = cVar5.u0(zAreEqual, pVar.wasCreditDeclined);
                                g0.L(map2, bVar4, message2, size2, strU0 != null ? strU0 : "500");
                                bVar5 = pVar.onPaymentOneClickListener;
                                if (bVar5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                                } else {
                                    bVar6 = bVar5;
                                }
                                bVar6.d(false, mVar, errorB2, !zAreEqual);
                            }
                        }
                        if (!zAreEqual && mVar.c() != null) {
                            pVar.canModifyPrice = false;
                            bVar3 = pVar.onPaymentOneClickListener;
                            if (bVar3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                                bVar3 = null;
                            }
                            bVar3.g(false);
                        }
                        errorB = x.b(new r30.c(null, null, 3, null), mVar, null);
                        if (errorB == null) {
                            r30.c cVar9 = new r30.c(null, null, 3, null);
                            Context context2 = pVar.getContext();
                            cVar3 = pVar.viewModel;
                            if (cVar3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar3 = null;
                            }
                            errorB = x.a(cVar9, context2, mVar, cVar3.r0(), null);
                        }
                        Map<String, String> map3 = pVar.analyticsContextMap;
                        bVar = pVar.onPaymentOneClickListener;
                        if (bVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                            bVar = null;
                        }
                        if (errorB != null) {
                            message = errorB.getMessage();
                        } else {
                            message = null;
                        }
                        cVar = pVar.viewModel;
                        if (cVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar = null;
                        }
                        int size3 = cVar.r0().size();
                        cVar2 = pVar.viewModel;
                        if (cVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar2 = null;
                        }
                        String strU1 = cVar2.u0(zAreEqual, pVar.wasCreditDeclined);
                        g0.L(map3, bVar, message, size3, strU1 != null ? strU1 : "500");
                        bVar2 = pVar.onPaymentOneClickListener;
                        if (bVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                        } else {
                            bVar6 = bVar2;
                        }
                        bVar6.d(false, mVar, errorB, !zAreEqual);
                    } else {
                        errorB2 = x.b(new r30.c(null, null, 3, null), mVar, null);
                        if (errorB2 == null) {
                            r30.c cVar10 = new r30.c(null, null, 3, null);
                            Context context3 = pVar.getContext();
                            cVar6 = pVar.viewModel;
                            if (cVar6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar6 = null;
                            }
                            errorB2 = x.a(cVar10, context3, mVar, cVar6.r0(), null);
                        }
                        Map<String, String> map4 = pVar.analyticsContextMap;
                        bVar4 = pVar.onPaymentOneClickListener;
                        if (bVar4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                            bVar4 = null;
                        }
                        if (errorB2 != null) {
                            message2 = errorB2.getMessage();
                        } else {
                            message2 = null;
                        }
                        cVar4 = pVar.viewModel;
                        if (cVar4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar4 = null;
                        }
                        int size4 = cVar4.r0().size();
                        cVar5 = pVar.viewModel;
                        if (cVar5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar5 = null;
                        }
                        String strU2 = cVar5.u0(zAreEqual, pVar.wasCreditDeclined);
                        g0.L(map4, bVar4, message2, size4, strU2 != null ? strU2 : "500");
                        bVar5 = pVar.onPaymentOneClickListener;
                        if (bVar5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                        } else {
                            bVar6 = bVar5;
                        }
                        bVar6.d(false, mVar, errorB2, !zAreEqual);
                    }
                } else {
                    if (mVar.d() != null) {
                        mapD2 = mVar.d();
                        Intrinsics.checkNotNullExpressionValue(mapD2, "getFailed(...)");
                        if (!mapD2.isEmpty()) {
                            errorB2 = x.b(new r30.c(null, null, 3, null), mVar, null);
                            if (errorB2 == null) {
                                r30.c cVar11 = new r30.c(null, null, 3, null);
                                Context context4 = pVar.getContext();
                                cVar6 = pVar.viewModel;
                                if (cVar6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                    cVar6 = null;
                                }
                                errorB2 = x.a(cVar11, context4, mVar, cVar6.r0(), null);
                            }
                            Map<String, String> map5 = pVar.analyticsContextMap;
                            bVar4 = pVar.onPaymentOneClickListener;
                            if (bVar4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                                bVar4 = null;
                            }
                            if (errorB2 != null) {
                                message2 = errorB2.getMessage();
                            } else {
                                message2 = null;
                            }
                            cVar4 = pVar.viewModel;
                            if (cVar4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar4 = null;
                            }
                            int size5 = cVar4.r0().size();
                            cVar5 = pVar.viewModel;
                            if (cVar5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                cVar5 = null;
                            }
                            String strU3 = cVar5.u0(zAreEqual, pVar.wasCreditDeclined);
                            g0.L(map5, bVar4, message2, size5, strU3 != null ? strU3 : "500");
                            bVar5 = pVar.onPaymentOneClickListener;
                            if (bVar5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                            } else {
                                bVar6 = bVar5;
                            }
                            bVar6.d(false, mVar, errorB2, !zAreEqual);
                        }
                    }
                    if (!zAreEqual) {
                        pVar.canModifyPrice = false;
                        bVar3 = pVar.onPaymentOneClickListener;
                        if (bVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                            bVar3 = null;
                        }
                        bVar3.g(false);
                    }
                    errorB = x.b(new r30.c(null, null, 3, null), mVar, null);
                    if (errorB == null) {
                        r30.c cVar12 = new r30.c(null, null, 3, null);
                        Context context5 = pVar.getContext();
                        cVar3 = pVar.viewModel;
                        if (cVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            cVar3 = null;
                        }
                        errorB = x.a(cVar12, context5, mVar, cVar3.r0(), null);
                    }
                    Map<String, String> map6 = pVar.analyticsContextMap;
                    bVar = pVar.onPaymentOneClickListener;
                    if (bVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                        bVar = null;
                    }
                    if (errorB != null) {
                        message = errorB.getMessage();
                    } else {
                        message = null;
                    }
                    cVar = pVar.viewModel;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar = null;
                    }
                    int size6 = cVar.r0().size();
                    cVar2 = pVar.viewModel;
                    if (cVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        cVar2 = null;
                    }
                    String strU4 = cVar2.u0(zAreEqual, pVar.wasCreditDeclined);
                    g0.L(map6, bVar, message, size6, strU4 != null ? strU4 : "500");
                    bVar2 = pVar.onPaymentOneClickListener;
                    if (bVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                    } else {
                        bVar6 = bVar2;
                    }
                    bVar6.d(false, mVar, errorB, !zAreEqual);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E2(p pVar, Throwable th) {
        if (th != null) {
            v30.c cVar = pVar.viewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            }
            cVar.r1(true);
            pVar.canModifyPrice = false;
            b bVar = pVar.onPaymentOneClickListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                bVar = null;
            }
            bVar.g(false);
            Map<String, String> map = pVar.analyticsContextMap;
            b bVar2 = pVar.onPaymentOneClickListener;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                bVar2 = null;
            }
            Error error = new Error();
            Context context = pVar.getContext();
            com.disney.wdpro.payments.models.m mVar = (com.disney.wdpro.payments.models.m) new r0().getValue();
            v30.c cVar2 = pVar.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar2 = null;
            }
            Error errorA = x.a(error, context, mVar, cVar2.r0(), th);
            String message = errorA != null ? errorA.getMessage() : null;
            v30.c cVar3 = pVar.viewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar3 = null;
            }
            int size = cVar3.r0().size();
            v30.c cVar4 = pVar.viewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar4 = null;
            }
            g0.L(map, bVar2, message, size, cVar4.getErrorCodeFromBackend());
            b bVar3 = pVar.onPaymentOneClickListener;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                bVar3 = null;
            }
            Error error2 = new Error();
            Context context2 = pVar.getContext();
            com.disney.wdpro.payments.models.m mVar2 = (com.disney.wdpro.payments.models.m) new r0().getValue();
            v30.c cVar5 = pVar.viewModel;
            if (cVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar5 = null;
            }
            bVar3.d(false, null, x.a(error2, context2, mVar2, cVar5.r0(), th), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F2(p pVar, com.disney.wdpro.payments.models.n nVar) {
        v30.c cVar = pVar.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (cVar.getSessionLoaded()) {
            Intrinsics.checkNotNull(nVar);
            pVar.z2(nVar);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Bundle arguments = pVar.getArguments();
        linkedHashMap.put("SESSION_TOKEN", arguments != null ? arguments.getString("token") : null);
        Bundle arguments2 = pVar.getArguments();
        linkedHashMap.put("CLIENT_ID", arguments2 != null ? arguments2.getString("clientId") : null);
        ((com.disney.wdpro.commons.f) pVar).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G2(p pVar, List list) {
        v30.c cVar = pVar.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (cVar.getSessionLoaded()) {
            pVar.A2(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H2(p pVar, Throwable th) {
        Loader loader;
        if (th != null) {
            LogInstrumentation.e("Payment Loading", "Error setting up the payment sheet", th);
            np.o oVar = pVar.get_binding();
            if (oVar != null && (loader = oVar.loadingCardSpinner) != null) {
                loader.setVisibility(8);
            }
            b bVar = pVar.onPaymentOneClickListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                bVar = null;
            }
            bVar.f(false, th);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Bundle arguments = pVar.getArguments();
            linkedHashMap.put("SESSION_TOKEN", arguments != null ? arguments.getString("token") : null);
            Bundle arguments2 = pVar.getArguments();
            linkedHashMap.put("CLIENT_ID", arguments2 != null ? arguments2.getString("clientId") : null);
            ((com.disney.wdpro.commons.f) pVar).crashHelper.recordCustomEvent("Failed to Initialize", "getSession failure", linkedHashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I2(p pVar, Boolean bool) {
        if (bool != null) {
            b bVar = pVar.onPaymentOneClickListener;
            v30.c cVar = null;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                bVar = null;
            }
            boolean zBooleanValue = bool.booleanValue();
            v30.c cVar2 = pVar.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                cVar = cVar2;
            }
            bVar.e(zBooleanValue, cVar.T());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J2(p pVar, List list) {
        v30.c cVar = pVar.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        if (cVar.getSessionLoaded()) {
            pVar.A2(list);
        }
    }

    /* JADX INFO: renamed from: x2, reason: from getter */
    private final np.o get_binding() {
        return this._binding;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
    private final void z2(com.disney.wdpro.payments.models.n session) {
        np.o oVar;
        b bVar;
        Button button;
        Loader loader;
        LinkedHashMap<String, Integer> linkedHashMapI;
        Integer num;
        com.disney.wdpro.payments.models.h hVarD = session.d();
        int iIntValue = (hVarD == null || (linkedHashMapI = hVarD.i()) == null || (num = linkedHashMapI.get("CREDIT_CARD")) == null) ? 0 : num.intValue();
        b bVar2 = null;
        if (!t30.e.INSTANCE.x().o() || iIntValue <= 0) {
            oVar = get_binding();
            if (oVar != null && (button = oVar.paymentOneClickBtn) != null) {
                button.setVisibility(8);
            }
            bVar = this.onPaymentOneClickListener;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
            } else {
                bVar2 = bVar;
            }
            bVar2.f(false, new Throwable("OneClick Not Available for this session"));
        } else {
            List<com.disney.wdpro.payments.models.d> listB = session.d().b();
            if ((listB != null ? listB.size() : 0) > 0) {
                b bVar3 = this.onPaymentOneClickListener;
                if (bVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                    bVar3 = null;
                }
                b.d0(bVar3, true, null, 2, null);
                this.canModifyPrice = true;
                b bVar4 = this.onPaymentOneClickListener;
                if (bVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                    bVar4 = null;
                }
                bVar4.g(this.canModifyPrice);
                Map<String, String> map = this.analyticsContextMap;
                b bVar5 = this.onPaymentOneClickListener;
                if (bVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                } else {
                    bVar2 = bVar5;
                }
                g0.B(map, bVar2);
            } else {
                oVar = get_binding();
                if (oVar != null) {
                    button.setVisibility(8);
                }
                bVar = this.onPaymentOneClickListener;
                if (bVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("onPaymentOneClickListener");
                } else {
                    bVar2 = bVar;
                }
                bVar2.f(false, new Throwable("OneClick Not Available for this session"));
            }
        }
        np.o oVar2 = get_binding();
        if (oVar2 == null || (loader = oVar2.loadingCardSpinner) == null) {
            return;
        }
        loader.setVisibility(8);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        b parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof b) {
                this.onPaymentOneClickListener = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement OnPaymentOneClickListener");
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        v30.c cVar;
        super.onCreate(savedInstanceState);
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        y2();
        this.viewModel = (v30.c) v1.d(rVarRequireActivity, (u1.c) null).a(v30.c.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            v30.c cVar2 = this.viewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar2 = null;
            }
            cVar2.p1(true);
            v30.c cVar3 = this.viewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            } else {
                cVar = cVar3;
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
            cVar.c1(str, str2, str3, str4, string5);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Loader loader;
        Loader loader2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        v30.c cVar = null;
        Serializable serializable = arguments != null ? arguments.getSerializable("displayStlye") : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.constants.PaymentDisplayType");
        this.displayStyle = (n30.a) serializable;
        this._binding = np.o.c(inflater, container, false);
        np.o oVar = get_binding();
        LinearLayout linearLayoutB = oVar != null ? oVar.b() : null;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            this.isNestedFlow = arguments2.getBoolean("displayAsNested");
            boolean z = arguments2.getBoolean("useLoader");
            if (z) {
                np.o oVar2 = get_binding();
                if (oVar2 != null && (loader2 = oVar2.loadingCardSpinner) != null) {
                    loader2.setVisibility(0);
                }
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                np.o oVar3 = get_binding();
                if (oVar3 != null && (loader = oVar3.loadingCardSpinner) != null) {
                    loader.setVisibility(4);
                }
            }
        }
        v30.c cVar2 = this.viewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar2 = null;
        }
        cVar2.x0().observe(getViewLifecycleOwner(), new z(new Function1() { // from class: p30.h8
            public final Object invoke(Object obj) {
                return com.disney.wdpro.paymentsui.fragments.p.D2(this.a, (com.disney.wdpro.payments.models.m) obj);
            }
        }));
        v30.c cVar3 = this.viewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar3 = null;
        }
        cVar3.w0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.i8
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.p.E2(this.a, (Throwable) obj);
            }
        });
        t30.e.INSTANCE.n0(4);
        v30.c cVar4 = this.viewModel;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar4 = null;
        }
        cVar4.A0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.j8
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.p.F2(this.a, (com.disney.wdpro.payments.models.n) obj);
            }
        });
        v30.c cVar5 = this.viewModel;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar5 = null;
        }
        cVar5.h0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.k8
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.p.G2(this.a, (List) obj);
            }
        });
        v30.c cVar6 = this.viewModel;
        if (cVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar6 = null;
        }
        cVar6.B0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.l8
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.p.H2(this.a, (Throwable) obj);
            }
        });
        v30.c cVar7 = this.viewModel;
        if (cVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar7 = null;
        }
        cVar7.y0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.m8
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.p.I2(this.a, (Boolean) obj);
            }
        });
        v30.c cVar8 = this.viewModel;
        if (cVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            cVar = cVar8;
        }
        cVar.h0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.n8
            public final void onChanged(Object obj) {
                com.disney.wdpro.paymentsui.fragments.p.J2(this.a, (List) obj);
            }
        });
        return linearLayoutB;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final v30.d y2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }
}
