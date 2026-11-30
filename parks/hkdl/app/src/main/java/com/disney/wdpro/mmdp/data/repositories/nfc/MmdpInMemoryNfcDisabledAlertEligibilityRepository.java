package com.disney.wdpro.mmdp.data.repositories.nfc;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/repositories/nfc/MmdpInMemoryNfcDisabledAlertEligibilityRepository;", "Lcom/disney/wdpro/mmdp/data/repositories/nfc/MmdpNfcDisabledAlertEligibilityRepository;", "<init>", "()V", "isEligible", "", "setNfcDialogEligibility", "", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpInMemoryNfcDisabledAlertEligibilityRepository implements MmdpNfcDisabledAlertEligibilityRepository {
    private boolean isEligible = true;

    @Override // com.disney.wdpro.mmdp.data.repositories.nfc.MmdpNfcDisabledAlertEligibilityRepository
    /* JADX INFO: renamed from: isEligible, reason: from getter */
    public boolean getIsEligible() {
        return this.isEligible;
    }

    @Override // com.disney.wdpro.mmdp.data.repositories.nfc.MmdpNfcDisabledAlertEligibilityRepository
    public void setNfcDialogEligibility(boolean isEligible) {
        this.isEligible = isEligible;
    }
}
