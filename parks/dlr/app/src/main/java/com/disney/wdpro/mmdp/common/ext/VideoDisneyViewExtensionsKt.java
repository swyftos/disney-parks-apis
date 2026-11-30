package com.disney.wdpro.mmdp.common.ext;

import com.disney.wdpro.mmdp.data.model.common.MmdpAnimationRepeatMode;
import com.disney.wdpro.support.widget.video.VideoDisneyView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¨\u0006\u0007"}, d2 = {"initAndPlay", "", "Lcom/disney/wdpro/support/widget/video/VideoDisneyView;", "url", "", "repeatMode", "Lcom/disney/wdpro/mmdp/data/model/common/MmdpAnimationRepeatMode;", "mmdp-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class VideoDisneyViewExtensionsKt {
    public static final void initAndPlay(@NotNull VideoDisneyView videoDisneyView, @NotNull String str, @NotNull MmdpAnimationRepeatMode mmdpAnimationRepeatMode) {
        Intrinsics.checkNotNullParameter(videoDisneyView, "<this>");
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(mmdpAnimationRepeatMode, "repeatMode");
        videoDisneyView.j(new com.disney.wdpro.support.widget.video.a.a(str).b(mmdpAnimationRepeatMode == MmdpAnimationRepeatMode.ONCE ? com.disney.wdpro.support.widget.video.d.ONE : com.disney.wdpro.support.widget.video.d.LOOP).a());
        videoDisneyView.play();
    }
}
