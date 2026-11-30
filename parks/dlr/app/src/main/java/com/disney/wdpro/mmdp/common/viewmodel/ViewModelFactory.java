package com.disney.wdpro.mmdp.common.viewmodel;

import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import sk0.a;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0017\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000b\u001a\u00028\u0001\"\b\b\u0001\u0010\b*\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/u1$c;", "Lsk0/a;", "viewModelLazy", "<init>", "(Lsk0/a;)V", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "Lsk0/a;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class ViewModelFactory<VM extends r1> implements u1.c {

    @NotNull
    private final a<VM> viewModelLazy;

    @Inject
    public ViewModelFactory(@NotNull a<VM> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "viewModelLazy");
        this.viewModelLazy = aVar;
    }

    @NotNull
    public /* bridge */ /* synthetic */ r1 create(@NotNull Class cls, @NotNull z5.a aVar) {
        return super.create(cls, aVar);
    }

    @NotNull
    public /* bridge */ /* synthetic */ r1 create(@NotNull KClass kClass, @NotNull z5.a aVar) {
        return super.create(kClass, aVar);
    }

    @NotNull
    public <T extends r1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Object obj = this.viewModelLazy.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory.create");
        return (T) obj;
    }
}
