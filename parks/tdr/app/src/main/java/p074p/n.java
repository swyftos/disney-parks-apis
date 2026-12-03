package p074p;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;
import p062m0.h;

/* JADX INFO: compiled from: OutputConfigurationCompatApi28Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class n extends m {

    /* JADX INFO: compiled from: OutputConfigurationCompatApi28Impl.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final OutputConfiguration f19263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f19264b = 1;

        a(OutputConfiguration outputConfiguration) {
            this.f19263a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f19263a, aVar.f19263a) && this.f19264b == aVar.f19264b;
        }

        public int hashCode() {
            int iHashCode = this.f19263a.hashCode() ^ 31;
            return Long.hashCode(this.f19264b) ^ ((iHashCode << 5) - iHashCode);
        }
    }

    n(int i5, Surface surface) {
        this(new a(new OutputConfiguration(i5, surface)));
    }

    static n j(OutputConfiguration outputConfiguration) {
        return new n(new a(outputConfiguration));
    }

    @Override // p074p.p, p.k.a
    public void d(long j5) {
        ((a) this.f19265a).f19264b = j5;
    }

    @Override // p074p.p, p.k.a
    public void e(String str) {
        ((OutputConfiguration) h()).setPhysicalCameraId(str);
    }

    @Override // p074p.m, p074p.l, p074p.p, p.k.a
    public Object h() {
        h.a(this.f19265a instanceof a);
        return ((a) this.f19265a).f19263a;
    }

    n(Object obj) {
        super(obj);
    }
}
