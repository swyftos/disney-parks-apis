package yj;

import com.contentsquare.android.internal.features.srm.SrmKeysCache;
import java.util.LinkedHashSet;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nStaticResourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticResourceManager.kt\ncom/contentsquare/android/internal/features/srm/StaticResourceManager\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,133:1\n1295#2,2:134\n*S KotlinDebug\n*F\n+ 1 StaticResourceManager.kt\ncom/contentsquare/android/internal/features/srm/StaticResourceManager\n*L\n91#1:134,2\n*E\n"})
public final class m0 {
    public final zj a;
    public final SrmKeysCache b;
    public final yi c;
    public final int d;
    public final xi.b e;
    public final aj.c f;
    public final am g;
    public final kotlinx.coroutines.p0 h;
    public final LinkedHashSet i;

    @JvmOverloads
    public m0(zj zjVar, SrmKeysCache srmKeysCache, yi yiVar, xi.b bVar, ej.d dVar) {
        Intrinsics.checkNotNullParameter(zjVar, "srmHttpClient");
        Intrinsics.checkNotNullParameter(srmKeysCache, "srmKeysCache");
        Intrinsics.checkNotNullParameter(yiVar, "srmFileStorage");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        Intrinsics.checkNotNullParameter(dVar, "buildInformation");
        aj.c cVar = new aj.c("StaticResourceManager");
        am amVar = new am(dVar.d());
        Intrinsics.checkNotNullParameter(zjVar, "srmHttpClient");
        Intrinsics.checkNotNullParameter(srmKeysCache, "srmKeysCache");
        Intrinsics.checkNotNullParameter(yiVar, "srmFileStorage");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        Intrinsics.checkNotNullParameter(dVar, "buildInformation");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        Intrinsics.checkNotNullParameter(amVar, "splitter");
        this.a = zjVar;
        this.b = srmKeysCache;
        this.c = yiVar;
        this.d = 1;
        this.e = bVar;
        this.f = cVar;
        this.g = amVar;
        this.h = kotlinx.coroutines.q0.a(kotlinx.coroutines.f3.b("StaticResourceManager-BackgroundThread"));
        this.i = new LinkedHashSet();
        kotlinx.coroutines.i.d(srmKeysCache.h, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new jk(srmKeysCache, null), 3, (Object) null);
    }
}
