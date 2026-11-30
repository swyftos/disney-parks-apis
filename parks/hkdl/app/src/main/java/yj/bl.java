package yj;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class bl {
    public final sd.b a;
    public final kf b;
    public final List<WeakReference<h7>> c;

    public bl() {
        sd.b bVar = new sd.b();
        kf kfVar = new kf(bVar);
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(bVar, "staticProvider");
        Intrinsics.checkNotNullParameter(kfVar, "decorViewTreeObserver");
        Intrinsics.checkNotNullParameter(arrayList, "listeners");
        this.a = bVar;
        this.b = kfVar;
        this.c = arrayList;
    }

    public final void a(h7 h7Var) {
        Intrinsics.checkNotNullParameter(h7Var, "onTouchListener");
        Iterator<WeakReference<h7>> it = this.c.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(h7Var, it.next().get())) {
                it.remove();
            }
        }
    }
}
