package jp.tokyodisneyresort.portalapp.ui.ticket;

import N3.i;
import O7.N;
import U7.C1940p;
import U7.J;
import U7.M;
import U7.P0;
import U7.e1;
import U7.q1;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.core.widget.NestedScrollView;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.ui.nicknamechange.NicknameChangeActivity;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p052ra.TicketDetailViewGenerateEvent;
import p079za.k;

/* JADX INFO: compiled from: TicketDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 v2\u00020\u00012\u00020\u0002:\u0003wxyB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b!\u0010\u0015J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b3\u00104R\u001b\u0010\u0017\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010(\u001a\u0004\b7\u00104R\u001b\u0010:\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010(\u001a\u0004\b9\u00104R\u001b\u0010=\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010(\u001a\u0004\b<\u00104R\u001b\u0010@\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010(\u001a\u0004\b?\u0010*R\u001b\u0010E\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010(\u001a\u0004\bC\u0010DR\u001b\u0010H\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010(\u001a\u0004\bG\u0010DR\u001b\u0010M\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010(\u001a\u0004\bK\u0010LR\u001b\u0010P\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010(\u001a\u0004\bO\u0010LR\u001b\u0010S\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010(\u001a\u0004\bR\u0010*R\u001b\u0010V\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010(\u001a\u0004\bU\u0010*R\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010(\u001a\u0004\bY\u0010ZR\u001b\u0010^\u001a\u0002018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010(\u001a\u0004\b]\u00104R.\u0010g\u001a\u0004\u0018\u00010_2\b\u0010`\u001a\u0004\u0018\u00010_8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR*\u0010n\u001a\u00020\u00162\u0006\u0010`\u001a\u00020\u00168\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR.\u0010\u001d\u001a\u0004\u0018\u00010o2\b\u0010`\u001a\u0004\u0018\u00010o8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010u¨\u0006z"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/b;", "Landroidx/core/widget/NestedScrollView;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "state", "Lza/G;", "b0", "(I)V", "", "onPreDraw", "()Z", "", "imageUrl", "setTicketImage", "(Ljava/lang/String;)V", "Ljava/util/Date;", "useDate", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "ticketInfo", "c0", "(Ljava/util/Date;Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticket", "setTicketQrCode", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)V", "ticketNickname", "setTicketNickname", "setTicketNo", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)V", "d0", "()V", "Landroid/widget/ImageView;", "G", "Lza/k;", "getTicketQr", "()Landroid/widget/ImageView;", "ticketQr", "Ljp/tokyodisneyresort/portalapp/ui/ticket/BrightTextView;", "H", "getNickname", "()Ljp/tokyodisneyresort/portalapp/ui/ticket/BrightTextView;", "nickname", "Landroid/widget/TextView;", "I", "getAgeType", "()Landroid/widget/TextView;", "ageType", "J", "getUseDate", "V", "getTicketType", "ticketType", "W", "getTicketNo", "ticketNo", "i0", "getCharacterImage", "characterImage", "Landroid/widget/ImageButton;", "j0", "getBackViewButton", "()Landroid/widget/ImageButton;", "backViewButton", "k0", "getNoticeViewButton", "noticeViewButton", "Landroid/widget/Button;", "l0", "getChangeNickname", "()Landroid/widget/Button;", "changeNickname", "m0", "getChangeDateButton", "changeDateButton", "n0", "getTdsLogo", "tdsLogo", "o0", "getTdlLogo", "tdlLogo", "Landroidx/cardview/widget/CardView;", "p0", "getTicketDetailCardView", "()Landroidx/cardview/widget/CardView;", "ticketDetailCardView", "q0", "getNotesText", "notesText", "Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "value", "r0", "Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "getOnClickListener", "()Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "setOnClickListener", "(Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;)V", "onClickListener", "s0", "Ljava/util/Date;", "getTicketUseDate", "()Ljava/util/Date;", "setTicketUseDate", "(Ljava/util/Date;)V", "ticketUseDate", "Ljp/tokyodisneyresort/portalapp/ui/ticket/b$c;", "t0", "Ljp/tokyodisneyresort/portalapp/ui/ticket/b$c;", "getTicket", "()Ljp/tokyodisneyresort/portalapp/ui/ticket/b$c;", "setTicket", "(Ljp/tokyodisneyresort/portalapp/ui/ticket/b$c;)V", "u0", "a", "b", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class b extends NestedScrollView implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final k ticketQr;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final k nickname;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final k ageType;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final k useDate;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private final k ticketType;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final k ticketNo;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    private final k characterImage;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata */
    private final k backViewButton;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata */
    private final k noticeViewButton;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata */
    private final k changeNickname;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata */
    private final k changeDateButton;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata */
    private final k tdsLogo;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata */
    private final k tdlLogo;

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata */
    private final k ticketDetailCardView;

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata */
    private final k notesText;

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata */
    private InterfaceC0160b onClickListener;

    /* JADX INFO: renamed from: s0, reason: from kotlin metadata */
    private Date ticketUseDate;

    /* JADX INFO: renamed from: t0, reason: from kotlin metadata */
    private TicketDetailViewData ticket;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.ticket.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TicketDetailView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "", "Lza/G;", "S0", "()V", "h", "R", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public interface InterfaceC0160b {
        void R();

        void S0();

        void h();
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.ticket.b$c, reason: from toString */
    /* JADX INFO: compiled from: TicketDetailView.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/b$c;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticketGroupTicket", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class TicketDetailViewData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final TicketGroupTicketV3 ticketGroupTicket;

        public TicketDetailViewData(TicketGroupTicketV3 ticketGroupTicketV3) {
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
            return (other instanceof TicketDetailViewData) && C1346t.a(this.ticketGroupTicket, ((TicketDetailViewData) other).ticketGroupTicket);
        }

        public int hashCode() {
            TicketGroupTicketV3 ticketGroupTicketV3 = this.ticketGroupTicket;
            if (ticketGroupTicketV3 == null) {
                return 0;
            }
            return ticketGroupTicketV3.hashCode();
        }

        public String toString() {
            return "TicketDetailViewData(ticketGroupTicket=" + this.ticketGroupTicket + ")";
        }
    }

    /* JADX INFO: compiled from: TicketDetailView.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[N.values().length];
            try {
                iArr[N.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N.d.ordinal()] = 3;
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
        final /* synthetic */ TicketInfoV7 b;

        public e(TicketInfoV7 ticketInfoV7) {
            this.b = ticketInfoV7;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            NestedScrollView nestedScrollView = b.this;
            NicknameChangeActivity.Companion companion = NicknameChangeActivity.INSTANCE;
            Context context = nestedScrollView.getContext();
            C1346t.e(context, "getContext(...)");
            q1.w(nestedScrollView, companion.a(context, this.b.fn()), 1000);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        final /* synthetic */ InterfaceC0160b a;

        public f(InterfaceC0160b interfaceC0160b) {
            this.a = interfaceC0160b;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC0160b interfaceC0160b = this.a;
            if (interfaceC0160b != null) {
                interfaceC0160b.S0();
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class g implements View.OnClickListener {
        final /* synthetic */ InterfaceC0160b a;

        public g(InterfaceC0160b interfaceC0160b) {
            this.a = interfaceC0160b;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC0160b interfaceC0160b = this.a;
            if (interfaceC0160b != null) {
                interfaceC0160b.h();
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class h implements View.OnClickListener {
        final /* synthetic */ InterfaceC0160b a;

        public h(InterfaceC0160b interfaceC0160b) {
            this.a = interfaceC0160b;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC0160b interfaceC0160b = this.a;
            if (interfaceC0160b != null) {
                interfaceC0160b.R();
            }
        }
    }

    public /* synthetic */ b(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void c0(Date useDate, TicketInfoV7 ticketInfo) {
        if (ticketInfo != null) {
            if (!e1.A(ticketInfo)) {
                O7.e eVarC = e1.c(ticketInfo, useDate);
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
            W wQn = ticketInfo.qn();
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
            N n = (N) C1321q.n0(arrayList2);
            int i2 = n == null ? -1 : d.a[n.ordinal()];
            if (i2 == 1 || i2 == 2 || i2 == 3) {
                getTdlLogo().setVisibility(n == N.b ? 0 : 8);
                getTdsLogo().setVisibility(n == N.c ? 0 : 8);
            } else {
                getTdlLogo().setVisibility(e1.F(ticketInfo) ? 0 : 8);
                getTdsLogo().setVisibility(e1.G(ticketInfo) ? 0 : 8);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void d0() {
        int i = Resources.getSystem().getDisplayMetrics().heightPixels;
        int height = getTicketDetailCardView().getHeight();
        if (i < getResources().getDimensionPixelSize(R.dimen.ticket_view_all_margin) + height + getNotesText().getHeight()) {
            q1.q(getNotesText(), getResources().getDimensionPixelSize(R.dimen.size_16_dp), getResources().getDimensionPixelSize(R.dimen.size_32_dp), getResources().getDimensionPixelSize(R.dimen.size_16_dp), getResources().getDimensionPixelSize(R.dimen.ticket_view_notice_bottom_margin) + M.n(getNotesText()));
        }
    }

    private final TextView getAgeType() {
        return (TextView) this.ageType.getValue();
    }

    private final ImageButton getBackViewButton() {
        return (ImageButton) this.backViewButton.getValue();
    }

    private final Button getChangeDateButton() {
        return (Button) this.changeDateButton.getValue();
    }

    private final Button getChangeNickname() {
        return (Button) this.changeNickname.getValue();
    }

    private final ImageView getCharacterImage() {
        return (ImageView) this.characterImage.getValue();
    }

    private final BrightTextView getNickname() {
        return (BrightTextView) this.nickname.getValue();
    }

    private final ImageButton getNoticeViewButton() {
        return (ImageButton) this.noticeViewButton.getValue();
    }

    private final ImageView getTdlLogo() {
        return (ImageView) this.tdlLogo.getValue();
    }

    private final ImageView getTdsLogo() {
        return (ImageView) this.tdsLogo.getValue();
    }

    private final CardView getTicketDetailCardView() {
        return (CardView) this.ticketDetailCardView.getValue();
    }

    private final TextView getTicketNo() {
        return (TextView) this.ticketNo.getValue();
    }

    private final ImageView getTicketQr() {
        return (ImageView) this.ticketQr.getValue();
    }

    private final TextView getTicketType() {
        return (TextView) this.ticketType.getValue();
    }

    private final TextView getUseDate() {
        return (TextView) this.useDate.getValue();
    }

    private final void setTicketImage(String imageUrl) {
        ImageView characterImage = getCharacterImage();
        int i = R.drawable.image_ticket_noimage;
        i iVarK0 = new i().k0(R.drawable.image_ticket_noimage);
        C1346t.e(iVarK0, "placeholder(...)");
        J.j(characterImage, imageUrl, i, iVarK0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setTicketNickname(String ticketNickname) {
        if (ticketNickname != null) {
            getNickname().setText(ticketNickname);
            AppCompatTextView nickname = getNickname();
            int i = R.color.b4;
            Context context = getContext();
            C1346t.e(context, "getContext(...)");
            nickname.setTextColor(P0.a(i, context));
            return;
        }
        getNickname().setText(getContext().getString(R.string.label_ticket_default_nickname));
        AppCompatTextView nickname2 = getNickname();
        int i2 = R.color.g2;
        Context context2 = getContext();
        C1346t.e(context2, "getContext(...)");
        nickname2.setTextColor(P0.a(i2, context2));
    }

    private final void setTicketNo(TicketInfoV7 ticketInfo) {
        getTicketNo().setText(e1.f(ticketInfo));
        if (e1.h(ticketInfo)) {
            getTicketNo().setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.icon_ticket_star_01, 0);
        }
    }

    private final void setTicketQrCode(TicketGroupTicketV3 ticket) {
        TicketInfoV7 ticketInfoV7Bn = ticket.bn();
        String strMn = ticketInfoV7Bn != null ? ticketInfoV7Bn.mn() : null;
        Date date = new Date();
        if (strMn == null) {
            getTicketQr().setVisibility(8);
            getTicketQr().setImageDrawable(null);
        } else if (C1940p.l(this.ticketUseDate, date)) {
            getTicketQr().setVisibility(0);
            J.e(getTicketQr(), strMn, null, 2, null);
        } else {
            getTicketQr().setVisibility(0);
            getTicketQr().setImageResource(R.drawable.qr_02);
        }
    }

    public final void b0(int state) {
        int i;
        if (state == 1) {
            i = R.animator.fade_out;
        } else if (state != 2) {
            return;
        } else {
            i = R.animator.fade_in;
        }
        q1.H(getNotesText(), i, 0, 0, null, null, 28, null);
    }

    public final TextView getNotesText() {
        return (TextView) this.notesText.getValue();
    }

    public final InterfaceC0160b getOnClickListener() {
        return this.onClickListener;
    }

    public final TicketDetailViewData getTicket() {
        return this.ticket;
    }

    public final Date getTicketUseDate() {
        return this.ticketUseDate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        String strZm;
        TicketGroupTicketV3 ticketGroupTicket;
        getViewTreeObserver().removeOnPreDrawListener(this);
        d0();
        X8.a aVar = X8.a.a;
        TicketDetailViewData ticketDetailViewData = this.ticket;
        if (ticketDetailViewData == null || (ticketGroupTicket = ticketDetailViewData.getTicketGroupTicket()) == null || (strZm = ticketGroupTicket.Zm()) == null) {
            strZm = "";
        }
        aVar.b(new TicketDetailViewGenerateEvent(strZm));
        return true;
    }

    public final void setOnClickListener(InterfaceC0160b interfaceC0160b) {
        if (C1346t.a(this.onClickListener, interfaceC0160b)) {
            return;
        }
        this.onClickListener = interfaceC0160b;
        getBackViewButton().setOnClickListener(new f(interfaceC0160b));
        getNoticeViewButton().setOnClickListener(new g(interfaceC0160b));
        getChangeDateButton().setOnClickListener(new h(interfaceC0160b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setTicket(TicketDetailViewData ticketDetailViewData) {
        TicketGroupTicketV3 ticketGroupTicket;
        TicketInfoV7 ticketInfoV7Bn;
        if (C1346t.a(this.ticket, ticketDetailViewData)) {
            return;
        }
        this.ticket = ticketDetailViewData;
        if (ticketDetailViewData == null || (ticketGroupTicket = ticketDetailViewData.getTicketGroupTicket()) == null || (ticketInfoV7Bn = ticketGroupTicket.bn()) == null) {
            return;
        }
        setTicketNickname(ticketInfoV7Bn.Gi());
        setTicketNo(ticketInfoV7Bn);
        getTicketType().setText(ticketInfoV7Bn.oe());
        getAgeType().setText(ticketInfoV7Bn.Xj());
        TicketInfoV7 ticketInfoV7Bn2 = ticketDetailViewData.getTicketGroupTicket().bn();
        setTicketImage(ticketInfoV7Bn2 != null ? ticketInfoV7Bn2.in() : null);
        getChangeNickname().setOnClickListener(new e(ticketInfoV7Bn));
        getNoticeViewButton().setVisibility(e1.g(ticketDetailViewData.getTicketGroupTicket()) ? 0 : 8);
        getChangeDateButton().setVisibility(!e1.r(ticketInfoV7Bn) && e1.B(ticketDetailViewData.getTicketGroupTicket()) && ticketDetailViewData.getTicketGroupTicket().getOwner() ? 0 : 8);
        setTicketQrCode(ticketDetailViewData.getTicketGroupTicket());
        c0(this.ticketUseDate, ticketInfoV7Bn);
        getTicketDetailCardView().setTransitionName(getContext().getString(R.string.label_ticket_transition_name, ticketDetailViewData.getTicketGroupTicket().Zm()));
        setTag(getContext().getString(R.string.tag_ticket_detail_view, ticketDetailViewData.getTicketGroupTicket().Zm()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setTicketUseDate(Date value) {
        C1346t.f(value, "value");
        if (C1346t.a(this.ticketUseDate, value)) {
            return;
        }
        this.ticketUseDate = value;
        TextView useDate = getUseDate();
        String string = getContext().getString(R.string.label_date_format_1);
        C1346t.e(string, "getString(...)");
        useDate.setText(jp.tokyodisneyresort.portalapp.utils.M.a(value, string));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.ticketQr = C1287j.e(this, R.id.image_ticket_qr);
        this.nickname = C1287j.e(this, R.id.text_nickname);
        this.ageType = C1287j.e(this, R.id.text_age_type);
        this.useDate = C1287j.e(this, R.id.text_use_date);
        this.ticketType = C1287j.e(this, R.id.text_ticket_type);
        this.ticketNo = C1287j.e(this, R.id.text_ticket_no);
        this.characterImage = C1287j.e(this, R.id.image_ticket_character);
        this.backViewButton = C1287j.e(this, R.id.back_view_button);
        this.noticeViewButton = C1287j.e(this, R.id.notice_view_button);
        this.changeNickname = C1287j.e(this, R.id.change_nickname_button);
        this.changeDateButton = C1287j.e(this, R.id.change_date_button);
        this.tdsLogo = C1287j.e(this, R.id.image_tds_logo);
        this.tdlLogo = C1287j.e(this, R.id.image_tdl_logo);
        this.ticketDetailCardView = C1287j.e(this, R.id.ticket_detail_card_view);
        this.notesText = C1287j.e(this, R.id.notes_text);
        this.ticketUseDate = new Date();
        androidx.databinding.f.e(LayoutInflater.from(context), R.layout.custom_ticket_detail, this, true);
        getViewTreeObserver().addOnPreDrawListener(this);
        setCameraDistance(getResources().getDisplayMetrics().density * 8000);
        setFillViewport(true);
    }
}
