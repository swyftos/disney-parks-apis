package m9;

import androidx.coroutines.f0;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\u001a#\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\n\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e*\u00020\u00072\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aA\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e*\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00122\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/room/f;", ResidentOffersDataFactory.EMPTY_STRING, "fromVersion", "toVersion", ResidentOffersDataFactory.EMPTY_STRING, "d", "(Landroidx/room/f;II)Z", "Landroidx/room/f0$e;", "startVersion", "endVersion", "a", "(Landroidx/room/f0$e;II)Z", "start", "end", ResidentOffersDataFactory.EMPTY_STRING, "Li9/b;", "b", "(Landroidx/room/f0$e;II)Ljava/util/List;", ResidentOffersDataFactory.EMPTY_STRING, "result", "upgrade", "c", "(Landroidx/room/f0$e;Ljava/util/List;ZII)Ljava/util/List;", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "MigrationUtil")
public final class j {
    public static final boolean a(@NotNull f0.e eVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Map<Integer, Map<Integer, i9.b>> mapE = eVar.e();
        if (!mapE.containsKey(Integer.valueOf(i))) {
            return false;
        }
        Map<Integer, i9.b> mapEmptyMap = mapE.get(Integer.valueOf(i));
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        return mapEmptyMap.containsKey(Integer.valueOf(i2));
    }

    @Nullable
    public static final List<i9.b> b(@NotNull f0.e eVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        if (i == i2) {
            return CollectionsKt.emptyList();
        }
        return c(eVar, new ArrayList(), i2 > i, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final List<i9.b> c(f0.e eVar, List<i9.b> list, boolean z, int i, int i2) {
        int iIntValue;
        boolean z2;
        while (true) {
            if (z) {
                if (i >= i2) {
                    return list;
                }
            } else if (i <= i2) {
                return list;
            }
            Pair<Map<Integer, i9.b>, Iterable<Integer>> pairF = z ? eVar.f(i) : eVar.g(i);
            if (pairF == null) {
                return null;
            }
            Map map = (Map) pairF.component1();
            Iterator it = ((Iterable) pairF.component2()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    iIntValue = i;
                    z2 = false;
                    break;
                }
                iIntValue = ((Number) it.next()).intValue();
                if (!z) {
                    if (i2 <= iIntValue && iIntValue < i) {
                        Object obj = map.get(Integer.valueOf(iIntValue));
                        Intrinsics.checkNotNull(obj);
                        list.add(obj);
                        z2 = true;
                        break;
                    }
                } else if (i + 1 <= iIntValue && iIntValue <= i2) {
                    Object obj2 = map.get(Integer.valueOf(iIntValue));
                    Intrinsics.checkNotNull(obj2);
                    list.add(obj2);
                    z2 = true;
                    break;
                }
            }
            if (!z2) {
                return null;
            }
            i = iIntValue;
        }
    }

    public static final boolean d(@NotNull androidx.coroutines.f fVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        if (i > i2 && fVar.allowDestructiveMigrationOnDowngrade) {
            return false;
        }
        Set<Integer> setC = fVar.c();
        return fVar.requireMigration && (setC == null || !setC.contains(Integer.valueOf(i)));
    }
}
