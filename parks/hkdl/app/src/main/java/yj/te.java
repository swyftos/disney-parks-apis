package yj;

import android.view.ViewTreeObserver;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class te extends Lambda implements Function0<ViewTreeObserver.OnGlobalLayoutListener> {
    public final /* synthetic */ tf a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public te(tf tfVar) {
        super(0);
        this.a = tfVar;
    }

    public static final void b(tf tfVar) {
        Intrinsics.checkNotNullParameter(tfVar, "this$0");
        ml.c cVar = tfVar.b;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ViewTreeObserver.OnGlobalLayoutListener invoke() {
        final tf tfVar = this.a;
        return new ViewTreeObserver.OnGlobalLayoutListener() { // from class: yj.se
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                te.b(tfVar);
            }
        };
    }
}
