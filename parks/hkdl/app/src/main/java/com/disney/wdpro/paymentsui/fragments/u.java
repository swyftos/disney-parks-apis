package com.disney.wdpro.paymentsui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r30.DisplayCard;
import t30.f0;
import t30.g0;
import t30.v;
import u30.y;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 <2\u00020\u0001:\u0002=>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00100\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u0004\u0018\u00010\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/u;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "inject", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lnp/s;", "_binding", "Lnp/s;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lu30/y;", "walletAdapter", "Lu30/y;", "x2", "()Lu30/y;", "E2", "(Lu30/y;)V", "Lv30/c;", "paymentViewModel", "Lv30/c;", "Lv30/a;", "creditViewModel", "Lv30/a;", "Lcom/disney/wdpro/paymentsui/fragments/u$b;", "walletListener", "Lcom/disney/wdpro/paymentsui/fragments/u$b;", "", "isFullScreen", "Z", "v2", "()Lnp/s;", "binding", "Lv30/d;", "payViewModelFactory", "Lv30/d;", "w2", "()Lv30/d;", "setPayViewModelFactory", "(Lv30/d;)V", "Companion", "a", "b", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalletFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletFragment.kt\ncom/disney/wdpro/paymentsui/fragments/WalletFragment\n+ 2 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,322:1\n25#2,11:323\n52#2:337\n52#2:338\n774#3:334\n865#3,2:335\n774#3:339\n865#3,2:340\n774#3:342\n865#3,2:343\n1869#3,2:345\n*S KotlinDebug\n*F\n+ 1 WalletFragment.kt\ncom/disney/wdpro/paymentsui/fragments/WalletFragment\n*L\n85#1:323,11\n295#1:337\n296#1:338\n289#1:334\n289#1:335,2\n209#1:339\n209#1:340,2\n211#1:342\n211#1:343,2\n220#1:345,2\n*E\n"})
public final class u extends com.disney.wdpro.commons.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private np.s _binding;
    private v30.a creditViewModel;
    private boolean isFullScreen;
    private v30.c paymentViewModel;

    @Inject
    public u1.c viewModelFactory;
    public y walletAdapter;
    private b walletListener;

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.u$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/u$a;", "", "<init>", "()V", "Lr30/b;", "pendingNewRewardsCard", "", "title", "walletHeader", "Lcom/disney/wdpro/paymentsui/fragments/u;", "a", "(Lr30/b;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/paymentsui/fragments/u;", "c", "()Lcom/disney/wdpro/paymentsui/fragments/u;", "PENDING_NEW_REWARDS_CARD_KEY", "Ljava/lang/String;", "CUSTOM_TITLE_KEY", "CUSTOM_WALLET_HEADER_KEY", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ u b(Companion companion, DisplayCard displayCard, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                displayCard = null;
            }
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            return companion.a(displayCard, str, str2);
        }

        public final u a(DisplayCard pendingNewRewardsCard, String title, String walletHeader) {
            u uVar = new u();
            Bundle bundle = new Bundle();
            bundle.putSerializable("PENDING_NEW_REWARDS_CARD_KEY", pendingNewRewardsCard);
            bundle.putString("CUSTOM_TITLE_KEY", title);
            bundle.putString("CUSTOM_WALLET_HEADER_KEY", walletHeader);
            uVar.setArguments(bundle);
            return uVar;
        }

        public final u c() {
            u uVar = new u();
            Bundle bundle = new Bundle();
            bundle.putBoolean("navigateFromWallet", true);
            uVar.setArguments(bundle);
            return uVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H&¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0004H&¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0004H&¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0013\u0010\nJ\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0014\u0010\nJ\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0015\u0010\nJ\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H&¢\u0006\u0004\b\u001a\u0010\u000fJ+\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u001dH&¢\u0006\u0004\b\u001f\u0010 ¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/u$b;", "Lt30/v;", "", "title", "", "b", "(Ljava/lang/String;)V", "Lr30/b;", "displayCard", "a2", "(Lr30/b;)V", "pendingNewRewardsCard", "I", "(Lr30/b;Ljava/lang/String;)V", "l1", "()V", "x0", "E", "r1", "H1", "Q1", "X1", "", "compact", "c", "(Z)V", "q", "Ln30/c;", "event", "", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b extends v {
        void E();

        void H1(DisplayCard displayCard);

        void I(DisplayCard pendingNewRewardsCard, String title);

        void Q1(DisplayCard displayCard);

        void X1(DisplayCard displayCard);

        void a(n30.c event, Map<String, String> contextMap);

        void a2(DisplayCard displayCard);

        void b(String title);

        void c(boolean compact);

        void l1();

        void q();

        void r1();

        void x0();
    }

    @Metadata(k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[g30.a.values().length];
            try {
                iArr[g30.a.DVIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[g30.a.REWARDS_CARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[g30.a.GIFT_CARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A2(u uVar, DisplayCard displayCard, RecyclerView recyclerView, DisplayCard displayCard2, DisplayCard displayCard3) {
        v30.c cVar;
        b bVar = uVar.walletListener;
        b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            bVar = null;
        }
        bVar.a(n30.c.CheckoutPaymentWalletAddPayment, MapsKt.emptyMap());
        if (uVar.isFullScreen) {
            b bVar3 = uVar.walletListener;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                bVar2 = bVar3;
            }
            bVar2.l1();
        } else if (displayCard != null) {
            b bVar4 = uVar.walletListener;
            if (bVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                bVar2 = bVar4;
            }
            bVar2.I(displayCard, f0.f(uVar, "payment_enter_backup_payment"));
        } else {
            v30.c cVar2 = uVar.paymentViewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar2 = null;
            }
            cVar2.j1();
            if (displayCard2 != null && displayCard2.getDetails().e() == g30.a.CREDIT_CARD && !t30.d.v(displayCard2)) {
                v30.c cVar3 = uVar.paymentViewModel;
                if (cVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar = null;
                } else {
                    cVar = cVar3;
                }
                v30.c.L(cVar, displayCard2, false, false, 6, null);
            }
            b bVar5 = uVar.walletListener;
            if (bVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                bVar2 = bVar5;
            }
            bVar2.l1();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B2(u uVar, DisplayCard displayCard, List list) {
        ArrayList arrayList;
        y yVarX2 = uVar.x2();
        if (displayCard == null) {
            Intrinsics.checkNotNull(list);
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((DisplayCard) obj).getDetails().e() != g30.a.DVIC) {
                    arrayList.add(obj);
                }
            }
        } else {
            Intrinsics.checkNotNull(list);
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                DisplayCard displayCard2 = (DisplayCard) obj2;
                if (displayCard2.getDetails().e() != g30.a.REWARDS_CARD || displayCard2.getDetails().e() != g30.a.DVIC || displayCard2.getDetails().e() != g30.a.GIFT_CARD) {
                    arrayList.add(obj2);
                }
            }
        }
        yVarX2.a0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C2(RecyclerView recyclerView, u uVar, List list) {
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            uVar.x2().W((DisplayCard) it.next());
        }
        DisplayCard displayCard = (DisplayCard) CollectionsKt.firstOrNull(list);
        if (displayCard != null) {
            if (displayCard.getDetails().e() == g30.a.CREDIT_CARD) {
                uVar.x2().X(displayCard);
                return;
            } else if (displayCard.getDetails().e() == g30.a.GIFT_CARD) {
                uVar.x2().Y(displayCard);
                return;
            } else {
                uVar.x2().Z(displayCard);
                return;
            }
        }
        DisplayCard displayCard2 = (DisplayCard) CollectionsKt.firstOrNull(uVar.x2().S());
        if (displayCard2 != null) {
            if (displayCard2.getDetails().e() == g30.a.CREDIT_CARD) {
                uVar.x2().X(displayCard2);
            } else if (displayCard2.getDetails().e() == g30.a.GIFT_CARD) {
                uVar.x2().Y(displayCard2);
            } else {
                uVar.x2().Z(displayCard2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    public static final void D2(u uVar, DisplayCard displayCard, View view) {
        v30.c cVar;
        String strX;
        DisplayCard displayCardP = uVar.x2().getSelectedCreditCard();
        DisplayCard displayCardR = uVar.x2().getSelectedRewardsCard();
        b bVar = null;
        if (displayCardP != null) {
            b bVar2 = uVar.walletListener;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                bVar2 = null;
            }
            bVar2.a(n30.c.CheckoutPaymentWalletReviewPayment, MapsKt.emptyMap());
            if (uVar.isFullScreen) {
                v30.c cVar2 = uVar.paymentViewModel;
                if (cVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar2 = null;
                }
                cVar2.h0().removeObservers(uVar.getViewLifecycleOwner());
            }
            v30.c cVar3 = uVar.paymentViewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar3 = null;
            }
            cVar3.j1();
            boolean z = uVar.isFullScreen && displayCardP.getIsCardOnFile() && t30.e.INSTANCE.x().v() && ((strX = displayCardP.getDetails().x()) == null || strX.length() == 0);
            v30.c cVar4 = uVar.paymentViewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar4 = null;
            }
            if (t30.d.w(cVar4, uVar.x2().getSelectedCreditCard() == null)) {
                cVar = uVar.paymentViewModel;
                if (cVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar = null;
                }
                cVar.K(displayCardP, !z, true);
            } else {
                v30.c cVar5 = uVar.paymentViewModel;
                if (cVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                    cVar5 = null;
                }
                if (!t30.k.b((Double) cVar5.h1().getValue())) {
                    cVar = uVar.paymentViewModel;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                        cVar = null;
                    }
                    cVar.K(displayCardP, !z, true);
                }
            }
            if (uVar.isFullScreen) {
                v30.a aVar = uVar.creditViewModel;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("creditViewModel");
                    aVar = null;
                }
                aVar.L().setValue(displayCardP);
            }
        }
        if (t30.e.INSTANCE.G()) {
            b bVar3 = uVar.walletListener;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                bVar = bVar3;
            }
            bVar.q();
            return;
        }
        if (displayCardR != null) {
            b bVar4 = uVar.walletListener;
            if (bVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                bVar = bVar4;
            }
            bVar.H1(displayCardR);
            return;
        }
        if (displayCard == null) {
            b bVar5 = uVar.walletListener;
            if (bVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                bVar = bVar5;
            }
            bVar.E();
            return;
        }
        v30.c cVar6 = uVar.paymentViewModel;
        if (cVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar6 = null;
        }
        cVar6.i1();
        v30.c cVar7 = uVar.paymentViewModel;
        if (cVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar7 = null;
        }
        cVar7.N(displayCard);
        b bVar6 = uVar.walletListener;
        if (bVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
        } else {
            bVar = bVar6;
        }
        bVar.x0();
    }

    private final void inject() {
        w2();
        this.paymentViewModel = (v30.c) v1.d(requireActivity(), (u1.c) null).a(v30.c.class);
        this.creditViewModel = (v30.a) v1.d(requireActivity(), getViewModelFactory()).a(v30.a.class);
    }

    /* JADX INFO: renamed from: v2, reason: from getter */
    private final np.s get_binding() {
        return this._binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y2(u uVar, DisplayCard displayCard) {
        com.disney.wdpro.payments.models.c details;
        Intrinsics.checkNotNullParameter(displayCard, "it");
        b bVar = uVar.walletListener;
        b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            bVar = null;
        }
        bVar.a(n30.c.CheckoutPaymentWalletEdit, MapsKt.emptyMap());
        g30.a aVarE = displayCard.getDetails().e();
        int i = aVarE == null ? -1 : c.$EnumSwitchMapping$0[aVarE.ordinal()];
        if (i == 1) {
            b bVar3 = uVar.walletListener;
            if (bVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                bVar2 = bVar3;
            }
            bVar2.r1();
        } else if (i == 2) {
            b bVar4 = uVar.walletListener;
            if (bVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                bVar2 = bVar4;
            }
            bVar2.Q1(displayCard);
        } else if (i != 3) {
            v30.c cVar = uVar.paymentViewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar = null;
            }
            DisplayCard displayCard2 = (DisplayCard) cVar.k0().getValue();
            if (Intrinsics.areEqual((displayCard2 == null || (details = displayCard2.getDetails()) == null) ? null : details.o(), displayCard.getDetails().o())) {
                b bVar5 = uVar.walletListener;
                if (bVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                } else {
                    bVar2 = bVar5;
                }
                bVar2.r1();
            } else {
                b bVar6 = uVar.walletListener;
                if (bVar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                } else {
                    bVar2 = bVar6;
                }
                bVar2.a2(displayCard);
            }
        } else {
            b bVar7 = uVar.walletListener;
            if (bVar7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            } else {
                bVar2 = bVar7;
            }
            bVar2.X1(displayCard);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    public static final Unit z2(u uVar, np.s sVar, boolean z) {
        b bVar = uVar.walletListener;
        v30.c cVar = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            bVar = null;
        }
        bVar.a(n30.c.CheckoutPaymentWalletSelectPayment, MapsKt.emptyMap());
        v30.c cVar2 = uVar.paymentViewModel;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar2 = null;
        }
        List list = (List) cVar2.i0().getValue();
        if (list == null || t30.j.f(list, g30.b.SV) != 0) {
            sVar.selectCardButton.setEnabled(z);
        } else {
            v30.c cVar3 = uVar.paymentViewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar3 = null;
            }
            List list2 = (List) cVar3.h0().getValue();
            if (list2 == null || !(!list2.isEmpty())) {
                v30.c cVar4 = uVar.paymentViewModel;
                if (cVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                } else {
                    cVar = cVar4;
                }
                List list3 = (List) cVar.I0().getValue();
                if (list3 == null || !(!list3.isEmpty())) {
                    sVar.selectCardButton.setEnabled(false);
                } else {
                    sVar.selectCardButton.setEnabled(z);
                }
            } else {
                sVar.selectCardButton.setEnabled(z);
            }
        }
        return Unit.INSTANCE;
    }

    public final void E2(y yVar) {
        Intrinsics.checkNotNullParameter(yVar, "<set-?>");
        this.walletAdapter = yVar;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        String strF;
        LinearLayout linearLayout;
        TextView textView;
        LinearLayout linearLayout2;
        Button button;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        RecyclerView recyclerView;
        LinearLayout linearLayout3;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        b parentFragment = getParentFragment();
        if (parentFragment == null) {
            if (!(requireActivity() instanceof b)) {
                throw new RuntimeException(getContext() + " must implement " + b.class.getSimpleName());
            }
            b bVarRequireActivity = requireActivity();
            if (bVarRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.WalletFragment.WalletListener");
            }
            parentFragment = bVarRequireActivity;
        } else if (!(parentFragment instanceof b)) {
            throw new RuntimeException("Parent fragment must implement " + b.class.getSimpleName());
        }
        b bVar = parentFragment;
        this.walletListener = bVar;
        Bundle arguments = getArguments();
        if (arguments == null || (strF = arguments.getString("CUSTOM_TITLE_KEY")) == null) {
            strF = f0.f(this, "payment_wallet_section_header");
        }
        bVar.b(strF);
        Bundle arguments2 = getArguments();
        boolean z = false;
        boolean z2 = arguments2 != null ? arguments2.getBoolean("navigateFromWallet") : false;
        this.isFullScreen = z2;
        if (z2) {
            np.s sVar = get_binding();
            if (sVar != null && (linearLayout3 = sVar.walletFragmentLayout) != null) {
                linearLayout3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            }
            np.s sVar2 = get_binding();
            if (sVar2 != null && (recyclerView = sVar2.walletRecyclerView) != null) {
                recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1, 1.0f));
            }
        }
        Bundle arguments3 = getArguments();
        b bVar2 = null;
        Serializable serializable = arguments3 != null ? arguments3.getSerializable("PENDING_NEW_REWARDS_CARD_KEY") : null;
        final DisplayCard displayCard = serializable instanceof DisplayCard ? (DisplayCard) serializable : null;
        t30.e eVar = t30.e.INSTANCE;
        eVar.p();
        np.s sVar3 = get_binding();
        if (sVar3 != null && (textView4 = sVar3.walletReloadConfirmLabel) != null) {
            textView4.setText(f0.f(this, "payment_reload_wallet_card_label"));
        }
        np.s sVar4 = get_binding();
        if (sVar4 != null && (textView3 = sVar4.walletPartialFailureLabel) != null) {
            textView3.setText(f0.f(this, "payment_reload_wallet_error_card_label"));
        }
        np.s sVar5 = get_binding();
        if (sVar5 != null && (textView2 = sVar5.walletSelectionLabel) != null) {
            textView2.setText(f0.f(this, "payment_select_wallet_card_label"));
        }
        np.s sVar6 = get_binding();
        if (sVar6 != null && (button = sVar6.selectCardButton) != null) {
            button.setText(f0.f(this, "payment_select_button_text"));
        }
        eVar.p();
        v30.c cVar = this.paymentViewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar = null;
        }
        List list = (List) cVar.h0().getValue();
        if (list != null && list.isEmpty()) {
            v30.c cVar2 = this.paymentViewModel;
            if (cVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar2 = null;
            }
            List list2 = (List) cVar2.I0().getValue();
            if (list2 != null && list2.isEmpty() && !eVar.G()) {
                if (eVar.M() || eVar.L()) {
                    b bVar3 = this.walletListener;
                    if (bVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                    } else {
                        bVar2 = bVar3;
                    }
                    bVar2.x0();
                    return;
                }
                b bVar4 = this.walletListener;
                if (bVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("walletListener");
                } else {
                    bVar2 = bVar4;
                }
                bVar2.l1();
                return;
            }
        }
        if (eVar.N()) {
            np.s sVar7 = get_binding();
            if (sVar7 != null && (linearLayout2 = sVar7.walletPartialFailureLayout) != null) {
                linearLayout2.setVisibility(0);
            }
            eVar.p();
        } else if (eVar.M()) {
            eVar.m0(false);
            np.s sVar8 = get_binding();
            if (sVar8 != null && (textView = sVar8.walletReloadConfirmLabel) != null) {
                eVar.p();
                textView.setText(f0.f(this, "payment_reload_wallet_card_label"));
            }
            np.s sVar9 = get_binding();
            if (sVar9 != null && (linearLayout = sVar9.walletReloadIndicator) != null) {
                linearLayout.setVisibility(0);
            }
        }
        final np.s sVar10 = get_binding();
        if (sVar10 != null) {
            final RecyclerView recyclerView2 = sVar10.walletRecyclerView;
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
            Bundle arguments4 = getArguments();
            String string = arguments4 != null ? arguments4.getString("CUSTOM_WALLET_HEADER_KEY") : null;
            if (string == null) {
                string = "";
            }
            E2(new y(string, new Function1() { // from class: p30.f9
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.u.y2(this.a, (DisplayCard) obj);
                }
            }, new Function1() { // from class: p30.g9
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.u.z2(this.a, sVar10, ((Boolean) obj).booleanValue());
                }
            }, new Function2() { // from class: p30.h9
                public final Object invoke(Object obj, Object obj2) {
                    return com.disney.wdpro.paymentsui.fragments.u.A2(this.a, displayCard, recyclerView2, (DisplayCard) obj, (DisplayCard) obj2);
                }
            }));
            v30.c cVar3 = this.paymentViewModel;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar3 = null;
            }
            cVar3.I0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.i9
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.u.B2(this.a, displayCard, (List) obj);
                }
            });
            v30.c cVar4 = this.paymentViewModel;
            if (cVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar4 = null;
            }
            cVar4.h0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.j9
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.u.C2(recyclerView2, this, (List) obj);
                }
            });
            sVar10.selectCardButton.setOnClickListener(new View.OnClickListener() { // from class: p30.k9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.u.D2(this.a, displayCard, view);
                }
            });
            recyclerView2.setAdapter(x2());
        }
        b bVar5 = this.walletListener;
        if (bVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
            bVar5 = null;
        }
        bVar5.c(false);
        v30.c cVar5 = this.paymentViewModel;
        if (cVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar5 = null;
        }
        List list3 = (List) cVar5.I0().getValue();
        int size = list3 != null ? list3.size() : 0;
        v30.c cVar6 = this.paymentViewModel;
        if (cVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
            cVar6 = null;
        }
        List list4 = (List) cVar6.I0().getValue();
        if (list4 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list4) {
                if (t30.d.v((DisplayCard) obj)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() == 0) {
                z = true;
            }
        }
        boolean z3 = !z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        b bVar6 = this.walletListener;
        if (bVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("walletListener");
        } else {
            bVar2 = bVar6;
        }
        g0.M(linkedHashMap, size, z3, bVar2);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = np.s.c(inflater, container, false);
        np.s sVar = get_binding();
        if (sVar != null) {
            return sVar.b();
        }
        return null;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final v30.d w2() {
        Intrinsics.throwUninitializedPropertyAccessException("payViewModelFactory");
        return null;
    }

    public final y x2() {
        y yVar = this.walletAdapter;
        if (yVar != null) {
            return yVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("walletAdapter");
        return null;
    }
}
