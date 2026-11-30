package v00;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class i {
    public static ImageView a(Context context, View.OnClickListener onClickListener) {
        ImageView imageView = new ImageView(context);
        imageView.setImageDrawable(context.getResources().getDrawable(rx.d.plus_icon_48, context.getTheme()));
        imageView.setOnClickListener(onClickListener);
        imageView.setContentDescription(context.getString(rx.j.opp_dine_accessibility_new_order_button));
        return imageView;
    }

    public static void b(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.setScaleType(ImageView.ScaleType.FIT_CENTER);
    }
}
