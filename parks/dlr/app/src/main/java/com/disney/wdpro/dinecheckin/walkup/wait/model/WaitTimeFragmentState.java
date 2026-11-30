package com.disney.wdpro.dinecheckin.walkup.wait.model;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.dine.adapter.model.LocationServicesRecyclerModel;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState;", "", "<init>", "()V", "RequestLocationPermission", "DisplayWaitTime", "UpdateWaitTime", "DisplayWaitTimeError", "DisplayLoader", "DisplayConflicts", "DisplayError", "DisplayLocationPermission", "SetIdleTimeLimit", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayConflicts;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayError;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayLoader;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayLocationPermission;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayWaitTime;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayWaitTimeError;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$RequestLocationPermission;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$SetIdleTimeLimit;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$UpdateWaitTime;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class WaitTimeFragmentState {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayConflicts;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState;", "model", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/ConflictWalkUpModelWrapper;", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/model/ConflictWalkUpModelWrapper;)V", "getModel", "()Lcom/disney/wdpro/dinecheckin/walkup/wait/model/ConflictWalkUpModelWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisplayConflicts extends WaitTimeFragmentState {
        public static final int $stable = 8;

        @NotNull
        private final ConflictWalkUpModelWrapper model;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayConflicts(@NotNull ConflictWalkUpModelWrapper conflictWalkUpModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(conflictWalkUpModelWrapper, "model");
            this.model = conflictWalkUpModelWrapper;
        }

        @NotNull
        public final ConflictWalkUpModelWrapper getModel() {
            return this.model;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayError;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState;", "Lcom/disney/wdpro/commons/adapter/g;", "model", "", CheckInServiceConstantsKt.PROPERTY_TITLE, "<init>", "(Lcom/disney/wdpro/commons/adapter/g;Ljava/lang/String;)V", "Lcom/disney/wdpro/commons/adapter/g;", "getModel", "()Lcom/disney/wdpro/commons/adapter/g;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisplayError extends WaitTimeFragmentState {
        public static final int $stable = 8;

        @NotNull
        private final g model;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayError(@NotNull g gVar, @NotNull String str) {
            super(null);
            Intrinsics.checkNotNullParameter(gVar, "model");
            Intrinsics.checkNotNullParameter(str, CheckInServiceConstantsKt.PROPERTY_TITLE);
            this.model = gVar;
            this.title = str;
        }

        @NotNull
        public final g getModel() {
            return this.model;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayLoader;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState;", "Lcom/disney/wdpro/commons/adapter/g;", "model", "<init>", "(Lcom/disney/wdpro/commons/adapter/g;)V", "Lcom/disney/wdpro/commons/adapter/g;", "getModel", "()Lcom/disney/wdpro/commons/adapter/g;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisplayLoader extends WaitTimeFragmentState {
        public static final int $stable = 8;

        @NotNull
        private final g model;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayLoader(@NotNull g gVar) {
            super(null);
            Intrinsics.checkNotNullParameter(gVar, "model");
            this.model = gVar;
        }

        @NotNull
        public final g getModel() {
            return this.model;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayLocationPermission;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState;", "model", "Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LocationServicesRecyclerModel;", "<init>", "(Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LocationServicesRecyclerModel;)V", "getModel", "()Lcom/disney/wdpro/dinecheckin/dine/adapter/model/LocationServicesRecyclerModel;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisplayLocationPermission extends WaitTimeFragmentState {
        public static final int $stable = 8;

        @NotNull
        private final LocationServicesRecyclerModel model;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayLocationPermission(@NotNull LocationServicesRecyclerModel locationServicesRecyclerModel) {
            super(null);
            Intrinsics.checkNotNullParameter(locationServicesRecyclerModel, "model");
            this.model = locationServicesRecyclerModel;
        }

        @NotNull
        public final LocationServicesRecyclerModel getModel() {
            return this.model;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayWaitTime;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState;", "model", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentModelWrapper;", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentModelWrapper;)V", "getModel", "()Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentModelWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisplayWaitTime extends WaitTimeFragmentState {
        public static final int $stable = 8;

        @NotNull
        private final WaitTimeFragmentModelWrapper model;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayWaitTime(@NotNull WaitTimeFragmentModelWrapper waitTimeFragmentModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(waitTimeFragmentModelWrapper, "model");
            this.model = waitTimeFragmentModelWrapper;
        }

        @NotNull
        public final WaitTimeFragmentModelWrapper getModel() {
            return this.model;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$DisplayWaitTimeError;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState;", "errorTitle", "", "errorMessage", "model", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentModelWrapper;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentModelWrapper;)V", "getErrorTitle", "()Ljava/lang/String;", "getErrorMessage", "getModel", "()Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentModelWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DisplayWaitTimeError extends WaitTimeFragmentState {
        public static final int $stable = 8;

        @NotNull
        private final String errorMessage;

        @NotNull
        private final String errorTitle;

        @NotNull
        private final WaitTimeFragmentModelWrapper model;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DisplayWaitTimeError(@NotNull String str, @NotNull String str2, @NotNull WaitTimeFragmentModelWrapper waitTimeFragmentModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "errorTitle");
            Intrinsics.checkNotNullParameter(str2, "errorMessage");
            Intrinsics.checkNotNullParameter(waitTimeFragmentModelWrapper, "model");
            this.errorTitle = str;
            this.errorMessage = str2;
            this.model = waitTimeFragmentModelWrapper;
        }

        @NotNull
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @NotNull
        public final String getErrorTitle() {
            return this.errorTitle;
        }

        @NotNull
        public final WaitTimeFragmentModelWrapper getModel() {
            return this.model;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$RequestLocationPermission;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState;", "<init>", "()V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RequestLocationPermission extends WaitTimeFragmentState {
        public static final int $stable = 0;

        @NotNull
        public static final RequestLocationPermission INSTANCE = new RequestLocationPermission();

        private RequestLocationPermission() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$SetIdleTimeLimit;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState;", "idleTimeLimit", "", "<init>", "(I)V", "getIdleTimeLimit", "()I", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SetIdleTimeLimit extends WaitTimeFragmentState {
        public static final int $stable = 0;
        private final int idleTimeLimit;

        public SetIdleTimeLimit(int i) {
            super(null);
            this.idleTimeLimit = i;
        }

        public final int getIdleTimeLimit() {
            return this.idleTimeLimit;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState$UpdateWaitTime;", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentState;", "model", "Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentModelWrapper;", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentModelWrapper;)V", "getModel", "()Lcom/disney/wdpro/dinecheckin/walkup/wait/model/WaitTimeFragmentModelWrapper;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class UpdateWaitTime extends WaitTimeFragmentState {
        public static final int $stable = 8;

        @NotNull
        private final WaitTimeFragmentModelWrapper model;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateWaitTime(@NotNull WaitTimeFragmentModelWrapper waitTimeFragmentModelWrapper) {
            super(null);
            Intrinsics.checkNotNullParameter(waitTimeFragmentModelWrapper, "model");
            this.model = waitTimeFragmentModelWrapper;
        }

        @NotNull
        public final WaitTimeFragmentModelWrapper getModel() {
            return this.model;
        }
    }

    public /* synthetic */ WaitTimeFragmentState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private WaitTimeFragmentState() {
    }
}
