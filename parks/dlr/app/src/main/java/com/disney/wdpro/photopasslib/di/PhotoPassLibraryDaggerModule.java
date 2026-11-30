package com.disney.wdpro.photopasslib.di;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.preference.PreferenceManager;
import androidx.lifecycle.r1;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.commons.deeplink.f0;
import com.disney.wdpro.commons.deeplink.r;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.httpclient.k0;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.photopass.services.apiclient.ArPlusConsentEntitlementApiClient;
import com.disney.wdpro.photopass.services.apiclient.ArPlusConsentEntitlementApiClientImpl;
import com.disney.wdpro.photopass.services.apiclient.AssociationApiClient;
import com.disney.wdpro.photopass.services.apiclient.AssociationApiClientImpl;
import com.disney.wdpro.photopass.services.apiclient.EZPrintsUrlApiClient;
import com.disney.wdpro.photopass.services.apiclient.EZPrintsUrlApiClientImpl;
import com.disney.wdpro.photopass.services.apiclient.EntitlementApiClient;
import com.disney.wdpro.photopass.services.apiclient.EntitlementApiClientImpl;
import com.disney.wdpro.photopass.services.apiclient.ExtensionApiClient;
import com.disney.wdpro.photopass.services.apiclient.ExtensionApiClientImpl;
import com.disney.wdpro.photopass.services.apiclient.GalleryApiClient;
import com.disney.wdpro.photopass.services.apiclient.GalleryApiClientImpl;
import com.disney.wdpro.photopass.services.apiclient.LexVASApiClient;
import com.disney.wdpro.photopass.services.apiclient.LexVASApiClientImpl;
import com.disney.wdpro.photopass.services.apiclient.PreviewWallApiClient;
import com.disney.wdpro.photopass.services.apiclient.PreviewWallApiClientImpl;
import com.disney.wdpro.photopass.services.apiclient.arplus.ARPlusBipaConsentApiClient;
import com.disney.wdpro.photopass.services.apiclient.arplus.ARPlusBipaConsentApiClientImpl;
import com.disney.wdpro.photopass.services.cb.CBPhotoPassDocumentRepository;
import com.disney.wdpro.photopass.services.configuration.PhotoPassEnvironment;
import com.disney.wdpro.photopass.services.configuration.PhotoPassPark;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassURLProvider;
import com.disney.wdpro.photopass.services.dto.CBActivationDocument;
import com.disney.wdpro.photopass.services.dto.CBCameraScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBConsentScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBExpirationExtensionScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBGalleryScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBGateInfoScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBInfoScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBLalMemoryPreviewScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBLalModalsDocument;
import com.disney.wdpro.photopass.services.dto.CBLalShareLegacyDocument;
import com.disney.wdpro.photopass.services.dto.CBLinkPhotosScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBPhotopassGalleryScreenDocument;
import com.disney.wdpro.photopass.services.dto.CBPurchaseScreenDocument;
import com.disney.wdpro.photopass.services.dto.arplus.CBARPlusConsentScreenDocument;
import com.disney.wdpro.photopasslib.PhotoPassConfig;
import com.disney.wdpro.photopasslib.PurchaseViewModel;
import com.disney.wdpro.photopasslib.activation.manager.EntitlementManager;
import com.disney.wdpro.photopasslib.activation.manager.EntitlementManagerImpl;
import com.disney.wdpro.photopasslib.activation.ui.ActivationViewModel;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository.ARPlusBipaConsentManager;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository.ARPlusBipaConsentManagerImpl;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository.DPLBipaConsentEligibilityManager;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.data.repository.DPLBipaConsentEligibilityManagerImpl;
import com.disney.wdpro.photopasslib.ar_plus.consent.presentation.viewmodel.ARPlusConsentViewModel;
import com.disney.wdpro.photopasslib.ar_plus.entitlement.presentation.viewmodel.ARPlusEntitlementGatingViewModel;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensActivity;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensViewModel;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.ARDataCacheManager;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.ARDataCacheManagerImpl;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.ARPlusUnlockLensManager;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.ARPlusLensInfoManager;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.ARPlusLensInfoManagerImpl;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidator;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LocationInteractor;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LocationInteractorImpl;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractor;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserInteractorImpl;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidator;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidatorImpl;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusCameraScreenViewType;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensPreviewViewModel;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel;
import com.disney.wdpro.photopasslib.business.PhotoPassLinkManager;
import com.disney.wdpro.photopasslib.business.PhotoPassLinkManagerImpl;
import com.disney.wdpro.photopasslib.business.QRCodeGenerator;
import com.disney.wdpro.photopasslib.business.QRCodeGeneratorImpl;
import com.disney.wdpro.photopasslib.cb.CBARPlusDAO;
import com.disney.wdpro.photopasslib.cb.CBARPlusDAO.CBARPlusCameraDAO;
import com.disney.wdpro.photopasslib.cb.CBARPlusDAO.CBARPlusConsentDAO;
import com.disney.wdpro.photopasslib.cb.CBExpirationExtensionDAO;
import com.disney.wdpro.photopasslib.cb.CBExpirationExtensionDAO.CBExpirationScreenDAO;
import com.disney.wdpro.photopasslib.cb.CBLalDAO;
import com.disney.wdpro.photopasslib.cb.CBLalDAO.CBConsentDAO;
import com.disney.wdpro.photopasslib.cb.CBLalDAO.CBGalleryDAO;
import com.disney.wdpro.photopasslib.cb.CBLalDAO.CBGateScreenDAO;
import com.disney.wdpro.photopasslib.cb.CBLalDAO.CBInfoScreenDAO;
import com.disney.wdpro.photopasslib.cb.CBLalDAO.CBLinkPhotosDAO;
import com.disney.wdpro.photopasslib.cb.CBLalDAO.CBMemoryPreviewDAO;
import com.disney.wdpro.photopasslib.cb.CBLalDAO.CBModalsDAO;
import com.disney.wdpro.photopasslib.cb.CBLalDAO.CBPurchaseDAO;
import com.disney.wdpro.photopasslib.cb.CBLalDAO.CBShareLegacyDAO;
import com.disney.wdpro.photopasslib.cb.CBPhotopassDAO;
import com.disney.wdpro.photopasslib.cb.CBPhotopassDAO.CBActivation;
import com.disney.wdpro.photopasslib.cb.CBPhotopassDAO.CBGalleryMissingScreen;
import com.disney.wdpro.photopasslib.config.PhotoPassSecretConfig;
import com.disney.wdpro.photopasslib.download.image.ImageDownloadManager;
import com.disney.wdpro.photopasslib.download.image.ImageDownloadManagerImpl;
import com.disney.wdpro.photopasslib.extension.manager.ExtensionManager;
import com.disney.wdpro.photopasslib.extension.manager.ExtensionManagerImpl;
import com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity;
import com.disney.wdpro.photopasslib.extension.ui.ExtensionViewModel;
import com.disney.wdpro.photopasslib.ezprint.manager.EZPrintsUrlManager;
import com.disney.wdpro.photopasslib.ezprint.manager.EZPrintsUrlManagerImpl;
import com.disney.wdpro.photopasslib.ezprint.ui.EZPrintsUrlViewModel;
import com.disney.wdpro.photopasslib.ezprint.ui.EzPrintActivity;
import com.disney.wdpro.photopasslib.gallery.business.PhotoPassGalleryInAppFiltering;
import com.disney.wdpro.photopasslib.gallery.detail.ui.DetailActivityViewModel;
import com.disney.wdpro.photopasslib.gallery.detail.ui.DetailFragmentViewModel;
import com.disney.wdpro.photopasslib.gallery.detail.ui.manager.PhotoPassServicesAnalyticsManager;
import com.disney.wdpro.photopasslib.gallery.detail.ui.manager.PhotoPassServicesAnalyticsManagerImpl;
import com.disney.wdpro.photopasslib.gallery.manager.GalleryManager;
import com.disney.wdpro.photopasslib.gallery.manager.GalleryManagerImpl;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryActivity;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryDataHolder;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryViewModel;
import com.disney.wdpro.photopasslib.gallery.ui.missingphotos.PhotoPassMissingPhotosHelpActivity;
import com.disney.wdpro.photopasslib.gallery.ui.missingphotos.PhotoPassMissingPhotosHelpViewModel;
import com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository.FileManager;
import com.disney.wdpro.photopasslib.lal.lens.presentation.data.repository.FileManagerImpl;
import com.disney.wdpro.photopasslib.linking.PhotopassLinkingValidator;
import com.disney.wdpro.photopasslib.repository.LexVASManager;
import com.disney.wdpro.photopasslib.repository.LexVASManagerImpl;
import com.disney.wdpro.photopasslib.ui.activities.PhotoPassLinkingHubActivity;
import com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManager;
import com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManagerImpl;
import com.disney.wdpro.photopasslib.ui.linker.LinkingHubTabType;
import com.disney.wdpro.photopasslib.ui.linker.LinkingHubTabsState;
import com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkViewModel;
import com.disney.wdpro.photopasslib.ui.playback.PlayerViewModel;
import com.disney.wdpro.photopasslib.ui.util.LoadingViewConfigBuilder;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallActivity;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorViewModel;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallViewModel;
import com.disney.wdpro.photopasslib.vpw.manager.AttractionPreviewWallManager;
import com.disney.wdpro.photopasslib.vpw.manager.AttractionPreviewWallManagerImpl;
import com.google.gson.Gson;
import com.google.zxing.p;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000Ê\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\fJ9\u0010\u0017\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\fJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\fJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\b \u0010!J\u001f\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0007¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020+2\u0006\u0010#\u001a\u00020\"2\u0006\u0010*\u001a\u00020)H\u0007¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020.2\u0006\u0010*\u001a\u00020)H\u0007¢\u0006\u0004\b/\u00100J\u000f\u00102\u001a\u000201H\u0007¢\u0006\u0004\b2\u00103J\u0017\u00107\u001a\u0002062\u0006\u00105\u001a\u000204H\u0007¢\u0006\u0004\b7\u00108J\u001f\u0010<\u001a\u00020;2\u0006\u0010#\u001a\u00020\"2\u0006\u0010:\u001a\u000209H\u0007¢\u0006\u0004\b<\u0010=J\u001f\u0010A\u001a\u00020@2\u0006\u0010#\u001a\u00020\"2\u0006\u0010?\u001a\u00020>H\u0007¢\u0006\u0004\bA\u0010BJ\u0017\u0010F\u001a\u00020E2\u0006\u0010D\u001a\u00020CH\u0007¢\u0006\u0004\bF\u0010GJ\u001f\u0010K\u001a\u00020J2\u0006\u0010#\u001a\u00020\"2\u0006\u0010I\u001a\u00020HH\u0007¢\u0006\u0004\bK\u0010LJ\u0019\u0010P\u001a\u00020O2\b\b\u0001\u0010N\u001a\u00020MH\u0007¢\u0006\u0004\bP\u0010QJ\u0019\u0010S\u001a\u00020R2\b\b\u0001\u0010N\u001a\u00020MH\u0007¢\u0006\u0004\bS\u0010TJ\u0019\u0010V\u001a\u00020U2\b\b\u0001\u0010N\u001a\u00020MH\u0007¢\u0006\u0004\bV\u0010WJ\u0019\u0010Y\u001a\u00020X2\b\b\u0001\u0010N\u001a\u00020MH\u0007¢\u0006\u0004\bY\u0010ZJ\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020]0\\2\u0006\u0010[\u001a\u00020OH\u0007¢\u0006\u0004\b^\u0010_J\u001d\u0010a\u001a\b\u0012\u0004\u0012\u00020`0\\2\u0006\u0010[\u001a\u00020OH\u0007¢\u0006\u0004\ba\u0010_J\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020b0\\2\u0006\u0010[\u001a\u00020OH\u0007¢\u0006\u0004\bc\u0010_J\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020d0\\2\u0006\u0010[\u001a\u00020OH\u0007¢\u0006\u0004\be\u0010_J\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00020g0\\2\u0006\u0010f\u001a\u00020RH\u0007¢\u0006\u0004\bh\u0010iJ\u001d\u0010k\u001a\b\u0012\u0004\u0012\u00020j0\\2\u0006\u0010[\u001a\u00020OH\u0007¢\u0006\u0004\bk\u0010_J\u001d\u0010m\u001a\b\u0012\u0004\u0012\u00020l0\\2\u0006\u0010[\u001a\u00020OH\u0007¢\u0006\u0004\bm\u0010_J\u001d\u0010o\u001a\b\u0012\u0004\u0012\u00020n0\\2\u0006\u0010[\u001a\u00020OH\u0007¢\u0006\u0004\bo\u0010_J\u001d\u0010q\u001a\b\u0012\u0004\u0012\u00020p0\\2\u0006\u0010[\u001a\u00020OH\u0007¢\u0006\u0004\bq\u0010_J\u001d\u0010s\u001a\b\u0012\u0004\u0012\u00020r0\\2\u0006\u0010[\u001a\u00020OH\u0007¢\u0006\u0004\bs\u0010_J\u001d\u0010v\u001a\b\u0012\u0004\u0012\u00020u0\\2\u0006\u0010t\u001a\u00020UH\u0007¢\u0006\u0004\bv\u0010wJ\u001d\u0010y\u001a\b\u0012\u0004\u0012\u00020x0\\2\u0006\u0010t\u001a\u00020UH\u0007¢\u0006\u0004\by\u0010wJ\u001d\u0010{\u001a\b\u0012\u0004\u0012\u00020z0\\2\u0006\u0010f\u001a\u00020RH\u0007¢\u0006\u0004\b{\u0010iJ\u001d\u0010~\u001a\b\u0012\u0004\u0012\u00020}0\\2\u0006\u0010|\u001a\u00020XH\u0007¢\u0006\u0004\b~\u0010\u007fJ%\u0010\u0083\u0001\u001a\u00030\u0082\u00012\u0006\u0010#\u001a\u00020\"2\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0007¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001d\u0010\u0088\u0001\u001a\u00030\u0087\u00012\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0007¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J%\u0010\u008d\u0001\u001a\u00030\u008c\u00012\u0006\u0010#\u001a\u00020\"2\b\u0010\u008b\u0001\u001a\u00030\u008a\u0001H\u0007¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u001d\u0010\u0092\u0001\u001a\u00030\u0091\u00012\b\u0010\u0090\u0001\u001a\u00030\u008f\u0001H\u0007¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001d\u0010\u0097\u0001\u001a\u00030\u0096\u00012\b\u0010\u0095\u0001\u001a\u00030\u0094\u0001H\u0007¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J%\u0010\u009c\u0001\u001a\u00030\u009b\u00012\u0006\u0010#\u001a\u00020\"2\b\u0010\u009a\u0001\u001a\u00030\u0099\u0001H\u0007¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J%\u0010¡\u0001\u001a\u00030 \u00012\b\u0010\u009f\u0001\u001a\u00030\u009e\u00012\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0006\b¡\u0001\u0010¢\u0001J%\u0010¦\u0001\u001a\u00030¥\u00012\u0006\u0010#\u001a\u00020\"2\b\u0010¤\u0001\u001a\u00030£\u0001H\u0007¢\u0006\u0006\b¦\u0001\u0010§\u0001J%\u0010«\u0001\u001a\u00030ª\u00012\u0006\u0010#\u001a\u00020\"2\b\u0010©\u0001\u001a\u00030¨\u0001H\u0007¢\u0006\u0006\b«\u0001\u0010¬\u0001J\u001d\u0010°\u0001\u001a\u00030¯\u00012\b\u0010®\u0001\u001a\u00030\u00ad\u0001H\u0007¢\u0006\u0006\b°\u0001\u0010±\u0001J\u001d\u0010µ\u0001\u001a\u00030´\u00012\b\u0010³\u0001\u001a\u00030²\u0001H\u0007¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u001d\u0010º\u0001\u001a\u00030¹\u00012\b\u0010¸\u0001\u001a\u00030·\u0001H\u0007¢\u0006\u0006\bº\u0001\u0010»\u0001J\u0013\u0010½\u0001\u001a\u00030¼\u0001H\u0007¢\u0006\u0006\b½\u0001\u0010¾\u0001J\u0013\u0010À\u0001\u001a\u00030¿\u0001H\u0007¢\u0006\u0006\bÀ\u0001\u0010Á\u0001J\u0013\u0010Ã\u0001\u001a\u00030Â\u0001H\u0007¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J\u0013\u0010Æ\u0001\u001a\u00030Å\u0001H\u0007¢\u0006\u0006\bÆ\u0001\u0010Ç\u0001J'\u0010Ë\u0001\u001a\u00030Ê\u00012\b\u0010È\u0001\u001a\u00030Â\u00012\b\u0010É\u0001\u001a\u00030Å\u0001H\u0007¢\u0006\u0006\bË\u0001\u0010Ì\u0001J'\u0010Ò\u0001\u001a\u00030Ñ\u00012\b\u0010Î\u0001\u001a\u00030Í\u00012\b\u0010Ð\u0001\u001a\u00030Ï\u0001H\u0007¢\u0006\u0006\bÒ\u0001\u0010Ó\u0001J'\u0010Ö\u0001\u001a\u00030Õ\u00012\b\u0010\u0086\u0001\u001a\u00030\u0087\u00012\b\u0010Ô\u0001\u001a\u00030¿\u0001H\u0005¢\u0006\u0006\bÖ\u0001\u0010×\u0001J'\u0010Ø\u0001\u001a\u00030Õ\u00012\b\u0010\u0086\u0001\u001a\u00030\u0087\u00012\b\u0010Ô\u0001\u001a\u00030¿\u0001H\u0005¢\u0006\u0006\bØ\u0001\u0010×\u0001Jw\u0010ß\u0001\u001a\u00030Õ\u00012\u0006\u0010*\u001a\u00020+2\u0007\u0010Ù\u0001\u001a\u00020.2\u0006\u0010?\u001a\u00020@2\b\u0010\u0086\u0001\u001a\u00030\u0087\u00012\b\u0010Û\u0001\u001a\u00030Ú\u00012\b\u0010Ô\u0001\u001a\u00030¿\u00012\r\u0010Ü\u0001\u001a\b\u0012\u0004\u0012\u00020g0\\2\b\u0010Ð\u0001\u001a\u00030Ï\u00012\b\u0010Î\u0001\u001a\u00030Í\u00012\b\u0010Þ\u0001\u001a\u00030Ý\u0001H\u0005¢\u0006\u0006\bß\u0001\u0010à\u0001J\u001d\u0010ã\u0001\u001a\u00030Õ\u00012\b\u0010â\u0001\u001a\u00030á\u0001H\u0005¢\u0006\u0006\bã\u0001\u0010ä\u0001J\u001d\u0010ç\u0001\u001a\u00030Õ\u00012\b\u0010æ\u0001\u001a\u00030å\u0001H\u0005¢\u0006\u0006\bç\u0001\u0010è\u0001J\u001d\u0010ë\u0001\u001a\u00030Õ\u00012\b\u0010ê\u0001\u001a\u00030é\u0001H\u0005¢\u0006\u0006\bë\u0001\u0010ì\u0001J\"\u0010í\u0001\u001a\u00030Õ\u00012\r\u0010Ü\u0001\u001a\b\u0012\u0004\u0012\u00020g0\\H\u0005¢\u0006\u0006\bí\u0001\u0010î\u0001J\u001d\u0010ñ\u0001\u001a\u00030Õ\u00012\b\u0010ð\u0001\u001a\u00030ï\u0001H\u0005¢\u0006\u0006\bñ\u0001\u0010ò\u0001J4\u0010ô\u0001\u001a\u00030Õ\u00012\u0006\u0010?\u001a\u00020@2\r\u0010ó\u0001\u001a\b\u0012\u0004\u0012\u00020z0\\2\b\u0010Ô\u0001\u001a\u00030¿\u0001H\u0005¢\u0006\u0006\bô\u0001\u0010õ\u0001J1\u0010ø\u0001\u001a\u00030Õ\u00012\b\u0010÷\u0001\u001a\u00030ö\u00012\b\u0010Ð\u0001\u001a\u00030Ï\u00012\b\u0010Ô\u0001\u001a\u00030¿\u0001H\u0005¢\u0006\u0006\bø\u0001\u0010ù\u0001J\u001d\u0010ü\u0001\u001a\u00030Õ\u00012\b\u0010û\u0001\u001a\u00030ú\u0001H\u0005¢\u0006\u0006\bü\u0001\u0010ý\u0001J\u001d\u0010\u0080\u0002\u001a\u00030Õ\u00012\b\u0010ÿ\u0001\u001a\u00030þ\u0001H\u0005¢\u0006\u0006\b\u0080\u0002\u0010\u0081\u0002J\u001d\u0010\u0084\u0002\u001a\u00030Õ\u00012\b\u0010\u0083\u0002\u001a\u00030\u0082\u0002H\u0005¢\u0006\u0006\b\u0084\u0002\u0010\u0085\u0002J\u001d\u0010\u0088\u0002\u001a\u00030Õ\u00012\b\u0010\u0087\u0002\u001a\u00030\u0086\u0002H\u0005¢\u0006\u0006\b\u0088\u0002\u0010\u0089\u0002J\u001d\u0010\u008c\u0002\u001a\u00030Õ\u00012\b\u0010\u008b\u0002\u001a\u00030\u008a\u0002H\u0005¢\u0006\u0006\b\u008c\u0002\u0010\u008d\u0002J\u001d\u0010\u0090\u0002\u001a\u00030Õ\u00012\b\u0010\u008f\u0002\u001a\u00030\u008e\u0002H\u0005¢\u0006\u0006\b\u0090\u0002\u0010\u0091\u0002J\u001d\u0010\u0093\u0002\u001a\u00030Õ\u00012\b\u0010ð\u0001\u001a\u00030\u0092\u0002H\u0005¢\u0006\u0006\b\u0093\u0002\u0010\u0094\u0002J%\u0010\u0097\u0002\u001a\u00030ö\u00012\u0006\u0010#\u001a\u00020\"2\b\u0010\u0096\u0002\u001a\u00030\u0095\u0002H\u0007¢\u0006\u0006\b\u0097\u0002\u0010\u0098\u0002J%\u0010\u009c\u0002\u001a\u00030\u009b\u00022\u0006\u0010#\u001a\u00020\"2\b\u0010\u009a\u0002\u001a\u00030\u0099\u0002H\u0007¢\u0006\u0006\b\u009c\u0002\u0010\u009d\u0002J\u001d\u0010¡\u0002\u001a\u00030 \u00022\b\u0010\u009f\u0002\u001a\u00030\u009e\u0002H\u0007¢\u0006\u0006\b¡\u0002\u0010¢\u0002J\u001d\u0010¥\u0002\u001a\u00030Ú\u00012\b\u0010¤\u0002\u001a\u00030£\u0002H\u0007¢\u0006\u0006\b¥\u0002\u0010¦\u0002J=\u0010¨\u0002\u001a\u00030§\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010Û\u0001\u001a\u00030Ú\u00012\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0006\b¨\u0002\u0010©\u0002J\u001b\u0010ª\u0002\u001a\u00030Ï\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0006\bª\u0002\u0010«\u0002J\u001d\u0010¯\u0002\u001a\u00030®\u00022\b\u0010\u00ad\u0002\u001a\u00030¬\u0002H\u0007¢\u0006\u0006\b¯\u0002\u0010°\u0002J\u001b\u0010²\u0002\u001a\u00030±\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0006\b²\u0002\u0010³\u0002J\u001d\u0010·\u0002\u001a\u00030¶\u00022\b\u0010µ\u0002\u001a\u00030´\u0002H\u0007¢\u0006\u0006\b·\u0002\u0010¸\u0002J\u001d\u0010¼\u0002\u001a\u00030»\u00022\b\u0010º\u0002\u001a\u00030¹\u0002H\u0007¢\u0006\u0006\b¼\u0002\u0010½\u0002J\u001d\u0010Á\u0002\u001a\u00030À\u00022\b\u0010¿\u0002\u001a\u00030¾\u0002H\u0007¢\u0006\u0006\bÁ\u0002\u0010Â\u0002J\u001d\u0010Æ\u0002\u001a\u00030Å\u00022\b\u0010Ä\u0002\u001a\u00030Ã\u0002H\u0007¢\u0006\u0006\bÆ\u0002\u0010Ç\u0002J\u001d\u0010Ë\u0002\u001a\u00030Ê\u00022\b\u0010É\u0002\u001a\u00030È\u0002H\u0005¢\u0006\u0006\bË\u0002\u0010Ì\u0002J\u001d\u0010Î\u0002\u001a\u00030Í\u00022\b\u0010Ð\u0001\u001a\u00030Ï\u0001H\u0007¢\u0006\u0006\bÎ\u0002\u0010Ï\u0002J'\u0010Ò\u0002\u001a\u00030Ñ\u00022\b\u0010Ð\u0002\u001a\u00030Ï\u00012\b\u0010Î\u0001\u001a\u00030Í\u0001H\u0007¢\u0006\u0006\bÒ\u0002\u0010Ó\u0002¨\u0006Ô\u0002"}, d2 = {"Lcom/disney/wdpro/photopasslib/di/PhotoPassLibraryDaggerModule;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;", "type", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getLinkingHubNavEntry", "(Landroid/content/Context;Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabType;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getGalleryNavigationEntry", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getExploreNavigationEntry", "getAttractionPreviewWallNavigationEntry", "Landroid/net/Uri;", "uri", "Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;", "photoPassSecretConfig", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "getArPlusLensNavigationEntry", "(Landroid/content/Context;Landroid/net/Uri;Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;)Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "getMissingPhotosHelpFulInfoNavigationEntry", "getExpirationExtensionNavigationEntry", "getEZPrintsNavigationEntry", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "providesErrorBanner", "(Landroid/content/Context;)Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabsState;", "provideLinkingHubState", "()Lcom/disney/wdpro/photopasslib/ui/linker/LinkingHubTabsState;", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "proxyFactory", "Lcom/disney/wdpro/photopass/services/apiclient/GalleryApiClientImpl;", "galleryApiClient", "Lcom/disney/wdpro/photopass/services/apiclient/GalleryApiClient;", "providesGalleryApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/photopass/services/apiclient/GalleryApiClientImpl;)Lcom/disney/wdpro/photopass/services/apiclient/GalleryApiClient;", "Lcom/disney/wdpro/photopasslib/gallery/manager/GalleryManagerImpl;", "galleryManager", "Lcom/disney/wdpro/photopasslib/gallery/manager/GalleryManager;", "providesGalleryManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/photopasslib/gallery/manager/GalleryManagerImpl;)Lcom/disney/wdpro/photopasslib/gallery/manager/GalleryManager;", "Lcom/disney/wdpro/photopasslib/gallery/business/PhotoPassGalleryInAppFiltering;", "providesGalleryInAppFiltering", "(Lcom/disney/wdpro/photopasslib/gallery/manager/GalleryManagerImpl;)Lcom/disney/wdpro/photopasslib/gallery/business/PhotoPassGalleryInAppFiltering;", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;", "providesGalleryData", "()Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryDataHolder;", "Lcom/disney/wdpro/photopasslib/ui/dashboard/PhotoPassDashboardManagerImpl;", "photoPassDashboardManager", "Lcom/disney/wdpro/photopasslib/ui/dashboard/PhotoPassDashboardManager;", "providesPhotoPassDashboardManager", "(Lcom/disney/wdpro/photopasslib/ui/dashboard/PhotoPassDashboardManagerImpl;)Lcom/disney/wdpro/photopasslib/ui/dashboard/PhotoPassDashboardManager;", "Lcom/disney/wdpro/photopass/services/apiclient/EntitlementApiClientImpl;", "entitlementApiClient", "Lcom/disney/wdpro/photopass/services/apiclient/EntitlementApiClient;", "providesEntitlementApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/photopass/services/apiclient/EntitlementApiClientImpl;)Lcom/disney/wdpro/photopass/services/apiclient/EntitlementApiClient;", "Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManagerImpl;", "entitlementManager", "Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManager;", "providesEntitlementManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManagerImpl;)Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManager;", "Lcom/disney/wdpro/photopasslib/ezprint/manager/EZPrintsUrlManagerImpl;", "ezPrintsUrlManager", "Lcom/disney/wdpro/photopasslib/ezprint/manager/EZPrintsUrlManager;", "providesEZPrintsUrlManager", "(Lcom/disney/wdpro/photopasslib/ezprint/manager/EZPrintsUrlManagerImpl;)Lcom/disney/wdpro/photopasslib/ezprint/manager/EZPrintsUrlManager;", "Lcom/disney/wdpro/photopass/services/apiclient/EZPrintsUrlApiClientImpl;", "ezPrintsUrlApiClient", "Lcom/disney/wdpro/photopass/services/apiclient/EZPrintsUrlApiClient;", "providesEZPrintsUrlApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/photopass/services/apiclient/EZPrintsUrlApiClientImpl;)Lcom/disney/wdpro/photopass/services/apiclient/EZPrintsUrlApiClient;", "Lcom/disney/wdpro/dash/couchbase/w;", "finderDB", "Lcom/disney/wdpro/photopasslib/cb/CBLalDAO;", "provideLalDao", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/photopasslib/cb/CBLalDAO;", "Lcom/disney/wdpro/photopasslib/cb/CBPhotopassDAO;", "providePhotopassDao", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/photopasslib/cb/CBPhotopassDAO;", "Lcom/disney/wdpro/photopasslib/cb/CBARPlusDAO;", "provideArDao", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/photopasslib/cb/CBARPlusDAO;", "Lcom/disney/wdpro/photopasslib/cb/CBExpirationExtensionDAO;", "provideExpirationExtDao", "(Lcom/disney/wdpro/dash/couchbase/w;)Lcom/disney/wdpro/photopasslib/cb/CBExpirationExtensionDAO;", "cbLalDAO", "Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBLalModalsDocument;", "provideLalModalsRepository", "(Lcom/disney/wdpro/photopasslib/cb/CBLalDAO;)Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBGalleryScreenDocument;", "provideLalGalleryRepository", "Lcom/disney/wdpro/photopass/services/dto/CBConsentScreenDocument;", "provideLalConsentRepository", "Lcom/disney/wdpro/photopass/services/dto/CBInfoScreenDocument;", "provideLalInfoRepository", "cbPhotopassDAO", "Lcom/disney/wdpro/photopass/services/dto/CBPhotopassGalleryScreenDocument;", "providePhotopassGalleryRepository", "(Lcom/disney/wdpro/photopasslib/cb/CBPhotopassDAO;)Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/CBGateInfoScreenDocument;", "provideLalGateInfoRepository", "Lcom/disney/wdpro/photopass/services/dto/CBLalShareLegacyDocument;", "provideLalShareLegacyRepository", "Lcom/disney/wdpro/photopass/services/dto/CBLalMemoryPreviewScreenDocument;", "provideLalMemoryPreviewRepository", "Lcom/disney/wdpro/photopass/services/dto/CBLinkPhotosScreenDocument;", "provideLalLinkPhotosRepository", "Lcom/disney/wdpro/photopass/services/dto/CBPurchaseScreenDocument;", "provideCBPurchaseRepository", "cbARPlusDAO", "Lcom/disney/wdpro/photopass/services/dto/CBCameraScreenDocument;", "providesCBCameraScreenDocument", "(Lcom/disney/wdpro/photopasslib/cb/CBARPlusDAO;)Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/dto/arplus/CBARPlusConsentScreenDocument;", "providesCBConsentScreenDocument", "Lcom/disney/wdpro/photopass/services/dto/CBActivationDocument;", "providesPhotopassActivationDocument", "cbExpirationExtensionDAO", "Lcom/disney/wdpro/photopass/services/dto/CBExpirationExtensionScreenDocument;", "providesCBExpirationExtensionScreenDocument", "(Lcom/disney/wdpro/photopasslib/cb/CBExpirationExtensionDAO;)Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;", "Lcom/disney/wdpro/photopass/services/apiclient/PreviewWallApiClientImpl;", "attractionPreviewWallApiClient", "Lcom/disney/wdpro/photopass/services/apiclient/PreviewWallApiClient;", "providesAttractionPreviewWallApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/photopass/services/apiclient/PreviewWallApiClientImpl;)Lcom/disney/wdpro/photopass/services/apiclient/PreviewWallApiClient;", "Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManagerImpl;", "attractionPreviewWallManager", "Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManager;", "providesAttractionPreviewWallManager", "(Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManagerImpl;)Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManager;", "Lcom/disney/wdpro/photopass/services/apiclient/ExtensionApiClientImpl;", "extensionApiClient", "Lcom/disney/wdpro/photopass/services/apiclient/ExtensionApiClient;", "providesExtensionApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/photopass/services/apiclient/ExtensionApiClientImpl;)Lcom/disney/wdpro/photopass/services/apiclient/ExtensionApiClient;", "Lcom/disney/wdpro/photopasslib/extension/manager/ExtensionManagerImpl;", "extensionManager", "Lcom/disney/wdpro/photopasslib/extension/manager/ExtensionManager;", "providesExtensionManager", "(Lcom/disney/wdpro/photopasslib/extension/manager/ExtensionManagerImpl;)Lcom/disney/wdpro/photopasslib/extension/manager/ExtensionManager;", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/data/repository/DPLBipaConsentEligibilityManagerImpl;", "dplBipaConsentEligibilityManagerImpl", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/data/repository/DPLBipaConsentEligibilityManager;", "providesDPLBipaConsentEligibilityManager", "(Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/data/repository/DPLBipaConsentEligibilityManagerImpl;)Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/data/repository/DPLBipaConsentEligibilityManager;", "Lcom/disney/wdpro/photopass/services/apiclient/ArPlusConsentEntitlementApiClientImpl;", "arPlusConsentEntitlementApiClient", "Lcom/disney/wdpro/photopass/services/apiclient/ArPlusConsentEntitlementApiClient;", "providesArPlusConsentEntitlementApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/photopass/services/apiclient/ArPlusConsentEntitlementApiClientImpl;)Lcom/disney/wdpro/photopass/services/apiclient/ArPlusConsentEntitlementApiClient;", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/manager/PhotoPassServicesAnalyticsManagerImpl;", "servicesAnalyticsManager", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/manager/PhotoPassServicesAnalyticsManager;", "providesPhotoPassServicesAnalyticsManager", "(Lcom/disney/wdpro/photopasslib/gallery/detail/ui/manager/PhotoPassServicesAnalyticsManagerImpl;Lcom/disney/wdpro/midichlorian/ProxyFactory;)Lcom/disney/wdpro/photopasslib/gallery/detail/ui/manager/PhotoPassServicesAnalyticsManager;", "Lcom/disney/wdpro/photopass/services/apiclient/arplus/ARPlusBipaConsentApiClientImpl;", "arPlusBipaConsentApiClient", "Lcom/disney/wdpro/photopass/services/apiclient/arplus/ARPlusBipaConsentApiClient;", "providesBipaConsentApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/photopass/services/apiclient/arplus/ARPlusBipaConsentApiClientImpl;)Lcom/disney/wdpro/photopass/services/apiclient/arplus/ARPlusBipaConsentApiClient;", "Lcom/disney/wdpro/photopass/services/apiclient/LexVASApiClientImpl;", "lexVASApiClient", "Lcom/disney/wdpro/photopass/services/apiclient/LexVASApiClient;", "providesLexVasApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/photopass/services/apiclient/LexVASApiClientImpl;)Lcom/disney/wdpro/photopass/services/apiclient/LexVASApiClient;", "Lcom/disney/wdpro/photopasslib/repository/LexVASManagerImpl;", "lexVASManager", "Lcom/disney/wdpro/photopasslib/repository/LexVASManager;", "providesLexVasManager", "(Lcom/disney/wdpro/photopasslib/repository/LexVASManagerImpl;)Lcom/disney/wdpro/photopasslib/repository/LexVASManager;", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/data/repository/ARPlusBipaConsentManagerImpl;", "arPlusBipaConsentManager", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/data/repository/ARPlusBipaConsentManager;", "providesBipaConsentManager", "(Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/data/repository/ARPlusBipaConsentManagerImpl;)Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/data/repository/ARPlusBipaConsentManager;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/ARPlusLensInfoManagerImpl;", "arPlusLensInfoManager", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/ARPlusLensInfoManager;", "providesARPlusLensInfoManager", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/ARPlusLensInfoManagerImpl;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/ARPlusLensInfoManager;", "Lcom/disney/wdpro/photopasslib/ui/util/LoadingViewConfigBuilder;", "providesLoadingViewConfigBuilder", "()Lcom/disney/wdpro/photopasslib/ui/util/LoadingViewConfigBuilder;", "Lkotlin/coroutines/CoroutineContext;", "provideCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Lae0/b;", "providesQRCodeWriter", "()Lae0/b;", "Lcom/google/zxing/p;", "providesZxingReader", "()Lcom/google/zxing/p;", "qrCodeWriter", "reader", "Lcom/disney/wdpro/photopasslib/business/QRCodeGenerator;", "providesQRCodeGenerator", "(Lae0/b;Lcom/google/zxing/p;)Lcom/disney/wdpro/photopasslib/business/QRCodeGenerator;", "Lcom/google/gson/Gson;", "gson", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/ARDataCacheManager;", "providesARDataCacheManager", "(Lcom/google/gson/Gson;Landroid/content/SharedPreferences;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/ARDataCacheManager;", "coroutineContext", "Landroidx/lifecycle/r1;", "provideAttractionPreviewWallViewModel", "(Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManager;Lkotlin/coroutines/CoroutineContext;)Landroidx/lifecycle/r1;", "provideAttractionPreviewWallPhotoSelectorViewModel", "galleryInAppFiltering", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "servicesConfig", "cbPhotopassGalleryRepository", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "provideGalleryViewModel", "(Lcom/disney/wdpro/photopasslib/gallery/manager/GalleryManager;Lcom/disney/wdpro/photopasslib/gallery/business/PhotoPassGalleryInAppFiltering;Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManager;Lcom/disney/wdpro/photopasslib/vpw/manager/AttractionPreviewWallManager;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;Lkotlin/coroutines/CoroutineContext;Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;Landroid/content/SharedPreferences;Lcom/google/gson/Gson;Lcom/disney/wdpro/analytics/k;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailActivityViewModel;", "detailActivityViewModel", "provideDetailActivityViewModel", "(Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailActivityViewModel;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailFragmentViewModel;", "detailFragmentViewModel", "provideDetailFragmentViewModel", "(Lcom/disney/wdpro/photopasslib/gallery/detail/ui/DetailFragmentViewModel;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/ui/playback/PlayerViewModel;", "playerViewModel", "providePlayerViewModel", "(Lcom/disney/wdpro/photopasslib/ui/playback/PlayerViewModel;)Landroidx/lifecycle/r1;", "providePhotoPassMissingPhotosHelpViewModel", "(Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/ar_plus/entitlement/presentation/viewmodel/ARPlusEntitlementGatingViewModel;", "viewModel", "provideARPlusEntitlementGatingViewModel", "(Lcom/disney/wdpro/photopasslib/ar_plus/entitlement/presentation/viewmodel/ARPlusEntitlementGatingViewModel;)Landroidx/lifecycle/r1;", "activationDocument", "provideActivationViewModel", "(Lcom/disney/wdpro/photopasslib/activation/manager/EntitlementManager;Lcom/disney/wdpro/photopass/services/cb/CBPhotoPassDocumentRepository;Lkotlin/coroutines/CoroutineContext;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/business/PhotoPassLinkManager;", "linkManager", "provideQRCodeViewModel", "(Lcom/disney/wdpro/photopasslib/business/PhotoPassLinkManager;Landroid/content/SharedPreferences;Lkotlin/coroutines/CoroutineContext;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/ezprint/ui/EZPrintsUrlViewModel;", "ezPrintsUrlViewModel", "provideEZPrintsUrlViewModel", "(Lcom/disney/wdpro/photopasslib/ezprint/ui/EZPrintsUrlViewModel;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensViewModel;", "arPlusLensViewModel", "providesARPlusLensViewModel", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensViewModel;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensViewModel;", "arPlusExploreLensViewModel", "providesARPlusExploreLensViewModel", "(Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensViewModel;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensPreviewViewModel;", "arPlusLensPreviewViewModel", "providesARPlusLensPreviewViewModel", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/viewmodel/ARPlusLensPreviewViewModel;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/viewmodel/ARPlusConsentViewModel;", "arPlusConsentViewModel", "provideARPlusConsentViewModel", "(Lcom/disney/wdpro/photopasslib/ar_plus/consent/presentation/viewmodel/ARPlusConsentViewModel;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/PurchaseViewModel;", "purchaseViewModel", "providePurchaseViewModel", "(Lcom/disney/wdpro/photopasslib/PurchaseViewModel;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionViewModel;", "provideExtensionViewModel", "(Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionViewModel;)Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/photopasslib/business/PhotoPassLinkManagerImpl;", "photoPassLinkManagerImpl", "providePPLinkManager", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/photopasslib/business/PhotoPassLinkManagerImpl;)Lcom/disney/wdpro/photopasslib/business/PhotoPassLinkManager;", "Lcom/disney/wdpro/photopass/services/apiclient/AssociationApiClientImpl;", "photoPassAssociationApiClientImpl", "Lcom/disney/wdpro/photopass/services/apiclient/AssociationApiClient;", "providePPAssociationApiClient", "(Lcom/disney/wdpro/midichlorian/ProxyFactory;Lcom/disney/wdpro/photopass/services/apiclient/AssociationApiClientImpl;)Lcom/disney/wdpro/photopass/services/apiclient/AssociationApiClient;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassEnvironment;", "photoPassEnvironment", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "providePhotoPassURL", "(Lcom/disney/wdpro/photopass/services/configuration/PhotoPassEnvironment;)Lcom/disney/wdpro/photopass/services/configuration/PhotoPassURLProvider;", "Lcom/disney/wdpro/photopasslib/PhotoPassConfig;", "photoPassConfig", "providePhotoPassServicesConfig", "(Lcom/disney/wdpro/photopasslib/PhotoPassConfig;)Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "Lcom/disney/wdpro/commons/deeplink/a0;", "providePhotoPassDeepLinks", "(Landroid/content/Context;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;Lcom/disney/wdpro/photopasslib/config/PhotoPassSecretConfig;Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/utils/a;)Lcom/disney/wdpro/commons/deeplink/a0;", "provideSharedPreferences", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/FileManagerImpl;", "lalSaveFileManager", "Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/FileManager;", "providesLalSaveFileManager", "(Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/FileManagerImpl;)Lcom/disney/wdpro/photopasslib/lal/lens/presentation/data/repository/FileManager;", "Lcom/disney/wdpro/photopasslib/download/image/ImageDownloadManager;", "providesImageDownloadManager", "(Landroid/content/Context;)Lcom/disney/wdpro/photopasslib/download/image/ImageDownloadManager;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractorImpl;", "userInteractor", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;", "providesUserInteractor", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractorImpl;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserInteractor;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LocationInteractorImpl;", "locationInteractor", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LocationInteractor;", "providesLocationInteractor", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LocationInteractorImpl;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LocationInteractor;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LensValidatorImpl;", "lensValidator", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LensValidator;", "providesLensValidator", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LensValidatorImpl;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LensValidator;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserValidatorImpl;", "userValidator", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserValidator;", "providesUserValidator", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserValidatorImpl;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserValidator;", "Lcom/disney/wdpro/photopasslib/linking/PhotopassLinkingValidator;", "photopassLinkingValidator", "Ly70/d;", "provideResortValidator", "(Lcom/disney/wdpro/photopasslib/linking/PhotopassLinkingValidator;)Ly70/d;", "", "providesPhotopassDocId", "(Landroid/content/SharedPreferences;)Ljava/lang/String;", "preferences", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/ARPlusUnlockLensManager;", "providesUnlockManager", "(Landroid/content/SharedPreferences;Lcom/google/gson/Gson;)Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/ARPlusUnlockLensManager;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassLibraryDaggerModule {
    public static final int $stable = 0;

    private final IntentNavigationEntry getArPlusLensNavigationEntry(Context context, Uri uri, PhotoPassSecretConfig photoPassSecretConfig, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a appVersionUtils) {
        String queryParameter;
        if (!PhotoPassExtensionsUtils.isARPlusEnabled(photoPassSecretConfig, remoteConfiguration, appVersionUtils)) {
            return null;
        }
        String queryParameter2 = uri.getQueryParameter(ARPlusLensActivity.LENS_ID);
        r rVar = r.FLOW;
        String queryParameter3 = uri.getQueryParameter(rVar.getLink());
        String strD = queryParameter3 != null ? k0.d(queryParameter3) : null;
        ARPlusCameraScreenViewType aRPlusCameraScreenViewTypeFrom = ARPlusCameraScreenViewType.INSTANCE.from(uri.getQueryParameter(ARPlusLensActivity.VIEW_TYPE));
        if (queryParameter2 == null && (queryParameter = uri.getQueryParameter(PhotoPassExtensionsUtils.TARGET_URL)) != null) {
            k0 k0VarS = k0.s(queryParameter);
            String strL = k0VarS.l(ARPlusLensActivity.LENS_ID);
            String strL2 = k0VarS.l(rVar.getLink());
            return new IntentNavigationEntry.b(ARPlusLensActivity.INSTANCE.createIntent(context, strL2 != null ? k0.d(strL2) : null, k0.d(strL), aRPlusCameraScreenViewTypeFrom)).withLoginCheck().m();
        }
        return new IntentNavigationEntry.b(ARPlusLensActivity.INSTANCE.createIntent(context, strD, k0.d(queryParameter2), aRPlusCameraScreenViewTypeFrom)).withLoginCheck().m();
    }

    private final IntentNavigationEntry getAttractionPreviewWallNavigationEntry(Context context) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(AttractionPreviewWallActivity.INSTANCE.createIntent(context)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getEZPrintsNavigationEntry(Context context) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(EzPrintActivity.INSTANCE.createIntent(context)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getExpirationExtensionNavigationEntry(Context context) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(ExtensionActivity.INSTANCE.createIntent(context)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getExploreNavigationEntry(Context context) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(ARPlusExploreLensActivity.INSTANCE.createIntent(context)).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getGalleryNavigationEntry(Context context) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(new Intent(context, (Class<?>) GalleryActivity.class)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getLinkingHubNavEntry(Context context, LinkingHubTabType type) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(PhotoPassLinkingHubActivity.INSTANCE.createIntent(context, type)).w(com.disney.wdpro.aligator.d.STACK).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    private final IntentNavigationEntry getMissingPhotosHelpFulInfoNavigationEntry(Context context) {
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(PhotoPassMissingPhotosHelpActivity.INSTANCE.createIntent(context)).withLoginCheck().m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry providePhotoPassDeepLinks$lambda$0(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, Context context, PhotoPassSecretConfig photoPassSecretConfig, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return photoPassLibraryDaggerModule.getArPlusLensNavigationEntry(context, uri, photoPassSecretConfig, remoteConfiguration, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry providePhotoPassDeepLinks$lambda$1(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return photoPassLibraryDaggerModule.getMissingPhotosHelpFulInfoNavigationEntry(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry providePhotoPassDeepLinks$lambda$2(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return photoPassLibraryDaggerModule.getExpirationExtensionNavigationEntry(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IntentNavigationEntry providePhotoPassDeepLinks$lambda$3(PhotoPassLibraryDaggerModule photoPassLibraryDaggerModule, Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return photoPassLibraryDaggerModule.getExploreNavigationEntry(context);
    }

    @Named("view_models")
    @NotNull
    protected final r1 provideARPlusConsentViewModel(@NotNull ARPlusConsentViewModel arPlusConsentViewModel) {
        Intrinsics.checkNotNullParameter(arPlusConsentViewModel, "arPlusConsentViewModel");
        return arPlusConsentViewModel;
    }

    @Named("view_models")
    @NotNull
    protected final r1 provideARPlusEntitlementGatingViewModel(@NotNull ARPlusEntitlementGatingViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return viewModel;
    }

    @Named("view_models")
    @NotNull
    protected final r1 provideActivationViewModel(@NotNull EntitlementManager entitlementManager, @NotNull CBPhotoPassDocumentRepository<CBActivationDocument> activationDocument, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(entitlementManager, "entitlementManager");
        Intrinsics.checkNotNullParameter(activationDocument, "activationDocument");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        return new ActivationViewModel(entitlementManager, activationDocument, coroutineContext);
    }

    @Singleton
    @NotNull
    public final CBARPlusDAO provideArDao(@Named("finderDB") @NotNull w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        i iVarF = finderDB.F(i.a.PHOTOPASS);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new CBARPlusDAO(finderDB, iVarF);
    }

    @Named("view_models")
    @NotNull
    protected final r1 provideAttractionPreviewWallPhotoSelectorViewModel(@NotNull AttractionPreviewWallManager attractionPreviewWallManager, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(attractionPreviewWallManager, "attractionPreviewWallManager");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        return new AttractionPreviewWallPhotoSelectorViewModel(attractionPreviewWallManager, coroutineContext);
    }

    @Named("view_models")
    @NotNull
    protected final r1 provideAttractionPreviewWallViewModel(@NotNull AttractionPreviewWallManager attractionPreviewWallManager, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(attractionPreviewWallManager, "attractionPreviewWallManager");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        return new AttractionPreviewWallViewModel(attractionPreviewWallManager, coroutineContext);
    }

    @Singleton
    @NotNull
    public final CBPhotoPassDocumentRepository<CBPurchaseScreenDocument> provideCBPurchaseRepository(@NotNull CBLalDAO cbLalDAO) {
        Intrinsics.checkNotNullParameter(cbLalDAO, "cbLalDAO");
        return cbLalDAO.new CBPurchaseDAO();
    }

    @NotNull
    public final CoroutineContext provideCoroutineContext() {
        return g1.b();
    }

    @Named("view_models")
    @NotNull
    protected final r1 provideDetailActivityViewModel(@NotNull DetailActivityViewModel detailActivityViewModel) {
        Intrinsics.checkNotNullParameter(detailActivityViewModel, "detailActivityViewModel");
        return detailActivityViewModel;
    }

    @Named("view_models")
    @NotNull
    protected final r1 provideDetailFragmentViewModel(@NotNull DetailFragmentViewModel detailFragmentViewModel) {
        Intrinsics.checkNotNullParameter(detailFragmentViewModel, "detailFragmentViewModel");
        return detailFragmentViewModel;
    }

    @Named("view_models")
    @NotNull
    protected final r1 provideEZPrintsUrlViewModel(@NotNull EZPrintsUrlViewModel ezPrintsUrlViewModel) {
        Intrinsics.checkNotNullParameter(ezPrintsUrlViewModel, "ezPrintsUrlViewModel");
        return ezPrintsUrlViewModel;
    }

    @Singleton
    @NotNull
    public final CBExpirationExtensionDAO provideExpirationExtDao(@Named("finderDB") @NotNull w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        i iVarF = finderDB.F(i.a.PHOTOPASS);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new CBExpirationExtensionDAO(finderDB, iVarF);
    }

    @Named("view_models")
    @NotNull
    protected final r1 provideExtensionViewModel(@NotNull ExtensionViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return viewModel;
    }

    @Named("view_models")
    @NotNull
    protected final r1 provideGalleryViewModel(@NotNull GalleryManager galleryManager, @NotNull PhotoPassGalleryInAppFiltering galleryInAppFiltering, @NotNull EntitlementManager entitlementManager, @NotNull AttractionPreviewWallManager attractionPreviewWallManager, @NotNull PhotoPassServicesConfig servicesConfig, @NotNull CoroutineContext coroutineContext, @NotNull CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> cbPhotopassGalleryRepository, @NotNull SharedPreferences sharedPreferences, @NotNull Gson gson, @NotNull k analyticsHelper) {
        Intrinsics.checkNotNullParameter(galleryManager, "galleryManager");
        Intrinsics.checkNotNullParameter(galleryInAppFiltering, "galleryInAppFiltering");
        Intrinsics.checkNotNullParameter(entitlementManager, "entitlementManager");
        Intrinsics.checkNotNullParameter(attractionPreviewWallManager, "attractionPreviewWallManager");
        Intrinsics.checkNotNullParameter(servicesConfig, "servicesConfig");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(cbPhotopassGalleryRepository, "cbPhotopassGalleryRepository");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new GalleryViewModel(galleryManager, galleryInAppFiltering, entitlementManager, attractionPreviewWallManager, servicesConfig, coroutineContext, cbPhotopassGalleryRepository, sharedPreferences, gson, analyticsHelper);
    }

    @Singleton
    @NotNull
    public final CBPhotoPassDocumentRepository<CBConsentScreenDocument> provideLalConsentRepository(@NotNull CBLalDAO cbLalDAO) {
        Intrinsics.checkNotNullParameter(cbLalDAO, "cbLalDAO");
        return cbLalDAO.new CBConsentDAO();
    }

    @Singleton
    @NotNull
    public final CBLalDAO provideLalDao(@Named("finderDB") @NotNull w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        i iVarF = finderDB.F(i.a.PHOTOPASS);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new CBLalDAO(finderDB, iVarF);
    }

    @Singleton
    @NotNull
    public final CBPhotoPassDocumentRepository<CBGalleryScreenDocument> provideLalGalleryRepository(@NotNull CBLalDAO cbLalDAO) {
        Intrinsics.checkNotNullParameter(cbLalDAO, "cbLalDAO");
        return cbLalDAO.new CBGalleryDAO();
    }

    @Singleton
    @NotNull
    public final CBPhotoPassDocumentRepository<CBGateInfoScreenDocument> provideLalGateInfoRepository(@NotNull CBLalDAO cbLalDAO) {
        Intrinsics.checkNotNullParameter(cbLalDAO, "cbLalDAO");
        return cbLalDAO.new CBGateScreenDAO();
    }

    @Singleton
    @NotNull
    public final CBPhotoPassDocumentRepository<CBInfoScreenDocument> provideLalInfoRepository(@NotNull CBLalDAO cbLalDAO) {
        Intrinsics.checkNotNullParameter(cbLalDAO, "cbLalDAO");
        return cbLalDAO.new CBInfoScreenDAO();
    }

    @Singleton
    @NotNull
    public final CBPhotoPassDocumentRepository<CBLinkPhotosScreenDocument> provideLalLinkPhotosRepository(@NotNull CBLalDAO cbLalDAO) {
        Intrinsics.checkNotNullParameter(cbLalDAO, "cbLalDAO");
        return cbLalDAO.new CBLinkPhotosDAO();
    }

    @Singleton
    @NotNull
    public final CBPhotoPassDocumentRepository<CBLalMemoryPreviewScreenDocument> provideLalMemoryPreviewRepository(@NotNull CBLalDAO cbLalDAO) {
        Intrinsics.checkNotNullParameter(cbLalDAO, "cbLalDAO");
        return cbLalDAO.new CBMemoryPreviewDAO();
    }

    @Singleton
    @NotNull
    public final CBPhotoPassDocumentRepository<CBLalModalsDocument> provideLalModalsRepository(@NotNull CBLalDAO cbLalDAO) {
        Intrinsics.checkNotNullParameter(cbLalDAO, "cbLalDAO");
        return cbLalDAO.new CBModalsDAO();
    }

    @Singleton
    @NotNull
    public final CBPhotoPassDocumentRepository<CBLalShareLegacyDocument> provideLalShareLegacyRepository(@NotNull CBLalDAO cbLalDAO) {
        Intrinsics.checkNotNullParameter(cbLalDAO, "cbLalDAO");
        return cbLalDAO.new CBShareLegacyDAO();
    }

    @Singleton
    @NotNull
    public final LinkingHubTabsState provideLinkingHubState() {
        return new LinkingHubTabsState();
    }

    @Singleton
    @NotNull
    public final AssociationApiClient providePPAssociationApiClient(@NotNull ProxyFactory proxyFactory, @NotNull AssociationApiClientImpl photoPassAssociationApiClientImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(photoPassAssociationApiClientImpl, "photoPassAssociationApiClientImpl");
        Object objCreateProxy = proxyFactory.createProxy(photoPassAssociationApiClientImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (AssociationApiClient) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final PhotoPassLinkManager providePPLinkManager(@NotNull ProxyFactory proxyFactory, @NotNull PhotoPassLinkManagerImpl photoPassLinkManagerImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(photoPassLinkManagerImpl, "photoPassLinkManagerImpl");
        Object objCreateProxy = proxyFactory.createProxy(photoPassLinkManagerImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (PhotoPassLinkManager) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final a0 providePhotoPassDeepLinks(@NotNull final Context context, @NotNull PhotoPassServicesConfig servicesConfig, @NotNull final PhotoPassSecretConfig photoPassSecretConfig, @NotNull final RemoteConfiguration remoteConfiguration, @NotNull final com.disney.wdpro.commons.utils.a appVersionUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(servicesConfig, "servicesConfig");
        Intrinsics.checkNotNullParameter(photoPassSecretConfig, "photoPassSecretConfig");
        Intrinsics.checkNotNullParameter(remoteConfiguration, "remoteConfiguration");
        Intrinsics.checkNotNullParameter(appVersionUtils, "appVersionUtils");
        com.disney.wdpro.commons.deeplink.b bVar = new com.disney.wdpro.commons.deeplink.b();
        PhotoPassPark parkAffiliation = servicesConfig.getParkAffiliation();
        bVar.register(f0.PHOTOPASS.getLink(), getGalleryNavigationEntry(context));
        bVar.register(f0.GALLERY.getLink(), getGalleryNavigationEntry(context));
        bVar.register(f0.PHOTO_PASS_GALLERY.getLink(), getGalleryNavigationEntry(context));
        bVar.register(f0.LINK.getLink(), getLinkingHubNavEntry(context, LinkingHubTabType.MANUAL_ENTRY_TAB));
        bVar.register(f0.CODE.getLink(), getLinkingHubNavEntry(context, LinkingHubTabType.QR_CODE_TAB));
        bVar.register(f0.SCAN.getLink(), getLinkingHubNavEntry(context, LinkingHubTabType.SCAN_ENTRY_TAB));
        bVar.register(f0.AR_LENS.getLink(), new Function1() { // from class: com.disney.wdpro.photopasslib.di.a
            public final Object invoke(Object obj) {
                return PhotoPassLibraryDaggerModule.providePhotoPassDeepLinks$lambda$0(this.a, context, photoPassSecretConfig, remoteConfiguration, appVersionUtils, (Uri) obj);
            }
        });
        bVar.register(f0.MISSING_PHOTOS.getLink(), new Function1() { // from class: com.disney.wdpro.photopasslib.di.b
            public final Object invoke(Object obj) {
                return PhotoPassLibraryDaggerModule.providePhotoPassDeepLinks$lambda$1(this.a, context, (Uri) obj);
            }
        });
        bVar.register(f0.EXPIRATION_EXTENSION.getLink(), new Function1() { // from class: com.disney.wdpro.photopasslib.di.c
            public final Object invoke(Object obj) {
                return PhotoPassLibraryDaggerModule.providePhotoPassDeepLinks$lambda$2(this.a, context, (Uri) obj);
            }
        });
        bVar.register(f0.EZPRINTS.getLink(), getEZPrintsNavigationEntry(context));
        if (parkAffiliation == PhotoPassPark.WDW) {
            bVar.register(f0.ATTRACTION_PREVIEW_WALL.getLink(), getAttractionPreviewWallNavigationEntry(context));
        }
        if (PhotoPassExtensionsUtils.isARPlusExploreEnabled(photoPassSecretConfig, remoteConfiguration, appVersionUtils)) {
            bVar.register(f0.EXPLORE.getLink(), new Function1() { // from class: com.disney.wdpro.photopasslib.di.d
                public final Object invoke(Object obj) {
                    return PhotoPassLibraryDaggerModule.providePhotoPassDeepLinks$lambda$3(this.a, context, (Uri) obj);
                }
            });
        }
        return bVar;
    }

    @Named("view_models")
    @NotNull
    protected final r1 providePhotoPassMissingPhotosHelpViewModel(@NotNull CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> cbPhotopassGalleryRepository) {
        Intrinsics.checkNotNullParameter(cbPhotopassGalleryRepository, "cbPhotopassGalleryRepository");
        return new PhotoPassMissingPhotosHelpViewModel(cbPhotopassGalleryRepository);
    }

    @Singleton
    @NotNull
    public final PhotoPassServicesConfig providePhotoPassServicesConfig(@NotNull PhotoPassConfig photoPassConfig) {
        Intrinsics.checkNotNullParameter(photoPassConfig, "photoPassConfig");
        return photoPassConfig.photoPassServicesConfig;
    }

    @Singleton
    @NotNull
    public final PhotoPassURLProvider providePhotoPassURL(@NotNull final PhotoPassEnvironment photoPassEnvironment) {
        Intrinsics.checkNotNullParameter(photoPassEnvironment, "photoPassEnvironment");
        return new PhotoPassURLProvider() { // from class: com.disney.wdpro.photopasslib.di.PhotoPassLibraryDaggerModule.providePhotoPassURL.1
            public String getLexVASBaseServiceUrl() {
                return photoPassEnvironment.getPhotoPassLexVasBaseServiceUrl();
            }

            public String getPhotoPassBaseServiceUrl() {
                return photoPassEnvironment.getPhotoPassBaseServiceUrl();
            }

            public String getPhotoPassEzPrintsUrl() {
                return photoPassEnvironment.getPhotoPassEzPrintsUrl();
            }

            public String getPhotoPassServiceUrl() {
                return photoPassEnvironment.getPhotoPassServiceUrlAWS();
            }

            public String getPhotoPassV2ServiceUrl() {
                return photoPassEnvironment.getPhotoPassV2ServiceUrlAWS();
            }
        };
    }

    @Singleton
    @NotNull
    public final CBPhotopassDAO providePhotopassDao(@Named("finderDB") @NotNull w finderDB) {
        Intrinsics.checkNotNullParameter(finderDB, "finderDB");
        i iVarF = finderDB.F(i.a.PHOTOPASS);
        Intrinsics.checkNotNullExpressionValue(iVarF, "getCBChannelByName(...)");
        return new CBPhotopassDAO(finderDB, iVarF);
    }

    @Singleton
    @NotNull
    public final CBPhotoPassDocumentRepository<CBPhotopassGalleryScreenDocument> providePhotopassGalleryRepository(@NotNull CBPhotopassDAO cbPhotopassDAO) {
        Intrinsics.checkNotNullParameter(cbPhotopassDAO, "cbPhotopassDAO");
        return cbPhotopassDAO.new CBGalleryMissingScreen();
    }

    @Named("view_models")
    @NotNull
    protected final r1 providePlayerViewModel(@NotNull PlayerViewModel playerViewModel) {
        Intrinsics.checkNotNullParameter(playerViewModel, "playerViewModel");
        return playerViewModel;
    }

    @Named("view_models")
    @NotNull
    protected final r1 providePurchaseViewModel(@NotNull PurchaseViewModel purchaseViewModel) {
        Intrinsics.checkNotNullParameter(purchaseViewModel, "purchaseViewModel");
        return purchaseViewModel;
    }

    @Named("view_models")
    @NotNull
    protected final r1 provideQRCodeViewModel(@NotNull PhotoPassLinkManager linkManager, @NotNull SharedPreferences sharedPreferences, @NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(linkManager, "linkManager");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        return new PhotoPassLinkViewModel(linkManager, sharedPreferences, coroutineContext);
    }

    @Singleton
    @NotNull
    protected final y70.d provideResortValidator(@NotNull PhotopassLinkingValidator photopassLinkingValidator) {
        Intrinsics.checkNotNullParameter(photopassLinkingValidator, "photopassLinkingValidator");
        return photopassLinkingValidator;
    }

    @Singleton
    @NotNull
    public final SharedPreferences provideSharedPreferences(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(...)");
        return defaultSharedPreferences;
    }

    @NotNull
    public final ARDataCacheManager providesARDataCacheManager(@NotNull Gson gson, @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        return new ARDataCacheManagerImpl(gson, sharedPreferences);
    }

    @Named("view_models")
    @NotNull
    protected final r1 providesARPlusExploreLensViewModel(@NotNull ARPlusExploreLensViewModel arPlusExploreLensViewModel) {
        Intrinsics.checkNotNullParameter(arPlusExploreLensViewModel, "arPlusExploreLensViewModel");
        return arPlusExploreLensViewModel;
    }

    @NotNull
    public final ARPlusLensInfoManager providesARPlusLensInfoManager(@NotNull ARPlusLensInfoManagerImpl arPlusLensInfoManager) {
        Intrinsics.checkNotNullParameter(arPlusLensInfoManager, "arPlusLensInfoManager");
        return arPlusLensInfoManager;
    }

    @Named("view_models")
    @NotNull
    protected final r1 providesARPlusLensPreviewViewModel(@NotNull ARPlusLensPreviewViewModel arPlusLensPreviewViewModel) {
        Intrinsics.checkNotNullParameter(arPlusLensPreviewViewModel, "arPlusLensPreviewViewModel");
        return arPlusLensPreviewViewModel;
    }

    @Named("view_models")
    @NotNull
    protected final r1 providesARPlusLensViewModel(@NotNull ARPlusLensViewModel arPlusLensViewModel) {
        Intrinsics.checkNotNullParameter(arPlusLensViewModel, "arPlusLensViewModel");
        return arPlusLensViewModel;
    }

    @Singleton
    @NotNull
    public final ArPlusConsentEntitlementApiClient providesArPlusConsentEntitlementApiClient(@NotNull ProxyFactory proxyFactory, @NotNull ArPlusConsentEntitlementApiClientImpl arPlusConsentEntitlementApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(arPlusConsentEntitlementApiClient, "arPlusConsentEntitlementApiClient");
        Object objCreateProxy = proxyFactory.createProxy(arPlusConsentEntitlementApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (ArPlusConsentEntitlementApiClient) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final PreviewWallApiClient providesAttractionPreviewWallApiClient(@NotNull ProxyFactory proxyFactory, @NotNull PreviewWallApiClientImpl attractionPreviewWallApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(attractionPreviewWallApiClient, "attractionPreviewWallApiClient");
        Object objCreateProxy = proxyFactory.createProxy(attractionPreviewWallApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (PreviewWallApiClient) objCreateProxy;
    }

    @NotNull
    public final AttractionPreviewWallManager providesAttractionPreviewWallManager(@NotNull AttractionPreviewWallManagerImpl attractionPreviewWallManager) {
        Intrinsics.checkNotNullParameter(attractionPreviewWallManager, "attractionPreviewWallManager");
        return attractionPreviewWallManager;
    }

    @Singleton
    @NotNull
    public final ARPlusBipaConsentApiClient providesBipaConsentApiClient(@NotNull ProxyFactory proxyFactory, @NotNull ARPlusBipaConsentApiClientImpl arPlusBipaConsentApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(arPlusBipaConsentApiClient, "arPlusBipaConsentApiClient");
        Object objCreateProxy = proxyFactory.createProxy(arPlusBipaConsentApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (ARPlusBipaConsentApiClient) objCreateProxy;
    }

    @NotNull
    public final ARPlusBipaConsentManager providesBipaConsentManager(@NotNull ARPlusBipaConsentManagerImpl arPlusBipaConsentManager) {
        Intrinsics.checkNotNullParameter(arPlusBipaConsentManager, "arPlusBipaConsentManager");
        return arPlusBipaConsentManager;
    }

    @Singleton
    @NotNull
    public final CBPhotoPassDocumentRepository<CBCameraScreenDocument> providesCBCameraScreenDocument(@NotNull CBARPlusDAO cbARPlusDAO) {
        Intrinsics.checkNotNullParameter(cbARPlusDAO, "cbARPlusDAO");
        return cbARPlusDAO.new CBARPlusCameraDAO();
    }

    @Singleton
    @NotNull
    public final CBPhotoPassDocumentRepository<CBARPlusConsentScreenDocument> providesCBConsentScreenDocument(@NotNull CBARPlusDAO cbARPlusDAO) {
        Intrinsics.checkNotNullParameter(cbARPlusDAO, "cbARPlusDAO");
        return cbARPlusDAO.new CBARPlusConsentDAO();
    }

    @Singleton
    @NotNull
    public final CBPhotoPassDocumentRepository<CBExpirationExtensionScreenDocument> providesCBExpirationExtensionScreenDocument(@NotNull CBExpirationExtensionDAO cbExpirationExtensionDAO) {
        Intrinsics.checkNotNullParameter(cbExpirationExtensionDAO, "cbExpirationExtensionDAO");
        return cbExpirationExtensionDAO.new CBExpirationScreenDAO();
    }

    @NotNull
    public final DPLBipaConsentEligibilityManager providesDPLBipaConsentEligibilityManager(@NotNull DPLBipaConsentEligibilityManagerImpl dplBipaConsentEligibilityManagerImpl) {
        Intrinsics.checkNotNullParameter(dplBipaConsentEligibilityManagerImpl, "dplBipaConsentEligibilityManagerImpl");
        return dplBipaConsentEligibilityManagerImpl;
    }

    @Singleton
    @NotNull
    public final EZPrintsUrlApiClient providesEZPrintsUrlApiClient(@NotNull ProxyFactory proxyFactory, @NotNull EZPrintsUrlApiClientImpl ezPrintsUrlApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(ezPrintsUrlApiClient, "ezPrintsUrlApiClient");
        Object objCreateProxy = proxyFactory.createProxy(ezPrintsUrlApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (EZPrintsUrlApiClient) objCreateProxy;
    }

    @NotNull
    public final EZPrintsUrlManager providesEZPrintsUrlManager(@NotNull EZPrintsUrlManagerImpl ezPrintsUrlManager) {
        Intrinsics.checkNotNullParameter(ezPrintsUrlManager, "ezPrintsUrlManager");
        return ezPrintsUrlManager;
    }

    @Singleton
    @NotNull
    public final EntitlementApiClient providesEntitlementApiClient(@NotNull ProxyFactory proxyFactory, @NotNull EntitlementApiClientImpl entitlementApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(entitlementApiClient, "entitlementApiClient");
        Object objCreateProxy = proxyFactory.createProxy(entitlementApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (EntitlementApiClient) objCreateProxy;
    }

    @NotNull
    public final EntitlementManager providesEntitlementManager(@NotNull ProxyFactory proxyFactory, @NotNull EntitlementManagerImpl entitlementManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(entitlementManager, "entitlementManager");
        Object objCreateProxy = proxyFactory.createProxy(entitlementManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (EntitlementManager) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final PhotoPassBannerHelper providesErrorBanner(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new PhotoPassBannerHelper(context);
    }

    @Singleton
    @NotNull
    public final ExtensionApiClient providesExtensionApiClient(@NotNull ProxyFactory proxyFactory, @NotNull ExtensionApiClientImpl extensionApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(extensionApiClient, "extensionApiClient");
        Object objCreateProxy = proxyFactory.createProxy(extensionApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (ExtensionApiClient) objCreateProxy;
    }

    @NotNull
    public final ExtensionManager providesExtensionManager(@NotNull ExtensionManagerImpl extensionManager) {
        Intrinsics.checkNotNullParameter(extensionManager, "extensionManager");
        return extensionManager;
    }

    @Singleton
    @NotNull
    public final GalleryApiClient providesGalleryApiClient(@NotNull ProxyFactory proxyFactory, @NotNull GalleryApiClientImpl galleryApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(galleryApiClient, "galleryApiClient");
        Object objCreateProxy = proxyFactory.createProxy(galleryApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (GalleryApiClient) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final GalleryDataHolder providesGalleryData() {
        return new GalleryDataHolder();
    }

    @NotNull
    public final PhotoPassGalleryInAppFiltering providesGalleryInAppFiltering(@NotNull GalleryManagerImpl galleryManager) {
        Intrinsics.checkNotNullParameter(galleryManager, "galleryManager");
        return galleryManager;
    }

    @NotNull
    public final GalleryManager providesGalleryManager(@NotNull ProxyFactory proxyFactory, @NotNull GalleryManagerImpl galleryManager) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(galleryManager, "galleryManager");
        Object objCreateProxy = proxyFactory.createProxy(galleryManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (GalleryManager) objCreateProxy;
    }

    @NotNull
    public final ImageDownloadManager providesImageDownloadManager(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ImageDownloadManagerImpl(context, 20L);
    }

    @NotNull
    public final FileManager providesLalSaveFileManager(@NotNull FileManagerImpl lalSaveFileManager) {
        Intrinsics.checkNotNullParameter(lalSaveFileManager, "lalSaveFileManager");
        return lalSaveFileManager;
    }

    @NotNull
    public final LensValidator providesLensValidator(@NotNull LensValidatorImpl lensValidator) {
        Intrinsics.checkNotNullParameter(lensValidator, "lensValidator");
        return lensValidator;
    }

    @Singleton
    @NotNull
    public final LexVASApiClient providesLexVasApiClient(@NotNull ProxyFactory proxyFactory, @NotNull LexVASApiClientImpl lexVASApiClient) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(lexVASApiClient, "lexVASApiClient");
        Object objCreateProxy = proxyFactory.createProxy(lexVASApiClient);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (LexVASApiClient) objCreateProxy;
    }

    @NotNull
    public final LexVASManager providesLexVasManager(@NotNull LexVASManagerImpl lexVASManager) {
        Intrinsics.checkNotNullParameter(lexVASManager, "lexVASManager");
        return lexVASManager;
    }

    @NotNull
    public final LoadingViewConfigBuilder providesLoadingViewConfigBuilder() {
        return new LoadingViewConfigBuilder(0, null, null, null, null, null, null, null, null, 511, null);
    }

    @NotNull
    public final LocationInteractor providesLocationInteractor(@NotNull LocationInteractorImpl locationInteractor) {
        Intrinsics.checkNotNullParameter(locationInteractor, "locationInteractor");
        return locationInteractor;
    }

    @NotNull
    public final PhotoPassDashboardManager providesPhotoPassDashboardManager(@NotNull PhotoPassDashboardManagerImpl photoPassDashboardManager) {
        Intrinsics.checkNotNullParameter(photoPassDashboardManager, "photoPassDashboardManager");
        return photoPassDashboardManager;
    }

    @NotNull
    public final PhotoPassServicesAnalyticsManager providesPhotoPassServicesAnalyticsManager(@NotNull PhotoPassServicesAnalyticsManagerImpl servicesAnalyticsManager, @NotNull ProxyFactory proxyFactory) {
        Intrinsics.checkNotNullParameter(servicesAnalyticsManager, "servicesAnalyticsManager");
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Object objCreateProxy = proxyFactory.createProxy(servicesAnalyticsManager);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (PhotoPassServicesAnalyticsManager) objCreateProxy;
    }

    @Singleton
    @NotNull
    public final CBPhotoPassDocumentRepository<CBActivationDocument> providesPhotopassActivationDocument(@NotNull CBPhotopassDAO cbPhotopassDAO) {
        Intrinsics.checkNotNullParameter(cbPhotopassDAO, "cbPhotopassDAO");
        return cbPhotopassDAO.new CBActivation();
    }

    @Named(PhotoPassExtensionsUtils.DAGGER_PHOTOPASS_DOC_ID)
    @NotNull
    public final String providesPhotopassDocId(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        String string = sharedPreferences.getString("PHOTOPASS_DOC", "FORMAL_DSCRIBE");
        return string == null ? "" : string;
    }

    @NotNull
    public final QRCodeGenerator providesQRCodeGenerator(@NotNull ae0.b qrCodeWriter, @NotNull p reader) {
        Intrinsics.checkNotNullParameter(qrCodeWriter, "qrCodeWriter");
        Intrinsics.checkNotNullParameter(reader, "reader");
        return new QRCodeGeneratorImpl(qrCodeWriter, reader);
    }

    @NotNull
    public final ae0.b providesQRCodeWriter() {
        return new ae0.b();
    }

    @NotNull
    public final ARPlusUnlockLensManager providesUnlockManager(@NotNull SharedPreferences preferences, @NotNull Gson gson) {
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        Intrinsics.checkNotNullParameter(gson, "gson");
        return new ARPlusUnlockLensManager(preferences, gson);
    }

    @NotNull
    public final UserInteractor providesUserInteractor(@NotNull UserInteractorImpl userInteractor) {
        Intrinsics.checkNotNullParameter(userInteractor, "userInteractor");
        return userInteractor;
    }

    @NotNull
    public final UserValidator providesUserValidator(@NotNull UserValidatorImpl userValidator) {
        Intrinsics.checkNotNullParameter(userValidator, "userValidator");
        return userValidator;
    }

    @NotNull
    public final p providesZxingReader() {
        return new com.google.zxing.k();
    }
}
