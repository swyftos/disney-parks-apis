package A1;

import java.util.Objects;

/* JADX INFO: compiled from: DefaultSubtitleParserFactory.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h implements r.a {
    @Override // A1.r.a
    public boolean c(J0.r rVar) {
        String str = rVar.f3463n;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // A1.r.a
    public r d(J0.r rVar) {
        String str = rVar.f3463n;
        if (str != null) {
            switch (str) {
                case "application/dvbsubs":
                    return new C1.a(rVar.f3466q);
                case "application/pgs":
                    return new D1.a();
                case "application/x-mp4-vtt":
                    return new I1.a();
                case "text/vtt":
                    return new I1.g();
                case "application/x-quicktime-tx3g":
                    return new H1.a(rVar.f3466q);
                case "text/x-ssa":
                    return new E1.b(rVar.f3466q);
                case "application/x-subrip":
                    return new F1.a();
                case "application/ttml+xml":
                    return new G1.d();
            }
        }
        throw new IllegalArgumentException("Unsupported MIME type: " + str);
    }

    @Override // A1.r.a
    public int e(J0.r rVar) {
        String str = rVar.f3463n;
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
}
