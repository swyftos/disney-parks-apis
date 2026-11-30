package com.microblink.blinkcard.fragment.overlay.components.onboarding;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public class OnboardingPagerAdapter extends FragmentStatePagerAdapter {
    private final String[] IlIllIlIIl;
    private final int IllIIIIllI;
    private final int[][] IllIIIllII;
    private final int lIlIIIIlIl;
    private final int llIIIlllll;
    private final int llIIlIIlll;
    private final String[] llIIlIlIIl;

    public OnboardingPagerAdapter(FragmentManager fragmentManager, String[] strArr, String[] strArr2, int[] iArr, int i, int i2, int i3) {
        this(fragmentManager, 1, strArr, strArr2, iArr, i, i2, i3);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.llIIlIIlll;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int i) {
        int[] iArr = new int[1];
        int[][] iArr2 = this.IllIIIllII;
        if (i < iArr2.length) {
            iArr = iArr2[i];
        }
        int[] iArr3 = iArr;
        String[] strArr = this.llIIlIlIIl;
        String str = i < strArr.length ? strArr[i] : "";
        String[] strArr2 = this.IlIllIlIIl;
        return OnboardingFragment.newInstance(iArr3, str, this.llIIIlllll, i < strArr2.length ? strArr2[i] : "", this.IllIIIIllI, this.lIlIIIIlIl);
    }

    public OnboardingPagerAdapter(FragmentManager fragmentManager, String[] strArr, String[] strArr2, int[][] iArr, int i, int i2, int i3) {
        this(fragmentManager, 1, strArr, strArr2, iArr, i, i2, i3);
    }

    public OnboardingPagerAdapter(FragmentManager fragmentManager, int i, String[] strArr, String[] strArr2, int[] iArr, int i2, int i3, int i4) {
        super(fragmentManager, i);
        this.llIIlIlIIl = strArr;
        this.IlIllIlIIl = strArr2;
        this.llIIIlllll = i2;
        this.IllIIIIllI = i3;
        this.lIlIIIIlIl = i4;
        int length = strArr.length;
        length = strArr2.length > length ? strArr2.length : length;
        this.llIIlIIlll = iArr.length > length ? iArr.length : length;
    }

    public OnboardingPagerAdapter(FragmentManager fragmentManager, int i, String[] strArr, String[] strArr2, int[][] iArr, int i2, int i3, int i4) {
        super(fragmentManager, i);
        this.llIIlIlIIl = strArr;
        this.IlIllIlIIl = strArr2;
        this.IllIIIllII = iArr;
        this.llIIIlllll = i2;
        this.IllIIIIllI = i3;
        this.lIlIIIIlIl = i4;
        int length = strArr.length;
        length = strArr2.length > length ? strArr2.length : length;
        this.llIIlIIlll = iArr.length > length ? iArr.length : length;
    }
}
