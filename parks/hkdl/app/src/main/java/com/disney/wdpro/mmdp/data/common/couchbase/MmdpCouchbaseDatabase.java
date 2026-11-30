package com.disney.wdpro.mmdp.data.common.couchbase;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import dp.g;
import ep.b0;
import ep.i;
import ep.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JC\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r\"\u0004\b\u0000\u0010\u00062\u0006\u0010\b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpCouchbaseDatabase;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentDatabase;", "Lep/w;", "database", "<init>", "(Lep/w;)V", "T", "", "id", "Ljava/lang/Class;", "clazz", "Lep/b0;", "deserializer", "Ldp/g;", "getDocument", "(Ljava/lang/String;Ljava/lang/Class;Lep/b0;)Ldp/g;", "Lep/i;", "channel", "getDocumentMetaId", "(Ljava/lang/String;Lep/i;)Ljava/lang/String;", "Lep/w;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpCouchbaseDatabase implements MmdpDocumentDatabase {
    private final w database;

    public MmdpCouchbaseDatabase(w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        this.database = wVar;
    }

    @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentDatabase
    public <T> g<T> getDocument(String id, Class<T> clazz, b0<T> deserializer) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return this.database.getDocument(id, clazz, deserializer);
    }

    @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentDatabase
    public String getDocumentMetaId(String id, i channel) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(channel, "channel");
        String documentMetaId = this.database.getDocumentMetaId(id, channel);
        Intrinsics.checkNotNullExpressionValue(documentMetaId, "getDocumentMetaId(...)");
        return documentMetaId;
    }
}
