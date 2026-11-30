package ks;

import com.disney.wdpro.ma.support.core.result.Result;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\fB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lks/a;", StringUtils.EMPTY, StringUtils.EMPTY, "Lms/a;", "rules", "<init>", "(Ljava/util/Set;)V", StringUtils.EMPTY, "pin", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lks/a$a;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Ljava/util/Set;", "getRules", "()Ljava/util/Set;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeManagePinRuleValidator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeManagePinRuleValidator.kt\ncom/disney/wdpro/hawkeye/domain/pin/HawkeyeManagePinRuleValidator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n1869#2,2:36\n*S KotlinDebug\n*F\n+ 1 HawkeyeManagePinRuleValidator.kt\ncom/disney/wdpro/hawkeye/domain/pin/HawkeyeManagePinRuleValidator\n*L\n17#1:36,2\n*E\n"})
public final class a {

    @NotNull
    private final Set<ms.a> rules;

    /* JADX INFO: renamed from: ks.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lks/a$a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "PASS", "FAIL", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum EnumC0094a {
        PASS,
        FAIL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<EnumC0094a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull Set<? extends ms.a> set) {
        Intrinsics.checkNotNullParameter(set, "rules");
        this.rules = set;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final Result<EnumC0094a> a(@NotNull String pin) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(pin, "pin");
        Iterator<T> it = this.rules.iterator();
        while (it.hasNext()) {
            Result.Success successValidate = ((ms.a) it.next()).validate(pin);
            if (!(successValidate instanceof Result.Success)) {
                if (successValidate instanceof Result.Failure) {
                    return successValidate;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (successValidate.getData() == ms.a.EnumC0101a.RULE_FAIL) {
                return new Result.Success(EnumC0094a.FAIL);
            }
        }
        return new Result.Success(EnumC0094a.PASS);
    }
}
