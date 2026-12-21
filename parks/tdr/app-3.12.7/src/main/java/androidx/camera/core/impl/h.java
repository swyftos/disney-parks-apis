package androidx.camera.core.impl;

import p261u.O;
import p261u.Z;
import p300x.o0;
import p300x.x0;

/* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h implements o0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Z f16817d;

    /* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
    class a implements Z {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f16818d;

        a(long j10) {
            this.f16818d = j10;
        }

        @Override // p261u.Z
        public long a() {
            return this.f16818d;
        }

        @Override // p261u.Z
        public Z.c e(Z.b bVar) {
            return bVar.a() == 1 ? Z.c.f54654d : Z.c.f54655e;
        }
    }

    /* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
    public static final class b implements o0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Z f16820d;

        public b(long j10) {
            this.f16820d = new h(j10);
        }

        @Override // p261u.Z
        public long a() {
            return this.f16820d.a();
        }

        @Override // p300x.o0
        public Z c(long j10) {
            return new b(j10);
        }

        @Override // p261u.Z
        public Z.c e(Z.b bVar) {
            if (this.f16820d.e(bVar).d()) {
                return Z.c.f54655e;
            }
            Throwable thB = bVar.b();
            if (thB instanceof CameraValidator.CameraIdListIncorrectException) {
                O.c("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                if (((CameraValidator.CameraIdListIncorrectException) thB).a() > 0) {
                    return Z.c.f54657g;
                }
            }
            return Z.c.f54654d;
        }
    }

    public h(long j10) {
        this.f16817d = new x0(j10, new a(j10));
    }

    @Override // p261u.Z
    public long a() {
        return this.f16817d.a();
    }

    @Override // p300x.o0
    public Z c(long j10) {
        return new h(j10);
    }

    @Override // p261u.Z
    public Z.c e(Z.b bVar) {
        return this.f16817d.e(bVar);
    }
}
