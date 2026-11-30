package com.disney.id.android.error;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0000\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0006H\u0000\u001a\u0014\u0010\t\u001a\u00020\n*\u00020\u00072\u0006\u0010\b\u001a\u00020\nH\u0000¨\u0006\u000b"}, d2 = {"graphErrorToPublicCode", "Lcom/disney/id/android/error/IdentitySDKErrorCode;", SensitiveDataObfuscator.SharedKeys.CODE, C4Constants.LogDomain.DEFAULT, "category", "toApiTelemetryCode", "Lcom/disney/id/android/error/TelemetryErrorCode;", "Lcom/disney/id/android/error/InternalSDKError;", "fallback", "toApiTelemetryCategory", "Lcom/disney/id/android/error/TelemetryErrorCategory;", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nGraphErrorCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GraphErrorCode.kt\ncom/disney/id/android/error/GraphErrorCodeKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1#2:116\n*E\n"})
public final class GraphErrorCodeKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TelemetryErrorCategory.values().length];
            try {
                iArr[TelemetryErrorCategory.ERROR_CATEGORY_ACTIONABLE_INPUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TelemetryErrorCategory.ERROR_CATEGORY_INVALID_INPUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TelemetryErrorCategory.ERROR_CATEGORY_PPU_ACTIONABLE_INPUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TelemetryErrorCategory.ERROR_CATEGORY_UNAUTHORIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TelemetryErrorCategory.ERROR_CATEGORY_GUEST_BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TelemetryErrorCategory.ERROR_CATEGORY_TIMED_OUT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final IdentitySDKErrorCode graphErrorToPublicCode(@Nullable String str, @Nullable String str2) {
        GraphErrorCode byDescription$IdentitySDK_release = GraphErrorCode.INSTANCE.getByDescription$IdentitySDK_release(str);
        if (byDescription$IdentitySDK_release != null) {
            return byDescription$IdentitySDK_release.getPublicCode();
        }
        switch (WhenMappings.$EnumSwitchMapping$0[TelemetryErrorCategory.INSTANCE.getByDescription$IdentitySDK_release(str2).ordinal()]) {
            case 1:
            case 2:
            case 3:
                return IdentitySDKErrorCode.INVALID_VALUE;
            case 4:
                return IdentitySDKErrorCode.ACCESS_DENIED;
            case 5:
                return IdentitySDKErrorCode.IDENTITY_BLOCKED;
            case 6:
                return IdentitySDKErrorCode.TIMED_OUT;
            default:
                return IdentitySDKErrorCode.SERVICE_FAILURE;
        }
    }

    @NotNull
    public static final TelemetryErrorCategory toApiTelemetryCategory(@NotNull InternalSDKError internalSDKError, @NotNull TelemetryErrorCategory telemetryErrorCategory) {
        TelemetryErrorCategory telemetryErrorCategoryFindByDescription$IdentitySDK_release;
        Intrinsics.checkNotNullParameter(internalSDKError, "<this>");
        Intrinsics.checkNotNullParameter(telemetryErrorCategory, "fallback");
        return ((internalSDKError instanceof InternalSDKError.ResponseError) && (telemetryErrorCategoryFindByDescription$IdentitySDK_release = TelemetryErrorCategory.INSTANCE.findByDescription$IdentitySDK_release(((InternalSDKError.ResponseError) internalSDKError).getCategory())) != null) ? telemetryErrorCategoryFindByDescription$IdentitySDK_release : telemetryErrorCategory;
    }

    @NotNull
    public static final TelemetryErrorCode toApiTelemetryCode(@NotNull InternalSDKError internalSDKError, @NotNull TelemetryErrorCode telemetryErrorCode) {
        TelemetryErrorCode telemetryErrorCodeFindByDescription$IdentitySDK_release;
        Intrinsics.checkNotNullParameter(internalSDKError, "<this>");
        Intrinsics.checkNotNullParameter(telemetryErrorCode, "fallback");
        return ((internalSDKError instanceof InternalSDKError.ResponseError) && (telemetryErrorCodeFindByDescription$IdentitySDK_release = TelemetryErrorCode.INSTANCE.findByDescription$IdentitySDK_release(internalSDKError.getCode())) != null) ? telemetryErrorCodeFindByDescription$IdentitySDK_release : telemetryErrorCode;
    }
}
