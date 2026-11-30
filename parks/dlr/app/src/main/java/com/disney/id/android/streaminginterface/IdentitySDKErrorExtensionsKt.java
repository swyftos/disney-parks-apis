package com.disney.id.android.streaminginterface;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.error.IdentitySDKError;
import com.disney.id.android.error.IdentitySDKErrorCode;
import com.disney.id.android.model.CommonError;
import com.disney.id.android.model.ErrorCode;
import com.disney.id.android.model.ErrorContext;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toCommonError", "Lcom/disney/id/android/model/CommonError;", "Lcom/disney/id/android/error/IdentitySDKError;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class IdentitySDKErrorExtensionsKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IdentitySDKErrorCode.values().length];
            try {
                iArr[IdentitySDKErrorCode.INVALID_LOCATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IdentitySDKErrorCode.NO_CONNECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IdentitySDKErrorCode.TIMED_OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IdentitySDKErrorCode.INVALID_VALUE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IdentitySDKErrorCode.GUEST_MISSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[IdentitySDKErrorCode.UNAUTHORIZED_CLIENT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[IdentitySDKErrorCode.ACCESS_DENIED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[IdentitySDKErrorCode.LOW_TRUST.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[IdentitySDKErrorCode.SLOW_DOWN.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[IdentitySDKErrorCode.SERVICE_FAILURE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[IdentitySDKErrorCode.DEVICE_REQUIRED.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[IdentitySDKErrorCode.DEVICE_MISSING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final CommonError toCommonError(@NotNull IdentitySDKError identitySDKError) {
        ErrorCode errorCode;
        Intrinsics.checkNotNullParameter(identitySDKError, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[identitySDKError.getCode().ordinal()]) {
            case 1:
                errorCode = ErrorCode.LocationNotAllowed;
                break;
            case 2:
            case 3:
                errorCode = ErrorCode.NetworkConnectionError;
                break;
            case 4:
            case 5:
                errorCode = ErrorCode.AuthenticationExpired;
                break;
            case 6:
            case 7:
            case 8:
                errorCode = ErrorCode.RequestBlocked;
                break;
            case 9:
                errorCode = ErrorCode.TemporarilyThrottled;
                break;
            case 10:
                errorCode = ErrorCode.TemporarilyUnavailable;
                break;
            case 11:
                errorCode = ErrorCode.DeviceRequired;
                break;
            case 12:
                errorCode = ErrorCode.DeviceMissing;
                break;
            default:
                errorCode = ErrorCode.UnexpectedError;
                break;
        }
        return new CommonError(errorCode, new ErrorContext(null, identitySDKError.getDeveloperMessage()), null);
    }
}
