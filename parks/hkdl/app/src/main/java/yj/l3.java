package yj;

import com.contentsquare.android.internal.features.webviewbridge.assets.WebViewAsset;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1;
import com.google.protobuf.kotlin.DslList;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nAssetHashesSrEvent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AssetHashesSrEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/AssetHashesSrEvent\n+ 2 EventKt.kt\ncom/contentsquare/proto/sessionreplay/v1/EventKtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 AssetHashesKt.kt\ncom/contentsquare/proto/sessionreplay/v1/AssetHashesKtKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 AssetHashKt.kt\ncom/contentsquare/proto/sessionreplay/v1/AssetHashKtKt\n*L\n1#1,36:1\n11#2:37\n1#3:38\n1#3:40\n1#3:45\n11#4:39\n1549#5:41\n1620#5,2:42\n1622#5:46\n11#6:44\n*S KotlinDebug\n*F\n+ 1 AssetHashesSrEvent.kt\ncom/contentsquare/android/internal/features/sessionreplay/processing/events/AssetHashesSrEvent\n*L\n23#1:37\n23#1:38\n24#1:40\n27#1:45\n24#1:39\n26#1:41\n26#1:42,2\n26#1:46\n27#1:44\n*E\n"})
public final class l3 extends da {
    public final ArrayList b;

    public l3(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "assets");
        this.b = arrayList;
    }

    @Override // yj.da
    /* JADX INFO: renamed from: c */
    public final SessionRecordingV1.Event getBaseEvent() {
        com.contentsquare.proto.sessionreplay.v1.g gVarA = f9.a("newBuilder()", com.contentsquare.proto.sessionreplay.v1.g.b);
        com.contentsquare.proto.sessionreplay.v1.c.a aVar = com.contentsquare.proto.sessionreplay.v1.c.b;
        SessionRecordingV1.AssetHashes.a aVarG = SessionRecordingV1.AssetHashes.g();
        Intrinsics.checkNotNullExpressionValue(aVarG, "newBuilder()");
        com.contentsquare.proto.sessionreplay.v1.c cVarA = aVar.a(aVarG);
        DslList dslListC = cVarA.c();
        ArrayList<WebViewAsset> arrayList = this.b;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (WebViewAsset webViewAsset : arrayList) {
            com.contentsquare.proto.sessionreplay.v1.b.a aVar2 = com.contentsquare.proto.sessionreplay.v1.b.b;
            SessionRecordingV1.AssetHash.a aVarD = SessionRecordingV1.AssetHash.d();
            Intrinsics.checkNotNullExpressionValue(aVarD, "newBuilder()");
            com.contentsquare.proto.sessionreplay.v1.b bVarA = aVar2.a(aVarD);
            bVarA.b(webViewAsset.a);
            String str = webViewAsset.e;
            Intrinsics.checkNotNull(str);
            bVarA.c(str);
            arrayList2.add(bVarA.a());
        }
        cVarA.b(dslListC, arrayList2);
        gVarA.c(cVarA.a());
        return gVarA.a();
    }
}
