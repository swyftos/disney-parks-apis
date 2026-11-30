package com.disney.wdpro.photopasslib.ui.view;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.photopasslib.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/view/PhotoPassMediaDetailPageTransformer;", "Landroidx/viewpager2/widget/ViewPager2$k;", "<init>", "()V", "Landroid/view/View;", "page", "", "position", "", "transformPage", "(Landroid/view/View;F)V", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassMediaDetailPageTransformer implements ViewPager2.k {
    public static final int $stable = 0;

    public void transformPage(@NotNull View page, float position) {
        Intrinsics.checkNotNullParameter(page, "page");
        ScalableImageView scalableImageView = (ScalableImageView) page.findViewById(R.id.imgDetailMediaItem);
        VideoCardView videoCardView = (VideoCardView) page.findViewById(R.id.detail_media_video_card);
        ImageButton imageButton = (ImageButton) page.findViewById(R.id.detail_view_close_button);
        LinearLayout linearLayout = (LinearLayout) page.findViewById(R.id.detail_buttons_container);
        float f = position == 0.0f ? 1.0f : 0.0f;
        if (imageButton != null) {
            imageButton.setAlpha(f);
        }
        if (linearLayout != null) {
            linearLayout.setAlpha(f);
        }
        float fAbs = 1.0f - Math.abs(position);
        if (scalableImageView != null) {
            scalableImageView.setAlpha(fAbs);
        }
        if (videoCardView != null) {
            videoCardView.setAlpha(fAbs);
        }
    }
}
