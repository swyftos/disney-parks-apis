package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sb1 extends ec2 implements hc {
    public final /* synthetic */ yl1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb1(yl1 yl1Var) {
        super(0);
        this.b = yl1Var;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        try {
            ClassLoader classLoader = this.b.getClass().getClassLoader();
            if (classLoader != null) {
                classLoader.loadClass("com.google.android.gms.vision.face.FaceDetector");
            }
            v74 v74Var = new v74(this.b.a);
            fu0.a.a("OMSFDFactory", "Created GmsFaceDetectorFactory: " + v74Var, new Object[0]);
            return v74Var;
        } catch (ClassNotFoundException unused) {
            return te0.a;
        } catch (NoClassDefFoundError unused2) {
            return te0.a;
        }
    }
}
