package com.disney.wdpro.photopasslib.ui.linker;

import android.content.SharedPreferences;
import com.disney.wdpro.photopasslib.business.PhotoPassLinkManager;
import kotlin.coroutines.CoroutineContext;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class PhotoPassLinkViewModel_Factory implements e<PhotoPassLinkViewModel> {
    private final j<CoroutineContext> coroutineContextScopeProvider;
    private final j<PhotoPassLinkManager> linkManagerProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;

    private PhotoPassLinkViewModel_Factory(j<PhotoPassLinkManager> jVar, j<SharedPreferences> jVar2, j<CoroutineContext> jVar3) {
        this.linkManagerProvider = jVar;
        this.sharedPreferencesProvider = jVar2;
        this.coroutineContextScopeProvider = jVar3;
    }

    public static PhotoPassLinkViewModel_Factory create(j<PhotoPassLinkManager> jVar, j<SharedPreferences> jVar2, j<CoroutineContext> jVar3) {
        return new PhotoPassLinkViewModel_Factory(jVar, jVar2, jVar3);
    }

    public static PhotoPassLinkViewModel newInstance(PhotoPassLinkManager photoPassLinkManager, SharedPreferences sharedPreferences, CoroutineContext coroutineContext) {
        return new PhotoPassLinkViewModel(photoPassLinkManager, sharedPreferences, coroutineContext);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PhotoPassLinkViewModel m430get() {
        return newInstance((PhotoPassLinkManager) this.linkManagerProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get(), (CoroutineContext) this.coroutineContextScopeProvider.get());
    }
}
