package cucumber.runtime;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
public class Shellwords {
    private static final Pattern SHELLWORDS_PATTERN = Pattern.compile("[^\\s'\"]+|[']([^']*)[']|[\"]([^\"]*)[\"]");

    public static List<String> parse(String str) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = SHELLWORDS_PATTERN.matcher(str);
        while (matcher.find()) {
            if (matcher.group(1) != null) {
                arrayList.add(matcher.group(1));
            } else {
                String strGroup = matcher.group();
                if (strGroup.startsWith("\"") && strGroup.endsWith("\"") && strGroup.length() > 2) {
                    strGroup = strGroup.substring(1, strGroup.length() - 1);
                }
                arrayList.add(strGroup);
            }
        }
        return arrayList;
    }
}
