package lc;

import k3.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Llc/c;", "", "<init>", "()V", "Llc/c$a;", "b", "Llc/c$a;", "a", "()Llc/c$a;", "font", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c {
    public static final c a = new c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final a font = new a(new b.c(12, 14, 16, 18, 20), l.b.d());

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, d2 = {"Llc/c$a;", "", "Llc/b$c;", "size", "Lk3/l;", "family", "<init>", "(Llc/b$c;Lk3/l;)V", "a", "Llc/b$c;", "b", "()Llc/b$c;", "Lk3/l;", "()Lk3/l;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final b.c size;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final l family;

        public a(b.c cVar, l lVar) {
            Intrinsics.checkNotNullParameter(cVar, "size");
            Intrinsics.checkNotNullParameter(lVar, "family");
            this.size = cVar;
            this.family = lVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final l getFamily() {
            return this.family;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final b.c getSize() {
            return this.size;
        }
    }

    private c() {
    }

    public final a a() {
        return font;
    }
}
