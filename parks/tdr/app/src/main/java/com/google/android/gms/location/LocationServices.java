package com.google.android.gms.location;

import Q4.InterfaceC0752c;
import Q4.InterfaceC0753d;
import Q4.g;
import Q4.h;
import Q4.q;
import Q4.r;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.internal.identity.C0832a;
import com.google.android.gms.internal.identity.C0835e;
import com.google.android.gms.internal.identity.C0841k;
import com.google.android.gms.internal.identity.C0842l;
import com.google.android.gms.internal.identity.C0846p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class LocationServices {

    @Deprecated
    public static final com.google.android.gms.common.api.a<com.google.android.gms.common.api.a.d.c> a = C0835e.l;

    @Deprecated
    public static final InterfaceC0752c b = new C0832a();

    @Deprecated
    public static final g c = new C0841k();

    @Deprecated
    public static final q d = new C0846p();

    private LocationServices() {
    }

    public static InterfaceC0753d a(Activity activity) {
        return new C0835e(activity);
    }

    public static h b(Context context) {
        return new C0842l(context);
    }

    public static r c(Activity activity) {
        return new com.google.android.gms.internal.identity.r(activity);
    }
}
