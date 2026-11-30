package com.disney.wdpro.mmdp.common;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n0;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.loader.MmdpFullScreenLoaderDialogFragment;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderActions;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0002J\b\u0010\u001b\u001a\u00020\u0019H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0006\u0010\u001e\u001a\u00020\u0019J\u0006\u0010\u001f\u001a\u00020\u0019J\b\u0010 \u001a\u00020\u0019H$J\b\u0010!\u001a\u00020\"H$R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006#"}, d2 = {"Lcom/disney/wdpro/mmdp/common/MmdpBaseFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "baseHeaderActions", "Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderActions;", "getBaseHeaderActions$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderActions;", "setBaseHeaderActions$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderActions;)V", "fullScreenLoader", "Lcom/disney/wdpro/mmdp/common/loader/MmdpFullScreenLoaderDialogFragment;", "getFullScreenLoader", "()Lcom/disney/wdpro/mmdp/common/loader/MmdpFullScreenLoaderDialogFragment;", "fullScreenLoader$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "", "adjustContainerPaddingToSnowballHeader", "onResume", "shouldAddSnowballHeaderTopPadding", "", "showFullScreenLoader", "dismissFullScreenLoader", "initDependencyInjection", "layoutId", "", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMmdpBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpBaseFragment.kt\ncom/disney/wdpro/mmdp/common/MmdpBaseFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,82:1\n1#2:83\n*E\n"})
public abstract class MmdpBaseFragment extends Fragment implements TraceFieldInterface {
    public Trace _nr_trace;

    @Inject
    public HeaderActions baseHeaderActions;

    /* JADX INFO: renamed from: fullScreenLoader$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy fullScreenLoader = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.mmdp.common.a
        public final Object invoke() {
            return MmdpBaseFragment.fullScreenLoader_delegate$lambda$0();
        }
    });

    private final void adjustContainerPaddingToSnowballHeader() {
        View view;
        MmdpStackActivity mmdpStackActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(mmdpStackActivityRequireActivity, "requireActivity(...)");
        if ((mmdpStackActivityRequireActivity instanceof MmdpStackActivity) && mmdpStackActivityRequireActivity.isToolBarOverlapped() && shouldAddSnowballHeaderTopPadding() && (view = getView()) != null) {
            view.setPadding(view.getPaddingLeft(), getResources().getDimensionPixelSize(R.dimen.mmdp_snowball_header_height), view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MmdpFullScreenLoaderDialogFragment fullScreenLoader_delegate$lambda$0() {
        return MmdpFullScreenLoaderDialogFragment.INSTANCE.createNewInstance();
    }

    private final MmdpFullScreenLoaderDialogFragment getFullScreenLoader() {
        return (MmdpFullScreenLoaderDialogFragment) this.fullScreenLoader.getValue();
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    public final void dismissFullScreenLoader() {
        if (!getFullScreenLoader().isAdded() || getFragmentManager() == null) {
            return;
        }
        getFullScreenLoader().dismiss();
    }

    @NotNull
    public final HeaderActions getBaseHeaderActions$mmdp_lib_release() {
        HeaderActions headerActions = this.baseHeaderActions;
        if (headerActions != null) {
            return headerActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("baseHeaderActions");
        return null;
    }

    protected abstract void initDependencyInjection();

    protected abstract int layoutId();

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        initDependencyInjection();
        adjustContainerPaddingToSnowballHeader();
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "MmdpBaseFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "MmdpBaseFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(layoutId(), container, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onResume() {
        super.onResume();
        if (this.baseHeaderActions != null) {
            getBaseHeaderActions$mmdp_lib_release().focusTitleForAccessibility(true);
        }
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void setBaseHeaderActions$mmdp_lib_release(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.baseHeaderActions = headerActions;
    }

    public boolean shouldAddSnowballHeaderTopPadding() {
        return true;
    }

    public final void showFullScreenLoader() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null || getFullScreenLoader().isAdded()) {
            return;
        }
        n0 n0VarR = fragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
        getFullScreenLoader().show(n0VarR, MmdpFullScreenLoaderDialogFragment.TAG);
        fragmentManager.j0();
    }
}
