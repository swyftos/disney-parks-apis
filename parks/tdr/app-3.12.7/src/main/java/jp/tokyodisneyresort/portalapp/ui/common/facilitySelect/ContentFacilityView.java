package jp.tokyodisneyresort.portalapp.ui.common.facilitySelect;

import Ka.l;
import N8.c;
import R7.StandbyPassAttraction;
import R7.StandbyPassRestaurant;
import R7.StandbyPassShop;
import R7.UnavailableStandbyPassAttraction;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.ui.common.BoldTimeTextView;
import jp.tokyodisneyresort.portalapp.ui.common.facilitySelect.ContentFacilityView;
import jp.tokyodisneyresort.portalapp.utils.C4363b0;
import p088g8.PremierAccessEntertainment;
import p088g8.d;
import p101h8.PriorityPassAttraction;
import p101h8.UnavailablePriorityPassAttraction;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p256t7.AbstractC4978j1;
import p311xa.C5752x;
import p311xa.f1;
import p311xa.s1;
import p337za.G;

/* JADX INFO: compiled from: ContentFacilityView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR.\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R.\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#¨\u0006)"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/facilitySelect/ContentFacilityView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isEnabled", "", "text", "Lza/G;", "N", "(ZLjava/lang/String;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "LN8/c;", "facilityInfo", "", "selectedTicketNumbers", "J", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LN8/c;Ljava/util/List;)V", "Lt7/j1;", "y", "Lt7/j1;", "binding", "Lkotlin/Function1;", "z", "LKa/l;", "getOnClickAction", "()LKa/l;", "setOnClickAction", "(LKa/l;)V", "onClickAction", "A", "getOnClickFacility", "setOnClickFacility", "onClickFacility", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ContentFacilityView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: collision with root package name and from kotlin metadata */
    private l<? super c, G> onClickFacility;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AbstractC4978j1 binding;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private l<? super c, G> onClickAction;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f43364b;

        public a(c cVar) {
            this.f43364b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ContentFacilityView.this.getOnClickFacility().invoke(this.f43364b);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/c0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f43365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ContentFacilityView f43366b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f43367c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements l<Long, G> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ View f43368a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ b f43369b;

            public a(View view, b bVar) {
                this.f43368a = view;
                this.f43369b = bVar;
            }

            public final void a(Long l10) {
                this.f43368a.setOnClickListener(this.f43369b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l10) {
                a(l10);
                return G.f62060a;
            }
        }

        public b(View view, ContentFacilityView contentFacilityView, c cVar) {
            this.f43365a = view;
            this.f43366b = contentFacilityView;
            this.f43367c = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v10) {
            this.f43365a.setOnClickListener(null);
            Tb.c.y(s1.o(this.f43365a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new C4363b0(new a(this.f43365a, this)));
            this.f43366b.getOnClickAction().invoke(this.f43367c);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContentFacilityView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C4448t.f(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void K(ContentFacilityView contentFacilityView, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, c cVar, List list, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = C4423q.k();
        }
        contentFacilityView.J(bVar, cVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(c it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G M(c it) {
        C4448t.f(it, "it");
        return G.f62060a;
    }

    private final void N(boolean isEnabled, String text) {
        this.binding.f53529x.setEnabled(isEnabled);
        this.binding.f53529x.setText(text);
    }

    public final void J(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, c facilityInfo, List<String> selectedTicketNumbers) {
        C4448t.f(categoryType, "categoryType");
        C4448t.f(facilityInfo, "facilityInfo");
        C4448t.f(selectedTicketNumbers, "selectedTicketNumbers");
        this.binding.f53528w.K(facilityInfo.getFacility().Hh(), facilityInfo.getFacility().getParkType(), categoryType.getSelectedIconRes());
        TextView title = this.binding.f53527B;
        C4448t.e(title, "title");
        f1.l(title, facilityInfo.getFacility().getName());
        BoldTimeTextView statusMessage = this.binding.f53526A;
        C4448t.e(statusMessage, "statusMessage");
        Context context = getContext();
        C4448t.e(context, "getContext(...)");
        f1.j(statusMessage, facilityInfo.I4(context));
        if (facilityInfo instanceof StandbyPassAttraction) {
            Context context2 = getContext();
            int i10 = R$string.label_fastpass_time_format;
            StandbyPassAttraction standbyPassAttraction = (StandbyPassAttraction) facilityInfo;
            Context context3 = getContext();
            C4448t.e(context3, "getContext(...)");
            String strB = C5752x.b(standbyPassAttraction, context3);
            Context context4 = getContext();
            C4448t.e(context4, "getContext(...)");
            String string = context2.getString(i10, strB, C5752x.a(standbyPassAttraction, context4));
            C4448t.e(string, "getString(...)");
            N(true, string);
        } else if ((facilityInfo instanceof StandbyPassShop) || (facilityInfo instanceof StandbyPassRestaurant)) {
            boolean zK4 = facilityInfo.K4(selectedTicketNumbers);
            String string2 = zK4 ? getContext().getString(R$string.label_standby_pass_time_range_select) : getContext().getString(R$string.label_fastpass_select_attraction_unavailable);
            C4448t.c(string2);
            N(zK4, string2);
        } else if (facilityInfo instanceof UnavailableStandbyPassAttraction) {
            String string3 = getContext().getString(R$string.label_fastpass_select_attraction_unavailable);
            C4448t.e(string3, "getString(...)");
            N(false, string3);
        } else if (facilityInfo instanceof PremierAccessEntertainment) {
            PremierAccessEntertainment bVar = (PremierAccessEntertainment) facilityInfo;
            String string4 = bVar.getAvailable() ? getContext().getString(R$string.label_premier_access_select_duration) : getContext().getString(R$string.label_premier_access_unavailable_entertainment);
            C4448t.c(string4);
            N(bVar.getAvailable(), string4);
        } else if (facilityInfo instanceof d) {
            String string5 = facilityInfo.getAvailable() ? getContext().getString(R$string.label_premier_access_per_price, Integer.valueOf(((d) facilityInfo).getPerItemPrice())) : getContext().getString(R$string.label_premier_access_unavailable);
            C4448t.c(string5);
            N(facilityInfo.getAvailable(), string5);
        } else if (facilityInfo instanceof PriorityPassAttraction) {
            Context context5 = getContext();
            int i11 = R$string.label_fastpass_time_format;
            PriorityPassAttraction priorityPassAttraction = (PriorityPassAttraction) facilityInfo;
            Context context6 = getContext();
            C4448t.e(context6, "getContext(...)");
            String strF = priorityPassAttraction.f(context6);
            Context context7 = getContext();
            C4448t.e(context7, "getContext(...)");
            String string6 = context5.getString(i11, strF, priorityPassAttraction.e(context7));
            C4448t.e(string6, "getString(...)");
            N(true, string6);
        } else if (facilityInfo instanceof UnavailablePriorityPassAttraction) {
            String string7 = getContext().getString(R$string.label_fastpass_select_attraction_unavailable);
            C4448t.e(string7, "getString(...)");
            N(false, string7);
        }
        TextView heightLimit = this.binding.f53530y;
        C4448t.e(heightLimit, "heightLimit");
        Context context8 = getContext();
        C4448t.e(context8, "getContext(...)");
        f1.j(heightLimit, facilityInfo.J4(context8));
        TextView showRunningTimeText = this.binding.f53531z;
        C4448t.e(showRunningTimeText, "showRunningTimeText");
        Context context9 = getContext();
        C4448t.e(context9, "getContext(...)");
        f1.j(showRunningTimeText, facilityInfo.C4(context9));
        setOnClickListener(new a(facilityInfo));
        TextView availableFastpass = this.binding.f53529x;
        C4448t.e(availableFastpass, "availableFastpass");
        availableFastpass.setOnClickListener(new b(availableFastpass, this, facilityInfo));
    }

    public final l<c, G> getOnClickAction() {
        return this.onClickAction;
    }

    public final l<c, G> getOnClickFacility() {
        return this.onClickFacility;
    }

    public final void setOnClickAction(l<? super c, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickAction = lVar;
    }

    public final void setOnClickFacility(l<? super c, G> lVar) {
        C4448t.f(lVar, "<set-?>");
        this.onClickFacility = lVar;
    }

    public /* synthetic */ ContentFacilityView(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentFacilityView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        AbstractC4978j1 abstractC4978j1D = AbstractC4978j1.D(LayoutInflater.from(context), this, true);
        C4448t.e(abstractC4978j1D, "inflate(...)");
        this.binding = abstractC4978j1D;
        this.onClickAction = new l() { // from class: N8.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ContentFacilityView.L((c) obj);
            }
        };
        this.onClickFacility = new l() { // from class: N8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ContentFacilityView.M((c) obj);
            }
        };
    }
}
