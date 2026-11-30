package com.disney.wdpro.media_player_lib.banner.controller.progressIndicator;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.media_player_lib.R$layout;
import com.disney.wdpro.media_player_lib.banner.BannerController;
import com.disney.wdpro.media_player_lib.banner.BaseBanner;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.bean.TypeData;
import com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.segmentedProgressBar.CompletedSegmentListener;
import com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.segmentedProgressBar.DrawingTimer;
import com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.segmentedProgressBar.SegmentedProgressBar;
import com.disney.wdpro.media_player_lib.banner.util.BannerUtils;
import com.disney.wdpro.media_player_lib.databinding.ViewProgressBannerIndicatorMergeBinding;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ProgressIndicatorController implements BannerController {
    private BaseBanner<?> banner;
    private final Lazy completedSegmentListener$delegate;
    private final int layoutRes;
    private final long timeInMilliseconds;
    private DrawingTimer timer;
    private View view;
    private ViewProgressBannerIndicatorMergeBinding viewBinding;

    public ProgressIndicatorController(long j, int i) {
        this.timeInMilliseconds = j;
        this.layoutRes = i;
        this.completedSegmentListener$delegate = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.ProgressIndicatorController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return ProgressIndicatorController.completedSegmentListener_delegate$lambda$0(this.f$0);
            }
        });
    }

    public /* synthetic */ ProgressIndicatorController(long j, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 3000L : j, (i2 & 2) != 0 ? R$layout.view_progress_banner_indicator_merge : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.ProgressIndicatorController$completedSegmentListener$2$1] */
    public static final ProgressIndicatorController$completedSegmentListener$2$1 completedSegmentListener_delegate$lambda$0(final ProgressIndicatorController progressIndicatorController) {
        return new CompletedSegmentListener() { // from class: com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.ProgressIndicatorController$completedSegmentListener$2$1
            @Override // com.disney.wdpro.media_player_lib.banner.controller.progressIndicator.segmentedProgressBar.CompletedSegmentListener
            public void onSegmentCompleted(int i) {
                ViewPager2 currentPageView2;
                BaseBanner baseBanner = this.this$0.banner;
                if (baseBanner == null || (currentPageView2 = baseBanner.getCurrentPageView2()) == null) {
                    return;
                }
                RecyclerView.Adapter adapter = currentPageView2.getAdapter();
                int currentItem = i < (adapter != null ? adapter.getItemCount() : 1) - 1 ? currentPageView2.getCurrentItem() + 1 : 0;
                BaseBanner baseBanner2 = this.this$0.banner;
                if (baseBanner2 != null) {
                    BaseBanner.setCurrentItemSmart$default(baseBanner2, currentItem, 600L, new LinearOutSlowInInterpolator(), 0, 8, null);
                }
            }
        };
    }

    private final ProgressIndicatorController$completedSegmentListener$2$1 getCompletedSegmentListener() {
        return (ProgressIndicatorController$completedSegmentListener$2$1) this.completedSegmentListener$delegate.getValue();
    }

    private final void initProcess() {
        BaseBanner<?> baseBanner;
        ViewProgressBannerIndicatorMergeBinding viewProgressBannerIndicatorMergeBinding = this.viewBinding;
        if (viewProgressBannerIndicatorMergeBinding == null || (baseBanner = this.banner) == null) {
            return;
        }
        int realTotalCount = baseBanner.getRealTotalCount();
        if (realTotalCount < 2) {
            SegmentedProgressBar progressBar = viewProgressBannerIndicatorMergeBinding.progressBar;
            Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
            progressBar.setVisibility(8);
            return;
        }
        DrawingTimer drawingTimer = new DrawingTimer(baseBanner.getLifecycleOwner());
        SegmentedProgressBar segmentedProgressBar = viewProgressBannerIndicatorMergeBinding.progressBar;
        Intrinsics.checkNotNull(segmentedProgressBar);
        segmentedProgressBar.setVisibility(0);
        segmentedProgressBar.setDrawingTimer(drawingTimer);
        segmentedProgressBar.setSegmentTotalCount(realTotalCount);
        segmentedProgressBar.setCompletedSegmentListener(getCompletedSegmentListener());
        this.timer = drawingTimer;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public View getControllerView() {
        return this.view;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onAttached(BaseBanner banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.banner = banner;
        BannerController.Companion companion = BannerController.Companion;
        View viewInflate = LayoutInflater.from(banner.getContext()).inflate(this.layoutRes, (ViewGroup) banner, true);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        View realView = companion.getRealView(viewInflate);
        this.view = realView;
        if (realView == null) {
            return;
        }
        this.viewBinding = ViewProgressBannerIndicatorMergeBinding.bind(realView);
        initProcess();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onBannerStart() {
        SegmentedProgressBar segmentedProgressBar;
        ViewProgressBannerIndicatorMergeBinding viewProgressBannerIndicatorMergeBinding = this.viewBinding;
        if (viewProgressBannerIndicatorMergeBinding == null || (segmentedProgressBar = viewProgressBannerIndicatorMergeBinding.progressBar) == null) {
            return;
        }
        segmentedProgressBar.resume();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onBannerStop() {
        SegmentedProgressBar segmentedProgressBar;
        ViewProgressBannerIndicatorMergeBinding viewProgressBannerIndicatorMergeBinding = this.viewBinding;
        if (viewProgressBannerIndicatorMergeBinding == null || (segmentedProgressBar = viewProgressBannerIndicatorMergeBinding.progressBar) == null) {
            return;
        }
        segmentedProgressBar.pause();
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onDetach() {
        super.onDetach();
        DrawingTimer drawingTimer = this.timer;
        if (drawingTimer != null) {
            drawingTimer.reset();
        }
        this.timer = null;
        this.banner = null;
        this.view = null;
        this.viewBinding = null;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onIndicatorChanged(int i, int i2) {
        BaseBanner<?> baseBanner;
        ViewProgressBannerIndicatorMergeBinding viewProgressBannerIndicatorMergeBinding = this.viewBinding;
        if (viewProgressBannerIndicatorMergeBinding == null || (baseBanner = this.banner) == null) {
            return;
        }
        int realPosition = BannerUtils.getRealPosition(baseBanner.isLoop(), i, i2);
        SegmentedProgressBar segmentedProgressBar = viewProgressBannerIndicatorMergeBinding.progressBar;
        Intrinsics.checkNotNull(segmentedProgressBar);
        if (segmentedProgressBar.getVisibility() != 8) {
            SegmentedProgressBar.setCompletedSegments$default(segmentedProgressBar, realPosition, this.timeInMilliseconds, false, 4, null);
        }
        TypeData item = baseBanner.getAdapter().getItem(i);
        BannerDataBean bannerDataBean = item instanceof BannerDataBean ? (BannerDataBean) item : null;
        if (bannerDataBean == null) {
            return;
        }
        viewProgressBannerIndicatorMergeBinding.title.setText(bannerDataBean.getTitle());
        viewProgressBannerIndicatorMergeBinding.subTitle.setText(bannerDataBean.getSubTitle());
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onPageScrollStateChanged(int i) {
        SegmentedProgressBar segmentedProgressBar;
        ViewProgressBannerIndicatorMergeBinding viewProgressBannerIndicatorMergeBinding = this.viewBinding;
        if (viewProgressBannerIndicatorMergeBinding == null || (segmentedProgressBar = viewProgressBannerIndicatorMergeBinding.progressBar) == null) {
            return;
        }
        if (i == 0) {
            segmentedProgressBar.resume();
        } else if (i == 1 || i == 2) {
            segmentedProgressBar.pause();
        }
    }
}
