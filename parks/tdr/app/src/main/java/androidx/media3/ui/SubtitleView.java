package androidx.media3.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class SubtitleView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<M0.a> f11624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private N1.a f11625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f11627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f11628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f11632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private View f11633j;

    interface a {
        void a(List<M0.a> list, N1.a aVar, float f5, int i5, float f6);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11624a = Collections.EMPTY_LIST;
        this.f11625b = N1.a.f3138g;
        this.f11626c = 0;
        this.f11627d = 0.0533f;
        this.f11628e = 0.08f;
        this.f11629f = true;
        this.f11630g = true;
        C0906a c0906a = new C0906a(context);
        this.f11632i = c0906a;
        this.f11633j = c0906a;
        addView(c0906a);
        this.f11631h = 1;
    }

    private M0.a a(M0.a aVar) {
        M0.a.b bVarA = aVar.a();
        if (!this.f11629f) {
            F.c(bVarA);
        } else if (!this.f11630g) {
            F.d(bVarA);
        }
        return bVarA.a();
    }

    private void c(int i5, float f5) {
        this.f11626c = i5;
        this.f11627d = f5;
        f();
    }

    private void f() {
        this.f11632i.a(getCuesWithStylingPreferencesApplied(), this.f11625b, this.f11627d, this.f11626c, this.f11628e);
    }

    private List<M0.a> getCuesWithStylingPreferencesApplied() {
        if (this.f11629f && this.f11630g) {
            return this.f11624a;
        }
        ArrayList arrayList = new ArrayList(this.f11624a.size());
        for (int i5 = 0; i5 < this.f11624a.size(); i5++) {
            arrayList.add(a(this.f11624a.get(i5)));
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

    private N1.a getUserCaptionStyle() {
        if (isInEditMode()) {
            return N1.a.f3138g;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? N1.a.f3138g : N1.a.a(captioningManager.getUserStyle());
    }

    private <T extends View & a> void setView(T t5) {
        removeView(this.f11633j);
        View view = this.f11633j;
        if (view instanceof H) {
            ((H) view).g();
        }
        this.f11633j = t5;
        this.f11632i = t5;
        addView(t5);
    }

    public void b(float f5, boolean z4) {
        c(z4 ? 1 : 0, f5);
    }

    public void d() {
        setStyle(getUserCaptionStyle());
    }

    public void e() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public void setApplyEmbeddedFontSizes(boolean z4) {
        this.f11630g = z4;
        f();
    }

    public void setApplyEmbeddedStyles(boolean z4) {
        this.f11629f = z4;
        f();
    }

    public void setBottomPaddingFraction(float f5) {
        this.f11628e = f5;
        f();
    }

    public void setCues(List<M0.a> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.f11624a = list;
        f();
    }

    public void setFractionalTextSize(float f5) {
        b(f5, false);
    }

    public void setStyle(N1.a aVar) {
        this.f11625b = aVar;
        f();
    }

    public void setViewType(int i5) {
        if (this.f11631h == i5) {
            return;
        }
        if (i5 == 1) {
            setView(new C0906a(getContext()));
        } else {
            if (i5 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new H(getContext()));
        }
        this.f11631h = i5;
    }
}
