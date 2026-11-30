package p000;

import android.content.SharedPreferences;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκκκκϏϏ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0230 {

    /* JADX INFO: renamed from: ѩ04690469ѩѩѩ0469, reason: contains not printable characters */
    private static final String f808046904690469 = C0441.m1559040F040F040F("@B0B=?;\u001f9';-", (char) (C0419.m1520046D046D046D() ^ 402053527), (char) (C0419.m1520046D046D046D() ^ 402053594));

    /* JADX INFO: renamed from: ѩ0469ѩ0469ѩѩ0469, reason: contains not printable characters */
    private final SharedPreferences f809046904690469;

    /* JADX INFO: renamed from: ѩѩѩ0469ѩѩ0469, reason: contains not printable characters */
    private final String f81004690469;

    public C0230(String str, SharedPreferences sharedPreferences) {
        this.f81004690469 = str;
        this.f809046904690469 = sharedPreferences;
    }

    /* JADX INFO: renamed from: ѕѕѕ04550455ѕѕ, reason: contains not printable characters */
    private String m110104550455(int i) {
        return this.f81004690469 + '|' + i;
    }

    /* JADX INFO: renamed from: ѕ04550455ѕ0455ѕѕ, reason: contains not printable characters */
    public boolean m1102045504550455(int i) {
        String string = this.f809046904690469.getString(C0441.m1559040F040F040F("?A/ADFB&H6J<", (char) (C0419.m1520046D046D046D() ^ 402053393), (char) (C0419.m1520046D046D046D() ^ 402053593)), "");
        String strM110104550455 = m110104550455(i);
        if (string.equals(strM110104550455)) {
            return false;
        }
        this.f809046904690469.edit().putString(C0441.m1559040F040F040F("tt`pqqkMmYk[", (char) (C0418.m1516046D046D046D() ^ 1672317451), (char) (C0418.m1516046D046D046D() ^ 1672317495)), strM110104550455).commit();
        return true;
    }
}
