package com.onetrust.otpublishers.headless.cmp.ui.tv.fragments;

import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.R;
import com.onetrust.otpublishers.headless.UI.TVUI.fragments.C0180h;
import com.onetrust.otpublishers.headless.UI.UIProperty.C0202c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/l;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Lcom/onetrust/otpublishers/headless/UI/TVUI/adapter/d$d;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ViewOnFocusChangeListenerC0235l extends BottomSheetDialogFragment implements com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.InterfaceC0023d, View.OnFocusChangeListener {
    public static final int h = R.dimen.ot_detail_dialog_width;
    public TextView a;
    public TextView b;
    public RecyclerView c;
    public LinearLayout d;
    public ImageButton e;
    public JSONObject f;
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a g;

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.InterfaceC0023d
    public final void a() {
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.InterfaceC0023d
    public final void a(int i) {
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.d.InterfaceC0023d
    public final void a(int i, boolean z, boolean z2) {
    }

    public final void b() {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.g;
        ImageButton imageButton = null;
        if (aVar != null) {
            Context contextRequireContext = requireContext();
            TextView textView = this.a;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCategoryName");
                textView = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.n.b(contextRequireContext, textView, aVar.e);
            if (com.onetrust.otpublishers.headless.Internal.Helper.I.b(requireContext())) {
                TextView textView2 = this.a;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCategoryName");
                    textView2 = null;
                }
                textView2.setTextAlignment(5);
            }
            TextView textView3 = this.a;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCategoryName");
                textView3 = null;
            }
            ViewCompat.setAccessibilityHeading(textView3, true);
            JSONObject jSONObject = this.f;
            if (jSONObject != null) {
                Context contextRequireContext2 = requireContext();
                TextView textView4 = this.b;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCategoryDesc");
                    textView4 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.n.b(contextRequireContext2, textView4, jSONObject.optString("groupName"));
                if (com.onetrust.otpublishers.headless.Internal.Helper.I.b(requireContext())) {
                    TextView textView5 = this.b;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvCategoryDesc");
                        textView5 = null;
                    }
                    textView5.setTextAlignment(5);
                }
                TextView textView6 = this.b;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCategoryDesc");
                    textView6 = null;
                }
                ViewCompat.setAccessibilityHeading(textView6, true);
            }
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar2 = this.g;
        if (aVar2 != null) {
            ImageButton imageButton2 = this.e;
            if (imageButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
                imageButton2 = null;
            }
            imageButton2.setVisibility(0);
            ImageButton imageButton3 = this.e;
            if (imageButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
                imageButton3 = null;
            }
            imageButton3.setContentDescription(aVar2.k.b0.b());
        }
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar3 = this.g;
        if (aVar3 != null) {
            String str = aVar3.k.A.c;
            String str2 = "#E8E8E8";
            String str3 = (str == null || str.length() == 0) ? "#E8E8E8" : aVar3.k.A.c;
            com.onetrust.otpublishers.headless.UI.UIProperty.C c = aVar3.k.z;
            Intrinsics.checkNotNullExpressionValue(c, "getSummaryTitleTextProperty(...)");
            com.onetrust.otpublishers.headless.UI.UIProperty.C c2 = aVar3.k.H;
            Intrinsics.checkNotNullExpressionValue(c2, "getPurposeTitleTextProperty(...)");
            String str4 = c.a.b;
            if (str4 != null) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(str4)) {
                    str4 = null;
                }
                if (str4 != null) {
                    TextView textView7 = this.a;
                    if (textView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvCategoryName");
                        textView7 = null;
                    }
                    textView7.setTextSize(Float.parseFloat(str4));
                }
            }
            String str5 = c2.a.b;
            if (str5 != null) {
                if (com.onetrust.otpublishers.headless.Internal.d.d(str5)) {
                    str5 = null;
                }
                if (str5 != null) {
                    TextView textView8 = this.b;
                    if (textView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvCategoryDesc");
                        textView8 = null;
                    }
                    textView8.setTextSize(Float.parseFloat(str5));
                }
            }
            String str6 = c.c;
            if (com.onetrust.otpublishers.headless.Internal.d.d(str6)) {
                str6 = null;
            }
            if (str6 == null) {
                str6 = str3;
            }
            TextView textView9 = this.a;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCategoryName");
                textView9 = null;
            }
            textView9.setTextColor(Color.parseColor(str6));
            String str7 = c2.c;
            if (com.onetrust.otpublishers.headless.Internal.d.d(str7)) {
                str7 = null;
            }
            if (str7 != null) {
                str3 = str7;
            }
            TextView textView10 = this.b;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCategoryDesc");
                textView10 = null;
            }
            textView10.setTextColor(Color.parseColor(str3));
            LinearLayout linearLayout = this.d;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("grpDetailLyt");
                linearLayout = null;
            }
            linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, aVar3.k.a));
            String str8 = aVar3.k.A.c;
            if (str8 != null && str8.length() != 0) {
                str2 = aVar3.k.A.c;
            }
            C0202c c0202c = aVar3.k.N;
            ImageButton imageButton4 = this.e;
            if (imageButton4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
                imageButton4 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.i.a(false, c0202c, (ImageView) imageButton4, str2);
        }
        ImageButton imageButton5 = this.e;
        if (imageButton5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
        } else {
            imageButton = imageButton5;
        }
        imageButton.setNextFocusDownId(R.id.tv_category_desc);
        d();
    }

    public final void c() {
        ImageButton imageButton = this.e;
        ImageButton imageButton2 = null;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
            imageButton = null;
        }
        imageButton.setOnFocusChangeListener(this);
        ImageButton imageButton3 = this.e;
        if (imageButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
        } else {
            imageButton2 = imageButton3;
        }
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.l$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewOnFocusChangeListenerC0235l.a(this.f$0, view);
            }
        });
    }

    public final void d() {
        JSONObject jSONObject = this.f;
        if (jSONObject == null || !jSONObject.has("iabIllustrations")) {
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("iabIllustrations");
            if (com.onetrust.otpublishers.headless.Internal.a.a(jSONArray)) {
                jSONArray = null;
            }
            if (jSONArray != null) {
                a(jSONArray);
                Unit unit = Unit.INSTANCE;
            }
        } catch (JSONException e) {
            OTLogger.c("TVIllustration", "Error parsing iab illustrations: " + e.getMessage());
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setStyle(0, R.style.OTRightSlideSheetStyle);
    }

    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.l$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                ViewOnFocusChangeListenerC0235l.a(this.f$0, dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.l$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return ViewOnFocusChangeListenerC0235l.a(this.f$0, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = getContext();
        if (context != null) {
            int i = R.layout.ot_pc_illustration_detail_tv;
            viewInflate = com.onetrust.otpublishers.headless.Internal.d.i(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R.style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
            if (viewInflate == null) {
                viewInflate = layoutInflater.inflate(R.layout.ot_pc_illustration_detail_tv, viewGroup, false);
            }
        } else {
            viewInflate = layoutInflater.inflate(R.layout.ot_pc_illustration_detail_tv, viewGroup, false);
        }
        Intrinsics.checkNotNull(viewInflate);
        View viewFindViewById = viewInflate.findViewById(R.id.tv_category_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.subgroup_list_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.b = (TextView) viewFindViewById2;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.tv_subgroup_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.c = recyclerViewFindViewById;
        View viewFindViewById3 = viewInflate.findViewById(R.id.tv_grp_detail_lyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.d = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.tv_illustration_sub_grp_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.e = (ImageButton) viewFindViewById4;
        RecyclerView recyclerView = this.c;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpList");
            recyclerView = null;
        }
        recyclerView.setHasFixedSize(true);
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpList");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
        c();
        b();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar;
        Intrinsics.checkNotNullParameter(view, "v");
        if (view.getId() != R.id.tv_illustration_sub_grp_back || (aVar = this.g) == null) {
            return;
        }
        String str = aVar.k.A.c;
        String str2 = (str == null || str.length() == 0) ? "#E8E8E8" : aVar.k.A.c;
        C0202c c0202c = aVar.k.N;
        ImageButton imageButton = this.e;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
            imageButton = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.i.a(z, c0202c, imageButton, str2);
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
        attributes.width = getResources().getDimensionPixelSize(h);
        attributes.height = -1;
        window.setAttributes(attributes);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(window);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.g;
        if (aVar != null) {
            String str = aVar.k.a;
            window.getDecorView().setBackgroundColor(Color.parseColor(str != null ? com.onetrust.otpublishers.headless.UI.Helper.i.b(str) : null));
        }
    }

    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        com.onetrust.otpublishers.headless.UI.Helper.i.a(view, getContext());
        ImageButton imageButton = this.e;
        TextView textView = null;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
            imageButton = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.k.a(imageButton, R.id.tv_illustration_sub_grp_back);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
        AccessibilityManager accessibilityManager = (AccessibilityManager) C0180h.a(contextRequireContext, "context", "accessibility", "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager != null && ((UiModeManager) C0180h.a(contextRequireContext, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
            TextView textView2 = this.b;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCategoryDesc");
                textView2 = null;
            }
            textView2.setFocusable(true);
            TextView textView3 = this.b;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCategoryDesc");
            } else {
                textView = textView3;
            }
            textView.setFocusableInTouchMode(true);
        }
    }

    public static final void a(ViewOnFocusChangeListenerC0235l viewOnFocusChangeListenerC0235l, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(viewOnFocusChangeListenerC0235l, "this$0");
        Intrinsics.checkNotNull(dialogInterface);
        viewOnFocusChangeListenerC0235l.getClass();
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.a((Context) viewOnFocusChangeListenerC0235l.getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.n.a(viewOnFocusChangeListenerC0235l.requireActivity(), bottomSheetDialog);
        }
        bottomSheetDialog.setCancelable(false);
        bottomSheetDialog.setCanceledOnTouchOutside(false);
    }

    public static final boolean a(ViewOnFocusChangeListenerC0235l viewOnFocusChangeListenerC0235l, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(viewOnFocusChangeListenerC0235l, "this$0");
        Intrinsics.checkNotNull(keyEvent);
        viewOnFocusChangeListenerC0235l.getClass();
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        viewOnFocusChangeListenerC0235l.dismiss();
        return true;
    }

    public static final void a(ViewOnFocusChangeListenerC0235l viewOnFocusChangeListenerC0235l, View view) {
        Intrinsics.checkNotNullParameter(viewOnFocusChangeListenerC0235l, "this$0");
        viewOnFocusChangeListenerC0235l.dismiss();
    }

    public final void a(JSONArray jSONArray) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.g;
        if (aVar != null) {
            String str = aVar.k.A.c;
            TextView textView = this.b;
            RecyclerView recyclerView = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCategoryDesc");
                textView = null;
            }
            textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.a(-7829368, str));
            Context contextRequireContext = requireContext();
            if (str == null) {
                str = "#E8E8E8";
            }
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.b bVar = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.b(contextRequireContext, str, jSONArray);
            RecyclerView recyclerView2 = this.c;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subGrpList");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.setAdapter(bVar);
        }
    }
}
