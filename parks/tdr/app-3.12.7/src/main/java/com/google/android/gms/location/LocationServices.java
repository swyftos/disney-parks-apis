package com.google.android.gms.location;

import P4.InterfaceC1677c;
import P4.InterfaceC1678d;
import P4.g;
import P4.h;
import P4.q;
import P4.r;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.internal.identity.C2621a;
import com.google.android.gms.internal.identity.C2624e;
import com.google.android.gms.internal.identity.C2630k;
import com.google.android.gms.internal.identity.C2631l;
import com.google.android.gms.internal.identity.C2635p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class LocationServices {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final com.google.android.gms.common.api.a<com.google.android.gms.common.api.a.d.c> f29331a = C2624e.f26941l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final InterfaceC1677c f29332b = new C2621a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final g f29333c = new C2630k();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final q f29334d = new C2635p();

    private LocationServices() {
    }

    public static InterfaceC1678d a(Activity activity) {
        return new C2624e(activity);
    }

    public static h b(Context context) {
        return new C2631l(context);
    }

    public static r c(Activity activity) {
        return new com.google.android.gms.internal.identity.r(activity);
    }
}
