package io.flutter.plugins.videoplayer;

import com.snap.camerakit.internal.n36;
import io.flutter.plugin.common.StandardMethodCodec;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"MessagesPigeonMethodCodec", "Lio/flutter/plugin/common/StandardMethodCodec;", "getMessagesPigeonMethodCodec", "()Lio/flutter/plugin/common/StandardMethodCodec;", "video_player_android_release"}, k = 2, mv = {2, 2, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class MessagesKt {

    @NotNull
    private static final StandardMethodCodec MessagesPigeonMethodCodec = new StandardMethodCodec(new MessagesPigeonCodec());

    @NotNull
    public static final StandardMethodCodec getMessagesPigeonMethodCodec() {
        return MessagesPigeonMethodCodec;
    }
}
