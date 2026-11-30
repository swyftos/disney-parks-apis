package com.disney.wdpro.photopasslib.cb;

import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.cb.arplus.ARPlusDocumentName;
import com.disney.wdpro.photopass.services.dto.CBCameraScreenDocument;
import com.disney.wdpro.photopass.services.dto.arplus.CBARPlusConsentScreenDocument;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o40.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBARPlusDAO;", "", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "photoPassChannel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "CBARPlusCameraDAO", "CBARPlusConsentDAO", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CBARPlusDAO {
    public static final int $stable = 8;

    @NotNull
    private final w database;

    @NotNull
    private final i photoPassChannel;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBARPlusDAO$CBARPlusCameraDAO;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBCameraScreenDocument;", "<init>", "(Lcom/disney/wdpro/photopasslib/cb/CBARPlusDAO;)V", "getDocument", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBARPlusDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBARPlusDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBARPlusDAO$CBARPlusCameraDAO\n+ 2 CouchbaseExt.kt\ncom/disney/wdpro/photopasscommons/ext/cb/CouchbaseExtKt\n*L\n1#1,46:1\n18#2,4:47\n*S KotlinDebug\n*F\n+ 1 CBARPlusDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBARPlusDAO$CBARPlusCameraDAO\n*L\n30#1:47,4\n*E\n"})
    public final class CBARPlusCameraDAO implements CBPhotoPassDocumentRepository<CBCameraScreenDocument> {
        public CBARPlusCameraDAO() {
        }

        @Nullable
        /* JADX INFO: renamed from: getDocument, reason: merged with bridge method [inline-methods] */
        public CBCameraScreenDocument m29getDocument() {
            w wVar = CBARPlusDAO.this.database;
            String docName = ARPlusDocumentName.CAMERA.getDocName();
            i iVar = CBARPlusDAO.this.photoPassChannel;
            g document = wVar.getDocument(wVar.getDocumentMetaId(docName, iVar), CBCameraScreenDocument.class, new a(CBCameraScreenDocument.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            return (CBCameraScreenDocument) CollectionsKt.firstOrNull(document);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBARPlusDAO$CBARPlusConsentDAO;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/arplus/CBARPlusConsentScreenDocument;", "<init>", "(Lcom/disney/wdpro/photopasslib/cb/CBARPlusDAO;)V", "getDocument", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBARPlusDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBARPlusDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBARPlusDAO$CBARPlusConsentDAO\n+ 2 CouchbaseExt.kt\ncom/disney/wdpro/photopasscommons/ext/cb/CouchbaseExtKt\n*L\n1#1,46:1\n18#2,4:47\n*S KotlinDebug\n*F\n+ 1 CBARPlusDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBARPlusDAO$CBARPlusConsentDAO\n*L\n41#1:47,4\n*E\n"})
    public final class CBARPlusConsentDAO implements CBPhotoPassDocumentRepository<CBARPlusConsentScreenDocument> {
        public CBARPlusConsentDAO() {
        }

        @Nullable
        /* JADX INFO: renamed from: getDocument, reason: merged with bridge method [inline-methods] */
        public CBARPlusConsentScreenDocument m30getDocument() {
            w wVar = CBARPlusDAO.this.database;
            String docName = ARPlusDocumentName.CONSENT.getDocName();
            i iVar = CBARPlusDAO.this.photoPassChannel;
            g document = wVar.getDocument(wVar.getDocumentMetaId(docName, iVar), CBARPlusConsentScreenDocument.class, new a(CBARPlusConsentScreenDocument.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            return (CBARPlusConsentScreenDocument) CollectionsKt.firstOrNull(document);
        }
    }

    @Inject
    public CBARPlusDAO(@NotNull w wVar, @NotNull i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "photoPassChannel");
        this.database = wVar;
        this.photoPassChannel = iVar;
    }
}
