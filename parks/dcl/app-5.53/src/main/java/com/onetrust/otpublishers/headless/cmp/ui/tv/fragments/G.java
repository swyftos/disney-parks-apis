package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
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
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONArray;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/G;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPTVSDKListFilterFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVSDKListFilterFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVSDKListFilterFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,452:1\n1#2:453\n*E\n"})
public final class G extends BottomSheetDialogFragment implements View.OnKeyListener, View.OnFocusChangeListener {
    public static com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u p;
    public static com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w q;
    public static ArrayList<String> r = new ArrayList<>();
    public TextView a;
    public FragmentActivity b;
    public H c;
    public RecyclerView d;
    public ArrayList<String> e = new ArrayList<>();
    public Button f;
    public Button g;
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d h;
    public ImageButton i;
    public TextView j;
    public LinearLayout k;
    public LinearLayout l;
    public View m;
    public TextView n;
    public boolean o;

    public static final class a extends View.AccessibilityDelegate {
        public a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            H h;
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            G g = G.this;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = G.p;
            g.o = false;
            ArrayList<String> arrayList = g.e;
            if (arrayList != null && (h = g.c) != null) {
                h.a(arrayList);
            }
            g.dismiss();
            return true;
        }
    }

    public static final class b extends View.AccessibilityDelegate {
        public b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, "host");
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            G g = G.this;
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = G.p;
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d dVar = g.h;
            if (dVar != null) {
                ArrayList<String> arrayList = new ArrayList<>();
                Intrinsics.checkNotNullParameter(arrayList, "userSelectedCategories");
                dVar.d = arrayList;
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d dVar2 = g.h;
            if (dVar2 != null) {
                dVar2.notifyDataSetChanged();
            }
            g.e = new ArrayList<>();
            g.o = true;
            FragmentActivity fragmentActivity = G.this.b;
            if (fragmentActivity != null) {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = G.p;
                String str = uVar2 != null ? uVar2.p : null;
                if (str == null) {
                    str = "";
                } else {
                    Intrinsics.checkNotNull(str);
                }
                com.onetrust.otpublishers.headless.accessibility.a.a(fragmentActivity, str);
            }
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
            G.this.dismiss();
            return true;
        }
    }

    public static final class d implements View.OnLayoutChangeListener {
        public d() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Intrinsics.checkNotNullParameter(view, "v");
            View view2 = G.this.d;
            ViewGroup viewGroup = null;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                view2 = null;
            }
            view2.removeOnLayoutChangeListener(this);
            ViewGroup viewGroup2 = G.this.d;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                viewGroup2 = null;
            }
            if (viewGroup2.getChildCount() > 0) {
                ViewGroup viewGroup3 = G.this.d;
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
    public static final void a(G g, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(g, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        ?? r3 = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((Context) g.getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.cmp.ui.helper.l.a(g.requireActivity(), (BottomSheetDialog) r3);
        }
        r3.setCancelable(false);
        r3.setCanceledOnTouchOutside(false);
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVar = q;
        r3.setTitle(wVar != null ? wVar.j : null);
    }

    public final void b() {
        G g;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d dVar;
        String strC;
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C cE;
        C0150c c0150cB;
        try {
            Button button = this.g;
            RecyclerView recyclerView = null;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClear");
                button = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = p;
            button.setText(uVar != null ? uVar.l() : null);
            Button button2 = this.f;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnApply");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVar = q;
            button2.setText((wVar == null || (c0150cB = wVar.b()) == null) ? null : c0150cB.c());
            if (this.e == null) {
                this.e = new ArrayList<>();
            }
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = p;
            if (uVar2 != null) {
                FragmentActivity fragmentActivity = this.b;
                Intrinsics.checkNotNull(fragmentActivity);
                JSONArray jSONArrayB = com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.d.b(new com.onetrust.otpublishers.headless.cmp.b(fragmentActivity).g());
                Intrinsics.checkNotNullExpressionValue(jSONArrayB, "getCategories(...)");
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar3 = p;
                if (uVar3 == null || (cE = uVar3.E()) == null || (strC = cE.c()) == null) {
                    strC = "#000000";
                }
                String str = strC;
                Intrinsics.checkNotNull(str);
                g = this;
                dVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d(jSONArrayB, str, this.e, g, uVar2);
            } else {
                g = this;
                dVar = null;
            }
            g.h = dVar;
            RecyclerView recyclerView2 = g.d;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                recyclerView2 = null;
            }
            recyclerView2.setLayoutManager(new LinearLayoutManager(g.b));
            RecyclerView recyclerView3 = g.d;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
            } else {
                recyclerView = recyclerView3;
            }
            recyclerView.setAdapter(g.h);
        } catch (Exception e) {
            OTLogger.c("TVVendorListFilter", "error while populating SDK List fields" + e.getMessage());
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
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.G$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                G.a(this.f$0, dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.G$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return G.a(this.f$0, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x019d  */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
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
        TextView textView = this.a;
        ImageButton imageButton = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
            textView = null;
        }
        textView.requestFocus();
        View viewFindViewById4 = viewInflate.findViewById(R$id.tv_vl_filter_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.i = (ImageButton) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.ot_tv_filter_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById5;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
            linearLayout = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = p;
        linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, uVar != null ? uVar.a : null));
        View viewFindViewById6 = viewInflate.findViewById(R$id.ot_tv_filter_type_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.j = (TextView) viewFindViewById6;
        View viewFindViewById7 = viewInflate.findViewById(R$id.ot_tv_filter_google_vendor_item);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.k = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = viewInflate.findViewById(R$id.ot_tv_filter_iab_vendor_item);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.l = (LinearLayout) viewFindViewById8;
        View viewFindViewById9 = viewInflate.findViewById(R$id.ot_tv_filter_type_divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.m = viewFindViewById9;
        View viewFindViewById10 = viewInflate.findViewById(R$id.ot_tv_filter_purpose_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.n = (TextView) viewFindViewById10;
        TextView textView2 = this.j;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeHeader");
            textView2 = null;
        }
        textView2.setVisibility(8);
        LinearLayout linearLayout2 = this.k;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("googleVendorItem");
            linearLayout2 = null;
        }
        linearLayout2.setVisibility(8);
        LinearLayout linearLayout3 = this.l;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iabVendorItem");
            linearLayout3 = null;
        }
        linearLayout3.setVisibility(8);
        View view = this.m;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("typeDivider");
            view = null;
        }
        view.setVisibility(8);
        TextView textView3 = this.n;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeHeader");
            textView3 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVar = q;
        textView3.setText(wVar != null ? wVar.v : null);
        TextView textView4 = this.n;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeHeader");
            textView4 = null;
        }
        textView4.setVisibility(0);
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
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = p;
        C0150c c0150c = uVar2 != null ? uVar2.L : null;
        if (uVar2 == null || (c2 = uVar2.y) == null || (str = c2.c) == null) {
            str = "#696969";
        } else {
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null) {
                str = "#696969";
            }
        }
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
        TextView textView5 = this.a;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
            textView5 = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.w wVar2 = q;
        textView5.setText(wVar2 != null ? wVar2.j : null);
        TextView textView6 = this.a;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
            textView6 = null;
        }
        textView6.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str));
        TextView textView7 = this.n;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("purposeHeader");
            textView7 = null;
        }
        textView7.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(0, str));
        ImageButton imageButton4 = this.i;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backIcon");
        } else {
            imageButton = imageButton4;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(false, c0150c, (ImageView) imageButton, str);
        b();
        r = new ArrayList<>(this.e);
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C c2;
        Intrinsics.checkNotNullParameter(view, "v");
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = p;
        String str = null;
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
        if (view.getId() != R$id.tv_vl_filter_back || c0150c == null) {
            return;
        }
        ImageButton imageButton = this.i;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backIcon");
            imageButton = null;
        }
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = p;
        if (uVar2 != null && (c2 = uVar2.y) != null) {
            str = c2.c;
        }
        com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(z, c0150c, imageButton, str);
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        H h;
        H h2;
        H h3;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (view.getId() == R$id.ot_tv_filter_clear && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d dVar = this.h;
            if (dVar != null) {
                ArrayList<String> arrayList = new ArrayList<>();
                Intrinsics.checkNotNullParameter(arrayList, "userSelectedCategories");
                dVar.d = arrayList;
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d dVar2 = this.h;
            if (dVar2 != null) {
                dVar2.notifyDataSetChanged();
            }
            this.e = new ArrayList<>();
            this.o = true;
            FragmentActivity fragmentActivity = this.b;
            if (fragmentActivity != null) {
                com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = p;
                String str = uVar != null ? uVar.p : null;
                if (str == null) {
                    str = "";
                } else {
                    Intrinsics.checkNotNull(str);
                }
                com.onetrust.otpublishers.headless.accessibility.a.a(fragmentActivity, str);
            }
            return true;
        }
        if (view.getId() == R$id.ot_tv_filter_apply && com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) == 21) {
            this.o = false;
            ArrayList<String> arrayList2 = this.e;
            if (arrayList2 != null && (h3 = this.c) != null) {
                h3.a(arrayList2);
            }
            dismiss();
            return true;
        }
        if (i == 4 && keyEvent.getAction() == 1) {
            if (this.o && (h2 = this.c) != null) {
                h2.a(r);
            }
            dismiss();
            return true;
        }
        if (view.getId() != R$id.tv_vl_filter_back || com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(i, keyEvent) != 21) {
            return false;
        }
        if (this.o && (h = this.c) != null) {
            h.a(r);
        }
        dismiss();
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
        com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = p;
        String str = uVar != null ? uVar.a : null;
        if (str == null || str.length() == 0) {
            return;
        }
        window.getDecorView().setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, com.onetrust.otpublishers.headless.cmp.ui.helper.h.a(str)));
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
        view2.addOnLayoutChangeListener(new d());
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.G$$ExternalSyntheticLambda2
            @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
            public final void onGlobalFocusChanged(View view4, View view5) {
                G.a(this.f$0, view4, view5);
            }
        });
    }

    public static final boolean a(G g, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(g, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        g.dismiss();
        return true;
    }

    public static final void a(G g, View view, View view2) {
        Intrinsics.checkNotNullParameter(g, "this$0");
        if (view2 == null || view2.getId() != R$id.ot_tv_filter_item_card) {
            return;
        }
        RecyclerView recyclerView = g.d;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
            recyclerView = null;
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view2);
        if (childAdapterPosition != -1) {
            RecyclerView recyclerView3 = g.d;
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
        if (fragmentActivity == null || com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity) != null) {
            TextView textView = this.a;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
                textView = null;
            }
            ViewCompat.setAccessibilityHeading(textView, true);
            TextView textView2 = this.n;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("purposeHeader");
                textView2 = null;
            }
            ViewCompat.setAccessibilityHeading(textView2, true);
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
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar = p;
            imageButton.setContentDescription((uVar == null || (jVarC = uVar.c()) == null) ? null : jVarC.b());
            ImageButton imageButton2 = this.i;
            if (imageButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backIcon");
                imageButton2 = null;
            }
            imageButton2.setAccessibilityDelegate(new c());
            FragmentActivity fragmentActivity2 = this.b;
            if (fragmentActivity2 == null || !com.onetrust.otpublishers.headless.accessibility.a.e(fragmentActivity2)) {
                return;
            }
            TextView textView3 = this.a;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
                textView3 = null;
            }
            CharSequence text = textView3.getText();
            com.onetrust.otpublishers.headless.cmp.ui.uiproperty.u uVar2 = p;
            com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2, ((Object) text) + ". " + (uVar2 != null ? uVar2.n() : null));
        }
    }
}
