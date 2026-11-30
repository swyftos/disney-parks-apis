package ak;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nConfigureFromDeepLink.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigureFromDeepLink.kt\ncom/contentsquare/android/analytics/internal/features/deeplink/ConfigureFromDeepLink\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
public final class r0 {

    @NotNull
    public final dj.d a;

    @NotNull
    public final cj.c b;

    public r0(@NotNull dj.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        this.a = dVar;
        this.b = new cj.c("ConfigureFromDeepLink");
    }
}
