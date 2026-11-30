package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mh0 extends ec2 implements fv3 {
    public static final mh0 b = new mh0();

    public mh0() {
        super(2);
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        Class cls = (Class) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        vc0.j(cls, "clazz");
        return Boolean.valueOf(cls.equals(cc.class) || cls.equals(v26.class) || zBooleanValue);
    }
}
