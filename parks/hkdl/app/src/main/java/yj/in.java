package yj;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Environment;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nSessionReplayTreeLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SessionReplayTreeLogger.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/SessionReplayTreeLogger\n+ 2 ViewKt.kt\ncom/contentsquare/proto/sessionreplay/v1/ViewKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 GraphMetadataKt.kt\ncom/contentsquare/proto/sessionreplay/v1/GraphMetadataKtKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 ViewStyleKt.kt\ncom/contentsquare/proto/sessionreplay/v1/ViewStyleKtKt\n*L\n1#1,178:1\n11#2:179\n1#3:180\n1#3:182\n1#3:186\n11#4:181\n1855#5,2:183\n11#6:185\n*S KotlinDebug\n*F\n+ 1 SessionReplayTreeLogger.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/SessionReplayTreeLogger\n*L\n121#1:179\n121#1:180\n126#1:182\n146#1:186\n126#1:181\n131#1:183,2\n146#1:185\n*E\n"})
public final class in {
    public final bj.d a;
    public final aj.c b;
    public wi.c c;
    public Bitmap d;
    public int e;
    public final File f;

    public in(Context context, bj.d dVar) {
        aj.c cVar = new aj.c("SessionReplayTreeLogger");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        this.a = dVar;
        this.b = cVar;
        this.f = new File(context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "frames");
    }

    public static SessionRecordingV1.View a(wi.c cVar) {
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
        if (viewBitmapHash == null) {
            b0VarA.c(ej.g.o(cVar.getBackgroundColor()));
        } else {
            byte[] encodedBitmap = cVar.getEncodedBitmap();
            if (encodedBitmap != null) {
                com.google.protobuf.h hVarG = com.google.protobuf.h.g(encodedBitmap);
                Intrinsics.checkNotNullExpressionValue(hVarG, "copyFrom(encodeBitmap)");
                b0VarA.d(hVarG);
            }
        }
        StringBuilder sb = new StringBuilder();
        if (viewBitmapHash == null) {
            viewBitmapHash = "null";
        }
        sb.append(viewBitmapHash);
        if (Intrinsics.areEqual(cVar.getIsMasked(), Boolean.TRUE)) {
            sb.append("-masked");
        }
        String maskingRule = cVar.getMaskingRule();
        if (maskingRule != null && maskingRule.length() != 0) {
            sb.append("-rule_" + cVar.getMaskingRule());
        }
        if (cVar.getIsAnimating()) {
            sb.append("-animating");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        b0VarA.e(string);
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

    public final void b() {
        this.b.f("Saving frame to: " + this.f.getAbsoluteFile());
        wi.c cVar = this.c;
        if (cVar != null) {
            String str = "frame_" + this.e + ".proto";
            if (!this.f.exists()) {
                this.f.mkdirs();
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(this.f, str));
                fileOutputStream.write(a(cVar).toByteArray());
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (IOException e) {
                this.b.h(e.getMessage());
            }
        }
        if (this.d != null) {
            String str2 = "frame_" + this.e + ".png";
            if (!this.f.exists()) {
                this.f.mkdirs();
            }
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(this.f, str2));
                Bitmap bitmap = this.d;
                if (bitmap != null) {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2);
                }
                fileOutputStream2.flush();
                fileOutputStream2.close();
            } catch (IOException e2) {
                this.b.h(e2.getMessage());
            }
        }
        this.e++;
        this.d = null;
        this.c = null;
    }
}
