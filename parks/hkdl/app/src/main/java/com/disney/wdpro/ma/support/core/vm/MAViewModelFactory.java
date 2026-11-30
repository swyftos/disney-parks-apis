package com.disney.wdpro.ma.support.core.vm;

import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import bl0.a;
import com.coroutines.InMobileRootLogCallback;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0017\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000b\u001a\u00028\u0001\"\b\b\u0001\u0010\b*\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/u1$c;", "Lbl0/a;", "viewModelLazy", "<init>", "(Lbl0/a;)V", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "Lbl0/a;", "ma-core_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class MAViewModelFactory<VM extends r1> implements u1.c {
    private final a<VM> viewModelLazy;

    @Inject
    public MAViewModelFactory(a<VM> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "viewModelLazy");
        this.viewModelLazy = aVar;
    }

    public /* bridge */ <T extends r1> T create(Class<T> cls, t5.a aVar) {
        return (T) super.create(cls, aVar);
    }

    public /* bridge */ <T extends r1> T create(KClass<T> kClass, t5.a aVar) {
        return (T) super.create(kClass, aVar);
    }

    public <T extends r1> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Object obj = this.viewModelLazy.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.disney.wdpro.ma.support.core.vm.MAViewModelFactory.create");
        return (T) obj;
    }
}
