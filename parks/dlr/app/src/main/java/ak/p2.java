package ak;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nScreenView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenView.kt\ncom/contentsquare/android/analytics/internal/model/data/ScreenView\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,21:1\n26#2:22\n*S KotlinDebug\n*F\n+ 1 ScreenView.kt\ncom/contentsquare/android/analytics/internal/model/data/ScreenView\n*L\n18#1:22\n*E\n"})
public final class p2 {

    @NotNull
    public final String a;

    @NotNull
    public final ei.a[] b;
    public final boolean c;

    @Nullable
    public final Long d;

    public p2(String str, ei.a[] aVarArr, boolean z, Long l, int i) {
        aVarArr = (i & 2) != 0 ? new ei.a[0] : aVarArr;
        z = (i & 4) != 0 ? false : z;
        l = (i & 8) != 0 ? null : l;
        Intrinsics.checkNotNullParameter(str, "screenName");
        Intrinsics.checkNotNullParameter(aVarArr, "customVars");
        this.a = str;
        this.b = aVarArr;
        this.c = z;
        this.d = l;
    }
}
