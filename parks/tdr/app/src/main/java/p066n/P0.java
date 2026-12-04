package p066n;

import androidx.p005lifecycle.LiveData;
import androidx.p005lifecycle.t;
import java.util.Objects;
import p098u.AbstractC1396q;
import p098u.O;
import p112x.E;
import p112x.InterfaceC1464z;
import p123z0.e;

/* JADX INFO: compiled from: CameraStateMachine.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E f18531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t<AbstractC1396q> f18532b;

    /* JADX INFO: compiled from: CameraStateMachine.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18533a;

        static {
            int[] iArr = new int[InterfaceC1464z.a.values().length];
            f18533a = iArr;
            try {
                iArr[InterfaceC1464z.a.PENDING_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18533a[InterfaceC1464z.a.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18533a[InterfaceC1464z.a.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f18533a[InterfaceC1464z.a.CONFIGURED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18533a[InterfaceC1464z.a.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18533a[InterfaceC1464z.a.RELEASING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f18533a[InterfaceC1464z.a.CLOSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f18533a[InterfaceC1464z.a.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    P0(E e5) {
        this.f18531a = e5;
        t<AbstractC1396q> tVar = new t<>();
        this.f18532b = tVar;
        tVar.m(AbstractC1396q.a(AbstractC1396q.b.CLOSED));
    }

    private AbstractC1396q b() {
        return this.f18531a.c() ? AbstractC1396q.a(AbstractC1396q.b.OPENING) : AbstractC1396q.a(AbstractC1396q.b.PENDING_OPEN);
    }

    public LiveData<AbstractC1396q> a() {
        return this.f18532b;
    }

    public void c(InterfaceC1464z.a aVar, AbstractC1396q.a aVar2) {
        AbstractC1396q abstractC1396qB;
        switch (a.f18533a[aVar.ordinal()]) {
            case 1:
                abstractC1396qB = b();
                break;
            case 2:
                abstractC1396qB = AbstractC1396q.b(AbstractC1396q.b.OPENING, aVar2);
                break;
            case 3:
            case 4:
                abstractC1396qB = AbstractC1396q.b(AbstractC1396q.b.OPEN, aVar2);
                break;
            case 5:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                abstractC1396qB = AbstractC1396q.b(AbstractC1396q.b.CLOSING, aVar2);
                break;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
            case e.BYTES_FIELD_NUMBER /* 8 */:
                abstractC1396qB = AbstractC1396q.b(AbstractC1396q.b.CLOSED, aVar2);
                break;
            default:
                throw new IllegalStateException("Unknown internal camera state: " + aVar);
        }
        O.a("CameraStateMachine", "New public camera state " + abstractC1396qB + " from " + aVar + " and " + aVar2);
        if (Objects.equals(this.f18532b.e(), abstractC1396qB)) {
            return;
        }
        O.a("CameraStateMachine", "Publishing new public camera state " + abstractC1396qB);
        this.f18532b.m(abstractC1396qB);
    }
}
