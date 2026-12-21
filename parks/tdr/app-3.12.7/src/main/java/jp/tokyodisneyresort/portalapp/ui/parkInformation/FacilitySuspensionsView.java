package jp.tokyodisneyresort.portalapp.ui.parkInformation;

import Ba.a;
import Ka.l;
import L7.EnumC1451l;
import L7.N;
import N9.C1670l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import io.realm.W;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse;
import jp.tokyodisneyresort.portalapp.domain.data.Suspension;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.FacilitySuspensionsView;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p256t7.D1;
import p311xa.C5750w;
import p337za.G;

/* JADX INFO: compiled from: FacilitySuspensionsView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/parkInformation/FacilitySuspensionsView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "LL7/l;", "facilityCategory", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Suspension;", "suspensionList", "LN9/l;", "n", "(LL7/l;Ljava/util/List;)LN9/l;", "LL7/N;", "parkType", "Lza/G;", "m", "(LL7/N;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "facilitySuspensionResponse", "o", "(LL7/N;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;)V", "Lt7/D1;", "a", "Lt7/D1;", "binding", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FacilitySuspensionsView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final D1 binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private FacilitySuspensionResponse facilitySuspensionResponse;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacilitySuspensionsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4448t.f(context, "context");
        D1 d1D = D1.D(LayoutInflater.from(context), this, true);
        C4448t.e(d1D, "inflate(...)");
        this.binding = d1D;
        setOrientation(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable A(Suspension suspension) {
        return suspension.getName();
    }

    private final C1670l n(EnumC1451l facilityCategory, List<? extends Suspension> suspensionList) {
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        return new C1670l(context, facilityCategory, suspensionList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable p(Suspension suspension) {
        return suspension.In();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable q(Suspension suspension) {
        return suspension.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable r(Suspension suspension) {
        return suspension.In();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable s(Suspension suspension) {
        return suspension.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable t(Suspension suspension) {
        return suspension.In();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable u(Suspension suspension) {
        return suspension.In();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable v(Suspension suspension) {
        return suspension.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable w(Suspension suspension) {
        return suspension.In();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable x(Suspension suspension) {
        return suspension.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable y(Suspension suspension) {
        return suspension.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable z(Suspension suspension) {
        return suspension.In();
    }

    public final void m(N parkType) {
        C4448t.f(parkType, "parkType");
        o(parkType, this.facilitySuspensionResponse);
    }

    public final void o(N parkType, FacilitySuspensionResponse facilitySuspensionResponse) {
        C4448t.f(parkType, "parkType");
        this.facilitySuspensionResponse = facilitySuspensionResponse;
        this.binding.f52001w.removeAllViews();
        if (facilitySuspensionResponse != null) {
            G g10 = null;
            if (C5750w.l(facilitySuspensionResponse, parkType)) {
                facilitySuspensionResponse = null;
            }
            if (facilitySuspensionResponse != null) {
                LinearLayout facilitySuspensionsLayout = this.binding.f52001w;
                C4448t.e(facilitySuspensionsLayout, "facilitySuspensionsLayout");
                facilitySuspensionsLayout.setVisibility(0);
                TextView noFacilitySuspensionsText = this.binding.f52002x;
                C4448t.e(noFacilitySuspensionsText, "noFacilitySuspensionsText");
                noFacilitySuspensionsText.setVisibility(8);
                W<Suspension> wFn = facilitySuspensionResponse.Fn();
                ArrayList arrayList = new ArrayList();
                for (Suspension suspension : wFn) {
                    if (suspension.K6() == parkType) {
                        arrayList.add(suspension);
                    }
                }
                List<? extends Suspension> listT0 = C4423q.T0(arrayList, a.b(new l() { // from class: N9.m
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return FacilitySuspensionsView.t((Suspension) obj);
                    }
                }, new l() { // from class: N9.r
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return FacilitySuspensionsView.y((Suspension) obj);
                    }
                }));
                if (listT0.isEmpty()) {
                    listT0 = null;
                }
                if (listT0 != null) {
                    this.binding.f52001w.addView(n(EnumC1451l.ATTRACTION, listT0));
                }
                W<Suspension> wGn = facilitySuspensionResponse.Gn();
                ArrayList arrayList2 = new ArrayList();
                for (Suspension suspension2 : wGn) {
                    if (suspension2.K6() == parkType) {
                        arrayList2.add(suspension2);
                    }
                }
                List<? extends Suspension> listT1 = C4423q.T0(arrayList2, a.b(new l() { // from class: N9.s
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return FacilitySuspensionsView.z((Suspension) obj);
                    }
                }, new l() { // from class: N9.t
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return FacilitySuspensionsView.A((Suspension) obj);
                    }
                }));
                if (listT1.isEmpty()) {
                    listT1 = null;
                }
                if (listT1 != null) {
                    this.binding.f52001w.addView(n(EnumC1451l.ENTERTAINMENT, listT1));
                }
                W<Suspension> wKn = facilitySuspensionResponse.Kn();
                ArrayList arrayList3 = new ArrayList();
                for (Suspension suspension3 : wKn) {
                    if (suspension3.K6() == parkType) {
                        arrayList3.add(suspension3);
                    }
                }
                List<? extends Suspension> listT2 = C4423q.T0(arrayList3, a.b(new l() { // from class: N9.u
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return FacilitySuspensionsView.p((Suspension) obj);
                    }
                }, new l() { // from class: N9.v
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return FacilitySuspensionsView.q((Suspension) obj);
                    }
                }));
                if (listT2.isEmpty()) {
                    listT2 = null;
                }
                if (listT2 != null) {
                    this.binding.f52001w.addView(n(EnumC1451l.SHOP, listT2));
                }
                W<Suspension> wIn = facilitySuspensionResponse.In();
                ArrayList arrayList4 = new ArrayList();
                for (Suspension suspension4 : wIn) {
                    if (suspension4.K6() == parkType) {
                        arrayList4.add(suspension4);
                    }
                }
                List<? extends Suspension> listT3 = C4423q.T0(arrayList4, a.b(new l() { // from class: N9.w
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return FacilitySuspensionsView.r((Suspension) obj);
                    }
                }, new l() { // from class: N9.x
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return FacilitySuspensionsView.s((Suspension) obj);
                    }
                }));
                if (listT3.isEmpty()) {
                    listT3 = null;
                }
                if (listT3 != null) {
                    this.binding.f52001w.addView(n(EnumC1451l.RESTAURANT, listT3));
                }
                W<Suspension> wHn = facilitySuspensionResponse.Hn();
                ArrayList arrayList5 = new ArrayList();
                for (Suspension suspension5 : wHn) {
                    if (suspension5.K6() == parkType) {
                        arrayList5.add(suspension5);
                    }
                }
                List<? extends Suspension> listT4 = C4423q.T0(arrayList5, a.b(new l() { // from class: N9.n
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return FacilitySuspensionsView.u((Suspension) obj);
                    }
                }, new l() { // from class: N9.o
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return FacilitySuspensionsView.v((Suspension) obj);
                    }
                }));
                if (listT4.isEmpty()) {
                    listT4 = null;
                }
                if (listT4 != null) {
                    this.binding.f52001w.addView(n(EnumC1451l.GREETING, listT4));
                }
                W<Suspension> wJn = facilitySuspensionResponse.Jn();
                ArrayList arrayList6 = new ArrayList();
                for (Suspension suspension6 : wJn) {
                    if (suspension6.K6() == parkType) {
                        arrayList6.add(suspension6);
                    }
                }
                List<? extends Suspension> listT5 = C4423q.T0(arrayList6, a.b(new l() { // from class: N9.p
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return FacilitySuspensionsView.w((Suspension) obj);
                    }
                }, new l() { // from class: N9.q
                    @Override // Ka.l
                    public final Object invoke(Object obj) {
                        return FacilitySuspensionsView.x((Suspension) obj);
                    }
                }));
                if (listT5.isEmpty()) {
                    listT5 = null;
                }
                if (listT5 != null) {
                    this.binding.f52001w.addView(n(EnumC1451l.SERVICE_SPOT, listT5));
                    g10 = G.f62060a;
                }
                if (g10 != null) {
                    return;
                }
            }
        }
        LinearLayout facilitySuspensionsLayout2 = this.binding.f52001w;
        C4448t.e(facilitySuspensionsLayout2, "facilitySuspensionsLayout");
        facilitySuspensionsLayout2.setVisibility(8);
        TextView noFacilitySuspensionsText2 = this.binding.f52002x;
        C4448t.e(noFacilitySuspensionsText2, "noFacilitySuspensionsText");
        noFacilitySuspensionsText2.setVisibility(0);
    }
}
