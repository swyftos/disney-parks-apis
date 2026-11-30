package com.disney.wdpro.media_player_lib.banner.controller.albumIndicator;

import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.media_player_lib.banner.BannerController;
import com.disney.wdpro.media_player_lib.banner.BannerViewModel;
import com.disney.wdpro.media_player_lib.banner.BaseBanner;
import com.disney.wdpro.media_player_lib.banner.adapter.BaseBannerAdapter;
import com.disney.wdpro.media_player_lib.banner.analytics.MedeiaPlayerAnalyticsConstantsKt;
import com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean;
import com.disney.wdpro.media_player_lib.banner.bean.TypeData;
import com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.adapter.AlbumAdapter;
import com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.data.AlbumViewData;
import com.disney.wdpro.media_player_lib.banner.controller.video.VideoAgency;
import com.disney.wdpro.media_player_lib.banner.decorations.SimpleGap;
import com.disney.wdpro.media_player_lib.banner.util.BannerUtils;
import com.disney.wdpro.media_player_lib.databinding.ViewBannerAlbumBinding;
import com.disney.wdpro.media_player_lib.player.VideoView;
import com.google.android.material.textview.MaterialTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class AlbumIndicatorController implements BannerController {
    private final AlbumAdapter albumAdapter;
    private AnalyticsHelper analyticsHelper;
    private BaseBanner<?> banner;
    private BannerViewModel bannerViewModel;
    private RecyclerView.ItemDecoration itemDecoration;
    private final AlbumIndicatorController$itemListener$1 itemListener;
    private int selectedPosition = -1;
    private VideoOnStateChangeListener videoOnStateChangeListener;
    private ViewBannerAlbumBinding viewBinding;

    private final class VideoOnStateChangeListener implements VideoView.OnStateChangeListener {
        final /* synthetic */ AlbumIndicatorController this$0;
        private final VideoView<?> videoView;

        public VideoOnStateChangeListener(AlbumIndicatorController albumIndicatorController, VideoView videoView) {
            Intrinsics.checkNotNullParameter(videoView, "videoView");
            this.this$0 = albumIndicatorController;
            this.videoView = videoView;
        }

        @Override // com.disney.wdpro.media_player_lib.player.VideoView.OnStateChangeListener
        public void onPlayStateChanged(int i) {
            if (this.this$0.viewBinding == null) {
                return;
            }
            TypeData item = this.this$0.albumAdapter.getItem(this.this$0.selectedPosition);
            AlbumIndicatorController albumIndicatorController = this.this$0;
            AlbumViewData albumViewData = (AlbumViewData) item;
            boolean zIsPlaying = albumViewData.isPlaying();
            albumViewData.setPlaying(this.videoView.isPlaying());
            if (zIsPlaying != albumViewData.isPlaying()) {
                albumIndicatorController.albumAdapter.notifyItemChanged(albumIndicatorController.selectedPosition);
            }
        }

        @Override // com.disney.wdpro.media_player_lib.player.VideoView.OnStateChangeListener
        public void onPlayerStateChanged(int i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.AlbumIndicatorController$itemListener$1, com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.adapter.AlbumAdapter$ItemClickListener] */
    public AlbumIndicatorController() {
        ?? r0 = new AlbumAdapter.ItemClickListener() { // from class: com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.AlbumIndicatorController$itemListener$1
            @Override // com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.adapter.AlbumAdapter.ItemClickListener
            public void onItemClick(RecyclerView.ViewHolder holder, AlbumViewData data, int i) {
                BaseBanner baseBanner;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data, "data");
                if (this.this$0.selectedPosition == i || (baseBanner = this.this$0.banner) == null) {
                    return;
                }
                if (baseBanner.isLoop()) {
                    i++;
                }
                int i2 = i;
                BaseBanner baseBanner2 = this.this$0.banner;
                if (baseBanner2 == null || i2 != baseBanner2.getCurrentPosition()) {
                    BaseBanner.setCurrentItemSmart$default(baseBanner, i2, 0L, null, 0, 14, null);
                }
            }
        };
        this.itemListener = r0;
        AlbumAdapter albumAdapter = new AlbumAdapter(CollectionsKt.emptyList());
        albumAdapter.setListener(r0);
        this.albumAdapter = albumAdapter;
    }

    private final VideoAgency getCurrentVideoAgency(int i) {
        RecyclerView recyclerView;
        BaseBanner<?> baseBanner = this.banner;
        if (baseBanner == null || (recyclerView = baseBanner.getRecyclerView()) == null || i <= -1 || recyclerView.isComputingLayout()) {
            return null;
        }
        Object objFindViewHolderForLayoutPosition = recyclerView.findViewHolderForLayoutPosition(i);
        if (objFindViewHolderForLayoutPosition instanceof VideoAgency) {
            return (VideoAgency) objFindViewHolderForLayoutPosition;
        }
        return null;
    }

    private final void initRecycleView(int i) {
        BaseBanner<?> baseBanner;
        ViewBannerAlbumBinding viewBannerAlbumBinding = this.viewBinding;
        if (viewBannerAlbumBinding == null || (baseBanner = this.banner) == null) {
            return;
        }
        List items = baseBanner.getAdapter().getItems();
        Intrinsics.checkNotNull(items, "null cannot be cast to non-null type kotlin.collections.List<com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean>");
        List list = items;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AlbumViewData.Companion.convert((BannerDataBean) it.next()));
        }
        RecyclerView recyclerView = viewBannerAlbumBinding.albumRecyclerView;
        RecyclerView.ItemDecoration itemDecoration = null;
        recyclerView.setItemAnimator(null);
        AlbumAdapter albumAdapter = this.albumAdapter;
        albumAdapter.setData(arrayList);
        AlbumAdapter.refershSelect$default(albumAdapter, i, null, 2, null);
        recyclerView.setAdapter(albumAdapter);
        RecyclerView.ItemDecoration itemDecoration2 = this.itemDecoration;
        if (itemDecoration2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemDecoration");
            itemDecoration2 = null;
        }
        recyclerView.removeItemDecoration(itemDecoration2);
        RecyclerView.ItemDecoration itemDecoration3 = this.itemDecoration;
        if (itemDecoration3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemDecoration");
        } else {
            itemDecoration = itemDecoration3;
        }
        recyclerView.addItemDecoration(itemDecoration);
    }

    private final void initVideoListenerAsync(final int i) {
        RecyclerView recyclerView;
        BaseBanner<?> baseBanner = this.banner;
        if (baseBanner == null || (recyclerView = baseBanner.getRecyclerView()) == null) {
            return;
        }
        recyclerView.postDelayed(new Runnable() { // from class: com.disney.wdpro.media_player_lib.banner.controller.albumIndicator.AlbumIndicatorController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AlbumIndicatorController.initVideoListenerAsync$lambda$6(this.f$0, i);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initVideoListenerAsync$lambda$6(AlbumIndicatorController albumIndicatorController, int i) {
        VideoView video;
        VideoAgency currentVideoAgency = albumIndicatorController.getCurrentVideoAgency(i);
        if (currentVideoAgency == null || (video = currentVideoAgency.getVideo()) == null) {
            return;
        }
        VideoOnStateChangeListener videoOnStateChangeListener = albumIndicatorController.videoOnStateChangeListener;
        if (videoOnStateChangeListener != null) {
            if (videoOnStateChangeListener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoOnStateChangeListener");
                videoOnStateChangeListener = null;
            }
            video.removeOnStateChangeListener(videoOnStateChangeListener);
        }
        VideoOnStateChangeListener videoOnStateChangeListener2 = new VideoOnStateChangeListener(albumIndicatorController, video);
        albumIndicatorController.videoOnStateChangeListener = videoOnStateChangeListener2;
        video.setOnStateChangeListener(videoOnStateChangeListener2);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public View getControllerView() {
        ViewBannerAlbumBinding viewBannerAlbumBinding = this.viewBinding;
        if (viewBannerAlbumBinding != null) {
            return viewBannerAlbumBinding.getRoot();
        }
        return null;
    }

    public final void notifyDataSetChanged(int i) {
        initRecycleView(i);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onAttached(BaseBanner banner) {
        Intrinsics.checkNotNullParameter(banner, "banner");
        this.banner = banner;
        this.viewBinding = ViewBannerAlbumBinding.inflate(LayoutInflater.from(banner.getContext()), banner, true);
        int realPosition = BannerUtils.getRealPosition(banner.isLoop(), banner.getCurrentPosition(), banner.getRealTotalCount());
        this.itemDecoration = new SimpleGap(0, 10.0f);
        initRecycleView(realPosition);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onBannerRefreshData(int i) {
        notifyDataSetChanged(i);
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onDetach() {
        super.onDetach();
        this.banner = null;
        this.viewBinding = null;
    }

    @Override // com.disney.wdpro.media_player_lib.banner.BannerController
    public void onIndicatorChanged(int i, int i2) {
        BaseBannerAdapter adapter;
        BaseBanner<?> baseBanner = this.banner;
        if (baseBanner == null || (adapter = baseBanner.getAdapter()) == null) {
            return;
        }
        int realPosition = adapter.getRealPosition(i);
        int realTotalCount = adapter.getRealTotalCount();
        ViewBannerAlbumBinding viewBannerAlbumBinding = this.viewBinding;
        if (viewBannerAlbumBinding == null || this.selectedPosition == realPosition) {
            return;
        }
        int i3 = realPosition + 1;
        viewBannerAlbumBinding.bannerIndicator.setText(i3 + " / " + realTotalCount);
        viewBannerAlbumBinding.fullScreenBannerIndicator.setText(i3 + " / " + realTotalCount);
        if (1 <= i && i <= realTotalCount) {
            AnalyticsHelper analyticsHelper = this.analyticsHelper;
            TypeData item = adapter.getItem(i);
            Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.disney.wdpro.media_player_lib.banner.bean.BannerDataBean");
            MedeiaPlayerAnalyticsConstantsKt.analyticsImageViewEvent(analyticsHelper, (BannerDataBean) item, String.valueOf(i));
        }
        MaterialTextView materialTextView = viewBannerAlbumBinding.title;
        TypeData item2 = adapter.getItem(i);
        BannerDataBean bannerDataBean = item2 instanceof BannerDataBean ? (BannerDataBean) item2 : null;
        materialTextView.setText(bannerDataBean != null ? bannerDataBean.getTitle() : null);
        this.selectedPosition = realPosition;
        this.albumAdapter.refershSelect(realPosition, viewBannerAlbumBinding.albumRecyclerView);
        initVideoListenerAsync(i);
    }

    public final void setAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        this.analyticsHelper = analyticsHelper;
    }

    public final void setBannerViewModel(BannerViewModel bannerViewModel) {
        this.bannerViewModel = bannerViewModel;
    }

    public final void setViewFullScreenShow(boolean z) {
        ViewBannerAlbumBinding viewBannerAlbumBinding = this.viewBinding;
        if (viewBannerAlbumBinding == null) {
            return;
        }
        viewBannerAlbumBinding.albumRecyclerView.setVisibility(z ? 8 : 0);
        viewBannerAlbumBinding.line.setVisibility(z ? 8 : 0);
        viewBannerAlbumBinding.bannerIndicator.setVisibility(z ? 8 : 0);
        viewBannerAlbumBinding.title.setVisibility(z ? 8 : 0);
        viewBannerAlbumBinding.fullScreenBannerIndicator.setVisibility(z ? 0 : 8);
    }
}
