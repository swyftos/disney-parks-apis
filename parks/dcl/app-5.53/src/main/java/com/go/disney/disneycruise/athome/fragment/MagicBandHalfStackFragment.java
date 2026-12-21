package com.go.disney.disneycruise.athome.fragment;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.viewmodel.MagicBandHalfStackViewModel;
import com.go.disney.disneycruise.common.model.RoundedButtonActionModel;
import com.go.disney.disneycruise.halfstack.HalfStackDialogFragment;
import com.go.disney.disneycruise.halfstack.HalfStackDto;
import com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MagicBandHalfStackFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\b\u0010\u0019\u001a\u00020\u0010H\u0002J\b\u0010\u001a\u001a\u00020\u0010H\u0002J\u0012\u0010\u001b\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0010H\u0016J\b\u0010\u001f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/MagicBandHalfStackFragment;", "Lcom/go/disney/disneycruise/halfstack/HalfStackDialogFragment;", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", "<init>", "()V", "viewModelFactory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "viewModel", "Lcom/go/disney/disneycruise/athome/viewmodel/MagicBandHalfStackViewModel;", "getViewModel", "()Lcom/go/disney/disneycruise/athome/viewmodel/MagicBandHalfStackViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onKeyListener", "Landroid/content/DialogInterface$OnKeyListener;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateDialog", "Landroid/app/Dialog;", "onViewCreated", "view", "Landroid/view/View;", "showNetworkErrorBanner", "onBackgroundClick", "onBackButtonClick", "onItemClicked", "item", "", "onDismissHalfStack", "onSaveInstanceStateHalfStack", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nMagicBandHalfStackFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MagicBandHalfStackFragment.kt\ncom/go/disney/disneycruise/athome/fragment/MagicBandHalfStackFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,130:1\n11#2,3:131\n14#2:135\n11#3:134\n*S KotlinDebug\n*F\n+ 1 MagicBandHalfStackFragment.kt\ncom/go/disney/disneycruise/athome/fragment/MagicBandHalfStackFragment\n*L\n33#1:131,3\n33#1:135\n33#1:134\n*E\n"})
public final class MagicBandHalfStackFragment extends HalfStackDialogFragment implements HalfStackListener {
    private ViewModelProvider.Factory viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.athome.fragment.MagicBandHalfStackFragment$$ExternalSyntheticLambda0
        public final Object invoke() {
            return MagicBandHalfStackFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });
    private final DialogInterface.OnKeyListener onKeyListener = new DialogInterface.OnKeyListener() { // from class: com.go.disney.disneycruise.athome.fragment.MagicBandHalfStackFragment$$ExternalSyntheticLambda1
        @Override // android.content.DialogInterface.OnKeyListener
        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            return MagicBandHalfStackFragment.onKeyListener$lambda$1(this.f$0, dialogInterface, i, keyEvent);
        }
    };

    @JvmStatic
    @JvmOverloads
    public static final MagicBandHalfStackFragment newInstance(int i, HalfStackDto halfStackDto) {
        return INSTANCE.newInstance(i, halfStackDto);
    }

    @JvmStatic
    @JvmOverloads
    public static final MagicBandHalfStackFragment newInstance(int i, boolean z, HalfStackDto halfStackDto) {
        return INSTANCE.newInstance(i, z, halfStackDto);
    }

    @JvmStatic
    @JvmOverloads
    public static final MagicBandHalfStackFragment newInstance(int i, boolean z, boolean z2, HalfStackDto halfStackDto) {
        return INSTANCE.newInstance(i, z, z2, halfStackDto);
    }

    @JvmStatic
    @JvmOverloads
    public static final MagicBandHalfStackFragment newInstance(int i, boolean z, boolean z2, Integer num, HalfStackDto halfStackDto) {
        return INSTANCE.newInstance(i, z, z2, num, halfStackDto);
    }

    @JvmStatic
    @JvmOverloads
    public static final MagicBandHalfStackFragment newInstance(HalfStackDto halfStackDto) {
        return INSTANCE.newInstance(halfStackDto);
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener
    public void onDismissHalfStack() {
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener
    public void onSaveInstanceStateHalfStack() {
    }

    private final MagicBandHalfStackViewModel getViewModel() {
        return (MagicBandHalfStackViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MagicBandHalfStackViewModel viewModel_delegate$lambda$0(MagicBandHalfStackFragment magicBandHalfStackFragment) {
        ViewModelProvider.Factory factory = magicBandHalfStackFragment.viewModelFactory;
        if (factory == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
            factory = null;
        }
        return (MagicBandHalfStackViewModel) ViewModelProviders.of(magicBandHalfStackFragment, factory).get(MagicBandHalfStackViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onKeyListener$lambda$1(MagicBandHalfStackFragment magicBandHalfStackFragment, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i != 4) {
            return true;
        }
        magicBandHalfStackFragment.onBackButtonClick();
        return true;
    }

    @Override // com.go.disney.disneycruise.halfstack.HalfStackDialogFragment
    public void onCreate(Bundle savedInstanceState) throws IllegalAccessException {
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        Object application = activity != null ? activity.getApplication() : null;
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        this.viewModelFactory = ((AtHomeComponentProvider) application).getAtHomeComponent().provideViewModelFactory();
    }

    @Override // com.go.disney.disneycruise.halfstack.HalfStackDialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(bottomSheetDialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = bottomSheetDialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.go.disney.disneycruise.athome.fragment.MagicBandHalfStackFragment$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                MagicBandHalfStackFragment.onCreateDialog$lambda$4$lambda$3(this.f$0, dialogInterface);
            }
        });
        bottomSheetDialog.setOnKeyListener(this.onKeyListener);
        return bottomSheetDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$4$lambda$3(final MagicBandHalfStackFragment magicBandHalfStackFragment, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(R.id.touch_outside);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.MagicBandHalfStackFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.onBackgroundClick();
                }
            });
        }
    }

    @Override // com.go.disney.disneycruise.halfstack.HalfStackDialogFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        view.getRootView().setImportantForAccessibility(2);
        getViewModel().trackOpenHalfStack();
    }

    @Override // com.go.disney.disneycruise.halfstack.HalfStackDialogFragment
    public void showNetworkErrorBanner() {
        getBannerHelper().hideNetworkErrorBanner();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBackgroundClick() {
        dismiss();
    }

    private final void onBackButtonClick() {
        dismiss();
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener
    public void onItemClicked(Object item) {
        if ((item instanceof RoundedButtonActionModel) && ((RoundedButtonActionModel) item).getActionButtonPosition() == 0) {
            getViewModel().trackCloseHalfStack();
            dismiss();
        }
    }

    /* JADX INFO: compiled from: MagicBandHalfStackFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/athome/fragment/MagicBandHalfStackFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/go/disney/disneycruise/athome/fragment/MagicBandHalfStackFragment;", "styleResId", "", "fixedContentEnabled", "", "checkMinimumItemCount", "paddingBottom", "halfStackDto", "Lcom/go/disney/disneycruise/halfstack/HalfStackDto;", "(IZZLjava/lang/Integer;Lcom/go/disney/disneycruise/halfstack/HalfStackDto;)Lcom/go/disney/disneycruise/athome/fragment/MagicBandHalfStackFragment;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nMagicBandHalfStackFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MagicBandHalfStackFragment.kt\ncom/go/disney/disneycruise/athome/fragment/MagicBandHalfStackFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        public final MagicBandHalfStackFragment newInstance(int i, HalfStackDto halfStackDto) {
            Intrinsics.checkNotNullParameter(halfStackDto, "halfStackDto");
            return newInstance$default(this, i, false, false, null, halfStackDto, 14, null);
        }

        @JvmStatic
        @JvmOverloads
        public final MagicBandHalfStackFragment newInstance(int i, boolean z, HalfStackDto halfStackDto) {
            Intrinsics.checkNotNullParameter(halfStackDto, "halfStackDto");
            return newInstance$default(this, i, z, false, null, halfStackDto, 12, null);
        }

        @JvmStatic
        @JvmOverloads
        public final MagicBandHalfStackFragment newInstance(int i, boolean z, boolean z2, HalfStackDto halfStackDto) {
            Intrinsics.checkNotNullParameter(halfStackDto, "halfStackDto");
            return newInstance$default(this, i, z, z2, null, halfStackDto, 8, null);
        }

        @JvmStatic
        @JvmOverloads
        public final MagicBandHalfStackFragment newInstance(HalfStackDto halfStackDto) {
            Intrinsics.checkNotNullParameter(halfStackDto, "halfStackDto");
            return newInstance$default(this, 0, false, false, null, halfStackDto, 15, null);
        }

        private Companion() {
        }

        public static /* synthetic */ MagicBandHalfStackFragment newInstance$default(Companion companion, int i, boolean z, boolean z2, Integer num, HalfStackDto halfStackDto, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = R$style.DefaultHalfStackDialogTheme;
            }
            if ((i2 & 2) != 0) {
                z = true;
            }
            if ((i2 & 4) != 0) {
                z2 = true;
            }
            if ((i2 & 8) != 0) {
                num = Integer.valueOf(R.dimen.margin_normal);
            }
            return companion.newInstance(i, z, z2, num, halfStackDto);
        }

        @JvmStatic
        @JvmOverloads
        public final MagicBandHalfStackFragment newInstance(int styleResId, boolean fixedContentEnabled, boolean checkMinimumItemCount, Integer paddingBottom, HalfStackDto halfStackDto) {
            Intrinsics.checkNotNullParameter(halfStackDto, "halfStackDto");
            MagicBandHalfStackFragment magicBandHalfStackFragment = new MagicBandHalfStackFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(HalfStackDialogFragment.ACTION_SHEET_DTO, halfStackDto);
            bundle.putInt(HalfStackDialogFragment.ACTION_SHEET_THEME, styleResId);
            bundle.putBoolean(HalfStackDialogFragment.FIXED_CONTENT_ENABLED, fixedContentEnabled);
            bundle.putBoolean(HalfStackDialogFragment.CHECK_MINIMUM_ITEM_COUNT, checkMinimumItemCount);
            if (paddingBottom != null) {
                bundle.putInt(HalfStackDialogFragment.HALF_STACK_BOTTOM_PADDING, paddingBottom.intValue());
            }
            magicBandHalfStackFragment.setArguments(bundle);
            return magicBandHalfStackFragment;
        }
    }
}
