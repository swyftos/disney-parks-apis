package com.disney.wdpro.ma.orion.compose.ui.common.banner;

import com.coroutines.MMEConstants;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.orion.compose.ui.common.model.OrionRetryBannerModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/banner/BannerState;", "", "InteractiveBanner", "RetryBanner", "Lcom/disney/wdpro/ma/orion/compose/ui/common/banner/BannerState$InteractiveBanner;", "Lcom/disney/wdpro/ma/orion/compose/ui/common/banner/BannerState$RetryBanner;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface BannerState {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/banner/BannerState$InteractiveBanner;", "Lcom/disney/wdpro/ma/orion/compose/ui/common/banner/BannerState;", "errorBannerConfig", "Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;)V", "getErrorBannerConfig", "()Lcom/disney/wdpro/ma/jetpack/compose/composable/error_banner/MABannerConfig;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class InteractiveBanner implements BannerState {
        public static final int $stable = MABannerConfig.$stable;

        @NotNull
        private final MABannerConfig errorBannerConfig;

        public InteractiveBanner(@NotNull MABannerConfig mABannerConfig) {
            Intrinsics.checkNotNullParameter(mABannerConfig, "errorBannerConfig");
            this.errorBannerConfig = mABannerConfig;
        }

        public static /* synthetic */ InteractiveBanner copy$default(InteractiveBanner interactiveBanner, MABannerConfig mABannerConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                mABannerConfig = interactiveBanner.errorBannerConfig;
            }
            return interactiveBanner.copy(mABannerConfig);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MABannerConfig getErrorBannerConfig() {
            return this.errorBannerConfig;
        }

        @NotNull
        public final InteractiveBanner copy(@NotNull MABannerConfig errorBannerConfig) {
            Intrinsics.checkNotNullParameter(errorBannerConfig, "errorBannerConfig");
            return new InteractiveBanner(errorBannerConfig);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InteractiveBanner) && Intrinsics.areEqual(this.errorBannerConfig, ((InteractiveBanner) other).errorBannerConfig);
        }

        @NotNull
        public final MABannerConfig getErrorBannerConfig() {
            return this.errorBannerConfig;
        }

        public int hashCode() {
            return this.errorBannerConfig.hashCode();
        }

        @NotNull
        public String toString() {
            return "InteractiveBanner(errorBannerConfig=" + this.errorBannerConfig + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/banner/BannerState$RetryBanner;", "Lcom/disney/wdpro/ma/orion/compose/ui/common/banner/BannerState;", MMEConstants.ML_MODEL, "Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionRetryBannerModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionRetryBannerModel;)V", "getModel", "()Lcom/disney/wdpro/ma/orion/compose/ui/common/model/OrionRetryBannerModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RetryBanner implements BannerState {
        public static final int $stable = 8;

        @NotNull
        private final OrionRetryBannerModel model;

        public RetryBanner(@NotNull OrionRetryBannerModel orionRetryBannerModel) {
            Intrinsics.checkNotNullParameter(orionRetryBannerModel, MMEConstants.ML_MODEL);
            this.model = orionRetryBannerModel;
        }

        public static /* synthetic */ RetryBanner copy$default(RetryBanner retryBanner, OrionRetryBannerModel orionRetryBannerModel, int i, Object obj) {
            if ((i & 1) != 0) {
                orionRetryBannerModel = retryBanner.model;
            }
            return retryBanner.copy(orionRetryBannerModel);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionRetryBannerModel getModel() {
            return this.model;
        }

        @NotNull
        public final RetryBanner copy(@NotNull OrionRetryBannerModel model) {
            Intrinsics.checkNotNullParameter(model, MMEConstants.ML_MODEL);
            return new RetryBanner(model);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RetryBanner) && Intrinsics.areEqual(this.model, ((RetryBanner) other).model);
        }

        @NotNull
        public final OrionRetryBannerModel getModel() {
            return this.model;
        }

        public int hashCode() {
            return this.model.hashCode();
        }

        @NotNull
        public String toString() {
            return "RetryBanner(model=" + this.model + ")";
        }
    }
}
