package com.coroutines;

import jq0.w0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/inmobile/BiometricAuthException;", "Lcom/inmobile/InMobileException;", "biometricErrorCode", "", "biometricErrorMessage", "", "(ILjava/lang/CharSequence;)V", "getBiometricErrorCode", "()I", "getBiometricErrorMessage", "()Ljava/lang/CharSequence;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BiometricAuthException extends InMobileException {
    private final int biometricErrorCode;

    @NotNull
    private final CharSequence biometricErrorMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthException(int i, @NotNull CharSequence charSequence) {
        super(w0.a.a(i), charSequence.toString(), InMobileException.EnumC0017.f18040E040E);
        Intrinsics.checkNotNullParameter(charSequence, "biometricErrorMessage");
        this.biometricErrorCode = i;
        this.biometricErrorMessage = charSequence;
    }

    /* JADX INFO: renamed from: к043A043A043Aк043Aк, reason: contains not printable characters */
    public static int m360043A043A043A043A() {
        return 2;
    }

    /* JADX INFO: renamed from: к043Aк043Aк043Aк, reason: contains not printable characters */
    public static int m361043A043A043A() {
        return 0;
    }

    /* JADX INFO: renamed from: кк043A043Aк043Aк, reason: contains not printable characters */
    public static int m362043A043A043A() {
        return 1;
    }

    /* JADX INFO: renamed from: ккк043Aк043Aк, reason: contains not printable characters */
    public static int m363043A043A() {
        return 89;
    }

    public final int getBiometricErrorCode() {
        int iM363043A043A = ((m363043A043A() + m362043A043A043A()) * m363043A043A()) % m360043A043A043A043A();
        m361043A043A043A();
        int iM363043A043A2 = m363043A043A();
        int iM362043A043A043A = (iM363043A043A2 * (m362043A043A043A() + iM363043A043A2)) % m360043A043A043A043A();
        return this.biometricErrorCode;
    }

    @NotNull
    public final CharSequence getBiometricErrorMessage() {
        CharSequence charSequence = this.biometricErrorMessage;
        int iM363043A043A = m363043A043A();
        int iM362043A043A043A = (iM363043A043A * (m362043A043A043A() + iM363043A043A)) % m360043A043A043A043A();
        return charSequence;
    }
}
