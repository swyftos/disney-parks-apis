package m9;

import androidx.coroutines.f0;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a{\u0010\u000b\u001a\u00020\t\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00022\"\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u00042\u0006\u0010\u0007\u001a\u00020\u00062.\u0010\n\u001a*\u0012 \u0012\u001e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003j\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001`\u0004\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a[\u0010\u000e\u001a\u00020\t\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\u001e\u0010\n\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "K", "V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "map", ResidentOffersDataFactory.EMPTY_STRING, "isRelationCollection", "Lkotlin/Function1;", ResidentOffersDataFactory.EMPTY_STRING, "fetchBlock", "b", "(Ljava/util/HashMap;ZLkotlin/jvm/functions/Function1;)V", "Landroidx/collection/a;", "a", "(Landroidx/collection/a;ZLkotlin/jvm/functions/Function1;)V", "room-runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/util/RelationUtil")
final /* synthetic */ class m {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> void a(@NotNull androidx.collection.a<K, V> aVar, boolean z, @NotNull Function1<? super androidx.collection.a<K, V>, Unit> function1) {
        Intrinsics.checkNotNullParameter(aVar, "map");
        Intrinsics.checkNotNullParameter(function1, "fetchBlock");
        androidx.collection.a aVar2 = new androidx.collection.a(f0.MAX_BIND_PARAMETER_CNT);
        int size = aVar.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (z) {
                aVar2.put(aVar.i(i), aVar.m(i));
            } else {
                aVar2.put(aVar.i(i), null);
            }
            i++;
            i2++;
            if (i2 == 999) {
                function1.invoke(aVar2);
                if (!z) {
                    aVar.putAll(aVar2);
                }
                aVar2.clear();
                i2 = 0;
            }
        }
        if (i2 > 0) {
            function1.invoke(aVar2);
            if (z) {
                return;
            }
            aVar.putAll(aVar2);
        }
    }

    public static final <K, V> void b(@NotNull HashMap<K, V> map, boolean z, @NotNull Function1<? super HashMap<K, V>, Unit> function1) {
        int i;
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(function1, "fetchBlock");
        HashMap map2 = new HashMap(f0.MAX_BIND_PARAMETER_CNT);
        Iterator<K> it = map.keySet().iterator();
        loop0: while (true) {
            i = 0;
            do {
                if (!it.hasNext()) {
                    break loop0;
                }
                K next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (z) {
                    map2.put(next, map.get(next));
                } else {
                    map2.put(next, null);
                }
                i++;
            } while (i != 999);
            function1.invoke(map2);
            if (!z) {
                map.putAll(map2);
            }
            map2.clear();
        }
        if (i > 0) {
            function1.invoke(map2);
            if (z) {
                return;
            }
            map.putAll(map2);
        }
    }
}
