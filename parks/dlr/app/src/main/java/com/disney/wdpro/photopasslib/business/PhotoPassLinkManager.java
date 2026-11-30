package com.disney.wdpro.photopasslib.business;

import android.graphics.Bitmap;
import com.disney.wdpro.photopass.services.dto.AssociationRequestDTO;
import com.disney.wdpro.photopass.services.model.Association;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.domain.PhotoPassQR;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopasslib/business/PhotoPassLinkManager;", "", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopasslib/domain/PhotoPassQR;", "fetchPhotoPassQRCode", "()Lcom/disney/wdpro/photopasscommons/ext/m;", "", "userPhotoPassId", "Landroid/graphics/Bitmap;", "generateQRBitmap", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "Lcom/disney/wdpro/photopass/services/dto/AssociationRequestDTO;", "photoPassIds", "Lcom/disney/wdpro/photopass/services/model/Association;", "associatePhotoPassId", "(Lcom/disney/wdpro/photopass/services/dto/AssociationRequestDTO;)Lcom/disney/wdpro/photopasscommons/ext/m;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface PhotoPassLinkManager {
    @NotNull
    m<Association> associatePhotoPassId(@NotNull AssociationRequestDTO photoPassIds);

    @NotNull
    m<PhotoPassQR> fetchPhotoPassQRCode();

    @Nullable
    Bitmap generateQRBitmap(@NotNull String userPhotoPassId);
}
