package net.zetetic.database.sqlcipher;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class SQLiteCustomFunction {
    public final SQLiteDatabase.CustomFunction a;
    public final String name;
    public final int numArgs;

    public SQLiteCustomFunction(String str, int i, SQLiteDatabase.CustomFunction customFunction) {
        if (str == null) {
            throw new IllegalArgumentException("name must not be null.");
        }
        this.name = str;
        this.numArgs = i;
        this.a = customFunction;
    }

    private void dispatchCallback(String[] strArr) {
        this.a.a(strArr);
    }
}
