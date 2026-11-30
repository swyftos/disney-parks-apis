package com.snap.camerakit.internal;

import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'NO_ERROR' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hy1 {
    private static final /* synthetic */ hy1[] $VALUES;
    public static final hy1 CANCEL;
    public static final hy1 COMPRESSION_ERROR;
    public static final hy1 CONNECT_ERROR;
    public static final hy1 ENHANCE_YOUR_CALM;
    public static final hy1 FLOW_CONTROL_ERROR;
    public static final hy1 FRAME_SIZE_ERROR;
    public static final hy1 HTTP_1_1_REQUIRED;
    public static final hy1 INADEQUATE_SECURITY;
    public static final hy1 INTERNAL_ERROR;
    public static final hy1 NO_ERROR;
    public static final hy1 PROTOCOL_ERROR;
    public static final hy1 REFUSED_STREAM;
    public static final hy1 SETTINGS_TIMEOUT;
    public static final hy1 STREAM_CLOSED;
    private static final hy1[] codeMap;
    private final int code;
    private final lg2 status;

    static {
        lg2 lg2Var = lg2.o;
        hy1 hy1Var = new hy1("NO_ERROR", 0, 0, lg2Var);
        NO_ERROR = hy1Var;
        lg2 lg2Var2 = lg2.n;
        hy1 hy1Var2 = new hy1("PROTOCOL_ERROR", 1, 1, lg2Var2);
        PROTOCOL_ERROR = hy1Var2;
        hy1 hy1Var3 = new hy1("INTERNAL_ERROR", 2, 2, lg2Var2);
        INTERNAL_ERROR = hy1Var3;
        hy1 hy1Var4 = new hy1("FLOW_CONTROL_ERROR", 3, 3, lg2Var2);
        FLOW_CONTROL_ERROR = hy1Var4;
        hy1 hy1Var5 = new hy1("SETTINGS_TIMEOUT", 4, 4, lg2Var2);
        SETTINGS_TIMEOUT = hy1Var5;
        hy1 hy1Var6 = new hy1("STREAM_CLOSED", 5, 5, lg2Var2);
        STREAM_CLOSED = hy1Var6;
        hy1 hy1Var7 = new hy1("FRAME_SIZE_ERROR", 6, 6, lg2Var2);
        FRAME_SIZE_ERROR = hy1Var7;
        hy1 hy1Var8 = new hy1("REFUSED_STREAM", 7, 7, lg2Var);
        REFUSED_STREAM = hy1Var8;
        hy1 hy1Var9 = new hy1("CANCEL", 8, 8, lg2.f);
        CANCEL = hy1Var9;
        hy1 hy1Var10 = new hy1("COMPRESSION_ERROR", 9, 9, lg2Var2);
        COMPRESSION_ERROR = hy1Var10;
        hy1 hy1Var11 = new hy1("CONNECT_ERROR", 10, 10, lg2Var2);
        CONNECT_ERROR = hy1Var11;
        hy1 hy1Var12 = new hy1("ENHANCE_YOUR_CALM", 11, 11, lg2.l.e("Bandwidth exhausted"));
        ENHANCE_YOUR_CALM = hy1Var12;
        hy1 hy1Var13 = new hy1("INADEQUATE_SECURITY", 12, 12, lg2.j.e("Permission denied as protocol is not secure enough to call"));
        INADEQUATE_SECURITY = hy1Var13;
        hy1 hy1Var14 = new hy1("HTTP_1_1_REQUIRED", 13, 13, lg2.g);
        HTTP_1_1_REQUIRED = hy1Var14;
        $VALUES = new hy1[]{hy1Var, hy1Var2, hy1Var3, hy1Var4, hy1Var5, hy1Var6, hy1Var7, hy1Var8, hy1Var9, hy1Var10, hy1Var11, hy1Var12, hy1Var13, hy1Var14};
        hy1[] hy1VarArrValues = values();
        hy1[] hy1VarArr = new hy1[hy1VarArrValues[hy1VarArrValues.length - 1].code + 1];
        for (hy1 hy1Var15 : hy1VarArrValues) {
            hy1VarArr[hy1Var15.code] = hy1Var15;
        }
        codeMap = hy1VarArr;
    }

    public hy1(String str, int i, int i2, lg2 lg2Var) {
        super(str, i);
        this.code = i2;
        String strA = "HTTP/2 error code: " + name();
        if (lg2Var.b != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(strA);
            sb.append(" (");
            strA = ej1.a(sb, lg2Var.b, ")");
        }
        this.status = lg2Var.e(strA);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    /* JADX WARN: Instruction removed from duplicated block: B:16:0x0032, please report this as an issue */
    public static lg2 a(long j) {
        lg2 lg2VarE;
        hy1[] hy1VarArr = codeMap;
        hy1 hy1Var = (j >= ((long) hy1VarArr.length) || j < 0) ? null : hy1VarArr[(int) j];
        if (hy1Var != null) {
            return hy1Var.status;
        }
        int iB = INTERNAL_ERROR.status.a.b();
        if (iB >= 0) {
            List list = lg2.d;
            if (iB >= list.size()) {
                lg2VarE = lg2.g.e("Unknown code " + iB);
            } else {
                lg2VarE = (lg2) list.get(iB);
            }
        } else {
            lg2VarE = lg2.g.e("Unknown code " + iB);
        }
        return lg2VarE.e("Unrecognized HTTP/2 error code: " + j);
    }

    public static hy1 valueOf(String str) {
        return (hy1) Enum.valueOf(hy1.class, str);
    }

    public static hy1[] values() {
        return (hy1[]) $VALUES.clone();
    }
}
