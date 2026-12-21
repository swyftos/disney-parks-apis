package com.contentsquare.android.sdk;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0275p0 {

    @NotNull
    public final T8.b a;

    @NotNull
    public final X0 b;

    @NotNull
    public final List<WeakReference<InterfaceC0364y3>> c;

    public C0275p0() {
        T8.b bVar = new T8.b();
        X0 x0 = new X0(bVar);
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(bVar, "staticProvider");
        Intrinsics.checkNotNullParameter(x0, "decorViewTreeObserver");
        Intrinsics.checkNotNullParameter(arrayList, "listeners");
        this.a = bVar;
        this.b = x0;
        this.c = arrayList;
    }

    public final void a(@NotNull InterfaceC0364y3 interfaceC0364y3) {
        Intrinsics.checkNotNullParameter(interfaceC0364y3, "onTouchListener");
        Iterator<WeakReference<InterfaceC0364y3>> it = this.c.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(interfaceC0364y3, it.next().get())) {
                it.remove();
            }
        }
    }
}
