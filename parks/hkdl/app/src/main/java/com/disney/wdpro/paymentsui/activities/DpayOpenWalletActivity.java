package com.disney.wdpro.paymentsui.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.payments.models.n;
import com.disney.wdpro.paymentsui.activities.DpayOpenWalletActivity;
import com.disney.wdpro.paymentsui.fragments.u;
import com.disney.wdpro.support.activities.f;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r30.DisplayCard;
import t30.f0;
import v30.c;
import v30.d;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 P2\u00020\u00012\u00020\u0002:\u00014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u0013\u0010\u0004J)\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\tJ\u001f\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0007H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0007H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\u0004J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\tJ\u0017\u0010*\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\tJ\u0017\u0010+\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\tJ\u0017\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J+\u00104\u001a\u00020\u00072\u0006\u00101\u001a\u0002002\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b02H\u0016¢\u0006\u0004\b4\u00105R\u0016\u00107\u001a\u0002068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/DpayOpenWalletActivity;", "Lcom/disney/wdpro/support/activities/f;", "Lcom/disney/wdpro/paymentsui/fragments/u$b;", "<init>", "()V", "Lr30/b;", "card", "", "T1", "(Lr30/b;)V", "c2", "Lcom/disney/wdpro/payments/models/n;", "session", "f2", "(Lcom/disney/wdpro/payments/models/n;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "title", "b", "(Ljava/lang/String;)V", "displayCard", "a2", "pendingNewRewardsCard", "I", "(Lr30/b;Ljava/lang/String;)V", "l1", "x0", "E", "q", "r1", "H1", "Q1", "X1", "", "compact", "c", "(Z)V", "Ln30/c;", "event", "", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "Lnp/a;", "binding", "Lnp/a;", "Lcom/disney/wdpro/paymentsui/fragments/u;", "walletFrag", "Lcom/disney/wdpro/paymentsui/fragments/u;", "Lv30/a;", "viewModel", "Lv30/a;", "Lv30/c;", "payViewModel", "Lv30/c;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "W1", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lv30/d;", "payViewModelFactory", "Lv30/d;", "U1", "()Lv30/d;", "setPayViewModelFactory", "(Lv30/d;)V", "Companion", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDpayOpenWalletActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DpayOpenWalletActivity.kt\ncom/disney/wdpro/paymentsui/activities/DpayOpenWalletActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"})
public final class DpayOpenWalletActivity extends f implements u.b {
    private np.a binding;
    private c payViewModel;
    private v30.a viewModel;

    @Inject
    public u1.c viewModelFactory;
    private u walletFrag;

    /* JADX WARN: Multi-variable type inference failed */
    private final void T1(DisplayCard card) {
        Intent intent = new Intent();
        intent.putExtra("paymentCard", card);
        setResult(929, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y1(DpayOpenWalletActivity dpayOpenWalletActivity, DisplayCard displayCard) {
        Intrinsics.checkNotNull(displayCard, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.model.DisplayCard");
        dpayOpenWalletActivity.T1(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z1(DpayOpenWalletActivity dpayOpenWalletActivity, List list) {
        if (list.isEmpty()) {
            c cVar = dpayOpenWalletActivity.payViewModel;
            c cVar2 = null;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
                cVar = null;
            }
            if (cVar.g0().isEmpty()) {
                c cVar3 = dpayOpenWalletActivity.payViewModel;
                if (cVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
                } else {
                    cVar2 = cVar3;
                }
                n nVar = (n) cVar2.A0().getValue();
                if (nVar != null) {
                    dpayOpenWalletActivity.f2(nVar);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c2() {
        v30.a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.u0();
        startActivityForResult(AddCreditCardActivity.INSTANCE.b(this), 929, (Bundle) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f2(n session) {
        Intent intent = new Intent();
        intent.putExtra("session", session);
        setResult(929, intent);
        finish();
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void E() {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void H1(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void I(DisplayCard pendingNewRewardsCard, String title) {
        Intrinsics.checkNotNullParameter(pendingNewRewardsCard, "pendingNewRewardsCard");
        Intrinsics.checkNotNullParameter(title, "title");
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void Q1(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
    }

    public final d U1() {
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    public final u1.c W1() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void X1(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void a(n30.c event, Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void a2(DisplayCard displayCard) {
        Intrinsics.checkNotNullParameter(displayCard, "displayCard");
        displayCard.getDetails().j(displayCard.getIsCardOnFile() || displayCard.getDetails().f());
        startActivityForResult(AddCreditCardActivity.INSTANCE.c(this, displayCard, true), 626, (Bundle) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void b(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        setTitle(title);
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void c(boolean compact) {
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void l1() {
        c2();
    }

    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(requestCode, resultCode, data);
        v30.a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.w0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        c cVar = null;
        super.onCreate((Bundle) null);
        if (savedInstanceState != null) {
            finish();
            return;
        }
        getWindow().setFlags(8192, 8192);
        getStackComponent().setTitleAndContentDescription(f0.d(this, "payment_wallet_section_header"), f0.d(this, "payment_wallet_section_header"));
        np.a aVarC = np.a.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(aVarC, "inflate(...)");
        this.binding = aVarC;
        if (aVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVarC = null;
        }
        setContentView(aVarC.b());
        getStackComponent().setNavigationIcon(pm.d.ic_close_btn);
        getStackComponent().showHeader();
        getIntent().getSerializableExtra("cardDetails");
        this.viewModel = (v30.a) v1.d(this, W1()).a(v30.a.class);
        U1();
        this.payViewModel = (c) v1.d(this, (u1.c) null).a(c.class);
        np.a aVar = this.binding;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar = null;
        }
        aVar.addCreditCardFragmentContainer.setVisibility(0);
        this.walletFrag = u.INSTANCE.c();
        m0 m0VarR = getSupportFragmentManager().r();
        np.a aVar2 = this.binding;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVar2 = null;
        }
        int id = aVar2.addCreditCardFragmentContainer.getId();
        Fragment fragment = this.walletFrag;
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletFrag");
            fragment = null;
        }
        m0VarR.b(id, fragment).k();
        v30.a aVar3 = this.viewModel;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar3 = null;
        }
        aVar3.L().observe(this, new s0() { // from class: h30.f
            public final void onChanged(Object obj) {
                DpayOpenWalletActivity.Y1(this.a, (DisplayCard) obj);
            }
        });
        c cVar2 = this.payViewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
        } else {
            cVar = cVar2;
        }
        cVar.I0().observe(this, new s0() { // from class: h30.g
            public final void onChanged(Object obj) {
                DpayOpenWalletActivity.Z1(this.a, (List) obj);
            }
        });
    }

    protected void onResume() {
        super/*com.disney.wdpro.commons.d*/.onResume();
        c cVar = this.payViewModel;
        c cVar2 = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            cVar = null;
        }
        List list = (List) cVar.I0().getValue();
        if (list == null || !list.isEmpty()) {
            return;
        }
        c cVar3 = this.payViewModel;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            cVar3 = null;
        }
        if (cVar3.g0().isEmpty()) {
            c cVar4 = this.payViewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            } else {
                cVar2 = cVar4;
            }
            n nVar = (n) cVar2.A0().getValue();
            if (nVar != null) {
                f2(nVar);
            }
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void q() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void r1() {
        c cVar = this.payViewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("payViewModel");
            cVar = null;
        }
        DisplayCard displayCard = (DisplayCard) cVar.k0().getValue();
        if (displayCard != null) {
            displayCard.getDetails().j(displayCard.getIsCardOnFile() || displayCard.getDetails().f());
            startActivityForResult(AddCreditCardActivity.INSTANCE.c(this, displayCard, true), 626, (Bundle) null);
        }
    }

    @Override // com.disney.wdpro.paymentsui.fragments.u.b
    public void x0() {
        finish();
    }
}
