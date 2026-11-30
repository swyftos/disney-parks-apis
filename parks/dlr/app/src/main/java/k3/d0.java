package k3;

import android.text.StaticLayout;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lk3/d0;", "", "<init>", "()V", "Landroid/text/StaticLayout$Builder;", "builder", "", "a", "(Landroid/text/StaticLayout$Builder;)V", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final d0 f17554a = new d0();

    private d0() {
    }

    @JvmStatic
    public static final void a(@NotNull StaticLayout.Builder builder) {
        builder.setUseBoundsForWidth(false);
    }
}
