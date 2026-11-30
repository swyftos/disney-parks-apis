package com.disney.wdpro.photopasslib.business;

import android.content.Context;
import android.graphics.Bitmap;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.photopass.services.apiclient.AssociationApiClient;
import com.disney.wdpro.photopass.services.dto.AssociationRequestDTO;
import com.disney.wdpro.photopass.services.model.Association;
import com.disney.wdpro.photopass.services.model.MediaLink;
import com.disney.wdpro.photopasscommons.ext.m;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.domain.PhotoPassQR;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import java.io.IOException;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u000f2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/photopasslib/business/PhotoPassLinkManagerImpl;", "Lcom/disney/wdpro/photopasslib/business/PhotoPassLinkManager;", "Lcom/disney/wdpro/photopass/services/apiclient/AssociationApiClient;", "associationApiClient", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/photopasslib/business/QRCodeGenerator;", "qrCodeGenerator", "<init>", "(Lcom/disney/wdpro/photopass/services/apiclient/AssociationApiClient;Landroid/content/Context;Lcom/disney/wdpro/photopasslib/business/QRCodeGenerator;)V", "Ljava/io/IOException;", "exception", "", "getCustomErrorMessage", "(Ljava/io/IOException;)Ljava/lang/String;", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopasslib/domain/PhotoPassQR;", "fetchPhotoPassQRCode", "()Lcom/disney/wdpro/photopasscommons/ext/m;", "userPhotoPassId", "Landroid/graphics/Bitmap;", "generateQRBitmap", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "Lcom/disney/wdpro/photopass/services/dto/AssociationRequestDTO;", "photoPassIds", "Lcom/disney/wdpro/photopass/services/model/Association;", "associatePhotoPassId", "(Lcom/disney/wdpro/photopass/services/dto/AssociationRequestDTO;)Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/apiclient/AssociationApiClient;", "Landroid/content/Context;", "Lcom/disney/wdpro/photopasslib/business/QRCodeGenerator;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassLinkManagerImpl implements PhotoPassLinkManager {
    public static final int $stable = 8;

    @NotNull
    private final AssociationApiClient associationApiClient;

    @NotNull
    private final Context context;

    @NotNull
    private final QRCodeGenerator qrCodeGenerator;

    @Inject
    public PhotoPassLinkManagerImpl(@NotNull AssociationApiClient associationApiClient, @NotNull Context context, @NotNull QRCodeGenerator qRCodeGenerator) {
        Intrinsics.checkNotNullParameter(associationApiClient, "associationApiClient");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(qRCodeGenerator, "qrCodeGenerator");
        this.associationApiClient = associationApiClient;
        this.context = context;
        this.qrCodeGenerator = qRCodeGenerator;
    }

    private final String getCustomErrorMessage(IOException exception) {
        String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getString(R.string.photo_id_link_failed_message));
        if (exception instanceof j0) {
            int statusCode = ((j0) exception).getStatusCode();
            if (statusCode == 409) {
                return PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getString(R.string.pp_link_conflict_code));
            }
            if (statusCode == 417) {
                return PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getString(R.string.pp_link_duplicate_code));
            }
            if (statusCode == 423) {
                String str = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getString(R.string.pp_link_card_already_linked_to_different_swid)), Arrays.copyOf(new Object[]{PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getString(R.string.pp_link_error_please_call))}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            switch (statusCode) {
                case 412:
                    return PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getString(R.string.pp_link_invalid_code));
                case 413:
                    String str2 = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getString(R.string.pp_link_card_not_scanned)), Arrays.copyOf(new Object[]{PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getString(R.string.pp_link_error_please_call_or_purchase))}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    return str2;
                case 414:
                    String str3 = String.format(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getString(R.string.pp_link_card_cancelled)), Arrays.copyOf(new Object[]{PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(this.context.getString(R.string.pp_link_error_please_call_or_purchase))}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    return str3;
            }
        }
        return strAsPhotoPassGlueText;
    }

    @Override // com.disney.wdpro.photopasslib.business.PhotoPassLinkManager
    @NotNull
    public m<Association> associatePhotoPassId(@NotNull AssociationRequestDTO photoPassIds) {
        Intrinsics.checkNotNullParameter(photoPassIds, "photoPassIds");
        try {
            return new m.c(this.associationApiClient.associatePhotoPassId(photoPassIds));
        } catch (IOException e) {
            return new m.a((Object) null, new Throwable(getCustomErrorMessage(e)), 1, (DefaultConstructorMarker) null);
        }
    }

    @Override // com.disney.wdpro.photopasslib.business.PhotoPassLinkManager
    @NotNull
    public m<PhotoPassQR> fetchPhotoPassQRCode() {
        try {
            MediaLink mediaLinkGeneratePhotoPassQRCode = this.associationApiClient.generatePhotoPassQRCode();
            Intrinsics.checkNotNullExpressionValue(mediaLinkGeneratePhotoPassQRCode, "generatePhotoPassQRCode(...)");
            String value = mediaLinkGeneratePhotoPassQRCode.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            String value2 = mediaLinkGeneratePhotoPassQRCode.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            return new m.c(new PhotoPassQR(value, generateQRBitmap(value2)));
        } catch (Throwable th) {
            return new m.a((Object) null, th, 1, (DefaultConstructorMarker) null);
        }
    }

    @Override // com.disney.wdpro.photopasslib.business.PhotoPassLinkManager
    @Nullable
    public Bitmap generateQRBitmap(@NotNull String userPhotoPassId) {
        Intrinsics.checkNotNullParameter(userPhotoPassId, "userPhotoPassId");
        return QRCodeGenerator.generateBitmap$default(this.qrCodeGenerator, userPhotoPassId, 320, 320, 0, 0, 24, null);
    }
}
