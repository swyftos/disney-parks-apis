package com.wdpr.ee.ra.rahybrid;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;

/* JADX INFO: loaded from: classes6.dex */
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

    public final String getJavaScriptString() {
        return ((this.methodName + "(") + getParamsString()) + ");";
    }

    public final String buildJavaScriptString() {
        String paramsString = getParamsString();
        return (((((("\nif (window.disney && window.disney." + this.pluginName + " && window.disney." + this.pluginName + "." + this.methodName + ") {\n") + "\twindow.disney." + this.pluginName + "." + this.methodName + "(" + paramsString + ");\n") + "} else if (window." + this.pluginName + " && window." + this.pluginName + "." + this.methodName + ") {\n") + "\twindow." + this.pluginName + "." + this.methodName + "(" + paramsString + ");\n") + "} else {\n") + "\tconsole.log('window." + this.pluginName + " or window." + this.pluginName + "." + this.methodName + " not found');\n") + "}\n";
    }

    private String getParamsString() {
        StringBuilder sb = new StringBuilder();
        String[] strArr = this.parameters;
        if (strArr != null && strArr.length != 0) {
            for (String str : strArr) {
                if (str == null) {
                    sb.append(str);
                    sb.append(AnalyticsConstants.ANALYTICS_DELIMITER);
                } else {
                    sb.append("'");
                    sb.append(escapeSpecialChar(str));
                    sb.append("'");
                    sb.append(AnalyticsConstants.ANALYTICS_DELIMITER);
                }
            }
        }
        String string = sb.toString();
        String[] strArr2 = this.parameters;
        return (strArr2 == null || strArr2.length == 0) ? string : string.substring(0, string.lastIndexOf(AnalyticsConstants.ANALYTICS_DELIMITER));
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
}
