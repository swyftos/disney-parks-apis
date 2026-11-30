package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.method.PasswordTransformationMethod;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.paymentsui.view.StoredValueTileView;
import com.disney.wdpro.paymentsui.view.input.ShopDisneyContentAwareTextField;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import r30.DisplayCard;
import t30.f0;
import t30.g0;
import t30.v;
import t30.w;
import t30.y;
import t30.z;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0081\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\b\u0005*\u0001=\u0018\u00002\u00020\u00012\u00020\u0002:\u0001@B/\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\r2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010+R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00107\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u00109R\u0016\u0010;\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010>\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/e;", "Lcom/disney/wdpro/paymentsui/fragments/i;", "", "", "displaySecCode", "", "iconUrl", "Lr30/b;", "cardToEdit", "Lcom/disney/wdpro/paymentsui/fragments/i$a;", "flow", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lr30/b;Lcom/disney/wdpro/paymentsui/fragments/i$a;)V", "", "h3", "()V", "B3", "message", "A3", "(Ljava/lang/String;)V", "y3", "x3", "z3", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lr30/b;", "Lcom/disney/wdpro/paymentsui/fragments/i$a;", "Lcom/disney/wdpro/paymentsui/fragments/e$a;", "giftCardEventListener", "Lcom/disney/wdpro/paymentsui/fragments/e$a;", "Lv30/b;", "viewModel", "Lv30/b;", "Lv30/c;", "paymentViewModel", "Lv30/c;", "Lnp/j;", "currentView", "Lnp/j;", "Ljava/lang/String;", "", "originalAmountOnCard", "D", "com/disney/wdpro/paymentsui/fragments/e$c", "storedValueSummaryViewListener", "Lcom/disney/wdpro/paymentsui/fragments/e$c;", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nAddEditGiftCardCompactFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddEditGiftCardCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddEditGiftCardCompactFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,602:1\n1#2:603\n*E\n"})
public final class e extends i {
    private final DisplayCard cardToEdit;
    private np.j currentView;
    private final i.a flow;
    private a giftCardEventListener;
    private String iconUrl;
    private double originalAmountOnCard;
    private v30.c paymentViewModel;
    private final c storedValueSummaryViewListener;
    private v30.b viewModel;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/e$a;", "Lt30/v;", "Lr30/b;", "card", "", "h", "(Lr30/b;)V", "p", "", "title", "b", "(Ljava/lang/String;)V", "navigateBack", "()V", "", "loading", "i", "(Z)V", "Ln30/c;", "event", "", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a extends v {
        void a(n30.c event, Map<String, String> contextMap);

        void b(String title);

        void h(DisplayCard card);

        default void i(boolean loading) {
        }

        void navigateBack();

        void p(DisplayCard card);
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[i.a.values().length];
            try {
                iArr[i.a.EDIT_FROM_PAYMENT_DETAILS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i.a.EDIT_FROM_WALLET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[i.a.ADD_NEW_CARD_TO_ORDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[i.a.ADD_SAVED_CARD_TO_ORDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/paymentsui/fragments/e$c", "Lcom/disney/wdpro/paymentsui/view/StoredValueTileView$a;", "Lr30/b;", "card", "", "b", "(Lr30/b;)V", "a", "", "message", "c", "(Lr30/b;Ljava/lang/String;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class c implements StoredValueTileView.a {
        c() {
        }

        @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.a
        public void a(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            v30.c cVar = e.this.paymentViewModel;
            v30.b bVar = null;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar = null;
            }
            v30.c.E1(cVar, card, false, 2, null);
            v30.b bVar2 = e.this.viewModel;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                bVar = bVar2;
            }
            bVar.o0();
            e.this.h3();
        }

        @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.a
        public void b(DisplayCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            v30.b bVar = e.this.viewModel;
            a aVar = null;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar = null;
            }
            bVar.m0(true);
            a aVar2 = e.this.giftCardEventListener;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            } else {
                aVar = aVar2;
            }
            aVar.h(card);
        }

        @Override // com.disney.wdpro.paymentsui.view.StoredValueTileView.a
        public void c(DisplayCard card, String message) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(message, "message");
            e.this.A3(message);
            v30.b bVar = e.this.viewModel;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar = null;
            }
            bVar.G();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Boolean bool, String str, DisplayCard displayCard, i.a aVar) {
        super(bool);
        Intrinsics.checkNotNullParameter(str, "iconUrl");
        Intrinsics.checkNotNullParameter(aVar, "flow");
        this.cardToEdit = displayCard;
        this.flow = aVar;
        this.iconUrl = str;
        this.storedValueSummaryViewListener = new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A3(String message) {
        TextView textView;
        TextView textView2;
        np.j jVar = this.currentView;
        if (jVar != null && (textView2 = jVar.appliedBalanceStatusButton) != null) {
            textView2.setVisibility(8);
        }
        v30.c cVar = this.paymentViewModel;
        v30.c cVar2 = null;
        v30.b bVar = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        cVar.Q();
        v30.c cVar3 = this.paymentViewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar3 = null;
        }
        Double d = (Double) cVar3.h1().getValue();
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = d != null ? d.doubleValue() : 0.0d;
        v30.b bVar2 = this.viewModel;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar2 = null;
        }
        DisplayCard displayCard = (DisplayCard) bVar2.H().getValue();
        if (dDoubleValue2 > (displayCard != null ? displayCard.getBalance() : 0.0d)) {
            v30.b bVar3 = this.viewModel;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                bVar = bVar3;
            }
            DisplayCard displayCard2 = (DisplayCard) bVar.H().getValue();
            if (displayCard2 != null) {
                dDoubleValue = displayCard2.getBalance();
            }
        } else {
            v30.c cVar4 = this.paymentViewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            } else {
                cVar2 = cVar4;
            }
            Double d2 = (Double) cVar2.h1().getValue();
            if (d2 != null) {
                dDoubleValue = d2.doubleValue();
            }
        }
        String strA = f0.a(message, Double.valueOf(dDoubleValue));
        np.j jVar2 = this.currentView;
        if (jVar2 == null || (textView = jVar2.appliedBalanceStatusLabel) == null) {
            return;
        }
        int iIndexOf$default = StringsKt.indexOf$default(strA, "\n", 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            iIndexOf$default = 0;
        }
        textView.setVisibility(0);
        SpannableString spannableString = new SpannableString(strA);
        spannableString.setSpan(new StyleSpan(1), iIndexOf$default, strA.length(), 18);
        textView.setText(spannableString, TextView.BufferType.SPANNABLE);
        textView.setTextColor(textView.getResources().getColor(pm.b.payment_error));
        textView.setVisibility(0);
    }

    private final void B3() {
        TextView textView;
        TextView textView2;
        np.j jVar = this.currentView;
        if (jVar != null && (textView2 = jVar.appliedBalanceStatusButton) != null) {
            textView2.setVisibility(0);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView2.setText(f0.j(contextRequireContext, "payment_remove_credit_card_button", new Object[0]), TextView.BufferType.SPANNABLE);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: p30.b3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.e.C3(this.a, view);
                }
            });
        }
        np.j jVar2 = this.currentView;
        if (jVar2 == null || (textView = jVar2.appliedBalanceStatusLabel) == null) {
            return;
        }
        Context context = textView.getContext();
        textView.setText(context != null ? f0.d(context, "payment_remove_credit_card_label") : null);
        textView.setTextColor(textView.getResources().getColor(pm.b.payment_dark_label));
        textView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C3(e eVar, View view) {
        v30.c cVar = eVar.paymentViewModel;
        v30.b bVar = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        cVar.j1();
        v30.b bVar2 = eVar.viewModel;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            bVar = bVar2;
        }
        bVar.o0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h3() {
        v30.c cVar = this.paymentViewModel;
        v30.b bVar = null;
        v30.c cVar2 = null;
        v30.b bVar2 = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        List<DisplayCard> listT0 = cVar.t0();
        g30.b bVar3 = g30.b.GC;
        if (t30.j.f(listT0, bVar3) == 0) {
            z2();
            return;
        }
        v30.c cVar3 = this.paymentViewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar3 = null;
        }
        if (!t30.k.b((Double) cVar3.h1().getValue())) {
            v30.c cVar4 = this.paymentViewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            } else {
                cVar2 = cVar4;
            }
            J2((Double) cVar2.h1().getValue());
            return;
        }
        v30.c cVar5 = this.paymentViewModel;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar5 = null;
        }
        Collection collection = (Collection) cVar5.h0().getValue();
        if (collection == null || collection.isEmpty() || t30.e.INSTANCE.x().l()) {
            I2(bVar3);
            v30.b bVar4 = this.viewModel;
            if (bVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                bVar = bVar4;
            }
            bVar.o0();
            return;
        }
        B3();
        v30.b bVar5 = this.viewModel;
        if (bVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            bVar2 = bVar5;
        }
        bVar2.G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void i3(final e eVar, np.j jVar, final DisplayCard displayCard) throws NoWhenBranchMatchedException, IOException {
        v30.b bVar = eVar.viewModel;
        v30.b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        if (!bVar.getIsEditMode()) {
            v30.c cVar = eVar.paymentViewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar = null;
            }
            String strO = displayCard.getDetails().o();
            Intrinsics.checkNotNullExpressionValue(strO, "getCardToken(...)");
            if (cVar.O0(strO)) {
                v30.b bVar3 = eVar.viewModel;
                if (bVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    bVar3 = null;
                }
                bVar3.g0(true);
                ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svCardNumberField;
                Context context = eVar.getContext();
                shopDisneyContentAwareTextField.setErrorMessage(context != null ? f0.d(context, "payment_duplicate_error") : null);
                jVar.svCardNumberField.M(true);
                v30.b bVar4 = eVar.viewModel;
                if (bVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    bVar2 = bVar4;
                }
                bVar2.G();
                return;
            }
        }
        v30.b bVar5 = eVar.viewModel;
        if (bVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar5 = null;
        }
        bVar5.g0(false);
        jVar.svCardNumberField.setHelperText(null);
        if (t30.k.b(Double.valueOf(displayCard.getAppliedAmount()))) {
            v30.c cVar2 = eVar.paymentViewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar2 = null;
            }
            Double d = (Double) cVar2.h1().getValue();
            if (d != null) {
                double dDoubleValue = d.doubleValue();
                displayCard.t(dDoubleValue >= displayCard.getBalance() ? displayCard.getBalance() : dDoubleValue);
                if (t30.k.b(Double.valueOf(dDoubleValue))) {
                    a aVar = eVar.giftCardEventListener;
                    if (aVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                        aVar = null;
                    }
                    aVar.a(n30.c.giftcardfullvalue, MapsKt.emptyMap());
                } else {
                    a aVar2 = eVar.giftCardEventListener;
                    if (aVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                        aVar2 = null;
                    }
                    aVar2.a(n30.c.giftcardpartialvalue, MapsKt.emptyMap());
                }
            }
        }
        List<DisplayCard> listListOfNotNull = CollectionsKt.listOfNotNull(displayCard);
        v30.b bVar6 = eVar.viewModel;
        if (bVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar6 = null;
        }
        String strM = bVar6.M();
        c cVar3 = eVar.storedValueSummaryViewListener;
        v30.c cVar4 = eVar.paymentViewModel;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar4 = null;
        }
        eVar.A2(listListOfNotNull, strM, cVar3, true ^ v30.e.c(cVar4));
        if (displayCard.getIsLocked()) {
            a aVar3 = eVar.giftCardEventListener;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                aVar3 = null;
            }
            aVar3.j0(f0.f(eVar, "payment_gift_card_locked_title"), f0.f(eVar, "payment_gift_card_locked_subtitle"), null);
            jVar.removeCardButton.setOnClickListener(new View.OnClickListener() { // from class: p30.c3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.e.j3(this.a, displayCard, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j3(e eVar, DisplayCard displayCard, View view) {
        v30.c cVar = eVar.paymentViewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        Intrinsics.checkNotNull(displayCard);
        cVar.x1(displayCard);
        eVar.x3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k3(e eVar, View view) {
        a aVar = eVar.giftCardEventListener;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            aVar = null;
        }
        aVar.a(n30.c.SaveAddedCard, MapsKt.emptyMap());
        eVar.z3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l3(e eVar, Boolean bool) {
        a aVar = eVar.giftCardEventListener;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            aVar = null;
        }
        Intrinsics.checkNotNull(bool);
        aVar.i(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m3(e eVar, Double d) {
        v30.c cVar = eVar.paymentViewModel;
        v30.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        if (cVar.getSessionLoaded()) {
            v30.c cVar3 = eVar.paymentViewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            } else {
                cVar2 = cVar3;
            }
            if (cVar2.y0().getValue() != null) {
                eVar.h3();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n3(e eVar, DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "it");
        eVar.y3();
        a aVar = eVar.giftCardEventListener;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            aVar = null;
        }
        aVar.p(displayCard);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o3(np.j jVar, Boolean bool) {
        Button button = jVar.svSavePaymentCard;
        Intrinsics.checkNotNull(bool);
        button.setEnabled(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p3(Boolean bool) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q3(e eVar, np.j jVar, Throwable th) {
        if (th != null) {
            v30.b bVar = eVar.viewModel;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar = null;
            }
            if (!Intrinsics.areEqual(bVar.getErrorCodeFromBackend(), "400")) {
                a aVar = eVar.giftCardEventListener;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    aVar = null;
                }
                aVar.j0("", "", th);
            }
            Map<String, String> mapV2 = eVar.v2();
            Context context = eVar.getContext();
            String strD = context != null ? f0.d(context, "payment_card_num_error") : null;
            qm.j jVar2 = ((com.disney.wdpro.commons.f) eVar).analyticsHelper;
            Intrinsics.checkNotNullExpressionValue(jVar2, "analyticsHelper");
            g0.z(mapV2, "GC", strD, "GiftRewardCard", "400", jVar2);
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svCardNumberField;
            Context context2 = eVar.getContext();
            shopDisneyContentAwareTextField.setHelperText(context2 != null ? f0.d(context2, "payment_card_num_error") : null);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) eVar).crashHelper.recordCustomEvent("Failed to Tokenize GC", "Tokenize failure", linkedHashMap);
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2 = jVar.svCardNumberField;
            Context context3 = eVar.getContext();
            shopDisneyContentAwareTextField2.setErrorMessage(context3 != null ? f0.d(context3, "payment_card_num_error") : null);
            jVar.svCardNumberField.M(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r3(e eVar, np.j jVar, Throwable th) {
        if (th != null) {
            v30.b bVar = eVar.viewModel;
            String strD = null;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar = null;
            }
            Map.Entry<String, com.disney.wdpro.payments.models.o> entryL = bVar.L();
            if (entryL != null) {
                if (Intrinsics.areEqual(th.getMessage(), "declined")) {
                    Map<String, String> mapV2 = eVar.v2();
                    Context context = eVar.getContext();
                    String strD2 = context != null ? f0.d(context, "payment_balance_lookup_error") : null;
                    qm.j jVar2 = ((com.disney.wdpro.commons.f) eVar).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(jVar2, "analyticsHelper");
                    g0.z(mapV2, "GC", strD2, "GiftRewardCard", "602", jVar2);
                    Context context2 = eVar.getContext();
                    if (context2 != null) {
                        strD = f0.d(context2, "payment_balance_lookup_error");
                    }
                } else if (Intrinsics.areEqual(th.getMessage(), "inactive-account")) {
                    Map<String, String> mapV3 = eVar.v2();
                    Context context3 = eVar.getContext();
                    String strD3 = context3 != null ? f0.d(context3, "payment_invalid_card_balance") : null;
                    qm.j jVar3 = ((com.disney.wdpro.commons.f) eVar).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(jVar3, "analyticsHelper");
                    g0.z(mapV3, "GC", strD3, "GiftRewardCard", "603", jVar3);
                    Context context4 = eVar.getContext();
                    if (context4 != null) {
                        strD = f0.d(context4, "payment_invalid_card_balance");
                    }
                } else if (entryL.getValue().a() != null && t30.k.b(entryL.getValue().a())) {
                    Map<String, String> mapV4 = eVar.v2();
                    String strF = f0.f(eVar, "zeroDollarErrorContent");
                    qm.j jVar4 = ((com.disney.wdpro.commons.f) eVar).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(jVar4, "analyticsHelper");
                    g0.z(mapV4, "GC", strF, "GiftRewardCard", "601", jVar4);
                    Context context5 = eVar.getContext();
                    if (context5 != null) {
                        strD = f0.d(context5, "payment_zero_dollar_error");
                    }
                } else if (Intrinsics.areEqual(th.getMessage(), "system-failure")) {
                    Map<String, String> mapV5 = eVar.v2();
                    String strF2 = f0.f(eVar, "payment_balance_lookup_error");
                    v30.b bVar2 = eVar.viewModel;
                    if (bVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        bVar2 = null;
                    }
                    String errorCodeFromBackend = bVar2.getErrorCodeFromBackend();
                    qm.j jVar5 = ((com.disney.wdpro.commons.f) eVar).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(jVar5, "analyticsHelper");
                    g0.z(mapV5, "GC", strF2, "GiftRewardCard", errorCodeFromBackend, jVar5);
                    Context context6 = eVar.getContext();
                    if (context6 != null) {
                        strD = f0.d(context6, "payment_balance_lookup_error");
                    }
                } else {
                    Map<String, String> mapV6 = eVar.v2();
                    String strF3 = f0.f(eVar, "payment_balance_lookup_error");
                    v30.b bVar3 = eVar.viewModel;
                    if (bVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        bVar3 = null;
                    }
                    String errorCodeFromBackend2 = bVar3.getErrorCodeFromBackend();
                    qm.j jVar6 = ((com.disney.wdpro.commons.f) eVar).analyticsHelper;
                    Intrinsics.checkNotNullExpressionValue(jVar6, "analyticsHelper");
                    g0.z(mapV6, "GC", strF3, "GiftRewardCard", errorCodeFromBackend2, jVar6);
                    Context context7 = eVar.getContext();
                    if (context7 != null) {
                        strD = f0.d(context7, "payment_balance_lookup_error");
                    }
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ERROR", th);
            ((com.disney.wdpro.commons.f) eVar).crashHelper.recordCustomEvent("Failed to get GC Balance", "Balance Inquiry failure", linkedHashMap);
            jVar.svCardNumberField.N(true, strD);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s3(np.j jVar, String str) {
        jVar.svCardNumberField.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t3(e eVar, View view) {
        eVar.x3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u3(np.j jVar, e eVar, View view, boolean z) {
        v30.b bVar;
        Editable text = jVar.svCardNumberField.getEditText().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        String strReplace = new Regex("\\s").replace(text, "");
        if (z) {
            v80.s.i(jVar.svCardNumberField.getEditText());
            jVar.svCardNumberField.p();
            jVar.svSecurityCodeField.p();
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svCardNumberField;
            Intrinsics.checkNotNullExpressionValue(shopDisneyContentAwareTextField, "svCardNumberField");
            eVar.u2(shopDisneyContentAwareTextField);
            return;
        }
        if (!t30.e.INSTANCE.I0(strReplace)) {
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2 = jVar.svCardNumberField;
            Context context = eVar.getContext();
            shopDisneyContentAwareTextField2.setHelperText(context != null ? f0.d(context, "payment_card_num_error") : null);
            jVar.svCardNumberField.M(true);
            return;
        }
        a aVar = eVar.giftCardEventListener;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            aVar = null;
        }
        aVar.a(n30.c.SaveAddedGiftCard, MapsKt.emptyMap());
        v30.b bVar2 = eVar.viewModel;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        } else {
            bVar = bVar2;
        }
        Editable text2 = jVar.svCardNumberField.getEditText().getText();
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        String strReplace2 = new Regex("\\s").replace(text2, "");
        g30.a aVar2 = g30.a.GIFT_CARD;
        Boolean displaySecCode = eVar.getDisplaySecCode();
        v30.b.v0(bVar, strReplace2, aVar2, displaySecCode != null && displaySecCode.booleanValue(), null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v3(np.j jVar, e eVar, View view, boolean z) {
        Editable text = jVar.svSecurityCodeField.getEditText().getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        String strReplace = new Regex("\\s").replace(text, "");
        if (z) {
            v80.s.i(jVar.svSecurityCodeField.getEditText());
            jVar.svSecurityCodeField.p();
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svSecurityCodeField;
            Intrinsics.checkNotNullExpressionValue(shopDisneyContentAwareTextField, "svSecurityCodeField");
            eVar.u2(shopDisneyContentAwareTextField);
            return;
        }
        if (t30.e.INSTANCE.y0(strReplace)) {
            v30.b bVar = eVar.viewModel;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar = null;
            }
            bVar.q0(jVar.svSecurityCodeField.getEditText().getText().toString());
            return;
        }
        ShopDisneyContentAwareTextField shopDisneyContentAwareTextField2 = jVar.svSecurityCodeField;
        Context contextRequireContext = eVar.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        shopDisneyContentAwareTextField2.setHelperText(f0.d(contextRequireContext, "payment_card_ean_error"));
        jVar.svSecurityCodeField.M(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w3(e eVar, String str) {
        Intrinsics.checkNotNullParameter(str, "securityCode");
        v30.b bVar = eVar.viewModel;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        bVar.p0(str);
        return Unit.INSTANCE;
    }

    private final void x3() {
        a aVar = this.giftCardEventListener;
        a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            aVar = null;
        }
        aVar.a(n30.c.GiftCardDeleted, MapsKt.emptyMap());
        v30.c cVar = this.paymentViewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        v30.b bVar = this.viewModel;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        String strV = bVar.V();
        if (strV == null) {
            strV = "";
        }
        cVar.k1(strV);
        a aVar3 = this.giftCardEventListener;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
        } else {
            aVar2 = aVar3;
        }
        aVar2.navigateBack();
    }

    private final void y3() {
        TextView textView;
        CharSequence text;
        TextView textView2;
        CharSequence text2;
        TextView textView3;
        CharSequence text3;
        v30.b bVar = this.viewModel;
        String string = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        if (bVar.getIsEditMode()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            n30.c cVar = n30.c.GiftCardPaymentReviewed;
            a aVar = this.giftCardEventListener;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                aVar = null;
            }
            np.j jVar = get_binding();
            g0.d(linkedHashMap, cVar, aVar, (jVar == null || (textView3 = jVar.appliedBalanceStatusLabel) == null || (text3 = textView3.getText()) == null) ? null : text3.toString());
        }
        v30.c cVar2 = this.paymentViewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar2 = null;
        }
        if (t30.k.b((Double) cVar2.h1().getValue())) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            n30.c cVar3 = n30.c.FullValueGiftCardAdded;
            a aVar2 = this.giftCardEventListener;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                aVar2 = null;
            }
            np.j jVar2 = get_binding();
            if (jVar2 != null && (textView2 = jVar2.appliedBalanceStatusLabel) != null && (text2 = textView2.getText()) != null) {
                string = text2.toString();
            }
            g0.d(linkedHashMap2, cVar3, aVar2, string);
            return;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        n30.c cVar4 = n30.c.PartialValueGiftCardAdded;
        a aVar3 = this.giftCardEventListener;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
            aVar3 = null;
        }
        np.j jVar3 = get_binding();
        if (jVar3 != null && (textView = jVar3.appliedBalanceStatusLabel) != null && (text = textView.getText()) != null) {
            string = text.toString();
        }
        g0.d(linkedHashMap3, cVar4, aVar3, string);
    }

    private final void z3() {
        v30.b bVar = this.viewModel;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        bVar.e0();
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        a parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (parentFragment instanceof a) {
                this.giftCardEventListener = parentFragment;
                return;
            }
            throw new RuntimeException(context + " must implement giftCardEventListener");
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.i
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.viewModel = (v30.b) v1.c(this, getViewModelFactory()).a(v30.b.class);
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        y2();
        v30.b bVar = null;
        this.paymentViewModel = (v30.c) v1.d(rVarRequireActivity, (u1.c) null).a(v30.c.class);
        v30.b bVar2 = this.viewModel;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar2 = null;
        }
        bVar2.i0(this.iconUrl);
        DisplayCard displayCard = this.cardToEdit;
        if (displayCard != null) {
            this.originalAmountOnCard = displayCard.getAppliedAmount();
            v30.b bVar3 = this.viewModel;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                bVar = bVar3;
            }
            bVar.f0(displayCard, getDisplaySecCode());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:92:0x028e  */
    @Override // com.disney.wdpro.paymentsui.fragments.i
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LogInstrumentation.d("AddEditGCFrag", e.class.getName());
        super.onCreateView(inflater, container, savedInstanceState);
        final np.j jVar = get_binding();
        this.currentView = jVar;
        if (jVar != null) {
            jVar.removeCardButton.setVisibility(this.cardToEdit == null ? 8 : 0);
            int i = b.$EnumSwitchMapping$0[this.flow.ordinal()];
            if (i == 1) {
                jVar.removeCardButton.setVisibility(0);
                jVar.removeCardButton.setText(f0.f(this, "payment_remove_card_label"));
                a aVar = this.giftCardEventListener;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    aVar = null;
                }
                aVar.b(f0.f(this, "payment_edit_gift_card"));
            } else if (i == 2) {
                jVar.removeCardButton.setVisibility(0);
                jVar.removeCardButton.setText(f0.f(this, "payment_remove_card_from_wallet_label"));
                a aVar2 = this.giftCardEventListener;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    aVar2 = null;
                }
                aVar2.b(f0.f(this, "payment_edit_gift_card"));
            } else if (i == 3) {
                jVar.removeCardButton.setVisibility(8);
                a aVar3 = this.giftCardEventListener;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    aVar3 = null;
                }
                aVar3.b(f0.f(this, "payment_add_gift_card"));
                v30.c cVar = this.paymentViewModel;
                if (cVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar = null;
                }
                if (cVar.b1()) {
                    TextView textView = jVar.creditSaveCardToProfileHint;
                    t30.e eVar = t30.e.INSTANCE;
                    String strC = eVar.C();
                    if (strC == null) {
                        strC = f0.f(this, "payment_save_card_info");
                    }
                    textView.setText(strC);
                    textView.setVisibility(0);
                    TextView textView2 = jVar.creditSaveCardToProfileDisclaimer;
                    String strA = eVar.A();
                    if (strA == null) {
                        strA = "";
                    }
                    textView2.setText(strA);
                    textView2.setVisibility(0);
                    jVar.storedValueCardSaveToProfile.setVisibility(0);
                }
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                jVar.removeCardButton.setVisibility(8);
                a aVar4 = this.giftCardEventListener;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    aVar4 = null;
                }
                aVar4.b(f0.f(this, "payment_add_gift_card"));
            }
            List<com.disney.wdpro.support.input.validation.e> validators = jVar.svCardNumberField.getValidators();
            v30.b bVar = this.viewModel;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar = null;
            }
            validators.add(bVar.getGiftCardValidator());
            List<com.disney.wdpro.support.input.validation.e> validators2 = jVar.svSecurityCodeField.getValidators();
            v30.b bVar2 = this.viewModel;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar2 = null;
            }
            validators2.add(bVar2.getSecurityCodeValidator());
            v30.b bVar3 = this.viewModel;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar3 = null;
            }
            bVar3.b0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.w2
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.e.l3(this.a, (Boolean) obj);
                }
            });
            v30.c cVar2 = this.paymentViewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar2 = null;
            }
            cVar2.h1().observe(getViewLifecycleOwner(), new s0() { // from class: p30.d3
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.e.m3(this.a, (Double) obj);
                }
            });
            v30.b bVar4 = this.viewModel;
            if (bVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar4 = null;
            }
            bVar4.J().observe(getViewLifecycleOwner(), new z(new Function1() { // from class: p30.e3
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.e.n3(this.a, (DisplayCard) obj);
                }
            }));
            v30.b bVar5 = this.viewModel;
            if (bVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar5 = null;
            }
            bVar5.S().observe(getViewLifecycleOwner(), new s0() { // from class: p30.f3
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.e.o3(jVar, (Boolean) obj);
                }
            });
            v30.b bVar6 = this.viewModel;
            if (bVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar6 = null;
            }
            bVar6.U().observe(getViewLifecycleOwner(), new s0() { // from class: p30.g3
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.e.p3((Boolean) obj);
                }
            });
            v30.b bVar7 = this.viewModel;
            if (bVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar7 = null;
            }
            bVar7.W().observe(getViewLifecycleOwner(), new s0() { // from class: p30.h3
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.e.q3(this.a, jVar, (Throwable) obj);
                }
            });
            v30.b bVar8 = this.viewModel;
            if (bVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar8 = null;
            }
            bVar8.I().observe(getViewLifecycleOwner(), new s0() { // from class: p30.i3
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.e.r3(this.a, jVar, (Throwable) obj);
                }
            });
            v30.b bVar9 = this.viewModel;
            if (bVar9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar9 = null;
            }
            bVar9.K().observe(getViewLifecycleOwner(), new s0() { // from class: p30.j3
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.e.s3(jVar, (String) obj);
                }
            });
            v30.b bVar10 = this.viewModel;
            if (bVar10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar10 = null;
            }
            bVar10.H().observe(getViewLifecycleOwner(), new s0() { // from class: p30.k3
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void onChanged(Object obj) throws NoWhenBranchMatchedException, IOException {
                    com.disney.wdpro.paymentsui.fragments.e.i3(this.a, jVar, (DisplayCard) obj);
                }
            });
            jVar.svSavePaymentCard.setOnClickListener(new View.OnClickListener() { // from class: p30.l3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.e.k3(this.a, view);
                }
            });
            EditText editText = jVar.svSecurityCodeField.getEditText();
            editText.setTypeface(Typeface.DEFAULT);
            editText.setTransformationMethod(new PasswordTransformationMethod());
            editText.setInputType(2);
            editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(8)});
            jVar.svSecurityCodeField.setLabel(f0.f(this, "payment_ean_label"));
            jVar.svSecurityCodeField.setContentLabel(f0.f(this, "payment_ean_label_content"));
            ShopDisneyContentAwareTextField shopDisneyContentAwareTextField = jVar.svSecurityCodeField;
            t30.e eVar2 = t30.e.INSTANCE;
            eVar2.p();
            shopDisneyContentAwareTextField.setErrorMessage(f0.f(this, "payment_card_ean_error"));
            if (eVar2.x().u() && eVar2.x().m() == 0) {
                jVar.storedValueCardSaveToProfileLayout.setVisibility(8);
            } else if (eVar2.x().u()) {
                v30.c cVar3 = this.paymentViewModel;
                if (cVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar3 = null;
                }
                if (v30.e.a(cVar3)) {
                    LinearLayout linearLayout = jVar.storedValueCardSaveToProfileLayout;
                    Intrinsics.checkNotNullExpressionValue(linearLayout, "storedValueCardSaveToProfileLayout");
                    t30.u.e(linearLayout, true, false, 2, null);
                } else {
                    LinearLayout linearLayout2 = jVar.storedValueCardSaveToProfileLayout;
                    Intrinsics.checkNotNullExpressionValue(linearLayout2, "storedValueCardSaveToProfileLayout");
                    t30.u.e(linearLayout2, false, false, 2, null);
                }
            } else {
                LinearLayout linearLayout3 = jVar.storedValueCardSaveToProfileLayout;
                Intrinsics.checkNotNullExpressionValue(linearLayout3, "storedValueCardSaveToProfileLayout");
                t30.u.e(linearLayout3, true, false, 2, null);
            }
        }
        np.j jVar2 = this.currentView;
        if (jVar2 != null) {
            return jVar2.b();
        }
        return null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.i
    public void onViewCreated(View view, Bundle savedInstanceState) {
        DisplayCard displayCard;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final np.j jVar = this.currentView;
        a aVar = null;
        if (jVar != null) {
            v30.b bVar = this.viewModel;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar = null;
            }
            String strT = bVar.T();
            if (strT != null) {
                jVar.svSecurityCodeField.setText(strT);
            }
            jVar.removeCardButton.setOnClickListener(new View.OnClickListener() { // from class: p30.x2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    com.disney.wdpro.paymentsui.fragments.e.t3(this.a, view2);
                }
            });
            jVar.svCardNumberField.i(new View.OnFocusChangeListener() { // from class: p30.y2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.e.u3(jVar, this, view2, z);
                }
            });
            jVar.svSecurityCodeField.i(new View.OnFocusChangeListener() { // from class: p30.z2
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.e.v3(jVar, this, view2, z);
                }
            });
            EditText editText = jVar.svSecurityCodeField.getEditText();
            Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
            w.a(editText, new Function1() { // from class: p30.a3
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.e.w3(this.a, (String) obj);
                }
            });
            v30.b bVar2 = this.viewModel;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar2 = null;
            }
            if (bVar2.getIsEditMode()) {
                v30.b bVar3 = this.viewModel;
                if (bVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    bVar3 = null;
                }
                y yVar = (y) bVar3.J().getValue();
                Double dValueOf = (yVar == null || (displayCard = (DisplayCard) yVar.b()) == null) ? null : Double.valueOf(displayCard.getAppliedAmount());
                v30.c cVar = this.paymentViewModel;
                if (cVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar = null;
                }
                if (Intrinsics.areEqual(dValueOf, cVar.getOrderAmount())) {
                    a aVar2 = this.giftCardEventListener;
                    if (aVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                        aVar2 = null;
                    }
                    aVar2.a(n30.c.giftcardreviewpayment, MapsKt.emptyMap());
                } else {
                    a aVar3 = this.giftCardEventListener;
                    if (aVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                        aVar3 = null;
                    }
                    aVar3.a(n30.c.giftcardreviewpaymentpartial, MapsKt.emptyMap());
                }
            } else {
                a aVar4 = this.giftCardEventListener;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
                    aVar4 = null;
                }
                aVar4.a(n30.c.checkoutpaymentaddgiftcard, MapsKt.emptyMap());
            }
        }
        a aVar5 = this.giftCardEventListener;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftCardEventListener");
        } else {
            aVar = aVar5;
        }
        aVar.b("Add a Gift Card");
    }

    public /* synthetic */ e(Boolean bool, String str, DisplayCard displayCard, i.a aVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bool, str, (i & 4) != 0 ? null : displayCard, (i & 8) != 0 ? i.a.ADD_NEW_CARD_TO_ORDER : aVar);
    }
}
