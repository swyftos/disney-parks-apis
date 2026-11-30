package com.disney.wdpro.photopasslib.cb;

import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.cb.expiration.ExpirationExtensionDocumentName;
import com.disney.wdpro.photopass.services.dto.CBExpirationExtensionScreenDocument;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o40.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBExpirationExtensionDAO;", "", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "photoPassChannel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "CBExpirationScreenDAO", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CBExpirationExtensionDAO {
    public static final int $stable = 8;

    @NotNull
    private final w database;

    @NotNull
    private final i photoPassChannel;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBExpirationExtensionDAO$CBExpirationScreenDAO;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBExpirationExtensionScreenDocument;", "<init>", "(Lcom/disney/wdpro/photopasslib/cb/CBExpirationExtensionDAO;)V", "getDocument", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBExpirationExtensionDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBExpirationExtensionDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBExpirationExtensionDAO$CBExpirationScreenDAO\n+ 2 CouchbaseExt.kt\ncom/disney/wdpro/photopasscommons/ext/cb/CouchbaseExtKt\n*L\n1#1,34:1\n18#2,4:35\n*S KotlinDebug\n*F\n+ 1 CBExpirationExtensionDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBExpirationExtensionDAO$CBExpirationScreenDAO\n*L\n29#1:35,4\n*E\n"})
    public final class CBExpirationScreenDAO implements CBPhotoPassDocumentRepository<CBExpirationExtensionScreenDocument> {
        public CBExpirationScreenDAO() {
        }

        @Nullable
        /* JADX INFO: renamed from: getDocument, reason: merged with bridge method [inline-methods] */
        public CBExpirationExtensionScreenDocument m32getDocument() {
            w wVar = CBExpirationExtensionDAO.this.database;
            String docName = ExpirationExtensionDocumentName.EXPIRATION_EXTENSION_SCREEN.getDocName();
            i iVar = CBExpirationExtensionDAO.this.photoPassChannel;
            g document = wVar.getDocument(wVar.getDocumentMetaId(docName, iVar), CBExpirationExtensionScreenDocument.class, new a(CBExpirationExtensionScreenDocument.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            return (CBExpirationExtensionScreenDocument) CollectionsKt.firstOrNull(document);
        }
    }

    @Inject
    public CBExpirationExtensionDAO(@NotNull w wVar, @NotNull i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "photoPassChannel");
        this.database = wVar;
        this.photoPassChannel = iVar;
    }
}
