package kotlin.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.internal.Segment;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: Waiter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b`\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lkotlinx/coroutines/Waiter;", HttpUrl.FRAGMENT_ENCODE_SET, "invokeOnCancellation", HttpUrl.FRAGMENT_ENCODE_SET, "segment", "Lkotlinx/coroutines/internal/Segment;", "index", HttpUrl.FRAGMENT_ENCODE_SET, "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Waiter {
    void invokeOnCancellation(Segment<?> segment, int index);
}
