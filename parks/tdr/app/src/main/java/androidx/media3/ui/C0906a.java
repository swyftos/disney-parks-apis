package androidx.media3.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: androidx.media3.ui.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CanvasSubtitleOutput.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0906a extends View implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<C> f11650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<M0.a> f11651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f11653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private N1.a f11654e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f11655f;

    public C0906a(Context context) {
        this(context, null);
    }

    private static M0.a b(M0.a aVar) {
        M0.a.b bVarP = aVar.a().k(-3.4028235E38f).l(Integer.MIN_VALUE).p(null);
        if (aVar.f2794f == 0) {
            bVarP.h(1.0f - aVar.f2793e, 0);
        } else {
            bVarP.h((-aVar.f2793e) - 1.0f, 1);
        }
        int i5 = aVar.f2795g;
        if (i5 == 0) {
            bVarP.i(2);
        } else if (i5 == 2) {
            bVarP.i(0);
        }
        return bVarP.a();
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public void a(List<M0.a> list, N1.a aVar, float f5, int i5, float f6) {
        this.f11651b = list;
        this.f11654e = aVar;
        this.f11653d = f5;
        this.f11652c = i5;
        this.f11655f = f6;
        while (this.f11650a.size() < list.size()) {
            this.f11650a.add(new C(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<M0.a> list = this.f11651b;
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
        int i5 = paddingBottom - paddingTop;
        float f5 = F.f(this.f11652c, this.f11653d, height, i5);
        if (f5 <= 0.0f) {
            return;
        }
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            M0.a aVarB = list.get(i6);
            if (aVarB.f2804p != Integer.MIN_VALUE) {
                aVarB = b(aVarB);
            }
            this.f11650a.get(i6).b(aVarB, this.f11654e, f5, F.f(aVarB.f2802n, aVarB.f2803o, height, i5), this.f11655f, canvas, paddingLeft, paddingTop, width, paddingBottom);
        }
    }

    public C0906a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11650a = new ArrayList();
        this.f11651b = Collections.EMPTY_LIST;
        this.f11652c = 0;
        this.f11653d = 0.0533f;
        this.f11654e = N1.a.f3138g;
        this.f11655f = 0.08f;
    }
}
