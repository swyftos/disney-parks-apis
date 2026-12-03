package jp.tokyodisneyresort.portalapp.ui.usedateselect;

import A8.i0;
import B8.b;
import D8.User;
import G7.p;
import I8.q0;
import Ka.a;
import L8.C0368i;
import O7.I0;
import O7.J;
import U7.C1940p;
import U7.C1946s;
import U7.C1960z0;
import U7.P0;
import U7.d1;
import Y8.ShowDialogEvent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.B;
import androidx.activity.D;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.m;
import dagger.android.DispatchingAndroidInjector;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.flux.stores.UseDateSelectScreenStore;
import jp.tokyodisneyresort.portalapp.ui.common.OlcToolbar;
import jp.tokyodisneyresort.portalapp.ui.main.my.C1178i;
import jp.tokyodisneyresort.portalapp.ui.parkInformation.CalendarListView;
import jp.tokyodisneyresort.portalapp.ui.usedateselect.UseDateSelectActivity;
import jp.tokyodisneyresort.portalapp.utils.K;
import jp.tokyodisneyresort.portalapp.utils.L;
import jp.tokyodisneyresort.portalapp.utils.M;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1314j;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p032kotlin.jvm.internal.InterfaceC1341n;
import p061ua.C1604b;
import p061ua.EnumC1605c;
import p061ua.UseDateSelectAvailablePark;
import p061ua.UseDateSelectTicketInfo;
import p066w8.ActionCreate;
import p066w8.RequestStatus;
import p066w8.u;
import p070x8.P3;
import p079za.G;
import p079za.InterfaceC1967g;
import p079za.k;
import p079za.l;
import p079za.q;
import p079za.s;
import w7.U;
import x7.J0;

/* JADX INFO: compiled from: UseDateSelectActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 o2\u00020\u00012\u00020\u0002:\u0001pB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u0019\u0010\r\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0019\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018JE\u0010\"\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001d\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001c0\u001b\"\u00020\u001c2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u001e2\b\b\u0002\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0011\u0010$\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010&H\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0014¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0007H\u0014¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u0015\u00102\u001a\b\u0012\u0004\u0012\u00020100H\u0016¢\u0006\u0004\b2\u00103R+\u0010:\u001a\u0012\u0012\f\u0012\n 5*\u0004\u0018\u00010\u000b0\u000b\u0018\u0001048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u0010>R\u001b\u0010C\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u00107\u001a\u0004\bA\u0010BR\u001d\u0010G\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00107\u001a\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR(\u0010S\u001a\b\u0012\u0004\u0012\u0002010L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010[\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010c\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\"\u0010k\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u0018\u0010n\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010m¨\u0006q"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/usedateselect/UseDateSelectActivity;", "LI8/q0;", "Ld7/b;", "<init>", "()V", "Lua/c;", "result", "Lza/G;", "c5", "(Lua/c;)V", "K5", "", "newTag", "M5", "(Ljava/lang/String;)V", "LO7/J;", "type", "L5", "(LO7/J;)V", "q5", "r5", "Lua/C;", "info", "N5", "(Lua/C;)V", "", "error", "", "Lw8/b;", "actions", "Lkotlin/Function0;", "onClose", "", "showOnlyClose", "k5", "(Ljava/lang/Throwable;[Lw8/b;LKa/a;Z)V", "a5", "()Lw8/b;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "onStop", "finish", "Landroid/view/View;", "V2", "()Landroid/view/View;", "Ldagger/android/a;", "", "f", "()Ldagger/android/a;", "", "kotlin.jvm.PlatformType", "F", "Lza/k;", "g5", "()Ljava/util/List;", "encryptTicketNos", "LO7/I0;", "G", "h5", "()LO7/I0;", "ownershipType", "H", "s5", "()Z", "isStartFromTicketDetail", "I", "j5", "()Lua/C;", "useDateSelectTicketInfo", "Lx7/J0;", "J", "Lx7/J0;", "binding", "Ldagger/android/DispatchingAndroidInjector;", "V", "Ldagger/android/DispatchingAndroidInjector;", "e5", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Ljp/tokyodisneyresort/portalapp/flux/stores/UseDateSelectScreenStore;", "W", "Ljp/tokyodisneyresort/portalapp/flux/stores/UseDateSelectScreenStore;", "i5", "()Ljp/tokyodisneyresort/portalapp/flux/stores/UseDateSelectScreenStore;", "setSharedStore", "(Ljp/tokyodisneyresort/portalapp/flux/stores/UseDateSelectScreenStore;)V", "sharedStore", "Lx8/P3;", "X", "Lx8/P3;", "d5", "()Lx8/P3;", "setActionCreator", "(Lx8/P3;)V", "actionCreator", "Lw8/d;", "Y", "Lw8/d;", "f5", "()Lw8/d;", "setDispatcher", "(Lw8/d;)V", "dispatcher", "Z", "Ljava/lang/String;", "selectedDayTag", "i0", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class UseDateSelectActivity extends q0 implements d7.b {

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final k encryptTicketNos = l.a(new a() { // from class: ua.g
        @Override // Ka.a
        public final Object invoke() {
            return UseDateSelectActivity.b5(this.a);
        }
    });

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final k ownershipType = l.a(new a() { // from class: ua.h
        @Override // Ka.a
        public final Object invoke() {
            return UseDateSelectActivity.J5(this.a);
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final k isStartFromTicketDetail = l.a(new a() { // from class: ua.i
        @Override // Ka.a
        public final Object invoke() {
            return Boolean.valueOf(UseDateSelectActivity.t5(this.a));
        }
    });

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final k useDateSelectTicketInfo = l.a(new a() { // from class: ua.j
        @Override // Ka.a
        public final Object invoke() {
            return UseDateSelectActivity.O5(this.a);
        }
    });

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private J0 binding;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @o7.a
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @o7.a
    public UseDateSelectScreenStore sharedStore;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @o7.a
    public P3 actionCreator;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @o7.a
    public p066w8.d dispatcher;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private String selectedDayTag;

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.usedateselect.UseDateSelectActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UseDateSelectActivity.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/usedateselect/UseDateSelectActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "", "encryptTicketNos", "LO7/I0;", "ownershipType", "Lua/C;", "useDateSelectTicketInfo", "", "isStartFromTicketDetail", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/util/List;LO7/I0;Lua/C;Z)Landroid/content/Intent;", "KEY_RESULT_SELECTED_USE_DATE", "Ljava/lang/String;", "KEY_RESULT_SELECTED_TICKET_NOS", "KEY_SELECTED_TICKET_NOS", "KEY_OWNERSHIP_TYPE", "KEY_USE_DATE_SELECT_TICKET_INFO", "KEY_IS_START_FROM_TICKET_DETAIL", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, List list, I0 i0, UseDateSelectTicketInfo useDateSelectTicketInfo, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                useDateSelectTicketInfo = null;
            }
            UseDateSelectTicketInfo useDateSelectTicketInfo2 = useDateSelectTicketInfo;
            if ((i & 16) != 0) {
                z = false;
            }
            return companion.a(context, list, i0, useDateSelectTicketInfo2, z);
        }

        public final Intent a(Context context, List<String> encryptTicketNos, I0 ownershipType, UseDateSelectTicketInfo useDateSelectTicketInfo, boolean isStartFromTicketDetail) {
            C1346t.f(context, "context");
            C1346t.f(encryptTicketNos, "encryptTicketNos");
            C1346t.f(ownershipType, "ownershipType");
            Intent intent = new Intent(context, (Class<?>) UseDateSelectActivity.class);
            intent.putExtra("key_selected_ticket_nos", (String[]) encryptTicketNos.toArray(new String[0]));
            intent.putExtra("key_ownership_type", (Serializable) ownershipType);
            intent.putExtra("key_use_date_select_ticket_info", useDateSelectTicketInfo);
            intent.putExtra("key_is_start_from_ticket_detail", isStartFromTicketDetail);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: UseDateSelectActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC1605c.values().length];
            try {
                iArr[EnumC1605c.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1605c.NOT_FOUND_TICKET_IN_GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1605c.INVENTORY_ORDER_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1605c.TICKET_INFO_UPDATE_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1605c.TICKET_GROUP_UPDATE_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UseDateSelectActivity.this.L5(J.c);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UseDateSelectActivity.this.L5(J.b);
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) throws ParseException {
            ActionCreate actionCreateA5 = UseDateSelectActivity.this.a5();
            if (actionCreateA5 != null) {
                p066w8.d.c(UseDateSelectActivity.this.f5(), new ActionCreate[]{actionCreateA5}, u.FULL_SCREEN, null, 4, null);
            }
        }
    }

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UseDateSelectActivity.this.getOnBackPressedDispatcher().l();
        }
    }

    /* JADX INFO: compiled from: UseDateSelectActivity.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.ui.usedateselect.UseDateSelectActivity$onCreate$9$actions$1", f = "UseDateSelectActivity.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class g extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        g(Ca.e<? super g> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new g(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((g) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return i0.c.a;
        }
    }

    /* JADX INFO: compiled from: UseDateSelectActivity.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.ui.usedateselect.UseDateSelectActivity$onCreate$9$actions$2", f = "UseDateSelectActivity.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class h extends p032kotlin.coroutines.jvm.internal.l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        h(Ca.e<? super h> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new h(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((h) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return i0.c.a;
        }
    }

    /* JADX INFO: compiled from: UseDateSelectActivity.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    static final class i implements androidx.lifecycle.u, InterfaceC1341n {
        private final /* synthetic */ Ka.l a;

        i(Ka.l function) {
            C1346t.f(function, "function");
            this.a = function;
        }

        @Override // p032kotlin.jvm.internal.InterfaceC1341n
        public final InterfaceC1967g<?> a() {
            return this.a;
        }

        public final /* synthetic */ void b(Object obj) {
            this.a.invoke(obj);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.u) && (obj instanceof InterfaceC1341n)) {
                return C1346t.a(a(), ((InterfaceC1341n) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G A5(UseDateSelectActivity useDateSelectActivity, Date selectedUseDate) {
        C1346t.f(selectedUseDate, "selectedUseDate");
        useDateSelectActivity.M5(C1940p.m(selectedUseDate, useDateSelectActivity));
        J0 j0 = useDateSelectActivity.binding;
        if (j0 == null) {
            C1346t.w("binding");
            j0 = null;
        }
        j0.A.setEnabled(true);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G B5(final UseDateSelectActivity useDateSelectActivity, q qVar) throws ParseException {
        C1346t.f(qVar, "<destruct>");
        final EnumC1605c enumC1605c = (EnumC1605c) qVar.a();
        Exception exc = (Exception) qVar.b();
        int i2 = b.a[enumC1605c.ordinal()];
        if (i2 == 1 || i2 == 2) {
            useDateSelectActivity.c5(enumC1605c);
        } else if (i2 == 3) {
            ActionCreate actionCreateA5 = useDateSelectActivity.a5();
            if (actionCreateA5 == null) {
                actionCreateA5 = new ActionCreate(new g(null));
            }
            if (exc != null) {
                l5(useDateSelectActivity, exc, new ActionCreate[]{actionCreateA5}, null, false, 12, null);
            }
        } else if (i2 == 4 || i2 == 5) {
            a<G> aVar = new a() { // from class: ua.k
                @Override // Ka.a
                public final Object invoke() {
                    return UseDateSelectActivity.C5(this.a, enumC1605c);
                }
            };
            ActionCreate actionCreateA6 = useDateSelectActivity.a5();
            if (actionCreateA6 == null) {
                actionCreateA6 = new ActionCreate(new h(null));
            }
            if (exc != null) {
                useDateSelectActivity.k5(exc, new ActionCreate[]{actionCreateA6}, aVar, true);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G C5(UseDateSelectActivity useDateSelectActivity, EnumC1605c enumC1605c) {
        useDateSelectActivity.c5(enumC1605c);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G D5(UseDateSelectActivity useDateSelectActivity, UseDateSelectTicketInfo useDateSelectTicketInfo) {
        useDateSelectActivity.N5(useDateSelectTicketInfo);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G E5(UseDateSelectActivity useDateSelectActivity, List holidayDateList) {
        C1346t.f(holidayDateList, "holidayDateList");
        Iterator it = holidayDateList.iterator();
        while (it.hasNext()) {
            String strM = C1940p.m((Date) it.next(), useDateSelectActivity);
            J0 j0 = useDateSelectActivity.binding;
            if (j0 == null) {
                C1346t.w("binding");
                j0 = null;
            }
            C1604b c1604b = (C1604b) j0.x.findViewWithTag(strM);
            if (c1604b != null) {
                c1604b.setHoliday(true);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G F5(UseDateSelectActivity useDateSelectActivity, RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<destruct>");
        p066w8.s progress = requestStatus.getProgress();
        u displayType = requestStatus.getDisplayType();
        u uVar = u.FULL_SCREEN;
        if (displayType == uVar && progress == p066w8.s.REQUESTING) {
            useDateSelectActivity.x4(useDateSelectActivity);
        } else if (displayType == uVar && progress == p066w8.s.SUCCEEDED) {
            useDateSelectActivity.o();
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G G5(UseDateSelectActivity useDateSelectActivity, B8.b it) {
        C1346t.f(it, "it");
        p066w8.d.c(useDateSelectActivity.f5(), new ActionCreate[]{useDateSelectActivity.d5().d()}, null, null, 6, null);
        Throwable error = it.getError();
        ActionCreate[] actions = it.getActions();
        l5(useDateSelectActivity, error, (ActionCreate[]) Arrays.copyOf(actions, actions.length), null, false, 12, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G H5(UseDateSelectActivity useDateSelectActivity) {
        p066w8.d.c(useDateSelectActivity.f5(), new ActionCreate[]{useDateSelectActivity.d5().g(), useDateSelectActivity.d5().h()}, null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G I5(UseDateSelectActivity useDateSelectActivity, B addCallback) {
        C1346t.f(addCallback, "$this$addCallback");
        useDateSelectActivity.setResult(0, useDateSelectActivity.getIntent());
        useDateSelectActivity.finish();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final I0 J5(UseDateSelectActivity useDateSelectActivity) {
        I0 serializableExtra = useDateSelectActivity.getIntent().getSerializableExtra("key_ownership_type");
        C1346t.d(serializableExtra, "null cannot be cast to non-null type jp.tokyodisneyresort.portalapp.domain.data.TicketOwnershipType");
        return serializableExtra;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void K5() {
        J0 j0 = this.binding;
        if (j0 == null) {
            C1346t.w("binding");
            j0 = null;
        }
        Iterator<T> it = j0.x.getPagerAdapter().v().iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((C0368i) it.next()).getDateSet().iterator();
            while (it2.hasNext()) {
                String strM = C1940p.m((Date) it2.next(), this);
                J0 j1 = this.binding;
                if (j1 == null) {
                    C1346t.w("binding");
                    j1 = null;
                }
                C1604b c1604b = (C1604b) j1.x.findViewWithTag(strM);
                if (c1604b != null) {
                    c1604b.setInventory(null);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L5(J type) {
        String str;
        J0 j0 = this.binding;
        if (j0 == null) {
            C1346t.w("binding");
            j0 = null;
        }
        Group visitParkGroup = j0.L;
        C1346t.e(visitParkGroup, "visitParkGroup");
        visitParkGroup.setVisibility(0);
        J0 j1 = this.binding;
        if (j1 == null) {
            C1346t.w("binding");
            j1 = null;
        }
        j1.F.setSelected(type == J.c);
        J0 j2 = this.binding;
        if (j2 == null) {
            C1346t.w("binding");
            j2 = null;
        }
        j2.D.setSelected(type == J.b);
        J0 j3 = this.binding;
        if (j3 == null) {
            C1346t.w("binding");
            j3 = null;
        }
        j3.A.setEnabled(false);
        K5();
        M5(null);
        p066w8.d.c(f5(), new ActionCreate[]{d5().k(null)}, null, null, 6, null);
        List<String> listG5 = g5();
        if (listG5 == null || (str = (String) C1321q.n0(listG5)) == null) {
            return;
        }
        p066w8.d.c(f5(), new ActionCreate[]{d5().j(str, type)}, u.FULL_SCREEN, null, 4, null);
    }

    private final void M5(String newTag) {
        J0 j0 = null;
        if (newTag != null) {
            J0 j1 = this.binding;
            if (j1 == null) {
                C1346t.w("binding");
                j1 = null;
            }
            C1604b c1604b = (C1604b) j1.x.findViewWithTag(newTag);
            if (c1604b != null) {
                c1604b.g();
            }
        }
        String str = this.selectedDayTag;
        if (str != null) {
            J0 j2 = this.binding;
            if (j2 == null) {
                C1346t.w("binding");
            } else {
                j0 = j2;
            }
            C1604b c1604b2 = (C1604b) j0.x.findViewWithTag(str);
            if (c1604b2 != null) {
                c1604b2.g();
            }
        }
        this.selectedDayTag = newTag;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void N5(UseDateSelectTicketInfo info) {
        if (info != null) {
            J0 j0 = this.binding;
            J0 j1 = null;
            if (j0 == null) {
                C1346t.w("binding");
                j0 = null;
            }
            TextView ticketNameText = j0.H;
            C1346t.e(ticketNameText, "ticketNameText");
            d1.j(ticketNameText, info.getTicketName());
            J0 j2 = this.binding;
            if (j2 == null) {
                C1346t.w("binding");
                j2 = null;
            }
            TextView nicknameText = j2.B;
            C1346t.e(nicknameText, "nicknameText");
            d1.j(nicknameText, info.getNickName());
            J0 j3 = this.binding;
            if (j3 == null) {
                C1346t.w("binding");
                j3 = null;
            }
            TextView ageDivText = j3.w;
            C1346t.e(ageDivText, "ageDivText");
            d1.j(ageDivText, info.getAgeDivName());
            J0 j4 = this.binding;
            if (j4 == null) {
                C1346t.w("binding");
                j4 = null;
            }
            TextView ticketNoText = j4.I;
            C1346t.e(ticketNoText, "ticketNoText");
            d1.j(ticketNoText, info.getTicketNo());
            if (info.getParkEnterSecurityFlg()) {
                J0 j5 = this.binding;
                if (j5 == null) {
                    C1346t.w("binding");
                    j5 = null;
                }
                j5.I.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.icon_ticket_star_01, 0);
            }
            J0 j6 = this.binding;
            if (j6 == null) {
                C1346t.w("binding");
                j6 = null;
            }
            TextView nicknameText2 = j6.B;
            C1346t.e(nicknameText2, "nicknameText");
            if (nicknameText2.getVisibility() == 0) {
                J0 j7 = this.binding;
                if (j7 == null) {
                    C1346t.w("binding");
                    j7 = null;
                }
                TextView ageDivText2 = j7.w;
                C1346t.e(ageDivText2, "ageDivText");
                if (ageDivText2.getVisibility() == 0) {
                    J0 j8 = this.binding;
                    if (j8 == null) {
                        C1346t.w("binding");
                        j8 = null;
                    }
                    TextView ticketNoText2 = j8.I;
                    C1346t.e(ticketNoText2, "ticketNoText");
                    if (ticketNoText2.getVisibility() == 0) {
                        J0 j10 = this.binding;
                        if (j10 == null) {
                            C1346t.w("binding");
                            j10 = null;
                        }
                        TextView ticketNoText3 = j10.I;
                        C1346t.e(ticketNoText3, "ticketNoText");
                        ticketNoText3.setPadding(ticketNoText3.getPaddingLeft(), P0.c(R.dimen.size_12_dp, this), ticketNoText3.getPaddingRight(), ticketNoText3.getPaddingBottom());
                    }
                }
            }
            UseDateSelectAvailablePark availableParks = info.getAvailableParks();
            if (availableParks != null) {
                J0 j11 = this.binding;
                if (j11 == null) {
                    C1346t.w("binding");
                    j11 = null;
                }
                j11.D.setEnabled(availableParks.getType() != O7.e.c);
                J0 j12 = this.binding;
                if (j12 == null) {
                    C1346t.w("binding");
                } else {
                    j1 = j12;
                }
                j1.F.setEnabled(availableParks.getType() != O7.e.b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final UseDateSelectTicketInfo O5(UseDateSelectActivity useDateSelectActivity) {
        Parcelable parcelableExtra = useDateSelectActivity.getIntent().getParcelableExtra("key_use_date_select_ticket_info");
        if (parcelableExtra instanceof UseDateSelectTicketInfo) {
            return (UseDateSelectTicketInfo) parcelableExtra;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final ActionCreate a5() throws ParseException {
        String str = this.selectedDayTag;
        J0 j0 = null;
        if (str != null) {
            String string = getString(R.string.label_date_separated_by_hyphen);
            C1346t.e(string, "getString(...)");
            Date dateB = M.b(str, string);
            if (dateB != null) {
                Z7.g loginSession = ((User) g3().getUserStore().b()).getLoginSession();
                boolean zF = loginSession != null ? loginSession.f() : false;
                List<String> listG5 = g5();
                if (listG5 != null) {
                    P3 p3D5 = d5();
                    I0 i0H5 = h5();
                    J0 j1 = this.binding;
                    if (j1 == null) {
                        C1346t.w("binding");
                    } else {
                        j0 = j1;
                    }
                    return p3D5.i(dateB, listG5, i0H5, j0.F.isSelected() ? J.c : J.b, zF);
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final List b5(UseDateSelectActivity useDateSelectActivity) {
        String[] stringArrayExtra = useDateSelectActivity.getIntent().getStringArrayExtra("key_selected_ticket_nos");
        if (stringArrayExtra != null) {
            return C1314j.l0(stringArrayExtra);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void c5(EnumC1605c result) {
        if (result == EnumC1605c.SUCCESS) {
            if (!s5()) {
                U.H1(X2(), h5(), (p058ta.f) null, 2, (Object) null);
            }
            Intent intent = new Intent();
            String strM = this.selectedDayTag;
            if (strM == null) {
                strM = C1940p.m(new Date(), this);
            }
            intent.putExtra("key_result_selected_use_date", strM);
            List<String> listG5 = g5();
            intent.putStringArrayListExtra("key_result_selected_ticket_nos", listG5 != null ? new ArrayList<>(listG5) : null);
            setResult(-1, intent);
        }
        finish();
    }

    private final List<String> g5() {
        return (List) this.encryptTicketNos.getValue();
    }

    private final I0 h5() {
        return (I0) this.ownershipType.getValue();
    }

    private final UseDateSelectTicketInfo j5() {
        return (UseDateSelectTicketInfo) this.useDateSelectTicketInfo.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void k5(Throwable error, final ActionCreate[] actions, a<G> onClose, boolean showOnlyClose) {
        o();
        if (C1946s.T(error)) {
            K.H(this, null, C1946s.h(error, this, false, null, 6, null), onClose, 2, null);
            return;
        }
        if (C1946s.U(error)) {
            K.H(this, null, C1946s.h(error, this, false, null, 6, null), new a() { // from class: ua.p
                @Override // Ka.a
                public final Object invoke() {
                    return UseDateSelectActivity.n5(this.a);
                }
            }, 2, null);
            return;
        }
        if (C1946s.W(error) || showOnlyClose) {
            K.H(this, null, C1946s.h(error, this, false, null, 6, null), onClose, 2, null);
            return;
        }
        a aVar = new a() { // from class: ua.q
            @Override // Ka.a
            public final Object invoke() {
                return UseDateSelectActivity.o5(this.a, actions);
            }
        };
        a aVar2 = new a() { // from class: ua.r
            @Override // Ka.a
            public final Object invoke() {
                return UseDateSelectActivity.p5();
            }
        };
        L l = L.DIALOG;
        String string = getString(R.string.label_dialog_title_error);
        C1346t.e(string, "getString(...)");
        K.s(this, error, aVar2, aVar, l, string, false, 64, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void l5(UseDateSelectActivity useDateSelectActivity, Throwable th, ActionCreate[] actionCreateArr, a aVar, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            aVar = new a() { // from class: ua.n
                @Override // Ka.a
                public final Object invoke() {
                    return UseDateSelectActivity.m5();
                }
            };
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        useDateSelectActivity.k5(th, actionCreateArr, aVar, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G m5() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G n5(UseDateSelectActivity useDateSelectActivity) {
        useDateSelectActivity.q5();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G o5(UseDateSelectActivity useDateSelectActivity, ActionCreate[] actionCreateArr) {
        p066w8.d.c(useDateSelectActivity.f5(), (ActionCreate[]) Arrays.copyOf(actionCreateArr, actionCreateArr.length), null, null, 6, null);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G p5() {
        return G.a;
    }

    private final void q5() {
        p066w8.d.c(f5(), new ActionCreate[]{d5().h()}, null, null, 6, null);
        J0 j0 = this.binding;
        if (j0 == null) {
            C1346t.w("binding");
            j0 = null;
        }
        L5(j0.F.isSelected() ? J.c : J.b);
    }

    private final void r5() {
        String str;
        List<String> listG5 = g5();
        if (listG5 == null || (str = (String) C1321q.n0(listG5)) == null) {
            return;
        }
        p066w8.d.c(f5(), new ActionCreate[]{d5().f(str, h5(), j5())}, null, null, 6, null);
    }

    private final boolean s5() {
        return ((Boolean) this.isStartFromTicketDetail.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean t5(UseDateSelectActivity useDateSelectActivity) {
        return useDateSelectActivity.getIntent().getBooleanExtra("key_is_start_from_ticket_detail", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G u5(final CalendarListView calendarListView, final UseDateSelectActivity useDateSelectActivity, int i2, int i3, final int i4) {
        Pa.e eVarK = Pa.f.k(0, 6);
        ArrayList arrayList = new ArrayList(C1321q.v(eVarK, 10));
        Iterator<Integer> it = eVarK.iterator();
        while (it.hasNext()) {
            int iA = ((p032kotlin.collections.K) it).a();
            Calendar calendar = Calendar.getInstance();
            calendar.set(5, 1);
            calendar.set(2, iA + i3);
            calendar.set(1, i2);
            arrayList.add(calendar.getTime());
        }
        final List listC1 = C1321q.c1(arrayList);
        final C1178i c1178iB = C1178i.INSTANCE.b(new Ka.l() { // from class: ua.l
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.v5(i4, listC1, calendarListView, (C1178i.a) obj);
            }
        });
        c1178iB.d0(new Ka.l() { // from class: ua.m
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.w5(listC1, c1178iB, useDateSelectActivity, ((Integer) obj).intValue());
            }
        });
        X8.a.a.b(new ShowDialogEvent(c1178iB, "DateSelectBottomSheetDialogFragment"));
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G v5(int i2, List list, CalendarListView calendarListView, C1178i.a build) {
        C1346t.f(build, "$this$build");
        build.b(Integer.valueOf(i2));
        ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Date date = (Date) it.next();
            C1346t.c(date);
            String string = calendarListView.getContext().getString(R.string.label_date_select_menu_month_format);
            C1346t.e(string, "getString(...)");
            arrayList.add(M.a(date, string));
        }
        build.c(arrayList);
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G w5(List list, C1178i c1178i, UseDateSelectActivity useDateSelectActivity, int i2) {
        Date date = (Date) C1321q.o0(list, i2);
        if (date != null) {
            J0 j0 = useDateSelectActivity.binding;
            if (j0 == null) {
                C1346t.w("binding");
                j0 = null;
            }
            j0.x.m(date);
        }
        c1178i.w();
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G x5(UseDateSelectActivity useDateSelectActivity, Object obj) throws ParseException {
        if (obj != null) {
            String string = useDateSelectActivity.getString(R.string.label_date_separated_by_hyphen);
            C1346t.e(string, "getString(...)");
            p066w8.d.c(useDateSelectActivity.f5(), new ActionCreate[]{useDateSelectActivity.d5().k(M.b((String) obj, string))}, null, null, 6, null);
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G y5(UseDateSelectActivity useDateSelectActivity, List useDateList) {
        C1346t.f(useDateList, "useDateList");
        Iterator it = useDateList.iterator();
        while (it.hasNext()) {
            String strM = C1940p.m((Date) it.next(), useDateSelectActivity);
            J0 j0 = useDateSelectActivity.binding;
            if (j0 == null) {
                C1346t.w("binding");
                j0 = null;
            }
            C1604b c1604b = (C1604b) j0.x.findViewWithTag(strM);
            if (c1604b != null) {
                c1604b.setUsedDay(true);
            }
        }
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final G z5(UseDateSelectActivity useDateSelectActivity, p it) {
        C1346t.f(it, "it");
        p066w8.d.c(useDateSelectActivity.f5(), new ActionCreate[]{useDateSelectActivity.d5().e()}, null, null, 6, null);
        useDateSelectActivity.K5();
        for (O7.K k : it.a()) {
            Date dateA = k.a();
            if (dateA != null) {
                String strM = C1940p.m(dateA, useDateSelectActivity);
                J0 j0 = useDateSelectActivity.binding;
                if (j0 == null) {
                    C1346t.w("binding");
                    j0 = null;
                }
                C1604b c1604b = (C1604b) j0.x.findViewWithTag(strM);
                if (c1604b != null) {
                    c1604b.setInventory(k.b());
                }
            }
        }
        return G.a;
    }

    @Override // I8.q0
    public View V2() {
        J0 j0 = this.binding;
        if (j0 == null) {
            C1346t.w("binding");
            j0 = null;
        }
        ConstraintLayout container = j0.y;
        C1346t.e(container, "container");
        return container;
    }

    public final P3 d5() {
        P3 p3 = this.actionCreator;
        if (p3 != null) {
            return p3;
        }
        C1346t.w("actionCreator");
        return null;
    }

    public final DispatchingAndroidInjector<Object> e5() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        C1346t.w("androidInjector");
        return null;
    }

    public dagger.android.a<Object> f() {
        return e5();
    }

    public final p066w8.d f5() {
        p066w8.d dVar = this.dispatcher;
        if (dVar != null) {
            return dVar;
        }
        C1346t.w("dispatcher");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        U7.a.i(this);
    }

    public final UseDateSelectScreenStore i5() {
        UseDateSelectScreenStore useDateSelectScreenStore = this.sharedStore;
        if (useDateSelectScreenStore != null) {
            return useDateSelectScreenStore;
        }
        C1346t.w("sharedStore");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // I8.q0
    protected void onCreate(Bundle savedInstanceState) {
        d7.a.a(this);
        super.onCreate(savedInstanceState);
        this.binding = androidx.databinding.f.g(this, R.layout.activity_use_date_select);
        U7.a.h(this);
        J0 j0 = this.binding;
        J0 j1 = null;
        if (j0 == null) {
            C1346t.w("binding");
            j0 = null;
        }
        OlcToolbar toolbar = j0.J;
        C1346t.e(toolbar, "toolbar");
        toolbar.setNavigationOnClickListener(new f());
        J0 j2 = this.binding;
        if (j2 == null) {
            C1346t.w("binding");
            j2 = null;
        }
        Button selectSeaButton = j2.F;
        C1346t.e(selectSeaButton, "selectSeaButton");
        selectSeaButton.setOnClickListener(new c());
        J0 j3 = this.binding;
        if (j3 == null) {
            C1346t.w("binding");
            j3 = null;
        }
        Button selectLandButton = j3.D;
        C1346t.e(selectLandButton, "selectLandButton");
        selectLandButton.setOnClickListener(new d());
        J0 j4 = this.binding;
        if (j4 == null) {
            C1346t.w("binding");
            j4 = null;
        }
        final CalendarListView calendarListView = j4.x;
        calendarListView.setOnClickDayListener(new Ka.l() { // from class: ua.d
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.x5(this.a, obj);
            }
        });
        calendarListView.setOnClickCalendarHeaderListener(new Ka.q() { // from class: ua.t
            @Override // Ka.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return UseDateSelectActivity.u5(calendarListView, this, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
        J0 j5 = this.binding;
        if (j5 == null) {
            C1346t.w("binding");
            j5 = null;
        }
        Button decisionButton = j5.A;
        C1346t.e(decisionButton, "decisionButton");
        decisionButton.setOnClickListener(new e());
        C1960z0.z(i5().O(), this, new Ka.l() { // from class: ua.u
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.y5(this.a, (List) obj);
            }
        });
        C1960z0.z(i5().L(), this, new Ka.l() { // from class: ua.v
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.z5(this.a, (p) obj);
            }
        });
        C1960z0.z(i5().N(), this, new Ka.l() { // from class: ua.w
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.A5(this.a, (Date) obj);
            }
        });
        C1960z0.z(i5().M(), this, new Ka.l() { // from class: ua.x
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.B5(this.a, (q) obj);
            }
        });
        i5().K().i(this, new i(new Ka.l() { // from class: ua.y
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.D5(this.a, (UseDateSelectTicketInfo) obj);
            }
        }));
        C1960z0.z(i5().J(), this, new Ka.l() { // from class: ua.z
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.E5(this.a, (List) obj);
            }
        });
        C1960z0.z(i5().f(), this, new Ka.l() { // from class: ua.e
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.F5(this.a, (RequestStatus) obj);
            }
        });
        C1960z0.z(i5().a(), this, new Ka.l() { // from class: ua.f
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.G5(this.a, (b) obj);
            }
        });
        r5();
        J0 j6 = this.binding;
        if (j6 == null) {
            C1346t.w("binding");
        } else {
            j1 = j6;
        }
        j1.x.setOnFirstMonthInstantiatedListener(new a() { // from class: ua.o
            @Override // Ka.a
            public final Object invoke() {
                return UseDateSelectActivity.H5(this.a);
            }
        });
        D.b(getOnBackPressedDispatcher(), (m) null, false, new Ka.l() { // from class: ua.s
            @Override // Ka.l
            public final Object invoke(Object obj) {
                return UseDateSelectActivity.I5(this.a, (B) obj);
            }
        }, 3, (Object) null);
        if (!s5()) {
            X2().w1("Ticket_DateSelect");
        }
        w7.d.a.k(this, w7.b.i);
    }

    @Override // I8.q0
    protected void onStart() {
        super.onStart();
        y4();
    }

    protected void onStop() {
        super.onStop();
        A4();
    }
}
