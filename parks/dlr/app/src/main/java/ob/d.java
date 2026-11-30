package ob;

import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0019\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\u0005\u001a\u0019\u0010\t\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\u0005\"\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000b\"\u0014\u0010\u0010\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000b\"\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000b\"\u0014\u0010\u0014\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000b\"\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000b\"\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u000b¨\u0006\u0019"}, d2 = {"Llb/h;", "Lokio/BufferedSource;", "source", "", "c", "(Llb/h;Lokio/BufferedSource;)Z", "e", "b", "d", "a", "Lokio/g;", "Lokio/g;", "GIF_HEADER_87A", "GIF_HEADER_89A", "WEBP_HEADER_RIFF", "WEBP_HEADER_WEBP", "WEBP_HEADER_VPX8", "f", "HEIF_HEADER_FTYP", "g", "HEIF_HEADER_MSF1", "h", "HEIF_HEADER_HEVC", "i", "HEIF_HEADER_HEVX", "coil-gif_release"}, k = 2, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class d {

    @NotNull
    private static final okio.g a;

    @NotNull
    private static final okio.g b;

    @NotNull
    private static final okio.g c;

    @NotNull
    private static final okio.g d;

    @NotNull
    private static final okio.g e;

    @NotNull
    private static final okio.g f;

    @NotNull
    private static final okio.g g;

    @NotNull
    private static final okio.g h;

    @NotNull
    private static final okio.g i;

    static {
        okio.g.a aVar = okio.g.d;
        a = aVar.d("GIF87a");
        b = aVar.d("GIF89a");
        c = aVar.d("RIFF");
        d = aVar.d("WEBP");
        e = aVar.d("VP8X");
        f = aVar.d("ftyp");
        g = aVar.d("msf1");
        h = aVar.d("hevc");
        i = aVar.d("hevx");
    }

    public static final boolean a(@NotNull p000lb.h hVar, @NotNull BufferedSource bufferedSource) {
        if (d(hVar, bufferedSource)) {
            return bufferedSource.A(8L, g) || bufferedSource.A(8L, h) || bufferedSource.A(8L, i);
        }
        return false;
    }

    public static final boolean b(@NotNull p000lb.h hVar, @NotNull BufferedSource bufferedSource) {
        return e(hVar, bufferedSource) && bufferedSource.A(12L, e) && bufferedSource.request(21L) && ((byte) (bufferedSource.getBuffer().P(20L) & 2)) > 0;
    }

    public static final boolean c(@NotNull p000lb.h hVar, @NotNull BufferedSource bufferedSource) {
        return bufferedSource.A(0L, b) || bufferedSource.A(0L, a);
    }

    public static final boolean d(@NotNull p000lb.h hVar, @NotNull BufferedSource bufferedSource) {
        return bufferedSource.A(4L, f);
    }

    public static final boolean e(@NotNull p000lb.h hVar, @NotNull BufferedSource bufferedSource) {
        return bufferedSource.A(0L, c) && bufferedSource.A(8L, d);
    }
}
