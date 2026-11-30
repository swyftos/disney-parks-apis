package net.zetetic.database.sqlcipher;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public class SupportOpenHelperFactory implements k9.d.c {
    private final byte[] a;
    private final SQLiteDatabaseHook b;
    private final boolean c;
    private final int d;

    public SupportOpenHelperFactory(byte[] bArr) {
        this(bArr, null, false);
    }

    public k9.d a(k9.d.b bVar) {
        int i = this.d;
        return i == -1 ? new SupportHelper(bVar, this.a, this.b, this.c) : new SupportHelper(bVar, this.a, this.b, this.c, i);
    }

    public SupportOpenHelperFactory(byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z) {
        this(bArr, sQLiteDatabaseHook, z, -1);
    }

    public SupportOpenHelperFactory(byte[] bArr, SQLiteDatabaseHook sQLiteDatabaseHook, boolean z, int i) {
        this.a = bArr;
        this.b = sQLiteDatabaseHook;
        this.c = z;
        this.d = i;
    }
}
