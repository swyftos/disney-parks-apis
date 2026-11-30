package ni;

import android.app.Application;
import android.content.Context;
import com.baidu.mapsdkplatform.comapi.d;
import dj.e;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@BX\u0086.¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lni/a;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lxi/b;", "a", "Lxi/b;", d.a, "()Lxi/b;", "configuration", "Lbj/d;", "b", "Lbj/d;", "g", "()Lbj/d;", "preferencesStore", "Ldj/e;", "<set-?>", "c", "Ldj/e;", "e", "()Ldj/e;", "deviceInfo", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static a e;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final xi.b configuration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final bj.d preferencesStore;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private e deviceInfo;

    /* JADX INFO: renamed from: ni.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fR4\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@GX\u0087\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lni/a$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lni/a;", "c", "(Landroid/content/Context;)Lni/a;", "Ldj/e;", "deviceInfo", "b", "(Landroid/content/Context;Ldj/e;)Lni/a;", "<set-?>", "instance", "Lni/a;", "a", "()Lni/a;", d.a, "(Lni/a;)V", "getInstance$annotations", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoreModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreModule.kt\ncom/contentsquare/android/core/CoreModule$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1#2:85\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a() {
            return a.e;
        }

        public final a b(Context context, e deviceInfo) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
            if (a() == null) {
                a aVar = new a(context, null);
                aVar.deviceInfo = deviceInfo;
                d(aVar);
            }
            a aVarA = a();
            Intrinsics.checkNotNull(aVarA);
            return aVarA;
        }

        @JvmStatic
        public final synchronized a c(Context context) {
            a aVarA;
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                if (a() == null) {
                    a aVar = new a(context, null);
                    aVar.deviceInfo = new e((Application) context, null, null, null, null, null, 62, null);
                    d(aVar);
                }
                aVarA = a();
                Intrinsics.checkNotNull(aVarA);
            } catch (Throwable th2) {
                throw th2;
            }
            return aVarA;
        }

        public final void d(a aVar) {
            a.e = aVar;
        }

        private Companion() {
        }
    }

    public /* synthetic */ a(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final a f() {
        return INSTANCE.a();
    }

    @JvmStatic
    public static final synchronized a h(Context context) {
        return INSTANCE.c(context);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final xi.b getConfiguration() {
        return this.configuration;
    }

    public final e e() {
        e eVar = this.deviceInfo;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceInfo");
        return null;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final bj.d getPreferencesStore() {
        return this.preferencesStore;
    }

    private a(Context context) {
        bj.d dVar = new bj.d(context);
        this.preferencesStore = dVar;
        this.configuration = new xi.b(dVar, null, null, 6, null);
    }
}
