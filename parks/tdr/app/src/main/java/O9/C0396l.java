package O9;

import U7.C1939o0;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Suspension;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import x7.D6;

/* JADX INFO: renamed from: O9.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FacilitySuspensionView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0006\u0010\rJ%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"LO9/l;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "LO7/l;", "facilityCategory", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Suspension;", "suspensionList", "(Landroid/content/Context;LO7/l;Ljava/util/List;)V", "Lza/G;", "b", "(LO7/l;Ljava/util/List;)V", "Lx7/D6;", "a", "Lx7/D6;", "binding", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0396l extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final D6 binding;

    /* JADX INFO: renamed from: O9.l$a */
    /* JADX INFO: compiled from: FacilitySuspensionView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[O7.l.values().length];
            try {
                iArr[O7.l.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O7.l.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O7.l.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[O7.l.e.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[O7.l.f.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[O7.l.g.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    public /* synthetic */ C0396l(Context context, AttributeSet attributeSet, int i, C1338k c1338k) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    private final void b(O7.l facilityCategory, List<? extends Suspension> suspensionList) {
        int i;
        switch (a.a[facilityCategory.ordinal()]) {
            case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                i = R.string.label_category_attraction;
                break;
            case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                i = R.string.label_shows_and_parades;
                break;
            case 3:
                i = R.string.label_park_info_greeting;
                break;
            case 4:
                i = R.string.label_category_shop;
                break;
            case 5:
                i = R.string.label_category_restaurant;
                break;
            case 6:
                i = R.string.label_category_service_spot;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.binding.x.setText(i);
        TextView facilityTypeText = this.binding.x;
        C1346t.e(facilityTypeText, "facilityTypeText");
        facilityTypeText.setVisibility(0);
        LinearLayout facilitySuspensionsLayout = this.binding.w;
        C1346t.e(facilitySuspensionsLayout, "facilitySuspensionsLayout");
        C1939o0.A(suspensionList, facilitySuspensionsLayout, new Ka.l() { // from class: O9.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C0396l.c(this.a, (Suspension) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0394j c(C0396l c0396l, Suspension it) {
        C1346t.f(it, "it");
        Context context = c0396l.getContext();
        C1346t.e(context, "getContext(...)");
        return new C0394j(context, it);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0396l(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C1346t.f(context, "context");
        D6 d6D = D6.D(LayoutInflater.from(context), this, true);
        C1346t.e(d6D, "inflate(...)");
        this.binding = d6D;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0396l(Context context, O7.l facilityCategory, List<? extends Suspension> suspensionList) {
        this(context, null, 2, 0 == true ? 1 : 0);
        C1346t.f(context, "context");
        C1346t.f(facilityCategory, "facilityCategory");
        C1346t.f(suspensionList, "suspensionList");
        b(facilityCategory, suspensionList);
    }
}
