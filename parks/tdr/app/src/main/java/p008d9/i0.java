package p008d9;

import U7.c1;
import U7.d1;
import U7.e1;
import Ua.s;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardEntitlementV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p8.a;
import x7.N1;

/* JADX INFO: compiled from: FastPassTicketView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R.\u0010\u001e\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR.\u0010&\u001a\u0004\u0018\u00010\u001f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u001f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R.\u0010.\u001a\u0004\u0018\u00010'2\b\u0010\u0017\u001a\u0004\u0018\u00010'8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00063"}, d2 = {"Ld9/i0;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "y", "Z", "getNeedNextSelectionTime", "()Z", "setNeedNextSelectionTime", "(Z)V", "needNextSelectionTime", "z", "getNeedRedemption", "setNeedRedemption", "needRedemption", "Lp8/a;", "value", "A", "Lp8/a;", "getFastPassTicket", "()Lp8/a;", "setFastPassTicket", "(Lp8/a;)V", "fastPassTicket", "LU7/a;", "B", "LU7/a;", "getContentEntitlementInfo", "()LU7/a;", "setContentEntitlementInfo", "(LU7/a;)V", "contentEntitlementInfo", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardEntitlementV3;", "C", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardEntitlementV3;", "getFastPassNonStandardEntitlement", "()Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardEntitlementV3;", "setFastPassNonStandardEntitlement", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardEntitlementV3;)V", "fastPassNonStandardEntitlement", "Lx7/N1;", "D", "Lx7/N1;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class i0 extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private a fastPassTicket;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private U7.a contentEntitlementInfo;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlement;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final N1 binding;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private boolean needNextSelectionTime;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private boolean needRedemption;

    public /* synthetic */ i0(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final U7.a getContentEntitlementInfo() {
        return this.contentEntitlementInfo;
    }

    public final FastPassNonStandardEntitlementV3 getFastPassNonStandardEntitlement() {
        return this.fastPassNonStandardEntitlement;
    }

    public final a getFastPassTicket() {
        return this.fastPassTicket;
    }

    public final boolean getNeedNextSelectionTime() {
        return this.needNextSelectionTime;
    }

    public final boolean getNeedRedemption() {
        return this.needRedemption;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00de  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void setContentEntitlementInfo(U7.a aVar) {
        boolean z;
        if (aVar == null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.contentEntitlementInfo = aVar;
        String strGi = aVar.Gi();
        TextView textView = this.binding.x;
        if (strGi == null || strGi.length() <= 0) {
            strGi = getContext().getString(R.string.label_fastpass_nickname_empty);
            C1346t.c(strGi);
        }
        textView.setText(strGi);
        List<String> listN = C1321q.n(aVar.Xj(), aVar.oe());
        ArrayList arrayList = new ArrayList();
        for (String str : listN) {
            if (str != null) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!s.i0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        String string = getContext().getString(R.string.label_fast_pass_age_and_ticket_separator);
        C1346t.e(string, "getString(...)");
        String strV0 = C1321q.v0(arrayList2, string, null, null, 0, null, null, 62, null);
        TextView description = this.binding.w;
        C1346t.e(description, "description");
        d1.j(description, strV0);
        this.binding.A.setText(c1.f(aVar.eh()));
        Date dateZ9 = aVar.z9();
        Date date = new Date();
        TextView nextSelectionTime = this.binding.y;
        C1346t.e(nextSelectionTime, "nextSelectionTime");
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        d1.j(nextSelectionTime, aVar.sh(context));
        TextView nextSelectionTime2 = this.binding.y;
        C1346t.e(nextSelectionTime2, "nextSelectionTime");
        if (dateZ9 != null) {
            z = dateZ9.after(date) && this.needNextSelectionTime;
        }
        nextSelectionTime2.setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setFastPassNonStandardEntitlement(FastPassNonStandardEntitlementV3 fastPassNonStandardEntitlementV3) {
        if (fastPassNonStandardEntitlementV3 == null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.fastPassNonStandardEntitlement = fastPassNonStandardEntitlementV3;
        String strGi = fastPassNonStandardEntitlementV3.Gi();
        TextView textView = this.binding.x;
        if (strGi == null || strGi.length() <= 0) {
            strGi = getContext().getString(R.string.label_fastpass_nickname_empty);
            C1346t.c(strGi);
        }
        textView.setText(strGi);
        List<String> listN = C1321q.n(fastPassNonStandardEntitlementV3.Xj(), fastPassNonStandardEntitlementV3.oe());
        ArrayList arrayList = new ArrayList();
        for (String str : listN) {
            if (str != null) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!s.i0((String) obj)) {
                arrayList2.add(obj);
            }
        }
        String string = getContext().getString(R.string.label_fast_pass_age_and_ticket_separator);
        C1346t.e(string, "getString(...)");
        String strV0 = C1321q.v0(arrayList2, string, null, null, 0, null, null, 62, null);
        TextView description = this.binding.w;
        C1346t.e(description, "description");
        d1.j(description, strV0);
        this.binding.A.setText(c1.f(fastPassNonStandardEntitlementV3.eh()));
        TextView nextSelectionTime = this.binding.y;
        C1346t.e(nextSelectionTime, "nextSelectionTime");
        nextSelectionTime.setVisibility(8);
        TextView redemption = this.binding.z;
        C1346t.e(redemption, "redemption");
        redemption.setVisibility(this.needRedemption ? 0 : 8);
        this.binding.z.setText(getContext().getString(R.string.label_fastpass_nonstandard_redemption, Integer.valueOf(fastPassNonStandardEntitlementV3.fn())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setFastPassTicket(a aVar) {
        String strE;
        if (aVar == null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.fastPassTicket = aVar;
        TicketInfoV7 ticketInfoV7Bn = aVar.g().bn();
        String strGi = ticketInfoV7Bn != null ? ticketInfoV7Bn.Gi() : null;
        TextView textView = this.binding.x;
        if (strGi == null || strGi.length() <= 0) {
            strGi = getContext().getString(R.string.label_fastpass_nickname_empty);
            C1346t.c(strGi);
        }
        textView.setText(strGi);
        TextView description = this.binding.w;
        C1346t.e(description, "description");
        TicketInfoV7 ticketInfoV7Bn2 = aVar.g().bn();
        if (ticketInfoV7Bn2 != null) {
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            strE = e1.e(ticketInfoV7Bn2, context);
        } else {
            strE = null;
        }
        d1.j(description, strE);
        TextView textView2 = this.binding.A;
        TicketInfoV7 ticketInfoV7Bn3 = aVar.g().bn();
        textView2.setText(ticketInfoV7Bn3 != null ? e1.f(ticketInfoV7Bn3) : null);
        if (!aVar.b()) {
            TextView nextSelectionTime = this.binding.y;
            C1346t.e(nextSelectionTime, "nextSelectionTime");
            nextSelectionTime.setVisibility(8);
        } else {
            TextView nextSelectionTime2 = this.binding.y;
            C1346t.e(nextSelectionTime2, "nextSelectionTime");
            Context context2 = getContext();
            C1346t.e(context2, "getContext(...)");
            d1.j(nextSelectionTime2, aVar.e(context2));
        }
    }

    public final void setNeedNextSelectionTime(boolean z) {
        this.needNextSelectionTime = z;
    }

    public final void setNeedRedemption(boolean z) {
        this.needRedemption = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.needNextSelectionTime = true;
        N1 n1D = N1.D(LayoutInflater.from(context), this, true);
        C1346t.e(n1D, "inflate(...)");
        this.binding = n1D;
    }
}
