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
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.inmobile.MMEConstants;
import com.onetrust.otpublishers.headless.Internal.Helper.n;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.c;
import com.onetrust.otpublishers.headless.cmp.ui.datamodels.d;
import com.onetrust.otpublishers.headless.cmp.ui.helper.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ucp/ui/fragments/b;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b extends BottomSheetDialogFragment {
    public static final /* synthetic */ int $r8$clinit = 0;
    public TextView a;
    public TextView b;
    public TextView c;
    public TextView d;
    public RecyclerView e;
    public ImageView f;
    public BottomSheetDialog g;
    public c h;
    public OTPublishersHeadlessSDK i;
    public String j;
    public String k;
    public l m;
    public int n;
    public n o;
    public boolean p;
    public final com.onetrust.otpublishers.headless.Internal.Event.a l = new com.onetrust.otpublishers.headless.Internal.Event.a();
    public ArrayList q = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final b bVar, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        bVar.g = (BottomSheetDialog) dialogInterface;
        if (bVar.m != null) {
            l.a(bVar.getActivity(), bVar.g);
        }
        BottomSheetDialog bottomSheetDialog = bVar.g;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.setCancelable(false);
        }
        BottomSheetDialog bottomSheetDialog2 = bVar.g;
        if (bottomSheetDialog2 != null) {
            bottomSheetDialog2.setCanceledOnTouchOutside(false);
        }
        AppCompatDialog appCompatDialog = bVar.g;
        if (appCompatDialog != null) {
            appCompatDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.b$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                    return b.a(this.f$0, dialogInterface2, i, keyEvent);
                }
            });
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        if (this.m != null) {
            l.a(getActivity(), this.g);
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        setRetainInstance(true);
        Context context = getContext();
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        if (applicationContext != null && this.i == null) {
            this.i = new OTPublishersHeadlessSDK(applicationContext);
        }
        this.m = new l();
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
        com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.b$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                b.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        c cVar;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar;
        ArrayList<d> arrayList;
        ArrayList arrayList2;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar2;
        String str;
        n nVar;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar3;
        com.onetrust.otpublishers.headless.cmp.ui.datamodels.b bVar4;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = getContext();
        if (context == null) {
            return layoutInflater.inflate(R$layout.fragment_ot_uc_purposes_options, viewGroup, false);
        }
        int i = R$layout.fragment_ot_uc_purposes_options;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.c(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        View viewFindViewById = viewInflate.findViewById(R$id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.selected_item_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.b = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.selected_item_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.c = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.list_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.d = (TextView) viewFindViewById4;
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R$id.consent_preferences_selection_list);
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
        View viewFindViewById5 = viewInflate.findViewById(R$id.back_cp);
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
                l.b(context2, textView, this.j);
            }
            if (this.m != null) {
                TextView textView2 = this.c;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("description");
                    textView2 = null;
                }
                l.b(context2, textView2, this.k);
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
            textView3.setText((arrayList4 == null || (bVar4 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.b) arrayList4.get(this.n)) == null) ? null : bVar4.b);
            TextView textView4 = this.a;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_TITLE);
                textView4 = null;
            }
            ArrayList arrayList5 = this.q;
            textView4.setText((arrayList5 == null || (bVar3 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.b) arrayList5.get(this.n)) == null) ? null : bVar3.b);
            ArrayList arrayList6 = this.q;
            if (arrayList6 == null || (bVar = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.b) arrayList6.get(this.n)) == null || (arrayList = bVar.f) == null || (arrayList2 = this.q) == null || (bVar2 = (com.onetrust.otpublishers.headless.cmp.ui.datamodels.b) arrayList2.get(this.n)) == null || (str = bVar2.d) == null || (nVar = this.o) == null) {
                cVar = null;
            } else {
                Intrinsics.checkNotNull(str);
                cVar = new c(arrayList, str, nVar, this.p);
            }
            this.h = cVar;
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
        super/*androidx.fragment.app.DialogFragment*/.onDestroyView();
    }

    public static final boolean a(b bVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (i == 4 && keyEvent.getAction() == 1) {
            bVar.l.a(new com.onetrust.otpublishers.headless.Internal.Event.b(6));
            bVar.dismiss();
        }
        return true;
    }

    public final void a() {
        ImageView imageView = this.f;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("back");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.b$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                b.a(this.f$0, view);
            }
        });
    }

    public static final void a(b bVar, View view) {
        Intrinsics.checkNotNullParameter(bVar, "this$0");
        bVar.dismiss();
    }
}
