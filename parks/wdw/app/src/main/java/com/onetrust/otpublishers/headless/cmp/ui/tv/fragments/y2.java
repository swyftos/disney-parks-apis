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
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/y2;", "Lcom/google/android/material/bottomsheet/b;", "Lcom/onetrust/otpublishers/headless/UI/TVUI/adapter/l$d;", "Landroid/view/View$OnFocusChangeListener;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOTCMPTVIllustrationsDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OTCMPTVIllustrationsDetailFragment.kt\ncom/onetrust/otpublishers/headless/cmp/ui/tv/fragments/OTCMPTVIllustrationsDetailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,378:1\n1#2:379\n*E\n"})
public final class y2 extends com.google.android.material.bottomsheet.b implements com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.d, View.OnFocusChangeListener {
    public static final int h = mi0.b.ot_detail_dialog_width;
    public TextView a;
    public TextView b;
    public RecyclerView c;
    public LinearLayout d;
    public ImageButton e;

    @Nullable
    public JSONObject f;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ui.datamodels.a g;

    public static final void h0(y2 y2Var, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(y2Var, "this$0");
        Intrinsics.checkNotNull(dialogInterface);
        y2Var.getClass();
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        com.google.android.material.bottomsheet.a aVar = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (com.onetrust.otpublishers.headless.UI.mobiledatautils.d.j(y2Var.getActivity(), "OT_PConCreateDialog")) {
            com.onetrust.otpublishers.headless.UI.Helper.m.u(y2Var.requireActivity(), aVar);
        }
        aVar.setCancelable(false);
        aVar.setCanceledOnTouchOutside(false);
    }

    public static final void j0(y2 y2Var, View view) {
        Intrinsics.checkNotNullParameter(y2Var, "this$0");
        y2Var.dismiss();
    }

    public static final boolean l0(y2 y2Var, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(y2Var, "this$0");
        Intrinsics.checkNotNull(keyEvent);
        y2Var.getClass();
        if (i != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        y2Var.dismiss();
        return true;
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.d
    public final void a() {
    }

    public final void k0(JSONArray jSONArray) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.g;
        if (aVar != null) {
            String str = aVar.k.A.c;
            TextView textView = this.b;
            RecyclerView recyclerView = null;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCategoryDesc");
                textView = null;
            }
            textView.setTextColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, str));
            Context contextRequireContext = requireContext();
            if (str == null) {
                str = "#E8E8E8";
            }
            com.onetrust.otpublishers.headless.UI.TVUI.adapter.d dVar = new com.onetrust.otpublishers.headless.UI.TVUI.adapter.d(contextRequireContext, str, jSONArray);
            RecyclerView recyclerView2 = this.c;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subGrpList");
            } else {
                recyclerView = recyclerView2;
            }
            recyclerView.setAdapter(dVar);
        }
    }

    public final void m0() {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.g;
        ImageButton imageButton = null;
        if (aVar != null) {
            Context contextRequireContext = requireContext();
            TextView textView = this.a;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCategoryName");
                textView = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext, textView, aVar.e);
            TextView textView2 = this.a;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCategoryName");
                textView2 = null;
            }
            androidx.core.view.r0.o0(textView2, true);
            JSONObject jSONObject = this.f;
            if (jSONObject != null) {
                Context contextRequireContext2 = requireContext();
                TextView textView3 = this.b;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCategoryDesc");
                    textView3 = null;
                }
                com.onetrust.otpublishers.headless.UI.Helper.m.z(contextRequireContext2, textView3, jSONObject.optString("groupName"));
                TextView textView4 = this.b;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvCategoryDesc");
                    textView4 = null;
                }
                androidx.core.view.r0.o0(textView4, true);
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
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = aVar3.k.z;
            Intrinsics.checkNotNullExpressionValue(cVar, "getSummaryTitleTextProperty(...)");
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = aVar3.k.H;
            Intrinsics.checkNotNullExpressionValue(cVar2, "getPurposeTitleTextProperty(...)");
            String str4 = cVar.a.b;
            if (str4 != null) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(str4)) {
                    str4 = null;
                }
                if (str4 != null) {
                    TextView textView5 = this.a;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvCategoryName");
                        textView5 = null;
                    }
                    textView5.setTextSize(Float.parseFloat(str4));
                }
            }
            String str5 = cVar2.a.b;
            if (str5 != null) {
                if (com.onetrust.otpublishers.headless.Internal.d.v(str5)) {
                    str5 = null;
                }
                if (str5 != null) {
                    TextView textView6 = this.b;
                    if (textView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvCategoryDesc");
                        textView6 = null;
                    }
                    textView6.setTextSize(Float.parseFloat(str5));
                }
            }
            String str6 = cVar.c;
            if (com.onetrust.otpublishers.headless.Internal.d.v(str6)) {
                str6 = null;
            }
            if (str6 == null) {
                str6 = str3;
            }
            TextView textView7 = this.a;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCategoryName");
                textView7 = null;
            }
            textView7.setTextColor(Color.parseColor(str6));
            String str7 = cVar2.c;
            if (com.onetrust.otpublishers.headless.Internal.d.v(str7)) {
                str7 = null;
            }
            if (str7 != null) {
                str3 = str7;
            }
            TextView textView8 = this.b;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCategoryDesc");
                textView8 = null;
            }
            textView8.setTextColor(Color.parseColor(str3));
            LinearLayout linearLayout = this.d;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("grpDetailLyt");
                linearLayout = null;
            }
            linearLayout.setBackgroundColor(com.onetrust.otpublishers.headless.cmp.ui.b.b(-7829368, aVar3.k.a));
            String str8 = aVar3.k.A.c;
            if (str8 != null && str8.length() != 0) {
                str2 = aVar3.k.A.c;
            }
            com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = aVar3.k.N;
            ImageButton imageButton4 = this.e;
            if (imageButton4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
                imageButton4 = null;
            }
            com.onetrust.otpublishers.headless.UI.Helper.j.k(false, hVar, imageButton4, str2);
        }
        ImageButton imageButton5 = this.e;
        if (imageButton5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
        } else {
            imageButton = imageButton5;
        }
        imageButton.setNextFocusDownId(mi0.d.tv_category_desc);
        p0();
    }

    public final void o0() {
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
        imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.w2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                y2.j0(this.a, view);
            }
        });
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setStyle(0, mi0.g.OTRightSlideSheetStyle);
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.u2
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                y2.h0(this.a, dialogInterface);
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ui.tv.fragments.v2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return y2.l0(this.a, dialogInterface, i, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002c  */
    @NotNull
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = getContext();
        if (context != null) {
            int i = mi0.e.ot_pc_illustration_detail_tv;
            viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
            if (viewInflate == null) {
                viewInflate = layoutInflater.inflate(mi0.e.ot_pc_illustration_detail_tv, viewGroup, false);
            }
        } else {
            viewInflate = layoutInflater.inflate(mi0.e.ot_pc_illustration_detail_tv, viewGroup, false);
        }
        Intrinsics.checkNotNull(viewInflate);
        View viewFindViewById = viewInflate.findViewById(mi0.d.tv_category_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(mi0.d.subgroup_list_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.b = (TextView) viewFindViewById2;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(mi0.d.tv_subgroup_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        this.c = recyclerViewFindViewById;
        View viewFindViewById3 = viewInflate.findViewById(mi0.d.tv_grp_detail_lyt);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.d = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(mi0.d.tv_illustration_sub_grp_back);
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
        o0();
        m0();
        return viewInflate;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(@NotNull View view, boolean z) {
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar;
        Intrinsics.checkNotNullParameter(view, "v");
        if (view.getId() != mi0.d.tv_illustration_sub_grp_back || (aVar = this.g) == null) {
            return;
        }
        String str = aVar.k.A.c;
        String str2 = (str == null || str.length() == 0) ? "#E8E8E8" : aVar.k.A.c;
        com.onetrust.otpublishers.headless.UI.UIProperty.h hVar = aVar.k.N;
        ImageButton imageButton = this.e;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subGrpBack");
            imageButton = null;
        }
        com.onetrust.otpublishers.headless.UI.Helper.j.k(z, hVar, imageButton, str2);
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
        attributes.width = getResources().getDimensionPixelSize(h);
        attributes.height = -1;
        window.setAttributes(attributes);
        window.setWindowAnimations(mi0.g.OTRightDialogAnimation);
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.a aVar = this.g;
        if (aVar != null) {
            String str = aVar.k.a;
            window.getDecorView().setBackgroundColor(Color.parseColor(str != null ? com.onetrust.otpublishers.headless.UI.Helper.j.l(str) : null));
        }
    }

    public final void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, bundle);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
        Intrinsics.checkNotNullParameter(contextRequireContext, "context");
        Object systemService = contextRequireContext.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        TextView textView = null;
        if (!accessibilityManager.isEnabled()) {
            accessibilityManager = null;
        }
        if (accessibilityManager != null && ((UiModeManager) com.onetrust.otpublishers.headless.UI.TVUI.fragments.t2.a(contextRequireContext, "context", "uimode", "null cannot be cast to non-null type android.app.UiModeManager")).getCurrentModeType() == 4 && StringsKt.equals(Build.MANUFACTURER, "Amazon", true)) {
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

    public final void p0() {
        JSONObject jSONObject = this.f;
        if (jSONObject == null || !jSONObject.has("iabIllustrations")) {
            return;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("iabIllustrations");
            if (com.onetrust.otpublishers.headless.Internal.a.c(jSONArray)) {
                jSONArray = null;
            }
            if (jSONArray != null) {
                k0(jSONArray);
                Unit unit = Unit.INSTANCE;
            }
        } catch (JSONException e) {
            OTLogger.g("TVIllustration", "Error parsing iab illustrations: " + e.getMessage());
        }
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.d
    public final void a(int i) {
    }

    @Override // com.onetrust.otpublishers.headless.UI.TVUI.adapter.l.d
    public final void a(int i, boolean z, boolean z2) {
    }
}
