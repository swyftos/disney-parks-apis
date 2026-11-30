package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class g61 extends ec2 implements fv3 {
    public final /* synthetic */ fv3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g61(fv3 fv3Var) {
        super(2);
        this.b = fv3Var;
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        com.snap.camerakit.c.a.c.a aVar;
        int iIntValue = ((Number) obj).intValue();
        Boolean bool = (Boolean) obj2;
        bool.getClass();
        if (iIntValue == -1) {
            aVar = com.snap.camerakit.c.a.c.c.a;
        } else if (iIntValue == 0) {
            aVar = com.snap.camerakit.c.a.c.b.a;
        } else {
            if (iIntValue != 1) {
                throw new IllegalArgumentException(ue5.a(iIntValue, "Unexpected result: "));
            }
            aVar = com.snap.camerakit.c.a.c.a.a;
        }
        this.b.a(aVar, bool);
        return u92.a;
    }
}
