package com.disney.wdpro.mmdp.data.dynamic_data;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentDatabase;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentDeserializer;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B=\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH&¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u0018\u0010\u0011\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataDAO;", "T", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentDatabase;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "channel", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/google/gson/Gson;", "gson", "", "documentIdSlug", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataChangeNotifier;", "documentChangeNotifier", "<init>", "(Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentDatabase;Lcom/disney/wdpro/dash/couchbase/i;Lcom/disney/wdpro/analytics/o;Lcom/google/gson/Gson;Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataChangeNotifier;)V", "document", "", "notifyListeners", "(Ljava/lang/Object;)Lkotlin/Unit;", "getDocument", "()Ljava/lang/Object;", "getDocumentId", "()Ljava/lang/String;", "refreshDocument", "()V", "Ljava/lang/Class;", "getClazz", "()Ljava/lang/Class;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentDatabase;", "Lcom/disney/wdpro/dash/couchbase/i;", "Lcom/disney/wdpro/analytics/o;", "Lcom/google/gson/Gson;", "Ljava/lang/String;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicDataChangeNotifier;", "Ljava/lang/Object;", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class MmdpDynamicDataDAO<T> implements MmdpDynamicData<T> {

    @NotNull
    private final i channel;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MmdpDocumentDatabase database;

    @Nullable
    private volatile T document;

    @NotNull
    private final MmdpDynamicDataChangeNotifier<T> documentChangeNotifier;

    @NotNull
    private final String documentIdSlug;

    @NotNull
    private final Gson gson;

    public MmdpDynamicDataDAO(@NotNull MmdpDocumentDatabase mmdpDocumentDatabase, @NotNull i iVar, @NotNull o oVar, @NotNull Gson gson, @NotNull String str, @NotNull MmdpDynamicDataChangeNotifier<T> mmdpDynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(mmdpDocumentDatabase, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(str, "documentIdSlug");
        Intrinsics.checkNotNullParameter(mmdpDynamicDataChangeNotifier, "documentChangeNotifier");
        this.database = mmdpDocumentDatabase;
        this.channel = iVar;
        this.crashHelper = oVar;
        this.gson = gson;
        this.documentIdSlug = str;
        this.documentChangeNotifier = mmdpDynamicDataChangeNotifier;
    }

    private final Unit notifyListeners(T document) {
        if (document == null) {
            return null;
        }
        this.documentChangeNotifier.onRefresh(document);
        return Unit.INSTANCE;
    }

    @NotNull
    public abstract Class<T> getClazz();

    @Override // com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData
    @Nullable
    public synchronized T getDocument() {
        try {
            if (this.document == null) {
                refreshDocument();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.document;
    }

    @Override // com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData
    @NotNull
    public String getDocumentId() {
        return this.database.getDocumentMetaId(this.documentIdSlug, this.channel);
    }

    @Override // com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData
    public synchronized void refreshDocument() {
        try {
            try {
                Class<T> clazz = getClazz();
                String documentId = getDocumentId();
                g<T> document = this.database.getDocument(documentId, clazz, new MmdpDocumentDeserializer(this.gson, clazz));
                this.document = document != null ? (T) CollectionsKt.firstOrNull(document) : null;
                if (this.document == null) {
                    this.crashHelper.recordHandledException(new MmdpDocumentNotFoundException(documentId, null, 2, null));
                }
                notifyListeners(this.document);
            } catch (Exception e) {
                this.crashHelper.recordHandledException(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
