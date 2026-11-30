package com.disney.id.android.network;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/disney/id/android/network/RetryPolicy;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "nonRetryableErrorCategories", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "getNonRetryableErrorCategories", "()Ljava/util/Set;", "nonRetryableErrorCodes", "getNonRetryableErrorCodes", "isRetryableError", C4Constants.LogDomain.DEFAULT, "error", "Lcom/disney/id/android/error/InternalSDKError;", "hasConnectivity", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nRetryPolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RetryPolicy.kt\ncom/disney/id/android/network/RetryPolicy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,199:1\n2423#2,14:200\n2423#2,14:214\n2423#2,14:228\n2423#2,14:242\n1563#2:256\n1634#2,3:257\n1563#2:260\n1634#2,3:261\n*S KotlinDebug\n*F\n+ 1 RetryPolicy.kt\ncom/disney/id/android/network/RetryPolicy\n*L\n142#1:200,14\n150#1:214,14\n160#1:228,14\n171#1:242,14\n185#1:256\n185#1:257,3\n186#1:260\n186#1:261,3\n*E\n"})
public final class RetryPolicy {

    @NotNull
    public static final RetryPolicy INSTANCE = new RetryPolicy();

    @NotNull
    private static final Set<String> nonRetryableErrorCategories = SetsKt.setOf(new String[]{TelemetryErrorCategory.ERROR_CATEGORY_ACTIONABLE_INPUT.getDescription(), TelemetryErrorCategory.ERROR_CATEGORY_INVALID_INPUT.getDescription(), TelemetryErrorCategory.ERROR_CATEGORY_UNAUTHORIZED.getDescription(), TelemetryErrorCategory.ERROR_CATEGORY_PPU_ACTIONABLE_INPUT.getDescription(), TelemetryErrorCategory.ERROR_CATEGORY_ADVISORY.getDescription(), TelemetryErrorCategory.ERROR_CATEGORY_GUEST_BLOCKED.getDescription(), TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_CONTACT_CSR.getDescription(), TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN.getDescription(), TelemetryErrorCategory.ERROR_CATEGORY_GC_CODE_OR_CONFIG_ERROR.getDescription()});

    @NotNull
    private static final Set<String> nonRetryableErrorCodes = SetsKt.setOf(new String[]{TelemetryErrorCode.ERROR_CODE_AUTHORIZATION_CREDENTIALS.getDescription(), TelemetryErrorCode.ERROR_CODE_INVALID_EMAIL.getDescription(), TelemetryErrorCode.ERROR_CODE_INVALID_VALUE.getDescription(), TelemetryErrorCode.ERROR_CODE_INVALID_VALUE_PASSWORD_SIZE.getDescription(), TelemetryErrorCode.ERROR_CODE_EMAIL_MISMATCH.getDescription(), TelemetryErrorCode.ERROR_CODE_INVALID_PARAMETER.getDescription(), TelemetryErrorCode.ERROR_CODE_INVALID_GUEST_DATA.getDescription(), TelemetryErrorCode.ERROR_CODE_INVALID_CREDENTIALS.getDescription(), TelemetryErrorCode.ERROR_CODE_AGE_GATED.getDescription(), TelemetryErrorCode.ERROR_CODE_ALREADY_LOGGED_IN.getDescription(), TelemetryErrorCode.ERROR_CODE_ALREADY_OPTED_IN.getDescription(), TelemetryErrorCode.ERROR_CODE_PROFILE_EXISTS.getDescription(), TelemetryErrorCode.ERROR_CODE_INVALID_LOCATION.getDescription(), TelemetryErrorCode.ERROR_CODE_NO_VALID_CAMPAIGN.getDescription(), "access_denied", "authorization_invalid_or_expired_token", "client_not_found", "expired_token", "invalid_client", "invalid_grant", "invalid_scope", "jwt.invalid", "login_required", "token-request.invalid", "unauthorized_client", "unsupported_grant_type", TelemetryErrorCode.ERROR_CODE_FORBIDDEN.getDescription(), TelemetryErrorCode.ERROR_CODE_INVALID_CONFIG.getDescription(), TelemetryErrorCode.ERROR_CODE_GRAPHQL_VALIDATION_FAILED.getDescription(), TelemetryErrorCode.ERROR_CODE_INVALID_HEADER.getDescription(), TelemetryErrorCode.ERROR_CODE_MISSING_VALUE.getDescription(), TelemetryErrorCode.ERROR_CODE_MISSING_ACCOUNT.getDescription(), TelemetryErrorCode.ERROR_CODE_GUEST_MISSING.getDescription(), TelemetryErrorCode.ERROR_CODE_IDENTITY_BLOCKED.getDescription(), TelemetryErrorCode.ERROR_CODE_IDENTITY_NOT_FOUND.getDescription(), TelemetryErrorCode.ERROR_CODE_USER_CANCELLED.getDescription(), TelemetryErrorCode.ERROR_CODE_USER_LOGGED_OUT.getDescription(), TelemetryErrorCode.ERROR_CODE_NOT_INITIALIZED.getDescription(), TelemetryErrorCode.ERROR_CODE_NOT_LOGGED_IN.getDescription(), TelemetryErrorCode.ERROR_CODE_INVALID_STATE.getDescription(), TelemetryErrorCode.ERROR_CODE_DEVICE_NOT_FOUND.getDescription()});
    public static final int $stable = 8;

    private RetryPolicy() {
    }

    @NotNull
    public final Set<String> getNonRetryableErrorCategories() {
        return nonRetryableErrorCategories;
    }

    @NotNull
    public final Set<String> getNonRetryableErrorCodes() {
        return nonRetryableErrorCodes;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0174  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    public final boolean isRetryableError(@NotNull InternalSDKError error, boolean hasConnectivity) {
        List<Error> errors;
        Object next;
        ErrorExtensions extensions;
        String category;
        List<Error> errors2;
        Object next2;
        ErrorExtensions extensions2;
        String code;
        String upperCase;
        Object next3;
        ErrorExtensions extensions3;
        Object next4;
        ErrorExtensions extensions4;
        Intrinsics.checkNotNullParameter(error, "error");
        if (error instanceof InternalSDKError.NoConnectivity) {
            return hasConnectivity;
        }
        if (error instanceof InternalSDKError.Server) {
            return true;
        }
        if (error instanceof InternalSDKError.Request) {
            InternalSDKError.Request request = (InternalSDKError.Request) error;
            Object data = request.getData();
            String upperCase2 = null;
            if (data instanceof GraphNetworkError) {
                List<Error> errors3 = ((GraphNetworkError) data).getErrors();
                if (errors3 != null) {
                    Iterator<T> it = errors3.iterator();
                    if (it.hasNext()) {
                        next4 = it.next();
                        if (it.hasNext()) {
                            TelemetryErrorCategory.Companion companion = TelemetryErrorCategory.INSTANCE;
                            ErrorExtensions extensions5 = ((Error) next4).getExtensions();
                            int iSeverityOfError = companion.severityOfError(extensions5 != null ? extensions5.getCategory() : null);
                            do {
                                Object next5 = it.next();
                                TelemetryErrorCategory.Companion companion2 = TelemetryErrorCategory.INSTANCE;
                                ErrorExtensions extensions6 = ((Error) next5).getExtensions();
                                int iSeverityOfError2 = companion2.severityOfError(extensions6 != null ? extensions6.getCategory() : null);
                                if (iSeverityOfError > iSeverityOfError2) {
                                    next4 = next5;
                                    iSeverityOfError = iSeverityOfError2;
                                }
                            } while (it.hasNext());
                        }
                    } else {
                        next4 = null;
                    }
                    Error error2 = (Error) next4;
                    if (error2 == null || (extensions4 = error2.getExtensions()) == null) {
                        category = null;
                    } else {
                        category = extensions4.getCategory();
                    }
                } else {
                    category = null;
                }
            } else if (data instanceof NetworkError) {
                category = ((NetworkError) data).getErrorCategory();
            } else if (!(data instanceof OrchestrationResponse) || (errors = ((OrchestrationResponse) data).getErrors()) == null) {
                category = null;
            } else {
                Iterator<T> it2 = errors.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    if (it2.hasNext()) {
                        TelemetryErrorCategory.Companion companion3 = TelemetryErrorCategory.INSTANCE;
                        ErrorExtensions extensions7 = ((Error) next).getExtensions();
                        int iSeverityOfError3 = companion3.severityOfError(extensions7 != null ? extensions7.getCategory() : null);
                        do {
                            Object next6 = it2.next();
                            TelemetryErrorCategory.Companion companion4 = TelemetryErrorCategory.INSTANCE;
                            ErrorExtensions extensions8 = ((Error) next6).getExtensions();
                            int iSeverityOfError4 = companion4.severityOfError(extensions8 != null ? extensions8.getCategory() : null);
                            if (iSeverityOfError3 > iSeverityOfError4) {
                                next = next6;
                                iSeverityOfError3 = iSeverityOfError4;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next = null;
                }
                Error error3 = (Error) next;
                if (error3 == null || (extensions = error3.getExtensions()) == null) {
                    category = null;
                } else {
                    category = extensions.getCategory();
                }
            }
            Object data2 = request.getData();
            if (data2 instanceof GraphNetworkError) {
                List<Error> errors4 = ((GraphNetworkError) data2).getErrors();
                if (errors4 != null) {
                    Iterator<T> it3 = errors4.iterator();
                    if (it3.hasNext()) {
                        next3 = it3.next();
                        if (it3.hasNext()) {
                            TelemetryErrorCategory.Companion companion5 = TelemetryErrorCategory.INSTANCE;
                            ErrorExtensions extensions9 = ((Error) next3).getExtensions();
                            int iSeverityOfError5 = companion5.severityOfError(extensions9 != null ? extensions9.getCategory() : null);
                            do {
                                Object next7 = it3.next();
                                TelemetryErrorCategory.Companion companion6 = TelemetryErrorCategory.INSTANCE;
                                ErrorExtensions extensions10 = ((Error) next7).getExtensions();
                                int iSeverityOfError6 = companion6.severityOfError(extensions10 != null ? extensions10.getCategory() : null);
                                if (iSeverityOfError5 > iSeverityOfError6) {
                                    next3 = next7;
                                    iSeverityOfError5 = iSeverityOfError6;
                                }
                            } while (it3.hasNext());
                        }
                    } else {
                        next3 = null;
                    }
                    Error error4 = (Error) next3;
                    if (error4 == null || (extensions3 = error4.getExtensions()) == null) {
                        code = null;
                    } else {
                        code = extensions3.getCode();
                    }
                } else {
                    code = null;
                }
            } else if (data2 instanceof NetworkErrorResponse) {
                code = ((NetworkErrorResponse) data2).getError();
            } else if (!(data2 instanceof OrchestrationResponse) || (errors2 = ((OrchestrationResponse) data2).getErrors()) == null) {
                code = null;
            } else {
                Iterator<T> it4 = errors2.iterator();
                if (it4.hasNext()) {
                    next2 = it4.next();
                    if (it4.hasNext()) {
                        TelemetryErrorCategory.Companion companion7 = TelemetryErrorCategory.INSTANCE;
                        ErrorExtensions extensions11 = ((Error) next2).getExtensions();
                        int iSeverityOfError7 = companion7.severityOfError(extensions11 != null ? extensions11.getCategory() : null);
                        do {
                            Object next8 = it4.next();
                            TelemetryErrorCategory.Companion companion8 = TelemetryErrorCategory.INSTANCE;
                            ErrorExtensions extensions12 = ((Error) next8).getExtensions();
                            int iSeverityOfError8 = companion8.severityOfError(extensions12 != null ? extensions12.getCategory() : null);
                            if (iSeverityOfError7 > iSeverityOfError8) {
                                next2 = next8;
                                iSeverityOfError7 = iSeverityOfError8;
                            }
                        } while (it4.hasNext());
                    }
                } else {
                    next2 = null;
                }
                Error error5 = (Error) next2;
                if (error5 == null || (extensions2 = error5.getExtensions()) == null) {
                    code = null;
                } else {
                    code = extensions2.getCode();
                }
            }
            if (category == null && code == null) {
                return false;
            }
            Set<String> set = nonRetryableErrorCategories;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
            Iterator<T> it5 = set.iterator();
            while (it5.hasNext()) {
                String upperCase3 = ((String) it5.next()).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                arrayList.add(upperCase3);
            }
            if (category != null) {
                upperCase = category.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            } else {
                upperCase = null;
            }
            boolean zContains = CollectionsKt.contains(arrayList, upperCase);
            Set<String> set2 = nonRetryableErrorCodes;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
            Iterator<T> it6 = set2.iterator();
            while (it6.hasNext()) {
                String upperCase4 = ((String) it6.next()).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
                arrayList2.add(upperCase4);
            }
            if (code != null) {
                upperCase2 = code.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            }
            boolean zContains2 = CollectionsKt.contains(arrayList2, upperCase2);
            if (!zContains && !zContains2) {
                return true;
            }
        }
        return false;
    }
}
