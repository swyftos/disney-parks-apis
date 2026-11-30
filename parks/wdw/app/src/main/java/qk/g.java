package qk;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lqk/g;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "raw", "<init>", "(Ljava/lang/String;II)V", "I", "getRaw", "()I", "Companion", "a", "VIEW_WILL_APPEAR", "VIEW_DID_APPEAR", "VIEW_WILL_DISAPPEAR", "VIEW_DID_DISAPPEAR", "APP_WILL_ENTER_FOREGROUND", "APP_DID_ENTER_BACKGROUND", "TAB_RESELECTED", "dpep_lifecycle_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum g {
    VIEW_WILL_APPEAR(0),
    VIEW_DID_APPEAR(1),
    VIEW_WILL_DISAPPEAR(2),
    VIEW_DID_DISAPPEAR(3),
    APP_WILL_ENTER_FOREGROUND(4),
    APP_DID_ENTER_BACKGROUND(5),
    TAB_RESELECTED(6);

    private final int raw;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: qk.g$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lqk/g$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "raw", "Lqk/g;", "a", "(I)Lqk/g;", "dpep_lifecycle_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nLifecycleApi.g.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleApi.g.kt\ncom/disney/dpep_lifecycle/LifecycleEvent$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,317:1\n1400#2,2:318\n*S KotlinDebug\n*F\n+ 1 LifecycleApi.g.kt\ncom/disney/dpep_lifecycle/LifecycleEvent$Companion\n*L\n188#1:318,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final g a(int raw) {
            for (g gVar : g.values()) {
                if (gVar.getRaw() == raw) {
                    return gVar;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    g(int i) {
        this.raw = i;
    }

    @NotNull
    public static EnumEntries<g> getEntries() {
        return $ENTRIES;
    }

    public final int getRaw() {
        return this.raw;
    }
}
