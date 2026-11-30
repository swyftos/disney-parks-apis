package com.google.protobuf;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class v2 extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;
    private final List<String> a;

    public v2(k1 k1Var) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.a = null;
    }

    private static String b(List<String> list) {
        StringBuilder sb = new StringBuilder("Message missing required fields: ");
        boolean z = true;
        for (String str : list) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public n0 a() {
        return new n0(getMessage());
    }

    public v2(List<String> list) {
        super(b(list));
        this.a = list;
    }
}
