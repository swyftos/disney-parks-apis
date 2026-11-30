package b7;

import b8.l;
import b8.s;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public interface g {
    public static final g a = new a();

    class a implements g {
        private final b8.h b = new b8.h();

        a() {
        }

        @Override // b7.g
        public boolean a(androidx.media3.common.a aVar) {
            String str = aVar.o;
            return this.b.a(aVar) || Objects.equals(str, "application/cea-608") || Objects.equals(str, "application/x-mp4-cea-608") || Objects.equals(str, "application/cea-708");
        }

        @Override // b7.g
        public l b(androidx.media3.common.a aVar) {
            String str = aVar.o;
            if (str != null) {
                switch (str) {
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new c8.a(str, aVar.L, 16000L);
                    case "application/cea-708":
                        return new c8.c(aVar.L, aVar.r);
                }
            }
            if (!this.b.a(aVar)) {
                throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
            }
            s sVarC = this.b.c(aVar);
            return new b(sVarC.getClass().getSimpleName() + "Decoder", sVarC);
        }
    }

    boolean a(androidx.media3.common.a aVar);

    l b(androidx.media3.common.a aVar);
}
