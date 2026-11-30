package com.disney.wdpro.support.util.glide;

import android.content.Context;
import android.util.Size;
import android.webkit.URLUtil;
import com.baidu.platform.comapi.map.MapBundleKey;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/support/util/glide/GlideUtil;", "", "<init>", "()V", "Companion", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GlideUtil {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0087@¢\u0006\u0002\u0010\fJ \u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/util/glide/GlideUtil$Companion;", "", "<init>", "()V", "loadNetworkDrawable", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "uri", "", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "Landroid/util/Size;", "(Landroid/content/Context;Ljava/lang/String;Landroid/util/Size;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadNetworkBitmap", "Landroid/graphics/Bitmap;", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Object loadNetworkDrawable$default(Companion companion, Context context, String str, Size size, Continuation continuation, int i, Object obj) {
            if ((i & 4) != 0) {
                size = new Size(Integer.MIN_VALUE, Integer.MIN_VALUE);
            }
            return companion.loadNetworkDrawable(context, str, size, continuation);
        }

        public final Object loadNetworkBitmap(Context context, String str, Continuation continuation) {
            if (str.length() != 0 && URLUtil.isNetworkUrl(str)) {
                return BuildersKt.withContext(Dispatchers.getIO(), new GlideUtil$Companion$loadNetworkBitmap$2(context, str, null), continuation);
            }
            return null;
        }

        public final Object loadNetworkDrawable(Context context, String str, Size size, Continuation continuation) {
            if (str.length() != 0 && URLUtil.isNetworkUrl(str)) {
                return BuildersKt.withContext(Dispatchers.getIO(), new GlideUtil$Companion$loadNetworkDrawable$2(context, str, size, null), continuation);
            }
            return null;
        }
    }

    public static final Object loadNetworkDrawable(Context context, String str, Size size, Continuation continuation) {
        return INSTANCE.loadNetworkDrawable(context, str, size, continuation);
    }
}
