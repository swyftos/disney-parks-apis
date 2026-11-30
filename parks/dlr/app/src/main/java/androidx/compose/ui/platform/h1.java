package androidx.compose.ui.platform;

import android.view.View;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/ui/platform/h1;", "Lo2/a;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "Lo2/b;", "hapticFeedbackType", "", "a", "(I)V", "Landroid/view/View;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h1 implements o2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final View view;

    public h1(@NotNull View view) {
        this.view = view;
    }

    @Override // o2.a
    public void a(int hapticFeedbackType) {
        o2.b.Companion companion = o2.b.INSTANCE;
        if (o2.b.b(hapticFeedbackType, companion.a())) {
            this.view.performHapticFeedback(16);
            return;
        }
        if (o2.b.b(hapticFeedbackType, companion.b())) {
            this.view.performHapticFeedback(6);
            return;
        }
        if (o2.b.b(hapticFeedbackType, companion.c())) {
            this.view.performHapticFeedback(13);
            return;
        }
        if (o2.b.b(hapticFeedbackType, companion.d())) {
            this.view.performHapticFeedback(23);
            return;
        }
        if (o2.b.b(hapticFeedbackType, companion.e())) {
            this.view.performHapticFeedback(3);
            return;
        }
        if (o2.b.b(hapticFeedbackType, companion.f())) {
            this.view.performHapticFeedback(0);
            return;
        }
        if (o2.b.b(hapticFeedbackType, companion.g())) {
            this.view.performHapticFeedback(17);
            return;
        }
        if (o2.b.b(hapticFeedbackType, companion.h())) {
            this.view.performHapticFeedback(27);
            return;
        }
        if (o2.b.b(hapticFeedbackType, companion.i())) {
            this.view.performHapticFeedback(26);
            return;
        }
        if (o2.b.b(hapticFeedbackType, companion.j())) {
            this.view.performHapticFeedback(9);
            return;
        }
        if (o2.b.b(hapticFeedbackType, companion.k())) {
            this.view.performHapticFeedback(22);
        } else if (o2.b.b(hapticFeedbackType, companion.l())) {
            this.view.performHapticFeedback(21);
        } else if (o2.b.b(hapticFeedbackType, companion.m())) {
            this.view.performHapticFeedback(1);
        }
    }
}
