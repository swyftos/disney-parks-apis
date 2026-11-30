package com.threatmetrix.TrustDefender;

import android.content.Intent;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes6.dex */
public class StrongAuth {
    public static final String AUTH_ACTION;
    public static final String AUTH_CONTEXT;
    public static final String AUTH_METHOD;
    public static final String AUTH_PROMPT;
    public static final String AUTH_SESSION;
    public static final String AUTH_TITLE;

    /* JADX INFO: renamed from: b04490449щ0449щ0449, reason: contains not printable characters */
    private static final String f1011b0449044904490449;

    /* JADX INFO: renamed from: b0449щ04490449щ0449, reason: contains not printable characters */
    public static int f1012b0449044904490449 = 1;

    /* JADX INFO: renamed from: bщ044904490449щ0449, reason: contains not printable characters */
    public static int f1013b0449044904490449 = 2;

    /* JADX INFO: renamed from: bщщ04490449щ0449, reason: contains not printable characters */
    public static int f1014b044904490449 = 27;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class AuthenticationStatus {
        public static final AuthenticationStatus THM_STRONG_AUTH_CANCELLED;
        public static final AuthenticationStatus THM_STRONG_AUTH_FAILED;
        public static final AuthenticationStatus THM_STRONG_AUTH_NOT_POSSIBLE;
        public static final AuthenticationStatus THM_STRONG_AUTH_OK;

        /* JADX INFO: renamed from: b0449044904490449щ0449, reason: contains not printable characters */
        private static final /* synthetic */ AuthenticationStatus[] f1015b04490449044904490449;

        static {
            String strM6267b043704370437 = wjjjjj.m6267b043704370437("\u0007հV[\\mյնշ]bctռ", (char) 254, Typography.dollar, (char) 3);
            Class cls = Character.TYPE;
            try {
                try {
                    THM_STRONG_AUTH_NOT_POSSIBLE = new AuthenticationStatus((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls).invoke(null, "YNTg\\^][[UnQff[scekwiinof`ke", Character.valueOf(AbstractJsonLexerKt.COMMA), (char) 4), 0);
                    try {
                        THM_STRONG_AUTH_OK = new AuthenticationStatus((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("GҲҳ\u0018\u001d\u001e/Ҹҹ\u001e#$5Ҿ", '2', (char) 1), String.class, cls, cls, cls).invoke(null, "1$(9,,)%#\u001b2\u0013&$\u0017-\u001c\u0017", Character.valueOf(AbstractJsonLexerKt.BEGIN_LIST), (char) 198, (char) 2), 1);
                        while (true) {
                            try {
                                int[] iArr = new int[-1];
                            } catch (Exception unused) {
                                try {
                                    THM_STRONG_AUTH_FAILED = new AuthenticationStatus((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("gӒӓ8=>OӘә>CDUӞ", AbstractJsonLexerKt.COMMA, (char) 4), String.class, cls, cls, cls).invoke(null, "xms\u0007{}|zzt\u000ep\u0006\u0006z\u0013zv\u007f\u0004}}", (char) 254, Character.valueOf(Typography.dollar), (char) 3), 2);
                                    try {
                                        THM_STRONG_AUTH_CANCELLED = new AuthenticationStatus((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("?̫\u000b\u000e\r\u001c̦̥̤\u0004\u0007\u0006\u0015̟", AbstractJsonLexerKt.BEGIN_LIST, (char) 198, (char) 2), String.class, cls, cls).invoke(null, "9.4G<>=;;5N1FF;S87E;>FGAA", '2', (char) 1), 3);
                                        int iM5959b042F042F042F = m5959b042F042F042F();
                                        int iM5960b042F042F = (iM5959b042F042F042F * (m5960b042F042F() + iM5959b042F042F042F)) % m5957b042F042F042F042F();
                                        f1015b04490449044904490449 = new AuthenticationStatus[]{THM_STRONG_AUTH_NOT_POSSIBLE, THM_STRONG_AUTH_OK, THM_STRONG_AUTH_FAILED, THM_STRONG_AUTH_CANCELLED};
                                        return;
                                    } catch (InvocationTargetException e) {
                                        throw e.getCause();
                                    }
                                } catch (InvocationTargetException e2) {
                                    throw e2.getCause();
                                } catch (Exception e3) {
                                    throw e3;
                                }
                            }
                        }
                    } catch (InvocationTargetException e4) {
                        throw e4.getCause();
                    }
                } catch (Exception e5) {
                    throw e5;
                }
            } catch (InvocationTargetException e6) {
                throw e6.getCause();
            }
        }

        private AuthenticationStatus(String str, int i) {
            super(str, i);
        }

        /* JADX INFO: renamed from: b042F042F042FЯЯ042FЯ, reason: contains not printable characters */
        public static int m5957b042F042F042F042F() {
            return 2;
        }

        /* JADX INFO: renamed from: b042FЯ042FЯЯ042FЯ, reason: contains not printable characters */
        public static int m5958b042F042F042F() {
            return 0;
        }

        /* JADX INFO: renamed from: bЯ042F042FЯЯ042FЯ, reason: contains not printable characters */
        public static int m5959b042F042F042F() {
            return 37;
        }

        /* JADX INFO: renamed from: bЯЯ042FЯЯ042FЯ, reason: contains not printable characters */
        public static int m5960b042F042F() {
            return 1;
        }

        public static AuthenticationStatus valueOf(String str) {
            while (true) {
                try {
                    int[] iArr = new int[-1];
                    int iM5959b042F042F042F = ((m5959b042F042F042F() + m5960b042F042F()) * m5959b042F042F042F()) % m5957b042F042F042F042F();
                    m5958b042F042F042F();
                } catch (Exception unused) {
                    return (AuthenticationStatus) Enum.valueOf(AuthenticationStatus.class, str);
                }
            }
        }

        public static AuthenticationStatus[] values() {
            while (true) {
                try {
                    int[] iArr = new int[-1];
                } catch (Exception unused) {
                    try {
                        throw null;
                    } catch (Exception unused2) {
                        while (true) {
                            try {
                                int[] iArr2 = new int[-1];
                            } catch (Exception unused3) {
                                return (AuthenticationStatus[]) f1015b04490449044904490449.clone();
                            }
                        }
                    }
                }
            }
        }
    }

    public interface StrongAuthCallback {
        int callIntent(Intent intent);
    }

    public static final class StrongAuthConfiguration {

        /* JADX INFO: renamed from: b044904490449щ04490449, reason: contains not printable characters */
        public static int f1016b04490449044904490449 = 1;

        /* JADX INFO: renamed from: b0449щщ044904490449, reason: contains not printable characters */
        public static int f1017b0449044904490449 = 0;

        /* JADX INFO: renamed from: bщ04490449щ04490449, reason: contains not printable characters */
        public static int f1018b0449044904490449 = 18;

        /* JADX INFO: renamed from: bщщщ044904490449, reason: contains not printable characters */
        public static int f1019b044904490449 = 2;

        /* JADX INFO: renamed from: b04490449щщ04490449, reason: contains not printable characters */
        public String f1020b0449044904490449;

        /* JADX INFO: renamed from: b0449щ0449щ04490449, reason: contains not printable characters */
        public String f1021b0449044904490449;

        /* JADX INFO: renamed from: b0449щщщ04490449, reason: contains not printable characters */
        public String f1022b044904490449;

        /* JADX INFO: renamed from: bщ0449щщ04490449, reason: contains not printable characters */
        public String f1023b044904490449;

        /* JADX INFO: renamed from: bщщ0449щ04490449, reason: contains not printable characters */
        public String f1024b044904490449;

        /* JADX INFO: renamed from: bщщщщ04490449, reason: contains not printable characters */
        public String f1025b04490449;

        public StrongAuthConfiguration() {
        }

        public StrongAuthConfiguration(String str, String str2, String str3, String str4, String str5, String str6) {
            this.f1021b0449044904490449 = str2;
            this.f1020b0449044904490449 = str6;
            this.f1023b044904490449 = str4;
            this.f1022b044904490449 = str3;
            this.f1025b04490449 = str;
            this.f1024b044904490449 = str5;
        }

        /* JADX INFO: renamed from: b042FЯЯ042FЯ042FЯ, reason: contains not printable characters */
        public static int m5961b042F042F042F() {
            return 95;
        }

        /* JADX INFO: renamed from: bЯЯЯ042FЯ042FЯ, reason: contains not printable characters */
        public static int m5962b042F042F() {
            return 0;
        }

        public StrongAuthConfiguration setAuthAction(String str) {
            int i = f1018b0449044904490449;
            int iM5961b042F042F042F = m5961b042F042F042F();
            if ((iM5961b042F042F042F * (f1016b04490449044904490449 + iM5961b042F042F042F)) % f1019b044904490449 != 0) {
                f1018b0449044904490449 = 75;
                f1017b0449044904490449 = m5961b042F042F042F();
            }
            if ((i * (f1016b04490449044904490449 + i)) % f1019b044904490449 != 0) {
                f1018b0449044904490449 = m5961b042F042F042F();
                f1017b0449044904490449 = m5961b042F042F042F();
            }
            this.f1025b04490449 = str;
            return this;
        }

        public StrongAuthConfiguration setAuthContext(String str) {
            int i = f1018b0449044904490449;
            if (((f1016b04490449044904490449 + i) * i) % f1019b044904490449 != m5962b042F042F()) {
                f1018b0449044904490449 = 58;
                f1017b0449044904490449 = m5961b042F042F042F();
            }
            this.f1023b044904490449 = str;
            return this;
        }

        public StrongAuthConfiguration setAuthMethod(String str) {
            this.f1021b0449044904490449 = str;
            int i = f1018b0449044904490449;
            if ((i * (f1016b04490449044904490449 + i)) % f1019b044904490449 != 0) {
                int iM5961b042F042F042F = m5961b042F042F042F();
                f1018b0449044904490449 = iM5961b042F042F042F;
                f1017b0449044904490449 = 24;
                if ((iM5961b042F042F042F * (f1016b04490449044904490449 + iM5961b042F042F042F)) % f1019b044904490449 != 0) {
                    f1018b0449044904490449 = 73;
                    f1017b0449044904490449 = 92;
                }
            }
            return this;
        }

        public StrongAuthConfiguration setAuthPrompt(String str) {
            this.f1020b0449044904490449 = str;
            try {
                throw null;
            } catch (Exception unused) {
                f1018b0449044904490449 = 39;
                try {
                    throw null;
                } catch (Exception unused2) {
                    f1018b0449044904490449 = m5961b042F042F042F();
                    return this;
                }
            }
        }

        public StrongAuthConfiguration setAuthSession(String str) {
            this.f1022b044904490449 = str;
            int i = f1018b0449044904490449;
            if (((f1016b04490449044904490449 + i) * i) % f1019b044904490449 != f1017b0449044904490449) {
                f1018b0449044904490449 = 13;
                f1017b0449044904490449 = m5961b042F042F042F();
            }
            if ((i * (f1016b04490449044904490449 + i)) % f1019b044904490449 != 0) {
                f1018b0449044904490449 = 39;
                f1016b04490449044904490449 = m5961b042F042F042F();
            }
            return this;
        }

        public StrongAuthConfiguration setAuthTitle(String str) {
            int i = f1018b0449044904490449;
            if ((i * (f1016b04490449044904490449 + i)) % f1019b044904490449 != 0) {
                f1018b0449044904490449 = 86;
                f1017b0449044904490449 = m5961b042F042F042F();
            }
            int i2 = f1018b0449044904490449;
            if ((i2 * (f1016b04490449044904490449 + i2)) % f1019b044904490449 != 0) {
                f1018b0449044904490449 = m5961b042F042F042F();
                f1017b0449044904490449 = m5961b042F042F042F();
            }
            this.f1024b044904490449 = str;
            return this;
        }
    }

    public interface StrongAuthPromptCallback extends StrongAuthCallback {
        AuthenticationStatus prompt(String str, String str2, String str3);
    }

    static {
        int i = f1014b044904490449;
        if (((f1012b0449044904490449 + i) * i) % f1013b0449044904490449 != m5955b042F042F042F042F()) {
            f1014b044904490449 = m5956b042F042F042F();
            f1012b0449044904490449 = m5956b042F042F042F();
        }
        String str = AUTH_METHOD;
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("UǄǃ #\"1ƾƽ\u001a\u001d\u001c+Ƹ", (char) 216, (char) 3);
        Class cls = Character.TYPE;
        try {
            try {
                AUTH_METHOD = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, str, (char) 159, (char) 5, (char) 1);
                try {
                    try {
                        AUTH_ACTION = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("P̼̻\u001b\u001e\u001d,̶̵\u0015\u0018\u0017&̰", (char) 136, (char) 5), String.class, cls, cls, cls).invoke(null, AUTH_ACTION, 'h', 'a', (char) 0);
                        try {
                            AUTH_SESSION = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("2МЛ|\u007f~\u000eЖЕvyx\bА", '0', (char) 2), String.class, cls, cls, cls).invoke(null, AUTH_SESSION, (char) 216, (char) 173, (char) 2);
                            try {
                                AUTH_CONTEXT = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Xт$'&5нмл\u001d \u001f.ж", (char) 4, (char) 6, (char) 2), String.class, cls, cls).invoke(null, AUTH_CONTEXT, (char) 211, (char) 4);
                                try {
                                    AUTH_PROMPT = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0017ʄbedsɿɾɽ[^]lɸ", (char) 228, (char) 5), String.class, cls, cls).invoke(null, AUTH_PROMPT, Character.valueOf(Typography.less), (char) 2);
                                    try {
                                        throw null;
                                    } catch (Exception unused) {
                                        try {
                                            AUTH_TITLE = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0002ϮQVWhϳϴϵX]^oϺ", 'h', (char) 200, (char) 0), String.class, cls, cls).invoke(null, AUTH_TITLE, (char) 4, (char) 0);
                                            f1011b0449044904490449 = kkmkkk.m6355b041D041D041D(StrongAuth.class);
                                        } catch (InvocationTargetException e) {
                                            throw e.getCause();
                                        }
                                    }
                                } catch (InvocationTargetException e2) {
                                    throw e2.getCause();
                                }
                            } catch (InvocationTargetException e3) {
                                throw e3.getCause();
                            }
                        } catch (InvocationTargetException e4) {
                            throw e4.getCause();
                        }
                    } catch (Exception e5) {
                        throw e5;
                    }
                } catch (InvocationTargetException e6) {
                    throw e6.getCause();
                }
            } catch (InvocationTargetException e7) {
                throw e7.getCause();
            }
        } catch (Exception e8) {
            throw e8;
        }
    }

    private StrongAuth() {
    }

    /* JADX INFO: renamed from: b042F042FЯ042FЯ042FЯ, reason: contains not printable characters */
    public static int m5955b042F042F042F042F() {
        return 0;
    }

    /* JADX INFO: renamed from: bЯ042FЯ042FЯ042FЯ, reason: contains not printable characters */
    public static int m5956b042F042F042F() {
        return 86;
    }
}
