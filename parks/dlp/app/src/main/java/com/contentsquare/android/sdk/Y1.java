package com.contentsquare.android.sdk;

import android.app.Application;
import android.view.View;
import com.contentsquare.android.core.communication.compose.ComposeInterface;
import com.contentsquare.android.core.utils.SystemInstantiable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class Y1 extends X1 {

    @NotNull
    public final F7 q;

    @Nullable
    public x8<View> r;

    @NotNull
    public final C0187j2 s;

    @NotNull
    public final Z6 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y1(@NotNull Application application, @NotNull F7 f7, @NotNull SystemInstantiable systemInstantiable, @NotNull InterfaceC0139e4<ComposeInterface> interfaceC0139e4) {
        super(application, systemInstantiable);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(f7, "touchTargetDetector");
        Intrinsics.checkNotNullParameter(systemInstantiable, "systemInstantiable");
        Intrinsics.checkNotNullParameter(interfaceC0139e4, "composeInterfaceProvider");
        this.q = f7;
        this.s = new C0187j2(new C0274s0(interfaceC0139e4), new C0178i3());
        this.t = new Z6();
    }

    @Override // com.contentsquare.android.sdk.X1
    public final void a() {
        super.a();
        x8<View> x8Var = this.r;
        if (x8Var != null) {
            x8.a aVar = x8Var.a;
            while (aVar != null) {
                x8.a aVar2 = aVar.b;
                aVar.a.clear();
                aVar.c = null;
                aVar.b = null;
                aVar = aVar2;
            }
            x8Var.a = null;
            x8Var.b = null;
        }
    }

    @Override // com.contentsquare.android.sdk.X1
    public final void a(@NotNull C0147f2 c0147f2) {
        Y6 c0188j3;
        Intrinsics.checkNotNullParameter(c0147f2, "gestureResult");
        Intrinsics.checkNotNullParameter(c0147f2, "gestureResult");
        x8<View> x8Var = this.r;
        if (x8Var != null) {
            c0147f2.k = x8Var;
            C0167h2 c0167h2A = this.s.a(new InterfaceC0177i2.a(x8Var, this.e, this.f));
            if (c0167h2A != null) {
                this.t.getClass();
                Intrinsics.checkNotNullParameter(c0167h2A, "gestureTarget");
                C0167h2.b bVar = c0167h2A.b;
                if (bVar instanceof C0264r0) {
                    c0188j3 = new C0292t8(c0167h2A.a, ((C0264r0) bVar).a);
                } else {
                    c0188j3 = new C0188j3(c0167h2A.a);
                }
                c0147f2.c = c0188j3;
                c0147f2.a = c0167h2A.c;
            }
        }
    }
}
