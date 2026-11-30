package com.coroutines;

import android.os.Build;
import com.newrelic.agent.android.agentdata.HexAttribute;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rrdmyaixwdidvtq.θπθθθθθ;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0017B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0015\u001a\u00020\u0004H\u0007J\b\u0010\u0016\u001a\u00020\u0004H\u0007R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0003\u001a\u00020\u00048VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\r\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/inmobile/InMobileException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", HexAttribute.HEX_ATTR_CAUSE, "code", "Lcom/inmobile/InMobileException$ErrorCode;", "(Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileException$ErrorCode;)V", "getCode", "()Lcom/inmobile/InMobileException$ErrorCode;", "debugMessage", "getDebugMessage", "()Ljava/lang/String;", "debugMessageDescription", "getMessage", "setMessage", "(Ljava/lang/String;)V", "methodCode", "getMethodCode$sse_stNormalRelease", "setMethodCode$sse_stNormalRelease", "getDeviceDescription", "getJsonString", "ErrorCode", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class InMobileException extends Exception {

    @NotNull
    private final EnumC0017 code;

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
    public static final class EnumC0017 {

        /* JADX INFO: renamed from: Ў040E040E040EЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0017 f13040E040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎЎ040E040EЎ, reason: contains not printable characters */
        private static final /* synthetic */ EnumC0017[] f16040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎЎ040E040EЎ, reason: contains not printable characters */
        public static final EnumC0017 f19040E040E;

        /* JADX INFO: renamed from: ЎЎ040EЎЎ040EЎ, reason: contains not printable characters */
        private final int f20040E040E;

        /* JADX INFO: renamed from: Ў040E040EЎЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0017 f14040E040E040E = new EnumC0017("Ў040E040EЎЎ040EЎ", 0, 100);

        /* JADX INFO: renamed from: ЎЎЎ040EЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0017 f18040E040E = new EnumC0017("ЎЎЎ040EЎ040EЎ", 1, 101);

        /* JADX INFO: renamed from: Ў040EЎ040EЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0017 f15040E040E040E = new EnumC0017("Ў040EЎ040EЎ040EЎ", 2, 102);

        /* JADX INFO: renamed from: ЎЎ040E040EЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0017 f17040E040E040E = new EnumC0017("ЎЎ040E040EЎ040EЎ", 3, 103);

        static {
            EnumC0017 enumC0017 = new EnumC0017("Ў040E040E040EЎ040EЎ", 4, 104);
            int iM374043A043A043A043A043A = ((m374043A043A043A043A043A() + m375043A043A043A()) * m374043A043A043A043A043A()) % m376043A043A043A();
            m377043A043A();
            f13040E040E040E040E = enumC0017;
            f19040E040E = new EnumC0017("ЎЎЎЎ040E040EЎ", 5, 105);
            f16040E040E040E = m3730400();
            int iM374043A043A043A043A043A2 = ((m374043A043A043A043A043A() + m375043A043A043A()) * m374043A043A043A043A043A()) % m376043A043A043A();
            m377043A043A();
        }

        private EnumC0017(String str, int i, int i2) {
            super(str, i);
            this.f20040E040E = i2;
        }

        public static EnumC0017[] values() {
            int iM374043A043A043A043A043A = ((m374043A043A043A043A043A() + m375043A043A043A()) * m374043A043A043A043A043A()) % m376043A043A043A();
            m377043A043A();
            int iM374043A043A043A043A043A2 = ((m374043A043A043A043A043A() + m375043A043A043A()) * m374043A043A043A043A043A()) % m376043A043A043A();
            m377043A043A();
            return (EnumC0017[]) f16040E040E040E.clone();
        }

        /* JADX INFO: renamed from: ЀЀ0400Ѐ0400ЀЀ, reason: contains not printable characters */
        public static EnumC0017 m37204000400(String str) {
            int iM374043A043A043A043A043A = m374043A043A043A043A043A();
            int iM375043A043A043A = (iM374043A043A043A043A043A * (m375043A043A043A() + iM374043A043A043A043A043A)) % m376043A043A043A();
            return (EnumC0017) θπθθθθθ.ППП041F041F041F041F(EnumC0017.class, str);
        }

        /* JADX INFO: renamed from: ЀЀЀЀ0400ЀЀ, reason: contains not printable characters */
        private static final /* synthetic */ EnumC0017[] m3730400() {
            EnumC0017 enumC0017 = f14040E040E040E;
            EnumC0017 enumC0018 = f18040E040E;
            EnumC0017 enumC0019 = f15040E040E040E;
            EnumC0017 enumC00110 = f17040E040E040E;
            EnumC0017 enumC00111 = f13040E040E040E040E;
            int iM374043A043A043A043A043A = m374043A043A043A043A043A();
            int iM375043A043A043A = (iM374043A043A043A043A043A * (m375043A043A043A() + iM374043A043A043A043A043A)) % m376043A043A043A();
            EnumC0017[] enumC0017Arr = {enumC0017, enumC0018, enumC0019, enumC00110, enumC00111, f19040E040E};
            int iM374043A043A043A043A043A2 = ((m374043A043A043A043A043A() + m375043A043A043A()) * m374043A043A043A043A043A()) % m376043A043A043A();
            m377043A043A();
            return enumC0017Arr;
        }

        /* JADX INFO: renamed from: к043A043A043A043Aк043A, reason: contains not printable characters */
        public static int m374043A043A043A043A043A() {
            return 42;
        }

        /* JADX INFO: renamed from: к043Aккк043A043A, reason: contains not printable characters */
        public static int m375043A043A043A() {
            return 1;
        }

        /* JADX INFO: renamed from: кк043Aкк043A043A, reason: contains not printable characters */
        public static int m376043A043A043A() {
            return 2;
        }

        /* JADX INFO: renamed from: ккккк043A043A, reason: contains not printable characters */
        public static int m377043A043A() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѐ0400ЀЀ0400ЀЀ, reason: contains not printable characters */
        public final int m37804000400() {
            int i = this.f20040E040E;
            int iM374043A043A043A043A043A = ((m374043A043A043A043A043A() + m375043A043A043A()) * m374043A043A043A043A043A()) % m376043A043A043A();
            m377043A043A();
            return i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InMobileException(@NotNull String str, @Nullable String str2, @NotNull EnumC0017 enumC0017) {
        super(str, new Throwable(str2));
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(enumC0017, "code");
        this.code = enumC0017;
        this.message = str;
        this.debugMessageDescription = str2 != null ? str2 : str;
    }

    /* JADX INFO: renamed from: к043A043Aк043Aк043A, reason: contains not printable characters */
    public static int m368043A043A043A043A() {
        return 63;
    }

    /* JADX INFO: renamed from: к043Aк043A043Aк043A, reason: contains not printable characters */
    public static int m369043A043A043A043A() {
        return 1;
    }

    /* JADX INFO: renamed from: кк043A043A043Aк043A, reason: contains not printable characters */
    public static int m370043A043A043A043A() {
        return 2;
    }

    /* JADX INFO: renamed from: ккк043A043Aк043A, reason: contains not printable characters */
    public static int m371043A043A043A() {
        return 0;
    }

    @NotNull
    public final EnumC0017 getCode() {
        if (((m368043A043A043A043A() + m369043A043A043A043A()) * m368043A043A043A043A()) % m370043A043A043A043A() != m371043A043A043A()) {
            int iM368043A043A043A043A = ((m368043A043A043A043A() + m369043A043A043A043A()) * m368043A043A043A043A()) % m370043A043A043A043A();
            m371043A043A043A();
        }
        return this.code;
    }

    @NotNull
    public final String getDebugMessage() {
        int i = Build.VERSION.SDK_INT;
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        String str3 = this.debugMessageDescription;
        int iM37804000400 = this.code.m37804000400();
        String str4 = this.methodCode;
        int iM368043A043A043A043A = ((m368043A043A043A043A() + m369043A043A043A043A()) * m368043A043A043A043A()) % m370043A043A043A043A();
        m371043A043A043A();
        int iM368043A043A043A043A2 = m368043A043A043A043A();
        int iM369043A043A043A043A = (iM368043A043A043A043A2 * (m369043A043A043A043A() + iM368043A043A043A043A2)) % m370043A043A043A043A();
        if (str4 == null) {
            str4 = "";
        }
        return "InMobile-Android-ST-10.8.0 OS Version: " + i + " - " + str + " " + str2 + " - Message: " + str3 + " - Error Trace: " + iM37804000400 + " " + str4;
    }

    @Deprecated(message = "Use the debugMessage property instead", replaceWith = @ReplaceWith(expression = "this.debugMessage", imports = {}))
    @NotNull
    public final String getDeviceDescription() {
        int iM368043A043A043A043A = ((m368043A043A043A043A() + m369043A043A043A043A()) * m368043A043A043A043A()) % m370043A043A043A043A();
        m371043A043A043A();
        String str = "\"InMobileSDK\": \"10.8.0\", \"manufacturer\": \"" + Build.MANUFACTURER + "\", \"model\": \"" + Build.MODEL + "\", \"androidOS\": \"" + Build.VERSION.SDK_INT + "\"";
        int iM368043A043A043A043A2 = m368043A043A043A043A();
        int iM369043A043A043A043A = (iM368043A043A043A043A2 * (m369043A043A043A043A() + iM368043A043A043A043A2)) % m370043A043A043A043A();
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
        int iM368043A043A043A043A = m368043A043A043A043A();
        int iM369043A043A043A043A = (iM368043A043A043A043A * (m369043A043A043A043A() + iM368043A043A043A043A)) % m370043A043A043A043A();
        return str;
    }

    @Override // java.lang.Throwable
    @NotNull
    public String getMessage() {
        int iM368043A043A043A043A = ((m368043A043A043A043A() + m369043A043A043A043A()) * m368043A043A043A043A()) % m370043A043A043A043A();
        m371043A043A043A();
        return this.code == EnumC0017.f14040E040E040E ? "Unknown Error. Please see debug message for more information." : this.message;
    }

    @Nullable
    public final String getMethodCode$sse_stNormalRelease() {
        int iM368043A043A043A043A = m368043A043A043A043A();
        int iM369043A043A043A043A = iM368043A043A043A043A * (m369043A043A043A043A() + iM368043A043A043A043A);
        int iM370043A043A043A043A = m370043A043A043A043A();
        int iM368043A043A043A043A2 = m368043A043A043A043A();
        int iM369043A043A043A043A2 = (iM368043A043A043A043A2 * (m369043A043A043A043A() + iM368043A043A043A043A2)) % m370043A043A043A043A();
        int i = iM369043A043A043A043A % iM370043A043A043A043A;
        return this.methodCode;
    }

    public void setMessage(@NotNull String str) {
        if (((m368043A043A043A043A() + m369043A043A043A043A()) * m368043A043A043A043A()) % m370043A043A043A043A() != m371043A043A043A()) {
            int iM368043A043A043A043A = ((m368043A043A043A043A() + m369043A043A043A043A()) * m368043A043A043A043A()) % m370043A043A043A043A();
            m371043A043A043A();
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public final void setMethodCode$sse_stNormalRelease(@Nullable String str) {
        int iM368043A043A043A043A = m368043A043A043A043A();
        int iM369043A043A043A043A = (iM368043A043A043A043A * (m369043A043A043A043A() + iM368043A043A043A043A)) % m370043A043A043A043A();
        this.methodCode = str;
    }

    public /* synthetic */ InMobileException(String str, String str2, EnumC0017 enumC0017, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? EnumC0017.f14040E040E040E : enumC0017);
    }
}
