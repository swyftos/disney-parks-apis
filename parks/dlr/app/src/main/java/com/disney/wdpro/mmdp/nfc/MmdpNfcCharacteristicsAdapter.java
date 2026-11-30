package com.disney.wdpro.mmdp.nfc;

import android.nfc.NfcAdapter;
import android.nfc.NfcManager;
import androidx.appcompat.app.d;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.domain.repository.MmdpDeviceNfcCharacteristics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mmdp/nfc/MmdpNfcCharacteristicsAdapter;", "Lcom/disney/wdpro/mmdp/domain/repository/MmdpDeviceNfcCharacteristics;", "Landroidx/appcompat/app/d;", "activity", "<init>", "(Landroidx/appcompat/app/d;)V", "Landroid/nfc/NfcAdapter;", "nfcAdapter", "Landroid/nfc/NfcAdapter;", "", "isNfcEnabled", "()Ljava/lang/Boolean;", "isNfcCapable", "()Z", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpNfcCharacteristicsAdapter implements MmdpDeviceNfcCharacteristics {

    @Nullable
    private final NfcAdapter nfcAdapter;

    public MmdpNfcCharacteristicsAdapter(@NotNull d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Object systemService = dVar.getSystemService("nfc");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.nfc.NfcManager");
        this.nfcAdapter = ((NfcManager) systemService).getDefaultAdapter();
    }

    @Override // com.disney.wdpro.mmdp.domain.repository.MmdpDeviceNfcCharacteristics
    public boolean isNfcCapable() {
        return this.nfcAdapter != null;
    }

    @Override // com.disney.wdpro.mmdp.domain.repository.MmdpDeviceNfcCharacteristics
    @Nullable
    public Boolean isNfcEnabled() {
        NfcAdapter nfcAdapter = this.nfcAdapter;
        if (nfcAdapter != null) {
            return Boolean.valueOf(nfcAdapter.isEnabled());
        }
        return null;
    }
}
