package kotlin;

import e0.b;
import e0.d;
import e0.g;
import e0.j;
import e0.o;
import u3.h;
import z.k;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lb1/w1;", "", "<init>", "()V", "Le0/j;", "interaction", "Lz/k;", "Lu3/h;", "a", "(Le0/j;)Lz/k;", "b", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w1 f9814a = new w1();

    private w1() {
    }

    public final k<h> a(j interaction) {
        if ((interaction instanceof o.b) || (interaction instanceof b) || (interaction instanceof g) || (interaction instanceof d)) {
            return x1.f9860a;
        }
        return null;
    }

    public final k<h> b(j interaction) {
        if (!(interaction instanceof o.b) && !(interaction instanceof b)) {
            if (interaction instanceof g) {
                return x1.f9862c;
            }
            if (interaction instanceof d) {
                return x1.f9861b;
            }
            return null;
        }
        return x1.f9861b;
    }
}
