package androidx.navigation.fragment;

import O1.c;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2316o;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.p013lifecycle.M;
import androidx.view.E;
import androidx.view.OnBackPressedDispatcher;
import kotlin.B;
import kotlin.C;
import kotlin.D;
import kotlin.m;
import kotlin.u;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;
import p337za.G;

/* JADX INFO: compiled from: NavHostFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\r\b\u0016\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0001/B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0015¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0012H\u0015¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001b0\u001aH\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\"2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b&\u0010'J)\u0010*\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010)\u001a\u00020(2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0017¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00072\u0006\u0010,\u001a\u00020\nH\u0017¢\u0006\u0004\b-\u0010\rJ\u000f\u0010.\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010\u0004R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010@\u001a\u0002078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0011\u0010\u0013\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Landroidx/navigation/fragment/NavHostFragment;", "Landroidx/fragment/app/Fragment;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lza/G;", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "LN1/u;", "navHostController", "y", "(LN1/u;)V", "LN1/m;", "navController", "x", "(LN1/m;)V", "", "isPrimaryNavigationFragment", "onPrimaryNavigationFragmentChanged", "(Z)V", "LN1/C;", "LO1/e$b;", "u", "()LN1/C;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/util/AttributeSet;", "attrs", "onInflate", "(Landroid/content/Context;Landroid/util/AttributeSet;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "onDestroyView", "a", "LN1/u;", "b", "Ljava/lang/Boolean;", "isPrimaryBeforeOnCreate", "c", "Landroid/view/View;", "viewParent", "", "d", "I", "graphId", "e", "Z", "defaultNavHost", "v", "()I", "containerId", "w", "()LN1/m;", "f", "navigation-fragment_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
public class NavHostFragment extends Fragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private u navHostController;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Boolean isPrimaryBeforeOnCreate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private View viewParent;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int graphId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean defaultNavHost;

    /* JADX INFO: renamed from: androidx.navigation.fragment.NavHostFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavHostFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0087T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, d2 = {"Landroidx/navigation/fragment/NavHostFragment$a;", "", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "LN1/m;", "a", "(Landroidx/fragment/app/Fragment;)LN1/m;", "", "KEY_DEFAULT_NAV_HOST", "Ljava/lang/String;", "KEY_GRAPH_ID", "KEY_NAV_CONTROLLER_STATE", "KEY_START_DESTINATION_ARGS", "navigation-fragment_release"}, k = 1, mv = {1, e.STRING_SET_FIELD_NUMBER, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public final m a(Fragment fragment) {
            Dialog dialogZ;
            Window window;
            C4448t.f(fragment, "fragment");
            for (Fragment parentFragment = fragment; parentFragment != null; parentFragment = parentFragment.getParentFragment()) {
                if (parentFragment instanceof NavHostFragment) {
                    u uVar = ((NavHostFragment) parentFragment).navHostController;
                    if (uVar != null) {
                        return uVar;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavController");
                }
                Fragment fragmentG0 = parentFragment.getParentFragmentManager().G0();
                if (fragmentG0 instanceof NavHostFragment) {
                    u uVar2 = ((NavHostFragment) fragmentG0).navHostController;
                    if (uVar2 != null) {
                        return uVar2;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavController");
                }
            }
            View view = fragment.getView();
            if (view != null) {
                return B.c(view);
            }
            View decorView = null;
            DialogInterfaceOnCancelListenerC2316o dialogInterfaceOnCancelListenerC2316o = fragment instanceof DialogInterfaceOnCancelListenerC2316o ? (DialogInterfaceOnCancelListenerC2316o) fragment : null;
            if (dialogInterfaceOnCancelListenerC2316o != null && (dialogZ = dialogInterfaceOnCancelListenerC2316o.z()) != null && (window = dialogZ.getWindow()) != null) {
                decorView = window.getDecorView();
            }
            if (decorView != null) {
                return B.c(decorView);
            }
            throw new IllegalStateException("Fragment " + fragment + " does not have a NavController set");
        }

        private Companion() {
        }
    }

    private final int v() {
        int id = getId();
        return (id == 0 || id == -1) ? R$id.nav_host_fragment_container : id;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C4448t.f(context, "context");
        super.onAttach(context);
        if (this.defaultNavHost) {
            getParentFragmentManager().r().t(this).i();
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        boolean z10;
        Bundle bundle;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext()");
        u uVar = new u(contextRequireContext);
        this.navHostController = uVar;
        C4448t.c(uVar);
        uVar.j0(this);
        Object obj = contextRequireContext;
        while (obj instanceof ContextWrapper) {
            if (obj instanceof E) {
                u uVar2 = this.navHostController;
                C4448t.c(uVar2);
                OnBackPressedDispatcher onBackPressedDispatcher = ((E) obj).getOnBackPressedDispatcher();
                C4448t.e(onBackPressedDispatcher, "context as OnBackPressed…).onBackPressedDispatcher");
                uVar2.k0(onBackPressedDispatcher);
                break;
            }
            Context baseContext = ((ContextWrapper) obj).getBaseContext();
            C4448t.e(baseContext, "context.baseContext");
            obj = baseContext;
        }
        u uVar3 = this.navHostController;
        C4448t.c(uVar3);
        Boolean bool = this.isPrimaryBeforeOnCreate;
        if (bool == null) {
            z10 = false;
        } else {
            if (bool == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
            if (bool.booleanValue()) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        uVar3.t(z10);
        this.isPrimaryBeforeOnCreate = null;
        u uVar4 = this.navHostController;
        C4448t.c(uVar4);
        M viewModelStore = getViewModelStore();
        C4448t.e(viewModelStore, "viewModelStore");
        uVar4.l0(viewModelStore);
        u uVar5 = this.navHostController;
        C4448t.c(uVar5);
        y(uVar5);
        if (savedInstanceState != null) {
            bundle = savedInstanceState.getBundle("android-support-nav:fragment:navControllerState");
            if (savedInstanceState.getBoolean("android-support-nav:fragment:defaultHost", false)) {
                this.defaultNavHost = true;
                getParentFragmentManager().r().t(this).i();
            }
            this.graphId = savedInstanceState.getInt("android-support-nav:fragment:graphId");
        } else {
            bundle = null;
        }
        if (bundle != null) {
            u uVar6 = this.navHostController;
            C4448t.c(uVar6);
            uVar6.d0(bundle);
        }
        if (this.graphId != 0) {
            u uVar7 = this.navHostController;
            C4448t.c(uVar7);
            uVar7.g0(this.graphId);
        } else {
            Bundle arguments = getArguments();
            int i10 = arguments != null ? arguments.getInt("android-support-nav:fragment:graphId") : 0;
            Bundle bundle2 = arguments != null ? arguments.getBundle("android-support-nav:fragment:startDestinationArgs") : null;
            if (i10 != 0) {
                u uVar8 = this.navHostController;
                C4448t.c(uVar8);
                uVar8.h0(i10, bundle2);
            }
        }
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        Context context = inflater.getContext();
        C4448t.e(context, "inflater.context");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        fragmentContainerView.setId(v());
        return fragmentContainerView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        View view = this.viewParent;
        if (view != null && B.c(view) == this.navHostController) {
            B.f(view, null);
        }
        this.viewParent = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onInflate(Context context, AttributeSet attrs, Bundle savedInstanceState) {
        C4448t.f(context, "context");
        C4448t.f(attrs, "attrs");
        super.onInflate(context, attrs, savedInstanceState);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, androidx.navigation.R$styleable.NavHost);
        C4448t.e(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…yleable.NavHost\n        )");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(androidx.navigation.R$styleable.NavHost_navGraph, 0);
        if (resourceId != 0) {
            this.graphId = resourceId;
        }
        G g10 = G.f62060a;
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attrs, R$styleable.NavHostFragment);
        C4448t.e(typedArrayObtainStyledAttributes2, "context.obtainStyledAttr…tyleable.NavHostFragment)");
        if (typedArrayObtainStyledAttributes2.getBoolean(R$styleable.NavHostFragment_defaultNavHost, false)) {
            this.defaultNavHost = true;
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPrimaryNavigationFragmentChanged(boolean isPrimaryNavigationFragment) {
        u uVar = this.navHostController;
        if (uVar == null) {
            this.isPrimaryBeforeOnCreate = Boolean.valueOf(isPrimaryNavigationFragment);
        } else if (uVar != null) {
            uVar.t(isPrimaryNavigationFragment);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        C4448t.f(outState, "outState");
        super.onSaveInstanceState(outState);
        u uVar = this.navHostController;
        C4448t.c(uVar);
        Bundle bundleF0 = uVar.f0();
        if (bundleF0 != null) {
            outState.putBundle("android-support-nav:fragment:navControllerState", bundleF0);
        }
        if (this.defaultNavHost) {
            outState.putBoolean("android-support-nav:fragment:defaultHost", true);
        }
        int i10 = this.graphId;
        if (i10 != 0) {
            outState.putInt("android-support-nav:fragment:graphId", i10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (!(view instanceof ViewGroup)) {
            throw new IllegalStateException(("created host view " + view + " is not a ViewGroup").toString());
        }
        B.f(view, this.navHostController);
        if (view.getParent() != null) {
            Object parent = view.getParent();
            if (parent == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.View");
            }
            View view2 = (View) parent;
            this.viewParent = view2;
            C4448t.c(view2);
            if (view2.getId() == getId()) {
                View view3 = this.viewParent;
                C4448t.c(view3);
                B.f(view3, this.navHostController);
            }
        }
    }

    protected C<? extends O1.e.b> u() {
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext()");
        FragmentManager childFragmentManager = getChildFragmentManager();
        C4448t.e(childFragmentManager, "childFragmentManager");
        return new O1.e(contextRequireContext, childFragmentManager, v());
    }

    public final m w() {
        u uVar = this.navHostController;
        if (uVar == null) {
            throw new IllegalStateException("NavController is not available before onCreate()");
        }
        if (uVar != null) {
            return uVar;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.navigation.NavHostController");
    }

    protected void x(m navController) {
        C4448t.f(navController, "navController");
        D d10 = navController.get_navigatorProvider();
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext()");
        FragmentManager childFragmentManager = getChildFragmentManager();
        C4448t.e(childFragmentManager, "childFragmentManager");
        d10.b(new c(contextRequireContext, childFragmentManager));
        navController.get_navigatorProvider().b(u());
    }

    protected void y(u navHostController) {
        C4448t.f(navHostController, "navHostController");
        x(navHostController);
    }
}
