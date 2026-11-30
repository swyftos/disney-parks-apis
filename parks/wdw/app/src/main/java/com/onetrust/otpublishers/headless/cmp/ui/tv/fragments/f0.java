package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/f0;", "Lcom/google/android/material/bottomsheet/b;", "", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPTVSDKListFilterFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVSDKListFilterFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVSDKListFilterFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,400:1\n1#2:401\n*E\n"})
public final class f0 extends com.google.android.material.bottomsheet.b implements View.OnKeyListener, View.OnFocusChangeListener {

    @Nullable
    public static com.onetrust.otpublishers.headless.UI.UIProperty.z j;

    @Nullable
    public static com.onetrust.otpublishers.headless.UI.UIProperty.b0 k;
    public TextView a;

    @Nullable
    public androidx.fragment.app.r b;

    @Nullable
    public a1 c;
    public RecyclerView d;

    @NotNull
    public ArrayList<String> e = new ArrayList<>();
    public Button f;
    public Button g;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.o h;
    public ImageButton i;

    public static final class a extends View.AccessibilityDelegate {
        public a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(@NotNull View view, int i, @Nullable Bundle bundle) {
            a1 a1Var;
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            f0 f0Var = f0.this;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = f0.j;
            ArrayList<String> arrayList = f0Var.e;
            if (arrayList != null && (a1Var = f0Var.c) != null) {
                a1Var.s0(arrayList);
            }
            f0Var.dismiss();
            return true;
        }
    }

    public static final class b extends View.AccessibilityDelegate {
        public b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(@NotNull View view, int i, @Nullable Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            f0 f0Var = f0.this;
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = f0.j;
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.o oVar = f0Var.h;
            if (oVar != null) {
                ArrayList<String> arrayList = new ArrayList<>();
                Intrinsics.checkNotNullParameter(arrayList, "userSelectedCategories");
                oVar.d = arrayList;
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.o oVar2 = f0Var.h;
            if (oVar2 != null) {
                oVar2.notifyDataSetChanged();
            }
            f0Var.e = new ArrayList<>();
            androidx.fragment.app.r rVar = f0.this.b;
            if (rVar == null) {
                return true;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = f0.j;
            String str = zVar2 != null ? zVar2.r : null;
            if (str == null) {
                str = "";
            } else {
                Intrinsics.checkNotNull(str);
            }
            com.onetrust.otpublishers.headless.accessibility.d.g(rVar, str);
            return true;
        }
    }

    public static final class c extends View.AccessibilityDelegate {
        public c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(@NotNull View view, @NotNull AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(@NotNull View view, int i, @Nullable Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            f0.this.dismiss();
            return true;
        }
    }

    public static final class d implements View.OnLayoutChangeListener {
        public d() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(@NotNull View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Intrinsics.checkNotNullParameter(view, "v");
            View view2 = f0.this.d;
            ViewGroup viewGroup = null;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                view2 = null;
            }
            view2.removeOnLayoutChangeListener(this);
            ViewGroup viewGroup2 = f0.this.d;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                viewGroup2 = null;
            }
            if (viewGroup2.getChildCount() > 0) {
                ViewGroup viewGroup3 = f0.this.d;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                } else {
                    viewGroup = viewGroup3;
                }
                viewGroup.getChildAt(0).requestFocus();
            }
        }
    }

    public static final void h0(f0 f0Var, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(f0Var, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(f0Var.getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.m.u(f0Var.requireActivity(), aVar);
        }
        aVar.setCancelable(false);
        aVar.setCanceledOnTouchOutside(false);
        com.onetrust.otpublishers.headless.UI.UIProperty.b0 b0Var = k;
        aVar.setTitle(b0Var != null ? b0Var.j : null);
    }

    public static final boolean j0(f0 f0Var, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(f0Var, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        f0Var.dismiss();
        return true;
    }

    public final void a() {
        com.onetrust.otpublishers.headless.UI.UIProperty.o oVarP;
        androidx.fragment.app.r rVar = this.b;
        if (rVar == null || com.onetrust.otpublishers.headless.accessibility.d.a(rVar) != null) {
            TextView textView = this.a;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
                textView = null;
            }
            androidx.core.view.r0.o0(textView, true);
            Button button = this.f;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnApply");
                button = null;
            }
            button.setAccessibilityDelegate(new a());
            Button button2 = this.g;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClear");
                button2 = null;
            }
            button2.setAccessibilityDelegate(new b());
            ImageButton imageButton = this.i;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backIcon");
                imageButton = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = j;
            imageButton.setContentDescription((zVar == null || (oVarP = zVar.p()) == null) ? null : oVarP.b());
            ImageButton imageButton2 = this.i;
            if (imageButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backIcon");
                imageButton2 = null;
            }
            imageButton2.setAccessibilityDelegate(new c());
            androidx.fragment.app.r rVar2 = this.b;
            if (rVar2 == null || !com.onetrust.otpublishers.headless.accessibility.d.n(rVar2)) {
                return;
            }
            TextView textView2 = this.a;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
                textView2 = null;
            }
            CharSequence text = textView2.getText();
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = j;
            com.onetrust.otpublishers.headless.accessibility.d.e(rVar2, ((Object) text) + ". " + (zVar2 != null ? zVar2.A() : null));
        }
    }

    public final void k0() {
        f0 f0Var;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.o oVar;
        String strE;
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVarD;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVarB;
        try {
            Button button = this.g;
            RecyclerView recyclerView = null;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClear");
                button = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = j;
            button.setText(zVar != null ? zVar.y() : null);
            Button button2 = this.f;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnApply");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.b0 b0Var = k;
            button2.setText((b0Var == null || (hVarB = b0Var.b()) == null) ? null : hVarB.e());
            if (this.e == null) {
                this.e = new ArrayList<>();
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = j;
            if (zVar2 != null) {
                JSONArray jSONArrayE = com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().e(this.b);
                Intrinsics.checkNotNullExpressionValue(jSONArrayE, "getCategories(...)");
                com.onetrust.otpublishers.headless.UI.UIProperty.z zVar3 = j;
                if (zVar3 == null || (cVarD = zVar3.d()) == null || (strE = cVarD.e()) == null) {
                    strE = "#000000";
                }
                String str = strE;
                Intrinsics.checkNotNull(str);
                f0Var = this;
                oVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.o(jSONArrayE, str, this.e, f0Var, zVar2);
            } else {
                f0Var = this;
                oVar = null;
            }
            f0Var.h = oVar;
            RecyclerView recyclerView2 = f0Var.d;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                recyclerView2 = null;
            }
            recyclerView2.setLayoutManager(new LinearLayoutManager(f0Var.b));
            RecyclerView recyclerView3 = f0Var.d;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
            } else {
                recyclerView = recyclerView3;
            }
            recyclerView.setAdapter(f0Var.h);
        } catch (Exception e) {
            OTLogger.g("TVVendorListFilter", "error while populating SDK List fields" + e.getMessage());
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        this.b = getActivity();
        setStyle(0, mi0.g.OTRightSlideSheetStyle);
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.d0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                f0.h0(this.a, dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.e0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return f0.j0(this.a, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        androidx.fragment.app.r rVar = this.b;
        if (rVar == null) {
            return layoutInflater.inflate(mi0.e.ot_tv_purpose_filter, viewGroup, false);
        }
        int i = mi0.e.ot_tv_purpose_filter;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(rVar) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(rVar, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        View viewFindViewById = viewInflate.findViewById(mi0.d.ot_tv_filter_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = (TextView) viewFindViewById;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(mi0.d.ot_tv_filter_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.d = recyclerViewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(mi0.d.ot_tv_filter_clear);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.g = (Button) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(mi0.d.ot_tv_filter_apply);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.f = (Button) viewFindViewById3;
        TextView textView = this.a;
        ImageButton imageButton = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
            textView = null;
        }
        textView.requestFocus();
        View viewFindViewById4 = viewInflate.findViewById(mi0.d.tv_vl_filter_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.i = (ImageButton) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(mi0.d.ot_tv_filter_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById5;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
            linearLayout = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = j;
        linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-16777216, zVar != null ? zVar.a : null));
        Button button = this.f;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnApply");
            button = null;
        }
        button.setOnKeyListener(this);
        Button button2 = this.g;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClear");
            button2 = null;
        }
        button2.setOnKeyListener(this);
        Button button3 = this.f;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnApply");
            button3 = null;
        }
        button3.setOnFocusChangeListener(this);
        Button button4 = this.g;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClear");
            button4 = null;
        }
        button4.setOnFocusChangeListener(this);
        ImageButton imageButton2 = this.i;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backIcon");
            imageButton2 = null;
        }
        imageButton2.setOnKeyListener(this);
        ImageButton imageButton3 = this.i;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backIcon");
            imageButton3 = null;
        }
        imageButton3.setOnFocusChangeListener(this);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = j;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = zVar2 != null ? zVar2.N : null;
        String str = (zVar2 == null || (cVar = zVar2.A) == null) ? null : cVar.c;
        Button button5 = this.f;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnApply");
            button5 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, button5, hVar);
        Button button6 = this.g;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClear");
            button6 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.n(false, button6, hVar);
        TextView textView2 = this.a;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
            textView2 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.b0 b0Var = k;
        textView2.setText(b0Var != null ? b0Var.j : null);
        TextView textView3 = this.a;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
            textView3 = null;
        }
        textView3.setTextColor(Color.parseColor(str));
        if (hVar != null) {
            ImageButton imageButton4 = this.i;
            if (imageButton4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backIcon");
            } else {
                imageButton = imageButton4;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.k(false, hVar, imageButton, str);
        }
        k0();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(@NotNull View view, boolean z) {
        com.onetrust.otpublishers.headless.UI.UIProperty.c cVar;
        Intrinsics.checkNotNullParameter(view, "v");
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = j;
        String str = null;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = zVar != null ? zVar.N : null;
        if (view.getId() == mi0.d.ot_tv_filter_clear) {
            Button button = this.g;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClear");
                button = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button, hVar);
        }
        if (view.getId() == mi0.d.ot_tv_filter_apply) {
            Button button2 = this.f;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnApply");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.n(z, button2, hVar);
        }
        if (view.getId() != mi0.d.tv_vl_filter_back || hVar == null) {
            return;
        }
        ImageButton imageButton = this.i;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backIcon");
            imageButton = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar2 = j;
        if (zVar2 != null && (cVar = zVar2.A) != null) {
            str = cVar.c;
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.k(z, hVar, imageButton, str);
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(@NotNull View view, int i, @NotNull KeyEvent keyEvent) {
        a1 a1Var;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (view.getId() != mi0.d.ot_tv_filter_clear || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
            if (view.getId() == mi0.d.ot_tv_filter_apply && com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) == 21) {
                ArrayList<String> arrayList = this.e;
                if (arrayList != null && (a1Var = this.c) != null) {
                    a1Var.s0(arrayList);
                }
                dismiss();
                return true;
            }
            if (i == 4 && keyEvent.getAction() == 1) {
                dismiss();
                return true;
            }
            if (view.getId() != mi0.d.tv_vl_filter_back || com.onetrust.otpublishers.headless.UI.Helper.j.a(i, keyEvent) != 21) {
                return false;
            }
            dismiss();
            return true;
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.o oVar = this.h;
        if (oVar != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            Intrinsics.checkNotNullParameter(arrayList2, "userSelectedCategories");
            oVar.d = arrayList2;
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.o oVar2 = this.h;
        if (oVar2 != null) {
            oVar2.notifyDataSetChanged();
        }
        this.e = new ArrayList<>();
        androidx.fragment.app.r rVar = this.b;
        if (rVar != null) {
            com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = j;
            String str = zVar != null ? zVar.r : null;
            if (str == null) {
                str = "";
            } else {
                Intrinsics.checkNotNull(str);
            }
            com.onetrust.otpublishers.headless.accessibility.d.g(rVar, str);
        }
        return true;
    }

    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.l*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 8388613;
        attributes.width = getResources().getDimensionPixelSize(mi0.b.ot_detail_dialog_width);
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(mi0.g.OTRightDialogAnimation);
        com.onetrust.otpublishers.headless.UI.UIProperty.z zVar = j;
        String str = zVar != null ? zVar.a : null;
        if (str == null || str.length() == 0) {
            return;
        }
        window.getDecorView().setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.UI.Helper.j.l(str)));
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        a();
        View view2 = this.d;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
            view2 = null;
        }
        view2.addOnLayoutChangeListener(new d());
    }
}
