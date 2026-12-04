package com.contentsquare.android.sdk;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0245p0 {

    @NotNull
    public final T8.b a;

    @NotNull
    public final X0 b;

    @NotNull
    public final List<WeakReference<InterfaceC0334y3>> c;

    public C0245p0() {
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

    public final void a(@NotNull InterfaceC0334y3 interfaceC0334y3) {
        Intrinsics.checkNotNullParameter(interfaceC0334y3, "onTouchListener");
        Iterator<WeakReference<InterfaceC0334y3>> it = this.c.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(interfaceC0334y3, it.next().get())) {
                it.remove();
            }
        }
    }
}
