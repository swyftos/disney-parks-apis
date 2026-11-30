package com.disney.wdpro.facilityui.search;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import com.disney.wdpro.facilityui.g2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/facilityui/search/f;", "", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final long DURATION = 700;
    private static final float STIFFNESS = 146.0f;
    private static final float DAMPENING_RATIO = 0.9f;
    private static final long SEPARATOR_START_DELAY = 400;
    private static final long SEPARATOR_DURATION = 300;
    private static final long SEPARATOR_LEAVE_DURATION = 100;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.search.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0010\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\u0014\u0010\u0019\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/facilityui/search/f$a;", "", "<init>", "()V", "Landroid/view/View;", "view", "Ln5/i;", "g", "(Landroid/view/View;)Ln5/i;", "separator", "cancelButton", "Landroid/content/res/Resources;", "resources", "", "c", "(Landroid/view/View;Landroid/view/View;Landroid/content/res/Resources;)V", "f", "", "DURATION", "J", "", "STIFFNESS", "F", "DAMPENING_RATIO", "SEPARATOR_START_DELAY", "SEPARATOR_DURATION", "SEPARATOR_LEAVE_DURATION", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(View view) {
            f.INSTANCE.g(view).q();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(View view) {
            f.INSTANCE.g(view).q();
        }

        private final n5.i g(View view) {
            n5.i iVar = new n5.i(view, n5.e.n, 0.0f);
            iVar.v().f(f.DAMPENING_RATIO);
            iVar.v().h(f.STIFFNESS);
            return iVar;
        }

        public final void c(@NotNull final View separator, @NotNull final View cancelButton, @NotNull Resources resources) {
            Intrinsics.checkNotNullParameter(separator, "separator");
            Intrinsics.checkNotNullParameter(cancelButton, "cancelButton");
            Intrinsics.checkNotNullParameter(resources, "resources");
            float dimension = resources.getDimension(g2.search_bar_seperator_translationX);
            float dimension2 = resources.getDimension(g2.search_cancel_button_translationX);
            separator.setTranslationX(dimension);
            separator.setAlpha(0.0f);
            separator.setVisibility(0);
            separator.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.search.d
                @Override // java.lang.Runnable
                public final void run() {
                    f.Companion.d(separator);
                }
            }, f.SEPARATOR_START_DELAY);
            separator.animate().alpha(1.0f).setDuration(f.SEPARATOR_DURATION).setStartDelay(f.SEPARATOR_START_DELAY).start();
            cancelButton.setTranslationX(dimension2);
            cancelButton.setVisibility(0);
            cancelButton.setAlpha(0.0f);
            cancelButton.postDelayed(new Runnable() { // from class: com.disney.wdpro.facilityui.search.e
                @Override // java.lang.Runnable
                public final void run() {
                    f.Companion.e(cancelButton);
                }
            }, f.SEPARATOR_START_DELAY);
            cancelButton.animate().alpha(1.0f).setDuration(f.DURATION).setStartDelay(f.SEPARATOR_START_DELAY).start();
        }

        public final void f(@NotNull View separator, @NotNull View cancelButton, @NotNull Resources resources) {
            Intrinsics.checkNotNullParameter(separator, "separator");
            Intrinsics.checkNotNullParameter(cancelButton, "cancelButton");
            Intrinsics.checkNotNullParameter(resources, "resources");
            float dimension = resources.getDimension(g2.search_bar_seperator_translationX);
            float dimension2 = resources.getDimension(g2.search_cancel_button_translationX);
            separator.animate().setStartDelay(0L).setDuration(f.SEPARATOR_LEAVE_DURATION).alpha(0.0f).translationX(dimension).start();
            cancelButton.animate().setInterpolator(new AccelerateInterpolator()).setDuration(f.DURATION).alpha(0.0f).translationX(dimension2).start();
        }

        private Companion() {
        }
    }
}
