package androidx.media3.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class CanvasSubtitleOutput extends View implements SubtitleView.a {
    private final List<a0> a;
    private List<y5.a> b;
    private int c;
    private float d;
    private o8.a e;
    private float f;

    public CanvasSubtitleOutput(Context context) {
        this(context, null);
    }

    private static y5.a b(y5.a aVar) {
        y5.a.b bVarP = aVar.a().k(-3.4028235E38f).l(LinearLayoutManager.INVALID_OFFSET).p((Layout.Alignment) null);
        if (aVar.f == 0) {
            bVarP.h(1.0f - aVar.e, 0);
        } else {
            bVarP.h((-aVar.e) - 1.0f, 1);
        }
        int i = aVar.g;
        if (i == 0) {
            bVarP.i(2);
        } else if (i == 2) {
            bVarP.i(0);
        }
        return bVarP.a();
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public void a(List<y5.a> list, o8.a aVar, float f, int i, float f2) {
        this.b = list;
        this.e = aVar;
        this.d = f;
        this.c = i;
        this.f = f2;
        while (this.a.size() < list.size()) {
            this.a.add(new a0(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<y5.a> list = this.b;
        if (list.isEmpty()) {
            return;
        }
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int width = getWidth() - getPaddingRight();
        int paddingBottom = height - getPaddingBottom();
        if (paddingBottom <= paddingTop || width <= paddingLeft) {
            return;
        }
        int i = paddingBottom - paddingTop;
        float f = d0.f(this.c, this.d, height, i);
        if (f <= 0.0f) {
            return;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            y5.a aVarB = list.get(i2);
            if (aVarB.p != Integer.MIN_VALUE) {
                aVarB = b(aVarB);
            }
            this.a.get(i2).b(aVarB, this.e, f, d0.f(aVarB.n, aVarB.o, height, i), this.f, canvas, paddingLeft, paddingTop, width, paddingBottom);
        }
    }

    public CanvasSubtitleOutput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList();
        this.b = Collections.EMPTY_LIST;
        this.c = 0;
        this.d = 0.0533f;
        this.e = o8.a.g;
        this.f = 0.08f;
    }
}
