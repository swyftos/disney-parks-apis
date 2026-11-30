package net.zetetic.database;

import com.newrelic.agent.android.instrumentation.Instrumented;
import java.text.Collator;
import java.util.Locale;
import net.zetetic.database.sqlcipher.SQLiteDatabase;
import net.zetetic.database.sqlcipher.SQLiteStatement;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
public class DatabaseUtils {
    private static final char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static Collator b = null;

    @Instrumented
    @Deprecated
    public static class InsertHelper {
        private final SQLiteDatabase a;
        private final String b;
        private String c = null;
        private SQLiteStatement d = null;
        private SQLiteStatement e = null;
        private SQLiteStatement f = null;

        public InsertHelper(SQLiteDatabase sQLiteDatabase, String str) {
            this.a = sQLiteDatabase;
            this.b = str;
        }
    }

    public static int a(int i, int i2) {
        return Math.max(i - (i2 / 3), 0);
    }

    public static int b(String str) {
        String strTrim = str.trim();
        if (strTrim.length() < 3) {
            return 99;
        }
        String upperCase = strTrim.substring(0, 3).toUpperCase(Locale.ROOT);
        if (upperCase.equals("SEL")) {
            return 1;
        }
        if (upperCase.equals("INS") || upperCase.equals("UPD") || upperCase.equals("REP") || upperCase.equals("DEL")) {
            return 2;
        }
        if (upperCase.equals("ATT")) {
            return 3;
        }
        if (upperCase.equals("COM") || upperCase.equals("END")) {
            return 5;
        }
        if (upperCase.equals("ROL")) {
            return 6;
        }
        if (upperCase.equals("BEG")) {
            return 4;
        }
        if (upperCase.equals("PRA")) {
            return 7;
        }
        if (upperCase.equals("CRE") || upperCase.equals("DRO") || upperCase.equals("ALT")) {
            return 8;
        }
        return (upperCase.equals("ANA") || upperCase.equals("DET")) ? 9 : 99;
    }

    public static int c(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof byte[]) {
            return 4;
        }
        if ((obj instanceof Float) || (obj instanceof Double)) {
            return 2;
        }
        return ((obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) ? 1 : 3;
    }

    public static long d(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        SQLiteStatement sQLiteStatementG1 = sQLiteDatabase.G1(str);
        try {
            return e(sQLiteStatementG1, strArr);
        } finally {
            sQLiteStatementG1.close();
        }
    }

    public static long e(SQLiteStatement sQLiteStatement, String[] strArr) {
        sQLiteStatement.l(strArr);
        return sQLiteStatement.O();
    }
}
