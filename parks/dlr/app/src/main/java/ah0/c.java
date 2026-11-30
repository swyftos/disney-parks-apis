package ah0;

import com.salesforce.android.smi.multimedia.common.api.extension.MultimediaCoreExtension;
import java.net.URL;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\r\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR \u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00138&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lah0/c;", "", "Ljava/net/URL;", "getServiceAPI", "()Ljava/net/URL;", "serviceAPI", "", "getOrganizationId", "()Ljava/lang/String;", "organizationId", "getDeveloperName", "developerName", "", "isUserVerificationRequired", "()Z", "", "getRemoteLocaleMap", "()Ljava/util/Map;", "remoteLocaleMap", "Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;", "getMultimediaExtension", "()Lcom/salesforce/android/smi/multimedia/common/api/extension/MultimediaCoreExtension;", "multimediaExtension", "Lah0/b;", "getClientType", "()Lah0/b;", "clientType", "Lah0/a;", "getClientName", "()Lah0/a;", "clientName", "core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface c {
    @NotNull
    a getClientName();

    @NotNull
    b getClientType();

    @NotNull
    String getDeveloperName();

    @Nullable
    MultimediaCoreExtension getMultimediaExtension();

    @NotNull
    String getOrganizationId();

    @NotNull
    Map<String, String> getRemoteLocaleMap();

    @NotNull
    URL getServiceAPI();

    boolean isUserVerificationRequired();
}
