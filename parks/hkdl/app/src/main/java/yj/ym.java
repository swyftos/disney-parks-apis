package yj;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nViewLightProtobufViewHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewLightProtobufViewHelper.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewcapturing/ViewLightProtobufViewHelper\n+ 2 ViewKt.kt\ncom/contentsquare/proto/sessionreplay/v1/ViewKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GraphMetadataKt.kt\ncom/contentsquare/proto/sessionreplay/v1/GraphMetadataKtKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 ViewStyleKt.kt\ncom/contentsquare/proto/sessionreplay/v1/ViewStyleKtKt\n*L\n1#1,73:1\n11#2:74\n1#3:75\n1#3:77\n1#3:81\n11#4:76\n1855#5,2:78\n11#6:80\n*S KotlinDebug\n*F\n+ 1 ViewLightProtobufViewHelper.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewcapturing/ViewLightProtobufViewHelper\n*L\n23#1:74\n23#1:75\n28#1:77\n44#1:81\n28#1:76\n33#1:78,2\n44#1:80\n*E\n"})
public final class ym {
    public static SessionRecordingV1.View a(wi.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        com.contentsquare.proto.sessionreplay.v1.a0.a aVar = com.contentsquare.proto.sessionreplay.v1.a0.b;
        SessionRecordingV1.View.a aVarK = SessionRecordingV1.View.k();
        Intrinsics.checkNotNullExpressionValue(aVarK, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.a0 a0VarA = aVar.a(aVarK);
        a0VarA.f(cVar.getRecordingId());
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        com.contentsquare.proto.sessionreplay.v1.b0.a aVar2 = com.contentsquare.proto.sessionreplay.v1.b0.b;
        SessionRecordingV1.ViewStyle.a aVarM = SessionRecordingV1.ViewStyle.m();
        Intrinsics.checkNotNullExpressionValue(aVarM, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.b0 b0VarA = aVar2.a(aVarM);
        b0VarA.j(cVar.getPosX());
        b0VarA.k(cVar.getPosY());
        b0VarA.i(cVar.getWidth());
        b0VarA.g(cVar.getHeight());
        String viewBitmapHash = cVar.getViewBitmapHash();
        if (viewBitmapHash != null) {
            b0VarA.e(viewBitmapHash);
            byte[] encodedBitmap = cVar.getEncodedBitmap();
            if (encodedBitmap != null) {
                com.google.protobuf.h hVarG = com.google.protobuf.h.g(encodedBitmap);
                Intrinsics.checkNotNullExpressionValue(hVarG, "copyFrom(encodeBitmap)");
                b0VarA.d(hVarG);
            }
        } else {
            b0VarA.c(ej.g.o(cVar.getBackgroundColor()));
        }
        b0VarA.b(cVar.getViewAlpha());
        b0VarA.h(cVar.getIsVisible());
        b0VarA.f(cVar.getIsClipChildren());
        a0VarA.g(b0VarA.a());
        SessionRecordingV1.View.b bVarForNumber = SessionRecordingV1.View.b.forNumber(cVar.getIsWebView() ? 3 : 2);
        Intrinsics.checkNotNullExpressionValue(bVarForNumber, "forNumber(viewFormat)");
        a0VarA.d(bVarForNumber);
        if (cVar.getClassName() != null || cVar.getIncrementalPath() != null) {
            com.contentsquare.proto.sessionreplay.v1.m.a aVar3 = com.contentsquare.proto.sessionreplay.v1.m.b;
            SessionRecordingV1.GraphMetadata.a aVarD = SessionRecordingV1.GraphMetadata.d();
            Intrinsics.checkNotNullExpressionValue(aVarD, "newBuilder()");
            com.contentsquare.proto.sessionreplay.v1.m mVarA = aVar3.a(aVarD);
            String className = cVar.getClassName();
            if (className == null) {
                className = "";
            }
            mVarA.b(className);
            String incrementalPath = cVar.getIncrementalPath();
            mVarA.c(incrementalPath != null ? incrementalPath : "");
            a0VarA.e(mVarA.a());
        }
        Iterator<T> it = cVar.h().iterator();
        while (it.hasNext()) {
            a0VarA.b(a0VarA.c(), a((wi.c) it.next()));
        }
        return a0VarA.a();
    }
}
