package yt;

import com.disney.wdpro.httpclient.f0;
import fu.AssignableGuestResponse;
import fu.GuestResponse;
import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lyt/e;", StringUtils.EMPTY, "Lyt/b;", "request", "Lcom/disney/wdpro/httpclient/f0;", "Lfu/c;", "a", "(Lyt/b;)Lcom/disney/wdpro/httpclient/f0;", "Lyt/d;", "Lfu/q;", "b", "(Lyt/d;)Lcom/disney/wdpro/httpclient/f0;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface e {
    @NotNull
    f0<AssignableGuestResponse> a(@NotNull GetAssignableGuestsPayload request);

    @NotNull
    f0<GuestResponse> b(@NotNull GetGuestsPayload request);
}
