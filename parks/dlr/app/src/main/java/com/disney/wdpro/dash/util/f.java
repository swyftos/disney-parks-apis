package com.disney.wdpro.dash.util;

import com.couchbase.lite.Database;
import com.couchbase.lite.Expression;
import com.disney.wdpro.dash.couchbase.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "Lcom/couchbase/lite/Expression;", "a", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)Lcom/couchbase/lite/Expression;", "Lcom/couchbase/lite/Database;", "", "b", "(Lcom/couchbase/lite/Database;)Z", "", "ID_PROPERTY", "Ljava/lang/String;", "dash-android_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class f {

    @NotNull
    public static final String ID_PROPERTY = "id";

    @NotNull
    public static final Expression a(@NotNull w wVar, @NotNull com.disney.wdpro.dash.couchbase.i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Expression expressionEqualTo = Expression.property("channels[0]").equalTo(Expression.string(wVar.N(iVar)));
        Intrinsics.checkNotNullExpressionValue(expressionEqualTo, "equalTo(...)");
        return expressionEqualTo;
    }

    public static final boolean b(@NotNull Database database) {
        Intrinsics.checkNotNullParameter(database, "<this>");
        String path = database.getPath();
        return !(path == null || path.length() == 0);
    }
}
