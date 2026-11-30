package com.disney.wdpro.dinecheckin.precheckin.error;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.r;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.databinding.PreCheckInErrorFragmentBinding;
import com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment;
import com.disney.wdpro.dinecheckin.precheckin.common.model.PreCheckInFlowState;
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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/precheckin/error/PreCheckInErrorFragment;", "Lcom/disney/wdpro/dinecheckin/precheckin/common/BasePreCheckInFragment;", "<init>", "()V", "", "layoutId", "()I", "Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState;", "preCheckInState", "()Lcom/disney/wdpro/dinecheckin/precheckin/common/model/PreCheckInFlowState;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/dinecheckin/precheckin/error/PreCheckInErrorFragmentArgs;", "args$delegate", "Lu8/z;", "getArgs", "()Lcom/disney/wdpro/dinecheckin/precheckin/error/PreCheckInErrorFragmentArgs;", "args", "Lcom/disney/wdpro/dinecheckin/databinding/PreCheckInErrorFragmentBinding;", "binding", "Lcom/disney/wdpro/dinecheckin/databinding/PreCheckInErrorFragmentBinding;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreCheckInErrorFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreCheckInErrorFragment.kt\ncom/disney/wdpro/dinecheckin/precheckin/error/PreCheckInErrorFragment\n+ 2 FragmentNavArgsLazy.kt\nandroidx/navigation/fragment/FragmentNavArgsLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,46:1\n42#2,3:47\n1#3:50\n*S KotlinDebug\n*F\n+ 1 PreCheckInErrorFragment.kt\ncom/disney/wdpro/dinecheckin/precheckin/error/PreCheckInErrorFragment\n*L\n20#1:47,3\n*E\n"})
public final class PreCheckInErrorFragment extends BasePreCheckInFragment {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: args$delegate, reason: from kotlin metadata */
    @NotNull
    private final z args = new z(Reflection.getOrCreateKotlinClass(PreCheckInErrorFragmentArgs.class), new Function0<Bundle>() { // from class: com.disney.wdpro.dinecheckin.precheckin.error.PreCheckInErrorFragment$special$$inlined$navArgs$1
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Bundle m156invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });
    private PreCheckInErrorFragmentBinding binding;

    private final PreCheckInErrorFragmentArgs getArgs() {
        return (PreCheckInErrorFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityCreated$lambda$0(PreCheckInErrorFragment preCheckInErrorFragment, View view) {
        r activity = preCheckInErrorFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment, com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void denied(@NotNull f fVar) {
        super.denied(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment, com.disney.wdpro.dinecheckin.common.BaseDineCheckInFragment
    public /* bridge */ /* synthetic */ void deniedPermanently(@NotNull f fVar) {
        super.deniedPermanently(fVar);
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment
    public int layoutId() {
        return R.layout.pre_check_in_error_fragment;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        PreCheckInErrorFragmentBinding preCheckInErrorFragmentBinding = this.binding;
        PreCheckInErrorFragmentBinding preCheckInErrorFragmentBinding2 = null;
        if (preCheckInErrorFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            preCheckInErrorFragmentBinding = null;
        }
        preCheckInErrorFragmentBinding.doneButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.precheckin.error.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreCheckInErrorFragment.onActivityCreated$lambda$0(this.a, view);
            }
        });
        String errorMessage = getArgs().getErrorMessage();
        if (errorMessage != null) {
            PreCheckInErrorFragmentBinding preCheckInErrorFragmentBinding3 = this.binding;
            if (preCheckInErrorFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                preCheckInErrorFragmentBinding2 = preCheckInErrorFragmentBinding3;
            }
            preCheckInErrorFragmentBinding2.errorLayout.subHeaderTextView.setText(errorMessage);
        }
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        PreCheckInErrorFragmentBinding preCheckInErrorFragmentBindingInflate = PreCheckInErrorFragmentBinding.inflate(inflater);
        Intrinsics.checkNotNullExpressionValue(preCheckInErrorFragmentBindingInflate, "inflate(...)");
        this.binding = preCheckInErrorFragmentBindingInflate;
        if (preCheckInErrorFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            preCheckInErrorFragmentBindingInflate = null;
        }
        ConstraintLayout root = preCheckInErrorFragmentBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.dinecheckin.precheckin.common.BasePreCheckInFragment
    @NotNull
    public PreCheckInFlowState preCheckInState() {
        return PreCheckInFlowState.Error.INSTANCE;
    }
}
