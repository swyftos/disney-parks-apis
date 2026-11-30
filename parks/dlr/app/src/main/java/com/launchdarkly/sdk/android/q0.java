package com.launchdarkly.sdk.android;

import com.launchdarkly.sdk.EvaluationDetail;
import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.LDValue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class q0 {
    private final le0.c a;
    private final List<ne0.i> b;

    @FunctionalInterface
    public interface a {
        void a(ne0.n nVar);
    }

    @FunctionalInterface
    public interface b {
        EvaluationDetail<LDValue> a();
    }

    public q0(le0.c cVar, List<ne0.i> list) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.a = cVar;
        arrayList.addAll(list);
    }

    public static /* synthetic */ void a(q0 q0Var, ne0.m mVar, List list, LDContext lDContext, ne0.n nVar) {
        for (int size = q0Var.b.size() - 1; size >= 0; size--) {
            ne0.i iVar = q0Var.b.get(size);
            try {
                iVar.b(mVar, (Map) list.get(size), nVar);
            } catch (Exception e) {
                q0Var.a.h("During identify with context \"{}\". Stage \"afterIdentify\" of hook \"{}\" reported error: {}", lDContext.n(), q0Var.d(iVar), e.toString());
            }
        }
    }

    public static /* synthetic */ void b(ne0.n nVar) {
    }

    private String d(ne0.i iVar) {
        try {
            iVar.e();
            throw null;
        } catch (Exception unused) {
            this.a.e("Exception thrown getting metadata for hook. Unable to get hook name.");
            return "unknown hook";
        }
    }

    public void c(ne0.i iVar) {
        this.b.add(iVar);
    }

    public a e(final LDContext lDContext, Integer num) {
        if (this.b.isEmpty()) {
            return new a() { // from class: com.launchdarkly.sdk.android.o0
                @Override // com.launchdarkly.sdk.android.q0.a
                public final void a(ne0.n nVar) {
                    q0.b(nVar);
                }
            };
        }
        final ArrayList arrayList = new ArrayList(this.b.size());
        final ne0.m mVar = new ne0.m(lDContext, num);
        for (int i = 0; i < this.b.size(); i++) {
            ne0.i iVar = this.b.get(i);
            try {
                arrayList.add(Collections.unmodifiableMap(iVar.d(mVar, Collections.unmodifiableMap(Collections.EMPTY_MAP))));
            } catch (Exception e) {
                arrayList.add(Collections.unmodifiableMap(Collections.EMPTY_MAP));
                this.a.h("During identify with context \"{}\". Stage \"beforeIdentify\" of hook \"{}\" reported error: {}", lDContext.n(), d(iVar), e.toString());
            }
        }
        return new a() { // from class: com.launchdarkly.sdk.android.p0
            @Override // com.launchdarkly.sdk.android.q0.a
            public final void a(ne0.n nVar) {
                q0.a(this.a, mVar, arrayList, lDContext, nVar);
            }
        };
    }

    public EvaluationDetail<LDValue> f(String str, String str2, LDContext lDContext, LDValue lDValue, b bVar) {
        if (this.b.isEmpty()) {
            return bVar.a();
        }
        ArrayList arrayList = new ArrayList(this.b.size());
        ne0.g gVar = new ne0.g(str, str2, lDContext, lDValue);
        for (int i = 0; i < this.b.size(); i++) {
            ne0.i iVar = this.b.get(i);
            try {
                arrayList.add(Collections.unmodifiableMap(iVar.c(gVar, Collections.unmodifiableMap(Collections.EMPTY_MAP))));
            } catch (Exception e) {
                arrayList.add(Collections.unmodifiableMap(Collections.EMPTY_MAP));
                this.a.h("During evaluation of flag \"{}\". Stage \"beforeEvaluation\" of hook \"{}\" reported error: {}", str2, d(iVar), e.toString());
            }
        }
        EvaluationDetail<LDValue> evaluationDetailA = bVar.a();
        for (int size = this.b.size() - 1; size >= 0; size--) {
            ne0.i iVar2 = this.b.get(size);
            try {
                iVar2.a(gVar, (Map) arrayList.get(size), evaluationDetailA);
            } catch (Exception e2) {
                this.a.h("During evaluation of flag \"{}\". Stage \"afterEvaluation\" of hook \"{}\" reported error: {}", str2, d(iVar2), e2.toString());
            }
        }
        return evaluationDetailA;
    }
}
