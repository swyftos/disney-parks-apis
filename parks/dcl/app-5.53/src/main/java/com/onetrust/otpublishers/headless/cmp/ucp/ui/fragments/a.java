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
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.inmobile.MMEConstants;
import com.onetrust.otpublishers.headless.Internal.Helper.n;
import com.onetrust.otpublishers.headless.Internal.d;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTConsentInteractionType;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.R$color;
import com.onetrust.otpublishers.headless.R$id;
import com.onetrust.otpublishers.headless.R$layout;
import com.onetrust.otpublishers.headless.R$string;
import com.onetrust.otpublishers.headless.R$style;
import com.onetrust.otpublishers.headless.cmp.f;
import com.onetrust.otpublishers.headless.cmp.ui.helper.l;
import com.onetrust.otpublishers.headless.cmp.ui.mobile.mobiledatautils.c;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.C;
import com.onetrust.otpublishers.headless.cmp.ui.uiproperty.x;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onetrust/otpublishers/headless/cmp/ucp/ui/fragments/a;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/View$OnClickListener;", "Lcom/onetrust/otpublishers/headless/UI/a;", "<init>", "()V", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a extends BottomSheetDialogFragment implements View.OnClickListener, com.onetrust.otpublishers.headless.UI.a {
    public static final /* synthetic */ int $r8$clinit = 0;
    public TextView a;
    public TextView b;
    public TextView c;
    public View d;
    public Button e;
    public RecyclerView f;
    public ImageView g;
    public TextView h;
    public BottomSheetDialog i;
    public Context j;
    public OTPublishersHeadlessSDK k;
    public x l;
    public l m;
    public n n;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final a aVar, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        aVar.i = (BottomSheetDialog) dialogInterface;
        if (aVar.m != null) {
            l.a(aVar.getActivity(), aVar.i);
        }
        BottomSheetDialog bottomSheetDialog = aVar.i;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.setCancelable(false);
        }
        BottomSheetDialog bottomSheetDialog2 = aVar.i;
        if (bottomSheetDialog2 != null) {
            bottomSheetDialog2.setCanceledOnTouchOutside(false);
        }
        AppCompatDialog appCompatDialog = aVar.i;
        if (appCompatDialog != null) {
            appCompatDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface2, int i, KeyEvent keyEvent) {
                    return a.a(this.f$0, dialogInterface2, i, keyEvent);
                }
            });
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int id = view.getId();
        if (id != R$id.btn_save_consent_preferences) {
            if (id == R$id.close_cp) {
                dismiss();
            }
        } else {
            OTPublishersHeadlessSDK oTPublishersHeadlessSDK = this.k;
            Intrinsics.checkNotNull(oTPublishersHeadlessSDK);
            oTPublishersHeadlessSDK.saveConsent(OTConsentInteractionType.UC_PC_CONFIRM);
            dismiss();
        }
    }

    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(configuration);
        if (this.m != null) {
            l.a(getActivity(), this.i);
        }
    }

    public final void onCreate(Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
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
        this.m = new l();
        c.a((BottomSheetDialogFragment) this, (Context) getActivity(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                a.a(this.f$0, dialogInterface);
            }
        });
        return dialogOnCreateDialog;
    }

    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        ArrayList<com.onetrust.otpublishers.headless.cmp.ui.datamodels.c> arrayList;
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        Context context = getContext();
        this.j = context;
        if (context == null) {
            return layoutInflater.inflate(R$layout.fragment_ot_uc_purposes, viewGroup, false);
        }
        int i = R$layout.fragment_ot_uc_purposes;
        View viewInflate = d.c(context) ? layoutInflater.cloneInContext(new ContextThemeWrapper(context, R$style.Theme_AppCompat_Light_NoActionBar)).inflate(i, viewGroup, false) : layoutInflater.inflate(i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "getOTView(...)");
        Button button = null;
        l.a(context, (OTConfiguration) null);
        a(viewInflate);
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
            this.l = f.a(context2);
            TextView textView = this.c;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_TITLE);
                textView = null;
            }
            x xVar = this.l;
            textView.setText(xVar != null ? xVar.c : null);
            TextView textView2 = this.c;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(OTUXParamsKeys.OT_UX_TITLE);
                textView2 = null;
            }
            textView2.setTextColor(-12303292);
            x xVar2 = this.l;
            C c = xVar2 != null ? xVar2.d : null;
            TextView textView3 = this.b;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainText");
                textView3 = null;
            }
            textView3.setVisibility((c == null || !String.valueOf(true).equalsIgnoreCase(c.d)) ? 8 : 0);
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
                l.b(context2, textView5, c != null ? c.e : null);
            }
            x xVar3 = this.l;
            C c2 = xVar3 != null ? xVar3.e : null;
            TextView textView6 = this.a;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mainInfoText");
                textView6 = null;
            }
            textView6.setVisibility((c2 == null || !String.valueOf(true).equalsIgnoreCase(c2.d)) ? 8 : 0);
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
                l.b(context2, textView8, c2 != null ? c2.e : null);
            }
            TextView textView9 = this.h;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("otPoweredByLogo");
                textView9 = null;
            }
            textView9.setVisibility(8);
            TextView textView10 = this.h;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("otPoweredByLogo");
                textView10 = null;
            }
            textView10.setText(requireContext().getString(R$string.ot_powered_by_one_trust));
            x xVar4 = this.l;
            if (xVar4 != null && (arrayList = xVar4.g) != null && arrayList.isEmpty()) {
                View view = this.d;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("headerDivider");
                    view = null;
                }
                view.setVisibility(8);
            }
            n nVar = this.n;
            com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.b bVar = nVar != null ? new com.onetrust.otpublishers.headless.cmp.ucp.ui.adapters.b(context2, this.l, this, nVar) : null;
            RecyclerView recyclerView = this.f;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            recyclerView.setAdapter(bVar);
            Button button3 = this.e;
            if (button3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveConsentPreferences");
                button3 = null;
            }
            button3.getBackground().setTint(getResources().getColor(R$color.colorPrimaryOT));
            Button button4 = this.e;
            if (button4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveConsentPreferences");
                button4 = null;
            }
            button4.setTextColor(getResources().getColor(R$color.whiteOT));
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

    public static final boolean a(a aVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        Intrinsics.checkNotNullParameter(keyEvent, MMEConstants.CUSTOM_INFO_LOG);
        if (i == 4 && keyEvent.getAction() == 1) {
            aVar.dismiss();
        }
        return true;
    }

    public final void a(View view) {
        RecyclerView recyclerViewFindViewById = view.findViewById(R$id.consent_preferences_list);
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
        View viewFindViewById = view.findViewById(R$id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.c = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.btn_save_consent_preferences);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.e = (Button) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.consent_preferences_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.b = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.consent_preferences_description);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.a = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.close_cp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.g = (ImageView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R$id.header_rv_divider);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.d = viewFindViewById6;
        ImageView imageView2 = this.g;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeConsentPref");
        } else {
            imageView = imageView2;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.onetrust.otpublishers.headless.cmp.ucp.ui.fragments.a$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                a.a(this.f$0, view2);
            }
        });
        View viewFindViewById7 = view.findViewById(R$id.view_powered_by_logo);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.h = (TextView) viewFindViewById7;
    }

    public static final void a(a aVar, View view) {
        Intrinsics.checkNotNullParameter(aVar, "this$0");
        aVar.dismiss();
    }

    @Override // com.onetrust.otpublishers.headless.UI.a
    public final void a(int i) {
        if (i == 1) {
            dismiss();
        }
    }
}
