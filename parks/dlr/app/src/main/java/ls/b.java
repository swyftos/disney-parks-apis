package ls;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import eu.PutPinRequestBody;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zt.UpdateGuestPinPayload;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, d2 = {"Lls/b;", "Lls/a;", "Lxt/a;", "apiClient", "<init>", "(Lxt/a;)V", StringUtils.EMPTY, "guestId", "newPin", "Lcom/disney/wdpro/ma/support/core/result/Result;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "a", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxt/a;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements a {

    @NotNull
    private final xt.a apiClient;

    @Inject
    public b(@NotNull xt.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "apiClient");
        this.apiClient = aVar;
    }

    @Override // ls.a
    @Nullable
    public Object a(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Result<Unit>> continuation) {
        try {
            f0<Unit> f0VarA = this.apiClient.b().a(new UpdateGuestPinPayload(new UpdateGuestPinPayload.PathParameters(str), new PutPinRequestBody(str2)));
            if (ResultKt.isSuccess2XX(f0VarA.d())) {
                return new Result.Success(Unit.INSTANCE);
            }
            return new Result.Failure(new Exception("API call failed with status code " + f0VarA.d()));
        } catch (Exception e) {
            return new Result.Failure(e);
        }
    }
}
