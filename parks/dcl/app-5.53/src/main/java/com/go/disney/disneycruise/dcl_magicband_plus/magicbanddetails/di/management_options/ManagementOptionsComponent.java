package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.reporting.di.ReportingModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.assets.HawkeyeAssetsModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.manage.HawkeyeChangeThemeUseCaseModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.mbp_update.HawkeyeMBPlusUpdateModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.pairing.HawkeyeHeadlessModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.settings_modal.PhysicalDeviceUseCaseModule;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalFragment;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateFragment;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFragment;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.confirmation.HawkeyeLinkingConfirmationFragment;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import dagger.Component;
import kotlin.Metadata;

/* JADX INFO: compiled from: ManagementOptionsComponent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Component(dependencies = {DclOnBoardCommonsComponent.class}, modules = {HawkeyeAssetsModule.class, ManagementOptionsModule.class, HawkeyeSingleCoroutineJobManagerModule.class, HawkeyeHeadlessModule.class, HawkeyeMBPlusUpdateModule.class, PhysicalDeviceUseCaseModule.class, HawkeyeChangeThemeUseCaseModule.class, HawkeyeManageMagicBandPlusUseCaseModule.class, ReportingModule.class})
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/di/management_options/ManagementOptionsComponent;", "", "inject", "", "magicbandLandingFragment", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicbandLandingFragment;", "pairingFragment", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/HawkeyePairingFragment;", "settingsModalFragment", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/settings/HawkeyeSettingsModalFragment;", "magicBandPlusUpdateFragment", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeMagicBandPlusUpdateFragment;", "hawkeyeLinkingConfirmationFragment", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/pairing/confirmation/HawkeyeLinkingConfirmationFragment;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public interface ManagementOptionsComponent {
    void inject(MagicbandLandingFragment magicbandLandingFragment);

    void inject(HawkeyeSettingsModalFragment settingsModalFragment);

    void inject(HawkeyeMagicBandPlusUpdateFragment magicBandPlusUpdateFragment);

    void inject(HawkeyePairingFragment pairingFragment);

    void inject(HawkeyeLinkingConfirmationFragment hawkeyeLinkingConfirmationFragment);
}
