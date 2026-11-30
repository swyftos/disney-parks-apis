package ak;

import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$GraphMetadata;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$View;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$ViewStyle;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nViewLightProtobufViewHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewLightProtobufViewHelper.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewcapturing/ViewLightProtobufViewHelper\n+ 2 ViewKt.kt\ncom/contentsquare/proto/sessionreplay/v1/ViewKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GraphMetadataKt.kt\ncom/contentsquare/proto/sessionreplay/v1/GraphMetadataKtKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 ViewStyleKt.kt\ncom/contentsquare/proto/sessionreplay/v1/ViewStyleKtKt\n*L\n1#1,73:1\n11#2:74\n1#3:75\n1#3:77\n1#3:81\n11#4:76\n1855#5,2:78\n11#6:80\n*S KotlinDebug\n*F\n+ 1 ViewLightProtobufViewHelper.kt\ncom/contentsquare/android/internal/features/sessionreplay/viewcapturing/ViewLightProtobufViewHelper\n*L\n23#1:74\n23#1:75\n28#1:77\n44#1:81\n28#1:76\n33#1:78,2\n44#1:80\n*E\n"})
public final class ym {
    @NotNull
    public static SessionRecordingV1$View a(@NotNull yi.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        com.contentsquare.proto.sessionreplay.v1.a0.Companion companion = com.contentsquare.proto.sessionreplay.v1.a0.INSTANCE;
        SessionRecordingV1$View.a aVarJ = SessionRecordingV1$View.j();
        Intrinsics.checkNotNullExpressionValue(aVarJ, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.a0 a0VarA = companion.a(aVarJ);
        a0VarA.f(cVar.getRecordingId());
        Intrinsics.checkNotNullParameter(cVar, "viewLight");
        com.contentsquare.proto.sessionreplay.v1.b0.Companion companion2 = com.contentsquare.proto.sessionreplay.v1.b0.INSTANCE;
        SessionRecordingV1$ViewStyle.a aVarL = SessionRecordingV1$ViewStyle.l();
        Intrinsics.checkNotNullExpressionValue(aVarL, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.b0 b0VarA = companion2.a(aVarL);
        b0VarA.j(cVar.getPosX());
        b0VarA.k(cVar.getPosY());
        b0VarA.i(cVar.getWidth());
        b0VarA.g(cVar.getHeight());
        String viewBitmapHash = cVar.getViewBitmapHash();
        if (viewBitmapHash != null) {
            b0VarA.e(viewBitmapHash);
            byte[] encodedBitmap = cVar.getEncodedBitmap();
            if (encodedBitmap != null) {
                com.google.protobuf.j jVarP = com.google.protobuf.j.p(encodedBitmap);
                Intrinsics.checkNotNullExpressionValue(jVarP, "copyFrom(encodeBitmap)");
                b0VarA.d(jVarP);
            }
        } else {
            b0VarA.c(gj.g.o(cVar.getBackgroundColor()));
        }
        b0VarA.b(cVar.getViewAlpha());
        b0VarA.h(cVar.getIsVisible());
        b0VarA.f(cVar.getIsClipChildren());
        a0VarA.g(b0VarA.a());
        SessionRecordingV1$View.b bVarForNumber = SessionRecordingV1$View.b.forNumber(cVar.getIsWebView() ? 3 : 2);
        Intrinsics.checkNotNullExpressionValue(bVarForNumber, "forNumber(viewFormat)");
        a0VarA.d(bVarForNumber);
        if (cVar.getClassName() != null || cVar.getIncrementalPath() != null) {
            com.contentsquare.proto.sessionreplay.v1.m.Companion companion3 = com.contentsquare.proto.sessionreplay.v1.m.INSTANCE;
            SessionRecordingV1$GraphMetadata.a aVarD = SessionRecordingV1$GraphMetadata.d();
            Intrinsics.checkNotNullExpressionValue(aVarD, "newBuilder()");
            com.contentsquare.proto.sessionreplay.v1.m mVarA = companion3.a(aVarD);
            String className = cVar.getClassName();
            String str = ResidentOffersDataFactory.EMPTY_STRING;
            if (className == null) {
                className = ResidentOffersDataFactory.EMPTY_STRING;
            }
            mVarA.b(className);
            String incrementalPath = cVar.getIncrementalPath();
            if (incrementalPath != null) {
                str = incrementalPath;
            }
            mVarA.c(str);
            a0VarA.e(mVarA.a());
        }
        Iterator<T> it = cVar.h().iterator();
        while (it.hasNext()) {
            a0VarA.b(a0VarA.c(), a((yi.c) it.next()));
        }
        return a0VarA.a();
    }
}
