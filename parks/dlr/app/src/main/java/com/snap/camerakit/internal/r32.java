package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class r32 extends ec2 implements hx {
    public static final r32 b = new r32();

    public r32() {
        super(1);
    }

    @Override // com.snap.camerakit.internal.hx
    public final Object a(Object obj) {
        vc0.j(obj, "value");
        byte[] bytes = ("{ \"amount\": " + Math.max(0.0f, Math.min(((Float) obj).floatValue(), 1.0f)) + " }").getBytes(hn0.a);
        vc0.i(bytes, "this as java.lang.String).getBytes(charset)");
        return new y56(bytes, "application/json");
    }
}
