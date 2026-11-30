package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.activation.ui.EntitlementActivationActivity;
import com.disney.wdpro.photopasslib.activation.ui.EntitlementActivationFragment;
import com.disney.wdpro.photopasslib.activation.ui.EntitlementSingleActivationFragment;
import com.disney.wdpro.photopasslib.activation.ui.MultipleEntitlementActivationFragment;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensActivity;
import com.disney.wdpro.photopasslib.ar_plus.explore.presentation.ui.ARPlusExploreLensFragment;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ARPlusRestrictionsFragment;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensFragment;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensPreviewActivity;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensPreviewFragment;
import com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity;
import com.disney.wdpro.photopasslib.ezprint.ui.EzPrintActivity;
import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailFragment;
import com.disney.wdpro.photopasslib.gallery.detail.ui.PhotoPassDetailViewActivity;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryActivity;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryFragment;
import com.disney.wdpro.photopasslib.gallery.ui.missingphotos.PhotoPassMissingPhotosHelpActivity;
import com.disney.wdpro.photopasslib.gallery.ui.missingphotos.PhotoPassMissingPhotosHelpFragment;
import com.disney.wdpro.photopasslib.ui.activities.PhotoPassLinkingHubActivity;
import com.disney.wdpro.photopasslib.ui.linker.PhotoPassLinkingHubFragment;
import com.disney.wdpro.photopasslib.ui.linker.PhotoPassQRCodeFragment;
import com.disney.wdpro.photopasslib.ui.linker.PhotoPassTicketsPassesFragment;
import com.disney.wdpro.photopasslib.ui.linker.auto.PhotoPassIdScanFragment;
import com.disney.wdpro.photopasslib.ui.linker.manual.PhotoPassIdManualEntryFragment;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallActivity;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallFragment;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorActivity;
import com.disney.wdpro.photopasslib.vpw.AttractionPreviewWallPhotoSelectorFragment;
import com.disney.wdpro.photopasslib.vpw.PhotoPassVPWConfirmationDialog;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\u0011H'J\b\u0010\u0012\u001a\u00020\u0013H'J\b\u0010\u0014\u001a\u00020\u0015H'J\b\u0010\u0016\u001a\u00020\u0017H'J\b\u0010\u0018\u001a\u00020\u0019H'J\b\u0010\u001a\u001a\u00020\u001bH'J\b\u0010\u001c\u001a\u00020\u001dH'J\b\u0010\u001e\u001a\u00020\u001fH'J\b\u0010 \u001a\u00020!H'J\b\u0010\"\u001a\u00020#H'J\b\u0010$\u001a\u00020%H'J\b\u0010&\u001a\u00020'H'J\b\u0010(\u001a\u00020)H'J\b\u0010*\u001a\u00020+H'J\b\u0010,\u001a\u00020-H'J\b\u0010.\u001a\u00020/H'J\b\u00100\u001a\u000201H'J\b\u00102\u001a\u000203H'J\b\u00104\u001a\u000205H'J\b\u00106\u001a\u000207H'J\b\u00108\u001a\u000209H'J\b\u0010:\u001a\u00020;H'J\b\u0010<\u001a\u00020=H'J\b\u0010>\u001a\u00020?H'¨\u0006@"}, d2 = {"Lcom/disney/wdpro/photopasslib/di/PhotoPassInjectorModule;", "", "<init>", "()V", "contributeGalleryActivity", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryActivity;", "contributePhotoPassLinkingHubActivity", "Lcom/disney/wdpro/photopasslib/ui/activities/PhotoPassLinkingHubActivity;", "contributePhotoPassDetailViewActivity", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailViewActivity;", "contributePhotoPassMissingPhotosHelpActivity", "Lcom/disney/wdpro/photopasslib/gallery/ui/missingphotos/PhotoPassMissingPhotosHelpActivity;", "contributeEzPrintActivity", "Lcom/disney/wdpro/photopasslib/ezprint/ui/EzPrintActivity;", "contributeARPlusLensActivity", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensActivity;", "contributeARPlusLensPreviewActivity", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensPreviewActivity;", "contributeARPlusExploreLensActivity", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensActivity;", "contributeExtensionActivity", "Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionActivity;", "contributeEntitlementActionActivity", "Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationActivity;", "contributeAttractionPreviewWallActivity", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallActivity;", "contributeAttractionPreviewWallSelectorActivity", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorActivity;", "contributeGalleryFragment", "Lcom/disney/wdpro/photopasslib/gallery/ui/GalleryFragment;", "contributePhotoPassLinkingHubFragment", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassLinkingHubFragment;", "contributePhotoPassIdScanFragment", "Lcom/disney/wdpro/photopasslib/ui/linker/auto/PhotoPassIdScanFragment;", "contributePhotoPassIdManualFragment", "Lcom/disney/wdpro/photopasslib/ui/linker/manual/PhotoPassIdManualEntryFragment;", "contributePhotoPassQRCodeFragment", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassQRCodeFragment;", "contributePhotoPassTicketsPassesFragment", "Lcom/disney/wdpro/photopasslib/ui/linker/PhotoPassTicketsPassesFragment;", "contributePhotoPassDetailFragment", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/PhotoPassDetailFragment;", "contributePhotoPassMissingPhotosHelpFragment", "Lcom/disney/wdpro/photopasslib/gallery/ui/missingphotos/PhotoPassMissingPhotosHelpFragment;", "contributeARPlusLensFragment", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensFragment;", "contributeARPlusLensPreviewFragment", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/ARPlusLensPreviewFragment;", "contributeARPlusExploreLensFragment", "Lcom/disney/wdpro/photopasslib/ar_plus/explore/presentation/ui/ARPlusExploreLensFragment;", "contributeARPlusRestrictionsFragment", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ARPlusRestrictionsFragment;", "contributeEntitlementActionFragment", "Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementActivationFragment;", "contributeEntitlementSingleActivationFragment", "Lcom/disney/wdpro/photopasslib/activation/ui/EntitlementSingleActivationFragment;", "contributeEntitlementActivationFragment", "Lcom/disney/wdpro/photopasslib/activation/ui/MultipleEntitlementActivationFragment;", "contributeAttractionPreviewWallFragment", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallFragment;", "contributeAttractionPreviewWallSelectorFragment", "Lcom/disney/wdpro/photopasslib/vpw/AttractionPreviewWallPhotoSelectorFragment;", "contributeVPWConfirmationDialog", "Lcom/disney/wdpro/photopasslib/vpw/PhotoPassVPWConfirmationDialog;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PhotoPassInjectorModule {
    public static final int $stable = 0;

    @NotNull
    public abstract ARPlusExploreLensActivity contributeARPlusExploreLensActivity();

    @NotNull
    public abstract ARPlusExploreLensFragment contributeARPlusExploreLensFragment();

    @NotNull
    public abstract ARPlusLensActivity contributeARPlusLensActivity();

    @NotNull
    public abstract ARPlusLensFragment contributeARPlusLensFragment();

    @NotNull
    public abstract ARPlusLensPreviewActivity contributeARPlusLensPreviewActivity();

    @NotNull
    public abstract ARPlusLensPreviewFragment contributeARPlusLensPreviewFragment();

    @NotNull
    public abstract ARPlusRestrictionsFragment contributeARPlusRestrictionsFragment();

    @NotNull
    public abstract AttractionPreviewWallActivity contributeAttractionPreviewWallActivity();

    @NotNull
    public abstract AttractionPreviewWallFragment contributeAttractionPreviewWallFragment();

    @NotNull
    public abstract AttractionPreviewWallPhotoSelectorActivity contributeAttractionPreviewWallSelectorActivity();

    @NotNull
    public abstract AttractionPreviewWallPhotoSelectorFragment contributeAttractionPreviewWallSelectorFragment();

    @NotNull
    public abstract EntitlementActivationActivity contributeEntitlementActionActivity();

    @NotNull
    public abstract EntitlementActivationFragment contributeEntitlementActionFragment();

    @NotNull
    public abstract MultipleEntitlementActivationFragment contributeEntitlementActivationFragment();

    @NotNull
    public abstract EntitlementSingleActivationFragment contributeEntitlementSingleActivationFragment();

    @NotNull
    public abstract ExtensionActivity contributeExtensionActivity();

    @NotNull
    public abstract EzPrintActivity contributeEzPrintActivity();

    @NotNull
    public abstract GalleryActivity contributeGalleryActivity();

    @NotNull
    public abstract GalleryFragment contributeGalleryFragment();

    @NotNull
    public abstract PhotoPassDetailFragment contributePhotoPassDetailFragment();

    @NotNull
    public abstract PhotoPassDetailViewActivity contributePhotoPassDetailViewActivity();

    @NotNull
    public abstract PhotoPassIdManualEntryFragment contributePhotoPassIdManualFragment();

    @NotNull
    public abstract PhotoPassIdScanFragment contributePhotoPassIdScanFragment();

    @NotNull
    public abstract PhotoPassLinkingHubActivity contributePhotoPassLinkingHubActivity();

    @NotNull
    public abstract PhotoPassLinkingHubFragment contributePhotoPassLinkingHubFragment();

    @NotNull
    public abstract PhotoPassMissingPhotosHelpActivity contributePhotoPassMissingPhotosHelpActivity();

    @NotNull
    public abstract PhotoPassMissingPhotosHelpFragment contributePhotoPassMissingPhotosHelpFragment();

    @NotNull
    public abstract PhotoPassQRCodeFragment contributePhotoPassQRCodeFragment();

    @NotNull
    public abstract PhotoPassTicketsPassesFragment contributePhotoPassTicketsPassesFragment();

    @NotNull
    public abstract PhotoPassVPWConfirmationDialog contributeVPWConfirmationDialog();
}
