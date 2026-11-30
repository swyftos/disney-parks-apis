package yj;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a9 {
    public final ArrayList a = new ArrayList();

    public final synchronized List<da> a() {
        List<da> list;
        list = CollectionsKt.toList(this.a);
        this.a.clear();
        return list;
    }

    public final synchronized void b(da daVar) {
        Intrinsics.checkNotNullParameter(daVar, "event");
        this.a.add(daVar);
    }
}
