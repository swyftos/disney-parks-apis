package io.flutter.plugins.videoplayer;

import com.snap.camerakit.internal.n36;
import com.venuenext.vncoredata.utils.Utils;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0014J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0014¨\u0006\u000f"}, d2 = {"Lio/flutter/plugins/videoplayer/MessagesPigeonCodec;", "Lio/flutter/plugin/common/StandardMessageCodec;", "<init>", "()V", "readValueOfType", Utils.Str.EMPTY_STRING, "type", Utils.Str.EMPTY_STRING, "buffer", "Ljava/nio/ByteBuffer;", "writeValue", Utils.Str.EMPTY_STRING, "stream", "Ljava/io/ByteArrayOutputStream;", "value", "video_player_android_release"}, k = 1, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
@SourceDebugExtension({"SMAP\nMessages.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Messages.kt\nio/flutter/plugins/videoplayer/MessagesPigeonCodec\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1152:1\n1#2:1153\n*E\n"})
class MessagesPigeonCodec extends StandardMessageCodec {
    @Override // io.flutter.plugin.common.StandardMessageCodec
    @Nullable
    protected Object readValueOfType(byte type, @NotNull ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        if (type == -127) {
            Long l = (Long) readValue(buffer);
            if (l != null) {
                return PlatformVideoFormat.INSTANCE.ofRaw((int) l.longValue());
            }
            return null;
        }
        if (type == -126) {
            Long l2 = (Long) readValue(buffer);
            if (l2 != null) {
                return PlatformPlaybackState.INSTANCE.ofRaw((int) l2.longValue());
            }
            return null;
        }
        if (type == -125) {
            Object value = readValue(buffer);
            List<? extends Object> list = value instanceof List ? (List) value : null;
            if (list != null) {
                return InitializationEvent.INSTANCE.fromList(list);
            }
            return null;
        }
        if (type == -124) {
            Object value2 = readValue(buffer);
            List<? extends Object> list2 = value2 instanceof List ? (List) value2 : null;
            if (list2 != null) {
                return PlaybackStateChangeEvent.INSTANCE.fromList(list2);
            }
            return null;
        }
        if (type == -123) {
            Object value3 = readValue(buffer);
            List<? extends Object> list3 = value3 instanceof List ? (List) value3 : null;
            if (list3 != null) {
                return IsPlayingStateEvent.INSTANCE.fromList(list3);
            }
            return null;
        }
        if (type == -122) {
            Object value4 = readValue(buffer);
            List<? extends Object> list4 = value4 instanceof List ? (List) value4 : null;
            if (list4 != null) {
                return AudioTrackChangedEvent.INSTANCE.fromList(list4);
            }
            return null;
        }
        if (type == -121) {
            Object value5 = readValue(buffer);
            List<? extends Object> list5 = value5 instanceof List ? (List) value5 : null;
            if (list5 != null) {
                return PlatformVideoViewCreationParams.INSTANCE.fromList(list5);
            }
            return null;
        }
        if (type == -120) {
            Object value6 = readValue(buffer);
            List<? extends Object> list6 = value6 instanceof List ? (List) value6 : null;
            if (list6 != null) {
                return CreationOptions.INSTANCE.fromList(list6);
            }
            return null;
        }
        if (type == -119) {
            Object value7 = readValue(buffer);
            List<? extends Object> list7 = value7 instanceof List ? (List) value7 : null;
            if (list7 != null) {
                return TexturePlayerIds.INSTANCE.fromList(list7);
            }
            return null;
        }
        if (type == -118) {
            Object value8 = readValue(buffer);
            List<? extends Object> list8 = value8 instanceof List ? (List) value8 : null;
            if (list8 != null) {
                return PlaybackState.INSTANCE.fromList(list8);
            }
            return null;
        }
        if (type == -117) {
            Object value9 = readValue(buffer);
            List<? extends Object> list9 = value9 instanceof List ? (List) value9 : null;
            if (list9 != null) {
                return AudioTrackMessage.INSTANCE.fromList(list9);
            }
            return null;
        }
        if (type == -116) {
            Object value10 = readValue(buffer);
            List<? extends Object> list10 = value10 instanceof List ? (List) value10 : null;
            if (list10 != null) {
                return ExoPlayerAudioTrackData.INSTANCE.fromList(list10);
            }
            return null;
        }
        if (type != -115) {
            return super.readValueOfType(type, buffer);
        }
        Object value11 = readValue(buffer);
        List<? extends Object> list11 = value11 instanceof List ? (List) value11 : null;
        if (list11 != null) {
            return NativeAudioTrackData.INSTANCE.fromList(list11);
        }
        return null;
    }

    @Override // io.flutter.plugin.common.StandardMessageCodec
    protected void writeValue(@NotNull ByteArrayOutputStream stream, @Nullable Object value) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        if (value instanceof PlatformVideoFormat) {
            stream.write(n36.LENSSTUDIO_ONBOARDING_ENTRY_POINT_FIELD_NUMBER);
            writeValue(stream, Long.valueOf(((PlatformVideoFormat) value).getRaw()));
            return;
        }
        if (value instanceof PlatformPlaybackState) {
            stream.write(130);
            writeValue(stream, Long.valueOf(((PlatformPlaybackState) value).getRaw()));
            return;
        }
        if (value instanceof InitializationEvent) {
            stream.write(n36.DAILY_CURRENCY_CONVERSION_RATE_FIELD_NUMBER);
            writeValue(stream, ((InitializationEvent) value).toList());
            return;
        }
        if (value instanceof PlaybackStateChangeEvent) {
            stream.write(n36.PHONE_MESSAGE_DELIVER_STATUS_FIELD_NUMBER);
            writeValue(stream, ((PlaybackStateChangeEvent) value).toList());
            return;
        }
        if (value instanceof IsPlayingStateEvent) {
            stream.write(n36.CREATIVE_KIT_SHARE_BUTTON_VISIBLE_FIELD_NUMBER);
            writeValue(stream, ((IsPlayingStateEvent) value).toList());
            return;
        }
        if (value instanceof AudioTrackChangedEvent) {
            stream.write(n36.GALLERY_SNAP_DELETE_SERVER_FIELD_NUMBER);
            writeValue(stream, ((AudioTrackChangedEvent) value).toList());
            return;
        }
        if (value instanceof PlatformVideoViewCreationParams) {
            stream.write(n36.GALLERY_SNAP_CREATE_SERVER_FIELD_NUMBER);
            writeValue(stream, ((PlatformVideoViewCreationParams) value).toList());
            return;
        }
        if (value instanceof CreationOptions) {
            stream.write(n36.BITMOJI_APP_STICKER_PICKER_VIEW_FIELD_NUMBER);
            writeValue(stream, ((CreationOptions) value).toList());
            return;
        }
        if (value instanceof TexturePlayerIds) {
            stream.write(n36.BITMOJI_APP_STICKER_AUTOSUGGEST_FIELD_NUMBER);
            writeValue(stream, ((TexturePlayerIds) value).toList());
            return;
        }
        if (value instanceof PlaybackState) {
            stream.write(n36.BITMOJI_APP_STICKER_PREVIEW_FIELD_NUMBER);
            writeValue(stream, ((PlaybackState) value).toList());
            return;
        }
        if (value instanceof AudioTrackMessage) {
            stream.write(n36.BITMOJI_APP_STICKER_TAB_OPEN_FIELD_NUMBER);
            writeValue(stream, ((AudioTrackMessage) value).toList());
        } else if (value instanceof ExoPlayerAudioTrackData) {
            stream.write(n36.BITMOJI_APP_FORGOT_PASSWORD_TAP_FIELD_NUMBER);
            writeValue(stream, ((ExoPlayerAudioTrackData) value).toList());
        } else if (!(value instanceof NativeAudioTrackData)) {
            super.writeValue(stream, value);
        } else {
            stream.write(n36.MERLIN_AUTH_MAGIC_CODE_SUBMIT_FIELD_NUMBER);
            writeValue(stream, ((NativeAudioTrackData) value).toList());
        }
    }
}
