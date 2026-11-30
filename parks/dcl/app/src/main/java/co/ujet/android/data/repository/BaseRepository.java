package co.ujet.android.data.repository;

import android.content.SharedPreferences;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public class BaseRepository {
    public final String a;
    public final SharedPreferences b;

    public BaseRepository(SharedPreferences sharedPreferences, String str) {
        this.b = sharedPreferences;
        this.a = "co.ujet.android." + str + ".";
    }

    public final void a(String str, int i) {
        this.b.edit().putInt(this.a + str, i).apply();
    }

    public void b(long j) {
        a(j);
    }

    public final void a(long j) {
        this.b.edit().putLong(this.a + "expected_connect_time", j).apply();
    }
}
