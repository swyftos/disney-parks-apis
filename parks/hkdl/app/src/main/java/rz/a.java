package rz;

import com.airbnb.lottie.LottieAnimationView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import yx.f;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/airbnb/lottie/LottieAnimationView;", "", "url", "Lyx/f$c;", "listener", "", "a", "(Lcom/airbnb/lottie/LottieAnimationView;Ljava/lang/String;Lyx/f$c;)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class a {
    public static final void a(LottieAnimationView lottieAnimationView, String str, f.c cVar) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        if (str != null && str.length() > 0) {
            f.i(str).c(new f.e("lottie_anim/opp_menu_default.json", false, 0, 6, null)).b(cVar).a(lottieAnimationView);
            return;
        }
        lottieAnimationView.setAnimation("lottie_anim/opp_menu_default.json");
        if (cVar != null) {
            cVar.onError(str);
        }
    }
}
