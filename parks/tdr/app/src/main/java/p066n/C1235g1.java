package p066n;

import F.c;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;
import p084r.d;
import p084r.k;

/* JADX INFO: renamed from: n.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DisplayInfoManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1235g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Size f18731e = new Size(1920, 1080);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Size f18732f = new Size(320, 240);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Size f18733g = new Size(640, 480);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f18734h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile C1235g1 f18735i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DisplayManager f18736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Size f18737b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f18738c = new k();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f18739d = new d();

    private C1235g1(Context context) {
        this.f18736a = (DisplayManager) context.getSystemService("display");
    }

    private Size a() {
        Size sizeB = b();
        int width = sizeB.getWidth() * sizeB.getHeight();
        Size size = f18731e;
        if (width > size.getWidth() * size.getHeight()) {
            sizeB = size;
        }
        return this.f18738c.a(sizeB);
    }

    private Size b() {
        Point point = new Point();
        d(false).getRealSize(point);
        Size size = new Size(point.x, point.y);
        if (c.c(size, f18732f) && (size = this.f18739d.a()) == null) {
            size = f18733g;
        }
        return size.getHeight() > size.getWidth() ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    public static C1235g1 c(Context context) {
        if (f18735i == null) {
            synchronized (f18734h) {
                try {
                    if (f18735i == null) {
                        f18735i = new C1235g1(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18735i;
    }

    private Display e(Display[] displayArr, boolean z4) {
        Display display = null;
        int i5 = -1;
        for (Display display2 : displayArr) {
            if (!z4 || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i6 = point.x;
                int i7 = point.y;
                if (i6 * i7 > i5) {
                    display = display2;
                    i5 = i6 * i7;
                }
            }
        }
        return display;
    }

    public Display d(boolean z4) {
        Display[] displays = this.f18736a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display displayE = e(displays, z4);
        if (displayE == null && z4) {
            displayE = e(displays, false);
        }
        if (displayE != null) {
            return displayE;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    Size f() {
        if (this.f18737b != null) {
            return this.f18737b;
        }
        this.f18737b = a();
        return this.f18737b;
    }

    void g() {
        this.f18737b = a();
    }
}
