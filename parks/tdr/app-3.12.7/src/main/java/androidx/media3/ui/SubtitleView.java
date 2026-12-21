package androidx.media3.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class SubtitleView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<L0.a> f20976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private M1.a f20977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f20979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f20980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f20981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f20982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f20983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f20984i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private View f20985j;

    interface a {
        void a(List<L0.a> list, M1.a aVar, float f10, int i10, float f11);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20976a = Collections.EMPTY_LIST;
        this.f20977b = M1.a.f7485g;
        this.f20978c = 0;
        this.f20979d = 0.0533f;
        this.f20980e = 0.08f;
        this.f20981f = true;
        this.f20982g = true;
        C2379a c2379a = new C2379a(context);
        this.f20984i = c2379a;
        this.f20985j = c2379a;
        addView(c2379a);
        this.f20983h = 1;
    }

    private L0.a a(L0.a aVar) {
        L0.a.b bVarA = aVar.a();
        if (!this.f20981f) {
            F.c(bVarA);
        } else if (!this.f20982g) {
            F.d(bVarA);
        }
        return bVarA.a();
    }

    private void c(int i10, float f10) {
        this.f20978c = i10;
        this.f20979d = f10;
        f();
    }

    private void f() {
        this.f20984i.a(getCuesWithStylingPreferencesApplied(), this.f20977b, this.f20979d, this.f20978c, this.f20980e);
    }

    private List<L0.a> getCuesWithStylingPreferencesApplied() {
        if (this.f20981f && this.f20982g) {
            return this.f20976a;
        }
        ArrayList arrayList = new ArrayList(this.f20976a.size());
        for (int i10 = 0; i10 < this.f20976a.size(); i10++) {
            arrayList.add(a(this.f20976a.get(i10)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private M1.a getUserCaptionStyle() {
        if (isInEditMode()) {
            return M1.a.f7485g;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? M1.a.f7485g : M1.a.a(captioningManager.getUserStyle());
    }

    private <T extends View & a> void setView(T t10) {
        removeView(this.f20985j);
        View view = this.f20985j;
        if (view instanceof H) {
            ((H) view).g();
        }
        this.f20985j = t10;
        this.f20984i = t10;
        addView(t10);
    }

    public void b(float f10, boolean z10) {
        c(z10 ? 1 : 0, f10);
    }

    public void d() {
        setStyle(getUserCaptionStyle());
    }

    public void e() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public void setApplyEmbeddedFontSizes(boolean z10) {
        this.f20982g = z10;
        f();
    }

    public void setApplyEmbeddedStyles(boolean z10) {
        this.f20981f = z10;
        f();
    }

    public void setBottomPaddingFraction(float f10) {
        this.f20980e = f10;
        f();
    }

    public void setCues(List<L0.a> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.f20976a = list;
        f();
    }

    public void setFractionalTextSize(float f10) {
        b(f10, false);
    }

    public void setStyle(M1.a aVar) {
        this.f20977b = aVar;
        f();
    }

    public void setViewType(int i10) {
        if (this.f20983h == i10) {
            return;
        }
        if (i10 == 1) {
            setView(new C2379a(getContext()));
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new H(getContext()));
        }
        this.f20983h = i10;
    }
}
