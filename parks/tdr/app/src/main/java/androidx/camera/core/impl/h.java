package androidx.camera.core.impl;

import p098u.O;
import p098u.Z;
import p112x.o0;
import p112x.x0;

/* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h implements o0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Z f7465d;

    /* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
    class a implements Z {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f7466d;

        a(long j5) {
            this.f7466d = j5;
        }

        @Override // p098u.Z
        public long a() {
            return this.f7466d;
        }

        @Override // p098u.Z
        public Z.c e(Z.b bVar) {
            return bVar.a() == 1 ? Z.c.f19973d : Z.c.f19974e;
        }
    }

    /* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
    public static final class b implements o0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Z f7468d;

        public b(long j5) {
            this.f7468d = new h(j5);
        }

        @Override // p098u.Z
        public long a() {
            return this.f7468d.a();
        }

        @Override // p112x.o0
        public Z c(long j5) {
            return new b(j5);
        }

        @Override // p098u.Z
        public Z.c e(Z.b bVar) {
            if (this.f7468d.e(bVar).d()) {
                return Z.c.f19974e;
            }
            Throwable thB = bVar.b();
            if (thB instanceof CameraValidator.CameraIdListIncorrectException) {
                O.c("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                if (((CameraValidator.CameraIdListIncorrectException) thB).a() > 0) {
                    return Z.c.f19976g;
                }
            }
            return Z.c.f19973d;
        }
    }

    public h(long j5) {
        this.f7465d = new x0(j5, new a(j5));
    }

    @Override // p098u.Z
    public long a() {
        return this.f7465d.a();
    }

    @Override // p112x.o0
    public Z c(long j5) {
        return new h(j5);
    }

    @Override // p098u.Z
    public Z.c e(Z.b bVar) {
        return this.f7465d.e(bVar);
    }
}
