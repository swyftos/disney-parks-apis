package kotlin.contracts;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.Function;
import kotlin.IgnorableReturnValue;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.internal.ContractsDsl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@SinceKotlin(version = "1.3")
@ContractsDsl
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u00020\u0003H§\u0080\bJ\u0014\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H§\u0080\bJ\n\u0010\u0005\u001a\u00020\u0006H§\u0080\bJ(\u0010\u0007\u001a\u00020\b\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH§\u0080\bJ\u0016\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0006H§\u0084\u0004J\"\u0010\u0011\u001a\u00020\u0012\"\u0004\b\u0000\u0010\t*\u00020\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000bH§\u0084\u0004¨\u0006\u0013"}, d2 = {"Lkotlin/contracts/ContractBuilder;", Utils.Str.EMPTY_STRING, "returns", "Lkotlin/contracts/Returns;", "value", "returnsNotNull", "Lkotlin/contracts/ReturnsNotNull;", "callsInPlace", "Lkotlin/contracts/CallsInPlace;", "R", "lambda", "Lkotlin/Function;", "kind", "Lkotlin/contracts/InvocationKind;", "implies", Utils.Str.EMPTY_STRING, Utils.Str.EMPTY_STRING, "holdsIn", "Lkotlin/contracts/HoldsIn;", "kotlin-stdlib"}, k = 1, mv = {2, 3, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@ExperimentalContracts
public interface ContractBuilder {

    @Metadata(k = 3, mv = {2, 3, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
    public static final class DefaultImpls {
        public static /* synthetic */ CallsInPlace callsInPlace$default(ContractBuilder contractBuilder, Function function, InvocationKind invocationKind, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callsInPlace");
            }
            if ((i & 2) != 0) {
                invocationKind = InvocationKind.UNKNOWN;
            }
            return contractBuilder.callsInPlace(function, invocationKind);
        }
    }

    @ContractsDsl
    @IgnorableReturnValue
    @NotNull
    <R> CallsInPlace callsInPlace(@NotNull Function<? extends R> lambda, @NotNull InvocationKind kind);

    @ExperimentalExtendedContracts
    @ContractsDsl
    @NotNull
    <R> HoldsIn holdsIn(boolean z, @NotNull Function<? extends R> function);

    @ExperimentalExtendedContracts
    @ContractsDsl
    void implies(boolean z, @NotNull ReturnsNotNull returnsNotNull);

    @ContractsDsl
    @IgnorableReturnValue
    @NotNull
    Returns returns();

    @ContractsDsl
    @IgnorableReturnValue
    @NotNull
    Returns returns(@Nullable Object value);

    @ContractsDsl
    @IgnorableReturnValue
    @NotNull
    ReturnsNotNull returnsNotNull();
}
