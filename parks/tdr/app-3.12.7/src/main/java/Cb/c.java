package Cb;

import Eb.g;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.List;
import java.util.Set;
import p144kotlin.Metadata;
import p144kotlin.collections.U;
import p144kotlin.jvm.internal.C4448t;
import p221qb.C4867g;
import p221qb.t;

/* JADX INFO: compiled from: CertificateBlocklist.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"LCb/c;", "", "<init>", "()V", "Lqb/t;", "handshake", "", "a", "(Lqb/t;)Z", "", "LEb/g;", "b", "Ljava/util/Set;", "blockedCertificateSha256s", "okhttp"}, k = 1, mv = {1, p314y0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f1415a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final Set<g> blockedCertificateSha256s;

    static {
        g.Companion companion = g.INSTANCE;
        blockedCertificateSha256s = U.g(companion.a("43bffa19d6ef651451f6841e019931e96f6f2eaeff28ab4b6f1ce4576de2717b"), companion.a("49dd353dc2b919a3770645117d0e60c16115e7d1bc259eefe734b00ea434fe5f"), companion.a("5c0660a2b164910d8ff589c18e14552e9e0ec237dcefe2cb736d41a4811f81a0"), companion.a("63ecefee431d49523bc1136c4e72d0206a477086caf606cd5cf025686c109cf8"), companion.a("92c063d67e8f14db71d288e11266ffdaf69cbf115f7bab14f3bc2f68d25e0e30"), companion.a("e0254c7fcdc265e2f0f8a428dabb75ab4ae039b4872d62f5ee57f0877d5a8a41"), companion.a("ebed6475c2c2d80fcb199f3fe8dd6e6b3ce60b77eb15d4e42c3dec0c6f5b5105"), companion.a("ec4ffa1ad0ac88081314b7aaffef6a91f97cd57291bb5ba686c5415f5eb4f6b6"));
    }

    private c() {
    }

    public final boolean a(t handshake) {
        C4448t.f(handshake, "handshake");
        List<Certificate> listD = handshake.d();
        if (listD != null && listD.isEmpty()) {
            return false;
        }
        for (Certificate certificate : listD) {
            C4867g.Companion companion = C4867g.INSTANCE;
            C4448t.d(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            if (blockedCertificateSha256s.contains(companion.c((X509Certificate) certificate))) {
                return true;
            }
        }
        return false;
    }
}
