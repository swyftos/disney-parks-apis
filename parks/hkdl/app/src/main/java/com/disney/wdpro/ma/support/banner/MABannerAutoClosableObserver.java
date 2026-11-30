package com.disney.wdpro.ma.support.banner;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import androidx.lifecycle.d0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import zb0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\"\u0010\u000e\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00020\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/banner/MABannerAutoClosableObserver;", "Landroidx/lifecycle/d0;", "Landroidx/fragment/app/r;", "activity", "", "bannerTag", "<init>", "(Landroidx/fragment/app/r;Ljava/lang/String;)V", "", "dismissBanner", "()V", "Ljava/lang/String;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "activityReference", "Ljava/lang/ref/WeakReference;", "ma-banner_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MABannerAutoClosableObserver implements d0 {
    private final WeakReference<r> activityReference;
    private final String bannerTag;

    public MABannerAutoClosableObserver(r rVar, String str) {
        Intrinsics.checkNotNullParameter(rVar, "activity");
        this.bannerTag = str;
        this.activityReference = new WeakReference<>(rVar);
    }

    @t0(u.a.ON_DESTROY)
    public final void dismissBanner() {
        r rVar = this.activityReference.get();
        if (rVar != null) {
            FragmentManager supportFragmentManager = rVar.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            Fragment fragmentO0 = supportFragmentManager.o0(this.bannerTag);
            if (fragmentO0 != null) {
                supportFragmentManager.r().u(fragmentO0).l();
            }
        }
    }
}
