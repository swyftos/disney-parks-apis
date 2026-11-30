package ms;

import com.disney.wdpro.ma.support.core.result.Result;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lms/e;", "Lms/a;", "<init>", "()V", StringUtils.EMPTY, "pin", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lms/a$a;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "validate", "(Ljava/lang/String;)Lcom/disney/wdpro/ma/support/core/result/Result;", "a", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyePinRuleNonSequential.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePinRuleNonSequential.kt\ncom/disney/wdpro/hawkeye/domain/pin/rules/HawkeyePinRuleNonSequential\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,68:1\n11641#2:69\n11976#2,3:70\n1878#3,3:73\n*S KotlinDebug\n*F\n+ 1 HawkeyePinRuleNonSequential.kt\ncom/disney/wdpro/hawkeye/domain/pin/rules/HawkeyePinRuleNonSequential\n*L\n15#1:69\n15#1:70,3\n35#1:73,3\n*E\n"})
public final class e implements ms.a {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lms/e$a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "ASC", "DESC", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum a {
        ASC,
        DESC;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.ASC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.DESC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // ms.a
    @NotNull
    public Result<ms.a.EnumC0101a> validate(@NotNull String pin) throws NoWhenBranchMatchedException {
        a aVar;
        Intrinsics.checkNotNullParameter(pin, "pin");
        try {
            char[] charArray = pin.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
            ArrayList arrayList = new ArrayList(charArray.length);
            int i = 0;
            for (char c : charArray) {
                arrayList.add(Integer.valueOf(Character.getNumericValue(c)));
            }
            if (arrayList.size() <= 1) {
                return new Result.Success(ms.a.EnumC0101a.RULE_FAIL);
            }
            int iIntValue = ((Number) arrayList.get(0)).intValue();
            int iIntValue2 = ((Number) arrayList.get(1)).intValue();
            if (iIntValue == 9 && iIntValue2 == 0) {
                aVar = a.ASC;
            } else if (iIntValue == 0 && iIntValue2 == 9) {
                aVar = a.DESC;
            } else if (iIntValue2 == iIntValue + 1) {
                aVar = a.ASC;
            } else {
                if (iIntValue2 != iIntValue - 1) {
                    return new Result.Success(ms.a.EnumC0101a.RULE_PASS);
                }
                aVar = a.DESC;
            }
            for (Object obj : arrayList.subList(2, arrayList.size())) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int iIntValue3 = ((Number) obj).intValue();
                int iIntValue4 = ((Number) arrayList.get(i + 1)).intValue();
                int i3 = b.$EnumSwitchMapping$0[aVar.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (iIntValue3 == 9 && iIntValue4 != 0) {
                        return new Result.Success(ms.a.EnumC0101a.RULE_PASS);
                    }
                    if ((iIntValue3 != 9 || iIntValue4 != 0) && iIntValue3 != iIntValue4 - 1) {
                        return new Result.Success(ms.a.EnumC0101a.RULE_PASS);
                    }
                } else {
                    if (iIntValue3 == 0 && iIntValue4 != 9) {
                        return new Result.Success(ms.a.EnumC0101a.RULE_PASS);
                    }
                    if ((iIntValue3 != 0 || iIntValue4 != 9) && iIntValue3 != iIntValue4 + 1) {
                        return new Result.Success(ms.a.EnumC0101a.RULE_PASS);
                    }
                }
                i = i2;
            }
            return new Result.Success(ms.a.EnumC0101a.RULE_FAIL);
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
