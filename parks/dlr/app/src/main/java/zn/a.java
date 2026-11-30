package zn;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class a {
    private static final Pattern entityTypePattern = Pattern.compile(";entityType=([^;:]+)?");

    public static String a(String str) {
        Matcher matcher = entityTypePattern.matcher(str);
        return matcher.find() ? matcher.group(1).toLowerCase() : "";
    }
}
