package h1;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lh1/i1;", "", "<init>", "()V", "Le0/j;", "interaction", "Lz/k;", "Lu3/h;", "a", "(Le0/j;)Lz/k;", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i1 f16180a = new i1();

    private i1() {
    }

    public final z.k<u3.h> a(e0.j interaction) {
        if ((interaction instanceof e0.o.b) || (interaction instanceof e0.b) || (interaction instanceof e0.g) || (interaction instanceof e0.d)) {
            return j1.f16186b;
        }
        return null;
    }

    public final z.k<u3.h> b(e0.j interaction) {
        if (!(interaction instanceof e0.o.b) && !(interaction instanceof e0.b)) {
            if (interaction instanceof e0.g) {
                return j1.f16188d;
            }
            if (interaction instanceof e0.d) {
                return j1.f16187c;
            }
            return null;
        }
        return j1.f16187c;
    }
}
