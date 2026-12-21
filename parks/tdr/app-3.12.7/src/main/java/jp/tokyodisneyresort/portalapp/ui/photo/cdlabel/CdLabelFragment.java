package jp.tokyodisneyresort.portalapp.ui.photo.cdlabel;

import Ka.l;
import O1.d;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.f;
import androidx.p013lifecycle.InterfaceC2340m;
import androidx.p013lifecycle.LiveData;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.flux.stores.PhotoScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.photo.cdlabel.CdLabelFragment;
import p008a7.b;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.F5;
import p311xa.A0;
import p311xa.K;
import p337za.G;

/* JADX INFO: compiled from: CdLabelFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010 \u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/photo/cdlabel/CdLabelFragment;", "La7/b;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lza/G;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lt7/F5;", "b", "Lt7/F5;", "u", "()Lt7/F5;", "y", "(Lt7/F5;)V", "binding", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "c", "Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "w", "()Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/PhotoScreenStore;)V", "sharedStore", "Ls7/U;", "d", "Ls7/U;", "v", "()Ls7/U;", "setGaTracker", "(Ls7/U;)V", "gaTracker", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CdLabelFragment extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public F5 binding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public PhotoScreenStore sharedStore;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public U gaTracker;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            d.a(CdLabelFragment.this).R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x(CdLabelFragment cdLabelFragment, String str) {
        ImageView cdImage = cdLabelFragment.u().f52086w;
        C4448t.e(cdImage, "cdImage");
        K.i(cdImage, str, R$drawable.img_cd_large_noimage, null, null, false, 28, null);
        return G.f62060a;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        C4448t.f(inflater, "inflater");
        y((F5) f.e(inflater, R$layout.fragment_online_photo_cd_label, container, false));
        U.x1(v(), "Onlinephoto_CDLabelDesign", null, 2, null);
        C4877d c4877d = C4877d.f51552a;
        Context contextRequireContext = requireContext();
        C4448t.e(contextRequireContext, "requireContext(...)");
        c4877d.k(contextRequireContext, EnumC4875b.PHOTO_CD_LABEL);
        return u().o();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        C4448t.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        OlcToolbar toolbar = u().f52088y;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new a());
        LiveData<String> liveDataE2 = w().E2();
        InterfaceC2340m viewLifecycleOwner = getViewLifecycleOwner();
        C4448t.e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        A0.z(liveDataE2, viewLifecycleOwner, new l() { // from class: Q9.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return CdLabelFragment.x(this.f10211a, (String) obj);
            }
        });
    }

    public final F5 u() {
        F5 f10 = this.binding;
        if (f10 != null) {
            return f10;
        }
        C4448t.w("binding");
        return null;
    }

    public final U v() {
        U u10 = this.gaTracker;
        if (u10 != null) {
            return u10;
        }
        C4448t.w("gaTracker");
        return null;
    }

    public final PhotoScreenStore w() {
        PhotoScreenStore photoScreenStore = this.sharedStore;
        if (photoScreenStore != null) {
            return photoScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    public final void y(F5 f10) {
        C4448t.f(f10, "<set-?>");
        this.binding = f10;
    }
}
