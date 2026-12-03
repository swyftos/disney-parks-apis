package p052ra;

import O7.e;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.AvailablePark;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.k;

/* JADX INFO: compiled from: UseDateAndAvailableParkView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001a\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001e"}, d2 = {"Lra/J;", "Landroid/widget/TableRow;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ljava/util/Date;", "useDate", "Ljp/tokyodisneyresort/portalapp/domain/data/AvailablePark;", "availablePark", "Lza/G;", "a", "(Ljava/util/Date;Ljp/tokyodisneyresort/portalapp/domain/data/AvailablePark;)V", "", "isTdlLabelVisible", "isTdsLabelVisible", "b", "(Ljava/util/Date;ZZ)V", "Landroid/widget/TextView;", "Lza/k;", "getUseDateTextView", "()Landroid/widget/TextView;", "useDateTextView", "getTdlLabelTextView", "tdlLabelTextView", "c", "getTdsLabelTextView", "tdsLabelTextView", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class J extends TableRow {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final k useDateTextView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final k tdlLabelTextView;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final k tdsLabelTextView;

    /* JADX INFO: compiled from: UseDateAndAvailableParkView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[e.e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public /* synthetic */ J(Context context, AttributeSet attributeSet, int i, C1338k c1338k) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final TextView getTdlLabelTextView() {
        return (TextView) this.tdlLabelTextView.getValue();
    }

    private final TextView getTdsLabelTextView() {
        return (TextView) this.tdsLabelTextView.getValue();
    }

    private final TextView getUseDateTextView() {
        return (TextView) this.useDateTextView.getValue();
    }

    public final void a(Date useDate, AvailablePark availablePark) {
        C1346t.f(useDate, "useDate");
        C1346t.f(availablePark, "availablePark");
        TextView useDateTextView = getUseDateTextView();
        String string = getContext().getString(R.string.label_date_format_5);
        C1346t.e(string, "getString(...)");
        useDateTextView.setText(M.a(useDate, string));
        e eVarZm = availablePark.Zm();
        int i = eVarZm == null ? -1 : a.a[eVarZm.ordinal()];
        if (i != -1) {
            if (i == 1) {
                getTdlLabelTextView().setVisibility(0);
                getTdsLabelTextView().setVisibility(8);
            } else if (i == 2) {
                getTdlLabelTextView().setVisibility(8);
                getTdsLabelTextView().setVisibility(0);
            } else {
                if (i != 3 && i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                getTdlLabelTextView().setVisibility(0);
                getTdsLabelTextView().setVisibility(0);
            }
        }
    }

    public final void b(Date useDate, boolean isTdlLabelVisible, boolean isTdsLabelVisible) {
        C1346t.f(useDate, "useDate");
        TextView useDateTextView = getUseDateTextView();
        String string = getContext().getString(R.string.label_date_format_5);
        C1346t.e(string, "getString(...)");
        useDateTextView.setText(M.a(useDate, string));
        getTdlLabelTextView().setVisibility(isTdlLabelVisible ? 0 : 8);
        getTdsLabelTextView().setVisibility(isTdsLabelVisible ? 0 : 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
        this.useDateTextView = C1287j.e(this, R.id.text_use_date);
        this.tdlLabelTextView = C1287j.e(this, R.id.text_park_tdl);
        this.tdsLabelTextView = C1287j.e(this, R.id.text_park_tds);
        View.inflate(context, R.layout.custom_use_date_and_available_park, this);
    }
}
