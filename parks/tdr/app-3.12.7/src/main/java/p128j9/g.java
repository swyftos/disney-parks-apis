package p128j9;

import K8.J;
import androidx.appcompat.app.c;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: LoadingActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00058&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lj9/g;", "", "Lza/G;", "q", "()V", "LK8/J;", "s", "()LK8/J;", "W", "(LK8/J;)V", "loadingDialogFragment", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface g {

    /* JADX INFO: compiled from: LoadingActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static void a(g gVar) {
            J loadingDialogFragment = gVar.getLoadingDialogFragment();
            if (loadingDialogFragment != null) {
                loadingDialogFragment.N(true);
            }
            gVar.W(null);
        }

        public static void b(g gVar, c activity) {
            C4448t.f(activity, "activity");
            if (gVar.getLoadingDialogFragment() == null) {
                gVar.W(J.INSTANCE.a());
                J loadingDialogFragment = gVar.getLoadingDialogFragment();
                if (loadingDialogFragment != null) {
                    loadingDialogFragment.L(activity.getSupportFragmentManager(), "LoadingBlurDialogFragment");
                }
            }
        }
    }

    void W(J j10);

    void q();

    /* JADX INFO: renamed from: s */
    J getLoadingDialogFragment();
}
