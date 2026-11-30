package aj;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000bB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0017\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016¨\u0006\u0018"}, d2 = {"Laj/d;", "Lbj/d$b;", "Laj/d$a;", "loggerNonStatic", "Lbj/d;", "preferencesStore", "Landroid/content/Context;", "context", "<init>", "(Laj/d$a;Lbj/d;Landroid/content/Context;)V", "", "a", "()V", "Lbj/c;", "key", "c", "(Lbj/c;)V", "Laj/d$a;", "b", "Lbj/d;", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "debugLogWriterFolder", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d implements bj.d.b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final a loggerNonStatic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final bj.d preferencesStore;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String debugLogWriterFolder;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Laj/d$a;", "", "<init>", "()V", "Laj/b$d;", "logLevel", "", "a", "(Laj/b$d;)V", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        public final void a(b.d logLevel) {
            Intrinsics.checkNotNullParameter(logLevel, "logLevel");
            c.INSTANCE.f(logLevel);
        }
    }

    public d(a aVar, bj.d dVar, Context context) {
        Intrinsics.checkNotNullParameter(aVar, "loggerNonStatic");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(context, "context");
        this.loggerNonStatic = aVar;
        this.preferencesStore = dVar;
        this.debugLogWriterFolder = context.getFilesDir().getAbsolutePath();
        dVar.n(this);
        a();
    }

    private final void a() {
        b.d dVar;
        if (this.preferencesStore.b(bj.c.VERBOSE_LOG, false)) {
            dVar = b.d.DEBUG;
        } else {
            dVar = this.preferencesStore.b(bj.c.CLIENT_MODE_ACTIVATION_STATE, false) ? b.d.CS_IN_APP : b.d.PUBLIC;
        }
        this.loggerNonStatic.a(dVar);
        if (dVar == b.d.PUBLIC) {
            c.INSTANCE.e(null);
            return;
        }
        c.Companion companion = c.INSTANCE;
        String str = this.debugLogWriterFolder;
        Intrinsics.checkNotNullExpressionValue(str, "debugLogWriterFolder");
        companion.e(new aj.a(null, null, null, 0, 0, str, 31, null));
    }

    @Override // bj.d.b
    public void c(bj.c key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key == bj.c.VERBOSE_LOG || key == bj.c.CLIENT_MODE_ACTIVATION_STATE) {
            a();
        }
    }
}
