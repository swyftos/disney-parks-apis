package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class v66 extends ec2 implements fv3 {
    public final /* synthetic */ char[] b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v66(char[] cArr, boolean z) {
        super(2);
        this.b = cArr;
        this.c = z;
    }

    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        CharSequence charSequence = (CharSequence) obj;
        int iIntValue = ((Number) obj2).intValue();
        vc0.j(charSequence, "$this$$receiver");
        int iE = rn.e(charSequence, this.b, iIntValue, this.c);
        if (iE < 0) {
            return null;
        }
        return new y56(Integer.valueOf(iE), 1);
    }
}
