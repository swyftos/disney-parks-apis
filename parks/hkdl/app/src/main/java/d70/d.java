package d70;

import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.TypedValue;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Instrumented
public class d implements c70.c {
    private static int offSet;
    private final String TAG = getClass().getSimpleName();
    private Rect framingRect;

    public d() {
        offSet = (int) TypedValue.applyDimension(1, 32.0f, Resources.getSystem().getDisplayMetrics());
    }

    protected static int e(int i, int i2, int i3) throws IllegalArgumentException {
        int i4 = i - offSet;
        if (i4 >= i2) {
            return i4 > i3 ? i3 : i4;
        }
        throw new IllegalArgumentException("The requested scan area dimension has hit the minimal allowed value! The used ScanAreaManager doesn't accept such small scan area! Please increase the dimension or use a different ScanAreaManager");
    }

    private int f(int i) throws IllegalArgumentException {
        return e(i, 120, 1440);
    }

    private int g(int i) throws IllegalArgumentException {
        return e(i, 120, 2560);
    }

    @Override // c70.c
    public synchronized Rect a(Point point) throws IllegalArgumentException {
        try {
            if (this.framingRect == null) {
                if (point == null) {
                    return null;
                }
                int iG = g(point.x);
                int iF = f(point.y);
                int i = offSet;
                this.framingRect = new Rect(i, i, iG, iF);
                LogInstrumentation.d(this.TAG, "Calculated scanning rect: " + this.framingRect);
            }
            return this.framingRect;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // c70.c
    public boolean b() {
        return true;
    }

    @Override // c70.c
    public boolean c() {
        return true;
    }

    @Override // c70.c
    public int d() {
        return ae0.b.a;
    }
}
