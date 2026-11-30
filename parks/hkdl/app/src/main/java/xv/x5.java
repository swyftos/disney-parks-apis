package xv;

import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.hkdlprofile.HKDLProfileNavEntriesBuilderProviderImpl;
import com.disney.hkdlprofile.HKDLProfileServiceProviderImpl;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class x5 implements dl0.e<HKDLProfileConfiguration> {
    private final dl0.j<HKDLProfileNavEntriesBuilderProviderImpl> hKDLProfileNavEntriesBuilderProvider;
    private final dl0.j<HKDLProfileServiceProviderImpl> hkDLProfileServiceProviderImplProvider;
    private final e5 module;

    private x5(e5 e5Var, dl0.j<HKDLProfileNavEntriesBuilderProviderImpl> jVar, dl0.j<HKDLProfileServiceProviderImpl> jVar2) {
        this.module = e5Var;
        this.hKDLProfileNavEntriesBuilderProvider = jVar;
        this.hkDLProfileServiceProviderImplProvider = jVar2;
    }

    public static x5 a(e5 e5Var, dl0.j<HKDLProfileNavEntriesBuilderProviderImpl> jVar, dl0.j<HKDLProfileServiceProviderImpl> jVar2) {
        return new x5(e5Var, jVar, jVar2);
    }

    public static HKDLProfileConfiguration c(e5 e5Var, HKDLProfileNavEntriesBuilderProviderImpl hKDLProfileNavEntriesBuilderProviderImpl, HKDLProfileServiceProviderImpl hKDLProfileServiceProviderImpl) {
        return (HKDLProfileConfiguration) dl0.i.e(e5Var.s(hKDLProfileNavEntriesBuilderProviderImpl, hKDLProfileServiceProviderImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HKDLProfileConfiguration get() {
        return c(this.module, (HKDLProfileNavEntriesBuilderProviderImpl) this.hKDLProfileNavEntriesBuilderProvider.get(), (HKDLProfileServiceProviderImpl) this.hkDLProfileServiceProviderImplProvider.get());
    }
}
