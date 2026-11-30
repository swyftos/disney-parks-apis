package com.disney.wdpro.ma.orion.ui.review.flex.mods;

import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.review.flex.mods.ComposableSingletons$OrionReviewSelectionOriginalFooterViewKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
public final class ComposableSingletons$OrionReviewSelectionOriginalFooterViewKt {

    @NotNull
    public static final ComposableSingletons$OrionReviewSelectionOriginalFooterViewKt INSTANCE = new ComposableSingletons$OrionReviewSelectionOriginalFooterViewKt();

    /* JADX INFO: renamed from: lambda$-1480286516, reason: not valid java name */
    @NotNull
    private static Function2<m, Integer, Unit> f4lambda$1480286516 = v.c(-1480286516, false, new Function2() { // from class: a20.a
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$OrionReviewSelectionOriginalFooterViewKt.lambda__1480286516$lambda$0((m) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1480286516$lambda$0(m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1480286516, i, -1, "com.disney.wdpro.ma.orion.ui.review.flex.mods.ComposableSingletons$OrionReviewSelectionOriginalFooterViewKt.lambda$-1480286516.<anonymous> (OrionReviewSelectionOriginalFooterView.kt:123)");
            }
            OrionReviewSelectionOriginalFooterViewKt.OrionReviewSelectionOriginalFooterComposable(new OrionReviewOriginalFooterType.OrionReviewOriginalExperienceFooter("Original Time", "Buzz Lightyear’s Space Ranger Spin", "Redeem Between: 11:30 AM – 12:30 PM", "4 Guests", "You’re replacing this Lightning Lane plan with your new selection.", new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl("https://example.com/thumbnail.jpg", Integer.valueOf(R.drawable.mdx_default_avatar), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null)), null, mVar, 0, 2);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    @NotNull
    /* JADX INFO: renamed from: getLambda$-1480286516$orion_ui_release, reason: not valid java name */
    public final Function2<m, Integer, Unit> m842getLambda$1480286516$orion_ui_release() {
        return f4lambda$1480286516;
    }
}
