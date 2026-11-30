package yj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class r implements g9 {
    public final h a;
    public boolean b;

    public r(h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "staticCollector");
        this.a = hVar;
    }

    @Override // yj.g9
    public final int a() {
        return this.b ? 1 : 2;
    }

    @Override // yj.g9
    public final cc b() {
        return cc.STATIC;
    }

    @Override // yj.g9
    public final void c() {
    }

    /*  JADX ERROR: NullPointerException in pass: ProcessVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getUseList()" because "ssaVar" is null
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:93)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    @Override // yj.g9
    public final void start() {
        /*
            Method dump skipped, instruction units count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yj.r.start():void");
    }

    @Override // yj.g9
    public final Object a(ContinuationImpl continuationImpl) {
        this.b = false;
        return Unit.INSTANCE;
    }

    @Override // yj.g9
    public final Object b(Continuation<? super JSONObject> continuation) {
        h hVar = this.a;
        hVar.getClass();
        try {
            return new JSONObject(hVar.e);
        } catch (JSONException e) {
            wd.a(hVar.f, "Failed to create json object", e);
            return new JSONObject();
        }
    }
}
