package com.disney.wdpro.family_and_friends_ui.util;

import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/util/DateUtils;", "", "<init>", "()V", "PENDING_INVITATION_DATE_PATTERN", "", "getDiffYears", "", "oldest", "Ljava/util/Calendar;", "mostRecent", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DateUtils {

    @NotNull
    public static final DateUtils INSTANCE = new DateUtils();

    @NotNull
    public static final String PENDING_INVITATION_DATE_PATTERN = "MM/dd/yy";

    private DateUtils() {
    }

    @JvmStatic
    public static final int getDiffYears(@NotNull Calendar oldest, @NotNull Calendar mostRecent) {
        Intrinsics.checkNotNullParameter(oldest, "oldest");
        Intrinsics.checkNotNullParameter(mostRecent, "mostRecent");
        int i = mostRecent.get(1) - oldest.get(1);
        Pair pair = new Pair(Integer.valueOf(oldest.get(2)), Integer.valueOf(oldest.get(5)));
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        Pair pair2 = new Pair(Integer.valueOf(mostRecent.get(2)), Integer.valueOf(mostRecent.get(5)));
        int iIntValue3 = ((Number) pair2.component1()).intValue();
        return (iIntValue > iIntValue3 || (iIntValue == iIntValue3 && iIntValue2 > ((Number) pair2.component2()).intValue())) ? i - 1 : i;
    }
}
