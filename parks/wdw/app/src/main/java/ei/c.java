package ei;

import com.assaabloy.seos.access.apdu.ApduCommand;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0000\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lei/c;", "Lei/d;", ResidentOffersDataFactory.EMPTY_STRING, "key", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "d", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "e", "a", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c extends d {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final String value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull String str, @NotNull String str2) {
        super(str);
        Intrinsics.checkNotNullParameter(str, "key");
        Intrinsics.checkNotNullParameter(str2, "value");
        if (str2.length() == 0) {
            d.INSTANCE.a().j("Dynamic Variable value is empty. Dynamic Variable is sent but the value is set to \"cs-empty\"");
            this.value = "cs-empty";
            return;
        }
        if (str2.length() <= 255) {
            this.value = str2;
            return;
        }
        d.INSTANCE.a().j("Dynamic Variable value is too long: the current input has a length of " + str2.length() + " while the limit is 255. Dynamic Variable is sent but the value truncated");
        String strSubstring = str2.substring(0, ApduCommand.APDU_DATA_MAX_LENGTH);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        this.value = strSubstring;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
