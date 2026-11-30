package com.disney.wdpro.transportation.car_finder_ui.manual;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.transportation.car_finder_ui.databinding.CarLocatorBottomSheetDialogFragmentBinding;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 62\u00020\u0001:\u000276B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u001e\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010-\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0011\u00103\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b1\u00102R\u0011\u00105\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b4\u00102¨\u00068"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/manual/CarLocatorBottomSheetDialogFragment;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "", "animateBottomSheet", "onDismissCallback", "onCloseButtonListener", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "", "title", "updateTitle", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/manual/CarLocatorBottomSheetDialogFragment$CarLocatorBottomSheetCallback;", "callback", "setCallback", "(Lcom/disney/wdpro/transportation/car_finder_ui/manual/CarLocatorBottomSheetDialogFragment$CarLocatorBottomSheetCallback;)V", "Landroidx/fragment/app/Fragment;", "manualFragment", "setManualFragment", "(Landroidx/fragment/app/Fragment;)V", "Lcom/disney/wdpro/transportation/car_finder_ui/databinding/CarLocatorBottomSheetDialogFragmentBinding;", "binding", "Lcom/disney/wdpro/transportation/car_finder_ui/databinding/CarLocatorBottomSheetDialogFragmentBinding;", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheetBehavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "carLocatorBottomSheetCallback", "Lcom/disney/wdpro/transportation/car_finder_ui/manual/CarLocatorBottomSheetDialogFragment$CarLocatorBottomSheetCallback;", "fragment", "Landroidx/fragment/app/Fragment;", "getCloseButton", "()Landroid/view/View;", "closeButton", "getHeaderTitle", "headerTitle", "Companion", "CarLocatorBottomSheetCallback", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
public final class CarLocatorBottomSheetDialogFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final float STIFFNESS = 287.9f;
    private CarLocatorBottomSheetDialogFragmentBinding binding;

    @Nullable
    private BottomSheetBehavior<View> bottomSheetBehavior;

    @Nullable
    private CarLocatorBottomSheetCallback carLocatorBottomSheetCallback;

    @Nullable
    private Fragment fragment;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/manual/CarLocatorBottomSheetDialogFragment$CarLocatorBottomSheetCallback;", "", "dismissCallback", "", "closeButtonListener", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public interface CarLocatorBottomSheetCallback {
        void closeButtonListener();

        void dismissCallback();
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/manual/CarLocatorBottomSheetDialogFragment$Companion;", "", "<init>", "()V", "STIFFNESS", "", "showAsBottomSheet", "Lcom/disney/wdpro/transportation/car_finder_ui/manual/CarLocatorBottomSheetDialogFragment;", "title", "", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final CarLocatorBottomSheetDialogFragment showAsBottomSheet(@Nullable String title) {
            CarLocatorBottomSheetDialogFragment carLocatorBottomSheetDialogFragment = new CarLocatorBottomSheetDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("title", title);
            carLocatorBottomSheetDialogFragment.setArguments(bundle);
            return carLocatorBottomSheetDialogFragment;
        }

        private Companion() {
        }
    }

    private final void animateBottomSheet() {
        View viewFindViewById;
        Dialog dialog = getDialog();
        if (dialog == null || (viewFindViewById = dialog.findViewById(h80.g.design_bottom_sheet)) == null) {
            return;
        }
        n5.i iVar = new n5.i(viewFindViewById, n5.e.o);
        n5.j jVar = new n5.j(0.0f);
        jVar.h(287.9f);
        jVar.f(0.75f);
        iVar.y(jVar);
        iVar.n(getResources().getDisplayMetrics().heightPixels).q();
    }

    private final void onCloseButtonListener() {
        CarLocatorBottomSheetCallback carLocatorBottomSheetCallback = this.carLocatorBottomSheetCallback;
        if (carLocatorBottomSheetCallback != null) {
            carLocatorBottomSheetCallback.closeButtonListener();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0(CarLocatorBottomSheetDialogFragment carLocatorBottomSheetDialogFragment, View view) {
        carLocatorBottomSheetDialogFragment.onCloseButtonListener();
        carLocatorBottomSheetDialogFragment.dismiss();
    }

    private final void onDismissCallback() {
        CarLocatorBottomSheetCallback carLocatorBottomSheetCallback = this.carLocatorBottomSheetCallback;
        if (carLocatorBottomSheetCallback != null) {
            carLocatorBottomSheetCallback.dismissCallback();
        }
    }

    @NotNull
    public final View getCloseButton() {
        CarLocatorBottomSheetDialogFragmentBinding carLocatorBottomSheetDialogFragmentBinding = this.binding;
        if (carLocatorBottomSheetDialogFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            carLocatorBottomSheetDialogFragmentBinding = null;
        }
        ImageButton imageButton = carLocatorBottomSheetDialogFragmentBinding.closeButton;
        Intrinsics.checkNotNullExpressionValue(imageButton, "closeButton");
        return imageButton;
    }

    @NotNull
    public final View getHeaderTitle() {
        CarLocatorBottomSheetDialogFragmentBinding carLocatorBottomSheetDialogFragmentBinding = this.binding;
        if (carLocatorBottomSheetDialogFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            carLocatorBottomSheetDialogFragmentBinding = null;
        }
        AppCompatTextView appCompatTextView = carLocatorBottomSheetDialogFragmentBinding.title;
        Intrinsics.checkNotNullExpressionValue(appCompatTextView, "title");
        return appCompatTextView;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.l*/.onCreate(savedInstanceState);
        setStyle(0, h80.m.disneyBottomSheet);
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        CarLocatorBottomSheetDialogFragmentBinding carLocatorBottomSheetDialogFragmentBindingInflate = CarLocatorBottomSheetDialogFragmentBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(carLocatorBottomSheetDialogFragmentBindingInflate, "inflate(...)");
        this.binding = carLocatorBottomSheetDialogFragmentBindingInflate;
        Bundle arguments = getArguments();
        CarLocatorBottomSheetDialogFragmentBinding carLocatorBottomSheetDialogFragmentBinding = null;
        updateTitle(arguments != null ? arguments.getString("title") : null);
        CarLocatorBottomSheetDialogFragmentBinding carLocatorBottomSheetDialogFragmentBinding2 = this.binding;
        if (carLocatorBottomSheetDialogFragmentBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            carLocatorBottomSheetDialogFragmentBinding2 = null;
        }
        carLocatorBottomSheetDialogFragmentBinding2.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.transportation.car_finder_ui.manual.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CarLocatorBottomSheetDialogFragment.onCreateView$lambda$0(this.a, view);
            }
        });
        Fragment fragment = this.fragment;
        if (fragment != null) {
            getChildFragmentManager().r().b(h80.g.fragment_container, fragment).k();
        }
        CarLocatorBottomSheetDialogFragmentBinding carLocatorBottomSheetDialogFragmentBinding3 = this.binding;
        if (carLocatorBottomSheetDialogFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            carLocatorBottomSheetDialogFragmentBinding = carLocatorBottomSheetDialogFragmentBinding3;
        }
        CoordinatorLayout root = carLocatorBottomSheetDialogFragmentBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        onDismissCallback();
        super/*androidx.fragment.app.l*/.onDismiss(dialog);
    }

    public void onStart() {
        super.onStart();
        BottomSheetBehavior<View> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
        animateBottomSheet();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Object parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        this.bottomSheetBehavior = bottomSheetBehaviorFrom;
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
        }
    }

    public final void setCallback(@NotNull CarLocatorBottomSheetCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.carLocatorBottomSheetCallback = callback;
    }

    public final void setManualFragment(@NotNull Fragment manualFragment) {
        Intrinsics.checkNotNullParameter(manualFragment, "manualFragment");
        this.fragment = manualFragment;
    }

    public final void updateTitle(@Nullable String title) {
        CarLocatorBottomSheetDialogFragmentBinding carLocatorBottomSheetDialogFragmentBinding = this.binding;
        CarLocatorBottomSheetDialogFragmentBinding carLocatorBottomSheetDialogFragmentBinding2 = null;
        if (carLocatorBottomSheetDialogFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            carLocatorBottomSheetDialogFragmentBinding = null;
        }
        carLocatorBottomSheetDialogFragmentBinding.title.setText(title);
        CarLocatorBottomSheetDialogFragmentBinding carLocatorBottomSheetDialogFragmentBinding3 = this.binding;
        if (carLocatorBottomSheetDialogFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            carLocatorBottomSheetDialogFragmentBinding2 = carLocatorBottomSheetDialogFragmentBinding3;
        }
        carLocatorBottomSheetDialogFragmentBinding2.title.setContentDescription(title);
    }
}
