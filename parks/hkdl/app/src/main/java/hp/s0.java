package hp;

import com.couchbase.lite.Database;
import com.disney.wdpro.facility.dto.SearchSuggestionData;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\u000e"}, d2 = {"Lhp/s0;", "Ljs/e0;", "Lep/w;", "database", "Lep/i;", "channel", "<init>", "(Lep/w;Lep/i;)V", "Lcom/disney/wdpro/facility/dto/SearchSuggestionData;", "a", "()Lcom/disney/wdpro/facility/dto/SearchSuggestionData;", "Lep/w;", "Lep/i;", "Companion", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBSearchSuggestionsDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBSearchSuggestionsDAO.kt\ncom/disney/wdpro/dash/dao/CBSearchSuggestionsDAO\n+ 2 CBUtils.kt\ncom/disney/wdpro/dash/util/CBUtilsKt\n*L\n1#1,69:1\n33#2:70\n*S KotlinDebug\n*F\n+ 1 CBSearchSuggestionsDAO.kt\ncom/disney/wdpro/dash/dao/CBSearchSuggestionsDAO\n*L\n34#1:70\n*E\n"})
public final class s0 implements js.e0 {
    private final ln0.i channel;
    private final ln0.w database;

    public s0(ln0.w wVar, ln0.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @Override // js.e0
    public SearchSuggestionData a() {
        if (this.database.T()) {
            return null;
        }
        Database databaseH = this.database.H();
        Intrinsics.checkNotNullExpressionValue(databaseH, "getDatabase(...)");
        if (!kp.f.b(databaseH)) {
            return null;
        }
        ln0.w wVar = this.database;
        String documentMetaId = wVar.getDocumentMetaId("search-suggestions", this.channel);
        Intrinsics.checkNotNullExpressionValue(documentMetaId, "getDocumentMetaId(...)");
        dp.g document = wVar.getDocument(documentMetaId, SearchSuggestionData.class, new a1());
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        return (SearchSuggestionData) CollectionsKt.firstOrNull(document);
    }
}
