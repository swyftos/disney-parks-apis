package com.unity3d.player;

import android.os.Handler;
import android.os.Looper;
import com.google.android.play.core.assetpacks.AssetPackState;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.unity3d.player.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
final class C0064h implements wa0.b {
    private HashSet a;
    private Looper b;
    final /* synthetic */ C0076n c;

    public C0064h(C0076n c0076n, IAssetPackManagerDownloadStatusCallback iAssetPackManagerDownloadStatusCallback, Looper looper) {
        this.c = c0076n;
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
                if (assetPackState.h() == 4 || assetPackState.h() == 5 || assetPackState.h() == 0) {
                    synchronized (C0076n.d) {
                        try {
                            this.c.b.remove(assetPackState.g());
                            if (this.c.b.isEmpty()) {
                                C0076n c0076n = this.c;
                                c0076n.a(c0076n.c);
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
                new Handler(this.b).post(new RunnableC0062g((Set) this.a.clone(), assetPackState.g(), assetPackState.h(), assetPackState.i(), assetPackState.d(), assetPackState.j(), assetPackState.e()));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
