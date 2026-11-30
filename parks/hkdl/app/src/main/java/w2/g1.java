package w2;

import androidx.compose.ui.Modifier;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\t2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/collection/p0;", "Lu2/a;", "a", "", "", "b", "", "c", "(Landroidx/collection/p0;Ljava/util/Map;)Z", "Lw2/j;", "Lw2/h1;", "type", "stopType", "Landroidx/compose/ui/Modifier$c;", "d", "(Lw2/j;II)Landroidx/compose/ui/Modifier$c;", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNodeCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinatorKt\n+ 2 ObjectIntMap.kt\nandroidx/collection/ObjectIntMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1618:1\n395#2,4:1619\n367#2,6:1623\n377#2,3:1630\n380#2,9:1634\n399#2:1643\n1399#3:1629\n1270#3:1633\n*S KotlinDebug\n*F\n+ 1 NodeCoordinator.kt\nandroidx/compose/ui/node/NodeCoordinatorKt\n*L\n1547#1:1619,4\n1547#1:1623,6\n1547#1:1630,3\n1547#1:1634,9\n1547#1:1643\n1547#1:1629\n1547#1:1633\n*E\n"})
public final class g1 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(androidx.collection.p0<u2.a> p0Var, Map<u2.a, Integer> map) {
        if (p0Var == null || p0Var.get_size() != map.size()) {
            return false;
        }
        Object[] objArr = p0Var.keys;
        int[] iArr = p0Var.values;
        long[] jArr = p0Var.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i6 = 0;
        loop0: while (true) {
            long j6 = jArr[i6];
            if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i7 = 8 - ((~(i6 - length)) >>> 31);
                for (int i8 = 0; i8 < i7; i8++) {
                    if ((255 & j6) < 128) {
                        int i9 = (i6 << 3) + i8;
                        Object obj = objArr[i9];
                        int i10 = iArr[i9];
                        Integer num = map.get((u2.a) obj);
                        if (num == null || num.intValue() != i10) {
                            break loop0;
                        }
                    }
                    j6 >>= 8;
                }
                if (i7 != 8) {
                    return true;
                }
            }
            if (i6 == length) {
                return true;
            }
            i6++;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier.c d(j jVar, int i6, int i7) {
        Modifier.c child = jVar.getNode().getChild();
        if (child == null || (child.getAggregateChildKindSet() & i6) == 0) {
            return null;
        }
        while (child != null) {
            int kindSet = child.getKindSet();
            if ((kindSet & i7) != 0) {
                return null;
            }
            if ((kindSet & i6) != 0) {
                return child;
            }
            child = child.getChild();
        }
        return null;
    }
}
