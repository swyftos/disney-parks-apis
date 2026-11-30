package com.disney.wdpro.family_and_friends_ui.flutter;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0014J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0014¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedApiPigeonCodec;", "Lio/flutter/plugin/common/StandardMessageCodec;", "<init>", "()V", "readValueOfType", "", "type", "", "buffer", "Ljava/nio/ByteBuffer;", "writeValue", "", "stream", "Ljava/io/ByteArrayOutputStream;", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
class ProfileEmbedApiPigeonCodec extends StandardMessageCodec {
    @Nullable
    protected Object readValueOfType(byte type, @NotNull ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (type == -127) {
            Long l = (Long) readValue(buffer);
            if (l != null) {
                return ProfileEmbedGuestIdType.INSTANCE.ofRaw((int) l.longValue());
            }
            return null;
        }
        if (type == -126) {
            Long l2 = (Long) readValue(buffer);
            if (l2 != null) {
                return ProfileEmbedBannerKind.INSTANCE.ofRaw((int) l2.longValue());
            }
            return null;
        }
        if (type == -125) {
            Object value = readValue(buffer);
            List<? extends Object> list = value instanceof List ? (List) value : null;
            if (list != null) {
                return ProfileEmbedGuestId.INSTANCE.fromList(list);
            }
            return null;
        }
        if (type != -124) {
            return super.readValueOfType(type, buffer);
        }
        Object value2 = readValue(buffer);
        List<? extends Object> list2 = value2 instanceof List ? (List) value2 : null;
        if (list2 != null) {
            return PartyFlowResultPayload.INSTANCE.fromList(list2);
        }
        return null;
    }

    protected void writeValue(@NotNull ByteArrayOutputStream stream, @Nullable Object value) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        if (value instanceof ProfileEmbedGuestIdType) {
            stream.write(TsExtractor.TS_STREAM_TYPE_AC3);
            writeValue(stream, Long.valueOf(((ProfileEmbedGuestIdType) value).getRaw()));
            return;
        }
        if (value instanceof ProfileEmbedBannerKind) {
            stream.write(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
            writeValue(stream, Long.valueOf(((ProfileEmbedBannerKind) value).getRaw()));
        } else if (value instanceof ProfileEmbedGuestId) {
            stream.write(131);
            writeValue(stream, ((ProfileEmbedGuestId) value).toList());
        } else if (!(value instanceof PartyFlowResultPayload)) {
            super.writeValue(stream, value);
        } else {
            stream.write(132);
            writeValue(stream, ((PartyFlowResultPayload) value).toList());
        }
    }
}
