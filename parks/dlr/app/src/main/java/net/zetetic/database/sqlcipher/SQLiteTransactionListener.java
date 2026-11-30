package net.zetetic.database.sqlcipher;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface SQLiteTransactionListener {
    void onBegin();

    void onCommit();

    void onRollback();
}
