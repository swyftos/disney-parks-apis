package com.launchdarkly.sdk.android;

import android.app.Application;
import com.launchdarkly.sdk.EvaluationDetail;
import com.launchdarkly.sdk.EvaluationReason;
import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.LDValue;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public class b1 implements Closeable {
    static volatile Map<String, b1> i;
    private static s0 j;
    private static s0 k;
    static Object l = new Object();
    private static volatile tf0.c m;
    private volatile s a;
    private final c1 b;
    private final i0 c;
    private final xf0.h d;
    private final f0 e;
    private final tf0.c f;
    private final q0 g;
    private List<vf0.o> h;

    class a implements xf0.b<Void> {
        private final q0.a a;
        final /* synthetic */ AtomicInteger b;
        final /* synthetic */ v0 c;
        final /* synthetic */ b1 d;

        a(q0.a aVar, AtomicInteger atomicInteger, v0 v0Var, b1 b1Var) {
            this.b = atomicInteger;
            this.c = v0Var;
            this.d = b1Var;
            this.a = aVar;
        }

        @Override // xf0.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r3) {
            this.a.a(new vf0.n(vf0.n.a.COMPLETED));
            if (this.b.decrementAndGet() == 0) {
                this.c.c(this.d);
            }
        }

        @Override // xf0.b
        public void onError(Throwable th) {
            this.a.a(new vf0.n(vf0.n.a.ERROR));
            this.c.d(th);
        }
    }

    protected b1(o1 o1Var, uf0.e eVar, x1 x1Var, n1.a aVar, LDContext lDContext, c1 c1Var, String str, String str2) throws j1 {
        r0 r0Var;
        o1 o1Var2;
        uf0.e eVar2;
        x1 x1Var2;
        n1.a aVar2;
        LDContext lDContext2;
        String str3;
        String str4;
        tf0.c cVarR = tf0.c.r(c1Var.b(), c1Var.c());
        this.f = cVarR;
        cVarR.j("Creating LaunchDarkly client. Version: {}", "5.11.1");
        this.b = c1Var;
        if (str == null) {
            throw new j1("Mobile key cannot be null");
        }
        if (c1Var.d instanceof u) {
            o1Var2 = o1Var;
            eVar2 = eVar;
            x1Var2 = x1Var;
            aVar2 = aVar;
            lDContext2 = lDContext;
            str3 = str;
            str4 = str2;
            r0Var = new r0(s.n(c1Var, str3, str4, aVar2, null, lDContext2, cVarR, o1Var2, eVar2, x1Var2));
        } else {
            r0Var = null;
            o1Var2 = o1Var;
            eVar2 = eVar;
            x1Var2 = x1Var;
            aVar2 = aVar;
            lDContext2 = lDContext;
            str3 = str;
            str4 = str2;
        }
        this.a = s.n(c1Var, str3, str4, aVar2, r0Var, lDContext2, cVarR, o1Var2, eVar2, x1Var2);
        i0 i0Var = new i0(this.a, aVar, c1Var.d());
        this.c = i0Var;
        xf0.h hVarB = c1Var.e.b(this.a);
        this.d = hVarB;
        this.e = new f0(this.a, c1Var.d, hVarB, i0Var, aVar);
        this.g = new q0(cVarR, c1Var.f.a());
    }

    private void E() {
        this.e.k();
        try {
            this.d.close();
        } catch (IOException e) {
            i1.d(this.f, e, "Unexpected exception from closing event processor", new Object[0]);
        }
    }

    private <T> EvaluationDetail<T> F(EvaluationDetail<LDValue> evaluationDetail, LDValue.c<T> cVar) {
        return EvaluationDetail.b(cVar.a(evaluationDetail.d()), evaluationDetail.e(), evaluationDetail.c());
    }

    public static b1 K() throws j1 {
        if (i != null) {
            return i.get("default");
        }
        Q().e("LDClient.get() was called before init()!");
        throw new j1("LDClient.get() was called before init()!");
    }

    private Map<String, b1> M() {
        Map<String, b1> map = i;
        if (map != null) {
            Iterator<b1> it = map.values().iterator();
            while (it.hasNext()) {
                if (it.next() == this) {
                    return map;
                }
            }
        }
        return Collections.EMPTY_MAP;
    }

    static tf0.c Q() {
        tf0.c cVar = m;
        return cVar != null ? cVar : tf0.c.m();
    }

    public static b1 U(Application application, c1 c1Var, LDContext lDContext, int i2) {
        X(c1Var);
        Q().j("Initializing Client and waiting up to {} for initialization to complete", Integer.valueOf(i2));
        if (i2 >= 15) {
            Q().p("LDClient.init called with start wait time parameter of {} seconds.  We recommend a timeout of less than {} seconds.", Integer.valueOf(i2), 15);
        }
        try {
            return V(application, c1Var, lDContext).get(i2, TimeUnit.SECONDS);
        } catch (InterruptedException | ExecutionException e) {
            Q().f("Exception during Client initialization: {}", tf0.e.b(e));
            Q().a(tf0.e.c(e));
            return i.get("default");
        } catch (TimeoutException unused) {
            Q().o("Client did not successfully initialize within {} seconds. It could be taking longer than expected to fetch data. Client can be used immediately and will continue retrying in the background.", Integer.valueOf(i2));
            return i.get("default");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Integer, java.lang.Throwable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Deprecated
    public static Future<b1> V(Application application, c1 c1Var, LDContext lDContext) {
        if (application == null) {
            return new d1(new j1("Client initialization requires a valid application"));
        }
        if (c1Var == null) {
            return new d1(new j1("Client initialization requires a valid configuration"));
        }
        if (lDContext == null || !lDContext.w()) {
            StringBuilder sb = new StringBuilder();
            sb.append("Client initialization requires a valid evaluation context (");
            sb.append(lDContext == null ? "was null" : lDContext.i() + ")");
            return new d1(new j1(sb.toString()));
        }
        tf0.c cVarX = X(c1Var);
        v0 v0Var = new v0();
        HashMap map = new HashMap();
        synchronized (l) {
            try {
                if (i != null) {
                    cVarX.n("LDClient.init() was called more than once! returning primary instance.");
                    return new g1(i.get("default"));
                }
                d dVar = new d(application, cVarX);
                com.launchdarkly.sdk.android.a aVar = new com.launchdarkly.sdk.android.a(application, dVar, cVarX);
                xf0.k r1Var = c1Var.g() == null ? new r1(application, cVarX) : c1Var.g();
                n1 n1Var = new n1(r1Var, cVarX);
                k1.a(r1Var, cVarX);
                uf0.c cVar = new uf0.c();
                cVar.c(c1Var.c);
                if (c1Var.h()) {
                    cVar.b(application);
                }
                uf0.e eVarA = cVar.a();
                xf0.a aVarA = eVarA.a();
                vf0.t tVar = new vf0.t("AndroidClient", "5.11.1");
                if (c1Var.h()) {
                    j = new r(n1Var, eVarA, cVarX);
                } else {
                    j = new l1();
                }
                k = new e(n1Var, c1Var.k());
                LDContext lDContextA = k.a(j.a(lDContext));
                Set<Map.Entry<String, String>> setEntrySet = c1Var.f().entrySet();
                HashMap map2 = new HashMap(setEntrySet.size());
                Object obj = null;
                b1 b1Var = null;
                for (Map.Entry<String, String> entry : setEntrySet) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    b1 b1Var2 = b1Var;
                    uf0.e eVar = eVarA;
                    try {
                        Object obj2 = obj;
                        com.launchdarkly.sdk.android.a aVar2 = aVar;
                        n1 n1Var2 = n1Var;
                        b1 b1Var3 = new b1(aVar2, eVar, dVar, n1Var.l(value), lDContextA, c1Var, value, key);
                        b1Var3.h = c1Var.g.a();
                        map2.put(key, b1Var3);
                        if (value.equals(c1Var.e())) {
                            b1Var2 = b1Var3;
                        }
                        map.put(b1Var3, new vf0.f(aVarA, tVar, value));
                        aVar = aVar2;
                        eVarA = eVar;
                        obj = obj2;
                        b1Var = b1Var2;
                        n1Var = n1Var2;
                    } catch (j1 e) {
                        v0Var.d(e);
                    }
                }
                ?? r12 = obj;
                b1 b1Var4 = b1Var;
                i = map2;
                for (Map.Entry entry2 : map.entrySet()) {
                    b1 b1Var5 = (b1) entry2.getKey();
                    vf0.f fVar = (vf0.f) entry2.getValue();
                    for (vf0.o oVar : b1Var5.h) {
                        try {
                            Iterator<vf0.i> it = oVar.a(fVar).iterator();
                            while (it.hasNext()) {
                                b1Var5.g.c(it.next());
                            }
                        } catch (Exception unused) {
                            new StringBuilder().append("Exception thrown getting hooks for plugin ");
                            oVar.b();
                            throw r12;
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    for (vf0.o oVar2 : b1Var5.h) {
                        try {
                            oVar2.d(b1Var5, fVar);
                        } catch (Exception unused2) {
                            oVar2.b();
                            throw r12;
                        }
                    }
                    vf0.s sVarB = arrayList.isEmpty() ? vf0.s.b() : vf0.s.a(arrayList);
                    for (vf0.o oVar3 : b1Var5.h) {
                        try {
                            oVar3.c(sVarB, fVar);
                        } catch (Exception unused3) {
                            new StringBuilder().append("Exception thrown executing onPluginsReady for plugin ");
                            oVar3.b();
                            throw r12;
                        }
                    }
                }
                AtomicInteger atomicInteger = new AtomicInteger(c1Var.f().size());
                for (b1 b1Var6 : i.values()) {
                    b1 b1Var7 = b1Var4;
                    if (b1Var6.e.l(new a(b1Var6.g.e(lDContextA, r12), atomicInteger, v0Var, b1Var7))) {
                        b1Var6.d.O1(lDContextA);
                    }
                    b1Var4 = b1Var7;
                }
                return v0Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static tf0.c X(c1 c1Var) {
        tf0.c cVar;
        synchronized (l) {
            try {
                if (m == null) {
                    m = tf0.c.r(c1Var.b(), c1Var.c());
                }
                cVar = m;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public static /* synthetic */ EvaluationDetail a(b1 b1Var, String str, LDValue lDValue) {
        b1Var.getClass();
        return b1Var.n0(str, LDValue.p(lDValue), false, true);
    }

    public static /* synthetic */ EvaluationDetail b(b1 b1Var, String str, boolean z) {
        b1Var.getClass();
        return b1Var.n0(str, LDValue.u(z), true, true);
    }

    public static /* synthetic */ EvaluationDetail c(b1 b1Var, String str, double d) {
        b1Var.getClass();
        return b1Var.n0(str, LDValue.q(d), true, true);
    }

    public static /* synthetic */ EvaluationDetail l(b1 b1Var, String str, String str2) {
        b1Var.getClass();
        return b1Var.n0(str, LDValue.t(str2), true, true);
    }

    public static /* synthetic */ EvaluationDetail m(b1 b1Var, String str, int i2) {
        b1Var.getClass();
        return b1Var.n0(str, LDValue.r(i2), true, true);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d5  */
    private EvaluationDetail<LDValue> n0(String str, LDValue lDValue, boolean z, boolean z2) {
        EvaluationDetail<LDValue> evaluationDetailB;
        EvaluationDetail<LDValue> evaluationDetailB2;
        EvaluationReason evaluationReasonC;
        EvaluationDetail<LDValue> evaluationDetailB3;
        LDContext lDContextF = this.a.f();
        DataModel$Flag dataModel$FlagD = this.c.d(str);
        if (dataModel$FlagD == null) {
            this.f.j("Unknown feature flag \"{}\"; returning default value", str);
            this.d.x0(lDContextF, str, -1, -1, lDValue, null, lDValue, false, null);
            evaluationDetailB3 = EvaluationDetail.b(lDValue, -1, EvaluationReason.a(EvaluationReason.ErrorKind.FLAG_NOT_FOUND));
        } else {
            if (dataModel$FlagD.f() != null) {
                for (String str2 : dataModel$FlagD.f()) {
                    n0(str2, LDValue.v(), false, false);
                }
            }
            LDValue lDValueH = dataModel$FlagD.h();
            int iIntValue = dataModel$FlagD.i() == null ? -1 : dataModel$FlagD.i().intValue();
            if (lDValueH.k()) {
                this.f.o("Feature flag \"{}\" retrieved with no value; returning default value", str);
                evaluationDetailB2 = EvaluationDetail.b(lDValue, iIntValue, dataModel$FlagD.g());
            } else {
                if (!z || lDValue.k() || lDValueH.h() == lDValue.h()) {
                    evaluationDetailB = EvaluationDetail.b(lDValueH, iIntValue, dataModel$FlagD.g());
                } else {
                    this.f.q("Feature flag \"{}\" with type {} retrieved as {}; returning default value", str, lDValueH.h(), lDValue.h());
                    evaluationDetailB2 = EvaluationDetail.b(lDValue, -1, EvaluationReason.a(EvaluationReason.ErrorKind.WRONG_TYPE));
                }
                xf0.h hVar = this.d;
                LDValue lDValue2 = lDValueH;
                int iK = dataModel$FlagD.k();
                int iIntValue2 = dataModel$FlagD.i() != null ? dataModel$FlagD.i().intValue() : -1;
                if (dataModel$FlagD.n() || z2) {
                    evaluationReasonC = evaluationDetailB.c();
                } else {
                    evaluationReasonC = null;
                }
                hVar.x0(lDContextF, str, iK, iIntValue2, lDValue2, evaluationReasonC, lDValue, dataModel$FlagD.m(), dataModel$FlagD.c());
                evaluationDetailB3 = evaluationDetailB;
            }
            evaluationDetailB = evaluationDetailB2;
            lDValueH = lDValue;
            xf0.h hVar2 = this.d;
            LDValue lDValue3 = lDValueH;
            int iK2 = dataModel$FlagD.k();
            int iIntValue3 = dataModel$FlagD.i() != null ? dataModel$FlagD.i().intValue() : -1;
            if (dataModel$FlagD.n() || z2) {
                evaluationReasonC = evaluationDetailB.c();
            } else {
                evaluationReasonC = null;
            }
            hVar2.x0(lDContextF, str, iK2, iIntValue3, lDValue3, evaluationReasonC, lDValue, dataModel$FlagD.m(), dataModel$FlagD.c());
            evaluationDetailB3 = evaluationDetailB;
        }
        this.f.d("returning variation: {} flagKey: {} context key: {}", evaluationDetailB3, str, lDContextF.n());
        return evaluationDetailB3;
    }

    private void q() {
        Collection<b1> collectionValues;
        synchronized (l) {
            collectionValues = M().values();
            i = null;
        }
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((b1) it.next()).E();
        }
        m = null;
    }

    public EvaluationDetail<Double> H(final String str, final double d) {
        return F(this.g.f("LDClient.doubleVariationDetail", str, this.a.f(), LDValue.q(d), new q0.b() { // from class: com.launchdarkly.sdk.android.w0
            @Override // com.launchdarkly.sdk.android.q0.b
            public final EvaluationDetail a() {
                return b1.c(this.a, str, d);
            }
        }), LDValue.b.e);
    }

    public EvaluationDetail<Integer> b0(final String str, final int i2) {
        return F(this.g.f("LDClient.intVariationDetail", str, this.a.f(), LDValue.r(i2), new q0.b() { // from class: com.launchdarkly.sdk.android.z0
            @Override // com.launchdarkly.sdk.android.q0.b
            public final EvaluationDetail a() {
                return b1.m(this.a, str, i2);
            }
        }), LDValue.b.b);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        q();
        synchronized (l) {
            this.a.t().close();
            this.a.s().close();
        }
    }

    public EvaluationDetail<LDValue> d0(final String str, final LDValue lDValue) {
        return this.g.f("LDClient.jsonValueVariationDetail", str, this.a.f(), LDValue.p(lDValue), new q0.b() { // from class: com.launchdarkly.sdk.android.y0
            @Override // com.launchdarkly.sdk.android.q0.b
            public final EvaluationDetail a() {
                return b1.a(this.a, str, lDValue);
            }
        });
    }

    public void i0(String str, n0 n0Var) {
        this.c.i(str, n0Var);
    }

    public EvaluationDetail<String> j0(final String str, final String str2) {
        return F(this.g.f("LDClient.stringVariationDetail", str, this.a.f(), LDValue.t(str2), new q0.b() { // from class: com.launchdarkly.sdk.android.x0
            @Override // com.launchdarkly.sdk.android.q0.b
            public final EvaluationDetail a() {
                return b1.l(this.a, str, str2);
            }
        }), LDValue.b.f);
    }

    public void m0(String str, n0 n0Var) {
        this.c.k(str, n0Var);
    }

    public EvaluationDetail<Boolean> n(final String str, final boolean z) {
        return F(this.g.f("LDClient.boolVariationDetail", str, this.a.f(), LDValue.u(z), new q0.b() { // from class: com.launchdarkly.sdk.android.a1
            @Override // com.launchdarkly.sdk.android.q0.b
            public final EvaluationDetail a() {
                return b1.b(this.a, str, z);
            }
        }), LDValue.b.a);
    }
}
