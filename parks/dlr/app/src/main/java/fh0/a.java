package fh0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zm0.c0;
import zm0.h0;
import zm0.j0;
import zm0.k;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0012\u001a\u0004\b\u000e\u0010\u0013¨\u0006\u0015"}, d2 = {"Lfh0/a;", "T", "", "", "replay", "Lym0/a;", "bufferOverflow", "<init>", "(ILym0/a;)V", "event", "", "b", "(Ljava/lang/Object;)Z", "Lzm0/c0;", "a", "Lzm0/c0;", "_flow", "Lzm0/h0;", "Lzm0/h0;", "()Lzm0/h0;", "flow", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class a<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final c0<T> _flow;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final h0<T> flow;

    public a(int i, @NotNull ym0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "bufferOverflow");
        c0<T> c0VarB = j0.b(i, 0, aVar, 2, (Object) null);
        this._flow = c0VarB;
        this.flow = k.b(c0VarB);
    }

    @NotNull
    public final h0<T> a() {
        return this.flow;
    }

    public final boolean b(T event) {
        return this._flow.h(event);
    }

    public /* synthetic */ a(int i, ym0.a aVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 1 : i, (i2 & 2) != 0 ? ym0.a.DROP_OLDEST : aVar);
    }
}
