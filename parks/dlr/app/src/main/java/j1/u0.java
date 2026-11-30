package j1;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "localeFormat", "Lj1/c1;", "a", "(Ljava/lang/String;)Lj1/c1;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class u0 {
    @NotNull
    public static final DateInputFormat a(@NotNull String str) {
        String strRemoveSuffix = StringsKt.removeSuffix(StringsKt.replace$default(new Regex("y{1,4}").replace(new Regex("M{1,2}").replace(new Regex("d{1,2}").replace(new Regex("[^dMy/\\-.]").replace(str, ""), "dd"), "MM"), "yyyy"), "My", "M/y", false, 4, (Object) null), ".");
        MatchResult matchResultFind$default = Regex.find$default(new Regex("[/\\-.]"), strRemoveSuffix, 0, 2, (Object) null);
        Intrinsics.checkNotNull(matchResultFind$default);
        MatchGroup matchGroup = matchResultFind$default.getGroups().get(0);
        Intrinsics.checkNotNull(matchGroup);
        return new DateInputFormat(strRemoveSuffix, matchGroup.getValue().charAt(0));
    }
}
