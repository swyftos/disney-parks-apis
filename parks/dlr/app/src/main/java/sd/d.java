package sd;

import a0.a1;
import kotlin.Metadata;
import n1.b2;
import n1.i4;
import n1.j4;
import n1.v4;
import org.jetbrains.annotations.NotNull;
import pd.m;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u000e\u0010\u0015¨\u0006\u0017"}, d2 = {"Lsd/d;", "", "<init>", "()V", "", "e", "d", "c", "Ln1/b2;", "Lpd/m$a;", "a", "Ln1/b2;", "_presentableState", "Ln1/v4;", "b", "Ln1/v4;", "()Ln1/v4;", "presentableState", "La0/a1;", "", "La0/a1;", "()La0/a1;", "visibilityState", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final b2<m.a> _presentableState;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final v4<m.a> presentableState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final a1<Boolean> visibilityState;

    public d() {
        b2<m.a> b2VarI = j4.i(m.a.DETACHED, (i4) null, 2, (Object) null);
        this._presentableState = b2VarI;
        this.presentableState = b2VarI;
        this.visibilityState = new a1<>(Boolean.FALSE);
    }

    @NotNull
    public final v4<m.a> a() {
        return this.presentableState;
    }

    @NotNull
    public final a1<Boolean> b() {
        return this.visibilityState;
    }

    public final void c() {
        this._presentableState.setValue(m.a.DETACHED);
        this.visibilityState.h(Boolean.FALSE);
    }

    public final void d() {
        this._presentableState.setValue(m.a.HIDDEN);
        this.visibilityState.h(Boolean.FALSE);
    }

    public final void e() {
        this._presentableState.setValue(m.a.VISIBLE);
        this.visibilityState.h(Boolean.TRUE);
    }
}
