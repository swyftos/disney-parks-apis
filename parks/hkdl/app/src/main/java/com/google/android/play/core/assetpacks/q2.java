package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FilenameFilter;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class q2 implements j4 {
    private static final xa0.h0 i = new xa0.h0("FakeAssetPackService");
    private static final AtomicInteger j = new AtomicInteger(1);
    private final String a;
    private final h0 b;
    private final q1 c;
    private final Context d;
    private final e3 e;
    private final c3 f;
    private final Handler g = new Handler(Looper.getMainLooper());
    private final xa0.r h;

    q2(File file, h0 h0Var, q1 q1Var, Context context, e3 e3Var, xa0.r rVar, c3 c3Var) {
        this.a = file.getAbsolutePath();
        this.b = h0Var;
        this.c = q1Var;
        this.d = context;
        this.e = e3Var;
        this.h = rVar;
        this.f = c3Var;
    }

    static long j(int i2, long j2) {
        if (i2 == 2) {
            return j2 / 2;
        }
        if (i2 == 3 || i2 == 4) {
            return j2;
        }
        return 0L;
    }

    private final Bundle o(int i2, String str, int i3) throws za0.a {
        Bundle bundle = new Bundle();
        bundle.putInt("app_version_code", this.e.a());
        bundle.putInt("session_id", i2);
        File[] fileArrR = r(str);
        ArrayList<String> arrayList = new ArrayList<>();
        long length = 0;
        for (File file : fileArrR) {
            length += file.length();
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            arrayList2.add(i3 == 3 ? new Intent().setData(Uri.EMPTY) : null);
            String strA = xa0.l.a(file);
            bundle.putParcelableArrayList(ya0.b.b("chunk_intents", str, strA), arrayList2);
            bundle.putString(ya0.b.b("uncompressed_hash_sha256", str, strA), q(file));
            bundle.putLong(ya0.b.b("uncompressed_size", str, strA), file.length());
            arrayList.add(strA);
        }
        bundle.putStringArrayList(ya0.b.a("slice_ids", str), arrayList);
        bundle.putLong(ya0.b.a("pack_version", str), this.e.a());
        bundle.putInt(ya0.b.a("status", str), i3);
        bundle.putInt(ya0.b.a("error_code", str), 0);
        bundle.putLong(ya0.b.a("bytes_downloaded", str), j(i3, length));
        bundle.putLong(ya0.b.a("total_bytes_to_download", str), length);
        bundle.putStringArrayList("pack_names", new ArrayList<>(Arrays.asList(str)));
        bundle.putLong("bytes_downloaded", j(i3, length));
        bundle.putLong("total_bytes_to_download", length);
        final Intent intentPutExtra = new Intent("com.google.android.play.core.assetpacks.receiver.ACTION_SESSION_UPDATE").putExtra("com.google.android.play.core.assetpacks.receiver.EXTRA_SESSION_STATE", bundle);
        this.g.post(new Runnable() { // from class: com.google.android.play.core.assetpacks.o2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.k(intentPutExtra);
            }
        });
        return bundle;
    }

    private final AssetPackState p(String str, int i2) throws za0.a {
        long length = 0;
        for (File file : r(str)) {
            length += file.length();
        }
        return AssetPackState.a(str, i2, 0, j(i2, length), length, this.c.a(str), 1, String.valueOf(this.e.a()), this.f.a(str));
    }

    private static String q(File file) throws za0.a {
        try {
            return s2.a(Arrays.asList(file));
        } catch (IOException e) {
            throw new za0.a(String.format("Could not digest file: %s.", file), e);
        } catch (NoSuchAlgorithmException e2) {
            throw new za0.a("SHA256 algorithm not supported.", e2);
        }
    }

    private final File[] r(final String str) throws za0.a {
        File file = new File(this.a);
        if (!file.isDirectory()) {
            throw new za0.a(String.format("Local testing directory '%s' not found.", file));
        }
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: wa0.f
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str2) {
                return str2.startsWith(String.valueOf(str).concat("-")) && str2.endsWith(".apk");
            }
        });
        if (fileArrListFiles == null) {
            throw new za0.a(String.format("Failed fetching APKs for pack '%s'.", str));
        }
        if (fileArrListFiles.length == 0) {
            throw new za0.a(String.format("No APKs available for pack '%s'.", str));
        }
        for (File file2 : fileArrListFiles) {
            if (xa0.l.a(file2).equals(str)) {
                return fileArrListFiles;
            }
        }
        throw new za0.a(String.format("No main slice available for pack '%s'.", str));
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final void a(int i2) {
        i.d("notifySessionFailed", new Object[0]);
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final void b(String str) {
        i.d("removePack(%s)", str);
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final void c(final int i2, final String str) {
        i.d("notifyModuleCompleted", new Object[0]);
        ((Executor) this.h.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.p2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.m(i2, str);
            }
        });
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final Task d(int i2, String str, String str2, int i3) {
        i.d("getChunkFileDescriptor(session=%d, %s, %s, %d)", Integer.valueOf(i2), str, str2, Integer.valueOf(i3));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        try {
            for (File file : r(str)) {
                if (xa0.l.a(file).equals(str2)) {
                    taskCompletionSource.setResult(ParcelFileDescriptor.open(file, 268435456));
                    return taskCompletionSource.getTask();
                }
            }
            throw new za0.a(String.format("Local testing slice for '%s' not found.", str2));
        } catch (FileNotFoundException e) {
            i.e("getChunkFileDescriptor failed", e);
            taskCompletionSource.setException(new za0.a("Asset Slice file not found.", e));
        } catch (za0.a e2) {
            i.e("getChunkFileDescriptor failed", e2);
            taskCompletionSource.setException(e2);
        }
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final Task e(final List list, Map map) {
        i.d("startDownload(%s)", list);
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((Executor) this.h.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.m2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.n(list, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final Task f(Map map) {
        i.d("syncPacks()", new Object[0]);
        return Tasks.forResult(new ArrayList());
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final void g(List list) {
        i.d("cancelDownload(%s)", list);
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final Task h(final List list, final k0 k0Var, Map map) {
        i.d("getPackStates(%s)", list);
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((Executor) this.h.a()).execute(new Runnable() { // from class: com.google.android.play.core.assetpacks.n2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.l(list, k0Var, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final void i(int i2, String str, String str2, int i3) {
        i.d("notifyChunkTransferred", new Object[0]);
    }

    final /* synthetic */ void k(Intent intent) {
        this.b.b(this.d, intent);
    }

    final /* synthetic */ void l(List list, k0 k0Var, TaskCompletionSource taskCompletionSource) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        long jI = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                AssetPackState assetPackStateP = p(str, ((v3) k0Var).a.i(8, str));
                jI += assetPackStateP.i();
                map.put(str, assetPackStateP);
            } catch (za0.a e) {
                taskCompletionSource.setException(e);
                return;
            }
        }
        taskCompletionSource.setResult(new t0(jI, map));
    }

    final /* synthetic */ void m(int i2, String str) {
        try {
            o(i2, str, 4);
        } catch (za0.a e) {
            i.e("notifyModuleCompleted failed", e);
        }
    }

    final /* synthetic */ void n(List list, TaskCompletionSource taskCompletionSource) {
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        long jI = 0;
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                AssetPackState assetPackStateP = p(str, 1);
                jI += assetPackStateP.i();
                map.put(str, assetPackStateP);
            } catch (za0.a e) {
                taskCompletionSource.setException(e);
                return;
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            try {
                int andIncrement = j.getAndIncrement();
                o(andIncrement, str2, 1);
                o(andIncrement, str2, 2);
                o(andIncrement, str2, 3);
            } catch (za0.a e2) {
                taskCompletionSource.setException(e2);
                return;
            }
        }
        taskCompletionSource.setResult(new t0(jI, map));
    }

    @Override // com.google.android.play.core.assetpacks.j4
    public final void f() {
        i.d("keepAlive", new Object[0]);
    }
}
