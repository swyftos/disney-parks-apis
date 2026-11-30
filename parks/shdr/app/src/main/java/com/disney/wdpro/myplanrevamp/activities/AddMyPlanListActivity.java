package com.disney.wdpro.myplanrevamp.activities;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.myplanrevamp.databinding.AddMyplanLayoutBinding;
import com.disney.wdpro.myplanrevamp.fragments.AddMyPlanListFragment;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanSearchFragment;
import com.disney.wdpro.myplanrevamp.page_param.AddMyPlanListParam;
import com.disney.wdpro.myplanrevamp.page_param.MyPlanSearchPageParam;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSearchViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.dialog.MulanLoadingDialog;
import com.disney.wdpro.support.util.annimations.LoadingAnimationUtil;
import com.fort.andjni.JniLib0;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010 \u001a\u00020\u001dH\u0002J\b\u0010!\u001a\u00020\u001dH\u0002J(\u0010\"\u001a\u00020\u001d2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$2\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$H\u0002J\b\u0010'\u001a\u00020\u001dH\u0016J\b\u0010(\u001a\u00020\u001dH\u0002J\b\u0010)\u001a\u00020\u001dH\u0002J\b\u0010*\u001a\u00020\u001dH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/AddMyPlanListActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "sharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "getSharedViewModel", "()Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "setSharedViewModel", "(Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;)V", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/AddMyplanLayoutBinding;", "addMyPlanListFragment", "Lcom/disney/wdpro/myplanrevamp/fragments/AddMyPlanListFragment;", "searchViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSearchViewModel;", "addMyPlanListParam", "Lcom/disney/wdpro/myplanrevamp/page_param/AddMyPlanListParam;", "loadingDialog", "Lcom/disney/wdpro/support/dialog/MulanLoadingDialog;", "myPlanSearchFragment", "Lcom/disney/wdpro/myplanrevamp/fragments/MyPlanSearchFragment;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "observeLiveData", "initAddMyPlanListFragment", "showSearchFragment", "facilityIds", "", "", "addedFacilityIds", "onBackPressed", "initLoadingDialog", "showDialog", "dismissDialog", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AddMyPlanListActivity extends BaseActivity {
    public static final String ADD_MYPLAN_PARAM = "add_myPlan_param";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static MyPlanCalenderDismissCallback calenderDismissCallback;
    private AddMyPlanListFragment addMyPlanListFragment;
    private AddMyPlanListParam addMyPlanListParam;
    private AddMyplanLayoutBinding bindingView;
    private MulanLoadingDialog loadingDialog;
    private MyPlanSearchFragment myPlanSearchFragment;
    private MyPlanSearchViewModel searchViewModel;

    @Inject
    public MyPlanSharedViewModel sharedViewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/AddMyPlanListActivity$Companion;", "", "<init>", "()V", "ADD_MYPLAN_PARAM", "", "calenderDismissCallback", "Lcom/disney/wdpro/myplanrevamp/activities/MyPlanCalenderDismissCallback;", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "params", "Lcom/disney/wdpro/myplanrevamp/page_param/AddMyPlanListParam;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final synchronized Intent createIntent(Context context, AddMyPlanListParam params, MyPlanCalenderDismissCallback calenderDismissCallback) {
            Intent intent;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(params, "params");
            intent = new Intent(context, (Class<?>) AddMyPlanListActivity.class);
            intent.putExtra(AddMyPlanListActivity.ADD_MYPLAN_PARAM, params);
            AddMyPlanListActivity.calenderDismissCallback = calenderDismissCallback;
            return intent;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.loadingDialog;
        MulanLoadingDialog mulanLoadingDialog2 = null;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingDialog");
            mulanLoadingDialog = null;
        }
        if (mulanLoadingDialog.isShowing()) {
            MulanLoadingDialog mulanLoadingDialog3 = this.loadingDialog;
            if (mulanLoadingDialog3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingDialog");
            } else {
                mulanLoadingDialog2 = mulanLoadingDialog3;
            }
            mulanLoadingDialog2.dismiss();
        }
    }

    private final void initAddMyPlanListFragment() {
        AddMyPlanListFragment.Companion companion = AddMyPlanListFragment.INSTANCE;
        AddMyPlanListParam addMyPlanListParam = this.addMyPlanListParam;
        AddMyPlanListFragment addMyPlanListFragment = null;
        if (addMyPlanListParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addMyPlanListParam");
            addMyPlanListParam = null;
        }
        this.addMyPlanListFragment = companion.newInstance(addMyPlanListParam, calenderDismissCallback);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        AddMyplanLayoutBinding addMyplanLayoutBinding = this.bindingView;
        if (addMyplanLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanLayoutBinding = null;
        }
        int id = addMyplanLayoutBinding.fragmentContainer.getId();
        AddMyPlanListFragment addMyPlanListFragment2 = this.addMyPlanListFragment;
        if (addMyPlanListFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addMyPlanListFragment");
        } else {
            addMyPlanListFragment = addMyPlanListFragment2;
        }
        fragmentTransactionBeginTransaction.add(id, addMyPlanListFragment).commit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initLoadingDialog() {
        MulanLoadingDialog mulanLoadingDialog = new MulanLoadingDialog(this, R.style.MulanLoadingDialog);
        this.loadingDialog = mulanLoadingDialog;
        mulanLoadingDialog.setCancelable(true);
        MulanLoadingDialog mulanLoadingDialog2 = this.loadingDialog;
        MulanLoadingDialog mulanLoadingDialog3 = null;
        if (mulanLoadingDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingDialog");
            mulanLoadingDialog2 = null;
        }
        mulanLoadingDialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.disney.wdpro.myplanrevamp.activities.AddMyPlanListActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.f$0.dismissDialog();
            }
        });
        LoadingAnimationUtil loadingAnimationUtil = LoadingAnimationUtil.INSTANCE;
        MulanLoadingDialog mulanLoadingDialog4 = this.loadingDialog;
        if (mulanLoadingDialog4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingDialog");
        } else {
            mulanLoadingDialog3 = mulanLoadingDialog4;
        }
        loadingAnimationUtil.showLoadingPage(mulanLoadingDialog3);
    }

    private final void observeLiveData() {
        getSharedViewModel().getShowLoadingDialog().observe(this, new AddMyPlanListActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.AddMyPlanListActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMyPlanListActivity.observeLiveData$lambda$0(this.f$0, ((Boolean) obj).booleanValue());
            }
        }));
        MyPlanSearchViewModel myPlanSearchViewModel = this.searchViewModel;
        MyPlanSearchViewModel myPlanSearchViewModel2 = null;
        if (myPlanSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchViewModel");
            myPlanSearchViewModel = null;
        }
        myPlanSearchViewModel.getShowSearchFragment().observe(this, new AddMyPlanListActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.AddMyPlanListActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMyPlanListActivity.observeLiveData$lambda$1(this.f$0, (Pair) obj);
            }
        }));
        MyPlanSearchViewModel myPlanSearchViewModel3 = this.searchViewModel;
        if (myPlanSearchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchViewModel");
        } else {
            myPlanSearchViewModel2 = myPlanSearchViewModel3;
        }
        myPlanSearchViewModel2.getNeedHideSearchFragment().observe(this, new AddMyPlanListActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.AddMyPlanListActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AddMyPlanListActivity.observeLiveData$lambda$2(this.f$0, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$0(AddMyPlanListActivity addMyPlanListActivity, boolean z) {
        if (z) {
            addMyPlanListActivity.showDialog();
        } else {
            addMyPlanListActivity.dismissDialog();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$1(AddMyPlanListActivity addMyPlanListActivity, Pair pair) {
        addMyPlanListActivity.showSearchFragment((List) pair.getFirst(), (List) pair.getSecond());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeLiveData$lambda$2(AddMyPlanListActivity addMyPlanListActivity, Boolean bool) {
        if (bool.booleanValue()) {
            FragmentTransaction fragmentTransactionBeginTransaction = addMyPlanListActivity.getSupportFragmentManager().beginTransaction();
            MyPlanSearchFragment myPlanSearchFragment = addMyPlanListActivity.myPlanSearchFragment;
            Intrinsics.checkNotNull(myPlanSearchFragment);
            FragmentTransaction fragmentTransactionHide = fragmentTransactionBeginTransaction.hide(myPlanSearchFragment);
            AddMyPlanListFragment addMyPlanListFragment = addMyPlanListActivity.addMyPlanListFragment;
            if (addMyPlanListFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("addMyPlanListFragment");
                addMyPlanListFragment = null;
            }
            fragmentTransactionHide.show(addMyPlanListFragment).commit();
        }
        return Unit.INSTANCE;
    }

    private final void showDialog() {
        MulanLoadingDialog mulanLoadingDialog = this.loadingDialog;
        MulanLoadingDialog mulanLoadingDialog2 = null;
        if (mulanLoadingDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingDialog");
            mulanLoadingDialog = null;
        }
        if (mulanLoadingDialog.isShowing()) {
            return;
        }
        MulanLoadingDialog mulanLoadingDialog3 = this.loadingDialog;
        if (mulanLoadingDialog3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingDialog");
        } else {
            mulanLoadingDialog2 = mulanLoadingDialog3;
        }
        mulanLoadingDialog2.show();
    }

    private final void showSearchFragment(List<String> facilityIds, List<String> addedFacilityIds) {
        AddMyPlanListFragment addMyPlanListFragment = null;
        if (this.myPlanSearchFragment != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            MyPlanSearchFragment myPlanSearchFragment = this.myPlanSearchFragment;
            Intrinsics.checkNotNull(myPlanSearchFragment);
            fragmentTransactionBeginTransaction.remove(myPlanSearchFragment).commit();
            this.myPlanSearchFragment = null;
        }
        AddMyPlanListParam addMyPlanListParam = this.addMyPlanListParam;
        if (addMyPlanListParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addMyPlanListParam");
            addMyPlanListParam = null;
        }
        this.myPlanSearchFragment = MyPlanSearchFragment.INSTANCE.newInstance(new MyPlanSearchPageParam(addMyPlanListParam.getPlanDate(), facilityIds, addedFacilityIds));
        FragmentTransaction fragmentTransactionBeginTransaction2 = getSupportFragmentManager().beginTransaction();
        AddMyplanLayoutBinding addMyplanLayoutBinding = this.bindingView;
        if (addMyplanLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bindingView");
            addMyplanLayoutBinding = null;
        }
        int id = addMyplanLayoutBinding.fragmentContainer.getId();
        MyPlanSearchFragment myPlanSearchFragment2 = this.myPlanSearchFragment;
        Intrinsics.checkNotNull(myPlanSearchFragment2);
        FragmentTransaction fragmentTransactionAdd = fragmentTransactionBeginTransaction2.add(id, myPlanSearchFragment2);
        AddMyPlanListFragment addMyPlanListFragment2 = this.addMyPlanListFragment;
        if (addMyPlanListFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("addMyPlanListFragment");
        } else {
            addMyPlanListFragment = addMyPlanListFragment2;
        }
        fragmentTransactionAdd.hide(addMyPlanListFragment).commit();
    }

    public final MyPlanSharedViewModel getSharedViewModel() {
        MyPlanSharedViewModel myPlanSharedViewModel = this.sharedViewModel;
        if (myPlanSharedViewModel != null) {
            return myPlanSharedViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedViewModel");
        return null;
    }

    public final ViewModelProvider.Factory getViewModelFactory() {
        ViewModelProvider.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onBackPressed() {
        MyPlanSearchFragment myPlanSearchFragment = this.myPlanSearchFragment;
        if (myPlanSearchFragment == null || !myPlanSearchFragment.isVisible()) {
            super.onBackPressed();
            return;
        }
        MyPlanSearchFragment myPlanSearchFragment2 = this.myPlanSearchFragment;
        if (myPlanSearchFragment2 != null) {
            myPlanSearchFragment2.onBackPressed();
        }
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(AddMyPlanListActivity.class, this, savedInstanceState, 31);
    }

    public final void setSharedViewModel(MyPlanSharedViewModel myPlanSharedViewModel) {
        Intrinsics.checkNotNullParameter(myPlanSharedViewModel, "<set-?>");
        this.sharedViewModel = myPlanSharedViewModel;
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
