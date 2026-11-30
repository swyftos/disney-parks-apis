package com.disney.wdpro.dinecheckin.checkin.model;

import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState;", "", "<init>", "()V", "EnableBackButton", "ShowLoader", "ShowErrorBanner", "UserIdleTimeout", "CancelWalkUpSuccess", "ShowCancelWalkUpErrorBanner", "NavigateToCancelWalkUpError", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState$CancelWalkUpSuccess;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState$EnableBackButton;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState$NavigateToCancelWalkUpError;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState$ShowCancelWalkUpErrorBanner;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState$ShowErrorBanner;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState$ShowLoader;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState$UserIdleTimeout;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CheckInActivityState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState$CancelWalkUpSuccess;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CancelWalkUpSuccess extends CheckInActivityState {
        public static final int $stable = 0;

        @NotNull
        public static final CancelWalkUpSuccess INSTANCE = new CancelWalkUpSuccess();

        private CancelWalkUpSuccess() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState$EnableBackButton;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState;", "enable", "", "<init>", "(Z)V", "getEnable", "()Z", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class EnableBackButton extends CheckInActivityState {
        public static final int $stable = 0;
        private final boolean enable;

        public EnableBackButton(boolean z) {
            super(null);
            this.enable = z;
        }

        public final boolean getEnable() {
            return this.enable;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState$NavigateToCancelWalkUpError;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState;", ResortConfigurationModel.ERROR_KEY, "", "<init>", "(Ljava/lang/Throwable;)V", "getError", "()Ljava/lang/Throwable;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class NavigateToCancelWalkUpError extends CheckInActivityState {
        public static final int $stable = 8;

        @Nullable
        private final Throwable error;

        public NavigateToCancelWalkUpError(@Nullable Throwable th) {
            super(null);
            this.error = th;
        }

        @Nullable
        public final Throwable getError() {
            return this.error;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState$ShowCancelWalkUpErrorBanner;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState;", "model", "Lcom/disney/wdpro/dinecheckin/checkin/model/ShowErrorBannerModelWrapper;", ResortConfigurationModel.ERROR_KEY, "", "<init>", "(Lcom/disney/wdpro/dinecheckin/checkin/model/ShowErrorBannerModelWrapper;Ljava/lang/Throwable;)V", "getModel", "()Lcom/disney/wdpro/dinecheckin/checkin/model/ShowErrorBannerModelWrapper;", "getError", "()Ljava/lang/Throwable;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowCancelWalkUpErrorBanner extends CheckInActivityState {
        public static final int $stable = 8;

        @Nullable
        private final Throwable error;

        @NotNull
        private final ShowErrorBannerModelWrapper model;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowCancelWalkUpErrorBanner(@NotNull ShowErrorBannerModelWrapper showErrorBannerModelWrapper, @Nullable Throwable th) {
            super(null);
            Intrinsics.checkNotNullParameter(showErrorBannerModelWrapper, "model");
            this.model = showErrorBannerModelWrapper;
            this.error = th;
        }

        @Nullable
        public final Throwable getError() {
            return this.error;
        }

        @NotNull
        public final ShowErrorBannerModelWrapper getModel() {
            return this.model;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState$ShowErrorBanner;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState;", "model", "Lcom/disney/wdpro/dinecheckin/checkin/model/ShowErrorBannerModelWrapper;", "<init>", "(Lcom/disney/wdpro/dinecheckin/checkin/model/ShowErrorBannerModelWrapper;)V", "getModel", "()Lcom/disney/wdpro/dinecheckin/checkin/model/ShowErrorBannerModelWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowErrorBanner extends CheckInActivityState {
        public static final int $stable = 8;

        @NotNull
        private final ShowErrorBannerModelWrapper model;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowErrorBanner(@NotNull ShowErrorBannerModelWrapper showErrorBannerModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(showErrorBannerModelWrapper, "model");
            this.model = showErrorBannerModelWrapper;
        }

        @NotNull
        public final ShowErrorBannerModelWrapper getModel() {
            return this.model;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState$ShowLoader;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState;", "show", "", "<init>", "(Z)V", "getShow", "()Z", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ShowLoader extends CheckInActivityState {
        public static final int $stable = 0;
        private final boolean show;

        public ShowLoader(boolean z) {
            super(null);
            this.show = z;
        }

        public final boolean getShow() {
            return this.show;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState$UserIdleTimeout;", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInActivityState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UserIdleTimeout extends CheckInActivityState {
        public static final int $stable = 0;

        @NotNull
        public static final UserIdleTimeout INSTANCE = new UserIdleTimeout();

        private UserIdleTimeout() {
            super(null);
        }
    }

    public /* synthetic */ CheckInActivityState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CheckInActivityState() {
    }
}
