package Y0;

import A1.l;
import J0.r;
import java.util.Objects;

/* JADX INFO: compiled from: SubtitleDecoderFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public interface g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f13556a = new a();

    /* JADX INFO: compiled from: SubtitleDecoderFactory.java */
    class a implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final A1.h f13557b = new A1.h();

        a() {
        }

        @Override // Y0.g
        public l a(r rVar) {
            String str = rVar.f3463n;
            if (str != null) {
                switch (str) {
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new B1.a(str, rVar.f3444G, 16000L);
                    case "application/cea-708":
                        return new B1.c(rVar.f3444G, rVar.f3466q);
                }
            }
            if (!this.f13557b.c(rVar)) {
                throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
            }
            A1.r rVarD = this.f13557b.d(rVar);
            return new b(rVarD.getClass().getSimpleName() + "Decoder", rVarD);
        }

        @Override // Y0.g
        public boolean c(r rVar) {
            String str = rVar.f3463n;
            return this.f13557b.c(rVar) || Objects.equals(str, "application/cea-608") || Objects.equals(str, "application/x-mp4-cea-608") || Objects.equals(str, "application/cea-708");
        }
    }

    l a(r rVar);

    boolean c(r rVar);
}
