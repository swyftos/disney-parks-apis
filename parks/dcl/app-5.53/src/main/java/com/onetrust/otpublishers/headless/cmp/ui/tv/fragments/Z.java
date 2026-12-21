package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.R$dimen;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C0150c;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/Z;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPTVVendorListFilterFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVVendorListFilterFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVVendorListFilterFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,584:1\n1#2:585\n*E\n"})
public final class Z extends BottomSheetDialogFragment implements View.OnKeyListener, View.OnFocusChangeListener {
    public static com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A u;
    public static com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u v;
    public TextView a;
    public FragmentActivity b;
    public a0 c;
    public RecyclerView d;
    public Button f;
    public Button g;
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g h;
    public ImageButton i;
    public TextView j;
    public LinearLayout k;
    public CheckBox l;
    public TextView m;
    public LinearLayout n;
    public CheckBox o;
    public TextView p;
    public TextView q;
    public View r;
    public boolean t;
    public HashMap e = new HashMap();
    public String s = "IAB";

    public static final class a extends View.AccessibilityDelegate {
        public a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            a0 a0Var;
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            Z z = Z.this;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a = Z.u;
            CheckBox checkBox = z.l;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorCheckBox");
                checkBox = null;
            }
            String str = checkBox.isChecked() ? "GOOGLE" : "IAB";
            HashMap map = z.e;
            if (map != null && (a0Var = z.c) != null) {
                a0Var.a(map, str);
            }
            z.dismiss();
            return true;
        }
    }

    public static final class b extends View.AccessibilityDelegate {
        public b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar;
            String str;
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            Z z = Z.this;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a = Z.u;
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g gVar = z.h;
            if (gVar != null) {
                HashMap map = new HashMap();
                Intrinsics.checkNotNullParameter(map, "userSelectedCategories");
                gVar.d = new HashMap(map);
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g gVar2 = z.h;
            if (gVar2 != null) {
                gVar2.notifyDataSetChanged();
            }
            z.e = new HashMap();
            FragmentActivity fragmentActivity = Z.this.b;
            if (fragmentActivity == null || (uVar = Z.v) == null || (str = uVar.p) == null) {
                return true;
            }
            Intrinsics.checkNotNull(str);
            com.onetrust.otpublishers.headless.accessibility.a.a(fragmentActivity, str);
            return true;
        }
    }

    public static final class c extends View.AccessibilityDelegate {
        public c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            Z.this.dismiss();
            return true;
        }
    }

    public static final class d extends View.AccessibilityDelegate {
        public d() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.setCheckable(true);
            CheckBox checkBox = Z.this.l;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorCheckBox");
                checkBox = null;
            }
            accessibilityNodeInfo.setChecked(checkBox.isChecked());
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            Z z = Z.this;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a = Z.u;
            z.b();
            return true;
        }
    }

    public static final class e extends View.AccessibilityDelegate {
        public e() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, "host");
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, "info");
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
            accessibilityNodeInfo.setCheckable(true);
            CheckBox checkBox = Z.this.o;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iabVendorCheckBox");
                checkBox = null;
            }
            accessibilityNodeInfo.setChecked(checkBox.isChecked());
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            Z z = Z.this;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a = Z.u;
            z.c();
            return true;
        }
    }

    public static final class f implements View.OnLayoutChangeListener {
        public f() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Intrinsics.checkNotNullParameter(view, "v");
            View view2 = Z.this.d;
            ViewGroup viewGroup = null;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                view2 = null;
            }
            view2.removeOnLayoutChangeListener(this);
            ViewGroup viewGroup2 = Z.this.d;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                viewGroup2 = null;
            }
            if (viewGroup2.getChildCount() > 0) {
                ViewGroup viewGroup3 = Z.this.d;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                } else {
                    viewGroup = viewGroup3;
                }
                viewGroup.getChildAt(0).requestFocus();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.app.Dialog, com.google.android.material.bottomsheet.BottomSheetDialog] */
    public static final void a(Z z, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(z, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        ?? r3 = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((Context) z.getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(z.requireActivity(), (BottomSheetDialog) r3);
        }
        r3.setCancelable(false);
        r3.setCanceledOnTouchOutside(false);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a2 = u;
        r3.setTitle(a2 != null ? a2.n : null);
    }

    public final void b() {
        CheckBox checkBox = this.l;
        Button button = null;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("googleVendorCheckBox");
            checkBox = null;
        }
        checkBox.setChecked(true);
        CheckBox checkBox2 = this.o;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabVendorCheckBox");
            checkBox2 = null;
        }
        checkBox2.setChecked(false);
        View view = this.r;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeDivider");
            view = null;
        }
        view.setVisibility(8);
        TextView textView = this.q;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeHeader");
            textView = null;
        }
        textView.setVisibility(8);
        View view2 = this.d;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
            view2 = null;
        }
        view2.setVisibility(8);
        Button button2 = this.g;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClear");
        } else {
            button = button2;
        }
        button.setVisibility(8);
    }

    public final void c() {
        CheckBox checkBox = this.o;
        Button button = null;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabVendorCheckBox");
            checkBox = null;
        }
        checkBox.setChecked(true);
        CheckBox checkBox2 = this.l;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("googleVendorCheckBox");
            checkBox2 = null;
        }
        checkBox2.setChecked(false);
        View view = this.r;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeDivider");
            view = null;
        }
        view.setVisibility(0);
        TextView textView = this.q;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeHeader");
            textView = null;
        }
        textView.setVisibility(0);
        View view2 = this.d;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
            view2 = null;
        }
        view2.setVisibility(0);
        Button button2 = this.g;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClear");
        } else {
            button = button2;
        }
        button.setVisibility(0);
    }

    public final void d() {
        String strC;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cE;
        C0150c c0150cA;
        try {
            Button button = this.g;
            RecyclerView recyclerView = null;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClear");
                button = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = v;
            button.setText(uVar != null ? uVar.l() : null);
            Button button2 = this.f;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnApply");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a2 = u;
            String strC2 = (a2 == null || (c0150cA = a2.a()) == null) ? null : c0150cA.c();
            if (strC2 == null || StringsKt.isBlank(strC2)) {
                strC2 = null;
            }
            if (strC2 == null) {
                strC2 = "Apply";
            }
            button2.setText(strC2);
            TextView textView = this.a;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
                textView = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a3 = u;
            textView.setText(a3 != null ? a3.e() : null);
            TextView textView2 = this.p;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iabVendorText");
                textView2 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a4 = u;
            textView2.setText(a4 != null ? a4.g() : null);
            TextView textView3 = this.m;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorText");
                textView3 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a5 = u;
            textView3.setText(a5 != null ? a5.f() : null);
            TextView textView4 = this.j;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("typeHeader");
                textView4 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a6 = u;
            textView4.setText(a6 != null ? a6.d() : null);
            TextView textView5 = this.q;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeHeader");
                textView5 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a7 = u;
            textView5.setText(a7 != null ? a7.c() : null);
            if (this.e == null) {
                this.e = new HashMap();
            }
            FragmentActivity fragmentActivity = this.b;
            if (fragmentActivity != null) {
                JSONArray jSONArrayA = com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(new com.onetrust.otpublishers.headless.cmp.b(fragmentActivity).g());
                Intrinsics.checkNotNullExpressionValue(jSONArrayA, "getPurposeList(...)");
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = v;
                if (uVar2 == null || (cE = uVar2.E()) == null || (strC = cE.c()) == null) {
                    strC = "#696969";
                }
                Intrinsics.checkNotNull(strC);
                HashMap map = this.e;
                if (map == null) {
                    map = new HashMap();
                }
                this.h = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g(jSONArrayA, strC, map, this, v);
                RecyclerView recyclerView2 = this.d;
                if (recyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                    recyclerView2 = null;
                }
                recyclerView2.setHasFixedSize(!com.onetrust.otpublishers.headless.accessibility.a.d(fragmentActivity));
                RecyclerView recyclerView3 = this.d;
                if (recyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                    recyclerView3 = null;
                }
                recyclerView3.setNestedScrollingEnabled(false);
                RecyclerView recyclerView4 = this.d;
                if (recyclerView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                    recyclerView4 = null;
                }
                recyclerView4.setLayoutManager(new LinearLayoutManager(fragmentActivity));
                RecyclerView recyclerView5 = this.d;
                if (recyclerView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                } else {
                    recyclerView = recyclerView5;
                }
                recyclerView.setAdapter(this.h);
            }
        } catch (Exception e2) {
            OTLogger.c("TVVendorListFilter", "error while populating VL fields" + e2.getMessage());
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        this.b = getActivity();
        setStyle(0, R$style.OTRightSlideSheetStyle);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.Z$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Z.a(this.f$0, dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.Z$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return Z.a(this.f$0, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentActivity fragmentActivity = this.b;
        if (fragmentActivity == null) {
            return layoutInflater.inflate(R$layout.ot_tv_purpose_filter, viewGroup, false);
        }
        int i = R$layout.ot_tv_purpose_filter;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.c((Context) fragmentActivity) ? layoutInflater.cloneInContext(new ContextThemeWrapper(fragmentActivity, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        View viewFindViewById = viewInflate.findViewById(R$id.ot_tv_filter_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = (TextView) viewFindViewById;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R$id.ot_tv_filter_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.d = recyclerViewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.ot_tv_filter_clear);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.g = (Button) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.ot_tv_filter_apply);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.f = (Button) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.ot_tv_filter_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById4;
        CheckBox checkBox = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
            linearLayout = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = v;
        linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, uVar != null ? uVar.a : null));
        TextView textView = this.a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
            textView = null;
        }
        textView.requestFocus();
        View viewFindViewById5 = viewInflate.findViewById(R$id.tv_vl_filter_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.i = (ImageButton) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R$id.ot_tv_filter_type_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.j = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R$id.ot_tv_filter_google_vendor_item);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.k = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R$id.ot_tv_filter_google_vendor_cb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.l = (CheckBox) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R$id.ot_tv_filter_google_vendor_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.m = (TextView) viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R$id.ot_tv_filter_iab_vendor_item);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.n = (LinearLayout) viewFindViewById10;
        View viewFindViewById11 = viewInflate.findViewById(R$id.ot_tv_filter_iab_vendor_cb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.o = (CheckBox) viewFindViewById11;
        View viewFindViewById12 = viewInflate.findViewById(R$id.ot_tv_filter_iab_vendor_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.p = (TextView) viewFindViewById12;
        View viewFindViewById13 = viewInflate.findViewById(R$id.ot_tv_filter_purpose_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.q = (TextView) viewFindViewById13;
        View viewFindViewById14 = viewInflate.findViewById(R$id.ot_tv_filter_type_divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.r = viewFindViewById14;
        if (this.t) {
            TextView textView2 = this.j;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("typeHeader");
                textView2 = null;
            }
            textView2.setVisibility(0);
            LinearLayout linearLayout2 = this.k;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorItem");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(0);
            LinearLayout linearLayout3 = this.n;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iabVendorItem");
                linearLayout3 = null;
            }
            linearLayout3.setVisibility(0);
            if (StringsKt.equals(this.s, "GOOGLE", true)) {
                b();
            } else {
                c();
            }
        } else {
            TextView textView3 = this.j;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("typeHeader");
                textView3 = null;
            }
            textView3.setVisibility(8);
            LinearLayout linearLayout4 = this.k;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorItem");
                linearLayout4 = null;
            }
            linearLayout4.setVisibility(8);
            LinearLayout linearLayout5 = this.n;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iabVendorItem");
                linearLayout5 = null;
            }
            linearLayout5.setVisibility(8);
            View view = this.r;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("typeDivider");
                view = null;
            }
            view.setVisibility(8);
        }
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
        ImageButton imageButton = this.i;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backIcon");
            imageButton = null;
        }
        imageButton.setOnKeyListener(this);
        ImageButton imageButton2 = this.i;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backIcon");
            imageButton2 = null;
        }
        imageButton2.setOnFocusChangeListener(this);
        LinearLayout linearLayout6 = this.k;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("googleVendorItem");
            linearLayout6 = null;
        }
        linearLayout6.setOnKeyListener(this);
        LinearLayout linearLayout7 = this.k;
        if (linearLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("googleVendorItem");
            linearLayout7 = null;
        }
        linearLayout7.setOnFocusChangeListener(this);
        LinearLayout linearLayout8 = this.n;
        if (linearLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabVendorItem");
            linearLayout8 = null;
        }
        linearLayout8.setOnKeyListener(this);
        LinearLayout linearLayout9 = this.n;
        if (linearLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabVendorItem");
            linearLayout9 = null;
        }
        linearLayout9.setOnFocusChangeListener(this);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = v;
        String str = (uVar2 == null || (c2 = uVar2.y) == null) ? null : c2.c;
        C0150c c0150c = uVar2 != null ? uVar2.L : null;
        if (c0150c != null) {
            Button button5 = this.f;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnApply");
                button5 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(false, button5, c0150c);
            Button button6 = this.g;
            if (button6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClear");
                button6 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(false, button6, c0150c);
        }
        TextView textView4 = this.a;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
            textView4 = null;
        }
        textView4.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str));
        if (c0150c != null) {
            ImageButton imageButton3 = this.i;
            if (imageButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backIcon");
                imageButton3 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, c0150c, (ImageView) imageButton3, str);
        }
        TextView textView5 = this.j;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHeader");
            textView5 = null;
        }
        textView5.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str));
        TextView textView6 = this.q;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeHeader");
            textView6 = null;
        }
        textView6.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str));
        View view2 = this.r;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeDivider");
            view2 = null;
        }
        view2.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
        TextView textView7 = this.m;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("googleVendorText");
            textView7 = null;
        }
        textView7.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
        TextView textView8 = this.p;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabVendorText");
            textView8 = null;
        }
        textView8.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
        CheckBox checkBox2 = this.l;
        if (checkBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("googleVendorCheckBox");
            checkBox2 = null;
        }
        checkBox2.setButtonTintList(ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str)));
        CheckBox checkBox3 = this.o;
        if (checkBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabVendorCheckBox");
        } else {
            checkBox = checkBox3;
        }
        checkBox.setButtonTintList(ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str)));
        d();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        Intrinsics.checkNotNullParameter(view, "v");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = v;
        CheckBox checkBox = null;
        C0150c c0150c = uVar != null ? uVar.L : null;
        if (view.getId() == R$id.ot_tv_filter_clear) {
            Button button = this.g;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClear");
                button = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button, c0150c);
        }
        if (view.getId() == R$id.ot_tv_filter_apply) {
            Button button2 = this.f;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnApply");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.b(z, button2, c0150c);
        }
        if (view.getId() == R$id.tv_vl_filter_back && c0150c != null) {
            ImageButton imageButton = this.i;
            if (imageButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backIcon");
                imageButton = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = v;
            com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(z, c0150c, imageButton, (uVar2 == null || (c2 = uVar2.y) == null) ? null : c2.c);
        }
        if (view.getId() == R$id.ot_tv_filter_google_vendor_item) {
            LinearLayout linearLayout = this.k;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorItem");
                linearLayout = null;
            }
            TextView textView = this.m;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorText");
                textView = null;
            }
            CheckBox checkBox2 = this.l;
            if (checkBox2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorCheckBox");
                checkBox2 = null;
            }
            a(z, linearLayout, textView, checkBox2);
        }
        if (view.getId() == R$id.ot_tv_filter_iab_vendor_item) {
            LinearLayout linearLayout2 = this.n;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iabVendorItem");
                linearLayout2 = null;
            }
            TextView textView2 = this.p;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iabVendorText");
                textView2 = null;
            }
            CheckBox checkBox3 = this.o;
            if (checkBox3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("iabVendorCheckBox");
            } else {
                checkBox = checkBox3;
            }
            a(z, linearLayout2, textView2, checkBox);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        a0 a0Var;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (view.getId() == R$id.ot_tv_filter_clear && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g gVar = this.h;
            if (gVar != null) {
                HashMap map = new HashMap();
                Intrinsics.checkNotNullParameter(map, "userSelectedCategories");
                gVar.d = new HashMap(map);
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.g gVar2 = this.h;
            if (gVar2 != null) {
                gVar2.notifyDataSetChanged();
            }
            this.e = new HashMap();
            FragmentActivity fragmentActivity = this.b;
            if (fragmentActivity != null && (uVar = v) != null && (str = uVar.p) != null) {
                Intrinsics.checkNotNull(str);
                com.onetrust.otpublishers.headless.accessibility.a.a(fragmentActivity, str);
            }
            return true;
        }
        if (view.getId() == R$id.ot_tv_filter_apply && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            CheckBox checkBox = this.l;
            if (checkBox == null) {
                Intrinsics.throwUninitializedPropertyAccessException("googleVendorCheckBox");
                checkBox = null;
            }
            String str2 = checkBox.isChecked() ? "GOOGLE" : "IAB";
            HashMap map2 = this.e;
            if (map2 != null && (a0Var = this.c) != null) {
                a0Var.a(map2, str2);
            }
            dismiss();
            return true;
        }
        if (view.getId() == R$id.tv_vl_filter_back && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            dismiss();
            return true;
        }
        if (view.getId() == R$id.ot_tv_filter_google_vendor_item && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            b();
            return true;
        }
        if (view.getId() != R$id.ot_tv_filter_iab_vendor_item || com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 21) {
            return false;
        }
        c();
        return true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = com.onetrust.otpublishers.headless.cmp.ui.helper.h.a ? 8388611 : 8388613;
        attributes.width = getResources().getDimensionPixelSize(R$dimen.ot_detail_dialog_width);
        attributes.height = -1;
        window.setAttributes(attributes);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(window);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.A a2 = u;
        String str = a2 != null ? a2.a : null;
        if (str == null || str.length() == 0) {
            return;
        }
        window.getDecorView().setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(str)));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(view, (Context) this.b);
        ImageButton imageButton = this.i;
        View view2 = null;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backIcon");
            imageButton = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.j.a(imageButton, R$id.tv_vl_filter_back);
        a();
        View view3 = this.d;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
        } else {
            view2 = view3;
        }
        view2.addOnLayoutChangeListener(new f());
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.Z$$ExternalSyntheticLambda0
            @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
            public final void onGlobalFocusChanged(View view4, View view5) {
                Z.a(this.f$0, view4, view5);
            }
        });
    }

    public static final boolean a(Z z, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(z, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        z.dismiss();
        return true;
    }

    public static final void a(Z z, View view, View view2) {
        Intrinsics.checkNotNullParameter(z, "this$0");
        if (view2 == null || view2.getId() != R$id.ot_tv_filter_item_card) {
            return;
        }
        RecyclerView recyclerView = z.d;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
            recyclerView = null;
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view2);
        if (childAdapterPosition != -1) {
            RecyclerView recyclerView3 = z.d;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
            } else {
                recyclerView2 = recyclerView3;
            }
            LinearLayoutManager layoutManager = recyclerView2.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = layoutManager;
            linearLayoutManager.setItemPrefetchEnabled(false);
            linearLayoutManager.scrollToPositionWithOffset(childAdapterPosition, 0);
        }
    }

    public final void a() {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.j jVarC;
        FragmentActivity fragmentActivity = this.b;
        LinearLayout linearLayout = null;
        if ((fragmentActivity != null ? com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity) : null) == null) {
            return;
        }
        TextView textView = this.a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
            textView = null;
        }
        ViewCompat.setAccessibilityHeading(textView, true);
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
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = v;
        imageButton.setContentDescription((uVar == null || (jVarC = uVar.c()) == null) ? null : jVarC.b());
        ImageButton imageButton2 = this.i;
        if (imageButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backIcon");
            imageButton2 = null;
        }
        imageButton2.setAccessibilityDelegate(new c());
        FragmentActivity fragmentActivity2 = this.b;
        if (fragmentActivity2 != null && com.onetrust.otpublishers.headless.accessibility.a.e(fragmentActivity2)) {
            TextView textView2 = this.a;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
                textView2 = null;
            }
            CharSequence text = textView2.getText();
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = v;
            com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2, ((Object) text) + ". " + (uVar2 != null ? uVar2.n() : null));
        }
        TextView textView3 = this.j;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHeader");
            textView3 = null;
        }
        ViewCompat.setAccessibilityHeading(textView3, true);
        TextView textView4 = this.q;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeHeader");
            textView4 = null;
        }
        ViewCompat.setAccessibilityHeading(textView4, true);
        LinearLayout linearLayout2 = this.k;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("googleVendorItem");
            linearLayout2 = null;
        }
        linearLayout2.setAccessibilityDelegate(new d());
        LinearLayout linearLayout3 = this.n;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabVendorItem");
        } else {
            linearLayout = linearLayout3;
        }
        linearLayout.setAccessibilityDelegate(new e());
    }

    public static void a(boolean z, LinearLayout linearLayout, TextView textView, CheckBox checkBox) {
        C0150c c0150c;
        C0150c c0150c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = v;
        String str = null;
        String str2 = uVar != null ? uVar.a : null;
        String str3 = (uVar == null || (c2 = uVar.y) == null) ? null : c2.c;
        if (z) {
            String str4 = (uVar == null || (c0150c2 = uVar.L) == null) ? null : c0150c2.i;
            if (uVar != null && (c0150c = uVar.L) != null) {
                str = c0150c.j;
            }
            linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str4));
            textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str));
            checkBox.setButtonTintList(ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str)));
            return;
        }
        linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, str2));
        textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str3));
        checkBox.setButtonTintList(ColorStateList.valueOf(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str3)));
    }
}
