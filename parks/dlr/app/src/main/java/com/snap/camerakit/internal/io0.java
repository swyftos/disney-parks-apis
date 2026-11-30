package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class io0 extends ec2 implements fv3 {
    public static final io0 b = new io0();

    public io0() {
        super(2);
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        Boolean bool2 = (Boolean) obj2;
        vc0.j(bool, "lifecycleSignal");
        vc0.j(bool2, "externalSignal");
        return Boolean.valueOf(bool.booleanValue() || bool2.booleanValue());
    }
}
