package yj;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class lb extends Lambda implements Function1<View, ma.a> {
    public final /* synthetic */ ma a;
    public final /* synthetic */ RecyclerView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb(ma maVar, RecyclerView recyclerView) {
        super(1);
        this.a = maVar;
        this.b = recyclerView;
    }

    public final Object invoke(Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        view.getLocationOnScreen(this.a.h);
        int iX0 = this.b.x0(view);
        int[] iArr = this.a.h;
        int i = iArr[0];
        return new ma.a(view, iX0, new Rect(i, iArr[1], view.getWidth() + i, view.getHeight() + this.a.h[1]));
    }
}
