package com.snap.camerakit.internal;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import com.snap.camerakit.lenses.LensesComponent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class td3 implements pq2 {
    public final /* synthetic */ LensesComponent.MediaPicker.View a;

    public td3(LensesComponent.MediaPicker.View view) {
        this.a = view;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        ViewStub viewStub = (ViewStub) obj;
        vc0.j(viewStub, "stub");
        ViewParent parent = viewStub.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            Object obj2 = this.a;
            int iIndexOfChild = viewGroup.indexOfChild(viewStub);
            viewGroup.removeViewInLayout(viewStub);
            viewGroup.addView((View) obj2, iIndexOfChild, viewStub.getLayoutParams());
        }
        return this.a;
    }
}
