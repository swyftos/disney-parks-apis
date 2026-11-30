package com.disney.id.android.error;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toIdentitySDKError", "Lcom/disney/id/android/error/IdentitySDKError;", "Lcom/disney/id/android/error/InternalSDKError;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class InternalSDKErrorKt {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final IdentitySDKError toIdentitySDKError(InternalSDKError internalSDKError) throws NoWhenBranchMatchedException {
        IdentitySDKErrorCode identitySDKErrorCode;
        String message;
        Intrinsics.checkNotNullParameter(internalSDKError, "<this>");
        boolean z = internalSDKError instanceof InternalSDKError.NoConnectivity;
        if (z) {
            identitySDKErrorCode = IdentitySDKErrorCode.NO_CONNECTION;
        } else if (internalSDKError instanceof InternalSDKError.Server) {
            identitySDKErrorCode = IdentitySDKErrorCode.SERVICE_FAILURE;
        } else if ((internalSDKError instanceof InternalSDKError.TokenMissing) || (internalSDKError instanceof InternalSDKError.ConsentTokenMissing) || (internalSDKError instanceof InternalSDKError.SsoTokenMissing)) {
            identitySDKErrorCode = IdentitySDKErrorCode.MISSING_VALUE;
        } else if (internalSDKError instanceof InternalSDKError.NotLoggedIn) {
            identitySDKErrorCode = IdentitySDKErrorCode.NOT_LOGGED_IN;
        } else if (internalSDKError instanceof InternalSDKError.Invalid) {
            identitySDKErrorCode = IdentitySDKErrorCode.INVALID_VALUE;
        } else if (internalSDKError instanceof InternalSDKError.GuestMissing) {
            identitySDKErrorCode = IdentitySDKErrorCode.GUEST_MISSING;
        } else if (internalSDKError instanceof InternalSDKError.IdentityBlocked) {
            identitySDKErrorCode = IdentitySDKErrorCode.IDENTITY_BLOCKED;
        } else if (internalSDKError instanceof InternalSDKError.IdentityDeviceMissing) {
            identitySDKErrorCode = IdentitySDKErrorCode.DEVICE_MISSING;
        } else if (internalSDKError instanceof InternalSDKError.IdentityNotFound) {
            identitySDKErrorCode = IdentitySDKErrorCode.IDENTITY_NOT_FOUND;
        } else if (internalSDKError instanceof InternalSDKError.NotInitialized) {
            identitySDKErrorCode = IdentitySDKErrorCode.INVALID_STATE;
        } else if (internalSDKError instanceof InternalSDKError.UserCancelled) {
            identitySDKErrorCode = IdentitySDKErrorCode.USER_CANCELLED;
        } else if (internalSDKError instanceof InternalSDKError.Request) {
            identitySDKErrorCode = IdentitySDKErrorCode.SERVICE_FAILURE;
        } else if ((internalSDKError instanceof InternalSDKError.SdkError) || (internalSDKError instanceof InternalSDKError.Unhandled) || (internalSDKError instanceof InternalSDKError.Unknown) || (internalSDKError instanceof InternalSDKError.None) || (internalSDKError instanceof InternalSDKError.Error)) {
            identitySDKErrorCode = IdentitySDKErrorCode.UNKNOWN_ERROR;
        } else {
            if (!(internalSDKError instanceof InternalSDKError.ResponseError)) {
                throw new NoWhenBranchMatchedException();
            }
            identitySDKErrorCode = IdentitySDKErrorCode.SERVICE_FAILURE;
        }
        if (internalSDKError instanceof InternalSDKError.Invalid) {
            message = ((InternalSDKError.Invalid) internalSDKError).getMessage();
        } else if (internalSDKError instanceof InternalSDKError.Server) {
            message = ((InternalSDKError.Server) internalSDKError).getMessage();
        } else if (internalSDKError instanceof InternalSDKError.Request) {
            message = ((InternalSDKError.Request) internalSDKError).getMessage();
        } else if (internalSDKError instanceof InternalSDKError.Unknown) {
            message = ((InternalSDKError.Unknown) internalSDKError).getMessage();
        } else if (internalSDKError instanceof InternalSDKError.SdkError) {
            message = ((InternalSDKError.SdkError) internalSDKError).getMessage();
        } else if (internalSDKError instanceof InternalSDKError.NotInitialized) {
            message = ((InternalSDKError.NotInitialized) internalSDKError).getMessage();
        } else if (internalSDKError instanceof InternalSDKError.None) {
            message = ((InternalSDKError.None) internalSDKError).getMessage();
        } else if (internalSDKError instanceof InternalSDKError.SsoTokenMissing) {
            message = ((InternalSDKError.SsoTokenMissing) internalSDKError).getMessage();
        } else if (internalSDKError instanceof InternalSDKError.Error) {
            message = ((InternalSDKError.Error) internalSDKError).getSourceError().getMessage();
            if (message == null) {
                message = "Unknown error occurred";
            }
        } else if (z) {
            message = "No network connectivity";
        } else if (internalSDKError instanceof InternalSDKError.TokenMissing) {
            message = "Authentication token missing";
        } else if (internalSDKError instanceof InternalSDKError.ConsentTokenMissing) {
            message = "Consent token missing";
        } else if (internalSDKError instanceof InternalSDKError.GuestMissing) {
            message = "Guest profile missing";
        } else if (internalSDKError instanceof InternalSDKError.IdentityBlocked) {
            message = "Guest identity is blocked";
        } else if (internalSDKError instanceof InternalSDKError.IdentityDeviceMissing) {
            message = "Identity device missing";
        } else if (internalSDKError instanceof InternalSDKError.IdentityNotFound) {
            message = "Guest identity not found";
        } else if (internalSDKError instanceof InternalSDKError.NotLoggedIn) {
            message = "User not logged in";
        } else if (internalSDKError instanceof InternalSDKError.Unhandled) {
            message = "Unhandled error";
        } else if (internalSDKError instanceof InternalSDKError.UserCancelled) {
            message = "User cancelled operation";
        } else {
            if (!(internalSDKError instanceof InternalSDKError.ResponseError)) {
                throw new NoWhenBranchMatchedException();
            }
            message = "Response error: " + internalSDKError.getCode();
        }
        return new IdentitySDKError(identitySDKErrorCode, message);
    }
}
