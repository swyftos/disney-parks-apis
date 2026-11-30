package ak;

import android.view.ViewTreeObserver;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class te extends Lambda implements Function0<ViewTreeObserver.OnGlobalLayoutListener> {
    public final /* synthetic */ tf l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te(tf tfVar) {
        super(0);
        this.l = tfVar;
    }

    public static final void g(tf tfVar) {
        Intrinsics.checkNotNullParameter(tfVar, "this$0");
        ml.c cVar = tfVar.b;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final ViewTreeObserver.OnGlobalLayoutListener invoke() {
        final tf tfVar = this.l;
        return new ViewTreeObserver.OnGlobalLayoutListener() { // from class: ak.se
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                te.g(tfVar);
            }
        };
    }
}
