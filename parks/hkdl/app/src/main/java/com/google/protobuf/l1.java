package com.google.protobuf;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class l1 extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;
    private final List<String> a;

    public l1(q0 q0Var) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.a = null;
    }

    public a0 a() {
        return new a0(getMessage());
    }
}
