package jm;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Ljm/h;", "", "Landroid/content/Context;", "asContext", "()Landroid/content/Context;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface h {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default Context asContext() throws UnsupportedOperationException {
        if (this instanceof Activity) {
            return (Context) this;
        }
        if (!(this instanceof Fragment)) {
            throw new UnsupportedOperationException("this must be either an Activity or a Fragment");
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        Context contextRequireContext = ((Fragment) this).requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return contextRequireContext;
    }
}
