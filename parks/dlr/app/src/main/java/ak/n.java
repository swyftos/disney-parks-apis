package ak;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$Event;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$StyleMutation;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$ViewStyle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nMutationUpdateEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutationUpdateEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/MutationUpdateEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 StyleMutationKt.kt\ncom/contentsquare/proto/sessionreplay/v1/StyleMutationKtKt\n*L\n1#1,43:1\n11#2:44\n1#3:45\n1#3:47\n11#4:46\n*S KotlinDebug\n*F\n+ 1 MutationUpdateEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/MutationUpdateEvent\n*L\n35#1:44\n35#1:45\n36#1:47\n36#1:46\n*E\n"})
public final class n extends da {
    public final long b;

    @NotNull
    public final SessionRecordingV1$ViewStyle c;

    public n(long j, long j2, @NotNull yi.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "updateViewLight");
        this.b = j2;
        b(j);
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        com.contentsquare.proto.sessionreplay.v1.b0.Companion companion = com.contentsquare.proto.sessionreplay.v1.b0.INSTANCE;
        SessionRecordingV1$ViewStyle.a aVarL = SessionRecordingV1$ViewStyle.l();
        Intrinsics.checkNotNullExpressionValue(aVarL, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.b0 b0VarA = companion.a(aVarL);
        b0VarA.j(cVar.getPosX());
        b0VarA.k(cVar.getPosY());
        b0VarA.i(cVar.getWidth());
        b0VarA.g(cVar.getHeight());
        String viewBitmapHash = cVar.getViewBitmapHash();
        if (viewBitmapHash != null) {
            b0VarA.e(viewBitmapHash);
            byte[] encodedBitmap = cVar.getEncodedBitmap();
            if (encodedBitmap != null) {
                com.google.protobuf.j jVarO = com.google.protobuf.j.o(encodedBitmap);
                Intrinsics.checkNotNullExpressionValue(jVarO, "copyFrom(encodeBitmap)");
                b0VarA.d(jVarO);
            }
        } else {
            b0VarA.c(gj.g.o(cVar.getBackgroundColor()));
        }
        b0VarA.b(cVar.getViewAlpha());
        b0VarA.h(cVar.getIsVisible());
        b0VarA.f(cVar.getIsClipChildren());
        this.c = b0VarA.a();
    }

    @Override // ak.da
    @NotNull
    /* JADX INFO: renamed from: c */
    public final SessionRecordingV1$Event getBaseEvent() {
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.INSTANCE);
        com.contentsquare.proto.sessionreplay.v1.y.Companion companion = com.contentsquare.proto.sessionreplay.v1.y.INSTANCE;
        SessionRecordingV1$StyleMutation.a aVarE = SessionRecordingV1$StyleMutation.e();
        Intrinsics.checkNotNullExpressionValue(aVarE, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.y yVarA = companion.a(aVarE);
        yVarA.c(a());
        yVarA.d(this.b);
        yVarA.b(this.c);
        gVarA.p(yVarA.a());
        return gVarA.a();
    }

    @NotNull
    public final String toString() {
        String string = getBaseEvent().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toProto().toString()");
        return string;
    }
}
