package yj;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nGestureEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GestureEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/GestureEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GestureKt.kt\ncom/contentsquare/proto/sessionreplay/v1/GestureKtKt\n+ 5 GestureKt.kt\ncom/contentsquare/proto/sessionreplay/v1/GestureKt\n*L\n1#1,99:1\n11#2:100\n11#2:102\n11#2:108\n11#2:114\n11#2:120\n1#3:101\n1#3:103\n1#3:105\n1#3:107\n1#3:109\n1#3:111\n1#3:113\n1#3:115\n1#3:117\n1#3:119\n1#3:121\n1#3:123\n1#3:125\n11#4:104\n11#4:110\n11#4:116\n11#4:122\n250#5:106\n297#5:112\n227#5:118\n170#5:124\n*S KotlinDebug\n*F\n+ 1 GestureEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/GestureEvent\n*L\n50#1:100\n61#1:102\n71#1:108\n81#1:114\n89#1:120\n50#1:101\n61#1:103\n62#1:105\n65#1:107\n71#1:109\n72#1:111\n75#1:113\n81#1:115\n82#1:117\n85#1:119\n89#1:121\n90#1:123\n93#1:125\n62#1:104\n72#1:110\n82#1:116\n90#1:122\n65#1:106\n75#1:112\n85#1:118\n93#1:124\n*E\n"})
public final class ih extends da {
    public final fk b;
    public wi.c c;
    public final int d;
    public final int e;

    public ih(long j, fk fkVar) {
        Intrinsics.checkNotNullParameter(fkVar, "result");
        this.b = fkVar;
        this.d = fkVar.i;
        this.e = fkVar.j;
        b(j);
    }

    @Override // yj.da
    /* JADX INFO: renamed from: c */
    public final SessionRecordingV1.Event getBaseEvent() {
        SessionRecordingV1.Gesture.b bVar;
        SessionRecordingV1.Gesture.b bVar2;
        switch (this.b.b) {
            case 6:
                com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.b);
                com.contentsquare.proto.sessionreplay.v1.i.a.a aVar = com.contentsquare.proto.sessionreplay.v1.i.a.b;
                SessionRecordingV1.Gesture.a aVarI = SessionRecordingV1.Gesture.i();
                Intrinsics.checkNotNullExpressionValue(aVarI, "newBuilder()");
                com.contentsquare.proto.sessionreplay.v1.i.a aVarA = aVar.a(aVarI);
                wi.c cVar = this.c;
                aVarA.g(cVar != null ? cVar.getRecordingId() : 0L);
                aVarA.f(a());
                com.contentsquare.proto.sessionreplay.v1.i iVar = com.contentsquare.proto.sessionreplay.v1.i.a;
                com.contentsquare.proto.sessionreplay.v1.l.a aVar2 = com.contentsquare.proto.sessionreplay.v1.l.b;
                SessionRecordingV1.Gesture.Tap.a aVarD = SessionRecordingV1.Gesture.Tap.d();
                Intrinsics.checkNotNullExpressionValue(aVarD, "newBuilder()");
                com.contentsquare.proto.sessionreplay.v1.l lVarA = aVar2.a(aVarD);
                lVarA.b(this.d);
                lVarA.c(this.e);
                aVarA.e(lVarA.a());
                gVarA.g(aVarA.a());
                return gVarA.a();
            case 7:
            default:
                com.contentsquare.proto.sessionreplay.v1.g.a aVar3 = com.contentsquare.proto.sessionreplay.v1.g.b;
                SessionRecordingV1.Event.a aVarT = SessionRecordingV1.Event.t();
                Intrinsics.checkNotNullExpressionValue(aVarT, "newBuilder()");
                return aVar3.a(aVarT).a();
            case 8:
                com.contentsquare.proto.sessionreplay.v1.g gVarA2 = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.b);
                com.contentsquare.proto.sessionreplay.v1.i.a.a aVar4 = com.contentsquare.proto.sessionreplay.v1.i.a.b;
                SessionRecordingV1.Gesture.a aVarI2 = SessionRecordingV1.Gesture.i();
                Intrinsics.checkNotNullExpressionValue(aVarI2, "newBuilder()");
                com.contentsquare.proto.sessionreplay.v1.i.a aVarA2 = aVar4.a(aVarI2);
                wi.c cVar2 = this.c;
                aVarA2.g(cVar2 != null ? cVar2.getRecordingId() : 0L);
                aVarA2.f(a());
                com.contentsquare.proto.sessionreplay.v1.i iVar2 = com.contentsquare.proto.sessionreplay.v1.i.a;
                com.contentsquare.proto.sessionreplay.v1.k.a aVar5 = com.contentsquare.proto.sessionreplay.v1.k.b;
                SessionRecordingV1.Gesture.LongPress.a aVarB = SessionRecordingV1.Gesture.LongPress.b();
                Intrinsics.checkNotNullExpressionValue(aVarB, "newBuilder()");
                aVarA2.d(aVar5.a(aVarB).a());
                gVarA2.g(aVarA2.a());
                return gVarA2.a();
            case 9:
                com.contentsquare.proto.sessionreplay.v1.g gVarA3 = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.b);
                com.contentsquare.proto.sessionreplay.v1.i.a.a aVar6 = com.contentsquare.proto.sessionreplay.v1.i.a.b;
                SessionRecordingV1.Gesture.a aVarI3 = SessionRecordingV1.Gesture.i();
                Intrinsics.checkNotNullExpressionValue(aVarI3, "newBuilder()");
                com.contentsquare.proto.sessionreplay.v1.i.a aVarA3 = aVar6.a(aVarI3);
                aVarA3.f(a());
                wi.c cVar3 = this.c;
                aVarA3.g(cVar3 != null ? cVar3.getRecordingId() : 0L);
                com.contentsquare.proto.sessionreplay.v1.i iVar3 = com.contentsquare.proto.sessionreplay.v1.i.a;
                com.contentsquare.proto.sessionreplay.v1.h.a aVar7 = com.contentsquare.proto.sessionreplay.v1.h.b;
                SessionRecordingV1.Gesture.Drag.a aVarC = SessionRecordingV1.Gesture.Drag.c();
                Intrinsics.checkNotNullExpressionValue(aVarC, "newBuilder()");
                com.contentsquare.proto.sessionreplay.v1.h hVarA = aVar7.a(aVarC);
                int i = this.b.d;
                if (i == 1) {
                    bVar = SessionRecordingV1.Gesture.b.DIRECTION_UP;
                } else if (i == 2) {
                    bVar = SessionRecordingV1.Gesture.b.DIRECTION_DOWN;
                } else if (i != 3) {
                    bVar = i != 4 ? SessionRecordingV1.Gesture.b.UNRECOGNIZED : SessionRecordingV1.Gesture.b.DIRECTION_RIGHT;
                } else {
                    bVar = SessionRecordingV1.Gesture.b.DIRECTION_LEFT;
                }
                hVarA.b(bVar);
                aVarA3.b(hVarA.a());
                gVarA3.g(aVarA3.a());
                return gVarA3.a();
            case 10:
                com.contentsquare.proto.sessionreplay.v1.g gVarA4 = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.b);
                com.contentsquare.proto.sessionreplay.v1.i.a.a aVar8 = com.contentsquare.proto.sessionreplay.v1.i.a.b;
                SessionRecordingV1.Gesture.a aVarI4 = SessionRecordingV1.Gesture.i();
                Intrinsics.checkNotNullExpressionValue(aVarI4, "newBuilder()");
                com.contentsquare.proto.sessionreplay.v1.i.a aVarA4 = aVar8.a(aVarI4);
                aVarA4.f(a());
                wi.c cVar4 = this.c;
                aVarA4.g(cVar4 != null ? cVar4.getRecordingId() : 0L);
                com.contentsquare.proto.sessionreplay.v1.i iVar4 = com.contentsquare.proto.sessionreplay.v1.i.a;
                com.contentsquare.proto.sessionreplay.v1.j.a aVar9 = com.contentsquare.proto.sessionreplay.v1.j.b;
                SessionRecordingV1.Gesture.Flick.a aVarC2 = SessionRecordingV1.Gesture.Flick.c();
                Intrinsics.checkNotNullExpressionValue(aVarC2, "newBuilder()");
                com.contentsquare.proto.sessionreplay.v1.j jVarA = aVar9.a(aVarC2);
                int i2 = this.b.d;
                if (i2 == 1) {
                    bVar2 = SessionRecordingV1.Gesture.b.DIRECTION_UP;
                } else if (i2 == 2) {
                    bVar2 = SessionRecordingV1.Gesture.b.DIRECTION_DOWN;
                } else if (i2 != 3) {
                    bVar2 = i2 != 4 ? SessionRecordingV1.Gesture.b.UNRECOGNIZED : SessionRecordingV1.Gesture.b.DIRECTION_RIGHT;
                } else {
                    bVar2 = SessionRecordingV1.Gesture.b.DIRECTION_LEFT;
                }
                jVarA.b(bVar2);
                aVarA4.c(jVarA.a());
                gVarA4.g(aVarA4.a());
                return gVarA4.a();
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ih)) {
            return super.equals(obj);
        }
        String string = getBaseEvent().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toProto().toString()");
        String string2 = ((ih) obj).getBaseEvent().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toProto().toString()");
        return Intrinsics.areEqual(string, string2);
    }

    public final int hashCode() {
        String string = getBaseEvent().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toProto().toString()");
        return string.hashCode();
    }

    public final String toString() {
        String string = getBaseEvent().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toProto().toString()");
        return string;
    }
}
