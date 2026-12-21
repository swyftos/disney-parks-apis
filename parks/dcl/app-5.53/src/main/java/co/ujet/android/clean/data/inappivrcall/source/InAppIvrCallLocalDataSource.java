package co.ujet.android.clean.data.inappivrcall.source;

import android.content.Context;
import android.content.SharedPreferences;
import co.ujet.android.clean.data.inappivrcall.InAppIvrCallDataSource;
import co.ujet.android.clean.domain.LoadDataCallback;
import co.ujet.android.clean.entity.inappivrcall.InAppIvrCallArgs;
import co.ujet.android.commons.libs.uson.Serializer;
import co.ujet.android.commons.libs.uson.Uson;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class InAppIvrCallLocalDataSource implements InAppIvrCallDataSource {
    public static WeakReference c;
    public final SharedPreferences a;
    public final Serializer b;

    public InAppIvrCallLocalDataSource(Context context, Uson uson) {
        this.a = context.getSharedPreferences("co.ujet.android.data.in_app_ivr", 0);
        this.b = uson;
    }

    @Override // co.ujet.android.clean.data.inappivrcall.InAppIvrCallDataSource
    public final void a() {
        this.a.edit().remove("in_app_ivr_call_args").apply();
    }

    @Override // co.ujet.android.clean.data.inappivrcall.InAppIvrCallDataSource
    public final void a(String str, String str2, int i, String str3, Map map, LoadDataCallback loadDataCallback) {
    }

    @Override // co.ujet.android.clean.data.inappivrcall.InAppIvrCallDataSource
    public final InAppIvrCallArgs b() {
        return (InAppIvrCallArgs) this.b.deserialize(this.a.getString("in_app_ivr_call_args", null), InAppIvrCallArgs.class);
    }

    @Override // co.ujet.android.clean.data.inappivrcall.InAppIvrCallDataSource
    public final void a(InAppIvrCallArgs inAppIvrCallArgs) {
        this.a.edit().putString("in_app_ivr_call_args", this.b.serialize(inAppIvrCallArgs, InAppIvrCallArgs.class)).apply();
    }
}
