package af;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.provider.Settings;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationManagerCompat;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes13.dex */
@Instrumented
final class n implements PluginRegistry.ActivityResultListener, PluginRegistry.RequestPermissionsResultListener {
    private final Context a;
    private b b;
    private Activity c;
    private int d;
    private Map<Integer, Integer> e;

    @FunctionalInterface
    interface a {
        void a(int i);
    }

    @FunctionalInterface
    interface b {
        void a(Map<Integer, Integer> map);
    }

    @FunctionalInterface
    interface c {
        void a(boolean z);
    }

    public n(Context context) {
        this.a = context;
    }

    private int a() {
        List<String> listC = o.c(this.a, 21);
        if (listC != null && !listC.isEmpty()) {
            return 1;
        }
        LogInstrumentation.d("permissions_handler", "Bluetooth permission missing in manifest");
        return 0;
    }

    private int b() {
        if (Build.VERSION.SDK_INT < 33) {
            return NotificationManagerCompat.from(this.a).areNotificationsEnabled() ? 1 : 0;
        }
        if (this.a.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) {
            return 1;
        }
        return o.b(this.c, "android.permission.POST_NOTIFICATIONS");
    }

    private int d(int i) {
        if (i == 17) {
            return b();
        }
        if (i == 21) {
            return a();
        }
        if ((i == 30 || i == 28 || i == 29) && Build.VERSION.SDK_INT < 31) {
            return a();
        }
        if ((i == 37 || i == 0) && !e()) {
            return 0;
        }
        List<String> listC = o.c(this.a, i);
        if (listC == null) {
            LogInstrumentation.d("permissions_handler", "No android specific permissions needed for: " + i);
            return 1;
        }
        if (listC.size() == 0) {
            LogInstrumentation.d("permissions_handler", "No permissions found in manifest for: " + listC + i);
            return (i != 22 || Build.VERSION.SDK_INT >= 30) ? 0 : 2;
        }
        if (this.a.getApplicationInfo().targetSdkVersion >= 23) {
            HashSet hashSet = new HashSet();
            for (String str : listC) {
                if (i == 16) {
                    String packageName = this.a.getPackageName();
                    PowerManager powerManager = (PowerManager) this.a.getSystemService("power");
                    if (powerManager == null || !powerManager.isIgnoringBatteryOptimizations(packageName)) {
                        hashSet.add(0);
                    } else {
                        hashSet.add(1);
                    }
                } else if (i == 22) {
                    if (Build.VERSION.SDK_INT < 30) {
                        hashSet.add(2);
                    }
                    hashSet.add(Integer.valueOf(Environment.isExternalStorageManager() ? 1 : 0));
                } else if (i == 23) {
                    hashSet.add(Integer.valueOf(Settings.canDrawOverlays(this.a) ? 1 : 0));
                } else if (i == 24) {
                    hashSet.add(Integer.valueOf(this.a.getPackageManager().canRequestPackageInstalls() ? 1 : 0));
                } else if (i == 27) {
                    hashSet.add(Integer.valueOf(((NotificationManager) this.a.getSystemService("notification")).isNotificationPolicyAccessGranted() ? 1 : 0));
                } else if (i == 34) {
                    if (Build.VERSION.SDK_INT >= 31) {
                        hashSet.add(Integer.valueOf(((AlarmManager) this.a.getSystemService("alarm")).canScheduleExactAlarms() ? 1 : 0));
                    } else {
                        hashSet.add(1);
                    }
                } else if (i == 9 || i == 32) {
                    int iCheckSelfPermission = androidx.core.content.a.checkSelfPermission(this.a, str);
                    if ((Build.VERSION.SDK_INT >= 34 ? androidx.core.content.a.checkSelfPermission(this.a, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") : iCheckSelfPermission) == 0 && iCheckSelfPermission == -1) {
                        hashSet.add(3);
                    } else if (iCheckSelfPermission == 0) {
                        hashSet.add(1);
                    } else {
                        hashSet.add(Integer.valueOf(o.b(this.c, str)));
                    }
                } else if (androidx.core.content.a.checkSelfPermission(this.a, str) != 0) {
                    hashSet.add(Integer.valueOf(o.b(this.c, str)));
                }
            }
            if (!hashSet.isEmpty()) {
                return o.j(hashSet).intValue();
            }
        }
        return 1;
    }

    private boolean e() {
        List<String> listC = o.c(this.a, 37);
        boolean z = listC != null && listC.contains("android.permission.WRITE_CALENDAR");
        boolean z2 = listC != null && listC.contains("android.permission.READ_CALENDAR");
        if (z && z2) {
            return true;
        }
        if (!z) {
            LogInstrumentation.d("permissions_handler", "android.permission.WRITE_CALENDAR missing in manifest");
        }
        if (!z2) {
            LogInstrumentation.d("permissions_handler", "android.permission.READ_CALENDAR missing in manifest");
        }
        return false;
    }

    private void f(String str, int i) {
        if (this.c == null) {
            return;
        }
        Intent intent = new Intent(str);
        if (!str.equals("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS")) {
            intent.setData(Uri.parse("package:" + this.c.getPackageName()));
        }
        this.c.startActivityForResult(intent, i);
        this.d++;
    }

    void c(int i, a aVar) {
        aVar.a(d(i));
    }

    void g(List<Integer> list, b bVar, af.b bVar2) {
        if (this.d > 0) {
            bVar2.onError("PermissionHandler.PermissionManager", "A request for permissions is already running, please wait for it to finish before doing another request (note that you can request multiple permissions at the same time).");
            return;
        }
        if (this.c == null) {
            LogInstrumentation.d("permissions_handler", "Unable to detect current Activity.");
            bVar2.onError("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.");
            return;
        }
        this.b = bVar;
        this.e = new HashMap();
        this.d = 0;
        ArrayList arrayList = new ArrayList();
        for (Integer num : list) {
            if (d(num.intValue()) != 1) {
                List<String> listC = o.c(this.c, num.intValue());
                if (listC != null && !listC.isEmpty()) {
                    int i = Build.VERSION.SDK_INT;
                    if (num.intValue() == 16) {
                        f("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS", 209);
                    } else if (i >= 30 && num.intValue() == 22) {
                        f("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION", 210);
                    } else if (num.intValue() == 23) {
                        f("android.settings.action.MANAGE_OVERLAY_PERMISSION", 211);
                    } else if (num.intValue() == 24) {
                        f("android.settings.MANAGE_UNKNOWN_APP_SOURCES", 212);
                    } else if (num.intValue() == 27) {
                        f("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS", 213);
                    } else if (i >= 31 && num.intValue() == 34) {
                        f("android.settings.REQUEST_SCHEDULE_EXACT_ALARM", 214);
                    } else if (num.intValue() != 37 && num.intValue() != 0) {
                        arrayList.addAll(listC);
                        this.d += listC.size();
                    } else if (e()) {
                        arrayList.add("android.permission.WRITE_CALENDAR");
                        arrayList.add("android.permission.READ_CALENDAR");
                        this.d += 2;
                    } else {
                        this.e.put(num, 0);
                    }
                } else if (!this.e.containsKey(num)) {
                    this.e.put(num, 0);
                    if (num.intValue() != 22 || Build.VERSION.SDK_INT >= 30) {
                        this.e.put(num, 0);
                    } else {
                        this.e.put(num, 2);
                    }
                }
            } else if (!this.e.containsKey(num)) {
                this.e.put(num, 1);
            }
        }
        if (arrayList.size() > 0) {
            ActivityCompat.requestPermissions(this.c, (String[]) arrayList.toArray(new String[0]), 24);
        }
        b bVar3 = this.b;
        if (bVar3 == null || this.d != 0) {
            return;
        }
        bVar3.a(this.e);
    }

    public void h(Activity activity) {
        this.c = activity;
    }

    void i(int i, c cVar, af.b bVar) {
        Activity activity = this.c;
        if (activity == null) {
            LogInstrumentation.d("permissions_handler", "Unable to detect current Activity.");
            bVar.onError("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.");
            return;
        }
        List<String> listC = o.c(activity, i);
        if (listC == null) {
            LogInstrumentation.d("permissions_handler", "No android specific permissions needed for: " + i);
            cVar.a(false);
            return;
        }
        if (!listC.isEmpty()) {
            cVar.a(ActivityCompat.shouldShowRequestPermissionRationale(this.c, listC.get(0)));
            return;
        }
        LogInstrumentation.d("permissions_handler", "No permissions found in manifest for: " + i + " no need to show request rationale");
        cVar.a(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onActivityResult(int i, int i2, Intent intent) {
        int i3;
        int iCanScheduleExactAlarms;
        Activity activity = this.c;
        boolean z = false;
        z = false;
        if (activity == null) {
            return false;
        }
        if (this.e == null) {
            this.d = 0;
            return false;
        }
        if (i == 209) {
            String packageName = this.a.getPackageName();
            PowerManager powerManager = (PowerManager) this.a.getSystemService("power");
            if (powerManager != null && powerManager.isIgnoringBatteryOptimizations(packageName)) {
                z = true;
            }
            i3 = 16;
            iCanScheduleExactAlarms = z;
        } else if (i == 210) {
            if (Build.VERSION.SDK_INT < 30) {
                return false;
            }
            i3 = 22;
            iCanScheduleExactAlarms = Environment.isExternalStorageManager();
        } else if (i == 211) {
            i3 = 23;
            iCanScheduleExactAlarms = Settings.canDrawOverlays(activity);
        } else if (i == 212) {
            i3 = 24;
            iCanScheduleExactAlarms = activity.getPackageManager().canRequestPackageInstalls();
        } else if (i == 213) {
            i3 = 27;
            iCanScheduleExactAlarms = ((NotificationManager) activity.getSystemService("notification")).isNotificationPolicyAccessGranted();
        } else {
            if (i != 214) {
                return false;
            }
            i3 = 34;
            iCanScheduleExactAlarms = Build.VERSION.SDK_INT >= 31 ? ((AlarmManager) activity.getSystemService("alarm")).canScheduleExactAlarms() : true;
        }
        this.e.put(Integer.valueOf(i3), Integer.valueOf(iCanScheduleExactAlarms));
        int i4 = this.d - 1;
        this.d = i4;
        b bVar = this.b;
        if (bVar != null && i4 == 0) {
            bVar.a(this.e);
        }
        return true;
    }

    public boolean onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        int i2;
        int iG;
        int i3 = 8;
        if (i != 24) {
            this.d = 0;
            return false;
        }
        if (this.e == null) {
            return false;
        }
        if (strArr.length == 0 && iArr.length == 0) {
            this.d = 0;
            LogInstrumentation.w("permissions_handler", "onRequestPermissionsResult is called without results. This is probably caused by interfering request codes. If you see this error, please file an issue in flutter-permission-handler, including a list of plugins used by this application: https://github.com/Baseflow/flutter-permission-handler/issues");
            return false;
        }
        List listAsList = Arrays.asList(strArr);
        int iIndexOf = listAsList.indexOf("android.permission.WRITE_CALENDAR");
        if (iIndexOf >= 0) {
            i2 = 0;
            int iK = o.k(this.c, "android.permission.WRITE_CALENDAR", iArr[iIndexOf]);
            this.e.put(36, Integer.valueOf(iK));
            int iIndexOf2 = listAsList.indexOf("android.permission.READ_CALENDAR");
            if (iIndexOf2 >= 0) {
                Integer numI = o.i(Integer.valueOf(iK), Integer.valueOf(o.k(this.c, "android.permission.READ_CALENDAR", iArr[iIndexOf2])));
                numI.intValue();
                this.e.put(37, numI);
                this.e.put(0, numI);
            }
        } else {
            i2 = 0;
        }
        int i4 = i2;
        while (i4 < strArr.length) {
            String str = strArr[i4];
            if (!str.equals("android.permission.WRITE_CALENDAR") && !str.equals("android.permission.READ_CALENDAR") && (iG = o.g(str)) != 20) {
                int i5 = iArr[i4];
                if (iG == i3) {
                    this.e.put(8, o.i(this.e.get(8), Integer.valueOf(o.k(this.c, str, i5))));
                } else if (iG == 7) {
                    if (!this.e.containsKey(7)) {
                        this.e.put(7, Integer.valueOf(o.k(this.c, str, i5)));
                    }
                    if (!this.e.containsKey(14)) {
                        this.e.put(14, Integer.valueOf(o.k(this.c, str, i5)));
                    }
                } else if (iG == 4) {
                    int iK2 = o.k(this.c, str, i5);
                    if (!this.e.containsKey(4)) {
                        this.e.put(4, Integer.valueOf(iK2));
                    }
                } else if (iG == 3) {
                    int iK3 = o.k(this.c, str, i5);
                    if (!this.e.containsKey(5)) {
                        this.e.put(5, Integer.valueOf(iK3));
                    }
                    this.e.put(Integer.valueOf(iG), Integer.valueOf(iK3));
                } else if (iG == 9 || iG == 32) {
                    this.e.put(Integer.valueOf(iG), Integer.valueOf(d(iG)));
                } else if (!this.e.containsKey(Integer.valueOf(iG))) {
                    this.e.put(Integer.valueOf(iG), Integer.valueOf(o.k(this.c, str, i5)));
                }
            }
            i4++;
            i3 = 8;
        }
        int length = this.d - iArr.length;
        this.d = length;
        b bVar = this.b;
        if (bVar == null || length != 0) {
            return true;
        }
        bVar.a(this.e);
        return true;
    }
}
