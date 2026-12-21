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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class C2379a extends View implements SubtitleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<C> f21002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<L0.a> f21003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f21005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private M1.a f21006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f21007f;

    public C2379a(Context context) {
        this(context, null);
    }

    private static L0.a b(L0.a aVar) {
        L0.a.b bVarP = aVar.a().k(-3.4028235E38f).l(Integer.MIN_VALUE).p(null);
        if (aVar.f5117f == 0) {
            bVarP.h(1.0f - aVar.f5116e, 0);
        } else {
            bVarP.h((-aVar.f5116e) - 1.0f, 1);
        }
        int i10 = aVar.f5118g;
        if (i10 == 0) {
            bVarP.i(2);
        } else if (i10 == 2) {
            bVarP.i(0);
        }
        return bVarP.a();
    }

    @Override // androidx.media3.ui.SubtitleView.a
    public void a(List<L0.a> list, M1.a aVar, float f10, int i10, float f11) {
        this.f21003b = list;
        this.f21006e = aVar;
        this.f21005d = f10;
        this.f21004c = i10;
        this.f21007f = f11;
        while (this.f21002a.size() < list.size()) {
            this.f21002a.add(new C(getContext()));
        }
        invalidate();
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        List<L0.a> list = this.f21003b;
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
        int i10 = paddingBottom - paddingTop;
        float f10 = F.f(this.f21004c, this.f21005d, height, i10);
        if (f10 <= 0.0f) {
            return;
        }
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            L0.a aVarB = list.get(i11);
            if (aVarB.f5127p != Integer.MIN_VALUE) {
                aVarB = b(aVarB);
            }
            this.f21002a.get(i11).b(aVarB, this.f21006e, f10, F.f(aVarB.f5125n, aVarB.f5126o, height, i10), this.f21007f, canvas, paddingLeft, paddingTop, width, paddingBottom);
        }
    }

    public C2379a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21002a = new ArrayList();
        this.f21003b = Collections.EMPTY_LIST;
        this.f21004c = 0;
        this.f21005d = 0.0533f;
        this.f21006e = M1.a.f7485g;
        this.f21007f = 0.08f;
    }
}
