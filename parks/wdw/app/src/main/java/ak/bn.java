package ak;

import android.graphics.Rect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class bn extends Lambda implements Function1<ui.e, Boolean> {
    public final /* synthetic */ vl.a l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(vl.a aVar) {
        super(1);
        this.l = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public final Object invoke(Object obj) {
        boolean z;
        ui.e eVar = (ui.e) obj;
        Intrinsics.checkNotNullParameter(eVar, "child");
        if (eVar.getExcludeFromGestureRecognition()) {
            z = false;
        } else {
            Rect bounds = eVar.getBounds();
            vl.a aVar = this.l;
            if (bounds.contains(aVar.b, aVar.c)) {
                z = true;
            } else {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }
}
