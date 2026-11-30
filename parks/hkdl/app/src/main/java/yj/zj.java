package yj;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nSrmHttpClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SrmHttpClient.kt\ncom/contentsquare/android/internal/features/srm/SrmHttpClient\n+ 2 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n*L\n1#1,86:1\n113#2:87\n96#3:88\n*S KotlinDebug\n*F\n+ 1 SrmHttpClient.kt\ncom/contentsquare/android/internal/features/srm/SrmHttpClient\n*L\n44#1:87\n52#1:88\n*E\n"})
public final class zj {
    public final zi.a a;
    public final xi.b b;
    public final aj.c c;
    public final Lazy d;

    @JvmOverloads
    public zj(xi.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        zi.a aVar = new zi.a();
        Intrinsics.checkNotNullParameter(aVar, "httpConnection");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        this.a = aVar;
        this.b = bVar;
        this.c = new aj.c("SrmHttpClient");
        this.d = LazyKt.lazy(new nj(this));
    }
}
