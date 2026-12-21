package com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.R;
import com.disney.wdpro.support.util.KeyboardUtil;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.di.modules.HalfStackModule;
import com.go.disney.disneycruise.halfstack.HalfStackDialogFragment;
import com.go.disney.disneycruise.halfstack.HalfStackDto;
import com.go.disney.disneycruise.halfstack.adapter.delegates.GratuityHalfStackListener;
import com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GratuityHalfStackDialogFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0001\u001cB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0010H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/transaction/gratuityhalfstack/GratuityHalfStackDialogFragment;", "Lcom/go/disney/disneycruise/halfstack/HalfStackDialogFragment;", "Lcom/disney/wdpro/support/util/KeyboardUtil$OnKeyboardVisibilityChangedListener;", "<init>", "()V", "interactionListener", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/GratuityHalfStackListener;", "getInteractionListener", "()Lcom/go/disney/disneycruise/halfstack/adapter/delegates/GratuityHalfStackListener;", "setInteractionListener", "(Lcom/go/disney/disneycruise/halfstack/adapter/delegates/GratuityHalfStackListener;)V", "keyboardUtils", "Lcom/disney/wdpro/support/util/KeyboardUtil;", "onKeyListener", "Landroid/content/DialogInterface$OnKeyListener;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateDialog", "Landroid/app/Dialog;", "onViewCreated", "view", "Landroid/view/View;", "onKeyboardVisibilityChanged", "isVisible", "", "onDestroy", "Companion", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nGratuityHalfStackDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GratuityHalfStackDialogFragment.kt\ncom/go/disney/disneycruise/onboard/folio/ui/transaction/gratuityhalfstack/GratuityHalfStackDialogFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
public final class GratuityHalfStackDialogFragment extends HalfStackDialogFragment implements KeyboardUtil.OnKeyboardVisibilityChangedListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long DIALOG_ON_KEY_LISTENER_ATTACH_DELAY = 500;
    private GratuityHalfStackListener interactionListener;
    private KeyboardUtil keyboardUtils;
    private final DialogInterface.OnKeyListener onKeyListener = new DialogInterface.OnKeyListener() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack.GratuityHalfStackDialogFragment$$ExternalSyntheticLambda1
        @Override // android.content.DialogInterface.OnKeyListener
        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            return GratuityHalfStackDialogFragment.onKeyListener$lambda$0(this.f$0, dialogInterface, i, keyEvent);
        }
    };

    public final GratuityHalfStackListener getInteractionListener() {
        return this.interactionListener;
    }

    public final void setInteractionListener(GratuityHalfStackListener gratuityHalfStackListener) {
        this.interactionListener = gratuityHalfStackListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onKeyListener$lambda$0(GratuityHalfStackDialogFragment gratuityHalfStackDialogFragment, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        GratuityHalfStackListener gratuityHalfStackListener;
        if (i != 4 || (gratuityHalfStackListener = gratuityHalfStackDialogFragment.interactionListener) == null) {
            return true;
        }
        gratuityHalfStackListener.onGratuityHalfStackBackButtonClick();
        return true;
    }

    @Override // com.go.disney.disneycruise.halfstack.HalfStackDialogFragment
    public void onCreate(Bundle savedInstanceState) throws IllegalAccessException {
        GratuityHalfStackListener gratuityHalfStackListener;
        super.onCreate(savedInstanceState);
        if (getParentFragment() instanceof HalfStackListener) {
            Fragment parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.go.disney.disneycruise.halfstack.adapter.delegates.GratuityHalfStackListener");
            gratuityHalfStackListener = (GratuityHalfStackListener) parentFragment;
        } else {
            GratuityHalfStackListener activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.go.disney.disneycruise.halfstack.adapter.delegates.GratuityHalfStackListener");
            gratuityHalfStackListener = activity;
        }
        this.interactionListener = gratuityHalfStackListener;
        if (gratuityHalfStackListener != null) {
            setListener(gratuityHalfStackListener);
        }
        getDclCommonsComponent().plus(new HalfStackModule(this.interactionListener)).inject(this);
    }

    @Override // com.go.disney.disneycruise.halfstack.HalfStackDialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            KeyboardUtil keyboardUtil = new KeyboardUtil(activity, this);
            keyboardUtil.register();
            this.keyboardUtils = keyboardUtil;
        }
        BottomSheetDialog bottomSheetDialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(bottomSheetDialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = bottomSheetDialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack.GratuityHalfStackDialogFragment$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                GratuityHalfStackDialogFragment.onCreateDialog$lambda$6$lambda$5(this.f$0, dialogInterface);
            }
        });
        bottomSheetDialog.setOnKeyListener(this.onKeyListener);
        return bottomSheetDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$6$lambda$5(final GratuityHalfStackDialogFragment gratuityHalfStackDialogFragment, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        View viewFindViewById = ((BottomSheetDialog) dialogInterface).findViewById(R.id.touch_outside);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack.GratuityHalfStackDialogFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GratuityHalfStackDialogFragment.onCreateDialog$lambda$6$lambda$5$lambda$4(this.f$0, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$6$lambda$5$lambda$4(GratuityHalfStackDialogFragment gratuityHalfStackDialogFragment, View view) {
        GratuityHalfStackListener gratuityHalfStackListener = gratuityHalfStackDialogFragment.interactionListener;
        if (gratuityHalfStackListener != null) {
            gratuityHalfStackListener.onGratuityHalfStackBackgroundClick();
        }
    }

    @Override // com.go.disney.disneycruise.halfstack.HalfStackDialogFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        view.getRootView().setImportantForAccessibility(2);
        GratuityHalfStackListener gratuityHalfStackListener = this.interactionListener;
        if (gratuityHalfStackListener != null) {
            gratuityHalfStackListener.onGratuityHalfStackCreated();
        }
    }

    public void onKeyboardVisibilityChanged(boolean isVisible) {
        if (isVisible) {
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.setOnKeyListener(null);
                return;
            }
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.onboard.folio.ui.transaction.gratuityhalfstack.GratuityHalfStackDialogFragment$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                GratuityHalfStackDialogFragment.onKeyboardVisibilityChanged$lambda$7(this.f$0);
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onKeyboardVisibilityChanged$lambda$7(GratuityHalfStackDialogFragment gratuityHalfStackDialogFragment) {
        Dialog dialog = gratuityHalfStackDialogFragment.getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(gratuityHalfStackDialogFragment.onKeyListener);
        }
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        KeyboardUtil keyboardUtil = this.keyboardUtils;
        if (keyboardUtil != null) {
            keyboardUtil.unregister();
        }
    }

    /* JADX INFO: compiled from: GratuityHalfStackDialogFragment.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/transaction/gratuityhalfstack/GratuityHalfStackDialogFragment$Companion;", "", "<init>", "()V", "DIALOG_ON_KEY_LISTENER_ATTACH_DELAY", "", "newInstance", "Lcom/go/disney/disneycruise/onboard/folio/ui/transaction/gratuityhalfstack/GratuityHalfStackDialogFragment;", "itemDto", "Lcom/go/disney/disneycruise/halfstack/HalfStackDto;", "styleResId", "", "fixedContentEnabled", "", "checkMinimumItemCount", "paddingBottom", "(Lcom/go/disney/disneycruise/halfstack/HalfStackDto;IZZLjava/lang/Integer;)Lcom/go/disney/disneycruise/onboard/folio/ui/transaction/gratuityhalfstack/GratuityHalfStackDialogFragment;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nGratuityHalfStackDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GratuityHalfStackDialogFragment.kt\ncom/go/disney/disneycruise/onboard/folio/ui/transaction/gratuityhalfstack/GratuityHalfStackDialogFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,110:1\n1#2:111\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ GratuityHalfStackDialogFragment newInstance$default(Companion companion, HalfStackDto halfStackDto, int i, boolean z, boolean z2, Integer num, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = R$style.DefaultHalfStackDialogTheme;
            }
            int i3 = i;
            if ((i2 & 4) != 0) {
                z = false;
            }
            boolean z3 = z;
            if ((i2 & 8) != 0) {
                z2 = true;
            }
            boolean z4 = z2;
            if ((i2 & 16) != 0) {
                num = null;
            }
            return companion.newInstance(halfStackDto, i3, z3, z4, num);
        }

        public final GratuityHalfStackDialogFragment newInstance(HalfStackDto itemDto, int styleResId, boolean fixedContentEnabled, boolean checkMinimumItemCount, Integer paddingBottom) {
            Intrinsics.checkNotNullParameter(itemDto, "itemDto");
            GratuityHalfStackDialogFragment gratuityHalfStackDialogFragment = new GratuityHalfStackDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(HalfStackDialogFragment.ACTION_SHEET_DTO, itemDto);
            bundle.putInt(HalfStackDialogFragment.ACTION_SHEET_THEME, styleResId);
            bundle.putBoolean(HalfStackDialogFragment.FIXED_CONTENT_ENABLED, fixedContentEnabled);
            bundle.putBoolean(HalfStackDialogFragment.CHECK_MINIMUM_ITEM_COUNT, checkMinimumItemCount);
            if (paddingBottom != null) {
                bundle.putInt(HalfStackDialogFragment.HALF_STACK_BOTTOM_PADDING, paddingBottom.intValue());
            }
            gratuityHalfStackDialogFragment.setCancelable(false);
            gratuityHalfStackDialogFragment.setArguments(bundle);
            return gratuityHalfStackDialogFragment;
        }
    }
}
