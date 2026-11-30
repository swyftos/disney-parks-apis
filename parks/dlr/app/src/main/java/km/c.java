package km;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import java.util.Optional;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\r¨\u0006\u000e"}, d2 = {"Lkm/c;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Ljava/util/Optional;", "Lkm/b;", "screenReporter", "<init>", "(Ljava/util/Optional;)V", "Landroidx/lifecycle/e0;", "owner", "", "a", "(Landroidx/lifecycle/e0;)V", "onResume", "Ljava/util/Optional;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements DefaultLifecycleObserver {

    @NotNull
    private final Optional<b> screenReporter;

    @Inject
    public c(@NotNull Optional<b> optional) {
        Intrinsics.checkNotNullParameter(optional, "screenReporter");
        this.screenReporter = optional;
    }

    private final void a(e0 owner) {
        a aVar = owner instanceof a ? (a) owner : null;
        if (aVar != null && this.screenReporter.isPresent() && aVar.isScreenNameAutoSent()) {
            this.screenReporter.get().a(aVar.getScreenKey(), aVar.getDynamicScreenKey(), aVar.getDynamicScreenId());
        }
    }

    public /* bridge */ void onCreate(@NotNull e0 e0Var) {
        super.onCreate(e0Var);
    }

    public /* bridge */ void onDestroy(@NotNull e0 e0Var) {
        super.onDestroy(e0Var);
    }

    public /* bridge */ void onPause(@NotNull e0 e0Var) {
        super.onPause(e0Var);
    }

    public void onResume(@NotNull e0 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onResume(owner);
        a(owner);
    }

    public /* bridge */ void onStart(@NotNull e0 e0Var) {
        super.onStart(e0Var);
    }

    public /* bridge */ void onStop(@NotNull e0 e0Var) {
        super.onStop(e0Var);
    }
}
