package wo;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.common.collect.v0;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qm.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\"\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0002\"\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0002\"\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a3\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0002\"\u00020\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a?\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001d\u0010!\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\b¢\u0006\u0004\b!\u0010\"\u001a\u001d\u0010#\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010 \u001a\u00020\b¢\u0006\u0004\b#\u0010$\u001aO\u0010%\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010'\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u0003H\u0002¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010)\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0003H\u0002¢\u0006\u0004\b)\u0010*\"\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-\"\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010-¨\u0006/"}, d2 = {"", "target", "", "", "permissions", "", "a", "(Ljava/lang/Object;[Ljava/lang/String;)Z", "Lwo/f;", "", "i", "(Ljava/lang/Object;[Lwo/f;)V", "Landroid/app/Activity;", "activity", "", "requestCode", "g", "(Landroid/app/Activity;I[Lwo/f;)V", "Landroidx/fragment/app/Fragment;", "fragment", "h", "(Landroidx/fragment/app/Fragment;I[Lwo/f;)V", "", "grantedResults", "Lqm/j;", "analyticsHelper", "Lwo/d;", "permissionActions", "d", "(Landroidx/fragment/app/Fragment;[Ljava/lang/String;[ILqm/j;Lwo/d;)V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "permission", "c", "(Landroid/content/Context;Lwo/f;)Z", "b", "(Landroid/app/Activity;Lwo/f;)Z", "e", "([Ljava/lang/String;[ILwo/d;Lqm/j;Landroidx/fragment/app/Fragment;Landroid/app/Activity;)V", "j", "(Landroid/app/Activity;Ljava/lang/String;)Z", "k", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)Z", "", "LOCATION_SET", "Ljava/util/Set;", "BLUETOOTH_SET", "android-ref-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "PermissionsHelper")
@SourceDebugExtension({"SMAP\nPermissionsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionsHelper.kt\ncom/disney/wdpro/commons/permissions/PermissionsHelper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,335:1\n11561#2:336\n11896#2,3:337\n11561#2:342\n11896#2,3:343\n11561#2:348\n11896#2,3:349\n37#3,2:340\n37#3,2:346\n37#3,2:352\n*S KotlinDebug\n*F\n+ 1 PermissionsHelper.kt\ncom/disney/wdpro/commons/permissions/PermissionsHelper\n*L\n127#1:336\n127#1:337,3\n141#1:342\n141#1:343,3\n156#1:348\n156#1:349,3\n127#1:340,2\n141#1:346,2\n156#1:352,2\n*E\n"})
public final class g {
    private static final Set<String> LOCATION_SET = SetsKt.setOf(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"});
    private static final Set<String> BLUETOOTH_SET = SetsKt.setOf(new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_ADVERTISE"});

    private static final boolean a(Object obj, String[] strArr) throws UnsupportedOperationException {
        if (!(obj instanceof h)) {
            return false;
        }
        String str = (String) ArraysKt.first(strArr);
        if (LOCATION_SET.contains(str)) {
            b bVar = obj instanceof b ? (b) obj : null;
            if (bVar == null) {
                return false;
            }
            bVar.getLocationPermissionLauncher().a(strArr);
            return true;
        }
        if (BLUETOOTH_SET.contains(str)) {
            a aVar = obj instanceof a ? (a) obj : null;
            if (aVar == null) {
                return false;
            }
            aVar.o1().a(strArr);
            return true;
        }
        if (Intrinsics.areEqual(str, "android.permission.CAMERA")) {
            e eVar = obj instanceof e ? (e) obj : null;
            if (eVar == null) {
                return false;
            }
            eVar.d2().a(strArr);
            return true;
        }
        if (Intrinsics.areEqual(str, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            e eVar2 = obj instanceof e ? (e) obj : null;
            if (eVar2 == null) {
                return false;
            }
            eVar2.d2().a(strArr);
            return true;
        }
        if (Intrinsics.areEqual(str, "android.permission.RECORD_AUDIO")) {
            e eVar3 = obj instanceof e ? (e) obj : null;
            if (eVar3 == null) {
                return false;
            }
            eVar3.d2().a(strArr);
            return true;
        }
        if (!Intrinsics.areEqual(str, "android.permission.POST_NOTIFICATIONS")) {
            throw new UnsupportedOperationException("Permission not handled: " + str);
        }
        c cVar = obj instanceof c ? (c) obj : null;
        if (cVar == null) {
            return false;
        }
        cVar.b1().a(str);
        return true;
    }

    public static final boolean b(Activity activity, f fVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fVar, "permission");
        return (c(activity, fVar) || j(activity, fVar.getPermissionName())) ? false : true;
    }

    public static final boolean c(Context context, f fVar) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(fVar, "permission");
        return androidx.core.content.a.checkSelfPermission(context, fVar.getPermissionName()) == 0;
    }

    public static final void d(Fragment fragment, String[] strArr, int[] iArr, j jVar, d dVar) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantedResults");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        f(strArr, iArr, dVar, jVar, fragment, null, 32, null);
    }

    private static final void e(String[] strArr, int[] iArr, d dVar, j jVar, Fragment fragment, Activity activity) {
        boolean zJ;
        String str;
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            f fVarA = f.INSTANCE.a(strArr[i]);
            if (fVarA != null) {
                if (fragment != null) {
                    zJ = k(fragment, fVarA.getPermissionName());
                } else {
                    Intrinsics.checkNotNull(activity);
                    zJ = j(activity, fVarA.getPermissionName());
                }
                int i2 = iArr[i];
                if (i2 == -1 && !zJ) {
                    if (dVar != null) {
                        dVar.deniedPermanently(fVarA);
                    }
                    str = "Permissions_denied_permanently";
                } else if (i2 == -1 && zJ) {
                    if (dVar != null) {
                        dVar.denied(fVarA);
                    }
                    str = "Permissions_denied";
                } else if (i2 == 0) {
                    if (dVar != null) {
                        dVar.granted(fVarA);
                    }
                    str = "Permissions_allow";
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(fVarA.getAnalyticsName(), "BackgroundLocation") && !Intrinsics.areEqual(fVarA.getAnalyticsName(), "Location") && !Intrinsics.areEqual(fVarA.getAnalyticsName(), "Bluetooth enable") && !Intrinsics.areEqual(fVarA.getAnalyticsName(), "Notifications") && str != null) {
                    jVar.e(str, v0.k("link.category", "Global"), v0.k("Permission.type", fVarA.getAnalyticsName()));
                }
            }
        }
    }

    static /* synthetic */ void f(String[] strArr, int[] iArr, d dVar, j jVar, Fragment fragment, Activity activity, int i, Object obj) {
        if ((i & 16) != 0) {
            fragment = null;
        }
        if ((i & 32) != 0) {
            activity = null;
        }
        e(strArr, iArr, dVar, jVar, fragment, activity);
    }

    @Deprecated(message = "this method is no longer maintained. Please use {@link requestPermission} instead")
    public static final void g(Activity activity, int i, f... fVarArr) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fVarArr, "permissions");
        ArrayList arrayList = new ArrayList(fVarArr.length);
        for (f fVar : fVarArr) {
            arrayList.add(fVar.getPermissionName());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (a(activity, strArr)) {
            return;
        }
        androidx.core.app.a.f(activity, strArr, i);
    }

    @Deprecated(message = "this method is no longer maintained. Please use {@link requestPermission} instead")
    public static final void h(Fragment fragment, int i, f... fVarArr) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(fVarArr, "permissions");
        ArrayList arrayList = new ArrayList(fVarArr.length);
        for (f fVar : fVarArr) {
            arrayList.add(fVar.getPermissionName());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (a(fragment, strArr)) {
            return;
        }
        fragment.requestPermissions(strArr, i);
    }

    public static final void i(Object obj, f... fVarArr) throws UnsupportedOperationException {
        Intrinsics.checkNotNullParameter(obj, "target");
        Intrinsics.checkNotNullParameter(fVarArr, "permissions");
        ArrayList arrayList = new ArrayList(fVarArr.length);
        for (f fVar : fVarArr) {
            arrayList.add(fVar.getPermissionName());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (a(obj, strArr)) {
            return;
        }
        throw new UnsupportedOperationException("target does not implement correct ResultLauncher implementation. TARGET: " + obj.getClass().getCanonicalName() + " for PERMISSION:" + strArr[0]);
    }

    private static final boolean j(Activity activity, String str) {
        return androidx.core.app.a.j(activity, str);
    }

    private static final boolean k(Fragment fragment, String str) {
        return fragment.shouldShowRequestPermissionRationale(str);
    }
}
