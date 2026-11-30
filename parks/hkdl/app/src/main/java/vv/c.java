package vv;

import android.content.Context;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.commons.deeplink.g0;
import com.disney.wdpro.ma.das.cms.dynamicdata.dashboard.DasDashboardCardContent;
import com.disney.wdpro.ma.das.cms.dynamicdata.dashboard.DasDashboardCardContentRepository;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetail;
import com.disney.wdpro.ma.das.domain.model.DasEntitlementDetailGuest;
import com.disney.wdpro.ma.das.domain.model.DasRedeemPeriod;
import com.disney.wdpro.ma.das.services.format.DasDisplayDateTimeFormatter;
import com.disney.wdpro.support.dashboard.CardItem;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\n\u0018\u0000 82\u00020\u0001:\u0001\u0017B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00162\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ?\u0010$\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00130#2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0013\u0010*\u001a\u00020\u0013*\u00020\u0013H\u0002¢\u0006\u0004\b*\u0010\u001bJ)\u0010-\u001a\u0004\u0018\u00010\u00132\u0016\u0010,\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00130+\"\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b-\u0010.J5\u00102\u001a\b\u0012\u0004\u0012\u00020\u00100/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\f0/2\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u0016¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00107¨\u00069"}, d2 = {"Lvv/c;", "", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/dashboard/DasDashboardCardContentRepository;", "cardContentRepository", "Lcom/disney/wdpro/ma/das/services/format/DasDisplayDateTimeFormatter;", "displayDateTimeFormatter", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/park/analytics/f;Lcom/disney/wdpro/ma/das/cms/dynamicdata/dashboard/DasDashboardCardContentRepository;Lcom/disney/wdpro/ma/das/services/format/DasDisplayDateTimeFormatter;)V", "Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;", "entitlementDetail", "Lvv/b;", "facility", "Ll10/a;", "g", "(Lcom/disney/wdpro/ma/das/domain/model/DasEntitlementDetail;Lvv/b;)Ll10/a;", "", "headlineText", "thumbnailUrl", "", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "entitlementId", "b", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod;", "period", "", "isEntertainment", "experienceEndsBeforeParkClose", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/dashboard/DasDashboardCardContent;", UXProxyConstants.FlowControl.CONTENT_KEY, "Lkotlin/Pair;", "f", "(Lcom/disney/wdpro/ma/das/domain/model/DasRedeemPeriod;ZZLcom/disney/wdpro/ma/das/cms/dynamicdata/dashboard/DasDashboardCardContent;)Lkotlin/Pair;", "Ljava/time/LocalDateTime;", "localDateTime", "d", "(Ljava/time/LocalDateTime;)Ljava/lang/String;", "h", "", "lines", "c", "([Ljava/lang/String;)Ljava/lang/String;", "", "entitlementDetails", "facilities", "e", "(Ljava/util/List;Ljava/util/Map;)Ljava/util/List;", "Landroid/content/Context;", "Lcom/disney/wdpro/park/analytics/f;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/dashboard/DasDashboardCardContentRepository;", "Lcom/disney/wdpro/ma/das/services/format/DasDisplayDateTimeFormatter;", "Companion", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasEntitlementDetailToDashboardCardMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasEntitlementDetailToDashboardCardMapper.kt\ncom/disney/wdpro/hkdl/dashboard/das/DasEntitlementDetailToDashboardCardMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,213:1\n1586#2:214\n1661#2,3:215\n296#2,2:218\n1#3:220\n4273#4:221\n4375#4,2:222\n*S KotlinDebug\n*F\n+ 1 DasEntitlementDetailToDashboardCardMapper.kt\ncom/disney/wdpro/hkdl/dashboard/das/DasEntitlementDetailToDashboardCardMapper\n*L\n69#1:214\n69#1:215,3\n94#1:218,2\n206#1:221\n206#1:222,2\n*E\n"})
public final class c {
    private final com.disney.wdpro.park.analytics.f analyticsUtil;
    private final DasDashboardCardContentRepository cardContentRepository;
    private final Context context;
    private final DasDisplayDateTimeFormatter displayDateTimeFormatter;

    @Inject
    public c(Context context, com.disney.wdpro.park.analytics.f fVar, DasDashboardCardContentRepository dasDashboardCardContentRepository, DasDisplayDateTimeFormatter dasDisplayDateTimeFormatter) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        Intrinsics.checkNotNullParameter(dasDashboardCardContentRepository, "cardContentRepository");
        Intrinsics.checkNotNullParameter(dasDisplayDateTimeFormatter, "displayDateTimeFormatter");
        this.context = context;
        this.analyticsUtil = fVar;
        this.cardContentRepository = dasDashboardCardContentRepository;
        this.displayDateTimeFormatter = dasDisplayDateTimeFormatter;
    }

    private final Map<String, String> a(String headlineText, String thumbnailUrl) {
        return com.disney.wdpro.park.analytics.f.k(this.analyticsUtil, "", headlineText, thumbnailUrl, CardItem.Module.DAS_BOOKING, "Content", (String) null, (String) null, "DASBooking:DASBooking:All", 96, (Object) null);
    }

    private final String b(String entitlementId) {
        String string = g0.a(this.context, "magicaccess/detail").buildUpon().appendQueryParameter("bookingId", entitlementId).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String c(String... lines) {
        ArrayList arrayList = new ArrayList();
        for (String str : lines) {
            if (str != null && !StringsKt.isBlank(str)) {
                arrayList.add(str);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (StringsKt.isBlank(strJoinToString$default)) {
            return null;
        }
        return strJoinToString$default;
    }

    private final String d(LocalDateTime localDateTime) {
        return this.displayDateTimeFormatter.formatTime(localDateTime);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Pair<String, String> f(DasRedeemPeriod period, boolean isEntertainment, boolean experienceEndsBeforeParkClose, DasDashboardCardContent content) throws NoWhenBranchMatchedException {
        String returnTimeLabel = content.getReturnTimeLabel();
        if (StringsKt.isBlank(returnTimeLabel)) {
            returnTimeLabel = null;
        }
        String strH = h(content.getReturnBetweenLabel());
        if (StringsKt.isBlank(strH)) {
            strH = null;
        }
        DasRedeemPeriod.Redeem.After redeem = period.getRedeem();
        if (redeem instanceof DasRedeemPeriod.Redeem.After) {
            return TuplesKt.to(returnTimeLabel, d(redeem.getFrom()));
        }
        if (!(redeem instanceof DasRedeemPeriod.Redeem.Between)) {
            if (Intrinsics.areEqual(redeem, DasRedeemPeriod.Redeem.AllDay.INSTANCE)) {
                return TuplesKt.to((Object) null, (Object) null);
            }
            throw new NoWhenBranchMatchedException();
        }
        DasRedeemPeriod.Redeem.Between between = (DasRedeemPeriod.Redeem.Between) redeem;
        return (isEntertainment || experienceEndsBeforeParkClose) ? TuplesKt.to(strH, d(between.getFrom()) + " - " + d(between.getTo())) : TuplesKt.to(returnTimeLabel, d(between.getFrom()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final l10.a g(DasEntitlementDetail entitlementDetail, DasCardFacility facility) throws NoWhenBranchMatchedException {
        Object next;
        String displayedText;
        DasDashboardCardContent cardContent = this.cardContentRepository.getCardContent();
        Pair<String, String> pairF = f(entitlementDetail.getRedeemPeriod(), facility.getIsEntertainment(), entitlementDetail.getExperienceEndsBeforeParkClose(), cardContent);
        String str = (String) pairF.component1();
        String str2 = (String) pairF.component2();
        Iterator it = entitlementDetail.getGuests().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DasEntitlementDetailGuest) next).isGWD(), Boolean.TRUE));
        DasEntitlementDetailGuest dasEntitlementDetailGuest = (DasEntitlementDetailGuest) next;
        if (dasEntitlementDetailGuest == null || (displayedText = dasEntitlementDetailGuest.getDisplayedText()) == null) {
            DasEntitlementDetailGuest dasEntitlementDetailGuest2 = (DasEntitlementDetailGuest) CollectionsKt.firstOrNull(entitlementDetail.getGuests());
            displayedText = dasEntitlementDetailGuest2 != null ? dasEntitlementDetailGuest2.getDisplayedText() : null;
        }
        String registeredGuestQualifier = cardContent.getRegisteredGuestQualifier();
        if (dasEntitlementDetailGuest == null || StringsKt.isBlank(registeredGuestQualifier)) {
            registeredGuestQualifier = null;
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{displayedText, registeredGuestQualifier}), " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        if (StringsKt.isBlank(strJoinToString$default)) {
            strJoinToString$default = null;
        }
        return new DASCardDataModelImpl(cardContent.getBadgeIcon(), cardContent.getExperienceTypeLabel(), cardContent.getExperienceTypeLabel(), facility.getName(), facility.getName(), facility.getImageUrl(), facility.getImageUrl() != null ? w40.e.IMAGE_URL : null, str, str, str2, str2, strJoinToString$default, strJoinToString$default, c(cardContent.getExperienceTypeLabel(), facility.getName(), str, str2, strJoinToString$default), b(entitlementDetail.getEntitlementId()), entitlementDetail.getEntitlementId(), Boolean.FALSE, a(facility.getName(), facility.getImageUrl()), "DASBooking:DASBooking:All");
    }

    private final String h(String str) {
        int iIndexOf$default = StringsKt.indexOf$default(str, '{', 0, false, 6, (Object) null);
        if (iIndexOf$default < 0) {
            return str;
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return StringsKt.trimEnd(StringsKt.trim(strSubstring).toString(), new char[]{':'});
    }

    public final List<l10.a> e(List<DasEntitlementDetail> entitlementDetails, Map<String, DasCardFacility> facilities) {
        Intrinsics.checkNotNullParameter(entitlementDetails, "entitlementDetails");
        Intrinsics.checkNotNullParameter(facilities, "facilities");
        List<DasEntitlementDetail> list = entitlementDetails;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (DasEntitlementDetail dasEntitlementDetail : list) {
            DasCardFacility dasCardFacilityA = facilities.get(dasEntitlementDetail.getFacilityId());
            if (dasCardFacilityA == null) {
                dasCardFacilityA = DasCardFacility.INSTANCE.a();
            }
            arrayList.add(g(dasEntitlementDetail, dasCardFacilityA));
        }
        return arrayList;
    }
}
