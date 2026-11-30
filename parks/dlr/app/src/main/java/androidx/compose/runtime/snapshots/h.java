package androidx.compose.runtime.snapshots;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0006\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0003\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Landroidx/compose/runtime/snapshots/h;", "", "<init>", "()V", "", "a", "b", "Landroidx/compose/runtime/snapshots/h$a;", "Landroidx/compose/runtime/snapshots/h$b;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class h {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/runtime/snapshots/h$a;", "Landroidx/compose/runtime/snapshots/h;", "Landroidx/compose/runtime/snapshots/g;", "snapshot", "<init>", "(Landroidx/compose/runtime/snapshots/g;)V", "", "a", "()V", "Landroidx/compose/runtime/snapshots/g;", "getSnapshot", "()Landroidx/compose/runtime/snapshots/g;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends h {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final g snapshot;

        public a(@NotNull g gVar) {
            super(null);
            this.snapshot = gVar;
        }

        @Override // androidx.compose.runtime.snapshots.h
        public void a() throws y1.f {
            this.snapshot.d();
            throw new y1.f(this.snapshot);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"Landroidx/compose/runtime/snapshots/h$b;", "Landroidx/compose/runtime/snapshots/h;", "<init>", "()V", "", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final b f4844a = new b();

        private b() {
            super(null);
        }

        @Override // androidx.compose.runtime.snapshots.h
        public void a() {
        }
    }

    public /* synthetic */ h(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract void a();

    private h() {
    }
}
