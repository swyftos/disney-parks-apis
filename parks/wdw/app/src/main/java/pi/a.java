package pi;

import android.app.Application;
import android.content.Context;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import dj.d;
import fj.e;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\u0007B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@BX\u0086.¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lpi/a;", ResidentOffersDataFactory.EMPTY_STRING, "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lzi/b;", "a", "Lzi/b;", "d", "()Lzi/b;", "configuration", "Ldj/d;", "b", "Ldj/d;", "g", "()Ldj/d;", "preferencesStore", "Lfj/e;", "<set-?>", "c", "Lfj/e;", "e", "()Lfj/e;", "deviceInfo", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static a e;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final zi.b configuration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final d preferencesStore;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private e deviceInfo;

    /* JADX INFO: renamed from: pi.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fR4\u0010\u000e\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@GX\u0087\u000e¢\u0006\u0018\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\u0014\u0010\u0003\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lpi/a$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", "Landroid/content/Context;", "context", "Lpi/a;", "c", "(Landroid/content/Context;)Lpi/a;", "Lfj/e;", "deviceInfo", "b", "(Landroid/content/Context;Lfj/e;)Lpi/a;", "<set-?>", "instance", "Lpi/a;", "a", "()Lpi/a;", "d", "(Lpi/a;)V", "getInstance$annotations", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCoreModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoreModule.kt\ncom/contentsquare/android/core/CoreModule$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1#2:85\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final a a() {
            return a.e;
        }

        @NotNull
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
        @NotNull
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

    @Nullable
    public static final a f() {
        return INSTANCE.a();
    }

    @JvmStatic
    @NotNull
    public static final synchronized a h(Context context) {
        return INSTANCE.c(context);
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final zi.b getConfiguration() {
        return this.configuration;
    }

    @NotNull
    public final e e() {
        e eVar = this.deviceInfo;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceInfo");
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final d getPreferencesStore() {
        return this.preferencesStore;
    }

    private a(Context context) {
        d dVar = new d(context);
        this.preferencesStore = dVar;
        this.configuration = new zi.b(dVar, null, null, 6, null);
    }
}
