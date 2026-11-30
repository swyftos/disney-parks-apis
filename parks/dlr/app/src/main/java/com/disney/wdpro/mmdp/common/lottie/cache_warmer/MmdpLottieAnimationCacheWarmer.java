package com.disney.wdpro.mmdp.common.lottie.cache_warmer;

import android.content.Context;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.Iterator;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\rB\u001c\b\u0007\u0012\u0011\u0010\u0002\u001a\r\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\f\u001a\u00020\tR\u0019\u0010\u0002\u001a\r\u0012\t\u0012\u00070\u0004¢\u0006\u0002\b\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mmdp/common/lottie/cache_warmer/MmdpLottieAnimationCacheWarmer;", "", "preCachingTasks", "", "Lcom/disney/wdpro/mmdp/common/lottie/cache_warmer/MmdpLottieAnimationCacheWarmer$LottieAssetWarmerTask;", "Lkotlin/jvm/JvmSuppressWildcards;", "<init>", "(Ljava/util/Set;)V", "preLoadAssetsIntoLottieCache", "", "context", "Landroid/content/Context;", "stopAllTasks", "LottieAssetWarmerTask", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpLottieAnimationCacheWarmer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpLottieAnimationCacheWarmer.kt\ncom/disney/wdpro/mmdp/common/lottie/cache_warmer/MmdpLottieAnimationCacheWarmer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,22:1\n1869#2,2:23\n1869#2,2:25\n*S KotlinDebug\n*F\n+ 1 MmdpLottieAnimationCacheWarmer.kt\ncom/disney/wdpro/mmdp/common/lottie/cache_warmer/MmdpLottieAnimationCacheWarmer\n*L\n15#1:23,2\n19#1:25,2\n*E\n"})
public final class MmdpLottieAnimationCacheWarmer {

    @NotNull
    private final Set<LottieAssetWarmerTask> preCachingTasks;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/mmdp/common/lottie/cache_warmer/MmdpLottieAnimationCacheWarmer$LottieAssetWarmerTask;", "", "warmAsset", "", "context", "Landroid/content/Context;", "stopTask", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface LottieAssetWarmerTask {
        void stopTask();

        void warmAsset(@NotNull Context context);
    }

    @Inject
    public MmdpLottieAnimationCacheWarmer(@NotNull Set<LottieAssetWarmerTask> set) {
        Intrinsics.checkNotNullParameter(set, "preCachingTasks");
        this.preCachingTasks = set;
    }

    public final void preLoadAssetsIntoLottieCache(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator<T> it = this.preCachingTasks.iterator();
        while (it.hasNext()) {
            ((LottieAssetWarmerTask) it.next()).warmAsset(context);
        }
    }

    public final void stopAllTasks() {
        Iterator<T> it = this.preCachingTasks.iterator();
        while (it.hasNext()) {
            ((LottieAssetWarmerTask) it.next()).stopTask();
        }
    }
}
