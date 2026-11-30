package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Query;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002Bi\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012:\b\u0002\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dash/dao/j;", "T", "Lcom/disney/wdpro/dash/dao/q;", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "", "docId", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "Ljava/lang/Class;", "clazz", "Lkotlin/Function2;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "metaId", "Lcom/couchbase/lite/Query;", "query", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Ljava/lang/String;Lcom/disney/wdpro/dash/couchbase/i;Ljava/lang/Class;Lkotlin/jvm/functions/Function2;)V", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j<T> extends q<T> {
    public /* synthetic */ j(com.disney.wdpro.dash.couchbase.w wVar, String str, com.disney.wdpro.dash.couchbase.i iVar, Class cls, Function2 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(wVar, str, iVar, cls, (i & 16) != 0 ? null : function2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public j(@NotNull com.disney.wdpro.dash.couchbase.w wVar, @NotNull String str, @NotNull com.disney.wdpro.dash.couchbase.i iVar, @NotNull Class<T> cls, @Nullable Function2<? super com.disney.wdpro.dash.couchbase.w, ? super String, ? extends Query> function2) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(str, "docId");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        String documentMetaId = wVar.getDocumentMetaId(str, iVar);
        Intrinsics.checkNotNullExpressionValue(documentMetaId, "getDocumentMetaId(...)");
        super(wVar, documentMetaId, cls, function2);
    }
}
