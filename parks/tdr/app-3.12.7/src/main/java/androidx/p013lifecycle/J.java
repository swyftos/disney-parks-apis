package androidx.p013lifecycle;

import Ka.a;
import Qa.d;
import androidx.p013lifecycle.I;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;
import p337za.k;

/* JADX INFO: compiled from: ViewModelLazy.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BC\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/lifecycle/J;", "Landroidx/lifecycle/I;", "VM", "Lza/k;", "LQa/d;", "viewModelClass", "Lkotlin/Function0;", "Landroidx/lifecycle/M;", "storeProducer", "Landroidx/lifecycle/K$b;", "factoryProducer", "LG0/a;", "extrasProducer", "<init>", "(LQa/d;LKa/a;LKa/a;LKa/a;)V", "", "isInitialized", "()Z", "a", "LQa/d;", "b", "LKa/a;", "c", "d", "e", "Landroidx/lifecycle/I;", "cached", "()Landroidx/lifecycle/I;", "value", "lifecycle-viewmodel_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class J<VM extends I> implements k<VM> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final d<VM> viewModelClass;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final a<M> storeProducer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final a<K.b> factoryProducer;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final a<G0.a> extrasProducer;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private VM cached;

    /* JADX WARN: Multi-variable type inference failed */
    public J(d<VM> viewModelClass, a<? extends M> storeProducer, a<? extends K.b> factoryProducer, a<? extends G0.a> extrasProducer) {
        C4448t.f(viewModelClass, "viewModelClass");
        C4448t.f(storeProducer, "storeProducer");
        C4448t.f(factoryProducer, "factoryProducer");
        C4448t.f(extrasProducer, "extrasProducer");
        this.viewModelClass = viewModelClass;
        this.storeProducer = storeProducer;
        this.factoryProducer = factoryProducer;
        this.extrasProducer = extrasProducer;
    }

    @Override // p337za.k
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public VM getValue() {
        VM vm = this.cached;
        if (vm != null) {
            return vm;
        }
        VM vm2 = (VM) new K(this.storeProducer.invoke(), this.factoryProducer.invoke(), this.extrasProducer.invoke()).a(Ja.a.b(this.viewModelClass));
        this.cached = vm2;
        return vm2;
    }

    @Override // p337za.k
    public boolean isInitialized() {
        return this.cached != null;
    }
}
