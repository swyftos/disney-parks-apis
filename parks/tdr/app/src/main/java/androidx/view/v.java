package androidx.view;

import android.view.Window;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import p123z0.e;

/* JADX INFO: compiled from: EdgeToEdge.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/activity/v;", "Landroidx/activity/u;", "<init>", "()V", "Landroid/view/Window;", "window", "Lza/G;", "a", "(Landroid/view/Window;)V", "activity_release"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
final class v extends u {
    @Override // androidx.view.t, androidx.view.w, androidx.view.x
    public void a(Window window) {
        t.f(window, "window");
        window.getAttributes().layoutInDisplayCutoutMode = 3;
    }
}
