package X1;

import Ta.Q;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: X1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SidePropagation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C0733k extends I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f5029b = 3.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5030c = 80;

    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    private int h(View view, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        int i13 = this.f5030c;
        if (i13 == 8388611) {
            if (Q.y(view) == 1) {
                i13 = 5;
            } else {
                i13 = 3;
            }
        } else if (i13 == 8388613) {
            if (Q.y(view) == 1) {
                i13 = 3;
            } else {
                i13 = 5;
            }
        }
        if (i13 == 3) {
            return (i11 - i5) + Math.abs(i8 - i6);
        }
        if (i13 == 5) {
            return (i5 - i9) + Math.abs(i8 - i6);
        }
        if (i13 == 48) {
            return (i12 - i6) + Math.abs(i7 - i5);
        }
        if (i13 != 80) {
            return 0;
        }
        return (i6 - i10) + Math.abs(i7 - i5);
    }

    private int i(ViewGroup viewGroup) {
        int i5 = this.f5030c;
        return (i5 == 3 || i5 == 5 || i5 == 8388611 || i5 == 8388613) ? viewGroup.getWidth() : viewGroup.getHeight();
    }

    @Override // X1.p
    public long c(ViewGroup viewGroup, m mVar, s sVar, s sVar2) {
        int i5;
        int i6;
        int iCenterY;
        int i7;
        s sVar3 = sVar;
        if (sVar3 == null && sVar2 == null) {
            return 0L;
        }
        Rect rectV = mVar.v();
        if (sVar2 == null || e(sVar3) == 0) {
            i5 = -1;
        } else {
            sVar3 = sVar2;
            i5 = 1;
        }
        int iF = f(sVar3);
        int iG = g(sVar3);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(viewGroup.getTranslationX());
        int iRound2 = iArr[1] + Math.round(viewGroup.getTranslationY());
        int width = viewGroup.getWidth() + iRound;
        int height = viewGroup.getHeight() + iRound2;
        if (rectV != null) {
            int iCenterX = rectV.centerX();
            i7 = iRound2;
            iCenterY = rectV.centerY();
            i6 = iCenterX;
        } else {
            i6 = (iRound + width) / 2;
            iCenterY = (iRound2 + height) / 2;
            i7 = iRound2;
        }
        float fH = h(viewGroup, iF, iG, i6, iCenterY, iRound, i7, width, height) / i(viewGroup);
        long jU = mVar.u();
        if (jU < 0) {
            jU = 300;
        }
        return Math.round(((jU * ((long) i5)) / this.f5029b) * fH);
    }

    public void j(int i5) {
        this.f5030c = i5;
    }
}
