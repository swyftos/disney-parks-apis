package com.snap.camerakit.internal;

import com.snap.camerakit.lenses.LensesComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jf1 implements pq2 {
    public final /* synthetic */ tb0 a;

    public jf1(tb0 tb0Var) {
        this.a = tb0Var;
    }

    public static final void b(gp0 gp0Var, Set set, final tb0 tb0Var, oj5 oj5Var) {
        final Set setR;
        y56 y56Var;
        Map map;
        byte[] bArr;
        vc0.j(gp0Var, "$internalLens");
        vc0.j(set, "$remoteApiServiceFactories");
        vc0.j(tb0Var, "$lensId");
        vc0.j(oj5Var, "emitter");
        s43 s43VarD = t54.d(gp0Var);
        sz1 sz1Var = (sz1) gp0Var.p.a(ez1.b(sz1.class));
        if (sz1Var == null || (map = sz1Var.d) == null || (bArr = (byte[]) map.get("type.googleapis.com/com.snap.camerakit.v3.features.RemoteApiInfo")) == null) {
            setR = d30.a;
        } else {
            try {
                b75 b75VarU = nv0.s(bArr).u();
                vc0.i(b75VarU, "parseFrom(bytes).apiSpecIdsList");
                setR = wy4.r(b75VarU);
            } catch (hr1 e) {
                fu0.a.d("RemoteApiServiceUriDataHandler", e, "Failure while parsing RemoteApiInfo", new Object[0]);
                setR = d30.a;
            }
        }
        final ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            LensesComponent.RemoteApiService.Factory factory = (LensesComponent.RemoteApiService.Factory) it.next();
            Set<String> supportedApiSpecIds = factory.getSupportedApiSpecIds();
            vc0.j(supportedApiSpecIds, "<this>");
            LinkedHashSet linkedHashSet = new LinkedHashSet(supportedApiSpecIds);
            linkedHashSet.retainAll(setR);
            if (linkedHashSet.isEmpty()) {
                y56Var = null;
            } else {
                Set<String> supportedApiSpecIds2 = factory.getSupportedApiSpecIds();
                LensesComponent.RemoteApiService remoteApiServiceCreateFor = factory.createFor(s43VarD);
                fu0.a.a("RemoteApiServiceUriDataHandler", "Created RemoteApiService for lens with ID [" + tb0Var + "] and API spec IDs " + setR + ": " + remoteApiServiceCreateFor, new Object[0]);
                y56Var = new y56(supportedApiSpecIds2, remoteApiServiceCreateFor);
            }
            if (y56Var != null) {
                arrayList.add(y56Var);
            }
        }
        bs3 bs3Var = (bs3) oj5Var;
        d04.b(bs3Var, gc0.i(new jz4() { // from class: com.snap.camerakit.internal.if1
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                jf1.c(arrayList, tb0Var, setR);
            }
        }));
        bs3Var.a(arrayList);
    }

    public static final void c(List list, tb0 tb0Var, Set set) {
        vc0.j(list, "$specIdsWithServices");
        vc0.j(tb0Var, "$lensId");
        vc0.j(set, "$lensRemoteApiSpecIds");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LensesComponent.RemoteApiService remoteApiService = (LensesComponent.RemoteApiService) ((y56) it.next()).b;
            remoteApiService.close();
            fu0.a.a("RemoteApiServiceUriDataHandler", "Closed RemoteApiService for lens with ID [" + tb0Var + "] and API spec IDs " + set + ": " + remoteApiService, new Object[0]);
        }
    }

    @Override // com.snap.camerakit.internal.pq2
    public final qo2 a(y56 y56Var) {
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        List list = (List) y56Var.a;
        final Set set = (Set) y56Var.b;
        vc0.i(list, "internalLenses");
        final gp0 gp0Var = (gp0) wy4.s(list);
        if (gp0Var == null) {
            return lt5.a;
        }
        final tb0 tb0Var = this.a;
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.hf1
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                jf1.b(gp0Var, set, tb0Var, oj5Var);
            }
        });
    }
}
