package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class w20 extends ec2 implements hc {
    public final /* synthetic */ pn4 b;
    public final /* synthetic */ pn4 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w20(pn4 pn4Var, pn4 pn4Var2) {
        super(0);
        this.b = pn4Var;
        this.c = pn4Var2;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() {
        int iIntValue = ((Number) this.b.a).intValue();
        Object obj = this.c.a;
        if (((Number) obj).intValue() < 0) {
            obj = null;
        }
        Integer num = (Integer) obj;
        return Integer.valueOf((((num != null ? num.intValue() : iIntValue) - iIntValue) + n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER) % n36.CHEERIOS_FLIGHT_COMPLETE_FIELD_NUMBER);
    }
}
