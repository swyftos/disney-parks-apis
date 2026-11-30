package com.disney.wdpro.photopasslib.cb;

import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.cb.photopass.PhotopassDocumentName;
import com.disney.wdpro.photopass.services.dto.CBActivationDocument;
import com.disney.wdpro.photopass.services.dto.CBPhotopassGalleryScreenDocument;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o40.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0002\n\u000bB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBPhotopassDAO;", "", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "photoPassChannel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "CBGalleryMissingScreen", "CBActivation", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CBPhotopassDAO {
    public static final int $stable = 8;

    @NotNull
    private final w database;

    @NotNull
    private final i photoPassChannel;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBPhotopassDAO$CBActivation;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBActivationDocument;", "<init>", "(Lcom/disney/wdpro/photopasslib/cb/CBPhotopassDAO;)V", "getDocument", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBPhotopassDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBPhotopassDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBPhotopassDAO$CBActivation\n+ 2 CouchbaseExt.kt\ncom/disney/wdpro/photopasscommons/ext/cb/CouchbaseExtKt\n*L\n1#1,43:1\n18#2,4:44\n*S KotlinDebug\n*F\n+ 1 CBPhotopassDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBPhotopassDAO$CBActivation\n*L\n38#1:44,4\n*E\n"})
    public final class CBActivation implements CBPhotoPassDocumentRepository<CBActivationDocument> {
        public CBActivation() {
        }

        @Nullable
        /* JADX INFO: renamed from: getDocument, reason: merged with bridge method [inline-methods] */
        public CBActivationDocument m44getDocument() {
            w wVar = CBPhotopassDAO.this.database;
            String docName = PhotopassDocumentName.ACTIVATION.getDocName();
            i iVar = CBPhotopassDAO.this.photoPassChannel;
            g document = wVar.getDocument(wVar.getDocumentMetaId(docName, iVar), CBActivationDocument.class, new a(CBActivationDocument.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            return (CBActivationDocument) CollectionsKt.firstOrNull(document);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBPhotopassDAO$CBGalleryMissingScreen;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBPhotopassGalleryScreenDocument;", "<init>", "(Lcom/disney/wdpro/photopasslib/cb/CBPhotopassDAO;)V", "getDocument", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBPhotopassDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBPhotopassDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBPhotopassDAO$CBGalleryMissingScreen\n+ 2 CouchbaseExt.kt\ncom/disney/wdpro/photopasscommons/ext/cb/CouchbaseExtKt\n*L\n1#1,43:1\n18#2,4:44\n*S KotlinDebug\n*F\n+ 1 CBPhotopassDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBPhotopassDAO$CBGalleryMissingScreen\n*L\n28#1:44,4\n*E\n"})
    public final class CBGalleryMissingScreen implements CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> {
        public CBGalleryMissingScreen() {
        }

        @Nullable
        /* JADX INFO: renamed from: getDocument, reason: merged with bridge method [inline-methods] */
        public CBPhotopassGalleryScreenDocument m45getDocument() {
            w wVar = CBPhotopassDAO.this.database;
            String docName = PhotopassDocumentName.GALLERY_MISSING_SCREEN.getDocName();
            i iVar = CBPhotopassDAO.this.photoPassChannel;
            g document = wVar.getDocument(wVar.getDocumentMetaId(docName, iVar), CBPhotopassGalleryScreenDocument.class, new a(CBPhotopassGalleryScreenDocument.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            return (CBPhotopassGalleryScreenDocument) CollectionsKt.firstOrNull(document);
        }
    }

    @Inject
    public CBPhotopassDAO(@NotNull w wVar, @NotNull i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "photoPassChannel");
        this.database = wVar;
        this.photoPassChannel = iVar;
    }
}
