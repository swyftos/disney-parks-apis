package hp;

import com.couchbase.lite.Query;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002Bq\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012:\b\u0002\u0010\u0011\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014¨\u0006\u0015"}, d2 = {"Lhp/k;", "T", "Lhp/r;", "", "appInstanceId", "Lep/w;", "database", "docId", "Lep/i;", "channel", "Ljava/lang/Class;", "clazz", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "metaId", "Lcom/couchbase/lite/Query;", "query", "<init>", "(Ljava/lang/String;Lep/w;Ljava/lang/String;Lep/i;Ljava/lang/Class;Lkotlin/jvm/functions/Function2;)V", "Lep/w;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k<T> extends r<T> {
    private final ln0.w database;

    public /* synthetic */ k(String str, ln0.w wVar, String str2, ln0.i iVar, Class cls, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, wVar, str2, iVar, cls, (i & 32) != 0 ? null : function2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k(String str, ln0.w wVar, String str2, ln0.i iVar, Class<T> cls, Function2<? super ln0.w, ? super String, ? extends Query> function2) {
        Intrinsics.checkNotNullParameter(str, "appInstanceId");
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(str2, "docId");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        String strL = wVar.L(str, str2, iVar);
        Intrinsics.checkNotNullExpressionValue(strL, "getDocumentMetaIdWithPrefix(...)");
        super(wVar, strL, cls, function2);
        this.database = wVar;
    }
}
