package apptentive.com.android.ui;

import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lapptentive/com/android/ui/q;", "Landroidx/lifecycle/u1$c;", "Lkotlin/Function0;", "Landroidx/lifecycle/r1;", "factory", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "b", "Lkotlin/jvm/functions/Function0;", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class q implements u1.c {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Function0<r1> factory;

    public q(@NotNull Function0<? extends r1> function0) {
        Intrinsics.checkNotNullParameter(function0, "factory");
        this.factory = function0;
    }

    @NotNull
    public <T extends r1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        T t = (T) this.factory.invoke();
        Intrinsics.checkNotNull(t, "null cannot be cast to non-null type T of apptentive.com.android.ui.ViewModelFactory.create");
        return t;
    }
}
