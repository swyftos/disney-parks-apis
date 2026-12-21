package com.inmobile.auth;

import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import com.inmobile.InMobileException;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u001d\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/inmobile/auth/InMobileFidoClientException;", "Lcom/inmobile/InMobileException;", "message", "", "gmsErrorCode", "Lcom/google/android/gms/fido/fido2/api/common/ErrorCode;", "(Ljava/lang/String;Lcom/google/android/gms/fido/fido2/api/common/ErrorCode;)V", "Companion", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InMobileFidoClientException extends InMobileException {
    private static final C0054 Companion;

    /* JADX INFO: renamed from: com.inmobile.auth.InMobileFidoClientException$ααίαααί, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002¨\u0006\u000b"}, d2 = {"Lcom/inmobile/auth/InMobileFidoClientException$Companion;", "", "()V", "getErrorMessageAndCode", "Lkotlin/Pair;", "", "Lcom/inmobile/InMobileException$ErrorCode;", "gmsErrorCode", "Lcom/google/android/gms/fido/fido2/api/common/ErrorCode;", "getGmsErrorMessage", "getInMobileErrorCode", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public private static final class C0054 {

        /* JADX INFO: renamed from: Њ040A040A040AЊЊЊ, reason: contains not printable characters */
        public static int f302040A040A040A = 1;

        /* JADX INFO: renamed from: ЊЊ040A040AЊЊЊ, reason: contains not printable characters */
        public static int f303040A040A = 98;

        /* JADX INFO: renamed from: ЊЊ040AЊ040AЊЊ, reason: contains not printable characters */
        public static int f304040A040A = 0;

        /* JADX INFO: renamed from: ЊЊЊЊ040AЊЊ, reason: contains not printable characters */
        public static int f305040A = 2;

        /* JADX INFO: renamed from: com.inmobile.auth.InMobileFidoClientException$ααίαααί$αίίαααί, reason: contains not printable characters */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public /* synthetic */ class C0055 {

            /* JADX INFO: renamed from: Њ040A040A040A040AЊЊ, reason: contains not printable characters */
            public static int f306040A040A040A040A = 2;

            /* JADX INFO: renamed from: Њ040AЊ040A040AЊЊ, reason: contains not printable characters */
            public static int f307040A040A040A = 0;

            /* JADX INFO: renamed from: ЊЊ040A040A040AЊЊ, reason: contains not printable characters */
            public static int f308040A040A040A = 1;

            /* JADX INFO: renamed from: ЊЊЊЊЊ040AЊ, reason: contains not printable characters */
            public static int f309040A = 40;

            /* JADX INFO: renamed from: ЮЮ042E042EЮЮ042E, reason: contains not printable characters */
            public static final /* synthetic */ int[] f310042E042E042E;

            static {
                int[] iArr = new int[ErrorCode.values().length];
                try {
                    try {
                        int iOrdinal = ErrorCode.TIMEOUT_ERR.ordinal();
                        if (((m426040A040A() + f308040A040A040A) * m426040A040A()) % f306040A040A040A040A != f307040A040A040A) {
                            f307040A040A040A = 63;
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
                    int i = f309040A;
                    if ((i * (m425040A040A() + i)) % f306040A040A040A040A != 0) {
                        f309040A = 70;
                        f307040A040A040A = m426040A040A();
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
                f310042E042E042E = iArr;
            }

            /* JADX INFO: renamed from: Њ040AЊЊЊ040AЊ, reason: contains not printable characters */
            public static int m425040A040A() {
                return 1;
            }

            /* JADX INFO: renamed from: ЊЊЊ040A040AЊЊ, reason: contains not printable characters */
            public static int m426040A040A() {
                return 33;
            }
        }

        private C0054() {
        }

        public /* synthetic */ C0054(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: Њ040A040AЊ040AЊЊ, reason: contains not printable characters */
        public static int m418040A040A040A() {
            return 1;
        }

        /* JADX INFO: renamed from: Њ040AЊЊ040AЊЊ, reason: contains not printable characters */
        public static int m419040A040A() {
            return 91;
        }

        /* JADX INFO: renamed from: ѯ046F046F046Fѯѯѯ, reason: contains not printable characters */
        private final InMobileException.EnumC0002 m420046F046F046F(ErrorCode errorCode) {
            InMobileException.EnumC0002 enumC0002 = (InMobileException.EnumC0002) m422046F046F(errorCode).getSecond();
            int i = f303040A040A;
            if (((f302040A040A040A + i) * i) % f305040A != f304040A040A) {
                f303040A040A = m419040A040A();
                f304040A040A = 89;
            }
            return enumC0002;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX INFO: renamed from: ѯ046Fѯ046Fѯѯѯ, reason: contains not printable characters */
        private final Pair<String, InMobileException.EnumC0002> m422046F046F(ErrorCode errorCode) throws NoWhenBranchMatchedException {
            String string;
            StringBuilder sb;
            String str;
            int i;
            InMobileException.EnumC0002 enumC0002 = InMobileException.EnumC0002.f4040E040E040E;
            switch (errorCode == null ? -1 : C0055.f310042E042E042E[errorCode.ordinal()]) {
                case -1:
                case OTResponseCode.MULTI_PROFILE_SWITCH_PROFILE_NOT_ALLOWED /* 12 */:
                    string = "Google's FIDO client returned an unexpected result";
                    return new Pair<>(string, enumC0002);
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 1:
                    enumC0002 = InMobileException.EnumC0002.f8040E040E;
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": TimeoutError - The operation timed out.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0002);
                case 2:
                    enumC0002 = InMobileException.EnumC0002.f8040E040E;
                    string = "Google's FIDO client encountered an error: NotAllowedError - The request is not allowed by the user agent or the platform in the current context, possibly because the user denied permission.";
                    int i2 = f303040A040A;
                    if (((f302040A040A040A + i2) * i2) % f305040A != f304040A040A) {
                        f303040A040A = 20;
                        i = 81;
                        f304040A040A = i;
                    }
                    return new Pair<>(string, enumC0002);
                case 3:
                    enumC0002 = InMobileException.EnumC0002.f3040E040E040E040E;
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": NetworkError - a network error occurred.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0002);
                case 4:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": NotSupportedError - The operation is not supported.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0002);
                case 5:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": InvalidStateError - The object is in an invalid state.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0002);
                case 6:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": SecurityError - The operation is insecure.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0002);
                case 7:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": AbortError - The operation was aborted.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0002);
                case 8:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": EncodingError - The encoding operation (either encoded or decoding) failed.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0002);
                case 9:
                    string = "Google's FIDO client encountered an error: UnknownError - The operation failed for an unknown transient reason (e.g. out of memory).";
                    int i3 = f303040A040A;
                    if ((i3 * (f302040A040A040A + i3)) % f305040A != 0) {
                        f303040A040A = 65;
                        i = 72;
                        f304040A040A = i;
                    }
                    return new Pair<>(string, enumC0002);
                case 10:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": ConstraintError - A mutation operation in a transaction failed because a constraint was not satisfied.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0002);
                case 11:
                    sb = new StringBuilder();
                    sb.append("Google's FIDO client encountered an error");
                    str = ": DataError - Provided data is inadequate.";
                    sb.append(str);
                    string = sb.toString();
                    return new Pair<>(string, enumC0002);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: ѯѯ046F046Fѯѯѯ, reason: contains not printable characters */
        public final String m423046F046F(ErrorCode errorCode) {
            int i = f303040A040A;
            if ((i * (f302040A040A040A + i)) % f305040A != 0) {
                f303040A040A = m419040A040A();
                f302040A040A040A = 16;
            }
            String str = (String) m422046F046F(errorCode).getFirst();
            if (((f303040A040A + m418040A040A040A()) * f303040A040A) % f305040A != f304040A040A) {
                f303040A040A = m419040A040A();
                f304040A040A = 31;
            }
            return str;
        }

        /* JADX INFO: renamed from: ѯѯѯ046Fѯѯѯ, reason: contains not printable characters */
        public static final /* synthetic */ InMobileException.EnumC0002 m424046F(C0054 c0054, ErrorCode errorCode) {
            int i = f303040A040A;
            if (((f302040A040A040A + i) * i) % f305040A != f304040A040A) {
                if (((i + m418040A040A040A()) * f303040A040A) % f305040A != f304040A040A) {
                    f303040A040A = 16;
                    f304040A040A = m419040A040A();
                }
                f303040A040A = m419040A040A();
                f304040A040A = 37;
            }
            return c0054.m420046F046F046F(errorCode);
        }
    }

    static {
        C0054 c0054 = new C0054(null);
        int iM416040A = m416040A();
        if ((iM416040A * (m414040A040A() + iM416040A)) % m417040A() != 0) {
            int iM416040A2 = ((m416040A() + m414040A040A()) * m416040A()) % m417040A();
            m415040A040A();
        }
        Companion = c0054;
    }

    public InMobileFidoClientException(String str, ErrorCode errorCode) {
        super(str == null ? Companion.m423046F046F(errorCode) : str, null, C0054.m424046F(Companion, errorCode), 2, null);
    }

    public /* synthetic */ InMobileFidoClientException(String str, ErrorCode errorCode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : errorCode);
    }

    /* JADX INFO: renamed from: Њ040A040AЊЊЊЊ, reason: contains not printable characters */
    public static int m414040A040A() {
        return 1;
    }

    /* JADX INFO: renamed from: Њ040AЊ040AЊЊЊ, reason: contains not printable characters */
    public static int m415040A040A() {
        return 0;
    }

    /* JADX INFO: renamed from: ЊЊ040AЊЊЊЊ, reason: contains not printable characters */
    public static int m416040A() {
        return 69;
    }

    /* JADX INFO: renamed from: ЊЊЊ040AЊЊЊ, reason: contains not printable characters */
    public static int m417040A() {
        return 2;
    }
}
