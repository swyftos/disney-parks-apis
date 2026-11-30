package ms;

import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\tJ'\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00062\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Lms/a;", StringUtils.EMPTY, StringUtils.EMPTY, "pin", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lms/a$a;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "validate", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/result/Result;", "a", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: ms.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lms/a$a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "RULE_PASS", "RULE_FAIL", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EnumC0101a {
        RULE_PASS,
        RULE_FAIL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<EnumC0101a> getEntries() {
            return $ENTRIES;
        }
    }

    @NotNull
    Result<EnumC0101a> validate(@NotNull String pin);
}
