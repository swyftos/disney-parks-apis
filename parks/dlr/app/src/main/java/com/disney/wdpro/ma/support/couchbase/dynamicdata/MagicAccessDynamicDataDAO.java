package com.disney.wdpro.ma.support.couchbase.dynamicdata;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentDatabase;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentDeserializer;
import com.google.gson.Gson;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001dR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001eR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001fR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010 R\u0018\u0010\u000f\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataDAO;", "T", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentDatabase;", "database", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/google/gson/Gson;", "gson", "", "documentId", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "documentChangeNotifier", "<init>", "(Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentDatabase;Lcom/disney/wdpro/analytics/o;Lcom/google/gson/Gson;Ljava/lang/String;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;)V", "document", "", "notifyListeners", "(Ljava/lang/Object;)Lkotlin/Unit;", "getDocument", "()Ljava/lang/Object;", "getDocumentId", "()Ljava/lang/String;", "refreshDocument", "()V", "Ljava/lang/Class;", "getClazz", "()Ljava/lang/Class;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentDatabase;", "Lcom/disney/wdpro/analytics/o;", "Lcom/google/gson/Gson;", "Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "Ljava/lang/Object;", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MagicAccessDynamicDataDAO<T> implements MagicAccessDynamicData<T> {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MagicAccessDocumentDatabase database;

    @Nullable
    private volatile T document;

    @NotNull
    private final MagicAccessDynamicDataChangeNotifier<T> documentChangeNotifier;

    @NotNull
    private final String documentId;

    @NotNull
    private final Gson gson;

    public MagicAccessDynamicDataDAO(@NotNull MagicAccessDocumentDatabase magicAccessDocumentDatabase, @NotNull o oVar, @NotNull Gson gson, @NotNull String str, @NotNull MagicAccessDynamicDataChangeNotifier<T> magicAccessDynamicDataChangeNotifier) {
        Intrinsics.checkNotNullParameter(magicAccessDocumentDatabase, "database");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(str, "documentId");
        Intrinsics.checkNotNullParameter(magicAccessDynamicDataChangeNotifier, "documentChangeNotifier");
        this.database = magicAccessDocumentDatabase;
        this.crashHelper = oVar;
        this.gson = gson;
        this.documentId = str;
        this.documentChangeNotifier = magicAccessDynamicDataChangeNotifier;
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

    @Override // com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData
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

    @Override // com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData
    @NotNull
    public String getDocumentId() {
        return this.documentId;
    }

    @Override // com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData
    public synchronized void refreshDocument() {
        try {
            try {
                Class<T> clazz = getClazz();
                g<T> document = this.database.getDocument(this.documentId, clazz, new MagicAccessDocumentDeserializer(this.gson, clazz));
                this.document = document != null ? (T) CollectionsKt.firstOrNull(document) : null;
                if (this.document == null) {
                    this.crashHelper.recordHandledException(new MagicAccessDocumentNotFoundException(this.documentId, null, 2, null));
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
