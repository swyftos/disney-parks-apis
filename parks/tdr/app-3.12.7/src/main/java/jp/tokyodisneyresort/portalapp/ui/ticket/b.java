package jp.tokyodisneyresort.portalapp.ui.ticket;

import L7.EnumC1437e;
import L7.N;
import M3.i;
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
import androidx.cardview.widget.CardView;
import androidx.core.widget.NestedScrollView;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.R$animator;
import jp.tokyodisneyresort.portalapp.R$color;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.SpecifiedUseDate;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.ui.nicknamechange.NicknameChangeActivity;
import jp.tokyodisneyresort.portalapp.utils.C4382l;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p220qa.TicketDetailViewGenerateEvent;
import p311xa.C5737p;
import p311xa.K;
import p311xa.R0;
import p311xa.g1;
import p311xa.s1;
import p337za.k;

/* JADX INFO: compiled from: TicketDetailView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 v2\u00020\u00012\u00020\u0002:\u0003wxyB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\f2\b\u0010 \u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b!\u0010\u0015J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010(\u001a\u0004\b3\u00104R\u001b\u0010\u0017\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010(\u001a\u0004\b7\u00104R\u001b\u0010:\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010(\u001a\u0004\b9\u00104R\u001b\u0010=\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010(\u001a\u0004\b<\u00104R\u001b\u0010@\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010(\u001a\u0004\b?\u0010*R\u001b\u0010E\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010(\u001a\u0004\bC\u0010DR\u001b\u0010H\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010(\u001a\u0004\bG\u0010DR\u001b\u0010M\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010(\u001a\u0004\bK\u0010LR\u001b\u0010P\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010(\u001a\u0004\bO\u0010LR\u001b\u0010S\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010(\u001a\u0004\bR\u0010*R\u001b\u0010V\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010(\u001a\u0004\bU\u0010*R\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010(\u001a\u0004\bY\u0010ZR\u001b\u0010^\u001a\u0002018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010(\u001a\u0004\b]\u00104R.\u0010g\u001a\u0004\u0018\u00010_2\b\u0010`\u001a\u0004\u0018\u00010_8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR*\u0010n\u001a\u00020\u00162\u0006\u0010`\u001a\u00020\u00168\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR.\u0010\u001d\u001a\u0004\u0018\u00010o2\b\u0010`\u001a\u0004\u0018\u00010o8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010u¨\u0006z"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/b;", "Landroidx/core/widget/NestedScrollView;", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "state", "Lza/G;", "b0", "(I)V", "", "onPreDraw", "()Z", "", "imageUrl", "setTicketImage", "(Ljava/lang/String;)V", "Ljava/util/Date;", "useDate", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;", "ticketInfo", "c0", "(Ljava/util/Date;Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)V", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticket", "setTicketQrCode", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)V", "ticketNickname", "setTicketNickname", "setTicketNo", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketInfoV7;)V", "d0", "()V", "Landroid/widget/ImageView;", "G", "Lza/k;", "getTicketQr", "()Landroid/widget/ImageView;", "ticketQr", "Ljp/tokyodisneyresort/portalapp/ui/ticket/BrightTextView;", "H", "getNickname", "()Ljp/tokyodisneyresort/portalapp/ui/ticket/BrightTextView;", "nickname", "Landroid/widget/TextView;", "I", "getAgeType", "()Landroid/widget/TextView;", "ageType", "J", "getUseDate", "V", "getTicketType", "ticketType", "W", "getTicketNo", "ticketNo", "i0", "getCharacterImage", "characterImage", "Landroid/widget/ImageButton;", "j0", "getBackViewButton", "()Landroid/widget/ImageButton;", "backViewButton", "k0", "getNoticeViewButton", "noticeViewButton", "Landroid/widget/Button;", "l0", "getChangeNickname", "()Landroid/widget/Button;", "changeNickname", "m0", "getChangeDateButton", "changeDateButton", "n0", "getTdsLogo", "tdsLogo", "o0", "getTdlLogo", "tdlLogo", "Landroidx/cardview/widget/CardView;", "p0", "getTicketDetailCardView", "()Landroidx/cardview/widget/CardView;", "ticketDetailCardView", "q0", "getNotesText", "notesText", "Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "value", "r0", "Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "getOnClickListener", "()Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "setOnClickListener", "(Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;)V", "onClickListener", "s0", "Ljava/util/Date;", "getTicketUseDate", "()Ljava/util/Date;", "setTicketUseDate", "(Ljava/util/Date;)V", "ticketUseDate", "Ljp/tokyodisneyresort/portalapp/ui/ticket/b$c;", "t0", "Ljp/tokyodisneyresort/portalapp/ui/ticket/b$c;", "getTicket", "()Ljp/tokyodisneyresort/portalapp/ui/ticket/b$c;", "setTicket", "(Ljp/tokyodisneyresort/portalapp/ui/ticket/b$c;)V", "u0", "a", "b", "c", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b extends NestedScrollView implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final k ticketQr;

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final k nickname;

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private final k ageType;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    private final k useDate;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    private final k ticketType;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private final k ticketNo;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    private final k characterImage;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    private final k backViewButton;

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    private final k noticeViewButton;

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    private final k changeNickname;

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    private final k changeDateButton;

    /* JADX INFO: renamed from: n0, reason: collision with root package name and from kotlin metadata */
    private final k tdsLogo;

    /* JADX INFO: renamed from: o0, reason: collision with root package name and from kotlin metadata */
    private final k tdlLogo;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final k ticketDetailCardView;

    /* JADX INFO: renamed from: q0, reason: collision with root package name and from kotlin metadata */
    private final k notesText;

    /* JADX INFO: renamed from: r0, reason: collision with root package name and from kotlin metadata */
    private InterfaceC0429b onClickListener;

    /* JADX INFO: renamed from: s0, reason: collision with root package name and from kotlin metadata */
    private Date ticketUseDate;

    /* JADX INFO: renamed from: t0, reason: collision with root package name and from kotlin metadata */
    private TicketDetailViewData ticket;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.ticket.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TicketDetailView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "", "Lza/G;", "S0", "()V", "i", "O", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface InterfaceC0429b {
        void O();

        void S0();

        void i();
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.ticket.b$c, reason: from toString */
    /* JADX INFO: compiled from: TicketDetailView.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/b$c;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticketGroupTicket", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TicketDetailViewData {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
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
            return (other instanceof TicketDetailViewData) && C4448t.a(this.ticketGroupTicket, ((TicketDetailViewData) other).ticketGroupTicket);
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
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f46504b;

        static {
            int[] iArr = new int[N.values().length];
            try {
                iArr[N.TDL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[N.TDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[N.TDR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f46503a = iArr;
            int[] iArr2 = new int[EnumC1437e.values().length];
            try {
                iArr2[EnumC1437e.TDL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC1437e.TDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC1437e.TWO_PARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[EnumC1437e.CROSSOVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            f46504b = iArr2;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TicketInfoV7 f46506b;

        public e(TicketInfoV7 ticketInfoV7) {
            this.f46506b = ticketInfoV7;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b bVar = b.this;
            NicknameChangeActivity.Companion companion = NicknameChangeActivity.INSTANCE;
            Context context = bVar.getContext();
            C4448t.e(context, "getContext(...)");
            s1.w(bVar, companion.a(context, this.f46506b.Ln()), 1000);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC0429b f46507a;

        public f(InterfaceC0429b interfaceC0429b) {
            this.f46507a = interfaceC0429b;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC0429b interfaceC0429b = this.f46507a;
            if (interfaceC0429b != null) {
                interfaceC0429b.S0();
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class g implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC0429b f46508a;

        public g(InterfaceC0429b interfaceC0429b) {
            this.f46508a = interfaceC0429b;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC0429b interfaceC0429b = this.f46508a;
            if (interfaceC0429b != null) {
                interfaceC0429b.i();
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class h implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC0429b f46509a;

        public h(InterfaceC0429b interfaceC0429b) {
            this.f46509a = interfaceC0429b;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC0429b interfaceC0429b = this.f46509a;
            if (interfaceC0429b != null) {
                interfaceC0429b.O();
            }
        }
    }

    public /* synthetic */ b(Context context, AttributeSet attributeSet, int i10, int i11, C4440k c4440k) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void c0(Date useDate, TicketInfoV7 ticketInfo) {
        if (ticketInfo != null) {
            if (!g1.A(ticketInfo)) {
                EnumC1437e enumC1437eC = g1.c(ticketInfo, useDate);
                if (enumC1437eC != null) {
                    int i10 = d.f46504b[enumC1437eC.ordinal()];
                    if (i10 == 1) {
                        getTdlLogo().setVisibility(0);
                        return;
                    }
                    if (i10 == 2) {
                        getTdsLogo().setVisibility(0);
                        return;
                    } else {
                        if (i10 != 3 && i10 != 4) {
                            throw new NoWhenBranchMatchedException();
                        }
                        getTdsLogo().setVisibility(0);
                        getTdlLogo().setVisibility(0);
                        return;
                    }
                }
                return;
            }
            W<SpecifiedUseDate> wWn = ticketInfo.Wn();
            ArrayList arrayList = new ArrayList();
            for (SpecifiedUseDate specifiedUseDate : wWn) {
                if (C4448t.a(specifiedUseDate.Gn(), useDate)) {
                    arrayList.add(specifiedUseDate);
                }
            }
            ArrayList arrayList2 = new ArrayList(C4423q.v(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((SpecifiedUseDate) it.next()).K6());
            }
            N n10 = (N) C4423q.n0(arrayList2);
            int i11 = n10 == null ? -1 : d.f46503a[n10.ordinal()];
            if (i11 == 1 || i11 == 2 || i11 == 3) {
                getTdlLogo().setVisibility(n10 == N.TDL ? 0 : 8);
                getTdsLogo().setVisibility(n10 == N.TDS ? 0 : 8);
            } else {
                getTdlLogo().setVisibility(g1.F(ticketInfo) ? 0 : 8);
                getTdsLogo().setVisibility(g1.G(ticketInfo) ? 0 : 8);
            }
        }
    }

    private final void d0() {
        int i10 = Resources.getSystem().getDisplayMetrics().heightPixels;
        int height = getTicketDetailCardView().getHeight();
        if (i10 < getResources().getDimensionPixelSize(R$dimen.ticket_view_all_margin) + height + getNotesText().getHeight()) {
            s1.q(getNotesText(), getResources().getDimensionPixelSize(R$dimen.size_16_dp), getResources().getDimensionPixelSize(R$dimen.size_32_dp), getResources().getDimensionPixelSize(R$dimen.size_16_dp), getResources().getDimensionPixelSize(R$dimen.ticket_view_notice_bottom_margin) + p311xa.N.n(getNotesText()));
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
        int i10 = R$drawable.image_ticket_noimage;
        i iVarK0 = new i().k0(R$drawable.image_ticket_noimage);
        C4448t.e(iVarK0, "placeholder(...)");
        K.j(characterImage, imageUrl, i10, iVarK0);
    }

    private final void setTicketNickname(String ticketNickname) {
        if (ticketNickname != null) {
            getNickname().setText(ticketNickname);
            BrightTextView nickname = getNickname();
            int i10 = R$color.f37726b4;
            Context context = getContext();
            C4448t.e(context, "getContext(...)");
            nickname.setTextColor(R0.a(i10, context));
            return;
        }
        getNickname().setText(getContext().getString(R$string.label_ticket_default_nickname));
        BrightTextView nickname2 = getNickname();
        int i11 = R$color.f37728g2;
        Context context2 = getContext();
        C4448t.e(context2, "getContext(...)");
        nickname2.setTextColor(R0.a(i11, context2));
    }

    private final void setTicketNo(TicketInfoV7 ticketInfo) {
        getTicketNo().setText(g1.f(ticketInfo));
        if (g1.h(ticketInfo)) {
            getTicketNo().setCompoundDrawablesWithIntrinsicBounds(0, 0, R$drawable.icon_ticket_star_01, 0);
        }
    }

    private final void setTicketQrCode(TicketGroupTicketV3 ticket) {
        TicketInfoV7 ticketInfoV7Hn = ticket.Hn();
        String strSn = ticketInfoV7Hn != null ? ticketInfoV7Hn.Sn() : null;
        Date date = new Date();
        if (strSn == null) {
            getTicketQr().setVisibility(8);
            getTicketQr().setImageDrawable(null);
        } else if (C5737p.l(this.ticketUseDate, date)) {
            getTicketQr().setVisibility(0);
            K.e(getTicketQr(), strSn, null, 2, null);
        } else {
            getTicketQr().setVisibility(0);
            getTicketQr().setImageResource(R$drawable.qr_02);
        }
    }

    public final void b0(int state) {
        int i10;
        if (state == 1) {
            i10 = R$animator.fade_out;
        } else if (state != 2) {
            return;
        } else {
            i10 = R$animator.fade_in;
        }
        s1.H(getNotesText(), i10, 0, 0, null, null, 28, null);
    }

    public final TextView getNotesText() {
        return (TextView) this.notesText.getValue();
    }

    public final InterfaceC0429b getOnClickListener() {
        return this.onClickListener;
    }

    public final TicketDetailViewData getTicket() {
        return this.ticket;
    }

    public final Date getTicketUseDate() {
        return this.ticketUseDate;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        String strFn;
        TicketGroupTicketV3 ticketGroupTicket;
        getViewTreeObserver().removeOnPreDrawListener(this);
        d0();
        W8.a aVar = W8.a.f12775a;
        TicketDetailViewData ticketDetailViewData = this.ticket;
        if (ticketDetailViewData == null || (ticketGroupTicket = ticketDetailViewData.getTicketGroupTicket()) == null || (strFn = ticketGroupTicket.Fn()) == null) {
            strFn = "";
        }
        aVar.b(new TicketDetailViewGenerateEvent(strFn));
        return true;
    }

    public final void setOnClickListener(InterfaceC0429b interfaceC0429b) {
        if (C4448t.a(this.onClickListener, interfaceC0429b)) {
            return;
        }
        this.onClickListener = interfaceC0429b;
        getBackViewButton().setOnClickListener(new f(interfaceC0429b));
        getNoticeViewButton().setOnClickListener(new g(interfaceC0429b));
        getChangeDateButton().setOnClickListener(new h(interfaceC0429b));
    }

    public final void setTicket(TicketDetailViewData ticketDetailViewData) {
        TicketGroupTicketV3 ticketGroupTicket;
        TicketInfoV7 ticketInfoV7Hn;
        if (C4448t.a(this.ticket, ticketDetailViewData)) {
            return;
        }
        this.ticket = ticketDetailViewData;
        if (ticketDetailViewData == null || (ticketGroupTicket = ticketDetailViewData.getTicketGroupTicket()) == null || (ticketInfoV7Hn = ticketGroupTicket.Hn()) == null) {
            return;
        }
        setTicketNickname(ticketInfoV7Hn.ej());
        setTicketNo(ticketInfoV7Hn);
        getTicketType().setText(ticketInfoV7Hn.De());
        getAgeType().setText(ticketInfoV7Hn.xk());
        TicketInfoV7 ticketInfoV7Hn2 = ticketDetailViewData.getTicketGroupTicket().Hn();
        setTicketImage(ticketInfoV7Hn2 != null ? ticketInfoV7Hn2.On() : null);
        getChangeNickname().setOnClickListener(new e(ticketInfoV7Hn));
        getNoticeViewButton().setVisibility(g1.g(ticketDetailViewData.getTicketGroupTicket()) ? 0 : 8);
        getChangeDateButton().setVisibility(!g1.r(ticketInfoV7Hn) && g1.B(ticketDetailViewData.getTicketGroupTicket()) && ticketDetailViewData.getTicketGroupTicket().getOwner() ? 0 : 8);
        setTicketQrCode(ticketDetailViewData.getTicketGroupTicket());
        c0(this.ticketUseDate, ticketInfoV7Hn);
        getTicketDetailCardView().setTransitionName(getContext().getString(R$string.label_ticket_transition_name, ticketDetailViewData.getTicketGroupTicket().Fn()));
        setTag(getContext().getString(R$string.tag_ticket_detail_view, ticketDetailViewData.getTicketGroupTicket().Fn()));
    }

    public final void setTicketUseDate(Date value) {
        C4448t.f(value, "value");
        if (C4448t.a(this.ticketUseDate, value)) {
            return;
        }
        this.ticketUseDate = value;
        TextView useDate = getUseDate();
        String string = getContext().getString(R$string.label_date_format_1);
        C4448t.e(string, "getString(...)");
        useDate.setText(O.a(value, string));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        C4448t.f(context, "context");
        this.ticketQr = C4382l.e(this, R$id.image_ticket_qr);
        this.nickname = C4382l.e(this, R$id.text_nickname);
        this.ageType = C4382l.e(this, R$id.text_age_type);
        this.useDate = C4382l.e(this, R$id.text_use_date);
        this.ticketType = C4382l.e(this, R$id.text_ticket_type);
        this.ticketNo = C4382l.e(this, R$id.text_ticket_no);
        this.characterImage = C4382l.e(this, R$id.image_ticket_character);
        this.backViewButton = C4382l.e(this, R$id.back_view_button);
        this.noticeViewButton = C4382l.e(this, R$id.notice_view_button);
        this.changeNickname = C4382l.e(this, R$id.change_nickname_button);
        this.changeDateButton = C4382l.e(this, R$id.change_date_button);
        this.tdsLogo = C4382l.e(this, R$id.image_tds_logo);
        this.tdlLogo = C4382l.e(this, R$id.image_tdl_logo);
        this.ticketDetailCardView = C4382l.e(this, R$id.ticket_detail_card_view);
        this.notesText = C4382l.e(this, R$id.notes_text);
        this.ticketUseDate = new Date();
        androidx.databinding.f.e(LayoutInflater.from(context), R$layout.custom_ticket_detail, this, true);
        getViewTreeObserver().addOnPreDrawListener(this);
        setCameraDistance(getResources().getDisplayMetrics().density * 8000);
        setFillViewport(true);
    }
}
