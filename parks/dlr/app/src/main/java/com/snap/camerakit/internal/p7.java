package com.snap.camerakit.internal;

import android.view.ViewGroup;
import android.view.ViewStub;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class p7 extends ec2 implements j25 {
    public final /* synthetic */ hx b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(hx hxVar) {
        super(4);
        this.b = hxVar;
    }

    @Override // com.snap.camerakit.internal.j25
    public final Object e(Object obj, Integer num, Integer num2, Integer num3) {
        ViewGroup viewGroup = (ViewGroup) obj;
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        int iIntValue3 = num3.intValue();
        vc0.j(viewGroup, "$this$null");
        ViewStub viewStub = (ViewStub) viewGroup.findViewById(iIntValue2);
        if (viewStub != null) {
            return viewStub;
        }
        ViewStub viewStub2 = new ViewStub(viewGroup.getContext());
        hx hxVar = this.b;
        viewStub2.setId(iIntValue2);
        viewStub2.setInflatedId(iIntValue3);
        hxVar.a(viewStub2);
        viewGroup.addView(viewStub2, iIntValue);
        return viewStub2;
    }
}
