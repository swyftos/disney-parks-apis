package com.disney.wdpro.mmdp.errors.banner;

import com.disney.wdpro.ma.support.banner.BaseBannerMessageType;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "Lcom/disney/wdpro/ma/support/banner/BaseBannerMessageType;", "withRetry", "", "<init>", "(Z)V", "General", "SomePassesHaveErrors", "NoGuestSelected", "CantChangeDesign", "ConnectionError", "MaxPartySelected", "FailToAddToWallet", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors$CantChangeDesign;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors$ConnectionError;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors$FailToAddToWallet;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors$General;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors$MaxPartySelected;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors$NoGuestSelected;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors$SomePassesHaveErrors;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public abstract class MmdpUiErrors extends BaseBannerMessageType {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors$CantChangeDesign;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class CantChangeDesign extends MmdpUiErrors {

        @NotNull
        public static final CantChangeDesign INSTANCE = new CantChangeDesign();

        private CantChangeDesign() {
            super(false, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors$ConnectionError;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class ConnectionError extends MmdpUiErrors {

        @NotNull
        public static final ConnectionError INSTANCE = new ConnectionError();

        private ConnectionError() {
            super(false, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors$FailToAddToWallet;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class FailToAddToWallet extends MmdpUiErrors {

        @NotNull
        public static final FailToAddToWallet INSTANCE = new FailToAddToWallet();

        private FailToAddToWallet() {
            super(true, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors$General;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "withRetry", "", "<init>", "(Z)V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class General extends MmdpUiErrors {
        public General() {
            this(false, 1, null);
        }

        public General(boolean z) {
            super(z, null);
        }

        public /* synthetic */ General(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors$MaxPartySelected;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class MaxPartySelected extends MmdpUiErrors {

        @NotNull
        public static final MaxPartySelected INSTANCE = new MaxPartySelected();

        private MaxPartySelected() {
            super(false, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors$NoGuestSelected;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class NoGuestSelected extends MmdpUiErrors {

        @NotNull
        public static final NoGuestSelected INSTANCE = new NoGuestSelected();

        private NoGuestSelected() {
            super(false, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors$SomePassesHaveErrors;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class SomePassesHaveErrors extends MmdpUiErrors {

        @NotNull
        public static final SomePassesHaveErrors INSTANCE = new SomePassesHaveErrors();

        private SomePassesHaveErrors() {
            super(false, null);
        }
    }

    public /* synthetic */ MmdpUiErrors(boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(z);
    }

    private MmdpUiErrors(boolean z) {
        super(z);
    }
}
