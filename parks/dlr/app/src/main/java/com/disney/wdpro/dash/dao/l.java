package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Query;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002Bq\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012:\b\u0002\u0010\u0011\u001a4\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/dash/dao/l;", "T", "Lcom/disney/wdpro/dash/dao/q;", "", "appInstanceId", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "docId", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "Ljava/lang/Class;", "clazz", "Lkotlin/Function2;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "metaId", "Lcom/couchbase/lite/Query;", "query", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/dash/couchbase/w;Ljava/lang/String;Lcom/disney/wdpro/dash/couchbase/i;Ljava/lang/Class;Lkotlin/jvm/functions/Function2;)V", "Lcom/disney/wdpro/dash/couchbase/w;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class l<T> extends q<T> {

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w database;

    public /* synthetic */ l(String str, com.disney.wdpro.dash.couchbase.w wVar, String str2, com.disney.wdpro.dash.couchbase.i iVar, Class cls, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, wVar, str2, iVar, cls, (i & 32) != 0 ? null : function2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l(@NotNull String str, @NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull String str2, @NotNull com.disney.wdpro.dash.couchbase.i iVar, @NotNull Class<T> cls, @Nullable Function2<? super com.disney.wdpro.dash.couchbase.w, ? super String, ? extends Query> function2) {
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
