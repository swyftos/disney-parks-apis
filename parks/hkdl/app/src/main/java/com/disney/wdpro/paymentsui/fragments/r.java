package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r30.DisplayCard;
import t30.d0;
import t30.f0;
import t30.z;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 62\u00020\u0001:\u000278B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\bJ-\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010)R\u0016\u0010+\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010.\u001a\u0004\u0018\u00010\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\"\u00100\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105¨\u00069"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/r;", "Lcom/disney/wdpro/commons/f;", "", "isEdit", "<init>", "(Z)V", "", "inject", "()V", "G2", "Lr30/b;", "card", "H2", "(Lr30/b;)V", "I2", "x2", "onDestroyView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lnp/r;", "_binding", "Lnp/r;", "Lv30/c;", "paymentViewModel", "Lv30/c;", "Lcom/disney/wdpro/paymentsui/fragments/r$b;", "saveDvicListener", "Lcom/disney/wdpro/paymentsui/fragments/r$b;", "isEditMode", "Z", "fromLanding", "fromDetails", "A2", "()Lnp/r;", "binding", "Lv30/d;", "viewModelFactory", "Lv30/d;", "B2", "()Lv30/d;", "setViewModelFactory", "(Lv30/d;)V", "Companion", "a", "b", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSaveDvicFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveDvicFragment.kt\ncom/disney/wdpro/paymentsui/fragments/SaveDvicFragment\n+ 2 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n25#2,11:190\n52#2:201\n1#3:202\n*S KotlinDebug\n*F\n+ 1 SaveDvicFragment.kt\ncom/disney/wdpro/paymentsui/fragments/SaveDvicFragment\n*L\n60#1:190,11\n96#1:201\n*E\n"})
public final class r extends com.disney.wdpro.commons.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private np.r _binding;
    private boolean fromDetails;
    private boolean fromLanding;
    private boolean isEditMode;
    private v30.c paymentViewModel;
    private b saveDvicListener;

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.r$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/r$a;", "", "<init>", "()V", "", "isEdit", "isFromLanding", "isFromDetails", "Lcom/disney/wdpro/paymentsui/fragments/r;", "a", "(ZZZ)Lcom/disney/wdpro/paymentsui/fragments/r;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSaveDvicFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveDvicFragment.kt\ncom/disney/wdpro/paymentsui/fragments/SaveDvicFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,189:1\n1#2:190\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final r a(boolean isEdit, boolean isFromLanding, boolean isFromDetails) {
            r rVar = new r(isEdit);
            rVar.fromLanding = isFromLanding;
            rVar.fromDetails = isFromDetails;
            return rVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/r$b;", "", "", "title", "", "b", "(Ljava/lang/String;)V", "Lr30/b;", "card", "G", "(Lr30/b;)V", "n", "()V", "navigateBack", "", "compact", "c", "(Z)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void G(DisplayCard card);

        void b(String title);

        void c(boolean compact);

        void n();

        void navigateBack();
    }

    public r(boolean z) {
        this.isEditMode = z;
    }

    /* JADX INFO: renamed from: A2, reason: from getter */
    private final np.r get_binding() {
        return this._binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C2(r rVar, Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "it");
        b bVar = null;
        if (rVar.fromLanding) {
            b bVar2 = rVar.saveDvicListener;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
            } else {
                bVar = bVar2;
            }
            bVar.n();
        } else {
            b bVar3 = rVar.saveDvicListener;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
            } else {
                bVar = bVar3;
            }
            bVar.navigateBack();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D2(r rVar, DisplayCard displayCard) {
        Intrinsics.checkNotNull(displayCard);
        rVar.x2(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E2(np.r rVar, r rVar2, CompoundButton compoundButton, boolean z) {
        com.disney.wdpro.payments.models.c details;
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        if (rVar.dvicSaveCardToProfile.getVisibility() == 0) {
            v30.c cVar = rVar2.paymentViewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar = null;
            }
            DisplayCard displayCard = (DisplayCard) cVar.k0().getValue();
            if (displayCard == null || (details = displayCard.getDetails()) == null) {
                return;
            }
            details.j(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F2(r rVar, View view) {
        rVar.I2();
    }

    private final void G2() {
        v30.c cVar = this.paymentViewModel;
        b bVar = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        cVar.j1();
        b bVar2 = this.saveDvicListener;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
        } else {
            bVar = bVar2;
        }
        bVar.navigateBack();
    }

    private final void H2(DisplayCard card) {
        v30.c cVar = this.paymentViewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        String strO = card.getDetails().o();
        Intrinsics.checkNotNullExpressionValue(strO, "getCardToken(...)");
        cVar.f1(strO);
    }

    private final void I2() {
        v30.c cVar;
        v30.c cVar2 = this.paymentViewModel;
        b bVar = null;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar2 = null;
        }
        DisplayCard displayCard = (DisplayCard) cVar2.k0().getValue();
        if (displayCard != null) {
            t30.d.c(displayCard);
            if (this.isEditMode && !this.fromLanding) {
                if (displayCard.getDetails().f()) {
                    v30.c cVar3 = this.paymentViewModel;
                    if (cVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        cVar3 = null;
                    }
                    cVar3.P(displayCard);
                }
                v30.c cVar4 = this.paymentViewModel;
                if (cVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar = null;
                } else {
                    cVar = cVar4;
                }
                v30.c.L(cVar, displayCard, false, false, 6, null);
                b bVar2 = this.saveDvicListener;
                if (bVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
                } else {
                    bVar = bVar2;
                }
                bVar.navigateBack();
                return;
            }
            if (displayCard.getDetails().f()) {
                v30.c cVar5 = this.paymentViewModel;
                if (cVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar5 = null;
                }
                cVar5.P(displayCard);
                b bVar3 = this.saveDvicListener;
                if (bVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
                } else {
                    bVar = bVar3;
                }
                bVar.n();
                return;
            }
            v30.c cVar6 = this.paymentViewModel;
            if (cVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar6 = null;
            }
            cVar6.j1();
            b bVar4 = this.saveDvicListener;
            if (bVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
                bVar4 = null;
            }
            bVar4.G(null);
        }
    }

    private final void inject() {
        B2();
        this.paymentViewModel = (v30.c) v1.d(requireActivity(), (u1.c) null).a(v30.c.class);
    }

    private final void x2(final DisplayCard card) {
        np.r rVar = get_binding();
        if (rVar != null) {
            TextView textView = rVar.dvicApprovalText;
            CharSequence text = textView.getText();
            textView.setText(((Object) text) + " " + NumberFormat.getCurrencyInstance(Locale.US).format(card.getCreditLimit()));
            TextView textView2 = rVar.dvicTokenTxtView;
            LinearLayout linearLayoutB = rVar.b();
            Intrinsics.checkNotNullExpressionValue(linearLayoutB, "getRoot(...)");
            textView2.setText(t30.d.o(linearLayoutB, card));
            TextView textView3 = rVar.dvicTokenTxtView;
            LinearLayout linearLayoutB2 = rVar.b();
            Intrinsics.checkNotNullExpressionValue(linearLayoutB2, "getRoot(...)");
            textView3.setContentDescription(t30.d.p(linearLayoutB2, card));
            rVar.dvicCardHolderNmTxtView.setText(card.getDetails().p());
            String cardArtName = card.getCardArtName();
            if (cardArtName != null) {
                AppCompatImageView appCompatImageView = rVar.dvicCardImageHolder;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView, "dvicCardImageHolder");
                String strK = t30.d.k(cardArtName);
                if (strK == null) {
                    strK = t30.e.INSTANCE.m("m").get("dvis");
                }
                d0.a(appCompatImageView, strK);
            } else {
                AppCompatImageView appCompatImageView2 = rVar.dvicCardImageHolder;
                Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "dvicCardImageHolder");
                d0.a(appCompatImageView2, t30.d.l(card));
            }
            AppCompatImageView appCompatImageView3 = rVar.dvicCardImageHolder;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            appCompatImageView3.setContentDescription(f0.d(contextRequireContext, "payment_save_dvic_header_content"));
            if (!this.isEditMode) {
                rVar.dvicSaveCardToProfile.setVisibility(0);
                rVar.removeDvicButton.setVisibility(8);
                return;
            }
            if (!this.fromLanding) {
                if ((card.getDetails().f() || card.getIsCardOnFile()) && !this.fromDetails) {
                    TextView textView4 = rVar.removeDvicButton;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: p30.w8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            com.disney.wdpro.paymentsui.fragments.r.y2(this.a, card, view);
                        }
                    });
                    Context contextRequireContext2 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    textView4.setText(f0.d(contextRequireContext2, "payment_remove_card_from_wallet_label"));
                } else {
                    TextView textView5 = rVar.removeDvicButton;
                    textView5.setOnClickListener(new View.OnClickListener() { // from class: p30.x8
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            com.disney.wdpro.paymentsui.fragments.r.z2(this.a, view);
                        }
                    });
                    Context contextRequireContext3 = requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                    textView5.setText(f0.d(contextRequireContext3, "payment_remove_card_label"));
                }
                rVar.removeDvicButton.setVisibility(0);
            }
            rVar.dvicSaveCardToProfile.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y2(r rVar, DisplayCard displayCard, View view) {
        rVar.H2(displayCard);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z2(r rVar, View view) {
        rVar.G2();
    }

    public final v30.d B2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        TextView textView;
        TextView textView2;
        AppCompatImageView appCompatImageView;
        TextView textView3;
        Button button;
        CheckBox checkBox;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        b parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof b)) {
                throw new RuntimeException("Parent fragment must implement " + b.class.getSimpleName());
            }
        } else {
            if (!(requireActivity() instanceof b)) {
                throw new RuntimeException(getContext() + " must implement " + b.class.getSimpleName());
            }
            b bVarRequireActivity = requireActivity();
            if (bVarRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.SaveDvicFragment.SaveDvicListener");
            }
            parentFragment = bVarRequireActivity;
        }
        this.saveDvicListener = parentFragment;
        np.r rVar = get_binding();
        if (rVar != null && (textView6 = rVar.dvicApprovalHeader) != null) {
            textView6.setText(f0.f(this, "payment_dvic_approval_header"));
        }
        np.r rVar2 = get_binding();
        if (rVar2 != null && (textView5 = rVar2.dvicApprovalText) != null) {
            textView5.setText(f0.f(this, "payment_dvic_approval_text"));
        }
        np.r rVar3 = get_binding();
        if (rVar3 != null && (textView4 = rVar3.dvicApprovalHeaderDisclaimer) != null) {
            textView4.setText(f0.f(this, "payment_dvic_approval_disclaimer"));
        }
        np.r rVar4 = get_binding();
        if (rVar4 != null && (checkBox = rVar4.dvicSaveCardToProfile) != null) {
            checkBox.setText(f0.f(this, "payment_save_to_profile_compact"));
        }
        np.r rVar5 = get_binding();
        if (rVar5 != null && (button = rVar5.dvicSavePaymentCard) != null) {
            button.setText(f0.f(this, "payment_continue_button"));
        }
        b bVar = this.saveDvicListener;
        b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
            bVar = null;
        }
        bVar.b(f0.k(this, "payment_save_dvic_header", new Object[0]));
        np.r rVar6 = get_binding();
        if (rVar6 != null && (textView3 = rVar6.dvicCardIssuerTitle) != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            textView3.setText(f0.j(contextRequireContext, "payment_save_dvic_header", new Object[0]));
        }
        np.r rVar7 = get_binding();
        if (rVar7 != null && (appCompatImageView = rVar7.dvicCardImageHolder) != null) {
            appCompatImageView.setContentDescription(f0.f(this, "payment_disney_visa_card"));
        }
        np.r rVar8 = get_binding();
        if (rVar8 != null && (textView2 = rVar8.dvicCardIssuerTitle) != null) {
            textView2.setContentDescription(f0.f(this, "payment_save_dvic_header_content"));
        }
        np.r rVar9 = get_binding();
        if (rVar9 != null && (textView = rVar9.dvicTokenTxtViewPrefix) != null) {
            textView.setContentDescription(f0.f(this, "payment_ending_in"));
        }
        v30.c cVar = this.paymentViewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        cVar.m0().observe(getViewLifecycleOwner(), new z(new Function1() { // from class: p30.s8
            public final Object invoke(Object obj) {
                return com.disney.wdpro.paymentsui.fragments.r.C2(this.a, (Unit) obj);
            }
        }));
        final np.r rVar10 = get_binding();
        if (rVar10 != null) {
            v30.c cVar2 = this.paymentViewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar2 = null;
            }
            cVar2.k0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.t8
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.r.D2(this.a, (DisplayCard) obj);
                }
            });
            rVar10.dvicSaveCardToProfile.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: p30.u8
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    com.disney.wdpro.paymentsui.fragments.r.E2(rVar10, this, compoundButton, z);
                }
            });
            rVar10.dvicSavePaymentCard.setOnClickListener(new View.OnClickListener() { // from class: p30.v8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.r.F2(this.a, view);
                }
            });
        }
        b bVar3 = this.saveDvicListener;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveDvicListener");
        } else {
            bVar2 = bVar3;
        }
        bVar2.c(false);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = np.r.c(inflater, container, false);
        np.r rVar = get_binding();
        if (rVar != null) {
            return rVar.b();
        }
        return null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }
}
