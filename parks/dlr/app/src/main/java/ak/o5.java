package ak;

import android.app.Activity;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class o5 {

    @NotNull
    public final rc a;

    @NotNull
    public final jb b;

    @NotNull
    public final dj.d c;

    @NotNull
    public final x4 d;

    @Nullable
    public b3.a e;

    public o5(@NotNull bg bgVar, @NotNull rc rcVar, @NotNull q7 q7Var, @NotNull p3 p3Var, @NotNull jb jbVar, @NotNull dj.d dVar) {
        n4 n4Var = n4.a;
        Intrinsics.checkNotNullParameter(bgVar, "pathGenerator");
        Intrinsics.checkNotNullParameter(rcVar, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(n4Var, "screenViewEventsHandler");
        Intrinsics.checkNotNullParameter(q7Var, "eventsBuildersFactory");
        Intrinsics.checkNotNullParameter(p3Var, "glassPane");
        Intrinsics.checkNotNullParameter(jbVar, "liveActivityProvider");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        this.a = rcVar;
        this.b = jbVar;
        this.c = dVar;
        cj.c cVar = new cj.c("ScreenView");
        n4.c = this;
        this.d = new x4(bgVar, p3Var, q7Var, this, cVar);
    }

    public final void a(@NotNull ConcurrentLinkedQueue concurrentLinkedQueue) {
        String str;
        Intrinsics.checkNotNullParameter(concurrentLinkedQueue, "queue");
        Activity activity = this.b.a.get();
        if (activity == null) {
            return;
        }
        while (true) {
            p2 p2Var = (p2) concurrentLinkedQueue.poll();
            if (p2Var == null) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(p2Var, "queue.poll() ?: break");
            x4 x4Var = this.d;
            String str2 = p2Var.a;
            ei.a[] aVarArr = p2Var.b;
            boolean z = p2Var.c;
            Long l = p2Var.d;
            x4Var.getClass();
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(str2, "screenTitle");
            Intrinsics.checkNotNullParameter(aVarArr, "customVars");
            if (activity.getWindow() == null) {
                x4Var.b.l("[handleScreenChanged]: Was called for activity: [" + activity.getClass().getSimpleName() + "], but the activity did not have a Window");
            } else {
                String strA = x4Var.a.a(activity, str2);
                rm rmVar = (rm) x4Var.c;
                String str3 = rmVar.d;
                rmVar.d = strA;
                rmVar.e = str2;
                Intrinsics.checkNotNullParameter(aVarArr, "<set-?>");
                rmVar.f = aVarArr;
                x4Var.a((int) Math.max(Math.min(1L, 2147483647L), -2147483648L), str2, strA, aVarArr, z, l, str3);
                cj.c cVar = x4Var.b;
                if (str2 != null) {
                    str = "[handleScreenChanged]: Was called for activity: [" + activity + "] and page title [" + str2 + ']';
                } else {
                    str = "[handleScreenChanged]: Was called for activity: [" + activity + ']';
                }
                cVar.f(str);
                x4Var.d = false;
            }
        }
    }
}
