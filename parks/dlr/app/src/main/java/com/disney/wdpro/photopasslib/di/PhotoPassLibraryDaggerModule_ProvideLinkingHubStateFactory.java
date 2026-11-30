package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.ui.linker.LinkingHubTabsState;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLibraryDaggerModule_ProvideLinkingHubStateFactory implements e<LinkingHubTabsState> {
    private final PhotoPassLibraryDaggerModule module;

    private PhotoPassLibraryDaggerModule_ProvideLinkingHubStateFactory(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        this.module = photoPassLibraryDaggerModule;
    }

    public static PhotoPassLibraryDaggerModule_ProvideLinkingHubStateFactory create(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        return new PhotoPassLibraryDaggerModule_ProvideLinkingHubStateFactory(photoPassLibraryDaggerModule);
    }

    public static LinkingHubTabsState provideLinkingHubState(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule) {
        return (LinkingHubTabsState) i.e(photoPassLibraryDaggerModule.provideLinkingHubState());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public LinkingHubTabsState m160get() {
        return provideLinkingHubState(this.module);
    }
}
