package com.github.mustachejava.util;

import com.github.mustachejava.MustacheException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: aulani-dex\classes5.dex */
public class HtmlEscaper {
    public static void escape(String str, Writer writer, boolean z) {
        try {
            int length = str.length();
            int iAppend = 0;
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt <= '\r') {
                    writer.append((CharSequence) str, iAppend, i);
                    writer.append("&#");
                    writer.append((CharSequence) String.valueOf((int) cCharAt));
                    writer.append(";");
                    iAppend = i + 1;
                } else if (cCharAt == '\"') {
                    iAppend = append(str, writer, iAppend, i, "&quot;");
                } else if (cCharAt == '<') {
                    iAppend = append(str, writer, iAppend, i, "&lt;");
                } else if (cCharAt == '>') {
                    iAppend = append(str, writer, iAppend, i, "&gt;");
                } else if (cCharAt != '&') {
                    if (cCharAt == '\'') {
                        iAppend = append(str, writer, iAppend, i, "&#39;");
                    }
                } else if (z || !matchesEntityRef(i + 1, length, str)) {
                    iAppend = append(str, writer, iAppend, i, "&amp;");
                } else if (iAppend != 0) {
                    iAppend = append(str, writer, iAppend, i, "&");
                }
            }
            writer.append((CharSequence) str, iAppend, length);
        } catch (IOException unused) {
            throw new MustacheException("Failed to encode value: " + str);
        }
    }

    private static int append(String str, Writer writer, int i, int i2, String str2) throws IOException {
        writer.append((CharSequence) str, i, i2);
        writer.append((CharSequence) str2);
        return i2 + 1;
    }

    private static boolean matchesEntityRef(int i, int i2, String str) {
        int i3 = i;
        while (i3 < i2) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '#') {
                if (i3 != i || !matchesCharRef(i3 + 1, i2, str)) {
                    break;
                }
                return true;
            }
            if (cCharAt == ';') {
                return i3 != i;
            }
            if ((cCharAt < 'a' || cCharAt > 'z') && ((cCharAt < 'A' || cCharAt > 'Z') && (i3 == i || cCharAt < '0' || cCharAt > '9'))) {
                return false;
            }
            i3++;
        }
        return false;
    }

    private static boolean matchesCharRef(int i, int i2, String str) {
        int i3 = i;
        while (i3 < i2) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == ';') {
                return i3 != i;
            }
            if ((cCharAt < '0' || cCharAt > '9') && cCharAt != 'x' && ((cCharAt < 'a' || cCharAt > 'f') && (cCharAt < 'A' || cCharAt > 'F'))) {
                return false;
            }
            i3++;
        }
        return false;
    }
}
