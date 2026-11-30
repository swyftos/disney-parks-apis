package com.disney.wdpro.commons.viewmodels;

import android.content.Context;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.commons.BaseFragment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0007H&¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u00028\u0000X\u0082.¢\u0006\u0004\n\u0002\u0010\rR\u0014\u0010\u0016\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/commons/viewmodels/ViewModelFragment;", "V", "", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory$android_ref_commons_release", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory$android_ref_commons_release", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "viewModelImpl", "Ljava/lang/Object;", "getOrCreateViewModel", "factory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)Ljava/lang/Object;", "injectThis", "", "onAttach", "context", "Landroid/content/Context;", "viewModel", "getViewModel", "()Ljava/lang/Object;", "android-ref-commons_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ViewModelFragment<V> extends BaseFragment {

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    private V viewModelImpl;

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    public abstract V getOrCreateViewModel(ViewModelProvider.Factory factory);

    protected final V getViewModel() {
        V v = this.viewModelImpl;
        if (v != null) {
            return v;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelImpl");
        return (V) Unit.INSTANCE;
    }

    public final ViewModelProvider.Factory getViewModelFactory$android_ref_commons_release() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void injectThis() {
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        injectThis();
        this.viewModelImpl = getOrCreateViewModel(getViewModelFactory$android_ref_commons_release());
    }

    public final void setViewModelFactory$android_ref_commons_release(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
