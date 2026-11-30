package hh0;

import android.content.Context;
import androidx.room.f0;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.zetetic.database.sqlcipher.SupportOpenHelperFactory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b \u0018\u0000 \u001b*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\u001cBj\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012K\u0010\u000e\u001aG\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00028\u00000\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lhh0/v1;", "Landroidx/room/f0;", "T", "Lzg0/h;", "Landroid/content/Context;", "", "namePrefix", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "context", "dbName", "Lnet/zetetic/database/sqlcipher/SupportOpenHelperFactory;", "supportFactory", "creator", "", "minDestructiveVersion", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function3;I)V", "g", "Ljava/lang/String;", "getNamePrefix", "()Ljava/lang/String;", "h", "I", "getMinDestructiveVersion", "()I", "i", "a", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class v1<T extends androidx.room.f0> extends ym0.h<T, Context> {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static Function2<? super String, ? super Exception, Unit> j = new Function2() { // from class: hh0.t1
        public final Object invoke(Object obj, Object obj2) {
            return v1.q((String) obj, (Exception) obj2);
        }
    };

    @NotNull
    private static final Logger k;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private final String namePrefix;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int minDestructiveVersion;

    /* JADX INFO: renamed from: hh0.v1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J;\u0010 \u001a\u00020\u00172\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00062\u0010\b\u0002\u0010\u001f\u001a\n\u0018\u00010\u001dj\u0004\u0018\u0001`\u001eH\u0002¢\u0006\u0004\b \u0010!RV\u0010&\u001a6\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(\u001c\u0012\u0017\u0012\u00150\u001dj\u0002`\u001e¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\u00170\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0014\u0010,\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00061"}, d2 = {"Lhh0/v1$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "namePrefix", "", "minDestructiveVersion", "Lnet/zetetic/database/sqlcipher/SupportOpenHelperFactory;", "e", "(Landroid/content/Context;Ljava/lang/String;I)Lnet/zetetic/database/sqlcipher/SupportOpenHelperFactory;", "databaseName", "target", "", "g", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)[B", "h", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "Lki0/a;", "m", "(Landroid/content/Context;)Lki0/a;", "", "f", "(Landroid/content/Context;Ljava/lang/String;)V", "Ljava/util/logging/Level;", MyPlansAnalytics.ACTION_STACK_LEVEL, "message", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", "j", "(Ljava/lang/String;Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Exception;)V", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "exception", "onError", "Lkotlin/jvm/functions/Function2;", "i", "()Lkotlin/jvm/functions/Function2;", "l", "(Lkotlin/jvm/functions/Function2;)V", "TAG", "Ljava/lang/String;", "Ljava/util/logging/Logger;", "logger", "Ljava/util/logging/Logger;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final SupportOpenHelperFactory e(Context context, String namePrefix, int minDestructiveVersion) {
            return new c2(g(context, h(context, namePrefix), m(context).getDeviceUUID()), minDestructiveVersion);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void f(Context context, String namePrefix) {
            Companion companion;
            String str;
            try {
                String strH = h(context, namePrefix);
                Level level = Level.WARNING;
                Intrinsics.checkNotNullExpressionValue(level, "WARNING");
                companion = this;
                str = namePrefix;
                try {
                    k(companion, str, level, "Attempting to remove corrupted database file: " + strH, null, 8, null);
                    boolean zDeleteDatabase = context.deleteDatabase(strH);
                    if (zDeleteDatabase) {
                        level = Level.INFO;
                    }
                    Level level2 = level;
                    Intrinsics.checkNotNull(level2);
                    try {
                        k(companion, str, level2, "Database file deleted: " + zDeleteDatabase, null, 8, null);
                    } catch (Exception e) {
                        e = e;
                        companion = companion;
                        str = str;
                        Exception exc = e;
                        Level level3 = Level.WARNING;
                        Intrinsics.checkNotNullExpressionValue(level3, "WARNING");
                        companion.j(str, level3, "Error while deleting corrupted database file", exc);
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
                companion = this;
                str = namePrefix;
            }
        }

        private final byte[] g(Context context, String databaseName, String target) throws GeneralSecurityException, IOException {
            b2 b2Var = b2.g;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            String strC = b2Var.j(applicationContext).c(databaseName, target);
            Intrinsics.checkNotNullExpressionValue(strC, "hashStringWithHmac(...)");
            byte[] bytes = strC.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String h(Context context, String namePrefix) {
            m(context);
            if (namePrefix == null) {
                return v1.INSTANCE.m(context).getDeviceApplicationId();
            }
            return namePrefix + "-" + v1.INSTANCE.m(context).getDeviceApplicationId();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void j(String namePrefix, Level level, String message, Exception error) {
            v1.k.log(level, EADetailsManagerImpl.OPENING_TOKEN + (namePrefix == null ? "Core" : namePrefix) + "] " + message, (Throwable) error);
            if (error != null) {
                Function2<String, Exception, Unit> function2I = i();
                if (namePrefix == null) {
                    namePrefix = "Core";
                }
                function2I.invoke(EADetailsManagerImpl.OPENING_TOKEN + namePrefix + "] " + message, error);
            }
        }

        static /* synthetic */ void k(Companion companion, String str, Level level, String str2, Exception exc, int i, Object obj) {
            if ((i & 8) != 0) {
                exc = null;
            }
            companion.j(str, level, str2, exc);
        }

        private final ki0.a m(Context context) {
            ki0.a.Companion companion = ki0.a.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return companion.j(applicationContext);
        }

        @NotNull
        public final Function2<String, Exception, Unit> i() {
            return v1.j;
        }

        public final void l(@NotNull Function2<? super String, ? super Exception, Unit> function2) {
            Intrinsics.checkNotNullParameter(function2, "<set-?>");
            v1.j = function2;
        }

        private Companion() {
        }
    }

    static {
        Logger logger = Logger.getLogger("DatabaseSingleton");
        Intrinsics.checkNotNullExpressionValue(logger, "getLogger(...)");
        k = logger;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(@Nullable final String str, @NotNull final Function3<? super Context, ? super String, ? super SupportOpenHelperFactory, ? extends T> function3, final int i) {
        super(new Function1() { // from class: hh0.u1
            public final Object invoke(Object obj) {
                return v1.m(function3, str, i, (Context) obj);
            }
        }, null, null, 6, null);
        Intrinsics.checkNotNullParameter(function3, "creator");
        this.namePrefix = str;
        this.minDestructiveVersion = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.room.f0 m(Function3 function3, String str, int i, Context context) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            d2.a.a();
            try {
                Companion companion = INSTANCE;
                Object objInvoke = function3.invoke(context, companion.h(context, str), companion.e(context, str, i));
                ((androidx.room.f0) objInvoke).getOpenHelper().getReadableDatabase();
                return (androidx.room.f0) objInvoke;
            } catch (Exception e) {
                INSTANCE.f(context, str);
                throw e;
            }
        } catch (Exception e2) {
            Companion companion2 = INSTANCE;
            Level level = Level.SEVERE;
            Intrinsics.checkNotNullExpressionValue(level, "SEVERE");
            companion2.j(str, level, "Failed to create database", e2);
            throw e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(String str, Exception exc) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(exc, "<unused var>");
        return Unit.INSTANCE;
    }
}
