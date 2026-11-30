package com.disney.wdpro.dash.dao;

import com.couchbase.lite.Query;
import com.disney.wdpro.commercecheckout.ui.utils.PriceUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JA\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\f0\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dash/dao/d;", "", "Lcom/disney/wdpro/dash/couchbase/w;", "publicDatabase", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;)V", "", "channelName", "documentID", "Lcom/couchbase/lite/Query;", "query", "Lcom/disney/wdpro/dash/g;", "", "c", "(Ljava/lang/String;Ljava/lang/String;Lcom/couchbase/lite/Query;)Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/dash/couchbase/w;", "getPublicDatabase", "()Lcom/disney/wdpro/dash/couchbase/w;", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBArcDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBArcDAO.kt\ncom/disney/wdpro/dash/dao/CBArcDAO\n+ 2 CBUtils.kt\ncom/disney/wdpro/dash/util/CBUtilsKt\n*L\n1#1,48:1\n33#2:49\n*S KotlinDebug\n*F\n+ 1 CBArcDAO.kt\ncom/disney/wdpro/dash/dao/CBArcDAO\n*L\n36#1:49\n*E\n"})
public final class d {

    @NotNull
    private final com.disney.wdpro.dash.couchbase.w publicDatabase;

    @Inject
    public d(@Named("finderDB") @NotNull com.disney.wdpro.dash.couchbase.w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "publicDatabase");
        this.publicDatabase = wVar;
    }

    public static /* synthetic */ com.disney.wdpro.dash.g d(d dVar, String str, String str2, Query query, int i, Object obj) {
        if ((i & 4) != 0) {
            query = null;
        }
        return dVar.c(str, str2, query);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List e(ObjectMapper objectMapper, Map map) {
        return CollectionsKt.listOf(TypeIntrinsics.asMutableMap(CollectionsKt.firstOrNull(map.values())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f(ObjectMapper objectMapper, Map map) {
        return CollectionsKt.listOf(TypeIntrinsics.asMutableMap(CollectionsKt.firstOrNull(map.values())));
    }

    @NotNull
    public final com.disney.wdpro.dash.g<Map<String, Object>> c(@NotNull String channelName, @NotNull String documentID, @Nullable Query query) {
        com.disney.wdpro.dash.g<Map<String, Object>> document;
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(documentID, "documentID");
        String strJ = this.publicDatabase.J();
        Intrinsics.checkNotNull(strJ);
        if (!StringsKt.isBlank(strJ) && !StringsKt.isBlank(channelName)) {
            com.disney.wdpro.dash.couchbase.i iVarD = this.publicDatabase.D(strJ + PriceUtils.RADIX_POINT + channelName);
            if (iVarD != null) {
                if (query != null) {
                    document = new com.disney.wdpro.dash.couchbase.g<>(query, null, new b(), null);
                } else {
                    com.disney.wdpro.dash.couchbase.w wVar = this.publicDatabase;
                    String documentMetaId = wVar.getDocumentMetaId(documentID, iVarD);
                    Intrinsics.checkNotNullExpressionValue(documentMetaId, "getDocumentMetaId(...)");
                    document = wVar.getDocument(documentMetaId, Map.class, new c());
                    Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
                }
                if (document != null) {
                    return document;
                }
            }
        }
        return new com.disney.wdpro.dash.h();
    }
}
