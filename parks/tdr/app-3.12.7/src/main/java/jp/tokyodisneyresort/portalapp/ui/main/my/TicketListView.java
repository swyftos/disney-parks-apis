package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Comparator;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.ui.common.WrapContentHeightViewPager;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TicketListView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aRN\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u001c2\u0018\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R.\u0010-\u001a\u0004\u0018\u00010&2\b\u0010\u001e\u001a\u0004\u0018\u00010&8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/TicketListView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "J", "()V", "Ljp/tokyodisneyresort/portalapp/ui/common/WrapContentHeightViewPager;", "y", "Lza/k;", "getTicketListViewPager", "()Ljp/tokyodisneyresort/portalapp/ui/common/WrapContentHeightViewPager;", "ticketListViewPager", "Ljp/tokyodisneyresort/portalapp/ui/main/my/ShineAnimationLayout;", "z", "getShineLayout", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/ShineAnimationLayout;", "shineLayout", "Ljp/tokyodisneyresort/portalapp/ui/main/my/u4;", "A", "Ljp/tokyodisneyresort/portalapp/ui/main/my/u4;", "pagerAdapter", "Lkotlin/Function2;", "Ljava/util/Date;", "value", "B", "LKa/p;", "getOnClickTicketListener", "()LKa/p;", "setOnClickTicketListener", "(LKa/p;)V", "onClickTicketListener", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "C", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "getTicketGroup", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "setTicketGroup", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "ticketGroup", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TicketListView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private u4 pagerAdapter;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private Ka.p<? super Date, ? super Integer, p337za.G> onClickTicketListener;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private TicketGroupV3 ticketGroup;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final p337za.k ticketListViewPager;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final p337za.k shineLayout;

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            TicketInfoV7 ticketInfoV7Hn = ((TicketGroupTicketV3) t10).Hn();
            String strZh = ticketInfoV7Hn != null ? ticketInfoV7Hn.zh() : null;
            TicketInfoV7 ticketInfoV7Hn2 = ((TicketGroupTicketV3) t11).Hn();
            return Ba.a.d(strZh, ticketInfoV7Hn2 != null ? ticketInfoV7Hn2.zh() : null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TicketListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p337za.G I(Date date, int i10) {
        C4448t.f(date, "<unused var>");
        return p337za.G.f62060a;
    }

    private final ShineAnimationLayout getShineLayout() {
        return (ShineAnimationLayout) this.shineLayout.getValue();
    }

    private final WrapContentHeightViewPager getTicketListViewPager() {
        return (WrapContentHeightViewPager) this.ticketListViewPager.getValue();
    }

    public final void J() {
        getShineLayout().H();
    }

    public final Ka.p<Date, Integer, p337za.G> getOnClickTicketListener() {
        return this.onClickTicketListener;
    }

    public final TicketGroupV3 getTicketGroup() {
        return this.ticketGroup;
    }

    public final void setOnClickTicketListener(Ka.p<? super Date, ? super Integer, p337za.G> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.onClickTicketListener, value)) {
            return;
        }
        this.onClickTicketListener = value;
        this.pagerAdapter.v(value);
    }

    public final void setTicketGroup(TicketGroupV3 ticketGroupV3) {
        io.realm.W<TicketGroupTicketV3> wGn;
        io.realm.W<TicketGroupTicketV3> wGn2;
        if (C4448t.a(this.ticketGroup, ticketGroupV3)) {
            return;
        }
        this.ticketGroup = ticketGroupV3;
        if (ticketGroupV3 != null && (wGn2 = ticketGroupV3.Gn()) != null) {
            getTicketListViewPager().setOffscreenPageLimit(wGn2.size());
        }
        if (ticketGroupV3 != null && (wGn = ticketGroupV3.Gn()) != null && wGn.size() > 1) {
            C4423q.A(wGn, new a());
        }
        this.pagerAdapter.w(ticketGroupV3);
    }

    public /* synthetic */ TicketListView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TicketListView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.ticketListViewPager = C4382l.e(this, R$id.ticket_list_view_pager);
        this.shineLayout = C4382l.e(this, R$id.shine_layout);
        this.onClickTicketListener = new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.w4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return TicketListView.I((Date) obj, ((Integer) obj2).intValue());
            }
        };
        View.inflate(context, R$layout.custom_ticket_list, this);
        this.pagerAdapter = new u4(context);
        getTicketListViewPager().setAdapter(this.pagerAdapter);
    }
}
