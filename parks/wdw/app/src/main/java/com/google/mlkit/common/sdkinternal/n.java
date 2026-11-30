package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.UUID;

/* JADX INFO: loaded from: classes36.dex */
@KeepForSdk
public class n {

    @KeepForSdk
    public static final oc0.c<?> b = oc0.c.c(n.class).b(oc0.q.j(i.class)).b(oc0.q.j(Context.class)).e(new oc0.g() { // from class: com.google.mlkit.common.sdkinternal.f0
        public final Object a(oc0.d dVar) {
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
    public synchronized long b(vd0.b bVar) {
        return e().getLong(String.format("downloading_begin_time_%s", bVar.d()), 0L);
    }

    @KeepForSdk
    public synchronized long c(vd0.b bVar) {
        return e().getLong(String.format("model_first_use_time_%s", bVar.d()), 0L);
    }

    @KeepForSdk
    public synchronized void d(vd0.b bVar, long j) {
        e().edit().putLong(String.format("model_first_use_time_%s", bVar.d()), j).apply();
    }

    protected final SharedPreferences e() {
        return this.a.getSharedPreferences("com.google.mlkit.internal", 0);
    }
}
