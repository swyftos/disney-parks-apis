package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.UUID;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@KeepForSdk
public class n {

    @KeepForSdk
    public static final gb0.c<?> b = gb0.c.e(n.class).b(gb0.q.k(i.class)).b(gb0.q.k(Context.class)).e(new gb0.g() { // from class: com.google.mlkit.common.sdkinternal.f0
        public final Object a(gb0.d dVar) {
            return new n((Context) dVar.get(Context.class));
        }
    }).d();
    protected final Context a;

    public n(Context context) {
        this.a = context;
    }

    @KeepForSdk
    public synchronized String a() {
        String string = e().getString("ml_sdk_instance_id", null);
        if (string != null) {
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        e().edit().putString("ml_sdk_instance_id", string2).apply();
        return string2;
    }

    @KeepForSdk
    public synchronized long b(nc0.b bVar) {
        return e().getLong(String.format("downloading_begin_time_%s", bVar.d()), 0L);
    }

    @KeepForSdk
    public synchronized long c(nc0.b bVar) {
        return e().getLong(String.format("model_first_use_time_%s", bVar.d()), 0L);
    }

    @KeepForSdk
    public synchronized void d(nc0.b bVar, long j) {
        e().edit().putLong(String.format("model_first_use_time_%s", bVar.d()), j).apply();
    }

    protected final SharedPreferences e() {
        return this.a.getSharedPreferences("com.google.mlkit.internal", 0);
    }
}
