package p112x;

import android.hardware.camera2.CaptureResult;
import p117y.h;

/* JADX INFO: compiled from: CameraCaptureResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface r {

    /* JADX INFO: compiled from: CameraCaptureResult.java */
    public static final class a implements r {
        public static r l() {
            return new a();
        }

        @Override // p112x.r
        public w0 b() {
            return w0.b();
        }

        @Override // p112x.r
        public long c() {
            return -1L;
        }

        @Override // p112x.r
        public EnumC1456q d() {
            return EnumC1456q.UNKNOWN;
        }

        @Override // p112x.r
        public EnumC1454o e() {
            return EnumC1454o.UNKNOWN;
        }

        @Override // p112x.r
        public CaptureResult f() {
            return null;
        }

        @Override // p112x.r
        public EnumC1450k g() {
            return EnumC1450k.UNKNOWN;
        }

        @Override // p112x.r
        public EnumC1453n h() {
            return EnumC1453n.UNKNOWN;
        }

        @Override // p112x.r
        public EnumC1455p i() {
            return EnumC1455p.UNKNOWN;
        }

        @Override // p112x.r
        public EnumC1452m j() {
            return EnumC1452m.UNKNOWN;
        }

        @Override // p112x.r
        public EnumC1451l k() {
            return EnumC1451l.UNKNOWN;
        }
    }

    default void a(h.b bVar) {
        bVar.g(d());
    }

    w0 b();

    long c();

    EnumC1456q d();

    EnumC1454o e();

    default CaptureResult f() {
        return null;
    }

    EnumC1450k g();

    EnumC1453n h();

    EnumC1455p i();

    EnumC1452m j();

    EnumC1451l k();
}
