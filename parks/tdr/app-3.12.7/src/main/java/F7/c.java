package F7;

import jp.tokyodisneyresort.portalapp.domain.apis.veritrans.VeriTransApiException;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p221qb.D;
import p221qb.w;

/* JADX INFO: compiled from: VeriTransApiErrorInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LF7/c;", "Lqb/w;", "<init>", "()V", "Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c implements w {
    @Override // p221qb.w
    public D a(w.a chain) throws Exception {
        C4448t.f(chain, "chain");
        D dB = chain.b(chain.request());
        if (dB.Z() || dB.getCode() == 304) {
            return dB;
        }
        VeriTransError veriTransErrorN = p308x7.a.f60394a.n(dB);
        dB.close();
        if (veriTransErrorN != null) {
            throw new VeriTransApiException(veriTransErrorN);
        }
        throw new Exception("Unknown VeriTransError.");
    }
}
