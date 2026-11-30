package com.wdpr.ee.ra.rahybrid;

import com.venuenext.vncoredata.utils.Utils;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class JavaScriptMethod {
    public final String methodName;
    public final String[] parameters;
    public final String pluginName;

    public JavaScriptMethod(String str, String str2, String[] strArr) {
        if (str2 == null || str2.trim().length() == 0) {
            throw new IllegalStateException("Missing methodName");
        }
        this.pluginName = str;
        this.methodName = str2;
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

    private String getParamsString() {
        StringBuilder sb = new StringBuilder();
        String[] strArr = this.parameters;
        if (strArr != null && strArr.length != 0) {
            for (String str : strArr) {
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
        return (strArr2 == null || strArr2.length == 0) ? string : string.substring(0, string.lastIndexOf(","));
    }

    public final String buildJavaScriptString() {
        String paramsString = getParamsString();
        return ((((((Utils.Str.EMPTY_STRING + "\nif (window.disney && window.disney." + this.pluginName + " && " + WebViewBridge.JAVASCRIPT_DISNEY_PREFIX + "." + this.pluginName + "." + this.methodName + ") {\n") + "\twindow.disney." + this.pluginName + "." + this.methodName + "(" + paramsString + ");\n") + "} else if (window." + this.pluginName + " && " + WebViewBridge.JAVASCRIPT_WINDOW_PREFIX + "." + this.pluginName + "." + this.methodName + ") {\n") + "\twindow." + this.pluginName + "." + this.methodName + "(" + paramsString + ");\n") + "} else {\n") + "\tconsole.log('window." + this.pluginName + " or " + WebViewBridge.JAVASCRIPT_WINDOW_PREFIX + "." + this.pluginName + "." + this.methodName + " not found');\n") + "}\n";
    }

    public final String getJavaScriptString() {
        return ((this.methodName + "(") + getParamsString()) + ");";
    }
}
