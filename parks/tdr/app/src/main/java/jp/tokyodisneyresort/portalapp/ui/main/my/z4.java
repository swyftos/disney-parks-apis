package jp.tokyodisneyresort.portalapp.ui.main.my;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.ui.common.OlcCheckBox;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: TicketView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 q2\u00020\u0001:\u0002*\u0017B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ5\u0010!\u001a\u00020\f2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\f0\u001d2\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\f0\u001d¢\u0006\u0004\b!\u0010\"R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010,R\u001b\u00101\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010%\u001a\u0004\b/\u00100R\u001b\u00104\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010%\u001a\u0004\b3\u00100R\u001b\u0010\u0014\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010%\u001a\u0004\b5\u00100R\u001b\u00108\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010%\u001a\u0004\b7\u00100R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010%\u001a\u0004\b;\u0010<R\u001b\u0010@\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010%\u001a\u0004\b?\u0010,R\u001b\u0010C\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010%\u001a\u0004\bB\u0010,R\u001b\u0010F\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010%\u001a\u0004\bE\u00100R4\u0010N\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR*\u0010V\u001a\u00020\u00062\u0006\u0010O\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR*\u0010]\u001a\u00020\u00132\u0006\u0010O\u001a\u00020\u00138\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R.\u0010e\u001a\u0004\u0018\u00010^2\b\u0010O\u001a\u0004\u0018\u00010^8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR*\u0010\u000b\u001a\u00020\n2\u0006\u0010O\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010\u000eR$\u0010k\u001a\u00020\n2\u0006\u0010O\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bk\u0010i\"\u0004\bl\u0010\u000eR$\u0010m\u001a\u00020\n2\u0006\u0010O\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bm\u0010i\"\u0004\bn\u0010\u000eR$\u0010o\u001a\u00020\n2\u0006\u0010O\u001a\u00020\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bo\u0010i\"\u0004\bp\u0010\u000e¨\u0006r"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/z4;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "needWait", "Lza/G;", "setClickListener", "(Z)V", "", "imageUrl", "setTicketImage", "(Ljava/lang/String;)V", "Ljava/util/Date;", "useDate", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "ticketInfo", "c", "(Ljava/util/Date;Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)V", "ticketNickname", "setTicketNickname", "setTicketNo", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)V", "Lkotlin/Function1;", "Landroid/animation/Animator;", "onStart", "onEnd", "e", "(LKa/l;LKa/l;)V", "Landroidx/cardview/widget/CardView;", "a", "Lza/k;", "getTicketCardView", "()Landroidx/cardview/widget/CardView;", "ticketCardView", "Landroid/widget/ImageView;", "b", "getTicketImage", "()Landroid/widget/ImageView;", "ticketImage", "Landroid/widget/TextView;", "getNickname", "()Landroid/widget/TextView;", "nickname", "d", "getAgeDiv", "ageDiv", "getUseDate", "f", "getTicketName", "ticketName", "Ljp/tokyodisneyresort/portalapp/ui/common/OlcCheckBox;", "g", "getCheckBox", "()Ljp/tokyodisneyresort/portalapp/ui/common/OlcCheckBox;", "checkBox", "h", "getTdsLogo", "tdsLogo", "i", "getTdlLogo", "tdlLogo", "j", "getTicketNo", "ticketNo", "Lkotlin/Function2;", "k", "LKa/p;", "getOnClickTicketListener", "()LKa/p;", "setOnClickTicketListener", "(LKa/p;)V", "onClickTicketListener", "value", "l", "I", "getTicketPosition", "()I", "setTicketPosition", "(I)V", "ticketPosition", "m", "Ljava/util/Date;", "getTicketUseDate", "()Ljava/util/Date;", "setTicketUseDate", "(Ljava/util/Date;)V", "ticketUseDate", "Ljp/tokyodisneyresort/portalapp/ui/main/my/z4$c;", "n", "Ljp/tokyodisneyresort/portalapp/ui/main/my/z4$c;", "getTicket", "()Ljp/tokyodisneyresort/portalapp/ui/main/my/z4$c;", "setTicket", "(Ljp/tokyodisneyresort/portalapp/ui/main/my/z4$c;)V", "ticket", "o", "Z", "getNeedWait", "()Z", "setNeedWait", "isShowCheckbox", "setShowCheckbox", "isChecked", "setChecked", "isErrorCheckBox", "setErrorCheckBox", "p", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class z4 extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final p079za.k ticketCardView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final p079za.k ticketImage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final p079za.k nickname;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final p079za.k ageDiv;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final p079za.k useDate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final p079za.k ticketName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final p079za.k checkBox;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final p079za.k tdsLogo;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final p079za.k tdlLogo;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final p079za.k ticketNo;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Ka.p<? super Date, ? super Integer, p079za.G> onClickTicketListener;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private int ticketPosition;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private Date ticketUseDate;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private TicketViewData ticket;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean needWait;

    /* JADX INFO: compiled from: TicketView.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/my/z4$a", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "", "onPreDraw", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            String strZm;
            TicketGroupTicketV3 ticketGroupTicket;
            z4.this.getViewTreeObserver().removeOnPreDrawListener(this);
            X8.a aVar = X8.a.a;
            TicketViewData ticket = z4.this.getTicket();
            if (ticket == null || (ticketGroupTicket = ticket.getTicketGroupTicket()) == null || (strZm = ticketGroupTicket.Zm()) == null) {
                strZm = "";
            }
            aVar.b(new TicketViewGenerateEvent(strZm));
            return true;
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.main.my.z4$c, reason: from toString */
    /* JADX INFO: compiled from: TicketView.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/my/z4$c;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticketGroupTicket", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class TicketViewData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final TicketGroupTicketV3 ticketGroupTicket;

        public TicketViewData(TicketGroupTicketV3 ticketGroupTicketV3) {
            this.ticketGroupTicket = ticketGroupTicketV3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final TicketGroupTicketV3 getTicketGroupTicket() {
            return this.ticketGroupTicket;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TicketViewData) && C1346t.a(this.ticketGroupTicket, ((TicketViewData) other).ticketGroupTicket);
        }

        public int hashCode() {
            TicketGroupTicketV3 ticketGroupTicketV3 = this.ticketGroupTicket;
            if (ticketGroupTicketV3 == null) {
                return 0;
            }
            return ticketGroupTicketV3.hashCode();
        }

        public String toString() {
            return "TicketViewData(ticketGroupTicket=" + this.ticketGroupTicket + ")";
        }
    }

    /* JADX INFO: compiled from: TicketView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[O7.N.values().length];
            try {
                iArr[O7.N.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[O7.N.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[O7.N.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
            int[] iArr2 = new int[O7.e.values().length];
            try {
                iArr2[O7.e.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[O7.e.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[O7.e.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[O7.e.e.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            z4.this.getOnClickTicketListener().invoke(z4.this.getTicketUseDate(), Integer.valueOf(z4.this.getTicketPosition()));
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"jp/tokyodisneyresort/portalapp/utils/a0", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ View a;
        final /* synthetic */ z4 b;

        /* JADX INFO: compiled from: LambdaListeners.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class a implements Ka.l<Long, p079za.G> {
            final /* synthetic */ View a;
            final /* synthetic */ f b;

            public a(View view, f fVar) {
                this.a = view;
                this.b = fVar;
            }

            public final void a(Long l) {
                this.a.setOnClickListener(this.b);
            }

            @Override // Ka.l
            public /* bridge */ /* synthetic */ p079za.G invoke(Long l) {
                a(l);
                return p079za.G.a;
            }
        }

        public f(View view, z4 z4Var) {
            this.a = view;
            this.b = z4Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            this.a.setOnClickListener(null);
            Tb.c.y(U7.q1.o(this.a), TimeUnit.MILLISECONDS).x(gc.a.c()).o(Vb.a.b()).v(new jp.tokyodisneyresort.portalapp.utils.Z(new a(this.a, this)));
            this.b.getOnClickTicketListener().invoke(this.b.getTicketUseDate(), Integer.valueOf(this.b.getTicketPosition()));
        }
    }

    public /* synthetic */ z4(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p079za.G b(Date date, int i) {
        C1346t.f(date, "<unused var>");
        return p079za.G.a;
    }

    private final void c(Date useDate, TicketInfoV7 ticketInfo) {
        if (ticketInfo != null) {
            if (!U7.e1.A(ticketInfo)) {
                O7.e eVarC = U7.e1.c(ticketInfo, useDate);
                if (eVarC != null) {
                    int i = d.b[eVarC.ordinal()];
                    if (i == 1) {
                        getTdlLogo().setVisibility(0);
                        return;
                    }
                    if (i == 2) {
                        getTdsLogo().setVisibility(0);
                        return;
                    } else {
                        if (i != 3 && i != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        getTdsLogo().setVisibility(0);
                        getTdlLogo().setVisibility(0);
                        return;
                    }
                }
                return;
            }
            io.realm.W wQn = ticketInfo.qn();
            ArrayList arrayList = new ArrayList();
            for (Object obj : wQn) {
                if (C1346t.a(((SpecifiedUseDate) obj).an(), useDate)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(C1321q.v(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((SpecifiedUseDate) it.next()).K6());
            }
            O7.N n = (O7.N) C1321q.n0(arrayList2);
            int i2 = n == null ? -1 : d.a[n.ordinal()];
            if (i2 == 1 || i2 == 2 || i2 == 3) {
                getTdlLogo().setVisibility(n == O7.N.b ? 0 : 8);
                getTdsLogo().setVisibility(n == O7.N.c ? 0 : 8);
            } else {
                getTdlLogo().setVisibility(U7.e1.F(ticketInfo) ? 0 : 8);
                getTdsLogo().setVisibility(U7.e1.G(ticketInfo) ? 0 : 8);
            }
        }
    }

    static /* synthetic */ void d(z4 z4Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        z4Var.setClickListener(z);
    }

    private final TextView getAgeDiv() {
        return (TextView) this.ageDiv.getValue();
    }

    private final OlcCheckBox getCheckBox() {
        return (OlcCheckBox) this.checkBox.getValue();
    }

    private final TextView getNickname() {
        return (TextView) this.nickname.getValue();
    }

    private final ImageView getTdlLogo() {
        return (ImageView) this.tdlLogo.getValue();
    }

    private final ImageView getTdsLogo() {
        return (ImageView) this.tdsLogo.getValue();
    }

    private final CardView getTicketCardView() {
        return (CardView) this.ticketCardView.getValue();
    }

    private final ImageView getTicketImage() {
        return (ImageView) this.ticketImage.getValue();
    }

    private final TextView getTicketName() {
        return (TextView) this.ticketName.getValue();
    }

    private final TextView getTicketNo() {
        return (TextView) this.ticketNo.getValue();
    }

    private final TextView getUseDate() {
        return (TextView) this.useDate.getValue();
    }

    private final void setClickListener(boolean needWait) {
        if (needWait) {
            setOnClickListener(new f(this, this));
        } else {
            setOnClickListener(new e());
        }
    }

    private final void setTicketImage(String imageUrl) {
        ImageView ticketImage = getTicketImage();
        int i = R.drawable.image_ticket_noimage;
        N3.i iVarK0 = new N3.i().k0(R.drawable.image_ticket_noimage);
        C1346t.e(iVarK0, "placeholder(...)");
        U7.J.j(ticketImage, imageUrl, i, iVarK0);
    }

    private final void setTicketNickname(String ticketNickname) {
        if (ticketNickname != null) {
            getNickname().setText(ticketNickname);
            TextView nickname = getNickname();
            int i = R.color.b4;
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            nickname.setTextColor(U7.P0.a(i, context));
            return;
        }
        getNickname().setText(getContext().getString(R.string.label_ticket_default_nickname));
        TextView nickname2 = getNickname();
        int i2 = R.color.g2;
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        nickname2.setTextColor(U7.P0.a(i2, context2));
    }

    private final void setTicketNo(TicketInfoV7 ticketInfo) {
        getTicketNo().setText(U7.e1.f(ticketInfo));
        if (U7.e1.h(ticketInfo)) {
            getTicketNo().setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.icon_ticket_star_01, 0);
        }
    }

    public final void e(Ka.l<? super Animator, p079za.G> onStart, Ka.l<? super Animator, p079za.G> onEnd) {
        C1346t.f(onStart, "onStart");
        C1346t.f(onEnd, "onEnd");
        setVisibility(0);
        r4.INSTANCE.a(this, onStart, onEnd);
    }

    public final boolean getNeedWait() {
        return this.needWait;
    }

    public final Ka.p<Date, Integer, p079za.G> getOnClickTicketListener() {
        return this.onClickTicketListener;
    }

    public final TicketViewData getTicket() {
        return this.ticket;
    }

    public final int getTicketPosition() {
        return this.ticketPosition;
    }

    public final Date getTicketUseDate() {
        return this.ticketUseDate;
    }

    public final void setChecked(boolean z) {
        getCheckBox().setChecked(z);
    }

    public final void setErrorCheckBox(boolean z) {
        getCheckBox().setError(z);
    }

    public final void setNeedWait(boolean z) {
        this.needWait = z;
        setClickListener(z);
    }

    public final void setOnClickTicketListener(Ka.p<? super Date, ? super Integer, p079za.G> pVar) {
        C1346t.f(pVar, "<set-?>");
        this.onClickTicketListener = pVar;
    }

    public final void setShowCheckbox(boolean z) {
        getCheckBox().setVisibility(z ? 0 : 8);
    }

    public final void setTicket(TicketViewData ticketViewData) {
        TicketGroupTicketV3 ticketGroupTicket;
        TicketInfoV7 ticketInfoV7Bn;
        if (C1346t.a(this.ticket, ticketViewData)) {
            return;
        }
        this.ticket = ticketViewData;
        if (ticketViewData == null || (ticketGroupTicket = ticketViewData.getTicketGroupTicket()) == null || (ticketInfoV7Bn = ticketGroupTicket.bn()) == null) {
            return;
        }
        setTicketNickname(ticketInfoV7Bn.Gi());
        setTicketNo(ticketInfoV7Bn);
        getAgeDiv().setText(ticketInfoV7Bn.Xj());
        getTicketName().setText(ticketInfoV7Bn.oe());
        setTicketImage(ticketInfoV7Bn.in());
        c(this.ticketUseDate, ticketInfoV7Bn);
        getTicketCardView().setTag(getContext().getString(R.string.tag_ticket_card_view, ticketInfoV7Bn.fn()));
        getTicketCardView().setTransitionName(getContext().getString(R.string.label_ticket_transition_name, ticketInfoV7Bn.fn()));
        setTag(getContext().getString(R.string.tag_ticket_view, ticketInfoV7Bn.fn()));
    }

    public final void setTicketPosition(int i) {
        if (this.ticketPosition == i) {
            return;
        }
        this.ticketPosition = i;
        d(this, false, 1, null);
    }

    public final void setTicketUseDate(Date value) {
        TicketGroupTicketV3 ticketGroupTicket;
        C1346t.f(value, "value");
        if (C1346t.a(this.ticketUseDate, value)) {
            return;
        }
        this.ticketUseDate = value;
        TextView useDate = getUseDate();
        String string = getContext().getString(R.string.label_date_format_1);
        C1346t.e(string, "getString(...)");
        useDate.setText(jp.tokyodisneyresort.portalapp.utils.M.a(value, string));
        TicketViewData ticketViewData = this.ticket;
        c(value, (ticketViewData == null || (ticketGroupTicket = ticketViewData.getTicketGroupTicket()) == null) ? null : ticketGroupTicket.bn());
        d(this, false, 1, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.ticketCardView = C1287j.e(this, R.id.ticket_card_view);
        this.ticketImage = C1287j.e(this, R.id.image_ticket_character);
        this.nickname = C1287j.e(this, R.id.text_nickname);
        this.ageDiv = C1287j.e(this, R.id.text_age_div);
        this.useDate = C1287j.e(this, R.id.text_use_date);
        this.ticketName = C1287j.e(this, R.id.text_ticket_name);
        this.checkBox = C1287j.e(this, R.id.check_box);
        this.tdsLogo = C1287j.e(this, R.id.image_tds_logo);
        this.tdlLogo = C1287j.e(this, R.id.image_tdl_logo);
        this.ticketNo = C1287j.e(this, R.id.text_ticket_no);
        this.onClickTicketListener = new Ka.p() { // from class: jp.tokyodisneyresort.portalapp.ui.main.my.y4
            @Override // Ka.p
            public final Object invoke(Object obj, Object obj2) {
                return z4.b((Date) obj, ((Integer) obj2).intValue());
            }
        };
        this.ticketUseDate = new Date();
        View.inflate(context, R.layout.custom_ticket, this);
        getTicketCardView().setClipToOutline(false);
        setCameraDistance(getResources().getDisplayMetrics().density * 8000);
        getViewTreeObserver().addOnPreDrawListener(new a());
    }
}
