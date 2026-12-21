package com.disney.id.android;

import Ua.C1878d;
import androidx.annotation.Keep;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OneIDError.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 \u001f2\u00060\u0001j\u0002`\u0002:\u0001 B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f¨\u0006!"}, d2 = {"Lcom/disney/id/android/OneIDError;", "Ljava/lang/Error;", "Lkotlin/Error;", "", "code", "message", "", "throwable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "toString", "()Ljava/lang/String;", "component1", "component2", "component3", "()Ljava/lang/Throwable;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Lcom/disney/id/android/OneIDError;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCode", "getMessage", "Ljava/lang/Throwable;", "getThrowable", "Companion", "a", "OneID_release"}, k = 1, mv = {1, p314y0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class OneIDError extends Error {
    public static final String AGE_GATED = "AGE_GATED";
    public static final String ALREADY_OPT_IN = "ALREADY_OPT_IN";
    public static final String EMAIL_MISMATCH = "EMAIL_MISMATCH";
    public static final String EMAIL_VERIFICATION_FAILURE = "EMAIL_VERIFICATION_FAILURE";
    public static final String GUEST_MISSING = "GUEST_MISSING";
    public static final String HEADLESS_DISALLOWED = "HEADLESS_DISALLOWED";
    public static final String INVALID_CONFIG = "INVALID_CONFIG";
    public static final String INVALID_EMAIL = "INVALID_EMAIL";
    public static final String INVALID_JSON = "INVALID_JSON";
    public static final String INVALID_LOCATION = "INVALID_LOCATION";
    public static final String INVALID_LOGIN_VALUE = "INVALID_LOGIN_VALUE";
    public static final String INVALID_PASSWORD = "INVALID_PASSWORD";
    public static final String INVALID_PROMOTION_ID = "INVALID_PROMOTION_ID";
    public static final String INVALID_STATE = "INVALID_STATE";
    public static final String INVALID_VALUE = "INVALID_VALUE";
    public static final String LOW_TRUST = "LOW_TRUST";
    public static final String MISSING_VALUE = "MISSING_VALUE";
    public static final String NOT_LOGGED_IN = "NOT_LOGGED_IN";
    public static final String NO_CONNECTION = "NO_CONNECTION";
    public static final String NO_VALID_CAMPAIGN = "NO_VALID_CAMPAIGN";
    public static final String PASSWORD_IS_EMPTY = "PASSWORD_IS_EMPTY";
    private static final String PASSWORD_IS_INVALID = "PASSWORD_IS_INVALID";
    public static final String PASSWORD_IS_MISSING_SPECIAL_CHARACTERS = "PASSWORD_IS_MISSING_SPECIAL_CHARACTERS";
    public static final String PASSWORD_IS_TOO_LONG = "PASSWORD_IS_TOO_LONG";
    public static final String PASSWORD_IS_TOO_SHORT = "PASSWORD_IS_TOO_SHORT";
    public static final String TIMED_OUT = "TIMED_OUT";
    public static final String UNKNOWN = "UNKNOWN_ERROR";
    public static final String USER_CANCELLED = "USER_CANCELLED";
    public static final String USER_LOGGED_OUT = "USER_LOGGED_OUT";
    private final String code;
    private final String message;
    private final Throwable throwable;

    public /* synthetic */ OneIDError(String str, String str2, Throwable th, int i10, C4440k c4440k) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : th);
    }

    public static /* synthetic */ OneIDError copy$default(OneIDError oneIDError, String str, String str2, Throwable th, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = oneIDError.code;
        }
        if ((i10 & 2) != 0) {
            str2 = oneIDError.getMessage();
        }
        if ((i10 & 4) != 0) {
            th = oneIDError.throwable;
        }
        return oneIDError.copy(str, str2, th);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    public final String component2() {
        return getMessage();
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final OneIDError copy(String code, String message, Throwable throwable) {
        C4448t.f(code, "code");
        return new OneIDError(code, message, throwable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OneIDError)) {
            return false;
        }
        OneIDError oneIDError = (OneIDError) other;
        return C4448t.a(this.code, oneIDError.code) && C4448t.a(getMessage(), oneIDError.getMessage()) && C4448t.a(this.throwable, oneIDError.throwable);
    }

    public final String getCode() {
        return this.code;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public int hashCode() {
        int iHashCode = ((this.code.hashCode() * 31) + (getMessage() == null ? 0 : getMessage().hashCode())) * 31;
        Throwable th = this.throwable;
        return iHashCode + (th != null ? th.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        String str;
        Throwable th = this.throwable;
        if (th != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            PrintWriter printWriter = new PrintWriter(byteArrayOutputStream);
            th.printStackTrace(printWriter);
            printWriter.flush();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            C4448t.e(byteArray, "out.toByteArray()");
            str = new String(byteArray, C1878d.UTF_8);
        } else {
            str = null;
        }
        return C4423q.v0(C4416j.B(new String[]{this.code, getMessage(), str}), " ", null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneIDError(String code, String str, Throwable th) {
        super(str == null ? "" : str, th);
        C4448t.f(code, "code");
        this.code = code;
        this.message = str;
        this.throwable = th;
    }
}
