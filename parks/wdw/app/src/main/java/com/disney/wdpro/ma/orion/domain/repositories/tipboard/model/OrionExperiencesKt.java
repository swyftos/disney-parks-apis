package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import com.disney.wdpro.ma.orion.services.models.Experience;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.FlexEligibilityTime;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0004\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\bH\u0002\u001a\n\u0010\t\u001a\u00020\n*\u00020\u000b¨\u0006\f"}, d2 = {"isBooked", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "isAvailable", "isType", EADetailsManagerImpl.TYPE, "Lcom/disney/wdpro/ma/orion/services/models/Experience$Type;", "capitalize", "", "toDomain", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GenieFlexEligibilityTime$TimeStatus;", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/FlexEligibilityTime$TimeStatus;", "orion-domain_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionExperiences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExperiences.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiencesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,445:1\n1#2:446\n*E\n"})
public final class OrionExperiencesKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlexEligibilityTime.TimeStatus.values().length];
            try {
                iArr[FlexEligibilityTime.TimeStatus.NOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlexEligibilityTime.TimeStatus.LATER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final String capitalize(String str) {
        String strValueOf;
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = str.charAt(0);
        if (Character.isLowerCase(cCharAt)) {
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(locale, Logger.ROOT_LOGGER_NAME);
            strValueOf = CharsKt.titlecase(cCharAt, locale);
        } else {
            strValueOf = String.valueOf(cCharAt);
        }
        sb.append((Object) strValueOf);
        String strSubstring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }

    public static final boolean isAvailable(@NotNull OrionExperience orionExperience) {
        Boolean available;
        Intrinsics.checkNotNullParameter(orionExperience, "<this>");
        OrionStandbyWait standbyWait = orionExperience.getStandbyWait();
        if (standbyWait != null ? standbyWait.isAvailable() : false) {
            return true;
        }
        OrionExpeditedAccess expeditedAccess = orionExperience.getExpeditedAccess();
        if (expeditedAccess != null ? expeditedAccess.isAvailable() : false) {
            return true;
        }
        OrionFlex flexProduct = orionExperience.getFlexProduct();
        if ((flexProduct == null || (available = flexProduct.getAvailable()) == null) ? false : available.booleanValue()) {
            return true;
        }
        OrionVirtualQueue virtualQueue = orionExperience.getVirtualQueue();
        return virtualQueue != null ? virtualQueue.isAvailable() : false;
    }

    public static final boolean isBooked(@NotNull OrionExperience orionExperience) {
        Intrinsics.checkNotNullParameter(orionExperience, "<this>");
        OrionVirtualQueue virtualQueue = orionExperience.getVirtualQueue();
        if (virtualQueue != null ? virtualQueue.getPreExistingPlan() : false) {
            return true;
        }
        OrionExpeditedAccess expeditedAccess = orionExperience.getExpeditedAccess();
        return expeditedAccess != null ? expeditedAccess.getPreExistingPlan() : false;
    }

    public static final boolean isType(@NotNull OrionExperience orionExperience, @NotNull Experience.Type type) {
        Intrinsics.checkNotNullParameter(orionExperience, "<this>");
        Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
        String type2 = orionExperience.getType();
        String string = type.toString();
        Locale locale = Locale.US;
        Intrinsics.checkNotNullExpressionValue(locale, "US");
        String lowerCase = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Intrinsics.areEqual(type2, capitalize(lowerCase));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final GenieFlexEligibilityTime.TimeStatus toDomain(@NotNull FlexEligibilityTime.TimeStatus timeStatus) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(timeStatus, "<this>");
        int i = WhenMappings.$EnumSwitchMapping$0[timeStatus.ordinal()];
        if (i == 1) {
            return GenieFlexEligibilityTime.TimeStatus.NOW;
        }
        if (i == 2) {
            return GenieFlexEligibilityTime.TimeStatus.LATER;
        }
        throw new NoWhenBranchMatchedException();
    }
}
