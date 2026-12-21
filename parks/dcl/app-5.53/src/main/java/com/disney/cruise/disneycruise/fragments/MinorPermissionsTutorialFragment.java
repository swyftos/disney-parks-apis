package com.disney.cruise.disneycruise.fragments;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.adapters.MinorPermissionsTutorialAdapter;
import com.disney.cruise.disneycruise.onboard.authentication.viewmodel.LinkStateroomViewModel;
import com.go.disney.disneycruise.R;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinorPermissionsTutorialFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fJ&\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u0012H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/MinorPermissionsTutorialFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lcom/disney/cruise/disneycruise/adapters/MinorPermissionsTutorialAdapter$OnCloseClickListener;", "<init>", "()V", "adapter", "Lcom/disney/cruise/disneycruise/adapters/MinorPermissionsTutorialAdapter;", "getAdapter", "()Lcom/disney/cruise/disneycruise/adapters/MinorPermissionsTutorialAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "linkStateroomViewModel", "Lcom/disney/cruise/disneycruise/onboard/authentication/viewmodel/LinkStateroomViewModel;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "setViewModel", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "getTheme", "", "setupBottomSheetDialog", "bottomSheetDialog", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "onCloseViewClicked", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MinorPermissionsTutorialFragment extends BottomSheetDialogFragment implements MinorPermissionsTutorialAdapter.OnCloseClickListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = MinorPermissionsTutorialFragment.class.getSimpleName();

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    private final Lazy adapter = LazyKt.lazy(new Function0() { // from class: com.disney.cruise.disneycruise.fragments.MinorPermissionsTutorialFragment$$ExternalSyntheticLambda0
        public final Object invoke() {
            return MinorPermissionsTutorialFragment.adapter_delegate$lambda$0(this.f$0);
        }
    });
    private LinkStateroomViewModel linkStateroomViewModel;

    /* JADX INFO: Access modifiers changed from: private */
    public static final MinorPermissionsTutorialAdapter adapter_delegate$lambda$0(MinorPermissionsTutorialFragment minorPermissionsTutorialFragment) {
        return new MinorPermissionsTutorialAdapter(minorPermissionsTutorialFragment);
    }

    private final MinorPermissionsTutorialAdapter getAdapter() {
        return (MinorPermissionsTutorialAdapter) this.adapter.getValue();
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        BottomSheetDialog bottomSheetDialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(bottomSheetDialogOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        final BottomSheetDialog bottomSheetDialog = bottomSheetDialogOnCreateDialog;
        bottomSheetDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.disney.cruise.disneycruise.fragments.MinorPermissionsTutorialFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.f$0.setupBottomSheetDialog(bottomSheetDialog);
            }
        });
        return bottomSheetDialog;
    }

    public final void setViewModel(LinkStateroomViewModel linkStateroomViewModel) {
        Intrinsics.checkNotNullParameter(linkStateroomViewModel, "linkStateroomViewModel");
        this.linkStateroomViewModel = linkStateroomViewModel;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_minor_permissions_tutorial, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Window window;
        WindowManager.LayoutParams attributes;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
            attributes.windowAnimations = R.style.Polaris_BottomSheetDialog_Animation;
        }
        RecyclerView recyclerViewFindViewById = view.findViewById(R$id.recyclerView);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewFindViewById.setAdapter(getAdapter());
        LinkStateroomViewModel linkStateroomViewModel = this.linkStateroomViewModel;
        if (linkStateroomViewModel != null) {
            linkStateroomViewModel.halfStackShowAction$disney_dcl_release();
        }
    }

    public int getTheme() {
        return R.style.Polaris_BottomSheetDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupBottomSheetDialog(final BottomSheetDialog bottomSheetDialog) {
        bottomSheetDialog.getBehavior().setState(3);
        bottomSheetDialog.getBehavior().setHideable(true);
        bottomSheetDialog.getBehavior().addBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.disney.cruise.disneycruise.fragments.MinorPermissionsTutorialFragment.setupBottomSheetDialog.1
            public void onSlide(View bottomSheet, float slideOffset) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            public void onStateChanged(View bottomSheet, int newState) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (newState == 4) {
                    bottomSheetDialog.getBehavior().setState(5);
                    return;
                }
                if (newState != 5) {
                    return;
                }
                bottomSheetDialog.getBehavior().setState(5);
                Dialog dialog = this.getDialog();
                if (dialog != null) {
                    dialog.dismiss();
                }
            }
        });
    }

    /* JADX INFO: compiled from: MinorPermissionsTutorialFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005R\u001b\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/fragments/MinorPermissionsTutorialFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/cruise/disneycruise/fragments/MinorPermissionsTutorialFragment;", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MinorPermissionsTutorialFragment newInstance() {
            return new MinorPermissionsTutorialFragment();
        }

        public final String getTAG() {
            return MinorPermissionsTutorialFragment.TAG;
        }
    }

    @Override // com.disney.cruise.disneycruise.adapters.MinorPermissionsTutorialAdapter.OnCloseClickListener
    public void onCloseViewClicked() {
        LinkStateroomViewModel linkStateroomViewModel = this.linkStateroomViewModel;
        if (linkStateroomViewModel != null) {
            linkStateroomViewModel.childPermissionHalfStackCloseAction$disney_dcl_release();
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}
