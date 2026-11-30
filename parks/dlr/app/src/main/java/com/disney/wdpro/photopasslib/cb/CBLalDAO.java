package com.disney.wdpro.photopasslib.cb;

import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.cb.lal.LalDocumentName;
import com.disney.wdpro.photopass.services.dto.CBConsentScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBGalleryScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBGateInfoScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBInfoScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBLalMemoryPreviewScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBLalModalsDocument;
import com.disney.wdpro.photopass.services.dto.CBLalShareLegacyDocument;
import com.disney.wdpro.photopass.services.dto.CBLinkPhotosScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBPurchaseScreenDocument;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o40.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001:\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBLalDAO;", "", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "photoPassChannel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "CBModalsDAO", "CBConsentDAO", "CBGalleryDAO", "CBInfoScreenDAO", "CBShareLegacyDAO", "CBGateScreenDAO", "CBPurchaseDAO", "CBMemoryPreviewDAO", "CBLinkPhotosDAO", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CBLalDAO {
    public static final int $stable = 8;

    @NotNull
    private final w database;

    @NotNull
    private final i photoPassChannel;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBLalDAO$CBConsentDAO;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBConsentScreenDocument;", "<init>", "(Lcom/disney/wdpro/photopasslib/cb/CBLalDAO;)V", "getDocument", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBLalDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBConsentDAO\n+ 2 CouchbaseExt.kt\ncom/disney/wdpro/photopasscommons/ext/cb/CouchbaseExtKt\n*L\n1#1,121:1\n18#2,4:122\n*S KotlinDebug\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBConsentDAO\n*L\n46#1:122,4\n*E\n"})
    public final class CBConsentDAO implements CBPhotoPassDocumentRepository<CBConsentScreenDocument> {
        public CBConsentDAO() {
        }

        @Nullable
        /* JADX INFO: renamed from: getDocument, reason: merged with bridge method [inline-methods] */
        public CBConsentScreenDocument m34getDocument() {
            w wVar = CBLalDAO.this.database;
            String docName = LalDocumentName.CONSENT.getDocName();
            i iVar = CBLalDAO.this.photoPassChannel;
            g document = wVar.getDocument(wVar.getDocumentMetaId(docName, iVar), CBConsentScreenDocument.class, new a(CBConsentScreenDocument.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            return (CBConsentScreenDocument) CollectionsKt.firstOrNull(document);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBLalDAO$CBGalleryDAO;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBGalleryScreenDocument;", "<init>", "(Lcom/disney/wdpro/photopasslib/cb/CBLalDAO;)V", "getDocument", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBLalDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBGalleryDAO\n+ 2 CouchbaseExt.kt\ncom/disney/wdpro/photopasscommons/ext/cb/CouchbaseExtKt\n*L\n1#1,121:1\n18#2,4:122\n*S KotlinDebug\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBGalleryDAO\n*L\n56#1:122,4\n*E\n"})
    public final class CBGalleryDAO implements CBPhotoPassDocumentRepository<CBGalleryScreenDocument> {
        public CBGalleryDAO() {
        }

        @Nullable
        /* JADX INFO: renamed from: getDocument, reason: merged with bridge method [inline-methods] */
        public CBGalleryScreenDocument m35getDocument() {
            w wVar = CBLalDAO.this.database;
            String docName = LalDocumentName.GALLERY.getDocName();
            i iVar = CBLalDAO.this.photoPassChannel;
            g document = wVar.getDocument(wVar.getDocumentMetaId(docName, iVar), CBGalleryScreenDocument.class, new a(CBGalleryScreenDocument.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            return (CBGalleryScreenDocument) CollectionsKt.firstOrNull(document);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBLalDAO$CBGateScreenDAO;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBGateInfoScreenDocument;", "<init>", "(Lcom/disney/wdpro/photopasslib/cb/CBLalDAO;)V", "getDocument", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBLalDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBGateScreenDAO\n+ 2 CouchbaseExt.kt\ncom/disney/wdpro/photopasscommons/ext/cb/CouchbaseExtKt\n*L\n1#1,121:1\n18#2,4:122\n*S KotlinDebug\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBGateScreenDAO\n*L\n86#1:122,4\n*E\n"})
    public final class CBGateScreenDAO implements CBPhotoPassDocumentRepository<CBGateInfoScreenDocument> {
        public CBGateScreenDAO() {
        }

        @Nullable
        /* JADX INFO: renamed from: getDocument, reason: merged with bridge method [inline-methods] */
        public CBGateInfoScreenDocument m36getDocument() {
            w wVar = CBLalDAO.this.database;
            String docName = LalDocumentName.GATE_SCREEN.getDocName();
            i iVar = CBLalDAO.this.photoPassChannel;
            g document = wVar.getDocument(wVar.getDocumentMetaId(docName, iVar), CBGateInfoScreenDocument.class, new a(CBGateInfoScreenDocument.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            return (CBGateInfoScreenDocument) CollectionsKt.firstOrNull(document);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBLalDAO$CBInfoScreenDAO;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBInfoScreenDocument;", "<init>", "(Lcom/disney/wdpro/photopasslib/cb/CBLalDAO;)V", "getDocument", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBLalDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBInfoScreenDAO\n+ 2 CouchbaseExt.kt\ncom/disney/wdpro/photopasscommons/ext/cb/CouchbaseExtKt\n*L\n1#1,121:1\n18#2,4:122\n*S KotlinDebug\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBInfoScreenDAO\n*L\n66#1:122,4\n*E\n"})
    public final class CBInfoScreenDAO implements CBPhotoPassDocumentRepository<CBInfoScreenDocument> {
        public CBInfoScreenDAO() {
        }

        @Nullable
        /* JADX INFO: renamed from: getDocument, reason: merged with bridge method [inline-methods] */
        public CBInfoScreenDocument m37getDocument() {
            w wVar = CBLalDAO.this.database;
            String docName = LalDocumentName.INFO_SCREEN.getDocName();
            i iVar = CBLalDAO.this.photoPassChannel;
            g document = wVar.getDocument(wVar.getDocumentMetaId(docName, iVar), CBInfoScreenDocument.class, new a(CBInfoScreenDocument.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            return (CBInfoScreenDocument) CollectionsKt.firstOrNull(document);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBLalDAO$CBLinkPhotosDAO;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBLinkPhotosScreenDocument;", "<init>", "(Lcom/disney/wdpro/photopasslib/cb/CBLalDAO;)V", "getDocument", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBLalDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBLinkPhotosDAO\n+ 2 CouchbaseExt.kt\ncom/disney/wdpro/photopasscommons/ext/cb/CouchbaseExtKt\n*L\n1#1,121:1\n18#2,4:122\n*S KotlinDebug\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBLinkPhotosDAO\n*L\n116#1:122,4\n*E\n"})
    public final class CBLinkPhotosDAO implements CBPhotoPassDocumentRepository<CBLinkPhotosScreenDocument> {
        public CBLinkPhotosDAO() {
        }

        @Nullable
        /* JADX INFO: renamed from: getDocument, reason: merged with bridge method [inline-methods] */
        public CBLinkPhotosScreenDocument m38getDocument() {
            w wVar = CBLalDAO.this.database;
            String docName = LalDocumentName.LINK_PHOTOS.getDocName();
            i iVar = CBLalDAO.this.photoPassChannel;
            g document = wVar.getDocument(wVar.getDocumentMetaId(docName, iVar), CBLinkPhotosScreenDocument.class, new a(CBLinkPhotosScreenDocument.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            return (CBLinkPhotosScreenDocument) CollectionsKt.firstOrNull(document);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBLalDAO$CBMemoryPreviewDAO;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBLalMemoryPreviewScreenDocument;", "<init>", "(Lcom/disney/wdpro/photopasslib/cb/CBLalDAO;)V", "getDocument", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBLalDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBMemoryPreviewDAO\n+ 2 CouchbaseExt.kt\ncom/disney/wdpro/photopasscommons/ext/cb/CouchbaseExtKt\n*L\n1#1,121:1\n18#2,4:122\n*S KotlinDebug\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBMemoryPreviewDAO\n*L\n106#1:122,4\n*E\n"})
    public final class CBMemoryPreviewDAO implements CBPhotoPassDocumentRepository<CBLalMemoryPreviewScreenDocument> {
        public CBMemoryPreviewDAO() {
        }

        @Nullable
        /* JADX INFO: renamed from: getDocument, reason: merged with bridge method [inline-methods] */
        public CBLalMemoryPreviewScreenDocument m39getDocument() {
            w wVar = CBLalDAO.this.database;
            String docName = LalDocumentName.MEMORY_PREVIEW.getDocName();
            i iVar = CBLalDAO.this.photoPassChannel;
            g document = wVar.getDocument(wVar.getDocumentMetaId(docName, iVar), CBLalMemoryPreviewScreenDocument.class, new a(CBLalMemoryPreviewScreenDocument.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            return (CBLalMemoryPreviewScreenDocument) CollectionsKt.firstOrNull(document);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBLalDAO$CBModalsDAO;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBLalModalsDocument;", "<init>", "(Lcom/disney/wdpro/photopasslib/cb/CBLalDAO;)V", "getDocument", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBLalDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBModalsDAO\n+ 2 CouchbaseExt.kt\ncom/disney/wdpro/photopasscommons/ext/cb/CouchbaseExtKt\n*L\n1#1,121:1\n18#2,4:122\n*S KotlinDebug\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBModalsDAO\n*L\n36#1:122,4\n*E\n"})
    public final class CBModalsDAO implements CBPhotoPassDocumentRepository<CBLalModalsDocument> {
        public CBModalsDAO() {
        }

        @Nullable
        /* JADX INFO: renamed from: getDocument, reason: merged with bridge method [inline-methods] */
        public CBLalModalsDocument m40getDocument() {
            w wVar = CBLalDAO.this.database;
            String docName = LalDocumentName.MODALS.getDocName();
            i iVar = CBLalDAO.this.photoPassChannel;
            g document = wVar.getDocument(wVar.getDocumentMetaId(docName, iVar), CBLalModalsDocument.class, new a(CBLalModalsDocument.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            return (CBLalModalsDocument) CollectionsKt.firstOrNull(document);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBLalDAO$CBPurchaseDAO;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBPurchaseScreenDocument;", "<init>", "(Lcom/disney/wdpro/photopasslib/cb/CBLalDAO;)V", "getDocument", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBLalDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBPurchaseDAO\n+ 2 CouchbaseExt.kt\ncom/disney/wdpro/photopasscommons/ext/cb/CouchbaseExtKt\n*L\n1#1,121:1\n18#2,4:122\n*S KotlinDebug\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBPurchaseDAO\n*L\n96#1:122,4\n*E\n"})
    public final class CBPurchaseDAO implements CBPhotoPassDocumentRepository<CBPurchaseScreenDocument> {
        public CBPurchaseDAO() {
        }

        @Nullable
        /* JADX INFO: renamed from: getDocument, reason: merged with bridge method [inline-methods] */
        public CBPurchaseScreenDocument m41getDocument() {
            w wVar = CBLalDAO.this.database;
            String docName = LalDocumentName.PURCHASE.getDocName();
            i iVar = CBLalDAO.this.photoPassChannel;
            g document = wVar.getDocument(wVar.getDocumentMetaId(docName, iVar), CBPurchaseScreenDocument.class, new a(CBPurchaseScreenDocument.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            return (CBPurchaseScreenDocument) CollectionsKt.firstOrNull(document);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopasslib/cb/CBLalDAO$CBShareLegacyDAO;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBLalShareLegacyDocument;", "<init>", "(Lcom/disney/wdpro/photopasslib/cb/CBLalDAO;)V", "getDocument", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBLalDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBShareLegacyDAO\n+ 2 CouchbaseExt.kt\ncom/disney/wdpro/photopasscommons/ext/cb/CouchbaseExtKt\n*L\n1#1,121:1\n18#2,4:122\n*S KotlinDebug\n*F\n+ 1 CBLalDAO.kt\ncom/disney/wdpro/photopasslib/cb/CBLalDAO$CBShareLegacyDAO\n*L\n76#1:122,4\n*E\n"})
    public final class CBShareLegacyDAO implements CBPhotoPassDocumentRepository<CBLalShareLegacyDocument> {
        public CBShareLegacyDAO() {
        }

        @Nullable
        /* JADX INFO: renamed from: getDocument, reason: merged with bridge method [inline-methods] */
        public CBLalShareLegacyDocument m42getDocument() {
            w wVar = CBLalDAO.this.database;
            String docName = LalDocumentName.SHARE_LEGACY.getDocName();
            i iVar = CBLalDAO.this.photoPassChannel;
            g document = wVar.getDocument(wVar.getDocumentMetaId(docName, iVar), CBLalShareLegacyDocument.class, new a(CBLalShareLegacyDocument.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            return (CBLalShareLegacyDocument) CollectionsKt.firstOrNull(document);
        }
    }

    @Inject
    public CBLalDAO(@NotNull w wVar, @NotNull i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "photoPassChannel");
        this.database = wVar;
        this.photoPassChannel = iVar;
    }
}
