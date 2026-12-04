package Z0;

import B1.l;
import K0.r;
import java.util.Objects;

/* JADX INFO: compiled from: SubtitleDecoderFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public interface g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f5389a = new a();

    /* JADX INFO: compiled from: SubtitleDecoderFactory.java */
    class a implements g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final B1.h f5390b = new B1.h();

        a() {
        }

        @Override // Z0.g
        public l a(r rVar) {
            String str = rVar.f1908n;
            if (str != null) {
                switch (str) {
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new C1.a(str, rVar.f1889G, 16000L);
                    case "application/cea-708":
                        return new C1.c(rVar.f1889G, rVar.f1911q);
                }
            }
            if (!this.f5390b.b(rVar)) {
                throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
            }
            B1.r rVarD = this.f5390b.d(rVar);
            return new b(rVarD.getClass().getSimpleName() + "Decoder", rVarD);
        }

        @Override // Z0.g
        public boolean b(r rVar) {
            String str = rVar.f1908n;
            return this.f5390b.b(rVar) || Objects.equals(str, "application/cea-608") || Objects.equals(str, "application/x-mp4-cea-608") || Objects.equals(str, "application/cea-708");
        }
    }

    l a(r rVar);

    boolean b(r rVar);
}
