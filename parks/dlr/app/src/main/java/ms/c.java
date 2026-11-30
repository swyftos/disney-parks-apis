package ms;

import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lms/c;", "Lms/a;", "<init>", "()V", StringUtils.EMPTY, "pin", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lms/a$a;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "validate", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/result/Result;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements a {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // ms.a
    @NotNull
    public Result<a.EnumC0101a> validate(@NotNull String pin) throws NoWhenBranchMatchedException {
        a.EnumC0101a enumC0101a;
        Intrinsics.checkNotNullParameter(pin, "pin");
        try {
            char[] charArray = pin.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            boolean z = ArraysKt.distinct(charArray).size() > 1;
            if (z) {
                enumC0101a = a.EnumC0101a.RULE_PASS;
            } else {
                if (z) {
                    throw new NoWhenBranchMatchedException();
                }
                enumC0101a = a.EnumC0101a.RULE_FAIL;
            }
            return new Result.Success(enumC0101a);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
