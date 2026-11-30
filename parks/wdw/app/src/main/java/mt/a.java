package mt;

import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0012\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lmt/a;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "getValue", "()I", "NO_GESTURE_DETECTED", "SINGLE_TAP", "DOUBLE_TAP", "TRIPLE_TAP", "QUICK_PUSH_PUNCH", "QUICK_BACKWARD_PULL", "WAVE_WASHING", "CIRCLE_FRONT", "PERFECT_CAST", "DIAGONAL_ACROSS_DOWN", "SLASH_Z", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum a {
    NO_GESTURE_DETECTED(0),
    SINGLE_TAP(2),
    DOUBLE_TAP(4),
    TRIPLE_TAP(8),
    QUICK_PUSH_PUNCH(16),
    QUICK_BACKWARD_PULL(32),
    WAVE_WASHING(64),
    CIRCLE_FRONT(RecyclerViewConstants.SELECT_ALL_CHECKBOX_ITEM),
    PERFECT_CAST(256),
    DIAGONAL_ACROSS_DOWN(512),
    SLASH_Z(1024);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    a(int i) {
        this.value = i;
    }

    @NotNull
    public static EnumEntries<a> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
