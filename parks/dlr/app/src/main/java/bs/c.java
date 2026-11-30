package bs;

import fu.GuestProductDetails;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lbs/c;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "ACTIVATED", "DEACTIVATED", "LOST_STOLEN", "UNKNOWN", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum c {
    ACTIVATED,
    DEACTIVATED,
    LOST_STOLEN,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: bs.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lbs/c$a;", StringUtils.EMPTY, "<init>", "()V", "Lfu/o$c;", "state", "Lfu/o$b;", "secondaryState", "Lbs/c;", "a", "(Lfu/o$c;Lfu/o$b;)Lbs/c;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final c a(@Nullable GuestProductDetails.c state, @Nullable GuestProductDetails.b secondaryState) {
            if (state == GuestProductDetails.c.ACTIVE && secondaryState == GuestProductDetails.b.ORIGINAL) {
                return c.ACTIVATED;
            }
            GuestProductDetails.c cVar = GuestProductDetails.c.INACTIVE;
            if (state == cVar && secondaryState == GuestProductDetails.b.KEEPSAKE) {
                return c.DEACTIVATED;
            }
            if (state == cVar && secondaryState == GuestProductDetails.b.GUEST_LOST_OR_STOLEN) {
                return c.LOST_STOLEN;
            }
            return null;
        }

        private Companion() {
        }
    }

    @NotNull
    public static EnumEntries<c> getEntries() {
        return $ENTRIES;
    }
}
