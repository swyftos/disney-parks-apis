package u2;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u0004\u0018\u00010\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lu2/j;", "Lu2/c0;", "Lu2/n;", "measurable", "Lu2/p;", "minMax", "Lu2/q;", "widthHeight", "<init>", "(Lu2/n;Lu2/p;Lu2/q;)V", "Lu3/b;", "constraints", "Landroidx/compose/ui/layout/v;", "n0", "(J)Landroidx/compose/ui/layout/v;", "", "height", "k0", "(I)I", "m0", "width", "a0", "S", "a", "Lu2/n;", "getMeasurable", "()Lu2/n;", "b", "Lu2/p;", "c", "Lu2/q;", "", "e", "()Ljava/lang/Object;", "parentData", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final n measurable;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final p minMax;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final q widthHeight;

    public j(n nVar, p pVar, q qVar) {
        this.measurable = nVar;
        this.minMax = pVar;
        this.widthHeight = qVar;
    }

    @Override // u2.n
    public int S(int width) {
        return this.measurable.S(width);
    }

    @Override // u2.n
    public int a0(int width) {
        return this.measurable.a0(width);
    }

    @Override // u2.n
    public Object e() {
        return this.measurable.e();
    }

    @Override // u2.n
    public int k0(int height) {
        return this.measurable.k0(height);
    }

    @Override // u2.n
    public int m0(int height) {
        return this.measurable.m0(height);
    }

    @Override // u2.c0
    public androidx.compose.ui.layout.v n0(long constraints) {
        if (this.widthHeight == q.Width) {
            return new l(this.minMax == p.Max ? this.measurable.m0(u3.b.k(constraints)) : this.measurable.k0(u3.b.k(constraints)), u3.b.g(constraints) ? u3.b.k(constraints) : 32767);
        }
        return new l(u3.b.h(constraints) ? u3.b.l(constraints) : 32767, this.minMax == p.Max ? this.measurable.S(u3.b.l(constraints)) : this.measurable.a0(u3.b.l(constraints)));
    }
}
