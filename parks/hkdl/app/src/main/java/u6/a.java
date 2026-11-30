package u6;

import com.google.common.base.p;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a {
    public k a(androidx.media3.exoplayer.rtsp.h hVar) {
        String str = (String) p.s(hVar.c.o);
        str.getClass();
        switch (str) {
            case "video/3gpp":
                return new e(hVar);
            case "video/hevc":
                return new g(hVar);
            case "audio/amr-wb":
            case "audio/3gpp":
                return new d(hVar);
            case "audio/mp4a-latm":
                return hVar.e.equals("MP4A-LATM") ? new h(hVar) : new b(hVar);
            case "audio/ac3":
                return new c(hVar);
            case "audio/raw":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
                return new l(hVar);
            case "video/mp4v-es":
                return new i(hVar);
            case "video/avc":
                return new f(hVar);
            case "audio/opus":
                return new j(hVar);
            case "video/x-vnd.on2.vp8":
                return new n(hVar);
            case "video/x-vnd.on2.vp9":
                return new o(hVar);
            default:
                return null;
        }
    }
}
