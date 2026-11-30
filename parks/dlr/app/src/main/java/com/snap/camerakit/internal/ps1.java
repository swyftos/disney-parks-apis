package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ps1 extends ec2 implements hc {
    public final /* synthetic */ LensesComponent.Carousel.Configuration b;
    public final /* synthetic */ a5 c;
    public final /* synthetic */ x64 d;
    public final /* synthetic */ hx e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps1(LensesComponent.Carousel.Configuration configuration, a5 a5Var, x64 x64Var, hx hxVar) {
        super(0);
        this.b = configuration;
        this.c = a5Var;
        this.d = x64Var;
        this.e = hxVar;
    }

    @Override // com.snap.camerakit.internal.hc
    public final Object a() throws Exception {
        a5 a5Var = this.c;
        x64 x64Var = this.d;
        hx hxVar = this.e;
        Set<String> setCall = this.b.getObservedGroupIdsProvider().call();
        vc0.i(setCall, "carouselConfiguration.ob…edGroupIdsProvider.call()");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setCall.iterator();
        while (it.hasNext()) {
            b56 b56Var = (b56) hxVar.a((String) it.next());
            if (b56Var != null) {
                arrayList.add(b56Var);
            }
        }
        return !arrayList.isEmpty() ? eh4.a(arrayList, a5Var, true, 12) : x64Var;
    }
}
