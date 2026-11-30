package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel;

import android.content.SharedPreferences;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.dto.CBCameraScreenDocument;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ARPlusLocationServicesManager;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.ARPlusUnlockLensManager;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.ARPlusLensInfoManager;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidator;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidator;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository.FileManager;
import kotlin.coroutines.CoroutineContext;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public final class ARPlusLensViewModel_Factory implements tk0.e<ARPlusLensViewModel> {
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<ARPlusLocationServicesManager> arPlusLocationServicesManagerProvider;
    private final j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> cbCameraScreenProvider;
    private final j<CoroutineContext> coroutineContextProvider;
    private final j<FileManager> fileManagerProvider;
    private final j<ARPlusLensInfoManager> infoLensManagerProvider;
    private final j<LensValidator> lensValidatorProvider;
    private final j<PhotoPassSecretConfig> photoPassSecretConfigProvider;
    private final j<PhotoPassServicesConfig> photoPassServicesConfigProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<SharedPreferences> sharedPreferencesProvider;
    private final j<ARPlusUnlockLensManager> unlockLensManagerProvider;
    private final j<UserInteractor> userInteractorProvider;
    private final j<UserValidator> userValidatorProvider;

    private ARPlusLensViewModel_Factory(j<FileManager> jVar, j<CoroutineContext> jVar2, j<ARPlusLensInfoManager> jVar3, j<ARPlusLocationServicesManager> jVar4, j<PhotoPassSecretConfig> jVar5, j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> jVar6, j<SharedPreferences> jVar7, j<PhotoPassServicesConfig> jVar8, j<LensValidator> jVar9, j<UserInteractor> jVar10, j<UserValidator> jVar11, j<ARPlusUnlockLensManager> jVar12, j<RemoteConfiguration> jVar13, j<com.disney.wdpro.commons.utils.a> jVar14) {
        this.fileManagerProvider = jVar;
        this.coroutineContextProvider = jVar2;
        this.infoLensManagerProvider = jVar3;
        this.arPlusLocationServicesManagerProvider = jVar4;
        this.photoPassSecretConfigProvider = jVar5;
        this.cbCameraScreenProvider = jVar6;
        this.sharedPreferencesProvider = jVar7;
        this.photoPassServicesConfigProvider = jVar8;
        this.lensValidatorProvider = jVar9;
        this.userInteractorProvider = jVar10;
        this.userValidatorProvider = jVar11;
        this.unlockLensManagerProvider = jVar12;
        this.remoteConfigurationProvider = jVar13;
        this.appVersionUtilsProvider = jVar14;
    }

    public static ARPlusLensViewModel_Factory create(j<FileManager> jVar, j<CoroutineContext> jVar2, j<ARPlusLensInfoManager> jVar3, j<ARPlusLocationServicesManager> jVar4, j<PhotoPassSecretConfig> jVar5, j<CBPhotoPassDocumentRepository<CBCameraScreenDocument>> jVar6, j<SharedPreferences> jVar7, j<PhotoPassServicesConfig> jVar8, j<LensValidator> jVar9, j<UserInteractor> jVar10, j<UserValidator> jVar11, j<ARPlusUnlockLensManager> jVar12, j<RemoteConfiguration> jVar13, j<com.disney.wdpro.commons.utils.a> jVar14) {
        return new ARPlusLensViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static ARPlusLensViewModel newInstance(FileManager fileManager, CoroutineContext coroutineContext, ARPlusLensInfoManager aRPlusLensInfoManager, ARPlusLocationServicesManager aRPlusLocationServicesManager, PhotoPassSecretConfig photoPassSecretConfig, CBPhotoPassDocumentRepository<CBCameraScreenDocument> cBPhotoPassDocumentRepository, SharedPreferences sharedPreferences, PhotoPassServicesConfig photoPassServicesConfig, LensValidator lensValidator, UserInteractor userInteractor, UserValidator userValidator, ARPlusUnlockLensManager aRPlusUnlockLensManager, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar) {
        return new ARPlusLensViewModel(fileManager, coroutineContext, aRPlusLensInfoManager, aRPlusLocationServicesManager, photoPassSecretConfig, cBPhotoPassDocumentRepository, sharedPreferences, photoPassServicesConfig, lensValidator, userInteractor, userValidator, aRPlusUnlockLensManager, remoteConfiguration, aVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ARPlusLensViewModel m25get() {
        return newInstance((FileManager) this.fileManagerProvider.get(), (CoroutineContext) this.coroutineContextProvider.get(), (ARPlusLensInfoManager) this.infoLensManagerProvider.get(), (ARPlusLocationServicesManager) this.arPlusLocationServicesManagerProvider.get(), (PhotoPassSecretConfig) this.photoPassSecretConfigProvider.get(), (CBPhotoPassDocumentRepository) this.cbCameraScreenProvider.get(), (SharedPreferences) this.sharedPreferencesProvider.get(), (PhotoPassServicesConfig) this.photoPassServicesConfigProvider.get(), (LensValidator) this.lensValidatorProvider.get(), (UserInteractor) this.userInteractorProvider.get(), (UserValidator) this.userValidatorProvider.get(), (ARPlusUnlockLensManager) this.unlockLensManagerProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
