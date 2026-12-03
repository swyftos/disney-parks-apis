package jp.tokyodisneyresort.portalapp.ui.common;

import U7.P0;
import U7.q1;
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
import jp.tokyodisneyresort.portalapp.R;
import n0.Q;
import n0.W;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: LocationTabLayoutView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 /2\u00020\u0001:\u0001\u001eB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\b2\b\b\u0001\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u000eJ7\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u000bH\u0014¢\u0006\u0004\b$\u0010%J/\u0010*\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u000bH\u0014¢\u0006\u0004\b*\u0010+R\u0016\u0010.\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00060"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/LocationTabLayoutView;", "Lcom/google/android/material/tabs/TabLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lza/G;", "R", "()V", "", "width", "setRequestedTabMaxWidth", "(I)V", "getRequestedTabMinWidth", "()Ljava/lang/Integer;", "", "clickable", "setClickable", "(Z)V", "resourceId", "position", "T", "(II)V", "S", "changed", "l", "t", "r", "b", "onLayout", "(ZIIII)V", "Landroid/view/View;", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "x", "y", "oldX", "oldY", "onScrollChanged", "(IIII)V", "p0", "Z", "isScrolling", "q0", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class LocationTabLayoutView extends TabLayout {

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    private boolean isScrolling;

    /* JADX INFO: compiled from: LocationTabLayoutView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/common/LocationTabLayoutView$a", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$g;", "tab", "Lza/G;", "c", "(Lcom/google/android/material/tabs/TabLayout$g;)V", "b", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements TabLayout.d {
        final /* synthetic */ Context a;
        final /* synthetic */ LocationTabLayoutView b;

        a(Context context, LocationTabLayoutView locationTabLayoutView) {
            this.a = context;
            this.b = locationTabLayoutView;
        }

        public void a(TabLayout.g tab) {
            int i;
            C1346t.f(tab, "tab");
            this.b.isScrolling = false;
            int iG = tab.g();
            if (iG != 0) {
                i = iG != 1 ? R.color.tdr : R.color.tds;
            } else {
                i = R.color.tdl;
            }
            int iA = P0.a(i, this.a);
            this.b.setSelectedTabIndicatorColor(iA);
            View viewE = tab.e();
            TextView textView = viewE instanceof TextView ? (TextView) viewE : null;
            if (textView != null) {
                textView.setTextColor(iA);
            }
        }

        public void b(TabLayout.g tab) {
            C1346t.f(tab, "tab");
            int iA = P0.a(R.color.g3, this.a);
            View viewE = tab.e();
            TextView textView = viewE instanceof TextView ? (TextView) viewE : null;
            if (textView != null) {
                textView.setTextColor(iA);
            }
        }

        public void c(TabLayout.g tab) {
            C1346t.f(tab, "tab");
        }
    }

    /* JADX INFO: compiled from: LocationTabLayoutView.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/common/LocationTabLayoutView$c", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lza/G;", "onGlobalLayout", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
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
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/common/LocationTabLayoutView$d", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lza/G;", "onGlobalLayout", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ int b;

        d(int i) {
            this.b = i;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            LocationTabLayoutView.this.J(this.b, 0.0f, false);
            LocationTabLayoutView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LocationTabLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LocationTabLayoutView);
        C1346t.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.LocationTabLayoutView_tabs, -1);
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != -1) {
            U(this, resourceId, 0, 2, null);
        }
        setSelectedTabIndicatorColor(androidx.core.content.a.c(context, R.color.tdl));
        setSelectedTabIndicator(R.drawable.selected_tab_indicator);
        setBackground(androidx.core.content.a.e(context, R.drawable.background_location_tab));
        d(new a(context, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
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

    public static /* synthetic */ void U(LocationTabLayoutView locationTabLayoutView, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        locationTabLayoutView.T(i, i2);
    }

    private final Integer getRequestedTabMinWidth() throws IllegalAccessException {
        try {
            Field declaredField = TabLayout.class.getDeclaredField("mRequestedTabMinWidth");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            C1346t.d(obj, "null cannot be cast to non-null type kotlin.Int");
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

    /* JADX WARN: Multi-variable type inference failed */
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void T(int resourceId, int position) {
        TextView textView;
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(resourceId);
        C1346t.e(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        if (position < 0 || position >= typedArrayObtainTypedArray.length()) {
            position = 0;
        }
        setTabMode(typedArrayObtainTypedArray.length() >= 3 ? 0 : 1);
        D();
        int length = typedArrayObtainTypedArray.length();
        int i = 0;
        while (i < length) {
            String string = typedArrayObtainTypedArray.getString(i);
            TabLayout.g gVarN = A().n(R.layout.layout_tab_schedule);
            View viewE = gVarN.e();
            if (viewE != null && (textView = (TextView) viewE.findViewById(R.id.text_tab_title)) != null) {
                textView.setText(string);
            }
            C1346t.e(gVarN, "apply(...)");
            g(gVarN, i == position);
            i++;
        }
        typedArrayObtainTypedArray.recycle();
        getViewTreeObserver().addOnGlobalLayoutListener(new d(position));
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onLayout(boolean changed, int l, int t, int r, int b) throws IllegalAccessException {
        super/*android.view.View*/.onLayout(changed, l, t, r, b);
        if (getTabCount() == 1) {
            setRequestedTabMaxWidth(getMeasuredWidth());
        } else if (getTabMode() == 0) {
            R();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onScrollChanged(int x, int y, int oldX, int oldY) {
        super/*android.view.View*/.onScrollChanged(x, y, oldX, oldY);
        int iAbs = Math.abs(x - oldX);
        if (iAbs > 1 || !this.isScrolling) {
            if (iAbs >= 3) {
                this.isScrolling = true;
                return;
            }
            return;
        }
        this.isScrolling = false;
        View childAt = getChildAt(0);
        C1346t.d(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) childAt;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt2 = viewGroup.getChildAt(i);
            if (C1346t.a(childAt2 != null ? Boolean.valueOf(q1.p(childAt2, (getMeasuredWidth() / 2) + x)) : null, Boolean.TRUE)) {
                S(i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onVisibilityChanged(View changedView, int visibility) {
        C1346t.f(changedView, "changedView");
        super/*android.view.View*/.onVisibilityChanged(changedView, visibility);
        if (getVisibility() == 0) {
            getViewTreeObserver().addOnGlobalLayoutListener(new c());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setClickable(boolean clickable) {
        super/*android.view.View*/.setClickable(clickable);
        View childAt = getChildAt(0);
        C1346t.d(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
        Iterator it = W.a((ViewGroup) childAt).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setClickable(clickable);
        }
    }
}
