package com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.p;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import com.onetrust.otpublishers.headless.UI.Helper.m;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ucp/ui/fragments/h;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = 48)
public final class h extends com.google.android.material.bottomsheet.b {
    public static final /* synthetic */ int r = 0;
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public RecyclerView e;
    public ImageView f;

    @Nullable
    public com.google.android.material.bottomsheet.a g;

    @Nullable
    public com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.g h;

    @Nullable
    public OTPublishersHeadlessSDK i;

    @Nullable
    public String j;

    @Nullable
    public String k;

    @Nullable
    public m m;
    public int n;

    @Nullable
    public p o;
    public boolean p;

    @NotNull
    public final com.onetrust.otpublishers.headless.Internal.Event.a l = new com.onetrust.otpublishers.headless.Internal.Event.a();

    @Nullable
    public ArrayList q = new ArrayList();

    public static final void h0(final h hVar, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(hVar, "this$0");
        hVar.g = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (hVar.m != null) {
            m.u(hVar.getActivity(), hVar.g);
        }
        com.google.android.material.bottomsheet.a aVar = hVar.g;
        if (aVar != null) {
            aVar.setCancelable(false);
        }
        com.google.android.material.bottomsheet.a aVar2 = hVar.g;
        if (aVar2 != null) {
            aVar2.setCanceledOnTouchOutside(false);
        }
        com.google.android.material.bottomsheet.a aVar3 = hVar.g;
        if (aVar3 != null) {
            aVar3.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.g
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                    return h.k0(this.a, dialogInterface2, i, keyEvent);
                }
            });
        }
    }

    public static final void j0(h hVar, View view) {
        Intrinsics.checkNotNullParameter(hVar, "this$0");
        hVar.dismiss();
    }

    public static final boolean k0(h hVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(hVar, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (i == 4 && keyEvent.getAction() == 1) {
            hVar.l.a(new com.onetrust.otpublishers.headless.Internal.Event.b(6));
            hVar.dismiss();
        }
        return true;
    }

    public final void a() {
        ImageView imageView = this.f;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("back");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.j0(this.a, view);
            }
        });
    }

    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        if (this.m != null) {
            m.u(getActivity(), this.g);
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        Context context = getContext();
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        if (applicationContext != null && this.i == null) {
            this.i = new OTPublishersHeadlessSDK(applicationContext);
        }
        this.m = new m();
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.getParcelableArrayList("CUSTOM_PREF_ARRAY") != null) {
                this.q = arguments.getParcelableArrayList("CUSTOM_PREF_ARRAY");
            }
            this.j = arguments.getString("ITEM_LABEL");
            this.k = arguments.getString("ITEM_DESC");
            this.n = arguments.getInt("ITEM_POSITION");
            this.p = arguments.getBoolean("PURPOSE_TOGGLE_STATE");
        }
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.f
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                h.h0(this.a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.g gVar;
        com.onetrust.otpublishers.headless.UI.DataModels.b bVar;
        ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.d> arrayList;
        ArrayList arrayList2;
        com.onetrust.otpublishers.headless.UI.DataModels.b bVar2;
        String str;
        p pVar;
        com.onetrust.otpublishers.headless.UI.DataModels.b bVar3;
        com.onetrust.otpublishers.headless.UI.DataModels.b bVar4;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = getContext();
        if (context == null) {
            return layoutInflater.inflate(mi0.e.fragment_ot_uc_purposes_options, viewGroup, false);
        }
        int i = mi0.e.fragment_ot_uc_purposes_options;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, mi0.g.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        View viewFindViewById = viewInflate.findViewById(mi0.d.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(mi0.d.selected_item_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.b = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(mi0.d.selected_item_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.c = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(mi0.d.list_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.d = (TextView) viewFindViewById4;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(mi0.d.consent_preferences_selection_list);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.e = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setHasFixedSize(true);
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new LinearLayoutManager(getActivity()));
        View viewFindViewById5 = viewInflate.findViewById(mi0.d.back_cp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.f = (ImageView) viewFindViewById5;
        a();
        Context context2 = getContext();
        if (context2 != null) {
            if (this.m != null) {
                TextView textView = this.b;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("name");
                    textView = null;
                }
                m.z(context2, textView, this.j);
            }
            if (this.m != null) {
                TextView textView2 = this.c;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_DESCRIPTION);
                    textView2 = null;
                }
                m.z(context2, textView2, this.k);
            }
        }
        ArrayList arrayList3 = this.q;
        if (arrayList3 != null && (!arrayList3.isEmpty())) {
            TextView textView3 = this.d;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listTitle");
                textView3 = null;
            }
            ArrayList arrayList4 = this.q;
            textView3.setText((arrayList4 == null || (bVar4 = (com.onetrust.otpublishers.headless.UI.DataModels.b) arrayList4.get(this.n)) == null) ? null : bVar4.b);
            TextView textView4 = this.a;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_TITLE);
                textView4 = null;
            }
            ArrayList arrayList5 = this.q;
            textView4.setText((arrayList5 == null || (bVar3 = (com.onetrust.otpublishers.headless.UI.DataModels.b) arrayList5.get(this.n)) == null) ? null : bVar3.b);
            ArrayList arrayList6 = this.q;
            if (arrayList6 == null || (bVar = (com.onetrust.otpublishers.headless.UI.DataModels.b) arrayList6.get(this.n)) == null || (arrayList = bVar.f) == null || (arrayList2 = this.q) == null || (bVar2 = (com.onetrust.otpublishers.headless.UI.DataModels.b) arrayList2.get(this.n)) == null || (str = bVar2.d) == null || (pVar = this.o) == null) {
                gVar = null;
            } else {
                Intrinsics.checkNotNull(str);
                gVar = new com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.g(arrayList, str, pVar, this.p);
            }
            this.h = gVar;
        }
        RecyclerView recyclerView4 = this.e;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView2 = recyclerView4;
        }
        recyclerView2.setAdapter(this.h);
        return viewInflate;
    }

    public final void onDestroyView() {
        super/*androidx.fragment.app.l*/.onDestroyView();
    }
}
