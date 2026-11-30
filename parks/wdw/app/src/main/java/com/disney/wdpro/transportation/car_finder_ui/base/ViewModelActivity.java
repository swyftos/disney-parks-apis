package com.disney.wdpro.transportation.car_finder_ui.base;

import android.os.Bundle;
import androidx.lifecycle.u1;
import com.disney.wdpro.support.activities.f;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u0019\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0010\u001a\u00020\u00068\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/base/ViewModelActivity;", "", "V", "Lcom/disney/wdpro/support/activities/f;", "<init>", "()V", "Landroidx/lifecycle/u1$c;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/u1$c;)Ljava/lang/Object;", "", "injectThis", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory$car_locator_ui_release", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory$car_locator_ui_release", "(Landroidx/lifecycle/u1$c;)V", "viewModelImpl", "Ljava/lang/Object;", "getViewModel", "()Ljava/lang/Object;", "viewModel", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public abstract class ViewModelActivity<V> extends f {

    @Inject
    public u1.c viewModelFactory;
    private V viewModelImpl;

    @NotNull
    public abstract V getOrCreateViewModel(@NotNull u1.c factory);

    @NotNull
    protected final V getViewModel() {
        V v = this.viewModelImpl;
        if (v != null) {
            return v;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelImpl");
        return (V) Unit.INSTANCE;
    }

    @NotNull
    public final u1.c getViewModelFactory$car_locator_ui_release() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void injectThis() {
    }

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        injectThis();
        this.viewModelImpl = getOrCreateViewModel(getViewModelFactory$car_locator_ui_release());
    }

    public final void setViewModelFactory$car_locator_ui_release(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
