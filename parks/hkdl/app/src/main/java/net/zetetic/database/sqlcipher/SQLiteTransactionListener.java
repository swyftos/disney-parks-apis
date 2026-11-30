package net.zetetic.database.sqlcipher;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public interface SQLiteTransactionListener {
    void onBegin();

    void onCommit();

    void onRollback();
}
