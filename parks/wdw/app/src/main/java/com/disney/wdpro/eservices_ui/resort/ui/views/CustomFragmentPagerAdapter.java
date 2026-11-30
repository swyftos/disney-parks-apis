package com.disney.wdpro.eservices_ui.resort.ui.views;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n0;
import androidx.lifecycle.u;
import com.disney.wdpro.eservices_ui.R;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 .2\u00020\u0001:\u0001.B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u0012J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b!\u0010\"J#\u0010&\u001a\u00020\u00102\b\u0010#\u001a\u0004\u0018\u00010 2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010,\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/views/CustomFragmentPagerAdapter;", "Landroidx/viewpager/widget/a;", "Landroidx/fragment/app/FragmentManager;", "mFragmentManager", "<init>", "(Landroidx/fragment/app/FragmentManager;)V", "", "position", "", "getItemId", "(I)J", "Landroidx/fragment/app/Fragment;", "getItem", "(I)Landroidx/fragment/app/Fragment;", "Landroid/view/ViewGroup;", "container", "", "startUpdate", "(Landroid/view/ViewGroup;)V", "", "instantiateItem", "(Landroid/view/ViewGroup;I)Ljava/lang/Object;", "any", "destroyItem", "(Landroid/view/ViewGroup;ILjava/lang/Object;)V", "setPrimaryItem", "finishUpdate", "Landroid/view/View;", "view", "", "isViewFromObject", "(Landroid/view/View;Ljava/lang/Object;)Z", "Landroid/os/Parcelable;", "saveState", "()Landroid/os/Parcelable;", "state", "Ljava/lang/ClassLoader;", "loader", "restoreState", "(Landroid/os/Parcelable;Ljava/lang/ClassLoader;)V", "Landroidx/fragment/app/FragmentManager;", "Landroidx/fragment/app/n0;", "mCurTransaction", "Landroidx/fragment/app/n0;", "mCurrentPrimaryItem", "Landroidx/fragment/app/Fragment;", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class CustomFragmentPagerAdapter extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final boolean DEBUG = false;

    @NotNull
    private static final String TAG = "FragmentPagerAdapter";

    @Nullable
    private n0 mCurTransaction;

    @Nullable
    private Fragment mCurrentPrimaryItem;

    @Nullable
    private final FragmentManager mFragmentManager;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/views/CustomFragmentPagerAdapter$Companion;", "", "<init>", "()V", "TAG", "", "DEBUG", "", "makeFragmentName", "viewId", "", "id", "", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @JvmStatic
        public final String makeFragmentName(int viewId, long id) {
            return "android:switcher:" + viewId + ":" + id;
        }

        private Companion() {
        }
    }

    public CustomFragmentPagerAdapter(@Nullable FragmentManager fragmentManager) {
        this.mFragmentManager = fragmentManager;
    }

    private final long getItemId(int position) {
        return position;
    }

    @JvmStatic
    private static final String makeFragmentName(int i, long j) {
        return INSTANCE.makeFragmentName(i, j);
    }

    public void destroyItem(@NotNull ViewGroup container, int position, @NotNull Object any) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(any, "any");
        if (this.mCurTransaction == null) {
            FragmentManager fragmentManager = this.mFragmentManager;
            this.mCurTransaction = fragmentManager != null ? fragmentManager.r() : null;
        }
        n0 n0Var = this.mCurTransaction;
        if (n0Var != null) {
            n0Var.p((Fragment) any);
        }
    }

    public void finishUpdate(@NotNull ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        n0 n0Var = this.mCurTransaction;
        if (n0Var != null) {
            if (n0Var != null) {
                n0Var.n();
            }
            this.mCurTransaction = null;
        }
    }

    @NotNull
    public abstract Fragment getItem(int position);

    @NotNull
    public Object instantiateItem(@NotNull ViewGroup container, int position) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.mCurTransaction == null) {
            FragmentManager fragmentManager = this.mFragmentManager;
            n0 n0VarR = fragmentManager != null ? fragmentManager.r() : null;
            this.mCurTransaction = n0VarR;
            if (n0VarR != null) {
                n0VarR.y(R.anim.do_nothing, 0, 0, 0);
            }
        }
        long itemId = getItemId(position);
        Companion companion = INSTANCE;
        String strMakeFragmentName = companion.makeFragmentName(container.getId(), itemId);
        FragmentManager fragmentManager2 = this.mFragmentManager;
        Fragment fragmentP0 = fragmentManager2 != null ? fragmentManager2.p0(strMakeFragmentName) : null;
        if (fragmentP0 != null) {
            n0 n0Var = this.mCurTransaction;
            if (n0Var != null) {
                n0Var.j(fragmentP0);
            }
        } else {
            fragmentP0 = getItem(position);
            n0 n0Var2 = this.mCurTransaction;
            if (n0Var2 != null) {
                n0Var2.c(container.getId(), fragmentP0, companion.makeFragmentName(container.getId(), itemId));
            }
        }
        if (!Intrinsics.areEqual(fragmentP0, this.mCurrentPrimaryItem)) {
            fragmentP0.setMenuVisibility(false);
            n0 n0Var3 = this.mCurTransaction;
            if (n0Var3 != null) {
                n0Var3.z(fragmentP0, u.b.STARTED);
            }
        }
        return fragmentP0;
    }

    public boolean isViewFromObject(@NotNull View view, @NotNull Object any) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(any, "any");
        Fragment fragment = any instanceof Fragment ? (Fragment) any : null;
        return Intrinsics.areEqual(fragment != null ? fragment.getView() : null, view);
    }

    public void restoreState(@Nullable Parcelable state, @Nullable ClassLoader loader) {
    }

    @Nullable
    public Parcelable saveState() {
        return null;
    }

    public void setPrimaryItem(@NotNull ViewGroup container, int position, @NotNull Object any) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(any, "any");
        Fragment fragment = any instanceof Fragment ? (Fragment) any : null;
        if (Intrinsics.areEqual(fragment, this.mCurrentPrimaryItem) || fragment == null) {
            return;
        }
        Fragment fragment2 = this.mCurrentPrimaryItem;
        if (fragment2 != null) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
            }
            n0 n0Var = this.mCurTransaction;
            if (n0Var != null) {
                n0Var.z(fragment, u.b.STARTED);
            }
        }
        fragment.setMenuVisibility(true);
        n0 n0Var2 = this.mCurTransaction;
        if (n0Var2 != null) {
            n0Var2.z(fragment, u.b.RESUMED);
        }
        this.mCurrentPrimaryItem = fragment;
    }

    public void startUpdate(@NotNull ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (container.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }
}
