package jp.tokyodisneyresort.portalapp.ui.ticket;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.f;
import androidx.viewpager.widget.ViewPager;
import io.realm.W;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.ui.main.ReloadButton;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailFrontView;
import jp.tokyodisneyresort.portalapp.utils.Z;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC5105x3;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: TicketDetailFrontView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 M2\u00020\u00012\u00020\u0002:\u0001!B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\b\b\u0001\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ'\u0010!\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R*\u00101\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u0010\u001bR.\u00109\u001a\u0004\u0018\u0001022\b\u0010+\u001a\u0004\u0018\u0001028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R6\u0010?\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010\u0014R(\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010+\u001a\u0004\u0018\u00010\u00158\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b@\u0010A\"\u0004\bB\u0010\u0018R\u0017\u0010H\u001a\u00020C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0011\u0010L\u001a\u00020I8F¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006N"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/TicketDetailFrontView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/viewpager/widget/ViewPager$j;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animRes", "visibility", "Lza/G;", "Q", "(II)V", "T", "Lkotlin/Function0;", "callBack", "N", "(LKa/a;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "ticketGroup", "setViewData", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "state", "e", "(I)V", "position", "f", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "Lt7/x3;", "y", "Lt7/x3;", "binding", "Ljp/tokyodisneyresort/portalapp/ui/ticket/a;", "z", "Ljp/tokyodisneyresort/portalapp/ui/ticket/a;", "pagerAdapter", "value", "A", "I", "getSelectedTicketPosition", "()I", "setSelectedTicketPosition", "selectedTicketPosition", "Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "B", "Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "getOnClickListener", "()Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "setOnClickListener", "(Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;)V", "onClickListener", "C", "LKa/a;", "getOnClickCloseListener", "()LKa/a;", "setOnClickCloseListener", "onClickCloseListener", "D", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "setTicketGroup", "Ljp/tokyodisneyresort/portalapp/ui/main/ReloadButton;", "E", "Ljp/tokyodisneyresort/portalapp/ui/main/ReloadButton;", "getReloadButton", "()Ljp/tokyodisneyresort/portalapp/ui/main/ReloadButton;", "reloadButton", "", "getSelectedTicketCode", "()Ljava/lang/String;", "selectedTicketCode", "F", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TicketDetailFrontView extends ConstraintLayout implements ViewPager.j {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private int selectedTicketPosition;

    /* JADX INFO: renamed from: B, reason: collision with root package name and from kotlin metadata */
    private b.InterfaceC0429b onClickListener;

    /* JADX INFO: renamed from: C, reason: collision with root package name and from kotlin metadata */
    private Ka.a<G> onClickCloseListener;

    /* JADX INFO: renamed from: D, reason: collision with root package name and from kotlin metadata */
    private TicketGroupV3 ticketGroup;

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final ReloadButton reloadButton;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AbstractC5105x3 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final a pagerAdapter;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TicketDetailFrontView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(final Ka.a aVar, View view, int i10, int i11, int i12, int i13) {
        if (i11 == 0) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: qa.F
                @Override // java.lang.Runnable
                public final void run() {
                    TicketDetailFrontView.P(aVar);
                }
            }, 10L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(Ka.a aVar) {
        aVar.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G R(int i10, TicketDetailFrontView ticketDetailFrontView, b bVar) {
        if (i10 == 0) {
            ticketDetailFrontView.binding.f54311w.setVisibility(i10);
            ticketDetailFrontView.setVisibility(i10);
            ViewPager ticketDetailViewPager = ticketDetailFrontView.binding.f54314z;
            C4448t.e(ticketDetailViewPager, "ticketDetailViewPager");
            int childCount = ticketDetailViewPager.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = ticketDetailViewPager.getChildAt(i11);
                if (!C4448t.a(childAt, bVar)) {
                    childAt.setVisibility(i10);
                }
            }
        } else if (i10 == 4) {
            ticketDetailFrontView.setVisibility(i10);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G S(int i10, TicketDetailFrontView ticketDetailFrontView, b bVar) {
        if (i10 == 0) {
            ticketDetailFrontView.setVisibility(i10);
        } else if (i10 == 4) {
            ticketDetailFrontView.binding.f54311w.setVisibility(i10);
            ViewPager ticketDetailViewPager = ticketDetailFrontView.binding.f54314z;
            C4448t.e(ticketDetailViewPager, "ticketDetailViewPager");
            int childCount = ticketDetailViewPager.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = ticketDetailViewPager.getChildAt(i11);
                if (!C4448t.a(childAt, bVar)) {
                    childAt.setVisibility(i10);
                }
            }
        }
        return G.f62060a;
    }

    private final void setTicketGroup(TicketGroupV3 ticketGroupV3) {
        if (C4448t.a(this.ticketGroup, ticketGroupV3)) {
            return;
        }
        this.ticketGroup = ticketGroupV3;
        if (ticketGroupV3 != null) {
            this.binding.f54313y.e(getSelectedTicketPosition() + 1, ticketGroupV3.Gn().size());
        }
    }

    public final void N(final Ka.a<G> callBack) {
        C4448t.f(callBack, "callBack");
        String string = getContext().getString(R$string.tag_ticket_detail_view, getSelectedTicketCode());
        C4448t.e(string, "getString(...)");
        b bVar = (b) findViewWithTag(string);
        if (bVar == null) {
            callBack.invoke();
        } else if (bVar.getScrollY() == 0) {
            callBack.invoke();
        } else {
            bVar.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: qa.E
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view, int i10, int i11, int i12, int i13) {
                    TicketDetailFrontView.O(callBack, view, i10, i11, i12, i13);
                }
            });
            bVar.V(0, 0);
        }
    }

    public final void Q(int animRes, final int visibility) {
        String string = getContext().getString(R$string.tag_ticket_detail_view, getSelectedTicketCode());
        C4448t.e(string, "getString(...)");
        final b bVar = (b) findViewWithTag(string);
        clearAnimation();
        C4448t.c(bVar);
        s1.H(bVar, animRes, 0, 0, new Ka.a() { // from class: qa.B
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailFrontView.S(visibility, this, bVar);
            }
        }, new Ka.a() { // from class: qa.C
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailFrontView.R(visibility, this, bVar);
            }
        }, 6, null);
    }

    public final void T(int animRes, int visibility) {
        String string = getContext().getString(R$string.tag_ticket_detail_view, getSelectedTicketCode());
        C4448t.e(string, "getString(...)");
        TextView notesText = ((b) findViewWithTag(string)).getNotesText();
        AbstractC5105x3 abstractC5105x3 = this.binding;
        Iterator it = C4423q.n(notesText, abstractC5105x3.f54311w, abstractC5105x3.f54313y, abstractC5105x3.f54312x).iterator();
        while (it.hasNext()) {
            s1.H((View) it.next(), animRes, visibility, 0, null, null, 28, null);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void a(int position, float positionOffset, int positionOffsetPixels) {
        TicketGroupV3 ticketGroupV3;
        W<TicketGroupTicketV3> wGn;
        TicketGroupTicketV3 ticketGroupTicketV3;
        androidx.viewpager.widget.a adapter = this.binding.f54314z.getAdapter();
        if ((adapter != null ? adapter.d() : 0) == 1 || (ticketGroupV3 = this.ticketGroup) == null || (wGn = ticketGroupV3.Gn()) == null || (ticketGroupTicketV3 = wGn.get(position)) == null) {
            return;
        }
        String string = getContext().getString(R$string.tag_ticket_detail_view, ticketGroupTicketV3.Fn());
        C4448t.e(string, "getString(...)");
        b bVar = (b) findViewWithTag(string);
        if (bVar != null) {
            bVar.b0(2);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void e(int state) {
        TicketGroupV3 ticketGroupV3;
        W<TicketGroupTicketV3> wGn;
        androidx.viewpager.widget.a adapter = this.binding.f54314z.getAdapter();
        if ((adapter != null ? adapter.d() : 0) == 1 || state == 2 || (ticketGroupV3 = this.ticketGroup) == null || (wGn = ticketGroupV3.Gn()) == null) {
            return;
        }
        Iterator<TicketGroupTicketV3> it = wGn.iterator();
        while (it.hasNext()) {
            String string = getContext().getString(R$string.tag_ticket_detail_view, it.next().Fn());
            C4448t.e(string, "getString(...)");
            b bVar = (b) findViewWithTag(string);
            if (bVar != null) {
                bVar.b0(state);
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.j
    public void f(int position) {
        TicketGroupV3 ticketGroupV3 = this.ticketGroup;
        if (ticketGroupV3 != null) {
            if (ticketGroupV3.Gn().isEmpty()) {
                ticketGroupV3 = null;
            }
            if (ticketGroupV3 != null) {
                int size = ticketGroupV3.Gn().size();
                this.binding.f54313y.e(position + 1, size);
            }
        }
    }

    public final Ka.a<G> getOnClickCloseListener() {
        return this.onClickCloseListener;
    }

    public final b.InterfaceC0429b getOnClickListener() {
        return this.onClickListener;
    }

    public final ReloadButton getReloadButton() {
        return this.reloadButton;
    }

    public final String getSelectedTicketCode() {
        TicketGroupV3 ticketGroupV3 = this.ticketGroup;
        if (ticketGroupV3 == null) {
            return "";
        }
        if (ticketGroupV3.Gn().isEmpty()) {
            ticketGroupV3 = null;
        }
        if (ticketGroupV3 == null) {
            return "";
        }
        TicketGroupTicketV3 ticketGroupTicketV3 = ticketGroupV3.Gn().get(getSelectedTicketPosition());
        String strFn = ticketGroupTicketV3 != null ? ticketGroupTicketV3.Fn() : null;
        return strFn != null ? strFn : "";
    }

    public final int getSelectedTicketPosition() {
        return this.binding.f54314z.getCurrentItem();
    }

    public final void setOnClickCloseListener(Ka.a<G> value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.onClickCloseListener, value)) {
            return;
        }
        this.onClickCloseListener = value;
        ImageButton buttonCloseView = this.binding.f54311w;
        C4448t.e(buttonCloseView, "buttonCloseView");
        buttonCloseView.setOnClickListener(new Z(value));
    }

    public final void setOnClickListener(b.InterfaceC0429b interfaceC0429b) {
        if (C4448t.a(this.onClickListener, interfaceC0429b)) {
            return;
        }
        this.onClickListener = interfaceC0429b;
        this.pagerAdapter.t(interfaceC0429b);
    }

    public final void setSelectedTicketPosition(int i10) {
        W<TicketGroupTicketV3> wGn;
        if (this.selectedTicketPosition == i10) {
            return;
        }
        this.selectedTicketPosition = i10;
        TicketGroupV3 ticketGroupV3 = this.ticketGroup;
        Integer numValueOf = (ticketGroupV3 == null || (wGn = ticketGroupV3.Gn()) == null) ? null : Integer.valueOf(wGn.size());
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            this.binding.f54314z.M(iIntValue >= i10 ? i10 : iIntValue, false);
            this.binding.f54313y.e(i10 + 1, iIntValue);
        }
    }

    public final void setViewData(TicketGroupV3 ticketGroup) {
        C4448t.f(ticketGroup, "ticketGroup");
        this.pagerAdapter.u(new a.ViewPagerAdapterData(ticketGroup));
        setTicketGroup(ticketGroup);
    }

    public /* synthetic */ TicketDetailFrontView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TicketDetailFrontView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.onClickCloseListener = new Ka.a() { // from class: qa.D
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailFrontView.M();
            }
        };
        AbstractC5105x3 abstractC5105x3 = (AbstractC5105x3) f.e(LayoutInflater.from(context), R$layout.custom_ticket_detail_list, this, true);
        this.binding = abstractC5105x3;
        a aVar = new a(context);
        this.pagerAdapter = aVar;
        ViewPager viewPager = abstractC5105x3.f54314z;
        viewPager.setAdapter(aVar);
        viewPager.c(this);
        abstractC5105x3.f54313y.f();
        ReloadButton buttonReload = abstractC5105x3.f54312x;
        C4448t.e(buttonReload, "buttonReload");
        this.reloadButton = buttonReload;
    }
}
