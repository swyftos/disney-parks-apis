package jp.tokyodisneyresort.portalapp.ui.photo.purchase;

import Ka.l;
import Ua.s;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import java.io.IOException;
import java.util.Arrays;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.DeliveryDestinationFragment;
import jp.tokyodisneyresort.portalapp.utils.D0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p001a0.f;
import p062e8.PhotoAddressInfo;
import p062e8.PostalCode;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.P5;
import p283v8.ActionCreate;
import p296w8.H3;
import p311xa.A0;
import p311xa.C5733n;
import p311xa.C5742s;
import p311xa.f1;
import p337za.G;

/* JADX INFO: compiled from: DeliveryDestinationFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\tJ!\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b(\u0010)R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010Q\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010P¨\u0006R"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/purchase/DeliveryDestinationFragment;", "La7/b;", "<init>", "()V", "Lza/G;", "i0", "", "hasFocus", "T0", "(Z)V", "Y0", "W0", "Landroid/widget/EditText;", "editText", "L0", "(Landroid/widget/EditText;Z)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAddressResponse;", "photoAddressResponse", "P0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAddressResponse;)V", "c0", "Ljp/tokyodisneyresort/portalapp/ui/common/ClearEditTextView;", "clearEditText", "V0", "(Ljp/tokyodisneyresort/portalapp/ui/common/ClearEditTextView;)V", "S0", "R0", "a1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lt7/P5;", "b", "Lt7/P5;", "d0", "()Lt7/P5;", "Q0", "(Lt7/P5;)V", "binding", "Lv8/d;", "c", "Lv8/d;", "e0", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "h0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lw8/H3;", "e", "Lw8/H3;", "g0", "()Lw8/H3;", "setSharedActionCreator", "(Lw8/H3;)V", "sharedActionCreator", "Ls7/U;", "f", "Ls7/U;", "f0", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeliveryDestinationFragment extends p008a7.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public P5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public H3 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str = DeliveryDestinationFragment.this.d0().f52685C.getText() + DeliveryDestinationFragment.this.d0().f52686D.getText();
            if (str.length() < 7) {
                DeliveryDestinationFragment.this.a1();
            } else {
                p283v8.d.c(DeliveryDestinationFragment.this.e0(), new ActionCreate[]{DeliveryDestinationFragment.this.g0().M(str)}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f45958b;

        public b(View view) {
            this.f45958b = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws IOException {
            DeliveryDestinationFragment deliveryDestinationFragment = DeliveryDestinationFragment.this;
            ClearEditTextView editLastName = deliveryDestinationFragment.d0().f52699z;
            C4448t.e(editLastName, "editLastName");
            deliveryDestinationFragment.V0(editLastName);
            DeliveryDestinationFragment deliveryDestinationFragment2 = DeliveryDestinationFragment.this;
            ClearEditTextView editFirstName = deliveryDestinationFragment2.d0().f52698y;
            C4448t.e(editFirstName, "editFirstName");
            deliveryDestinationFragment2.V0(editFirstName);
            DeliveryDestinationFragment deliveryDestinationFragment3 = DeliveryDestinationFragment.this;
            ClearEditTextView editNameKana = deliveryDestinationFragment3.d0().f52683A;
            C4448t.e(editNameKana, "editNameKana");
            deliveryDestinationFragment3.S0(editNameKana);
            DeliveryDestinationFragment deliveryDestinationFragment4 = DeliveryDestinationFragment.this;
            ClearEditTextView editCity = deliveryDestinationFragment4.d0().f52697x;
            C4448t.e(editCity, "editCity");
            deliveryDestinationFragment4.R0(editCity);
            DeliveryDestinationFragment deliveryDestinationFragment5 = DeliveryDestinationFragment.this;
            ClearEditTextView editAddress = deliveryDestinationFragment5.d0().f52696w;
            C4448t.e(editAddress, "editAddress");
            deliveryDestinationFragment5.R0(editAddress);
            DeliveryDestinationFragment.this.c0();
            if (DeliveryDestinationFragment.this.d0().f52685C.getText().length() != 3 || DeliveryDestinationFragment.this.d0().f52686D.getText().length() != 4) {
                DeliveryDestinationFragment.this.a1();
            } else if (DeliveryDestinationFragment.this.d0().f52691I.isEnabled()) {
                p283v8.d.c(DeliveryDestinationFragment.this.e0(), new ActionCreate[]{DeliveryDestinationFragment.this.g0().i(new PhotoAddressInfo(null, DeliveryDestinationFragment.this.d0().f52698y.getText(), DeliveryDestinationFragment.this.d0().f52699z.getText(), DeliveryDestinationFragment.this.d0().f52683A.getText(), null, null, new PostalCode(DeliveryDestinationFragment.this.d0().f52685C.getText() + DeliveryDestinationFragment.this.d0().f52686D.getText()), DeliveryDestinationFragment.this.d0().f52687E.getText().toString(), DeliveryDestinationFragment.this.d0().f52697x.getText(), DeliveryDestinationFragment.this.d0().f52696w.getText(), DeliveryDestinationFragment.this.d0().f52684B.getText(), null))}, null, null, 6, null);
                O1.d.a(DeliveryDestinationFragment.this).R();
            }
            Context contextRequireContext = DeliveryDestinationFragment.this.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            IBinder windowToken = this.f45958b.getWindowToken();
            C4448t.e(windowToken, "getWindowToken(...)");
            C5733n.u(contextRequireContext, windowToken);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f45960b;

        public c(View view) {
            this.f45960b = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            O1.d.a(DeliveryDestinationFragment.this).R();
            Context contextRequireContext = DeliveryDestinationFragment.this.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            IBinder windowToken = this.f45960b.getWindowToken();
            C4448t.e(windowToken, "getWindowToken(...)");
            C5733n.u(contextRequireContext, windowToken);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, boolean z10) {
        C4448t.c(clearEditTextView);
        deliveryDestinationFragment.R0(clearEditTextView);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, String it) {
        C4448t.f(it, "it");
        C4448t.c(clearEditTextView);
        deliveryDestinationFragment.R0(clearEditTextView);
        deliveryDestinationFragment.c0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, boolean z10) {
        C4448t.c(clearEditTextView);
        deliveryDestinationFragment.V0(clearEditTextView);
        deliveryDestinationFragment.T0(z10);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, String it) {
        C4448t.f(it, "it");
        C4448t.c(clearEditTextView);
        deliveryDestinationFragment.V0(clearEditTextView);
        deliveryDestinationFragment.c0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(DeliveryDestinationFragment deliveryDestinationFragment, boolean z10) {
        deliveryDestinationFragment.W0(z10);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, int i10) {
        if (i10 == 6) {
            deliveryDestinationFragment.d0().f52688F.requestFocus();
            Context contextRequireContext = deliveryDestinationFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            IBinder windowToken = clearEditTextView.getWindowToken();
            C4448t.e(windowToken, "getWindowToken(...)");
            C5733n.u(contextRequireContext, windowToken);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G0(DeliveryDestinationFragment deliveryDestinationFragment, String it) {
        C4448t.f(it, "it");
        deliveryDestinationFragment.c0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, boolean z10) {
        C4448t.c(clearEditTextView);
        deliveryDestinationFragment.V0(clearEditTextView);
        deliveryDestinationFragment.T0(z10);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, String it) {
        C4448t.f(it, "it");
        C4448t.c(clearEditTextView);
        deliveryDestinationFragment.V0(clearEditTextView);
        deliveryDestinationFragment.c0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, boolean z10) throws IOException {
        C4448t.c(clearEditTextView);
        deliveryDestinationFragment.S0(clearEditTextView);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, String it) throws IOException {
        C4448t.f(it, "it");
        C4448t.c(clearEditTextView);
        deliveryDestinationFragment.S0(clearEditTextView);
        deliveryDestinationFragment.c0();
        return G.f62060a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    private final void L0(EditText editText, boolean hasFocus) {
        int i10;
        if (hasFocus) {
            i10 = R$drawable.background_edit_text_usually;
        } else {
            Editable text = editText.getText();
            C4448t.e(text, "getText(...)");
            if (text.length() > 0) {
                i10 = R$drawable.background_edit_text_usually;
            } else {
                i10 = R$drawable.background_edit_text_inactive;
            }
        }
        editText.setBackgroundResource(i10);
    }

    static /* synthetic */ void N0(DeliveryDestinationFragment deliveryDestinationFragment, EditText editText, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        deliveryDestinationFragment.L0(editText, z10);
    }

    private final void P0(PhotoAddressResponse photoAddressResponse) {
        d0().f52687E.setText(photoAddressResponse.Jn());
        ClearEditTextView clearEditTextView = d0().f52697x;
        String strHn = photoAddressResponse.Hn();
        if (strHn == null) {
            strHn = "";
        }
        String strFn = photoAddressResponse.Fn();
        if (strFn == null) {
            strFn = "";
        }
        clearEditTextView.setText(strHn + strFn);
        ClearEditTextView clearEditTextView2 = d0().f52696w;
        String strGn = photoAddressResponse.Gn();
        clearEditTextView2.setText(strGn != null ? strGn : "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R0(ClearEditTextView clearEditText) {
        String text = clearEditText.getText();
        if (s.i0(text)) {
            text = null;
        }
        String str = text;
        if (str != null) {
            String strH = s.H(str, ":", "", false, 4, null);
            if (C4448t.a(str, strH)) {
                return;
            }
            clearEditText.setText(strH);
            clearEditText.a0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S0(ClearEditTextView clearEditText) throws IOException {
        String text = clearEditText.getText();
        if (text.length() <= 0) {
            text = null;
        }
        if (text != null) {
            String strA = D0.f46811a.a(text, C4423q.n("\\u3040-\\u309F", "\\u30A0-\\u30FF", "\\u30FC", "\\u3000"));
            if (C4448t.a(text, strA)) {
                return;
            }
            clearEditText.setText(strA);
            clearEditText.a0();
        }
    }

    private final void T0(boolean hasFocus) {
        int i10 = (hasFocus || d0().f52699z.getText().length() > 0 || d0().f52698y.getText().length() > 0) ? R$color.f37726b4 : R$color.f37729g3;
        TextView textNameLabel = d0().f52690H;
        C4448t.e(textNameLabel, "textNameLabel");
        f1.d(textNameLabel, i10);
    }

    static /* synthetic */ void U0(DeliveryDestinationFragment deliveryDestinationFragment, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        deliveryDestinationFragment.T0(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V0(ClearEditTextView clearEditText) {
        String text = clearEditText.getText();
        if (text.length() <= 0) {
            text = null;
        }
        if (text != null) {
            String strB = D0.f46811a.b(text, C4423q.n("\\uFF65-\\uFF9F", "\\u0020-\\u007E"));
            if (C4448t.a(text, strB)) {
                return;
            }
            clearEditText.setText(strB);
            clearEditText.a0();
        }
    }

    private final void W0(boolean hasFocus) {
        int i10 = (hasFocus || d0().f52684B.getText().length() > 0) ? R$color.f37726b4 : R$color.f37729g3;
        TextView textPhoneNumberLabel = d0().f52692J;
        C4448t.e(textPhoneNumberLabel, "textPhoneNumberLabel");
        f1.d(textPhoneNumberLabel, i10);
    }

    static /* synthetic */ void X0(DeliveryDestinationFragment deliveryDestinationFragment, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        deliveryDestinationFragment.W0(z10);
    }

    private final void Y0(boolean hasFocus) {
        if (hasFocus || d0().f52685C.getText().length() > 0 || d0().f52686D.getText().length() > 0) {
            d0().f52695M.setBackground(f.f(getResources(), R$drawable.postcode_enable_hyphen, null));
            TextView textPostcodeLabel = d0().f52693K;
            C4448t.e(textPostcodeLabel, "textPostcodeLabel");
            f1.d(textPostcodeLabel, R$color.f37726b4);
            return;
        }
        d0().f52695M.setBackground(f.f(getResources(), R$drawable.postcode_disable_hyphen, null));
        TextView textPostcodeLabel2 = d0().f52693K;
        C4448t.e(textPostcodeLabel2, "textPostcodeLabel");
        f1.d(textPostcodeLabel2, R$color.f37729g3);
    }

    static /* synthetic */ void Z0(DeliveryDestinationFragment deliveryDestinationFragment, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        deliveryDestinationFragment.Y0(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a1() {
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        String string = getString(R$string.label_address_error_message);
        C4448t.e(string, "getString(...)");
        M.H(contextRequireContext, null, string, null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x007d  */
    public final void c0() {
        boolean z10;
        TextView textView = d0().f52691I;
        if (d0().f52699z.getText().length() <= 0 || d0().f52698y.getText().length() <= 0 || d0().f52683A.getText().length() <= 0) {
            z10 = false;
        } else {
            Editable text = d0().f52687E.getText();
            C4448t.e(text, "getText(...)");
            if (text.length() <= 0 || d0().f52697x.getText().length() <= 0 || d0().f52696w.getText().length() <= 0 || d0().f52684B.getText().length() <= 0) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        textView.setEnabled(z10);
    }

    private final void i0() {
        U0(this, false, 1, null);
        Z0(this, false, 1, null);
        X0(this, false, 1, null);
        EditText editPrefectures = d0().f52687E;
        C4448t.e(editPrefectures, "editPrefectures");
        N0(this, editPrefectures, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l0(DeliveryDestinationFragment deliveryDestinationFragment, PhotoAddressResponse it) {
        C4448t.f(it, "it");
        deliveryDestinationFragment.P0(it);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(DeliveryDestinationFragment deliveryDestinationFragment, PhotoAddressInfo it) {
        C4448t.f(it, "it");
        deliveryDestinationFragment.d0().f52699z.setText(it.getLastName());
        deliveryDestinationFragment.d0().f52698y.setText(it.getFirstName());
        deliveryDestinationFragment.d0().f52683A.setText(it.getKana());
        ClearEditTextView clearEditTextView = deliveryDestinationFragment.d0().f52685C;
        String strC = it.getPostalCode().c();
        if (strC == null) {
            strC = "";
        }
        clearEditTextView.setText(strC);
        ClearEditTextView clearEditTextView2 = deliveryDestinationFragment.d0().f52686D;
        String strD = it.getPostalCode().d();
        clearEditTextView2.setText(strD != null ? strD : "");
        deliveryDestinationFragment.d0().f52687E.setText(it.getStateProvinceName());
        deliveryDestinationFragment.d0().f52697x.setText(it.getLine1());
        deliveryDestinationFragment.d0().f52696w.setText(it.getLine2());
        deliveryDestinationFragment.d0().f52684B.setText(it.getPhoneNumber());
        deliveryDestinationFragment.i0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0(final DeliveryDestinationFragment deliveryDestinationFragment, final A8.b it) {
        C4448t.f(it, "it");
        if (C5742s.u0(it.getError())) {
            Throwable error = it.getError();
            Context contextRequireContext = deliveryDestinationFragment.requireContext();
            C4448t.e(contextRequireContext, "requireContext(...)");
            String strH = C5742s.h(error, contextRequireContext, false, null, 6, null);
            Context contextRequireContext2 = deliveryDestinationFragment.requireContext();
            C4448t.e(contextRequireContext2, "requireContext(...)");
            M.H(contextRequireContext2, null, strH, null, 8, null);
        } else {
            Ka.a aVar = new Ka.a() { // from class: Z9.s
                @Override // Ka.a
                public final Object invoke() {
                    return DeliveryDestinationFragment.o0(this.f14239a, it);
                }
            };
            Context contextRequireContext3 = deliveryDestinationFragment.requireContext();
            C4448t.e(contextRequireContext3, "requireContext(...)");
            M.s(contextRequireContext3, it.getError(), new Ka.a() { // from class: Z9.t
                @Override // Ka.a
                public final Object invoke() {
                    return DeliveryDestinationFragment.p0();
                }
            }, aVar, N.DIALOG, null, false, 96, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(DeliveryDestinationFragment deliveryDestinationFragment, A8.b bVar) {
        p283v8.d dVarE0 = deliveryDestinationFragment.e0();
        ActionCreate[] actions = bVar.getActions();
        p283v8.d.c(dVarE0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p0() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q0(DeliveryDestinationFragment deliveryDestinationFragment, boolean z10) {
        deliveryDestinationFragment.Y0(z10);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s0(DeliveryDestinationFragment deliveryDestinationFragment, String it) {
        C4448t.f(it, "it");
        deliveryDestinationFragment.c0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t0(DeliveryDestinationFragment deliveryDestinationFragment, boolean z10) {
        deliveryDestinationFragment.Y0(z10);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u0(DeliveryDestinationFragment deliveryDestinationFragment, String it) {
        C4448t.f(it, "it");
        deliveryDestinationFragment.c0();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w0(final DeliveryDestinationFragment deliveryDestinationFragment, final EditText editText, View view, MotionEvent motionEvent) {
        Context contextRequireContext = deliveryDestinationFragment.requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        IBinder windowToken = view.getWindowToken();
        C4448t.e(windowToken, "getWindowToken(...)");
        C5733n.u(contextRequireContext, windowToken);
        if (motionEvent.getAction() == 1) {
            T8.c cVarA = T8.c.INSTANCE.a(deliveryDestinationFragment.d0().f52687E.getText().toString());
            cVarA.L(deliveryDestinationFragment.getChildFragmentManager(), "PhotoDeliveryDestinationDialogFragment");
            cVarA.V(new l() { // from class: Z9.u
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return DeliveryDestinationFragment.x0(this.f14241a, editText, (String) obj);
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x0(DeliveryDestinationFragment deliveryDestinationFragment, EditText editText, String it) {
        C4448t.f(it, "it");
        deliveryDestinationFragment.d0().f52687E.setText(it);
        C4448t.c(editText);
        N0(deliveryDestinationFragment, editText, false, 2, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, boolean z10) {
        C4448t.c(clearEditTextView);
        deliveryDestinationFragment.R0(clearEditTextView);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, String it) {
        C4448t.f(it, "it");
        C4448t.c(clearEditTextView);
        deliveryDestinationFragment.R0(clearEditTextView);
        deliveryDestinationFragment.c0();
        return G.f62060a;
    }

    public final void Q0(P5 p10) {
        C4448t.f(p10, "<set-?>");
        this.binding = p10;
    }

    public final P5 d0() {
        P5 p10 = this.binding;
        if (p10 != null) {
            return p10;
        }
        C4448t.w("binding");
        return null;
    }

    public final p283v8.d e0() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final U f0() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final H3 g0() {
        H3 h10 = this.sharedActionCreator;
        if (h10 != null) {
            return h10;
        }
        C4448t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore h0() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        LiveData<PhotoAddressResponse> liveDataA2 = h0().A2();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataA2, viewLifecycleOwner, new l() { // from class: Z9.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.l0(this.f14220a, (PhotoAddressResponse) obj);
            }
        });
        LiveData<PhotoAddressInfo> liveDataW3 = h0().w3();
        InterfaceC2340m viewLifecycleOwner2 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0.z(liveDataW3, viewLifecycleOwner2, new l() { // from class: Z9.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.m0(this.f14237a, (PhotoAddressInfo) obj);
            }
        });
        LiveData<A8.b> liveDataA = h0().a();
        InterfaceC2340m viewLifecycleOwner3 = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        A0.z(liveDataA, viewLifecycleOwner3, new l() { // from class: Z9.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.n0(this.f14243a, (A8.b) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        Q0((P5) androidx.databinding.f.e(inflater, R$layout.fragment_payment_delivery_target, container, false));
        U.x1(f0(), "Onlinephoto_Change_ShippingAddress", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PHOTO_EDIT_ADDRESS);
        return d0().o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OlcToolbar toolbar = d0().f52694L;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c(view));
        final ClearEditTextView clearEditTextView = d0().f52699z;
        clearEditTextView.setFocusChange(new l() { // from class: Z9.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.C0(this.f14244a, clearEditTextView, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView.setAfterTextFixed(new l() { // from class: Z9.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.D0(this.f14224a, clearEditTextView, (String) obj);
            }
        });
        final ClearEditTextView clearEditTextView2 = d0().f52698y;
        clearEditTextView2.setFocusChange(new l() { // from class: Z9.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.H0(this.f14226a, clearEditTextView2, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView2.setAfterTextFixed(new l() { // from class: Z9.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.I0(this.f14228a, clearEditTextView2, (String) obj);
            }
        });
        final ClearEditTextView clearEditTextView3 = d0().f52683A;
        clearEditTextView3.setFocusChange(new l() { // from class: Z9.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.J0(this.f14230a, clearEditTextView3, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView3.setAfterTextFixed(new l() { // from class: Z9.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.K0(this.f14232a, clearEditTextView3, (String) obj);
            }
        });
        TextView textAddressAutoEntry = d0().f52689G;
        C4448t.e(textAddressAutoEntry, "textAddressAutoEntry");
        textAddressAutoEntry.setOnClickListener(new a());
        ClearEditTextView clearEditTextView4 = d0().f52685C;
        clearEditTextView4.setFocusChange(new l() { // from class: Z9.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.q0(this.f14234a, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView4.setAfterTextFixed(new l() { // from class: Z9.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.s0(this.f14235a, (String) obj);
            }
        });
        ClearEditTextView clearEditTextView5 = d0().f52686D;
        clearEditTextView5.setFocusChange(new l() { // from class: Z9.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.t0(this.f14236a, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView5.setAfterTextFixed(new l() { // from class: Z9.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.u0(this.f14238a, (String) obj);
            }
        });
        final EditText editText = d0().f52687E;
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: Z9.x
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return DeliveryDestinationFragment.w0(this.f14246a, editText, view2, motionEvent);
            }
        });
        C4448t.c(editText);
        editText.addTextChangedListener(new d(editText));
        final ClearEditTextView clearEditTextView6 = d0().f52697x;
        clearEditTextView6.setFocusChange(new l() { // from class: Z9.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.y0(this.f14248a, clearEditTextView6, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView6.setAfterTextFixed(new l() { // from class: Z9.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.z0(this.f14250a, clearEditTextView6, (String) obj);
            }
        });
        final ClearEditTextView clearEditTextView7 = d0().f52696w;
        clearEditTextView7.setFocusChange(new l() { // from class: Z9.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.A0(this.f14209a, clearEditTextView7, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView7.setAfterTextFixed(new l() { // from class: Z9.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.B0(this.f14211a, clearEditTextView7, (String) obj);
            }
        });
        final ClearEditTextView clearEditTextView8 = d0().f52684B;
        clearEditTextView8.setFocusChange(new l() { // from class: Z9.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.E0(this.f14213a, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView8.setEditorAction(new l() { // from class: Z9.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.F0(this.f14221a, clearEditTextView8, ((Integer) obj).intValue());
            }
        });
        clearEditTextView8.setAfterTextFixed(new l() { // from class: Z9.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.G0(this.f14223a, (String) obj);
            }
        });
        TextView textNext = d0().f52691I;
        C4448t.e(textNext, "textNext");
        textNext.setOnClickListener(new b(view));
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photo/purchase/DeliveryDestinationFragment$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lza/G;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements TextWatcher {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ EditText f45962b;

        public d(EditText editText) {
            this.f45962b = editText;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            String.valueOf(s10);
            DeliveryDestinationFragment deliveryDestinationFragment = DeliveryDestinationFragment.this;
            C4448t.c(this.f45962b);
            DeliveryDestinationFragment.N0(deliveryDestinationFragment, this.f45962b, false, 2, null);
            DeliveryDestinationFragment.this.c0();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int start, int before, int count) {
        }
    }
}
