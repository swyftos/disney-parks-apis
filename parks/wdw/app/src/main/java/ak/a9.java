package ak;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class a9 {

    @NotNull
    public final ArrayList a = new ArrayList();

    @NotNull
    public final synchronized List<da> a() {
        List<da> list;
        list = CollectionsKt.toList(this.a);
        this.a.clear();
        return list;
    }

    public final synchronized void b(@NotNull da daVar) {
        Intrinsics.checkNotNullParameter(daVar, "event");
        this.a.add(daVar);
    }
}
