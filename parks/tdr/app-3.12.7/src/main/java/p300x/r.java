package p300x;

import android.hardware.camera2.CaptureResult;
import p313y.h;

/* JADX INFO: compiled from: CameraCaptureResult.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface r {

    /* JADX INFO: compiled from: CameraCaptureResult.java */
    public static final class a implements r {
        public static r l() {
            return new a();
        }

        @Override // p300x.r
        public w0 b() {
            return w0.b();
        }

        @Override // p300x.r
        public long c() {
            return -1L;
        }

        @Override // p300x.r
        public EnumC5669q d() {
            return EnumC5669q.UNKNOWN;
        }

        @Override // p300x.r
        public EnumC5667o e() {
            return EnumC5667o.UNKNOWN;
        }

        @Override // p300x.r
        public CaptureResult f() {
            return null;
        }

        @Override // p300x.r
        public EnumC5663k g() {
            return EnumC5663k.UNKNOWN;
        }

        @Override // p300x.r
        public EnumC5666n h() {
            return EnumC5666n.UNKNOWN;
        }

        @Override // p300x.r
        public EnumC5668p i() {
            return EnumC5668p.UNKNOWN;
        }

        @Override // p300x.r
        public EnumC5665m j() {
            return EnumC5665m.UNKNOWN;
        }

        @Override // p300x.r
        public EnumC5664l k() {
            return EnumC5664l.UNKNOWN;
        }
    }

    default void a(h.b bVar) {
        bVar.g(d());
    }

    w0 b();

    long c();

    EnumC5669q d();

    EnumC5667o e();

    default CaptureResult f() {
        return null;
    }

    EnumC5663k g();

    EnumC5666n h();

    EnumC5668p i();

    EnumC5665m j();

    EnumC5664l k();
}
