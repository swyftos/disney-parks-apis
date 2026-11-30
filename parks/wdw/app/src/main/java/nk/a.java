package nk;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import hb.s;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lnk/a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lhb/s;", "a", "(Landroid/content/Context;)Lhb/s;", "b", "Lhb/s;", "instance", "vista-components_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nVistaIconImageLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VistaIconImageLoader.kt\ncom/disney/components/helpers/VistaIconImageLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private static volatile s instance;

    @NotNull
    public static final a a = new a();
    public static final int c = 8;

    private a() {
    }

    @NotNull
    public final s a(@NotNull Context context) {
        s sVarD;
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        s sVar = instance;
        if (sVar != null) {
            return sVar;
        }
        synchronized (this) {
            sVarD = instance;
            if (sVarD == null) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                sVarD = new s.a(applicationContext).d();
                instance = sVarD;
            }
        }
        return sVarD;
    }
}
