package p171n;

import F.c;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Size;
import android.view.Display;
import p222r.d;
import p222r.k;

/* JADX INFO: renamed from: n.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DisplayInfoManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C4581g1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Size f48479e = new Size(1920, 1080);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Size f48480f = new Size(320, 240);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Size f48481g = new Size(640, 480);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f48482h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile C4581g1 f48483i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DisplayManager f48484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Size f48485b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f48486c = new k();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f48487d = new d();

    private C4581g1(Context context) {
        this.f48484a = (DisplayManager) context.getSystemService("display");
    }

    private Size a() {
        Size sizeB = b();
        int width = sizeB.getWidth() * sizeB.getHeight();
        Size size = f48479e;
        if (width > size.getWidth() * size.getHeight()) {
            sizeB = size;
        }
        return this.f48486c.a(sizeB);
    }

    private Size b() {
        Point point = new Point();
        d(false).getRealSize(point);
        Size size = new Size(point.x, point.y);
        if (c.c(size, f48480f) && (size = this.f48487d.a()) == null) {
            size = f48481g;
        }
        return size.getHeight() > size.getWidth() ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    public static C4581g1 c(Context context) {
        if (f48483i == null) {
            synchronized (f48482h) {
                try {
                    if (f48483i == null) {
                        f48483i = new C4581g1(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f48483i;
    }

    private Display e(Display[] displayArr, boolean z10) {
        Display display = null;
        int i10 = -1;
        for (Display display2 : displayArr) {
            if (!z10 || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i11 = point.x;
                int i12 = point.y;
                if (i11 * i12 > i10) {
                    display = display2;
                    i10 = i11 * i12;
                }
            }
        }
        return display;
    }

    public Display d(boolean z10) {
        Display[] displays = this.f48484a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display displayE = e(displays, z10);
        if (displayE == null && z10) {
            displayE = e(displays, false);
        }
        if (displayE != null) {
            return displayE;
        }
        throw new IllegalArgumentException("No display can be found from the input display manager!");
    }

    Size f() {
        if (this.f48485b != null) {
            return this.f48485b;
        }
        this.f48485b = a();
        return this.f48485b;
    }

    void g() {
        this.f48485b = a();
    }
}
