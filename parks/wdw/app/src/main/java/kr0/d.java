package kr0;

import java.util.Collections;

/* JADX INFO: loaded from: classes10.dex */
public class d extends c {
    public d(ir0.d dVar, k kVar) {
        super("JWT rejected due to invalid signature.", Collections.singletonList(new b.a(9, "Invalid JWS Signature: " + dVar)), kVar);
    }
}
