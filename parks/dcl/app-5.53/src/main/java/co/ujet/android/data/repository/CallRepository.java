package co.ujet.android.data.repository;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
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
