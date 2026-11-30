package com.disney.wdpro.reservations_linking_ui.util;

import android.content.Context;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.t;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.reservations_linking_ui.activity.LinkResortReservationActivity;
import com.disney.wdpro.reservations_linking_ui.model.m;
import com.disney.wdpro.service.model.UserMinimumProfile;
import com.google.common.collect.t1;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0010JG\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u0018\u0010$\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/disney/wdpro/reservations_linking_ui/util/g;", "Ly80/a;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/reservations_linking_ui/manager/e;", "reservationsManager", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/reservations_linking_ui/manager/e;Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/utils/l;Landroid/content/Context;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigateTo", "(Landroid/content/Context;)Lcom/disney/wdpro/aligator/NavigationEntry;", "navigateToConfirmation", "", "id", "", "extraData", "name", "Ly80/c;", "tabType", "Ly80/e;", "reservationLinkingCallBack", "", "validateLink", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ly80/c;Ly80/e;)V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/reservations_linking_ui/manager/e;", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commons/utils/l;", "Landroid/content/Context;", "Lcom/disney/wdpro/reservations_linking_ui/model/m;", "reservationDetails", "Lcom/disney/wdpro/reservations_linking_ui/model/m;", "reservations-linking-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortAccountLinkingValidator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortAccountLinkingValidator.kt\ncom/disney/wdpro/reservations_linking_ui/util/ResortAccountLinkingValidator\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,104:1\n106#2:105\n78#2,22:106\n106#2:128\n78#2,22:129\n*S KotlinDebug\n*F\n+ 1 ResortAccountLinkingValidator.kt\ncom/disney/wdpro/reservations_linking_ui/util/ResortAccountLinkingValidator\n*L\n72#1:105\n72#1:106,22\n77#1:128\n77#1:129,22\n*E\n"})
public final class g implements y80.a {

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.commons.utils.l glueTextUtil;

    @Nullable
    private m reservationDetails;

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
                iArr[com.disney.wdpro.reservations_linking_ui.manager.d.EnumC0013d.CLAIM_ERROR_NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/disney/wdpro/reservations_linking_ui/util/g$b", "Lcom/disney/wdpro/commons/t;", "Ly80/f;", "reservations-linking-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends t<y80.f> {
        b() {
        }
    }

    @Inject
    public g(@NotNull AuthenticationManager authenticationManager, @NotNull com.disney.wdpro.reservations_linking_ui.manager.e eVar, @NotNull com.disney.wdpro.analytics.k kVar, @NotNull com.disney.wdpro.commons.utils.l lVar, @NotNull Context context) {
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

    @NotNull
    public NavigationEntry<?> navigateTo(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(LinkResortReservationActivity.INSTANCE.b(context, this.reservationDetails)).withAnimations(new com.disney.wdpro.support.anim.f()).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    @NotNull
    public NavigationEntry<?> navigateToConfirmation(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(LinkResortReservationActivity.INSTANCE.a(context)).withAnimations(new com.disney.wdpro.support.anim.f()).m();
        Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
        return intentNavigationEntryM;
    }

    public void validateLink(@NotNull String id, @Nullable Map<String, String> extraData, @Nullable String name, @NotNull y80.c tabType, @NotNull y80.e reservationLinkingCallBack) {
        String strC;
        String strC2;
        String string;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(reservationLinkingCallBack, "reservationLinkingCallBack");
        b bVar = new b();
        UserMinimumProfile userMinimumProfile = (UserMinimumProfile) this.authenticationManager.getUserData();
        if (userMinimumProfile != null && !userMinimumProfile.isAdult()) {
            com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
            String string2 = this.context.getString(s60.h.cb_error_my_reservation_unable_to_link_age_desc);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            bVar.setResult(new y80.f(false, lVar.c(string2)));
            reservationLinkingCallBack.a(bVar);
            return;
        }
        this.analyticsHelper.e("RetrieveReservation", new Map.Entry[]{t1.m("Link.category", "ResortClaim")});
        com.disney.wdpro.reservations_linking_ui.manager.e eVar = this.reservationsManager;
        String upperCase = id.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        int length = upperCase.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare(upperCase.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        com.disney.wdpro.reservations_linking_ui.manager.d.c cVarA = eVar.a(name, upperCase.subSequence(i, length + 1).toString());
        if (cVarA.isSuccess()) {
            Profile profile = cVarA.profile;
            com.disney.wdpro.reservations_linking_ui.model.i iVarB = ((com.disney.wdpro.reservations_linking_ui.model.l) cVarA.getPayload()).b();
            if (name != null) {
                int length2 = name.length() - 1;
                int i2 = 0;
                boolean z3 = false;
                while (i2 <= length2) {
                    boolean z4 = Intrinsics.compare(name.charAt(!z3 ? i2 : length2), 32) <= 0;
                    if (z3) {
                        if (!z4) {
                            break;
                        } else {
                            length2--;
                        }
                    } else if (z4) {
                        i2++;
                    } else {
                        z3 = true;
                    }
                }
                string = name.subSequence(i2, length2 + 1).toString();
            } else {
                string = null;
            }
            this.reservationDetails = new m(profile, iVarB, string);
            bVar.setResult(new y80.f(true, (String) null, 2, (DefaultConstructorMarker) null));
        } else {
            com.disney.wdpro.reservations_linking_ui.manager.d.EnumC0013d enumC0013d = cVarA.type;
            if (enumC0013d == null) {
                com.disney.wdpro.commons.utils.l lVar2 = this.glueTextUtil;
                String string3 = this.context.getString(s60.h.cb_error_common_error_message);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                strC2 = lVar2.c(string3);
            } else {
                int i3 = a.$EnumSwitchMapping$0[enumC0013d.ordinal()];
                if (i3 == 1) {
                    this.analyticsHelper.i("tools/claim/resort/error/alreadyconverted", com.disney.wdpro.reservations_linking_ui.fragment.j.class.getSimpleName(), new Map.Entry[0]);
                    com.disney.wdpro.commons.utils.l lVar3 = this.glueTextUtil;
                    String string4 = this.context.getString(s60.h.cb_error_already_claimed_error_detail_android);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    String strC3 = lVar3.c(string4);
                    String str = cVarA.assignedTo;
                    if (str != null) {
                        Intrinsics.checkNotNullExpressionValue(str, "assignedTo");
                        strC = w60.b.c(str);
                    } else {
                        strC = "";
                    }
                    strC2 = String.format(strC3, Arrays.copyOf(new Object[]{strC}, 1));
                    Intrinsics.checkNotNullExpressionValue(strC2, "format(...)");
                } else if (i3 != 2) {
                    com.disney.wdpro.commons.utils.l lVar4 = this.glueTextUtil;
                    String string5 = this.context.getString(s60.h.cb_error_service_call_error_detail);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    strC2 = lVar4.c(string5);
                } else {
                    com.disney.wdpro.commons.utils.l lVar5 = this.glueTextUtil;
                    String string6 = this.context.getString(s60.h.cb_error_validation_error_detail);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    strC2 = lVar5.c(string6);
                }
            }
            bVar.setResult(new y80.f(false, strC2));
        }
        reservationLinkingCallBack.a(bVar);
    }
}
