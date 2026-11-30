package com.disney.commerce.hkdlcommercelib.features.mypurchase.guest;

import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.q1;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceBottomButtonsBinding;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceGuestNamingBinding;
import com.disney.commerce.hkdlcommercelib.models.ui.ButtonConfig;
import com.disney.commerce.hkdlcommercelib.models.ui.ButtonConfigKt;
import com.disney.hkdlcore.extensions.MarginDecoration;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\u00020\f*\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0004R\u001b\u0010\u0015\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R-\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t0\u00170\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0012\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestNamingFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceGuestNamingBinding;", "<init>", "()V", "Landroid/view/LayoutInflater;", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceGuestNamingBinding;", C4Constants.LogDomain.DEFAULT, "getAnalyticsPageName", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "onViewCreated", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceGuestNamingBinding;)V", "observeViewModel", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestNamingAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "getAdapter", "()Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestNamingAdapter;", "adapter", "Landroidx/lifecycle/r0;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "inputs$delegate", "getInputs", "()Landroidx/lifecycle/r0;", "inputs", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nGuestNamingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestNamingFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestNamingFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,70:1\n1#2:71\n1761#3,3:72\n*S KotlinDebug\n*F\n+ 1 GuestNamingFragment.kt\ncom/disney/commerce/hkdlcommercelib/features/mypurchase/guest/GuestNamingFragment\n*L\n54#1:72,3\n*E\n"})
public final class GuestNamingFragment extends HKDLBaseFragment<CommerceGuestNamingBinding> {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.f
        public final Object invoke() {
            return GuestNamingFragment.adapter_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: inputs$delegate, reason: from kotlin metadata */
    private final Lazy inputs = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.g
        public final Object invoke() {
            return GuestNamingFragment.inputs_delegate$lambda$0();
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final GuestNamingAdapter adapter_delegate$lambda$0(GuestNamingFragment guestNamingFragment) {
        return new GuestNamingAdapter(guestNamingFragment.getInputs());
    }

    private final GuestNamingAdapter getAdapter() {
        return (GuestNamingAdapter) this.adapter.getValue();
    }

    private final r0<Map<Integer, String>> getInputs() {
        return (r0) this.inputs.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 inputs_delegate$lambda$0() {
        return new r0(new LinkedHashMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeViewModel$lambda$0(Map map) {
        System.out.println(map);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$1(Map map) {
        Collection collectionValues = map.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).length() > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(GuestNamingFragment guestNamingFragment, View view) {
        Intrinsics.checkNotNullParameter(view, "$this$ButtonConfig");
        guestNamingFragment.requireActivity().onBackPressed();
        return Unit.INSTANCE;
    }

    public String getAnalyticsPageName() {
        return C4Constants.LogDomain.DEFAULT;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void observeViewModel() {
        super.observeViewModel();
        getInputs().observe(this, new GuestNamingFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.c
            public final Object invoke(Object obj) {
                return GuestNamingFragment.observeViewModel$lambda$0((Map) obj);
            }
        }));
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public CommerceGuestNamingBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        CommerceGuestNamingBinding commerceGuestNamingBindingInflate = CommerceGuestNamingBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceGuestNamingBindingInflate, "inflate(...)");
        return commerceGuestNamingBindingInflate;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(CommerceGuestNamingBinding commerceGuestNamingBinding) {
        Intrinsics.checkNotNullParameter(commerceGuestNamingBinding, "<this>");
        commerceGuestNamingBinding.toolBar.setNavbarType(new NavbarType.Close(ViewKt.localize((Fragment) this, "my_purchases_detail_name_your_friends"), null, 2, null));
        commerceGuestNamingBinding.tvLabel.setText(ViewKt.localize((Fragment) this, "my_purchases_name_your_friend_description1") + "\n\n" + ViewKt.localize((Fragment) this, "my_purchases_name_your_friend_description2"));
        commerceGuestNamingBinding.rvInput.setAdapter(getAdapter());
        RecyclerView recyclerView = commerceGuestNamingBinding.rvInput;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rvInput");
        ViewKt.replaceItemDecorations(recyclerView, new MarginDecoration(0, 0, 0, getResources().getDimensionPixelSize(R.dimen.margin_normal), 7, null));
        GuestNamingAdapter adapter = getAdapter();
        ArrayList arrayList = new ArrayList(3);
        for (int i = 0; i < 3; i++) {
            arrayList.add(StringsKt.replace$default(ViewKt.localize((Fragment) this, "my_purchases_detail_name_your_friend__Guest"), "{{#}}", String.valueOf(i), false, 4, (Object) null));
        }
        adapter.submit(arrayList);
        CommerceBottomButtonsBinding commerceBottomButtonsBinding = getBinding().bottomButtons;
        Intrinsics.checkNotNullExpressionValue(commerceBottomButtonsBinding, "bottomButtons");
        ButtonConfigKt.bind$default(commerceBottomButtonsBinding, CollectionsKt.listOf(new ButtonConfig[]{new ButtonConfig(ViewKt.localize((Fragment) this, "my_purchases_name_your_friend_update"), HyperionButton.b.PRIMARY, q1.g(getInputs(), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.d
            public final Object invoke(Object obj) {
                return Boolean.valueOf(GuestNamingFragment.onViewCreated$lambda$1((Map) obj));
            }
        }), null, 8, null), new ButtonConfig(ViewKt.localize((Fragment) this, "my_purchases_name_your_friend_cancel"), HyperionButton.b.SECONDARY, null, new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.guest.e
            public final Object invoke(Object obj) {
                return GuestNamingFragment.onViewCreated$lambda$2(this.a, (View) obj);
            }
        }, 4, null)}), 1, false, 4, null);
    }
}
