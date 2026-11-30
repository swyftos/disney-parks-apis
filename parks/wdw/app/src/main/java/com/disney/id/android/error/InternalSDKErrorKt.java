package com.disney.id.android.error;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0002H\u0000¨\u0006\u0005"}, d2 = {"telemetryName", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/error/InternalSDKError;", "toIdentitySDKError", "Lcom/disney/id/android/error/IdentitySDKError;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class InternalSDKErrorKt {
    @NotNull
    public static final String telemetryName(@NotNull InternalSDKError internalSDKError) {
        Intrinsics.checkNotNullParameter(internalSDKError, "<this>");
        return internalSDKError instanceof InternalSDKError.ResponseError ? CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{internalSDKError.getCode(), ((InternalSDKError.ResponseError) internalSDKError).getCategory()}), "/", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : internalSDKError.getCode();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final IdentitySDKError toIdentitySDKError(@NotNull InternalSDKError internalSDKError) throws NoWhenBranchMatchedException {
        IdentitySDKErrorCode identitySDKErrorCodeGraphErrorToPublicCode;
        String message;
        Intrinsics.checkNotNullParameter(internalSDKError, "<this>");
        boolean z = internalSDKError instanceof InternalSDKError.NoConnectivity;
        if (z) {
            identitySDKErrorCodeGraphErrorToPublicCode = IdentitySDKErrorCode.NO_CONNECTION;
        } else if (internalSDKError instanceof InternalSDKError.Server) {
            identitySDKErrorCodeGraphErrorToPublicCode = IdentitySDKErrorCode.SERVICE_FAILURE;
        } else if ((internalSDKError instanceof InternalSDKError.TokenMissing) || (internalSDKError instanceof InternalSDKError.ConsentTokenMissing) || (internalSDKError instanceof InternalSDKError.SsoTokenMissing)) {
            identitySDKErrorCodeGraphErrorToPublicCode = IdentitySDKErrorCode.MISSING_VALUE;
        } else if (internalSDKError instanceof InternalSDKError.NotLoggedIn) {
            identitySDKErrorCodeGraphErrorToPublicCode = IdentitySDKErrorCode.NOT_LOGGED_IN;
        } else if (internalSDKError instanceof InternalSDKError.Invalid) {
            identitySDKErrorCodeGraphErrorToPublicCode = IdentitySDKErrorCode.INVALID_VALUE;
        } else if (internalSDKError instanceof InternalSDKError.GuestMissing) {
            identitySDKErrorCodeGraphErrorToPublicCode = IdentitySDKErrorCode.GUEST_MISSING;
        } else if (internalSDKError instanceof InternalSDKError.IdentityBlocked) {
            identitySDKErrorCodeGraphErrorToPublicCode = IdentitySDKErrorCode.IDENTITY_BLOCKED;
        } else if (internalSDKError instanceof InternalSDKError.IdentityDeviceMissing) {
            identitySDKErrorCodeGraphErrorToPublicCode = IdentitySDKErrorCode.DEVICE_MISSING;
        } else if (internalSDKError instanceof InternalSDKError.IdentityNotFound) {
            identitySDKErrorCodeGraphErrorToPublicCode = IdentitySDKErrorCode.IDENTITY_NOT_FOUND;
        } else if (internalSDKError instanceof InternalSDKError.NotInitialized) {
            identitySDKErrorCodeGraphErrorToPublicCode = IdentitySDKErrorCode.INVALID_STATE;
        } else if (internalSDKError instanceof InternalSDKError.UserCancelled) {
            identitySDKErrorCodeGraphErrorToPublicCode = IdentitySDKErrorCode.USER_CANCELLED;
        } else if (internalSDKError instanceof InternalSDKError.Request) {
            identitySDKErrorCodeGraphErrorToPublicCode = IdentitySDKErrorCode.SERVICE_FAILURE;
        } else if ((internalSDKError instanceof InternalSDKError.SdkError) || (internalSDKError instanceof InternalSDKError.Unhandled) || (internalSDKError instanceof InternalSDKError.Unknown) || (internalSDKError instanceof InternalSDKError.None) || (internalSDKError instanceof InternalSDKError.Error)) {
            identitySDKErrorCodeGraphErrorToPublicCode = IdentitySDKErrorCode.UNKNOWN_ERROR;
        } else {
            if (!(internalSDKError instanceof InternalSDKError.ResponseError)) {
                throw new NoWhenBranchMatchedException();
            }
            identitySDKErrorCodeGraphErrorToPublicCode = GraphErrorCodeKt.graphErrorToPublicCode(internalSDKError.getCode(), ((InternalSDKError.ResponseError) internalSDKError).getCategory());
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
        return new IdentitySDKError(identitySDKErrorCodeGraphErrorToPublicCode, message);
    }
}
