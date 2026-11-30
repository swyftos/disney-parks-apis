package pi0;

import com.salesforce.android.smi.network.internal.dto.response.businesshours.BusinessHoursResponse;
import com.salesforce.android.smi.remote.internal.dto.response.remoteconfig.RemoteConfigurationResponse;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J:\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002H§@¢\u0006\u0004\b\b\u0010\tJ$\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lpi0/a;", "", "", "esConfigName", "orgId", "language", "overrideLanguage", "Lcom/salesforce/android/smi/remote/internal/dto/response/remoteconfig/RemoteConfigurationResponse;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/salesforce/android/smi/network/internal/dto/response/businesshours/BusinessHoursResponse;", "b", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: pi0.a$a, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class C0065a {
        public static /* synthetic */ Object a(a aVar, String str, String str2, String str3, String str4, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRemoteConfiguration");
            }
            if ((i & 4) != 0) {
                str3 = Locale.getDefault().toLanguageTag();
                Intrinsics.checkNotNullExpressionValue(str3, "toLanguageTag(...)");
            }
            String str5 = str3;
            if ((i & 8) != 0) {
                str4 = null;
            }
            return aVar.a(str, str2, str5, str4, continuation);
        }
    }

    @GET("embeddedservice/v1/embedded-service-config")
    @Nullable
    Object a(@NotNull @Query("esConfigName") String str, @NotNull @Query("orgId") String str2, @NotNull @Query("language") String str3, @Nullable @Query("overrideLanguage") String str4, @NotNull Continuation<? super RemoteConfigurationResponse> continuation);

    @GET("embeddedservice/v1/businesshours")
    @Nullable
    Object b(@NotNull @Query("orgId") String str, @NotNull @Query("esConfigName") String str2, @NotNull Continuation<? super BusinessHoursResponse> continuation);
}
