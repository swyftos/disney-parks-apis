package hk0;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class pl {
    public static final pl a = new pl();

    public static MediaCodec c(final String str) {
        return (MediaCodec) h2.a(new f0() { // from class: hk0.ol
            @Override // hk0.f0
            public final Object call() {
                return pl.e(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MediaCodec d(go goVar) throws in {
        dj djVar;
        MediaCodecInfo codecInfoAt;
        String str;
        if (!goVar.e) {
            djVar = goVar.c;
        } else if (goVar.a.b()) {
            fi fiVar = fi.VIDEO;
            djVar = new dj(fiVar, fiVar != fi.AUDIO ? "OMX.google.h264.encoder" : "OMX.google.aac.encoder");
        } else {
            djVar = new dj(fi.AUDIO, "OMX.google.aac.encoder");
        }
        if (djVar != null && (str = djVar.a) != null) {
            return c(str);
        }
        String strA = goVar.a.a();
        Object[] args = {strA};
        Intrinsics.checkNotNullParameter(args, "args");
        int codecCount = MediaCodecList.getCodecCount();
        int i = 0;
        loop0: while (true) {
            if (i >= codecCount) {
                codecInfoAt = null;
                break;
            }
            codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equalsIgnoreCase(strA)) {
                        break loop0;
                    }
                }
            }
            i++;
        }
        String name = codecInfoAt != null ? codecInfoAt.getName() : null;
        Object[] args2 = {name};
        Intrinsics.checkNotNullParameter(args2, "args");
        if (name != null) {
            return c(name);
        }
        Object[] args3 = new Object[0];
        Intrinsics.checkNotNullParameter(args3, "args");
        dd codecType = dd.ENCODER;
        Intrinsics.checkNotNullParameter(codecType, "codecType");
        throw new in(codecType, "No codec name was found", null, null, 60);
    }

    public static MediaCodec e(String str) throws in {
        try {
            return (MediaCodec) com.google.common.base.s.t(MediaCodec.createByCodecName(str), "null codec");
        } catch (Exception e) {
            dd codecType = dd.ENCODER;
            Intrinsics.checkNotNullParameter(codecType, "codecType");
            throw new in(codecType, null, e, str, 48);
        }
    }

    public final MediaCodec b(final go goVar) {
        f0 f0Var = new f0() { // from class: hk0.nl
            @Override // hk0.f0
            public final Object call() {
                return this.a.d(goVar);
            }
        };
        yh.a("MimeTools#createCodecByEncoderConfiguration");
        return (MediaCodec) f0Var.call();
    }
}
