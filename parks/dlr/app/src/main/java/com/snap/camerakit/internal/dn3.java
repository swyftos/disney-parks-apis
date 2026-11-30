package com.snap.camerakit.internal;

import com.looksery.sdk.domain.LensInfo;
import com.looksery.sdk.listener.LensLifecycleListener;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class dn3 implements LensLifecycleListener {
    public final /* synthetic */ sv0 a;

    public dn3(sv0 sv0Var) {
        this.a = sv0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.snap.camerakit.internal.y7] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    public final r36 a(LensInfo lensInfo) {
        ?? arrayList;
        if (lensInfo.supportsPresetApi()) {
            String[] presetImages = lensInfo.getPresetImages();
            vc0.i(presetImages, "presetImages");
            sv0 sv0Var = this.a;
            arrayList = new ArrayList(presetImages.length);
            for (String str : presetImages) {
                gr grVarA = gp3.a(str);
                if (grVarA instanceof bq5) {
                    grVarA = sv0Var.b.a((bq5) grVarA);
                } else if (grVarA instanceof lm4) {
                    grVarA = sv0Var.b.c((lm4) grVarA);
                }
                arrayList.add(grVarA);
            }
        } else {
            arrayList = y7.a;
        }
        ?? r12 = arrayList;
        String lensId = lensInfo.getLensId();
        vc0.i(lensId, "lensId");
        return new r36(new tb0(lensId), lensInfo.supportsTouchApi(), lensInfo.supportsPresetApi(), lensInfo.supportsExternalImage(), lensInfo.isTouchBlocking(), lensInfo.hasAudioEffect(), lensInfo.hasAudioAnalysis(), lensInfo.isBitmojiRequired(), lensInfo.isRedirectToBitmojiAppRequired(), r12);
    }

    public final void onLensFirstFrameReady(LensInfo lensInfo) {
        vc0.j(lensInfo, "lensInfo");
        this.a.getClass();
        long jA = ec6.a.a(TimeUnit.NANOSECONDS);
        this.a.getClass();
        long jA2 = a.a.a(TimeUnit.MILLISECONDS);
        fu0.a.a("DefaultFilterApplicator", this + "#onLensFirstFrameReady, lensInfo: [" + lensInfo + ']', new Object[0]);
        this.a.f.a(new l0(a(lensInfo), jA, jA2));
    }

    public final void onLensResourcesLoaded(LensInfo lensInfo) {
        vc0.j(lensInfo, "lensInfo");
        this.a.getClass();
        long jA = ec6.a.a(TimeUnit.NANOSECONDS);
        this.a.getClass();
        long jA2 = a.a.a(TimeUnit.MILLISECONDS);
        fu0.a.a("DefaultFilterApplicator", this + "#onLensResourcesLoaded, lensInfo: [" + lensInfo + ']', new Object[0]);
        this.a.f.a(new gk(a(lensInfo), jA, jA2));
    }

    public final void onLensTurnOff(LensInfo lensInfo) {
        vc0.j(lensInfo, "lensInfo");
        this.a.getClass();
        long jA = ec6.a.a(TimeUnit.NANOSECONDS);
        this.a.getClass();
        long jA2 = a.a.a(TimeUnit.MILLISECONDS);
        fu0.a.a("DefaultFilterApplicator", this + "#onLensTurnOff, lensInfo: [" + lensInfo + ']', new Object[0]);
        sv0 sv0Var = this.a;
        String lensId = lensInfo.getLensId();
        vc0.i(lensId, "lensInfo.lensId");
        sv0Var.f(lensId);
        yc5 yc5Var = this.a.f;
        y7 y7Var = y7.a;
        String lensId2 = lensInfo.getLensId();
        vc0.i(lensId2, "lensId");
        yc5Var.a(new wu(new r36(new tb0(lensId2), lensInfo.supportsTouchApi(), lensInfo.supportsPresetApi(), lensInfo.supportsExternalImage(), lensInfo.isTouchBlocking(), lensInfo.hasAudioEffect(), lensInfo.hasAudioAnalysis(), lensInfo.isBitmojiRequired(), lensInfo.isRedirectToBitmojiAppRequired(), y7Var), jA, jA2));
    }

    public final void onLensTurnOn(LensInfo lensInfo) {
        vc0.j(lensInfo, "lensInfo");
        this.a.getClass();
        long jA = ec6.a.a(TimeUnit.NANOSECONDS);
        this.a.getClass();
        long jA2 = a.a.a(TimeUnit.MILLISECONDS);
        fu0.a.a("DefaultFilterApplicator", this + "#onLensTurnOn, lensInfo: [" + lensInfo + ']', new Object[0]);
        sv0 sv0Var = this.a;
        ReentrantLock reentrantLock = sv0Var.g;
        reentrantLock.lock();
        try {
            sv0Var.e.a(new ec3(sv0Var.h));
            reentrantLock.unlock();
            this.a.f.a(new k50(a(lensInfo), jA, jA2));
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
