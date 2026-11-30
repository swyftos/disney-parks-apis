package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.io.StringReader;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xy2 implements pq2 {
    public final /* synthetic */ r83 a;
    public final /* synthetic */ String b;

    public xy2(r83 r83Var, String str) {
        this.a = r83Var;
        this.b = str;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        Object objB;
        String str = (String) obj;
        vc0.j(str, "value");
        if (str.equals(Utils.Str.EMPTY_STRING)) {
            return lt5.a;
        }
        try {
            objB = this.a.c.a.b(new StringReader(str), ag.class);
        } catch (sr5 | NumberFormatException | StackOverflowError unused) {
            objB = null;
        }
        ag agVar = (ag) objB;
        r90 r90Var = fu0.a;
        r90Var.a("LensDeviceDependentRemoteAssetHttpResourceFactory", "Parsed device dependent asset: " + agVar, new Object[0]);
        if (agVar == null) {
            return lt5.a;
        }
        gr grVarA = gp3.a(agVar.getUrl());
        if (!(grVarA instanceof t6)) {
            r90Var.f("LensDeviceDependentRemoteAssetHttpResourceFactory", "Unsupported device dependent asset Uri: [" + grVarA + ']', new Object[0]);
            return lt5.a;
        }
        String checksum = agVar.getChecksum();
        String string = checksum != null ? rn.v(checksum).toString() : null;
        if (string == null || rn.l(string)) {
            r90Var.f("LensDeviceDependentRemoteAssetHttpResourceFactory", ej1.a(new StringBuilder("Ignoring device dependent asset ["), this.b, "] due to empty checksum"), new Object[0]);
            return lt5.a;
        }
        String str2 = this.b;
        vc0.i(str2, "id");
        return bd4.j0(new z33((t6) grVarA, string, new tb0(str2), null));
    }
}
