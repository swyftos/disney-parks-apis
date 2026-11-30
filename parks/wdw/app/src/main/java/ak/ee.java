package ak;

import android.view.ViewTreeObserver;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ee extends Lambda implements Function0<ViewTreeObserver.OnPreDrawListener> {
    public final /* synthetic */ tf l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee(tf tfVar) {
        super(0);
        this.l = tfVar;
    }

    public static final boolean g(tf tfVar) {
        Intrinsics.checkNotNullParameter(tfVar, "this$0");
        tfVar.a.invoke();
        return true;
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final ViewTreeObserver.OnPreDrawListener invoke() {
        final tf tfVar = this.l;
        return new ViewTreeObserver.OnPreDrawListener() { // from class: ak.de
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return ee.g(tfVar);
            }
        };
    }
}
