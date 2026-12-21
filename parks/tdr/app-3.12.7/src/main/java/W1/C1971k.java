package W1;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import p159m0.Q;

/* JADX INFO: renamed from: W1.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SidePropagation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class C1971k extends I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f12524b = 3.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f12525c = 80;

    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    /* JADX WARN: Code duplicated, block: B:7:0x0012  */
    private int h(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = this.f12525c;
        if (i18 == 8388611) {
            if (Q.y(view) == 1) {
                i18 = 5;
            } else {
                i18 = 3;
            }
        } else if (i18 == 8388613) {
            if (Q.y(view) == 1) {
                i18 = 3;
            } else {
                i18 = 5;
            }
        }
        if (i18 == 3) {
            return (i16 - i10) + Math.abs(i13 - i11);
        }
        if (i18 == 5) {
            return (i10 - i14) + Math.abs(i13 - i11);
        }
        if (i18 == 48) {
            return (i17 - i11) + Math.abs(i12 - i10);
        }
        if (i18 != 80) {
            return 0;
        }
        return (i11 - i15) + Math.abs(i12 - i10);
    }

    private int i(ViewGroup viewGroup) {
        int i10 = this.f12525c;
        return (i10 == 3 || i10 == 5 || i10 == 8388611 || i10 == 8388613) ? viewGroup.getWidth() : viewGroup.getHeight();
    }

    @Override // W1.p
    public long c(ViewGroup viewGroup, m mVar, s sVar, s sVar2) {
        int i10;
        int i11;
        int iCenterY;
        int i12;
        s sVar3 = sVar;
        if (sVar3 == null && sVar2 == null) {
            return 0L;
        }
        Rect rectV = mVar.v();
        if (sVar2 == null || e(sVar3) == 0) {
            i10 = -1;
        } else {
            sVar3 = sVar2;
            i10 = 1;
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
            i12 = iRound2;
            iCenterY = rectV.centerY();
            i11 = iCenterX;
        } else {
            i11 = (iRound + width) / 2;
            iCenterY = (iRound2 + height) / 2;
            i12 = iRound2;
        }
        float fH = h(viewGroup, iF, iG, i11, iCenterY, iRound, i12, width, height) / i(viewGroup);
        long jU = mVar.u();
        if (jU < 0) {
            jU = 300;
        }
        return Math.round(((jU * ((long) i10)) / this.f12524b) * fH);
    }

    public void j(int i10) {
        this.f12525c = i10;
    }
}
