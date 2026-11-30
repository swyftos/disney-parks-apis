package ye;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.ActivityCompat;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
public class b implements PluginRegistry.RequestPermissionsResultListener {
    private static b d;
    private Activity a;
    private we.a b;
    private c c;

    private b() {
    }

    public static synchronized b b() {
        try {
            if (d == null) {
                d = new b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return d;
    }

    private static List<String> c(Context context) throws we.c {
        boolean zB = d.b(context, "android.permission.ACCESS_FINE_LOCATION");
        boolean zB2 = d.b(context, "android.permission.ACCESS_COARSE_LOCATION");
        if (!zB && !zB2) {
            throw new we.c();
        }
        ArrayList arrayList = new ArrayList();
        if (zB) {
            arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        }
        if (zB2) {
            arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        }
        return arrayList;
    }

    private boolean d(String[] strArr, int[] iArr) {
        int iF = f(strArr, "android.permission.ACCESS_BACKGROUND_LOCATION");
        return iF >= 0 && iArr[iF] == 0;
    }

    private static <T> int f(T[] tArr, T t) {
        return Arrays.asList(tArr).indexOf(t);
    }

    public a a(Context context) throws we.c {
        Iterator<String> it = c(context).iterator();
        while (it.hasNext()) {
            if (androidx.core.content.a.checkSelfPermission(context, it.next()) == 0) {
                if (d.b(context, "android.permission.ACCESS_BACKGROUND_LOCATION") && androidx.core.content.a.checkSelfPermission(context, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0) {
                    return a.always;
                }
                return a.whileInUse;
            }
        }
        return a.denied;
    }

    public boolean e(Context context) throws we.c {
        a aVarA = a(context);
        return aVarA == a.whileInUse || aVarA == a.always;
    }

    public void g(Activity activity, c cVar, we.a aVar) throws we.c {
        if (activity == null) {
            aVar.a(we.b.activityMissing);
            return;
        }
        List<String> listC = c(activity);
        if (d.b(activity, "android.permission.ACCESS_BACKGROUND_LOCATION") && a(activity) == a.whileInUse) {
            listC.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        }
        this.b = aVar;
        this.c = cVar;
        this.a = activity;
        ActivityCompat.requestPermissions(activity, (String[]) listC.toArray(new String[0]), 109);
    }

    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i != 109) {
            return false;
        }
        Activity activity = this.a;
        if (activity == null) {
            LogInstrumentation.e("Geolocator", "Trying to process permission result without an valid Activity instance");
            we.a aVar = this.b;
            if (aVar != null) {
                aVar.a(we.b.activityMissing);
            }
            return false;
        }
        try {
            List<String> listC = c(activity);
            if (iArr.length == 0) {
                LogInstrumentation.i("Geolocator", "The grantResults array is empty. This can happen when the user cancels the permission request");
                return false;
            }
            a aVar2 = a.denied;
            byte b = -1;
            boolean z = false;
            boolean z2 = false;
            for (String str : listC) {
                int iF = f(strArr, str);
                if (iF >= 0) {
                    z = true;
                }
                if (iArr[iF] == 0) {
                    b = 0;
                }
                if (ActivityCompat.shouldShowRequestPermissionRationale(this.a, str)) {
                    z2 = true;
                }
            }
            if (!z) {
                LogInstrumentation.w("Geolocator", "Location permissions not part of permissions send to onRequestPermissionsResult method.");
                return false;
            }
            if (b == 0) {
                aVar2 = d(strArr, iArr) ? a.always : a.whileInUse;
            } else if (!z2) {
                aVar2 = a.deniedForever;
            }
            c cVar = this.c;
            if (cVar != null) {
                cVar.a(aVar2);
            }
            return true;
        } catch (we.c unused) {
            we.a aVar3 = this.b;
            if (aVar3 != null) {
                aVar3.a(we.b.permissionDefinitionsNotFound);
            }
            return false;
        }
    }
}
