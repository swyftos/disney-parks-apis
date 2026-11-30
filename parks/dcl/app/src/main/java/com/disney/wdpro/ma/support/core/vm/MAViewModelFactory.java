package com.disney.wdpro.ma.support.core.vm;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import dagger.Lazy;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MAViewModelFactory.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0015\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\u0006J%\u0010\u0007\u001a\u0002H\b\"\b\b\u0001\u0010\b*\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\nH\u0016¢\u0006\u0002\u0010\u000bR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "VM", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "viewModelLazy", "Ldagger/Lazy;", "(Ldagger/Lazy;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "T", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "ma-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MAViewModelFactory<VM extends ViewModel> implements ViewModelProvider.Factory {
    private final Lazy<VM> viewModelLazy;

    @Inject
    public MAViewModelFactory(Lazy<VM> viewModelLazy) {
        Intrinsics.checkNotNullParameter(viewModelLazy, "viewModelLazy");
        this.viewModelLazy = viewModelLazy;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        VM vm = this.viewModelLazy.get();
        Intrinsics.checkNotNull(vm, "null cannot be cast to non-null type T of com.disney.wdpro.ma.support.core.vm.MAViewModelFactory.create");
        return vm;
    }
}
