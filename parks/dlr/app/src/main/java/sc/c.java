package sc;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import n3.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lsc/c;", "", "<init>", "()V", "Lsc/c$a;", "b", "Lsc/c$a;", "a", "()Lsc/c$a;", "font", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c {

    @NotNull
    public static final c a = new c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final a font = new a(new b.c(12, 14, 16, 18, 20), m.b.d());

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, d2 = {"Lsc/c$a;", "", "Lsc/b$c;", "size", "Ln3/m;", "family", "<init>", "(Lsc/b$c;Ln3/m;)V", "a", "Lsc/b$c;", "b", "()Lsc/b$c;", "Ln3/m;", "()Ln3/m;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @NotNull
        private final b.c size;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @NotNull
        private final m family;

        public a(@NotNull b.c cVar, @NotNull m mVar) {
            Intrinsics.checkNotNullParameter(cVar, "size");
            Intrinsics.checkNotNullParameter(mVar, "family");
            this.size = cVar;
            this.family = mVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final m getFamily() {
            return this.family;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final b.c getSize() {
            return this.size;
        }
    }

    private c() {
    }

    @NotNull
    public final a a() {
        return font;
    }
}
