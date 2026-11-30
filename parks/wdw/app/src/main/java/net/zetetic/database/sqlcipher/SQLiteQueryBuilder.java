package net.zetetic.database.sqlcipher;

import java.util.Map;
import java.util.regex.Pattern;
import okhttp3.internal.url._UrlKt;

/* JADX INFO: loaded from: classes7.dex */
public class SQLiteQueryBuilder {
    private static final Pattern f = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");
    private Map<String, String> a = null;
    private String b = _UrlKt.FRAGMENT_ENCODE_SET;
    private StringBuilder c = null;
    private boolean d = false;
    private SQLiteDatabase.CursorFactory e = null;
}
