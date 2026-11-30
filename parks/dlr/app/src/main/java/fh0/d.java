package fh0;

import ah0.h;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rR0\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000ej\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006`\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u001c\u0010\u0015\u001a\n \u0012*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lfh0/d;", "", "<init>", "()V", "Lah0/h;", "category", "Ljava/util/logging/Logger;", "a", "(Lah0/h;)Ljava/util/logging/Logger;", "Ljava/util/logging/Level;", MyPlansAnalytics.ACTION_STACK_LEVEL, "", "b", "(Ljava/util/logging/Level;Lah0/h;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "loggers", "kotlin.jvm.PlatformType", "c", "Ljava/util/logging/Level;", "defaultLevel", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSMILogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SMILogger.kt\ncom/salesforce/android/smi/core/internal/util/SMILogger\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,30:1\n1869#2,2:31\n*S KotlinDebug\n*F\n+ 1 SMILogger.kt\ncom/salesforce/android/smi/core/internal/util/SMILogger\n*L\n14#1:31,2\n*E\n"})
public final class d {

    @NotNull
    public static final d a = new d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final HashMap<h, Logger> loggers = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Level defaultLevel = Level.INFO;

    static {
        for (h hVar : h.getEntries()) {
            loggers.put(hVar, Logger.getLogger(hVar == h.SMI ? "com.salesforce.android.smi" : "com.salesforce.android.smi." + hVar.getPackageName()));
        }
        d dVar = a;
        Level level = defaultLevel;
        Intrinsics.checkNotNullExpressionValue(level, "defaultLevel");
        c(dVar, level, null, 2, null);
    }

    private d() {
    }

    private final Logger a(h category) {
        Logger logger = loggers.get(category);
        if (logger != null) {
            return logger;
        }
        Logger logger2 = Logger.getLogger("com.salesforce.android.smi");
        Intrinsics.checkNotNullExpressionValue(logger2, "getLogger(...)");
        return logger2;
    }

    public static /* synthetic */ void c(d dVar, Level level, h hVar, int i, Object obj) {
        if ((i & 2) != 0) {
            hVar = h.SMI;
        }
        dVar.b(level, hVar);
    }

    public final void b(@NotNull Level level, @NotNull h category) {
        Intrinsics.checkNotNullParameter(level, MyPlansAnalytics.ACTION_STACK_LEVEL);
        Intrinsics.checkNotNullParameter(category, "category");
        a(category).setLevel(level);
    }
}
