package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.p001lifecycle.w1;
import androidx.p001lifecycle.x1;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class r extends androidx.p000activity.s implements androidx.core.app.a.d {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final androidx.p001lifecycle.g0 mFragmentLifecycleRegistry;
    final u mFragments;
    boolean mResumed;
    boolean mStopped;

    class a extends w<r> implements androidx.core.content.c, androidx.core.content.d, androidx.core.app.r, androidx.core.app.s, x1, androidx.p000activity.v0, g.f, g9.j, h0, androidx.core.view.q {
        public a() {
            super(r.this);
        }

        @Override // androidx.fragment.app.h0
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            r.this.onAttachFragment(fragment);
        }

        @Override // androidx.core.view.q
        public void addMenuProvider(androidx.core.view.v vVar) {
            r.this.addMenuProvider(vVar);
        }

        @Override // androidx.core.content.c
        public void addOnConfigurationChangedListener(t4.b<Configuration> bVar) {
            r.this.addOnConfigurationChangedListener(bVar);
        }

        @Override // androidx.core.app.r
        public void addOnMultiWindowModeChangedListener(t4.b<androidx.core.app.j> bVar) {
            r.this.addOnMultiWindowModeChangedListener(bVar);
        }

        @Override // androidx.core.app.s
        public void addOnPictureInPictureModeChangedListener(t4.b<androidx.core.app.v> bVar) {
            r.this.addOnPictureInPictureModeChangedListener(bVar);
        }

        @Override // androidx.core.content.d
        public void addOnTrimMemoryListener(t4.b<Integer> bVar) {
            r.this.addOnTrimMemoryListener(bVar);
        }

        @Override // androidx.fragment.app.w, androidx.fragment.app.t
        public View c(int i6) {
            return r.this.findViewById(i6);
        }

        @Override // androidx.fragment.app.w, androidx.fragment.app.t
        public boolean d() {
            Window window = r.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // g.f
        public g.e getActivityResultRegistry() {
            return r.this.getActivityResultRegistry();
        }

        @Override // androidx.p001lifecycle.e0
        public androidx.p001lifecycle.u getLifecycle() {
            return r.this.mFragmentLifecycleRegistry;
        }

        @Override // androidx.p000activity.v0
        public androidx.p000activity.t0 getOnBackPressedDispatcher() {
            return r.this.getOnBackPressedDispatcher();
        }

        public g9.g getSavedStateRegistry() {
            return r.this.getSavedStateRegistry();
        }

        @Override // androidx.p001lifecycle.x1
        public w1 getViewModelStore() {
            return r.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.w
        public void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            r.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.fragment.app.w
        public LayoutInflater k() {
            return r.this.getLayoutInflater().cloneInContext(r.this);
        }

        @Override // androidx.fragment.app.w
        public boolean m(String str) {
            return androidx.core.app.a.j(r.this, str);
        }

        @Override // androidx.fragment.app.w
        public void p() {
            q();
        }

        public void q() {
            r.this.invalidateMenu();
        }

        @Override // androidx.fragment.app.w
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public r j() {
            return r.this;
        }

        @Override // androidx.core.view.q
        public void removeMenuProvider(androidx.core.view.v vVar) {
            r.this.removeMenuProvider(vVar);
        }

        @Override // androidx.core.content.c
        public void removeOnConfigurationChangedListener(t4.b<Configuration> bVar) {
            r.this.removeOnConfigurationChangedListener(bVar);
        }

        @Override // androidx.core.app.r
        public void removeOnMultiWindowModeChangedListener(t4.b<androidx.core.app.j> bVar) {
            r.this.removeOnMultiWindowModeChangedListener(bVar);
        }

        @Override // androidx.core.app.s
        public void removeOnPictureInPictureModeChangedListener(t4.b<androidx.core.app.v> bVar) {
            r.this.removeOnPictureInPictureModeChangedListener(bVar);
        }

        @Override // androidx.core.content.d
        public void removeOnTrimMemoryListener(t4.b<Integer> bVar) {
            r.this.removeOnTrimMemoryListener(bVar);
        }
    }

    public r() {
        this.mFragments = u.b(new a());
        this.mFragmentLifecycleRegistry = new androidx.p001lifecycle.g0(this);
        this.mStopped = true;
        init();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ Bundle M1(r rVar) throws NoWhenBranchMatchedException {
        rVar.markFragmentsCreated();
        rVar.mFragmentLifecycleRegistry.i(androidx.lifecycle.u.a.ON_STOP);
        return new Bundle();
    }

    private void init() {
        getSavedStateRegistry().c(LIFECYCLE_TAG, new g9.g.b() { // from class: androidx.fragment.app.n
            public final Bundle saveState() {
                return r.M1(this.f8282a);
            }
        });
        addOnConfigurationChangedListener(new t4.b() { // from class: androidx.fragment.app.o
            @Override // t4.b
            public final void accept(Object obj) {
                this.f8286a.mFragments.m();
            }
        });
        addOnNewIntentListener(new t4.b() { // from class: androidx.fragment.app.p
            @Override // t4.b
            public final void accept(Object obj) {
                this.f8303a.mFragments.m();
            }
        });
        addOnContextAvailableListener(new f.b() { // from class: androidx.fragment.app.q
            @Override // f.b
            public final void a(Context context) {
                this.f8310a.mFragments.a(null);
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static boolean markState(FragmentManager fragmentManager, androidx.lifecycle.u.b bVar) throws NoWhenBranchMatchedException {
        boolean zMarkState = false;
        for (Fragment fragment : fragmentManager.E0()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zMarkState |= markState(fragment.getChildFragmentManager(), bVar);
                }
                q0 q0Var = fragment.mViewLifecycleOwner;
                if (q0Var != null && q0Var.getLifecycle().getCom.baidu.location.LocationConst.HDYawConst.KEY_HD_YAW_STATE java.lang.String().isAtLeast(androidx.lifecycle.u.b.STARTED)) {
                    fragment.mViewLifecycleOwner.f(bVar);
                    zMarkState = true;
                }
                if (fragment.mLifecycleRegistry.getCom.baidu.location.LocationConst.HDYawConst.KEY_HD_YAW_STATE java.lang.String().isAtLeast(androidx.lifecycle.u.b.STARTED)) {
                    fragment.mLifecycleRegistry.n(bVar);
                    zMarkState = true;
                }
            }
        }
        return zMarkState;
    }

    final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.n(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                androidx.loader.app.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.l().c0(str, fileDescriptor, printWriter, strArr);
        }
    }

    public FragmentManager getSupportFragmentManager() {
        return this.mFragments.l();
    }

    @Deprecated
    public androidx.loader.app.a getSupportLoaderManager() {
        return androidx.loader.app.a.b(this);
    }

    void markFragmentsCreated() {
        while (markState(getSupportFragmentManager(), androidx.lifecycle.u.b.CREATED)) {
        }
    }

    @Override // androidx.p000activity.s, android.app.Activity
    protected void onActivityResult(int i6, int i7, Intent intent) {
        this.mFragments.m();
        super.onActivityResult(i6, i7, intent);
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // androidx.p000activity.s, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle bundle) throws NoWhenBranchMatchedException {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.i(androidx.lifecycle.u.a.ON_CREATE);
        this.mFragments.e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.app.Activity
    protected void onDestroy() throws NoWhenBranchMatchedException {
        super.onDestroy();
        this.mFragments.f();
        this.mFragmentLifecycleRegistry.i(androidx.lifecycle.u.a.ON_DESTROY);
    }

    @Override // androidx.p000activity.s, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        if (super.onMenuItemSelected(i6, menuItem)) {
            return true;
        }
        if (i6 == 6) {
            return this.mFragments.d(menuItem);
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.app.Activity
    protected void onPause() throws NoWhenBranchMatchedException {
        super.onPause();
        this.mResumed = false;
        this.mFragments.g();
        this.mFragmentLifecycleRegistry.i(androidx.lifecycle.u.a.ON_PAUSE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.app.Activity
    protected void onPostResume() throws NoWhenBranchMatchedException {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // androidx.p000activity.s, android.app.Activity
    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        this.mFragments.m();
        super.onRequestPermissionsResult(i6, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.mFragments.m();
        super.onResume();
        this.mResumed = true;
        this.mFragments.k();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    protected void onResumeFragments() throws NoWhenBranchMatchedException {
        this.mFragmentLifecycleRegistry.i(androidx.lifecycle.u.a.ON_RESUME);
        this.mFragments.h();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.app.Activity
    protected void onStart() throws NoWhenBranchMatchedException {
        this.mFragments.m();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.c();
        }
        this.mFragments.k();
        this.mFragmentLifecycleRegistry.i(androidx.lifecycle.u.a.ON_START);
        this.mFragments.i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.m();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.app.Activity
    protected void onStop() throws NoWhenBranchMatchedException {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.j();
        this.mFragmentLifecycleRegistry.i(androidx.lifecycle.u.a.ON_STOP);
    }

    public void setEnterSharedElementCallback(androidx.core.app.z zVar) {
        androidx.core.app.a.h(this, zVar);
    }

    public void setExitSharedElementCallback(androidx.core.app.z zVar) {
        androidx.core.app.a.i(this, zVar);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i6) {
        startActivityFromFragment(fragment, intent, i6, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderFromFragment(Fragment fragment, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle) throws IntentSender.SendIntentException {
        if (i6 == -1) {
            androidx.core.app.a.l(this, intentSender, i6, intent, i7, i8, i9, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i6, intent, i7, i8, i9, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        androidx.core.app.a.b(this);
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    public void supportPostponeEnterTransition() {
        androidx.core.app.a.d(this);
    }

    public void supportStartPostponedEnterTransition() {
        androidx.core.app.a.m(this);
    }

    @Override // androidx.core.app.a.d
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i6) {
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i6, Bundle bundle) {
        if (i6 == -1) {
            androidx.core.app.a.k(this, intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i6, bundle);
        }
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    public r(int i6) {
        super(i6);
        this.mFragments = u.b(new a());
        this.mFragmentLifecycleRegistry = new androidx.p001lifecycle.g0(this);
        this.mStopped = true;
        init();
    }
}
