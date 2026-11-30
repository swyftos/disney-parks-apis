package up0;

import java.util.Collections;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class d extends c {
    public d(sp0.d dVar, k kVar) {
        super("JWT rejected due to invalid signature.", Collections.singletonList(new b.a(9, "Invalid JWS Signature: " + dVar)), kVar);
    }
}
