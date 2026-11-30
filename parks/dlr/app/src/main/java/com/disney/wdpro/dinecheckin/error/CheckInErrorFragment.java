package com.disney.wdpro.dinecheckin.error;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.checkin.BaseCheckInFragment;
import com.disney.wdpro.dinecheckin.checkin.CheckInActivity;
import com.disney.wdpro.dinecheckin.checkin.model.CheckInFlowState;
import com.disney.wdpro.dinecheckin.databinding.DineCheckInErrorFragmentBinding;
import jm.f;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u8.z;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/dinecheckin/error/CheckInErrorFragment;", "Lcom/disney/wdpro/dinecheckin/checkin/BaseCheckInFragment;", "<init>", "()V", "Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInFlowState;", "checkInFlowState", "()Lcom/disney/wdpro/dinecheckin/checkin/model/CheckInFlowState;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/dinecheckin/error/CheckInErrorFragmentArgs;", "args$delegate", "Lu8/z;", "getArgs", "()Lcom/disney/wdpro/dinecheckin/error/CheckInErrorFragmentArgs;", "args", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInErrorFragmentBinding;", "binding", "Lcom/disney/wdpro/dinecheckin/databinding/DineCheckInErrorFragmentBinding;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInErrorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInErrorFragment.kt\ncom/disney/wdpro/dinecheckin/error/CheckInErrorFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,47:1\n42#2,3:48\n1#3:51\n*S KotlinDebug\n*F\n+ 1 CheckInErrorFragment.kt\ncom/disney/wdpro/dinecheckin/error/CheckInErrorFragment\n*L\n21#1:48,3\n*E\n"})
public final class CheckInErrorFragment extends BaseCheckInFragment {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    @NotNull
    private final z args = new z(Reflection.getOrCreateKotlinClass(CheckInErrorFragmentArgs.class), new Function0<Bundle>() { // from class: com.disney.wdpro.dinecheckin.error.CheckInErrorFragment$special$$inlined$navArgs$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m140invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });
    private DineCheckInErrorFragmentBinding binding;

    private final CheckInErrorFragmentArgs getArgs() {
        return (CheckInErrorFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$0$0(CheckInErrorFragment checkInErrorFragment, View view) {
        CheckInActivity activity = checkInErrorFragment.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.dinecheckin.checkin.CheckInActivity");
        activity.dismissFlowFromError();
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.BaseCheckInFragment
    @NotNull
    public CheckInFlowState checkInFlowState() {
        return CheckInFlowState.Error.INSTANCE;
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.BaseCheckInFragment, com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void denied(@NotNull f fVar) {
        super.denied(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.BaseCheckInFragment, com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void deniedPermanently(@NotNull f fVar) {
        super.deniedPermanently(fVar);
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        DineCheckInErrorFragmentBinding dineCheckInErrorFragmentBinding = this.binding;
        if (dineCheckInErrorFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInErrorFragmentBinding = null;
        }
        Button button = dineCheckInErrorFragmentBinding.viewMoreRestaurantsButton;
        Intrinsics.checkNotNullExpressionValue(button, "viewMoreRestaurantsButton");
        ViewExtKt.setAsGone(button);
        dineCheckInErrorFragmentBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.error.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckInErrorFragment.onActivityCreated$lambda$0$0(this.a, view);
            }
        });
        CheckInErrorFragmentArgs args = getArgs();
        String errorSubtitle = args.getErrorSubtitle();
        if (errorSubtitle != null) {
            dineCheckInErrorFragmentBinding.subHeaderTextView.setText(errorSubtitle);
        }
        String errorTitle = args.getErrorTitle();
        if (errorTitle != null) {
            dineCheckInErrorFragmentBinding.headerTextView.setText(errorTitle);
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DineCheckInErrorFragmentBinding dineCheckInErrorFragmentBindingInflate = DineCheckInErrorFragmentBinding.inflate(inflater);
        Intrinsics.checkNotNullExpressionValue(dineCheckInErrorFragmentBindingInflate, "inflate(...)");
        this.binding = dineCheckInErrorFragmentBindingInflate;
        if (dineCheckInErrorFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dineCheckInErrorFragmentBindingInflate = null;
        }
        RelativeLayout root = dineCheckInErrorFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }
}
