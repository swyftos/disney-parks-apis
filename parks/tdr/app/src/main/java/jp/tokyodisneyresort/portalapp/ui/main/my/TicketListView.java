package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Comparator;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.ui.common.WrapContentHeightViewPager;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TicketListView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aRN\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u001c2\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010-\u001a\u0004\u0018\u00010&2\b\u0010\u001e\u001a\u0004\u0018\u00010&8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/TicketListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "I", "()V", "Ljp/tokyodisneyresort/portalapp/ui/common/WrapContentHeightViewPager;", "y", "Lza/k;", "getTicketListViewPager", "()Ljp/tokyodisneyresort/portalapp/ui/common/WrapContentHeightViewPager;", "ticketListViewPager", "Ljp/tokyodisneyresort/portalapp/ui/main/my/ShineAnimationLayout;", "z", "getShineLayout", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/ShineAnimationLayout;", "shineLayout", "Ljp/tokyodisneyresort/portalapp/ui/main/my/u4;", "A", "Ljp/tokyodisneyresort/portalapp/ui/main/my/u4;", "pagerAdapter", "Lkotlin/Function2;", "Ljava/util/Date;", "value", "B", "LKa/p;", "getOnClickTicketListener", "()LKa/p;", "setOnClickTicketListener", "(LKa/p;)V", "onClickTicketListener", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "C", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "getTicketGroup", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "setTicketGroup", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "ticketGroup", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class TicketListView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private u4 pagerAdapter;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private Ka.p<? super Date, ? super Integer, p079za.G> onClickTicketListener;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private TicketGroupV3 ticketGroup;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final p079za.k ticketListViewPager;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final p079za.k shineLayout;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            TicketInfoV7 ticketInfoV7Bn = ((TicketGroupTicketV3) t).bn();
            String strEh = ticketInfoV7Bn != null ? ticketInfoV7Bn.eh() : null;
            TicketInfoV7 ticketInfoV7Bn2 = ((TicketGroupTicketV3) t2).bn();
            return Ba.a.d(strEh, ticketInfoV7Bn2 != null ? ticketInfoV7Bn2.eh() : null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TicketListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G H(Date date, int i) {
        C1346t.f(date, "<unused var>");
        return p079za.G.a;
    }

    private final ShineAnimationLayout getShineLayout() {
        return (ShineAnimationLayout) this.shineLayout.getValue();
    }

    private final WrapContentHeightViewPager getTicketListViewPager() {
        return (WrapContentHeightViewPager) this.ticketListViewPager.getValue();
    }

    public final void I() {
        getShineLayout().G();
    }

    public final Ka.p<Date, Integer, p079za.G> getOnClickTicketListener() {
        return this.onClickTicketListener;
    }

    public final TicketGroupV3 getTicketGroup() {
        return this.ticketGroup;
    }

    public final void setOnClickTicketListener(Ka.p<? super Date, ? super Integer, p079za.G> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.onClickTicketListener, value)) {
            return;
        }
        this.onClickTicketListener = value;
        this.pagerAdapter.v(value);
    }

    public final void setTicketGroup(TicketGroupV3 ticketGroupV3) {
        io.realm.W wAn;
        io.realm.W wAn2;
        if (C1346t.a(this.ticketGroup, ticketGroupV3)) {
            return;
        }
        this.ticketGroup = ticketGroupV3;
        if (ticketGroupV3 != null && (wAn2 = ticketGroupV3.an()) != null) {
            getTicketListViewPager().setOffscreenPageLimit(wAn2.size());
        }
        if (ticketGroupV3 != null && (wAn = ticketGroupV3.an()) != null && wAn.size() > 1) {
            C1321q.A(wAn, new a());
        }
        this.pagerAdapter.w(ticketGroupV3);
    }

    public /* synthetic */ TicketListView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TicketListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.ticketListViewPager = C1287j.e(this, R.id.ticket_list_view_pager);
        this.shineLayout = C1287j.e(this, R.id.shine_layout);
        this.onClickTicketListener = new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.w4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return TicketListView.H((Date) obj, ((Integer) obj2).intValue());
            }
        };
        View.inflate(context, R.layout.custom_ticket_list, this);
        this.pagerAdapter = new u4(context);
        getTicketListViewPager().setAdapter(this.pagerAdapter);
    }
}
