package b8;

import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class h implements s.a {
    @Override // b8.s.a
    public boolean a(androidx.media3.common.a aVar) {
        String str = aVar.o;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // b8.s.a
    public int b(androidx.media3.common.a aVar) {
        String str = aVar.o;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                case "application/pgs":
                case "application/x-mp4-vtt":
                    return 2;
                case "text/vtt":
                    return 1;
                case "application/x-quicktime-tx3g":
                    return 2;
                case "text/x-ssa":
                    return 1;
                case "application/vobsub":
                    return 2;
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }

    @Override // b8.s.a
    public s c(androidx.media3.common.a aVar) {
        String str = aVar.o;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new d8.a(aVar.r);
                case "application/pgs":
                    return new e8.a();
                case "application/x-mp4-vtt":
                    return new k8.a();
                case "text/vtt":
                    return new k8.g();
                case "application/x-quicktime-tx3g":
                    return new i8.a(aVar.r);
                case "text/x-ssa":
                    return new f8.b(aVar.r);
                case "application/vobsub":
                    return new j8.a(aVar.r);
                case "application/x-subrip":
                    return new g8.a();
                case "application/ttml+xml":
                    return new h8.d();
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }
}
