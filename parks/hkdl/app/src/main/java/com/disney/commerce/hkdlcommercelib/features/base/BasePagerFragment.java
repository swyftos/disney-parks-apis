package com.disney.commerce.hkdlcommercelib.features.base;

import android.view.LayoutInflater;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceBasePagerFragmentBinding;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.google.android.material.tabs.TabLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H&¢\u0006\u0004\b\u0013\u0010\u0007J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/base/BasePagerFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceBasePagerFragmentBinding;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "getAnalyticsPageName", "()Ljava/lang/String;", "Landroid/view/LayoutInflater;", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceBasePagerFragmentBinding;", "Landroidx/viewpager2/adapter/a;", "createPagerFragmentAdapter", "()Landroidx/viewpager2/adapter/a;", C4Constants.LogDomain.DEFAULT, "index", "tabName", "(I)Ljava/lang/String;", "title", C4Constants.LogDomain.DEFAULT, "onViewCreated", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceBasePagerFragmentBinding;)V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class BasePagerFragment extends HKDLBaseFragment<CommerceBasePagerFragmentBinding> {
    public static final int $stable = HKDLBaseFragment.$stable;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(BasePagerFragment basePagerFragment, TabLayout.f fVar, int i) {
        Intrinsics.checkNotNullParameter(fVar, "tab");
        fVar.u(basePagerFragment.tabName(i));
    }

    public abstract androidx.viewpager2.adapter.a createPagerFragmentAdapter();

    public String getAnalyticsPageName() {
        return C4Constants.LogDomain.DEFAULT;
    }

    public abstract String tabName(int index);

    public abstract String title();

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public CommerceBasePagerFragmentBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        CommerceBasePagerFragmentBinding commerceBasePagerFragmentBindingInflate = CommerceBasePagerFragmentBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceBasePagerFragmentBindingInflate, "inflate(...)");
        return commerceBasePagerFragmentBindingInflate;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(CommerceBasePagerFragmentBinding commerceBasePagerFragmentBinding) {
        Intrinsics.checkNotNullParameter(commerceBasePagerFragmentBinding, "<this>");
        commerceBasePagerFragmentBinding.viewPager.setAdapter(createPagerFragmentAdapter());
        new com.google.android.material.tabs.d(getBinding().tabLayout, getBinding().viewPager, new com.google.android.material.tabs.d.b() { // from class: com.disney.commerce.hkdlcommercelib.features.base.a
            public final void F0(TabLayout.f fVar, int i) {
                BasePagerFragment.onViewCreated$lambda$0(this.a, fVar, i);
            }
        }).a();
        TabLayout tabLayout = commerceBasePagerFragmentBinding.tabLayout;
        Intrinsics.checkNotNullExpressionValue(tabLayout, "tabLayout");
        ViewKt.applyDisneyStyle(tabLayout);
    }
}
