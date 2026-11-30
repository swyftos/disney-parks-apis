package b60;

import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/airbnb/lottie/LottieAnimationView;", "", "url", "", "autoPlay", "", "a", "(Lcom/airbnb/lottie/LottieAnimationView;Ljava/lang/String;Z)V", "recommender-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class g {
    public static final void a(LottieAnimationView lottieAnimationView, String str, boolean z) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        if (str == null || str.length() <= 0) {
            lottieAnimationView.setAnimation("lottie_anim/tab_menu_default.json");
        } else {
            f.i(str).b(z).a(lottieAnimationView);
        }
    }

    public static /* synthetic */ void b(LottieAnimationView lottieAnimationView, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        a(lottieAnimationView, str, z);
    }
}
