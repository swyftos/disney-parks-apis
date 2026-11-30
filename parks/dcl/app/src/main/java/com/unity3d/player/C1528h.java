package com.unity3d.player;

import android.os.Handler;
import android.os.Looper;
import com.google.android.play.core.assetpacks.AssetPackState;
import com.google.android.play.core.assetpacks.AssetPackStateUpdateListener;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.unity3d.player.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
final class C1528h implements AssetPackStateUpdateListener {
    private HashSet a;
    private Looper b;
    final /* synthetic */ C1540n c;

    public C1528h(C1540n c1540n, IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback, Looper looper) {
        this.c = c1540n;
        HashSet hashSet = new HashSet();
        this.a = hashSet;
        hashSet.add(iAssetPackManagerDownloadStatusCallback);
        this.b = looper;
    }

    public final synchronized void a(IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback) {
        this.a.add(iAssetPackManagerDownloadStatusCallback);
    }

    public final void onStateUpdate(Object obj) {
        AssetPackState assetPackState = (AssetPackState) obj;
        synchronized (this) {
            try {
                if (assetPackState.status() == 4 || assetPackState.status() == 5 || assetPackState.status() == 0) {
                    synchronized (C1540n.d) {
                        try {
                            this.c.b.remove(assetPackState.name());
                            if (this.c.b.isEmpty()) {
                                C1540n c1540n = this.c;
                                c1540n.a(c1540n.c);
                                this.c.c = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (this.a.size() == 0) {
                    return;
                }
                new Handler(this.b).post(new RunnableC1526g((Set) this.a.clone(), assetPackState.name(), assetPackState.status(), assetPackState.totalBytesToDownload(), assetPackState.bytesDownloaded(), assetPackState.transferProgressPercentage(), assetPackState.errorCode()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
