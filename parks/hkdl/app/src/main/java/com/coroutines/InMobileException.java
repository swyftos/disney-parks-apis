package com.coroutines;

import android.os.Build;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rrdmyaixwdidvtq.θπθθθθθ;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0017B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0015\u001a\u00020\u0004H\u0007J\b\u0010\u0016\u001a\u00020\u0004H\u0007R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0003\u001a\u00020\u00048VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\r\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/inmobile/InMobileException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", MMEConstants.EMPTY, "cause", "code", "Lcom/inmobile/InMobileException$ErrorCode;", "(Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileException$ErrorCode;)V", "getCode", "()Lcom/inmobile/InMobileException$ErrorCode;", "debugMessage", "getDebugMessage", "()Ljava/lang/String;", "debugMessageDescription", "getMessage", "setMessage", "(Ljava/lang/String;)V", "methodCode", "getMethodCode$sse_stNormalRelease", "setMethodCode$sse_stNormalRelease", "getDeviceDescription", "getJsonString", "ErrorCode", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
public class InMobileException extends Exception {
    private final EnumC0000 code;
    private String debugMessageDescription;
    private String message;
    private String methodCode;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.inmobile.InMobileException$θθππθθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/inmobile/InMobileException$ErrorCode;", MMEConstants.EMPTY, MMEConstants.EMPTY, "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "sse_stNormalRelease"}, k = 1, mv = {1, 8, InMobileRootLogCallback.f2004420442}, xi = 48)
    public static final class EnumC0000 {

        /* JADX INFO: renamed from: Ў040E040E040EЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0000 f3040E040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎЎ040E040EЎ, reason: contains not printable characters */
        private static final /* synthetic */ EnumC0000[] f6040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎЎ040E040EЎ, reason: contains not printable characters */
        public static final EnumC0000 f9040E040E;

        /* JADX INFO: renamed from: ЎЎ040EЎЎ040EЎ, reason: contains not printable characters */
        private final int f10040E040E;

        /* JADX INFO: renamed from: Ў040E040EЎЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0000 f4040E040E040E = new EnumC0000("Ў040E040EЎЎ040EЎ", 0, 100);

        /* JADX INFO: renamed from: ЎЎЎ040EЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0000 f8040E040E = new EnumC0000("ЎЎЎ040EЎ040EЎ", 1, 101);

        /* JADX INFO: renamed from: Ў040EЎ040EЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0000 f5040E040E040E = new EnumC0000("Ў040EЎ040EЎ040EЎ", 2, 102);

        /* JADX INFO: renamed from: ЎЎ040E040EЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0000 f7040E040E040E = new EnumC0000("ЎЎ040E040EЎ040EЎ", 3, 103);

        static {
            EnumC0000 enumC0000 = new EnumC0000("Ў040E040E040EЎ040EЎ", 4, 104);
            int iM38043A043A043A043A043A = ((m38043A043A043A043A043A() + m39043A043A043A()) * m38043A043A043A043A043A()) % m40043A043A043A();
            m41043A043A();
            f3040E040E040E040E = enumC0000;
            f9040E040E = new EnumC0000("ЎЎЎЎ040E040EЎ", 5, 105);
            f6040E040E040E = m370400();
            int iM38043A043A043A043A043A2 = ((m38043A043A043A043A043A() + m39043A043A043A()) * m38043A043A043A043A043A()) % m40043A043A043A();
            m41043A043A();
        }

        private EnumC0000(String str, int i, int i2) {
            super(str, i);
            this.f10040E040E = i2;
        }

        public static EnumC0000[] values() {
            int iM38043A043A043A043A043A = ((m38043A043A043A043A043A() + m39043A043A043A()) * m38043A043A043A043A043A()) % m40043A043A043A();
            m41043A043A();
            int iM38043A043A043A043A043A2 = ((m38043A043A043A043A043A() + m39043A043A043A()) * m38043A043A043A043A043A()) % m40043A043A043A();
            m41043A043A();
            return (EnumC0000[]) f6040E040E040E.clone();
        }

        /* JADX INFO: renamed from: ЀЀ0400Ѐ0400ЀЀ, reason: contains not printable characters */
        public static EnumC0000 m3604000400(String str) {
            int iM38043A043A043A043A043A = m38043A043A043A043A043A();
            int iM39043A043A043A = (iM38043A043A043A043A043A * (m39043A043A043A() + iM38043A043A043A043A043A)) % m40043A043A043A();
            return (EnumC0000) θπθθθθθ.ППП041F041F041F041F(EnumC0000.class, str);
        }

        /* JADX INFO: renamed from: ЀЀЀЀ0400ЀЀ, reason: contains not printable characters */
        private static final /* synthetic */ EnumC0000[] m370400() {
            EnumC0000 enumC0000 = f4040E040E040E;
            EnumC0000 enumC0001 = f8040E040E;
            EnumC0000 enumC0002 = f5040E040E040E;
            EnumC0000 enumC0003 = f7040E040E040E;
            EnumC0000 enumC0004 = f3040E040E040E040E;
            int iM38043A043A043A043A043A = m38043A043A043A043A043A();
            int iM39043A043A043A = (iM38043A043A043A043A043A * (m39043A043A043A() + iM38043A043A043A043A043A)) % m40043A043A043A();
            EnumC0000[] enumC0000Arr = {enumC0000, enumC0001, enumC0002, enumC0003, enumC0004, f9040E040E};
            int iM38043A043A043A043A043A2 = ((m38043A043A043A043A043A() + m39043A043A043A()) * m38043A043A043A043A043A()) % m40043A043A043A();
            m41043A043A();
            return enumC0000Arr;
        }

        /* JADX INFO: renamed from: к043A043A043A043Aк043A, reason: contains not printable characters */
        public static int m38043A043A043A043A043A() {
            return 42;
        }

        /* JADX INFO: renamed from: к043Aккк043A043A, reason: contains not printable characters */
        public static int m39043A043A043A() {
            return 1;
        }

        /* JADX INFO: renamed from: кк043Aкк043A043A, reason: contains not printable characters */
        public static int m40043A043A043A() {
            return 2;
        }

        /* JADX INFO: renamed from: ккккк043A043A, reason: contains not printable characters */
        public static int m41043A043A() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѐ0400ЀЀ0400ЀЀ, reason: contains not printable characters */
        public final int m4204000400() {
            int i = this.f10040E040E;
            int iM38043A043A043A043A043A = ((m38043A043A043A043A043A() + m39043A043A043A()) * m38043A043A043A043A043A()) % m40043A043A043A();
            m41043A043A();
            return i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InMobileException(String str, String str2, EnumC0000 enumC0000) {
        super(str, new Throwable(str2));
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(enumC0000, "code");
        this.code = enumC0000;
        this.message = str;
        this.debugMessageDescription = str2 != null ? str2 : str;
    }

    /* JADX INFO: renamed from: к043A043Aк043Aк043A, reason: contains not printable characters */
    public static int m32043A043A043A043A() {
        return 63;
    }

    /* JADX INFO: renamed from: к043Aк043A043Aк043A, reason: contains not printable characters */
    public static int m33043A043A043A043A() {
        return 1;
    }

    /* JADX INFO: renamed from: кк043A043A043Aк043A, reason: contains not printable characters */
    public static int m34043A043A043A043A() {
        return 2;
    }

    /* JADX INFO: renamed from: ккк043A043Aк043A, reason: contains not printable characters */
    public static int m35043A043A043A() {
        return 0;
    }

    public final EnumC0000 getCode() {
        if (((m32043A043A043A043A() + m33043A043A043A043A()) * m32043A043A043A043A()) % m34043A043A043A043A() != m35043A043A043A()) {
            int iM32043A043A043A043A = ((m32043A043A043A043A() + m33043A043A043A043A()) * m32043A043A043A043A()) % m34043A043A043A043A();
            m35043A043A043A();
        }
        return this.code;
    }

    public final String getDebugMessage() {
        int i = Build.VERSION.SDK_INT;
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        String str3 = this.debugMessageDescription;
        int iM4204000400 = this.code.m4204000400();
        String str4 = this.methodCode;
        int iM32043A043A043A043A = ((m32043A043A043A043A() + m33043A043A043A043A()) * m32043A043A043A043A()) % m34043A043A043A043A();
        m35043A043A043A();
        int iM32043A043A043A043A2 = m32043A043A043A043A();
        int iM33043A043A043A043A = (iM32043A043A043A043A2 * (m33043A043A043A043A() + iM32043A043A043A043A2)) % m34043A043A043A043A();
        if (str4 == null) {
            str4 = MMEConstants.EMPTY;
        }
        return "InMobile-Android-ST-10.8.0 OS Version: " + i + " - " + str + " " + str2 + " - Message: " + str3 + " - Error Trace: " + iM4204000400 + " " + str4;
    }

    @Deprecated(message = "Use the debugMessage property instead", replaceWith = @ReplaceWith(expression = "this.debugMessage", imports = {}))
    public final String getDeviceDescription() {
        int iM32043A043A043A043A = ((m32043A043A043A043A() + m33043A043A043A043A()) * m32043A043A043A043A()) % m34043A043A043A043A();
        m35043A043A043A();
        String str = "\"InMobileSDK\": \"10.8.0\", \"manufacturer\": \"" + Build.MANUFACTURER + "\", \"model\": \"" + Build.MODEL + "\", \"androidOS\": \"" + Build.VERSION.SDK_INT + "\"";
        int iM32043A043A043A043A2 = m32043A043A043A043A();
        int iM33043A043A043A043A = (iM32043A043A043A043A2 * (m33043A043A043A043A() + iM32043A043A043A043A2)) % m34043A043A043A043A();
        return str;
    }

    @Deprecated(message = "Use the debugMessage property instead", replaceWith = @ReplaceWith(expression = "this.debugMessage", imports = {}))
    public final String getJsonString() {
        Throwable cause;
        String message = null;
        if (getCause() != null && (cause = getCause()) != null) {
            message = cause.getMessage();
        }
        String str = "{\"InMobileException\": {\"message\": \"" + getMessage() + "\", \"cause\": \"" + message + "\", \"deviceInfo\": {" + getDeviceDescription() + "}}}";
        int iM32043A043A043A043A = m32043A043A043A043A();
        int iM33043A043A043A043A = (iM32043A043A043A043A * (m33043A043A043A043A() + iM32043A043A043A043A)) % m34043A043A043A043A();
        return str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        int iM32043A043A043A043A = ((m32043A043A043A043A() + m33043A043A043A043A()) * m32043A043A043A043A()) % m34043A043A043A043A();
        m35043A043A043A();
        return this.code == EnumC0000.f4040E040E040E ? "Unknown Error. Please see debug message for more information." : this.message;
    }

    public final String getMethodCode$sse_stNormalRelease() {
        int iM32043A043A043A043A = m32043A043A043A043A();
        int iM33043A043A043A043A = iM32043A043A043A043A * (m33043A043A043A043A() + iM32043A043A043A043A);
        int iM34043A043A043A043A = m34043A043A043A043A();
        int iM32043A043A043A043A2 = m32043A043A043A043A();
        int iM33043A043A043A043A2 = (iM32043A043A043A043A2 * (m33043A043A043A043A() + iM32043A043A043A043A2)) % m34043A043A043A043A();
        int i = iM33043A043A043A043A % iM34043A043A043A043A;
        return this.methodCode;
    }

    public void setMessage(String str) {
        if (((m32043A043A043A043A() + m33043A043A043A043A()) * m32043A043A043A043A()) % m34043A043A043A043A() != m35043A043A043A()) {
            int iM32043A043A043A043A = ((m32043A043A043A043A() + m33043A043A043A043A()) * m32043A043A043A043A()) % m34043A043A043A043A();
            m35043A043A043A();
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public final void setMethodCode$sse_stNormalRelease(String str) {
        int iM32043A043A043A043A = m32043A043A043A043A();
        int iM33043A043A043A043A = (iM32043A043A043A043A * (m33043A043A043A043A() + iM32043A043A043A043A)) % m34043A043A043A043A();
        this.methodCode = str;
    }

    public /* synthetic */ InMobileException(String str, String str2, EnumC0000 enumC0000, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? EnumC0000.f4040E040E040E : enumC0000);
    }
}
