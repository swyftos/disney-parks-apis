package com.disney.wdpro.media_player_lib.banner;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Recycler;
import androidx.viewpager2.widget.ViewPager2;
import com.baidu.platform.comapi.map.MapController;
import com.disney.wdpro.media_player_lib.R$id;
import com.disney.wdpro.media_player_lib.banner.adapter.BaseBannerAdapter;
import com.disney.wdpro.media_player_lib.banner.bean.BannerMediaType;
import com.disney.wdpro.media_player_lib.banner.bean.TypeData;
import com.disney.wdpro.media_player_lib.banner.listener.BannerClickListener;
import com.disney.wdpro.media_player_lib.banner.videoPlayer.BannerPreloadManager;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\n\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0002\u0084\u0001B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J5\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001d\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u001f\u0010 J-\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!2\b\b\u0002\u0010#\u001a\u00020\bH\u0007¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\b¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\b¢\u0006\u0004\b,\u0010+J\u0015\u0010.\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u000f¢\u0006\u0004\b.\u0010/J\u0015\u00100\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u000f¢\u0006\u0004\b0\u0010/J\r\u0010-\u001a\u00020\u000f¢\u0006\u0004\b-\u00101J-\u00106\u001a\u00020\u00112\b\b\u0002\u00102\u001a\u00020\u000f2\u0012\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u00020403\"\u000204H\u0007¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\u00020\u00112\u0006\u00108\u001a\u000204¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\u00112\u0006\u00108\u001a\u000204¢\u0006\u0004\b;\u0010:J\r\u0010<\u001a\u00020\u0011¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0011¢\u0006\u0004\b>\u0010=J\r\u0010?\u001a\u00020\u0011¢\u0006\u0004\b?\u0010=J\r\u0010@\u001a\u00020\u0011¢\u0006\u0004\b@\u0010=J\r\u0010A\u001a\u00020\u0011¢\u0006\u0004\bA\u0010=J3\u0010H\u001a\u00020\u00112\u0006\u0010B\u001a\u00020\b2\b\b\u0002\u0010D\u001a\u00020C2\b\b\u0002\u0010F\u001a\u00020E2\b\b\u0002\u0010G\u001a\u00020\b¢\u0006\u0004\bH\u0010IJ\u001e\u0010J\u001a\u0004\u0018\u00018\u0001\"\n\b\u0001\u0010\u0002\u0018\u0001*\u000204H\u0086\b¢\u0006\u0004\bJ\u0010KJ\u0017\u0010L\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\bL\u0010MJ\u0015\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\bN\u0010OR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010PR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010QR\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010QR\u0017\u0010S\u001a\u00020R8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0017\u0010X\u001a\u00020W8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R<\u0010]\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150\u00142\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150\u00148\u0006@BX\u0086.¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010\u001cR$\u0010\u000e\u001a\u00020\r2\u0006\u0010\\\u001a\u00020\r8\u0006@BX\u0086.¢\u0006\f\n\u0004\b\u000e\u0010`\u001a\u0004\ba\u0010bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010h\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010Q\u001a\u0004\bi\u0010+\"\u0004\bj\u0010MR\"\u0010k\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010Q\u001a\u0004\bl\u0010+\"\u0004\bm\u0010MR(\u0010o\u001a\b\u0012\u0004\u0012\u00020\b0n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u001b\u0010z\u001a\u00020u8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u001d\u0010|\u001a\b\u0012\u0004\u0012\u0002040{8\u0006¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u0013\u0010\u0081\u0001\u001a\u00020\b8F¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010+R\u0013\u0010\u0083\u0001\u001a\u00020\b8F¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010+¨\u0006\u0085\u0001"}, d2 = {"Lcom/disney/wdpro/media_player_lib/banner/BaseBanner;", "Lcom/disney/wdpro/media_player_lib/banner/bean/TypeData;", "T", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "bannerLayout", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "", "needPreload", "", "bindLifecycleOwner", "(Landroidx/lifecycle/LifecycleOwner;Z)V", "Lcom/disney/wdpro/media_player_lib/banner/adapter/BaseBannerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "adapter", "Lcom/disney/wdpro/media_player_lib/banner/videoPlayer/BannerPreloadManager;", "preloadManager", "setAdapter", "(Lcom/disney/wdpro/media_player_lib/banner/adapter/BaseBannerAdapter;Lcom/disney/wdpro/media_player_lib/banner/videoPlayer/BannerPreloadManager;)Lcom/disney/wdpro/media_player_lib/banner/BaseBanner;", "getAdapter", "()Lcom/disney/wdpro/media_player_lib/banner/adapter/BaseBannerAdapter;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "smoothScroll", "setCurrentItem", "(IZ)Lcom/disney/wdpro/media_player_lib/banner/BaseBanner;", "", "data", "startPosition", "refreshData", "(Ljava/util/List;I)Lcom/disney/wdpro/media_player_lib/banner/BaseBanner;", "Lcom/disney/wdpro/media_player_lib/banner/listener/BannerClickListener;", "clickListener", "setOnClickListener", "(Lcom/disney/wdpro/media_player_lib/banner/listener/BannerClickListener;)Lcom/disney/wdpro/media_player_lib/banner/BaseBanner;", "getItemCount", "()I", "getRealTotalCount", "isLoop", "setLoop", "(Z)V", "setLoopAndScrollToFirst", "()Z", "replace", "", "Lcom/disney/wdpro/media_player_lib/banner/BannerController;", "controllers", "attachController", "(Z[Lcom/disney/wdpro/media_player_lib/banner/BannerController;)V", "controller", "removeController", "(Lcom/disney/wdpro/media_player_lib/banner/BannerController;)V", "addController", "clearController", "()V", "stopBanner", "stopCurrentBannerItem", "startCurrentBannerItem", "startBanner", MapController.ITEM_LAYER_TAG, "", "duration", "Landroid/animation/TimeInterpolator;", "interpolator", "pagePxWidth", "setCurrentItemSmart", "(IJLandroid/animation/TimeInterpolator;I)V", "findController", "()Lcom/disney/wdpro/media_player_lib/banner/BannerController;", "cachePosition", "(I)V", "noticeIndicatorPageChanged", "()Lcom/disney/wdpro/media_player_lib/banner/BaseBanner;", "Landroid/util/AttributeSet;", "I", "Landroidx/viewpager2/widget/ViewPager2;", "currentPageView2", "Landroidx/viewpager2/widget/ViewPager2;", "getCurrentPageView2", "()Landroidx/viewpager2/widget/ViewPager2;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", UIProperty.action_value, "mAdapterBase", "Lcom/disney/wdpro/media_player_lib/banner/adapter/BaseBannerAdapter;", "getMAdapterBase", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleOwner", "()Landroidx/lifecycle/LifecycleOwner;", "Lcom/disney/wdpro/media_player_lib/banner/videoPlayer/BannerPreloadManager;", "getPreloadManager", "()Lcom/disney/wdpro/media_player_lib/banner/videoPlayer/BannerPreloadManager;", "setPreloadManager", "(Lcom/disney/wdpro/media_player_lib/banner/videoPlayer/BannerPreloadManager;)V", "maxViewCacheSize", "getMaxViewCacheSize", "setMaxViewCacheSize", "maxRecycledViewsForEachType", "getMaxRecycledViewsForEachType", "setMaxRecycledViewsForEachType", "Ljava/util/ArrayDeque;", "bannerPositionQueue", "Ljava/util/ArrayDeque;", "getBannerPositionQueue", "()Ljava/util/ArrayDeque;", "setBannerPositionQueue", "(Ljava/util/ArrayDeque;)V", "Landroidx/lifecycle/LifecycleObserver;", "observable$delegate", "Lkotlin/Lazy;", "getObservable", "()Landroidx/lifecycle/LifecycleObserver;", "observable", "", "bannerControllerList", "Ljava/util/List;", "getBannerControllerList", "()Ljava/util/List;", "getPreviousPosition", "previousPosition", "getCurrentPosition", "currentPosition", "BannerOnPageChangeCallback", "shdr-media-player-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseBanner<T extends TypeData> extends ConstraintLayout {
    private final AttributeSet attrs;
    private final List<BannerController> bannerControllerList;
    private int bannerLayout;
    private ArrayDeque<Integer> bannerPositionQueue;
    private final ViewPager2 currentPageView2;
    private final int defStyleAttr;
    private LifecycleOwner lifecycleOwner;
    private BaseBannerAdapter mAdapterBase;
    private int maxRecycledViewsForEachType;
    private int maxViewCacheSize;

    /* JADX INFO: renamed from: observable$delegate, reason: from kotlin metadata */
    private final Lazy observable;
    private BannerPreloadManager preloadManager;
    private final RecyclerView recyclerView;

    private final class BannerOnPageChangeCallback extends ViewPager2.OnPageChangeCallback {
        private boolean isScrolling;
        private int tempPosition = -1;

        public BannerOnPageChangeCallback() {
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrollStateChanged(int i) {
            super.onPageScrollStateChanged(i);
            Iterator<T> it = BaseBanner.this.getBannerControllerList().iterator();
            while (it.hasNext()) {
                ((BannerController) it.next()).onPageScrollStateChanged(i);
            }
            if (i != 0) {
                if (i == 1 || i == 2) {
                    this.isScrolling = true;
                    return;
                }
                return;
            }
            this.isScrolling = false;
            BaseBannerAdapter adapter = BaseBanner.this.getAdapter();
            if (this.tempPosition < 0 || !BaseBanner.this.isLoop()) {
                return;
            }
            int i2 = this.tempPosition;
            if (i2 == 0 || i2 == adapter.getItemCount() - 1) {
                BaseBanner.this.setCurrentItem(adapter.getRealPosition(this.tempPosition), false);
            }
            int i3 = this.tempPosition;
            if (i3 == 0) {
                BaseBanner.this.setCurrentItem(adapter.getRealTotalCount(), false);
            } else if (i3 == adapter.getItemCount() - 1) {
                BaseBanner.this.setCurrentItem(1, false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i, float f, int i2) {
            super.onPageScrolled(i, f, i2);
            Iterator<T> it = BaseBanner.this.getBannerControllerList().iterator();
            while (it.hasNext()) {
                ((BannerController) it.next()).onPageScrolled(i, f, i2);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageSelected(int i) {
            if (BaseBanner.this.getPreviousPosition() == i) {
                return;
            }
            this.tempPosition = i;
            Iterator<T> it = BaseBanner.this.getBannerControllerList().iterator();
            while (it.hasNext()) {
                ((BannerController) it.next()).onPageSelected(i);
            }
            BaseBanner.this.noticeIndicatorPageChanged();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBanner(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.attrs = attributeSet;
        this.defStyleAttr = i;
        this.bannerLayout = i2;
        this.maxViewCacheSize = 10;
        this.maxRecycledViewsForEachType = 6;
        this.bannerPositionQueue = new ArrayDeque<>(2);
        View.inflate(context, this.bannerLayout, this);
        ViewPager2 viewPager2 = (ViewPager2) findViewById(R$id.banner_content);
        viewPager2.registerOnPageChangeCallback(new BannerOnPageChangeCallback());
        this.currentPageView2 = viewPager2;
        viewPager2.setOffscreenPageLimit(1);
        View childAt = viewPager2.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) childAt;
        this.recyclerView = recyclerView;
        RecyclerView.RecycledViewPool recycledViewPool = recyclerView.getRecycledViewPool();
        for (BannerMediaType bannerMediaType : BannerMediaType.values()) {
            recycledViewPool.setMaxRecycledViews(bannerMediaType.getCode(), this.maxRecycledViewsForEachType);
        }
        this.recyclerView.setItemViewCacheSize(this.maxViewCacheSize);
        this.observable = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.media_player_lib.banner.BaseBanner$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return BaseBanner.observable_delegate$lambda$5(this.f$0);
            }
        });
        this.bannerControllerList = new ArrayList();
    }

    public static /* synthetic */ void attachController$default(BaseBanner baseBanner, boolean z, BannerController[] bannerControllerArr, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attachController");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        baseBanner.attachController(z, bannerControllerArr);
    }

    public static /* synthetic */ void bindLifecycleOwner$default(BaseBanner baseBanner, LifecycleOwner lifecycleOwner, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindLifecycleOwner");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        baseBanner.bindLifecycleOwner(lifecycleOwner, z);
    }

    private final void cachePosition(int position) {
        this.bannerPositionQueue.add(Integer.valueOf(position));
        if (this.bannerPositionQueue.size() > 2) {
            this.bannerPositionQueue.remove();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LifecycleObserver getObservable() {
        return (LifecycleObserver) this.observable.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseBanner noticeIndicatorPageChanged() {
        cachePosition(getCurrentPosition());
        Iterator<T> it = this.bannerControllerList.iterator();
        while (it.hasNext()) {
            ((BannerController) it.next()).onIndicatorChanged(getCurrentPosition(), getItemCount());
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.disney.wdpro.media_player_lib.banner.BaseBanner$observable$2$1] */
    public static final BaseBanner$observable$2$1 observable_delegate$lambda$5(final BaseBanner baseBanner) {
        return new DefaultLifecycleObserver() { // from class: com.disney.wdpro.media_player_lib.banner.BaseBanner$observable$2$1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                RecyclerView.LayoutManager layoutManager = this.this$0.getRecyclerView().getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.removeAndRecycleAllViews(this.this$0.getRecyclerView().new Recycler());
                }
                this.this$0.getCurrentPageView2().setAdapter(null);
                this.this$0.getLifecycleOwner().getLifecycle().removeObserver(this.this$0.getObservable());
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onPause(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.this$0.stopBanner();
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onResume(LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                this.this$0.startBanner();
            }
        };
    }

    public static /* synthetic */ BaseBanner refreshData$default(BaseBanner baseBanner, List list, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshData");
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return baseBanner.refreshData(list, i);
    }

    public static /* synthetic */ BaseBanner setAdapter$default(BaseBanner baseBanner, BaseBannerAdapter baseBannerAdapter, BannerPreloadManager bannerPreloadManager, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setAdapter");
        }
        if ((i & 2) != 0) {
            bannerPreloadManager = null;
        }
        return baseBanner.setAdapter(baseBannerAdapter, bannerPreloadManager);
    }

    public static /* synthetic */ BaseBanner setCurrentItem$default(BaseBanner baseBanner, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCurrentItem");
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        return baseBanner.setCurrentItem(i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCurrentItem$lambda$8(BaseBanner baseBanner, int i, boolean z) {
        baseBanner.currentPageView2.setCurrentItem(i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCurrentItem$lambda$9(BaseBanner baseBanner, int i, boolean z) {
        baseBanner.currentPageView2.setCurrentItem(i, z);
    }

    public static /* synthetic */ void setCurrentItemSmart$default(BaseBanner baseBanner, int i, long j, TimeInterpolator timeInterpolator, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCurrentItemSmart");
        }
        if ((i3 & 2) != 0) {
            j = 500;
        }
        long j2 = j;
        if ((i3 & 4) != 0) {
            timeInterpolator = new AccelerateDecelerateInterpolator();
        }
        TimeInterpolator timeInterpolator2 = timeInterpolator;
        if ((i3 & 8) != 0) {
            i2 = baseBanner.getWidth();
        }
        baseBanner.setCurrentItemSmart(i, j2, timeInterpolator2, i2);
    }

    public final void addController(BannerController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.bannerControllerList.add(controller);
        controller.onAttached(this);
    }

    public final void attachController(boolean replace, BannerController... controllers) {
        Intrinsics.checkNotNullParameter(controllers, "controllers");
        if (replace) {
            Iterator<T> it = this.bannerControllerList.iterator();
            while (it.hasNext()) {
                removeController((BannerController) it.next());
            }
        }
        for (BannerController bannerController : controllers) {
            addController(bannerController);
        }
    }

    public final void attachController(BannerController... controllers) {
        Intrinsics.checkNotNullParameter(controllers, "controllers");
        attachController$default(this, false, controllers, 1, null);
    }

    public final void bindLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        bindLifecycleOwner$default(this, lifecycleOwner, false, 2, null);
    }

    public final void bindLifecycleOwner(LifecycleOwner lifecycleOwner, boolean needPreload) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.lifecycleOwner = lifecycleOwner;
        if (needPreload) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.preloadManager = new BannerPreloadManager(context, lifecycleOwner);
        }
        lifecycleOwner.getLifecycle().addObserver(getObservable());
    }

    public final void clearController() {
        Iterator<T> it = this.bannerControllerList.iterator();
        while (it.hasNext()) {
            removeController((BannerController) it.next());
        }
    }

    /* JADX WARN: Incorrect return type in method signature: <T::Lcom/disney/wdpro/media_player_lib/banner/BannerController;>()TT; */
    public final /* synthetic */ BannerController findController() {
        for (Object obj : getBannerControllerList()) {
            BannerController bannerController = (BannerController) obj;
            Intrinsics.reifiedOperationMarker(3, "T");
            if (bannerController != null) {
                Intrinsics.reifiedOperationMarker(1, "T?");
                return (BannerController) obj;
            }
        }
        obj = null;
        Intrinsics.reifiedOperationMarker(1, "T?");
        return (BannerController) obj;
    }

    public final BaseBannerAdapter getAdapter() {
        return getMAdapterBase();
    }

    public final List<BannerController> getBannerControllerList() {
        return this.bannerControllerList;
    }

    public final ArrayDeque<Integer> getBannerPositionQueue() {
        return this.bannerPositionQueue;
    }

    public final ViewPager2 getCurrentPageView2() {
        return this.currentPageView2;
    }

    public final int getCurrentPosition() {
        return this.currentPageView2.getCurrentItem();
    }

    public final int getItemCount() {
        return getMAdapterBase().getItemCount();
    }

    public final LifecycleOwner getLifecycleOwner() {
        LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        if (lifecycleOwner != null) {
            return lifecycleOwner;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
        return null;
    }

    public final BaseBannerAdapter getMAdapterBase() {
        BaseBannerAdapter baseBannerAdapter = this.mAdapterBase;
        if (baseBannerAdapter != null) {
            return baseBannerAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAdapterBase");
        return null;
    }

    public final int getMaxRecycledViewsForEachType() {
        return this.maxRecycledViewsForEachType;
    }

    public final int getMaxViewCacheSize() {
        return this.maxViewCacheSize;
    }

    public final BannerPreloadManager getPreloadManager() {
        return this.preloadManager;
    }

    public final int getPreviousPosition() {
        if (this.bannerPositionQueue.isEmpty()) {
            return -1;
        }
        int currentPosition = getCurrentPosition();
        Integer last = this.bannerPositionQueue.getLast();
        if (last == null || currentPosition != last.intValue()) {
            cachePosition(getCurrentPosition());
        }
        Integer first = this.bannerPositionQueue.getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "getFirst(...)");
        return first.intValue();
    }

    public final int getRealTotalCount() {
        return getMAdapterBase().getRealTotalCount();
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final boolean isLoop() {
        return getAdapter().getIncreaseCount() > 0;
    }

    public final BaseBanner<T> refreshData(List<? extends T> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return refreshData$default(this, data, 0, 2, null);
    }

    public final BaseBanner<T> refreshData(List<? extends T> data, int startPosition) {
        Intrinsics.checkNotNullParameter(data, "data");
        getMAdapterBase().setData(data);
        if (startPosition >= 0) {
            if (getCurrentPosition() == startPosition) {
                noticeIndicatorPageChanged();
            } else {
                setCurrentItem$default(this, startPosition, false, 2, null);
            }
        }
        Iterator<T> it = this.bannerControllerList.iterator();
        while (it.hasNext()) {
            ((BannerController) it.next()).onBannerRefreshData(startPosition);
        }
        return this;
    }

    public final void removeController(BannerController controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        View controllerView = controller.getControllerView();
        if (controllerView != null) {
            removeView(controllerView);
        }
        controller.onDetach();
    }

    public final BaseBanner<T> setAdapter(BaseBannerAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return setAdapter$default(this, adapter, null, 2, null);
    }

    public final BaseBanner<T> setAdapter(BaseBannerAdapter adapter, BannerPreloadManager preloadManager) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (preloadManager == null) {
            preloadManager = this.preloadManager;
        }
        adapter.setPreloadManager(preloadManager);
        this.preloadManager = preloadManager;
        this.mAdapterBase = adapter;
        this.currentPageView2.setAdapter(getMAdapterBase());
        this.currentPageView2.post(new Runnable() { // from class: com.disney.wdpro.media_player_lib.banner.BaseBanner$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.noticeIndicatorPageChanged();
            }
        });
        return this;
    }

    public final void setBannerPositionQueue(ArrayDeque<Integer> arrayDeque) {
        Intrinsics.checkNotNullParameter(arrayDeque, "<set-?>");
        this.bannerPositionQueue = arrayDeque;
    }

    public final BaseBanner<T> setCurrentItem(int i) {
        return setCurrentItem$default(this, i, false, 2, null);
    }

    public final BaseBanner<T> setCurrentItem(final int position, final boolean smoothScroll) {
        if (this.currentPageView2.isFakeDragging()) {
            this.currentPageView2.postDelayed(new Runnable() { // from class: com.disney.wdpro.media_player_lib.banner.BaseBanner$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    BaseBanner.setCurrentItem$lambda$9(this.f$0, position, smoothScroll);
                }
            }, 200L);
            return this;
        }
        this.currentPageView2.post(new Runnable() { // from class: com.disney.wdpro.media_player_lib.banner.BaseBanner$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                BaseBanner.setCurrentItem$lambda$8(this.f$0, position, smoothScroll);
            }
        });
        return this;
    }

    public final void setCurrentItemSmart(int item, long duration, TimeInterpolator interpolator, int pagePxWidth) {
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        stopCurrentBannerItem();
        ViewExtensionKt.setCurrentItemSmart(this.currentPageView2, item, duration, interpolator, pagePxWidth);
    }

    public final void setLoop(boolean isLoop) {
        getAdapter().setIncreaseCount(isLoop ? 2 : 0);
    }

    public final void setLoopAndScrollToFirst(boolean isLoop) {
        BaseBannerAdapter adapter = getAdapter();
        int i = 0;
        if (isLoop) {
            setCurrentItem(1, false);
            i = 2;
        }
        adapter.setIncreaseCount(i);
    }

    public final void setMaxRecycledViewsForEachType(int i) {
        this.maxRecycledViewsForEachType = i;
    }

    public final void setMaxViewCacheSize(int i) {
        this.maxViewCacheSize = i;
    }

    public final BaseBanner<T> setOnClickListener(BannerClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        getMAdapterBase().setBannerClickListener(clickListener);
        return this;
    }

    public final void setPreloadManager(BannerPreloadManager bannerPreloadManager) {
        this.preloadManager = bannerPreloadManager;
    }

    public final void startBanner() {
        Iterator<T> it = this.bannerControllerList.iterator();
        while (it.hasNext()) {
            ((BannerController) it.next()).onBannerStart();
        }
    }

    public final void startCurrentBannerItem() {
        Iterator<T> it = this.bannerControllerList.iterator();
        while (it.hasNext()) {
            ((BannerController) it.next()).onStarCurrentBannerItem();
        }
    }

    public final void stopBanner() {
        Iterator<T> it = this.bannerControllerList.iterator();
        while (it.hasNext()) {
            ((BannerController) it.next()).onBannerStop();
        }
    }

    public final void stopCurrentBannerItem() {
        Iterator<T> it = this.bannerControllerList.iterator();
        while (it.hasNext()) {
            ((BannerController) it.next()).onStopCurrentBannerItem();
        }
    }
}
