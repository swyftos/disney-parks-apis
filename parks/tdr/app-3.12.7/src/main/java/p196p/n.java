package p196p;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;
import p146l0.h;

/* JADX INFO: compiled from: OutputConfigurationCompatApi28Impl.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class n extends m {

    /* JADX INFO: compiled from: OutputConfigurationCompatApi28Impl.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final OutputConfiguration f49814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f49815b = 1;

        a(OutputConfiguration outputConfiguration) {
            this.f49814a = outputConfiguration;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f49814a, aVar.f49814a) && this.f49815b == aVar.f49815b;
        }

        public int hashCode() {
            int iHashCode = this.f49814a.hashCode() ^ 31;
            return Long.hashCode(this.f49815b) ^ ((iHashCode << 5) - iHashCode);
        }
    }

    n(int i10, Surface surface) {
        this(new a(new OutputConfiguration(i10, surface)));
    }

    static n j(OutputConfiguration outputConfiguration) {
        return new n(new a(outputConfiguration));
    }

    @Override // p196p.p, p.k.a
    public void d(long j10) {
        ((a) this.f49816a).f49815b = j10;
    }

    @Override // p196p.p, p.k.a
    public void e(String str) {
        ((OutputConfiguration) h()).setPhysicalCameraId(str);
    }

    @Override // p196p.m, p196p.l, p196p.p, p.k.a
    public Object h() {
        h.a(this.f49816a instanceof a);
        return ((a) this.f49816a).f49814a;
    }

    n(Object obj) {
        super(obj);
    }
}
