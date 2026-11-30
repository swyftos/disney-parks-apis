package com.disney.wdpro.myplanrevamp.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.myplanrevamp.databinding.MyplanMapListLayoutBinding;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanListFragment;
import com.disney.wdpro.myplanrevamp.fragments.MyPlanMapFragment;
import com.disney.wdpro.myplanrevamp.model.Plan;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanMapListViewModel;
import com.fort.andjni.JniLib0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\b\u0010\u0012\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u000fH\u0002J\b\u0010\u0014\u001a\u00020\u000fH\u0002J\b\u0010\u0015\u001a\u00020\u000fH\u0002J\b\u0010\u0016\u001a\u00020\u000fH\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/MyPlanMapListActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getViewModelFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "setViewModelFactory", "(Landroidx/lifecycle/ViewModelProvider$Factory;)V", "binding", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanMapListLayoutBinding;", "mapListViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanMapListViewModel;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initViewModel", "initView", "observeLiveData", "bindingFragment", "onBackPressed", "Companion", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanMapListActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String PLAN_INFO_PARAM = "plan_info_param";
    private MyplanMapListLayoutBinding binding;
    private MyPlanMapListViewModel mapListViewModel;

    @Inject
    public ViewModelProvider.Factory viewModelFactory;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/activities/MyPlanMapListActivity$Companion;", "", "<init>", "()V", "PLAN_INFO_PARAM", "", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "plan", "Lcom/disney/wdpro/myplanrevamp/model/Plan;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, Plan plan) {
            Intrinsics.checkNotNullParameter(plan, "plan");
            Intent intent = new Intent(context, (Class<?>) MyPlanMapListActivity.class);
            intent.putExtra(MyPlanMapListActivity.PLAN_INFO_PARAM, plan);
            return intent;
        }
    }

    private final void bindingFragment() {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        MyplanMapListLayoutBinding myplanMapListLayoutBinding = this.binding;
        MyplanMapListLayoutBinding myplanMapListLayoutBinding2 = null;
        if (myplanMapListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            myplanMapListLayoutBinding = null;
        }
        fragmentTransactionBeginTransaction.replace(myplanMapListLayoutBinding.mapFl.getId(), MyPlanMapFragment.INSTANCE.newInstance());
        MyplanMapListLayoutBinding myplanMapListLayoutBinding3 = this.binding;
        if (myplanMapListLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            myplanMapListLayoutBinding2 = myplanMapListLayoutBinding3;
        }
        fragmentTransactionBeginTransaction.replace(myplanMapListLayoutBinding2.listFl.getId(), MyPlanListFragment.INSTANCE.newInstance());
        fragmentTransactionBeginTransaction.commit();
    }

    public static final Intent createIntent(Context context, Plan plan) {
        return INSTANCE.createIntent(context, plan);
    }

    private final void initView() {
        bindingFragment();
        MyplanMapListLayoutBinding myplanMapListLayoutBinding = this.binding;
        if (myplanMapListLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            myplanMapListLayoutBinding = null;
        }
        myplanMapListLayoutBinding.backIv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanMapListActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanMapListActivity.initView$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void initView$lambda$0(MyPlanMapListActivity myPlanMapListActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        myPlanMapListActivity.onBackPressed();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initViewModel() {
        this.mapListViewModel = (MyPlanMapListViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(MyPlanMapListViewModel.class);
        Lifecycle lifecycle = getLifecycle();
        MyPlanMapListViewModel myPlanMapListViewModel = this.mapListViewModel;
        MyPlanMapListViewModel myPlanMapListViewModel2 = null;
        if (myPlanMapListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapListViewModel");
            myPlanMapListViewModel = null;
        }
        lifecycle.addObserver(myPlanMapListViewModel);
        Serializable serializableExtra = getIntent().getSerializableExtra(PLAN_INFO_PARAM);
        Plan plan = serializableExtra instanceof Plan ? (Plan) serializableExtra : null;
        MyPlanMapListViewModel myPlanMapListViewModel3 = this.mapListViewModel;
        if (myPlanMapListViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapListViewModel");
        } else {
            myPlanMapListViewModel2 = myPlanMapListViewModel3;
        }
        myPlanMapListViewModel2.initPlanInfo(plan);
    }

    private final void observeLiveData() {
        MyPlanMapListViewModel myPlanMapListViewModel = this.mapListViewModel;
        if (myPlanMapListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapListViewModel");
            myPlanMapListViewModel = null;
        }
        myPlanMapListViewModel.getNeedFinish().observe(this, new MyPlanMapListActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.myplanrevamp.activities.MyPlanMapListActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MyPlanMapListActivity.observeLiveData$lambda$1(this.f$0, (Unit) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit observeLiveData$lambda$1(MyPlanMapListActivity myPlanMapListActivity, Unit unit) {
        myPlanMapListActivity.finish();
        return Unit.INSTANCE;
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
        MyPlanMapListViewModel myPlanMapListViewModel = this.mapListViewModel;
        if (myPlanMapListViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapListViewModel");
            myPlanMapListViewModel = null;
        }
        myPlanMapListViewModel.onBackPressed();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(MyPlanMapListActivity.class, this, savedInstanceState, 36);
    }

    public final void setViewModelFactory(ViewModelProvider.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.viewModelFactory = factory;
    }
}
