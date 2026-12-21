package bo.app;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public final class l0 implements e2 {
    public static final a b = new a(null);
    public final SharedPreferences a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a() {
            return String.valueOf(722989291);
        }

        private a() {
        }
    }

    public l0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.appboy.device", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…ME, Context.MODE_PRIVATE)");
        this.a = sharedPreferences;
    }

    private final void a(String str) {
        this.a.edit().putString("device_id", str).putString("persistent_device_id", b.a()).apply();
    }

    @Override // bo.app.e2
    public String getDeviceId() {
        String string = a() ? null : this.a.getString("device_id", null);
        if (string != null) {
            if (!this.a.contains("persistent_device_id")) {
                a(string);
            }
            return string;
        }
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "randomUUID().toString()");
        a(string2);
        return string2;
    }

    private final boolean a() {
        if (this.a.contains("persistent_device_id")) {
            return !Intrinsics.areEqual(b.a(), this.a.getString("persistent_device_id", ""));
        }
        return false;
    }
}
