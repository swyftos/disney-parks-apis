package k3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p008k1.n3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \f2\u00020\u0001:\u0002\f\u0006B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001d\u0010\u0003\u001a\u00020\u00028G¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lk3/l;", "", "", "canLoadSynchronously", "<init>", "(Z)V", "a", "Z", "getCanLoadSynchronously", "()Z", "getCanLoadSynchronously$annotations", "()V", "b", "Lk3/j;", "Lk3/i0;", "Lk3/s0;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final s0 f19364c = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h0 f19365d = new h0("sans-serif", "FontFamily.SansSerif");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final h0 f19366e = new h0("serif", "FontFamily.Serif");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h0 f19367f = new h0("monospace", "FontFamily.Monospace");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final h0 f19368g = new h0("cursive", "FontFamily.Cursive");

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean canLoadSynchronously;

    /* JADX INFO: renamed from: k3.l$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\u0012\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\r¨\u0006\u0014"}, d2 = {"Lk3/l$a;", "", "<init>", "()V", "Lk3/s0;", "Default", "Lk3/s0;", "b", "()Lk3/s0;", "Lk3/h0;", "SansSerif", "Lk3/h0;", "d", "()Lk3/h0;", "Serif", "e", "Monospace", "c", "Cursive", "a", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final h0 a() {
            return l.f19368g;
        }

        public final s0 b() {
            return l.f19364c;
        }

        public final h0 c() {
            return l.f19367f;
        }

        public final h0 d() {
            return l.f19365d;
        }

        public final h0 e() {
            return l.f19366e;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J?\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f\u0082\u0001\u0001\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lk3/l$b;", "", "Lk3/l;", "fontFamily", "Lk3/d0;", "fontWeight", "Lk3/y;", "fontStyle", "Lk3/z;", "fontSynthesis", "Lk1/n3;", "b", "(Lk3/l;Lk3/d0;II)Lk1/n3;", "Lk3/p;", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b {
        static /* synthetic */ n3 a(b bVar, l lVar, FontWeight fontWeight, int i6, int i7, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolve-DPcqOEQ");
            }
            if ((i8 & 1) != 0) {
                lVar = null;
            }
            if ((i8 & 2) != 0) {
                fontWeight = FontWeight.INSTANCE.f();
            }
            if ((i8 & 4) != 0) {
                i6 = y.INSTANCE.b();
            }
            if ((i8 & 8) != 0) {
                i7 = z.INSTANCE.a();
            }
            return bVar.b(lVar, fontWeight, i6, i7);
        }

        n3<Object> b(l fontFamily, FontWeight fontWeight, int fontStyle, int fontSynthesis);
    }

    public /* synthetic */ l(boolean z6, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6);
    }

    private l(boolean z6) {
        this.canLoadSynchronously = z6;
    }
}
