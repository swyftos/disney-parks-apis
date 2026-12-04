package jp.tokyodisneyresort.portalapp.ui.common.facilitySelect;

import Ka.l;
import O8.c;
import U7.C1954w;
import U7.d1;
import U7.q1;
import U7.s;
import U7.x;
import U7.y;
import U7.z;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import h8.d;
import i8.m;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.common.facilitySelect.ContentFacilityView;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.l1;

/* JADX INFO: compiled from: ContentFacilityView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR.\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R.\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#¨\u0006)"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/common/facilitySelect/ContentFacilityView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "isEnabled", "", "text", "Lza/G;", "M", "(ZLjava/lang/String;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "LO8/c;", "facilityInfo", "", "selectedTicketNumbers", "I", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;LO8/c;Ljava/util/List;)V", "Lx7/l1;", "y", "Lx7/l1;", "binding", "Lkotlin/Function1;", "z", "LKa/l;", "getOnClickAction", "()LKa/l;", "setOnClickAction", "(LKa/l;)V", "onClickAction", "A", "getOnClickFacility", "setOnClickFacility", "onClickFacility", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ContentFacilityView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private l<? super c, G> onClickFacility;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final l1 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private l<? super c, G> onClickAction;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements View.OnClickListener {
        final /* synthetic */ c b;

        public a(c cVar) {
            this.b = cVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ContentFacilityView.this.getOnClickFacility().invoke(this.b);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ ContentFacilityView b;
        final /* synthetic */ c c;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ b b;

            public a(View view, b bVar) {
                this.a = view;
                this.b = bVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ G invoke(Long l) {
                a(l);
                return G.a;
            }
        }

        public b(View view, ContentFacilityView contentFacilityView, c cVar) {
            this.a = view;
            this.b = contentFacilityView;
            this.c = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.getOnClickAction().invoke(this.c);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContentFacilityView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void J(ContentFacilityView contentFacilityView, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, c cVar, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            list = C1321q.k();
        }
        contentFacilityView.I(bVar, cVar, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K(c it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G L(c it) {
        C1346t.f(it, "it");
        return G.a;
    }

    private final void M(boolean isEnabled, String text) {
        this.binding.x.setEnabled(isEnabled);
        this.binding.x.setText(text);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType, c facilityInfo, List<String> selectedTicketNumbers) {
        C1346t.f(categoryType, "categoryType");
        C1346t.f(facilityInfo, "facilityInfo");
        C1346t.f(selectedTicketNumbers, "selectedTicketNumbers");
        this.binding.w.J(facilityInfo.L4().mh(), facilityInfo.L4().K6(), categoryType.getSelectedIconRes());
        TextView title = this.binding.B;
        C1346t.e(title, "title");
        d1.l(title, facilityInfo.L4().getName());
        AppCompatTextView statusMessage = this.binding.A;
        C1346t.e(statusMessage, "statusMessage");
        Context context = getContext();
        C1346t.e(context, "getContext(...)");
        d1.j(statusMessage, facilityInfo.I4(context));
        if (facilityInfo instanceof s) {
            Context context2 = getContext();
            int i = R.string.label_fastpass_time_format;
            s sVar = (s) facilityInfo;
            Context context3 = getContext();
            C1346t.e(context3, "getContext(...)");
            String strB = C1954w.b(sVar, context3);
            Context context4 = getContext();
            C1346t.e(context4, "getContext(...)");
            String string = context2.getString(i, strB, C1954w.a(sVar, context4));
            C1346t.e(string, "getString(...)");
            M(true, string);
        } else if ((facilityInfo instanceof y) || (facilityInfo instanceof x)) {
            boolean zK4 = facilityInfo.K4(selectedTicketNumbers);
            String string2 = zK4 ? getContext().getString(R.string.label_standby_pass_time_range_select) : getContext().getString(R.string.label_fastpass_select_attraction_unavailable);
            C1346t.c(string2);
            M(zK4, string2);
        } else if (facilityInfo instanceof z) {
            String string3 = getContext().getString(R.string.label_fastpass_select_attraction_unavailable);
            C1346t.e(string3, "getString(...)");
            M(false, string3);
        } else if (facilityInfo instanceof h8.b) {
            h8.b bVar = (h8.b) facilityInfo;
            String string4 = bVar.D4() ? getContext().getString(R.string.label_premier_access_select_duration) : getContext().getString(R.string.label_premier_access_unavailable_entertainment);
            C1346t.c(string4);
            M(bVar.D4(), string4);
        } else if (facilityInfo instanceof d) {
            String string5 = facilityInfo.D4() ? getContext().getString(R.string.label_premier_access_per_price, Integer.valueOf(((d) facilityInfo).d())) : getContext().getString(R.string.label_premier_access_unavailable);
            C1346t.c(string5);
            M(facilityInfo.D4(), string5);
        } else if (facilityInfo instanceof i8.a) {
            Context context5 = getContext();
            int i2 = R.string.label_fastpass_time_format;
            i8.a aVar = (i8.a) facilityInfo;
            Context context6 = getContext();
            C1346t.e(context6, "getContext(...)");
            String strF = aVar.f(context6);
            Context context7 = getContext();
            C1346t.e(context7, "getContext(...)");
            String string6 = context5.getString(i2, strF, aVar.e(context7));
            C1346t.e(string6, "getString(...)");
            M(true, string6);
        } else if (facilityInfo instanceof m) {
            String string7 = getContext().getString(R.string.label_fastpass_select_attraction_unavailable);
            C1346t.e(string7, "getString(...)");
            M(false, string7);
        }
        TextView heightLimit = this.binding.y;
        C1346t.e(heightLimit, "heightLimit");
        Context context8 = getContext();
        C1346t.e(context8, "getContext(...)");
        d1.j(heightLimit, facilityInfo.J4(context8));
        TextView showRunningTimeText = this.binding.z;
        C1346t.e(showRunningTimeText, "showRunningTimeText");
        Context context9 = getContext();
        C1346t.e(context9, "getContext(...)");
        d1.j(showRunningTimeText, facilityInfo.C4(context9));
        setOnClickListener(new a(facilityInfo));
        TextView availableFastpass = this.binding.x;
        C1346t.e(availableFastpass, "availableFastpass");
        availableFastpass.setOnClickListener(new b(availableFastpass, this, facilityInfo));
    }

    public final l<c, G> getOnClickAction() {
        return this.onClickAction;
    }

    public final l<c, G> getOnClickFacility() {
        return this.onClickFacility;
    }

    public final void setOnClickAction(l<? super c, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickAction = lVar;
    }

    public final void setOnClickFacility(l<? super c, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClickFacility = lVar;
    }

    public /* synthetic */ ContentFacilityView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContentFacilityView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        l1 l1VarD = l1.D(LayoutInflater.from(context), this, true);
        C1346t.e(l1VarD, "inflate(...)");
        this.binding = l1VarD;
        this.onClickAction = new l() { // from class: O8.a
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ContentFacilityView.K((c) obj);
            }
        };
        this.onClickFacility = new l() { // from class: O8.b
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return ContentFacilityView.L((c) obj);
            }
        };
    }
}
