package jp.tokyodisneyresort.portalapp.ui.usedateselect;

import A8.b;
import D7.OpenTicketSearchResponse;
import H8.p0;
import K8.C0978i;
import Ka.a;
import L7.EnumC1437e;
import L7.I0;
import L7.J;
import L7.OpenTicketSearchAvailableDate;
import X8.ShowDialogEvent;
import Y7.LoginSession;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.p013lifecycle.u;
import androidx.view.B;
import androidx.view.D;
import dagger.android.DispatchingAndroidInjector;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$dimen;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.R$layout;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.flux.stores.UseDateSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.main.my.C4269i;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.CalendarListView;
import jp.tokyodisneyresort.portalapp.ui.usedateselect.UseDateSelectActivity;
import jp.tokyodisneyresort.portalapp.utils.M;
import jp.tokyodisneyresort.portalapp.utils.N;
import jp.tokyodisneyresort.portalapp.utils.O;
import p144kotlin.Metadata;
import p144kotlin.collections.C4416j;
import p144kotlin.collections.C4423q;
import p144kotlin.collections.K;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.InterfaceC4443n;
import p243s7.C4877d;
import p243s7.EnumC4875b;
import p243s7.U;
import p256t7.J0;
import p259ta.C5127b;
import p259ta.EnumC5128c;
import p259ta.UseDateSelectAvailablePark;
import p259ta.UseDateSelectTicketInfo;
import p283v8.ActionCreate;
import p283v8.RequestStatus;
import p283v8.t;
import p283v8.v;
import p296w8.C5580q4;
import p311xa.A0;
import p311xa.C5707a;
import p311xa.C5737p;
import p311xa.C5742s;
import p311xa.R0;
import p311xa.f1;
import p335z8.i0;
import p337za.G;
import p337za.InterfaceC5828g;
import p337za.k;
import p337za.l;
import p337za.q;
import p337za.s;

/* JADX INFO: compiled from: UseDateSelectActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 o2\u00020\u00012\u00020\u0002:\u0001pB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JE\u0010\"\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0\u001b\"\u00020\u001c2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u001e2\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010&H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0014¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0007H\u0014¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020100H\u0016¢\u0006\u0004\b2\u00103R+\u0010:\u001a\u0012\u0012\f\u0012\n 5*\u0004\u0018\u00010\u000b0\u000b\u0018\u0001048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u0010>R\u001b\u0010C\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u00107\u001a\u0004\bA\u0010BR\u001d\u0010G\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00107\u001a\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR(\u0010S\u001a\b\u0012\u0004\u0012\u0002010L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010[\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010c\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010k\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u0018\u0010n\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010m¨\u0006q"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/usedateselect/UseDateSelectActivity;", "LH8/p0;", "LZ6/b;", "<init>", "()V", "Lta/c;", "result", "Lza/G;", "a5", "(Lta/c;)V", "I5", "", "newTag", "K5", "(Ljava/lang/String;)V", "LL7/J;", "type", "J5", "(LL7/J;)V", "o5", "p5", "Lta/C;", "info", "L5", "(Lta/C;)V", "", "error", "", "Lv8/b;", "actions", "Lkotlin/Function0;", "onClose", "", "showOnlyClose", "i5", "(Ljava/lang/Throwable;[Lv8/b;LKa/a;Z)V", "Y4", "()Lv8/b;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "Landroid/view/View;", "U2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "", "kotlin.jvm.PlatformType", "E", "Lza/k;", "e5", "()Ljava/util/List;", "encryptTicketNos", "LL7/I0;", "F", "f5", "()LL7/I0;", "ownershipType", "G", "q5", "()Z", "isStartFromTicketDetail", "H", "h5", "()Lta/C;", "useDateSelectTicketInfo", "Lt7/J0;", "I", "Lt7/J0;", "binding", "Ldagger/android/DispatchingAndroidInjector;", "J", "Ldagger/android/DispatchingAndroidInjector;", "c5", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Ljp/tokyodisneyresort/portalapp/flux/stores/UseDateSelectScreenStore;", "V", "Ljp/tokyodisneyresort/portalapp/flux/stores/UseDateSelectScreenStore;", "g5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UseDateSelectScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UseDateSelectScreenStore;)V", "sharedStore", "Lw8/q4;", "W", "Lw8/q4;", "b5", "()Lw8/q4;", "setActionCreator", "(Lw8/q4;)V", "actionCreator", "Lv8/d;", "X", "Lv8/d;", "d5", "()Lv8/d;", "setDispatcher", "(Lv8/d;)V", "dispatcher", "Y", "Ljava/lang/String;", "selectedDayTag", "Z", "a", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UseDateSelectActivity extends p0 implements Z6.b {

    /* JADX INFO: renamed from: Z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: E, reason: collision with root package name and from kotlin metadata */
    private final k encryptTicketNos = l.a(new a() { // from class: ta.g
        @Override // Ka.a
        public final Object invoke() {
            return UseDateSelectActivity.Z4(this.f54544a);
        }
    });

    /* JADX INFO: renamed from: F, reason: collision with root package name and from kotlin metadata */
    private final k ownershipType = l.a(new a() { // from class: ta.h
        @Override // Ka.a
        public final Object invoke() {
            return UseDateSelectActivity.H5(this.f54545a);
        }
    });

    /* JADX INFO: renamed from: G, reason: collision with root package name and from kotlin metadata */
    private final k isStartFromTicketDetail = l.a(new a() { // from class: ta.i
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(UseDateSelectActivity.r5(this.f54546a));
        }
    });

    /* JADX INFO: renamed from: H, reason: collision with root package name and from kotlin metadata */
    private final k useDateSelectTicketInfo = l.a(new a() { // from class: ta.j
        @Override // Ka.a
        public final Object invoke() {
            return UseDateSelectActivity.M5(this.f54547a);
        }
    });

    /* JADX INFO: renamed from: I, reason: collision with root package name and from kotlin metadata */
    private J0 binding;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: V, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public UseDateSelectScreenStore sharedStore;

    /* JADX INFO: renamed from: W, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public C5580q4 actionCreator;

    /* JADX INFO: renamed from: X, reason: collision with root package name and from kotlin metadata */
    @p139k7.a
    public p283v8.d dispatcher;

    /* JADX INFO: renamed from: Y, reason: collision with root package name and from kotlin metadata */
    private String selectedDayTag;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.usedateselect.UseDateSelectActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UseDateSelectActivity.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/usedateselect/UseDateSelectActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "", "encryptTicketNos", "LL7/I0;", "ownershipType", "Lta/C;", "useDateSelectTicketInfo", "", "isStartFromTicketDetail", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/util/List;LL7/I0;Lta/C;Z)Landroid/content/Intent;", "KEY_RESULT_SELECTED_USE_DATE", "Ljava/lang/String;", "KEY_RESULT_SELECTED_TICKET_NOS", "KEY_SELECTED_TICKET_NOS", "KEY_OWNERSHIP_TYPE", "KEY_USE_DATE_SELECT_TICKET_INFO", "KEY_IS_START_FROM_TICKET_DETAIL", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, List list, I0 i10, UseDateSelectTicketInfo useDateSelectTicketInfo, boolean z10, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                useDateSelectTicketInfo = null;
            }
            UseDateSelectTicketInfo useDateSelectTicketInfo2 = useDateSelectTicketInfo;
            if ((i11 & 16) != 0) {
                z10 = false;
            }
            return companion.a(context, list, i10, useDateSelectTicketInfo2, z10);
        }

        public final Intent a(Context context, List<String> encryptTicketNos, I0 ownershipType, UseDateSelectTicketInfo useDateSelectTicketInfo, boolean isStartFromTicketDetail) {
            C4448t.f(context, "context");
            C4448t.f(encryptTicketNos, "encryptTicketNos");
            C4448t.f(ownershipType, "ownershipType");
            Intent intent = new Intent(context, (Class<?>) UseDateSelectActivity.class);
            intent.putExtra("key_selected_ticket_nos", (String[]) encryptTicketNos.toArray(new String[0]));
            intent.putExtra("key_ownership_type", ownershipType);
            intent.putExtra("key_use_date_select_ticket_info", useDateSelectTicketInfo);
            intent.putExtra("key_is_start_from_ticket_detail", isStartFromTicketDetail);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: UseDateSelectActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46534a;

        static {
            int[] iArr = new int[EnumC5128c.values().length];
            try {
                iArr[EnumC5128c.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5128c.NOT_FOUND_TICKET_IN_GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5128c.INVENTORY_ORDER_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC5128c.TICKET_INFO_UPDATE_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC5128c.TICKET_GROUP_UPDATE_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f46534a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UseDateSelectActivity.this.J5(J.TDS);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UseDateSelectActivity.this.J5(J.TDL);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws ParseException {
            ActionCreate actionCreateY4 = UseDateSelectActivity.this.Y4();
            if (actionCreateY4 != null) {
                p283v8.d.c(UseDateSelectActivity.this.d5(), new ActionCreate[]{actionCreateY4}, v.FULL_SCREEN, null, 4, null);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UseDateSelectActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: UseDateSelectActivity.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.ui.usedateselect.UseDateSelectActivity$onCreate$9$actions$1", f = "UseDateSelectActivity.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class g extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f46539j;

        g(Ca.e<? super g> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new g(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((g) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f46539j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return i0.c.f61707a;
        }
    }

    /* JADX INFO: compiled from: UseDateSelectActivity.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.ui.usedateselect.UseDateSelectActivity$onCreate$9$actions$2", f = "UseDateSelectActivity.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class h extends p144kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f46540j;

        h(Ca.e<? super h> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new h(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((h) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f46540j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return i0.c.f61707a;
        }
    }

    /* JADX INFO: compiled from: UseDateSelectActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class i implements u, InterfaceC4443n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Ka.l f46541a;

        i(Ka.l function) {
            C4448t.f(function, "function");
            this.f46541a = function;
        }

        @Override // p144kotlin.jvm.internal.InterfaceC4443n
        public final InterfaceC5828g<?> a() {
            return this.f46541a;
        }

        @Override // androidx.p013lifecycle.u
        public final /* synthetic */ void b(Object obj) {
            this.f46541a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof u) && (obj instanceof InterfaceC4443n)) {
                return C4448t.a(a(), ((InterfaceC4443n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G A5(UseDateSelectActivity useDateSelectActivity, EnumC5128c enumC5128c) {
        useDateSelectActivity.a5(enumC5128c);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B5(UseDateSelectActivity useDateSelectActivity, UseDateSelectTicketInfo useDateSelectTicketInfo) {
        useDateSelectActivity.L5(useDateSelectTicketInfo);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C5(UseDateSelectActivity useDateSelectActivity, List holidayDateList) {
        C4448t.f(holidayDateList, "holidayDateList");
        Iterator it = holidayDateList.iterator();
        while (it.hasNext()) {
            String strM = C5737p.m((Date) it.next(), useDateSelectActivity);
            J0 j10 = useDateSelectActivity.binding;
            if (j10 == null) {
                C4448t.w("binding");
                j10 = null;
            }
            C5127b c5127b = (C5127b) j10.f52241x.findViewWithTag(strM);
            if (c5127b != null) {
                c5127b.setHoliday(true);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D5(UseDateSelectActivity useDateSelectActivity, RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<destruct>");
        t progress = requestStatus.getProgress();
        v displayType = requestStatus.getDisplayType();
        v vVar = v.FULL_SCREEN;
        if (displayType == vVar && progress == t.REQUESTING) {
            useDateSelectActivity.v4(useDateSelectActivity);
        } else if (displayType == vVar && progress == t.SUCCEEDED) {
            useDateSelectActivity.q();
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G E5(UseDateSelectActivity useDateSelectActivity, A8.b it) {
        C4448t.f(it, "it");
        p283v8.d.c(useDateSelectActivity.d5(), new ActionCreate[]{useDateSelectActivity.b5().d()}, null, null, 6, null);
        Throwable error = it.getError();
        ActionCreate[] actions = it.getActions();
        j5(useDateSelectActivity, error, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, false, 12, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F5(UseDateSelectActivity useDateSelectActivity) {
        p283v8.d.c(useDateSelectActivity.d5(), new ActionCreate[]{useDateSelectActivity.b5().g(), useDateSelectActivity.b5().h()}, null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G5(UseDateSelectActivity useDateSelectActivity, B addCallback) {
        C4448t.f(addCallback, "$this$addCallback");
        useDateSelectActivity.setResult(0, useDateSelectActivity.getIntent());
        useDateSelectActivity.finish();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final I0 H5(UseDateSelectActivity useDateSelectActivity) {
        Serializable serializableExtra = useDateSelectActivity.getIntent().getSerializableExtra("key_ownership_type");
        C4448t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.TicketOwnershipType");
        return (I0) serializableExtra;
    }

    private final void I5() {
        J0 j10 = this.binding;
        if (j10 == null) {
            C4448t.w("binding");
            j10 = null;
        }
        Iterator<T> it = j10.f52241x.getPagerAdapter().v().iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((C0978i) it.next()).getDateSet().iterator();
            while (it2.hasNext()) {
                String strM = C5737p.m((Date) it2.next(), this);
                J0 j11 = this.binding;
                if (j11 == null) {
                    C4448t.w("binding");
                    j11 = null;
                }
                C5127b c5127b = (C5127b) j11.f52241x.findViewWithTag(strM);
                if (c5127b != null) {
                    c5127b.setInventory(null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J5(J type) {
        String str;
        J0 j10 = this.binding;
        if (j10 == null) {
            C4448t.w("binding");
            j10 = null;
        }
        Group visitParkGroup = j10.f52237L;
        C4448t.e(visitParkGroup, "visitParkGroup");
        visitParkGroup.setVisibility(0);
        J0 j11 = this.binding;
        if (j11 == null) {
            C4448t.w("binding");
            j11 = null;
        }
        j11.f52231F.setSelected(type == J.TDS);
        J0 j12 = this.binding;
        if (j12 == null) {
            C4448t.w("binding");
            j12 = null;
        }
        j12.f52229D.setSelected(type == J.TDL);
        J0 j13 = this.binding;
        if (j13 == null) {
            C4448t.w("binding");
            j13 = null;
        }
        j13.f52226A.setEnabled(false);
        I5();
        K5(null);
        p283v8.d.c(d5(), new ActionCreate[]{b5().k(null)}, null, null, 6, null);
        List<String> listE5 = e5();
        if (listE5 == null || (str = (String) C4423q.n0(listE5)) == null) {
            return;
        }
        p283v8.d.c(d5(), new ActionCreate[]{b5().j(str, type)}, v.FULL_SCREEN, null, 4, null);
    }

    private final void K5(String newTag) {
        J0 j10 = null;
        if (newTag != null) {
            J0 j11 = this.binding;
            if (j11 == null) {
                C4448t.w("binding");
                j11 = null;
            }
            C5127b c5127b = (C5127b) j11.f52241x.findViewWithTag(newTag);
            if (c5127b != null) {
                c5127b.g();
            }
        }
        String str = this.selectedDayTag;
        if (str != null) {
            J0 j12 = this.binding;
            if (j12 == null) {
                C4448t.w("binding");
            } else {
                j10 = j12;
            }
            C5127b c5127b2 = (C5127b) j10.f52241x.findViewWithTag(str);
            if (c5127b2 != null) {
                c5127b2.g();
            }
        }
        this.selectedDayTag = newTag;
    }

    private final void L5(UseDateSelectTicketInfo info) {
        if (info != null) {
            J0 j10 = this.binding;
            J0 j11 = null;
            if (j10 == null) {
                C4448t.w("binding");
                j10 = null;
            }
            TextView ticketNameText = j10.f52233H;
            C4448t.e(ticketNameText, "ticketNameText");
            f1.j(ticketNameText, info.getTicketName());
            J0 j12 = this.binding;
            if (j12 == null) {
                C4448t.w("binding");
                j12 = null;
            }
            TextView nicknameText = j12.f52227B;
            C4448t.e(nicknameText, "nicknameText");
            f1.j(nicknameText, info.getNickName());
            J0 j13 = this.binding;
            if (j13 == null) {
                C4448t.w("binding");
                j13 = null;
            }
            TextView ageDivText = j13.f52240w;
            C4448t.e(ageDivText, "ageDivText");
            f1.j(ageDivText, info.getAgeDivName());
            J0 j14 = this.binding;
            if (j14 == null) {
                C4448t.w("binding");
                j14 = null;
            }
            TextView ticketNoText = j14.f52234I;
            C4448t.e(ticketNoText, "ticketNoText");
            f1.j(ticketNoText, info.getTicketNo());
            if (info.getParkEnterSecurityFlg()) {
                J0 j15 = this.binding;
                if (j15 == null) {
                    C4448t.w("binding");
                    j15 = null;
                }
                j15.f52234I.setCompoundDrawablesWithIntrinsicBounds(0, 0, R$drawable.icon_ticket_star_01, 0);
            }
            J0 j16 = this.binding;
            if (j16 == null) {
                C4448t.w("binding");
                j16 = null;
            }
            TextView nicknameText2 = j16.f52227B;
            C4448t.e(nicknameText2, "nicknameText");
            if (nicknameText2.getVisibility() == 0) {
                J0 j17 = this.binding;
                if (j17 == null) {
                    C4448t.w("binding");
                    j17 = null;
                }
                TextView ageDivText2 = j17.f52240w;
                C4448t.e(ageDivText2, "ageDivText");
                if (ageDivText2.getVisibility() == 0) {
                    J0 j18 = this.binding;
                    if (j18 == null) {
                        C4448t.w("binding");
                        j18 = null;
                    }
                    TextView ticketNoText2 = j18.f52234I;
                    C4448t.e(ticketNoText2, "ticketNoText");
                    if (ticketNoText2.getVisibility() == 0) {
                        J0 j19 = this.binding;
                        if (j19 == null) {
                            C4448t.w("binding");
                            j19 = null;
                        }
                        TextView ticketNoText3 = j19.f52234I;
                        C4448t.e(ticketNoText3, "ticketNoText");
                        ticketNoText3.setPadding(ticketNoText3.getPaddingLeft(), R0.c(R$dimen.size_12_dp, this), ticketNoText3.getPaddingRight(), ticketNoText3.getPaddingBottom());
                    }
                }
            }
            UseDateSelectAvailablePark availableParks = info.getAvailableParks();
            if (availableParks != null) {
                J0 j20 = this.binding;
                if (j20 == null) {
                    C4448t.w("binding");
                    j20 = null;
                }
                j20.f52229D.setEnabled(availableParks.getType() != EnumC1437e.TDS);
                J0 j21 = this.binding;
                if (j21 == null) {
                    C4448t.w("binding");
                } else {
                    j11 = j21;
                }
                j11.f52231F.setEnabled(availableParks.getType() != EnumC1437e.TDL);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UseDateSelectTicketInfo M5(UseDateSelectActivity useDateSelectActivity) {
        Parcelable parcelableExtra = useDateSelectActivity.getIntent().getParcelableExtra("key_use_date_select_ticket_info");
        if (parcelableExtra instanceof UseDateSelectTicketInfo) {
            return (UseDateSelectTicketInfo) parcelableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActionCreate Y4() throws ParseException {
        String str = this.selectedDayTag;
        J0 j10 = null;
        if (str != null) {
            String string = getString(R$string.label_date_separated_by_hyphen);
            C4448t.e(string, "getString(...)");
            Date dateB = O.b(str, string);
            if (dateB != null) {
                LoginSession loginSession = f3().getUserStore().b().getLoginSession();
                boolean zF = loginSession != null ? loginSession.f() : false;
                List<String> listE5 = e5();
                if (listE5 != null) {
                    C5580q4 c5580q4B5 = b5();
                    I0 i0F5 = f5();
                    J0 j11 = this.binding;
                    if (j11 == null) {
                        C4448t.w("binding");
                    } else {
                        j10 = j11;
                    }
                    return c5580q4B5.i(dateB, listE5, i0F5, j10.f52231F.isSelected() ? J.TDS : J.TDL, zF);
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Z4(UseDateSelectActivity useDateSelectActivity) {
        String[] stringArrayExtra = useDateSelectActivity.getIntent().getStringArrayExtra("key_selected_ticket_nos");
        if (stringArrayExtra != null) {
            return C4416j.l0(stringArrayExtra);
        }
        return null;
    }

    private final void a5(EnumC5128c result) {
        if (result == EnumC5128c.SUCCESS) {
            if (!q5()) {
                U.I1(W2(), f5(), null, 2, null);
            }
            Intent intent = new Intent();
            String strM = this.selectedDayTag;
            if (strM == null) {
                strM = C5737p.m(new Date(), this);
            }
            intent.putExtra("key_result_selected_use_date", strM);
            List<String> listE5 = e5();
            intent.putStringArrayListExtra("key_result_selected_ticket_nos", listE5 != null ? new ArrayList<>(listE5) : null);
            setResult(-1, intent);
        }
        finish();
    }

    private final List<String> e5() {
        return (List) this.encryptTicketNos.getValue();
    }

    private final I0 f5() {
        return (I0) this.ownershipType.getValue();
    }

    private final UseDateSelectTicketInfo h5() {
        return (UseDateSelectTicketInfo) this.useDateSelectTicketInfo.getValue();
    }

    private final void i5(Throwable error, final ActionCreate[] actions, a<G> onClose, boolean showOnlyClose) {
        q();
        if (C5742s.S(error)) {
            M.H(this, null, C5742s.h(error, this, false, null, 6, null), onClose, 2, null);
            return;
        }
        if (C5742s.T(error)) {
            M.H(this, null, C5742s.h(error, this, false, null, 6, null), new a() { // from class: ta.p
                @Override // Ka.a
                public final Object invoke() {
                    return UseDateSelectActivity.l5(this.f54557a);
                }
            }, 2, null);
            return;
        }
        if (C5742s.V(error) || showOnlyClose) {
            M.H(this, null, C5742s.h(error, this, false, null, 6, null), onClose, 2, null);
            return;
        }
        a aVar = new a() { // from class: ta.q
            @Override // Ka.a
            public final Object invoke() {
                return UseDateSelectActivity.m5(this.f54558a, actions);
            }
        };
        a aVar2 = new a() { // from class: ta.r
            @Override // Ka.a
            public final Object invoke() {
                return UseDateSelectActivity.n5();
            }
        };
        N n10 = N.DIALOG;
        String string = getString(R$string.label_dialog_title_error);
        C4448t.e(string, "getString(...)");
        M.s(this, error, aVar2, aVar, n10, string, false, 64, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void j5(UseDateSelectActivity useDateSelectActivity, Throwable th, ActionCreate[] actionCreateArr, a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            aVar = new a() { // from class: ta.n
                @Override // Ka.a
                public final Object invoke() {
                    return UseDateSelectActivity.k5();
                }
            };
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        useDateSelectActivity.i5(th, actionCreateArr, aVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G k5() {
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G l5(UseDateSelectActivity useDateSelectActivity) {
        useDateSelectActivity.o5();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m5(UseDateSelectActivity useDateSelectActivity, ActionCreate[] actionCreateArr) {
        p283v8.d.c(useDateSelectActivity.d5(), (ActionCreate[]) Arrays.copyOf(actionCreateArr, actionCreateArr.length), null, null, 6, null);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n5() {
        return G.f62060a;
    }

    private final void o5() {
        p283v8.d.c(d5(), new ActionCreate[]{b5().h()}, null, null, 6, null);
        J0 j10 = this.binding;
        if (j10 == null) {
            C4448t.w("binding");
            j10 = null;
        }
        J5(j10.f52231F.isSelected() ? J.TDS : J.TDL);
    }

    private final void p5() {
        String str;
        List<String> listE5 = e5();
        if (listE5 == null || (str = (String) C4423q.n0(listE5)) == null) {
            return;
        }
        p283v8.d.c(d5(), new ActionCreate[]{b5().f(str, f5(), h5())}, null, null, 6, null);
    }

    private final boolean q5() {
        return ((Boolean) this.isStartFromTicketDetail.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r5(UseDateSelectActivity useDateSelectActivity) {
        return useDateSelectActivity.getIntent().getBooleanExtra("key_is_start_from_ticket_detail", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G s5(final CalendarListView calendarListView, final UseDateSelectActivity useDateSelectActivity, int i10, int i11, final int i12) {
        Pa.e eVarK = Pa.f.k(0, 6);
        ArrayList arrayList = new ArrayList(C4423q.v(eVarK, 10));
        Iterator<Integer> it = eVarK.iterator();
        while (it.hasNext()) {
            int iA = ((K) it).a();
            Calendar calendar = Calendar.getInstance();
            calendar.set(5, 1);
            calendar.set(2, iA + i11);
            calendar.set(1, i10);
            arrayList.add(calendar.getTime());
        }
        final List listC1 = C4423q.c1(arrayList);
        final C4269i c4269iB = C4269i.INSTANCE.b(new Ka.l() { // from class: ta.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.t5(i12, listC1, calendarListView, (C4269i.a) obj);
            }
        });
        c4269iB.d0(new Ka.l() { // from class: ta.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.u5(listC1, c4269iB, useDateSelectActivity, ((Integer) obj).intValue());
            }
        });
        W8.a.f12775a.b(new ShowDialogEvent(c4269iB, "DateSelectBottomSheetDialogFragment"));
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G t5(int i10, List list, CalendarListView calendarListView, C4269i.a build) {
        C4448t.f(build, "$this$build");
        build.b(Integer.valueOf(i10));
        ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Date date = (Date) it.next();
            C4448t.c(date);
            String string = calendarListView.getContext().getString(R$string.label_date_select_menu_month_format);
            C4448t.e(string, "getString(...)");
            arrayList.add(O.a(date, string));
        }
        build.c(arrayList);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u5(List list, C4269i c4269i, UseDateSelectActivity useDateSelectActivity, int i10) {
        Date date = (Date) C4423q.o0(list, i10);
        if (date != null) {
            J0 j10 = useDateSelectActivity.binding;
            if (j10 == null) {
                C4448t.w("binding");
                j10 = null;
            }
            j10.f52241x.m(date);
        }
        c4269i.w();
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v5(UseDateSelectActivity useDateSelectActivity, Object obj) throws ParseException {
        if (obj != null) {
            String string = useDateSelectActivity.getString(R$string.label_date_separated_by_hyphen);
            C4448t.e(string, "getString(...)");
            p283v8.d.c(useDateSelectActivity.d5(), new ActionCreate[]{useDateSelectActivity.b5().k(O.b((String) obj, string))}, null, null, 6, null);
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w5(UseDateSelectActivity useDateSelectActivity, List useDateList) {
        C4448t.f(useDateList, "useDateList");
        Iterator it = useDateList.iterator();
        while (it.hasNext()) {
            String strM = C5737p.m((Date) it.next(), useDateSelectActivity);
            J0 j10 = useDateSelectActivity.binding;
            if (j10 == null) {
                C4448t.w("binding");
                j10 = null;
            }
            C5127b c5127b = (C5127b) j10.f52241x.findViewWithTag(strM);
            if (c5127b != null) {
                c5127b.setUsedDay(true);
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G x5(UseDateSelectActivity useDateSelectActivity, OpenTicketSearchResponse it) {
        C4448t.f(it, "it");
        p283v8.d.c(useDateSelectActivity.d5(), new ActionCreate[]{useDateSelectActivity.b5().e()}, null, null, 6, null);
        useDateSelectActivity.I5();
        for (OpenTicketSearchAvailableDate openTicketSearchAvailableDate : it.a()) {
            Date availableDate = openTicketSearchAvailableDate.getAvailableDate();
            if (availableDate != null) {
                String strM = C5737p.m(availableDate, useDateSelectActivity);
                J0 j10 = useDateSelectActivity.binding;
                if (j10 == null) {
                    C4448t.w("binding");
                    j10 = null;
                }
                C5127b c5127b = (C5127b) j10.f52241x.findViewWithTag(strM);
                if (c5127b != null) {
                    c5127b.setInventory(openTicketSearchAvailableDate.b());
                }
            }
        }
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G y5(UseDateSelectActivity useDateSelectActivity, Date selectedUseDate) {
        C4448t.f(selectedUseDate, "selectedUseDate");
        useDateSelectActivity.K5(C5737p.m(selectedUseDate, useDateSelectActivity));
        J0 j10 = useDateSelectActivity.binding;
        if (j10 == null) {
            C4448t.w("binding");
            j10 = null;
        }
        j10.f52226A.setEnabled(true);
        return G.f62060a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G z5(final UseDateSelectActivity useDateSelectActivity, q qVar) throws ParseException {
        C4448t.f(qVar, "<destruct>");
        final EnumC5128c enumC5128c = (EnumC5128c) qVar.a();
        Exception exc = (Exception) qVar.b();
        int i10 = b.f46534a[enumC5128c.ordinal()];
        if (i10 == 1 || i10 == 2) {
            useDateSelectActivity.a5(enumC5128c);
        } else if (i10 == 3) {
            ActionCreate actionCreateY4 = useDateSelectActivity.Y4();
            if (actionCreateY4 == null) {
                actionCreateY4 = new ActionCreate(new g(null));
            }
            if (exc != null) {
                j5(useDateSelectActivity, exc, new ActionCreate[]{actionCreateY4}, null, false, 12, null);
            }
        } else if (i10 == 4 || i10 == 5) {
            a<G> aVar = new a() { // from class: ta.k
                @Override // Ka.a
                public final Object invoke() {
                    return UseDateSelectActivity.A5(this.f54548a, enumC5128c);
                }
            };
            ActionCreate actionCreateY5 = useDateSelectActivity.Y4();
            if (actionCreateY5 == null) {
                actionCreateY5 = new ActionCreate(new h(null));
            }
            if (exc != null) {
                useDateSelectActivity.i5(exc, new ActionCreate[]{actionCreateY5}, aVar, true);
            }
        }
        return G.f62060a;
    }

    @Override // H8.p0
    public View U2() {
        J0 j10 = this.binding;
        if (j10 == null) {
            C4448t.w("binding");
            j10 = null;
        }
        ConstraintLayout container = j10.f52242y;
        C4448t.e(container, "container");
        return container;
    }

    public final C5580q4 b5() {
        C5580q4 c5580q4 = this.actionCreator;
        if (c5580q4 != null) {
            return c5580q4;
        }
        C4448t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> c5() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C4448t.w("androidInjector");
        return null;
    }

    public final p283v8.d d5() {
        p283v8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C4448t.w("dispatcher");
        return null;
    }

    @Override // Z6.b
    public dagger.android.a<Object> f() {
        return c5();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        C5707a.i(this);
    }

    public final UseDateSelectScreenStore g5() {
        UseDateSelectScreenStore useDateSelectScreenStore = this.sharedStore;
        if (useDateSelectScreenStore != null) {
            return useDateSelectScreenStore;
        }
        C4448t.w("sharedStore");
        return null;
    }

    @Override // H8.p0, androidx.fragment.app.ActivityC2321u, androidx.view.ComponentActivity, androidx.core.app.e, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Z6.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = (J0) androidx.databinding.f.g(this, R$layout.activity_use_date_select);
        C5707a.h(this);
        J0 j10 = this.binding;
        if (j10 == null) {
            C4448t.w("binding");
            j10 = null;
        }
        OlcToolbar toolbar = j10.f52235J;
        C4448t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new f());
        J0 j11 = this.binding;
        if (j11 == null) {
            C4448t.w("binding");
            j11 = null;
        }
        Button selectSeaButton = j11.f52231F;
        C4448t.e(selectSeaButton, "selectSeaButton");
        selectSeaButton.setOnClickListener(new c());
        J0 j12 = this.binding;
        if (j12 == null) {
            C4448t.w("binding");
            j12 = null;
        }
        Button selectLandButton = j12.f52229D;
        C4448t.e(selectLandButton, "selectLandButton");
        selectLandButton.setOnClickListener(new d());
        J0 j13 = this.binding;
        if (j13 == null) {
            C4448t.w("binding");
            j13 = null;
        }
        final CalendarListView calendarListView = j13.f52241x;
        calendarListView.setOnClickDayListener(new Ka.l() { // from class: ta.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.v5(this.f54541a, obj);
            }
        });
        calendarListView.setOnClickCalendarHeaderListener(new Ka.q() { // from class: ta.t
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return UseDateSelectActivity.s5(calendarListView, this, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
        J0 j14 = this.binding;
        if (j14 == null) {
            C4448t.w("binding");
            j14 = null;
        }
        Button decisionButton = j14.f52226A;
        C4448t.e(decisionButton, "decisionButton");
        decisionButton.setOnClickListener(new e());
        A0.z(g5().O(), this, new Ka.l() { // from class: ta.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.w5(this.f54563a, (List) obj);
            }
        });
        A0.z(g5().L(), this, new Ka.l() { // from class: ta.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.x5(this.f54564a, (OpenTicketSearchResponse) obj);
            }
        });
        A0.z(g5().N(), this, new Ka.l() { // from class: ta.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.y5(this.f54565a, (Date) obj);
            }
        });
        A0.z(g5().M(), this, new Ka.l() { // from class: ta.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.z5(this.f54566a, (q) obj);
            }
        });
        g5().K().i(this, new i(new Ka.l() { // from class: ta.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.B5(this.f54567a, (UseDateSelectTicketInfo) obj);
            }
        }));
        A0.z(g5().J(), this, new Ka.l() { // from class: ta.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.C5(this.f54568a, (List) obj);
            }
        });
        A0.z(g5().f(), this, new Ka.l() { // from class: ta.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.D5(this.f54542a, (RequestStatus) obj);
            }
        });
        A0.z(g5().a(), this, new Ka.l() { // from class: ta.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.E5(this.f54543a, (b) obj);
            }
        });
        p5();
        J0 j15 = this.binding;
        if (j15 == null) {
            C4448t.w("binding");
            j15 = null;
        }
        j15.f52241x.setOnFirstMonthInstantiatedListener(new a() { // from class: ta.o
            @Override // Ka.a
            public final Object invoke() {
                return UseDateSelectActivity.F5(this.f54556a);
            }
        });
        D.b(getOnBackPressedDispatcher(), null, false, new Ka.l() { // from class: ta.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.G5(this.f54560a, (B) obj);
            }
        }, 3, null);
        if (!q5()) {
            U.x1(W2(), "Ticket_DateSelect", null, 2, null);
        }
        C4877d.f51552a.k(this, EnumC4875b.SELECT_TICKET_USE_DATE);
    }

    @Override // H8.p0, androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStart() {
        super.onStart();
        w4();
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.ActivityC2321u, android.app.Activity
    protected void onStop() {
        super.onStop();
        y4();
    }
}
