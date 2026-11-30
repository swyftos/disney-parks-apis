package tp;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Ltp/l;", "", "", "gradientResource", "<init>", "(Ljava/lang/String;II)V", "I", "getGradientResource", "()I", "Companion", "a", "MK", "AK", "HS", "EPCOT", "WDW_RESORT", "DISNEY_SPRINGS", "DISNEYLAND_PARK", "DCA", "DOWNTOWN_DISNEY", "DLR_RESORT", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum l {
    MK(op.c.dine_wait_time_magic_kingdom_gradient),
    AK(op.c.dine_wait_time_animal_kingdom_gradient),
    HS(op.c.dine_wait_time_hollywood_studios_gradient),
    EPCOT(op.c.dine_wait_time_epcot_gradient),
    WDW_RESORT(op.c.dine_wait_time_resorts_gradient),
    DISNEY_SPRINGS(op.c.dine_wait_time_disney_springs_gradient),
    DISNEYLAND_PARK(op.c.dine_wait_time_dlr_gradient),
    DCA(op.c.dine_wait_time_dca_gradient),
    DOWNTOWN_DISNEY(op.c.dine_wait_time_downtown_disney_gradient),
    DLR_RESORT(op.c.dine_wait_time_dlr_resorts_gradient);

    private final int gradientResource;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    l(int i) {
        this.gradientResource = i;
    }

    public static EnumEntries<l> getEntries() {
        return $ENTRIES;
    }

    public final int getGradientResource() {
        return this.gradientResource;
    }
}
