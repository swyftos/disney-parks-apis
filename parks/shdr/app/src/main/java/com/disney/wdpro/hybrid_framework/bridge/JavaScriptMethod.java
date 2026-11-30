package com.disney.wdpro.hybrid_framework.bridge;

import java.util.Arrays;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public class JavaScriptMethod {
    public final String methodName;
    public final String[] parameters;

    public JavaScriptMethod(String str, String[] strArr) {
        if (str == null || str.trim().length() == 0) {
            throw new IllegalStateException("Missing methodName");
        }
        this.methodName = str;
        this.parameters = strArr;
    }

    private String escapeSpecialChar(String str) {
        if (str != null) {
            if (str.contains("\\")) {
                str = str.replace("\\", "\\\\");
            }
            if (str.contains("'")) {
                return str.replace("'", "\\'");
            }
        }
        return str;
    }

    public final String getJavaScriptString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.methodName);
        sb.append("(");
        String[] strArr = this.parameters;
        if (strArr != null && strArr.length != 0) {
            for (String str : Arrays.asList(strArr)) {
                if (str == null) {
                    sb.append(str);
                    sb.append(",");
                } else {
                    sb.append("'");
                    sb.append(escapeSpecialChar(str));
                    sb.append("'");
                    sb.append(",");
                }
            }
        }
        String string = sb.toString();
        String[] strArr2 = this.parameters;
        if (strArr2 != null && strArr2.length != 0) {
            string = string.substring(0, string.lastIndexOf(","));
        }
        return string + ");";
    }
}
