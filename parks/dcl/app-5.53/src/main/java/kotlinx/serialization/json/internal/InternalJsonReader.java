package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: JsonStreams.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
@JsonFriendModuleApi
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, d2 = {"Lkotlinx/serialization/json/internal/InternalJsonReader;", HttpUrl.FRAGMENT_ENCODE_SET, "read", HttpUrl.FRAGMENT_ENCODE_SET, "buffer", HttpUrl.FRAGMENT_ENCODE_SET, "bufferOffset", "count", "kotlinx-serialization-json"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface InternalJsonReader {
    int read(char[] buffer, int bufferOffset, int count);
}
