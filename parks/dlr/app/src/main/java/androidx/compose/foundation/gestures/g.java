package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/gestures/g;", "", "<init>", "()V", "c", "d", "a", "b", "Landroidx/compose/foundation/gestures/g$a;", "Landroidx/compose/foundation/gestures/g$b;", "Landroidx/compose/foundation/gestures/g$c;", "Landroidx/compose/foundation/gestures/g$d;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class g {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/gestures/g$a;", "Landroidx/compose/foundation/gestures/g;", "<init>", "()V", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f3246a = new a();

        private a() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/gestures/g$b;", "Landroidx/compose/foundation/gestures/g;", "Lh2/e;", "delta", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "J", "()J", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class b extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final long delta;

        public /* synthetic */ b(long j6, DefaultConstructorMarker defaultConstructorMarker) {
            this(j6);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getDelta() {
            return this.delta;
        }

        private b(long j6) {
            super(null);
            this.delta = j6;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/gestures/g$c;", "Landroidx/compose/foundation/gestures/g;", "Lh2/e;", "startPoint", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "J", "()J", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final long startPoint;

        public /* synthetic */ c(long j6, DefaultConstructorMarker defaultConstructorMarker) {
            this(j6);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getStartPoint() {
            return this.startPoint;
        }

        private c(long j6) {
            super(null);
            this.startPoint = j6;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/gestures/g$d;", "Landroidx/compose/foundation/gestures/g;", "Lx3/y;", "velocity", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "J", "()J", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final long velocity;

        public /* synthetic */ d(long j6, DefaultConstructorMarker defaultConstructorMarker) {
            this(j6);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getVelocity() {
            return this.velocity;
        }

        private d(long j6) {
            super(null);
            this.velocity = j6;
        }
    }

    public /* synthetic */ g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private g() {
    }
}
