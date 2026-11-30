package ak;

import android.view.View;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class sl implements View.OnLayoutChangeListener {
    public final /* synthetic */ kotlinx.coroutines.p a;

    public sl(kotlinx.coroutines.p pVar) {
        this.a = pVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(@NotNull View view, int i, int i2, int i3, int i4, int i5, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.removeOnLayoutChangeListener(this);
        kotlinx.coroutines.p pVar = this.a;
        Result.Companion companion = Result.Companion;
        pVar.resumeWith(Result.constructor-impl(Unit.INSTANCE));
    }
}
