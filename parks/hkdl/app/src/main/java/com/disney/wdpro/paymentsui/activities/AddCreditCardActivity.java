package com.disney.wdpro.paymentsui.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.m0;
import androidx.lifecycle.f0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.lifecycle.x;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.payments.models.g;
import com.disney.wdpro.payments.models.h;
import com.disney.wdpro.payments.models.m;
import com.disney.wdpro.payments.models.n;
import com.disney.wdpro.paymentsui.activities.AddCreditCardActivity;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.support.widget.Loader;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.IOException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import r30.BasicCardDetails;
import r30.DisplayCard;
import t30.e;
import t30.z;
import v30.c;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 P2\u00020\u00012\u00020\u0002:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u000eJ'\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00172\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J+\u0010(\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0%H\u0016¢\u0006\u0004\b(\u0010)J3\u0010-\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010+2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010,\u001a\u00020\u0017H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u000bH\u0016¢\u0006\u0004\b0\u0010\u000eR\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0016\u0010C\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010E\u001a\u00020&8\u0006X\u0086D¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/AddCreditCardActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/paymentsui/fragments/b$a;", "<init>", "()V", "", "Lcom/disney/wdpro/payments/models/g;", "newParameters", "", "r2", "([Lcom/disney/wdpro/payments/models/g;)V", "Lr30/b;", "card", "p2", "(Lr30/b;)V", "c2", "q2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "displayCard", "U", "", "ready", "", "Lr30/a;", "cards", "e", "(ZLjava/util/List;)V", "loaded", "", "error", "f", "(ZLjava/lang/Throwable;)V", "Ln30/c;", "event", "", "", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "processed", "Lcom/disney/wdpro/payments/models/m;", "canRetry", "d", "(ZLcom/disney/wdpro/payments/models/m;Ljava/lang/Throwable;Z)V", "removed", "m1", "Lnp/a;", "binding", "Lnp/a;", "tempCard", "Lr30/b;", "Lv30/a;", "viewModel", "Lv30/a;", "Lv30/c;", "payViewModel", "Lv30/c;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "g2", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "fromWallet", "Z", "ERROR_BANNER_TAG", "Ljava/lang/String;", "getERROR_BANNER_TAG", "()Ljava/lang/String;", "Lv30/d;", "payViewModelFactory", "Lv30/d;", "f2", "()Lv30/d;", "setPayViewModelFactory", "(Lv30/d;)V", "Companion", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class AddCreditCardActivity extends f implements com.disney.wdpro.paymentsui.fragments.b.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String ERROR_BANNER_TAG = "WalletUpdate";
    private np.a binding;
    private boolean fromWallet;
    private c payViewModel;
    private DisplayCard tempCard;
    private v30.a viewModel;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.activities.AddCreditCardActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/AddCreditCardActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/payments/models/n;", "session", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/payments/models/n;)Landroid/content/Intent;", "b", "(Landroid/content/Context;)Landroid/content/Intent;", "Lr30/b;", "card", "", "fromWallet", "c", "(Landroid/content/Context;Lr30/b;Z)Landroid/content/Intent;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Intent a(Context context, n session) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(session, "session");
            Intent intent = new Intent(context, (Class<?>) AddCreditCardActivity.class);
            intent.putExtra("session", session);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            intent.setFlags(67108864);
            return intent;
        }

        @JvmStatic
        public final Intent b(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) AddCreditCardActivity.class);
            intent.putExtra("navigateFromWallet", true);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            intent.setFlags(67108864);
            return intent;
        }

        @JvmStatic
        public final Intent c(Context context, DisplayCard card, boolean fromWallet) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(card, "card");
            Intent intent = new Intent(context, (Class<?>) AddCreditCardActivity.class);
            intent.putExtra("cardDetails", card);
            intent.putExtra("editMode", true);
            intent.putExtra("navigateFromWallet", fromWallet);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            intent.setFlags(67108864);
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.paymentsui.activities.AddCreditCardActivity$onCreate$2$4$1$1", f = "AddCreditCardActivity.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class a extends FunctionReferenceImpl implements Function1<g[], Unit> {
            a(Object obj) {
                super(1, obj, AddCreditCardActivity.class, "updateWalletViewModel", "updateWalletViewModel([Lcom/disney/wdpro/payments/models/FraudParameter;)V", 0);
            }

            public final void a(g[] gVarArr) {
                Intrinsics.checkNotNullParameter(gVarArr, "p0");
                ((AddCreditCardActivity) ((CallableReference) this).receiver).r2(gVarArr);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((g[]) obj);
                return Unit.INSTANCE;
            }
        }

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AddCreditCardActivity.this.new b(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                e eVar = e.INSTANCE;
                x xVarA = f0.a(AddCreditCardActivity.this);
                c cVar = AddCreditCardActivity.this.payViewModel;
                if (cVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
                    cVar = null;
                }
                this.label = 1;
                if (eVar.a0(xVarA, cVar.getSessionToken(), new a(AddCreditCardActivity.this), new g[0], this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c2(DisplayCard card) {
        Intent intent = new Intent();
        intent.putExtra("paymentCard", card);
        setResult(626, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i2(AddCreditCardActivity addCreditCardActivity, DisplayCard displayCard) {
        if (!addCreditCardActivity.fromWallet) {
            if (displayCard != null) {
                t30.d.c(displayCard);
                addCreditCardActivity.c2(displayCard);
                return;
            }
            return;
        }
        if (displayCard != null) {
            com.disney.wdpro.payments.models.c details = displayCard.getDetails();
            String strQ = displayCard.getDetails().q();
            Intrinsics.checkNotNullExpressionValue(strQ, "getExprDate(...)");
            details.P(StringsKt.replace$default(t30.d.h(strQ), "/", "", false, 4, (Object) null));
            displayCard.getDetails().J(displayCard.getDisplayNumber());
            displayCard.getDetails().i(displayCard.getIssuer());
            c cVar = null;
            if (displayCard.getIsCardOnFile()) {
                e eVar = e.INSTANCE;
                if (eVar.x().u()) {
                    displayCard.getDetails().g0(true);
                    addCreditCardActivity.tempCard = displayCard;
                    if (eVar.x().z()) {
                        i.d(f0.a(addCreditCardActivity), (CoroutineContext) null, (r0) null, addCreditCardActivity.new b(null), 3, (Object) null);
                        return;
                    } else {
                        addCreditCardActivity.r2(new g[0]);
                        return;
                    }
                }
            }
            c cVar2 = addCreditCardActivity.payViewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            } else {
                cVar = cVar2;
            }
            cVar.K(displayCard, true, true);
            addCreditCardActivity.c2(displayCard);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j2(AddCreditCardActivity addCreditCardActivity, Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        addCreditCardActivity.q2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l2(AddCreditCardActivity addCreditCardActivity, Throwable th) {
        Intrinsics.checkNotNullParameter(th, "it");
        com.disney.wdpro.support.dialog.c.m(new com.disney.wdpro.support.dialog.c.b(th.getMessage(), addCreditCardActivity.ERROR_BANNER_TAG, addCreditCardActivity).d().f(), addCreditCardActivity.getSupportFragmentManager(), addCreditCardActivity.ERROR_BANNER_TAG);
        LogInstrumentation.e("AddCreditCardActivity", "onWalletUpdateError");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n2(AddCreditCardActivity addCreditCardActivity, Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        addCreditCardActivity.q2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o2(AddCreditCardActivity addCreditCardActivity, Boolean bool) {
        np.a aVar = addCreditCardActivity.binding;
        np.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        Loader loader = aVar.walletUpdateLoader;
        int i = 0;
        if (bool.booleanValue()) {
            np.a aVar3 = addCreditCardActivity.binding;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aVar2 = aVar3;
            }
            aVar2.addCreditCardFragmentContainer.setVisibility(8);
        } else {
            np.a aVar4 = addCreditCardActivity.binding;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aVar2 = aVar4;
            }
            aVar2.addCreditCardFragmentContainer.setVisibility(0);
            i = 8;
        }
        loader.setVisibility(i);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void p2(DisplayCard card) {
        Intent intent = new Intent();
        intent.putExtra("paymentCard", card);
        setResult(1971, intent);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void q2() {
        setResult(626, new Intent());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r2(g[] newParameters) {
        c cVar = this.payViewModel;
        DisplayCard displayCard = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            cVar = null;
        }
        DisplayCard displayCard2 = this.tempCard;
        if (displayCard2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tempCard");
        } else {
            displayCard = displayCard2;
        }
        cVar.z1(displayCard, Long.valueOf(e.INSTANCE.I()), (g[]) Arrays.copyOf(newParameters, newParameters.length));
    }

    @Override // com.disney.wdpro.paymentsui.fragments.b.a
    public void U(DisplayCard displayCard) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.b.a
    public void a(n30.c event, Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
    }

    @Override // com.disney.wdpro.paymentsui.fragments.b.a
    public void d(boolean processed, m cards, Throwable error, boolean canRetry) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.b.a
    public void e(boolean ready, List<BasicCardDetails> cards) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.b.a
    public void f(boolean loaded, Throwable error) {
    }

    public final v30.d f2() {
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    public final u1.c g2() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.b.a
    public void m1(DisplayCard removed) {
        Intrinsics.checkNotNullParameter(removed, "removed");
        p2(removed);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) throws IOException {
        c cVar = null;
        super.onCreate((Bundle) null);
        if (savedInstanceState != null) {
            finish();
            return;
        }
        getWindow().setFlags(8192, 8192);
        setTitle(t30.f0.d(this, "payment_add_header"));
        np.a aVarC = np.a.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(aVarC, "inflate(...)");
        this.binding = aVarC;
        if (aVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVarC = null;
        }
        setContentView(aVarC.b());
        this.viewModel = (v30.a) v1.d(this, g2()).a(v30.a.class);
        f2();
        this.payViewModel = (c) v1.d(this, (u1.c) null).a(c.class);
        v30.a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        boolean z = false;
        aVar.z0(getIntent().getBooleanExtra("editMode", false));
        this.fromWallet = getIntent().getBooleanExtra("navigateFromWallet", false);
        v30.a aVar2 = this.viewModel;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar2 = null;
        }
        if (aVar2.getEditMode()) {
            getStackComponent().setTitleAndContentDescription(t30.f0.d(this, "payment_edit_header"), t30.f0.d(this, "payment_edit_header"));
        } else if (this.fromWallet) {
            getStackComponent().setTitleAndContentDescription(t30.f0.d(this, "payment_add_payment_header"), t30.f0.d(this, "payment_add_payment_header"));
        } else {
            getStackComponent().setTitleAndContentDescription(t30.f0.d(this, "payment_add_header"), t30.f0.d(this, "payment_add_header"));
        }
        getStackComponent().setNavigationIcon(pm.d.ic_close_btn);
        getStackComponent().showHeader();
        if (getIntent().hasExtra("cardDetails")) {
            c cVar2 = this.payViewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
                cVar2 = null;
            }
            n nVar = (n) cVar2.A0().getValue();
            if (nVar != null) {
                v30.a aVar3 = this.viewModel;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar3 = null;
                }
                h hVarD = nVar.d();
                Intrinsics.checkNotNullExpressionValue(hVarD, "getUser(...)");
                com.disney.wdpro.payments.models.e eVarA = nVar.a();
                Serializable serializableExtra = getIntent().getSerializableExtra("cardDetails");
                Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.model.DisplayCard");
                aVar3.s0(hVarD, eVarA, (DisplayCard) serializableExtra);
            }
        } else {
            c cVar3 = this.payViewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
                cVar3 = null;
            }
            n nVar2 = (n) cVar3.A0().getValue();
            if (nVar2 != null) {
                v30.a aVar4 = this.viewModel;
                if (aVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    aVar4 = null;
                }
                h hVarD2 = nVar2.d();
                Intrinsics.checkNotNullExpressionValue(hVarD2, "getUser(...)");
                aVar4.r0(hVarD2, nVar2.a());
            }
        }
        v30.a aVar5 = this.viewModel;
        if (aVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar5 = null;
        }
        e eVar = e.INSTANCE;
        boolean z2 = true;
        if (!eVar.x().t() && !eVar.x().u()) {
            z2 = false;
        }
        aVar5.A0(z2);
        c cVar4 = this.payViewModel;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            cVar4 = null;
        }
        n nVar3 = (n) cVar4.A0().getValue();
        if (nVar3 != null) {
            v30.a aVar6 = this.viewModel;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar6 = null;
            }
            aVar6.B0(eVar.x().c());
            com.disney.wdpro.paymentsui.fragments.b bVar = new com.disney.wdpro.paymentsui.fragments.b(nVar3, z, 2, cVar);
            np.a aVar7 = this.binding;
            if (aVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar7 = null;
            }
            aVar7.addCreditCardFragmentContainer.setVisibility(0);
            m0 m0VarR = getSupportFragmentManager().r();
            np.a aVar8 = this.binding;
            if (aVar8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                aVar8 = null;
            }
            m0VarR.b(aVar8.addCreditCardFragmentContainer.getId(), bVar).k();
        }
        v30.a aVar9 = this.viewModel;
        if (aVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar9 = null;
        }
        aVar9.L().observe(this, new s0() { // from class: h30.a
            public final void onChanged(Object obj) {
                AddCreditCardActivity.i2(this.a, (DisplayCard) obj);
            }
        });
        c cVar5 = this.payViewModel;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            cVar5 = null;
        }
        cVar5.o0().observe(this, new z(new Function1() { // from class: h30.b
            public final Object invoke(Object obj) {
                return AddCreditCardActivity.j2(this.a, (Unit) obj);
            }
        }));
        c cVar6 = this.payViewModel;
        if (cVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            cVar6 = null;
        }
        cVar6.n0().observe(this, new z(new Function1() { // from class: h30.c
            public final Object invoke(Object obj) {
                return AddCreditCardActivity.l2(this.a, (Throwable) obj);
            }
        }));
        c cVar7 = this.payViewModel;
        if (cVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            cVar7 = null;
        }
        cVar7.m0().observe(this, new z(new Function1() { // from class: h30.d
            public final Object invoke(Object obj) {
                return AddCreditCardActivity.n2(this.a, (Unit) obj);
            }
        }));
        c cVar8 = this.payViewModel;
        if (cVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
        } else {
            cVar = cVar8;
        }
        cVar.T0().observe(this, new a(new Function1() { // from class: h30.e
            public final Object invoke(Object obj) {
                return AddCreditCardActivity.o2(this.a, (Boolean) obj);
            }
        }));
    }
}
