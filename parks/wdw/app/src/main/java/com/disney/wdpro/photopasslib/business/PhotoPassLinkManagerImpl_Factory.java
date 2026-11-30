package com.disney.wdpro.photopasslib.business;

import android.content.Context;
import com.disney.wdpro.photopass.services.apiclient.AssociationApiClient;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotoPassLinkManagerImpl_Factory implements e<PhotoPassLinkManagerImpl> {
    private final j<AssociationApiClient> associationApiClientProvider;
    private final j<Context> contextProvider;
    private final j<QRCodeGenerator> qrCodeGeneratorProvider;

    private PhotoPassLinkManagerImpl_Factory(j<AssociationApiClient> jVar, j<Context> jVar2, j<QRCodeGenerator> jVar3) {
        this.associationApiClientProvider = jVar;
        this.contextProvider = jVar2;
        this.qrCodeGeneratorProvider = jVar3;
    }

    public static PhotoPassLinkManagerImpl_Factory create(j<AssociationApiClient> jVar, j<Context> jVar2, j<QRCodeGenerator> jVar3) {
        return new PhotoPassLinkManagerImpl_Factory(jVar, jVar2, jVar3);
    }

    public static PhotoPassLinkManagerImpl newInstance(AssociationApiClient associationApiClient, Context context, QRCodeGenerator qRCodeGenerator) {
        return new PhotoPassLinkManagerImpl(associationApiClient, context, qRCodeGenerator);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassLinkManagerImpl m27get() {
        return newInstance((AssociationApiClient) this.associationApiClientProvider.get(), (Context) this.contextProvider.get(), (QRCodeGenerator) this.qrCodeGeneratorProvider.get());
    }
}
