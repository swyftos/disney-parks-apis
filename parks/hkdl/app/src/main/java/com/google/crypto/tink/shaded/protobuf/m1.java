package com.google.crypto.tink.shaded.protobuf;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class m1 extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;
    private final List<String> a;

    public m1(s0 s0Var) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.a = null;
    }

    public b0 a() {
        return new b0(getMessage());
    }
}
