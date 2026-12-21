package jp.tokyodisneyresort.portalapp.ui.ticket;

import A7.GetTicketInfoRequest;
import A8.b;
import D7.GetTicketInfoResponseV7;
import H8.p0;
import L7.I0;
import Tb.h;
import Y7.LoginSession;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.view.B;
import androidx.view.D;
import com.disney.id.android.Guest;
import io.realm.W;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.R$animator;
import jp.tokyodisneyresort.portalapp.R$id;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.R$transition;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.usedateselect.UseDateSelectActivity;
import jp.tokyodisneyresort.portalapp.utils.E0;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import p144kotlin.Metadata;
import p144kotlin.NoWhenBranchMatchedException;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p220qa.I;
import p220qa.TicketDetailViewGenerateEvent;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.B0;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.d;
import p283v8.t;
import p283v8.v;
import p296w8.C5508e4;
import p311xa.A0;
import p311xa.C5707a;
import p311xa.C5742s;
import p311xa.g1;
import p337za.G;
import p337za.k;
import p337za.l;
import p337za.q;
import p337za.w;

/* JADX INFO: compiled from: TicketDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0001VB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0004J\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0016\u0010\u0004J)\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\u0004R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001d\u00101\u001a\u0004\u0018\u00010-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u00100R)\u00108\u001a\u0010\u0012\f\u0012\n 4*\u0004\u0018\u00010303028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010)\u001a\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010P\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006W"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/TicketDetailActivity;", "LH8/p0;", "Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "Y4", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "Lza/G;", "V4", "y5", "Lqa/I;", "fromView", "toView", "B5", "(Lqa/I;Lqa/I;)V", "x5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "", "requestCode", "resultCode", "Landroid/content/Intent;", Guest.DATA, "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/widget/FrameLayout;", "X4", "()Landroid/widget/FrameLayout;", "S0", "i", "O", "Lt7/B0;", "E", "Lt7/B0;", "binding", "F", "Lza/k;", "b5", "()I", "selectedTicketPosition", "Ljava/util/Date;", "G", "a5", "()Ljava/util/Date;", "selectedTicketGroupDate", "", "", "kotlin.jvm.PlatformType", "H", "d5", "()Ljava/util/List;", "targetTicketEncryptNos", "Lv8/d;", "I", "Lv8/d;", "Z4", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/TicketDetailScreenStore;", "J", "Ljp/tokyodisneyresort/portalapp/flux/stores/TicketDetailScreenStore;", "c5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/TicketDetailScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/TicketDetailScreenStore;)V", "sharedStore", "Lw8/e4;", "V", "Lw8/e4;", "W4", "()Lw8/e4;", "setActionCreator", "(Lw8/e4;)V", "actionCreator", "Lic/b;", "W", "Lic/b;", "compositeSubscription", "X", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TicketDetailActivity extends p0 implements jp.tokyodisneyresort.portalapp.ui.ticket.b.InterfaceC0429b {

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private B0 binding;

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final k selectedTicketPosition = l.a(new Ka.a() { // from class: qa.w
        @Override // Ka.a
        public final Object invoke() {
            return Integer.valueOf(TicketDetailActivity.A5(this.f50482a));
        }
    });

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final k selectedTicketGroupDate = l.a(new Ka.a() { // from class: qa.x
        @Override // Ka.a
        public final Object invoke() {
            return TicketDetailActivity.z5(this.f50483a);
        }
    });

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final k targetTicketEncryptNos = l.a(new Ka.a() { // from class: qa.d
        @Override // Ka.a
        public final Object invoke() {
            return TicketDetailActivity.C5(this.f50463a);
        }
    });

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public d dispatcher;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public TicketDetailScreenStore sharedStore;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5508e4 actionCreator;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TicketDetailActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/TicketDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/Date;", "selectedTicketGroupDate", "", "selectedTicketPosition", "", "", "filteringTicketNos", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/util/Date;ILjava/util/List;)Landroid/content/Intent;", "KEY_TICKET_POSITION", "Ljava/lang/String;", "KEY_TICKET_GROUP_DATE", "KEY_TARGET_TICKET_ENCRYPT_NOS", "REQUEST_NICKNAME_CHANGE", "I", "REQUEST_DATE_CHANGE", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Intent b(Companion companion, Context context, Date date, int i10, List list, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                list = C4423q.k();
            }
            return companion.a(context, date, i10, list);
        }

        public final Intent a(Context context, Date selectedTicketGroupDate, int selectedTicketPosition, List<String> filteringTicketNos) {
            C4448t.f(context, "context");
            C4448t.f(selectedTicketGroupDate, "selectedTicketGroupDate");
            C4448t.f(filteringTicketNos, "filteringTicketNos");
            Intent intent = new Intent(context, (Class<?>) TicketDetailActivity.class);
            intent.putExtra("key_ticket_position", selectedTicketPosition);
            intent.putExtra("key_ticket_group_date", selectedTicketGroupDate);
            intent.putExtra("key_target_ticket_encrypt_nos", (String[]) filteringTicketNos.toArray(new String[0]));
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TicketDetailActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46458a;

        static {
            int[] iArr = new int[I.values().length];
            try {
                iArr[I.FRONT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[I.BACK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[I.NOTICE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f46458a = iArr;
        }
    }

    /* JADX INFO: compiled from: TicketDetailActivity.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J5\u0010\t\u001a\u00020\b2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/ticket/TicketDetailActivity$c", "Landroid/app/SharedElementCallback;", "", "", "names", "", "Landroid/view/View;", "sharedElements", "Lza/G;", "onMapSharedElements", "(Ljava/util/List;Ljava/util/Map;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends SharedElementCallback {
        c() {
        }

        @Override // android.app.SharedElementCallback
        public void onMapSharedElements(List<String> names, Map<String, View> sharedElements) {
            if (names != null) {
                names.clear();
            }
            if (sharedElements != null) {
                sharedElements.clear();
            }
            super.onMapSharedElements(names, sharedElements);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int A5(TicketDetailActivity ticketDetailActivity) {
        return ticketDetailActivity.getIntent().getIntExtra("key_ticket_position", -1);
    }

    private final void B5(I fromView, I toView) {
        q qVarA;
        I i10 = I.FRONT;
        C5707a.g(this, toView == i10 ? 1.0f : -1.0f);
        if (fromView != i10 || toView == i10) {
            I i11 = I.BACK;
            if ((fromView == i11 || fromView == I.NOTICE) && toView == i10) {
                d.c(Z4(), new ActionCreate[]{W4().c(toView)}, null, null, 6, null);
                B0 b10 = this.binding;
                if (b10 == null) {
                    C4448t.w("binding");
                    b10 = null;
                }
                TicketDetailFrontView ticketDetailFrontView = b10.f51936y;
                ticketDetailFrontView.Q(R$animator.card_flip_right_in, 0);
                ticketDetailFrontView.T(R$animator.ticket_detail_translate_fade_in, 0);
                if (fromView == i11) {
                    B0 b11 = this.binding;
                    if (b11 == null) {
                        C4448t.w("binding");
                        b11 = null;
                    }
                    TicketDetailBackView.L(b11.f51935x, R$animator.card_flip_right_out, 0, 4, 2, null);
                } else {
                    B0 b12 = this.binding;
                    if (b12 == null) {
                        C4448t.w("binding");
                        b12 = null;
                    }
                    TicketDetailNoticeView.d(b12.f51937z, R$animator.card_flip_right_out, 0, 4, 2, null);
                }
                U.x1(W2(), "Ticket_Front", null, 2, null);
                C4877d.f51552a.k(this, EnumC4875b.TICKET_DETAIL_FRONT);
                return;
            }
            return;
        }
        d.c(Z4(), new ActionCreate[]{W4().c(toView)}, null, null, 6, null);
        B0 b13 = this.binding;
        if (b13 == null) {
            C4448t.w("binding");
            b13 = null;
        }
        int selectedTicketPosition = b13.f51936y.getSelectedTicketPosition();
        B0 b14 = this.binding;
        if (b14 == null) {
            C4448t.w("binding");
            b14 = null;
        }
        TicketDetailFrontView ticketDetailFrontView2 = b14.f51936y;
        ticketDetailFrontView2.T(R$animator.ticket_detail_translate_fade_out, 4);
        ticketDetailFrontView2.Q(R$animator.card_flip_left_out, 4);
        if (toView == I.BACK) {
            B0 b15 = this.binding;
            if (b15 == null) {
                C4448t.w("binding");
                b15 = null;
            }
            b15.f51936y.T(R$animator.ticket_detail_translate_fade_out, 4);
            B0 b16 = this.binding;
            if (b16 == null) {
                C4448t.w("binding");
                b16 = null;
            }
            TicketDetailBackView ticketDetailBackView = b16.f51935x;
            ticketDetailBackView.setSelectedTicketPosition(selectedTicketPosition);
            TicketDetailBackView.L(ticketDetailBackView, R$animator.card_flip_left_in, 0, 0, 4, null);
            qVarA = w.a("Ticket_Back", EnumC4875b.TICKET_DETAIL_BACK);
        } else {
            B0 b17 = this.binding;
            if (b17 == null) {
                C4448t.w("binding");
                b17 = null;
            }
            b17.f51936y.T(R$animator.ticket_detail_translate_fade_out, 4);
            B0 b18 = this.binding;
            if (b18 == null) {
                C4448t.w("binding");
                b18 = null;
            }
            TicketDetailNoticeView ticketDetailNoticeView = b18.f51937z;
            ticketDetailNoticeView.setSelectedTicketPosition(selectedTicketPosition);
            TicketDetailNoticeView.d(ticketDetailNoticeView, R$animator.card_flip_left_in, 0, 0, 4, null);
            qVarA = w.a("Ticket_Information", EnumC4875b.TICKET_DETAIL_INFO);
        }
        String str = (String) qVarA.a();
        EnumC4875b enumC4875b = (EnumC4875b) qVarA.b();
        U.x1(W2(), str, null, 2, null);
        C4877d.f51552a.k(this, enumC4875b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List C5(TicketDetailActivity ticketDetailActivity) {
        List listL0;
        String[] stringArrayExtra = ticketDetailActivity.getIntent().getStringArrayExtra("key_target_ticket_encrypt_nos");
        return (stringArrayExtra == null || (listL0 = C4416j.l0(stringArrayExtra)) == null) ? C4423q.k() : listL0;
    }

    private final void V4() {
        W<TicketGroupTicketV3> wGn;
        W<TicketGroupTicketV3> wGn2;
        TicketGroupTicketV3 ticketGroupTicketV3;
        B0 b10 = this.binding;
        if (b10 == null) {
            C4448t.w("binding");
            b10 = null;
        }
        int selectedTicketPosition = b10.f51936y.getSelectedTicketPosition();
        TicketGroupV3 ticketGroupV3E = c5().N().e();
        boolean zT = (ticketGroupV3E == null || (wGn2 = ticketGroupV3E.Gn()) == null || (ticketGroupTicketV3 = (TicketGroupTicketV3) C4423q.o0(wGn2, selectedTicketPosition)) == null) ? false : g1.t(ticketGroupTicketV3);
        if (ticketGroupV3E == null || (wGn = ticketGroupV3E.Gn()) == null || !(!wGn.isEmpty()) || zT) {
            setResult(-1, getIntent());
            y5();
        } else {
            Intent intent = new Intent();
            intent.putExtra("key_ticket_position", selectedTicketPosition);
            setResult(-1, intent);
        }
        supportFinishAfterTransition();
    }

    private final TicketGroupTicketV3 Y4() {
        W<TicketGroupTicketV3> wGn;
        B0 b10 = this.binding;
        if (b10 == null) {
            C4448t.w("binding");
            b10 = null;
        }
        int selectedTicketPosition = b10.f51936y.getSelectedTicketPosition();
        TicketGroupV3 ticketGroupV3E = c5().N().e();
        if (ticketGroupV3E == null || (wGn = ticketGroupV3E.Gn()) == null) {
            return null;
        }
        return (TicketGroupTicketV3) C4423q.o0(wGn, selectedTicketPosition);
    }

    private final Date a5() {
        return (Date) this.selectedTicketGroupDate.getValue();
    }

    private final int b5() {
        return ((Number) this.selectedTicketPosition.getValue()).intValue();
    }

    private final List<String> d5() {
        return (List) this.targetTicketEncryptNos.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G e5(TicketDetailActivity ticketDetailActivity, boolean z10) {
        if (z10) {
            d.c(ticketDetailActivity.Z4(), new ActionCreate[]{ticketDetailActivity.W4().e()}, null, null, 6, null);
            TicketGroupTicketV3 ticketGroupTicketV3Y4 = ticketDetailActivity.Y4();
            if (ticketGroupTicketV3Y4 != null) {
                ticketDetailActivity.startActivityForResult(UseDateSelectActivity.Companion.b(UseDateSelectActivity.INSTANCE, ticketDetailActivity, C4423q.e(ticketGroupTicketV3Y4.Fn()), ticketGroupTicketV3Y4.Gn(), null, true, 8, null), 1001);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G f5(final TicketDetailActivity ticketDetailActivity, B addCallback) {
        C4448t.f(addCallback, "$this$addCallback");
        I iE = ticketDetailActivity.c5().K().e();
        int i10 = iE == null ? -1 : b.f46458a[iE.ordinal()];
        if (i10 == -1 || i10 == 1) {
            B0 b10 = ticketDetailActivity.binding;
            if (b10 == null) {
                C4448t.w("binding");
                b10 = null;
            }
            b10.f51936y.N(new Ka.a() { // from class: qa.k
                @Override // Ka.a
                public final Object invoke() {
                    return TicketDetailActivity.g5(this.f50470a);
                }
            });
        } else {
            if (i10 != 2 && i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ticketDetailActivity.B5(iE, I.FRONT);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G g5(TicketDetailActivity ticketDetailActivity) {
        ticketDetailActivity.V4();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h5(TicketDetailActivity ticketDetailActivity) {
        ticketDetailActivity.getOnBackPressedDispatcher().l();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i5(TicketDetailActivity ticketDetailActivity) {
        ticketDetailActivity.x5();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j5(TicketDetailActivity ticketDetailActivity) {
        ticketDetailActivity.B5(I.BACK, I.FRONT);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k5(TicketDetailActivity ticketDetailActivity) {
        ticketDetailActivity.B5(I.NOTICE, I.FRONT);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    public static final G l5(TicketDetailActivity ticketDetailActivity, TicketGroupV3 ticketGroupV3) {
        W<TicketGroupTicketV3> wGn;
        if (ticketGroupV3 == null || (wGn = ticketGroupV3.Gn()) == null) {
            ticketDetailActivity.V4();
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator<TicketGroupTicketV3> it = wGn.iterator();
            while (it.hasNext()) {
                TicketInfoV7 ticketInfoV7Hn = it.next().Hn();
                if (ticketInfoV7Hn != null) {
                    arrayList.add(ticketInfoV7Hn);
                }
            }
            B0 b10 = null;
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                B0 b11 = ticketDetailActivity.binding;
                if (b11 == null) {
                    C4448t.w("binding");
                    b11 = null;
                }
                TicketDetailFrontView ticketDetailFrontView = b11.f51936y;
                ticketDetailFrontView.setViewData(ticketGroupV3);
                ticketDetailFrontView.setSelectedTicketPosition(ticketDetailActivity.b5());
                B0 b12 = ticketDetailActivity.binding;
                if (b12 == null) {
                    C4448t.w("binding");
                    b12 = null;
                }
                b12.f51935x.setTicketGroup(ticketGroupV3);
                B0 b13 = ticketDetailActivity.binding;
                if (b13 == null) {
                    C4448t.w("binding");
                } else {
                    b10 = b13;
                }
                b10.f51937z.setTicketInfoList(arrayList);
            } else {
                ticketDetailActivity.V4();
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m5(TicketDetailActivity ticketDetailActivity, GetTicketInfoResponseV7 it) {
        C4448t.f(it, "it");
        d.c(ticketDetailActivity.Z4(), new ActionCreate[]{ticketDetailActivity.W4().g()}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n5(TicketDetailActivity ticketDetailActivity, FastPassEntitlementResponseV6 fastPassEntitlement) {
        C4448t.f(fastPassEntitlement, "fastPassEntitlement");
        d.c(ticketDetailActivity.Z4(), new ActionCreate[]{ticketDetailActivity.W4().j(ticketDetailActivity.c5().N().e(), ticketDetailActivity.c5().M().e())}, null, null, 6, null);
        B0 b10 = ticketDetailActivity.binding;
        if (b10 == null) {
            C4448t.w("binding");
            b10 = null;
        }
        b10.f51936y.getReloadButton().M();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o5(TicketDetailActivity ticketDetailActivity, boolean z10) {
        if (z10) {
            d.c(ticketDetailActivity.Z4(), new ActionCreate[]{ticketDetailActivity.W4().d(false)}, null, null, 6, null);
            B0 b10 = ticketDetailActivity.binding;
            if (b10 == null) {
                C4448t.w("binding");
                b10 = null;
            }
            BrightTextView brightTextView = (BrightTextView) b10.f51936y.findViewById(R$id.text_nickname);
            if (brightTextView != null) {
                brightTextView.s();
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p5(TicketDetailActivity ticketDetailActivity, RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<destruct>");
        t progress = requestStatus.getProgress();
        v displayType = requestStatus.getDisplayType();
        v vVar = v.FULL_SCREEN;
        if (displayType == vVar && progress == t.REQUESTING) {
            ticketDetailActivity.v4(ticketDetailActivity);
        } else if (displayType == vVar && progress == t.SUCCEEDED) {
            ticketDetailActivity.q();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G q5(final TicketDetailActivity ticketDetailActivity, final A8.b it) {
        C4448t.f(it, "it");
        ticketDetailActivity.q();
        Throwable error = it.getError();
        if (!(error instanceof ApiException)) {
            Ka.a aVar = new Ka.a() { // from class: qa.o
                @Override // Ka.a
                public final Object invoke() {
                    return TicketDetailActivity.t5(this.f50474a, it);
                }
            };
            Throwable error2 = it.getError();
            Ka.a aVar2 = new Ka.a() { // from class: qa.p
                @Override // Ka.a
                public final Object invoke() {
                    return TicketDetailActivity.u5();
                }
            };
            N n10 = N.DIALOG;
            String string = ticketDetailActivity.getString(R$string.label_dialog_title_error);
            C4448t.e(string, "getString(...)");
            M.s(ticketDetailActivity, error2, aVar2, aVar, n10, string, false, 64, null);
        } else if (C5742s.U(error)) {
            M.S(C5742s.h(error, ticketDetailActivity, false, null, 6, null));
        } else {
            M.s(ticketDetailActivity, it.getError(), new Ka.a() { // from class: qa.m
                @Override // Ka.a
                public final Object invoke() {
                    return TicketDetailActivity.s5();
                }
            }, new Ka.a() { // from class: qa.l
                @Override // Ka.a
                public final Object invoke() {
                    return TicketDetailActivity.r5(this.f50471a, it);
                }
            }, N.DIALOG, null, false, 96, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r5(TicketDetailActivity ticketDetailActivity, A8.b bVar) {
        d dVarZ4 = ticketDetailActivity.Z4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarZ4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t5(TicketDetailActivity ticketDetailActivity, A8.b bVar) {
        d dVarZ4 = ticketDetailActivity.Z4();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarZ4, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v5(TicketDetailActivity ticketDetailActivity, TicketDetailViewGenerateEvent ticketDetailViewGenerateEvent) {
        String encryptTicketNo = ticketDetailViewGenerateEvent.getEncryptTicketNo();
        B0 b10 = ticketDetailActivity.binding;
        if (b10 == null) {
            C4448t.w("binding");
            b10 = null;
        }
        if (C4448t.a(encryptTicketNo, b10.f51936y.getSelectedTicketCode())) {
            ticketDetailActivity.supportStartPostponedEnterTransition();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void x5() {
        q qVar;
        W<TicketGroupTicketV3> wGn;
        TicketGroupV3 ticketGroupV3E = c5().N().e();
        if (ticketGroupV3E == null || (wGn = ticketGroupV3E.Gn()) == null) {
            qVar = new q(C4423q.k(), C4423q.k());
        } else {
            ArrayList arrayList = new ArrayList();
            for (TicketGroupTicketV3 ticketGroupTicketV3 : wGn) {
                if (ticketGroupTicketV3.Gn() == I0.PURCHASE) {
                    arrayList.add(ticketGroupTicketV3);
                }
            }
            ArrayList arrayList2 = new ArrayList(C4423q.v(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((TicketGroupTicketV3) it.next()).Fn());
            }
            ArrayList arrayList3 = new ArrayList();
            for (TicketGroupTicketV3 ticketGroupTicketV4 : wGn) {
                if (ticketGroupTicketV4.Gn() == I0.QR_CODE_READING) {
                    arrayList3.add(ticketGroupTicketV4);
                }
            }
            ArrayList arrayList4 = new ArrayList(C4423q.v(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((TicketGroupTicketV3) it2.next()).Fn());
            }
            qVar = new q(arrayList2, arrayList4);
        }
        d.c(Z4(), new ActionCreate[]{W4().i(new GetTicketInfoRequest((List) qVar.a(), (List) qVar.b()))}, null, null, 6, null);
    }

    private final void y5() {
        setEnterSharedElementCallback(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Date z5(TicketDetailActivity ticketDetailActivity) {
        Serializable serializableExtra = ticketDetailActivity.getIntent().getSerializableExtra("key_ticket_group_date");
        if (serializableExtra instanceof Date) {
            return (Date) serializableExtra;
        }
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.ticket.b.InterfaceC0429b
    public void O() {
        TicketGroupTicketV3 ticketGroupTicketV3Y4 = Y4();
        if (ticketGroupTicketV3Y4 != null) {
            d.c(Z4(), new ActionCreate[]{W4().h(ticketGroupTicketV3Y4.Fn())}, v.FULL_SCREEN, null, 4, null);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.ticket.b.InterfaceC0429b
    public void S0() {
        B5(I.FRONT, I.BACK);
    }

    public final C5508e4 W4() {
        C5508e4 c5508e4 = this.actionCreator;
        if (c5508e4 != null) {
            return c5508e4;
        }
        C4448t.w("actionCreator");
        return null;
    }

    @Override // H8.p0
    /* JADX INFO: renamed from: X4, reason: merged with bridge method [inline-methods] */
    public FrameLayout U2() {
        B0 b10 = this.binding;
        if (b10 == null) {
            C4448t.w("binding");
            b10 = null;
        }
        FrameLayout container = b10.f51934w;
        C4448t.e(container, "container");
        return container;
    }

    public final d Z4() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    public final TicketDetailScreenStore c5() {
        TicketDetailScreenStore ticketDetailScreenStore = this.sharedStore;
        if (ticketDetailScreenStore != null) {
            return ticketDetailScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.ticket.b.InterfaceC0429b
    public void i() {
        B5(I.FRONT, I.NOTICE);
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 1000) {
            if (requestCode != 1001) {
                return;
            }
            if (resultCode == -1) {
                setResult(-1, data);
            }
            finish();
            return;
        }
        if (resultCode != -1) {
            return;
        }
        LoginSession loginSession = f3().getUserStore().b().getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        Date dateA5 = a5();
        if (dateA5 != null) {
            d.c(Z4(), new ActionCreate[]{W4().f(dateA5, d5(), zF), W4().d(true)}, null, null, 6, null);
        }
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        getWindow().requestFeature(12);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(R$transition.ticket_shared_element);
        getWindow().setSharedElementEnterTransition(transitionInflateTransition);
        getWindow().setSharedElementExitTransition(transitionInflateTransition);
        supportPostponeEnterTransition();
        super.onCreate(savedInstanceState);
        B0 b0D = B0.D(getLayoutInflater());
        this.binding = b0D;
        if (b0D == null) {
            C4448t.w("binding");
            b0D = null;
        }
        setContentView(b0D.o());
        D.b(getOnBackPressedDispatcher(), null, false, new Ka.l() { // from class: qa.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.f5(this.f50464a, (B) obj);
            }
        }, 3, null);
        B0 b10 = this.binding;
        if (b10 == null) {
            C4448t.w("binding");
            b10 = null;
        }
        TicketDetailFrontView ticketDetailFrontView = b10.f51936y;
        ticketDetailFrontView.setOnClickCloseListener(new Ka.a() { // from class: qa.f
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailActivity.h5(this.f50465a);
            }
        });
        ticketDetailFrontView.setOnClickListener(this);
        ticketDetailFrontView.getReloadButton().setOnRequireRefresh(new Ka.a() { // from class: qa.g
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailActivity.i5(this.f50466a);
            }
        });
        B0 b11 = this.binding;
        if (b11 == null) {
            C4448t.w("binding");
            b11 = null;
        }
        b11.f51935x.setOnClickLister(new Ka.a() { // from class: qa.h
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailActivity.j5(this.f50467a);
            }
        });
        B0 b12 = this.binding;
        if (b12 == null) {
            C4448t.w("binding");
            b12 = null;
        }
        b12.f51937z.setOnClickLister(new Ka.a() { // from class: qa.i
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailActivity.k5(this.f50468a);
            }
        });
        C5707a.g(this, 1.0f);
        LoginSession loginSession = f3().getUserStore().b().getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        Date dateA5 = a5();
        if (dateA5 != null) {
            d.c(Z4(), new ActionCreate[]{W4().f(dateA5, d5(), zF)}, null, null, 6, null);
        }
        A0.z(c5().P(), this, new Ka.l() { // from class: qa.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.e5(this.f50469a, ((Boolean) obj).booleanValue());
            }
        });
        U.x1(W2(), "Ticket_Front", null, 2, null);
        C4877d.f51552a.k(this, EnumC4875b.TICKET_DETAIL_FRONT);
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
        this.compositeSubscription = new ic.b();
        A0.z(c5().N(), this, new Ka.l() { // from class: qa.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.l5(this.f50462a, (TicketGroupV3) obj);
            }
        });
        A0.z(c5().M(), this, new Ka.l() { // from class: qa.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.m5(this.f50473a, (GetTicketInfoResponseV7) obj);
            }
        });
        A0.z(c5().L(), this, new Ka.l() { // from class: qa.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.n5(this.f50476a, (FastPassEntitlementResponseV6) obj);
            }
        });
        A0.z(c5().S(), this, new Ka.l() { // from class: qa.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.o5(this.f50477a, ((Boolean) obj).booleanValue());
            }
        });
        A0.z(c5().f(), this, new Ka.l() { // from class: qa.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.p5(this.f50478a, (RequestStatus) obj);
            }
        });
        A0.z(c5().a(), this, new Ka.l() { // from class: qa.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.q5(this.f50479a, (b) obj);
            }
        });
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C4448t.w("compositeSubscription");
            bVar = null;
        }
        Tb.c cVarF = W8.a.f12775a.a(TicketDetailViewGenerateEvent.class).f(new E0());
        final Ka.l lVar = new Ka.l() { // from class: qa.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.v5(this.f50480a, (TicketDetailViewGenerateEvent) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: qa.v
            @Override // Xb.b
            public final void a(Object obj) {
                TicketDetailActivity.w5(lVar, obj);
            }
        });
        C4448t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        C5707a.f(this);
        super.onStop();
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C4448t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
        y4();
    }
}
