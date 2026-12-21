package com.go.disney.disneycruise.onboard.childpermission.ui.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ChildPermissionProcessViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u000b\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000eB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u000b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState;", "", "<init>", "()V", "Success", "GeneralError", "ForbiddenError", "RefreshData", "KeyAvailable", "KeyNotAvailable", "MinorPermissionFeatureNotEnable", "Loading", "PinFeatureFLow", "FeatureEnabled", "FeatureDisabled", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$FeatureDisabled;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$FeatureEnabled;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$ForbiddenError;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$GeneralError;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$KeyAvailable;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$KeyNotAvailable;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$Loading;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$MinorPermissionFeatureNotEnable;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$PinFeatureFLow;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$RefreshData;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$Success;", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class ChildPermissionProcessViewState {
    public /* synthetic */ ChildPermissionProcessViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: ChildPermissionProcessViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$Success;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState;", "<init>", "()V", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Success extends ChildPermissionProcessViewState {
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }
    }

    private ChildPermissionProcessViewState() {
    }

    /* JADX INFO: compiled from: ChildPermissionProcessViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$GeneralError;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState;", "<init>", "()V", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class GeneralError extends ChildPermissionProcessViewState {
        public static final GeneralError INSTANCE = new GeneralError();

        private GeneralError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChildPermissionProcessViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$ForbiddenError;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState;", "<init>", "()V", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class ForbiddenError extends ChildPermissionProcessViewState {
        public static final ForbiddenError INSTANCE = new ForbiddenError();

        private ForbiddenError() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChildPermissionProcessViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$RefreshData;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState;", "<init>", "()V", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class RefreshData extends ChildPermissionProcessViewState {
        public static final RefreshData INSTANCE = new RefreshData();

        private RefreshData() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChildPermissionProcessViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$KeyAvailable;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState;", "<init>", "()V", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class KeyAvailable extends ChildPermissionProcessViewState {
        public static final KeyAvailable INSTANCE = new KeyAvailable();

        private KeyAvailable() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChildPermissionProcessViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$KeyNotAvailable;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState;", "<init>", "()V", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class KeyNotAvailable extends ChildPermissionProcessViewState {
        public static final KeyNotAvailable INSTANCE = new KeyNotAvailable();

        private KeyNotAvailable() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChildPermissionProcessViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$MinorPermissionFeatureNotEnable;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState;", "<init>", "()V", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class MinorPermissionFeatureNotEnable extends ChildPermissionProcessViewState {
        public static final MinorPermissionFeatureNotEnable INSTANCE = new MinorPermissionFeatureNotEnable();

        private MinorPermissionFeatureNotEnable() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChildPermissionProcessViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$Loading;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState;", "<init>", "()V", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Loading extends ChildPermissionProcessViewState {
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChildPermissionProcessViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$PinFeatureFLow;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState;", "<init>", "()V", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class PinFeatureFLow extends ChildPermissionProcessViewState {
        public static final PinFeatureFLow INSTANCE = new PinFeatureFLow();

        private PinFeatureFLow() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChildPermissionProcessViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$FeatureEnabled;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState;", "<init>", "()V", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class FeatureEnabled extends ChildPermissionProcessViewState {
        public static final FeatureEnabled INSTANCE = new FeatureEnabled();

        private FeatureEnabled() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ChildPermissionProcessViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState$FeatureDisabled;", "Lcom/go/disney/disneycruise/onboard/childpermission/ui/model/ChildPermissionProcessViewState;", "<init>", "()V", "dcl-onboard-child-permissions_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class FeatureDisabled extends ChildPermissionProcessViewState {
        public static final FeatureDisabled INSTANCE = new FeatureDisabled();

        private FeatureDisabled() {
            super(null);
        }
    }
}
