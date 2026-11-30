package com.unity3d.player;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.RuntimeExecutionException;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.assetpacks.AssetPackState;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: com.unity3d.player.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
final class C0070k implements OnCompleteListener {
    private IAssetPackManagerDownloadStatusCallback a;
    private Looper b = Looper.myLooper();
    private String c;

    public C0070k(String str, IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        this.a = iAssetPackManagerDownloadStatusCallback;
        this.c = str;
    }

    public final void onComplete(Task task) {
        int errorCode;
        try {
            com.google.android.play.core.assetpacks.d dVar = (com.google.android.play.core.assetpacks.d) task.getResult();
            Map mapB = dVar.b();
            if (mapB.size() == 0) {
                return;
            }
            for (AssetPackState assetPackState : mapB.values()) {
                if (assetPackState.e() != 0 || assetPackState.h() == 4 || assetPackState.h() == 5 || assetPackState.h() == 0) {
                    String strG = assetPackState.g();
                    int iH = assetPackState.h();
                    int iE = assetPackState.e();
                    long jC = dVar.c();
                    new Handler(this.b).post(new RunnableC0062g(Collections.singleton(this.a), strG, iH, jC, iH == 4 ? jC : 0L, 0, iE));
                } else {
                    C0076n c0076n = C0076n.d;
                    String strG2 = assetPackState.g();
                    IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback = this.a;
                    Looper looper = this.b;
                    c0076n.getClass();
                    synchronized (C0076n.d) {
                        try {
                            Object obj = c0076n.c;
                            if (obj == null) {
                                C0064h c0064h = new C0064h(c0076n, iAssetPackManagerDownloadStatusCallback, looper);
                                c0076n.a.g(c0064h);
                                c0076n.c = c0064h;
                            } else {
                                ((C0064h) obj).a(iAssetPackManagerDownloadStatusCallback);
                            }
                            c0076n.b.add(strG2);
                            c0076n.a.b(Collections.singletonList(strG2));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } catch (RuntimeExecutionException e) {
            e = e;
            String str = this.c;
            while (true) {
                if (e instanceof com.google.android.play.core.assetpacks.a) {
                    errorCode = ((com.google.android.play.core.assetpacks.a) e).getErrorCode();
                    break;
                }
                e = e.getCause();
                if (e == null) {
                    errorCode = -100;
                    break;
                }
            }
            new Handler(this.b).post(new RunnableC0062g(Collections.singleton(this.a), str, 0, 0L, 0L, 0, errorCode));
        }
    }
}
