package androidx.test.runner.permission;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@VisibleForTesting
public abstract class ShellCommand {
    abstract void execute();

    static String shellEscape(String str) {
        int length = str.length();
        if (length == 0) {
            return "''";
        }
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (!Character.isLetterOrDigit(cCharAt) && "@%-_+:,./".indexOf(cCharAt) == -1) {
                String strReplace = str.replace("'", "'\\''");
                StringBuilder sb = new StringBuilder(String.valueOf(strReplace).length() + 2);
                sb.append("'");
                sb.append(strReplace);
                sb.append("'");
                return sb.toString();
            }
        }
        return str;
    }
}
