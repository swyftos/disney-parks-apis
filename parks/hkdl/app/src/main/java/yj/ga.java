package yj;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nWebViewEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/WebViewOnlineAssetsEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 OnlineAssetsKt.kt\ncom/contentsquare/proto/sessionreplay/v1/OnlineAssetsKtKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,71:1\n11#2:72\n1#3:73\n1#3:75\n11#4:74\n1855#5,2:76\n*S KotlinDebug\n*F\n+ 1 WebViewEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/WebViewOnlineAssetsEvent\n*L\n24#1:72\n24#1:73\n25#1:75\n25#1:74\n26#1:76,2\n*E\n"})
public final class ga extends c7 {
    public final ArrayList b;

    public ga(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "urls");
        this.b = arrayList;
    }

    @Override // yj.da
    /* JADX INFO: renamed from: c */
    public final SessionRecordingV1.Event getBaseEvent() {
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.b);
        com.contentsquare.proto.sessionreplay.v1.q.a aVar = com.contentsquare.proto.sessionreplay.v1.q.b;
        SessionRecordingV1.OnlineAssets.a aVarG = SessionRecordingV1.OnlineAssets.g();
        Intrinsics.checkNotNullExpressionValue(aVarG, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.q qVarA = aVar.a(aVarG);
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            qVarA.b(qVarA.c(), (String) it.next());
        }
        gVarA.k(qVarA.a());
        return gVarA.a();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ga) && Intrinsics.areEqual(this.b, ((ga) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode() + 31;
    }
}
