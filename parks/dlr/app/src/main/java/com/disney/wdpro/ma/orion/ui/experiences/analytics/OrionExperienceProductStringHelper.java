package com.disney.wdpro.ma.orion.ui.experiences.analytics;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningMobileOrder;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningNextAvailableTime;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningReservation;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningWalkUp;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExpeditedAccess;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 42\u00020\u0001:\u00014B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0005J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0005J\u0018\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J)\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00152\u0016\u0010\u0016\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00110\u0017\"\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u001a2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u001bJ!\u0010\u001c\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u001a2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010\u001bJ!\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u001a2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010\u001bJ!\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u001a2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0002\u0010\u001bJ,\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u0006\u0010 \u001a\u00020!2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0005J\u0010\u0010#\u001a\u0004\u0018\u00010\u00112\u0006\u0010 \u001a\u00020!J \u0010$\u001a\u0004\u0018\u00010\u00052\u0006\u0010%\u001a\u00020&2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010'\u001a\u0004\u0018\u00010\u00112\u0006\u0010%\u001a\u00020&J \u0010(\u001a\u0004\u0018\u00010\u00052\u0006\u0010)\u001a\u00020*2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ3\u0010+\u001a\u0004\u0018\u00010\u00052\u0006\u0010,\u001a\u00020-2\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010/J\u001e\u00100\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u0002012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u00102\u001a\u0004\u0018\u00010\u00112\u0006\u0010,\u001a\u00020-J\u0010\u00103\u001a\u0004\u0018\u00010\u00112\u0006\u0010)\u001a\u00020*¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper;", "", "<init>", "()V", "getAvailableExperienceProductString", "", "experience", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "partySize", "", "getGeniePlusBannerProductString", "isEntitlement", "", "price", "getBannerEventString", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "getEVar36", "isPreferredExperience", "getUniqueAnalyticEventStringKeys", "", "analyticEventStrings", "", "([Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;)Ljava/util/Set;", "getAvailableDiningProductString", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperience;", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperience;Ljava/lang/Integer;)Ljava/lang/String;", "getWalkUpProductString", "getMobileOrderProductString", "getDineInProductString", "getStandByProductString", "standByWait", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;", "oneSourceId", "getStandByEvents", "getVirtualQueueProductString", "vq", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;", "getVirtualQueueEvents", "getExpeditedAccessProductString", "ea", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess;", "getFlexProductString", "flex", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "productCode", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "getAvailableModifyExperienceProductString", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;", "getFlexEvents", "getExpeditedAccessEvents", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionExperienceProductStringHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExperienceProductStringHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,465:1\n1#2:466\n1374#3:467\n1460#3,5:468\n*S KotlinDebug\n*F\n+ 1 OrionExperienceProductStringHelper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceProductStringHelper\n*L\n105#1:467\n105#1:468,5\n*E\n"})
public final class OrionExperienceProductStringHelper {
    public static final int $stable = 0;

    @NotNull
    private static final String PRODUCT_CATEGORY_DINE_IN = "dine";

    @NotNull
    private static final String PRODUCT_CATEGORY_EXPEDITED_ACCESS = "EA";

    @NotNull
    public static final String PRODUCT_CATEGORY_GENIE_PLUS = "gplus";

    @NotNull
    private static final String PRODUCT_CATEGORY_MOBILE_ORDER = "pre";

    @NotNull
    private static final String PRODUCT_CATEGORY_STANDBY = "SB";

    @NotNull
    private static final String PRODUCT_CATEGORY_VIRTUAL_QUEUE = "VQ";

    @Inject
    public OrionExperienceProductStringHelper() {
    }

    public static /* synthetic */ MAAnalyticsEventString getBannerEventString$default(OrionExperienceProductStringHelper orionExperienceProductStringHelper, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return orionExperienceProductStringHelper.getBannerEventString(z, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getBannerEventString$lambda$0(boolean z, String str, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (z) {
            builder.addEvent("event209", "1");
        }
        if (str.length() > 0) {
            builder.addEvent("event276", OrionCommonAnalyticsKt.toAnalyticsPriceFormat(str));
        }
        return Unit.INSTANCE;
    }

    private final String getDineInProductString(OrionDiningExperience experience, final Integer partySize) {
        OrionDiningReservation dine = experience.getDine();
        if (dine == null || !dine.getAvailable()) {
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String displayNextAvailableTime = dine.getDisplayNextAvailableTime();
        if (displayNextAvailableTime != null) {
            objectRef.element = ":" + displayNextAvailableTime;
        }
        return MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, PRODUCT_CATEGORY_DINE_IN, experience.getId(), 1, (String) null, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.analytics.d
            public final Object invoke(Object obj) {
                return OrionExperienceProductStringHelper.getDineInProductString$lambda$0$1(objectRef, partySize, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getDineInProductString$lambda$0$1(Ref.ObjectRef objectRef, Integer num, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        String str = (String) objectRef.element;
        if (str != null) {
            builder.addConversionVar("eVar101=" + str);
        }
        if (num != null) {
            builder.addConversionVar("eVar104=" + num);
        }
        return Unit.INSTANCE;
    }

    private final String getEVar36(OrionExperience experience, boolean isPreferredExperience) {
        return "eVar36=" + (isPreferredExperience ? "custom" : OrionDeepLinkConstants.PAM_DEFAULT) + ":" + experience.getType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getExpeditedAccessEvents$lambda$0(OrionExpeditedAccess orionExpeditedAccess, MAAnalyticsEventString.Builder builder) {
        String strRemovePrefix;
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent("event209", "1");
        if (orionExpeditedAccess.getPreExistingPlan()) {
            builder.addEvent("event227", "1");
        } else {
            String price = orionExpeditedAccess.getPrice();
            String str = String.format("%.02f", Arrays.copyOf(new Object[]{(price == null || (strRemovePrefix = StringsKt.removePrefix(price, "$")) == null) ? null : Float.valueOf(Float.parseFloat(strRemovePrefix))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            builder.addEvent("event276", str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getExpeditedAccessProductString$lambda$0(MAAnalyticsEventString mAAnalyticsEventString, String str, OrionExpeditedAccess orionExpeditedAccess, int i, MAAnalyticsProductString.Builder builder) {
        String str2;
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString != null && mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        builder.addConversionVar(str);
        if (orionExpeditedAccess.getStatusInfo().getStatus().equals("AVAILABLE_ROPE_DROPPED")) {
            builder.addConversionVar("eVar101=ND");
        } else {
            LocalTime availableTime = orionExpeditedAccess.getAvailableTime();
            if (availableTime == null || (str2 = availableTime.format(DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT))) == null) {
                str2 = "";
            }
            builder.addConversionVar("eVar101=:" + str2);
        }
        builder.addConversionVar("eVar104=" + i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFlexEvents$lambda$0(OrionFlex orionFlex, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent("event209", "1");
        if (!Intrinsics.areEqual(orionFlex.getPreexistingPlan(), Boolean.FALSE)) {
            builder.addEvent("event227", "1");
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ String getFlexProductString$default(OrionExperienceProductStringHelper orionExperienceProductStringHelper, OrionFlex orionFlex, OrionFacilityInfo orionFacilityInfo, Integer num, String str, int i, Object obj) {
        if ((i & 8) != 0) {
            str = null;
        }
        return orionExperienceProductStringHelper.getFlexProductString(orionFlex, orionFacilityInfo, num, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFlexProductString$lambda$0(MAAnalyticsEventString mAAnalyticsEventString, String str, OrionFlex orionFlex, LocalTime localTime, Integer num, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString != null && mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        builder.addConversionVar(str);
        String displayNextAvailableTime = orionFlex.getDisplayNextAvailableTime();
        if (displayNextAvailableTime != null && displayNextAvailableTime.length() != 0) {
            if (orionFlex.getStatusInfo().getStatus().equals("AVAILABLE_ROPE_DROPPED")) {
                builder.addConversionVar("eVar101=ND");
            } else {
                String str2 = localTime.format(DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT));
                if (str2 == null) {
                    str2 = "";
                }
                builder.addConversionVar("eVar101=:" + str2);
            }
        }
        builder.addConversionVar("eVar104=" + num);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ String getGeniePlusBannerProductString$default(OrionExperienceProductStringHelper orionExperienceProductStringHelper, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        return orionExperienceProductStringHelper.getGeniePlusBannerProductString(z, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getGeniePlusBannerProductString$lambda$0(MAAnalyticsEventString mAAnalyticsEventString, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        return Unit.INSTANCE;
    }

    private final String getMobileOrderProductString(OrionDiningExperience experience, final Integer partySize) {
        OrionDiningMobileOrder mobileOrder = experience.getMobileOrder();
        if (mobileOrder == null || !mobileOrder.getAvailable()) {
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        OrionDiningNextAvailableTime nextAvailableTime = mobileOrder.getNextAvailableTime();
        if (nextAvailableTime != null) {
            objectRef.element = ":" + nextAvailableTime.getDisplayEndTime();
        }
        return MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, PRODUCT_CATEGORY_MOBILE_ORDER, experience.getId(), 1, (String) null, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.analytics.c
            public final Object invoke(Object obj) {
                return OrionExperienceProductStringHelper.getMobileOrderProductString$lambda$0$1(objectRef, partySize, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getMobileOrderProductString$lambda$0$1(Ref.ObjectRef objectRef, Integer num, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        String str = (String) objectRef.element;
        if (str != null) {
            builder.addConversionVar("eVar101=" + str);
        }
        if (num != null) {
            builder.addConversionVar("eVar104=" + num);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getStandByEvents$lambda$0(MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent("event209", "1");
        return Unit.INSTANCE;
    }

    public static /* synthetic */ String getStandByProductString$default(OrionExperienceProductStringHelper orionExperienceProductStringHelper, OrionStandbyWait orionStandbyWait, OrionFacilityInfo orionFacilityInfo, int i, String str, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            str = null;
        }
        return orionExperienceProductStringHelper.getStandByProductString(orionStandbyWait, orionFacilityInfo, i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getStandByProductString$lambda$0(MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent("event209", "1");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getStandByProductString$lambda$1(MAAnalyticsEventString mAAnalyticsEventString, OrionStandbyWait orionStandbyWait, OrionFacilityInfo orionFacilityInfo, int i, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        String waitTime = orionStandbyWait.getWaitTime();
        if (waitTime != null) {
            builder.addConversionVar("eVar101=" + ("Estimated Wait: " + waitTime + ":"));
        }
        builder.addConversionVar(OrionCommonAnalyticsKt.getEVar36(orionFacilityInfo));
        builder.addConversionVar("eVar104=" + i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getVirtualQueueEvents$lambda$0(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        if (booleanRef.element) {
            builder.addEvent("event209", "1");
        }
        if (booleanRef2.element) {
            builder.addEvent("event227", "1");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getVirtualQueueProductString$lambda$0(MAAnalyticsEventString mAAnalyticsEventString, String str, String str2, int i, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        if (mAAnalyticsEventString != null && mAAnalyticsEventString.toString().length() > 0) {
            builder.addEvents(mAAnalyticsEventString);
        }
        builder.addConversionVar(str);
        builder.addConversionVar("eVar101=" + str2);
        if (i != 0) {
            builder.addConversionVar("eVar104=" + i);
        }
        return Unit.INSTANCE;
    }

    private final String getWalkUpProductString(OrionDiningExperience experience, final Integer partySize) {
        OrionDiningWalkUp walkUp = experience.getWalkUp();
        if (walkUp == null || !walkUp.getAvailable()) {
            return null;
        }
        final String str = "Estimated Wait: " + walkUp.getWaitTime() + ":";
        return MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, PRODUCT_CATEGORY_DINE_IN, experience.getId(), 1, (String) null, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.analytics.k
            public final Object invoke(Object obj) {
                return OrionExperienceProductStringHelper.getWalkUpProductString$lambda$0$0(str, partySize, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getWalkUpProductString$lambda$0$0(String str, Integer num, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addConversionVar("eVar101=" + str);
        if (num != null) {
            builder.addConversionVar("eVar104=" + num);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final String getAvailableDiningProductString(@NotNull OrionDiningExperience experience, @Nullable Integer partySize) {
        Intrinsics.checkNotNullParameter(experience, "experience");
        ArrayList arrayList = new ArrayList();
        String walkUpProductString = getWalkUpProductString(experience, partySize);
        if (walkUpProductString != null) {
            arrayList.add(walkUpProductString);
        }
        String mobileOrderProductString = getMobileOrderProductString(experience, partySize);
        if (mobileOrderProductString != null) {
            arrayList.add(mobileOrderProductString);
        }
        String dineInProductString = getDineInProductString(experience, partySize);
        if (dineInProductString != null) {
            arrayList.add(dineInProductString);
        }
        return CollectionsKt.joinToString$default(arrayList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
    }

    @NotNull
    public final String getAvailableExperienceProductString(@NotNull OrionExperience experience, @NotNull OrionFacilityInfo facilityInfo, int partySize) {
        OrionExperienceProductStringHelper orionExperienceProductStringHelper;
        OrionFacilityInfo orionFacilityInfo;
        int i;
        String flexProductString$default;
        String expeditedAccessProductString;
        String virtualQueueProductString;
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        ArrayList arrayList = new ArrayList();
        OrionStandbyWait standbyWait = experience.getStandbyWait();
        if (standbyWait != null) {
            orionExperienceProductStringHelper = this;
            orionFacilityInfo = facilityInfo;
            i = partySize;
            String standByProductString$default = getStandByProductString$default(orionExperienceProductStringHelper, standbyWait, orionFacilityInfo, i, null, 8, null);
            if (standByProductString$default != null) {
                arrayList.add(standByProductString$default);
            }
        } else {
            orionExperienceProductStringHelper = this;
            orionFacilityInfo = facilityInfo;
            i = partySize;
        }
        OrionVirtualQueue virtualQueue = experience.getVirtualQueue();
        if (virtualQueue != null && (virtualQueueProductString = orionExperienceProductStringHelper.getVirtualQueueProductString(virtualQueue, orionFacilityInfo, i)) != null) {
            arrayList.add(virtualQueueProductString);
        }
        OrionExpeditedAccess expeditedAccess = experience.getExpeditedAccess();
        if (expeditedAccess != null && (expeditedAccessProductString = orionExperienceProductStringHelper.getExpeditedAccessProductString(expeditedAccess, orionFacilityInfo, i)) != null) {
            arrayList.add(expeditedAccessProductString);
        }
        OrionFlex flexProduct = experience.getFlexProduct();
        if (flexProduct != null && (flexProductString$default = getFlexProductString$default(orionExperienceProductStringHelper, flexProduct, orionFacilityInfo, Integer.valueOf(i), null, 8, null)) != null) {
            arrayList.add(flexProductString$default);
        }
        return CollectionsKt.joinToString$default(arrayList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
    }

    @NotNull
    public final String getAvailableModifyExperienceProductString(@NotNull OrionModificationExperience experience, @NotNull OrionFacilityInfo facilityInfo, int partySize) {
        OrionExperienceProductStringHelper orionExperienceProductStringHelper;
        OrionFacilityInfo orionFacilityInfo;
        int i;
        String flexProductString$default;
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        ArrayList arrayList = new ArrayList();
        OrionStandbyWait standbyWait = experience.getStandbyWait();
        if (standbyWait != null) {
            orionExperienceProductStringHelper = this;
            orionFacilityInfo = facilityInfo;
            i = partySize;
            String standByProductString$default = getStandByProductString$default(orionExperienceProductStringHelper, standbyWait, orionFacilityInfo, i, null, 8, null);
            if (standByProductString$default != null) {
                arrayList.add(standByProductString$default);
            }
        } else {
            orionExperienceProductStringHelper = this;
            orionFacilityInfo = facilityInfo;
            i = partySize;
        }
        OrionFlex flexProduct = experience.getFlexProduct();
        if (flexProduct != null && (flexProductString$default = getFlexProductString$default(orionExperienceProductStringHelper, flexProduct, orionFacilityInfo, Integer.valueOf(i), null, 8, null)) != null) {
            arrayList.add(flexProductString$default);
        }
        return CollectionsKt.joinToString$default(arrayList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
    }

    @NotNull
    public final MAAnalyticsEventString getBannerEventString(final boolean isEntitlement, @NotNull final String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        return MAAnalyticsEventString.Companion.create(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.analytics.l
            public final Object invoke(Object obj) {
                return OrionExperienceProductStringHelper.getBannerEventString$lambda$0(isEntitlement, price, (MAAnalyticsEventString.Builder) obj);
            }
        });
    }

    @Nullable
    public final MAAnalyticsEventString getExpeditedAccessEvents(@NotNull final OrionExpeditedAccess ea) {
        Intrinsics.checkNotNullParameter(ea, "ea");
        String productId = ea.getProductId();
        LocalTime availableTime = ea.getAvailableTime();
        if (!ea.isAvailable() || productId == null || availableTime == null) {
            return null;
        }
        return MAAnalyticsEventString.Companion.create(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.analytics.f
            public final Object invoke(Object obj) {
                return OrionExperienceProductStringHelper.getExpeditedAccessEvents$lambda$0(ea, (MAAnalyticsEventString.Builder) obj);
            }
        });
    }

    @Nullable
    public final String getExpeditedAccessProductString(@NotNull final OrionExpeditedAccess ea, @NotNull OrionFacilityInfo facilityInfo, final int partySize) {
        Intrinsics.checkNotNullParameter(ea, "ea");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        String productId = ea.getProductId();
        LocalTime availableTime = ea.getAvailableTime();
        final String eVar36 = OrionCommonAnalyticsKt.getEVar36(facilityInfo);
        if (!ea.isAvailable() || productId == null || availableTime == null) {
            return null;
        }
        final MAAnalyticsEventString expeditedAccessEvents = getExpeditedAccessEvents(ea);
        String price = ea.getPrice();
        if (price == null) {
            price = "0";
        }
        String str = String.format("%.02f", Arrays.copyOf(new Object[]{Float.valueOf(Float.parseFloat(StringsKt.replace$default(StringsKt.removePrefix(price, "$"), ",", "", false, 4, (Object) null)))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return MAAnalyticsProductString.Companion.createProductString("EA", productId, partySize, str, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.analytics.g
            public final Object invoke(Object obj) {
                return OrionExperienceProductStringHelper.getExpeditedAccessProductString$lambda$0(expeditedAccessEvents, eVar36, ea, partySize, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString();
    }

    @Nullable
    public final MAAnalyticsEventString getFlexEvents(@NotNull final OrionFlex flex) {
        Intrinsics.checkNotNullParameter(flex, "flex");
        LocalTime nextAvailableTime = flex.getNextAvailableTime();
        if (Intrinsics.areEqual(flex.getAvailable(), Boolean.FALSE) || nextAvailableTime == null) {
            return null;
        }
        return MAAnalyticsEventString.Companion.create(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.analytics.e
            public final Object invoke(Object obj) {
                return OrionExperienceProductStringHelper.getFlexEvents$lambda$0(flex, (MAAnalyticsEventString.Builder) obj);
            }
        });
    }

    @Nullable
    public final String getFlexProductString(@NotNull final OrionFlex flex, @NotNull OrionFacilityInfo facilityInfo, @Nullable final Integer partySize, @Nullable String productCode) {
        Intrinsics.checkNotNullParameter(flex, "flex");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        final LocalTime nextAvailableTime = flex.getNextAvailableTime();
        final String eVar36 = OrionCommonAnalyticsKt.getEVar36(facilityInfo);
        if (!Intrinsics.areEqual(flex.getAvailable(), Boolean.TRUE) || nextAvailableTime == null) {
            return null;
        }
        final MAAnalyticsEventString flexEvents = getFlexEvents(flex);
        return MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", productCode == null ? facilityInfo.getId() : productCode, partySize != null ? partySize.intValue() : 0, (String) null, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.analytics.h
            public final Object invoke(Object obj) {
                return OrionExperienceProductStringHelper.getFlexProductString$lambda$0(flexEvents, eVar36, flex, nextAvailableTime, partySize, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
    }

    @NotNull
    public final String getGeniePlusBannerProductString(boolean isEntitlement, @NotNull String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        final MAAnalyticsEventString bannerEventString = getBannerEventString(isEntitlement, price);
        return MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", isEntitlement ? OrionCommonAnalyticsConstants.VALUE_ENTITLEMENT_PURCHASE_PRODUCT_CODE : OrionCommonAnalyticsConstants.VALUE_RESERVE_PRODUCT_CODE, 0, (String) null, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.analytics.m
            public final Object invoke(Object obj) {
                return OrionExperienceProductStringHelper.getGeniePlusBannerProductString$lambda$0(bannerEventString, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
    }

    @Nullable
    public final MAAnalyticsEventString getStandByEvents(@NotNull OrionStandbyWait standByWait) {
        Intrinsics.checkNotNullParameter(standByWait, "standByWait");
        if (standByWait.isAvailable()) {
            return MAAnalyticsEventString.Companion.create(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.analytics.n
                public final Object invoke(Object obj) {
                    return OrionExperienceProductStringHelper.getStandByEvents$lambda$0((MAAnalyticsEventString.Builder) obj);
                }
            });
        }
        return null;
    }

    @Nullable
    public final String getStandByProductString(@NotNull final OrionStandbyWait standByWait, @NotNull final OrionFacilityInfo facilityInfo, final int partySize, @Nullable String oneSourceId) {
        Intrinsics.checkNotNullParameter(standByWait, "standByWait");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        if (!standByWait.isAvailable()) {
            return null;
        }
        final MAAnalyticsEventString mAAnalyticsEventStringCreate = MAAnalyticsEventString.Companion.create(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.analytics.i
            public final Object invoke(Object obj) {
                return OrionExperienceProductStringHelper.getStandByProductString$lambda$0((MAAnalyticsEventString.Builder) obj);
            }
        });
        MAAnalyticsProductString.Companion companion = MAAnalyticsProductString.Companion;
        if (oneSourceId == null) {
            oneSourceId = facilityInfo.getId();
        }
        return MAAnalyticsProductString.Companion.createProductString$default(companion, PRODUCT_CATEGORY_STANDBY, oneSourceId, partySize, (String) null, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.analytics.j
            public final Object invoke(Object obj) {
                return OrionExperienceProductStringHelper.getStandByProductString$lambda$1(mAAnalyticsEventStringCreate, standByWait, facilityInfo, partySize, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
    }

    @NotNull
    public final Set<String> getUniqueAnalyticEventStringKeys(@NotNull MAAnalyticsEventString... analyticEventStrings) {
        Intrinsics.checkNotNullParameter(analyticEventStrings, "analyticEventStrings");
        List listFilterNotNull = ArraysKt.filterNotNull(analyticEventStrings);
        ArrayList arrayList = new ArrayList();
        Iterator it = listFilterNotNull.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((MAAnalyticsEventString) it.next()).getEvents().keySet());
        }
        return CollectionsKt.toSet(arrayList);
    }

    @Nullable
    public final MAAnalyticsEventString getVirtualQueueEvents(@NotNull OrionVirtualQueue vq) {
        Intrinsics.checkNotNullParameter(vq, "vq");
        if (!vq.isAvailable()) {
            return null;
        }
        LocalTime availableTime = vq.getAvailableTime();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        if (availableTime == null) {
            if (vq.getPreExistingPlan()) {
                booleanRef.element = true;
            } else {
                booleanRef2.element = true;
            }
        }
        return MAAnalyticsEventString.Companion.create(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.analytics.b
            public final Object invoke(Object obj) {
                return OrionExperienceProductStringHelper.getVirtualQueueEvents$lambda$0(booleanRef2, booleanRef, (MAAnalyticsEventString.Builder) obj);
            }
        });
    }

    @Nullable
    public final String getVirtualQueueProductString(@NotNull OrionVirtualQueue vq, @NotNull OrionFacilityInfo facilityInfo, final int partySize) {
        final String str;
        Intrinsics.checkNotNullParameter(vq, "vq");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        if (!vq.isAvailable()) {
            return null;
        }
        LocalTime availableTime = vq.getAvailableTime();
        final String eVar36 = OrionCommonAnalyticsKt.getEVar36(facilityInfo);
        if (availableTime != null) {
            str = ":" + availableTime.format(DateTimeFormatterPatterns.INSTANCE.getHourMinsAMPMPattern());
        } else if (vq.getWaitTime() != null) {
            str = "Estimated Wait: " + vq.getWaitTime() + ":";
        } else {
            str = "";
        }
        final MAAnalyticsEventString virtualQueueEvents = getVirtualQueueEvents(vq);
        return MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, PRODUCT_CATEGORY_VIRTUAL_QUEUE, facilityInfo.getId(), partySize, (String) null, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.experiences.analytics.a
            public final Object invoke(Object obj) {
                return OrionExperienceProductStringHelper.getVirtualQueueProductString$lambda$0(virtualQueueEvents, eVar36, str, partySize, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
    }
}
