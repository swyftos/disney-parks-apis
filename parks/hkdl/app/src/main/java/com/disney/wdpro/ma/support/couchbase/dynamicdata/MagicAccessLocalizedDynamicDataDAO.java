package com.disney.wdpro.ma.support.couchbase.dynamicdata;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentDeserializer;
import com.google.gson.Gson;
import ep.a0;
import ep.i;
import ep.w;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BK\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0011\u0010\u0012BE\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0011\u0010\u0013J\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001eR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010#R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010$R\u0018\u0010\u0014\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessLocalizedDynamicDataDAO;", "T", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lep/w;", "database", "Lep/i;", "channel", "Lqm/n;", "crashHelper", "Lcom/google/gson/Gson;", "gson", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "documentChangeNotifier", "", "documentIdSlug", "Ljava/lang/Class;", "documentClass", "<init>", "(Lep/w;Lep/i;Lqm/n;Lcom/google/gson/Gson;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;Ljava/lang/String;Ljava/lang/Class;)V", "(Lep/w;Lep/i;Lqm/n;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;Ljava/lang/String;Ljava/lang/Class;)V", "document", "", "notifyListeners", "(Ljava/lang/Object;)Lkotlin/Unit;", "getDocument", "()Ljava/lang/Object;", "getDocumentId", "()Ljava/lang/String;", "refreshDocument", "()V", "Lep/w;", "Lep/i;", "Lqm/n;", "Lcom/google/gson/Gson;", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicDataChangeNotifier;", "Ljava/lang/String;", "Ljava/lang/Class;", "Ljava/lang/Object;", "ma-couchbase_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class MagicAccessLocalizedDynamicDataDAO<T> implements MagicAccessDynamicData<T> {
    private final i channel;
    private final n crashHelper;
    private final w database;
    private volatile T document;
    private final MagicAccessDynamicDataChangeNotifier<T> documentChangeNotifier;
    private final Class<T> documentClass;
    private final String documentIdSlug;
    private final Gson gson;

    public MagicAccessLocalizedDynamicDataDAO(w wVar, i iVar, n nVar, Gson gson, MagicAccessDynamicDataChangeNotifier<T> magicAccessDynamicDataChangeNotifier, String str, Class<T> cls) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(magicAccessDynamicDataChangeNotifier, "documentChangeNotifier");
        Intrinsics.checkNotNullParameter(str, "documentIdSlug");
        Intrinsics.checkNotNullParameter(cls, "documentClass");
        this.database = wVar;
        this.channel = iVar;
        this.crashHelper = nVar;
        this.gson = gson;
        this.documentChangeNotifier = magicAccessDynamicDataChangeNotifier;
        this.documentIdSlug = str;
        this.documentClass = cls;
    }

    private final Unit notifyListeners(T document) {
        if (document == null) {
            return null;
        }
        this.documentChangeNotifier.onRefresh(document);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData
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
    public String getDocumentId() {
        String documentMetaId = this.database.getDocumentMetaId(this.documentIdSlug, this.channel);
        Intrinsics.checkNotNullExpressionValue(documentMetaId, "getDocumentMetaId(...)");
        return documentMetaId;
    }

    @Override // com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData
    public synchronized void refreshDocument() {
        try {
            try {
                String documentId = getDocumentId();
                w wVar = this.database;
                Class<T> cls = this.documentClass;
                this.document = (T) CollectionsKt.firstOrNull(a0.a(wVar, documentId, cls, new MagicAccessDocumentDeserializer(this.gson, cls)));
                if (this.document == null) {
                    this.crashHelper.recordHandledException(new MagicAccessDocumentNotFoundException(documentId, null, 2, null));
                }
                notifyListeners(this.document);
            } catch (Exception e) {
                this.crashHelper.recordHandledException(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Use the constructor with Gson instead.")
    public MagicAccessLocalizedDynamicDataDAO(w wVar, i iVar, n nVar, MagicAccessDynamicDataChangeNotifier<T> magicAccessDynamicDataChangeNotifier, String str, Class<T> cls) {
        this(wVar, iVar, nVar, new Gson(), magicAccessDynamicDataChangeNotifier, str, cls);
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "channel");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        Intrinsics.checkNotNullParameter(magicAccessDynamicDataChangeNotifier, "documentChangeNotifier");
        Intrinsics.checkNotNullParameter(str, "documentIdSlug");
        Intrinsics.checkNotNullParameter(cls, "documentClass");
    }
}
