package com.coroutines.auth;

import com.coroutines.InMobileException;
import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u001d\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/inmobile/auth/InMobileFidoClientException;", "Lcom/inmobile/InMobileException;", "message", "", "gmsErrorCode", "Lcom/google/android/gms/fido/fido2/api/common/ErrorCode;", "(Ljava/lang/String;Lcom/google/android/gms/fido/fido2/api/common/ErrorCode;)V", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InMobileFidoClientException extends InMobileException {

    @NotNull
    private static final C0068 Companion;

    /* JADX INFO: renamed from: com.inmobile.auth.InMobileFidoClientException$ααίαααί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002¨\u0006\u000b"}, d2 = {"Lcom/inmobile/auth/InMobileFidoClientException$Companion;", "", "()V", "getErrorMessageAndCode", "Lkotlin/Pair;", "", "Lcom/inmobile/InMobileException$ErrorCode;", "gmsErrorCode", "Lcom/google/android/gms/fido/fido2/api/common/ErrorCode;", "getGmsErrorMessage", "getInMobileErrorCode", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public private static final class C0068 {

        /* JADX INFO: renamed from: Њ040A040A040AЊЊЊ, reason: contains not printable characters */
        public static int f312040A040A040A = 1;

        /* JADX INFO: renamed from: ЊЊ040A040AЊЊЊ, reason: contains not printable characters */
        public static int f313040A040A = 98;

        /* JADX INFO: renamed from: ЊЊ040AЊ040AЊЊ, reason: contains not printable characters */
        public static int f314040A040A = 0;

        /* JADX INFO: renamed from: ЊЊЊЊ040AЊЊ, reason: contains not printable characters */
        public static int f315040A = 2;

        /* JADX INFO: renamed from: com.inmobile.auth.InMobileFidoClientException$ααίαααί$αίίαααί, reason: contains not printable characters */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public /* synthetic */ class C0069 {

            /* JADX INFO: renamed from: Њ040A040A040A040AЊЊ, reason: contains not printable characters */
            public static int f316040A040A040A040A = 2;

            /* JADX INFO: renamed from: Њ040AЊ040A040AЊЊ, reason: contains not printable characters */
            public static int f317040A040A040A = 0;

            /* JADX INFO: renamed from: ЊЊ040A040A040AЊЊ, reason: contains not printable characters */
            public static int f318040A040A040A = 1;

            /* JADX INFO: renamed from: ЊЊЊЊЊ040AЊ, reason: contains not printable characters */
            public static int f319040A = 40;

            /* JADX INFO: renamed from: ЮЮ042E042EЮЮ042E, reason: contains not printable characters */
            public static final /* synthetic */ int[] f320042E042E042E;

            static {
                int[] iArr = new int[ErrorCode.values().length];
                try {
                    try {
                        int iOrdinal = ErrorCode.TIMEOUT_ERR.ordinal();
                        if (((m735040A040A() + f318040A040A040A) * m735040A040A()) % f316040A040A040A040A != f317040A040A040A) {
                            f317040A040A040A = 63;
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
                    int i = f319040A;
                    if ((i * (m734040A040A() + i)) % f316040A040A040A040A != 0) {
                        f319040A = 70;
                        f317040A040A040A = m735040A040A();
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
                f320042E042E042E = iArr;
            }

            /* JADX INFO: renamed from: Њ040AЊЊЊ040AЊ, reason: contains not printable characters */
            public static int m734040A040A() {
                return 1;
            }

            /* JADX INFO: renamed from: ЊЊЊ040A040AЊЊ, reason: contains not printable characters */
            public static int m735040A040A() {
                return 33;
            }
        }

        private C0068() {
        }

        /* JADX INFO: renamed from: Њ040A040AЊ040AЊЊ, reason: contains not printable characters */
        public static int m727040A040A040A() {
            return 1;
        }

        /* JADX INFO: renamed from: Њ040AЊЊ040AЊЊ, reason: contains not printable characters */
        public static int m728040A040A() {
            return 91;
        }

        /* JADX INFO: renamed from: ѯ046F046F046Fѯѯѯ, reason: contains not printable characters */
        private final InMobileException.EnumC0017 m729046F046F046F(ErrorCode errorCode) {
            InMobileException.EnumC0017 enumC0017 = (InMobileException.EnumC0017) m731046F046F(errorCode).getSecond();
            int i = f313040A040A;
            if (((f312040A040A040A + i) * i) % f315040A != f314040A040A) {
                f313040A040A = m728040A040A();
                f314040A040A = 89;
            }
            return enumC0017;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: ѯ046Fѯ046Fѯѯѯ, reason: contains not printable characters */
        private final Pair<String, InMobileException.EnumC0017> m731046F046F(ErrorCode errorCode) throws NoWhenBranchMatchedException {
            String string;
            StringBuilder sb;
            String str;
            int i;
            InMobileException.EnumC0017 enumC0017 = InMobileException.EnumC0017.f14040E040E040E;
            switch (errorCode == null ? -1 : C0069.f320042E042E042E[errorCode.ordinal()]) {
                case -1:
                case TYPE_BYTES_VALUE:
                    string = "Google's FIDO client returned an unexpected result";
                    return new Pair<>(string, enumC0017);
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    enumC0017 = InMobileException.EnumC0017.f18040E040E;
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": TimeoutError - The operation timed out.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0017);
                case 2:
                    enumC0017 = InMobileException.EnumC0017.f18040E040E;
                    string = "Google's FIDO client encountered an error: NotAllowedError - The request is not allowed by the user agent or the platform in the current context, possibly because the user denied permission.";
                    int i2 = f313040A040A;
                    if (((f312040A040A040A + i2) * i2) % f315040A != f314040A040A) {
                        f313040A040A = 20;
                        i = 81;
                        f314040A040A = i;
                    }
                    return new Pair<>(string, enumC0017);
                case 3:
                    enumC0017 = InMobileException.EnumC0017.f13040E040E040E040E;
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": NetworkError - a network error occurred.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0017);
                case 4:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": NotSupportedError - The operation is not supported.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0017);
                case 5:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": InvalidStateError - The object is in an invalid state.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0017);
                case 6:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": SecurityError - The operation is insecure.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0017);
                case 7:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": AbortError - The operation was aborted.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0017);
                case 8:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": EncodingError - The encoding operation (either encoded or decoding) failed.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0017);
                case 9:
                    string = "Google's FIDO client encountered an error: UnknownError - The operation failed for an unknown transient reason (e.g. out of memory).";
                    int i3 = f313040A040A;
                    if ((i3 * (f312040A040A040A + i3)) % f315040A != 0) {
                        f313040A040A = 65;
                        i = 72;
                        f314040A040A = i;
                    }
                    return new Pair<>(string, enumC0017);
                case 10:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": ConstraintError - A mutation operation in a transaction failed because a constraint was not satisfied.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0017);
                case TYPE_MESSAGE_VALUE:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": DataError - Provided data is inadequate.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0017);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ѯѯ046F046Fѯѯѯ, reason: contains not printable characters */
        public final String m732046F046F(ErrorCode errorCode) {
            int i = f313040A040A;
            if ((i * (f312040A040A040A + i)) % f315040A != 0) {
                f313040A040A = m728040A040A();
                f312040A040A040A = 16;
            }
            String str = (String) m731046F046F(errorCode).getFirst();
            if (((f313040A040A + m727040A040A040A()) * f313040A040A) % f315040A != f314040A040A) {
                f313040A040A = m728040A040A();
                f314040A040A = 31;
            }
            return str;
        }

        /* JADX INFO: renamed from: ѯѯѯ046Fѯѯѯ, reason: contains not printable characters */
        public static final /* synthetic */ InMobileException.EnumC0017 m733046F(C0068 c0068, ErrorCode errorCode) {
            int i = f313040A040A;
            if (((f312040A040A040A + i) * i) % f315040A != f314040A040A) {
                if (((i + m727040A040A040A()) * f313040A040A) % f315040A != f314040A040A) {
                    f313040A040A = 16;
                    f314040A040A = m728040A040A();
                }
                f313040A040A = m728040A040A();
                f314040A040A = 37;
            }
            return c0068.m729046F046F046F(errorCode);
        }

        public /* synthetic */ C0068(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        C0068 c0068 = new C0068(null);
        int iM725040A = m725040A();
        if ((iM725040A * (m723040A040A() + iM725040A)) % m726040A() != 0) {
            int iM725040A2 = ((m725040A() + m723040A040A()) * m725040A()) % m726040A();
            m724040A040A();
        }
        Companion = c0068;
    }

    public InMobileFidoClientException(@Nullable String str, @Nullable ErrorCode errorCode) {
        super(str == null ? Companion.m732046F046F(errorCode) : str, null, C0068.m733046F(Companion, errorCode), 2, null);
    }

    /* JADX INFO: renamed from: Њ040A040AЊЊЊЊ, reason: contains not printable characters */
    public static int m723040A040A() {
        return 1;
    }

    /* JADX INFO: renamed from: Њ040AЊ040AЊЊЊ, reason: contains not printable characters */
    public static int m724040A040A() {
        return 0;
    }

    /* JADX INFO: renamed from: ЊЊ040AЊЊЊЊ, reason: contains not printable characters */
    public static int m725040A() {
        return 69;
    }

    /* JADX INFO: renamed from: ЊЊЊ040AЊЊЊ, reason: contains not printable characters */
    public static int m726040A() {
        return 2;
    }

    public /* synthetic */ InMobileFidoClientException(String str, ErrorCode errorCode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : errorCode);
    }
}
