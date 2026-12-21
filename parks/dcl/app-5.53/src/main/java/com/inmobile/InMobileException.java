package com.inmobile;

import android.os.Build;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.twilio.voice.EventKeys;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rrdmyaixwdidvtq.θπθθθθθ;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0017B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0015\u001a\u00020\u0004H\u0007J\b\u0010\u0016\u001a\u00020\u0004H\u0007R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0003\u001a\u00020\u00048VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\r\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/inmobile/InMobileException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", HexAttribute.HEX_ATTR_CAUSE, EventKeys.ERROR_CODE, "Lcom/inmobile/InMobileException$ErrorCode;", "(Ljava/lang/String;Ljava/lang/String;Lcom/inmobile/InMobileException$ErrorCode;)V", "getCode", "()Lcom/inmobile/InMobileException$ErrorCode;", "debugMessage", "getDebugMessage", "()Ljava/lang/String;", "debugMessageDescription", "getMessage", "setMessage", "(Ljava/lang/String;)V", "methodCode", "getMethodCode$sse_stNormalRelease", "setMethodCode$sse_stNormalRelease", "getDeviceDescription", "getJsonString", "ErrorCode", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class InMobileException extends Exception {
    private final EnumC0002 code;
    private String debugMessageDescription;
    private String message;
    private String methodCode;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.inmobile.InMobileException$θθππθθθ, reason: contains not printable characters */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/inmobile/InMobileException$ErrorCode;", "", "", EventKeys.VALUE_KEY, "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "sse_stNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class EnumC0002 {

        /* JADX INFO: renamed from: Ў040E040E040EЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0002 f3040E040E040E040E;

        /* JADX INFO: renamed from: Ў040EЎЎ040E040EЎ, reason: contains not printable characters */
        private static final /* synthetic */ EnumC0002[] f6040E040E040E;

        /* JADX INFO: renamed from: ЎЎЎЎ040E040EЎ, reason: contains not printable characters */
        public static final EnumC0002 f9040E040E;

        /* JADX INFO: renamed from: ЎЎ040EЎЎ040EЎ, reason: contains not printable characters */
        private final int f10040E040E;

        /* JADX INFO: renamed from: Ў040E040EЎЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0002 f4040E040E040E = new EnumC0002("Ў040E040EЎЎ040EЎ", 0, 100);

        /* JADX INFO: renamed from: ЎЎЎ040EЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0002 f8040E040E = new EnumC0002("ЎЎЎ040EЎ040EЎ", 1, 101);

        /* JADX INFO: renamed from: Ў040EЎ040EЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0002 f5040E040E040E = new EnumC0002("Ў040EЎ040EЎ040EЎ", 2, 102);

        /* JADX INFO: renamed from: ЎЎ040E040EЎ040EЎ, reason: contains not printable characters */
        public static final EnumC0002 f7040E040E040E = new EnumC0002("ЎЎ040E040EЎ040EЎ", 3, 103);

        static {
            EnumC0002 enumC0002 = new EnumC0002("Ў040E040E040EЎ040EЎ", 4, 104);
            int iM65043A043A043A043A043A = ((m65043A043A043A043A043A() + m66043A043A043A()) * m65043A043A043A043A043A()) % m67043A043A043A();
            m68043A043A();
            f3040E040E040E040E = enumC0002;
            f9040E040E = new EnumC0002("ЎЎЎЎ040E040EЎ", 5, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_CONSENT_EXPIRED);
            f6040E040E040E = m640400();
            int iM65043A043A043A043A043A2 = ((m65043A043A043A043A043A() + m66043A043A043A()) * m65043A043A043A043A043A()) % m67043A043A043A();
            m68043A043A();
        }

        private EnumC0002(String str, int i, int i2) {
            super(str, i);
            this.f10040E040E = i2;
        }

        public static EnumC0002[] values() {
            int iM65043A043A043A043A043A = ((m65043A043A043A043A043A() + m66043A043A043A()) * m65043A043A043A043A043A()) % m67043A043A043A();
            m68043A043A();
            int iM65043A043A043A043A043A2 = ((m65043A043A043A043A043A() + m66043A043A043A()) * m65043A043A043A043A043A()) % m67043A043A043A();
            m68043A043A();
            return (EnumC0002[]) f6040E040E040E.clone();
        }

        /* JADX INFO: renamed from: ЀЀ0400Ѐ0400ЀЀ, reason: contains not printable characters */
        public static EnumC0002 m6304000400(String str) {
            int iM65043A043A043A043A043A = m65043A043A043A043A043A();
            int iM66043A043A043A = (iM65043A043A043A043A043A * (m66043A043A043A() + iM65043A043A043A043A043A)) % m67043A043A043A();
            return (EnumC0002) θπθθθθθ.ППП041F041F041F041F(EnumC0002.class, str);
        }

        /* JADX INFO: renamed from: ЀЀЀЀ0400ЀЀ, reason: contains not printable characters */
        private static final /* synthetic */ EnumC0002[] m640400() {
            EnumC0002 enumC0002 = f4040E040E040E;
            EnumC0002 enumC0003 = f8040E040E;
            EnumC0002 enumC0004 = f5040E040E040E;
            EnumC0002 enumC0005 = f7040E040E040E;
            EnumC0002 enumC0006 = f3040E040E040E040E;
            int iM65043A043A043A043A043A = m65043A043A043A043A043A();
            int iM66043A043A043A = (iM65043A043A043A043A043A * (m66043A043A043A() + iM65043A043A043A043A043A)) % m67043A043A043A();
            EnumC0002[] enumC0002Arr = {enumC0002, enumC0003, enumC0004, enumC0005, enumC0006, f9040E040E};
            int iM65043A043A043A043A043A2 = ((m65043A043A043A043A043A() + m66043A043A043A()) * m65043A043A043A043A043A()) % m67043A043A043A();
            m68043A043A();
            return enumC0002Arr;
        }

        /* JADX INFO: renamed from: к043A043A043A043Aк043A, reason: contains not printable characters */
        public static int m65043A043A043A043A043A() {
            return 42;
        }

        /* JADX INFO: renamed from: к043Aккк043A043A, reason: contains not printable characters */
        public static int m66043A043A043A() {
            return 1;
        }

        /* JADX INFO: renamed from: кк043Aкк043A043A, reason: contains not printable characters */
        public static int m67043A043A043A() {
            return 2;
        }

        /* JADX INFO: renamed from: ккккк043A043A, reason: contains not printable characters */
        public static int m68043A043A() {
            return 0;
        }

        /* JADX INFO: renamed from: Ѐ0400ЀЀ0400ЀЀ, reason: contains not printable characters */
        public final int m6904000400() {
            int i = this.f10040E040E;
            int iM65043A043A043A043A043A = ((m65043A043A043A043A043A() + m66043A043A043A()) * m65043A043A043A043A043A()) % m67043A043A043A();
            m68043A043A();
            return i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InMobileException(String str, String str2, EnumC0002 enumC0002) {
        super(str, new Throwable(str2));
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(enumC0002, EventKeys.ERROR_CODE);
        this.code = enumC0002;
        this.message = str;
        this.debugMessageDescription = str2 != null ? str2 : str;
    }

    public /* synthetic */ InMobileException(String str, String str2, EnumC0002 enumC0002, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? EnumC0002.f4040E040E040E : enumC0002);
    }

    /* JADX INFO: renamed from: к043A043Aк043Aк043A, reason: contains not printable characters */
    public static int m59043A043A043A043A() {
        return 63;
    }

    /* JADX INFO: renamed from: к043Aк043A043Aк043A, reason: contains not printable characters */
    public static int m60043A043A043A043A() {
        return 1;
    }

    /* JADX INFO: renamed from: кк043A043A043Aк043A, reason: contains not printable characters */
    public static int m61043A043A043A043A() {
        return 2;
    }

    /* JADX INFO: renamed from: ккк043A043Aк043A, reason: contains not printable characters */
    public static int m62043A043A043A() {
        return 0;
    }

    public final EnumC0002 getCode() {
        if (((m59043A043A043A043A() + m60043A043A043A043A()) * m59043A043A043A043A()) % m61043A043A043A043A() != m62043A043A043A()) {
            int iM59043A043A043A043A = ((m59043A043A043A043A() + m60043A043A043A043A()) * m59043A043A043A043A()) % m61043A043A043A043A();
            m62043A043A043A();
        }
        return this.code;
    }

    public final String getDebugMessage() {
        int i = Build.VERSION.SDK_INT;
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        String str3 = this.debugMessageDescription;
        int iM6904000400 = this.code.m6904000400();
        String str4 = this.methodCode;
        int iM59043A043A043A043A = ((m59043A043A043A043A() + m60043A043A043A043A()) * m59043A043A043A043A()) % m61043A043A043A043A();
        m62043A043A043A();
        int iM59043A043A043A043A2 = m59043A043A043A043A();
        int iM60043A043A043A043A = (iM59043A043A043A043A2 * (m60043A043A043A043A() + iM59043A043A043A043A2)) % m61043A043A043A043A();
        if (str4 == null) {
            str4 = "";
        }
        return "InMobile-Android-ST-10.8.0 OS Version: " + i + " - " + str + " " + str2 + " - Message: " + str3 + " - Error Trace: " + iM6904000400 + " " + str4;
    }

    @Deprecated(message = "Use the debugMessage property instead", replaceWith = @ReplaceWith(expression = "this.debugMessage", imports = {}))
    public final String getDeviceDescription() {
        int iM59043A043A043A043A = ((m59043A043A043A043A() + m60043A043A043A043A()) * m59043A043A043A043A()) % m61043A043A043A043A();
        m62043A043A043A();
        String str = "\"InMobileSDK\": \"10.8.0\", \"manufacturer\": \"" + Build.MANUFACTURER + "\", \"model\": \"" + Build.MODEL + "\", \"androidOS\": \"" + Build.VERSION.SDK_INT + "\"";
        int iM59043A043A043A043A2 = m59043A043A043A043A();
        int iM60043A043A043A043A = (iM59043A043A043A043A2 * (m60043A043A043A043A() + iM59043A043A043A043A2)) % m61043A043A043A043A();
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
        int iM59043A043A043A043A = m59043A043A043A043A();
        int iM60043A043A043A043A = (iM59043A043A043A043A * (m60043A043A043A043A() + iM59043A043A043A043A)) % m61043A043A043A043A();
        return str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        int iM59043A043A043A043A = ((m59043A043A043A043A() + m60043A043A043A043A()) * m59043A043A043A043A()) % m61043A043A043A043A();
        m62043A043A043A();
        return this.code == EnumC0002.f4040E040E040E ? "Unknown Error. Please see debug message for more information." : this.message;
    }

    public final String getMethodCode$sse_stNormalRelease() {
        int iM59043A043A043A043A = m59043A043A043A043A();
        int iM60043A043A043A043A = iM59043A043A043A043A * (m60043A043A043A043A() + iM59043A043A043A043A);
        int iM61043A043A043A043A = m61043A043A043A043A();
        int iM59043A043A043A043A2 = m59043A043A043A043A();
        int iM60043A043A043A043A2 = (iM59043A043A043A043A2 * (m60043A043A043A043A() + iM59043A043A043A043A2)) % m61043A043A043A043A();
        int i = iM60043A043A043A043A % iM61043A043A043A043A;
        return this.methodCode;
    }

    public void setMessage(String str) {
        if (((m59043A043A043A043A() + m60043A043A043A043A()) * m59043A043A043A043A()) % m61043A043A043A043A() != m62043A043A043A()) {
            int iM59043A043A043A043A = ((m59043A043A043A043A() + m60043A043A043A043A()) * m59043A043A043A043A()) % m61043A043A043A043A();
            m62043A043A043A();
        }
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public final void setMethodCode$sse_stNormalRelease(String str) {
        int iM59043A043A043A043A = m59043A043A043A043A();
        int iM60043A043A043A043A = (iM59043A043A043A043A * (m60043A043A043A043A() + iM59043A043A043A043A)) % m61043A043A043A043A();
        this.methodCode = str;
    }
}
