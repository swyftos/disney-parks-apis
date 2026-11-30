package com.disney.wdpro.photopass_plus.di;

import com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityDLR;
import com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityWDW;
import com.disney.wdpro.photopass_plus.fragments.PhotoPassDownFragment;
import com.disney.wdpro.photopass_plus.fragments.PhotoPassOrderConfirmationFragment;
import com.disney.wdpro.photopass_plus.fragments.PhotoPassOrderSummaryFragment;
import com.disney.wdpro.photopass_plus.fragments.PhotoPassPaywallFragment;
import com.disney.wdpro.photopass_plus.fragments.PhotoPassTermsAndConditionsFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H'J\b\u0010\b\u001a\u00020\tH'J\b\u0010\n\u001a\u00020\u000bH'J\b\u0010\f\u001a\u00020\rH'J\b\u0010\u000e\u001a\u00020\u000fH'J\b\u0010\u0010\u001a\u00020\u0011H'¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/photopass_plus/di/PhotoPassPlusInjectorModule;", "", "<init>", "()V", "contributePhotoPassPlusActivityDLR", "Lcom/disney/wdpro/photopass_plus/activities/PhotoPassPlusActivityDLR;", "contributePhotoPassPlusActivityWDW", "Lcom/disney/wdpro/photopass_plus/activities/PhotoPassPlusActivityWDW;", "contributePhotoPassDownFragment", "Lcom/disney/wdpro/photopass_plus/fragments/PhotoPassDownFragment;", "contributePhotoPassOrderConfirmationFragment", "Lcom/disney/wdpro/photopass_plus/fragments/PhotoPassOrderConfirmationFragment;", "contributePhotoPassOrderSummaryFragment", "Lcom/disney/wdpro/photopass_plus/fragments/PhotoPassOrderSummaryFragment;", "contributePhotoPassPaywallFragment", "Lcom/disney/wdpro/photopass_plus/fragments/PhotoPassPaywallFragment;", "contributePhotoPassTermsAndConditionsFragment", "Lcom/disney/wdpro/photopass_plus/fragments/PhotoPassTermsAndConditionsFragment;", "photopass-plus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PhotoPassPlusInjectorModule {
    @NotNull
    public abstract PhotoPassDownFragment contributePhotoPassDownFragment();

    @NotNull
    public abstract PhotoPassOrderConfirmationFragment contributePhotoPassOrderConfirmationFragment();

    @NotNull
    public abstract PhotoPassOrderSummaryFragment contributePhotoPassOrderSummaryFragment();

    @NotNull
    public abstract PhotoPassPaywallFragment contributePhotoPassPaywallFragment();

    @NotNull
    public abstract PhotoPassPlusActivityDLR contributePhotoPassPlusActivityDLR();

    @NotNull
    public abstract PhotoPassPlusActivityWDW contributePhotoPassPlusActivityWDW();

    @NotNull
    public abstract PhotoPassTermsAndConditionsFragment contributePhotoPassTermsAndConditionsFragment();
}
