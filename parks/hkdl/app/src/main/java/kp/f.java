package kp;

import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ln0.w;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lep/w;", "database", "Lep/i;", "channel", "Lcom/couchbase/lite/Expression;", "a", "(Lep/w;Lep/i;)Lcom/couchbase/lite/Expression;", "Lcom/couchbase/lite/Database;", "", "b", "(Lcom/couchbase/lite/Database;)Z", "dash-android_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class f {
    public static final Expression a(w wVar, ln0.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Expression expressionEqualTo = Expression.property("channels[0]").equalTo(Expression.string(wVar.N(iVar)));
        Intrinsics.checkNotNullExpressionValue(expressionEqualTo, "equalTo(...)");
        return expressionEqualTo;
    }

    public static final boolean b(Database database) {
        Intrinsics.checkNotNullParameter(database, "<this>");
        String path = database.getPath();
        return !(path == null || path.length() == 0);
    }
}
