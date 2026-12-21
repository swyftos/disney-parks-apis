package com.contentsquare.android.sdk;

import android.app.Application;
import android.view.View;
import com.contentsquare.android.core.communication.compose.ComposeInterface;
import com.contentsquare.android.core.utils.SystemInstantiable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class Y1 extends X1 {

    @NotNull
    public final F7 q;

    @Nullable
    public x8<View> r;

    @NotNull
    public final C0217j2 s;

    @NotNull
    public final Z6 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y1(@NotNull Application application, @NotNull F7 f7, @NotNull SystemInstantiable systemInstantiable, @NotNull InterfaceC0169e4<ComposeInterface> interfaceC0169e4) {
        super(application, systemInstantiable);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(f7, "touchTargetDetector");
        Intrinsics.checkNotNullParameter(systemInstantiable, "systemInstantiable");
        Intrinsics.checkNotNullParameter(interfaceC0169e4, "composeInterfaceProvider");
        this.q = f7;
        this.s = new C0217j2(new C0304s0(interfaceC0169e4), new C0208i3());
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
    public final void a(@NotNull C0177f2 c0177f2) {
        Y6 c0218j3;
        Intrinsics.checkNotNullParameter(c0177f2, "gestureResult");
        Intrinsics.checkNotNullParameter(c0177f2, "gestureResult");
        x8<View> x8Var = this.r;
        if (x8Var != null) {
            c0177f2.k = x8Var;
            C0197h2 c0197h2A = this.s.a(new InterfaceC0207i2.a(x8Var, this.e, this.f));
            if (c0197h2A != null) {
                this.t.getClass();
                Intrinsics.checkNotNullParameter(c0197h2A, "gestureTarget");
                C0197h2.b bVar = c0197h2A.b;
                if (bVar instanceof C0294r0) {
                    c0218j3 = new C0322t8(c0197h2A.a, ((C0294r0) bVar).a);
                } else {
                    c0218j3 = new C0218j3(c0197h2A.a);
                }
                c0177f2.c = c0218j3;
                c0177f2.a = c0197h2A.c;
            }
        }
    }
}
