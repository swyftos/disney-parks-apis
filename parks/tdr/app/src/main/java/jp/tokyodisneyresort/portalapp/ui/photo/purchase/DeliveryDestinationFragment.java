package jp.tokyodisneyresort.portalapp.ui.photo.purchase;

import B8.b;
import Ka.l;
import U7.C1936n;
import U7.C1946s;
import U7.C1960z0;
import U7.d1;
import Ua.s;
import android.content.Context;
import android.content.res.Resources;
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
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m;
import b0.f;
import f8.i;
import f8.t;
import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.ClearEditTextView;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.purchase.DeliveryDestinationFragment;
import jp.tokyodisneyresort.portalapp.utils.B0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p070x8.C1741h3;
import p079za.G;
import w7.U;
import x7.R5;

/* JADX INFO: compiled from: DeliveryDestinationFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\tJ!\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b(\u0010)R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010Q\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010P¨\u0006R"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/purchase/DeliveryDestinationFragment;", "Le7/b;", "<init>", "()V", "Lza/G;", "i0", "", "hasFocus", "T0", "(Z)V", "Y0", "W0", "Landroid/widget/EditText;", "editText", "M0", "(Landroid/widget/EditText;Z)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAddressResponse;", "photoAddressResponse", "P0", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAddressResponse;)V", "c0", "Ljp/tokyodisneyresort/portalapp/ui/common/ClearEditTextView;", "clearEditText", "V0", "(Ljp/tokyodisneyresort/portalapp/ui/common/ClearEditTextView;)V", "S0", "R0", "a1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "Lx7/R5;", "b", "Lx7/R5;", "d0", "()Lx7/R5;", "Q0", "(Lx7/R5;)V", "binding", "Lw8/d;", "c", "Lw8/d;", "e0", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "h0", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Lx8/h3;", "e", "Lx8/h3;", "g0", "()Lx8/h3;", "setSharedActionCreator", "(Lx8/h3;)V", "sharedActionCreator", "Lw7/U;", "f", "Lw7/U;", "f0", "()Lw7/U;", "setGaTracker", "(Lw7/U;)V", "gaTracker", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class DeliveryDestinationFragment extends e7.b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public R5 binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @o7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @o7.a
    public C1741h3 sharedActionCreator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @o7.a
    public U gaTracker;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str = DeliveryDestinationFragment.this.d0().C.getText() + DeliveryDestinationFragment.this.d0().D.getText();
            if (str.length() < 7) {
                DeliveryDestinationFragment.this.a1();
            } else {
                p066w8.d.c(DeliveryDestinationFragment.this.e0(), new ActionCreate[]{DeliveryDestinationFragment.this.g0().N(str)}, null, null, 6, null);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View b;

        public b(View view) {
            this.b = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws IOException {
            DeliveryDestinationFragment deliveryDestinationFragment = DeliveryDestinationFragment.this;
            ClearEditTextView editLastName = deliveryDestinationFragment.d0().z;
            C1346t.e(editLastName, "editLastName");
            deliveryDestinationFragment.V0(editLastName);
            DeliveryDestinationFragment deliveryDestinationFragment2 = DeliveryDestinationFragment.this;
            ClearEditTextView editFirstName = deliveryDestinationFragment2.d0().y;
            C1346t.e(editFirstName, "editFirstName");
            deliveryDestinationFragment2.V0(editFirstName);
            DeliveryDestinationFragment deliveryDestinationFragment3 = DeliveryDestinationFragment.this;
            ClearEditTextView editNameKana = deliveryDestinationFragment3.d0().A;
            C1346t.e(editNameKana, "editNameKana");
            deliveryDestinationFragment3.S0(editNameKana);
            DeliveryDestinationFragment deliveryDestinationFragment4 = DeliveryDestinationFragment.this;
            ClearEditTextView editCity = deliveryDestinationFragment4.d0().x;
            C1346t.e(editCity, "editCity");
            deliveryDestinationFragment4.R0(editCity);
            DeliveryDestinationFragment deliveryDestinationFragment5 = DeliveryDestinationFragment.this;
            ClearEditTextView editAddress = deliveryDestinationFragment5.d0().w;
            C1346t.e(editAddress, "editAddress");
            deliveryDestinationFragment5.R0(editAddress);
            DeliveryDestinationFragment.this.c0();
            if (DeliveryDestinationFragment.this.d0().C.getText().length() != 3 || DeliveryDestinationFragment.this.d0().D.getText().length() != 4) {
                DeliveryDestinationFragment.this.a1();
            } else if (DeliveryDestinationFragment.this.d0().I.isEnabled()) {
                p066w8.d.c(DeliveryDestinationFragment.this.e0(), new ActionCreate[]{DeliveryDestinationFragment.this.g0().i(new i((String) null, DeliveryDestinationFragment.this.d0().y.getText(), DeliveryDestinationFragment.this.d0().z.getText(), DeliveryDestinationFragment.this.d0().A.getText(), (String) null, (Date) null, new t(DeliveryDestinationFragment.this.d0().C.getText() + DeliveryDestinationFragment.this.d0().D.getText()), DeliveryDestinationFragment.this.d0().E.getText().toString(), DeliveryDestinationFragment.this.d0().x.getText(), DeliveryDestinationFragment.this.d0().w.getText(), DeliveryDestinationFragment.this.d0().B.getText(), (String) null))}, null, null, 6, null);
                P1.d.a(DeliveryDestinationFragment.this).R();
            }
            Context contextRequireContext = DeliveryDestinationFragment.this.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            IBinder windowToken = this.b.getWindowToken();
            C1346t.e(windowToken, "getWindowToken(...)");
            C1936n.v(contextRequireContext, windowToken);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View b;

        public c(View view) {
            this.b = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            P1.d.a(DeliveryDestinationFragment.this).R();
            Context contextRequireContext = DeliveryDestinationFragment.this.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            IBinder windowToken = this.b.getWindowToken();
            C1346t.e(windowToken, "getWindowToken(...)");
            C1936n.v(contextRequireContext, windowToken);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, String it) {
        C1346t.f(it, "it");
        C1346t.c(clearEditTextView);
        deliveryDestinationFragment.R0(clearEditTextView);
        deliveryDestinationFragment.c0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, boolean z) {
        C1346t.c(clearEditTextView);
        deliveryDestinationFragment.R0(clearEditTextView);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, String it) {
        C1346t.f(it, "it");
        C1346t.c(clearEditTextView);
        deliveryDestinationFragment.R0(clearEditTextView);
        deliveryDestinationFragment.c0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, boolean z) {
        C1346t.c(clearEditTextView);
        deliveryDestinationFragment.V0(clearEditTextView);
        deliveryDestinationFragment.T0(z);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, String it) {
        C1346t.f(it, "it");
        C1346t.c(clearEditTextView);
        deliveryDestinationFragment.V0(clearEditTextView);
        deliveryDestinationFragment.c0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F0(DeliveryDestinationFragment deliveryDestinationFragment, boolean z) {
        deliveryDestinationFragment.W0(z);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G G0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, int i) {
        if (i == 6) {
            deliveryDestinationFragment.d0().F.requestFocus();
            Context contextRequireContext = deliveryDestinationFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            IBinder windowToken = clearEditTextView.getWindowToken();
            C1346t.e(windowToken, "getWindowToken(...)");
            C1936n.v(contextRequireContext, windowToken);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H0(DeliveryDestinationFragment deliveryDestinationFragment, String it) {
        C1346t.f(it, "it");
        deliveryDestinationFragment.c0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G I0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, boolean z) {
        C1346t.c(clearEditTextView);
        deliveryDestinationFragment.V0(clearEditTextView);
        deliveryDestinationFragment.T0(z);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, String it) {
        C1346t.f(it, "it");
        C1346t.c(clearEditTextView);
        deliveryDestinationFragment.V0(clearEditTextView);
        deliveryDestinationFragment.c0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, boolean z) throws IOException {
        C1346t.c(clearEditTextView);
        deliveryDestinationFragment.S0(clearEditTextView);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, String it) throws IOException {
        C1346t.f(it, "it");
        C1346t.c(clearEditTextView);
        deliveryDestinationFragment.S0(clearEditTextView);
        deliveryDestinationFragment.c0();
        return G.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    private final void M0(EditText editText, boolean hasFocus) {
        int i;
        if (hasFocus) {
            i = R.drawable.background_edit_text_usually;
        } else {
            Editable text = editText.getText();
            C1346t.e(text, "getText(...)");
            if (text.length() > 0) {
                i = R.drawable.background_edit_text_usually;
            } else {
                i = R.drawable.background_edit_text_inactive;
            }
        }
        editText.setBackgroundResource(i);
    }

    static /* synthetic */ void O0(DeliveryDestinationFragment deliveryDestinationFragment, EditText editText, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        deliveryDestinationFragment.M0(editText, z);
    }

    private final void P0(PhotoAddressResponse photoAddressResponse) {
        d0().E.setText(photoAddressResponse.dn());
        ClearEditTextView clearEditTextView = d0().x;
        String strBn = photoAddressResponse.bn();
        if (strBn == null) {
            strBn = "";
        }
        String strZm = photoAddressResponse.Zm();
        if (strZm == null) {
            strZm = "";
        }
        clearEditTextView.setText(strBn + strZm);
        ClearEditTextView clearEditTextView2 = d0().w;
        String strAn = photoAddressResponse.an();
        clearEditTextView2.setText(strAn != null ? strAn : "");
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
            if (C1346t.a(str, strH)) {
                return;
            }
            clearEditText.setText(strH);
            clearEditText.Y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S0(ClearEditTextView clearEditText) throws IOException {
        String text = clearEditText.getText();
        if (text.length() <= 0) {
            text = null;
        }
        if (text != null) {
            String strA = B0.a.a(text, C1321q.n("\\u3040-\\u309F", "\\u30A0-\\u30FF", "\\u30FC", "\\u3000"));
            if (C1346t.a(text, strA)) {
                return;
            }
            clearEditText.setText(strA);
            clearEditText.Y();
        }
    }

    private final void T0(boolean hasFocus) {
        int i = (hasFocus || d0().z.getText().length() > 0 || d0().y.getText().length() > 0) ? R.color.b4 : R.color.g3;
        TextView textNameLabel = d0().H;
        C1346t.e(textNameLabel, "textNameLabel");
        d1.d(textNameLabel, i);
    }

    static /* synthetic */ void U0(DeliveryDestinationFragment deliveryDestinationFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        deliveryDestinationFragment.T0(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V0(ClearEditTextView clearEditText) {
        String text = clearEditText.getText();
        if (text.length() <= 0) {
            text = null;
        }
        if (text != null) {
            String strB = B0.a.b(text, C1321q.n("\\uFF65-\\uFF9F", "\\u0020-\\u007E"));
            if (C1346t.a(text, strB)) {
                return;
            }
            clearEditText.setText(strB);
            clearEditText.Y();
        }
    }

    private final void W0(boolean hasFocus) {
        int i = (hasFocus || d0().B.getText().length() > 0) ? R.color.b4 : R.color.g3;
        TextView textPhoneNumberLabel = d0().J;
        C1346t.e(textPhoneNumberLabel, "textPhoneNumberLabel");
        d1.d(textPhoneNumberLabel, i);
    }

    static /* synthetic */ void X0(DeliveryDestinationFragment deliveryDestinationFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        deliveryDestinationFragment.W0(z);
    }

    private final void Y0(boolean hasFocus) {
        if (hasFocus || d0().C.getText().length() > 0 || d0().D.getText().length() > 0) {
            d0().M.setBackground(f.f(getResources(), R.drawable.postcode_enable_hyphen, (Resources.Theme) null));
            TextView textPostcodeLabel = d0().K;
            C1346t.e(textPostcodeLabel, "textPostcodeLabel");
            d1.d(textPostcodeLabel, R.color.b4);
            return;
        }
        d0().M.setBackground(f.f(getResources(), R.drawable.postcode_disable_hyphen, (Resources.Theme) null));
        TextView textPostcodeLabel2 = d0().K;
        C1346t.e(textPostcodeLabel2, "textPostcodeLabel");
        d1.d(textPostcodeLabel2, R.color.g3);
    }

    static /* synthetic */ void Z0(DeliveryDestinationFragment deliveryDestinationFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        deliveryDestinationFragment.Y0(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a1() {
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        String string = getString(R.string.label_address_error_message);
        C1346t.e(string, "getString(...)");
        K.H(contextRequireContext, null, string, null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x007d  */
    public final void c0() {
        boolean z;
        TextView textView = d0().I;
        if (d0().z.getText().length() <= 0 || d0().y.getText().length() <= 0 || d0().A.getText().length() <= 0) {
            z = false;
        } else {
            Editable text = d0().E.getText();
            C1346t.e(text, "getText(...)");
            if (text.length() <= 0 || d0().x.getText().length() <= 0 || d0().w.getText().length() <= 0 || d0().B.getText().length() <= 0) {
                z = false;
            } else {
                z = true;
            }
        }
        textView.setEnabled(z);
    }

    private final void i0() {
        U0(this, false, 1, null);
        Z0(this, false, 1, null);
        X0(this, false, 1, null);
        EditText editPrefectures = d0().E;
        C1346t.e(editPrefectures, "editPrefectures");
        O0(this, editPrefectures, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j0(DeliveryDestinationFragment deliveryDestinationFragment, PhotoAddressResponse it) {
        C1346t.f(it, "it");
        deliveryDestinationFragment.P0(it);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m0(DeliveryDestinationFragment deliveryDestinationFragment, i it) {
        C1346t.f(it, "it");
        deliveryDestinationFragment.d0().z.setText(it.f());
        deliveryDestinationFragment.d0().y.setText(it.b());
        deliveryDestinationFragment.d0().A.setText(it.e());
        ClearEditTextView clearEditTextView = deliveryDestinationFragment.d0().C;
        String strC = it.j().c();
        if (strC == null) {
            strC = "";
        }
        clearEditTextView.setText(strC);
        ClearEditTextView clearEditTextView2 = deliveryDestinationFragment.d0().D;
        String strD = it.j().d();
        clearEditTextView2.setText(strD != null ? strD : "");
        deliveryDestinationFragment.d0().E.setText(it.k());
        deliveryDestinationFragment.d0().x.setText(it.g());
        deliveryDestinationFragment.d0().w.setText(it.h());
        deliveryDestinationFragment.d0().B.setText(it.i());
        deliveryDestinationFragment.i0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n0(final DeliveryDestinationFragment deliveryDestinationFragment, final B8.b it) {
        C1346t.f(it, "it");
        if (C1946s.v0(it.getError())) {
            Throwable error = it.getError();
            Context contextRequireContext = deliveryDestinationFragment.requireContext();
            C1346t.e(contextRequireContext, "requireContext(...)");
            String strH = C1946s.h(error, contextRequireContext, false, null, 6, null);
            Context contextRequireContext2 = deliveryDestinationFragment.requireContext();
            C1346t.e(contextRequireContext2, "requireContext(...)");
            K.H(contextRequireContext2, null, strH, null, 8, null);
        } else {
            Ka.a aVar = new Ka.a() { // from class: aa.s
                @Override // Ka.a
                public final Object invoke() {
                    return DeliveryDestinationFragment.o0(this.a, it);
                }
            };
            Context contextRequireContext3 = deliveryDestinationFragment.requireContext();
            C1346t.e(contextRequireContext3, "requireContext(...)");
            K.s(contextRequireContext3, it.getError(), new Ka.a() { // from class: aa.t
                @Override // Ka.a
                public final Object invoke() {
                    return DeliveryDestinationFragment.p0();
                }
            }, aVar, L.DIALOG, null, false, 96, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o0(DeliveryDestinationFragment deliveryDestinationFragment, B8.b bVar) {
        p066w8.d dVarE0 = deliveryDestinationFragment.e0();
        ActionCreate[] actions = bVar.getActions();
        p066w8.d.c(dVarE0, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p0() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q0(DeliveryDestinationFragment deliveryDestinationFragment, boolean z) {
        deliveryDestinationFragment.Y0(z);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r0(DeliveryDestinationFragment deliveryDestinationFragment, String it) {
        C1346t.f(it, "it");
        deliveryDestinationFragment.c0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s0(DeliveryDestinationFragment deliveryDestinationFragment, boolean z) {
        deliveryDestinationFragment.Y0(z);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u0(DeliveryDestinationFragment deliveryDestinationFragment, String it) {
        C1346t.f(it, "it");
        deliveryDestinationFragment.c0();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v0(final DeliveryDestinationFragment deliveryDestinationFragment, final EditText editText, View view, MotionEvent motionEvent) {
        Context contextRequireContext = deliveryDestinationFragment.requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        IBinder windowToken = view.getWindowToken();
        C1346t.e(windowToken, "getWindowToken(...)");
        C1936n.v(contextRequireContext, windowToken);
        if (motionEvent.getAction() == 1) {
            U8.c cVarA = U8.c.INSTANCE.a(deliveryDestinationFragment.d0().E.getText().toString());
            cVarA.N(deliveryDestinationFragment.getChildFragmentManager(), "PhotoDeliveryDestinationDialogFragment");
            cVarA.X(new l() { // from class: aa.u
                @Override // Ka.l
                public final Object invoke(Object obj) {
                    return DeliveryDestinationFragment.x0(this.a, editText, (String) obj);
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x0(DeliveryDestinationFragment deliveryDestinationFragment, EditText editText, String it) {
        C1346t.f(it, "it");
        deliveryDestinationFragment.d0().E.setText(it);
        C1346t.c(editText);
        O0(deliveryDestinationFragment, editText, false, 2, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y0(DeliveryDestinationFragment deliveryDestinationFragment, ClearEditTextView clearEditTextView, boolean z) {
        C1346t.c(clearEditTextView);
        deliveryDestinationFragment.R0(clearEditTextView);
        return G.a;
    }

    public final void Q0(R5 r5) {
        C1346t.f(r5, "<set-?>");
        this.binding = r5;
    }

    public final R5 d0() {
        R5 r5 = this.binding;
        if (r5 != null) {
            return r5;
        }
        C1346t.w("binding");
        return null;
    }

    public final p066w8.d e0() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final U f0() {
        U u = this.gaTracker;
        if (u != null) {
            return u;
        }
        C1346t.w("gaTracker");
        return null;
    }

    public final C1741h3 g0() {
        C1741h3 c1741h3 = this.sharedActionCreator;
        if (c1741h3 != null) {
            return c1741h3;
        }
        C1346t.w("sharedActionCreator");
        return null;
    }

    public final PhotoScreenStore h0() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        LiveData<PhotoAddressResponse> liveDataA2 = h0().A2();
        m viewLifecycleOwner = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA2, viewLifecycleOwner, new l() { // from class: aa.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.j0(this.a, (PhotoAddressResponse) obj);
            }
        });
        LiveData<i> liveDataW3 = h0().w3();
        m viewLifecycleOwner2 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataW3, viewLifecycleOwner2, new l() { // from class: aa.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.m0(this.a, (i) obj);
            }
        });
        LiveData<B8.b> liveDataA = h0().a();
        m viewLifecycleOwner3 = getViewLifecycleOwner();
        C1346t.e(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        C1960z0.z(liveDataA, viewLifecycleOwner3, new l() { // from class: aa.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.n0(this.a, (b) obj);
            }
        });
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C1346t.f(inflater, "inflater");
        Q0((R5) androidx.databinding.f.e(inflater, R.layout.fragment_payment_delivery_target, container, false));
        f0().w1("Onlinephoto_Change_ShippingAddress");
        w7.d dVar = w7.d.a;
        Context contextRequireContext = requireContext();
        C1346t.e(contextRequireContext, "requireContext(...)");
        dVar.k(contextRequireContext, w7.b.t1);
        return d0().o();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        C1346t.f(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        OlcToolbar toolbar = d0().L;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new c(view));
        final ClearEditTextView clearEditTextView = d0().z;
        clearEditTextView.setFocusChange(new l() { // from class: aa.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.D0(this.a, clearEditTextView, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView.setAfterTextFixed(new l() { // from class: aa.i
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.E0(this.a, clearEditTextView, (String) obj);
            }
        });
        final ClearEditTextView clearEditTextView2 = d0().y;
        clearEditTextView2.setFocusChange(new l() { // from class: aa.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.I0(this.a, clearEditTextView2, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView2.setAfterTextFixed(new l() { // from class: aa.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.J0(this.a, clearEditTextView2, (String) obj);
            }
        });
        final ClearEditTextView clearEditTextView3 = d0().A;
        clearEditTextView3.setFocusChange(new l() { // from class: aa.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.K0(this.a, clearEditTextView3, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView3.setAfterTextFixed(new l() { // from class: aa.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.L0(this.a, clearEditTextView3, (String) obj);
            }
        });
        TextView textAddressAutoEntry = d0().G;
        C1346t.e(textAddressAutoEntry, "textAddressAutoEntry");
        textAddressAutoEntry.setOnClickListener(new a());
        ClearEditTextView clearEditTextView4 = d0().C;
        clearEditTextView4.setFocusChange(new l() { // from class: aa.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.q0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView4.setAfterTextFixed(new l() { // from class: aa.o
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.r0(this.a, (String) obj);
            }
        });
        ClearEditTextView clearEditTextView5 = d0().D;
        clearEditTextView5.setFocusChange(new l() { // from class: aa.p
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.s0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView5.setAfterTextFixed(new l() { // from class: aa.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.u0(this.a, (String) obj);
            }
        });
        final EditText editText = d0().E;
        editText.setOnTouchListener(new View.OnTouchListener() { // from class: aa.x
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return DeliveryDestinationFragment.v0(this.a, editText, view2, motionEvent);
            }
        });
        C1346t.c(editText);
        editText.addTextChangedListener(new d(editText));
        final ClearEditTextView clearEditTextView6 = d0().x;
        clearEditTextView6.setFocusChange(new l() { // from class: aa.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.y0(this.a, clearEditTextView6, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView6.setAfterTextFixed(new l() { // from class: aa.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.A0(this.a, clearEditTextView6, (String) obj);
            }
        });
        final ClearEditTextView clearEditTextView7 = d0().w;
        clearEditTextView7.setFocusChange(new l() { // from class: aa.A
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.B0(this.a, clearEditTextView7, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView7.setAfterTextFixed(new l() { // from class: aa.B
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.C0(this.a, clearEditTextView7, (String) obj);
            }
        });
        final ClearEditTextView clearEditTextView8 = d0().B;
        clearEditTextView8.setFocusChange(new l() { // from class: aa.C
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.F0(this.a, ((Boolean) obj).booleanValue());
            }
        });
        clearEditTextView8.setEditorAction(new l() { // from class: aa.g
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.G0(this.a, clearEditTextView8, ((Integer) obj).intValue());
            }
        });
        clearEditTextView8.setAfterTextFixed(new l() { // from class: aa.h
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return DeliveryDestinationFragment.H0(this.a, (String) obj);
            }
        });
        TextView textNext = d0().I;
        C1346t.e(textNext, "textNext");
        textNext.setOnClickListener(new b(view));
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/photo/purchase/DeliveryDestinationFragment$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lza/G;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements TextWatcher {
        final /* synthetic */ EditText b;

        public d(EditText editText) {
            this.b = editText;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            String.valueOf(s);
            DeliveryDestinationFragment deliveryDestinationFragment = DeliveryDestinationFragment.this;
            C1346t.c(this.b);
            DeliveryDestinationFragment.O0(deliveryDestinationFragment, this.b, false, 2, null);
            DeliveryDestinationFragment.this.c0();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }
    }
}
