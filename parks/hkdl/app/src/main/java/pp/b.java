package pp;

import com.disney.hkdlprofile.analytics.AnalyticsConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lpp/b;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", AnalyticsConstants.action.NEXT, "Skip", "Edit", "Review", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum b {
    Next,
    Skip,
    Edit,
    Review;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: pp.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lpp/b$a;", "", "<init>", "()V", "", "sequence", "Lpp/b;", "a", "(Ljava/lang/CharSequence;)Lpp/b;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(CharSequence sequence) {
            Intrinsics.checkNotNullParameter(sequence, "sequence");
            if (Intrinsics.areEqual(sequence, AnalyticsConstants.action.NEXT)) {
                return b.Next;
            }
            if (Intrinsics.areEqual(sequence, "Skip")) {
                return b.Skip;
            }
            if (Intrinsics.areEqual(sequence, "Review")) {
                return b.Review;
            }
            return Intrinsics.areEqual(sequence, "Edit") ? b.Edit : b.Skip;
        }

        private Companion() {
        }
    }

    public static EnumEntries<b> getEntries() {
        return $ENTRIES;
    }
}
