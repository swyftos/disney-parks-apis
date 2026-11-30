package com.disney.wdpro.ma.das.ui.common.config;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.das.ui.booking.party_selection.config.DasBookingPartyScreenConfig;
import com.disney.wdpro.ma.das.ui.booking.primary_selection.config.DasPrimarySelectionScreenConfig;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.config.DasCancelPartyScreenConfig;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/common/config/DefaultDasFlowConfiguration;", "Lcom/disney/wdpro/ma/das/ui/common/config/DasFlowConfiguration;", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "dasDestination", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/config/DasCancelPartyScreenConfig;", "cancelPartyScreenConfig", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/config/DasCancelPartyScreenConfig;", "getCancelPartyScreenConfig", "()Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/config/DasCancelPartyScreenConfig;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/config/DasBookingPartyScreenConfig;", "bookingPartyScreenConfig", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/config/DasBookingPartyScreenConfig;", "getBookingPartyScreenConfig", "()Lcom/disney/wdpro/ma/das/ui/booking/party_selection/config/DasBookingPartyScreenConfig;", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/config/DasPrimarySelectionScreenConfig;", "primarySelectionScreenConfig", "Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/config/DasPrimarySelectionScreenConfig;", "getPrimarySelectionScreenConfig", "()Lcom/disney/wdpro/ma/das/ui/booking/primary_selection/config/DasPrimarySelectionScreenConfig;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
public final class DefaultDasFlowConfiguration implements DasFlowConfiguration {
    public static final int $stable = 0;

    @NotNull
    private final DasBookingPartyScreenConfig bookingPartyScreenConfig;

    @NotNull
    private final DasCancelPartyScreenConfig cancelPartyScreenConfig;

    @NotNull
    private final DasPrimarySelectionScreenConfig primarySelectionScreenConfig;

    @Metadata(k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DasDestination.values().length];
            try {
                iArr[DasDestination.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DasDestination.WDW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DasDestination.HKDL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DasDestination.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Inject
    public DefaultDasFlowConfiguration(@NotNull DasDestination dasDestination, @NotNull o oVar) throws NoWhenBranchMatchedException {
        DasCancelPartyScreenConfig dasCancelPartyScreenConfig;
        DasBookingPartyScreenConfig dasBookingPartyScreenConfig;
        DasPrimarySelectionScreenConfig dasPrimarySelectionScreenConfig;
        Intrinsics.checkNotNullParameter(dasDestination, "dasDestination");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i = iArr[dasDestination.ordinal()];
        if (i == 1) {
            dasCancelPartyScreenConfig = new DasCancelPartyScreenConfig(true);
        } else if (i == 2) {
            dasCancelPartyScreenConfig = new DasCancelPartyScreenConfig(false);
        } else if (i == 3) {
            dasCancelPartyScreenConfig = new DasCancelPartyScreenConfig(true);
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(new IllegalStateException("Park destinationCode is UNKNOWN"));
            dasCancelPartyScreenConfig = new DasCancelPartyScreenConfig(false);
        }
        this.cancelPartyScreenConfig = dasCancelPartyScreenConfig;
        int i2 = iArr[dasDestination.ordinal()];
        if (i2 == 1) {
            dasBookingPartyScreenConfig = new DasBookingPartyScreenConfig(true);
        } else if (i2 == 2) {
            dasBookingPartyScreenConfig = new DasBookingPartyScreenConfig(false);
        } else if (i2 == 3) {
            dasBookingPartyScreenConfig = new DasBookingPartyScreenConfig(true);
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(new IllegalStateException("Park destinationCode is UNKNOWN"));
            dasBookingPartyScreenConfig = new DasBookingPartyScreenConfig(false);
        }
        this.bookingPartyScreenConfig = dasBookingPartyScreenConfig;
        int i3 = iArr[dasDestination.ordinal()];
        if (i3 == 1) {
            dasPrimarySelectionScreenConfig = new DasPrimarySelectionScreenConfig(true);
        } else if (i3 == 2) {
            dasPrimarySelectionScreenConfig = new DasPrimarySelectionScreenConfig(false);
        } else if (i3 == 3) {
            dasPrimarySelectionScreenConfig = new DasPrimarySelectionScreenConfig(true);
        } else {
            if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            oVar.recordHandledException(new IllegalStateException("Park destinationCode is UNKNOWN"));
            dasPrimarySelectionScreenConfig = new DasPrimarySelectionScreenConfig(false);
        }
        this.primarySelectionScreenConfig = dasPrimarySelectionScreenConfig;
    }

    @Override // com.disney.wdpro.ma.das.ui.common.config.DasFlowConfiguration
    @NotNull
    public DasBookingPartyScreenConfig getBookingPartyScreenConfig() {
        return this.bookingPartyScreenConfig;
    }

    @Override // com.disney.wdpro.ma.das.ui.common.config.DasFlowConfiguration
    @NotNull
    public DasCancelPartyScreenConfig getCancelPartyScreenConfig() {
        return this.cancelPartyScreenConfig;
    }

    @Override // com.disney.wdpro.ma.das.ui.common.config.DasFlowConfiguration
    @NotNull
    public DasPrimarySelectionScreenConfig getPrimarySelectionScreenConfig() {
        return this.primarySelectionScreenConfig;
    }
}
