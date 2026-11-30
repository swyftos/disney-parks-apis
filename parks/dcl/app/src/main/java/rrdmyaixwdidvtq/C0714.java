package rrdmyaixwdidvtq;

import com.google.gson.Gson;
import kotlin.Metadata;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕϕΰΰΰϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0002"}, d2 = {"defaultGson", "Lcom/google/gson/Gson;", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class C0714 {

    /* JADX INFO: renamed from: Џ040FЏ040F040F040FЏ, reason: contains not printable characters */
    public static int f4626040F040F040F040F = 0;

    /* JADX INFO: renamed from: ЏЏ040F040F040F040FЏ, reason: contains not printable characters */
    public static int f4627040F040F040F040F = 1;

    /* JADX INFO: renamed from: ЏЏ040FЏЏЏ040F, reason: contains not printable characters */
    public static int f4628040F040F = 2;

    /* JADX INFO: renamed from: ЏЏЏ040F040F040FЏ, reason: contains not printable characters */
    public static int f4629040F040F040F = 87;

    /* JADX INFO: renamed from: ооо043E043E043E043E, reason: contains not printable characters */
    private static final Gson f4630043E043E043E043E = new Gson();

    static {
        int i = f4629040F040F040F;
        if (((f4627040F040F040F040F + i) * i) % f4628040F040F != f4626040F040F040F040F) {
            int iM11309040F = m11309040F();
            f4629040F040F040F = iM11309040F;
            f4626040F040F040F040F = 62;
            if ((iM11309040F * (f4627040F040F040F040F + iM11309040F)) % f4628040F040F != 0) {
                f4629040F040F040F = 83;
                f4626040F040F040F040F = 78;
            }
        }
    }

    /* JADX INFO: renamed from: Џ040F040F040F040F040FЏ, reason: contains not printable characters */
    public static int m11307040F040F040F040F040F() {
        return 2;
    }

    /* JADX INFO: renamed from: Џ040FЏЏЏЏ040F, reason: contains not printable characters */
    public static int m11308040F040F() {
        return 1;
    }

    /* JADX INFO: renamed from: ЏЏЏЏЏЏ040F, reason: contains not printable characters */
    public static int m11309040F() {
        return 97;
    }

    /* JADX INFO: renamed from: Ф0424ФФФФ0424, reason: contains not printable characters */
    public static final /* synthetic */ Gson m1131004240424() {
        int i = f4629040F040F040F;
        if (((f4627040F040F040F040F + i) * i) % m11307040F040F040F040F040F() != f4626040F040F040F040F) {
            f4629040F040F040F = 78;
            f4626040F040F040F040F = m11309040F();
        }
        int i2 = f4629040F040F040F;
        if ((i2 * (m11308040F040F() + i2)) % f4628040F040F != 0) {
            f4629040F040F040F = m11309040F();
            f4626040F040F040F040F = m11309040F();
        }
        return f4630043E043E043E043E;
    }
}
