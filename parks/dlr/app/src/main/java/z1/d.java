package z1;

import androidx.collection.h1;
import androidx.compose.runtime.snapshots.g;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p1.f;
import q1.e;
import y1.z;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001aq\u0010\u000e\u001a\u001c\u0012\u0004\u0012\u00020\f\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010\r0\u000b*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aI\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001aA\u0010\u0016\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\u00022\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\f\u0018\u00010\rH\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00022\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0000¢\u0006\u0004\b\u001e\u0010\u001f\"$\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00008\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0010\u0010 \u0012\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lq1/e;", "Lz1/b;", "Landroidx/compose/runtime/snapshots/g;", "parent", "", "readonly", "Lkotlin/Function1;", "", "", "readObserver", "writeObserver", "Lkotlin/Pair;", "Lz1/a;", "", "f", "(Lq1/e;Landroidx/compose/runtime/snapshots/g;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;", "a", "b", "g", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "result", "observerMap", "c", "(Lq1/e;Landroidx/compose/runtime/snapshots/g;Landroidx/compose/runtime/snapshots/g;Ljava/util/Map;)V", "snapshot", "e", "(Landroidx/compose/runtime/snapshots/g;)V", "Landroidx/collection/h1;", "Ly1/z;", "changes", "d", "(Landroidx/compose/runtime/snapshots/g;Landroidx/collection/h1;)V", "Lq1/e;", "getObservers$annotations", "()V", "observers", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshotObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotObserver.kt\nandroidx/compose/runtime/snapshots/tooling/SnapshotObserverKt\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,242:1\n1893#2:243\n1893#2:265\n33#3:244\n33#3:266\n34#4,5:245\n34#4,5:250\n34#4,5:255\n34#4,5:260\n1#5:267\n*S KotlinDebug\n*F\n+ 1 SnapshotObserver.kt\nandroidx/compose/runtime/snapshots/tooling/SnapshotObserverKt\n*L\n147#1:243\n149#1:265\n147#1:244\n149#1:266\n192#1:245,5\n223#1:250,5\n231#1:255,5\n239#1:260,5\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private static e<? extends b> f23231a;

    public static final void c(@NotNull e<? extends b> eVar, @Nullable g gVar, @NotNull g gVar2, @Nullable Map<b, a> map) {
        int size = eVar.size();
        for (int i6 = 0; i6 < size; i6++) {
            b bVar = eVar.get(i6);
            bVar.a(gVar2, gVar, map != null ? map.get(bVar) : null);
        }
    }

    public static final void d(@NotNull g gVar, @Nullable h1<z> h1Var) {
        Set<? extends Object> setEmptySet;
        e<? extends b> eVar = f23231a;
        if (eVar == null || eVar.isEmpty()) {
            return;
        }
        if (h1Var == null || (setEmptySet = f.a(h1Var)) == null) {
            setEmptySet = SetsKt.emptySet();
        }
        int size = eVar.size();
        for (int i6 = 0; i6 < size; i6++) {
            eVar.get(i6).c(gVar, setEmptySet);
        }
    }

    public static final void e(@NotNull g gVar) {
        e<? extends b> eVar = f23231a;
        if (eVar != null) {
            int size = eVar.size();
            for (int i6 = 0; i6 < size; i6++) {
                eVar.get(i6).d(gVar);
            }
        }
    }

    @NotNull
    public static final Pair<a, Map<b, a>> f(@NotNull e<? extends b> eVar, @Nullable g gVar, boolean z5, @Nullable Function1<Object, Unit> function1, @Nullable Function1<Object, Unit> function2) {
        int size = eVar.size();
        LinkedHashMap linkedHashMap = null;
        for (int i6 = 0; i6 < size; i6++) {
            b bVar = eVar.get(i6);
            a aVarB = bVar.b(gVar, z5);
            if (aVarB != null) {
                function1 = g(aVarB.a(), function1);
                function2 = g(aVarB.b(), function2);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(bVar, aVarB);
            }
        }
        return TuplesKt.to(new a(function1, function2), linkedHashMap);
    }

    private static final Function1<Object, Unit> g(final Function1<Object, Unit> function1, final Function1<Object, Unit> function2) {
        if (function1 == null || function2 == null) {
            return function1 == null ? function2 : function1;
        }
        return new Function1() { // from class: z1.c
            public final Object invoke(Object obj) {
                return d.h(function1, function2, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function1 function1, Function1 function2, Object obj) {
        function1.invoke(obj);
        function2.invoke(obj);
        return Unit.INSTANCE;
    }
}
