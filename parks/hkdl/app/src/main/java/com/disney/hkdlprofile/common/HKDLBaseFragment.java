package com.disney.hkdlprofile.common;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.e0;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.views.components.HKDLToolbar;
import com.disney.hkdlcore.views.components.NavbarType;
import com.disney.hkdlprofile.R;
import com.disney.hkdlprofile.utils.ExtensionsKt;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.c;
import com.disney.wdpro.support.widget.Loader;
import dagger.android.support.e;
import j70.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\u0003J!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0004¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/hkdlprofile/common/HKDLBaseFragment;", "Ldagger/android/support/e;", "<init>", "()V", "Lcom/disney/hkdlcore/views/components/NavbarType;", UXProxyConstants.FlowControl.TYPE_KEY, "", "setToolbar", "(Lcom/disney/hkdlcore/views/components/NavbarType;)V", "getNavbarType", "()Lcom/disney/hkdlcore/views/components/NavbarType;", "setStringResources", "observeViewModel", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "title", "desc", "showErrorBanner", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/support/widget/Loader;", "loadingView", "Lcom/disney/wdpro/support/widget/Loader;", "getLoadingView", "()Lcom/disney/wdpro/support/widget/Loader;", "setLoadingView", "(Lcom/disney/wdpro/support/widget/Loader;)V", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class HKDLBaseFragment extends e {
    public Loader loadingView;

    private final void setToolbar(NavbarType type) {
        HKDLBaseActivity hKDLBaseActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(hKDLBaseActivityRequireActivity, "null cannot be cast to non-null type com.disney.hkdlprofile.common.HKDLBaseActivity");
        HKDLToolbar toolbar = hKDLBaseActivityRequireActivity.getToolbar();
        if (toolbar != null) {
            toolbar.setNavbarType(type);
        }
    }

    public static /* synthetic */ void showErrorBanner$default(HKDLBaseFragment hKDLBaseFragment, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showErrorBanner");
        }
        if ((i & 1) != 0) {
            str = ViewKt.localize(hKDLBaseFragment, "authentication_failed_unknown_error");
        }
        hKDLBaseFragment.showErrorBanner(str, str2);
    }

    public final Loader getLoadingView() {
        Loader loader = this.loadingView;
        if (loader != null) {
            return loader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        return null;
    }

    /* JADX INFO: renamed from: getNavbarType */
    public abstract NavbarType mo44getNavbarType();

    public abstract void observeViewModel();

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        View viewFindViewById = requireActivity().findViewById(R.id.loader);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setLoadingView((Loader) viewFindViewById);
        setToolbar(mo44getNavbarType());
        setStringResources();
        observeViewModel();
    }

    public final void setLoadingView(Loader loader) {
        Intrinsics.checkNotNullParameter(loader, "<set-?>");
        this.loadingView = loader;
    }

    public abstract void setStringResources();

    protected final void showErrorBanner(String title, String desc) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        final ErrorBannerFragment errorBannerFragmentE = new c.b(desc, "tag_test", getActivity()).z(title).e();
        errorBannerFragmentE.show(requireActivity().getSupportFragmentManager(), "tag_test");
        errorBannerFragmentE.getLifecycle().a(new DefaultLifecycleObserver() { // from class: com.disney.hkdlprofile.common.HKDLBaseFragment.showErrorBanner.1
            public /* bridge */ void onCreate(e0 e0Var) {
                super.onCreate(e0Var);
            }

            public /* bridge */ void onDestroy(e0 e0Var) {
                super.onDestroy(e0Var);
            }

            public /* bridge */ void onPause(e0 e0Var) {
                super.onPause(e0Var);
            }

            public void onResume(e0 owner) {
                TextView textView;
                Intrinsics.checkNotNullParameter(owner, "owner");
                super.onResume(owner);
                View view = errorBannerFragmentE.getView();
                if (view != null && (textView = (TextView) view.findViewById(g.banner_title)) != null) {
                    ExtensionsKt.setAutoBold(textView);
                }
                errorBannerFragmentE.getLifecycle().d(this);
            }

            public /* bridge */ void onStart(e0 e0Var) {
                super.onStart(e0Var);
            }

            public /* bridge */ void onStop(e0 e0Var) {
                super.onStop(e0Var);
            }
        });
    }
}
