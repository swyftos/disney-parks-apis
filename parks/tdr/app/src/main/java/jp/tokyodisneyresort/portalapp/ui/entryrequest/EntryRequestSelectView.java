package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import Ka.l;
import U7.q1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.ui.common.FacilityIconView;
import jp.tokyodisneyresort.portalapp.ui.entryrequest.EntryRequestSelectView;
import jp.tokyodisneyresort.portalapp.utils.Z;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import x7.t1;

/* JADX INFO: compiled from: EntryRequestSelectView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R.\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR(\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/EntryRequestSelectView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attr", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "entryRequestFacility", "LO7/l;", "facilityType", "Lza/G;", "I", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;LO7/l;)V", "Lx7/t1;", "y", "Lx7/t1;", "binding", "Lkotlin/Function1;", "z", "LKa/l;", "getOnClick", "()LKa/l;", "setOnClick", "(LKa/l;)V", "onClick", "Lkotlin/Function0;", "A", "LKa/a;", "getOnClickSelectTime", "()LKa/a;", "setOnClickSelectTime", "(LKa/a;)V", "onClickSelectTime", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class EntryRequestSelectView extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private Ka.a<G> onClickSelectTime;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final t1 binding;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private l<? super EntryRequestFacilityV2, G> onClick;

    /* JADX INFO: compiled from: EntryRequestSelectView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[O7.l.values().length];
            try {
                iArr[O7.l.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ EntryRequestSelectView b;
        final /* synthetic */ EntryRequestFacilityV2 c;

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

        public b(View view, EntryRequestSelectView entryRequestSelectView, EntryRequestFacilityV2 entryRequestFacilityV2) {
            this.a = view;
            this.b = entryRequestSelectView;
            this.c = entryRequestFacilityV2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.getOnClick().invoke(this.c);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ EntryRequestSelectView b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements l<Long, G> {
            final /* synthetic */ View a;
            final /* synthetic */ c b;

            public a(View view, c cVar) {
                this.a = view;
                this.b = cVar;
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

        public c(View view, EntryRequestSelectView entryRequestSelectView) {
            this.a = view;
            this.b = entryRequestSelectView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new Z(new a(this.a, this)));
            this.b.getOnClickSelectTime().invoke();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EntryRequestSelectView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G J(EntryRequestFacilityV2 it) {
        C1346t.f(it, "it");
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G K() {
        return G.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(EntryRequestFacilityV2 entryRequestFacility, O7.l facilityType) {
        C1346t.f(entryRequestFacility, "entryRequestFacility");
        FacilityIconView facilityIconView = this.binding.x;
        Entertainment entertainmentFn = entryRequestFacility.fn();
        String strMh = entertainmentFn != null ? entertainmentFn.mh() : null;
        Entertainment entertainmentFn2 = entryRequestFacility.fn();
        facilityIconView.J(strMh, entertainmentFn2 != null ? entertainmentFn2.K6() : null, R.drawable.icon_showparade_02);
        this.binding.z.setText(entryRequestFacility.nn());
        String str = getContext().getString(R.string.label_show_performance_time) + getContext().getString(R.string.label_show_performance_time_format, entryRequestFacility.jn());
        if ((facilityType == null ? -1 : a.a[facilityType.ordinal()]) == 1) {
            TextView showPerformanceTimeText = this.binding.y;
            C1346t.e(showPerformanceTimeText, "showPerformanceTimeText");
            showPerformanceTimeText.setVisibility(0);
            this.binding.y.setText(str);
        } else {
            TextView showPerformanceTimeText2 = this.binding.y;
            C1346t.e(showPerformanceTimeText2, "showPerformanceTimeText");
            showPerformanceTimeText2.setVisibility(8);
        }
        setOnClickListener(new b(this, this, entryRequestFacility));
        this.binding.w.setEnabled(!entryRequestFacility.hn());
        this.binding.w.setText(getResources().getString(entryRequestFacility.hn() ? R.string.label_entry_request_entry_unavailable : R.string.label_entry_request_entry_select_time));
        TextView entrySelectTimeOrUnavailableText = this.binding.w;
        C1346t.e(entrySelectTimeOrUnavailableText, "entrySelectTimeOrUnavailableText");
        entrySelectTimeOrUnavailableText.setOnClickListener(new c(entrySelectTimeOrUnavailableText, this));
    }

    public final l<EntryRequestFacilityV2, G> getOnClick() {
        return this.onClick;
    }

    public final Ka.a<G> getOnClickSelectTime() {
        return this.onClickSelectTime;
    }

    public final void setOnClick(l<? super EntryRequestFacilityV2, G> lVar) {
        C1346t.f(lVar, "<set-?>");
        this.onClick = lVar;
    }

    public final void setOnClickSelectTime(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onClickSelectTime = aVar;
    }

    public /* synthetic */ EntryRequestSelectView(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestSelectView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        t1 t1VarD = t1.D(LayoutInflater.from(context), this, true);
        C1346t.e(t1VarD, "inflate(...)");
        this.binding = t1VarD;
        this.onClick = new l() { // from class: W8.A0
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return EntryRequestSelectView.J((EntryRequestFacilityV2) obj);
            }
        };
        this.onClickSelectTime = new Ka.a() { // from class: W8.B0
            @Override // Ka.a
            public final Object invoke() {
                return EntryRequestSelectView.K();
            }
        };
    }
}
