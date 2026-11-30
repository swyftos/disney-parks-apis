package a80;

import com.disney.wdpro.secommerce.couchbase.CBSpecialEventsConstants;
import com.disney.wdpro.self_encode_core.encode.TrackInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\rÀ\u0006\u0003"}, d2 = {"La80/a;", "", "", "muId", "Lcom/disney/wdpro/self_encode_core/encode/l;", "retrieveTrackInfo", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "La80/b;", "encodingStatus", CBSpecialEventsConstants.MESSAGE, "", "updateEncodingStatus", "(Ljava/lang/String;La80/b;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "self-encode-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface a {
    @Nullable
    Object retrieveTrackInfo(@NotNull String str, @NotNull Continuation<? super TrackInfo> continuation);

    @Nullable
    Object updateEncodingStatus(@NotNull String str, @NotNull b bVar, @NotNull String str2, @NotNull Continuation<? super Unit> continuation);
}
