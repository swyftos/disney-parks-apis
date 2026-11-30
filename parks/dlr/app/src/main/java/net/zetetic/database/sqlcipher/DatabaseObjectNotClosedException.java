package net.zetetic.database.sqlcipher;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class DatabaseObjectNotClosedException extends RuntimeException {
    public DatabaseObjectNotClosedException() {
        super("Application did not close the cursor or database object that was opened here");
    }
}
