package jp.tokyodisneyresort.portalapp.ui.details;

import U7.C1908E0;
import U7.C1952v;
import U7.a1;
import U7.d1;
import U7.r1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhotoOperatingV5;
import jp.tokyodisneyresort.portalapp.ui.common.AllNightDayOperationTimeLayoutView;
import jp.tokyodisneyresort.portalapp.ui.common.OperationTimeLayoutView;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.p3;

/* JADX INFO: compiled from: SnapPhotoDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/details/C0;", "Ljp/tokyodisneyresort/portalapp/ui/details/u;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoOperatingV5;", "operating", "Landroid/view/View;", "V", "(Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoOperatingV5;)Landroid/view/View;", "LP7/a;", "facilityInfo", "", "isLoggedIn", "isInPark", "Lg8/a;", "openState", "Lza/G;", "u", "(LP7/a;ZZLg8/a;)V", "Lx7/p3;", "z", "Lx7/p3;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0 extends AbstractC1127u {

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final p3 binding;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            C0.this.getOnMapButtonClickListener().invoke();
        }
    }

    public /* synthetic */ C0(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View T(C0 c0, SnapPhotoOperatingV5 it) {
        C1346t.f(it, "it");
        return AbstractC1127u.x(c0, new AllNightDayOperationTimeLayoutView.AllNightDayOperationTimeLayoutDate(it.dn(), it.Zm(), it.en(), a1.o(it) ? R.color.b4 : R.color.g3), it.bn(), 0, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View U(C0 c0, SnapPhotoOperatingV5 it) {
        C1346t.f(it, "it");
        return c0.V(it);
    }

    private final View V(SnapPhotoOperatingV5 operating) {
        View viewInflate = getLayoutInflater().inflate(R.layout.layout_guide_time, (ViewGroup) this, false);
        OperationTimeLayoutView operationTimeLayoutView = (OperationTimeLayoutView) viewInflate.findViewById(R.id.operation_time_layout);
        Date dateDn = operating.dn();
        String string = operationTimeLayoutView.getContext().getString(R.string.label_time);
        C1346t.e(string, "getString(...)");
        String strA = jp.tokyodisneyresort.portalapp.utils.M.a(dateDn, string);
        Context context = operationTimeLayoutView.getContext();
        C1346t.e(context, "getContext(...)");
        operationTimeLayoutView.d(strA, a1.a(operating, context), operating.en(), a1.o(operating) ? R.color.b4 : R.color.g3);
        View viewFindViewById = viewInflate.findViewById(R.id.guide_label_text);
        C1346t.e(viewFindViewById, "findViewById(...)");
        d1.j((TextView) viewFindViewById, operating.bn());
        C1346t.e(viewInflate, "apply(...)");
        return viewInflate;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0167  */
    @Override // jp.tokyodisneyresort.portalapp.ui.details.AbstractC1127u
    public void u(P7.a facilityInfo, boolean isLoggedIn, boolean isInPark, g8.a openState) {
        boolean z;
        boolean z2;
        C1346t.f(facilityInfo, "facilityInfo");
        C1346t.f(openState, "openState");
        SnapPhoto snapPhoto = (SnapPhoto) facilityInfo;
        boolean zM = C1952v.m(snapPhoto, openState);
        Button buttonMap = this.binding.x;
        C1346t.e(buttonMap, "buttonMap");
        buttonMap.setVisibility(C1908E0.b(snapPhoto) ? 0 : 8);
        Button buttonMap2 = this.binding.x;
        C1346t.e(buttonMap2, "buttonMap");
        buttonMap2.setOnClickListener(new a());
        LinearLayout menuButtonContainer = this.binding.B;
        C1346t.e(menuButtonContainer, "menuButtonContainer");
        LinearLayout menuButtonContainer2 = this.binding.B;
        C1346t.e(menuButtonContainer2, "menuButtonContainer");
        menuButtonContainer.setVisibility(r1.a(menuButtonContainer2) ? 0 : 8);
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        String strH = a1.h(snapPhoto, context, zM, null, 4, null);
        TextView textOperatingStatus = this.binding.H;
        C1346t.e(textOperatingStatus, "textOperatingStatus");
        d1.j(textOperatingStatus, strH);
        TextView standByTime = this.binding.E;
        C1346t.e(standByTime, "standByTime");
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        d1.j(standByTime, a1.d(snapPhoto, context2, zM, null, 4, null));
        boolean zA = openState.a(snapPhoto.K6());
        List<SnapPhotoOperatingV5> listB = a1.b(snapPhoto, zM);
        if (listB != null && listB.isEmpty()) {
            z = false;
            break;
        }
        Iterator<T> it = listB.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (((SnapPhotoOperatingV5) it.next()).an() != O7.L.c) {
                z = true;
                break;
            }
        }
        this.binding.A.setDividerDrawable((zA || z) ? androidx.core.content.a.e(getContext(), R.drawable.divider_16dp) : androidx.core.content.a.e(getContext(), R.drawable.divider_8dp));
        if (zA) {
            LinearLayout layoutGuideTime = this.binding.A;
            C1346t.e(layoutGuideTime, "layoutGuideTime");
        } else {
            LinearLayout layoutGuideTime2 = this.binding.A;
            C1346t.e(layoutGuideTime2, "layoutGuideTime");
        }
        LinearLayout layoutGuideTime3 = this.binding.A;
        C1346t.e(layoutGuideTime3, "layoutGuideTime");
        LinearLayout layoutGuideTime4 = this.binding.A;
        C1346t.e(layoutGuideTime4, "layoutGuideTime");
        layoutGuideTime3.setVisibility(r1.a(layoutGuideTime4) ? 0 : 8);
        TextView textSnapPhotoStatus = this.binding.J;
        C1346t.e(textSnapPhotoStatus, "textSnapPhotoStatus");
        Context context3 = getContext();
        C1346t.e(context3, "getContext(...)");
        d1.j(textSnapPhotoStatus, a1.l(snapPhoto, context3, zM));
        LinearLayout standByTimeLayout = this.binding.F;
        C1346t.e(standByTimeLayout, "standByTimeLayout");
        LinearLayout standByTimeLayout2 = this.binding.F;
        C1346t.e(standByTimeLayout2, "standByTimeLayout");
        standByTimeLayout.setVisibility(r1.a(standByTimeLayout2) ? 0 : 8);
        TextView textAllNightDay = this.binding.G;
        C1346t.e(textAllNightDay, "textAllNightDay");
        if (zA) {
            LinearLayout layoutGuideTime5 = this.binding.A;
            C1346t.e(layoutGuideTime5, "layoutGuideTime");
            z2 = r1.a(layoutGuideTime5);
        }
        textAllNightDay.setVisibility(z2 ? 0 : 8);
        LinearLayout overviewLayout = this.binding.D;
        C1346t.e(overviewLayout, "overviewLayout");
        LinearLayout overviewLayout2 = this.binding.D;
        C1346t.e(overviewLayout2, "overviewLayout");
        overviewLayout.setVisibility(r1.a(overviewLayout2) ? 0 : 8);
        TextView notesText = this.binding.C;
        C1346t.e(notesText, "notesText");
        O(snapPhoto, notesText);
        getGaTracker().w1("Facility_Detail_SnapPhoto_" + snapPhoto.Zm());
        w7.d dVar = w7.d.a;
        Context context4 = getContext();
        C1346t.e(context4, "getContext(...)");
        dVar.k(context4, w7.b.g1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.binding = androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_snapphoto_detail, this, true);
    }
}
