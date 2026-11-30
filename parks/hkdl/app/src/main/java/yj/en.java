package yj;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nMutationInsertionEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutationInsertionEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/MutationInsertionEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 InsertionMutationKt.kt\ncom/contentsquare/proto/sessionreplay/v1/InsertionMutationKtKt\n*L\n1#1,50:1\n11#2:51\n1#3:52\n1#3:54\n11#4:53\n*S KotlinDebug\n*F\n+ 1 MutationInsertionEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/MutationInsertionEvent\n*L\n37#1:51\n37#1:52\n38#1:54\n38#1:53\n*E\n"})
public final class en extends da {
    public final long b;
    public final int c;
    public final SessionRecordingV1.View d;

    public en(long j, long j2, int i, wi.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "insertionView");
        this.b = j2;
        this.c = i;
        b(j);
        this.d = ym.a(cVar);
    }

    @Override // yj.da
    /* JADX INFO: renamed from: c */
    public final SessionRecordingV1.Event getBaseEvent() {
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.b);
        com.contentsquare.proto.sessionreplay.v1.n.a aVar = com.contentsquare.proto.sessionreplay.v1.n.b;
        SessionRecordingV1.InsertionMutation.a aVarG = SessionRecordingV1.InsertionMutation.g();
        Intrinsics.checkNotNullExpressionValue(aVarG, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.n nVarA = aVar.a(aVarG);
        long j = this.b;
        if (j != -1) {
            nVarA.c(j);
        }
        int i = this.c;
        if (i != -1) {
            nVarA.b(i);
        }
        nVarA.d(a());
        nVarA.e(this.d);
        gVarA.h(nVarA.a());
        return gVarA.a();
    }

    public final String toString() {
        String string = getBaseEvent().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toProto().toString()");
        return string;
    }
}
