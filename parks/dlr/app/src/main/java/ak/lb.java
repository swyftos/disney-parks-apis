package ak;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class lb extends Lambda implements Function1<View, ma.a> {
    public final /* synthetic */ ma l;
    public final /* synthetic */ RecyclerView p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb(ma maVar, RecyclerView recyclerView) {
        super(1);
        this.l = maVar;
        this.p = recyclerView;
    }

    public final Object invoke(Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        view.getLocationOnScreen(this.l.h);
        int childAdapterPosition = this.p.getChildAdapterPosition(view);
        int[] iArr = this.l.h;
        int i = iArr[0];
        return new ma.a(view, childAdapterPosition, new Rect(i, iArr[1], view.getWidth() + i, view.getHeight() + this.l.h[1]));
    }
}
