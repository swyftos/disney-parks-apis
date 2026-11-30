package jm;

import android.app.Activity;
import android.content.Context;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.dash.dao.p0;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\"\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a)\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0002\"\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0002\"\u00020\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a3\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0002\"\u00020\bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a?\u0010\u001d\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001e\u001a?\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001f\u0010 \u001a\u001d\u0010$\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\b¢\u0006\u0004\b$\u0010%\u001a\u001d\u0010&\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010#\u001a\u00020\b¢\u0006\u0004\b&\u0010'\u001a\u001d\u0010(\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\b¢\u0006\u0004\b(\u0010)\u001a\u001d\u0010*\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\b¢\u0006\u0004\b*\u0010)\u001aO\u0010+\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b+\u0010,\u001a\u001f\u0010-\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u0003H\u0002¢\u0006\u0004\b-\u0010.\u001a\u001f\u0010/\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u0003H\u0002¢\u0006\u0004\b/\u00100\"\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u0003018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103\"\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u0003018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00103¨\u00065"}, d2 = {"", "target", "", "", p0.DOC_PERMISSIONS_ID, "", "a", "(Ljava/lang/Object;[Ljava/lang/String;)Z", "Ljm/f;", "", "l", "(Ljava/lang/Object;[Ljm/f;)V", "Landroid/app/Activity;", "activity", "", "requestCode", "j", "(Landroid/app/Activity;I[Ljm/f;)V", "Landroidx/fragment/app/Fragment;", "fragment", "k", "(Landroidx/fragment/app/Fragment;I[Ljm/f;)V", "processedPermissions", "", "grantedResults", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Ljm/d;", "permissionActions", "f", "(Landroid/app/Activity;[Ljava/lang/String;[ILcom/disney/wdpro/analytics/k;Ljm/d;)V", "g", "(Landroidx/fragment/app/Fragment;[Ljava/lang/String;[ILcom/disney/wdpro/analytics/k;Ljm/d;)V", "Landroid/content/Context;", "context", "permission", "e", "(Landroid/content/Context;Ljm/f;)Z", "c", "(Landroid/app/Activity;Ljm/f;)Z", "d", "(Landroidx/fragment/app/Fragment;Ljm/f;)Z", "b", "h", "([Ljava/lang/String;[ILjm/d;Lcom/disney/wdpro/analytics/k;Landroidx/fragment/app/Fragment;Landroid/app/Activity;)V", "m", "(Landroid/app/Activity;Ljava/lang/String;)Z", "n", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)Z", "", "LOCATION_SET", "Ljava/util/Set;", "BLUETOOTH_SET", "android-ref-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "PermissionsHelper")
@SourceDebugExtension({"SMAP\nPermissionsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionsHelper.kt\ncom/disney/wdpro/commons/permissions/PermissionsHelper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,335:1\n11561#2:336\n11896#2,3:337\n11561#2:342\n11896#2,3:343\n11561#2:348\n11896#2,3:349\n37#3,2:340\n37#3,2:346\n37#3,2:352\n*S KotlinDebug\n*F\n+ 1 PermissionsHelper.kt\ncom/disney/wdpro/commons/permissions/PermissionsHelper\n*L\n127#1:336\n127#1:337,3\n141#1:342\n141#1:343,3\n156#1:348\n156#1:349,3\n127#1:340,2\n141#1:346,2\n156#1:352,2\n*E\n"})
public final class g {

    @NotNull
    private static final Set<String> LOCATION_SET = SetsKt.setOf(new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"});

    @NotNull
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
            aVar.E().a(strArr);
            return true;
        }
        if (Intrinsics.areEqual(str, "android.permission.CAMERA")) {
            e eVar = obj instanceof e ? (e) obj : null;
            if (eVar == null) {
                return false;
            }
            eVar.getPermissionLauncher().a(strArr);
            return true;
        }
        if (Intrinsics.areEqual(str, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            e eVar2 = obj instanceof e ? (e) obj : null;
            if (eVar2 == null) {
                return false;
            }
            eVar2.getPermissionLauncher().a(strArr);
            return true;
        }
        if (Intrinsics.areEqual(str, "android.permission.RECORD_AUDIO")) {
            e eVar3 = obj instanceof e ? (e) obj : null;
            if (eVar3 == null) {
                return false;
            }
            eVar3.getPermissionLauncher().a(strArr);
            return true;
        }
        if (!Intrinsics.areEqual(str, "android.permission.POST_NOTIFICATIONS")) {
            throw new UnsupportedOperationException("Permission not handled: " + str);
        }
        c cVar = obj instanceof c ? (c) obj : null;
        if (cVar == null) {
            return false;
        }
        cVar.D().a(str);
        return true;
    }

    public static final boolean b(@NotNull Fragment fragment, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(fVar, "permission");
        Context context = fragment.getContext();
        Intrinsics.checkNotNull(context);
        return !e(context, fVar) && n(fragment, fVar.getPermissionName());
    }

    public static final boolean c(@NotNull Activity activity, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fVar, "permission");
        return (e(activity, fVar) || m(activity, fVar.getPermissionName())) ? false : true;
    }

    public static final boolean d(@NotNull Fragment fragment, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(fVar, "permission");
        Context context = fragment.getContext();
        Intrinsics.checkNotNull(context);
        return (e(context, fVar) || n(fragment, fVar.getPermissionName())) ? false : true;
    }

    public static final boolean e(@NotNull Context context, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fVar, "permission");
        return androidx.core.content.a.checkSelfPermission(context, fVar.getPermissionName()) == 0;
    }

    public static final void f(@NotNull Activity activity, @NotNull String[] strArr, @NotNull int[] iArr, @NotNull k kVar, @Nullable d dVar) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(strArr, "processedPermissions");
        Intrinsics.checkNotNullParameter(iArr, "grantedResults");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        i(strArr, iArr, dVar, kVar, null, activity, 16, null);
    }

    public static final void g(@NotNull Fragment fragment, @NotNull String[] strArr, @NotNull int[] iArr, @NotNull k kVar, @Nullable d dVar) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(strArr, p0.DOC_PERMISSIONS_ID);
        Intrinsics.checkNotNullParameter(iArr, "grantedResults");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        i(strArr, iArr, dVar, kVar, fragment, null, 32, null);
    }

    private static final void h(String[] strArr, int[] iArr, d dVar, k kVar, Fragment fragment, Activity activity) {
        boolean zM;
        String str;
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            f fVarA = f.INSTANCE.a(strArr[i]);
            if (fVarA != null) {
                if (fragment != null) {
                    zM = n(fragment, fVarA.getPermissionName());
                } else {
                    Intrinsics.checkNotNull(activity);
                    zM = m(activity, fVarA.getPermissionName());
                }
                int i2 = iArr[i];
                if (i2 == -1 && !zM) {
                    if (dVar != null) {
                        dVar.deniedPermanently(fVarA);
                    }
                    str = "Permissions_denied_permanently";
                } else if (i2 == -1 && zM) {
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
                    kVar.e(str, new Map.Entry[]{q1.m(AnalyticsContextData.LINK_CATEGORY, "Global"), q1.m("Permission.type", fVarA.getAnalyticsName())});
                }
            }
        }
    }

    static /* synthetic */ void i(String[] strArr, int[] iArr, d dVar, k kVar, Fragment fragment, Activity activity, int i, Object obj) {
        if ((i & 16) != 0) {
            fragment = null;
        }
        if ((i & 32) != 0) {
            activity = null;
        }
        h(strArr, iArr, dVar, kVar, fragment, activity);
    }

    @Deprecated(message = "this method is no longer maintained. Please use {@link requestPermission} instead")
    public static final void j(@NotNull Activity activity, int i, @NotNull f... fVarArr) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fVarArr, p0.DOC_PERMISSIONS_ID);
        ArrayList arrayList = new ArrayList(fVarArr.length);
        for (f fVar : fVarArr) {
            arrayList.add(fVar.getPermissionName());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        if (a(activity, strArr)) {
            return;
        }
        ActivityCompat.requestPermissions(activity, strArr, i);
    }

    @Deprecated(message = "this method is no longer maintained. Please use {@link requestPermission} instead")
    public static final void k(@NotNull Fragment fragment, int i, @NotNull f... fVarArr) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(fVarArr, p0.DOC_PERMISSIONS_ID);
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

    public static final void l(@NotNull Object obj, @NotNull f... fVarArr) throws UnsupportedOperationException {
        Intrinsics.checkNotNullParameter(obj, "target");
        Intrinsics.checkNotNullParameter(fVarArr, p0.DOC_PERMISSIONS_ID);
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

    private static final boolean m(Activity activity, String str) {
        return ActivityCompat.shouldShowRequestPermissionRationale(activity, str);
    }

    private static final boolean n(Fragment fragment, String str) {
        return fragment.shouldShowRequestPermissionRationale(str);
    }
}
