package net.zetetic.database;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class NoopTarget implements LogTarget {
    @Override // net.zetetic.database.LogTarget
    public boolean a(String str, int i) {
        return false;
    }

    @Override // net.zetetic.database.LogTarget
    public void b(int i, String str, String str2, Throwable th) {
    }
}
