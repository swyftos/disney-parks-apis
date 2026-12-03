package jp.tokyodisneyresort.portalapp.ui.ticket;

import B8.b;
import D7.j;
import D8.User;
import G7.g;
import I8.q0;
import O7.I0;
import Tb.h;
import U7.C1946s;
import U7.C1960z0;
import U7.e1;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.B;
import androidx.activity.D;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.m;
import io.realm.W;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ApiException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FastPassEntitlementResponseV6;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import jp.tokyodisneyresort.portalapp.flux.stores.TicketDetailScreenStore;
import jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailActivity;
import jp.tokyodisneyresort.portalapp.ui.usedateselect.UseDateSelectActivity;
import jp.tokyodisneyresort.portalapp.utils.C0;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1314j;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p052ra.I;
import p052ra.TicketDetailViewGenerateEvent;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.d;
import p066w8.s;
import p066w8.u;
import p070x8.D3;
import p079za.G;
import p079za.k;
import p079za.l;
import p079za.q;
import p079za.w;
import x7.B0;

/* JADX INFO: compiled from: TicketDetailActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0001VB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0004J\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0016\u0010\u0004J)\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\bH\u0016¢\u0006\u0004\b#\u0010\u0004R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001d\u00101\u001a\u0004\u0018\u00010-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b/\u00100R)\u00108\u001a\u0010\u0012\f\u0012\n 4*\u0004\u0018\u00010303028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010)\u001a\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010P\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006W"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/TicketDetailActivity;", "LI8/q0;", "Ljp/tokyodisneyresort/portalapp/ui/ticket/b$b;", "<init>", "()V", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "a5", "()Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "Lza/G;", "X4", "A5", "Lra/I;", "fromView", "toView", "D5", "(Lra/I;Lra/I;)V", "z5", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/widget/FrameLayout;", "Z4", "()Landroid/widget/FrameLayout;", "S0", "h", "R", "Lx7/B0;", "F", "Lx7/B0;", "binding", "G", "Lza/k;", "d5", "()I", "selectedTicketPosition", "Ljava/util/Date;", "H", "c5", "()Ljava/util/Date;", "selectedTicketGroupDate", "", "", "kotlin.jvm.PlatformType", "I", "f5", "()Ljava/util/List;", "targetTicketEncryptNos", "Lw8/d;", "J", "Lw8/d;", "b5", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Ljp/tokyodisneyresort/portalapp/flux/stores/TicketDetailScreenStore;", "V", "Ljp/tokyodisneyresort/portalapp/flux/stores/TicketDetailScreenStore;", "e5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/TicketDetailScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/TicketDetailScreenStore;)V", "sharedStore", "Lx8/D3;", "W", "Lx8/D3;", "Y4", "()Lx8/D3;", "setActionCreator", "(Lx8/D3;)V", "actionCreator", "Lic/b;", "X", "Lic/b;", "compositeSubscription", "Y", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class TicketDetailActivity extends q0 implements jp.tokyodisneyresort.portalapp.ui.ticket.b.InterfaceC0160b {

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private B0 binding;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final k selectedTicketPosition = l.a(new Ka.a() { // from class: ra.w
        @Override // Ka.a
        public final Object invoke() {
            return Integer.valueOf(TicketDetailActivity.C5(this.a));
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final k selectedTicketGroupDate = l.a(new Ka.a() { // from class: ra.x
        @Override // Ka.a
        public final Object invoke() {
            return TicketDetailActivity.B5(this.a);
        }
    });

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final k targetTicketEncryptNos = l.a(new Ka.a() { // from class: ra.d
        @Override // Ka.a
        public final Object invoke() {
            return TicketDetailActivity.E5(this.a);
        }
    });

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    @o7.a
    public d dispatcher;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @o7.a
    public TicketDetailScreenStore sharedStore;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @o7.a
    public D3 actionCreator;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private ic.b compositeSubscription;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.ticket.TicketDetailActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TicketDetailActivity.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/ticket/TicketDetailActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/util/Date;", "selectedTicketGroupDate", "", "selectedTicketPosition", "", "", "filteringTicketNos", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/util/Date;ILjava/util/List;)Landroid/content/Intent;", "KEY_TICKET_POSITION", "Ljava/lang/String;", "KEY_TICKET_GROUP_DATE", "KEY_TARGET_TICKET_ENCRYPT_NOS", "REQUEST_NICKNAME_CHANGE", "I", "REQUEST_DATE_CHANGE", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Intent b(Companion companion, Context context, Date date, int i, List list, int i2, Object obj) {
            if ((i2 & 8) != 0) {
                list = C1321q.k();
            }
            return companion.a(context, date, i, list);
        }

        public final Intent a(Context context, Date selectedTicketGroupDate, int selectedTicketPosition, List<String> filteringTicketNos) {
            C1346t.f(context, "context");
            C1346t.f(selectedTicketGroupDate, "selectedTicketGroupDate");
            C1346t.f(filteringTicketNos, "filteringTicketNos");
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
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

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
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: TicketDetailActivity.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J5\u0010\t\u001a\u00020\b2\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/ticket/TicketDetailActivity$c", "Landroid/app/SharedElementCallback;", "", "", "names", "", "Landroid/view/View;", "sharedElements", "Lza/G;", "onMapSharedElements", "(Ljava/util/List;Ljava/util/Map;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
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

    /* JADX WARN: Multi-variable type inference failed */
    private final void A5() {
        setEnterSharedElementCallback(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Date B5(TicketDetailActivity ticketDetailActivity) {
        Serializable serializableExtra = ticketDetailActivity.getIntent().getSerializableExtra("key_ticket_group_date");
        if (serializableExtra instanceof Date) {
            return (Date) serializableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final int C5(TicketDetailActivity ticketDetailActivity) {
        return ticketDetailActivity.getIntent().getIntExtra("key_ticket_position", -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void D5(I fromView, I toView) {
        q qVarA;
        I i = I.FRONT;
        U7.a.g(this, toView == i ? 1.0f : -1.0f);
        B0 b0 = null;
        if (fromView != i || toView == i) {
            I i2 = I.BACK;
            if ((fromView == i2 || fromView == I.NOTICE) && toView == i) {
                d.c(b5(), new ActionCreate[]{Y4().c(toView)}, null, null, 6, null);
                B0 b1 = this.binding;
                if (b1 == null) {
                    C1346t.w("binding");
                    b1 = null;
                }
                TicketDetailFrontView ticketDetailFrontView = b1.y;
                ticketDetailFrontView.P(R.animator.card_flip_right_in, 0);
                ticketDetailFrontView.S(R.animator.ticket_detail_translate_fade_in, 0);
                if (fromView == i2) {
                    B0 b2 = this.binding;
                    if (b2 == null) {
                        C1346t.w("binding");
                    } else {
                        b0 = b2;
                    }
                    TicketDetailBackView.K(b0.x, R.animator.card_flip_right_out, 0, 4, 2, null);
                } else {
                    B0 b3 = this.binding;
                    if (b3 == null) {
                        C1346t.w("binding");
                    } else {
                        b0 = b3;
                    }
                    TicketDetailNoticeView.d(b0.z, R.animator.card_flip_right_out, 0, 4, 2, null);
                }
                X2().w1("Ticket_Front");
                w7.d.a.k(this, w7.b.d);
                return;
            }
            return;
        }
        d.c(b5(), new ActionCreate[]{Y4().c(toView)}, null, null, 6, null);
        B0 b4 = this.binding;
        if (b4 == null) {
            C1346t.w("binding");
            b4 = null;
        }
        int selectedTicketPosition = b4.y.getSelectedTicketPosition();
        B0 b5 = this.binding;
        if (b5 == null) {
            C1346t.w("binding");
            b5 = null;
        }
        TicketDetailFrontView ticketDetailFrontView2 = b5.y;
        ticketDetailFrontView2.S(R.animator.ticket_detail_translate_fade_out, 4);
        ticketDetailFrontView2.P(R.animator.card_flip_left_out, 4);
        if (toView == I.BACK) {
            B0 b6 = this.binding;
            if (b6 == null) {
                C1346t.w("binding");
                b6 = null;
            }
            b6.y.S(R.animator.ticket_detail_translate_fade_out, 4);
            B0 b7 = this.binding;
            if (b7 == null) {
                C1346t.w("binding");
            } else {
                b0 = b7;
            }
            TicketDetailBackView ticketDetailBackView = b0.x;
            ticketDetailBackView.setSelectedTicketPosition(selectedTicketPosition);
            TicketDetailBackView.K(ticketDetailBackView, R.animator.card_flip_left_in, 0, 0, 4, null);
            qVarA = w.a("Ticket_Back", w7.b.e);
        } else {
            B0 b8 = this.binding;
            if (b8 == null) {
                C1346t.w("binding");
                b8 = null;
            }
            b8.y.S(R.animator.ticket_detail_translate_fade_out, 4);
            B0 b10 = this.binding;
            if (b10 == null) {
                C1346t.w("binding");
            } else {
                b0 = b10;
            }
            TicketDetailNoticeView ticketDetailNoticeView = b0.z;
            ticketDetailNoticeView.setSelectedTicketPosition(selectedTicketPosition);
            TicketDetailNoticeView.d(ticketDetailNoticeView, R.animator.card_flip_left_in, 0, 0, 4, null);
            qVarA = w.a("Ticket_Information", w7.b.f);
        }
        String str = (String) qVarA.a();
        w7.b bVar = (w7.b) qVarA.b();
        X2().w1(str);
        w7.d.a.k(this, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final List E5(TicketDetailActivity ticketDetailActivity) {
        List listL0;
        String[] stringArrayExtra = ticketDetailActivity.getIntent().getStringArrayExtra("key_target_ticket_encrypt_nos");
        return (stringArrayExtra == null || (listL0 = C1314j.l0(stringArrayExtra)) == null) ? C1321q.k() : listL0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void X4() {
        W wAn;
        W wAn2;
        TicketGroupTicketV3 ticketGroupTicketV3;
        B0 b0 = this.binding;
        if (b0 == null) {
            C1346t.w("binding");
            b0 = null;
        }
        int selectedTicketPosition = b0.y.getSelectedTicketPosition();
        TicketGroupV3 ticketGroupV3 = (TicketGroupV3) e5().N().e();
        boolean zT = (ticketGroupV3 == null || (wAn2 = ticketGroupV3.an()) == null || (ticketGroupTicketV3 = (TicketGroupTicketV3) C1321q.o0(wAn2, selectedTicketPosition)) == null) ? false : e1.t(ticketGroupTicketV3);
        if (ticketGroupV3 == null || (wAn = ticketGroupV3.an()) == null || !(!wAn.isEmpty()) || zT) {
            setResult(-1, getIntent());
            A5();
        } else {
            Intent intent = new Intent();
            intent.putExtra("key_ticket_position", selectedTicketPosition);
            setResult(-1, intent);
        }
        supportFinishAfterTransition();
    }

    private final TicketGroupTicketV3 a5() {
        W wAn;
        B0 b0 = this.binding;
        if (b0 == null) {
            C1346t.w("binding");
            b0 = null;
        }
        int selectedTicketPosition = b0.y.getSelectedTicketPosition();
        TicketGroupV3 ticketGroupV3 = (TicketGroupV3) e5().N().e();
        if (ticketGroupV3 == null || (wAn = ticketGroupV3.an()) == null) {
            return null;
        }
        return (TicketGroupTicketV3) C1321q.o0(wAn, selectedTicketPosition);
    }

    private final Date c5() {
        return (Date) this.selectedTicketGroupDate.getValue();
    }

    private final int d5() {
        return ((Number) this.selectedTicketPosition.getValue()).intValue();
    }

    private final List<String> f5() {
        return (List) this.targetTicketEncryptNos.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G g5(TicketDetailActivity ticketDetailActivity, boolean z) {
        if (z) {
            d.c(ticketDetailActivity.b5(), new ActionCreate[]{ticketDetailActivity.Y4().e()}, null, null, 6, null);
            TicketGroupTicketV3 ticketGroupTicketV3A5 = ticketDetailActivity.a5();
            if (ticketGroupTicketV3A5 != null) {
                ticketDetailActivity.startActivityForResult(UseDateSelectActivity.Companion.b(UseDateSelectActivity.INSTANCE, ticketDetailActivity, C1321q.e(ticketGroupTicketV3A5.Zm()), ticketGroupTicketV3A5.an(), null, true, 8, null), 1001);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G h5(final TicketDetailActivity ticketDetailActivity, B addCallback) {
        C1346t.f(addCallback, "$this$addCallback");
        I i = (I) ticketDetailActivity.e5().K().e();
        int i2 = i == null ? -1 : b.a[i.ordinal()];
        if (i2 == -1 || i2 == 1) {
            B0 b0 = ticketDetailActivity.binding;
            if (b0 == null) {
                C1346t.w("binding");
                b0 = null;
            }
            b0.y.M(new Ka.a() { // from class: ra.k
                @Override // Ka.a
                public final Object invoke() {
                    return TicketDetailActivity.i5(this.a);
                }
            });
        } else {
            if (i2 != 2 && i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ticketDetailActivity.D5(i, I.FRONT);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G i5(TicketDetailActivity ticketDetailActivity) {
        ticketDetailActivity.X4();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G j5(TicketDetailActivity ticketDetailActivity) {
        ticketDetailActivity.getOnBackPressedDispatcher().l();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k5(TicketDetailActivity ticketDetailActivity) {
        ticketDetailActivity.z5();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l5(TicketDetailActivity ticketDetailActivity) {
        ticketDetailActivity.D5(I.BACK, I.FRONT);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m5(TicketDetailActivity ticketDetailActivity) {
        ticketDetailActivity.D5(I.NOTICE, I.FRONT);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    public static final G n5(TicketDetailActivity ticketDetailActivity, TicketGroupV3 ticketGroupV3) {
        W wAn;
        if (ticketGroupV3 == null || (wAn = ticketGroupV3.an()) == null) {
            ticketDetailActivity.X4();
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator it = wAn.iterator();
            while (it.hasNext()) {
                TicketInfoV7 ticketInfoV7Bn = ((TicketGroupTicketV3) it.next()).bn();
                if (ticketInfoV7Bn != null) {
                    arrayList.add(ticketInfoV7Bn);
                }
            }
            B0 b0 = null;
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                B0 b1 = ticketDetailActivity.binding;
                if (b1 == null) {
                    C1346t.w("binding");
                    b1 = null;
                }
                TicketDetailFrontView ticketDetailFrontView = b1.y;
                ticketDetailFrontView.setViewData(ticketGroupV3);
                ticketDetailFrontView.setSelectedTicketPosition(ticketDetailActivity.d5());
                B0 b2 = ticketDetailActivity.binding;
                if (b2 == null) {
                    C1346t.w("binding");
                    b2 = null;
                }
                b2.x.setTicketGroup(ticketGroupV3);
                B0 b3 = ticketDetailActivity.binding;
                if (b3 == null) {
                    C1346t.w("binding");
                } else {
                    b0 = b3;
                }
                b0.z.setTicketInfoList(arrayList);
            } else {
                ticketDetailActivity.X4();
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o5(TicketDetailActivity ticketDetailActivity, g it) {
        C1346t.f(it, "it");
        d.c(ticketDetailActivity.b5(), new ActionCreate[]{ticketDetailActivity.Y4().g()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p5(TicketDetailActivity ticketDetailActivity, FastPassEntitlementResponseV6 fastPassEntitlement) {
        C1346t.f(fastPassEntitlement, "fastPassEntitlement");
        d.c(ticketDetailActivity.b5(), new ActionCreate[]{ticketDetailActivity.Y4().j((TicketGroupV3) ticketDetailActivity.e5().N().e(), (g) ticketDetailActivity.e5().M().e())}, null, null, 6, null);
        B0 b0 = ticketDetailActivity.binding;
        if (b0 == null) {
            C1346t.w("binding");
            b0 = null;
        }
        b0.y.getReloadButton().L();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final G q5(TicketDetailActivity ticketDetailActivity, boolean z) {
        if (z) {
            d.c(ticketDetailActivity.b5(), new ActionCreate[]{ticketDetailActivity.Y4().d(false)}, null, null, 6, null);
            B0 b0 = ticketDetailActivity.binding;
            if (b0 == null) {
                C1346t.w("binding");
                b0 = null;
            }
            BrightTextView brightTextView = (BrightTextView) b0.y.findViewById(R.id.text_nickname);
            if (brightTextView != null) {
                brightTextView.s();
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G r5(TicketDetailActivity ticketDetailActivity, RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<destruct>");
        s progress = requestStatus.getProgress();
        u displayType = requestStatus.getDisplayType();
        u uVar = u.FULL_SCREEN;
        if (displayType == uVar && progress == s.REQUESTING) {
            ticketDetailActivity.x4(ticketDetailActivity);
        } else if (displayType == uVar && progress == s.SUCCEEDED) {
            ticketDetailActivity.o();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G s5(final TicketDetailActivity ticketDetailActivity, final B8.b it) {
        C1346t.f(it, "it");
        ticketDetailActivity.o();
        Throwable error = it.getError();
        if (!(error instanceof ApiException)) {
            Ka.a aVar = new Ka.a() { // from class: ra.o
                @Override // Ka.a
                public final Object invoke() {
                    return TicketDetailActivity.v5(this.a, it);
                }
            };
            Throwable error2 = it.getError();
            Ka.a aVar2 = new Ka.a() { // from class: ra.p
                @Override // Ka.a
                public final Object invoke() {
                    return TicketDetailActivity.w5();
                }
            };
            L l = L.DIALOG;
            String string = ticketDetailActivity.getString(R.string.label_dialog_title_error);
            C1346t.e(string, "getString(...)");
            K.s(ticketDetailActivity, error2, aVar2, aVar, l, string, false, 64, null);
        } else if (C1946s.V(error)) {
            K.S(C1946s.h(error, ticketDetailActivity, false, null, 6, null));
        } else {
            K.s(ticketDetailActivity, it.getError(), new Ka.a() { // from class: ra.m
                @Override // Ka.a
                public final Object invoke() {
                    return TicketDetailActivity.u5();
                }
            }, new Ka.a() { // from class: ra.l
                @Override // Ka.a
                public final Object invoke() {
                    return TicketDetailActivity.t5(this.a, it);
                }
            }, L.DIALOG, null, false, 96, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t5(TicketDetailActivity ticketDetailActivity, B8.b bVar) {
        d dVarB5 = ticketDetailActivity.b5();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarB5, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v5(TicketDetailActivity ticketDetailActivity, B8.b bVar) {
        d dVarB5 = ticketDetailActivity.b5();
        ActionCreate[] actions = bVar.getActions();
        d.c(dVarB5, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x5(TicketDetailActivity ticketDetailActivity, TicketDetailViewGenerateEvent ticketDetailViewGenerateEvent) {
        String encryptTicketNo = ticketDetailViewGenerateEvent.getEncryptTicketNo();
        B0 b0 = ticketDetailActivity.binding;
        if (b0 == null) {
            C1346t.w("binding");
            b0 = null;
        }
        if (C1346t.a(encryptTicketNo, b0.y.getSelectedTicketCode())) {
            ticketDetailActivity.supportStartPostponedEnterTransition();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y5(Ka.l lVar, Object obj) {
        lVar.invoke(obj);
    }

    private final void z5() {
        q qVar;
        W wAn;
        TicketGroupV3 ticketGroupV3 = (TicketGroupV3) e5().N().e();
        if (ticketGroupV3 == null || (wAn = ticketGroupV3.an()) == null) {
            qVar = new q(C1321q.k(), C1321q.k());
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : wAn) {
                if (((TicketGroupTicketV3) obj).an() == I0.b) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(C1321q.v(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((TicketGroupTicketV3) it.next()).Zm());
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : wAn) {
                if (((TicketGroupTicketV3) obj2).an() == I0.d) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(C1321q.v(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList4.add(((TicketGroupTicketV3) it2.next()).Zm());
            }
            qVar = new q(arrayList2, arrayList4);
        }
        d.c(b5(), new ActionCreate[]{Y4().i(new j((List) qVar.a(), (List) qVar.b()))}, null, null, 6, null);
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.ticket.b.InterfaceC0160b
    public void R() {
        TicketGroupTicketV3 ticketGroupTicketV3A5 = a5();
        if (ticketGroupTicketV3A5 != null) {
            d.c(b5(), new ActionCreate[]{Y4().h(ticketGroupTicketV3A5.Zm())}, u.FULL_SCREEN, null, 4, null);
        }
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.ticket.b.InterfaceC0160b
    public void S0() {
        D5(I.FRONT, I.BACK);
    }

    public final D3 Y4() {
        D3 d3 = this.actionCreator;
        if (d3 != null) {
            return d3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    @Override // I8.q0
    /* JADX INFO: renamed from: Z4, reason: merged with bridge method [inline-methods] */
    public FrameLayout V2() {
        B0 b0 = this.binding;
        if (b0 == null) {
            C1346t.w("binding");
            b0 = null;
        }
        FrameLayout container = b0.w;
        C1346t.e(container, "container");
        return container;
    }

    public final d b5() {
        d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    public final TicketDetailScreenStore e5() {
        TicketDetailScreenStore ticketDetailScreenStore = this.sharedStore;
        if (ticketDetailScreenStore != null) {
            return ticketDetailScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    @Override // jp.tokyodisneyresort.portalapp.ui.ticket.b.InterfaceC0160b
    public void h() {
        D5(I.FRONT, I.NOTICE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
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
        Z7.g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        Date dateC5 = c5();
        if (dateC5 != null) {
            d.c(b5(), new ActionCreate[]{Y4().f(dateC5, f5(), zF), Y4().d(true)}, null, null, 6, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        getWindow().requestFeature(12);
        Transition transitionInflateTransition = TransitionInflater.from(this).inflateTransition(R.transition.ticket_shared_element);
        getWindow().setSharedElementEnterTransition(transitionInflateTransition);
        getWindow().setSharedElementExitTransition(transitionInflateTransition);
        supportPostponeEnterTransition();
        super.onCreate(savedInstanceState);
        ViewDataBinding viewDataBindingD = B0.D(getLayoutInflater());
        this.binding = viewDataBindingD;
        B0 b0 = null;
        if (viewDataBindingD == null) {
            C1346t.w("binding");
            viewDataBindingD = null;
        }
        setContentView(viewDataBindingD.o());
        D.b(getOnBackPressedDispatcher(), (m) null, false, new Ka.l() { // from class: ra.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.h5(this.a, (B) obj);
            }
        }, 3, (Object) null);
        B0 b1 = this.binding;
        if (b1 == null) {
            C1346t.w("binding");
            b1 = null;
        }
        TicketDetailFrontView ticketDetailFrontView = b1.y;
        ticketDetailFrontView.setOnClickCloseListener(new Ka.a() { // from class: ra.f
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailActivity.j5(this.a);
            }
        });
        ticketDetailFrontView.setOnClickListener(this);
        ticketDetailFrontView.getReloadButton().setOnRequireRefresh(new Ka.a() { // from class: ra.g
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailActivity.k5(this.a);
            }
        });
        B0 b2 = this.binding;
        if (b2 == null) {
            C1346t.w("binding");
            b2 = null;
        }
        b2.x.setOnClickLister(new Ka.a() { // from class: ra.h
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailActivity.l5(this.a);
            }
        });
        B0 b3 = this.binding;
        if (b3 == null) {
            C1346t.w("binding");
        } else {
            b0 = b3;
        }
        b0.z.setOnClickLister(new Ka.a() { // from class: ra.i
            @Override // Ka.a
            public final Object invoke() {
                return TicketDetailActivity.m5(this.a);
            }
        });
        U7.a.g(this, 1.0f);
        Z7.g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
        boolean zF = loginSession != null ? loginSession.f() : false;
        Date dateC5 = c5();
        if (dateC5 != null) {
            d.c(b5(), new ActionCreate[]{Y4().f(dateC5, f5(), zF)}, null, null, 6, null);
        }
        C1960z0.z(e5().P(), this, new Ka.l() { // from class: ra.j
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.g5(this.a, ((Boolean) obj).booleanValue());
            }
        });
        X2().w1("Ticket_Front");
        w7.d.a.k(this, w7.b.d);
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
        this.compositeSubscription = new ic.b();
        C1960z0.z(e5().N(), this, new Ka.l() { // from class: ra.c
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.n5(this.a, (TicketGroupV3) obj);
            }
        });
        C1960z0.z(e5().M(), this, new Ka.l() { // from class: ra.n
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.o5(this.a, (g) obj);
            }
        });
        C1960z0.z(e5().L(), this, new Ka.l() { // from class: ra.q
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.p5(this.a, (FastPassEntitlementResponseV6) obj);
            }
        });
        C1960z0.z(e5().S(), this, new Ka.l() { // from class: ra.r
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.q5(this.a, ((Boolean) obj).booleanValue());
            }
        });
        C1960z0.z(e5().f(), this, new Ka.l() { // from class: ra.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.r5(this.a, (RequestStatus) obj);
            }
        });
        C1960z0.z(e5().a(), this, new Ka.l() { // from class: ra.t
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.s5(this.a, (b) obj);
            }
        });
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C1346t.w("compositeSubscription");
            bVar = null;
        }
        Tb.c cVarF = X8.a.a.a(TicketDetailViewGenerateEvent.class).f(new C0());
        final Ka.l lVar = new Ka.l() { // from class: ra.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return TicketDetailActivity.x5(this.a, (TicketDetailViewGenerateEvent) obj);
            }
        };
        h hVarV = cVarF.v(new Xb.b() { // from class: ra.v
            @Override // Xb.b
            public final void a(Object obj) {
                TicketDetailActivity.y5(lVar, obj);
            }
        });
        C1346t.e(hVarV, "subscribe(...)");
        dc.b.a(bVar, hVarV);
    }

    protected void onStop() {
        U7.a.f(this);
        super.onStop();
        ic.b bVar = this.compositeSubscription;
        if (bVar == null) {
            C1346t.w("compositeSubscription");
            bVar = null;
        }
        bVar.d();
        A4();
    }
}
