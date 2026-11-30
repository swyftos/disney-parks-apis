package x90;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import com.google.android.exoplayer2.offline.DownloadService;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\u001a!\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\b\u001a\u00020\u0000*\u00020\u0000H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Landroidx/compose/ui/graphics/i0;", DownloadService.KEY_FOREGROUND, "", "a", "(JJ)D", "textColorPrimary", "c", "(JJ)J", "b", "(J)J", "appcompat-theme_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class b {
    public static final double a(long j, long j2) {
        return m4.d.d(k0.j(j2), k0.j(j));
    }

    public static final long b(long j) {
        i0.a aVar = i0.b;
        return a(j, aVar.a()) > a(j, aVar.k()) ? aVar.a() : aVar.k();
    }

    public static final long c(long j, long j2) {
        return (i0.s(j2, i0.b.j()) || a(j, j2) < 4.5d) ? b(j) : j2;
    }
}
