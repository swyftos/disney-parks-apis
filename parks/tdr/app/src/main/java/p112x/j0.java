package p112x;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import p098u.O;

/* JADX INFO: compiled from: QuirkSettingsLoader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class j0 implements p051k.a<Context, h0> {

    /* JADX INFO: compiled from: QuirkSettingsLoader.java */
    public static class a extends Service {
        private a() {
        }

        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            throw new UnsupportedOperationException();
        }
    }

    private static h0 b(Context context, Bundle bundle) {
        boolean z4 = bundle.getBoolean("androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED", true);
        String[] strArrC = c(context, bundle, "androidx.camera.core.quirks.FORCE_ENABLED");
        String[] strArrC2 = c(context, bundle, "androidx.camera.core.quirks.FORCE_DISABLED");
        O.a("QuirkSettingsLoader", "Loaded quirk settings from metadata:");
        O.a("QuirkSettingsLoader", "  KEY_DEFAULT_QUIRK_ENABLED = " + z4);
        O.a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_ENABLED = " + Arrays.toString(strArrC));
        O.a("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_DISABLED = " + Arrays.toString(strArrC2));
        return new h0.b().d(z4).c(e(strArrC)).b(e(strArrC2)).a();
    }

    private static String[] c(Context context, Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            return new String[0];
        }
        int i5 = bundle.getInt(str, -1);
        if (i5 == -1) {
            O.l("QuirkSettingsLoader", "Resource ID not found for key: " + str);
            return new String[0];
        }
        try {
            return context.getResources().getStringArray(i5);
        } catch (Resources.NotFoundException e5) {
            O.m("QuirkSettingsLoader", "Quirk class names resource not found: " + i5, e5);
            return new String[0];
        }
    }

    private static Class<? extends g0> d(String str) {
        try {
            Class cls = Class.forName(str);
            if (g0.class.isAssignableFrom(cls)) {
                return cls;
            }
            O.l("QuirkSettingsLoader", str + " does not implement the Quirk interface.");
            return null;
        } catch (ClassNotFoundException e5) {
            O.m("QuirkSettingsLoader", "Class not found: " + str, e5);
            return null;
        }
    }

    private static Set<Class<? extends g0>> e(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            Class<? extends g0> clsD = d(str);
            if (clsD != null) {
                hashSet.add(clsD);
            }
        }
        return hashSet;
    }

    @Override // p051k.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public h0 apply(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) a.class), 640).metaData;
            if (bundle != null) {
                return b(context, bundle);
            }
            O.l("QuirkSettingsLoader", "No metadata in MetadataHolderService.");
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            O.a("QuirkSettingsLoader", "QuirkSettings$MetadataHolderService is not found.");
            return null;
        }
    }
}
