package ak;

import com.contentsquare.android.internal.features.srm.SrmKeysCache;
import java.util.LinkedHashSet;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nStaticResourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticResourceManager.kt\ncom/contentsquare/android/internal/features/srm/StaticResourceManager\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,133:1\n1295#2,2:134\n*S KotlinDebug\n*F\n+ 1 StaticResourceManager.kt\ncom/contentsquare/android/internal/features/srm/StaticResourceManager\n*L\n91#1:134,2\n*E\n"})
public final class m0 {

    @NotNull
    public final zj a;

    @NotNull
    public final SrmKeysCache b;

    @NotNull
    public final yi c;
    public final int d;

    @NotNull
    public final zi.b e;

    @NotNull
    public final cj.c f;

    @NotNull
    public final am g;

    @NotNull
    public final kotlinx.coroutines.p0 h;

    @NotNull
    public final LinkedHashSet i;

    @JvmOverloads
    public m0(@NotNull zj zjVar, @NotNull SrmKeysCache srmKeysCache, @NotNull yi yiVar, @NotNull zi.b bVar, @NotNull gj.d dVar) {
        Intrinsics.checkNotNullParameter(zjVar, "srmHttpClient");
        Intrinsics.checkNotNullParameter(srmKeysCache, "srmKeysCache");
        Intrinsics.checkNotNullParameter(yiVar, "srmFileStorage");
        Intrinsics.checkNotNullParameter(bVar, "configuration");
        Intrinsics.checkNotNullParameter(dVar, "buildInformation");
        cj.c cVar = new cj.c("StaticResourceManager");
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
