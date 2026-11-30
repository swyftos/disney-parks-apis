package com.disney.wdpro.reservations_linking_ui.util;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.reservations_linking_ui.activity.LinkDineReservationActivity;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001b\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00132\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0015JG\u0010 \u001a\u00020\u001f2\u0006\u0010\u0017\u001a\u00020\u00102\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/reservations_linking_ui/util/b;", "Ly80/a;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/reservations_linking_ui/manager/e;", "reservationsManager", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/reservations_linking_ui/manager/e;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/utils/l;Landroid/content/Context;)V", "Lcom/disney/wdpro/reservations_linking_ui/manager/d$a;", "event", "", "a", "(Lcom/disney/wdpro/reservations_linking_ui/manager/d$a;)Ljava/lang/String;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigateTo", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/NavigationEntry;", "navigateToConfirmation", "id", "", "extraData", "name", "Ly80/c;", "tabType", "Ly80/e;", "reservationLinkingCallBack", "", "validateLink", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ly80/c;Ly80/e;)V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/reservations_linking_ui/manager/e;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commons/utils/l;", "Landroid/content/Context;", "Lcom/disney/wdpro/reservations_linking_ui/model/d;", "dinningDetails", "Lcom/disney/wdpro/reservations_linking_ui/model/d;", "reservations-linking-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements y80.a {

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final Context context;

    @Nullable
    private com.disney.wdpro.reservations_linking_ui.model.d dinningDetails;

    @NotNull
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    @NotNull
    private final com.disney.wdpro.reservations_linking_ui.manager.e reservationsManager;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.disney.wdpro.reservations_linking_ui.manager.d.EnumC0013d.values().length];
            try {
                iArr[com.disney.wdpro.reservations_linking_ui.manager.d.EnumC0013d.CLAIM_ERROR_NO_LONGER_CLAIMABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.disney.wdpro.reservations_linking_ui.manager.d.EnumC0013d.CLAIM_ERROR_DINE_NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.disney.wdpro.reservations_linking_ui.manager.d.EnumC0013d.CLAIM_ALREADY_LINKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.reservations_linking_ui.util.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/disney/wdpro/reservations_linking_ui/util/b$b", "Lcom/disney/wdpro/commons/t;", "Ly80/f;", "reservations-linking-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0018b extends t<y80.f> {
        C0018b() {
        }
    }

    @Inject
    public b(@NotNull AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.reservations_linking_ui.manager.e eVar, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull com.disney.wdpro.commons.utils.l lVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(eVar, "reservationsManager");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        Intrinsics.checkNotNullParameter(context, "context");
        this.authenticationManager = authenticationManager;
        this.reservationsManager = eVar;
        this.analyticsHelper = kVar;
        this.glueTextUtil = lVar;
        this.context = context;
    }

    private final String a(com.disney.wdpro.reservations_linking_ui.manager.d.a event) {
        com.disney.wdpro.reservations_linking_ui.manager.d.EnumC0013d enumC0013d = event.type;
        if (enumC0013d == null) {
            com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
            String string = this.context.getString(s60.h.cb_error_validation_error_detail);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return lVar.c(string);
        }
        int i = a.$EnumSwitchMapping$0[enumC0013d.ordinal()];
        if (i == 1) {
            com.disney.wdpro.commons.utils.l lVar2 = this.glueTextUtil;
            String string2 = this.context.getString(s60.h.cb_error_error_expired_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return lVar2.c(string2);
        }
        if (i == 2) {
            com.disney.wdpro.commons.utils.l lVar3 = this.glueTextUtil;
            String string3 = this.context.getString(s60.h.cb_error_validation_error_detail);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return lVar3.c(string3);
        }
        if (i != 3) {
            com.disney.wdpro.commons.utils.l lVar4 = this.glueTextUtil;
            String string4 = this.context.getString(s60.h.cb_error_error_default_message);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return lVar4.c(string4);
        }
        com.disney.wdpro.commons.utils.l lVar5 = this.glueTextUtil;
        String string5 = this.context.getString(s60.h.cb_error_error_claimed_message);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return lVar5.c(string5);
    }

    @NotNull
    public NavigationEntry<?> navigateTo(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(LinkDineReservationActivity.k1(context, this.dinningDetails)).withAnimations(new com.disney.wdpro.support.anim.f()).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    @NotNull
    public NavigationEntry<?> navigateToConfirmation(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(LinkDineReservationActivity.j1(context)).withAnimations(new com.disney.wdpro.support.anim.f()).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    public void validateLink(@NotNull String id, @Nullable Map<String, String> extraData, @Nullable String name, @NotNull y80.c tabType, @NotNull y80.e reservationLinkingCallBack) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(reservationLinkingCallBack, "reservationLinkingCallBack");
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        kVar.b("RetrieveReservation", kVar.r());
        C0018b c0018b = new C0018b();
        com.disney.wdpro.reservations_linking_ui.manager.d.a aVarN = this.reservationsManager.n(name, id, false);
        if (aVarN.isSuccess()) {
            this.dinningDetails = new com.disney.wdpro.reservations_linking_ui.model.d(((com.disney.wdpro.reservations_linking_ui.model.l) aVarN.getPayload()).a(), id);
            com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
            String string = this.context.getString(s60.h.cb_linkToAccount_success_dine_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c0018b.setResult(new y80.f(true, lVar.c(string)));
        } else {
            Intrinsics.checkNotNull(aVarN);
            c0018b.setResult(new y80.f(false, a(aVarN)));
        }
        reservationLinkingCallBack.a(c0018b);
    }
}
