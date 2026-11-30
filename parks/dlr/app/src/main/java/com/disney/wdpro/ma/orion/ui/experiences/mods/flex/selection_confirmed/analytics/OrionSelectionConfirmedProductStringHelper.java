package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.analytics;

import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005J\u0014\u0010\f\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/analytics/OrionSelectionConfirmedProductStringHelper;", "", "<init>", "()V", "getConfirmationScreenLoadProductString", "", MooPath.PATH_GUESTS, "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "orionFacilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "reservationTime", "getConfirmationScreenLoadEvent", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionSelectionConfirmedProductStringHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectionConfirmedProductStringHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/analytics/OrionSelectionConfirmedProductStringHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1761#2,3:42\n*S KotlinDebug\n*F\n+ 1 OrionSelectionConfirmedProductStringHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/selection_confirmed/analytics/OrionSelectionConfirmedProductStringHelper\n*L\n36#1:42,3\n*E\n"})
public final class OrionSelectionConfirmedProductStringHelper {
    public static final int $stable = 0;

    @Inject
    public OrionSelectionConfirmedProductStringHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getConfirmationScreenLoadEvent$lambda$0(Set set, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        Set set2 = set;
        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                if (((OrionGuestModel) it.next()).isAccountHolder()) {
                    builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
                    break;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getConfirmationScreenLoadProductString$lambda$0(MAAnalyticsEventString mAAnalyticsEventString, String str, String str2, Set set, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar(str);
        builder.addConversionVar("eVar101=:" + str2);
        builder.addConversionVar("eVar104=" + set.size());
        return Unit.INSTANCE;
    }

    @NotNull
    public final MAAnalyticsEventString getConfirmationScreenLoadEvent(@NotNull final Set<OrionGuestModel> guests) {
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        return MAAnalyticsEventString.Companion.create(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.analytics.a
            public final Object invoke(Object obj) {
                return OrionSelectionConfirmedProductStringHelper.getConfirmationScreenLoadEvent$lambda$0(guests, (MAAnalyticsEventString.Builder) obj);
            }
        });
    }

    @NotNull
    public final String getConfirmationScreenLoadProductString(@NotNull final Set<OrionGuestModel> guests, @NotNull OrionFacilityInfo orionFacilityInfo, @NotNull final String reservationTime) {
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Intrinsics.checkNotNullParameter(reservationTime, "reservationTime");
        final String eVar36 = OrionCommonAnalyticsKt.getEVar36(orionFacilityInfo);
        final MAAnalyticsEventString confirmationScreenLoadEvent = getConfirmationScreenLoadEvent(guests);
        return MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", orionFacilityInfo.getId(), guests.size(), (String) null, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.selection_confirmed.analytics.b
            public final Object invoke(Object obj) {
                return OrionSelectionConfirmedProductStringHelper.getConfirmationScreenLoadProductString$lambda$0(confirmationScreenLoadEvent, eVar36, reservationTime, guests, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
    }
}
