package com.disney.wdpro.recommender.ui.lottie;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/ui/lottie/StarLoader;", "Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimationInterface;", "<init>", "()V", "lottieAnimations", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/recommender/ui/lottie/LottieProgressStarAnimation;", "Lkotlin/collections/ArrayList;", "getLottieAnimations", "()Ljava/util/ArrayList;", "setLottieAnimations", "(Ljava/util/ArrayList;)V", "currentLoad", "", "load", "", "onLoaded", "lottieAnimation", "Lcom/disney/wdpro/recommender/ui/lottie/LottieAnimation;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class StarLoader implements LottieAnimationInterface {
    public static final int $stable = 8;
    private int currentLoad;

    @NotNull
    private ArrayList<LottieProgressStarAnimation> lottieAnimations = new ArrayList<>();

    @NotNull
    public final ArrayList<LottieProgressStarAnimation> getLottieAnimations() {
        return this.lottieAnimations;
    }

    public final void load() {
        if (this.currentLoad < this.lottieAnimations.size()) {
            this.lottieAnimations.get(this.currentLoad).start();
        }
    }

    @Override // com.disney.wdpro.recommender.ui.lottie.LottieAnimationInterface
    public void onLoaded(@NotNull LottieAnimation lottieAnimation) {
        Intrinsics.checkNotNullParameter(lottieAnimation, "lottieAnimation");
        if (lottieAnimation instanceof LottieProgressStarAnimation) {
            this.currentLoad++;
            load();
        }
    }

    public final void setLottieAnimations(@NotNull ArrayList<LottieProgressStarAnimation> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.lottieAnimations = arrayList;
    }
}
