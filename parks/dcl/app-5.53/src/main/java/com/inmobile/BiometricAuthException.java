package com.inmobile;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rrdmyaixwdidvtq.ϕΰΰΰΰϕΰ;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/inmobile/BiometricAuthException;", "Lcom/inmobile/InMobileException;", "biometricErrorCode", "", "biometricErrorMessage", "", "(ILjava/lang/CharSequence;)V", "getBiometricErrorCode", "()I", "getBiometricErrorMessage", "()Ljava/lang/CharSequence;", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BiometricAuthException extends InMobileException {
    private final int biometricErrorCode;
    private final CharSequence biometricErrorMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BiometricAuthException(int i, CharSequence charSequence) {
        super(ϕΰΰΰΰϕΰ.ѸѸ0478Ѹ04780478Ѹ.ЃЃ04030403ЃЃЃ(i), charSequence.toString(), InMobileException.EnumC0002.f8040E040E);
        Intrinsics.checkNotNullParameter(charSequence, "biometricErrorMessage");
        this.biometricErrorCode = i;
        this.biometricErrorMessage = charSequence;
    }

    /* JADX INFO: renamed from: к043A043A043Aк043Aк, reason: contains not printable characters */
    public static int m51043A043A043A043A() {
        return 2;
    }

    /* JADX INFO: renamed from: к043Aк043Aк043Aк, reason: contains not printable characters */
    public static int m52043A043A043A() {
        return 0;
    }

    /* JADX INFO: renamed from: кк043A043Aк043Aк, reason: contains not printable characters */
    public static int m53043A043A043A() {
        return 1;
    }

    /* JADX INFO: renamed from: ккк043Aк043Aк, reason: contains not printable characters */
    public static int m54043A043A() {
        return 89;
    }

    public final int getBiometricErrorCode() {
        int iM54043A043A = ((m54043A043A() + m53043A043A043A()) * m54043A043A()) % m51043A043A043A043A();
        m52043A043A043A();
        int iM54043A043A2 = m54043A043A();
        int iM53043A043A043A = (iM54043A043A2 * (m53043A043A043A() + iM54043A043A2)) % m51043A043A043A043A();
        return this.biometricErrorCode;
    }

    public final CharSequence getBiometricErrorMessage() {
        CharSequence charSequence = this.biometricErrorMessage;
        int iM54043A043A = m54043A043A();
        int iM53043A043A043A = (iM54043A043A * (m53043A043A043A() + iM54043A043A)) % m51043A043A043A043A();
        return charSequence;
    }
}
