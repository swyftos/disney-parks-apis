package androidx.p000activity;

import androidx.lifecycle.e0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a@\u0010\n\u001a\u00020\u0006*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/activity/t0;", "Landroidx/lifecycle/e0;", "owner", "", "enabled", "Lkotlin/Function1;", "Landroidx/activity/o0;", "", "Lkotlin/ExtensionFunctionType;", "onBackPressed", "a", "(Landroidx/activity/t0;Landroidx/lifecycle/e0;ZLkotlin/jvm/functions/Function1;)Landroidx/activity/o0;", "activity"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class u0 {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/activity/u0$a", "Landroidx/activity/o0;", "", "handleOnBackPressed", "()V", "activity"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends o0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function1<o0, Unit> f816a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(boolean z5, Function1<? super o0, Unit> function1) {
            super(z5);
            this.f816a = function1;
        }

        @Override // androidx.p000activity.o0
        public void handleOnBackPressed() {
            this.f816a.invoke(this);
        }
    }

    @NotNull
    public static final o0 a(@NotNull t0 t0Var, @Nullable e0 e0Var, boolean z5, @NotNull Function1<? super o0, Unit> function1) {
        Intrinsics.checkNotNullParameter(t0Var, "<this>");
        Intrinsics.checkNotNullParameter(function1, "onBackPressed");
        a aVar = new a(z5, function1);
        if (e0Var != null) {
            t0Var.g(e0Var, aVar);
            return aVar;
        }
        t0Var.f(aVar);
        return aVar;
    }

    public static /* synthetic */ o0 b(t0 t0Var, e0 e0Var, boolean z5, Function1 function1, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            e0Var = null;
        }
        if ((i6 & 2) != 0) {
            z5 = true;
        }
        return a(t0Var, e0Var, z5, function1);
    }
}
