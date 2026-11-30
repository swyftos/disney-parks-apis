package wo;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.support.dialog.h;
import j70.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qm.j;

/* JADX INFO: renamed from: q80.z, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a?\u0010\u000f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\r\"\u00020\u0002H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a?\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\r\"\u00020\u0002H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a'\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\r2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00040\u0015¢\u0006\u0004\b\u0018\u0010\u0019\u001a!\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00040\u0015¢\u0006\u0004\b\u001b\u0010\u001c\u001aG\u0010$\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\r2\u0006\u0010\u001e\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b$\u0010%\u001aM\u00100\u001a\u00020#2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\b\b\u0001\u0010*\u001a\u00020\t2\u0006\u0010,\u001a\u00020+2\b\b\u0003\u0010-\u001a\u00020\t2\b\b\u0003\u0010.\u001a\u00020\t2\b\b\u0002\u0010/\u001a\u00020\t¢\u0006\u0004\b0\u00101\u001aK\u00102\u001a\u00020#2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020\u00162\b\b\u0002\u0010.\u001a\u00020\u00162\b\b\u0002\u0010/\u001a\u00020\t¢\u0006\u0004\b2\u00103\u001a'\u00104\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&2\u000e\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\rH\u0002¢\u0006\u0004\b4\u00105\u001a)\u00106\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\r\"\u00020\u0002H\u0002¢\u0006\u0004\b6\u00107¨\u00068"}, d2 = {"Lwo/h;", "target", "Lwo/f;", "permission", "", "j", "(Lwo/h;Lwo/f;)Z", "Landroid/app/Activity;", "activity", "", "requestCode", "Lq80/s;", "permissionsListener", "", "permissionsRequested", "h", "(Landroid/app/Activity;ILq80/s;[Lwo/f;)Z", "Landroidx/fragment/app/Fragment;", "fragment", "i", "(Landroidx/fragment/app/Fragment;ILq80/s;[Lwo/f;)Z", "", "", "isGranted", "x", "(Ljava/util/Map;)[Ljava/lang/String;", "", "y", "(Ljava/util/Map;)[I", "permissions", "grantedResults", "Lq80/r;", "permissionsDialogs", "Lqm/j;", "analyticsHelper", "", "l", "(Landroidx/fragment/app/Fragment;[Ljava/lang/String;[ILq80/r;Lqm/j;Lq80/s;)V", "Landroid/content/Context;", "context", "Lq80/p;", "permissionsDialogConfig", "positiveButtonText", "Lq80/q;", "permissionsDialogActions", "negativeButtonText", "neutralButtonText", "style", "n", "(Landroid/content/Context;Lq80/p;ILq80/q;III)V", "o", "(Landroid/content/Context;Lq80/p;Ljava/lang/String;Lq80/q;Ljava/lang/String;Ljava/lang/String;I)V", "g", "(Landroid/content/Context;[Lwo/f;)Z", "k", "([Lwo/f;)[Lwo/f;", "disney-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPermissionsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionsManager.kt\ncom/disney/wdpro/support/permissions/PermissionsManagerKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,318:1\n126#2:319\n153#2,3:320\n1869#3,2:323\n37#4,2:325\n*S KotlinDebug\n*F\n+ 1 PermissionsManager.kt\ncom/disney/wdpro/support/permissions/PermissionsManagerKt\n*L\n92#1:319\n92#1:320,3\n106#1:323,2\n231#1:325,2\n*E\n"})
public final class C0144z {
    private static final boolean g(Context context, f[] fVarArr) {
        for (f fVar : fVarArr) {
            if (!g.c(context, fVar)) {
                return false;
            }
        }
        return true;
    }

    @Deprecated(message = "this method is no longer maintained. Please use {@link checkOrRequestPermission} instead")
    public static final boolean h(Activity activity, int i, s sVar, f... fVarArr) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fVarArr, "permissionsRequested");
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        if (!g(applicationContext, fVarArr)) {
            f[] fVarArrK = k((f[]) Arrays.copyOf(fVarArr, fVarArr.length));
            g.g(activity, i, (f[]) Arrays.copyOf(fVarArrK, fVarArrK.length));
            return false;
        }
        for (f fVar : fVarArr) {
            if (sVar != null) {
                sVar.granted(fVar);
            }
        }
        return true;
    }

    @Deprecated(message = "this method is no longer maintained. Please use {@link checkOrRequestPermission} instead")
    public static final boolean i(Fragment fragment, int i, s sVar, f... fVarArr) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(fVarArr, "permissionsRequested");
        Context context = fragment.getContext();
        if (context != null) {
            if (g(context, fVarArr)) {
                for (f fVar : fVarArr) {
                    if (sVar != null) {
                        sVar.granted(fVar);
                    }
                }
                return true;
            }
            f[] fVarArrK = k((f[]) Arrays.copyOf(fVarArr, fVarArr.length));
            g.h(fragment, i, (f[]) Arrays.copyOf(fVarArrK, fVarArrK.length));
        }
        return false;
    }

    public static final boolean j(h hVar, f fVar) {
        Intrinsics.checkNotNullParameter(hVar, "target");
        Intrinsics.checkNotNullParameter(fVar, "permission");
        if (g.c(hVar.asContext(), fVar)) {
            return true;
        }
        f[] fVarArrK = k(fVar);
        g.i(hVar, (f[]) Arrays.copyOf(fVarArrK, fVarArrK.length));
        return false;
    }

    private static final f[] k(f... fVarArr) {
        List mutableList = ArraysKt.toMutableList(fVarArr);
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            if (((f) it.next()) == f.LOCATION) {
                int i = Build.VERSION.SDK_INT;
                if (i <= 29) {
                    f fVar = f.BACKGROUND_LOCATION;
                    if (!mutableList.contains(fVar)) {
                        mutableList.add(fVar);
                    }
                }
                if (i > 30) {
                    f fVar2 = f.LOCATION_COURSE;
                    if (!mutableList.contains(fVar2)) {
                        mutableList.add(fVar2);
                    }
                }
            }
        }
        return (f[]) mutableList.toArray(new f[0]);
    }

    public static final void l(Fragment fragment, String[] strArr, int[] iArr, r rVar, j jVar, s sVar) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        Intrinsics.checkNotNullParameter(iArr, "grantedResults");
        Intrinsics.checkNotNullParameter(rVar, "permissionsDialogs");
        Intrinsics.checkNotNullParameter(jVar, "analyticsHelper");
        g.d(fragment, strArr, iArr, jVar, new b0(sVar, fragment.getContext(), rVar));
    }

    public static /* synthetic */ void m(Fragment fragment, String[] strArr, int[] iArr, r rVar, j jVar, s sVar, int i, Object obj) {
        if ((i & 32) != 0) {
            sVar = null;
        }
        l(fragment, strArr, iArr, rVar, jVar, sVar);
    }

    public static final void n(Context context, PermissionDialogConfig permissionDialogConfig, int i, final q qVar, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissionDialogConfig, "permissionsDialogConfig");
        Intrinsics.checkNotNullParameter(qVar, "permissionsDialogActions");
        h.a aVar = new h.a(context, i4);
        aVar.e(false).f(permissionDialogConfig.getMessage()).j(context.getString(i), new DialogInterface.OnClickListener() { // from class: q80.w
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i5) {
                C0144z.r(qVar, dialogInterface, i5);
            }
        });
        String title = permissionDialogConfig.getTitle();
        if (title != null) {
            aVar.k(title);
        }
        if (i2 != -1) {
            aVar.g(context.getString(i2), new DialogInterface.OnClickListener() { // from class: q80.x
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i5) {
                    C0144z.s(qVar, dialogInterface, i5);
                }
            });
        }
        if (i3 != -1) {
            aVar.h(context.getString(i3), new DialogInterface.OnClickListener() { // from class: q80.y
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i5) {
                    C0144z.t(qVar, dialogInterface, i5);
                }
            });
        }
        aVar.l();
    }

    public static final void o(Context context, PermissionDialogConfig permissionDialogConfig, String str, final q qVar, String str2, String str3, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissionDialogConfig, "permissionsDialogConfig");
        Intrinsics.checkNotNullParameter(str, "positiveButtonText");
        Intrinsics.checkNotNullParameter(qVar, "permissionsDialogActions");
        Intrinsics.checkNotNullParameter(str2, "negativeButtonText");
        Intrinsics.checkNotNullParameter(str3, "neutralButtonText");
        h.a aVar = new h.a(context, i);
        aVar.e(false).f(permissionDialogConfig.getMessage()).j(str, new DialogInterface.OnClickListener() { // from class: q80.t
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                C0144z.u(qVar, dialogInterface, i2);
            }
        });
        String title = permissionDialogConfig.getTitle();
        if (title != null) {
            aVar.k(title);
        }
        if (!Intrinsics.areEqual(str2, "")) {
            aVar.g(str2, new DialogInterface.OnClickListener() { // from class: q80.u
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    C0144z.v(qVar, dialogInterface, i2);
                }
            });
        }
        if (!Intrinsics.areEqual(str3, "")) {
            aVar.h(str3, new DialogInterface.OnClickListener() { // from class: q80.v
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    C0144z.w(qVar, dialogInterface, i2);
                }
            });
        }
        aVar.l();
    }

    public static /* synthetic */ void p(Context context, PermissionDialogConfig permissionDialogConfig, int i, q qVar, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 16) != 0) {
            i2 = -1;
        }
        if ((i5 & 32) != 0) {
            i3 = -1;
        }
        if ((i5 & 64) != 0) {
            i4 = m.PermissionDeniedDialogStyle;
        }
        n(context, permissionDialogConfig, i, qVar, i2, i3, i4);
    }

    public static /* synthetic */ void q(Context context, PermissionDialogConfig permissionDialogConfig, String str, q qVar, String str2, String str3, int i, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            str2 = "";
        }
        if ((i2 & 32) != 0) {
            str3 = "";
        }
        if ((i2 & 64) != 0) {
            i = m.PermissionDeniedDialogStyle;
        }
        o(context, permissionDialogConfig, str, qVar, str2, str3, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(q qVar, DialogInterface dialogInterface, int i) {
        qVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(q qVar, DialogInterface dialogInterface, int i) {
        qVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(q qVar, DialogInterface dialogInterface, int i) {
        qVar.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(q qVar, DialogInterface dialogInterface, int i) {
        qVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(q qVar, DialogInterface dialogInterface, int i) {
        qVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(q qVar, DialogInterface dialogInterface, int i) {
        qVar.c();
    }

    public static final String[] x(Map<String, Boolean> map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        int size = map.entrySet().size();
        String[] strArr = new String[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            strArr[i2] = "";
        }
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<String, Boolean>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            strArr[i] = it.next().getKey();
            arrayList.add(Unit.INSTANCE);
            i++;
        }
        return strArr;
    }

    public static final int[] y(Map<String, Boolean> map) {
        int i;
        Intrinsics.checkNotNullParameter(map, "isGranted");
        int[] iArr = new int[map.entrySet().size()];
        Iterator<T> it = map.entrySet().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                i = i2 + 1;
                iArr[i2] = 0;
            } else {
                i = i2 + 1;
                iArr[i2] = -1;
            }
            i2 = i;
        }
        return iArr;
    }
}
