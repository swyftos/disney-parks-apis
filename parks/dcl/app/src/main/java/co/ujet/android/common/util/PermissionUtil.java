package co.ujet.android.common.util;

import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/common/util/PermissionUtil;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nPermissionUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionUtil.kt\nco/ujet/android/common/util/PermissionUtil\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,118:1\n12350#2,2:119\n37#3,2:121\n37#3,2:123\n1734#4,3:125\n*S KotlinDebug\n*F\n+ 1 PermissionUtil.kt\nco/ujet/android/common/util/PermissionUtil\n*L\n21#1:119,2\n105#1:121,2\n109#1:123,2\n113#1:125,3\n*E\n"})
public final class PermissionUtil {
    public static final boolean a(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return a(context, CollectionsKt.listOf("android.permission.CAMERA"));
    }

    public static final boolean b(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return a(context, CollectionsKt.listOf((Object[]) new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}));
    }

    public static final boolean a(Context context) {
        List listListOf = Build.VERSION.SDK_INT >= 31 ? CollectionsKt.listOf((Object[]) new String[]{"android.permission.RECORD_AUDIO", "android.permission.BLUETOOTH_CONNECT"}) : CollectionsKt.listOf("android.permission.RECORD_AUDIO");
        if (context == null) {
            return false;
        }
        return a(context, listListOf);
    }

    public static final boolean b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 33) {
            return a(context, CollectionsKt.listOf("android.permission.POST_NOTIFICATIONS"));
        }
        return true;
    }

    public static boolean a(Context context, List list) {
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (ContextCompat.checkSelfPermission(context, (String) it.next()) != 0) {
                return false;
            }
        }
        return true;
    }

    public static final void b(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        fragment.requestPermissions((String[]) CollectionsKt.listOf((Object[]) new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA"}).toArray(new String[0]), 4);
    }

    public static final void a(Fragment fragment, int i) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        fragment.requestPermissions((String[]) (Build.VERSION.SDK_INT >= 31 ? CollectionsKt.listOf((Object[]) new String[]{"android.permission.RECORD_AUDIO", "android.permission.BLUETOOTH_CONNECT"}) : CollectionsKt.listOf("android.permission.RECORD_AUDIO")).toArray(new String[0]), i);
    }

    public static final void a(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        fragment.requestPermissions((String[]) CollectionsKt.listOf("android.permission.CAMERA").toArray(new String[0]), 3);
    }
}
