package hk0;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class q1 {
    public static final String[] a = {"mime"};
    public static final String[] b = {"width", "height", "rotation-degrees", "color-transfer", "color-range"};
    public static final String[] c = {"channel-count", "sample-rate", "pcm-encoding"};

    static {
        p2 p2Var = p2.STRING;
        Pair pair = TuplesKt.to("mime", p2Var);
        p2 p2Var2 = p2.INTEGER;
        Pair pair2 = TuplesKt.to("max-input-size", p2Var2);
        Pair pair3 = TuplesKt.to("language", p2Var);
        Pair pair4 = TuplesKt.to("durationUs", CollectionsKt.listOf((Object[]) new p2[]{p2.LONG, p2Var2}));
        Pair pair5 = TuplesKt.to("track-id", CollectionsKt.listOf((Object[]) new p2[]{p2Var, p2Var2}));
        Pair pair6 = TuplesKt.to("profile", p2Var2);
        Pair pair7 = TuplesKt.to("level", p2Var2);
        Pair pair8 = TuplesKt.to("low-latency", p2Var2);
        Pair pair9 = TuplesKt.to("codecs-string", p2Var);
        Pair pair10 = TuplesKt.to("priority", p2Var2);
        Pair pair11 = TuplesKt.to("latency", p2Var2);
        p2 p2Var3 = p2.FLOAT;
        MapsKt.hashMapOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, TuplesKt.to("frame-rate", CollectionsKt.listOf((Object[]) new p2[]{p2Var3, p2Var2})), TuplesKt.to("i-frame-interval", CollectionsKt.listOf((Object[]) new p2[]{p2Var3, p2Var2})), TuplesKt.to("color-format", p2Var2), TuplesKt.to("bitrate", p2Var2), TuplesKt.to("width", p2Var2), TuplesKt.to("height", p2Var2), TuplesKt.to("rotation-degrees", p2Var2), TuplesKt.to("color-transfer", p2Var2), TuplesKt.to("color-standard", p2Var2), TuplesKt.to("color-range", p2Var2), TuplesKt.to("hdr-static-info", p2.BYTE_BUFFER), TuplesKt.to("channel-mask", p2Var2), TuplesKt.to("channel-count", p2Var2), TuplesKt.to("pcm-encoding", p2Var2), TuplesKt.to("sample-rate", p2Var2), TuplesKt.to("aac-profile", p2Var2));
    }

    public static final ByteBuffer a(MediaFormat mediaFormat) {
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        return mediaFormat.getByteBuffer("csd-0");
    }

    public static final boolean b(MediaFormat mediaFormat, MediaFormat mediaFormat2) {
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        Intrinsics.checkNotNullParameter(mediaFormat2, "mediaFormat");
        if (c(mediaFormat, mediaFormat2, a, p2.STRING) && c(mediaFormat, mediaFormat2, b, p2.INTEGER)) {
            ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("csd-%s", Arrays.copyOf(new Object[]{0}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            int i = 0;
            while (true) {
                if (!mediaFormat.containsKey(str) && !mediaFormat2.containsKey(str)) {
                    return true;
                }
                ByteBuffer byteBuffer = mediaFormat.getByteBuffer(str);
                if (byteBuffer == null) {
                    byteBuffer = byteBufferOrder;
                }
                ByteBuffer byteBuffer2 = mediaFormat2.getByteBuffer(str);
                if (byteBuffer2 == null) {
                    byteBuffer2 = byteBufferOrder;
                }
                if (byteBuffer.compareTo(byteBuffer2) == 0) {
                    i++;
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                    str = String.format("csd-%s", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                }
            }
        }
        return false;
    }

    public static final boolean c(MediaFormat mediaFormat, MediaFormat mediaFormat2, String[] strArr, p2 p2Var) {
        int i = r0.a[p2Var.ordinal()];
        if (i == 1) {
            for (String str : strArr) {
                boolean zContainsKey = mediaFormat.containsKey(str);
                boolean zContainsKey2 = mediaFormat2.containsKey(str);
                if (zContainsKey && zContainsKey2) {
                    if (mediaFormat.getInteger(str) != mediaFormat2.getInteger(str)) {
                        return false;
                    }
                } else if (zContainsKey || zContainsKey2) {
                    return false;
                }
            }
        } else if (i == 2) {
            for (String str2 : strArr) {
                boolean zContainsKey3 = mediaFormat.containsKey(str2);
                boolean zContainsKey4 = mediaFormat2.containsKey(str2);
                if (zContainsKey3 && zContainsKey4) {
                    if (Math.abs(mediaFormat.getFloat(str2) - mediaFormat2.getFloat(str2)) > 1.0E-10f) {
                        return false;
                    }
                } else if (zContainsKey3 || zContainsKey4) {
                    return false;
                }
            }
        } else {
            if (i != 3) {
                return false;
            }
            for (String str3 : strArr) {
                boolean zContainsKey5 = mediaFormat.containsKey(str3);
                boolean zContainsKey6 = mediaFormat2.containsKey(str3);
                if (zContainsKey5 && zContainsKey6) {
                    if (!Intrinsics.areEqual(mediaFormat.getString(str3), mediaFormat2.getString(str3))) {
                        return false;
                    }
                } else if (zContainsKey5 || zContainsKey6) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final void d(MediaFormat mediaFormat) {
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        Intrinsics.checkNotNullParameter("max-height", "key");
        if (mediaFormat.containsKey("max-height")) {
            try {
                mediaFormat.getInteger("max-height");
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    public static final void e(MediaFormat mediaFormat) {
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        Intrinsics.checkNotNullParameter("max-input-size", "key");
        if (mediaFormat.containsKey("max-input-size")) {
            try {
                mediaFormat.getInteger("max-input-size");
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    public static final void f(MediaFormat mediaFormat) {
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        Intrinsics.checkNotNullParameter("max-width", "key");
        if (mediaFormat.containsKey("max-width")) {
            try {
                mediaFormat.getInteger("max-width");
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
    }

    public static final int g(MediaFormat mediaFormat) {
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        if (mediaFormat.containsKey("profile")) {
            return mediaFormat.getInteger("profile");
        }
        return 1;
    }

    public static final boolean h(MediaFormat mediaFormat) {
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        Intrinsics.checkNotNullParameter(mediaFormat, "<this>");
        String string = mediaFormat.getString("mime");
        return (string != null ? StringsKt.startsWith$default(string, "audio/", false, 2, (Object) null) : false) && mediaFormat.containsKey("sample-rate") && mediaFormat.containsKey("channel-count");
    }
}
