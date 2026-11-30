package yj;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nEventsToBatchProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventsToBatchProcessor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/batch/EventsToBatchProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n1855#2:69\n1855#2,2:70\n1856#2:72\n1855#2,2:73\n*S KotlinDebug\n*F\n+ 1 EventsToBatchProcessor.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/batch/EventsToBatchProcessor\n*L\n53#1:69\n55#1:70,2\n53#1:72\n64#1:73,2\n*E\n"})
public final class n9 {
    public final int a;
    public final SessionRecordingV1.EventPayload.b b;
    public u6 c;
    public final LinkedHashSet d;

    public n9(SessionRecordingV1.EventPayload.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "position");
        this.a = 524288;
        this.b = bVar;
        this.c = new u6(bVar);
        this.d = new LinkedHashSet();
    }

    public final synchronized sa a(String str) {
        sa saVar;
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        u6 u6Var = this.c;
        u6Var.getClass();
        Intrinsics.checkNotNullParameter(str, MapBundleKey.MapObjKey.OBJ_URL);
        ej.i iVar = ej.i.a;
        byte[] byteArray = u6Var.b.g().toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "payload.build().toByteArray()");
        saVar = new sa(str, iVar.a(byteArray, u6Var.a));
        u6Var.a.reset();
        return saVar;
    }

    public final synchronized void b() {
        this.c = new u6(this.b);
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((f7) it.next()).a();
        }
    }

    public final synchronized void c(List<? extends da> list) {
        Intrinsics.checkNotNullParameter(list, "srEvents");
        for (da daVar : list) {
            u6 u6Var = this.c;
            u6Var.getClass();
            Intrinsics.checkNotNullParameter(daVar, "event");
            SessionRecordingV1.Event baseEvent = daVar.getBaseEvent();
            u6Var.b.t(baseEvent);
            u6Var.c += baseEvent.toByteArray().length;
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((f7) it.next()).a(daVar);
            }
        }
    }

    public final synchronized void d(f7 f7Var) {
        Intrinsics.checkNotNullParameter(f7Var, "listener");
        this.d.add(f7Var);
    }
}
