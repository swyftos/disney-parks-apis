package net.zetetic.database.sqlcipher;

import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class SQLiteQueryBuilder {
    private static final Pattern f = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");
    private Map<String, String> a = null;
    private String b = "";
    private StringBuilder c = null;
    private boolean d = false;
    private SQLiteDatabase.CursorFactory e = null;
}
