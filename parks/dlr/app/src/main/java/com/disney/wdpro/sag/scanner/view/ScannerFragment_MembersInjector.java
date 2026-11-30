package com.disney.wdpro.sag.scanner.view;

import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.base.ScanAndGoBaseFragment_MembersInjector;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.datasource.database.ScanAndGoRepository;
import com.disney.wdpro.sag.scanner.camera.CameraManager;
import com.disney.wdpro.sag.util.crash_helper.ScanAndGoCrashHelper;
import com.disney.wdpro.service.model.ProfileEnvironment;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public final class ScannerFragment_MembersInjector implements sk0.b<ScannerFragment> {
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<CameraManager> cameraManagerProvider;
    private final tk0.j<ScanAndGoCopyProvider> copyProvider;
    private final tk0.j<ScanAndGoCrashHelper> crashHelperProvider;
    private final tk0.j<IdentityManager> identityManagerProvider;
    private final tk0.j<ScannerListener> listenerProvider;
    private final tk0.j<ProfileEnvironment> profileEnvironmentProvider;
    private final tk0.j<ScanAndGoRepository> repositoryProvider;
    private final tk0.j<ScanAndGoSession> sessionProvider;
    private final tk0.j<com.disney.wdpro.fnb.commons.k<ScannerViewModel>> viewModelFactoryProvider;

    private ScannerFragment_MembersInjector(tk0.j<IdentityManager> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<ProfileEnvironment> jVar3, tk0.j<ScanAndGoSession> jVar4, tk0.j<CameraManager> jVar5, tk0.j<ScannerListener> jVar6, tk0.j<com.disney.wdpro.fnb.commons.k<ScannerViewModel>> jVar7, tk0.j<ScanAndGoCrashHelper> jVar8, tk0.j<ScanAndGoRepository> jVar9, tk0.j<ScanAndGoCopyProvider> jVar10) {
        this.identityManagerProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.profileEnvironmentProvider = jVar3;
        this.sessionProvider = jVar4;
        this.cameraManagerProvider = jVar5;
        this.listenerProvider = jVar6;
        this.viewModelFactoryProvider = jVar7;
        this.crashHelperProvider = jVar8;
        this.repositoryProvider = jVar9;
        this.copyProvider = jVar10;
    }

    public static sk0.b<ScannerFragment> create(tk0.j<IdentityManager> jVar, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar2, tk0.j<ProfileEnvironment> jVar3, tk0.j<ScanAndGoSession> jVar4, tk0.j<CameraManager> jVar5, tk0.j<ScannerListener> jVar6, tk0.j<com.disney.wdpro.fnb.commons.k<ScannerViewModel>> jVar7, tk0.j<ScanAndGoCrashHelper> jVar8, tk0.j<ScanAndGoRepository> jVar9, tk0.j<ScanAndGoCopyProvider> jVar10) {
        return new ScannerFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectCameraManager(ScannerFragment scannerFragment, CameraManager cameraManager) {
        scannerFragment.cameraManager = cameraManager;
    }

    public static void injectCopyProvider(ScannerFragment scannerFragment, ScanAndGoCopyProvider scanAndGoCopyProvider) {
        scannerFragment.copyProvider = scanAndGoCopyProvider;
    }

    public static void injectCrashHelper(ScannerFragment scannerFragment, ScanAndGoCrashHelper scanAndGoCrashHelper) {
        scannerFragment.crashHelper = scanAndGoCrashHelper;
    }

    public static void injectListener(ScannerFragment scannerFragment, ScannerListener scannerListener) {
        scannerFragment.listener = scannerListener;
    }

    public static void injectRepository(ScannerFragment scannerFragment, ScanAndGoRepository scanAndGoRepository) {
        scannerFragment.repository = scanAndGoRepository;
    }

    public static void injectViewModelFactory(ScannerFragment scannerFragment, com.disney.wdpro.fnb.commons.k<ScannerViewModel> kVar) {
        scannerFragment.viewModelFactory = kVar;
    }

    public void injectMembers(ScannerFragment scannerFragment) {
        ScanAndGoBaseFragment_MembersInjector.injectIdentityManager(scannerFragment, (IdentityManager) this.identityManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectAuthenticationManager(scannerFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectProfileEnvironment(scannerFragment, (ProfileEnvironment) this.profileEnvironmentProvider.get());
        ScanAndGoBaseFragment_MembersInjector.injectSession(scannerFragment, (ScanAndGoSession) this.sessionProvider.get());
        injectCameraManager(scannerFragment, (CameraManager) this.cameraManagerProvider.get());
        injectListener(scannerFragment, (ScannerListener) this.listenerProvider.get());
        injectViewModelFactory(scannerFragment, (com.disney.wdpro.fnb.commons.k) this.viewModelFactoryProvider.get());
        injectCrashHelper(scannerFragment, (ScanAndGoCrashHelper) this.crashHelperProvider.get());
        injectRepository(scannerFragment, (ScanAndGoRepository) this.repositoryProvider.get());
        injectCopyProvider(scannerFragment, (ScanAndGoCopyProvider) this.copyProvider.get());
    }
}
