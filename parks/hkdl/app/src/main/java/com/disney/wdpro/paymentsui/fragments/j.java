package com.disney.wdpro.paymentsui.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import t30.f0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 22\u00020\u0001:\u000234B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0003R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u0004\u0018\u00010\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00065"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/j;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "", "inject", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onDestroyView", "Lnp/k;", "_binding", "Lnp/k;", "Lcom/disney/wdpro/paymentsui/fragments/j$a;", "addressListCompactNavigationListener", "Lcom/disney/wdpro/paymentsui/fragments/j$a;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lv30/a;", "creditCardEntryViewModel", "Lv30/a;", "Lv30/c;", "paymentViewModel", "Lv30/c;", "v2", "()Lnp/k;", "binding", "Lv30/d;", "payViewModelFactory", "Lv30/d;", "w2", "()Lv30/d;", "setPayViewModelFactory", "(Lv30/d;)V", "Companion", "b", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddressListCompactFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddressListCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment\n+ 2 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,121:1\n25#2,11:122\n52#2:133\n52#2:134\n1#3:135\n*S KotlinDebug\n*F\n+ 1 AddressListCompactFragment.kt\ncom/disney/wdpro/paymentsui/fragments/AddressListCompactFragment\n*L\n56#1:122,11\n109#1:133\n110#1:134\n*E\n"})
public final class j extends com.disney.wdpro.commons.f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private np.k _binding;
    private a addressListCompactNavigationListener;
    private v30.a creditCardEntryViewModel;
    private v30.c paymentViewModel;

    @Inject
    public u1.c viewModelFactory;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/j$a;", "", "Lcom/disney/wdpro/payments/models/a;", "address", "", "P", "(Lcom/disney/wdpro/payments/models/a;)V", "", "title", "b", "(Ljava/lang/String;)V", "navigateBack", "()V", "Ln30/c;", "event", "", "contextMap", "a", "(Ln30/c;Ljava/util/Map;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void P(com.disney.wdpro.payments.models.a address);

        void a(n30.c event, Map<String, String> contextMap);

        void b(String title);

        void navigateBack();
    }

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.fragments.j$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/paymentsui/fragments/j$b;", "", "<init>", "()V", "Lcom/disney/wdpro/paymentsui/fragments/j;", "a", "()Lcom/disney/wdpro/paymentsui/fragments/j;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final j a() {
            return new j();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A2(u30.d dVar, com.disney.wdpro.payments.models.a aVar) {
        dVar.N(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B2(j jVar, View view) {
        a aVar = jVar.addressListCompactNavigationListener;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
            aVar = null;
        }
        aVar.a(n30.c.CheckoutPaymentAddAddressListItem, MapsKt.emptyMap());
        a aVar2 = jVar.addressListCompactNavigationListener;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
            aVar2 = null;
        }
        aVar2.P(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C2(j jVar, u30.d dVar, View view) {
        a aVar = jVar.addressListCompactNavigationListener;
        a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
            aVar = null;
        }
        aVar.a(n30.c.CheckoutPaymentSelectAddressListItemSave, MapsKt.emptyMap());
        com.disney.wdpro.payments.models.a selectedAddress = dVar.getSelectedAddress();
        if (selectedAddress != null) {
            v30.a aVar3 = jVar.creditCardEntryViewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar3 = null;
            }
            aVar3.C0(selectedAddress);
        }
        a aVar4 = jVar.addressListCompactNavigationListener;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
        } else {
            aVar2 = aVar4;
        }
        aVar2.navigateBack();
    }

    private final void inject() {
        this.creditCardEntryViewModel = (v30.a) v1.d(requireActivity(), getViewModelFactory()).a(v30.a.class);
        w2();
        this.paymentViewModel = (v30.c) v1.d(requireActivity(), (u1.c) null).a(v30.c.class);
    }

    /* JADX INFO: renamed from: v2, reason: from getter */
    private final np.k get_binding() {
        return this._binding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x2(j jVar, com.disney.wdpro.payments.models.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        a aVar2 = jVar.addressListCompactNavigationListener;
        a aVar3 = null;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
            aVar2 = null;
        }
        aVar2.a(n30.c.CheckoutPaymentSelectEditAddressListItem, MapsKt.emptyMap());
        a aVar4 = jVar.addressListCompactNavigationListener;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
        } else {
            aVar3 = aVar4;
        }
        aVar3.P(aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y2(j jVar) {
        a aVar = jVar.addressListCompactNavigationListener;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
            aVar = null;
        }
        aVar.a(n30.c.CheckoutPaymentSelectAddressListItem, MapsKt.emptyMap());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z2(u30.d dVar, List list) {
        Intrinsics.checkNotNull(list);
        dVar.M(t30.c.a(list));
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
        LinearLayout linearLayout;
        Button button;
        TextView textView;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        inject();
        a parentFragment = getParentFragment();
        if (parentFragment != null) {
            if (!(parentFragment instanceof a)) {
                throw new RuntimeException("Parent fragment must implement " + a.class.getSimpleName());
            }
        } else {
            if (!(requireActivity() instanceof a)) {
                throw new RuntimeException(getContext() + " must implement " + a.class.getSimpleName());
            }
            a aVarRequireActivity = requireActivity();
            if (aVarRequireActivity == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.disney.wdpro.paymentsui.fragments.AddressListCompactFragment.AddressListCompactNavigationListener");
            }
            parentFragment = aVarRequireActivity;
        }
        a aVar = parentFragment;
        this.addressListCompactNavigationListener = aVar;
        aVar.b(f0.f(this, "payment_address_list_section_header"));
        np.k kVar = get_binding();
        if (kVar != null && (textView = kVar.addNewAddressText) != null) {
            textView.setText(f0.f(this, "payment_add_new_address"));
        }
        np.k kVar2 = get_binding();
        if (kVar2 != null && (button = kVar2.selectAddressButton) != null) {
            button.setText(f0.f(this, "payment_select_address_button_text"));
        }
        np.k kVar3 = get_binding();
        if (kVar3 != null && (linearLayout = kVar3.addNewAddressButton) != null) {
            linearLayout.setContentDescription(f0.f(this, "payment_add_new_address_button"));
        }
        np.k kVar4 = get_binding();
        a aVar2 = null;
        if (kVar4 != null) {
            RecyclerView recyclerView = kVar4.addressRecyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setHasFixedSize(true);
            Context context = recyclerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerView.s(new u30.m(context));
            final u30.d dVar = new u30.d(new Function1() { // from class: p30.a6
                public final Object invoke(Object obj) {
                    return com.disney.wdpro.paymentsui.fragments.j.x2(this.a, (com.disney.wdpro.payments.models.a) obj);
                }
            }, new Function0() { // from class: p30.b6
                public final Object invoke() {
                    return com.disney.wdpro.paymentsui.fragments.j.y2(this.a);
                }
            });
            recyclerView.setAdapter(dVar);
            v30.c cVar = this.paymentViewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paymentViewModel");
                cVar = null;
            }
            cVar.Z().observe(getViewLifecycleOwner(), new s0() { // from class: p30.c6
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.j.z2(dVar, (List) obj);
                }
            });
            v30.a aVar3 = this.creditCardEntryViewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("creditCardEntryViewModel");
                aVar3 = null;
            }
            aVar3.c0().observe(getViewLifecycleOwner(), new s0() { // from class: p30.d6
                public final void onChanged(Object obj) {
                    com.disney.wdpro.paymentsui.fragments.j.A2(dVar, (com.disney.wdpro.payments.models.a) obj);
                }
            });
            kVar4.addNewAddressButton.setOnClickListener(new View.OnClickListener() { // from class: p30.e6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.j.B2(this.a, view);
                }
            });
            kVar4.selectAddressButton.setOnClickListener(new View.OnClickListener() { // from class: p30.f6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.paymentsui.fragments.j.C2(this.a, dVar, view);
                }
            });
        }
        a aVar4 = this.addressListCompactNavigationListener;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addressListCompactNavigationListener");
        } else {
            aVar2 = aVar4;
        }
        aVar2.a(n30.c.CheckoutPaymentAddressList, MapsKt.emptyMap());
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = np.k.c(inflater, container, false);
        np.k kVar = get_binding();
        if (kVar != null) {
            return kVar.b();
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
}
