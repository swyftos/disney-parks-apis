package N9;

import L7.EnumC1451l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.Suspension;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.B6;
import p311xa.C5738p0;

/* JADX INFO: renamed from: N9.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FacilitySuspensionView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0006\u0010\rJ%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"LN9/l;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "LL7/l;", "facilityCategory", "", "Ljp/tokyodisneyresort/portalapp/domain/data/Suspension;", "suspensionList", "(Landroid/content/Context;LL7/l;Ljava/util/List;)V", "Lza/G;", "b", "(LL7/l;Ljava/util/List;)V", "Lt7/B6;", "a", "Lt7/B6;", "binding", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1670l extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final B6 binding;

    /* JADX INFO: renamed from: N9.l$a */
    /* JADX INFO: compiled from: FacilitySuspensionView.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9337a;

        static {
            int[] iArr = new int[EnumC1451l.values().length];
            try {
                iArr[EnumC1451l.ATTRACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1451l.ENTERTAINMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1451l.GREETING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1451l.SHOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1451l.RESTAURANT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1451l.SERVICE_SPOT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f9337a = iArr;
        }
    }

    public /* synthetic */ C1670l(Context context, AttributeSet attributeSet, int i10, C4440k c4440k) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    private final void b(EnumC1451l facilityCategory, List<? extends Suspension> suspensionList) {
        int i10;
        switch (a.f9337a[facilityCategory.ordinal()]) {
            case 1:
                i10 = R$string.label_category_attraction;
                break;
            case 2:
                i10 = R$string.label_shows_and_parades;
                break;
            case 3:
                i10 = R$string.label_park_info_greeting;
                break;
            case 4:
                i10 = R$string.label_category_shop;
                break;
            case 5:
                i10 = R$string.label_category_restaurant;
                break;
            case p314y0.e.STRING_SET_FIELD_NUMBER /* 6 */:
                i10 = R$string.label_category_service_spot;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.binding.f51957x.setText(i10);
        TextView facilityTypeText = this.binding.f51957x;
        C4448t.e(facilityTypeText, "facilityTypeText");
        facilityTypeText.setVisibility(0);
        LinearLayout facilitySuspensionsLayout = this.binding.f51956w;
        C4448t.e(facilitySuspensionsLayout, "facilitySuspensionsLayout");
        C5738p0.A(suspensionList, facilitySuspensionsLayout, new Ka.l() { // from class: N9.k
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return C1670l.c(this.f9335a, (Suspension) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1668j c(C1670l c1670l, Suspension it) {
        C4448t.f(it, "it");
        Context context = c1670l.getContext();
        C4448t.e(context, "getContext(...)");
        return new C1668j(context, it);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1670l(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C4448t.f(context, "context");
        B6 b6D = B6.D(LayoutInflater.from(context), this, true);
        C4448t.e(b6D, "inflate(...)");
        this.binding = b6D;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1670l(Context context, EnumC1451l facilityCategory, List<? extends Suspension> suspensionList) {
        this(context, null, 2, 0 == true ? 1 : 0);
        C4448t.f(context, "context");
        C4448t.f(facilityCategory, "facilityCategory");
        C4448t.f(suspensionList, "suspensionList");
        b(facilityCategory, suspensionList);
    }
}
