package ak;

import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes13.dex */
public final class tb extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ ib l;
    public final /* synthetic */ View p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb(ib ibVar, View view) {
        super(1);
        this.l = ibVar;
        this.p = view;
    }

    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        o4 o4Var = this.l.a;
        o4 o4Var2 = null;
        if (o4Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            o4Var = null;
        }
        o4Var.b.h(dj.c.DEVELOPER_OVERRIDE_FEATURE_FLAGS_ENABLED, zBooleanValue);
        LinearLayout linearLayout = (LinearLayout) this.p.findViewById(uh.n.contentsquare_override_feature_flags_list);
        if (zBooleanValue) {
            ib ibVar = this.l;
            o4 o4Var3 = ibVar.a;
            if (o4Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                o4Var3 = null;
            }
            List<String> list = o4Var3.j;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                String str = (String) obj2;
                o4 o4Var4 = ibVar.a;
                if (o4Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                    o4Var4 = null;
                }
                o4Var4.getClass();
                Intrinsics.checkNotNullParameter(str, "name");
                if (o4Var4.e.d(str)) {
                    arrayList.add(obj2);
                }
            }
            Set<String> set = CollectionsKt.toSet(arrayList);
            o4 o4Var5 = ibVar.a;
            if (o4Var5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            } else {
                o4Var2 = o4Var5;
            }
            o4Var2.getClass();
            Intrinsics.checkNotNullParameter(set, "value");
            o4Var2.b.m(dj.c.DEVELOPER_OVERRIDE_FEATURE_FLAGS_STATES, set);
            this.l.h0(this.p);
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        } else if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        return Unit.INSTANCE;
    }
}
