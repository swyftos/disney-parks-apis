package com.coroutines;

import android.os.Build;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rrdmyaixwdidvtq.θπθθθθθ;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0017B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0015\u001a\u00020\u0004H\u0007J\b\u0010\u0016\u001a\u00020\u0004H\u0007R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0003\u001a\u00020\u00048VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\r\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/inmobile/InMobileException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", CallDialogFragment.MESSAGE_ARGS, "", "cause", "code", "Lcom/inmobile/InMobileException$ErrorCode;", "(Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileException$ErrorCode;)V", "getCode", "()Lcom/inmobile/InMobileException$ErrorCode;", "debugMessage", "getDebugMessage", "()Ljava/lang/String;", "debugMessageDescription", "getMessage", "setMessage", "(Ljava/lang/String;)V", "methodCode", "getMethodCode$sse_stNormalRelease", "setMethodCode$sse_stNormalRelease", "getDeviceDescription", "getJsonString", "ErrorCode", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class InMobileException extends Exception {

    @NotNull
    private final EnumC0106 code;

    @NotNull
    private String debugMessageDescription;

    @NotNull
    private String message;

    @Nullable
    private String methodCode;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.inmobile.InMobileException$θθππθθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/inmobile/InMobileException$ErrorCode;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class EnumC0106 {

        /* JADX INFO: renamed from: Ў040E040E040EЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0106 f44040E040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎЎ040E040EЎ, reason: contains not printable characters */
        private static final /* synthetic */ EnumC0106[] f47040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎЎ040E040EЎ, reason: contains not printable characters */
        public static final EnumC0106 f50040E040E;

        /* JADX INFO: renamed from: ЎЎ040EЎЎ040EЎ, reason: contains not printable characters */
        private final int f51040E040E;

        /* JADX INFO: renamed from: Ў040E040EЎЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0106 f45040E040E040E = new EnumC0106("Ў040E040EЎЎ040EЎ", 0, 100);

        /* JADX INFO: renamed from: ЎЎЎ040EЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0106 f49040E040E = new EnumC0106("ЎЎЎ040EЎ040EЎ", 1, 101);

        /* JADX INFO: renamed from: Ў040EЎ040EЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0106 f46040E040E040E = new EnumC0106("Ў040EЎ040EЎ040EЎ", 2, 102);

        /* JADX INFO: renamed from: ЎЎ040E040EЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0106 f48040E040E040E = new EnumC0106("ЎЎ040E040EЎ040EЎ", 3, 103);

        static {
            EnumC0106 enumC0106 = new EnumC0106("Ў040E040E040EЎ040EЎ", 4, 104);
            int iM476043A043A043A043A043A = ((m476043A043A043A043A043A() + m477043A043A043A()) * m476043A043A043A043A043A()) % m478043A043A043A();
            m479043A043A();
            f44040E040E040E040E = enumC0106;
            f50040E040E = new EnumC0106("ЎЎЎЎ040E040EЎ", 5, 105);
            f47040E040E040E = m4750400();
            int iM476043A043A043A043A043A2 = ((m476043A043A043A043A043A() + m477043A043A043A()) * m476043A043A043A043A043A()) % m478043A043A043A();
            m479043A043A();
        }

        private EnumC0106(String str, int i, int i2) {
            super(str, i);
            this.f51040E040E = i2;
        }

        public static EnumC0106[] values() {
            int iM476043A043A043A043A043A = ((m476043A043A043A043A043A() + m477043A043A043A()) * m476043A043A043A043A043A()) % m478043A043A043A();
            m479043A043A();
            int iM476043A043A043A043A043A2 = ((m476043A043A043A043A043A() + m477043A043A043A()) * m476043A043A043A043A043A()) % m478043A043A043A();
            m479043A043A();
            return (EnumC0106[]) f47040E040E040E.clone();
        }

        /* JADX INFO: renamed from: ЀЀ0400Ѐ0400ЀЀ, reason: contains not printable characters */
        public static EnumC0106 m47404000400(String str) {
            int iM476043A043A043A043A043A = m476043A043A043A043A043A();
            int iM477043A043A043A = (iM476043A043A043A043A043A * (m477043A043A043A() + iM476043A043A043A043A043A)) % m478043A043A043A();
            return (EnumC0106) θπθθθθθ.ППП041F041F041F041F(EnumC0106.class, str);
        }

        /* JADX INFO: renamed from: ЀЀЀЀ0400ЀЀ, reason: contains not printable characters */
        private static final /* synthetic */ EnumC0106[] m4750400() {
            EnumC0106 enumC0106 = f45040E040E040E;
            EnumC0106 enumC0107 = f49040E040E;
            EnumC0106 enumC0108 = f46040E040E040E;
            EnumC0106 enumC0109 = f48040E040E040E;
            EnumC0106 enumC01010 = f44040E040E040E040E;
            int iM476043A043A043A043A043A = m476043A043A043A043A043A();
            int iM477043A043A043A = (iM476043A043A043A043A043A * (m477043A043A043A() + iM476043A043A043A043A043A)) % m478043A043A043A();
            EnumC0106[] enumC0106Arr = {enumC0106, enumC0107, enumC0108, enumC0109, enumC01010, f50040E040E};
            int iM476043A043A043A043A043A2 = ((m476043A043A043A043A043A() + m477043A043A043A()) * m476043A043A043A043A043A()) % m478043A043A043A();
            m479043A043A();
            return enumC0106Arr;
        }

        /* JADX INFO: renamed from: к043A043A043A043Aк043A, reason: contains not printable characters */
        public static int m476043A043A043A043A043A() {
            return 42;
        }

        /* JADX INFO: renamed from: к043Aккк043A043A, reason: contains not printable characters */
        public static int m477043A043A043A() {
            return 1;
        }

        /* JADX INFO: renamed from: кк043Aкк043A043A, reason: contains not printable characters */
        public static int m478043A043A043A() {
            return 2;
        }

        /* JADX INFO: renamed from: ккккк043A043A, reason: contains not printable characters */
        public static int m479043A043A() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѐ0400ЀЀ0400ЀЀ, reason: contains not printable characters */
        public final int m48004000400() {
            int i = this.f51040E040E;
            int iM476043A043A043A043A043A = ((m476043A043A043A043A043A() + m477043A043A043A()) * m476043A043A043A043A043A()) % m478043A043A043A();
            m479043A043A();
            return i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InMobileException(@NotNull String str, @Nullable String str2, @NotNull EnumC0106 enumC0106) {
        super(str, new Throwable(str2));
        Intrinsics.checkNotNullParameter(str, CallDialogFragment.MESSAGE_ARGS);
        Intrinsics.checkNotNullParameter(enumC0106, "code");
        this.code = enumC0106;
        this.message = str;
        this.debugMessageDescription = str2 != null ? str2 : str;
    }

    /* JADX INFO: renamed from: к043A043Aк043Aк043A, reason: contains not printable characters */
    public static int m470043A043A043A043A() {
        return 63;
    }

    /* JADX INFO: renamed from: к043Aк043A043Aк043A, reason: contains not printable characters */
    public static int m471043A043A043A043A() {
        return 1;
    }

    /* JADX INFO: renamed from: кк043A043A043Aк043A, reason: contains not printable characters */
    public static int m472043A043A043A043A() {
        return 2;
    }

    /* JADX INFO: renamed from: ккк043A043Aк043A, reason: contains not printable characters */
    public static int m473043A043A043A() {
        return 0;
    }

    @NotNull
    public final EnumC0106 getCode() {
        if (((m470043A043A043A043A() + m471043A043A043A043A()) * m470043A043A043A043A()) % m472043A043A043A043A() != m473043A043A043A()) {
            int iM470043A043A043A043A = ((m470043A043A043A043A() + m471043A043A043A043A()) * m470043A043A043A043A()) % m472043A043A043A043A();
            m473043A043A043A();
        }
        return this.code;
    }

    @NotNull
    public final String getDebugMessage() {
        int i = Build.VERSION.SDK_INT;
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        String str3 = this.debugMessageDescription;
        int iM48004000400 = this.code.m48004000400();
        String str4 = this.methodCode;
        int iM470043A043A043A043A = ((m470043A043A043A043A() + m471043A043A043A043A()) * m470043A043A043A043A()) % m472043A043A043A043A();
        m473043A043A043A();
        int iM470043A043A043A043A2 = m470043A043A043A043A();
        int iM471043A043A043A043A = (iM470043A043A043A043A2 * (m471043A043A043A043A() + iM470043A043A043A043A2)) % m472043A043A043A043A();
        if (str4 == null) {
            str4 = "";
        }
        return "InMobile-Android-ST-10.8.0 OS Version: " + i + " - " + str + " " + str2 + " - Message: " + str3 + " - Error Trace: " + iM48004000400 + " " + str4;
    }

    @Deprecated(message = "Use the debugMessage property instead", replaceWith = @ReplaceWith(expression = "this.debugMessage", imports = {}))
    @NotNull
    public final String getDeviceDescription() {
        int iM470043A043A043A043A = ((m470043A043A043A043A() + m471043A043A043A043A()) * m470043A043A043A043A()) % m472043A043A043A043A();
        m473043A043A043A();
        String str = "\"InMobileSDK\": \"10.8.0\", \"manufacturer\": \"" + Build.MANUFACTURER + "\", \"model\": \"" + Build.MODEL + "\", \"androidOS\": \"" + Build.VERSION.SDK_INT + "\"";
        int iM470043A043A043A043A2 = m470043A043A043A043A();
        int iM471043A043A043A043A = (iM470043A043A043A043A2 * (m471043A043A043A043A() + iM470043A043A043A043A2)) % m472043A043A043A043A();
        return str;
    }

    @Deprecated(message = "Use the debugMessage property instead", replaceWith = @ReplaceWith(expression = "this.debugMessage", imports = {}))
    @NotNull
    public final String getJsonString() {
        Throwable cause;
        String message = null;
        if (getCause() != null && (cause = getCause()) != null) {
            message = cause.getMessage();
        }
        String str = "{\"InMobileException\": {\"message\": \"" + getMessage() + "\", \"cause\": \"" + message + "\", \"deviceInfo\": {" + getDeviceDescription() + "}}}";
        int iM470043A043A043A043A = m470043A043A043A043A();
        int iM471043A043A043A043A = (iM470043A043A043A043A * (m471043A043A043A043A() + iM470043A043A043A043A)) % m472043A043A043A043A();
        return str;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String getMessage() {
        int iM470043A043A043A043A = ((m470043A043A043A043A() + m471043A043A043A043A()) * m470043A043A043A043A()) % m472043A043A043A043A();
        m473043A043A043A();
        return this.code == EnumC0106.f45040E040E040E ? "Unknown Error. Please see debug message for more information." : this.message;
    }

    @Nullable
    public final String getMethodCode$sse_stNormalRelease() {
        int iM470043A043A043A043A = m470043A043A043A043A();
        int iM471043A043A043A043A = iM470043A043A043A043A * (m471043A043A043A043A() + iM470043A043A043A043A);
        int iM472043A043A043A043A = m472043A043A043A043A();
        int iM470043A043A043A043A2 = m470043A043A043A043A();
        int iM471043A043A043A043A2 = (iM470043A043A043A043A2 * (m471043A043A043A043A() + iM470043A043A043A043A2)) % m472043A043A043A043A();
        int i = iM471043A043A043A043A % iM472043A043A043A043A;
        return this.methodCode;
    }

    public void setMessage(@NotNull String str) {
        if (((m470043A043A043A043A() + m471043A043A043A043A()) * m470043A043A043A043A()) % m472043A043A043A043A() != m473043A043A043A()) {
            int iM470043A043A043A043A = ((m470043A043A043A043A() + m471043A043A043A043A()) * m470043A043A043A043A()) % m472043A043A043A043A();
            m473043A043A043A();
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public final void setMethodCode$sse_stNormalRelease(@Nullable String str) {
        int iM470043A043A043A043A = m470043A043A043A043A();
        int iM471043A043A043A043A = (iM470043A043A043A043A * (m471043A043A043A043A() + iM470043A043A043A043A)) % m472043A043A043A043A();
        this.methodCode = str;
    }

    public /* synthetic */ InMobileException(String str, String str2, EnumC0106 enumC0106, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? EnumC0106.f45040E040E040E : enumC0106);
    }
}
