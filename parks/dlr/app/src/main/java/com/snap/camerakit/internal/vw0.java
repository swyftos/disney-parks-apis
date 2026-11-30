package com.snap.camerakit.internal;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vw0 implements pq2 {
    public final /* synthetic */ ng1 a;
    public final /* synthetic */ hr5 b;
    public final /* synthetic */ ju c;

    public vw0(ng1 ng1Var, hr5 hr5Var, ju juVar) {
        this.a = ng1Var;
        this.b = hr5Var;
        this.c = juVar;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) throws IllegalAccessException, IOException, InvocationTargetException {
        long j;
        Object obj2;
        String string;
        gh ghVar = (gh) obj;
        vc0.j(ghVar, "it");
        ng1 ng1Var = this.a;
        gr grVarB = this.b.b();
        vc0.g(grVarB, "null cannot be cast to non-null type com.snap.camerakit.common.Uri.NonEmpty");
        i06 i06Var = (i06) grVarB;
        ju juVar = this.c;
        ng1Var.getClass();
        g7 g7VarC = ghVar.c(i06Var.a());
        long j2 = g7VarC.a;
        String str = i06Var.a() + "/metainfo.json";
        if (ghVar.d(str)) {
            InputStream inputStreamB = ghVar.b(str);
            try {
                Map map = (Map) ng1Var.b.a(inputStreamB, r02.a);
                j = (map == null || (obj2 = map.get("updated_at_timestamp")) == null || (string = obj2.toString()) == null) ? g7VarC.b : Long.parseLong(string);
                wd0.a(inputStreamB, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    wd0.a(inputStreamB, th);
                    throw th2;
                }
            }
        } else {
            j = g7VarC.b;
        }
        return new y91(j2, j, juVar);
    }
}
