package B1;

import java.util.Objects;

/* JADX INFO: compiled from: DefaultSubtitleParserFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h implements r.a {
    @Override // B1.r.a
    public boolean b(K0.r rVar) {
        String str = rVar.f1908n;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // B1.r.a
    public int c(K0.r rVar) {
        String str = rVar.f1908n;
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
                case "application/x-subrip":
                case "application/ttml+xml":
                    return 1;
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }

    @Override // B1.r.a
    public r d(K0.r rVar) {
        String str = rVar.f1908n;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new D1.a(rVar.f1911q);
                case "application/pgs":
                    return new E1.a();
                case "application/x-mp4-vtt":
                    return new J1.a();
                case "text/vtt":
                    return new J1.g();
                case "application/x-quicktime-tx3g":
                    return new I1.a(rVar.f1911q);
                case "text/x-ssa":
                    return new F1.b(rVar.f1911q);
                case "application/x-subrip":
                    return new G1.a();
                case "application/ttml+xml":
                    return new H1.d();
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }
}
