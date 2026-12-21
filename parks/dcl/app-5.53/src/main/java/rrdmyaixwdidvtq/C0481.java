package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.gson.Gson;
import kotlin.Metadata;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕϕϕΰΰΰϕ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0002"}, d2 = {"defaultGson", "Lcom/google/gson/Gson;", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0481 {

    /* JADX INFO: renamed from: Џ040FЏ040F040F040FЏ, reason: contains not printable characters */
    public static int f1963040F040F040F040F = 0;

    /* JADX INFO: renamed from: ЏЏ040F040F040F040FЏ, reason: contains not printable characters */
    public static int f1964040F040F040F040F = 1;

    /* JADX INFO: renamed from: ЏЏ040FЏЏЏ040F, reason: contains not printable characters */
    public static int f1965040F040F = 2;

    /* JADX INFO: renamed from: ЏЏЏ040F040F040FЏ, reason: contains not printable characters */
    public static int f1966040F040F040F = 87;

    /* JADX INFO: renamed from: ооо043E043E043E043E, reason: contains not printable characters */
    private static final Gson f1967043E043E043E043E = new Gson();

    static {
        int i = f1966040F040F040F;
        if (((f1964040F040F040F040F + i) * i) % f1965040F040F != f1963040F040F040F040F) {
            int iM3979040F = m3979040F();
            f1966040F040F040F = iM3979040F;
            f1963040F040F040F040F = 62;
            if ((iM3979040F * (f1964040F040F040F040F + iM3979040F)) % f1965040F040F != 0) {
                f1966040F040F040F = 83;
                f1963040F040F040F040F = 78;
            }
        }
    }

    /* JADX INFO: renamed from: Џ040F040F040F040F040FЏ, reason: contains not printable characters */
    public static int m3977040F040F040F040F040F() {
        return 2;
    }

    /* JADX INFO: renamed from: Џ040FЏЏЏЏ040F, reason: contains not printable characters */
    public static int m3978040F040F() {
        return 1;
    }

    /* JADX INFO: renamed from: ЏЏЏЏЏЏ040F, reason: contains not printable characters */
    public static int m3979040F() {
        return 97;
    }

    /* JADX INFO: renamed from: Ф0424ФФФФ0424, reason: contains not printable characters */
    public static final /* synthetic */ Gson m398004240424() {
        int i = f1966040F040F040F;
        if (((f1964040F040F040F040F + i) * i) % m3977040F040F040F040F040F() != f1963040F040F040F040F) {
            f1966040F040F040F = 78;
            f1963040F040F040F040F = m3979040F();
        }
        int i2 = f1966040F040F040F;
        if ((i2 * (m3978040F040F() + i2)) % f1965040F040F != 0) {
            f1966040F040F040F = m3979040F();
            f1963040F040F040F040F = m3979040F();
        }
        return f1967043E043E043E043E;
    }
}
