package d7;

import g8.l;
import g8.s;
import java.util.Objects;

/* JADX INFO: loaded from: classes13.dex */
public interface g {
    public static final g a = new a();

    class a implements g {
        private final g8.h b = new g8.h();

        a() {
        }

        @Override // d7.g
        public boolean a(androidx.media3.common.a aVar) {
            String str = aVar.o;
            return this.b.a(aVar) || Objects.equals(str, "application/cea-608") || Objects.equals(str, "application/x-mp4-cea-608") || Objects.equals(str, "application/cea-708");
        }

        @Override // d7.g
        public l b(androidx.media3.common.a aVar) {
            String str = aVar.o;
            if (str != null) {
                switch (str) {
                    case "application/x-mp4-cea-608":
                    case "application/cea-608":
                        return new h8.a(str, aVar.L, 16000L);
                    case "application/cea-708":
                        return new h8.c(aVar.L, aVar.r);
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
