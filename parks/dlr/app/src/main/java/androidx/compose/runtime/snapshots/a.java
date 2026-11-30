package androidx.compose.runtime.snapshots;

import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y1.s;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\r2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0011\u001a\u00020\u00012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\rH\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\rH\u0010¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u0014¨\u0006\u001e"}, d2 = {"Landroidx/compose/runtime/snapshots/a;", "Landroidx/compose/runtime/snapshots/b;", "", "Landroidx/compose/runtime/snapshots/SnapshotId;", "snapshotId", "Landroidx/compose/runtime/snapshots/i;", "invalid", "<init>", "(JLandroidx/compose/runtime/snapshots/i;)V", "Lkotlin/Function1;", "", "", "readObserver", "Landroidx/compose/runtime/snapshots/g;", "x", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/g;", "writeObserver", "R", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/b;", "o", "()V", "snapshot", "", "X", "(Landroidx/compose/runtime/snapshots/g;)Ljava/lang/Void;", "W", "Landroidx/compose/runtime/snapshots/h;", "C", "()Landroidx/compose/runtime/snapshots/h;", "d", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot\n+ 2 SnapshotObserver.kt\nandroidx/compose/runtime/snapshots/tooling/SnapshotObserverKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 4 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 5 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,2486:1\n166#2,14:2487\n166#2,14:2501\n1893#3:2515\n1893#3:2517\n33#4:2516\n33#4:2518\n34#5,5:2519\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot\n*L\n1492#1:2487,14\n1512#1:2501,14\n1546#1:2515\n1487#1:2517\n1546#1:2516\n1487#1:2518\n1487#1:2519,5\n*E\n"})
public final class a extends androidx.compose.runtime.snapshots.b {

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot$takeNestedMutableSnapshot$1$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SnapshotId.jvm.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n*L\n1#1,2486:1\n1893#2:2487\n33#3:2488\n1#4:2489\n36#5:2490\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot$takeNestedMutableSnapshot$1$1\n*L\n1520#1:2487\n1520#1:2488\n1520#1:2490\n*E\n"})
    static final class C0054a implements Function1<i, androidx.compose.runtime.snapshots.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<Object, Unit> f4815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Object, Unit> f4816b;

        C0054a(Function1<Object, Unit> function1, Function1<Object, Unit> function2) {
            this.f4815a = function1;
            this.f4816b = function2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final androidx.compose.runtime.snapshots.b invoke(i iVar) {
            long j6;
            synchronized (j.O()) {
                j6 = j.f4862f;
                j.f4862f += (long) 1;
            }
            return new androidx.compose.runtime.snapshots.b(j6, iVar, this.f4815a, this.f4816b);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot$takeNestedSnapshot$1$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/SnapshotKt\n+ 3 Synchronization.android.kt\nandroidx/compose/runtime/platform/Synchronization_androidKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SnapshotId.jvm.kt\nandroidx/compose/runtime/snapshots/SnapshotId_jvmKt\n*L\n1#1,2486:1\n1893#2:2487\n33#3:2488\n1#4:2489\n36#5:2490\n*S KotlinDebug\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/GlobalSnapshot$takeNestedSnapshot$1$1\n*L\n1500#1:2487\n1500#1:2488\n1500#1:2490\n*E\n"})
    static final class b implements Function1<i, f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<Object, Unit> f4817a;

        b(Function1<Object, Unit> function1) {
            this.f4817a = function1;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f invoke(i iVar) {
            long j6;
            synchronized (j.O()) {
                j6 = j.f4862f;
                j.f4862f += (long) 1;
            }
            return new f(j6, iVar, this.f4817a);
        }
    }

    public a(long j6, @NotNull i iVar) {
        super(j6, iVar, null, new Function1() { // from class: y1.a
            public final Object invoke(Object obj) {
                return androidx.compose.runtime.snapshots.a.V(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(Object obj) {
        synchronized (j.O()) {
            List list = j.f4866j;
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((Function1) list.get(i6)).invoke(obj);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.runtime.snapshots.b
    @NotNull
    public h C() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }

    @Override // androidx.compose.runtime.snapshots.b
    @NotNull
    public androidx.compose.runtime.snapshots.b R(@Nullable Function1<Object, Unit> readObserver, @Nullable Function1<Object, Unit> writeObserver) {
        Function1<Object, Unit> function1;
        Map map;
        q1.e eVar = z1.d.f23231a;
        if (eVar != null) {
            Pair<z1.a, Map<z1.b, z1.a>> pairF = z1.d.f(eVar, null, false, readObserver, writeObserver);
            z1.a aVar = (z1.a) pairF.getFirst();
            Function1<Object, Unit> function1A = aVar.a();
            Function1<Object, Unit> function1B = aVar.b();
            map = (Map) pairF.getSecond();
            readObserver = function1A;
            function1 = function1B;
        } else {
            function1 = writeObserver;
            map = null;
        }
        androidx.compose.runtime.snapshots.b bVar = (androidx.compose.runtime.snapshots.b) j.i0(new C0054a(readObserver, function1));
        if (eVar != null) {
            z1.d.c(eVar, null, bVar, map);
        }
        return bVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.g
    @NotNull
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public Void m(@NotNull g snapshot) throws KotlinNothingValueException {
        s.a();
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.g
    @NotNull
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public Void n(@NotNull g snapshot) throws KotlinNothingValueException {
        s.a();
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.g
    public void d() {
        synchronized (j.O()) {
            q();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.g
    public void o() {
        j.G();
    }

    @Override // androidx.compose.runtime.snapshots.b, androidx.compose.runtime.snapshots.g
    @NotNull
    public g x(@Nullable Function1<Object, Unit> readObserver) {
        Map map;
        q1.e eVar = z1.d.f23231a;
        if (eVar != null) {
            Pair<z1.a, Map<z1.b, z1.a>> pairF = z1.d.f(eVar, null, true, readObserver, null);
            z1.a aVar = (z1.a) pairF.getFirst();
            Function1<Object, Unit> function1A = aVar.a();
            aVar.b();
            map = (Map) pairF.getSecond();
            readObserver = function1A;
        } else {
            map = null;
        }
        f fVar = (f) j.i0(new b(readObserver));
        if (eVar != null) {
            z1.d.c(eVar, null, fVar, map);
        }
        return fVar;
    }
}
