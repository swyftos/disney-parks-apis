package app.rive.rive_native;

import android.view.Surface;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0086 \u001a\u0011\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0001H\u0086 \u001a\u0011\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0001H\u0086 ¨\u0006\u000b"}, d2 = {"createRiveRenderer", ResidentOffersDataFactory.EMPTY_STRING, "surface", "Landroid/view/Surface;", "width", ResidentOffersDataFactory.EMPTY_STRING, "height", "destroyRiveRenderer", ResidentOffersDataFactory.EMPTY_STRING, "renderer", "markDestroyedRiveRenderer", "rive_native_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class RiveNativePluginKt {
    public static final native long createRiveRenderer(@NotNull Surface surface, int i, int i2);

    public static final native void destroyRiveRenderer(long j);

    public static final native void markDestroyedRiveRenderer(long j);
}
