package yj;

import android.view.View;
import java.util.ArrayList;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a1 implements m6 {
    public static final le b = new le(new ze());
    public final String a;

    public a1(View view, si.e eVar) {
        Intrinsics.checkNotNullParameter(view, "containerView");
        Intrinsics.checkNotNullParameter(eVar, "view");
        String strA = b.a(view);
        Intrinsics.checkNotNullParameter(eVar, "view");
        ArrayList arrayList = new ArrayList();
        o0.a(eVar, arrayList);
        this.a = ArraysKt.joinToString$default(new String[]{strA, CollectionsKt.joinToString$default(arrayList, ">", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)}, ">", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @Override // yj.m6
    public final String a() {
        return this.a;
    }
}
