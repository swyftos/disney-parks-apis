package j1;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lj1/i1;", "", "<init>", "()V", "Lf0/j;", "interaction", "La0/k;", "Lx3/h;", "a", "(Lf0/j;)La0/k;", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i1 f16540a = new i1();

    private i1() {
    }

    @Nullable
    public final a0.k<x3.h> a(@NotNull f0.j interaction) {
        if ((interaction instanceof f0.o.b) || (interaction instanceof f0.b) || (interaction instanceof f0.g) || (interaction instanceof f0.d)) {
            return j1.f16546b;
        }
        return null;
    }

    @Nullable
    public final a0.k<x3.h> b(@NotNull f0.j interaction) {
        if (!(interaction instanceof f0.o.b) && !(interaction instanceof f0.b)) {
            if (interaction instanceof f0.g) {
                return j1.f16548d;
            }
            if (interaction instanceof f0.d) {
                return j1.f16547c;
            }
            return null;
        }
        return j1.f16547c;
    }
}
