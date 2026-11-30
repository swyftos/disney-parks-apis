package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.app.Dialog;
import android.content.Context;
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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/N;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "", "Landroid/view/View$OnKeyListener;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class N extends BottomSheetDialogFragment implements View.OnKeyListener, View.OnFocusChangeListener {
    public static com.onetrust.otpublishers.headless.UI.UIProperty.u j;
    public static com.onetrust.otpublishers.headless.UI.UIProperty.w k;
    public TextView a;
    public FragmentActivity b;
    public Z c;
    public RecyclerView d;
    public ArrayList<String> e = new ArrayList<>();
    public Button f;
    public Button g;
    public com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d h;
    public ImageButton i;

    public static final class a extends View.AccessibilityDelegate {
        public a() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Z z;
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            N n = N.this;
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = N.j;
            ArrayList<String> arrayList = n.e;
            if (arrayList != null && (z = n.c) != null) {
                z.a(arrayList);
            }
            n.dismiss();
            return true;
        }
    }

    public static final class b extends View.AccessibilityDelegate {
        public b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            N n = N.this;
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = N.j;
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d dVar = n.h;
            if (dVar != null) {
                ArrayList<String> arrayList = new ArrayList<>();
                Intrinsics.checkNotNullParameter(arrayList, "userSelectedCategories");
                dVar.d = arrayList;
            }
            com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d dVar2 = n.h;
            if (dVar2 != null) {
                dVar2.notifyDataSetChanged();
            }
            n.e = new ArrayList<>();
            FragmentActivity fragmentActivity = N.this.b;
            if (fragmentActivity == null) {
                return true;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = N.j;
            String str = uVar2 != null ? uVar2.r : null;
            if (str == null) {
                str = "";
            } else {
                Intrinsics.checkNotNull(str);
            }
            com.onetrust.otpublishers.headless.accessibility.a.a(fragmentActivity, str);
            return true;
        }
    }

    public static final class c extends View.AccessibilityDelegate {
        public c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            Intrinsics.checkNotNullParameter(accessibilityNodeInfo, OneIDTrackerEvent.EVENT_PARAM_ERROR_INFO);
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            accessibilityNodeInfo.addAction(16);
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(view, URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST);
            if (i != 16) {
                return super.performAccessibilityAction(view, i, bundle);
            }
            N.this.dismiss();
            return true;
        }
    }

    public static final class d implements View.OnLayoutChangeListener {
        public d() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Intrinsics.checkNotNullParameter(view, "v");
            RecyclerView recyclerView = N.this.d;
            ViewGroup viewGroup = null;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                recyclerView = null;
            }
            recyclerView.removeOnLayoutChangeListener(this);
            ViewGroup viewGroup2 = N.this.d;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                viewGroup2 = null;
            }
            if (viewGroup2.getChildCount() > 0) {
                ViewGroup viewGroup3 = N.this.d;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                } else {
                    viewGroup = viewGroup3;
                }
                viewGroup.getChildAt(0).requestFocus();
            }
        }
    }

    public static final void a(N n, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(n, "this$0");
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) n.getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(n.requireActivity(), bottomSheetDialog);
        }
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar = k;
        bottomSheetDialog.setTitle(wVar != null ? wVar.j : null);
    }

    public final void b() {
        N n;
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d dVar;
        String strC;
        com.onetrust.otpublishers.headless.UI.UIProperty.C cD;
        C0202c c0202cB;
        try {
            Button button = this.g;
            RecyclerView recyclerView = null;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClear");
                button = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = j;
            button.setText(uVar != null ? uVar.l() : null);
            Button button2 = this.f;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnApply");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.w wVar = k;
            button2.setText((wVar == null || (c0202cB = wVar.b()) == null) ? null : c0202cB.d());
            if (this.e == null) {
                this.e = new ArrayList<>();
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = j;
            if (uVar2 != null) {
                JSONArray jSONArrayB = com.onetrust.otpublishers.headless.UI.TVUI.datautils.d.a().b(this.b);
                Intrinsics.checkNotNullExpressionValue(jSONArrayB, "getCategories(...)");
                com.onetrust.otpublishers.headless.UI.UIProperty.u uVar3 = j;
                if (uVar3 == null || (cD = uVar3.D()) == null || (strC = cD.c()) == null) {
                    strC = "#000000";
                }
                String str = strC;
                Intrinsics.checkNotNull(str);
                n = this;
                dVar = new com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d(jSONArrayB, str, this.e, n, uVar2);
            } else {
                n = this;
                dVar = null;
            }
            n.h = dVar;
            RecyclerView recyclerView2 = n.d;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
                recyclerView2 = null;
            }
            recyclerView2.setLayoutManager(new LinearLayoutManager(n.b));
            RecyclerView recyclerView3 = n.d;
            if (recyclerView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
            } else {
                recyclerView = recyclerView3;
            }
            recyclerView.setAdapter(n.h);
        } catch (Exception e) {
            OTLogger.c("TVVendorListFilter", "error while populating SDK List fields" + e.getMessage());
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        this.b = getActivity();
        setStyle(0, R.style.OTRightSlideSheetStyle);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.N$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                N.a(this.f$0, dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.N$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return N.a(this.f$0, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        FragmentActivity fragmentActivity = this.b;
        if (fragmentActivity == null) {
            return layoutInflater.inflate(R.layout.ot_tv_purpose_filter, viewGroup, false);
        }
        int i = R.layout.ot_tv_purpose_filter;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(fragmentActivity) ? layoutInflater.cloneInContext(new ContextThemeWrapper(fragmentActivity, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        View viewFindViewById = viewInflate.findViewById(R.id.ot_tv_filter_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = (TextView) viewFindViewById;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.ot_tv_filter_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.d = recyclerViewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.ot_tv_filter_clear);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.g = (Button) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.ot_tv_filter_apply);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.f = (Button) viewFindViewById3;
        TextView textView = this.a;
        ImageButton imageButton = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
            textView = null;
        }
        textView.requestFocus();
        View viewFindViewById4 = viewInflate.findViewById(R.id.tv_vl_filter_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.i = (ImageButton) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.ot_tv_filter_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById5;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parentLayout");
            linearLayout = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = j;
        linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-16777216, uVar != null ? uVar.a : null));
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
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = j;
        C0202c c0202c = uVar2 != null ? uVar2.N : null;
        String str = (uVar2 == null || (c2 = uVar2.A) == null) ? null : c2.c;
        Button button5 = this.f;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnApply");
            button5 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, button5, c0202c);
        Button button6 = this.g;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClear");
            button6 = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.b(false, button6, c0202c);
        TextView textView2 = this.a;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
            textView2 = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.w wVar = k;
        textView2.setText(wVar != null ? wVar.j : null);
        TextView textView3 = this.a;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
            textView3 = null;
        }
        textView3.setTextColor(Color.parseColor(str));
        ImageButton imageButton4 = this.i;
        if (imageButton4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backIcon");
        } else {
            imageButton = imageButton4;
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.a(false, c0202c, (ImageView) imageButton, str);
        b();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        com.onetrust.otpublishers.headless.UI.UIProperty.C c2;
        Intrinsics.checkNotNullParameter(view, "v");
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = j;
        String str = null;
        C0202c c0202c = uVar != null ? uVar.N : null;
        if (view.getId() == R.id.ot_tv_filter_clear) {
            Button button = this.g;
            if (button == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnClear");
                button = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button, c0202c);
        }
        if (view.getId() == R.id.ot_tv_filter_apply) {
            Button button2 = this.f;
            if (button2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnApply");
                button2 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.b(z, button2, c0202c);
        }
        if (view.getId() != R.id.tv_vl_filter_back || c0202c == null) {
            return;
        }
        ImageButton imageButton = this.i;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backIcon");
            imageButton = null;
        }
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = j;
        if (uVar2 != null && (c2 = uVar2.A) != null) {
            str = c2.c;
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c, imageButton, str);
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        Z z;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (view.getId() != R.id.ot_tv_filter_clear || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
            if (view.getId() == R.id.ot_tv_filter_apply && com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) == 21) {
                ArrayList<String> arrayList = this.e;
                if (arrayList != null && (z = this.c) != null) {
                    z.a(arrayList);
                }
                dismiss();
                return true;
            }
            if (i == 4 && keyEvent.getAction() == 1) {
                dismiss();
                return true;
            }
            if (view.getId() != R.id.tv_vl_filter_back || com.onetrust.otpublishers.headless.UI.Helper.i.a(i, keyEvent) != 21) {
                return false;
            }
            dismiss();
            return true;
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d dVar = this.h;
        if (dVar != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            Intrinsics.checkNotNullParameter(arrayList2, "userSelectedCategories");
            dVar.d = arrayList2;
        }
        com.onetrust.otpublishers.headless.cmp.ui.tv.adapters.d dVar2 = this.h;
        if (dVar2 != null) {
            dVar2.notifyDataSetChanged();
        }
        this.e = new ArrayList<>();
        FragmentActivity fragmentActivity = this.b;
        if (fragmentActivity != null) {
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = j;
            String str = uVar != null ? uVar.r : null;
            if (str == null) {
                str = "";
            } else {
                Intrinsics.checkNotNull(str);
            }
            com.onetrust.otpublishers.headless.accessibility.a.a(fragmentActivity, str);
        }
        return true;
    }

    public final void onStart() {
        Window window;
        super/*androidx.fragment.app.DialogFragment*/.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = com.onetrust.otpublishers.headless.UI.Helper.i.a ? 8388611 : 8388613;
        attributes.width = getResources().getDimensionPixelSize(R.dimen.ot_detail_dialog_width);
        attributes.height = -1;
        window.setAttributes(attributes);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(window);
        com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = j;
        String str = uVar != null ? uVar.a : null;
        if (str == null || str.length() == 0) {
            return;
        }
        window.getDecorView().setBackgroundColor(Color.parseColor(com.onetrust.otpublishers.headless.UI.Helper.i.b(str)));
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(view, (Context) this.b);
        ImageButton imageButton = this.i;
        RecyclerView recyclerView = null;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backIcon");
            imageButton = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.k.a(imageButton, R.id.tv_vl_filter_back);
        a();
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_FILTER_LIST);
        } else {
            recyclerView = recyclerView2;
        }
        recyclerView.addOnLayoutChangeListener(new d());
    }

    public static final boolean a(N n, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(n, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        n.dismiss();
        return true;
    }

    public final void a() {
        com.onetrust.otpublishers.headless.UI.UIProperty.j jVarC;
        FragmentActivity fragmentActivity = this.b;
        if (fragmentActivity == null || com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity) != null) {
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
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar = j;
            imageButton.setContentDescription((uVar == null || (jVarC = uVar.c()) == null) ? null : jVarC.b());
            ImageButton imageButton2 = this.i;
            if (imageButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backIcon");
                imageButton2 = null;
            }
            imageButton2.setAccessibilityDelegate(new c());
            FragmentActivity fragmentActivity2 = this.b;
            if (fragmentActivity2 == null || !com.onetrust.otpublishers.headless.accessibility.a.d(fragmentActivity2)) {
                return;
            }
            TextView textView2 = this.a;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filterTitle");
                textView2 = null;
            }
            CharSequence text = textView2.getText();
            com.onetrust.otpublishers.headless.UI.UIProperty.u uVar2 = j;
            com.onetrust.otpublishers.headless.accessibility.a.a((Context) fragmentActivity2, ((Object) text) + ". " + (uVar2 != null ? uVar2.n() : null));
        }
    }
}
