package com.disney.id.android.network;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.error.InternalSDKError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MigrationService.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/id/android/network/MigrateTokenResult;", "", "token", "Lcom/disney/id/android/core/token/Token;", "error", "Lcom/disney/id/android/error/InternalSDKError;", "errorHttpCode", "", "<init>", "(Lcom/disney/id/android/core/token/Token;Lcom/disney/id/android/error/InternalSDKError;Ljava/lang/Integer;)V", "getToken", "()Lcom/disney/id/android/core/token/Token;", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "getErrorHttpCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Lcom/disney/id/android/core/token/Token;Lcom/disney/id/android/error/InternalSDKError;Ljava/lang/Integer;)Lcom/disney/id/android/network/MigrateTokenResult;", "equals", "", "other", "hashCode", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class MigrateTokenResult {
    public static final int $stable = 0;
    private final InternalSDKError error;
    private final Integer errorHttpCode;
    private final Token token;

    public static /* synthetic */ MigrateTokenResult copy$default(MigrateTokenResult migrateTokenResult, Token token, InternalSDKError internalSDKError, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            token = migrateTokenResult.token;
        }
        if ((i & 2) != 0) {
            internalSDKError = migrateTokenResult.error;
        }
        if ((i & 4) != 0) {
            num = migrateTokenResult.errorHttpCode;
        }
        return migrateTokenResult.copy(token, internalSDKError, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Token getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final InternalSDKError getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getErrorHttpCode() {
        return this.errorHttpCode;
    }

    public final MigrateTokenResult copy(Token token, InternalSDKError error, Integer errorHttpCode) {
        return new MigrateTokenResult(token, error, errorHttpCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MigrateTokenResult)) {
            return false;
        }
        MigrateTokenResult migrateTokenResult = (MigrateTokenResult) other;
        return Intrinsics.areEqual(this.token, migrateTokenResult.token) && Intrinsics.areEqual(this.error, migrateTokenResult.error) && Intrinsics.areEqual(this.errorHttpCode, migrateTokenResult.errorHttpCode);
    }

    public int hashCode() {
        Token token = this.token;
        int iHashCode = (token == null ? 0 : token.hashCode()) * 31;
        InternalSDKError internalSDKError = this.error;
        int iHashCode2 = (iHashCode + (internalSDKError == null ? 0 : internalSDKError.hashCode())) * 31;
        Integer num = this.errorHttpCode;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "MigrateTokenResult(token=" + this.token + ", error=" + this.error + ", errorHttpCode=" + this.errorHttpCode + ")";
    }

    public MigrateTokenResult(Token token, InternalSDKError internalSDKError, Integer num) {
        this.token = token;
        this.error = internalSDKError;
        this.errorHttpCode = num;
    }

    public /* synthetic */ MigrateTokenResult(Token token, InternalSDKError internalSDKError, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(token, internalSDKError, (i & 4) != 0 ? null : num);
    }

    public final InternalSDKError getError() {
        return this.error;
    }

    public final Integer getErrorHttpCode() {
        return this.errorHttpCode;
    }

    public final Token getToken() {
        return this.token;
    }
}
