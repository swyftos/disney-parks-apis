package ak;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nSrmHttpClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SrmHttpClient.kt\ncom/contentsquare/android/internal/features/srm/SrmHttpClient\n+ 2 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n*L\n1#1,86:1\n113#2:87\n96#3:88\n*S KotlinDebug\n*F\n+ 1 SrmHttpClient.kt\ncom/contentsquare/android/internal/features/srm/SrmHttpClient\n*L\n44#1:87\n52#1:88\n*E\n"})
public final class zj {

    @NotNull
    public final bj.a a;

    @NotNull
    public final zi.b b;

    @NotNull
    public final cj.c c;

    @NotNull
    public final Lazy d;

    @JvmOverloads
    public zj(@NotNull zi.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        bj.a aVar = new bj.a();
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        this.a = aVar;
        this.b = bVar;
        this.c = new cj.c("SrmHttpClient");
        this.d = LazyKt.lazy(new nj(this));
    }
}
