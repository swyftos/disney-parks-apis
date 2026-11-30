package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.extension.manager.ExtensionManager;
import com.disney.wdpro.photopasslib.extension.manager.ExtensionManagerImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvidesExtensionManagerFactory implements e<ExtensionManager> {
    private final j<ExtensionManagerImpl> extensionManagerProvider;
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvidesExtensionManagerFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ExtensionManagerImpl> jVar) {
        this.module = photoPassLibraryDaggerModule;
        this.extensionManagerProvider = jVar;
    }

    public static PhotoPassLibraryDaggerModule_ProvidesExtensionManagerFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, j<ExtensionManagerImpl> jVar) {
        return new PhotoPassLibraryDaggerModule_ProvidesExtensionManagerFactory(photoPassLibraryDaggerModule, jVar);
    }

    public static ExtensionManager providesExtensionManager(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, ExtensionManagerImpl extensionManagerImpl) {
        return (ExtensionManager) i.e(photoPassLibraryDaggerModule.providesExtensionManager(extensionManagerImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ExtensionManager m194get() {
        return providesExtensionManager(this.module, (ExtensionManagerImpl) this.extensionManagerProvider.get());
    }
}
