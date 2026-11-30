package cl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0012\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcl/f;", "Lio/flutter/plugin/common/StandardMessageCodec;", "<init>", "()V", "", "type", "Ljava/nio/ByteBuffer;", "buffer", "", "readValueOfType", "(BLjava/nio/ByteBuffer;)Ljava/lang/Object;", "Ljava/io/ByteArrayOutputStream;", "stream", "value", "", "writeValue", "(Ljava/io/ByteArrayOutputStream;Ljava/lang/Object;)V", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
class f extends StandardMessageCodec {
    @Nullable
    protected Object readValueOfType(byte type, @NotNull ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (type == -127) {
            Long l = (Long) readValue(buffer);
            if (l != null) {
                return m.INSTANCE.a((int) l.longValue());
            }
            return null;
        }
        if (type == -126) {
            Object value = readValue(buffer);
            List<? extends Object> list = value instanceof List ? (List) value : null;
            if (list != null) {
                return ThemeRequest.INSTANCE.a(list);
            }
            return null;
        }
        if (type == -125) {
            Object value2 = readValue(buffer);
            List<? extends Object> list2 = value2 instanceof List ? (List) value2 : null;
            if (list2 != null) {
                return ComponentThemeBundle.INSTANCE.a(list2);
            }
            return null;
        }
        if (type == -124) {
            Object value3 = readValue(buffer);
            List<? extends Object> list3 = value3 instanceof List ? (List) value3 : null;
            if (list3 != null) {
                return NavigationBarTokensData.INSTANCE.a(list3);
            }
            return null;
        }
        if (type != -123) {
            return super.readValueOfType(type, buffer);
        }
        Object value4 = readValue(buffer);
        List<? extends Object> list4 = value4 instanceof List ? (List) value4 : null;
        if (list4 != null) {
            return TabBarTypographyData.INSTANCE.a(list4);
        }
        return null;
    }

    protected void writeValue(@NotNull ByteArrayOutputStream stream, @Nullable Object value) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        if (value instanceof m) {
            stream.write(RecyclerViewConstants.BUTTON_ITEM);
            writeValue(stream, Long.valueOf(((m) value).getRaw()));
            return;
        }
        if (value instanceof ThemeRequest) {
            stream.write(RecyclerViewConstants.TEXT_AND_DESCRIPTION_ITEM);
            writeValue(stream, ((ThemeRequest) value).a());
            return;
        }
        if (value instanceof ComponentThemeBundle) {
            stream.write(RecyclerViewConstants.PASS_AND_GUESTS_INFO_ITEM);
            writeValue(stream, ((ComponentThemeBundle) value).b());
        } else if (value instanceof NavigationBarTokensData) {
            stream.write(132);
            writeValue(stream, ((NavigationBarTokensData) value).F());
        } else if (!(value instanceof TabBarTypographyData)) {
            super.writeValue(stream, value);
        } else {
            stream.write(133);
            writeValue(stream, ((TabBarTypographyData) value).f());
        }
    }
}
