package j2;

import androidx.compose.ui.e;
import apptentive.com.android.feedback.Apptentive;
import com.airbnb.lottie.compose.LottieAnimationSizeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a#\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/e;", "", "width", "height", "a", "(Landroidx/compose/ui/e;II)Landroidx/compose/ui/e;", "lottie-compose_release"}, k = 2, mv = {1, 9, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public final class g {
    @NotNull
    public static final e a(@NotNull e eVar, int i, int i2) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return eVar.then(new LottieAnimationSizeElement(i, i2));
    }
}
