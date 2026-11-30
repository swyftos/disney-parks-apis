package com.disney.wdpro.ma.support.assets.view.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.R;
import com.disney.wdpro.ma.support.assets.databinding.MaSimpleVideoViewBinding;
import com.disney.wdpro.ma.support.assets.view.support.VideoMediaStreamListenerAdapter;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.support.widget.video.a;
import com.disney.wdpro.support.widget.video.d;
import com.disney.wdpro.support.widget.video.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000[\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\b\u0004*\u0001$\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u001d\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00110!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/video/MASimpleVideoView;", "Landroid/widget/FrameLayout;", "Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;", "loopMode", "Lcom/disney/wdpro/support/widget/video/d;", "mapVideoDisneyViewRepeatMode", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoLoopMode;)Lcom/disney/wdpro/support/widget/video/d;", "Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAVideoPlaybackEventsObserver;", "observer", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "addObserver", "(Lcom/disney/wdpro/ma/support/assets/view/video/MAVideoView$MAVideoPlaybackEventsObserver;)V", "removeObserver", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoAsset;", "videoAsset", "play", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAVideoAsset;)V", "stop", "()V", "onDetachedFromWindow", "Lcom/disney/wdpro/ma/support/assets/databinding/MaSimpleVideoViewBinding;", "binding", "Lcom/disney/wdpro/ma/support/assets/databinding/MaSimpleVideoViewBinding;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "observers", "Ljava/util/List;", "com/disney/wdpro/ma/support/assets/view/video/MASimpleVideoView$videoMediaStreamListener$1", "videoMediaStreamListener", "Lcom/disney/wdpro/ma/support/assets/view/video/MASimpleVideoView$videoMediaStreamListener$1;", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MASimpleVideoView extends FrameLayout implements MAVideoView {

    @NotNull
    private MaSimpleVideoViewBinding binding;

    @NotNull
    private final List<MAVideoView.MAVideoPlaybackEventsObserver> observers;

    @NotNull
    private final MASimpleVideoView$videoMediaStreamListener$1 videoMediaStreamListener;

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MAAssetType.MAVideoLoopMode.values().length];
            try {
                iArr[MAAssetType.MAVideoLoopMode.ONCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MAAssetType.MAVideoLoopMode.LOOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MASimpleVideoView(@NotNull Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final d mapVideoDisneyViewRepeatMode(MAAssetType.MAVideoLoopMode loopMode) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[loopMode.ordinal()];
        if (i == 1) {
            return d.ONE;
        }
        if (i == 2) {
            return d.LOOP;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.disney.wdpro.ma.support.assets.view.video.MAVideoView
    public void addObserver(@NotNull MAVideoView.MAVideoPlaybackEventsObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.observers.add(observer);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.observers.clear();
        this.binding.disneyVideoView.setVideoMediaStreamListener((l) null);
        super.onDetachedFromWindow();
    }

    @Override // com.disney.wdpro.ma.support.assets.view.video.MAVideoView
    public void play(@NotNull MAAssetType.MAVideoAsset videoAsset) {
        Intrinsics.checkNotNullParameter(videoAsset, "videoAsset");
        this.binding.disneyVideoView.j(new a.a(videoAsset.getUrl()).b(mapVideoDisneyViewRepeatMode(videoAsset.getLoopMode())).a());
        this.binding.disneyVideoView.setVideoMediaStreamListener(this.videoMediaStreamListener);
        this.binding.disneyVideoView.play();
    }

    @Override // com.disney.wdpro.ma.support.assets.view.video.MAVideoView
    public void removeObserver(@NotNull MAVideoView.MAVideoPlaybackEventsObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.observers.remove(observer);
    }

    @Override // com.disney.wdpro.ma.support.assets.view.video.MAVideoView
    public void stop() {
        this.binding.disneyVideoView.pause();
        this.binding.disneyVideoView.release();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MASimpleVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MASimpleVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.disney.wdpro.ma.support.assets.view.video.MASimpleVideoView$videoMediaStreamListener$1] */
    @JvmOverloads
    public MASimpleVideoView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.observers = new ArrayList();
        this.videoMediaStreamListener = new VideoMediaStreamListenerAdapter() { // from class: com.disney.wdpro.ma.support.assets.view.video.MASimpleVideoView$videoMediaStreamListener$1
            @Override // com.disney.wdpro.ma.support.assets.view.support.VideoMediaStreamListenerAdapter
            public void onPlaybackError() {
                Iterator it = this.this$0.observers.iterator();
                while (it.hasNext()) {
                    ((MAVideoView.MAVideoPlaybackEventsObserver) it.next()).onPlaybackEvent(new MAVideoView.MAPlaybackEvents.Error(new MAVideoView.MAUnableToPlayVideo()));
                }
            }

            @Override // com.disney.wdpro.ma.support.assets.view.support.VideoMediaStreamListenerAdapter
            public void onVideoStateEnded() {
                Iterator it = this.this$0.observers.iterator();
                while (it.hasNext()) {
                    ((MAVideoView.MAVideoPlaybackEventsObserver) it.next()).onPlaybackEvent(MAVideoView.MAPlaybackEvents.Ended.INSTANCE);
                }
            }

            @Override // com.disney.wdpro.ma.support.assets.view.support.VideoMediaStreamListenerAdapter
            public void onVideoStateStarted() {
                Iterator it = this.this$0.observers.iterator();
                while (it.hasNext()) {
                    ((MAVideoView.MAVideoPlaybackEventsObserver) it.next()).onPlaybackEvent(MAVideoView.MAPlaybackEvents.Started.INSTANCE);
                }
            }
        };
        MaSimpleVideoViewBinding maSimpleVideoViewBindingInflate = MaSimpleVideoViewBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(maSimpleVideoViewBindingInflate, "inflate(...)");
        this.binding = maSimpleVideoViewBindingInflate;
        LayoutInflater.from(context).inflate(R.layout.ma_simple_video_view, this);
    }

    public /* synthetic */ MASimpleVideoView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
