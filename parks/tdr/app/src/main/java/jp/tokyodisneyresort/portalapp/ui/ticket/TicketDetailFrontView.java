package jp.tokyodisneyresort.portalapp.ui.ticket;

import U7.q1;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.f;
import androidx.viewpager.widget.ViewPager;
import io.realm.W;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.ui.main.ReloadButton;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailFrontView;
import jp.tokyodisneyresort.portalapp.utils.X;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.z3;

/* JADX INFO: compiled from: TicketDetailFrontView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 M2\u00020\u00012\u00020\u0002:\u0001!B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\b\b\u0001\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\b\b\u0001\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ'\u0010!\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R*\u00101\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u0010\u001bR.\u00109\u001a\u0004\u0018\u0001022\b\u0010+\u001a\u0004\u0018\u0001028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R6\u0010?\u001a\b\u0012\u0004\u0012\u00020\r0\u00112\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0\u00118\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010\u0014R(\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010+\u001a\u0004\u0018\u00010\u00158\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b@\u0010A\"\u0004\bB\u0010\u0018R\u0017\u0010H\u001a\u00020C8\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0011\u0010L\u001a\u00020I8F¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006N"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/TicketDetailFrontView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/viewpager/widget/ViewPager$j;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "animRes", "visibility", "Lza/G;", "P", "(II)V", "S", "Lkotlin/Function0;", "callBack", "M", "(LKa/a;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "ticketGroup", "setViewData", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;)V", "state", "e", "(I)V", "position", "f", "", "positionOffset", "positionOffsetPixels", "a", "(IFI)V", "Lx7/z3;", "y", "Lx7/z3;", "binding", "Ljp/tokyodisneyresort/portalapp/ui/ticket/a;", "z", "Ljp/tokyodisneyresort/portalapp/ui/ticket/a;", "pagerAdapter", "value", "A", "I", "getSelectedTicketPosition", "()I", "setSelectedTicketPosition", "selectedTicketPosition", "Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "B", "Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "getOnClickListener", "()Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "setOnClickListener", "(Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;)V", "onClickListener", "C", "LKa/a;", "getOnClickCloseListener", "()LKa/a;", "setOnClickCloseListener", "onClickCloseListener", "D", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupV3;", "setTicketGroup", "Ljp/tokyodisneyresort/portalapp/ui/main/ReloadButton;", "E", "Ljp/tokyodisneyresort/portalapp/ui/main/ReloadButton;", "getReloadButton", "()Ljp/tokyodisneyresort/portalapp/ui/main/ReloadButton;", "reloadButton", "", "getSelectedTicketCode", "()Ljava/lang/String;", "selectedTicketCode", "F", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class TicketDetailFrontView extends ConstraintLayout implements ViewPager.j {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private int selectedTicketPosition;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private b.InterfaceC0160b onClickListener;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private Ka.a<G> onClickCloseListener;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private TicketGroupV3 ticketGroup;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final ReloadButton reloadButton;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final z3 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final a pagerAdapter;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TicketDetailFrontView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(final Ka.a aVar, View view, int i, int i2, int i3, int i4) {
        if (i2 == 0) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: ra.F
                @Override // java.lang.Runnable
                public final void run() {
                    TicketDetailFrontView.O(aVar);
                }
            }, 10L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O(Ka.a aVar) {
        aVar.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G Q(int i, TicketDetailFrontView ticketDetailFrontView, b bVar) {
        if (i == 0) {
            ticketDetailFrontView.binding.w.setVisibility(i);
            ticketDetailFrontView.setVisibility(i);
            ViewPager ticketDetailViewPager = ticketDetailFrontView.binding.z;
            C1346t.e(ticketDetailViewPager, "ticketDetailViewPager");
            int childCount = ticketDetailViewPager.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ticketDetailViewPager.getChildAt(i2);
                if (!C1346t.a(childAt, bVar)) {
                    childAt.setVisibility(i);
                }
            }
        } else if (i == 4) {
            ticketDetailFrontView.setVisibility(i);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G R(int i, TicketDetailFrontView ticketDetailFrontView, b bVar) {
        if (i == 0) {
            ticketDetailFrontView.setVisibility(i);
        } else if (i == 4) {
            ticketDetailFrontView.binding.w.setVisibility(i);
            ViewPager ticketDetailViewPager = ticketDetailFrontView.binding.z;
            C1346t.e(ticketDetailViewPager, "ticketDetailViewPager");
            int childCount = ticketDetailViewPager.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = ticketDetailViewPager.getChildAt(i2);
                if (!C1346t.a(childAt, bVar)) {
                    childAt.setVisibility(i);
                }
            }
        }
        return G.a;
    }

    private final void setTicketGroup(TicketGroupV3 ticketGroupV3) {
        if (C1346t.a(this.ticketGroup, ticketGroupV3)) {
            return;
        }
        this.ticketGroup = ticketGroupV3;
        if (ticketGroupV3 != null) {
            this.binding.y.e(getSelectedTicketPosition() + 1, ticketGroupV3.an().size());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(final Ka.a<G> callBack) {
        C1346t.f(callBack, "callBack");
        String string = getContext().getString(R.string.tag_ticket_detail_view, getSelectedTicketCode());
        C1346t.e(string, "getString(...)");
        NestedScrollView nestedScrollView = (b) findViewWithTag(string);
        if (nestedScrollView == null) {
            callBack.invoke();
        } else if (nestedScrollView.getScrollY() == 0) {
            callBack.invoke();
        } else {
            nestedScrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: ra.E
                @Override // android.view.View.OnScrollChangeListener
                public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    TicketDetailFrontView.N(callBack, view, i, i2, i3, i4);
                }
            });
            nestedScrollView.V(0, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View, java.lang.Object, jp.tokyodisneyresort.portalapp.ui.ticket.b] */
    public final void P(int animRes, final int visibility) {
        String string = getContext().getString(R.string.tag_ticket_detail_view, getSelectedTicketCode());
        C1346t.e(string, "getString(...)");
        final ?? r1 = (b) findViewWithTag(string);
        clearAnimation();
        C1346t.c(r1);
        q1.H(r1, animRes, 0, 0, new Ka.a() { // from class: ra.B
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailFrontView.R(visibility, this, r1);
            }
        }, new Ka.a() { // from class: ra.C
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailFrontView.Q(visibility, this, r1);
            }
        }, 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void S(int animRes, int visibility) {
        String string = getContext().getString(R.string.tag_ticket_detail_view, getSelectedTicketCode());
        C1346t.e(string, "getString(...)");
        TextView notesText = ((b) findViewWithTag(string)).getNotesText();
        z3 z3Var = this.binding;
        Iterator it = C1321q.n(notesText, z3Var.w, z3Var.y, z3Var.x).iterator();
        while (it.hasNext()) {
            q1.H((View) it.next(), animRes, visibility, 0, null, null, 28, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(int position, float positionOffset, int positionOffsetPixels) {
        TicketGroupV3 ticketGroupV3;
        W wAn;
        TicketGroupTicketV3 ticketGroupTicketV3;
        androidx.viewpager.widget.a adapter = this.binding.z.getAdapter();
        if ((adapter != null ? adapter.d() : 0) == 1 || (ticketGroupV3 = this.ticketGroup) == null || (wAn = ticketGroupV3.an()) == null || (ticketGroupTicketV3 = (TicketGroupTicketV3) wAn.get(position)) == null) {
            return;
        }
        String string = getContext().getString(R.string.tag_ticket_detail_view, ticketGroupTicketV3.Zm());
        C1346t.e(string, "getString(...)");
        b bVar = (b) findViewWithTag(string);
        if (bVar != null) {
            bVar.b0(2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void e(int state) {
        TicketGroupV3 ticketGroupV3;
        W wAn;
        androidx.viewpager.widget.a adapter = this.binding.z.getAdapter();
        if ((adapter != null ? adapter.d() : 0) == 1 || state == 2 || (ticketGroupV3 = this.ticketGroup) == null || (wAn = ticketGroupV3.an()) == null) {
            return;
        }
        Iterator it = wAn.iterator();
        while (it.hasNext()) {
            String string = getContext().getString(R.string.tag_ticket_detail_view, ((TicketGroupTicketV3) it.next()).Zm());
            C1346t.e(string, "getString(...)");
            b bVar = (b) findViewWithTag(string);
            if (bVar != null) {
                bVar.b0(state);
            }
        }
    }

    public void f(int position) {
        TicketGroupV3 ticketGroupV3 = this.ticketGroup;
        if (ticketGroupV3 != null) {
            if (ticketGroupV3.an().isEmpty()) {
                ticketGroupV3 = null;
            }
            if (ticketGroupV3 != null) {
                int size = ticketGroupV3.an().size();
                this.binding.y.e(position + 1, size);
            }
        }
    }

    public final Ka.a<G> getOnClickCloseListener() {
        return this.onClickCloseListener;
    }

    public final b.InterfaceC0160b getOnClickListener() {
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
        if (ticketGroupV3.an().isEmpty()) {
            ticketGroupV3 = null;
        }
        if (ticketGroupV3 == null) {
            return "";
        }
        TicketGroupTicketV3 ticketGroupTicketV3 = (TicketGroupTicketV3) ticketGroupV3.an().get(getSelectedTicketPosition());
        String strZm = ticketGroupTicketV3 != null ? ticketGroupTicketV3.Zm() : null;
        return strZm != null ? strZm : "";
    }

    public final int getSelectedTicketPosition() {
        return this.binding.z.getCurrentItem();
    }

    public final void setOnClickCloseListener(Ka.a<G> value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.onClickCloseListener, value)) {
            return;
        }
        this.onClickCloseListener = value;
        ImageButton buttonCloseView = this.binding.w;
        C1346t.e(buttonCloseView, "buttonCloseView");
        buttonCloseView.setOnClickListener(new X(value));
    }

    public final void setOnClickListener(b.InterfaceC0160b interfaceC0160b) {
        if (C1346t.a(this.onClickListener, interfaceC0160b)) {
            return;
        }
        this.onClickListener = interfaceC0160b;
        this.pagerAdapter.t(interfaceC0160b);
    }

    public final void setSelectedTicketPosition(int i) {
        W wAn;
        if (this.selectedTicketPosition == i) {
            return;
        }
        this.selectedTicketPosition = i;
        TicketGroupV3 ticketGroupV3 = this.ticketGroup;
        Integer numValueOf = (ticketGroupV3 == null || (wAn = ticketGroupV3.an()) == null) ? null : Integer.valueOf(wAn.size());
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            this.binding.z.M(iIntValue >= i ? i : iIntValue, false);
            this.binding.y.e(i + 1, iIntValue);
        }
    }

    public final void setViewData(TicketGroupV3 ticketGroup) {
        C1346t.f(ticketGroup, "ticketGroup");
        this.pagerAdapter.u(new a.ViewPagerAdapterData(ticketGroup));
        setTicketGroup(ticketGroup);
    }

    public /* synthetic */ TicketDetailFrontView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TicketDetailFrontView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.onClickCloseListener = new Ka.a() { // from class: ra.D
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailFrontView.L();
            }
        };
        z3 z3VarE = f.e(LayoutInflater.from(context), R.layout.custom_ticket_detail_list, this, true);
        this.binding = z3VarE;
        a aVar = new a(context);
        this.pagerAdapter = aVar;
        ViewPager viewPager = z3VarE.z;
        viewPager.setAdapter(aVar);
        viewPager.c(this);
        z3VarE.y.f();
        ReloadButton buttonReload = z3VarE.x;
        C1346t.e(buttonReload, "buttonReload");
        this.reloadButton = buttonReload;
    }
}
