package X1;

import android.view.View;

/* JADX INFO: compiled from: VisibilityPropagation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class I extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f4965a = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    private static int d(s sVar, int i5) {
        int[] iArr;
        if (sVar == null || (iArr = (int[]) sVar.f5102a.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i5];
    }

    @Override // X1.p
    public void a(s sVar) {
        View view = sVar.f5103b;
        Integer numValueOf = (Integer) sVar.f5102a.get("android:visibility:visibility");
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(view.getVisibility());
        }
        sVar.f5102a.put("android:visibilityPropagation:visibility", numValueOf);
        int[] iArr = {iRound, 0};
        view.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(view.getTranslationX());
        iArr[0] = iRound + (view.getWidth() / 2);
        int iRound2 = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iRound2;
        iArr[1] = iRound2 + (view.getHeight() / 2);
        sVar.f5102a.put("android:visibilityPropagation:center", iArr);
    }

    @Override // X1.p
    public String[] b() {
        return f4965a;
    }

    public int e(s sVar) {
        Integer num;
        if (sVar == null || (num = (Integer) sVar.f5102a.get("android:visibilityPropagation:visibility")) == null) {
            return 8;
        }
        return num.intValue();
    }

    public int f(s sVar) {
        return d(sVar, 0);
    }

    public int g(s sVar) {
        return d(sVar, 1);
    }
}
