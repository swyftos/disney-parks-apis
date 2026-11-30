package ak;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$Event;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$Gesture;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nGestureEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GestureEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/GestureEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GestureKt.kt\ncom/contentsquare/proto/sessionreplay/v1/GestureKtKt\n+ 5 GestureKt.kt\ncom/contentsquare/proto/sessionreplay/v1/GestureKt\n*L\n1#1,99:1\n11#2:100\n11#2:102\n11#2:108\n11#2:114\n11#2:120\n1#3:101\n1#3:103\n1#3:105\n1#3:107\n1#3:109\n1#3:111\n1#3:113\n1#3:115\n1#3:117\n1#3:119\n1#3:121\n1#3:123\n1#3:125\n11#4:104\n11#4:110\n11#4:116\n11#4:122\n250#5:106\n297#5:112\n227#5:118\n170#5:124\n*S KotlinDebug\n*F\n+ 1 GestureEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/GestureEvent\n*L\n50#1:100\n61#1:102\n71#1:108\n81#1:114\n89#1:120\n50#1:101\n61#1:103\n62#1:105\n65#1:107\n71#1:109\n72#1:111\n75#1:113\n81#1:115\n82#1:117\n85#1:119\n89#1:121\n90#1:123\n93#1:125\n62#1:104\n72#1:110\n82#1:116\n90#1:122\n65#1:106\n75#1:112\n85#1:118\n93#1:124\n*E\n"})
public final class ih extends da {

    @NotNull
    public final fk b;

    @Nullable
    public yi.c c;
    public final int d;
    public final int e;

    public ih(long j, @NotNull fk fkVar) {
        Intrinsics.checkNotNullParameter(fkVar, "result");
        this.b = fkVar;
        this.d = fkVar.i;
        this.e = fkVar.j;
        b(j);
    }

    @Override // ak.da
    @NotNull
    public final SessionRecordingV1$Event c() {
        SessionRecordingV1$Gesture.b bVar;
        SessionRecordingV1$Gesture.b bVar2;
        switch (this.b.b) {
            case 6:
                com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.INSTANCE);
                com.contentsquare.proto.sessionreplay.v1.i.a.Companion companion = com.contentsquare.proto.sessionreplay.v1.i.a.INSTANCE;
                SessionRecordingV1$Gesture.a aVarH = SessionRecordingV1$Gesture.h();
                Intrinsics.checkNotNullExpressionValue(aVarH, "newBuilder()");
                com.contentsquare.proto.sessionreplay.v1.i.a aVarA = companion.a(aVarH);
                yi.c cVar = this.c;
                aVarA.g(cVar != null ? cVar.getRecordingId() : 0L);
                aVarA.f(a());
                com.contentsquare.proto.sessionreplay.v1.i iVar = com.contentsquare.proto.sessionreplay.v1.i.a;
                com.contentsquare.proto.sessionreplay.v1.l.Companion companion2 = com.contentsquare.proto.sessionreplay.v1.l.INSTANCE;
                SessionRecordingV1$Gesture.Tap.a aVarD = SessionRecordingV1$Gesture.Tap.d();
                Intrinsics.checkNotNullExpressionValue(aVarD, "newBuilder()");
                com.contentsquare.proto.sessionreplay.v1.l lVarA = companion2.a(aVarD);
                lVarA.b(this.d);
                lVarA.c(this.e);
                aVarA.e(lVarA.a());
                gVarA.g(aVarA.a());
                return gVarA.a();
            case 7:
            default:
                com.contentsquare.proto.sessionreplay.v1.g.Companion companion3 = com.contentsquare.proto.sessionreplay.v1.g.INSTANCE;
                SessionRecordingV1$Event.a aVarS = SessionRecordingV1$Event.s();
                Intrinsics.checkNotNullExpressionValue(aVarS, "newBuilder()");
                return companion3.a(aVarS).a();
            case 8:
                com.contentsquare.proto.sessionreplay.v1.g gVarA2 = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.INSTANCE);
                com.contentsquare.proto.sessionreplay.v1.i.a.Companion companion4 = com.contentsquare.proto.sessionreplay.v1.i.a.INSTANCE;
                SessionRecordingV1$Gesture.a aVarH2 = SessionRecordingV1$Gesture.h();
                Intrinsics.checkNotNullExpressionValue(aVarH2, "newBuilder()");
                com.contentsquare.proto.sessionreplay.v1.i.a aVarA2 = companion4.a(aVarH2);
                yi.c cVar2 = this.c;
                aVarA2.g(cVar2 != null ? cVar2.getRecordingId() : 0L);
                aVarA2.f(a());
                com.contentsquare.proto.sessionreplay.v1.i iVar2 = com.contentsquare.proto.sessionreplay.v1.i.a;
                com.contentsquare.proto.sessionreplay.v1.k.Companion companion5 = com.contentsquare.proto.sessionreplay.v1.k.INSTANCE;
                SessionRecordingV1$Gesture.LongPress.a aVarB = SessionRecordingV1$Gesture.LongPress.b();
                Intrinsics.checkNotNullExpressionValue(aVarB, "newBuilder()");
                aVarA2.d(companion5.a(aVarB).a());
                gVarA2.g(aVarA2.a());
                return gVarA2.a();
            case 9:
                com.contentsquare.proto.sessionreplay.v1.g gVarA3 = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.INSTANCE);
                com.contentsquare.proto.sessionreplay.v1.i.a.Companion companion6 = com.contentsquare.proto.sessionreplay.v1.i.a.INSTANCE;
                SessionRecordingV1$Gesture.a aVarH3 = SessionRecordingV1$Gesture.h();
                Intrinsics.checkNotNullExpressionValue(aVarH3, "newBuilder()");
                com.contentsquare.proto.sessionreplay.v1.i.a aVarA3 = companion6.a(aVarH3);
                aVarA3.f(a());
                yi.c cVar3 = this.c;
                aVarA3.g(cVar3 != null ? cVar3.getRecordingId() : 0L);
                com.contentsquare.proto.sessionreplay.v1.i iVar3 = com.contentsquare.proto.sessionreplay.v1.i.a;
                com.contentsquare.proto.sessionreplay.v1.h.Companion companion7 = com.contentsquare.proto.sessionreplay.v1.h.INSTANCE;
                SessionRecordingV1$Gesture.Drag.a aVarC = SessionRecordingV1$Gesture.Drag.c();
                Intrinsics.checkNotNullExpressionValue(aVarC, "newBuilder()");
                com.contentsquare.proto.sessionreplay.v1.h hVarA = companion7.a(aVarC);
                int i = this.b.d;
                if (i == 1) {
                    bVar = SessionRecordingV1$Gesture.b.DIRECTION_UP;
                } else if (i == 2) {
                    bVar = SessionRecordingV1$Gesture.b.DIRECTION_DOWN;
                } else if (i != 3) {
                    bVar = i != 4 ? SessionRecordingV1$Gesture.b.UNRECOGNIZED : SessionRecordingV1$Gesture.b.DIRECTION_RIGHT;
                } else {
                    bVar = SessionRecordingV1$Gesture.b.DIRECTION_LEFT;
                }
                hVarA.b(bVar);
                aVarA3.b(hVarA.a());
                gVarA3.g(aVarA3.a());
                return gVarA3.a();
            case 10:
                com.contentsquare.proto.sessionreplay.v1.g gVarA4 = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.INSTANCE);
                com.contentsquare.proto.sessionreplay.v1.i.a.Companion companion8 = com.contentsquare.proto.sessionreplay.v1.i.a.INSTANCE;
                SessionRecordingV1$Gesture.a aVarH4 = SessionRecordingV1$Gesture.h();
                Intrinsics.checkNotNullExpressionValue(aVarH4, "newBuilder()");
                com.contentsquare.proto.sessionreplay.v1.i.a aVarA4 = companion8.a(aVarH4);
                aVarA4.f(a());
                yi.c cVar4 = this.c;
                aVarA4.g(cVar4 != null ? cVar4.getRecordingId() : 0L);
                com.contentsquare.proto.sessionreplay.v1.i iVar4 = com.contentsquare.proto.sessionreplay.v1.i.a;
                com.contentsquare.proto.sessionreplay.v1.j.Companion companion9 = com.contentsquare.proto.sessionreplay.v1.j.INSTANCE;
                SessionRecordingV1$Gesture.Flick.a aVarC2 = SessionRecordingV1$Gesture.Flick.c();
                Intrinsics.checkNotNullExpressionValue(aVarC2, "newBuilder()");
                com.contentsquare.proto.sessionreplay.v1.j jVarA = companion9.a(aVarC2);
                int i2 = this.b.d;
                if (i2 == 1) {
                    bVar2 = SessionRecordingV1$Gesture.b.DIRECTION_UP;
                } else if (i2 == 2) {
                    bVar2 = SessionRecordingV1$Gesture.b.DIRECTION_DOWN;
                } else if (i2 != 3) {
                    bVar2 = i2 != 4 ? SessionRecordingV1$Gesture.b.UNRECOGNIZED : SessionRecordingV1$Gesture.b.DIRECTION_RIGHT;
                } else {
                    bVar2 = SessionRecordingV1$Gesture.b.DIRECTION_LEFT;
                }
                jVarA.b(bVar2);
                aVarA4.c(jVarA.a());
                gVarA4.g(aVarA4.a());
                return gVarA4.a();
        }
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof ih)) {
            return super.equals(obj);
        }
        String string = c().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toProto().toString()");
        String string2 = ((ih) obj).c().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toProto().toString()");
        return Intrinsics.areEqual(string, string2);
    }

    public final int hashCode() {
        String string = c().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toProto().toString()");
        return string.hashCode();
    }

    @NotNull
    public final String toString() {
        String string = c().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toProto().toString()");
        return string;
    }
}
