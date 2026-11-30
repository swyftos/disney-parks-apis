package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class b0 implements j4 {
    private static final xa0.h0 g = new xa0.h0("AssetPackServiceImpl");
    private static final Intent h = new Intent("com.google.android.play.core.assetmoduleservice.BIND_ASSET_MODULE_SERVICE").setPackage("com.android.vending");
    private final String a;
    private final q1 b;
    private final c3 c;
    private xa0.s0 d;
    private xa0.s0 e;
    private final AtomicBoolean f = new AtomicBoolean();

    b0(Context context, q1 q1Var, c3 c3Var) {
        this.a = context.getPackageName();
        this.b = q1Var;
        this.c = c3Var;
        if (xa0.j.b(context)) {
            Context contextA = xa0.h.a(context);
            xa0.h0 h0Var = g;
            Intent intent = h;
            wa0.n nVar = wa0.n.a;
            this.d = new xa0.s0(contextA, h0Var, "AssetPackService", intent, nVar, null);
            this.e = new xa0.s0(xa0.h.a(context), h0Var, "AssetPackService-keepAlive", intent, nVar, null);
        }
        g.a("AssetPackService initiated.", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle C(int i, String str) {
        Bundle bundleK = k(i);
        bundleK.putString("module_name", str);
        return bundleK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle j() {
        Bundle bundle = new Bundle();
        bundle.putInt("playcore_version_code", 11004);
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(0);
        arrayList.add(1);
        bundle.putIntegerArrayList("supported_compression_formats", arrayList);
        ArrayList<Integer> arrayList2 = new ArrayList<>();
        arrayList2.add(1);
        arrayList2.add(2);
        bundle.putIntegerArrayList("supported_patch_formats", arrayList2);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle k(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("session_id", i);
        return bundle;
    }

    private static Task l() {
        g.b("onError(%d)", -11);
        return Tasks.forException(new a(-11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(int i, String str, int i2) {
        if (this.d == null) {
            throw new m1("The Play Store app is not installed or is an unofficial version.", i);
        }
        g.d("notifyModuleCompleted", new Object[0]);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d.s(new m(this, taskCompletionSource, i, str, taskCompletionSource, i2), taskCompletionSource);
    }

    static /* bridge */ /* synthetic */ Bundle n(int i, String str, String str2, int i2) {
        Bundle bundleC = C(i, str);
        bundleC.putString("slice_id", str2);
        bundleC.putInt("chunk_number", i2);
        return bundleC;
    }

    static /* bridge */ /* synthetic */ Bundle q(Map map) {
        Bundle bundleJ = j();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (Map.Entry entry : map.entrySet()) {
            Bundle bundle = new Bundle();
            bundle.putString("installed_asset_module_name", (String) entry.getKey());
            bundle.putLong("installed_asset_module_version", ((Long) entry.getValue()).longValue());
            arrayList.add(bundle);
        }
        bundleJ.putParcelableArrayList("installed_asset_module", arrayList);
        return bundleJ;
    }

    static /* bridge */ /* synthetic */ ArrayList y(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("module_name", str);
            arrayList.add(bundle);
        }
        return arrayList;
    }

    static /* bridge */ /* synthetic */ List z(b0 b0Var, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AssetPackState next = d.a((Bundle) it.next(), b0Var.b, b0Var.c, l0.a).b().values().iterator().next();
            if (next == null) {
                g.b("onGetSessionStates: Bundle contained no pack.", new Object[0]);
            }
            if (m0.a(next.h())) {
                arrayList.add(next.g());
            }
        }
        return arrayList;
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final void a(int i) {
        if (this.d == null) {
            throw new m1("The Play Store app is not installed or is an unofficial version.", i);
        }
        g.d("notifySessionFailed", new Object[0]);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d.s(new n(this, taskCompletionSource, i, taskCompletionSource), taskCompletionSource);
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final void b(String str) {
        if (this.d == null) {
            return;
        }
        g.d("removePack(%s)", str);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d.s(new f(this, taskCompletionSource, str, taskCompletionSource), taskCompletionSource);
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final void c(int i, String str) {
        m(i, str, 10);
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final Task d(int i, String str, String str2, int i2) {
        if (this.d == null) {
            return l();
        }
        g.d("getChunkFileDescriptor(%s, %s, %d, session=%d)", str, str2, Integer.valueOf(i2), Integer.valueOf(i));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d.s(new o(this, taskCompletionSource, i, str, str2, i2, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final Task e(List list, Map map) {
        if (this.d == null) {
            return l();
        }
        g.d("startDownload(%s)", list);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d.s(new g(this, taskCompletionSource, list, map, taskCompletionSource), taskCompletionSource);
        taskCompletionSource.getTask().addOnSuccessListener(new OnSuccessListener() { // from class: com.google.android.play.core.assetpacks.e
            public final void onSuccess(Object obj) {
                this.a.f();
            }
        });
        return taskCompletionSource.getTask();
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final Task f(Map map) {
        if (this.d == null) {
            return l();
        }
        g.d("syncPacks", new Object[0]);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d.s(new i(this, taskCompletionSource, map, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final void g(List list) {
        if (this.d == null) {
            return;
        }
        g.d("cancelDownloads(%s)", list);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d.s(new h(this, taskCompletionSource, list, taskCompletionSource), taskCompletionSource);
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final Task h(List list, k0 k0Var, Map map) {
        if (this.d == null) {
            return l();
        }
        g.d("getPackStates(%s)", list);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d.s(new j(this, taskCompletionSource, list, map, taskCompletionSource, k0Var), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final void i(int i, String str, String str2, int i2) {
        if (this.d == null) {
            throw new m1("The Play Store app is not installed or is an unofficial version.", i);
        }
        g.d("notifyChunkTransferred", new Object[0]);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.d.s(new l(this, taskCompletionSource, i, str, str2, i2, taskCompletionSource), taskCompletionSource);
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final synchronized void f() {
        if (this.e == null) {
            g.e("Keep alive connection manager is not initialized.", new Object[0]);
            return;
        }
        xa0.h0 h0Var = g;
        h0Var.d("keepAlive", new Object[0]);
        if (!this.f.compareAndSet(false, true)) {
            h0Var.d("Service is already kept alive.", new Object[0]);
        } else {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.e.s(new p(this, taskCompletionSource, taskCompletionSource), taskCompletionSource);
        }
    }
}
