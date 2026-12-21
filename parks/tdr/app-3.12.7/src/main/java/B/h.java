package B;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p261u.G;
import p261u.O;

/* JADX INFO: compiled from: ScreenFlashWrapper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00062\u00020\u0001:\u0001\rB\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0007J\r\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0007R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001a¨\u0006\u001c"}, d2 = {"LB/h;", "Lu/G$i;", "screenFlash", "<init>", "(Lu/G$i;)V", "Lza/G;", "e", "()V", "d", "", "expirationTimeMillis", "Lu/G$j;", "screenFlashListener", "a", "(JLu/G$j;)V", "clear", "f", "Lu/G$i;", "Ljava/lang/Object;", "b", "Ljava/lang/Object;", "lock", "", "c", "Z", "isClearScreenFlashPending", "Lu/G$j;", "pendingListener", "camera-core_release"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class h implements G.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final G.i screenFlash;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Object lock;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isClearScreenFlashPending;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private G.j pendingListener;

    /* JADX INFO: renamed from: B.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ScreenFlashWrapper.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"LB/h$a;", "", "<init>", "()V", "Lu/G$i;", "screenFlash", "LB/h;", "a", "(Lu/G$i;)LB/h;", "", "TAG", "Ljava/lang/String;", "camera-core_release"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final h a(G.i screenFlash) {
            return new h(screenFlash, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ h(G.i iVar, C4440k c4440k) {
        this(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(h this$0) {
        C4448t.f(this$0, "this$0");
        synchronized (this$0.lock) {
            try {
                if (this$0.pendingListener == null) {
                    O.l("ScreenFlashWrapper", "apply: pendingListener is null!");
                }
                this$0.e();
                p337za.G g10 = p337za.G.f62060a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void d() {
        p337za.G g10;
        synchronized (this.lock) {
            try {
                if (this.isClearScreenFlashPending) {
                    G.i iVar = this.screenFlash;
                    if (iVar != null) {
                        iVar.clear();
                        g10 = p337za.G.f62060a;
                    } else {
                        g10 = null;
                    }
                    if (g10 == null) {
                        O.c("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    O.l("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
                }
                this.isClearScreenFlashPending = false;
                p337za.G g11 = p337za.G.f62060a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void e() {
        synchronized (this.lock) {
            try {
                G.j jVar = this.pendingListener;
                if (jVar != null) {
                    jVar.a();
                }
                this.pendingListener = null;
                p337za.G g10 = p337za.G.f62060a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final h g(G.i iVar) {
        return INSTANCE.a(iVar);
    }

    @Override // u.G.i
    public void a(long expirationTimeMillis, G.j screenFlashListener) {
        p337za.G g10;
        C4448t.f(screenFlashListener, "screenFlashListener");
        synchronized (this.lock) {
            this.isClearScreenFlashPending = true;
            this.pendingListener = screenFlashListener;
            p337za.G g11 = p337za.G.f62060a;
        }
        G.i iVar = this.screenFlash;
        if (iVar != null) {
            iVar.a(expirationTimeMillis, new G.j() { // from class: B.g
                @Override // u.G.j
                public final void a() {
                    h.c(this.f413a);
                }
            });
            g10 = p337za.G.f62060a;
        } else {
            g10 = null;
        }
        if (g10 == null) {
            O.c("ScreenFlashWrapper", "apply: screenFlash is null!");
            e();
        }
    }

    @Override // u.G.i
    public void clear() {
        d();
    }

    public final void f() {
        e();
        d();
    }

    private h(G.i iVar) {
        this.screenFlash = iVar;
        this.lock = new Object();
    }
}
