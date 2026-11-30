package yj;

import android.view.ViewTreeObserver;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class ee extends Lambda implements Function0<ViewTreeObserver.OnPreDrawListener> {
    public final /* synthetic */ tf a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee(tf tfVar) {
        super(0);
        this.a = tfVar;
    }

    public static final boolean b(tf tfVar) {
        Intrinsics.checkNotNullParameter(tfVar, "this$0");
        tfVar.a.invoke();
        return true;
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ViewTreeObserver.OnPreDrawListener invoke() {
        final tf tfVar = this.a;
        return new ViewTreeObserver.OnPreDrawListener() { // from class: yj.de
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return ee.b(tfVar);
            }
        };
    }
}
