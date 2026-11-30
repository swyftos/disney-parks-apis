package ak;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class r implements g9 {

    @NotNull
    public final h a;
    public boolean b;

    public r(@NotNull h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "staticCollector");
        this.a = hVar;
    }

    @Override // ak.g9
    @NotNull
    public final int a() {
        return this.b ? 1 : 2;
    }

    @Override // ak.g9
    @NotNull
    public final cc b() {
        return cc.STATIC;
    }

    @Override // ak.g9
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
    @Override // ak.g9
    public final void start() {
        /*
            Method dump skipped, instruction units count: 979
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ak.r.start():void");
    }

    @Override // ak.g9
    @Nullable
    public final Object a(@NotNull ContinuationImpl continuationImpl) {
        this.b = false;
        return Unit.INSTANCE;
    }

    @Override // ak.g9
    @Nullable
    public final Object b(@NotNull Continuation<? super JSONObject> continuation) {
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
