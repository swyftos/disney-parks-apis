package com.disney.wdpro.qr_core.display.ui;

import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.disney.wdpro.qr_core.ui.DisclaimerTexts;
import com.disney.wdpro.qr_core.ui.ExpandableTextViewIcons;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/disney/wdpro/qr_core/display/ui/d;", "Lcom/google/android/material/bottomsheet/b;", "<init>", "()V", "", "q0", "p0", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onResume", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "onDetach", "", "getTheme", "()I", "Lcom/disney/wdpro/qr_core/display/ui/d$b;", "dialogListener", "Lcom/disney/wdpro/qr_core/display/ui/d$b;", "Landroid/net/Uri;", "avatarUri", "Landroid/net/Uri;", "Lr50/b;", "binding", "Lr50/b;", "Companion", "b", "a", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class d extends com.google.android.material.bottomsheet.b {

    @NotNull
    private static final String AVATAR_URI = "AVATAR_URI";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private Uri avatarUri;
    private r50.b binding;

    @Nullable
    private b dialogListener;

    /* JADX INFO: renamed from: com.disney.wdpro.qr_core.display.ui.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/qr_core/display/ui/d$a;", "", "<init>", "()V", "Landroid/net/Uri;", "avatarUri", "Lcom/disney/wdpro/qr_core/display/ui/d;", "a", "(Landroid/net/Uri;)Lcom/disney/wdpro/qr_core/display/ui/d;", "", d.AVATAR_URI, "Ljava/lang/String;", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final d a(@Nullable Uri avatarUri) {
            d dVar = new d();
            Bundle bundle = new Bundle();
            bundle.putParcelable(d.AVATAR_URI, avatarUri);
            dVar.setArguments(bundle);
            return dVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/qr_core/display/ui/d$b;", "", "", "cancel", "()V", "z", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void cancel();

        void z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(d dVar, boolean z) {
        r50.b bVar = dVar.binding;
        r50.b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar = null;
        }
        bVar.getRoot().invalidate();
        r50.b bVar3 = dVar.binding;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            bVar2 = bVar3;
        }
        bVar2.getRoot().requestLayout();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(d dVar, View view) {
        b bVar = dVar.dialogListener;
        if (bVar != null) {
            bVar.z();
        }
        dVar.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(d dVar, View view) {
        b bVar = dVar.dialogListener;
        if (bVar != null) {
            bVar.cancel();
        }
        dVar.dismiss();
    }

    private final void p0() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        r50.b bVar = this.binding;
        r50.b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar = null;
        }
        bVar.tvWait.setText(v50.b.g(context, p50.h.qr_code_wait_message, new String[0]));
        r50.b bVar3 = this.binding;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar3 = null;
        }
        bVar3.qrCodeWaitMessageExt.setText(v50.b.g(context, p50.h.qr_code_wait_message_ext, new String[0]));
        r50.b bVar4 = this.binding;
        if (bVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar4 = null;
        }
        bVar4.qrFfDetails.setText(v50.b.g(context, p50.h.qr_code_fnf_connect_message, new String[0]));
        r50.b bVar5 = this.binding;
        if (bVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar5 = null;
        }
        bVar5.qrConsentBtnDisplay.setText(v50.b.g(context, p50.h.qr_code_display_code, new String[0]));
        r50.b bVar6 = this.binding;
        if (bVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar6 = null;
        }
        bVar6.qrConsentBtnGoBack.setText(v50.b.g(context, p50.h.fnf_confirmation_button_no_go_back, new String[0]));
        r50.b bVar7 = this.binding;
        if (bVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            bVar2 = bVar7;
        }
        bVar2.qrFfInformationDetails.setDisclaimerTexts(new DisclaimerTexts(v50.b.g(context, p50.h.fnf_accept_invitation_legal_disclaimer_1, new String[0]), v50.b.g(context, p50.h.fnf_accept_invitation_legal_disclaimer_2, new String[0]), v50.b.g(context, p50.h.fnf_accept_invitation_legal_disclaimer_3, new String[0]), v50.b.g(context, p50.h.fnf_accept_invitation_legal_disclaimer_4, new String[0]), v50.b.g(context, p50.h.fnf_accept_invitation_legal_disclaimer_5, new String[0]), v50.b.g(context, p50.h.fnf_accept_invitation_legal_disclaimer_6, new String[0]), v50.b.g(context, p50.h.fnf_accept_invitation_legal_disclaimer_bullet_1, new String[0]), v50.b.g(context, p50.h.fnf_accept_invitation_legal_disclaimer_bullet_2, new String[0]), v50.b.g(context, p50.h.fnf_accept_invitation_legal_disclaimer_bullet_3, new String[0]), v50.b.g(context, p50.h.fnf_accept_invitation_legal_disclaimer_bullet_4, new String[0]), v50.b.g(context, p50.h.fnf_accept_invitation_legal_disclaimer_bullet_5, new String[0]), v50.b.g(context, p50.h.qr_what_information_my_fnf_can_see_header, new String[0]), v50.b.g(context, p50.h.qr_what_information_my_fnf_can_see_expanded_accessibility, new String[0])));
    }

    private final void q0() {
        com.bumptech.glide.j jVarY = com.bumptech.glide.b.t(requireContext()).k(this.avatarUri).d().Y(p50.j.default_avatar);
        r50.b bVar = this.binding;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar = null;
        }
        jVarY.z0(bVar.qrAvatar);
    }

    public int getTheme() {
        return p50.n.QRConsentDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super/*androidx.fragment.app.l*/.onAttach(context);
        if (context instanceof b) {
            this.dialogListener = (b) context;
            return;
        }
        throw new ClassCastException("activity should implements " + b.class.getSimpleName());
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        this.avatarUri = (Uri) requireArguments().get(AVATAR_URI);
        com.google.android.material.bottomsheet.a aVarOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNull(aVarOnCreateDialog, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetDialog");
        com.google.android.material.bottomsheet.a aVar = aVarOnCreateDialog;
        r50.b bVarC = r50.b.c(requireActivity().getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(bVarC, "inflate(...)");
        this.binding = bVarC;
        r50.b bVar = null;
        if (bVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVarC = null;
        }
        aVar.setContentView(bVarC.getRoot());
        aVar.setCancelable(false);
        aVar.setCanceledOnTouchOutside(false);
        r50.b bVar2 = this.binding;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar2 = null;
        }
        ExpandableTextViewIcons expandableTextViewIcons = bVar2.qrFfInformationDetails;
        Intrinsics.checkNotNullExpressionValue(expandableTextViewIcons, "qrFfInformationDetails");
        expandableTextViewIcons.setExpandCallback(new Function1() { // from class: com.disney.wdpro.qr_core.display.ui.a
            public final Object invoke(Object obj) {
                return d.l0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        setCancelable(false);
        p0();
        r50.b bVar3 = this.binding;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bVar3 = null;
        }
        bVar3.qrConsentBtnDisplay.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.qr_core.display.ui.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.m0(this.a, view);
            }
        });
        r50.b bVar4 = this.binding;
        if (bVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            bVar = bVar4;
        }
        bVar.qrConsentBtnGoBack.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.qr_core.display.ui.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                d.o0(this.a, view);
            }
        });
        return aVar;
    }

    public void onDetach() {
        super/*androidx.fragment.app.l*/.onDetach();
        this.dialogListener = null;
    }

    public void onResume() {
        super/*androidx.fragment.app.Fragment*/.onResume();
        q0();
    }
}
