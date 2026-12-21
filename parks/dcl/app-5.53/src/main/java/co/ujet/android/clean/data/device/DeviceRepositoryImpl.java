package co.ujet.android.clean.data.device;

import android.content.Context;
import android.content.SharedPreferences;
import co.ujet.android.R;
import co.ujet.android.clean.domain.device.DeviceRepository;
import co.ujet.android.clean.entity.device.PhoneNumber;
import co.ujet.android.commons.libs.uson.Serializer;
import co.ujet.android.commons.libs.uson.Uson;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class DeviceRepositoryImpl implements DeviceRepository {
    public static WeakReference d;
    public final String[] a;
    public final SharedPreferences b;
    public final Serializer c;

    public DeviceRepositoryImpl(Context context, Uson uson) {
        this.a = context.getResources().getStringArray(R.array.ujet_language_codes);
        this.b = context.getSharedPreferences("co.ujet.android.data.device", 0);
        this.c = uson;
    }

    @Override // co.ujet.android.clean.domain.device.DeviceRepository
    public final PhoneNumber a() {
        return (PhoneNumber) this.c.deserialize(this.b.getString("phone_number", null), PhoneNumber.class);
    }

    @Override // co.ujet.android.clean.domain.device.DeviceRepository
    public final String[] b() {
        return this.a;
    }

    @Override // co.ujet.android.clean.domain.device.DeviceRepository
    public final void a(PhoneNumber phoneNumber) {
        this.b.edit().putString("phone_number", this.c.serialize(phoneNumber, PhoneNumber.class)).apply();
    }
}
