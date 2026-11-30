package nk;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import hb.h;
import hb.h0;
import hb.s;
import java.io.File;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.OkHttpClient;
import okio.g0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wb.c;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lnk/b;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lhb/s;", "a", "(Landroid/content/Context;)Lhb/s;", "b", "Lhb/s;", "instance", "vista-components_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVistaNetworkImageLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaNetworkImageLoader.kt\ncom/disney/components/helpers/VistaNetworkImageLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ImageLoader.kt\ncoil3/ImageLoader$Builder\n+ 4 ComponentRegistry.kt\ncoil3/ComponentRegistry$Builder\n*L\n1#1,102:1\n1#2:103\n124#3:104\n165#4:105\n*S KotlinDebug\n*F\n+ 1 VistaNetworkImageLoader.kt\ncom/disney/components/helpers/VistaNetworkImageLoader\n*L\n86#1:104\n87#1:105\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private static volatile s instance;

    @NotNull
    public static final b a = new b();
    public static final int c = 8;

    private b() {
    }

    private final s a(Context context) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient okHttpClientBuild = builder.connectTimeout(7L, timeUnit).readTimeout(7L, timeUnit).writeTimeout(7L, timeUnit).build();
        mb.a.a aVar = new mb.a.a();
        g0.a aVar2 = g0.b;
        File cacheDir = context.getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
        mb.a aVarA = aVar.b(g0.a.e(aVar2, FilesKt.resolve(cacheDir, "vista_network_images"), false, 1, (Object) null)).c(26214400L).a();
        s.a aVar3 = new s.a(context);
        h.a aVar4 = new h.a();
        aVar4.h(c.g(okHttpClientBuild), Reflection.getOrCreateKotlinClass(h0.class));
        s.a aVarI = aVar3.h(aVar4.p()).i(aVarA);
        yb.c cVar = yb.c.ENABLED;
        return aVarI.j(cVar).l(cVar).d();
    }

    @NotNull
    public final s b(@NotNull Context context) {
        s sVarA;
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        s sVar = instance;
        if (sVar != null) {
            return sVar;
        }
        synchronized (this) {
            sVarA = instance;
            if (sVarA == null) {
                b bVar = a;
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                sVarA = bVar.a(applicationContext);
                instance = sVarA;
            }
        }
        return sVarA;
    }
}
