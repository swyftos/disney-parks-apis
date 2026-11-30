package p005k0;

import androidx.compose.runtime.snapshots.g;
import g0.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.q4;
import x2.p0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00158\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001d\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R/\u0010)\u001a\u0004\u0018\u00010\u00012\b\u0010$\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b\u0016\u0010'\"\u0004\b%\u0010(R(\u0010+\u001a\u0004\u0018\u00010\u00012\b\u0010*\u001a\u0004\u0018\u00010\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010'\"\u0004\b!\u0010(¨\u0006,"}, d2 = {"Lk0/o0;", "Lx2/p0;", "Lx2/p0$a;", "Lk0/s0$a;", "", "key", "Lk0/s0;", "pinnedItemList", "<init>", "(Ljava/lang/Object;Lk0/s0;)V", "a", "()Lx2/p0$a;", "", "release", "()V", "d", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "b", "Lk0/s0;", "", "c", "I", "getIndex", "()I", "e", "(I)V", "index", "pinsCount", "Lx2/p0$a;", "parentHandle", "", "f", "Z", "isDisposed", "<set-?>", "g", "Ln1/b2;", "()Lx2/p0;", "(Lx2/p0;)V", "_parentPinnableContainer", "value", "parentPinnableContainer", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutPinnableItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItem\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 4 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,161:1\n85#2:162\n117#2,2:163\n604#3,7:165\n51#4,4:172\n51#4,4:176\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPinnableItem.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutPinnableItem\n*L\n120#1:162\n120#1:163,2\n124#1:165,7\n137#1:172,4\n148#1:176,4\n*E\n"})
final class o0 implements p0, p0.a, s0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Object key;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s0 pinnedItemList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int pinsCount;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private p0.a parentHandle;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isDisposed;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int index = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 _parentPinnableContainer = q4.d(null, null, 2, null);

    public o0(@Nullable Object obj, @NotNull s0 s0Var) {
        this.key = obj;
        this.pinnedItemList = s0Var;
    }

    private final p0 c() {
        return (p0) this._parentPinnableContainer.getValue();
    }

    private final void g(p0 p0Var) {
        this._parentPinnableContainer.setValue(p0Var);
    }

    @Override // x2.p0
    @NotNull
    public p0.a a() {
        if (this.isDisposed) {
            e.c("Pin should not be called on an already disposed item ");
        }
        if (this.pinsCount == 0) {
            this.pinnedItemList.j(this);
            p0 p0VarB = b();
            this.parentHandle = p0VarB != null ? p0VarB.a() : null;
        }
        this.pinsCount++;
        return this;
    }

    @Nullable
    public final p0 b() {
        return c();
    }

    public final void d() {
        this.isDisposed = true;
    }

    public void e(int i6) {
        this.index = i6;
    }

    public final void f(@Nullable p0 p0Var) {
        g.Companion companion = g.INSTANCE;
        g gVarD = companion.d();
        Function1<Object, Unit> function1G = gVarD != null ? gVarD.g() : null;
        g gVarE = companion.e(gVarD);
        try {
            if (p0Var != c()) {
                g(p0Var);
                if (this.pinsCount > 0) {
                    p0.a aVar = this.parentHandle;
                    if (aVar != null) {
                        aVar.release();
                    }
                    this.parentHandle = p0Var != null ? p0Var.a() : null;
                }
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            companion.l(gVarD, gVarE, function1G);
        }
    }

    @Override // k0.s0.a
    public int getIndex() {
        return this.index;
    }

    @Override // k0.s0.a
    @Nullable
    public Object getKey() {
        return this.key;
    }

    @Override // x2.p0.a
    public void release() {
        if (this.isDisposed) {
            return;
        }
        if (!(this.pinsCount > 0)) {
            e.c("Release should only be called once");
        }
        int i6 = this.pinsCount - 1;
        this.pinsCount = i6;
        if (i6 == 0) {
            this.pinnedItemList.k(this);
            p0.a aVar = this.parentHandle;
            if (aVar != null) {
                aVar.release();
            }
            this.parentHandle = null;
        }
    }
}
