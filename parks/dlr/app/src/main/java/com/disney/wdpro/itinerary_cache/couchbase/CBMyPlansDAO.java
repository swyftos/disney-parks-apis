package com.disney.wdpro.itinerary_cache.couchbase;

import android.content.Intent;
import android.net.Uri;
import com.disney.wdpro.dash.a;
import com.disney.wdpro.dash.couchbase.b0;
import com.disney.wdpro.dash.couchbase.i;
import com.disney.wdpro.dash.couchbase.w;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.itinerary_cache.ItineraryCacheEnvironment;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.couchbase.CBMyPlansDAO;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\u0018\u0000 \u0085\u00012\u00020\u0001:\u0006\u0085\u0001\u0086\u0001\u0087\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00100\u000fj\b\u0012\u0004\u0012\u00020\u0010`\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u0019J\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001e\u0010\u0019J\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0011\u0010\"\u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b\"\u0010!J\u0011\u0010#\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b%\u0010$J\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&H\u0016¢\u0006\u0004\b(\u0010\u001cJ\u0011\u0010)\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b)\u0010$J\u0011\u0010*\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b*\u0010$J\u0011\u0010+\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b+\u0010$J\u0011\u0010,\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b,\u0010$J\u0011\u0010-\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b-\u0010$J\u0011\u0010.\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b.\u0010$J\u0011\u0010/\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b/\u0010$J\u0011\u00100\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b0\u0010$J\u0011\u00101\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b1\u0010$J\u0011\u00102\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b2\u0010$J\u0011\u00103\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b3\u0010$J\u0011\u00104\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b4\u0010$J\u0011\u00105\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b5\u0010$J\u0011\u00106\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b6\u0010$J\u0011\u00107\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b7\u0010$J\u0011\u00109\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b9\u0010:J\u0011\u0010;\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b;\u0010$J\u0011\u0010<\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b<\u0010$J\u0011\u0010=\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b=\u0010$J\u0011\u0010>\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b>\u0010$J\u0011\u0010?\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b?\u0010$J!\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010&2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010E\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010&H\u0016¢\u0006\u0004\bE\u0010\u001cJ\u0011\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bG\u0010HJ\u0011\u0010I\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\bI\u0010\u0019J\u0011\u0010K\u001a\u0004\u0018\u00010JH\u0016¢\u0006\u0004\bK\u0010LJ\u0019\u0010O\u001a\u00020\u00142\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bO\u0010PJ\u0019\u0010R\u001a\u00020\u00172\b\u0010Q\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\bR\u0010SJ1\u0010W\u001a\u00020\u00172\b\u0010Q\u001a\u0004\u0018\u00010\u00172\u0016\u0010V\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010U0T\"\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bW\u0010XR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010YR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010ZR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010[R\u0018\u0010N\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010\\R\u0018\u0010]\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010_\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010^R\u0018\u0010`\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010b\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010aR\u0018\u0010c\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010aR\u0018\u0010d\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010aR\u0018\u0010f\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010aR\u0018\u0010g\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010aR\u0018\u0010h\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010aR\u0018\u0010i\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010aR\u0018\u0010j\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010aR\u0018\u0010k\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010aR\u0018\u0010l\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010aR\u0018\u0010m\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010aR\u0018\u0010n\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010aR\u0018\u0010o\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010aR\u0018\u0010p\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010aR&\u0010q\u001a\u0012\u0012\u0004\u0012\u00020'0\u000fj\b\u0012\u0004\u0012\u00020'`\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010s\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010u\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010tR\u0018\u0010v\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010x\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010aR\u0018\u0010y\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010aR\u0018\u0010z\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010aR\u0018\u0010{\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010aR\u0018\u0010|\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010aR\u0018\u0010}\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010aR\u0018\u0010~\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010^R\u001b\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R(\u0010\u0083\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001¨\u0006\u0088\u0001"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/CBMyPlansDAO;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "Lcom/disney/wdpro/dash/couchbase/w;", "dashDB", "Lcom/disney/wdpro/dash/couchbase/i;", "myPlansChannel", "Lcom/disney/wdpro/itinerary_cache/ItineraryCacheEnvironment;", "itineraryCacheEnvironment", "<init>", "(Lcom/disney/wdpro/dash/couchbase/w;Lcom/disney/wdpro/dash/couchbase/i;Lcom/disney/wdpro/itinerary_cache/ItineraryCacheEnvironment;)V", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO;", "getMyPlansDocument", "()Lcom/disney/wdpro/dash/g;", "dto", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/itinerary_cache/couchbase/CardConfig;", "Lkotlin/collections/ArrayList;", "parseCardConfigs", "(Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO;)Ljava/util/ArrayList;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "fillCBMyPlansDAO", "()V", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getCompleteChannelName", "()Ljava/lang/String;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getCardConfigurations", "()Ljava/util/List;", "getMyPlansScreenName", "getNoPlansDescriptionText", "Lcom/disney/wdpro/itinerary_cache/couchbase/OnBoardingCTA;", "getPartyOnBoardedCTA", "()Lcom/disney/wdpro/itinerary_cache/couchbase/OnBoardingCTA;", "getPartyNotOnBoardedCTA", "getAttractionCardConfig", "()Lcom/disney/wdpro/itinerary_cache/couchbase/CardConfig;", "getDASCardConfig", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/couchbase/CardCTA;", "getResortCardCTAs", "getFDSCardConfig", "getRDSCardConfig", "getDineCardConfig", "getEECCardConfig", "getFastPassStdCardConfig", "getFastPassNonStdCardConfig", "getLineEntitlementCardConfig", "getNoteCardConfig", "getParkPassCardConfig", "getParkPassFromOpenCardConfig", "getParkPassToCloseCardConfig", "getParkPassOtherCardConfig", "getQSRCardConfig", "getReminderCardConfig", "getResortCardConfig", "Lcom/disney/wdpro/itinerary_cache/couchbase/ExpeditedAccessDetails;", "getEADetailsConfig", "()Lcom/disney/wdpro/itinerary_cache/couchbase/ExpeditedAccessDetails;", "getResortTruncatedCardConfig", "getLrtCardConfig", "getGenieStdCardConfig", "getGenieFlexCardConfig", "getWaterParkBenefitCardConfig", "Lcom/disney/wdpro/itinerary_cache/couchbase/CBMyPlansDAO$OverrideHeaderType;", "overrideHeaderType", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$HeaderDTO;", "getHeadersByItineraryOverrideHeaderType", "(Lcom/disney/wdpro/itinerary_cache/couchbase/CBMyPlansDAO$OverrideHeaderType;)Ljava/util/List;", "getOverrideHeaders", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$ServicesDTO$CacheExpirationTimes;", "getCacheExpirationTimes", "()Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$ServicesDTO$CacheExpirationTimes;", "getParkPassDeeplink", "Landroid/content/Intent;", "getParkPassDetailIntent", "()Landroid/content/Intent;", "Lcom/disney/wdpro/itinerary_cache/couchbase/CBMyPlansDAO$DScribeConfigListener;", "listener", "addDocumentChangeListener", "(Lcom/disney/wdpro/itinerary_cache/couchbase/CBMyPlansDAO$DScribeConfigListener;)V", "key", "getString", "(Ljava/lang/String;)Ljava/lang/String;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "formatArgs", "getStringFormatted", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "Lcom/disney/wdpro/dash/couchbase/w;", "Lcom/disney/wdpro/dash/couchbase/i;", "Lcom/disney/wdpro/itinerary_cache/ItineraryCacheEnvironment;", "Lcom/disney/wdpro/itinerary_cache/couchbase/CBMyPlansDAO$DScribeConfigListener;", "myPlansLandingScreenName", "Ljava/lang/String;", "noPlansDescriptionText", "attractionCardConfig", "Lcom/disney/wdpro/itinerary_cache/couchbase/CardConfig;", "dasCardConfig", "fdsCardConfig", "rdsCardConfig", "dineCardConfig", "eecCardConfig", "fastPassStdCardConfig", "fastPassNonStdCardConfig", "lrtCardConfig", "lineEntitlementCardConfig", "noteCardConfig", "parkPassCardConfig", "qsrCardConfig", "reminderCardConfig", "resortCardConfig", "resortTruncatedCardConfig", "resortCardCTAs", "Ljava/util/ArrayList;", "partyOnBoardedCTA", "Lcom/disney/wdpro/itinerary_cache/couchbase/OnBoardingCTA;", "partyNotOnBoardedCTA", "expeditedAccessDetails", "Lcom/disney/wdpro/itinerary_cache/couchbase/ExpeditedAccessDetails;", "genieStdCardConfig", "genieFlexCardConfig", "parkPassToCloseCardConfig", "parkPassFromOpenCardConfig", "parkPassOtherCardConfig", "waterParkBenefitCardConfig", "parkPassDetailDeeplink", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$ServicesDTO;", "services", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$ServicesDTO;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "stringsMap", "Ljava/util/Map;", "Companion", "OverrideHeaderType", "DScribeConfigListener", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCBMyPlansDAO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CBMyPlansDAO.kt\ncom/disney/wdpro/itinerary_cache/couchbase/CBMyPlansDAO\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,466:1\n1869#2:467\n1869#2:468\n1869#2,2:469\n1870#2:471\n1870#2:472\n1869#2:473\n1869#2:474\n1869#2,2:475\n1870#2:477\n1870#2:478\n1869#2,2:479\n1869#2,2:481\n1563#2:483\n1634#2,3:484\n774#2:487\n865#2,2:488\n29#3:490\n*S KotlinDebug\n*F\n+ 1 CBMyPlansDAO.kt\ncom/disney/wdpro/itinerary_cache/couchbase/CBMyPlansDAO\n*L\n86#1:467\n87#1:468\n90#1:469,2\n87#1:471\n86#1:472\n118#1:473\n119#1:474\n122#1:475,2\n119#1:477\n118#1:478\n222#1:479,2\n244#1:481,2\n282#1:483\n282#1:484,3\n408#1:487\n408#1:488,2\n429#1:490\n*E\n"})
public final class CBMyPlansDAO implements MyPlansRepository {

    @NotNull
    private static final String DOC_MY_PLANS_ID = "itinerary-config";

    @Nullable
    private CardConfig attractionCardConfig;

    @Nullable
    private CardConfig dasCardConfig;

    @NotNull
    private final w dashDB;

    @Nullable
    private CardConfig dineCardConfig;

    @Nullable
    private CardConfig eecCardConfig;

    @Nullable
    private ExpeditedAccessDetails expeditedAccessDetails;

    @Nullable
    private CardConfig fastPassNonStdCardConfig;

    @Nullable
    private CardConfig fastPassStdCardConfig;

    @Nullable
    private CardConfig fdsCardConfig;

    @Nullable
    private CardConfig genieFlexCardConfig;

    @Nullable
    private CardConfig genieStdCardConfig;

    @NotNull
    private final ItineraryCacheEnvironment itineraryCacheEnvironment;

    @Nullable
    private CardConfig lineEntitlementCardConfig;

    @Nullable
    private DScribeConfigListener listener;

    @Nullable
    private CardConfig lrtCardConfig;

    @NotNull
    private final i myPlansChannel;

    @Nullable
    private String myPlansLandingScreenName;

    @Nullable
    private String noPlansDescriptionText;

    @Nullable
    private CardConfig noteCardConfig;

    @Nullable
    private CardConfig parkPassCardConfig;

    @Nullable
    private String parkPassDetailDeeplink;

    @Nullable
    private CardConfig parkPassFromOpenCardConfig;

    @Nullable
    private CardConfig parkPassOtherCardConfig;

    @Nullable
    private CardConfig parkPassToCloseCardConfig;

    @Nullable
    private OnBoardingCTA partyNotOnBoardedCTA;

    @Nullable
    private OnBoardingCTA partyOnBoardedCTA;

    @Nullable
    private CardConfig qsrCardConfig;

    @Nullable
    private CardConfig rdsCardConfig;

    @Nullable
    private CardConfig reminderCardConfig;

    @NotNull
    private ArrayList<CardCTA> resortCardCTAs;

    @Nullable
    private CardConfig resortCardConfig;

    @Nullable
    private CardConfig resortTruncatedCardConfig;

    @Nullable
    private MyPlansDTO.ServicesDTO services;

    @Nullable
    private Map<String, String> stringsMap;

    @Nullable
    private CardConfig waterParkBenefitCardConfig;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/CBMyPlansDAO$DScribeConfigListener;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "onDocumentUpdated", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface DScribeConfigListener {
        void onDocumentUpdated();
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/CBMyPlansDAO$OverrideHeaderType;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "value", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "PEARL", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum OverrideHeaderType {
        PEARL("pearl");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        OverrideHeaderType(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<OverrideHeaderType> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public CBMyPlansDAO(@NotNull w wVar, @NotNull i iVar, @NotNull ItineraryCacheEnvironment itineraryCacheEnvironment) {
        Intrinsics.checkNotNullParameter(wVar, "dashDB");
        Intrinsics.checkNotNullParameter(iVar, "myPlansChannel");
        Intrinsics.checkNotNullParameter(itineraryCacheEnvironment, "itineraryCacheEnvironment");
        this.dashDB = wVar;
        this.myPlansChannel = iVar;
        this.itineraryCacheEnvironment = itineraryCacheEnvironment;
        ArrayList<CardCTA> arrayListI = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        this.resortCardCTAs = arrayListI;
        fillCBMyPlansDAO();
        g<MyPlansDTO> myPlansDocument = getMyPlansDocument();
        if (myPlansDocument != null) {
            myPlansDocument.q1(new a() { // from class: ny.a
                public final void a(Object obj) {
                    CBMyPlansDAO._init_$lambda$0(this.a, (g) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(CBMyPlansDAO cBMyPlansDAO, g gVar) {
        cBMyPlansDAO.fillCBMyPlansDAO();
        DScribeConfigListener dScribeConfigListener = cBMyPlansDAO.listener;
        if (dScribeConfigListener != null) {
            dScribeConfigListener.onDocumentUpdated();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void fillCBMyPlansDAO() {
        MyPlansDTO.DetailScreenDTO detailScreen;
        List<MyPlansDTO.CTADTO> ctas;
        List<MyPlansDTO.CardCtaDto> cardCTAs;
        List<MyPlansDTO.CardDTO> cards;
        CBMedia cBMedia;
        CBMedia cBMedia2;
        String value;
        String value2;
        MyPlansDTO.ParkPassBaseUrlDTO parkPassBaseUrl;
        g<MyPlansDTO> myPlansDocument = getMyPlansDocument();
        Map map = null;
        MyPlansDTO myPlansDTO = myPlansDocument != null ? (MyPlansDTO) CollectionsKt.firstOrNull(myPlansDocument) : null;
        this.myPlansLandingScreenName = myPlansDTO != null ? myPlansDTO.getLandingScreenName() : null;
        this.noPlansDescriptionText = myPlansDTO != null ? myPlansDTO.getNoPlansDescriptionText() : null;
        this.stringsMap = myPlansDTO != null ? myPlansDTO.getStrings() : null;
        this.services = myPlansDTO != null ? myPlansDTO.getServices() : null;
        this.parkPassDetailDeeplink = (myPlansDTO == null || (parkPassBaseUrl = myPlansDTO.getParkPassBaseUrl()) == null) ? null : parkPassBaseUrl.getProd();
        if (myPlansDTO != null && (cards = myPlansDTO.getCards()) != null) {
            for (MyPlansDTO.CardDTO cardDTO : cards) {
                List<MyPlansDTO.CardSubtypeDTO> subtypes = cardDTO.getSubtypes();
                if (subtypes != null) {
                    for (MyPlansDTO.CardSubtypeDTO cardSubtypeDTO : subtypes) {
                        List<MyPlansDTO.MediaDTO> media = cardSubtypeDTO.getMedia();
                        if (media != null) {
                            CBMedia cBMedia3 = null;
                            CBMedia cBMedia4 = null;
                            for (MyPlansDTO.MediaDTO mediaDTO : media) {
                                CBMediaType cBMediaType = CBMediaType.ICON_HEADER;
                                if (Intrinsics.areEqual(cBMediaType.getValue(), mediaDTO.getId())) {
                                    cBMedia3 = new CBMedia(mediaDTO.getId(), mediaDTO.getUrl());
                                } else if (Intrinsics.areEqual(cBMediaType.getValue(), mediaDTO.getId())) {
                                    cBMedia4 = new CBMedia(mediaDTO.getId(), mediaDTO.getUrl());
                                }
                            }
                            Unit unit = Unit.INSTANCE;
                            cBMedia = cBMedia3;
                            cBMedia2 = cBMedia4;
                        } else {
                            cBMedia = null;
                            cBMedia2 = null;
                        }
                        String type = cardDTO.getType();
                        if (type != null) {
                            switch (type.hashCode()) {
                                case -1881102767:
                                    if (type.equals("RESORT")) {
                                        String value3 = cardSubtypeDTO.getValue();
                                        if (Intrinsics.areEqual(value3, "STANDARD")) {
                                            this.resortCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null);
                                        } else if (Intrinsics.areEqual(value3, "TRUNCATED")) {
                                            this.resortTruncatedCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null);
                                        }
                                    }
                                    break;
                                case -1793023261:
                                    if (type.equals(MyPlansDScribeConstants.WATER_PARK_EXTRA)) {
                                        this.waterParkBenefitCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, cardSubtypeDTO.getSubHeader(), cardSubtypeDTO.getIcon(), cardSubtypeDTO.getCtaType());
                                    }
                                    break;
                                case -873340145:
                                    if (type.equals("ACTIVITY")) {
                                        this.eecCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null);
                                    }
                                    break;
                                case 67446:
                                    if (type.equals("DAS")) {
                                        this.dasCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null);
                                    }
                                    break;
                                case 69461:
                                    if (type.equals("FDS")) {
                                        this.fdsCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, cardSubtypeDTO.getDateLabel());
                                    }
                                    break;
                                case 67702860:
                                    if (type.equals(MyPlansDScribeConstants.GENIE)) {
                                        String value4 = cardSubtypeDTO.getValue();
                                        if (Intrinsics.areEqual(value4, "STANDARD")) {
                                            this.genieStdCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null);
                                        } else if (Intrinsics.areEqual(value4, MyPlansDScribeConstants.FLEX)) {
                                            this.genieFlexCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null);
                                        }
                                    }
                                    break;
                                case 1185895897:
                                    if (type.equals(MyPlansDScribeConstants.EXPERIENCE_ACCESS) && Intrinsics.areEqual(cardSubtypeDTO.getValue(), MyPlansDScribeConstants.EXTRA)) {
                                        this.lineEntitlementCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null);
                                    }
                                    break;
                                case 1433839030:
                                    if (type.equals("PERSONAL_SCHEDULE")) {
                                        this.noteCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null);
                                    }
                                    break;
                                case 1688295701:
                                    if (type.equals("NON_BOOKABLE") && (value = cardSubtypeDTO.getValue()) != null) {
                                        int iHashCode = value.hashCode();
                                        if (iHashCode != 126618147) {
                                            if (iHashCode != 662588263) {
                                                if (iHashCode == 2095255229 && value.equals("STANDARD")) {
                                                    this.reminderCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null);
                                                }
                                            } else if (value.equals("ATTRACTION")) {
                                                this.attractionCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null);
                                            }
                                        } else if (value.equals("QUICK_SERVICE")) {
                                            this.qsrCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null);
                                        }
                                    }
                                    break;
                                case 1752079981:
                                    if (!type.equals("FASTPASS") || (value2 = cardSubtypeDTO.getValue()) == null) {
                                        break;
                                    } else {
                                        switch (value2.hashCode()) {
                                            case -1340753914:
                                                if (value2.equals("PARK_PASS_FROM_OPEN")) {
                                                    this.parkPassFromOpenCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, cardSubtypeDTO.getDateLabel());
                                                }
                                                break;
                                            case -849708873:
                                                if (value2.equals("PARK_PASS_OTHER")) {
                                                    this.parkPassOtherCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, cardSubtypeDTO.getDateLabel());
                                                }
                                                break;
                                            case 75662:
                                                if (value2.equals("LRT")) {
                                                    this.lrtCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null);
                                                }
                                                break;
                                            case 80993:
                                                if (value2.equals("RDS")) {
                                                    this.rdsCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null);
                                                }
                                                break;
                                            case 749312838:
                                                if (value2.equals("PARK_PASS")) {
                                                    this.parkPassCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, cardSubtypeDTO.getDateLabel());
                                                }
                                                break;
                                            case 995902479:
                                                if (value2.equals("NON_STANDARD")) {
                                                    this.fastPassNonStdCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null);
                                                }
                                                break;
                                            case 1498296301:
                                                if (value2.equals("PARK_PASS_TO_CLOSE")) {
                                                    this.parkPassToCloseCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, cardSubtypeDTO.getDateLabel());
                                                }
                                                break;
                                            case 2095255229:
                                                if (value2.equals("STANDARD")) {
                                                    this.fastPassStdCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null);
                                                }
                                                break;
                                        }
                                    }
                                    break;
                                case 2016595641:
                                    if (type.equals("DINING")) {
                                        this.dineCardConfig = new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null);
                                    }
                                    break;
                            }
                        }
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
            }
            Unit unit3 = Unit.INSTANCE;
        }
        this.resortCardCTAs.clear();
        if (myPlansDTO != null && (cardCTAs = myPlansDTO.getCardCTAs()) != null) {
            for (MyPlansDTO.CardCtaDto cardCtaDto : cardCTAs) {
                String value5 = cardCtaDto.getValue();
                if (value5 != null) {
                    switch (value5.hashCode()) {
                        case -2095614686:
                            if (value5.equals(MyPlansDScribeConstants.MyPlansCardCTA.Value.RESORT_OLCI_UNAVAILABLE)) {
                            }
                            break;
                        case -1937435099:
                            if (value5.equals(MyPlansDScribeConstants.MyPlansCardCTA.Value.RESORT_OLCI_ELIGIBLE)) {
                            }
                            break;
                        case -1793023261:
                            if (value5.equals(MyPlansDScribeConstants.WATER_PARK_EXTRA)) {
                            }
                            break;
                        case -1612536772:
                            if (value5.equals(MyPlansDScribeConstants.MyPlansCardCTA.Value.RESORT_UNKNOWN)) {
                            }
                            break;
                        case -1356993338:
                            if (value5.equals(MyPlansDScribeConstants.MyPlansCardCTA.Value.RESORT_ROOM_READY_DAY_OF_ARRIVAL)) {
                            }
                            break;
                        case -730286712:
                            if (value5.equals(MyPlansDScribeConstants.MyPlansCardCTA.Value.RESORT_CHECKED_OUT)) {
                            }
                            break;
                        case 519312196:
                            if (value5.equals(MyPlansDScribeConstants.MyPlansCardCTA.Value.RESORT_ROOM_ASSIGNED)) {
                            }
                            break;
                        case 1150332877:
                            if (value5.equals(MyPlansDScribeConstants.MyPlansCardCTA.Value.RESORT_ROOM_READY)) {
                            }
                            break;
                        case 1178451167:
                            if (value5.equals(MyPlansDScribeConstants.MyPlansCardCTA.Value.RESORT_OLCO_ELIGIBLE)) {
                            }
                            break;
                        case 1657343367:
                            if (value5.equals(MyPlansDScribeConstants.MyPlansCardCTA.Value.RESORT_OLCI_COMPLETE)) {
                            }
                            break;
                        default:
                            continue;
                    }
                    this.resortCardCTAs.add(new CardCTA(cardCtaDto.getMessage(), cardCtaDto.getDisplayMessageCheckmark(), cardCtaDto.getPrimaryCTAAction(), cardCtaDto.getPrimaryCTATitle(), cardCtaDto.getValue()));
                }
            }
            Unit unit4 = Unit.INSTANCE;
        }
        if (myPlansDTO != null && (ctas = myPlansDTO.getCtas()) != null) {
            for (MyPlansDTO.CTADTO ctadto : ctas) {
                String value6 = ctadto.getValue();
                if (Intrinsics.areEqual(value6, MyPlansDScribeConstants.PARTY_NOT_ONBOARDED)) {
                    this.partyNotOnBoardedCTA = new OnBoardingCTA(ctadto.getHeaderText(), ctadto.getActionLinkText(), ctadto.getValue());
                } else if (Intrinsics.areEqual(value6, MyPlansDScribeConstants.PARTY_ONBOARDED)) {
                    this.partyOnBoardedCTA = new OnBoardingCTA(ctadto.getHeaderText(), ctadto.getActionLinkText(), ctadto.getValue());
                }
            }
            Unit unit5 = Unit.INSTANCE;
        }
        if (myPlansDTO == null || (detailScreen = myPlansDTO.getDetailScreen()) == null) {
            return;
        }
        String header = detailScreen.getHeader();
        String headerIcon = detailScreen.getHeaderIcon();
        String bottomCTAIcon = detailScreen.getBottomCTAIcon();
        String bottomCTATitle = detailScreen.getBottomCTATitle();
        String bottomCTAAccessibility = detailScreen.getBottomCTAAccessibility();
        String bottomCTAAnalytics = detailScreen.getBottomCTAAnalytics();
        MyPlansDTO.DetailDescriptionDTO firstDescription = detailScreen.getFirstDescription();
        String title = firstDescription != null ? firstDescription.getTitle() : null;
        MyPlansDTO.DetailDescriptionDTO firstDescription2 = detailScreen.getFirstDescription();
        ExpeditedAccessDescription expeditedAccessDescription = new ExpeditedAccessDescription(title, firstDescription2 != null ? firstDescription2.getAccessibility() : null);
        MyPlansDTO.DetailDescriptionDTO secondDescription = detailScreen.getSecondDescription();
        String title2 = secondDescription != null ? secondDescription.getTitle() : null;
        MyPlansDTO.DetailDescriptionDTO secondDescription2 = detailScreen.getSecondDescription();
        ExpeditedAccessDescription expeditedAccessDescription2 = new ExpeditedAccessDescription(title2, secondDescription2 != null ? secondDescription2.getAccessibility() : null);
        MyPlansDTO.DetailDescriptionDTO partyTitle = detailScreen.getPartyTitle();
        String title3 = partyTitle != null ? partyTitle.getTitle() : null;
        MyPlansDTO.DetailDescriptionDTO partyTitle2 = detailScreen.getPartyTitle();
        ExpeditedAccessDescription expeditedAccessDescription3 = new ExpeditedAccessDescription(title3, partyTitle2 != null ? partyTitle2.getAccessibility() : null);
        String cancelCTATitle = detailScreen.getCancelCTATitle();
        String cancelCTAIcon = detailScreen.getCancelCTAIcon();
        String cancelCTADeeplink = detailScreen.getCancelCTADeeplink();
        String cancelCTAAccessibility = detailScreen.getCancelCTAAccessibility();
        String cancelCTAAnalytics = detailScreen.getCancelCTAAnalytics();
        String modifyCTATitle = detailScreen.getModifyCTATitle();
        String modifyCTAIcon = detailScreen.getModifyCTAIcon();
        String modifyCTADeeplink = detailScreen.getModifyCTADeeplink();
        String modifyCTAGatewayDeeplink = detailScreen.getModifyCTAGatewayDeeplink();
        String modifyPlanMinAppVersion = detailScreen.getModifyPlanMinAppVersion();
        String modifyCTAAccessibility = detailScreen.getModifyCTAAccessibility();
        String modifyCTAAnalytics = detailScreen.getModifyCTAAnalytics();
        String redeemButtonTitle = detailScreen.getRedeemButtonTitle();
        String redeemButtonDeeplink = detailScreen.getRedeemButtonDeeplink();
        String redeemButtonAccessibility = detailScreen.getRedeemButtonAccessibility();
        String redeemButtonAnalytics = detailScreen.getRedeemButtonAnalytics();
        String ticketIcon = detailScreen.getTicketIcon();
        String passIcon = detailScreen.getPassIcon();
        String specialEventIcon = detailScreen.getSpecialEventIcon();
        List<MyPlansDTO.LLCTADTO> lightningLaneBottomCTADeeplink = detailScreen.getLightningLaneBottomCTADeeplink();
        if (lightningLaneBottomCTADeeplink != null) {
            List<MyPlansDTO.LLCTADTO> list = lightningLaneBottomCTADeeplink;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                MyPlansDTO.LLCTADTO llctadto = (MyPlansDTO.LLCTADTO) it.next();
                arrayList.add(TuplesKt.to(llctadto.getType(), llctadto.getDeeplink()));
            }
            map = MapsKt.toMap(arrayList);
        }
        this.expeditedAccessDetails = new ExpeditedAccessDetails(header, headerIcon, bottomCTAIcon, bottomCTATitle, bottomCTAAccessibility, bottomCTAAnalytics, expeditedAccessDescription, expeditedAccessDescription2, expeditedAccessDescription3, cancelCTATitle, cancelCTAIcon, cancelCTADeeplink, cancelCTAAccessibility, cancelCTAAnalytics, modifyCTATitle, modifyCTAIcon, modifyCTADeeplink, modifyCTAGatewayDeeplink, modifyCTAAccessibility, modifyCTAAnalytics, modifyPlanMinAppVersion, redeemButtonTitle, redeemButtonDeeplink, redeemButtonAccessibility, redeemButtonAnalytics, ticketIcon, passIcon, specialEventIcon, map);
        Unit unit6 = Unit.INSTANCE;
    }

    private final g<MyPlansDTO> getMyPlansDocument() {
        w wVar = this.dashDB;
        return wVar.getDocument(wVar.getDocumentMetaId(DOC_MY_PLANS_ID, this.myPlansChannel), MyPlansDTO.class, (b0) null);
    }

    private final ArrayList<CardConfig> parseCardConfigs(MyPlansDTO dto) {
        List<MyPlansDTO.CardDTO> cards;
        CBMedia cBMedia;
        CBMedia cBMedia2;
        ArrayList<CardConfig> arrayList = new ArrayList<>();
        if (dto != null && (cards = dto.getCards()) != null) {
            for (MyPlansDTO.CardDTO cardDTO : cards) {
                List<MyPlansDTO.CardSubtypeDTO> subtypes = cardDTO.getSubtypes();
                if (subtypes != null) {
                    for (MyPlansDTO.CardSubtypeDTO cardSubtypeDTO : subtypes) {
                        List<MyPlansDTO.MediaDTO> media = cardSubtypeDTO.getMedia();
                        CBMedia cBMedia3 = null;
                        if (media != null) {
                            CBMedia cBMedia4 = null;
                            for (MyPlansDTO.MediaDTO mediaDTO : media) {
                                CBMediaType cBMediaType = CBMediaType.ICON_HEADER;
                                if (Intrinsics.areEqual(cBMediaType.getValue(), mediaDTO.getId())) {
                                    cBMedia4 = new CBMedia(mediaDTO.getId(), mediaDTO.getUrl());
                                } else if (Intrinsics.areEqual(cBMediaType.getValue(), mediaDTO.getId())) {
                                    cBMedia3 = new CBMedia(mediaDTO.getId(), mediaDTO.getUrl());
                                }
                            }
                            cBMedia2 = cBMedia3;
                            cBMedia = cBMedia4;
                        } else {
                            cBMedia = null;
                            cBMedia2 = null;
                        }
                        arrayList.add(new CardConfig(cardDTO.getType(), cardSubtypeDTO.getValue(), cardSubtypeDTO.getHeader(), cardSubtypeDTO.getDetailText(), cBMedia, cBMedia2, null, 64, null));
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    public void addDocumentChangeListener(@Nullable DScribeConfigListener listener) {
        this.listener = listener;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getAttractionCardConfig() {
        return this.attractionCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public MyPlansDTO.ServicesDTO.CacheExpirationTimes getCacheExpirationTimes() {
        MyPlansDTO.ServicesDTO servicesDTO = this.services;
        if (servicesDTO != null) {
            return servicesDTO.getCacheExpirationTimes();
        }
        return null;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @NotNull
    public List<CardConfig> getCardConfigurations() {
        g<MyPlansDTO> myPlansDocument = getMyPlansDocument();
        return parseCardConfigs(myPlansDocument != null ? (MyPlansDTO) CollectionsKt.firstOrNull(myPlansDocument) : null);
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @NotNull
    public String getCompleteChannelName() {
        String completeName = this.myPlansChannel.getCompleteName();
        Intrinsics.checkNotNullExpressionValue(completeName, "getCompleteName(...)");
        return completeName;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    /* JADX INFO: renamed from: getDASCardConfig, reason: from getter */
    public CardConfig getDasCardConfig() {
        return this.dasCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getDineCardConfig() {
        return this.dineCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    /* JADX INFO: renamed from: getEADetailsConfig, reason: from getter */
    public ExpeditedAccessDetails getExpeditedAccessDetails() {
        return this.expeditedAccessDetails;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    /* JADX INFO: renamed from: getEECCardConfig, reason: from getter */
    public CardConfig getEecCardConfig() {
        return this.eecCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    /* JADX INFO: renamed from: getFDSCardConfig, reason: from getter */
    public CardConfig getFdsCardConfig() {
        return this.fdsCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getFastPassNonStdCardConfig() {
        return this.fastPassNonStdCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getFastPassStdCardConfig() {
        return this.fastPassStdCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getGenieFlexCardConfig() {
        return this.genieFlexCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getGenieStdCardConfig() {
        return this.genieStdCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public List<MyPlansDTO.HeaderDTO> getHeadersByItineraryOverrideHeaderType(@Nullable OverrideHeaderType overrideHeaderType) {
        List<MyPlansDTO.HeaderDTO> overrideHeaders;
        MyPlansDTO.ServicesDTO servicesDTO = this.services;
        if (servicesDTO == null || (overrideHeaders = servicesDTO.getOverrideHeaders()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : overrideHeaders) {
            if (Intrinsics.areEqual(((MyPlansDTO.HeaderDTO) obj).getType(), overrideHeaderType != null ? overrideHeaderType.getValue() : null)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toMutableList(arrayList);
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getLineEntitlementCardConfig() {
        return this.lineEntitlementCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getLrtCardConfig() {
        return this.lrtCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    /* JADX INFO: renamed from: getMyPlansScreenName, reason: from getter */
    public String getMyPlansLandingScreenName() {
        return this.myPlansLandingScreenName;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public String getNoPlansDescriptionText() {
        return this.noPlansDescriptionText;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getNoteCardConfig() {
        return this.noteCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public List<MyPlansDTO.HeaderDTO> getOverrideHeaders() {
        List<MyPlansDTO.HeaderDTO> overrideHeaders;
        MyPlansDTO.ServicesDTO servicesDTO = this.services;
        if (servicesDTO == null || (overrideHeaders = servicesDTO.getOverrideHeaders()) == null) {
            return null;
        }
        return CollectionsKt.toMutableList(overrideHeaders);
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getParkPassCardConfig() {
        return this.parkPassCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    /* JADX INFO: renamed from: getParkPassDeeplink, reason: from getter */
    public String getParkPassDetailDeeplink() {
        return this.parkPassDetailDeeplink;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public Intent getParkPassDetailIntent() {
        try {
            String parkPassDetailDeeplink = getParkPassDetailDeeplink();
            if (parkPassDetailDeeplink != null && !StringsKt.isBlank(parkPassDetailDeeplink)) {
                return new Intent("android.intent.action.VIEW", Uri.parse(parkPassDetailDeeplink));
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getParkPassFromOpenCardConfig() {
        return this.parkPassFromOpenCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getParkPassOtherCardConfig() {
        return this.parkPassOtherCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getParkPassToCloseCardConfig() {
        return this.parkPassToCloseCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public OnBoardingCTA getPartyNotOnBoardedCTA() {
        return this.partyNotOnBoardedCTA;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public OnBoardingCTA getPartyOnBoardedCTA() {
        return this.partyOnBoardedCTA;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    /* JADX INFO: renamed from: getQSRCardConfig, reason: from getter */
    public CardConfig getQsrCardConfig() {
        return this.qsrCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    /* JADX INFO: renamed from: getRDSCardConfig, reason: from getter */
    public CardConfig getRdsCardConfig() {
        return this.rdsCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getReminderCardConfig() {
        return this.reminderCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @NotNull
    public List<CardCTA> getResortCardCTAs() {
        return this.resortCardCTAs;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getResortCardConfig() {
        return this.resortCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getResortTruncatedCardConfig() {
        return this.resortTruncatedCardConfig;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @NotNull
    public String getString(@Nullable String key) {
        Map<String, String> map = this.stringsMap;
        String str = map != null ? map.get(key) : null;
        return str == null ? ItineraryCacheAnalyticsUtils.EMPTY_FIELD : str;
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @NotNull
    public String getStringFormatted(@Nullable String key, @NotNull Object... formatArgs) {
        Intrinsics.checkNotNullParameter(formatArgs, "formatArgs");
        Map<String, String> map = this.stringsMap;
        String str = map != null ? map.get(key) : null;
        if (str == null) {
            str = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        if (str.length() <= 0) {
            return str;
        }
        if (formatArgs.length == 0) {
            return str;
        }
        try {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Object[] objArrCopyOf = Arrays.copyOf(formatArgs, formatArgs.length);
            String str2 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        } catch (Exception unused) {
            return str;
        }
    }

    @Override // com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository
    @Nullable
    public CardConfig getWaterParkBenefitCardConfig() {
        return this.waterParkBenefitCardConfig;
    }
}
