package com.disney.wdpro.commons.viewmodels;

import android.content.Context;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.BaseFragment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewModelFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\u00020\u00068\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/commons/viewmodels/ViewModelFragment;", "", "V", "Lcom/disney/wdpro/commons/BaseFragment;", "<init>", "()V", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/ViewModelProvider$Factory;)Ljava/lang/Object;", "", "injectThis", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory$android_ref_commons_release", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory$android_ref_commons_release", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "viewModelImpl", "Ljava/lang/Object;", "getViewModel", "()Ljava/lang/Object;", "viewModel", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public abstract class ViewModelFragment<V> extends BaseFragment {

    @Inject
    public ViewModelProvider.Factory viewModelFactory;
    private V viewModelImpl;

    public abstract V getOrCreateViewModel(ViewModelProvider.Factory factory);

    public void injectThis() {
    }

    public final ViewModelProvider.Factory getViewModelFactory$android_ref_commons_release() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        injectThis();
        this.viewModelImpl = getOrCreateViewModel(getViewModelFactory$android_ref_commons_release());
    }

    protected final V getViewModel() {
        V v = this.viewModelImpl;
        if (v != null) {
            return v;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelImpl");
        return (V) Unit.INSTANCE;
    }
}
