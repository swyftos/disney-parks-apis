package W1;

import android.view.View;

/* JADX INFO: compiled from: VisibilityPropagation.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class I extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f12460a = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    private static int d(s sVar, int i10) {
        int[] iArr;
        if (sVar == null || (iArr = (int[]) sVar.f12597a.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i10];
    }

    @Override // W1.p
    public void a(s sVar) {
        View view = sVar.f12598b;
        Integer numValueOf = (Integer) sVar.f12597a.get("android:visibility:visibility");
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(view.getVisibility());
        }
        sVar.f12597a.put("android:visibilityPropagation:visibility", numValueOf);
        int[] iArr = {iRound, 0};
        view.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(view.getTranslationX());
        iArr[0] = iRound + (view.getWidth() / 2);
        int iRound2 = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iRound2;
        iArr[1] = iRound2 + (view.getHeight() / 2);
        sVar.f12597a.put("android:visibilityPropagation:center", iArr);
    }

    @Override // W1.p
    public String[] b() {
        return f12460a;
    }

    public int e(s sVar) {
        Integer num;
        if (sVar == null || (num = (Integer) sVar.f12597a.get("android:visibilityPropagation:visibility")) == null) {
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
