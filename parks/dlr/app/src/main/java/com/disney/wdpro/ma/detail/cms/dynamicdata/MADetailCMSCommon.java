package com.disney.wdpro.ma.detail.cms.dynamicdata;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0003\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010$\u001a\u0004\u0018\u00010%\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b-\u0010.J\b\u0010Y\u001a\u00020ZH\u0016J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001c0\u001bHÆ\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u001eHÆ\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010%HÆ\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÜ\u0003\u0010\u0081\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001c0\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0017\u0010\u0082\u0001\u001a\u00030\u0083\u00012\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u0001HÖ\u0003J\u000b\u0010\u0086\u0001\u001a\u00030\u0087\u0001HÖ\u0001J\n\u0010\u0088\u0001\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u00100R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u00100R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u00100R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u00100R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u00100R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u00100R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u00100R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u00100R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u00100R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u00100R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u00100R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u00100R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u00100R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b>\u00100R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u00100R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u00100R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u00100R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u00100R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u00100R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u00100R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bE\u00100R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bF\u00100R\u001d\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u001c0\u001b¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\bI\u0010JR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bK\u00100R\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bL\u00100R\u0013\u0010!\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bM\u00100R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u00100R\u0013\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bO\u00100R\u0013\u0010$\u001a\u0004\u0018\u00010%¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u0013\u0010&\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u00100R\u0013\u0010'\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u00100R\u0013\u0010(\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u00100R\u0013\u0010)\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u00100R\u0013\u0010*\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u00100R\u0013\u0010+\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bW\u00100R\u0013\u0010,\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bX\u00100¨\u0006\u0089\u0001"}, d2 = {"Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSCommon;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "whatsThisHeading", "", "whatsThisHeadingAccessibility", "whatsThisSingleExperienceDescription", "whatsThisSingleExperienceDescriptionAccessibility", "whatsThisMultipleExperienceDescription", "whatsThisMultipleExperienceDescriptionAccessibility", "updateExperienceHeading", "updateExperienceHeadingAccessibility", "updateSingleExperienceDescription", "updateSingleExperienceDescriptionAccessibility", "updateMultipleExperienceDescription", "updateMultipleExperienceDescriptionAccessibility", "offerTimeLabel", "offerTimeShowTimeLabel", "showTimeLabel", "nextShowtimeLabel", "showtimesLabel", "extendedShowtimesLabel", "extendedHoursLabel", "earlyEntryLabel", "extendedEveningLabel", "specialTicketedEventLabel", "unknownResortGuest", "links", "", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSLink;", "errorBanners", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSErrorBanners;", "currentUserSuffix", "guestPass", "idEnding", "itemPositionInList", "operationalDateToday", "loader", "Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSLoader;", "timeSeparatorTo", "timeSeparatorAt", "cancelPartyHeader", "cancelPartyContinueButton", "mapAccessibility", "registeredGuestTitle", "findOutWhereYouCanGo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSErrorBanners;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSLoader;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getWhatsThisHeading", "()Ljava/lang/String;", "getWhatsThisHeadingAccessibility", "getWhatsThisSingleExperienceDescription", "getWhatsThisSingleExperienceDescriptionAccessibility", "getWhatsThisMultipleExperienceDescription", "getWhatsThisMultipleExperienceDescriptionAccessibility", "getUpdateExperienceHeading", "getUpdateExperienceHeadingAccessibility", "getUpdateSingleExperienceDescription", "getUpdateSingleExperienceDescriptionAccessibility", "getUpdateMultipleExperienceDescription", "getUpdateMultipleExperienceDescriptionAccessibility", "getOfferTimeLabel", "getOfferTimeShowTimeLabel", "getShowTimeLabel", "getNextShowtimeLabel", "getShowtimesLabel", "getExtendedShowtimesLabel", "getExtendedHoursLabel", "getEarlyEntryLabel", "getExtendedEveningLabel", "getSpecialTicketedEventLabel", "getUnknownResortGuest", "getLinks", "()Ljava/util/Map;", "getErrorBanners", "()Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSErrorBanners;", "getCurrentUserSuffix", "getGuestPass", "getIdEnding", "getItemPositionInList", "getOperationalDateToday", "getLoader", "()Lcom/disney/wdpro/ma/detail/cms/dynamicdata/MADetailCMSLoader;", "getTimeSeparatorTo", "getTimeSeparatorAt", "getCancelPartyHeader", "getCancelPartyContinueButton", "getMapAccessibility", "getRegisteredGuestTitle", "getFindOutWhereYouCanGo", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "", "hashCode", "", "toString", "ma-detail-cms_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class MADetailCMSCommon implements MagicAccessDocumentValidation {

    @Nullable
    private final String cancelPartyContinueButton;

    @Nullable
    private final String cancelPartyHeader;

    @Nullable
    private final String currentUserSuffix;

    @Nullable
    private final String earlyEntryLabel;

    @Nullable
    private final MADetailCMSErrorBanners errorBanners;

    @Nullable
    private final String extendedEveningLabel;

    @Nullable
    private final String extendedHoursLabel;

    @Nullable
    private final String extendedShowtimesLabel;

    @Nullable
    private final String findOutWhereYouCanGo;

    @Nullable
    private final String guestPass;

    @Nullable
    private final String idEnding;

    @Nullable
    private final String itemPositionInList;

    @NotNull
    private final Map<String, MADetailCMSLink> links;

    @Nullable
    private final MADetailCMSLoader loader;

    @Nullable
    private final String mapAccessibility;

    @Nullable
    private final String nextShowtimeLabel;

    @Nullable
    private final String offerTimeLabel;

    @Nullable
    private final String offerTimeShowTimeLabel;

    @Nullable
    private final String operationalDateToday;

    @Nullable
    private final String registeredGuestTitle;

    @Nullable
    private final String showTimeLabel;

    @Nullable
    private final String showtimesLabel;

    @Nullable
    private final String specialTicketedEventLabel;

    @Nullable
    private final String timeSeparatorAt;

    @Nullable
    private final String timeSeparatorTo;

    @Nullable
    private final String unknownResortGuest;

    @Nullable
    private final String updateExperienceHeading;

    @Nullable
    private final String updateExperienceHeadingAccessibility;

    @Nullable
    private final String updateMultipleExperienceDescription;

    @Nullable
    private final String updateMultipleExperienceDescriptionAccessibility;

    @Nullable
    private final String updateSingleExperienceDescription;

    @Nullable
    private final String updateSingleExperienceDescriptionAccessibility;

    @Nullable
    private final String whatsThisHeading;

    @Nullable
    private final String whatsThisHeadingAccessibility;

    @Nullable
    private final String whatsThisMultipleExperienceDescription;

    @Nullable
    private final String whatsThisMultipleExperienceDescriptionAccessibility;

    @Nullable
    private final String whatsThisSingleExperienceDescription;

    @Nullable
    private final String whatsThisSingleExperienceDescriptionAccessibility;

    public MADetailCMSCommon(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable String str23, @NotNull Map<String, MADetailCMSLink> map, @Nullable MADetailCMSErrorBanners mADetailCMSErrorBanners, @Nullable String str24, @Nullable String str25, @Nullable String str26, @Nullable String str27, @Nullable String str28, @Nullable MADetailCMSLoader mADetailCMSLoader, @Nullable String str29, @Nullable String str30, @Nullable String str31, @Nullable String str32, @Nullable String str33, @Nullable String str34, @Nullable String str35) {
        Intrinsics.checkNotNullParameter(map, "links");
        this.whatsThisHeading = str;
        this.whatsThisHeadingAccessibility = str2;
        this.whatsThisSingleExperienceDescription = str3;
        this.whatsThisSingleExperienceDescriptionAccessibility = str4;
        this.whatsThisMultipleExperienceDescription = str5;
        this.whatsThisMultipleExperienceDescriptionAccessibility = str6;
        this.updateExperienceHeading = str7;
        this.updateExperienceHeadingAccessibility = str8;
        this.updateSingleExperienceDescription = str9;
        this.updateSingleExperienceDescriptionAccessibility = str10;
        this.updateMultipleExperienceDescription = str11;
        this.updateMultipleExperienceDescriptionAccessibility = str12;
        this.offerTimeLabel = str13;
        this.offerTimeShowTimeLabel = str14;
        this.showTimeLabel = str15;
        this.nextShowtimeLabel = str16;
        this.showtimesLabel = str17;
        this.extendedShowtimesLabel = str18;
        this.extendedHoursLabel = str19;
        this.earlyEntryLabel = str20;
        this.extendedEveningLabel = str21;
        this.specialTicketedEventLabel = str22;
        this.unknownResortGuest = str23;
        this.links = map;
        this.errorBanners = mADetailCMSErrorBanners;
        this.currentUserSuffix = str24;
        this.guestPass = str25;
        this.idEnding = str26;
        this.itemPositionInList = str27;
        this.operationalDateToday = str28;
        this.loader = mADetailCMSLoader;
        this.timeSeparatorTo = str29;
        this.timeSeparatorAt = str30;
        this.cancelPartyHeader = str31;
        this.cancelPartyContinueButton = str32;
        this.mapAccessibility = str33;
        this.registeredGuestTitle = str34;
        this.findOutWhereYouCanGo = str35;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MADetailCMSCommon copy$default(MADetailCMSCommon mADetailCMSCommon, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, Map map, MADetailCMSErrorBanners mADetailCMSErrorBanners, String str24, String str25, String str26, String str27, String str28, MADetailCMSLoader mADetailCMSLoader, String str29, String str30, String str31, String str32, String str33, String str34, String str35, int i, int i2, Object obj) {
        String str36;
        String str37;
        String str38 = (i & 1) != 0 ? mADetailCMSCommon.whatsThisHeading : str;
        String str39 = (i & 2) != 0 ? mADetailCMSCommon.whatsThisHeadingAccessibility : str2;
        String str40 = (i & 4) != 0 ? mADetailCMSCommon.whatsThisSingleExperienceDescription : str3;
        String str41 = (i & 8) != 0 ? mADetailCMSCommon.whatsThisSingleExperienceDescriptionAccessibility : str4;
        String str42 = (i & 16) != 0 ? mADetailCMSCommon.whatsThisMultipleExperienceDescription : str5;
        String str43 = (i & 32) != 0 ? mADetailCMSCommon.whatsThisMultipleExperienceDescriptionAccessibility : str6;
        String str44 = (i & 64) != 0 ? mADetailCMSCommon.updateExperienceHeading : str7;
        String str45 = (i & 128) != 0 ? mADetailCMSCommon.updateExperienceHeadingAccessibility : str8;
        String str46 = (i & 256) != 0 ? mADetailCMSCommon.updateSingleExperienceDescription : str9;
        String str47 = (i & 512) != 0 ? mADetailCMSCommon.updateSingleExperienceDescriptionAccessibility : str10;
        String str48 = (i & 1024) != 0 ? mADetailCMSCommon.updateMultipleExperienceDescription : str11;
        String str49 = (i & 2048) != 0 ? mADetailCMSCommon.updateMultipleExperienceDescriptionAccessibility : str12;
        String str50 = (i & 4096) != 0 ? mADetailCMSCommon.offerTimeLabel : str13;
        String str51 = (i & 8192) != 0 ? mADetailCMSCommon.offerTimeShowTimeLabel : str14;
        String str52 = str38;
        String str53 = (i & 16384) != 0 ? mADetailCMSCommon.showTimeLabel : str15;
        String str54 = (i & 32768) != 0 ? mADetailCMSCommon.nextShowtimeLabel : str16;
        String str55 = (i & 65536) != 0 ? mADetailCMSCommon.showtimesLabel : str17;
        String str56 = (i & 131072) != 0 ? mADetailCMSCommon.extendedShowtimesLabel : str18;
        String str57 = (i & 262144) != 0 ? mADetailCMSCommon.extendedHoursLabel : str19;
        String str58 = (i & 524288) != 0 ? mADetailCMSCommon.earlyEntryLabel : str20;
        String str59 = (i & 1048576) != 0 ? mADetailCMSCommon.extendedEveningLabel : str21;
        String str60 = (i & 2097152) != 0 ? mADetailCMSCommon.specialTicketedEventLabel : str22;
        String str61 = (i & 4194304) != 0 ? mADetailCMSCommon.unknownResortGuest : str23;
        Map map2 = (i & 8388608) != 0 ? mADetailCMSCommon.links : map;
        MADetailCMSErrorBanners mADetailCMSErrorBanners2 = (i & 16777216) != 0 ? mADetailCMSCommon.errorBanners : mADetailCMSErrorBanners;
        String str62 = (i & 33554432) != 0 ? mADetailCMSCommon.currentUserSuffix : str24;
        String str63 = (i & 67108864) != 0 ? mADetailCMSCommon.guestPass : str25;
        String str64 = (i & 134217728) != 0 ? mADetailCMSCommon.idEnding : str26;
        String str65 = (i & 268435456) != 0 ? mADetailCMSCommon.itemPositionInList : str27;
        String str66 = (i & 536870912) != 0 ? mADetailCMSCommon.operationalDateToday : str28;
        MADetailCMSLoader mADetailCMSLoader2 = (i & 1073741824) != 0 ? mADetailCMSCommon.loader : mADetailCMSLoader;
        String str67 = (i & Integer.MIN_VALUE) != 0 ? mADetailCMSCommon.timeSeparatorTo : str29;
        String str68 = (i2 & 1) != 0 ? mADetailCMSCommon.timeSeparatorAt : str30;
        String str69 = (i2 & 2) != 0 ? mADetailCMSCommon.cancelPartyHeader : str31;
        String str70 = (i2 & 4) != 0 ? mADetailCMSCommon.cancelPartyContinueButton : str32;
        String str71 = (i2 & 8) != 0 ? mADetailCMSCommon.mapAccessibility : str33;
        String str72 = (i2 & 16) != 0 ? mADetailCMSCommon.registeredGuestTitle : str34;
        if ((i2 & 32) != 0) {
            str37 = str72;
            str36 = mADetailCMSCommon.findOutWhereYouCanGo;
        } else {
            str36 = str35;
            str37 = str72;
        }
        return mADetailCMSCommon.copy(str52, str39, str40, str41, str42, str43, str44, str45, str46, str47, str48, str49, str50, str51, str53, str54, str55, str56, str57, str58, str59, str60, str61, map2, mADetailCMSErrorBanners2, str62, str63, str64, str65, str66, mADetailCMSLoader2, str67, str68, str69, str70, str71, str37, str36);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWhatsThisHeading() {
        return this.whatsThisHeading;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUpdateSingleExperienceDescriptionAccessibility() {
        return this.updateSingleExperienceDescriptionAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getUpdateMultipleExperienceDescription() {
        return this.updateMultipleExperienceDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getUpdateMultipleExperienceDescriptionAccessibility() {
        return this.updateMultipleExperienceDescriptionAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getOfferTimeLabel() {
        return this.offerTimeLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getOfferTimeShowTimeLabel() {
        return this.offerTimeShowTimeLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getShowTimeLabel() {
        return this.showTimeLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getNextShowtimeLabel() {
        return this.nextShowtimeLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getShowtimesLabel() {
        return this.showtimesLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getExtendedShowtimesLabel() {
        return this.extendedShowtimesLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getExtendedHoursLabel() {
        return this.extendedHoursLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWhatsThisHeadingAccessibility() {
        return this.whatsThisHeadingAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getEarlyEntryLabel() {
        return this.earlyEntryLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getExtendedEveningLabel() {
        return this.extendedEveningLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getSpecialTicketedEventLabel() {
        return this.specialTicketedEventLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getUnknownResortGuest() {
        return this.unknownResortGuest;
    }

    @NotNull
    public final Map<String, MADetailCMSLink> component24() {
        return this.links;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final MADetailCMSErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getGuestPass() {
        return this.guestPass;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getIdEnding() {
        return this.idEnding;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getItemPositionInList() {
        return this.itemPositionInList;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWhatsThisSingleExperienceDescription() {
        return this.whatsThisSingleExperienceDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final MADetailCMSLoader getLoader() {
        return this.loader;
    }

    @Nullable
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getTimeSeparatorTo() {
        return this.timeSeparatorTo;
    }

    @Nullable
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getTimeSeparatorAt() {
        return this.timeSeparatorAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getCancelPartyHeader() {
        return this.cancelPartyHeader;
    }

    @Nullable
    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getCancelPartyContinueButton() {
        return this.cancelPartyContinueButton;
    }

    @Nullable
    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getMapAccessibility() {
        return this.mapAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getRegisteredGuestTitle() {
        return this.registeredGuestTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getFindOutWhereYouCanGo() {
        return this.findOutWhereYouCanGo;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getWhatsThisSingleExperienceDescriptionAccessibility() {
        return this.whatsThisSingleExperienceDescriptionAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getWhatsThisMultipleExperienceDescription() {
        return this.whatsThisMultipleExperienceDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getWhatsThisMultipleExperienceDescriptionAccessibility() {
        return this.whatsThisMultipleExperienceDescriptionAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUpdateExperienceHeading() {
        return this.updateExperienceHeading;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUpdateExperienceHeadingAccessibility() {
        return this.updateExperienceHeadingAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUpdateSingleExperienceDescription() {
        return this.updateSingleExperienceDescription;
    }

    @NotNull
    public final MADetailCMSCommon copy(@Nullable String whatsThisHeading, @Nullable String whatsThisHeadingAccessibility, @Nullable String whatsThisSingleExperienceDescription, @Nullable String whatsThisSingleExperienceDescriptionAccessibility, @Nullable String whatsThisMultipleExperienceDescription, @Nullable String whatsThisMultipleExperienceDescriptionAccessibility, @Nullable String updateExperienceHeading, @Nullable String updateExperienceHeadingAccessibility, @Nullable String updateSingleExperienceDescription, @Nullable String updateSingleExperienceDescriptionAccessibility, @Nullable String updateMultipleExperienceDescription, @Nullable String updateMultipleExperienceDescriptionAccessibility, @Nullable String offerTimeLabel, @Nullable String offerTimeShowTimeLabel, @Nullable String showTimeLabel, @Nullable String nextShowtimeLabel, @Nullable String showtimesLabel, @Nullable String extendedShowtimesLabel, @Nullable String extendedHoursLabel, @Nullable String earlyEntryLabel, @Nullable String extendedEveningLabel, @Nullable String specialTicketedEventLabel, @Nullable String unknownResortGuest, @NotNull Map<String, MADetailCMSLink> links, @Nullable MADetailCMSErrorBanners errorBanners, @Nullable String currentUserSuffix, @Nullable String guestPass, @Nullable String idEnding, @Nullable String itemPositionInList, @Nullable String operationalDateToday, @Nullable MADetailCMSLoader loader, @Nullable String timeSeparatorTo, @Nullable String timeSeparatorAt, @Nullable String cancelPartyHeader, @Nullable String cancelPartyContinueButton, @Nullable String mapAccessibility, @Nullable String registeredGuestTitle, @Nullable String findOutWhereYouCanGo) {
        Intrinsics.checkNotNullParameter(links, "links");
        return new MADetailCMSCommon(whatsThisHeading, whatsThisHeadingAccessibility, whatsThisSingleExperienceDescription, whatsThisSingleExperienceDescriptionAccessibility, whatsThisMultipleExperienceDescription, whatsThisMultipleExperienceDescriptionAccessibility, updateExperienceHeading, updateExperienceHeadingAccessibility, updateSingleExperienceDescription, updateSingleExperienceDescriptionAccessibility, updateMultipleExperienceDescription, updateMultipleExperienceDescriptionAccessibility, offerTimeLabel, offerTimeShowTimeLabel, showTimeLabel, nextShowtimeLabel, showtimesLabel, extendedShowtimesLabel, extendedHoursLabel, earlyEntryLabel, extendedEveningLabel, specialTicketedEventLabel, unknownResortGuest, links, errorBanners, currentUserSuffix, guestPass, idEnding, itemPositionInList, operationalDateToday, loader, timeSeparatorTo, timeSeparatorAt, cancelPartyHeader, cancelPartyContinueButton, mapAccessibility, registeredGuestTitle, findOutWhereYouCanGo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MADetailCMSCommon)) {
            return false;
        }
        MADetailCMSCommon mADetailCMSCommon = (MADetailCMSCommon) other;
        return Intrinsics.areEqual(this.whatsThisHeading, mADetailCMSCommon.whatsThisHeading) && Intrinsics.areEqual(this.whatsThisHeadingAccessibility, mADetailCMSCommon.whatsThisHeadingAccessibility) && Intrinsics.areEqual(this.whatsThisSingleExperienceDescription, mADetailCMSCommon.whatsThisSingleExperienceDescription) && Intrinsics.areEqual(this.whatsThisSingleExperienceDescriptionAccessibility, mADetailCMSCommon.whatsThisSingleExperienceDescriptionAccessibility) && Intrinsics.areEqual(this.whatsThisMultipleExperienceDescription, mADetailCMSCommon.whatsThisMultipleExperienceDescription) && Intrinsics.areEqual(this.whatsThisMultipleExperienceDescriptionAccessibility, mADetailCMSCommon.whatsThisMultipleExperienceDescriptionAccessibility) && Intrinsics.areEqual(this.updateExperienceHeading, mADetailCMSCommon.updateExperienceHeading) && Intrinsics.areEqual(this.updateExperienceHeadingAccessibility, mADetailCMSCommon.updateExperienceHeadingAccessibility) && Intrinsics.areEqual(this.updateSingleExperienceDescription, mADetailCMSCommon.updateSingleExperienceDescription) && Intrinsics.areEqual(this.updateSingleExperienceDescriptionAccessibility, mADetailCMSCommon.updateSingleExperienceDescriptionAccessibility) && Intrinsics.areEqual(this.updateMultipleExperienceDescription, mADetailCMSCommon.updateMultipleExperienceDescription) && Intrinsics.areEqual(this.updateMultipleExperienceDescriptionAccessibility, mADetailCMSCommon.updateMultipleExperienceDescriptionAccessibility) && Intrinsics.areEqual(this.offerTimeLabel, mADetailCMSCommon.offerTimeLabel) && Intrinsics.areEqual(this.offerTimeShowTimeLabel, mADetailCMSCommon.offerTimeShowTimeLabel) && Intrinsics.areEqual(this.showTimeLabel, mADetailCMSCommon.showTimeLabel) && Intrinsics.areEqual(this.nextShowtimeLabel, mADetailCMSCommon.nextShowtimeLabel) && Intrinsics.areEqual(this.showtimesLabel, mADetailCMSCommon.showtimesLabel) && Intrinsics.areEqual(this.extendedShowtimesLabel, mADetailCMSCommon.extendedShowtimesLabel) && Intrinsics.areEqual(this.extendedHoursLabel, mADetailCMSCommon.extendedHoursLabel) && Intrinsics.areEqual(this.earlyEntryLabel, mADetailCMSCommon.earlyEntryLabel) && Intrinsics.areEqual(this.extendedEveningLabel, mADetailCMSCommon.extendedEveningLabel) && Intrinsics.areEqual(this.specialTicketedEventLabel, mADetailCMSCommon.specialTicketedEventLabel) && Intrinsics.areEqual(this.unknownResortGuest, mADetailCMSCommon.unknownResortGuest) && Intrinsics.areEqual(this.links, mADetailCMSCommon.links) && Intrinsics.areEqual(this.errorBanners, mADetailCMSCommon.errorBanners) && Intrinsics.areEqual(this.currentUserSuffix, mADetailCMSCommon.currentUserSuffix) && Intrinsics.areEqual(this.guestPass, mADetailCMSCommon.guestPass) && Intrinsics.areEqual(this.idEnding, mADetailCMSCommon.idEnding) && Intrinsics.areEqual(this.itemPositionInList, mADetailCMSCommon.itemPositionInList) && Intrinsics.areEqual(this.operationalDateToday, mADetailCMSCommon.operationalDateToday) && Intrinsics.areEqual(this.loader, mADetailCMSCommon.loader) && Intrinsics.areEqual(this.timeSeparatorTo, mADetailCMSCommon.timeSeparatorTo) && Intrinsics.areEqual(this.timeSeparatorAt, mADetailCMSCommon.timeSeparatorAt) && Intrinsics.areEqual(this.cancelPartyHeader, mADetailCMSCommon.cancelPartyHeader) && Intrinsics.areEqual(this.cancelPartyContinueButton, mADetailCMSCommon.cancelPartyContinueButton) && Intrinsics.areEqual(this.mapAccessibility, mADetailCMSCommon.mapAccessibility) && Intrinsics.areEqual(this.registeredGuestTitle, mADetailCMSCommon.registeredGuestTitle) && Intrinsics.areEqual(this.findOutWhereYouCanGo, mADetailCMSCommon.findOutWhereYouCanGo);
    }

    @Nullable
    public final String getCancelPartyContinueButton() {
        return this.cancelPartyContinueButton;
    }

    @Nullable
    public final String getCancelPartyHeader() {
        return this.cancelPartyHeader;
    }

    @Nullable
    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    @Nullable
    public final String getEarlyEntryLabel() {
        return this.earlyEntryLabel;
    }

    @Nullable
    public final MADetailCMSErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    public final String getExtendedEveningLabel() {
        return this.extendedEveningLabel;
    }

    @Nullable
    public final String getExtendedHoursLabel() {
        return this.extendedHoursLabel;
    }

    @Nullable
    public final String getExtendedShowtimesLabel() {
        return this.extendedShowtimesLabel;
    }

    @Nullable
    public final String getFindOutWhereYouCanGo() {
        return this.findOutWhereYouCanGo;
    }

    @Nullable
    public final String getGuestPass() {
        return this.guestPass;
    }

    @Nullable
    public final String getIdEnding() {
        return this.idEnding;
    }

    @Nullable
    public final String getItemPositionInList() {
        return this.itemPositionInList;
    }

    @NotNull
    public final Map<String, MADetailCMSLink> getLinks() {
        return this.links;
    }

    @Nullable
    public final MADetailCMSLoader getLoader() {
        return this.loader;
    }

    @Nullable
    public final String getMapAccessibility() {
        return this.mapAccessibility;
    }

    @Nullable
    public final String getNextShowtimeLabel() {
        return this.nextShowtimeLabel;
    }

    @Nullable
    public final String getOfferTimeLabel() {
        return this.offerTimeLabel;
    }

    @Nullable
    public final String getOfferTimeShowTimeLabel() {
        return this.offerTimeShowTimeLabel;
    }

    @Nullable
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @Nullable
    public final String getRegisteredGuestTitle() {
        return this.registeredGuestTitle;
    }

    @Nullable
    public final String getShowTimeLabel() {
        return this.showTimeLabel;
    }

    @Nullable
    public final String getShowtimesLabel() {
        return this.showtimesLabel;
    }

    @Nullable
    public final String getSpecialTicketedEventLabel() {
        return this.specialTicketedEventLabel;
    }

    @Nullable
    public final String getTimeSeparatorAt() {
        return this.timeSeparatorAt;
    }

    @Nullable
    public final String getTimeSeparatorTo() {
        return this.timeSeparatorTo;
    }

    @Nullable
    public final String getUnknownResortGuest() {
        return this.unknownResortGuest;
    }

    @Nullable
    public final String getUpdateExperienceHeading() {
        return this.updateExperienceHeading;
    }

    @Nullable
    public final String getUpdateExperienceHeadingAccessibility() {
        return this.updateExperienceHeadingAccessibility;
    }

    @Nullable
    public final String getUpdateMultipleExperienceDescription() {
        return this.updateMultipleExperienceDescription;
    }

    @Nullable
    public final String getUpdateMultipleExperienceDescriptionAccessibility() {
        return this.updateMultipleExperienceDescriptionAccessibility;
    }

    @Nullable
    public final String getUpdateSingleExperienceDescription() {
        return this.updateSingleExperienceDescription;
    }

    @Nullable
    public final String getUpdateSingleExperienceDescriptionAccessibility() {
        return this.updateSingleExperienceDescriptionAccessibility;
    }

    @Nullable
    public final String getWhatsThisHeading() {
        return this.whatsThisHeading;
    }

    @Nullable
    public final String getWhatsThisHeadingAccessibility() {
        return this.whatsThisHeadingAccessibility;
    }

    @Nullable
    public final String getWhatsThisMultipleExperienceDescription() {
        return this.whatsThisMultipleExperienceDescription;
    }

    @Nullable
    public final String getWhatsThisMultipleExperienceDescriptionAccessibility() {
        return this.whatsThisMultipleExperienceDescriptionAccessibility;
    }

    @Nullable
    public final String getWhatsThisSingleExperienceDescription() {
        return this.whatsThisSingleExperienceDescription;
    }

    @Nullable
    public final String getWhatsThisSingleExperienceDescriptionAccessibility() {
        return this.whatsThisSingleExperienceDescriptionAccessibility;
    }

    public int hashCode() {
        String str = this.whatsThisHeading;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.whatsThisHeadingAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.whatsThisSingleExperienceDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.whatsThisSingleExperienceDescriptionAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.whatsThisMultipleExperienceDescription;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.whatsThisMultipleExperienceDescriptionAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.updateExperienceHeading;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.updateExperienceHeadingAccessibility;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.updateSingleExperienceDescription;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.updateSingleExperienceDescriptionAccessibility;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.updateMultipleExperienceDescription;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.updateMultipleExperienceDescriptionAccessibility;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.offerTimeLabel;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.offerTimeShowTimeLabel;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.showTimeLabel;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.nextShowtimeLabel;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.showtimesLabel;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.extendedShowtimesLabel;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.extendedHoursLabel;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.earlyEntryLabel;
        int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.extendedEveningLabel;
        int iHashCode21 = (iHashCode20 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.specialTicketedEventLabel;
        int iHashCode22 = (iHashCode21 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.unknownResortGuest;
        int iHashCode23 = (((iHashCode22 + (str23 == null ? 0 : str23.hashCode())) * 31) + this.links.hashCode()) * 31;
        MADetailCMSErrorBanners mADetailCMSErrorBanners = this.errorBanners;
        int iHashCode24 = (iHashCode23 + (mADetailCMSErrorBanners == null ? 0 : mADetailCMSErrorBanners.hashCode())) * 31;
        String str24 = this.currentUserSuffix;
        int iHashCode25 = (iHashCode24 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.guestPass;
        int iHashCode26 = (iHashCode25 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.idEnding;
        int iHashCode27 = (iHashCode26 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.itemPositionInList;
        int iHashCode28 = (iHashCode27 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.operationalDateToday;
        int iHashCode29 = (iHashCode28 + (str28 == null ? 0 : str28.hashCode())) * 31;
        MADetailCMSLoader mADetailCMSLoader = this.loader;
        int iHashCode30 = (iHashCode29 + (mADetailCMSLoader == null ? 0 : mADetailCMSLoader.hashCode())) * 31;
        String str29 = this.timeSeparatorTo;
        int iHashCode31 = (iHashCode30 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.timeSeparatorAt;
        int iHashCode32 = (iHashCode31 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.cancelPartyHeader;
        int iHashCode33 = (iHashCode32 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.cancelPartyContinueButton;
        int iHashCode34 = (iHashCode33 + (str32 == null ? 0 : str32.hashCode())) * 31;
        String str33 = this.mapAccessibility;
        int iHashCode35 = (iHashCode34 + (str33 == null ? 0 : str33.hashCode())) * 31;
        String str34 = this.registeredGuestTitle;
        int iHashCode36 = (iHashCode35 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.findOutWhereYouCanGo;
        return iHashCode36 + (str35 != null ? str35.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "MADetailCMSCommon(whatsThisHeading=" + this.whatsThisHeading + ", whatsThisHeadingAccessibility=" + this.whatsThisHeadingAccessibility + ", whatsThisSingleExperienceDescription=" + this.whatsThisSingleExperienceDescription + ", whatsThisSingleExperienceDescriptionAccessibility=" + this.whatsThisSingleExperienceDescriptionAccessibility + ", whatsThisMultipleExperienceDescription=" + this.whatsThisMultipleExperienceDescription + ", whatsThisMultipleExperienceDescriptionAccessibility=" + this.whatsThisMultipleExperienceDescriptionAccessibility + ", updateExperienceHeading=" + this.updateExperienceHeading + ", updateExperienceHeadingAccessibility=" + this.updateExperienceHeadingAccessibility + ", updateSingleExperienceDescription=" + this.updateSingleExperienceDescription + ", updateSingleExperienceDescriptionAccessibility=" + this.updateSingleExperienceDescriptionAccessibility + ", updateMultipleExperienceDescription=" + this.updateMultipleExperienceDescription + ", updateMultipleExperienceDescriptionAccessibility=" + this.updateMultipleExperienceDescriptionAccessibility + ", offerTimeLabel=" + this.offerTimeLabel + ", offerTimeShowTimeLabel=" + this.offerTimeShowTimeLabel + ", showTimeLabel=" + this.showTimeLabel + ", nextShowtimeLabel=" + this.nextShowtimeLabel + ", showtimesLabel=" + this.showtimesLabel + ", extendedShowtimesLabel=" + this.extendedShowtimesLabel + ", extendedHoursLabel=" + this.extendedHoursLabel + ", earlyEntryLabel=" + this.earlyEntryLabel + ", extendedEveningLabel=" + this.extendedEveningLabel + ", specialTicketedEventLabel=" + this.specialTicketedEventLabel + ", unknownResortGuest=" + this.unknownResortGuest + ", links=" + this.links + ", errorBanners=" + this.errorBanners + ", currentUserSuffix=" + this.currentUserSuffix + ", guestPass=" + this.guestPass + ", idEnding=" + this.idEnding + ", itemPositionInList=" + this.itemPositionInList + ", operationalDateToday=" + this.operationalDateToday + ", loader=" + this.loader + ", timeSeparatorTo=" + this.timeSeparatorTo + ", timeSeparatorAt=" + this.timeSeparatorAt + ", cancelPartyHeader=" + this.cancelPartyHeader + ", cancelPartyContinueButton=" + this.cancelPartyContinueButton + ", mapAccessibility=" + this.mapAccessibility + ", registeredGuestTitle=" + this.registeredGuestTitle + ", findOutWhereYouCanGo=" + this.findOutWhereYouCanGo + ")";
    }
}
