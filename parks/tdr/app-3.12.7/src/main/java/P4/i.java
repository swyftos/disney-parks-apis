package P4;

import android.content.Intent;
import android.location.Location;
import android.os.Parcel;
import com.google.android.gms.internal.identity.I;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9751b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f9752c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Location f9753d;

    private i(int i10, int i11, List list, Location location) {
        this.f9750a = i10;
        this.f9751b = i11;
        this.f9752c = list;
        this.f9753d = location;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static i a(Intent intent) {
        ArrayList arrayList;
        if (intent != null) {
            int intExtra = intent.getIntExtra("gms_error_code", -1);
            int intExtra2 = intent.getIntExtra("com.google.android.location.intent.extra.transition", -1);
            if (intExtra2 == -1) {
                intExtra2 = -1;
            } else if (intExtra2 != 1 && intExtra2 != 2) {
                if (intExtra2 == 4) {
                    intExtra2 = 4;
                } else {
                    intExtra2 = -1;
                }
            }
            ArrayList arrayList2 = (ArrayList) intent.getSerializableExtra("com.google.android.location.intent.extra.geofence_list");
            if (arrayList2 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList2.size());
                int size = arrayList2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    byte[] bArr = (byte[]) arrayList2.get(i10);
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.unmarshall(bArr, 0, bArr.length);
                    parcelObtain.setDataPosition(0);
                    I iCreateFromParcel = I.CREATOR.createFromParcel(parcelObtain);
                    parcelObtain.recycle();
                    arrayList.add(iCreateFromParcel);
                }
            }
            Location location = (Location) intent.getParcelableExtra("com.google.android.location.intent.extra.triggering_location");
            if (arrayList != null || intExtra != -1) {
                return new i(intExtra, intExtra2, arrayList, location);
            }
        }
        return null;
    }

    public int b() {
        return this.f9750a;
    }

    public int c() {
        return this.f9751b;
    }

    public List<e> d() {
        return this.f9752c;
    }

    public boolean e() {
        return this.f9750a != -1;
    }
}
