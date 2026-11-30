package com.disney.commerce.hkdlcommercelib.features.base;

import android.view.LayoutInflater;
import androidx.lifecycle.m0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.databinding.CommerceBaseRecyclerViewBinding;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.viewmodels.HKDLBaseViewModel;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\t*\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0004R(\u0010\u0011\u001a\u0010\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001a8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/base/BaseRecyclerViewFragment;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceBaseRecyclerViewBinding;", "<init>", "()V", "Landroid/view/LayoutInflater;", "layoutInflater", "createViewBinding", "(Landroid/view/LayoutInflater;)Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceBaseRecyclerViewBinding;", C4Constants.LogDomain.DEFAULT, "onViewCreated", "(Lcom/disney/commerce/hkdlcommercelib/databinding/CommerceBaseRecyclerViewBinding;)V", "Lcom/disney/hkdlcore/views/components/HKDLToolbar;", "getHKDLToolbar", "()Lcom/disney/hkdlcore/views/components/HKDLToolbar;", "observeViewModel", "Lcom/disney/hkdlcore/viewmodels/HKDLBaseViewModel;", "viewModel", "Lcom/disney/hkdlcore/viewmodels/HKDLBaseViewModel;", "getViewModel", "()Lcom/disney/hkdlcore/viewmodels/HKDLBaseViewModel;", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "refreshListener", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "getRefreshListener", "()Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;", "Landroidx/recyclerview/widget/RecyclerView$h;", "getAdapter", "()Landroidx/recyclerview/widget/RecyclerView$h;", "adapter", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class BaseRecyclerViewFragment extends HKDLBaseFragment<CommerceBaseRecyclerViewBinding> {
    public static final int $stable = 8;
    private final SwipeRefreshLayout.j refreshListener;
    private final HKDLBaseViewModel<?, ?, ?> viewModel;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeViewModel$lambda$0(BaseRecyclerViewFragment baseRecyclerViewFragment, Boolean bool) {
        SwipeRefreshLayout swipeRefreshLayout = baseRecyclerViewFragment.getBinding().refresher;
        Intrinsics.checkNotNull(bool);
        swipeRefreshLayout.setRefreshing(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public abstract RecyclerView.h<?> getAdapter();

    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, com.disney.hkdlcore.views.components.HKDLToolbar, java.lang.Object] */
    public final HKDLToolbar getHKDLToolbar() {
        ?? r1 = getBinding().toolBar;
        Intrinsics.checkNotNullExpressionValue((Object) r1, "toolBar");
        ViewKt.visible(r1);
        return r1;
    }

    public SwipeRefreshLayout.j getRefreshListener() {
        return this.refreshListener;
    }

    public HKDLBaseViewModel<?, ?, ?> getViewModel() {
        return this.viewModel;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void observeViewModel() {
        m0<Boolean> m0VarIsProcessing;
        super.observeViewModel();
        HKDLBaseViewModel<?, ?, ?> viewModel = getViewModel();
        if (viewModel == null || (m0VarIsProcessing = viewModel.isProcessing()) == null) {
            return;
        }
        m0VarIsProcessing.observe(this, new BaseRecyclerViewFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.base.b
            public final Object invoke(Object obj) {
                return BaseRecyclerViewFragment.observeViewModel$lambda$0(this.a, (Boolean) obj);
            }
        }));
    }

    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public CommerceBaseRecyclerViewBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        CommerceBaseRecyclerViewBinding commerceBaseRecyclerViewBindingInflate = CommerceBaseRecyclerViewBinding.inflate(layoutInflater);
        Intrinsics.checkNotNullExpressionValue(commerceBaseRecyclerViewBindingInflate, "inflate(...)");
        return commerceBaseRecyclerViewBindingInflate;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseFragment
    public void onViewCreated(CommerceBaseRecyclerViewBinding commerceBaseRecyclerViewBinding) {
        Intrinsics.checkNotNullParameter(commerceBaseRecyclerViewBinding, "<this>");
        commerceBaseRecyclerViewBinding.recyclerView.setAdapter(getAdapter());
        commerceBaseRecyclerViewBinding.refresher.setEnabled(getRefreshListener() != null);
        commerceBaseRecyclerViewBinding.refresher.setOnRefreshListener(getRefreshListener());
    }
}
