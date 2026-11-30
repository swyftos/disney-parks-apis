package com.snap.camerakit.internal;

import com.looksery.sdk.libraries.NativeLibraries;
import com.snap.camerakit.lenses.LensesComponent;
import com.snap.nloader.android.DefaultLoadComponentDelegate;
import com.snap.nloader.android.NLOader;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class u26 implements LensesComponent, cq2, vs2, gt2, md5, ni0, ro3 {
    public static final j12 d;
    public final et4 a = new et4(new xi5(this));
    public final et4 b = new et4(new ts5(this));
    public final et4 c = new et4(new yo4(this));

    static {
        NLOader.setLoadComponentDelegate(new DefaultLoadComponentDelegate());
        NLOader.setNativeComponentsLayout(new i92());
        NativeLibraries.setNativeLibraryLoaderDelegate(NativeLibraries.defaultNativeLibraryLoader(i45.b(new y56("games_client", "games_client"))));
        zf4 zf4Var = new zf4(Boolean.TYPE, Boolean.TRUE);
        zf4Var.c = "CAMERA_KIT_USE_GL_FINISH_FOR_RENDERING";
        d = new j12("CAMERA_KIT_USE_GL_FINISH_FOR_RENDERING", zf4Var);
    }

    public abstract b56 b();

    @Override // com.snap.camerakit.lenses.LensesComponent, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        r90 r90Var = fu0.a;
        r90Var.a("DefaultLensesComponent", "close", new Object[0]);
        wg0 wg0Var = (wg0) this;
        ((nj1) wg0Var.j.get()).c();
        wg0Var.f.set(null);
        r90Var.a("DefaultLensesComponent", "closed", new Object[0]);
    }

    @Override // com.snap.camerakit.lenses.LensesComponent
    public final LensesComponent.Preferences getPreferences() {
        return (LensesComponent.Preferences) this.c.getValue();
    }

    @Override // com.snap.camerakit.lenses.LensesComponent
    public final LensesComponent.Processor getProcessor() {
        return (LensesComponent.Processor) this.a.getValue();
    }

    @Override // com.snap.camerakit.lenses.LensesComponent
    public final LensesComponent.Repository getRepository() {
        return (LensesComponent.Repository) this.b.getValue();
    }
}
