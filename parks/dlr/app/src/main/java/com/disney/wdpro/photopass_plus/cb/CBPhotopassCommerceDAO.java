package com.disney.wdpro.photopass_plus.cb;

import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.cb.photopass.PhotopassDocumentName;
import com.disney.wdpro.photopass.services.dto.CBPhotopassProductsScreen;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o40.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopass_plus/cb/CBPhotopassCommerceDAO;", "", "Lcom/disney/wdpro/dash/couchbase/w;", "database", "Lcom/disney/wdpro/dash/couchbase/i;", "photoPassChannel", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;)V", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "CBPhotopassProductsScreenRepository", "photopass-plus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CBPhotopassCommerceDAO {

    @NotNull
    private final w database;

    @NotNull
    private final i photoPassChannel;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/photopass_plus/cb/CBPhotopassCommerceDAO$CBPhotopassProductsScreenRepository;", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBPhotopassProductsScreen;", "<init>", "(Lcom/disney/wdpro/photopass_plus/cb/CBPhotopassCommerceDAO;)V", "getDocument", "photopass-plus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCBPhotopassCommerceDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBPhotopassCommerceDAO.kt\ncom/disney/wdpro/photopass_plus/cb/CBPhotopassCommerceDAO$CBPhotopassProductsScreenRepository\n+ 2 CouchbaseExt.kt\ncom/disney/wdpro/photopasscommons/ext/cb/CouchbaseExtKt\n*L\n1#1,32:1\n18#2,4:33\n*S KotlinDebug\n*F\n+ 1 CBPhotopassCommerceDAO.kt\ncom/disney/wdpro/photopass_plus/cb/CBPhotopassCommerceDAO$CBPhotopassProductsScreenRepository\n*L\n27#1:33,4\n*E\n"})
    public final class CBPhotopassProductsScreenRepository implements CBPhotoPassDocumentRepository<CBPhotopassProductsScreen> {
        public CBPhotopassProductsScreenRepository() {
        }

        @Nullable
        /* JADX INFO: renamed from: getDocument, reason: merged with bridge method [inline-methods] */
        public CBPhotopassProductsScreen m29getDocument() {
            w wVar = CBPhotopassCommerceDAO.this.database;
            String docName = PhotopassDocumentName.PRODUCTS_SCREEN.getDocName();
            i iVar = CBPhotopassCommerceDAO.this.photoPassChannel;
            g document = wVar.getDocument(wVar.getDocumentMetaId(docName, iVar), CBPhotopassProductsScreen.class, new a(CBPhotopassProductsScreen.class));
            Intrinsics.checkNotNullExpressionValue(document, "getDocument(...)");
            return (CBPhotopassProductsScreen) CollectionsKt.firstOrNull(document);
        }
    }

    @Inject
    public CBPhotopassCommerceDAO(@NotNull w wVar, @NotNull i iVar) {
        Intrinsics.checkNotNullParameter(wVar, "database");
        Intrinsics.checkNotNullParameter(iVar, "photoPassChannel");
        this.database = wVar;
        this.photoPassChannel = iVar;
    }
}
