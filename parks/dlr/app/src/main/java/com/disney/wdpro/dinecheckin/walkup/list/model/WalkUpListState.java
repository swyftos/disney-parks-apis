package com.disney.wdpro.dinecheckin.walkup.list.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState;", "", "<init>", "()V", "DisplayProgressWheel", "HideProgressWheel", "RequestLocationPermission", "DisplayWalkUpList", "DisplayErrorBanner", "DisplayLocationPermission", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState$DisplayErrorBanner;", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState$DisplayLocationPermission;", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState$DisplayProgressWheel;", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState$DisplayWalkUpList;", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState$HideProgressWheel;", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState$RequestLocationPermission;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class WalkUpListState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState$DisplayErrorBanner;", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState;", "errorMessage", "", "errorTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "getErrorTitle", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisplayErrorBanner extends WalkUpListState {
        public static final int $stable = 0;

        @NotNull
        private final String errorMessage;

        @NotNull
        private final String errorTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayErrorBanner(@NotNull String str, @NotNull String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "errorMessage");
            Intrinsics.checkNotNullParameter(str2, "errorTitle");
            this.errorMessage = str;
            this.errorTitle = str2;
        }

        @NotNull
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @NotNull
        public final String getErrorTitle() {
            return this.errorTitle;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState$DisplayLocationPermission;", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState;", "modelWrapper", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListModelWrapper;", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListModelWrapper;)V", "getModelWrapper", "()Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListModelWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisplayLocationPermission extends WalkUpListState {
        public static final int $stable = 8;

        @NotNull
        private final WalkUpListModelWrapper modelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayLocationPermission(@NotNull WalkUpListModelWrapper walkUpListModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(walkUpListModelWrapper, "modelWrapper");
            this.modelWrapper = walkUpListModelWrapper;
        }

        @NotNull
        public final WalkUpListModelWrapper getModelWrapper() {
            return this.modelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState$DisplayProgressWheel;", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisplayProgressWheel extends WalkUpListState {
        public static final int $stable = 0;

        @NotNull
        public static final DisplayProgressWheel INSTANCE = new DisplayProgressWheel();

        private DisplayProgressWheel() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState$DisplayWalkUpList;", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState;", "modelWrapper", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListModelWrapper;", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListModelWrapper;)V", "getModelWrapper", "()Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListModelWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisplayWalkUpList extends WalkUpListState {
        public static final int $stable = 8;

        @NotNull
        private final WalkUpListModelWrapper modelWrapper;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayWalkUpList(@NotNull WalkUpListModelWrapper walkUpListModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(walkUpListModelWrapper, "modelWrapper");
            this.modelWrapper = walkUpListModelWrapper;
        }

        @NotNull
        public final WalkUpListModelWrapper getModelWrapper() {
            return this.modelWrapper;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState$HideProgressWheel;", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HideProgressWheel extends WalkUpListState {
        public static final int $stable = 0;

        @NotNull
        public static final HideProgressWheel INSTANCE = new HideProgressWheel();

        private HideProgressWheel() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState$RequestLocationPermission;", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RequestLocationPermission extends WalkUpListState {
        public static final int $stable = 0;

        @NotNull
        public static final RequestLocationPermission INSTANCE = new RequestLocationPermission();

        private RequestLocationPermission() {
            super(null);
        }
    }

    public /* synthetic */ WalkUpListState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private WalkUpListState() {
    }
}
