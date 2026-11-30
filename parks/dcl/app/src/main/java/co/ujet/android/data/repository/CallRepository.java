package co.ujet.android.data.repository;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes2.dex */
public class CallRepository extends BaseRepository {
    public CallRepository(SharedPreferences sharedPreferences) {
        super(sharedPreferences, "call");
    }

    public final int a() {
        if (!this.b.contains(this.a + "call_wait_time")) {
            return this.b.getInt("co.ujet.android.callWaitTime", 0);
        }
        return this.b.getInt(this.a + "call_wait_time", 0);
    }

    public final void a(int i) {
        a("call_wait_time", i);
    }
}
