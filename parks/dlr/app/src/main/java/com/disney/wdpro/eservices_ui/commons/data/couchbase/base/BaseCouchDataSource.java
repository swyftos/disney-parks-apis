package com.disney.wdpro.eservices_ui.commons.data.couchbase.base;

import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u000b\u001a\u00028\u0000\"\f\b\u0000\u0010\b\u0018\u0001*\u0004\u0018\u00010\u00012\u0006\u0010\n\u001a\u00020\tH\u0086\b¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\f\b\u0000\u0010\b\u0018\u0001*\u0004\u0018\u00010\u0001H\u0086\b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/couchbase/base/BaseCouchDataSource;", "", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "T", "", "documentId", "getDocument", "(Ljava/lang/String;)Ljava/lang/Object;", "Ljava/lang/Class;", "getClazz", "()Ljava/lang/Class;", "Lcom/disney/wdpro/dash/couchbase/w;", "getDatabase", "()Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "getChannel", "()Lcom/disney/wdpro/dash/couchbase/i;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseCouchDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseCouchDataSource.kt\ncom/disney/wdpro/eservices_ui/commons/data/couchbase/base/BaseCouchDataSource\n+ 2 BaseCouchDataSource.kt\ncom/disney/wdpro/eservices_ui/commons/data/couchbase/base/SelectAllDeserializer$Companion\n*L\n1#1,41:1\n22#1:42\n37#2:43\n*S KotlinDebug\n*F\n+ 1 BaseCouchDataSource.kt\ncom/disney/wdpro/eservices_ui/commons/data/couchbase/base/BaseCouchDataSource\n*L\n17#1:42\n18#1:43\n*E\n"})
public abstract class BaseCouchDataSource {

    @NotNull
    private final i channel;

    @NotNull
    private final w database;

    public BaseCouchDataSource(@NotNull w wVar, @NotNull i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        this.database = wVar;
        this.channel = iVar;
    }

    @NotNull
    public final i getChannel() {
        return this.channel;
    }

    public final /* synthetic */ <T> Class<T> getClazz() {
        Intrinsics.reifiedOperationMarker(4, "T");
        return Object.class;
    }

    @NotNull
    public final w getDatabase() {
        return this.database;
    }

    public final /* synthetic */ <T> T getDocument(String documentId) {
        Intrinsics.checkNotNullParameter(documentId, "documentId");
        w database = getDatabase();
        String documentMetaId = getDatabase().getDocumentMetaId(documentId, getChannel());
        Intrinsics.reifiedOperationMarker(4, "T");
        Intrinsics.reifiedOperationMarker(4, "T");
        g document = database.getDocument(documentMetaId, Object.class, new SelectAllDeserializer(Object.class));
        Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
        T t = (T) CollectionsKt.firstOrNull(document);
        Intrinsics.reifiedOperationMarker(1, "T");
        return t;
    }
}
