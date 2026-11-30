package xe0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class c {
    public static long a(long j, long j2) {
        if (j < -134217728 || j > 134217727) {
            throw new IllegalArgumentException("Group ID value is out of range. (groupId = " + j + ")");
        }
        if (j2 >= -134217728 && j2 <= 134217727) {
            return ((j << 28) & 72057593769492480L) | (j2 & 268435455);
        }
        throw new IllegalArgumentException("Child ID value is out of range. (childId = " + j2 + ")");
    }

    public static long b(long j) {
        if (j >= -134217728 && j <= 134217727) {
            return ((j << 28) & 72057593769492480L) | 268435455;
        }
        throw new IllegalArgumentException("Group ID value is out of range. (groupId = " + j + ")");
    }
}
