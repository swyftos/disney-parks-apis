package f2;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import x3.t;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lf2/j;", "Lf2/b;", "<init>", "()V", "Lh2/k;", "b", "J", "()J", "size", "Lx3/t;", "c", "Lx3/t;", "getLayoutDirection", "()Lx3/t;", "layoutDirection", "Lx3/d;", "d", "Lx3/d;", "getDensity", "()Lx3/d;", "density", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final j f11375a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final long size = h2.k.INSTANCE.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final t layoutDirection = t.Ltr;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final x3.d density = x3.f.a(1.0f, 1.0f);

    private j() {
    }

    @Override // f2.b
    public long b() {
        return size;
    }

    @Override // f2.b
    @NotNull
    public x3.d getDensity() {
        return density;
    }

    @Override // f2.b
    @NotNull
    public t getLayoutDirection() {
        return layoutDirection;
    }
}
