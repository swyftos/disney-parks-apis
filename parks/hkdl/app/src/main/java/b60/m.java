package b60;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR2\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lb60/m;", "Lb60/j;", "<init>", "()V", "", "b", "Lb60/h;", "lottieAnimation", "a", "(Lb60/h;)V", "Ljava/util/ArrayList;", "Lb60/k;", "Lkotlin/collections/ArrayList;", "lottieAnimations", "Ljava/util/ArrayList;", "getLottieAnimations", "()Ljava/util/ArrayList;", "setLottieAnimations", "(Ljava/util/ArrayList;)V", "", "currentLoad", "I", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class m implements j {
    private int currentLoad;
    private ArrayList<k> lottieAnimations = new ArrayList<>();

    @Override // b60.j
    public void a(h lottieAnimation) {
        Intrinsics.checkNotNullParameter(lottieAnimation, "lottieAnimation");
        if (lottieAnimation instanceof k) {
            this.currentLoad++;
            b();
        }
    }

    public final void b() {
        if (this.currentLoad < this.lottieAnimations.size()) {
            this.lottieAnimations.get(this.currentLoad).e();
        }
    }
}
