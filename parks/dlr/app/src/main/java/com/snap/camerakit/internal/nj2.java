package com.snap.camerakit.internal;

import com.snap.camerakit.common.Consumer;
import com.snap.camerakit.lenses.LensesComponent;
import com.venuenext.vncoredata.utils.Utils;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class nj2 implements pq2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ wb0 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ wd3 d;

    public nj2(String str, wb0 wb0Var, String str2, wd3 wd3Var) {
        this.a = str;
        this.b = wb0Var;
        this.c = str2;
        this.d = wd3Var;
    }

    public static final void b(final wb0 wb0Var, String str, String str2, LensesComponent.RemoteApiService remoteApiService, wd3 wd3Var, final mt3 mt3Var) {
        String strConcat;
        Object objProcess;
        vc0.j(wb0Var, "$request");
        vc0.j(remoteApiService, "$service");
        vc0.j(wd3Var, "this$0");
        vc0.j(mt3Var, "emitter");
        String str3 = wb0Var.a.a;
        vc0.i(str, "apiSpecSetId");
        vc0.i(str2, "endpointRefId");
        Map map = wb0Var.g;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (((CharSequence) entry.getKey()).length() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        final LensesComponent.RemoteApiService.Request request = new LensesComponent.RemoteApiService.Request(str3, str, str2, linkedHashMap, wb0Var.d);
        final AtomicLong atomicLong = new AtomicLong(LongCompanionObject.MAX_VALUE);
        try {
            objProcess = remoteApiService.process(request, new Consumer() { // from class: com.snap.camerakit.internal.mj2
                public final void accept(Object obj) {
                    nj2.c(atomicLong, mt3Var, wb0Var, request, (LensesComponent.RemoteApiService.Response) obj);
                }
            });
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Unexpected failure while processing remote API ");
            sb.append(request);
            String message = e.getMessage();
            if (message == null || (strConcat = ": ".concat(message)) == null) {
                strConcat = Utils.Str.EMPTY_STRING;
            }
            sb.append(strConcat);
            String string = sb.toString();
            fu0.a.d("RemoteApiServiceUriDataHandler", e, string, new Object[0]);
            mt3Var.a(new g02(wb0Var.a, wb0Var.c, string, x84.a, "application/octet-stream", i45.b(new y56(":sc_lens_api_status", String.valueOf(j71.PROXY_ERROR.a()))), 64, 0));
            mt3Var.a();
            objProcess = u92.a;
        }
        if (objProcess instanceof LensesComponent.RemoteApiService.Call.Ignored) {
            mt3Var.a();
            return;
        }
        if (!(objProcess instanceof LensesComponent.RemoteApiService.Call.Answered)) {
            if (objProcess instanceof LensesComponent.RemoteApiService.Call.Ongoing) {
                ((hq4) mt3Var).b(ki1.b((Closeable) objProcess));
            }
        } else if (atomicLong.getAndSet(0L) == LongCompanionObject.MAX_VALUE) {
            wd3Var.c.accept(new IllegalStateException("No response to the remote API (apiSpecId: " + request.getApiSpecId() + ", endpointId: " + request.getEndpointId() + ") request (id: " + request.getId() + ") was provided but call was marked as Answered, did you forget to invoke 'onResponse'?"));
        }
    }

    public static final void c(AtomicLong atomicLong, mt3 mt3Var, wb0 wb0Var, LensesComponent.RemoteApiService.Request request, LensesComponent.RemoteApiService.Response response) {
        j71 j71Var;
        vc0.j(atomicLong, "$maxResponseCount");
        vc0.j(mt3Var, "$emitter");
        vc0.j(wb0Var, "$request");
        vc0.j(request, "$serviceRequest");
        long andDecrement = atomicLong.getAndDecrement();
        if (andDecrement <= 0) {
            fu0.a.a("RemoteApiServiceUriDataHandler", "Ignoring handling " + response + " for " + request + " as max response count is exhausted: " + andDecrement, new Object[0]);
            return;
        }
        Map<String, String> metadata = response.getMetadata();
        vc0.j(metadata, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap(metadata);
        switch (so3.a[response.getStatus().ordinal()]) {
            case 1:
                j71Var = j71.SUCCESS;
                break;
            case 2:
                j71Var = j71.REDIRECTED;
                break;
            case 3:
                j71Var = j71.BAD_REQUEST;
                break;
            case 4:
                j71Var = j71.ACCESS_DENIED;
                break;
            case 5:
                j71Var = j71.NOT_FOUND;
                break;
            case 6:
                j71Var = j71.TIMEOUT;
                break;
            case 7:
                j71Var = j71.REQUEST_TOO_LARGE;
                break;
            case 8:
                j71Var = j71.SERVER_ERROR;
                break;
            case 9:
                j71Var = j71.CANCELLED;
                break;
            default:
                throw new vh3();
        }
        linkedHashMap.put(":sc_lens_api_status", String.valueOf(j71Var.a()));
        mt3Var.a(new g02(wb0Var.a, wb0Var.c, Utils.Str.EMPTY_STRING, response.getBody(), "application/octet-stream", linkedHashMap, 64, 0));
    }

    @Override // com.snap.camerakit.internal.pq2
    public final mx3 a(List list) {
        vc0.j(list, "specIdsWithServices");
        final String str = this.a;
        final wb0 wb0Var = this.b;
        final String str2 = this.c;
        final wd3 wd3Var = this.d;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            y56 y56Var = (y56) it.next();
            Set set = (Set) y56Var.a;
            final LensesComponent.RemoteApiService remoteApiService = (LensesComponent.RemoteApiService) y56Var.b;
            pa paVarC = set.contains(str) ? ae2.c(new u01() { // from class: com.snap.camerakit.internal.lj2
                @Override // com.snap.camerakit.internal.u01
                public final void a(mt3 mt3Var) {
                    nj2.b(wb0Var, str, str2, remoteApiService, wd3Var, mt3Var);
                }
            }, sv3.LATEST) : null;
            if (paVarC != null) {
                arrayList.add(paVarC);
            }
        }
        if (arrayList.isEmpty()) {
            int i = ae2.a;
            return p44.b;
        }
        ae2[] ae2VarArr = (ae2[]) arrayList.toArray(new ae2[0]);
        ae2 ae2VarQ = ae2.q((mx3[]) Arrays.copyOf(ae2VarArr, ae2VarArr.length));
        return this.b.h ? ae2VarQ.g(1L) : ae2VarQ;
    }
}
