package com.google.android.play.core.assetpacks;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class a4 implements wa0.a {
    private static final xa0.h0 l = new xa0.h0("AssetPackManager");
    private final n0 a;
    private final h0 b;
    private final xa0.e c;
    private final h2 d;
    private final q1 e;
    private final a1 f;
    private final c3 g;
    private final Handler h = new Handler(Looper.getMainLooper());
    private boolean i;
    private final xa0.r j;
    private final xa0.r k;

    a4(n0 n0Var, xa0.r rVar, h0 h0Var, xa0.e eVar, h2 h2Var, q1 q1Var, a1 a1Var, xa0.r rVar2, c3 c3Var) {
        this.a = n0Var;
        this.j = rVar;
        this.b = h0Var;
        this.c = eVar;
        this.d = h2Var;
        this.e = q1Var;
        this.f = a1Var;
        this.k = rVar2;
        this.g = c3Var;
    }

    private final void p() {
        ((Executor) this.k.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.y3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.n();
            }
        });
    }

    @Override // wa0.a
    public final Task<Integer> a(Activity activity) {
        if (activity == null) {
            return Tasks.forException(new a(-3));
        }
        if (this.f.a() == null) {
            return Tasks.forException(new a(-12));
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", this.f.a());
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        intent.putExtra("result_receiver", new k(this, this.h, taskCompletionSource));
        activity.startActivity(intent);
        return taskCompletionSource.getTask();
    }

    @Override // wa0.a
    public final Task<d> b(List<String> list) {
        Map mapH = this.a.H();
        ArrayList arrayList = new ArrayList(list);
        if (!arrayList.isEmpty()) {
            return ((j4) this.j.a()).e(arrayList, mapH);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("session_id", 0);
        bundle.putInt("error_code", 0);
        for (String str : list) {
            bundle.putInt(ya0.b.a("status", str), 4);
            bundle.putInt(ya0.b.a("error_code", str), 0);
            bundle.putLong(ya0.b.a("total_bytes_to_download", str), 0L);
            bundle.putLong(ya0.b.a("bytes_downloaded", str), 0L);
        }
        bundle.putStringArrayList("pack_names", new ArrayList<>(list));
        bundle.putLong("total_bytes_to_download", 0L);
        bundle.putLong("bytes_downloaded", 0L);
        return Tasks.forResult(d.a(bundle, this.e, this.g, l0.a));
    }

    @Override // wa0.a
    public final b c(String str) {
        if (!this.i) {
            ((Executor) this.k.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.z3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.k();
                }
            });
            this.i = true;
        }
        if (this.a.g(str)) {
            try {
                return this.a.t(str);
            } catch (IOException unused) {
                return null;
            }
        }
        if (this.c.a().contains(str)) {
            return b.a();
        }
        return null;
    }

    @Override // wa0.a
    public final Task<Void> d(final String str) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((Executor) this.k.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.b3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.l(str, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    @Override // wa0.a
    public final Task<d> e(List<String> list) {
        return ((j4) this.j.a()).h(list, new v3(this), this.a.H());
    }

    @Override // wa0.a
    public final void f(wa0.b bVar) {
        this.b.e(bVar);
    }

    @Override // wa0.a
    public final synchronized void g(wa0.b bVar) {
        boolean zG = this.b.g();
        this.b.c(bVar);
        if (zG) {
            return;
        }
        p();
    }

    @Override // wa0.a
    public final d h(List<String> list) {
        Map mapF = this.d.f(list);
        HashMap map = new HashMap();
        for (String str : list) {
            Integer num = (Integer) mapF.get(str);
            map.put(str, AssetPackState.a(str, num == null ? 0 : num.intValue(), 0, 0L, 0L, 0.0d, 0, "", ""));
        }
        ((j4) this.j.a()).g(list);
        return new t0(0L, map);
    }

    final int i(int i, String str) {
        if (!this.a.g(str) && i == 4) {
            return 8;
        }
        if (!this.a.g(str) || i == 4) {
            return i;
        }
        return 4;
    }

    final /* synthetic */ void k() {
        this.a.L();
        this.a.J();
        this.a.K();
    }

    final /* synthetic */ void l(String str, TaskCompletionSource taskCompletionSource) {
        if (!this.a.d(str)) {
            taskCompletionSource.setException(new IOException(String.format("Failed to remove pack %s.", str)));
        } else {
            taskCompletionSource.setResult((Object) null);
            ((j4) this.j.a()).b(str);
        }
    }

    final /* synthetic */ void n() {
        Task taskF = ((j4) this.j.a()).f(this.a.H());
        Executor executor = (Executor) this.k.a();
        final n0 n0Var = this.a;
        n0Var.getClass();
        taskF.addOnSuccessListener(executor, new OnSuccessListener() { // from class: com.google.android.play.core.assetpacks.w3
            public final void onSuccess(Object obj) {
                n0Var.c((List) obj);
            }
        }).addOnFailureListener((Executor) this.k.a(), new OnFailureListener() { // from class: com.google.android.play.core.assetpacks.x3
            public final void onFailure(Exception exc) {
                a4.l.e(String.format("Could not sync active asset packs. %s", exc), new Object[0]);
            }
        });
    }

    final void o(boolean z) {
        boolean zG = this.b.g();
        this.b.d(z);
        if (!z || zG) {
            return;
        }
        p();
    }
}
