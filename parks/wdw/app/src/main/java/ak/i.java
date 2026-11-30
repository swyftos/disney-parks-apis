package ak;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class i {

    @NotNull
    public final cj.c a = new cj.c("TimeCollector");

    @NotNull
    public final LinkedHashMap b = new LinkedHashMap();

    @NotNull
    public final LinkedHashMap c = new LinkedHashMap();

    public static void a(i iVar, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        iVar.getClass();
        Intrinsics.checkNotNullParameter(str, "key");
        if (!iVar.b.containsKey(str)) {
            iVar.b.put(str, Long.valueOf(jCurrentTimeMillis));
            return;
        }
        iVar.a.f("Time measurement with key \"" + str + "\" already in progress");
    }

    public static void b(i iVar, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        iVar.getClass();
        Intrinsics.checkNotNullParameter(str, "key");
        if (!iVar.b.containsKey(str)) {
            iVar.a.f("Time measurement with key \"" + str + "\" not started");
            return;
        }
        Long l = (Long) iVar.b.get(str);
        if (l != null) {
            long jLongValue = jCurrentTimeMillis - l.longValue();
            if (iVar.c.containsKey(str)) {
                List list = (List) iVar.c.get(str);
                if (list != null) {
                    list.add(Long.valueOf(jLongValue));
                }
            } else {
                iVar.c.put(str, CollectionsKt.mutableListOf(new Long[]{Long.valueOf(jLongValue)}));
            }
        }
    }
}
