package p171n;

import androidx.p013lifecycle.LiveData;
import androidx.p013lifecycle.t;
import java.util.Objects;
import p261u.AbstractC5145q;
import p261u.O;
import p300x.E;
import p300x.InterfaceC5677z;
import p314y0.e;

/* JADX INFO: compiled from: CameraStateMachine.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E f48279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t<AbstractC5145q> f48280b;

    /* JADX INFO: compiled from: CameraStateMachine.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f48281a;

        static {
            int[] iArr = new int[InterfaceC5677z.a.values().length];
            f48281a = iArr;
            try {
                iArr[InterfaceC5677z.a.PENDING_OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f48281a[InterfaceC5677z.a.OPENING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f48281a[InterfaceC5677z.a.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f48281a[InterfaceC5677z.a.CONFIGURED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f48281a[InterfaceC5677z.a.CLOSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f48281a[InterfaceC5677z.a.RELEASING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f48281a[InterfaceC5677z.a.CLOSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f48281a[InterfaceC5677z.a.RELEASED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    P0(E e10) {
        this.f48279a = e10;
        t<AbstractC5145q> tVar = new t<>();
        this.f48280b = tVar;
        tVar.m(AbstractC5145q.a(AbstractC5145q.b.CLOSED));
    }

    private AbstractC5145q b() {
        return this.f48279a.c() ? AbstractC5145q.a(AbstractC5145q.b.OPENING) : AbstractC5145q.a(AbstractC5145q.b.PENDING_OPEN);
    }

    public LiveData<AbstractC5145q> a() {
        return this.f48280b;
    }

    public void c(InterfaceC5677z.a aVar, AbstractC5145q.a aVar2) {
        AbstractC5145q abstractC5145qB;
        switch (a.f48281a[aVar.ordinal()]) {
            case 1:
                abstractC5145qB = b();
                break;
            case 2:
                abstractC5145qB = AbstractC5145q.b(AbstractC5145q.b.OPENING, aVar2);
                break;
            case 3:
            case 4:
                abstractC5145qB = AbstractC5145q.b(AbstractC5145q.b.OPEN, aVar2);
                break;
            case 5:
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                abstractC5145qB = AbstractC5145q.b(AbstractC5145q.b.CLOSING, aVar2);
                break;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
            case e.BYTES_FIELD_NUMBER /* 8 */:
                abstractC5145qB = AbstractC5145q.b(AbstractC5145q.b.CLOSED, aVar2);
                break;
            default:
                throw new IllegalStateException("Unknown internal camera state: " + aVar);
        }
        O.a("CameraStateMachine", "New public camera state " + abstractC5145qB + " from " + aVar + " and " + aVar2);
        if (Objects.equals(this.f48280b.e(), abstractC5145qB)) {
            return;
        }
        O.a("CameraStateMachine", "Publishing new public camera state " + abstractC5145qB);
        this.f48280b.m(abstractC5145qB);
    }
}
