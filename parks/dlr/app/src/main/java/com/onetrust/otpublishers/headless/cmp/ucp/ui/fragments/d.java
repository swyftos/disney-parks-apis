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
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.onetrust.otpublishers.headless.Internal.Helper.p;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.UI.Helper.m;
import com.onetrust.otpublishers.headless.UI.UIProperty.c0;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ucp/ui/fragments/d;", "Lcom/google/android/material/bottomsheet/b;", "Landroid/view/View$OnClickListener;", "Lcom/onetrust/otpublishers/headless/UI/a;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d extends com.google.android.material.bottomsheet.b implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a {
    public static final /* synthetic */ int o = 0;
    public TextView a;
    public TextView b;
    public TextView c;
    public View d;
    public Button e;
    public RecyclerView f;
    public ImageView g;
    public TextView h;

    @Nullable
    public com.google.android.material.bottomsheet.a i;

    @Nullable
    public Context j;

    @Nullable
    public OTPublishersHeadlessSDK k;

    @Nullable
    public c0 l;

    @Nullable
    public m m;

    @Nullable
    public p n;

    public static final void S(final d dVar, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        dVar.i = (com.google.android.material.bottomsheet.a) dialogInterface;
        if (dVar.m != null) {
            m.u(dVar.getActivity(), dVar.i);
        }
        com.google.android.material.bottomsheet.a aVar = dVar.i;
        if (aVar != null) {
            aVar.setCancelable(false);
        }
        com.google.android.material.bottomsheet.a aVar2 = dVar.i;
        if (aVar2 != null) {
            aVar2.setCanceledOnTouchOutside(false);
        }
        com.google.android.material.bottomsheet.a aVar3 = dVar.i;
        if (aVar3 != null) {
            aVar3.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.c
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                    return d.U(this.a, dialogInterface2, i, keyEvent);
                }
            });
        }
    }

    public static final void T(d dVar, View view) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        dVar.dismiss();
    }

    public static final boolean U(d dVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(dVar, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (i == 4 && keyEvent.getAction() == 1) {
            dVar.dismiss();
        }
        return true;
    }

    public final void R(View view) {
        RecyclerView recyclerViewFindViewById = view.findViewById(tg0.d.S0);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.f = recyclerView;
        ImageView imageView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setHasFixedSize(true);
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity()));
        View viewFindViewById = view.findViewById(tg0.d.H5);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.c = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(tg0.d.A0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.e = (Button) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(tg0.d.W0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.b = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(tg0.d.R0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.a = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(tg0.d.N0);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.g = (ImageView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(tg0.d.h2);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.d = viewFindViewById6;
        ImageView imageView2 = this.g;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeConsentPref");
        } else {
            imageView = imageView2;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                d.T(this.a, view2);
            }
        });
        View viewFindViewById7 = view.findViewById(tg0.d.U7);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.h = (TextView) viewFindViewById7;
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 1) {
            dismiss();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id != tg0.d.A0) {
            if (id == tg0.d.N0) {
                dismiss();
            }
        } else {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.k;
            Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
            oTPublishersHeadlessSDK.saveConsent(OTConsentInteractionType.UC_PC_CONFIRM);
            dismiss();
        }
    }

    public final void onConfigurationChanged(@NotNull Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        if (this.m != null) {
            m.u(getActivity(), this.i);
        }
    }

    public final void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.l*/.onCreate(bundle);
        setRetainInstance(true);
        Context context = this.j;
        if (context != null && this.k == null) {
            this.k = new OTPublishersHeadlessSDK(context);
        }
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.k;
        if (oTPublishersHeadlessSDK != null) {
            Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
            this.n = oTPublishersHeadlessSDK.getUcpHandler();
        }
        this.m = new m();
        com.onetrust.otpublishers.headless.UI.mobiledatautils.d.e(this, getActivity(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
    }

    @NotNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.b
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                d.S(this.a, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ArrayList<com.onetrust.otpublishers.headless.UI.DataModels.c> arrayList;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = getContext();
        this.j = context;
        if (context == null) {
            return layoutInflater.inflate(tg0.e.h, viewGroup, false);
        }
        int i = tg0.e.h;
        View viewInflate = com.onetrust.otpublishers.headless.Internal.d.E(context) ? layoutInflater.cloneInContext(new androidx.appcompat.view.d(context, tg0.g.d)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        Button button = null;
        m.a(context, null);
        R(viewInflate);
        Button button2 = this.e;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveConsentPreferences");
            button2 = null;
        }
        button2.setOnClickListener(this);
        ImageView imageView = this.g;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeConsentPref");
            imageView = null;
        }
        imageView.setOnClickListener(this);
        Context context2 = this.j;
        if (context2 != null) {
            Intrinsics.checkNotNullParameter(context2, "context");
            this.l = com.onetrust.otpublishers.headless.cmp.e.c(context2);
            TextView textView = this.c;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("title");
                textView = null;
            }
            c0 c0Var = this.l;
            textView.setText(c0Var != null ? c0Var.c : null);
            TextView textView2 = this.c;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("title");
                textView2 = null;
            }
            textView2.setTextColor(-12303292);
            c0 c0Var2 = this.l;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar = c0Var2 != null ? c0Var2.e : null;
            TextView textView3 = this.b;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainText");
                textView3 = null;
            }
            textView3.setVisibility((cVar == null || !String.valueOf(true).equalsIgnoreCase(cVar.d)) ? 8 : 0);
            TextView textView4 = this.b;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainText");
                textView4 = null;
            }
            textView4.setTextColor(-12303292);
            if (this.m != null) {
                TextView textView5 = this.b;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mainText");
                    textView5 = null;
                }
                m.z(context2, textView5, cVar != null ? cVar.e : null);
            }
            c0 c0Var3 = this.l;
            com.onetrust.otpublishers.headless.UI.UIProperty.c cVar2 = c0Var3 != null ? c0Var3.f : null;
            TextView textView6 = this.a;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainInfoText");
                textView6 = null;
            }
            textView6.setVisibility((cVar2 == null || !String.valueOf(true).equalsIgnoreCase(cVar2.d)) ? 8 : 0);
            TextView textView7 = this.a;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainInfoText");
                textView7 = null;
            }
            textView7.setTextColor(-12303292);
            if (this.m != null) {
                TextView textView8 = this.a;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mainInfoText");
                    textView8 = null;
                }
                m.z(context2, textView8, cVar2 != null ? cVar2.e : null);
            }
            TextView textView9 = this.h;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("otPoweredByLogo");
                textView9 = null;
            }
            c0 c0Var4 = this.l;
            textView9.setVisibility((c0Var4 == null || !c0Var4.d) ? 8 : 0);
            TextView textView10 = this.h;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("otPoweredByLogo");
                textView10 = null;
            }
            textView10.setText(requireContext().getString(tg0.f.d));
            c0 c0Var5 = this.l;
            if (c0Var5 != null && (arrayList = c0Var5.h) != null && arrayList.isEmpty()) {
                View view = this.d;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerDivider");
                    view = null;
                }
                view.setVisibility(8);
            }
            p pVar = this.n;
            com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.d dVar = pVar != null ? new com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.d(context2, this.l, this, pVar) : null;
            RecyclerView recyclerView = this.f;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            recyclerView.setAdapter(dVar);
            Button button3 = this.e;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveConsentPreferences");
                button3 = null;
            }
            button3.getBackground().setTint(getResources().getColor(tg0.a.b));
            Button button4 = this.e;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveConsentPreferences");
                button4 = null;
            }
            button4.setTextColor(getResources().getColor(tg0.a.f));
            Button button5 = this.e;
            if (button5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveConsentPreferences");
            } else {
                button = button5;
            }
            button.setText("Save My Choices");
        }
        return viewInflate;
    }
}
