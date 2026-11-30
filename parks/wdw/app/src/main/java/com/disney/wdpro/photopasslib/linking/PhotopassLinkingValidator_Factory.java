package com.disney.wdpro.photopasslib.linking;

import com.disney.wdpro.photopasslib.PhotoPassConfig;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes23.dex */
public final class PhotopassLinkingValidator_Factory implements e<PhotopassLinkingValidator> {
    private final j<PhotoPassConfig> photoPassConfigProvider;
    private final j<PhotopassAccountValidator> photopassAccountValidatorProvider;

    private PhotopassLinkingValidator_Factory(j<PhotoPassConfig> jVar, j<PhotopassAccountValidator> jVar2) {
        this.photoPassConfigProvider = jVar;
        this.photopassAccountValidatorProvider = jVar2;
    }

    public static PhotopassLinkingValidator_Factory create(j<PhotoPassConfig> jVar, j<PhotopassAccountValidator> jVar2) {
        return new PhotopassLinkingValidator_Factory(jVar, jVar2);
    }

    public static PhotopassLinkingValidator newInstance(PhotoPassConfig photoPassConfig, PhotopassAccountValidator photopassAccountValidator) {
        return new PhotopassLinkingValidator(photoPassConfig, photopassAccountValidator);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotopassLinkingValidator m403get() {
        return newInstance((PhotoPassConfig) this.photoPassConfigProvider.get(), (PhotopassAccountValidator) this.photopassAccountValidatorProvider.get());
    }
}
