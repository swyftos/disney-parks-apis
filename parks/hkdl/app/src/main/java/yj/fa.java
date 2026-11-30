package yj;

import android.view.View;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class fa extends Lambda implements Function2<View, q8, Unit> {
    public final /* synthetic */ ArrayList a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(ArrayList arrayList) {
        super(2);
        this.a = arrayList;
    }

    public final Object invoke(Object obj, Object obj2) {
        q8 q8Var = (q8) obj2;
        Intrinsics.checkNotNullParameter((View) obj, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(q8Var, BodyData.TYPE_JSON);
        if (q8Var.i == q8.a.ANDROID_COMPOSE_VIEW) {
            this.a.add(q8Var);
        }
        return Unit.INSTANCE;
    }
}
