package com.inmobile.auth;

import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import com.inmobile.InMobileException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u001d\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/inmobile/auth/InMobileFidoClientException;", "Lcom/inmobile/InMobileException;", "message", "", "gmsErrorCode", "Lcom/google/android/gms/fido/fido2/api/common/ErrorCode;", "(Ljava/lang/String;Lcom/google/android/gms/fido/fido2/api/common/ErrorCode;)V", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InMobileFidoClientException extends InMobileException {
    private static final C0253 Companion;

    /* JADX INFO: renamed from: com.inmobile.auth.InMobileFidoClientException$ααίαααί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002¨\u0006\u000b"}, d2 = {"Lcom/inmobile/auth/InMobileFidoClientException$Companion;", "", "()V", "getErrorMessageAndCode", "Lkotlin/Pair;", "", "Lcom/inmobile/InMobileException$ErrorCode;", "gmsErrorCode", "Lcom/google/android/gms/fido/fido2/api/common/ErrorCode;", "getGmsErrorMessage", "getInMobileErrorCode", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public private static final class C0253 {

        /* JADX INFO: renamed from: Њ040A040A040AЊЊЊ, reason: contains not printable characters */
        public static int f343040A040A040A = 1;

        /* JADX INFO: renamed from: ЊЊ040A040AЊЊЊ, reason: contains not printable characters */
        public static int f344040A040A = 98;

        /* JADX INFO: renamed from: ЊЊ040AЊ040AЊЊ, reason: contains not printable characters */
        public static int f345040A040A = 0;

        /* JADX INFO: renamed from: ЊЊЊЊ040AЊЊ, reason: contains not printable characters */
        public static int f346040A = 2;

        /* JADX INFO: renamed from: com.inmobile.auth.InMobileFidoClientException$ααίαααί$αίίαααί, reason: contains not printable characters */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public /* synthetic */ class C0254 {

            /* JADX INFO: renamed from: Њ040A040A040A040AЊЊ, reason: contains not printable characters */
            public static int f347040A040A040A040A = 2;

            /* JADX INFO: renamed from: Њ040AЊ040A040AЊЊ, reason: contains not printable characters */
            public static int f348040A040A040A = 0;

            /* JADX INFO: renamed from: ЊЊ040A040A040AЊЊ, reason: contains not printable characters */
            public static int f349040A040A040A = 1;

            /* JADX INFO: renamed from: ЊЊЊЊЊ040AЊ, reason: contains not printable characters */
            public static int f350040A = 40;

            /* JADX INFO: renamed from: ЮЮ042E042EЮЮ042E, reason: contains not printable characters */
            public static final /* synthetic */ int[] f351042E042E042E;

            static {
                int[] iArr = new int[ErrorCode.values().length];
                try {
                    try {
                        int iOrdinal = ErrorCode.TIMEOUT_ERR.ordinal();
                        if (((m5265040A040A() + f349040A040A040A) * m5265040A040A()) % f347040A040A040A040A != f348040A040A040A) {
                            f348040A040A040A = 63;
                        }
                        try {
                            iArr[iOrdinal] = 1;
                        } catch (Exception e) {
                            throw e;
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                } catch (NoSuchFieldError unused) {
                }
                try {
                    int iOrdinal2 = ErrorCode.NOT_ALLOWED_ERR.ordinal();
                    int i = f350040A;
                    if ((i * (m5264040A040A() + i)) % f347040A040A040A040A != 0) {
                        f350040A = 70;
                        f348040A040A040A = m5265040A040A();
                    }
                    iArr[iOrdinal2] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ErrorCode.NETWORK_ERR.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ErrorCode.NOT_SUPPORTED_ERR.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[ErrorCode.INVALID_STATE_ERR.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[ErrorCode.SECURITY_ERR.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[ErrorCode.ABORT_ERR.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[ErrorCode.ENCODING_ERR.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[ErrorCode.UNKNOWN_ERR.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[ErrorCode.CONSTRAINT_ERR.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[ErrorCode.DATA_ERR.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[ErrorCode.ATTESTATION_NOT_PRIVATE_ERR.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                f351042E042E042E = iArr;
            }

            /* JADX INFO: renamed from: Њ040AЊЊЊ040AЊ, reason: contains not printable characters */
            public static int m5264040A040A() {
                return 1;
            }

            /* JADX INFO: renamed from: ЊЊЊ040A040AЊЊ, reason: contains not printable characters */
            public static int m5265040A040A() {
                return 33;
            }
        }

        private C0253() {
        }

        public /* synthetic */ C0253(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: Њ040A040AЊ040AЊЊ, reason: contains not printable characters */
        public static int m5257040A040A040A() {
            return 1;
        }

        /* JADX INFO: renamed from: Њ040AЊЊ040AЊЊ, reason: contains not printable characters */
        public static int m5258040A040A() {
            return 91;
        }

        /* JADX INFO: renamed from: ѯ046F046F046Fѯѯѯ, reason: contains not printable characters */
        private final InMobileException.EnumC0201 m5259046F046F046F(ErrorCode errorCode) {
            InMobileException.EnumC0201 second = m5261046F046F(errorCode).getSecond();
            int i = f344040A040A;
            if (((f343040A040A040A + i) * i) % f346040A != f345040A040A) {
                f344040A040A = m5258040A040A();
                f345040A040A = 89;
            }
            return second;
        }

        /* JADX INFO: renamed from: ѯ046Fѯ046Fѯѯѯ, reason: contains not printable characters */
        private final Pair<String, InMobileException.EnumC0201> m5261046F046F(ErrorCode errorCode) {
            String string;
            StringBuilder sb;
            String str;
            int i;
            InMobileException.EnumC0201 enumC0201 = InMobileException.EnumC0201.f45040E040E040E;
            switch (errorCode == null ? -1 : C0254.f351042E042E042E[errorCode.ordinal()]) {
                case -1:
                case 12:
                    string = "Google's FIDO client returned an unexpected result";
                    return new Pair<>(string, enumC0201);
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    enumC0201 = InMobileException.EnumC0201.f49040E040E;
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": TimeoutError - The operation timed out.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0201);
                case 2:
                    enumC0201 = InMobileException.EnumC0201.f49040E040E;
                    string = "Google's FIDO client encountered an error: NotAllowedError - The request is not allowed by the user agent or the platform in the current context, possibly because the user denied permission.";
                    int i2 = f344040A040A;
                    if (((f343040A040A040A + i2) * i2) % f346040A != f345040A040A) {
                        f344040A040A = 20;
                        i = 81;
                        f345040A040A = i;
                    }
                    return new Pair<>(string, enumC0201);
                case 3:
                    enumC0201 = InMobileException.EnumC0201.f44040E040E040E040E;
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": NetworkError - a network error occurred.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0201);
                case 4:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": NotSupportedError - The operation is not supported.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0201);
                case 5:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": InvalidStateError - The object is in an invalid state.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0201);
                case 6:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": SecurityError - The operation is insecure.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0201);
                case 7:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": AbortError - The operation was aborted.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0201);
                case 8:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": EncodingError - The encoding operation (either encoded or decoding) failed.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0201);
                case 9:
                    string = "Google's FIDO client encountered an error: UnknownError - The operation failed for an unknown transient reason (e.g. out of memory).";
                    int i3 = f344040A040A;
                    if ((i3 * (f343040A040A040A + i3)) % f346040A != 0) {
                        f344040A040A = 65;
                        i = 72;
                        f345040A040A = i;
                    }
                    return new Pair<>(string, enumC0201);
                case 10:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": ConstraintError - A mutation operation in a transaction failed because a constraint was not satisfied.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0201);
                case 11:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": DataError - Provided data is inadequate.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0201);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ѯѯ046F046Fѯѯѯ, reason: contains not printable characters */
        public final String m5262046F046F(ErrorCode errorCode) {
            int i = f344040A040A;
            if ((i * (f343040A040A040A + i)) % f346040A != 0) {
                f344040A040A = m5258040A040A();
                f343040A040A040A = 16;
            }
            String first = m5261046F046F(errorCode).getFirst();
            if (((f344040A040A + m5257040A040A040A()) * f344040A040A) % f346040A != f345040A040A) {
                f344040A040A = m5258040A040A();
                f345040A040A = 31;
            }
            return first;
        }

        /* JADX INFO: renamed from: ѯѯѯ046Fѯѯѯ, reason: contains not printable characters */
        public static final /* synthetic */ InMobileException.EnumC0201 m5263046F(C0253 c0253, ErrorCode errorCode) {
            int i = f344040A040A;
            if (((f343040A040A040A + i) * i) % f346040A != f345040A040A) {
                if (((i + m5257040A040A040A()) * f344040A040A) % f346040A != f345040A040A) {
                    f344040A040A = 16;
                    f345040A040A = m5258040A040A();
                }
                f344040A040A = m5258040A040A();
                f345040A040A = 37;
            }
            return c0253.m5259046F046F046F(errorCode);
        }
    }

    static {
        C0253 c0253 = new C0253(null);
        int iM5255040A = m5255040A();
        if ((iM5255040A * (m5253040A040A() + iM5255040A)) % m5256040A() != 0) {
            int iM5255040A2 = ((m5255040A() + m5253040A040A()) * m5255040A()) % m5256040A();
            m5254040A040A();
        }
        Companion = c0253;
    }

    public InMobileFidoClientException(String str, ErrorCode errorCode) {
        super(str == null ? Companion.m5262046F046F(errorCode) : str, null, C0253.m5263046F(Companion, errorCode), 2, null);
    }

    public /* synthetic */ InMobileFidoClientException(String str, ErrorCode errorCode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : errorCode);
    }

    /* JADX INFO: renamed from: Њ040A040AЊЊЊЊ, reason: contains not printable characters */
    public static int m5253040A040A() {
        return 1;
    }

    /* JADX INFO: renamed from: Њ040AЊ040AЊЊЊ, reason: contains not printable characters */
    public static int m5254040A040A() {
        return 0;
    }

    /* JADX INFO: renamed from: ЊЊ040AЊЊЊЊ, reason: contains not printable characters */
    public static int m5255040A() {
        return 69;
    }

    /* JADX INFO: renamed from: ЊЊЊ040AЊЊЊ, reason: contains not printable characters */
    public static int m5256040A() {
        return 2;
    }
}
