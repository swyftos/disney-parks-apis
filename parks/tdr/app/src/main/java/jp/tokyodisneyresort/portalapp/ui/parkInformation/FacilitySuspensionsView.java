package jp.tokyodisneyresort.portalapp.ui.parkInformation;

import Ba.a;
import O7.N;
import O7.l;
import O9.C0396l;
import U7.C1952v;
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
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.F1;

/* JADX INFO: compiled from: FacilitySuspensionsView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/parkInformation/FacilitySuspensionsView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "LO7/l;", "facilityCategory", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Suspension;", "suspensionList", "LO9/l;", "n", "(LO7/l;Ljava/util/List;)LO9/l;", "LO7/N;", "parkType", "Lza/G;", "m", "(LO7/N;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "facilitySuspensionResponse", "o", "(LO7/N;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;)V", "Lx7/F1;", "a", "Lx7/F1;", "binding", "b", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class FacilitySuspensionsView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final F1 binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private FacilitySuspensionResponse facilitySuspensionResponse;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacilitySuspensionsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
        F1 f1D = F1.D(LayoutInflater.from(context), this, true);
        C1346t.e(f1D, "inflate(...)");
        this.binding = f1D;
        setOrientation(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable A(Suspension suspension) {
        return suspension.getName();
    }

    private final C0396l n(l facilityCategory, List<? extends Suspension> suspensionList) {
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        return new C0396l(context, facilityCategory, suspensionList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable p(Suspension suspension) {
        return suspension.cn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable q(Suspension suspension) {
        return suspension.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable r(Suspension suspension) {
        return suspension.cn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable s(Suspension suspension) {
        return suspension.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable t(Suspension suspension) {
        return suspension.cn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable u(Suspension suspension) {
        return suspension.cn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable v(Suspension suspension) {
        return suspension.getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable w(Suspension suspension) {
        return suspension.cn();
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
        return suspension.cn();
    }

    public final void m(N parkType) {
        C1346t.f(parkType, "parkType");
        o(parkType, this.facilitySuspensionResponse);
    }

    public final void o(N parkType, FacilitySuspensionResponse facilitySuspensionResponse) {
        C1346t.f(parkType, "parkType");
        this.facilitySuspensionResponse = facilitySuspensionResponse;
        this.binding.w.removeAllViews();
        if (facilitySuspensionResponse != null) {
            G g = null;
            if (C1952v.l(facilitySuspensionResponse, parkType)) {
                facilitySuspensionResponse = null;
            }
            if (facilitySuspensionResponse != null) {
                LinearLayout facilitySuspensionsLayout = this.binding.w;
                C1346t.e(facilitySuspensionsLayout, "facilitySuspensionsLayout");
                facilitySuspensionsLayout.setVisibility(0);
                TextView noFacilitySuspensionsText = this.binding.x;
                C1346t.e(noFacilitySuspensionsText, "noFacilitySuspensionsText");
                noFacilitySuspensionsText.setVisibility(8);
                W wZm = facilitySuspensionResponse.Zm();
                ArrayList arrayList = new ArrayList();
                for (Object obj : wZm) {
                    if (((Suspension) obj).K6() == parkType) {
                        arrayList.add(obj);
                    }
                }
                List<? extends Suspension> listT0 = C1321q.T0(arrayList, a.b(new Ka.l() { // from class: O9.m
                    @Override // Ka.l
                    public final Object invoke(Object obj2) {
                        return FacilitySuspensionsView.t((Suspension) obj2);
                    }
                }, new Ka.l() { // from class: O9.r
                    @Override // Ka.l
                    public final Object invoke(Object obj2) {
                        return FacilitySuspensionsView.y((Suspension) obj2);
                    }
                }));
                if (listT0.isEmpty()) {
                    listT0 = null;
                }
                if (listT0 != null) {
                    this.binding.w.addView(n(l.b, listT0));
                }
                W wAn = facilitySuspensionResponse.an();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : wAn) {
                    if (((Suspension) obj2).K6() == parkType) {
                        arrayList2.add(obj2);
                    }
                }
                List<? extends Suspension> listT1 = C1321q.T0(arrayList2, a.b(new Ka.l() { // from class: O9.s
                    @Override // Ka.l
                    public final Object invoke(Object obj3) {
                        return FacilitySuspensionsView.z((Suspension) obj3);
                    }
                }, new Ka.l() { // from class: O9.t
                    @Override // Ka.l
                    public final Object invoke(Object obj3) {
                        return FacilitySuspensionsView.A((Suspension) obj3);
                    }
                }));
                if (listT1.isEmpty()) {
                    listT1 = null;
                }
                if (listT1 != null) {
                    this.binding.w.addView(n(l.c, listT1));
                }
                W wEn = facilitySuspensionResponse.en();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : wEn) {
                    if (((Suspension) obj3).K6() == parkType) {
                        arrayList3.add(obj3);
                    }
                }
                List<? extends Suspension> listT2 = C1321q.T0(arrayList3, a.b(new Ka.l() { // from class: O9.u
                    @Override // Ka.l
                    public final Object invoke(Object obj4) {
                        return FacilitySuspensionsView.p((Suspension) obj4);
                    }
                }, new Ka.l() { // from class: O9.v
                    @Override // Ka.l
                    public final Object invoke(Object obj4) {
                        return FacilitySuspensionsView.q((Suspension) obj4);
                    }
                }));
                if (listT2.isEmpty()) {
                    listT2 = null;
                }
                if (listT2 != null) {
                    this.binding.w.addView(n(l.e, listT2));
                }
                W wCn = facilitySuspensionResponse.cn();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : wCn) {
                    if (((Suspension) obj4).K6() == parkType) {
                        arrayList4.add(obj4);
                    }
                }
                List<? extends Suspension> listT3 = C1321q.T0(arrayList4, a.b(new Ka.l() { // from class: O9.w
                    @Override // Ka.l
                    public final Object invoke(Object obj5) {
                        return FacilitySuspensionsView.r((Suspension) obj5);
                    }
                }, new Ka.l() { // from class: O9.x
                    @Override // Ka.l
                    public final Object invoke(Object obj5) {
                        return FacilitySuspensionsView.s((Suspension) obj5);
                    }
                }));
                if (listT3.isEmpty()) {
                    listT3 = null;
                }
                if (listT3 != null) {
                    this.binding.w.addView(n(l.f, listT3));
                }
                W wBn = facilitySuspensionResponse.bn();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj5 : wBn) {
                    if (((Suspension) obj5).K6() == parkType) {
                        arrayList5.add(obj5);
                    }
                }
                List<? extends Suspension> listT4 = C1321q.T0(arrayList5, a.b(new Ka.l() { // from class: O9.n
                    @Override // Ka.l
                    public final Object invoke(Object obj6) {
                        return FacilitySuspensionsView.u((Suspension) obj6);
                    }
                }, new Ka.l() { // from class: O9.o
                    @Override // Ka.l
                    public final Object invoke(Object obj6) {
                        return FacilitySuspensionsView.v((Suspension) obj6);
                    }
                }));
                if (listT4.isEmpty()) {
                    listT4 = null;
                }
                if (listT4 != null) {
                    this.binding.w.addView(n(l.d, listT4));
                }
                W wDn = facilitySuspensionResponse.dn();
                ArrayList arrayList6 = new ArrayList();
                for (Object obj6 : wDn) {
                    if (((Suspension) obj6).K6() == parkType) {
                        arrayList6.add(obj6);
                    }
                }
                List<? extends Suspension> listT5 = C1321q.T0(arrayList6, a.b(new Ka.l() { // from class: O9.p
                    @Override // Ka.l
                    public final Object invoke(Object obj7) {
                        return FacilitySuspensionsView.w((Suspension) obj7);
                    }
                }, new Ka.l() { // from class: O9.q
                    @Override // Ka.l
                    public final Object invoke(Object obj7) {
                        return FacilitySuspensionsView.x((Suspension) obj7);
                    }
                }));
                if (listT5.isEmpty()) {
                    listT5 = null;
                }
                if (listT5 != null) {
                    this.binding.w.addView(n(l.g, listT5));
                    g = G.a;
                }
                if (g != null) {
                    return;
                }
            }
        }
        LinearLayout facilitySuspensionsLayout2 = this.binding.w;
        C1346t.e(facilitySuspensionsLayout2, "facilitySuspensionsLayout");
        facilitySuspensionsLayout2.setVisibility(8);
        TextView noFacilitySuspensionsText2 = this.binding.x;
        C1346t.e(noFacilitySuspensionsText2, "noFacilitySuspensionsText");
        noFacilitySuspensionsText2.setVisibility(0);
    }
}
