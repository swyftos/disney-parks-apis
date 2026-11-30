package com.coroutines;

import gq0.w0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/inmobile/BiometricAuthException;", "Lcom/inmobile/InMobileException;", "biometricErrorCode", MMEConstants.EMPTY, "biometricErrorMessage", MMEConstants.EMPTY, "(ILjava/lang/CharSequence;)V", "getBiometricErrorCode", "()I", "getBiometricErrorMessage", "()Ljava/lang/CharSequence;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class BiometricAuthException extends InMobileException {
    private final int biometricErrorCode;
    private final CharSequence biometricErrorMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthException(int i, CharSequence charSequence) {
        super(w0.a.a(i), charSequence.toString(), InMobileException.EnumC0000.f8040E040E);
        Intrinsics.checkNotNullParameter(charSequence, "biometricErrorMessage");
        this.biometricErrorCode = i;
        this.biometricErrorMessage = charSequence;
    }

    /* JADX INFO: renamed from: к043A043A043Aк043Aк, reason: contains not printable characters */
    public static int m24043A043A043A043A() {
        return 2;
    }

    /* JADX INFO: renamed from: к043Aк043Aк043Aк, reason: contains not printable characters */
    public static int m25043A043A043A() {
        return 0;
    }

    /* JADX INFO: renamed from: кк043A043Aк043Aк, reason: contains not printable characters */
    public static int m26043A043A043A() {
        return 1;
    }

    /* JADX INFO: renamed from: ккк043Aк043Aк, reason: contains not printable characters */
    public static int m27043A043A() {
        return 89;
    }

    public final int getBiometricErrorCode() {
        int iM27043A043A = ((m27043A043A() + m26043A043A043A()) * m27043A043A()) % m24043A043A043A043A();
        m25043A043A043A();
        int iM27043A043A2 = m27043A043A();
        int iM26043A043A043A = (iM27043A043A2 * (m26043A043A043A() + iM27043A043A2)) % m24043A043A043A043A();
        return this.biometricErrorCode;
    }

    public final CharSequence getBiometricErrorMessage() {
        CharSequence charSequence = this.biometricErrorMessage;
        int iM27043A043A = m27043A043A();
        int iM26043A043A043A = (iM27043A043A * (m26043A043A043A() + iM27043A043A)) % m24043A043A043A043A();
        return charSequence;
    }
}
