package com.disney.wdpro.photopass_plus.di;

import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.dto.CBPhotopassProductsScreen;
import com.disney.wdpro.photopass_plus.cb.CBPhotopassCommerceDAO;
import com.disney.wdpro.photopass_plus.cb.CBPhotopassCommerceDAO.CBPhotopassProductsScreenRepository;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/photopass_plus/di/PhotoPassCommerceLibraryDaggerModule;", "", "<init>", "()V", "Lcom/disney/wdpro/dash/couchbase/w;", "finderDB", "Lcom/disney/wdpro/photopass_plus/cb/CBPhotopassCommerceDAO;", "providePhotoPassCommerceDAO", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/photopass_plus/cb/CBPhotopassCommerceDAO;", "cbPhotopassCommerceDAO", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBPhotopassProductsScreen;", "providePhotoPassCommerceRepository", "(Lcom/disney/wdpro/photopass_plus/cb/CBPhotopassCommerceDAO;)Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "photopass-plus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassCommerceLibraryDaggerModule {
    @Singleton
    @NotNull
    public CBPhotopassCommerceDAO providePhotoPassCommerceDAO(@Named("finderDB") @NotNull w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        i iVarF = finderDB.F(i.a.PHOTOPASS);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new CBPhotopassCommerceDAO(finderDB, iVarF);
    }

    @Singleton
    @NotNull
    public CBPhotoPassDocumentRepository<CBPhotopassProductsScreen> providePhotoPassCommerceRepository(@NotNull CBPhotopassCommerceDAO cbPhotopassCommerceDAO) {
        Intrinsics.checkNotNullParameter(cbPhotopassCommerceDAO, "cbPhotopassCommerceDAO");
        return cbPhotopassCommerceDAO.new CBPhotopassProductsScreenRepository();
    }
}
