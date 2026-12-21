package jp.tokyodisneyresort.portalapp.ui.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import java.lang.reflect.Field;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$styleable;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p159m0.Q;
import p159m0.W;
import p311xa.R0;
import p311xa.s1;

/* JADX INFO: compiled from: LocationTabLayoutView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 /2\u00020\u0001:\u0001\u001eB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\b2\b\b\u0001\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u000eJ7\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u000bH\u0014¢\u0006\u0004\b$\u0010%J/\u0010*\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000bH\u0014¢\u0006\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/LocationTabLayoutView;", "Lcom/google/android/material/tabs/TabLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lza/G;", "R", "()V", "", "width", "setRequestedTabMaxWidth", "(I)V", "getRequestedTabMinWidth", "()Ljava/lang/Integer;", "", "clickable", "setClickable", "(Z)V", "resourceId", "position", "T", "(II)V", "S", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "Landroid/view/View;", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "x", "y", "oldX", "oldY", "onScrollChanged", "(IIII)V", "p0", "Z", "isScrolling", "q0", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocationTabLayoutView extends TabLayout {

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private boolean isScrolling;

    /* JADX INFO: compiled from: LocationTabLayoutView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/common/LocationTabLayoutView$a", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements TabLayout.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f43306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LocationTabLayoutView f43307b;

        a(Context context, LocationTabLayoutView locationTabLayoutView) {
            this.f43306a = context;
            this.f43307b = locationTabLayoutView;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void a(TabLayout.g tab) {
            int i10;
            C4448t.f(tab, "tab");
            this.f43307b.isScrolling = false;
            int iG = tab.g();
            if (iG != 0) {
                i10 = iG != 1 ? R$color.tdr : R$color.tds;
            } else {
                i10 = R$color.tdl;
            }
            int iA = R0.a(i10, this.f43306a);
            this.f43307b.setSelectedTabIndicatorColor(iA);
            View viewE = tab.e();
            TextView textView = viewE instanceof TextView ? (TextView) viewE : null;
            if (textView != null) {
                textView.setTextColor(iA);
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void b(TabLayout.g tab) {
            C4448t.f(tab, "tab");
            int iA = R0.a(R$color.f37729g3, this.f43306a);
            View viewE = tab.e();
            TextView textView = viewE instanceof TextView ? (TextView) viewE : null;
            if (textView != null) {
                textView.setTextColor(iA);
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public void c(TabLayout.g tab) {
            C4448t.f(tab, "tab");
        }
    }

    /* JADX INFO: compiled from: LocationTabLayoutView.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/common/LocationTabLayoutView$c", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lza/G;", "onGlobalLayout", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements ViewTreeObserver.OnGlobalLayoutListener {
        c() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            LocationTabLayoutView locationTabLayoutView = LocationTabLayoutView.this;
            locationTabLayoutView.J(locationTabLayoutView.getSelectedTabPosition(), 0.0f, false);
            LocationTabLayoutView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: compiled from: LocationTabLayoutView.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/common/LocationTabLayoutView$d", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lza/G;", "onGlobalLayout", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f43310b;

        d(int i10) {
            this.f43310b = i10;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            LocationTabLayoutView.this.J(this.f43310b, 0.0f, false);
            LocationTabLayoutView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationTabLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4448t.f(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.LocationTabLayoutView);
        C4448t.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.LocationTabLayoutView_tabs, -1);
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != -1) {
            U(this, resourceId, 0, 2, null);
        }
        setSelectedTabIndicatorColor(androidx.core.content.a.c(context, R$color.tdl));
        setSelectedTabIndicator(R$drawable.selected_tab_indicator);
        setBackground(androidx.core.content.a.e(context, R$drawable.background_location_tab));
        d(new a(context, this));
    }

    private final void R() throws IllegalAccessException {
        int iIntValue;
        View viewE;
        int iIntValue2;
        View viewE2;
        Integer requestedTabMinWidth = getRequestedTabMinWidth();
        Integer numValueOf = null;
        if (requestedTabMinWidth != null) {
            iIntValue = requestedTabMinWidth.intValue();
        } else {
            TabLayout.g gVarX = x(0);
            Integer numValueOf2 = (gVarX == null || (viewE = gVarX.e()) == null) ? null : Integer.valueOf(viewE.getMeasuredWidth());
            iIntValue = numValueOf2 != null ? numValueOf2.intValue() : 0;
        }
        if (requestedTabMinWidth != null) {
            iIntValue2 = requestedTabMinWidth.intValue();
        } else {
            TabLayout.g gVarX2 = x(getTabCount() - 1);
            if (gVarX2 != null && (viewE2 = gVarX2.e()) != null) {
                numValueOf = Integer.valueOf(viewE2.getMeasuredWidth());
            }
            iIntValue2 = numValueOf != null ? numValueOf.intValue() : 0;
        }
        Q.z0(getChildAt(0), (getMeasuredWidth() / 2) - (iIntValue / 2), 0, (getMeasuredWidth() / 2) - (iIntValue2 / 2), 0);
    }

    public static /* synthetic */ void U(LocationTabLayoutView locationTabLayoutView, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        locationTabLayoutView.T(i10, i11);
    }

    private final Integer getRequestedTabMinWidth() throws IllegalAccessException {
        try {
            Field declaredField = TabLayout.class.getDeclaredField("mRequestedTabMinWidth");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            C4448t.d(obj, "null cannot be cast to non-null type kotlin.Int");
            return (Integer) obj;
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    private final void setRequestedTabMaxWidth(int width) throws IllegalAccessException {
        try {
            Field declaredField = TabLayout.class.getDeclaredField("mRequestedTabMaxWidth");
            declaredField.setAccessible(true);
            declaredField.set(this, Integer.valueOf(width));
        } catch (NoSuchFieldException unused) {
        }
    }

    public final void S(int position) {
        TabLayout.g gVarX = x(position);
        if (gVarX != null) {
            if (gVarX.j()) {
                gVarX = null;
            }
            if (gVarX != null) {
                gVarX.l();
            }
        }
        invalidate();
    }

    public final void T(int resourceId, int position) {
        TextView textView;
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(resourceId);
        C4448t.e(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        if (position < 0 || position >= typedArrayObtainTypedArray.length()) {
            position = 0;
        }
        setTabMode(typedArrayObtainTypedArray.length() >= 3 ? 0 : 1);
        D();
        int length = typedArrayObtainTypedArray.length();
        int i10 = 0;
        while (i10 < length) {
            String string = typedArrayObtainTypedArray.getString(i10);
            TabLayout.g gVarN = A().n(R$layout.layout_tab_schedule);
            View viewE = gVarN.e();
            if (viewE != null && (textView = (TextView) viewE.findViewById(R$id.text_tab_title)) != null) {
                textView.setText(string);
            }
            C4448t.e(gVarN, "apply(...)");
            g(gVarN, i10 == position);
            i10++;
        }
        typedArrayObtainTypedArray.recycle();
        getViewTreeObserver().addOnGlobalLayoutListener(new d(position));
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l10, int t10, int r10, int b10) throws IllegalAccessException {
        super.onLayout(changed, l10, t10, r10, b10);
        if (getTabCount() == 1) {
            setRequestedTabMaxWidth(getMeasuredWidth());
        } else if (getTabMode() == 0) {
            R();
        }
    }

    @Override // android.view.View
    protected void onScrollChanged(int x10, int y10, int oldX, int oldY) {
        super.onScrollChanged(x10, y10, oldX, oldY);
        int iAbs = Math.abs(x10 - oldX);
        if (iAbs > 1 || !this.isScrolling) {
            if (iAbs >= 3) {
                this.isScrolling = true;
                return;
            }
            return;
        }
        this.isScrolling = false;
        View childAt = getChildAt(0);
        C4448t.d(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) childAt;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt2 = viewGroup.getChildAt(i10);
            if (C4448t.a(childAt2 != null ? Boolean.valueOf(s1.p(childAt2, (getMeasuredWidth() / 2) + x10)) : null, Boolean.TRUE)) {
                S(i10);
            }
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View changedView, int visibility) {
        C4448t.f(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (getVisibility() == 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new c());
        }
    }

    @Override // android.view.View
    public void setClickable(boolean clickable) {
        super.setClickable(clickable);
        View childAt = getChildAt(0);
        C4448t.d(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        Iterator<View> it = W.a((ViewGroup) childAt).iterator();
        while (it.hasNext()) {
            it.next().setClickable(clickable);
        }
    }
}
