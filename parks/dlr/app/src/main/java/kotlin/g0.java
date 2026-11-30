package kotlin;

import android.content.Context;
import android.os.Bundle;
import androidx.view.u;
import com.disney.wdpro.analytics.f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z8.g;
import z8.h;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0015\b\u0016\u0012\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\u0004\u0010\tJ\u0011\u0010\n\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0014\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\n\u0010\u0016\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010 \u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010$\u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0019\u0010\u0016\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000b¨\u0006%"}, d2 = {"Lu8/g0;", "", "Lu8/f0;", "entry", "<init>", "(Lu8/f0;)V", "Landroid/os/Bundle;", "Landroidx/savedstate/SavedState;", f.KEY_TRACK_STATE, "(Landroid/os/Bundle;)V", "f", "()Landroid/os/Bundle;", "Lz8/h;", "context", "Lu8/k1;", "destination", "Landroidx/lifecycle/u$b;", "hostLifecycleState", "Lu8/s0;", "viewModel", "d", "(Lz8/h;Lu8/k1;Landroidx/lifecycle/u$b;Lu8/s0;)Lu8/f0;", "args", "e", "(Landroid/os/Bundle;Lz8/h;)Landroid/os/Bundle;", "Lz8/g;", "a", "Lz8/g;", "impl", "", "c", "()Ljava/lang/String;", "id", "", "b", "()I", "destinationId", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavBackStackEntryState.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavBackStackEntryState.android.kt\nandroidx/navigation/NavBackStackEntryState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
public final class g0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final g impl;

    public g0(@NotNull f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "entry");
        this.impl = new g(f0Var, f0Var.getDestination().o());
    }

    @Nullable
    public final Bundle a() {
        return this.impl.getArgs();
    }

    public final int b() {
        return this.impl.getDestinationId();
    }

    @NotNull
    public final String c() {
        return this.impl.getId();
    }

    @NotNull
    public final f0 d(@NotNull h context, @NotNull k1 destination, @NotNull u.b hostLifecycleState, @Nullable s0 viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(hostLifecycleState, "hostLifecycleState");
        Bundle bundleA = a();
        return this.impl.d(context, destination, bundleA != null ? e(bundleA, context) : null, hostLifecycleState, viewModel);
    }

    @Nullable
    public final Bundle e(@NotNull Bundle args, @NotNull h context) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = context.getContext();
        args.setClassLoader(context2 != null ? context2.getClassLoader() : null);
        return args;
    }

    @NotNull
    public final Bundle f() {
        return this.impl.e();
    }

    public g0(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, f.KEY_TRACK_STATE);
        bundle.setClassLoader(g0.class.getClassLoader());
        this.impl = new g(bundle);
    }
}
