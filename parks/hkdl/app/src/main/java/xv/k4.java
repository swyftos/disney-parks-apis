package xv;

import com.disney.hkdlar.HKDLARConfiguration;
import com.disney.hkdlar.HKDLARNavEntriesBuilderProviderImpl;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k4 implements dl0.e<HKDLARConfiguration> {
    private final dl0.j<HKDLARNavEntriesBuilderProviderImpl> arNavEntriesBuilderProviderImplProvider;
    private final c2 module;

    private k4(c2 c2Var, dl0.j<HKDLARNavEntriesBuilderProviderImpl> jVar) {
        this.module = c2Var;
        this.arNavEntriesBuilderProviderImplProvider = jVar;
    }

    public static k4 a(c2 c2Var, dl0.j<HKDLARNavEntriesBuilderProviderImpl> jVar) {
        return new k4(c2Var, jVar);
    }

    public static HKDLARConfiguration c(c2 c2Var, HKDLARNavEntriesBuilderProviderImpl hKDLARNavEntriesBuilderProviderImpl) {
        return (HKDLARConfiguration) dl0.i.e(c2Var.h0(hKDLARNavEntriesBuilderProviderImpl));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HKDLARConfiguration get() {
        return c(this.module, (HKDLARNavEntriesBuilderProviderImpl) this.arNavEntriesBuilderProviderImplProvider.get());
    }
}
