package tq0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rq0.g;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\r\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\tR\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\n\u0010\u000b\u001a\u00060\tR\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0010H\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0015H$¢\u0006\u0004\b\u001f\u0010 J#\u0010!\u001a\u00020\u00102\n\u0010\u000b\u001a\u00060\tR\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0002H$¢\u0006\u0004\b!\u0010\u0012J\u001b\u0010\"\u001a\u00020\f2\n\u0010\u000b\u001a\u00060\tR\u00020\nH$¢\u0006\u0004\b\"\u0010\u000eJ\u000f\u0010$\u001a\u00020#H&¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0013\u0010&\u001a\u0004\b'\u0010\u0014R\u001e\u0010\u0006\u001a\u00060\u0004R\u00020\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010.¨\u00060"}, d2 = {"Ltq0/c;", "Ltq0/b;", "Lsq0/b;", "constraints", "Lrq0/g$a;", "Lrq0/g;", "marker", "<init>", "(Lsq0/b;Lrq0/g$a;)V", "Lrq0/c$a;", "Lrq0/c;", "pos", "", "c", "(Lrq0/c$a;)I", "currentConstraints", "Ltq0/b$c;", "e", "(Lrq0/c$a;Lsq0/b;)Ltq0/b$c;", "a", "()Lsq0/b;", "Ltq0/b$a;", "action", "", "d", "(Ltq0/b$a;)Z", "offset", "result", "", "l", "(ILtq0/b$c;)V", "j", "()Ltq0/b$a;", "h", "g", "Lgq0/a;", "k", "()Lgq0/a;", "Lsq0/b;", "i", "b", "Lrq0/g$a;", "getMarker", "()Lrq0/g$a;", "I", "lastInterestingOffset", "Ltq0/b$c;", "scheduledResult", "markdown"}, k = 1, mv = {1, 7, 0}, xi = 48)
public abstract class c implements b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final sq0.b constraints;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final g.a marker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int lastInterestingOffset;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    private b.c scheduledResult;

    public c(@NotNull sq0.b bVar, @NotNull g.a aVar) {
        Intrinsics.checkNotNullParameter(bVar, "constraints");
        Intrinsics.checkNotNullParameter(aVar, "marker");
        this.constraints = bVar;
        this.marker = aVar;
        this.lastInterestingOffset = -2;
    }

    @Override // tq0.b
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final sq0.b getConstraints() {
        return this.constraints;
    }

    @Override // tq0.b
    public final int c(@NotNull rq0.c.a pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        if (this.scheduledResult != null) {
            return pos.getGlobalPos() + 1;
        }
        int i = this.lastInterestingOffset;
        if (i != -1 && i <= pos.getGlobalPos()) {
            this.lastInterestingOffset = g(pos);
        }
        return this.lastInterestingOffset;
    }

    @Override // tq0.b
    public boolean d(@NotNull b.a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action == b.a.DEFAULT) {
            action = j();
        }
        action.doAction(this.marker, k());
        return action != b.a.NOTHING;
    }

    @Override // tq0.b
    @NotNull
    public final b.c e(@NotNull rq0.c.a pos, @NotNull sq0.b currentConstraints) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(currentConstraints, "currentConstraints");
        if (this.lastInterestingOffset != pos.getGlobalPos() && this.scheduledResult != null) {
            return b.c.INSTANCE.a();
        }
        int i = this.lastInterestingOffset;
        if (i == -1 || i > pos.getGlobalPos()) {
            return b.c.INSTANCE.c();
        }
        if (this.lastInterestingOffset < pos.getGlobalPos() && !b(pos)) {
            return b.c.INSTANCE.c();
        }
        b.c cVar = this.scheduledResult;
        if (cVar == null) {
            return h(pos, currentConstraints);
        }
        Intrinsics.checkNotNull(cVar);
        return cVar;
    }

    protected abstract int g(@NotNull rq0.c.a pos);

    @NotNull
    protected abstract b.c h(@NotNull rq0.c.a pos, @NotNull sq0.b currentConstraints);

    @NotNull
    protected final sq0.b i() {
        return this.constraints;
    }

    @NotNull
    protected abstract b.a j();

    @NotNull
    public abstract gq0.a k();

    protected final void l(int offset, @NotNull b.c result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.lastInterestingOffset = offset;
        this.scheduledResult = result;
    }
}
