package kl;

import android.R;
import android.os.Bundle;
import android.util.TypedValue;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.support.activities.k;
import com.disney.wdpro.support.anim.g;
import com.google.android.material.appbar.AppBarLayout;
import vk.d;

/* JADX INFO: loaded from: classes32.dex */
public class a extends k {
    private AppBarLayout snowballHeaderContainer;

    /* JADX INFO: renamed from: kl.a$a, reason: collision with other inner class name */
    public interface InterfaceC0038a {
        boolean onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int i1() {
        TypedValue typedValue = new TypedValue();
        if (getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, getResources().getDisplayMetrics());
        }
        return 0;
    }

    private InterfaceC0038a j1() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        InterfaceC0038a interfaceC0038a = null;
        if (supportFragmentManager.F0() != null) {
            for (Fragment fragment : supportFragmentManager.F0()) {
                if ((fragment instanceof InterfaceC0038a) && fragment.isResumed()) {
                    interfaceC0038a = (InterfaceC0038a) fragment;
                }
            }
        }
        return interfaceC0038a;
    }

    private int k1(int i) {
        int dimensionPixelOffset;
        int iI1;
        if (i == 1) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(d.slide_panel_height);
            iI1 = i1();
        } else {
            if (i != 2) {
                if (i != 3) {
                    return 0;
                }
                return getResources().getDimensionPixelOffset(d.slide_panel_height);
            }
            dimensionPixelOffset = i1();
            iI1 = getResources().getDimensionPixelOffset(d.snowball_separator_height);
        }
        return dimensionPixelOffset + iI1;
    }

    public void A0(RecyclerView recyclerView, int i) {
        recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop() + k1(i), recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
        recyclerView.requestLayout();
    }

    protected boolean l1() {
        return false;
    }

    protected final boolean m1() {
        InterfaceC0038a interfaceC0038aJ1 = j1();
        return interfaceC0038aJ1 != null && interfaceC0038aJ1.onBackPressed();
    }

    protected void n1(Fragment fragment) {
        ((com.disney.wdpro.commons.d) this).navigator.v(fragment).withAnimations(new g()).navigate();
    }

    protected void o1(Fragment fragment) {
        ((com.disney.wdpro.commons.d) this).navigator.v(fragment).m().navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        if (m1() || getSupportFragmentManager().m1()) {
            return;
        }
        if (!l1()) {
            onDismiss();
        } else {
            finish();
            overridePendingTransition(vk.a.snowball_slide_in_left, vk.a.snowball_slide_out_right);
        }
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSnowballHeader() == null) {
            throw new ClassCastException("Your custom layout must contains R.id.snowball_header");
        }
        this.snowballHeaderContainer = getSnowballHeaderContainer();
        getSnowballHeader().hide();
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            getSnowballHeader().hide();
            return;
        }
        super.setTitle(charSequence);
        getSnowballHeader().getHeaderViewTitle().setFocusable(true);
        getSnowballHeader().getHeaderViewTitle().setImportantForAccessibility(1);
        getSnowballHeader().show();
    }

    public void y(boolean z) {
        this.snowballHeaderContainer.setExpanded(z, true);
    }
}
