package com.disney.wdpro.support.dialog;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.support.R;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: DisneyBottomSheetDialogFragment.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0001#BG\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\u000bJ\b\u0010\u0013\u001a\u00020\tH\u0002J\u0006\u0010\u0014\u001a\u00020\tJ\u0012\u0010\u0015\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J&\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0010\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\tH\u0016J\u001a\u0010\"\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005R\u0016\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/disney/wdpro/support/dialog/DisneyBottomSheetDialogFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "fragment", "Landroidx/fragment/app/Fragment;", "title", "", "titleContentDescription", "dismissCallback", "Lkotlin/Function0;", "", "closeButtonListener", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "bottomSheetBehavior", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/view/View;", "closeButton", "Landroidx/appcompat/widget/AppCompatImageButton;", "titleTv", "Landroid/widget/TextView;", "enableTouchViewForAccessibility", "focusCloseButton", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onStart", "updateTitle", "Companion", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DisneyBottomSheetDialogFragment extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Map<Integer, View> _$_findViewCache;
    private BottomSheetBehavior<View> bottomSheetBehavior;
    private AppCompatImageButton closeButton;
    private final Function0<Unit> closeButtonListener;
    private final Function0<Unit> dismissCallback;
    private final Fragment fragment;
    private final String title;
    private final String titleContentDescription;
    private TextView titleTv;

    public /* synthetic */ DisneyBottomSheetDialogFragment(Fragment fragment, String str, String str2, Function0 function0, Function0 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragment, str, str2, function0, function1);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private DisneyBottomSheetDialogFragment(Fragment fragment, String str, String str2, Function0<Unit> function0, Function0<Unit> function1) {
        this._$_findViewCache = new LinkedHashMap();
        this.fragment = fragment;
        this.title = str;
        this.titleContentDescription = str2;
        this.dismissCallback = function0;
        this.closeButtonListener = function1;
    }

    /* synthetic */ DisneyBottomSheetDialogFragment(Fragment fragment, String str, String str2, Function0 function0, Function0 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(fragment, str, str2, (i & 8) != 0 ? null : function0, (i & 16) != 0 ? null : function1);
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(0, R.style.disneyBottomSheet);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.disney_bottom_sheeet_dialog_fragment, container);
        this.titleTv = (TextView) viewInflate.findViewById(R.id.title);
        this.closeButton = viewInflate.findViewById(R.id.close_button);
        updateTitle(this.title, this.titleContentDescription);
        AppCompatImageButton appCompatImageButton = this.closeButton;
        if (appCompatImageButton != null) {
            appCompatImageButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.support.dialog.DisneyBottomSheetDialogFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DisneyBottomSheetDialogFragment.onCreateView$lambda$0(this.f$0, view);
                }
            });
        }
        getChildFragmentManager().beginTransaction().add(R.id.fragment_container, this.fragment).commit();
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0(DisneyBottomSheetDialogFragment disneyBottomSheetDialogFragment, View view) {
        Intrinsics.checkNotNullParameter(disneyBottomSheetDialogFragment, "this$0");
        Function0<Unit> function0 = disneyBottomSheetDialogFragment.closeButtonListener;
        if (function0 != null) {
            function0.invoke();
        }
        disneyBottomSheetDialogFragment.dismiss();
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        View view = getView();
        Object parent = view != null ? view.getParent() : null;
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        BottomSheetBehavior<View> bottomSheetBehaviorFrom = BottomSheetBehavior.from((View) parent);
        this.bottomSheetBehavior = bottomSheetBehaviorFrom;
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
        }
        enableTouchViewForAccessibility();
    }

    public void onStart() {
        super.onStart();
        BottomSheetBehavior<View> bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior == null) {
            return;
        }
        bottomSheetBehavior.setState(3);
    }

    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Function0<Unit> function0 = this.dismissCallback;
        if (function0 != null) {
            function0.invoke();
        }
        super.onDismiss(dialog);
    }

    public final void updateTitle(String title, String titleContentDescription) {
        TextView textView = this.titleTv;
        if (textView != null) {
            textView.setText(title);
        }
        TextView textView2 = this.titleTv;
        if (textView2 == null) {
            return;
        }
        textView2.setContentDescription(titleContentDescription);
    }

    public final void focusCloseButton() {
        AppCompatImageButton appCompatImageButton = this.closeButton;
        if (appCompatImageButton != null) {
            appCompatImageButton.sendAccessibilityEvent(8);
        }
    }

    private final void enableTouchViewForAccessibility() {
        View viewFindViewById;
        ViewParent parent;
        View viewFindViewById2;
        View view = getView();
        Object parent2 = view != null ? view.getParent() : null;
        View view2 = parent2 instanceof View ? (View) parent2 : null;
        if (view2 != null && (viewFindViewById2 = view2.findViewById(R.id.touch_outside)) != null) {
            viewFindViewById2.setImportantForAccessibility(2);
        }
        View view3 = getView();
        ViewParent parent3 = (view3 == null || (parent = view3.getParent()) == null) ? null : parent.getParent();
        View view4 = parent3 instanceof View ? (View) parent3 : null;
        if (view4 == null || (viewFindViewById = view4.findViewById(R.id.touch_outside)) == null) {
            return;
        }
        viewFindViewById.setContentDescription(getString(R.string.accessibility_disney_bottom_touch_area));
        viewFindViewById.setFocusable(1);
        viewFindViewById.setClickable(true);
        viewFindViewById.setFocusableInTouchMode(true);
        viewFindViewById.setImportantForAccessibility(1);
    }

    /* JADX INFO: compiled from: DisneyBottomSheetDialogFragment.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JN\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/support/dialog/DisneyBottomSheetDialogFragment$Companion;", "", "()V", "showAsBottomSheet", "", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "fragment", "Landroidx/fragment/app/Fragment;", "title", "", "titleContentDescription", "dismissCallback", "Lkotlin/Function0;", "closeButtonListener", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void showAsBottomSheet$default(Companion companion, FragmentManager fragmentManager, Fragment fragment, String str, String str2, Function0 function0, Function0 function1, int i, Object obj) {
            if ((i & 16) != 0) {
                function0 = null;
            }
            if ((i & 32) != 0) {
                function1 = null;
            }
            companion.showAsBottomSheet(fragmentManager, fragment, str, str2, function0, function1);
        }

        public final void showAsBottomSheet(FragmentManager fragmentManager, Fragment fragment, String title, String titleContentDescription, Function0<Unit> dismissCallback, Function0<Unit> closeButtonListener) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            new DisneyBottomSheetDialogFragment(fragment, title, titleContentDescription, dismissCallback, closeButtonListener, null).show(fragmentManager, Reflection.getOrCreateKotlinClass(DisneyBottomSheetDialogFragment.class).getSimpleName());
        }
    }
}
