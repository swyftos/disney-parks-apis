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
import androidx.core.app.ActivityCompat;
import androidx.core.app.MultiWindowModeChangedInfo;
import androidx.core.app.OnMultiWindowModeChangedProvider;
import androidx.core.app.OnPictureInPictureModeChangedProvider;
import androidx.core.app.PictureInPictureModeChangedInfo;
import androidx.core.app.SharedElementCallback;
import androidx.view.w1;
import androidx.view.x1;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class r extends androidx.activity.s implements ActivityCompat.OnRequestPermissionsResultCallback, ActivityCompat.RequestPermissionsRequestCodeValidator {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    final androidx.view.g0 mFragmentLifecycleRegistry;
    final u mFragments;
    boolean mResumed;
    boolean mStopped;

    class a extends w<r> implements androidx.core.content.d, androidx.core.content.e, OnMultiWindowModeChangedProvider, OnPictureInPictureModeChangedProvider, x1, androidx.activity.v0, g.g, n9.j, h0, androidx.core.view.r {
        public a() {
            super(r.this);
        }

        @Override // androidx.fragment.app.h0
        public void a(FragmentManager fragmentManager, Fragment fragment) {
            r.this.onAttachFragment(fragment);
        }

        public void addMenuProvider(androidx.core.view.w wVar) {
            r.this.addMenuProvider(wVar);
        }

        public void addOnConfigurationChangedListener(x4.b<Configuration> bVar) {
            r.this.addOnConfigurationChangedListener(bVar);
        }

        public void addOnMultiWindowModeChangedListener(x4.b<MultiWindowModeChangedInfo> bVar) {
            r.this.addOnMultiWindowModeChangedListener(bVar);
        }

        public void addOnPictureInPictureModeChangedListener(x4.b<PictureInPictureModeChangedInfo> bVar) {
            r.this.addOnPictureInPictureModeChangedListener(bVar);
        }

        public void addOnTrimMemoryListener(x4.b<Integer> bVar) {
            r.this.addOnTrimMemoryListener(bVar);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // androidx.fragment.app.w, androidx.fragment.app.t
        public View c(int i) {
            return r.this.findViewById(i);
        }

        @Override // androidx.fragment.app.w, androidx.fragment.app.t
        public boolean d() {
            Window window = r.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        public g.f getActivityResultRegistry() {
            return r.this.getActivityResultRegistry();
        }

        @Override // androidx.view.e0
        public androidx.view.u getLifecycle() {
            return r.this.mFragmentLifecycleRegistry;
        }

        public androidx.activity.t0 getOnBackPressedDispatcher() {
            return r.this.getOnBackPressedDispatcher();
        }

        @Override // n9.j
        public n9.g getSavedStateRegistry() {
            return r.this.getSavedStateRegistry();
        }

        @Override // androidx.view.x1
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
            return ActivityCompat.shouldShowRequestPermissionRationale(r.this, str);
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

        public void removeMenuProvider(androidx.core.view.w wVar) {
            r.this.removeMenuProvider(wVar);
        }

        public void removeOnConfigurationChangedListener(x4.b<Configuration> bVar) {
            r.this.removeOnConfigurationChangedListener(bVar);
        }

        public void removeOnMultiWindowModeChangedListener(x4.b<MultiWindowModeChangedInfo> bVar) {
            r.this.removeOnMultiWindowModeChangedListener(bVar);
        }

        public void removeOnPictureInPictureModeChangedListener(x4.b<PictureInPictureModeChangedInfo> bVar) {
            r.this.removeOnPictureInPictureModeChangedListener(bVar);
        }

        public void removeOnTrimMemoryListener(x4.b<Integer> bVar) {
            r.this.removeOnTrimMemoryListener(bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r() {
        this.mFragments = u.b(new a());
        this.mFragmentLifecycleRegistry = new androidx.view.g0(this);
        this.mStopped = true;
        init();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ Bundle V(r rVar) throws NoWhenBranchMatchedException {
        rVar.markFragmentsCreated();
        rVar.mFragmentLifecycleRegistry.i(androidx.lifecycle.u.a.ON_STOP);
        return new Bundle();
    }

    private void init() {
        getSavedStateRegistry().c(LIFECYCLE_TAG, new n9.g.b() { // from class: androidx.fragment.app.n
            @Override // n9.g.b
            public final Bundle saveState() {
                return r.V(this.a);
            }
        });
        addOnConfigurationChangedListener(new x4.b() { // from class: androidx.fragment.app.o
            public final void accept(Object obj) {
                this.a.mFragments.m();
            }
        });
        addOnNewIntentListener(new x4.b() { // from class: androidx.fragment.app.p
            public final void accept(Object obj) {
                this.a.mFragments.m();
            }
        });
        addOnContextAvailableListener(new f.b() { // from class: androidx.fragment.app.q
            public final void a(Context context) {
                this.a.mFragments.a(null);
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
                r0 r0Var = fragment.mViewLifecycleOwner;
                if (r0Var != null && r0Var.getLifecycle().getCom.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String().isAtLeast(androidx.lifecycle.u.b.STARTED)) {
                    fragment.mViewLifecycleOwner.f(bVar);
                    zMarkState = true;
                }
                if (fragment.mLifecycleRegistry.getCom.disney.wdpro.analytics.f.KEY_TRACK_STATE java.lang.String().isAtLeast(androidx.lifecycle.u.b.STARTED)) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super/*android.app.Activity*/.dump(str, fileDescriptor, printWriter, strArr);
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
            this.mFragments.l().b0(str, fileDescriptor, printWriter, strArr);
        }
    }

    public FragmentManager getSupportFragmentManager() {
        return this.mFragments.l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public androidx.loader.app.a getSupportLoaderManager() {
        return androidx.loader.app.a.b(this);
    }

    void markFragmentsCreated() {
        while (markState(getSupportFragmentManager(), androidx.lifecycle.u.b.CREATED)) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onActivityResult(int i, int i2, Intent intent) {
        this.mFragments.m();
        super.onActivityResult(i, i2, intent);
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onCreate(Bundle bundle) throws NoWhenBranchMatchedException {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.i(androidx.lifecycle.u.a.ON_CREATE);
        this.mFragments.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super/*android.app.Activity*/.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    protected void onDestroy() throws NoWhenBranchMatchedException {
        super/*android.app.Activity*/.onDestroy();
        this.mFragments.f();
        this.mFragmentLifecycleRegistry.i(androidx.lifecycle.u.a.ON_DESTROY);
    }

    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.mFragments.d(menuItem);
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    protected void onPause() throws NoWhenBranchMatchedException {
        super/*android.app.Activity*/.onPause();
        this.mResumed = false;
        this.mFragments.g();
        this.mFragmentLifecycleRegistry.i(androidx.lifecycle.u.a.ON_PAUSE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    protected void onPostResume() throws NoWhenBranchMatchedException {
        super/*android.app.Activity*/.onPostResume();
        onResumeFragments();
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.mFragments.m();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    public void onResume() {
        this.mFragments.m();
        super/*android.app.Activity*/.onResume();
        this.mResumed = true;
        this.mFragments.k();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    protected void onResumeFragments() throws NoWhenBranchMatchedException {
        this.mFragmentLifecycleRegistry.i(androidx.lifecycle.u.a.ON_RESUME);
        this.mFragments.h();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    protected void onStart() throws NoWhenBranchMatchedException {
        this.mFragments.m();
        super/*android.app.Activity*/.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.c();
        }
        this.mFragments.k();
        this.mFragmentLifecycleRegistry.i(androidx.lifecycle.u.a.ON_START);
        this.mFragments.i();
    }

    public void onStateNotSaved() {
        this.mFragments.m();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    protected void onStop() throws NoWhenBranchMatchedException {
        super/*android.app.Activity*/.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.j();
        this.mFragmentLifecycleRegistry.i(androidx.lifecycle.u.a.ON_STOP);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setEnterSharedElementCallback(SharedElementCallback sharedElementCallback) {
        ActivityCompat.setEnterSharedElementCallback(this, sharedElementCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setExitSharedElementCallback(SharedElementCallback sharedElementCallback) {
        ActivityCompat.setExitSharedElementCallback(this, sharedElementCallback);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i) {
        startActivityFromFragment(fragment, intent, i, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated
    public void startIntentSenderFromFragment(Fragment fragment, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (i == -1) {
            ActivityCompat.startIntentSenderForResult(this, intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void supportFinishAfterTransition() {
        ActivityCompat.finishAfterTransition(this);
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void supportPostponeEnterTransition() {
        ActivityCompat.postponeEnterTransition(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void supportStartPostponedEnterTransition() {
        ActivityCompat.startPostponedEnterTransition(this);
    }

    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startActivityFromFragment(Fragment fragment, Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            ActivityCompat.startActivityForResult(this, intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super/*android.app.Activity*/.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r(int i) {
        super(i);
        this.mFragments = u.b(new a());
        this.mFragmentLifecycleRegistry = new androidx.view.g0(this);
        this.mStopped = true;
        init();
    }
}
