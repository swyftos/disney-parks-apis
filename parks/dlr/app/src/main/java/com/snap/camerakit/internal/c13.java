package com.snap.camerakit.internal;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class c13 extends vc5 {
    public static final boolean a = hi2.f("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST", true);

    @Override // com.snap.camerakit.internal.vc5
    public final o8 a(Map map) {
        Boolean bool;
        try {
            boolean z = l30.b;
            if (map.containsKey("shuffleAddressList")) {
                Object obj = map.get("shuffleAddressList");
                if (!(obj instanceof Boolean)) {
                    throw new ClassCastException(String.format("value '%s' for key '%s' in '%s' is not Boolean", obj, "shuffleAddressList", map));
                }
                bool = (Boolean) obj;
            } else {
                bool = null;
            }
            return new o8(a ? new jn(bool) : new um1(bool));
        } catch (RuntimeException e) {
            return new o8(lg2.o.b(e).e("Failed parsing configuration for pick_first"));
        }
    }

    @Override // com.snap.camerakit.internal.vc5
    public final y25 b(za3 za3Var) {
        return a ? new rs0(za3Var) : new er2(za3Var);
    }

    @Override // com.snap.camerakit.internal.vc5
    public final String c() {
        return "pick_first";
    }
}
