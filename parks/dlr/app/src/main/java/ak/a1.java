package ak;

import android.view.View;
import java.util.ArrayList;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class a1 implements m6 {

    @NotNull
    public static final le b = new le(new ze());

    @NotNull
    public final String a;

    public a1(@NotNull View view, @NotNull ui.e eVar) {
        Intrinsics.checkNotNullParameter(view, "containerView");
        Intrinsics.checkNotNullParameter(eVar, "view");
        String strA = b.a(view);
        Intrinsics.checkNotNullParameter(eVar, "view");
        ArrayList arrayList = new ArrayList();
        o0.a(eVar, arrayList);
        this.a = ArraysKt.joinToString$default(new String[]{strA, CollectionsKt.joinToString$default(arrayList, ">", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)}, ">", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @Override // ak.m6
    @NotNull
    public final String a() {
        return this.a;
    }
}
