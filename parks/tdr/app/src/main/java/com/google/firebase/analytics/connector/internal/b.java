package com.google.firebase.analytics.connector.internal;

import T4.n;
import T4.o;
import T4.q;
import T4.v;
import android.os.Bundle;
import com.google.android.gms.common.internal.C0819m;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class b {
    private static final Set a = new HashSet(Arrays.asList("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"));
    private static final List b = Arrays.asList("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");
    private static final List c = Arrays.asList("auto", "app", "am");
    private static final List d = Arrays.asList("_r", "_dbg");
    private static final List e = Arrays.asList((String[]) B4.b.a(q.a, q.b));
    private static final List f = Arrays.asList("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    public static Bundle a(C5.a.c cVar) {
        Bundle bundle = new Bundle();
        String str = cVar.a;
        if (str != null) {
            bundle.putString("origin", str);
        }
        String str2 = cVar.b;
        if (str2 != null) {
            bundle.putString("name", str2);
        }
        Object obj = cVar.c;
        if (obj != null) {
            n.b(bundle, obj);
        }
        String str3 = cVar.d;
        if (str3 != null) {
            bundle.putString("trigger_event_name", str3);
        }
        bundle.putLong("trigger_timeout", cVar.e);
        String str4 = cVar.f;
        if (str4 != null) {
            bundle.putString("timed_out_event_name", str4);
        }
        Bundle bundle2 = cVar.g;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str5 = cVar.h;
        if (str5 != null) {
            bundle.putString("triggered_event_name", str5);
        }
        Bundle bundle3 = cVar.i;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", cVar.j);
        String str6 = cVar.k;
        if (str6 != null) {
            bundle.putString("expired_event_name", str6);
        }
        Bundle bundle4 = cVar.l;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        bundle.putLong("creation_timestamp", cVar.m);
        bundle.putBoolean("active", cVar.n);
        bundle.putLong("triggered_timestamp", cVar.o);
        return bundle;
    }

    public static C5.a.c b(Bundle bundle) {
        C0819m.l(bundle);
        C5.a.c cVar = new C5.a.c();
        cVar.a = (String) C0819m.l((String) n.a(bundle, "origin", String.class, null));
        cVar.b = (String) C0819m.l((String) n.a(bundle, "name", String.class, null));
        cVar.c = n.a(bundle, "value", Object.class, null);
        cVar.d = (String) n.a(bundle, "trigger_event_name", String.class, null);
        cVar.e = ((Long) n.a(bundle, "trigger_timeout", Long.class, 0L)).longValue();
        cVar.f = (String) n.a(bundle, "timed_out_event_name", String.class, null);
        cVar.g = (Bundle) n.a(bundle, "timed_out_event_params", Bundle.class, null);
        cVar.h = (String) n.a(bundle, "triggered_event_name", String.class, null);
        cVar.i = (Bundle) n.a(bundle, "triggered_event_params", Bundle.class, null);
        cVar.j = ((Long) n.a(bundle, "time_to_live", Long.class, 0L)).longValue();
        cVar.k = (String) n.a(bundle, "expired_event_name", String.class, null);
        cVar.l = (Bundle) n.a(bundle, "expired_event_params", Bundle.class, null);
        cVar.n = ((Boolean) n.a(bundle, "active", Boolean.class, Boolean.FALSE)).booleanValue();
        cVar.m = ((Long) n.a(bundle, "creation_timestamp", Long.class, 0L)).longValue();
        cVar.o = ((Long) n.a(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        return cVar;
    }

    public static String c(String str) {
        String strA = o.a(str);
        return strA != null ? strA : str;
    }

    public static void d(String str, String str2, Bundle bundle) {
        if ("clx".equals(str) && "_ae".equals(str2)) {
            bundle.putLong("_r", 1L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    public static boolean e(String str, String str2, Bundle bundle) {
        byte b2;
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (!i(str) || bundle == null) {
            return false;
        }
        Iterator it = d.iterator();
        while (it.hasNext()) {
            if (bundle.containsKey((String) it.next())) {
                return false;
            }
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 101200) {
            if (iHashCode != 101230) {
                if (iHashCode == 3142703 && str.equals("fiam")) {
                    b2 = 2;
                } else {
                    b2 = -1;
                }
            } else if (str.equals("fdl")) {
                b2 = 1;
            } else {
                b2 = -1;
            }
        } else if (str.equals("fcm")) {
            b2 = 0;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            bundle.putString("_cis", "fcm_integration");
            return true;
        }
        if (b2 == 1) {
            bundle.putString("_cis", "fdl_integration");
            return true;
        }
        if (b2 != 2) {
            return false;
        }
        bundle.putString("_cis", "fiam_integration");
        return true;
    }

    public static boolean f(C5.a.c cVar) {
        String str;
        if (cVar == null || (str = cVar.a) == null || str.isEmpty()) {
            return false;
        }
        Object obj = cVar.c;
        if ((obj != null && v.a(obj) == null) || !i(str) || !j(str, cVar.b)) {
            return false;
        }
        String str2 = cVar.k;
        if (str2 != null && (!g(str2, cVar.l) || !e(str, cVar.k, cVar.l))) {
            return false;
        }
        String str3 = cVar.h;
        if (str3 != null && (!g(str3, cVar.i) || !e(str, cVar.h, cVar.i))) {
            return false;
        }
        String str4 = cVar.f;
        if (str4 != null) {
            return g(str4, cVar.g) && e(str, cVar.f, cVar.g);
        }
        return true;
    }

    public static boolean g(String str, Bundle bundle) {
        if (b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        Iterator it = d.iterator();
        while (it.hasNext()) {
            if (bundle.containsKey((String) it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean h(String str) {
        return !a.contains(str);
    }

    public static boolean i(String str) {
        return !c.contains(str);
    }

    public static boolean j(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals("fcm") || str.equals("frc");
        }
        if ("_ln".equals(str2)) {
            return str.equals("fcm") || str.equals("fiam");
        }
        if (e.contains(str2)) {
            return false;
        }
        Iterator it = f.iterator();
        while (it.hasNext()) {
            if (str2.matches((String) it.next())) {
                return false;
            }
        }
        return true;
    }
}
