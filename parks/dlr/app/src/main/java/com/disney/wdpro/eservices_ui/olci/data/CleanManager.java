package com.disney.wdpro.eservices_ui.olci.data;

import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.content.StaticContentLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.payment.PaymentSessionLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/CleanManager;", "", "checkInLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "staticContentLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/StaticContentLocalDataSource;", "profileLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;", "paymentSessionLocalDataSource", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/payment/PaymentSessionLocalDataSource;", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/content/StaticContentLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/profile/ProfileLocalDataSource;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/payment/PaymentSessionLocalDataSource;)V", "cleanDataSources", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CleanManager {
    public static final int $stable = 0;

    @NotNull
    private final CheckInLocalDataSource checkInLocalDataSource;

    @NotNull
    private final PaymentSessionLocalDataSource paymentSessionLocalDataSource;

    @NotNull
    private final ProfileLocalDataSource profileLocalDataSource;

    @NotNull
    private final StaticContentLocalDataSource staticContentLocalDataSource;

    public CleanManager(@NotNull CheckInLocalDataSource checkInLocalDataSource, @NotNull StaticContentLocalDataSource staticContentLocalDataSource, @NotNull ProfileLocalDataSource profileLocalDataSource, @NotNull PaymentSessionLocalDataSource paymentSessionLocalDataSource) {
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataSource");
        Intrinsics.checkNotNullParameter(staticContentLocalDataSource, "staticContentLocalDataSource");
        Intrinsics.checkNotNullParameter(profileLocalDataSource, "profileLocalDataSource");
        Intrinsics.checkNotNullParameter(paymentSessionLocalDataSource, "paymentSessionLocalDataSource");
        this.checkInLocalDataSource = checkInLocalDataSource;
        this.staticContentLocalDataSource = staticContentLocalDataSource;
        this.profileLocalDataSource = profileLocalDataSource;
        this.paymentSessionLocalDataSource = paymentSessionLocalDataSource;
    }

    public final void cleanDataSources() {
        this.checkInLocalDataSource.clearDataSource();
        this.staticContentLocalDataSource.clearDataSource();
        this.profileLocalDataSource.clearDataSource();
        this.paymentSessionLocalDataSource.clearDataSource();
    }
}
