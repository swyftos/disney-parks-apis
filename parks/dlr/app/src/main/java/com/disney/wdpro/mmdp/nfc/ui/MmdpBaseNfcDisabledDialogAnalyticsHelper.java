package com.disney.wdpro.mmdp.nfc.ui;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.mmdp.common.analytics.MmdpBaseAnalytics;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00102\u00020\u00012\u00020\u0002:\u0001\u0010B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/mmdp/nfc/ui/MmdpBaseNfcDisabledDialogAnalyticsHelper;", "Lcom/disney/wdpro/mmdp/common/analytics/MmdpBaseAnalytics;", "Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogAnalyticsHelper;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "", "callingClass", "pageName", "<init>", "(Lcom/disney/wdpro/analytics/k;Ljava/lang/String;Ljava/lang/String;)V", "", "trackNfcDialogState", "()V", "trackNfcDialogSettingsAction", "trackNfcDialogCloseAction", "Ljava/lang/String;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpBaseNfcDisabledDialogAnalyticsHelper extends MmdpBaseAnalytics implements MmdpNfcDisabledDialogAnalyticsHelper {

    @NotNull
    private static final String NFC_DIALOG_CLOSE_ACTION = "NFCOff_Close";

    @NotNull
    private static final String NFC_DIALOG_SETTINGS_ACTION = "NFCOff_Settings";

    @NotNull
    private final String callingClass;

    @NotNull
    private final String pageName;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MmdpBaseNfcDisabledDialogAnalyticsHelper(@NotNull k kVar, @NotNull String str, @NotNull String str2) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(str, "callingClass");
        Intrinsics.checkNotNullParameter(str2, "pageName");
        this.callingClass = str;
        this.pageName = str2;
    }

    @Override // com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogAnalyticsHelper
    public void trackNfcDialogCloseAction() {
        getAnalyticsHelper().b(NFC_DIALOG_CLOSE_ACTION, MmdpBaseAnalytics.getDefaultAnalyticsMap$default(this, null, 1, null));
    }

    @Override // com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogAnalyticsHelper
    public void trackNfcDialogSettingsAction() {
        getAnalyticsHelper().b(NFC_DIALOG_SETTINGS_ACTION, MmdpBaseAnalytics.getDefaultAnalyticsMap$default(this, null, 1, null));
    }

    @Override // com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogAnalyticsHelper
    public void trackNfcDialogState() {
        getAnalyticsHelper().d(this.pageName, this.callingClass, MmdpBaseAnalytics.getDefaultAnalyticsMap$default(this, null, 1, null));
    }
}
