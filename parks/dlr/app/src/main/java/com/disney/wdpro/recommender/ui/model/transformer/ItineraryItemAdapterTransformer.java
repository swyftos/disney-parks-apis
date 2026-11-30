package com.disney.wdpro.recommender.ui.model.transformer;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.lifecycle.r0;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.commons.j;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel;
import com.disney.wdpro.facility.model.DeepLinkDetail;
import com.disney.wdpro.facility.model.DeepLinks;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.itinerary_cache.couchbase.DashboardCardCTA;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansDashboardRepository;
import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryIndicatorData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryPlanTypeData;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.model.MediaType;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinBooleanType;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.VQStringType;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import com.disney.wdpro.recommender.core.utils.RecommenderImageUtils;
import com.disney.wdpro.recommender.core.utils.RecommenderIndicatorType;
import com.disney.wdpro.recommender.core.utils.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.core.utils.RecommenderItineraryUtilsKt;
import com.disney.wdpro.recommender.core.utils.StringUtils;
import com.disney.wdpro.recommender.core.utils.VQTypeEnum;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.disney.wdpro.recommender.domain.usecases.RecommenderVQStatusUseCase;
import com.disney.wdpro.recommender.services.RecommenderEnvironment;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.DateTimeRange;
import com.disney.wdpro.recommender.services.model.EAExperience;
import com.disney.wdpro.recommender.services.model.IItinerary;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.ItineraryQueuePosition;
import com.disney.wdpro.recommender.services.model.NextAvailEAExperience;
import com.disney.wdpro.recommender.services.model.OLCIEligibilityStatus;
import com.disney.wdpro.recommender.services.model.ParkPassTicketCount;
import com.disney.wdpro.recommender.services.model.Queue;
import com.disney.wdpro.recommender.services.model.QueueBoardingGroupType;
import com.disney.wdpro.recommender.services.model.Resort;
import com.disney.wdpro.recommender.services.model.ResortCheckInStatus;
import com.disney.wdpro.recommender.ui.ktx.ItineraryItemExtensionKt;
import com.disney.wdpro.recommender.ui.utils.SubMenuType;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.manual_enter_barcode.ManualEnterCodeViewModel;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.resort_dlr.AccommodationStatus;
import com.disney.wdpro.support.dashboard.Action;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.l;
import yn.z;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000È\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 ö\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002ö\u0001BE\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010\"\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010#J=\u0010*\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00022\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u0019H\u0002¢\u0006\u0004\b*\u0010+J%\u0010,\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00022\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0%H\u0002¢\u0006\u0004\b,\u0010-J;\u00102\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b4\u00105J\u001f\u00106\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b6\u00105J+\u00108\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00022\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0019H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010<\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b<\u0010=J-\u0010A\u001a\u0004\u0018\u0001002\u0006\u0010?\u001a\u00020>2\u0006\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\bA\u0010BJ/\u0010D\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00022\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010%H\u0002¢\u0006\u0004\bD\u0010EJ#\u0010I\u001a\u00020H2\u0006\u0010G\u001a\u00020F2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\bI\u0010JJA\u0010Q\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00022\f\u0010L\u001a\b\u0012\u0004\u0012\u00020K0%2\u0006\u0010M\u001a\u00020\u00172\b\u0010N\u001a\u0004\u0018\u00010\u00142\b\u0010P\u001a\u0004\u0018\u00010OH\u0002¢\u0006\u0004\bQ\u0010RJ!\u0010S\u001a\u0004\u0018\u00010\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020O2\u0006\u0010U\u001a\u00020\tH\u0002¢\u0006\u0004\bV\u0010WJ\u001f\u0010X\u001a\u00020\u001b2\u0006\u0010U\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\bX\u0010YJM\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140a2\u0006\u0010Z\u001a\u00020\u00192\u0006\u0010[\u001a\u00020\u00192\u0006\u0010\\\u001a\u00020\u00142\u0006\u0010]\u001a\u00020\u00142\u0006\u0010^\u001a\u00020\u00142\b\u0010`\u001a\u0004\u0018\u00010_H\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\u00192\u0006\u0010d\u001a\u00020>H\u0002¢\u0006\u0004\be\u0010fJ\u0017\u0010g\u001a\u00020\u00192\u0006\u0010d\u001a\u00020>H\u0002¢\u0006\u0004\bg\u0010fJ-\u0010k\u001a\u0010\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020j\u0018\u00010a2\u0006\u0010i\u001a\u00020h2\u0006\u00107\u001a\u00020\u0014H\u0002¢\u0006\u0004\bk\u0010lJ!\u0010n\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010m\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\bn\u0010=J!\u0010o\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010m\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\bo\u0010=JE\u0010p\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010m\u001a\u0004\u0018\u00010\u00022\f\u0010L\u001a\b\u0012\u0004\u0012\u00020K0%2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.2\b\b\u0002\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\bp\u0010qJ7\u0010s\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u00022\f\u0010r\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\bs\u0010tJ1\u0010{\u001a\u00020\u00142\b\u0010v\u001a\u0004\u0018\u00010u2\u0006\u0010w\u001a\u00020\u00142\u0006\u0010x\u001a\u00020\u00142\u0006\u0010z\u001a\u00020yH\u0002¢\u0006\u0004\b{\u0010|J;\u0010}\u001a\u0004\u0018\u00010\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010Z\u001a\u00020\u00192\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010%H\u0016¢\u0006\u0004\b}\u0010~J*\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f2\u0006\u0010?\u001a\u00020>2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\u0014¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J$\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u007f2\b\u0010\u0083\u0001\u001a\u00030\u0082\u00012\u0006\u0010@\u001a\u00020\u0014¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J3\u0010\u0087\u0001\u001a\u00020H2\u0007\u0010\u0086\u0001\u001a\u00020\u00192\b\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010%¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001JR\u0010\u008f\u0001\u001a\t\u0012\u0005\u0012\u00030\u008e\u00010\b2\u0007\u0010\u0089\u0001\u001a\u00020O2\t\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00142\u0006\u0010M\u001a\u00020\u00032\t\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00142\t\b\u0002\u0010\u008c\u0001\u001a\u00020\u00192\u0007\u0010\u008d\u0001\u001a\u00020\u0014¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010\u0091\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010\u0092\u0001R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\u000f\n\u0005\b\n\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010\u0096\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010\u0097\u0001R\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010\u0098\u0001R2\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0006@\u0006X\u0087.¢\u0006 \n\u0006\b\u009a\u0001\u0010\u009b\u0001\u0012\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010£\u0001\u001a\u00030¢\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R*\u0010ª\u0001\u001a\u00030©\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R*\u0010±\u0001\u001a\u00030°\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R*\u0010¸\u0001\u001a\u00030·\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R*\u0010¿\u0001\u001a\u00030¾\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001\"\u0006\bÃ\u0001\u0010Ä\u0001R*\u0010Æ\u0001\u001a\u00030Å\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001R*\u0010Í\u0001\u001a\u00030Ì\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001R*\u0010Ô\u0001\u001a\u00030Ó\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÔ\u0001\u0010Õ\u0001\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R*\u0010Û\u0001\u001a\u00030Ú\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÛ\u0001\u0010Ü\u0001\u001a\u0006\bÝ\u0001\u0010Þ\u0001\"\u0006\bß\u0001\u0010à\u0001R*\u0010â\u0001\u001a\u00030á\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bâ\u0001\u0010ã\u0001\u001a\u0006\bä\u0001\u0010å\u0001\"\u0006\bæ\u0001\u0010ç\u0001R*\u0010é\u0001\u001a\u00030è\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bé\u0001\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001\"\u0006\bí\u0001\u0010î\u0001R1\u0010ï\u0001\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bï\u0001\u0010\u0093\u0001\u001a\u0006\bð\u0001\u0010\u0095\u0001\"\u0006\bñ\u0001\u0010ò\u0001R\u001f\u0010ó\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140%8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0001\u0010\u0093\u0001R\u0019\u0010ô\u0001\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001¨\u0006÷\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemAdapterTransformer;", "Lcom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemTransformer;", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "guests", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "entryPoint", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Ljava/util/List;Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;)V", "itineraryItem", "", "determineActualStandbyItemType", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)Ljava/lang/String;", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;", "builder", "", "forDashboard", "", "updateDLRParkPass", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;Z)V", "Lcom/disney/wdpro/itinerary_cache/couchbase/DashboardCardCTA;", "cta", "Lcom/disney/wdpro/recommender/services/model/Resort;", "resort", "dlrResortUnlockDoorSetup", "(Lcom/disney/wdpro/itinerary_cache/couchbase/DashboardCardCTA;Lcom/disney/wdpro/recommender/services/model/Resort;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;)V", "itineraryType", "", "Lcom/disney/wdpro/recommender/ui/utils/SubMenuType;", "submenus", "isPreArrival", "hasPrimaryCTA", "populateSubmenuTypes", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Ljava/util/List;ZZ)V", "addSwapRecommendationIfRequired", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Ljava/util/List;)V", "Lcom/disney/wdpro/facility/model/Facility;", ScanAndGoApiPathConstants.PATH_FACILITY, "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryPlanTypeData;", "planType", "buildAudioTour", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/facility/model/Facility;Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryPlanTypeData;)V", "builderTypicalItemTemplate", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;)V", "builderBaseItemTemplate", RecommenderServiceConstants.PARK_ID, "decorateAddToMustDoCTA", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Ljava/lang/String;)V", "canCheckAvailabilityEEC", "()Z", "decorateEECCheckAvailabilityCTA", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)V", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ItemType;", "type", "sourceId", "builderPlanTemplate", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ItemType;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryPlanTypeData;", "itineraryCacheItems", "checkIfFNFDisabled", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Ljava/util/List;)V", "Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "nextAvailEA", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;", "generateGeniePlusFooter", "(Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;Ljava/lang/String;)Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;", "Lcom/disney/wdpro/recommender/core/model/SList1$Builder;", "sListItems", "uiRecommenderItem", "searchTime", "", "searchWindow", "setSListBuildersForItineraryItem", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Ljava/util/List;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;Ljava/lang/String;Ljava/lang/Integer;)V", "getSelectedGuest", "(Ljava/util/List;)Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "guest", "getNumberOfAPForParks", "(Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;)I", "addDetailsToDLRParkReservaton", "(Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;)V", "isFuturePlan", "isForDashboard", "startDate", RecommenderServiceConstants.START_TIME, RecommenderServiceConstants.END_TIME, "Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ParkPassSlot;", "slot", "Lkotlin/Pair;", "getTitleAndDescriptionForWDWParkPasses", "(ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ParkPassSlot;)Lkotlin/Pair;", "itemType", "isExceptionGroup", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ItemType;)Z", "isNotExceptionGroup", "Ljava/util/Date;", RecommenderServiceConstants.DATE, "", "getParkHours", "(Ljava/util/Date;Ljava/lang/String;)Lkotlin/Pair;", ScanAndGoApiPathConstants.PATH_ITEM, "assignBuilderStartAndEndDates", "assignPriorityLevel", "configureAnalytics", "(Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Ljava/util/List;Lcom/disney/wdpro/facility/model/Facility;Z)V", "submenuTypes", "populateVQElements", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Ljava/util/List;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;Z)Ljava/lang/String;", "Lcom/disney/wdpro/recommender/services/model/ItineraryQueuePosition;", "vqPosition", "currentStatusDescription", "vqContentId", "Lcom/disney/wdpro/recommender/core/utils/VQTypeEnum;", "vqTypeEnum", "updateVQStatusDescriptionBoardingGroupInfo", "(Lcom/disney/wdpro/recommender/services/model/ItineraryQueuePosition;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/recommender/core/utils/VQTypeEnum;)Ljava/lang/String;", "transform", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;ZZLjava/util/List;)Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "genDeepLinkFromPlan", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem$ItemType;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$Builder;Ljava/lang/String;)Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "Lcom/disney/wdpro/recommender/core/themer/MerlinStringType;", "merlinStringType", "genDeepLinkFromMerlinString", "(Lcom/disney/wdpro/recommender/core/themer/MerlinStringType;Ljava/lang/String;)Lcom/disney/wdpro/aligator/DeepLinkNavigationEntry;", "isCurrentPark", "generateFriendsAndFamilyFooter", "(ZLcom/disney/wdpro/recommender/services/model/ItineraryItem;Ljava/util/List;)Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem$StatusInfo;", ScanAndGoApiPathConstants.PATH_ORDER, "sectionOverrideText", "typeOverride", "isMustDos", "partySize", "Lcom/disney/wdpro/recommender/core/model/SList1;", "generateSListItemsForItineraryItem", "(ILjava/lang/String;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;Ljava/lang/String;ZLjava/lang/String;)Ljava/util/List;", "Landroid/content/Context;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Ljava/util/List;", "getGuests", "()Ljava/util/List;", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "getSharedPreferences$annotations", "()V", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "setDateTimeUtils", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "getAnalyticsUtils", "()Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "setAnalyticsUtils", "(Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "setDestinationCode", "(Lcom/disney/wdpro/service/business/DestinationCode;)V", "Lyn/z;", "mealPeriodRepository", "Lyn/z;", "getMealPeriodRepository", "()Lyn/z;", "setMealPeriodRepository", "(Lyn/z;)V", "Lcom/disney/wdpro/commons/j;", "commonsEnvironment", "Lcom/disney/wdpro/commons/j;", "getCommonsEnvironment", "()Lcom/disney/wdpro/commons/j;", "setCommonsEnvironment", "(Lcom/disney/wdpro/commons/j;)V", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/f;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/f;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;", "myPlansDashboardRepository", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;", "getMyPlansDashboardRepository", "()Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;", "setMyPlansDashboardRepository", "(Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDashboardRepository;)V", "Lcom/disney/wdpro/recommender/services/RecommenderEnvironment;", "resortHybridEnvironment", "Lcom/disney/wdpro/recommender/services/RecommenderEnvironment;", "getResortHybridEnvironment", "()Lcom/disney/wdpro/recommender/services/RecommenderEnvironment;", "setResortHybridEnvironment", "(Lcom/disney/wdpro/recommender/services/RecommenderEnvironment;)V", "Lcom/disney/wdpro/recommender/domain/usecases/RecommenderVQStatusUseCase;", "recommenderVQStatusUseCase", "Lcom/disney/wdpro/recommender/domain/usecases/RecommenderVQStatusUseCase;", "getRecommenderVQStatusUseCase", "()Lcom/disney/wdpro/recommender/domain/usecases/RecommenderVQStatusUseCase;", "setRecommenderVQStatusUseCase", "(Lcom/disney/wdpro/recommender/domain/usecases/RecommenderVQStatusUseCase;)V", "vqExistingQueueIds", "getVqExistingQueueIds", "setVqExistingQueueIds", "(Ljava/util/List;)V", "vqReminderParks", "shouldHideAdditionalParkPass", "Z", "Companion", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItineraryItemAdapterTransformer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryItemAdapterTransformer.kt\ncom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemAdapterTransformer\n+ 2 DateTimeUtils.kt\ncom/disney/wdpro/recommender/core/utils/DateTimeUtilsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,4030:1\n85#2,2:4031\n85#2,2:4033\n2756#3:4035\n669#3,11:4038\n669#3,11:4049\n669#3,11:4060\n669#3,11:4071\n669#3,11:4082\n669#3,11:4093\n774#3:4104\n865#3,2:4105\n1869#3,2:4107\n774#3:4109\n865#3,2:4110\n1869#3:4112\n1869#3,2:4113\n1870#3:4115\n295#3,2:4116\n1761#3,3:4128\n1761#3,3:4131\n774#3:4134\n865#3,2:4135\n295#3,2:4137\n1878#3,3:4139\n1878#3,3:4142\n1869#3,2:4145\n1869#3,2:4147\n1869#3,2:4149\n295#3,2:4151\n1869#3:4157\n295#3,2:4158\n1870#3:4160\n1#4:4036\n1#4:4037\n3919#5:4118\n4434#5,2:4119\n11561#5:4153\n11896#5,3:4154\n536#6:4121\n521#6,6:4122\n*S KotlinDebug\n*F\n+ 1 ItineraryItemAdapterTransformer.kt\ncom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemAdapterTransformer\n*L\n915#1:4031,2\n927#1:4033,2\n935#1:4035\n1211#1:4038,11\n1245#1:4049,11\n1260#1:4060,11\n1279#1:4071,11\n1285#1:4082,11\n1289#1:4093,11\n1896#1:4104\n1896#1:4105,2\n1896#1:4107,2\n2009#1:4109\n2009#1:4110,2\n2009#1:4112\n2010#1:4113,2\n2009#1:4115\n2263#1:4116,2\n2949#1:4128,3\n2976#1:4131,3\n2979#1:4134\n2979#1:4135,2\n3142#1:4137,2\n3191#1:4139,3\n3218#1:4142,3\n3251#1:4145,2\n3266#1:4147,2\n3284#1:4149,2\n3433#1:4151,2\n3690#1:4157\n3691#1:4158,2\n3690#1:4160\n935#1:4036\n2277#1:4118\n2277#1:4119,2\n3688#1:4153\n3688#1:4154,3\n2855#1:4121\n2855#1:4122,6\n*E\n"})
public final class ItineraryItemAdapterTransformer extends ItineraryItemTransformer<ItineraryItem, UIRecommenderItem> {

    @NotNull
    private static final String BRACKETS_FACILITY_ID = "[facilityId]";

    @NotNull
    private static final String BRACKETS_FACILITY_NAME = "[facilityName]";

    @NotNull
    private static final String BRACKETS_INTERESTS = "[interests]";

    @NotNull
    private static final String BRACKETS_POSITION_ID_HASH = "[positionIdHash]";

    @NotNull
    private static final String BRACKETS_SOURCE_ID = "[sourceId]";

    @NotNull
    private static final String DISPLAY_DATE = "displayDate";

    @NotNull
    private static final String MULTIPLE = "multiple";

    @NotNull
    private static final String REDEEM_DEEP_LINK = "mdx://virtualqueue/redeem?positionIdHash=[hash]";

    @NotNull
    private static final String SOME_INVALID_STATE = "someInvalidState";

    @NotNull
    private static final String TYPE_ACTIVITY_SUFFIX = ";type=ACTIVITY";

    @NotNull
    private static final String UTF_8 = "utf-8";

    @NotNull
    private static final String ZERO_STRING = "0";

    @Inject
    public AnalyticsUtils analyticsUtils;

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;

    @Inject
    public f authenticationManager;

    @Inject
    public j commonsEnvironment;

    @NotNull
    private final Context context;

    @NotNull
    private final o crashHelper;

    @Inject
    public DateTimeUtils dateTimeUtils;

    @Inject
    public DestinationCode destinationCode;

    @Nullable
    private final RecommenderEntryPoint entryPoint;

    @Inject
    public FacilityManager facilityManager;

    @Nullable
    private final List<ILinkedGuest> guests;

    @Inject
    public z mealPeriodRepository;

    @Inject
    public MyPlansDashboardRepository myPlansDashboardRepository;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @Inject
    public RecommenderVQStatusUseCase recommenderVQStatusUseCase;

    @Inject
    public RecommenderEnvironment resortHybridEnvironment;

    @Inject
    public SharedPreferences sharedPreferences;
    private boolean shouldHideAdditionalParkPass;

    @Nullable
    private final OldOnboardingViewModel viewModel;

    @Nullable
    private List<String> vqExistingQueueIds;

    @NotNull
    private List<String> vqReminderParks;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\rR\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\rR\u0014\u0010\u0014\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u0014\u0010\u0015\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\rR\u0014\u0010\u0017\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\rR\u0014\u0010\u0018\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemAdapterTransformer$Companion;", "", "<init>", "()V", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/commons/x;", "time", "", "getVQProgressState", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Lcom/disney/wdpro/commons/x;)I", "", "MULTIPLE", "Ljava/lang/String;", "DISPLAY_DATE", "BRACKETS_SOURCE_ID", "BRACKETS_FACILITY_ID", "BRACKETS_FACILITY_NAME", "BRACKETS_INTERESTS", "BRACKETS_POSITION_ID_HASH", "TYPE_ACTIVITY_SUFFIX", "SOME_INVALID_STATE", "UTF_8", "REDEEM_DEEP_LINK", "ZERO_STRING", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVQProgressState(@NotNull ItineraryItem item, @NotNull x time) {
            Integer progress;
            Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
            Intrinsics.checkNotNullParameter(time, "time");
            ItineraryQueuePosition vqPosition = item.getVqPosition();
            int iIntValue = (vqPosition == null || (progress = vqPosition.getProgress()) == null) ? -1 : progress.intValue();
            ItineraryQueuePosition vqPosition2 = item.getVqPosition();
            boolean zIsSummonedState = vqPosition2 != null ? RecommenderItineraryUtilsKt.isSummonedState(vqPosition2) : false;
            if (RecommenderItineraryUtils.Companion.determineVQTypeEnum(item) == VQTypeEnum.Expired) {
                return -1;
            }
            if (zIsSummonedState) {
                return 5;
            }
            if (iIntValue < 0) {
                return -1;
            }
            if (iIntValue >= 0 && iIntValue < 25) {
                return 1;
            }
            if (25 > iIntValue || iIntValue >= 50) {
                return (50 > iIntValue || iIntValue >= 75) ? 4 : 3;
            }
            return 2;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;

        static {
            int[] iArr = new int[VQTypeEnum.values().length];
            try {
                iArr[VQTypeEnum.UpcomingMultiple.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VQTypeEnum.UpcomingSingle.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VQTypeEnum.Summoned.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VQTypeEnum.Backup.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VQTypeEnum.InQueue.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VQTypeEnum.Expired.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VQTypeEnum.Released.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[VQTypeEnum.OpenSingle.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[VQTypeEnum.OpenMultiple.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ItineraryItem.ItemType.values().length];
            try {
                iArr2[ItineraryItem.ItemType.WUDP.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[ItineraryItem.ItemType.EEC.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[ItineraryItem.ItemType.NDRE.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[ItineraryItem.ItemType.RESORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[ItineraryItem.ItemType.DINE_PACKAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[ItineraryItem.ItemType.TSR.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[ItineraryItem.ItemType.VQ.ordinal()] = 7;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[ItineraryItem.ItemType.STANDBY.ordinal()] = 8;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[ItineraryItem.ItemType.MO.ordinal()] = 9;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[ItineraryItem.ItemType.MOR.ordinal()] = 10;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[ItineraryItem.ItemType.EA.ordinal()] = 11;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[ItineraryItem.ItemType.FLEX_EA.ordinal()] = 12;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[ItineraryItem.ItemType.PERSONAL_SCHEDULE.ordinal()] = 13;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[ItineraryItem.ItemType.PP.ordinal()] = 14;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[ItineraryItem.ItemType.NON_STANDARD.ordinal()] = 15;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[ItineraryItem.ItemType.AUDIO_TOUR.ordinal()] = 16;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr2[ItineraryItem.ItemType.QSR.ordinal()] = 17;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr2[ItineraryItem.ItemType.NBI.ordinal()] = 18;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr2[ItineraryItem.ItemType.TSR_R.ordinal()] = 19;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr2[ItineraryItem.ItemType.RA.ordinal()] = 20;
            } catch (NoSuchFieldError unused29) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[DestinationCode.values().length];
            try {
                iArr3[DestinationCode.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused30) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[ItineraryItem.ItemSubType.values().length];
            try {
                iArr4[ItineraryItem.ItemSubType.LRT.ordinal()] = 1;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr4[ItineraryItem.ItemSubType.RDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr4[ItineraryItem.ItemSubType.DAS.ordinal()] = 3;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr4[ItineraryItem.ItemSubType.FDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused34) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[SList1.ItinerarySListType.values().length];
            try {
                iArr5[SList1.ItinerarySListType.RES.ordinal()] = 1;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr5[SList1.ItinerarySListType.TSR.ordinal()] = 2;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr5[SList1.ItinerarySListType.MO.ordinal()] = 3;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr5[SList1.ItinerarySListType.PR.ordinal()] = 4;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr5[SList1.ItinerarySListType.DPP.ordinal()] = 5;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr5[SList1.ItinerarySListType.LL.ordinal()] = 6;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr5[SList1.ItinerarySListType.EA.ordinal()] = 7;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr5[SList1.ItinerarySListType.NSFP.ordinal()] = 8;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr5[SList1.ItinerarySListType.EEXP.ordinal()] = 9;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr5[SList1.ItinerarySListType.AUDIO_TOUR.ordinal()] = 10;
            } catch (NoSuchFieldError unused44) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[ItineraryItem.ParkPassSlot.values().length];
            try {
                iArr6[ItineraryItem.ParkPassSlot.DAILY.ordinal()] = 1;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr6[ItineraryItem.ParkPassSlot.FROM_OPEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr6[ItineraryItem.ParkPassSlot.TO_CLOSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr6[ItineraryItem.ParkPassSlot.OTHER.ordinal()] = 4;
            } catch (NoSuchFieldError unused48) {
            }
            $EnumSwitchMapping$5 = iArr6;
        }
    }

    public /* synthetic */ ItineraryItemAdapterTransformer(Context context, RecommenderThemer recommenderThemer, List list, OldOnboardingViewModel oldOnboardingViewModel, o oVar, RecommenderEntryPoint recommenderEntryPoint, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, recommenderThemer, list, oldOnboardingViewModel, oVar, (i & 32) != 0 ? null : recommenderEntryPoint);
    }

    private final void addDetailsToDLRParkReservaton(ILinkedGuest guest, UIRecommenderItem.Builder builder) {
        String themedString;
        String strValueOf;
        String themedString2;
        r0 r0VarItinerary$recommender_lib_release;
        IItinerary iItinerary;
        List<ItineraryItem> items;
        Facility facilityFindWithId;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        String strValueOf2 = "";
        if (oldOnboardingViewModel == null || (r0VarItinerary$recommender_lib_release = oldOnboardingViewModel.itinerary$recommender_lib_release()) == null || (iItinerary = (IItinerary) r0VarItinerary$recommender_lib_release.getValue()) == null || (items = iItinerary.getItems()) == null) {
            themedString = "";
            strValueOf = themedString;
            themedString2 = strValueOf;
        } else {
            themedString = "";
            strValueOf = themedString;
            themedString2 = strValueOf;
            for (ItineraryItem itineraryItem : items) {
                String[] guestIds = itineraryItem.getGuestIds();
                if (itineraryItem.getItemType() == ItineraryItem.ItemType.PP && guestIds != null && ArraysKt.contains(guestIds, guest.getGuestId())) {
                    ILinkedGuest.Type type = guest.getType();
                    if (Intrinsics.areEqual(type != null ? type.getValue() : null, ILinkedGuest.Type.PASS.getValue())) {
                        int length = guestIds.length;
                        String experienceId = itineraryItem.getExperienceId();
                        if (experienceId != null) {
                            l facilityRepository = getFacilityRepository();
                            String lowerCase = "Theme-park".toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            facilityFindWithId = facilityRepository.findWithId(StringsKt.replace(experienceId, "Theme-park", lowerCase, false));
                        } else {
                            facilityFindWithId = null;
                        }
                        if (strValueOf2.length() == 0) {
                            strValueOf2 = String.valueOf(facilityFindWithId != null ? facilityFindWithId.getName() : null);
                            if (length > 1) {
                                RecommenderThemer recommenderThemer = this.recommenderThemer;
                                themedString = recommenderThemer.getThemedString(recommenderThemer.getString(MerlinStringType.ItineraryGuestCountPlural), MapsKt.mapOf(TuplesKt.to("count", String.valueOf(length))));
                            } else {
                                RecommenderThemer recommenderThemer2 = this.recommenderThemer;
                                themedString = recommenderThemer2.getThemedString(recommenderThemer2.getString(MerlinStringType.ItineraryGuestCountSingle), MapsKt.mapOf(TuplesKt.to("count", String.valueOf(length))));
                            }
                        } else {
                            strValueOf = String.valueOf(facilityFindWithId != null ? facilityFindWithId.getName() : null);
                            if (length > 1) {
                                RecommenderThemer recommenderThemer3 = this.recommenderThemer;
                                themedString2 = recommenderThemer3.getThemedString(recommenderThemer3.getString(MerlinStringType.ItineraryGuestCountPlural), MapsKt.mapOf(TuplesKt.to("count", String.valueOf(length))));
                            } else {
                                RecommenderThemer recommenderThemer4 = this.recommenderThemer;
                                themedString2 = recommenderThemer4.getThemedString(recommenderThemer4.getString(MerlinStringType.ItineraryGuestCountSingle), MapsKt.mapOf(TuplesKt.to("count", String.valueOf(length))));
                            }
                            this.shouldHideAdditionalParkPass = true;
                        }
                    }
                }
            }
        }
        builder.startTimeHeader(strValueOf2);
        builder.startTime(themedString);
        builder.recommendedArrivalHeader(strValueOf);
        builder.recommendedArrivalTime(themedString2);
    }

    private final void addSwapRecommendationIfRequired(ItineraryItem itineraryItem, List<SubMenuType> submenus) {
        Boolean boolIsSwappable = itineraryItem.isSwappable();
        if (boolIsSwappable == null || !boolIsSwappable.booleanValue()) {
            return;
        }
        submenus.add(1, SubMenuType.CHANGE_RECOMMENDATION);
    }

    private final void assignBuilderStartAndEndDates(UIRecommenderItem.Builder builder, ItineraryItem item) {
        if (item != null) {
            HashMap mapDetermineDateTimeRange = RecommenderItineraryUtils.Companion.determineDateTimeRange(item, getTime(), this.crashHelper);
            if ((mapDetermineDateTimeRange != null ? (Date) mapDetermineDateTimeRange.get("startDate") : null) != null) {
                builder.startDate((Date) mapDetermineDateTimeRange.get("startDate"));
            }
            if ((mapDetermineDateTimeRange != null ? (Date) mapDetermineDateTimeRange.get("endDate") : null) != null) {
                builder.endDate((Date) mapDetermineDateTimeRange.get("endDate"));
            }
        }
    }

    private final void assignPriorityLevel(UIRecommenderItem.Builder builder, ItineraryItem item) {
        if (item != null) {
            RecommenderItineraryUtils.Companion companion = RecommenderItineraryUtils.Companion;
            builder.metaTierLevel(companion.determineMetaTierLevel(item, getTime(), this.guests));
            builder.priorityLevel(companion.determinePriorityLevel(item, getTime(), this.guests));
        }
    }

    private final void buildAudioTour(UIRecommenderItem.Builder builder, ItineraryItem itineraryItem, RecommenderThemer recommenderThemer, Facility facility, ItineraryPlanTypeData planType) {
        DeepLinks deepLinks;
        DeepLinkDetail audioExperience;
        String href;
        ItineraryItem.ItemType itemType = itineraryItem.getItemType();
        if (itemType != null) {
            builderPlanTemplate$default(this, itemType, builder, null, 4, null);
            builderTypicalItemTemplate(itineraryItem, builder);
            if (facility != null && (deepLinks = facility.getDeepLinks()) != null && (audioExperience = deepLinks.getAudioExperience()) != null && (href = audioExperience.getHref()) != null) {
                builder.primaryCTA(recommenderThemer.getString(MerlinStringType.ItineraryAudioTourPrimaryCta), new DeepLinkNavigationEntry.b(href).k());
            }
            DateTimeRange arrivalTimeRange = itineraryItem.getArrivalTimeRange();
            String startTime = arrivalTimeRange != null ? arrivalTimeRange.getStartTime() : null;
            if (startTime != null) {
                builder.startTime(startTime);
                builder.recommendedArrivalHeader(recommenderThemer.getString(MerlinStringType.ItinerarySuggestedStartTimeTitle));
                builder.recommendedArrivalTime(startTime);
            }
            if (planType != null) {
                builder.avatarURL(RecommenderImageUtils.Companion.getImageUrl(planType.getDefaultImage(), this.context));
            }
        }
    }

    private final void builderBaseItemTemplate(ItineraryItem itineraryItem, UIRecommenderItem.Builder builder) {
        builder.id(itineraryItem.getId()).itineraryItem(itineraryItem).facilityId(itineraryItem.getExperienceId()).guestList(buildGuestList(itineraryItem, this.guests)).isExistingPlanItem(itineraryItem.isExistingPlanItem()).showRecommendationBackground(!itineraryItem.isExistingPlanItem());
    }

    private final ItineraryPlanTypeData builderPlanTemplate(ItineraryItem.ItemType type, UIRecommenderItem.Builder builder, String sourceId) {
        String imageUrl;
        ItineraryPlanTypeData itineraryPlanType = this.recommenderThemer.getItineraryPlanType(type.getValue());
        if (itineraryPlanType != null) {
            builder.activityType(itineraryPlanType.getTitle()).activityTypeIcon(this.recommenderThemer.getSpannedTextForHtmlChar(itineraryPlanType.getPlanIcon()).toString()).itemType(type.getValue()).activityTypeAccessibilityLabel(this.recommenderThemer.getString(MerlinStringType.ItineraryAccessibilityActivity, MapsKt.mapOf(TuplesKt.to("text", itineraryPlanType.getTitle()))));
            String dashboardImageType = itineraryPlanType.getDashboardImageType();
            if (Intrinsics.areEqual(dashboardImageType, MediaType.LOTTIE_URL.getType())) {
                imageUrl = this.recommenderThemer.getLottieUrl(itineraryPlanType.getDashboardImageUrl());
            } else {
                imageUrl = Intrinsics.areEqual(dashboardImageType, MediaType.IMAGE_URL.getType()) ? this.recommenderThemer.getImageUrl(itineraryPlanType.getDashboardImageUrl()) : "";
            }
            builder.dashboardImageType(dashboardImageType).dashboardImageUrl(imageUrl);
        }
        return itineraryPlanType;
    }

    static /* synthetic */ ItineraryPlanTypeData builderPlanTemplate$default(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, ItineraryItem.ItemType itemType, UIRecommenderItem.Builder builder, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        return itineraryItemAdapterTransformer.builderPlanTemplate(itemType, builder, str);
    }

    private final void builderTypicalItemTemplate(ItineraryItem itineraryItem, UIRecommenderItem.Builder builder) {
        builderBaseItemTemplate(itineraryItem, builder);
    }

    private final boolean canCheckAvailabilityEEC() {
        Integer eecDaysUntilBookingEligible;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        return ((oldOnboardingViewModel == null || (eecDaysUntilBookingEligible = oldOnboardingViewModel.getEecDaysUntilBookingEligible()) == null) ? 0 : eecDaysUntilBookingEligible.intValue()) <= 0;
    }

    private final void checkIfFNFDisabled(UIRecommenderItem.Builder builder, ItineraryItem itineraryItem, List<ItineraryItem> itineraryCacheItems) {
        if (itineraryItem.isFamilyAndFriendsPlan() == null || itineraryCacheItems == null) {
            return;
        }
        List<ItineraryItem> list = itineraryCacheItems;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((ItineraryItem) it.next()).getSourceId(), itineraryItem.getSourceId())) {
                    return;
                }
            }
        }
        ArrayList arrayList = null;
        builder.detailsDeepLinkURL((String) null);
        List submenuTypes = builder.getSubmenuTypes();
        if (submenuTypes != null) {
            arrayList = new ArrayList();
            for (Object obj : submenuTypes) {
                SubMenuType subMenuType = (SubMenuType) obj;
                if (subMenuType != SubMenuType.EXPERIENCE_DETAILS && subMenuType != SubMenuType.RESERVATION_DETAILS) {
                    arrayList.add(obj);
                }
            }
        }
        builder.submenuTypes(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:159:0x0303  */
    /* JADX WARN: Code duplicated, block: B:254:0x04f5  */
    private final void configureAnalytics(UIRecommenderItem.Builder builder, ItineraryItem item, List<SList1.Builder> sListItems, Facility facility, boolean forDashboard) {
        String ancestorThemePark;
        String startTime;
        String strRemoveSpaces;
        int i;
        String strRemoveSpaces2;
        String str;
        Object next;
        ItineraryIndicatorData itineraryIndicatorData;
        DateTimeRange validDateRange;
        String startTime2;
        String strValueOf;
        String strSubstringBefore$default;
        DateTimeRange arrivalTimeRange;
        String startTime3;
        r0 r0VarEarliestBookingTime$recommender_lib_release;
        String str2;
        Date startDate;
        VQTypeEnum vQTypeEnumDetermineVQTypeEnum;
        r0 r0VarHasOnboarded$recommender_lib_release;
        String strSubstringBefore$default2;
        if (item != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_LINK_CATEGORY, "MyDay");
            Boolean multipleParks = item.getMultipleParks();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(multipleParks, bool)) {
                linkedHashMap.put("fastpass.park", MULTIPLE);
            } else {
                Facility facility2 = builder.getFacility();
                if (facility2 != null) {
                    RecommenderThemer recommenderThemer = this.recommenderThemer;
                    String id = facility2.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    ItineraryParkHeaderData itineraryParkHeader = recommenderThemer.getItineraryParkHeader(StringsKt.substringBefore$default(id, ScanAndGoConstantsKt.SEMI_COLON_CHARACTER, (String) null, 2, (Object) null));
                    if ((itineraryParkHeader == null || (ancestorThemePark = itineraryParkHeader.getParkName()) == null) && (ancestorThemePark = facility2.getAncestorThemePark()) == null && (ancestorThemePark = facility2.getAncestorEntertainmentVenue()) == null) {
                        ancestorThemePark = facility2.getAncestorResort();
                    }
                    if (ancestorThemePark != null) {
                    }
                    String ancestorLand = facility2.getAncestorLand();
                    if (ancestorLand != null && !StringsKt.isBlank(ancestorLand)) {
                        String ancestorLand2 = facility2.getAncestorLand();
                        Intrinsics.checkNotNullExpressionValue(ancestorLand2, "getAncestorLand(...)");
                        linkedHashMap.put("entitysubtype", ancestorLand2);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            linkedHashMap.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PAGE_DETAIL_NAME, builder.getName());
            if (!Intrinsics.areEqual(item.getMultipleExperiences(), bool)) {
                String facilityId = builder.getFacilityId();
                if (facilityId == null || (strSubstringBefore$default2 = StringsKt.substringBefore$default(facilityId, RecommenderServiceConstants.FACILITY_ID_SUFFIX, (String) null, 2, (Object) null)) == null) {
                    strSubstringBefore$default2 = "";
                }
                linkedHashMap.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ONESOURCE_ID, strSubstringBefore$default2);
            }
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            String str3 = "GEXP:" + ((oldOnboardingViewModel == null || (r0VarHasOnboarded$recommender_lib_release = oldOnboardingViewModel.hasOnboarded$recommender_lib_release()) == null) ? false : Intrinsics.areEqual(r0VarHasOnboarded$recommender_lib_release.getValue(), bool) ? "Onboarded" : "NotOnboarded") + ScanAndGoConstantsKt.BAR_CHARACTER;
            String itemType = builder.getItemType();
            ItineraryItem.ItemType itemType2 = ItineraryItem.ItemType.VQ;
            if (Intrinsics.areEqual(itemType, itemType2.getValue()) && (vQTypeEnumDetermineVQTypeEnum = RecommenderItineraryUtils.Companion.determineVQTypeEnum(item)) != null) {
                str3 = ((Object) str3) + "VQ:" + vQTypeEnumDetermineVQTypeEnum.name();
                Unit unit2 = Unit.INSTANCE;
            }
            linkedHashMap.put("status", str3);
            String itemType3 = builder.getItemType();
            if (itemType3 != null) {
                ItineraryPlanTypeData itineraryPlanType = this.recommenderThemer.getItineraryPlanType(itemType3);
                if (itineraryPlanType != null) {
                }
                if (builder.isExistingPlanItem()) {
                }
                boolean z = (!forDashboard ? (item.getItemType() != ItineraryItem.ItemType.STANDBY || this.recommenderThemer.getBoolean(MerlinBooleanType.ItineraryEnableDisplayingUpsellForStandby)) && (item.getItemType() != itemType2 || this.recommenderThemer.getBoolean(MerlinBooleanType.ItineraryEnableDisplayingUpsellForVirtualQueue)) : (item.getItemType() != ItineraryItem.ItemType.STANDBY || this.recommenderThemer.getBoolean(MerlinBooleanType.DashboardEnableDisplayingUpsellForStandby)) && (item.getItemType() != itemType2 || this.recommenderThemer.getBoolean(MerlinBooleanType.DashboardEnableDisplayingUpsellForVirtualQueue))) && this.recommenderThemer.getBoolean(MerlinBooleanType.EnableDisplayingUpsell) && item.getUpsell() != null;
                if (Intrinsics.areEqual(itemType3, ItineraryItem.ItemType.EEC.getValue()) || Intrinsics.areEqual(itemType3, ItineraryItem.ItemType.EA.getValue()) || Intrinsics.areEqual(itemType3, ItineraryItem.ItemType.FLEX_EA.getValue()) || Intrinsics.areEqual(itemType3, ItineraryItem.ItemType.MO.getValue()) || z || item.getNextAvailEA() != null) {
                    linkedHashMap.put("discovery.source", "Itinerary");
                }
                Unit unit3 = Unit.INSTANCE;
            }
            String sourceId = item.getSourceId();
            if (sourceId != null) {
            }
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            if (oldOnboardingViewModel2 != null) {
                String strConvertItineraryDateToAnalyticsDate$recommender_lib_release = getAnalyticsUtils().convertItineraryDateToAnalyticsDate$recommender_lib_release(oldOnboardingViewModel2.getItineraryDateOrSelectedDateString$recommender_lib_release());
                int iDetermineSearchWindowDaysFromItineraryDate$recommender_lib_release = getAnalyticsUtils().determineSearchWindowDaysFromItineraryDate$recommender_lib_release(oldOnboardingViewModel2);
                linkedHashMap.put("search.windowdays", String.valueOf(iDetermineSearchWindowDaysFromItineraryDate$recommender_lib_release));
                if (iDetermineSearchWindowDaysFromItineraryDate$recommender_lib_release == 0 && (startDate = builder.getStartDate()) != null) {
                    long time = startDate.getTime();
                    DateTimeUtils dateTimeUtils = getDateTimeUtils();
                    DateTimeUtils dateTimeUtils2 = getDateTimeUtils();
                    TimeZone timeZoneF = getTime().F();
                    Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
                    String serverDate = dateTimeUtils2.formatServerDate(time, RecommenderServiceConstants.ITINERARY_DATE_FORMAT, timeZoneF);
                    DateTimeRange arrivalTimeRange2 = item.getArrivalTimeRange();
                    Integer numDetermineSearchTimeWindowFromStartTime = dateTimeUtils.determineSearchTimeWindowFromStartTime(serverDate, arrivalTimeRange2 != null ? arrivalTimeRange2.getStartTime() : null, this.crashHelper);
                    if (numDetermineSearchTimeWindowFromStartTime != null) {
                    }
                }
                if (builder.getStartDate() != null) {
                    Date startDate2 = builder.getStartDate();
                }
            }
            ItineraryItem.ItemType itemType4 = item.getItemType();
            int i2 = itemType4 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[itemType4.ordinal()];
            if (i2 == 8 || i2 == 15) {
                DateTimeRange experienceTimeRange = item.getExperienceTimeRange();
                if (experienceTimeRange == null || (startTime = experienceTimeRange.getStartTime()) == null) {
                    strRemoveSpaces = null;
                } else {
                    strRemoveSpaces = StringUtils.removeSpaces(startTime);
                    Unit unit4 = Unit.INSTANCE;
                }
            } else if (i2 != 18) {
                if (i2 != 20) {
                    Unit unit5 = Unit.INSTANCE;
                } else {
                    OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
                    if (oldOnboardingViewModel3 != null && (r0VarEarliestBookingTime$recommender_lib_release = oldOnboardingViewModel3.earliestBookingTime$recommender_lib_release()) != null && (str2 = (String) r0VarEarliestBookingTime$recommender_lib_release.getValue()) != null) {
                        try {
                            strRemoveSpaces = StringUtils.removeSpaces(getDateTimeUtils().convertTimeHHmmssToHHmmaa(str2));
                            try {
                                Unit unit6 = Unit.INSTANCE;
                            } catch (Exception e) {
                                e = e;
                                e.getMessage();
                            }
                        } catch (Exception e2) {
                            e = e2;
                            strRemoveSpaces = null;
                        }
                    }
                }
                strRemoveSpaces = null;
            } else {
                DateTimeRange experienceTimeRange2 = item.getExperienceTimeRange();
                if (experienceTimeRange2 == null || (startTime3 = experienceTimeRange2.getStartTime()) == null) {
                    strRemoveSpaces = null;
                } else {
                    strRemoveSpaces = StringUtils.removeSpaces(startTime3);
                    Unit unit7 = Unit.INSTANCE;
                }
            }
            ItineraryItem.ItemType itemType5 = item.getItemType();
            if ((strRemoveSpaces == null || strRemoveSpaces.length() == 0) && (arrivalTimeRange = item.getArrivalTimeRange()) != null) {
                String startTime4 = arrivalTimeRange.getStartTime();
                if (startTime4 != null) {
                    strRemoveSpaces = StringUtils.removeSpaces(startTime4);
                } else if (itemType5 != null && isNotExceptionGroup(itemType5)) {
                    TimeZone timeZoneF2 = getTime().F();
                    Date startDate3 = builder.getStartDate();
                    if (startDate3 != null) {
                        long time2 = startDate3.getTime();
                        DateTimeUtils dateTimeUtils3 = getDateTimeUtils();
                        Intrinsics.checkNotNull(timeZoneF2);
                        strRemoveSpaces = dateTimeUtils3.formatServerDate(time2, "hh:mma", timeZoneF2);
                        Unit unit8 = Unit.INSTANCE;
                    }
                }
                Unit unit9 = Unit.INSTANCE;
            }
            if (strRemoveSpaces == null) {
                strRemoveSpaces = "";
            }
            linkedHashMap.put("search.time", strRemoveSpaces);
            List guestList = builder.getGuestList();
            if (guestList != null) {
                Pair partyInfo$recommender_lib_release = getAnalyticsUtils().formatPartyInfo$recommender_lib_release(guestList);
                linkedHashMap.put("party.size", String.valueOf(((Number) partyInfo$recommender_lib_release.getFirst()).intValue()));
                if (getDestinationCode() == DestinationCode.WDW) {
                    linkedHashMap.put("party.makeup", partyInfo$recommender_lib_release.getSecond());
                }
                Unit unit10 = Unit.INSTANCE;
            }
            if (((String) linkedHashMap.getOrDefault("search.date", null)) == null) {
                String str4 = new SimpleDateFormat("MM/dd/yyyy", Locale.US).format(getTime().w());
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                linkedHashMap.put("search.date", str4);
            }
            Pair partyInfo$recommender_lib_release2 = getAnalyticsUtils().formatPartyInfo$recommender_lib_release(buildGuestList(item, this.guests));
            int iIntValue = ((Number) partyInfo$recommender_lib_release2.getFirst()).intValue();
            partyInfo$recommender_lib_release2.getSecond();
            String strGenerateItineraryProductString$recommender_lib_release$default = AnalyticsUtils.generateItineraryProductString$recommender_lib_release$default(getAnalyticsUtils(), item, iIntValue, facility, (ItineraryItem.ItemType) null, 8, (Object) null);
            EAExperience upsell = item.getUpsell();
            if (upsell != null) {
                if ((item.getItemType() != ItineraryItem.ItemType.STANDBY || this.recommenderThemer.getBoolean(MerlinBooleanType.ItineraryEnableDisplayingUpsellForStandby)) && (item.getItemType() != ItineraryItem.ItemType.VQ || this.recommenderThemer.getBoolean(MerlinBooleanType.ItineraryEnableDisplayingUpsellForVirtualQueue))) {
                    AnalyticsUtils analyticsUtils = getAnalyticsUtils();
                    String experienceId = item.getExperienceId();
                    String str5 = (experienceId == null || (strSubstringBefore$default = StringsKt.substringBefore$default(experienceId, ScanAndGoConstantsKt.SEMI_COLON_CHARACTER, (String) null, 2, (Object) null)) == null) ? "" : strSubstringBefore$default;
                    String experienceId2 = item.getExperienceId();
                    String str6 = experienceId2 == null ? "" : experienceId2;
                    Float pricePerPerson = upsell.getPricePerPerson();
                    Float fValueOf = pricePerPerson != null ? Float.valueOf(pricePerPerson.floatValue() * iIntValue) : null;
                    Float pricePerPerson2 = upsell.getPricePerPerson();
                    Integer waitTime = item.getWaitTime();
                    String eAProductString$recommender_lib_release$default = AnalyticsUtils.getEAProductString$recommender_lib_release$default(analyticsUtils, str5, str6, iIntValue, fValueOf, false, true, pricePerPerson2, (waitTime == null || (strValueOf = String.valueOf(waitTime.intValue())) == null) ? "" : strValueOf, (String) null, 256, (Object) null);
                    i = iIntValue;
                    strGenerateItineraryProductString$recommender_lib_release$default = ((Object) strGenerateItineraryProductString$recommender_lib_release$default) + ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE + eAProductString$recommender_lib_release$default;
                } else {
                    i = iIntValue;
                }
                Unit unit11 = Unit.INSTANCE;
            } else {
                i = iIntValue;
            }
            if (item.getNextAvailEA() != null) {
                strGenerateItineraryProductString$recommender_lib_release$default = ((Object) strGenerateItineraryProductString$recommender_lib_release$default) + ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE + getAnalyticsUtils().generateItineraryProductString$recommender_lib_release(item, i, facility, ItineraryItem.ItemType.FLEX_EA);
                Unit unit12 = Unit.INSTANCE;
            }
            linkedHashMap.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_PRODUCTS, strGenerateItineraryProductString$recommender_lib_release$default);
            DateTimeRange experienceTimeRange3 = item.getExperienceTimeRange();
            if ((experienceTimeRange3 != null ? experienceTimeRange3.getStartTime() : null) != null) {
                strRemoveSpaces2 = (String) linkedHashMap.getOrDefault("search.time", "");
                str = strRemoveSpaces2;
            } else {
                DateTimeRange arrivalTimeRange3 = item.getArrivalTimeRange();
                if ((arrivalTimeRange3 != null ? arrivalTimeRange3.getStartTime() : null) != null) {
                    strRemoveSpaces2 = (String) linkedHashMap.getOrDefault("search.time", "");
                } else {
                    DateTimeRange validDateRange2 = item.getValidDateRange();
                    if ((validDateRange2 != null ? validDateRange2.getStartTime() : null) == null || (validDateRange = item.getValidDateRange()) == null || (startTime2 = validDateRange.getStartTime()) == null) {
                        str = null;
                    } else {
                        strRemoveSpaces2 = StringUtils.removeSpaces(startTime2);
                    }
                }
                str = strRemoveSpaces2;
            }
            setSListBuildersForItineraryItem(item, sListItems, builder, str, Integer.valueOf(Integer.parseInt((String) linkedHashMap.getOrDefault("search.window", "0"))));
            List<UIRecommenderItem.StatusInfo> footers = builder.getFooters();
            if (footers != null) {
                RecommenderIndicatorType[] recommenderIndicatorTypeArrValues = RecommenderIndicatorType.values();
                ArrayList arrayList = new ArrayList(recommenderIndicatorTypeArrValues.length);
                for (RecommenderIndicatorType recommenderIndicatorType : recommenderIndicatorTypeArrValues) {
                    arrayList.add(this.recommenderThemer.getItineraryIndicator(recommenderIndicatorType));
                }
                for (UIRecommenderItem.StatusInfo statusInfo : footers) {
                    Iterator it = arrayList.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            itineraryIndicatorData = (ItineraryIndicatorData) next;
                        }
                    } while (!Intrinsics.areEqual(itineraryIndicatorData != null ? itineraryIndicatorData.getIcon() : null, statusInfo.getIcon()));
                    ItineraryIndicatorData itineraryIndicatorData2 = (ItineraryIndicatorData) next;
                    String userAlertAnalyticsType = statusInfo.getUserAlertAnalyticsType();
                    if (userAlertAnalyticsType == null) {
                        userAlertAnalyticsType = itineraryIndicatorData2 != null ? itineraryIndicatorData2.getIndicatorType() : null;
                    }
                    String prompt = statusInfo.getPrompt();
                    if (prompt == null) {
                        prompt = itineraryIndicatorData2 != null ? itineraryIndicatorData2.getHeader() : null;
                    }
                    String description = statusInfo.getDescription();
                    if (description == null) {
                        description = itineraryIndicatorData2 != null ? itineraryIndicatorData2.getDescription() : null;
                    }
                    if (!(userAlertAnalyticsType == null || StringsKt.isBlank(userAlertAnalyticsType))) {
                        String str7 = (String) linkedHashMap.get("user.alert");
                        if (str7 == null) {
                            str7 = "";
                        }
                        linkedHashMap.put("user.alert", StringUtils.appendWithSeparator(str7, userAlertAnalyticsType, ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE));
                    }
                    if (!(prompt == null || StringsKt.isBlank(prompt))) {
                        String str8 = (String) linkedHashMap.get(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ALERT_TITLE);
                        if (str8 == null) {
                            str8 = "";
                        }
                        linkedHashMap.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ALERT_TITLE, StringUtils.appendWithSeparator(str8, prompt, ScanAndGoConstantsKt.BAR_CHARACTER));
                    }
                    if (!(description == null || StringsKt.isBlank(description))) {
                        String str9 = (String) linkedHashMap.get(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ALERT_MESSAGE);
                        if (str9 == null) {
                            str9 = "";
                        }
                        linkedHashMap.put(MMCPriceCheckBaseAnalytics.ANALYTICS_KEY_ALERT_MESSAGE, StringUtils.appendWithSeparator(str9, description, ScanAndGoConstantsKt.BAR_CHARACTER));
                    }
                }
                Unit unit13 = Unit.INSTANCE;
            }
            builder.analyticsContext(linkedHashMap);
        }
    }

    static /* synthetic */ void configureAnalytics$default(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, UIRecommenderItem.Builder builder, ItineraryItem itineraryItem, List list, Facility facility, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            facility = null;
        }
        Facility facility2 = facility;
        if ((i & 16) != 0) {
            z = false;
        }
        itineraryItemAdapterTransformer.configureAnalytics(builder, itineraryItem, list, facility2, z);
    }

    private final void decorateAddToMustDoCTA(UIRecommenderItem.Builder builder, final ItineraryItem itineraryItem, final String parkId) {
        final String experienceId = itineraryItem.getExperienceId();
        builder.primaryCTA(this.recommenderThemer.getString(MerlinStringType.ItineraryAddToMustDoCta), new Action.MethodCall(new Function0() { // from class: com.disney.wdpro.recommender.ui.model.transformer.a
            public final Object invoke() {
                return ItineraryItemAdapterTransformer.decorateAddToMustDoCTA$lambda$0(this.a, experienceId, itineraryItem, parkId);
            }
        }));
    }

    static /* synthetic */ void decorateAddToMustDoCTA$default(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, UIRecommenderItem.Builder builder, ItineraryItem itineraryItem, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        itineraryItemAdapterTransformer.decorateAddToMustDoCTA(builder, itineraryItem, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit decorateAddToMustDoCTA$lambda$0(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, String str, ItineraryItem itineraryItem, String str2) {
        OldOnboardingViewModel oldOnboardingViewModel = itineraryItemAdapterTransformer.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.addMustDo$recommender_lib_release(str, itineraryItem.getId(), str2);
        }
        return Unit.INSTANCE;
    }

    private final void decorateEECCheckAvailabilityCTA(UIRecommenderItem.Builder builder, ItineraryItem itineraryItem) {
        String href;
        String strJoinToString$default;
        String strJoinToString$default2;
        DateTimeRange arrivalTimeRange;
        String startTime;
        String strConvertTimeHHmmaaToHHmmss;
        String startDate;
        Integer num;
        Integer num2;
        Integer num3;
        DeepLinks deepLinks;
        DeepLinkDetail reservableExperience;
        Facility facility = builder.getFacility();
        String str = "";
        if (facility == null || (deepLinks = facility.getDeepLinks()) == null || (reservableExperience = deepLinks.getReservableExperience()) == null || (href = reservableExperience.getHref()) == null) {
            href = "";
        }
        if (StringsKt.isBlank(href)) {
            Facility facility2 = builder.getFacility();
            if (facility2 != null) {
                facility2.getId();
                return;
            }
            return;
        }
        Map<String, Integer> partyMix = itineraryItem.getPartyMix();
        int iIntValue = (partyMix == null || (num3 = partyMix.get("ADULT")) == null) ? 0 : num3.intValue();
        Map<String, Integer> partyMix2 = itineraryItem.getPartyMix();
        int iIntValue2 = (partyMix2 == null || (num2 = partyMix2.get("CHILD")) == null) ? 0 : num2.intValue();
        Map<String, Integer> partyMix3 = itineraryItem.getPartyMix();
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("ADULT", Integer.valueOf(iIntValue)), TuplesKt.to("CHILD", Integer.valueOf(iIntValue2)), TuplesKt.to("ALL_AGES", Integer.valueOf((partyMix3 == null || (num = partyMix3.get("ALL_AGES")) == null) ? 0 : num.intValue()))});
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapHashMapOf.entrySet()) {
            if (((Number) entry.getValue()).intValue() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (linkedHashMap.isEmpty()) {
            linkedHashMap = null;
        }
        if (linkedHashMap != null) {
            strJoinToString$default = CollectionsKt.joinToString$default(linkedHashMap.keySet(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
            strJoinToString$default2 = CollectionsKt.joinToString$default(linkedHashMap.values(), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
        } else {
            strJoinToString$default = "";
            strJoinToString$default2 = strJoinToString$default;
        }
        String string = this.recommenderThemer.getString(MerlinStringType.ItineraryDayDeepLink);
        if (!StringsKt.contains$default(string, DISPLAY_DATE, false, 2, (Object) null)) {
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            string = StringExtensionsKt.appendIfNotPresent(string, "&displayDate=" + (oldOnboardingViewModel != null ? oldOnboardingViewModel.getItineraryDateOrSelectedDateString$recommender_lib_release() : null));
        }
        DeepLinkNavigationEntry.b bVarI = new DeepLinkNavigationEntry.b(href).i("ageGroups", strJoinToString$default).i("quantities", strJoinToString$default2);
        DateTimeRange arrivalTimeRange2 = itineraryItem.getArrivalTimeRange();
        if (arrivalTimeRange2 != null && (startDate = arrivalTimeRange2.getStartDate()) != null) {
            str = startDate;
        }
        DeepLinkNavigationEntry.b bVarI2 = bVarI.i("startDate", str).i("deeplink", Uri.encode(string));
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && oldOnboardingViewModel2.isItineraryDayOf$recommender_lib_release() && (arrivalTimeRange = itineraryItem.getArrivalTimeRange()) != null && (startTime = arrivalTimeRange.getStartTime()) != null && (strConvertTimeHHmmaaToHHmmss = new DateTimeUtils(getTime()).convertTimeHHmmaaToHHmmss(startTime)) != null) {
            bVarI2.i("time", strConvertTimeHHmmaaToHHmmss);
        }
        builder.primaryCTA(this.recommenderThemer.getString(MerlinStringType.ItineraryEecTypeCheckAvailabilityPrimaryCta), bVarI2.k());
    }

    private final String determineActualStandbyItemType(ItineraryItem itineraryItem) {
        Facility facilityFindWithId;
        String experienceId;
        String experienceId2 = itineraryItem.getExperienceId();
        if (experienceId2 != null) {
            l facilityRepository = getFacilityRepository();
            String lowerCase = "Theme-park".toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            facilityFindWithId = facilityRepository.findWithId(StringsKt.replace(experienceId2, "Theme-park", lowerCase, false));
        } else {
            facilityFindWithId = null;
        }
        if (itineraryItem.isExistingPlanItem()) {
            return ItineraryItem.ItemType.NBI.getValue();
        }
        if ((facilityFindWithId != null ? facilityFindWithId.getType() : null) == Facility.FacilityDataType.DINING || ((experienceId = itineraryItem.getExperienceId()) != null && StringsKt.contains$default(experienceId, "restaurant", false, 2, (Object) null))) {
            return ItineraryItem.ItemType.QSR.getValue();
        }
        String experienceId3 = itineraryItem.getExperienceId();
        if (experienceId3 != null && StringsKt.contains(experienceId3, "entertainment", true)) {
            String upperCase = "entertainment".toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        String experienceId4 = itineraryItem.getExperienceId();
        if (experienceId4 == null || !StringsKt.contains(experienceId4, "attraction", true)) {
            return String.valueOf(itineraryItem.getItemType());
        }
        String upperCase2 = "attraction".toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        return upperCase2;
    }

    private final void dlrResortUnlockDoorSetup(DashboardCardCTA cta, Resort resort, UIRecommenderItem.Builder builder) {
        String message;
        ItineraryIndicatorData itineraryIndicator;
        if (cta == null || (message = cta.getMessage()) == null) {
            return;
        }
        UIRecommenderItem.StatusInfo statusInfo = new UIRecommenderItem.StatusInfo();
        statusInfo.setDescription(message);
        if (cta.getDisplayMessageCheckmark() && (itineraryIndicator = this.recommenderThemer.getItineraryIndicator(RecommenderIndicatorType.RESORT_CHECK_IN)) != null) {
            statusInfo.setIcon(this.recommenderThemer.getSpannedTextForHtmlChar(itineraryIndicator.getIcon()).toString());
            statusInfo.setIconBackgroundColor(itineraryIndicator.getIconBackgroundColor());
            statusInfo.setIconColor(itineraryIndicator.getIconColor());
        }
        builder.status(statusInfo);
    }

    private final UIRecommenderItem.StatusInfo generateGeniePlusFooter(NextAvailEAExperience nextAvailEA, String parkId) {
        String startTime;
        String description;
        String string;
        String startTime2;
        Date date;
        List currentGuestIds$recommender_lib_release;
        UIRecommenderItem.StatusInfo statusInfo = new UIRecommenderItem.StatusInfo();
        ItineraryIndicatorData itineraryIndicator = this.recommenderThemer.getItineraryIndicator(RecommenderIndicatorType.GENIE_PLUS);
        if (itineraryIndicator != null) {
            DateTimeRange nextAvailableReturnTime = nextAvailEA.getNextAvailableReturnTime();
            if (nextAvailableReturnTime == null || (startTime = nextAvailableReturnTime.getStartTime()) == null) {
                startTime = "";
            }
            if (!Intrinsics.areEqual(nextAvailEA.getHideNextAvailEABookingTime(), Boolean.TRUE) || itineraryIndicator.getDescriptionForNoTime() == null) {
                description = itineraryIndicator.getDescription();
            } else {
                description = itineraryIndicator.getDescriptionForNoTime();
                Intrinsics.checkNotNull(description);
            }
            String themedString = this.recommenderThemer.getThemedString(description, MapsKt.mapOf(TuplesKt.to("time", startTime)));
            String facilityId = nextAvailEA.getFacilityId();
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            String strJoinWithCommas = (oldOnboardingViewModel == null || (currentGuestIds$recommender_lib_release = oldOnboardingViewModel.getCurrentGuestIds$recommender_lib_release()) == null) ? "" : ListExtensionsKt.joinWithCommas(currentGuestIds$recommender_lib_release);
            DateTimeRange nextAvailableReturnTime2 = nextAvailEA.getNextAvailableReturnTime();
            String str = (nextAvailableReturnTime2 == null || (startTime2 = nextAvailableReturnTime2.getStartTime()) == null || (date = new SimpleDateFormat(RecommenderServiceConstants.TIME_DISPLAY_FORMAT, getTime().r()).parse(startTime2)) == null) ? null : new SimpleDateFormat(RecommenderServiceConstants.TIME_SERVER_FORMAT, getTime().r()).format(date);
            String string2 = this.recommenderThemer.getString(MerlinStringType.ItineraryDayDeepLink);
            if (!StringsKt.contains$default(string2, DISPLAY_DATE, false, 2, (Object) null)) {
                OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
                string2 = StringExtensionsKt.appendIfNotPresent(string2, "&displayDate=" + (oldOnboardingViewModel2 != null ? oldOnboardingViewModel2.getItineraryDateOrSelectedDateString$recommender_lib_release() : null));
            }
            Pair pair = TuplesKt.to("facilityId", facilityId);
            Pair pair2 = TuplesKt.to("onboardedGuestIds", strJoinWithCommas);
            String upperCase = UTF_8.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{pair, pair2, TuplesKt.to("completionDeepLink", URLEncoder.encode(string2, upperCase)), TuplesKt.to("showCloseIcon", RecommenderServiceConstants.Header.TRUE_VALUE)});
            if (str != null) {
                mapMutableMapOf.put("availTime", str);
            }
            OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
            if ((oldOnboardingViewModel3 != null ? oldOnboardingViewModel3.getBookingFlow$recommender_lib_release() : null) == RecommenderGenieDay.BookingFlow.LEGACY_FLEX) {
                string = this.recommenderThemer.getThemedString(itineraryIndicator.getDeepLinkUrl(), mapMutableMapOf);
            } else {
                Uri.Builder builderAppendQueryParameter = o0.a(this.context, "magicaccess/planning").buildUpon().appendPath("experiences").appendPath("selection").appendQueryParameter(RecommenderServiceConstants.PARK_ID, parkId != null ? parkId : "").appendQueryParameter("facilityId", StringsKt.substringBefore$default(facilityId, ScanAndGoConstantsKt.SEMI_COLON_CHARACTER, (String) null, 2, (Object) null));
                OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
                string = builderAppendQueryParameter.appendQueryParameter("selectedDate", oldOnboardingViewModel4 != null ? oldOnboardingViewModel4.getItineraryDateOrSelectedDateString$recommender_lib_release() : null).appendQueryParameter("onboardedGuestIds", strJoinWithCommas).build().toString();
                Intrinsics.checkNotNull(string);
            }
            statusInfo.setDescription(themedString);
            statusInfo.setIcon(this.recommenderThemer.getSpannedTextForHtmlChar(itineraryIndicator.getIcon()).toString());
            statusInfo.setIconBackgroundColor(itineraryIndicator.getIconBackgroundColor());
            statusInfo.setIconColor(itineraryIndicator.getIconColor());
            statusInfo.setPrompt(itineraryIndicator.getPrompt());
            statusInfo.setDeepLink(new DeepLinkNavigationEntry.b(string).k());
            String analyticsType = itineraryIndicator.getAnalyticsType();
            if (analyticsType == null) {
                analyticsType = itineraryIndicator.getIndicatorType();
            }
            statusInfo.setUserAlertAnalyticsType(analyticsType);
        }
        return statusInfo;
    }

    static /* synthetic */ UIRecommenderItem.StatusInfo generateGeniePlusFooter$default(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, NextAvailEAExperience nextAvailEAExperience, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return itineraryItemAdapterTransformer.generateGeniePlusFooter(nextAvailEAExperience, str);
    }

    public static /* synthetic */ List generateSListItemsForItineraryItem$default(ItineraryItemAdapterTransformer itineraryItemAdapterTransformer, int i, String str, UIRecommenderItem uIRecommenderItem, String str2, boolean z, String str3, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            z = false;
        }
        return itineraryItemAdapterTransformer.generateSListItemsForItineraryItem(i, str, uIRecommenderItem, str2, z, str3);
    }

    private final int getNumberOfAPForParks(ILinkedGuest guest) {
        r0 r0VarItinerary$recommender_lib_release;
        IItinerary iItinerary;
        List<ItineraryItem> items;
        String[] guestIds;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        int i = 0;
        if (oldOnboardingViewModel != null && (r0VarItinerary$recommender_lib_release = oldOnboardingViewModel.itinerary$recommender_lib_release()) != null && (iItinerary = (IItinerary) r0VarItinerary$recommender_lib_release.getValue()) != null && (items = iItinerary.getItems()) != null) {
            for (ItineraryItem itineraryItem : items) {
                if (itineraryItem.getItemType() == ItineraryItem.ItemType.PP && (guestIds = itineraryItem.getGuestIds()) != null && ArraysKt.contains(guestIds, guest.getGuestId())) {
                    ILinkedGuest.Type type = guest.getType();
                    if (Intrinsics.areEqual(type != null ? type.getValue() : null, ILinkedGuest.Type.PASS.getValue())) {
                        i++;
                    }
                }
            }
        }
        return i;
    }

    private final Pair<Long, Long> getParkHours(Date date, String parkId) {
        Object next;
        Iterator it = getFacilityManager().getParkHours(date).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Schedule schedule = (Schedule) next;
            if (schedule.getType() == Schedule.ScheduleType.OPERATING) {
                String facilityId = schedule.getFacilityId();
                Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
                if (StringsKt.contains$default(facilityId, parkId, false, 2, (Object) null)) {
                    break;
                }
            }
        }
        Schedule schedule2 = (Schedule) next;
        if (schedule2 != null) {
            return new Pair<>(Long.valueOf(schedule2.getStartDate()), Long.valueOf(schedule2.getEndDate()));
        }
        return null;
    }

    private final ILinkedGuest getSelectedGuest(List<? extends ILinkedGuest> guests) {
        ILinkedGuest iLinkedGuest = null;
        if (guests != null) {
            for (ILinkedGuest iLinkedGuest2 : guests) {
                if (iLinkedGuest2.getSelected()) {
                    iLinkedGuest = iLinkedGuest2;
                }
            }
        }
        return iLinkedGuest;
    }

    public static /* synthetic */ void getSharedPreferences$annotations() {
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00e3  */
    private final Pair<String, String> getTitleAndDescriptionForWDWParkPasses(boolean isFuturePlan, boolean isForDashboard, String startDate, String startTime, String endTime, ItineraryItem.ParkPassSlot slot) {
        r0 r0VarSelectedDate$recommender_lib_release;
        Long l;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        boolean z = oldOnboardingViewModel == null || !oldOnboardingViewModel.isItineraryDayOf$recommender_lib_release() || isFuturePlan;
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        Date dateJ = (oldOnboardingViewModel2 == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel2.selectedDate$recommender_lib_release()) == null || (l = (Long) r0VarSelectedDate$recommender_lib_release.getValue()) == null) ? null : getTime().j(l.longValue());
        boolean z2 = z || (dateJ == null ? false : getTime().w().before(dateJ));
        String string = this.recommenderThemer.getString(MerlinStringType.ItineraryValidOnDescription);
        String string2 = this.recommenderThemer.getString(MerlinStringType.ItineraryArriveBetweenDescription);
        String string3 = this.recommenderThemer.getString(MerlinStringType.ItineraryArriveAnytimeAfterDescription);
        String string4 = this.recommenderThemer.getString(MerlinStringType.ItineraryArriveBetweenDescriptionFormat);
        String string5 = this.recommenderThemer.getString(MerlinStringType.ItineraryValidOnDescriptionFormat);
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(this.recommenderThemer.getString(MerlinStringType.ItineraryDateAndStartTimeFormat), "[date]", startDate, false, 4, (Object) null), "[startTime]", startTime, false, 4, (Object) null);
        String strReplace$default2 = StringsKt.replace$default(StringsKt.replace$default(string4, "[startTime]", startTime, false, 4, (Object) null), "[endTime]", endTime, false, 4, (Object) null);
        String strReplace$default3 = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(string5, "[date]", startDate, false, 4, (Object) null), "[startTime]", startTime, false, 4, (Object) null), "[endTime]", endTime, false, 4, (Object) null);
        int i = slot == null ? -1 : WhenMappings.$EnumSwitchMapping$5[slot.ordinal()];
        String str = "";
        if (i == 1 || i == 2) {
            if (z2 && isForDashboard) {
                str = startDate;
            } else {
                string = "";
            }
        } else if (i != 3) {
            if (i != 4) {
                string = "";
            } else if (z2) {
                str = strReplace$default3;
            } else {
                string = string2;
                str = strReplace$default2;
            }
        } else if (z2 && isForDashboard) {
            str = strReplace$default;
        } else {
            str = startTime;
            string = string3;
        }
        return new Pair<>(string, str);
    }

    private final boolean isExceptionGroup(ItineraryItem.ItemType itemType) {
        return WhenMappings.$EnumSwitchMapping$1[itemType.ordinal()] == 14;
    }

    private final boolean isNotExceptionGroup(ItineraryItem.ItemType itemType) {
        return !isExceptionGroup(itemType);
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0388  */
    private final void populateSubmenuTypes(String itineraryType, ItineraryItem itineraryItem, List<SubMenuType> submenus, boolean isPreArrival, boolean hasPrimaryCTA) {
        String strEntityType;
        ResortCardViewModel resortCardViewModel;
        String olciEligibilityStatus;
        Resort resort;
        Resort resort2;
        Queue queue;
        Boolean canRedeem = itineraryItem.getCanRedeem();
        boolean z = false;
        boolean zBooleanValue = canRedeem != null ? canRedeem.booleanValue() : false;
        String[] guestIds = itineraryItem.getGuestIds();
        boolean z2 = guestIds != null ? !(guestIds.length == 0) : false;
        ItineraryItem.ItemType itemType = itineraryItem.getItemType();
        ItineraryItem.ItemType itemType2 = ItineraryItem.ItemType.STANDBY;
        if (itemType == itemType2) {
            String strDetermineActualStandbyItemType = determineActualStandbyItemType(itineraryItem);
            Locale locale = Locale.ROOT;
            String upperCase = "attraction".toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (!Intrinsics.areEqual(strDetermineActualStandbyItemType, upperCase)) {
                String upperCase2 = "entertainment".toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                if (!Intrinsics.areEqual(strDetermineActualStandbyItemType, upperCase2)) {
                    itemType2 = ItineraryItem.ItemType.valueOf(determineActualStandbyItemType(itineraryItem));
                }
            }
        } else {
            itemType2 = itineraryItem.getItemType();
        }
        switch (itemType2 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[itemType2.ordinal()]) {
            case MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX /* 1 */:
                if (itineraryItem.isExistingPlanItem()) {
                    if (getDestinationCode() != DestinationCode.DLR) {
                        submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.VIEW_PARTY, SubMenuType.CANCEL_WALKUP, SubMenuType.GET_DIRECTIONS}));
                    } else {
                        submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.CANCEL_WALKUP, SubMenuType.GET_DIRECTIONS}));
                    }
                }
                break;
            case ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS /* 2 */:
                if (!itineraryItem.isExistingPlanItem()) {
                    if (!isPreArrival) {
                        submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REMOVE, SubMenuType.GET_DIRECTIONS}));
                        addSwapRecommendationIfRequired(itineraryItem, submenus);
                    } else {
                        submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REMOVE}));
                    }
                } else if (!z2) {
                    submenus.addAll(CollectionsKt.listOf(SubMenuType.RESERVATION_DETAILS));
                } else {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.RESERVATION_DETAILS, SubMenuType.VIEW_PARTY}));
                }
                break;
            case 4:
                submenus.add(SubMenuType.RESERVATION_DETAILS);
                if (getDestinationCode() != DestinationCode.DLR) {
                    Resort resort3 = itineraryItem.getResort();
                    String checkInStatus = resort3 != null ? resort3.getCheckInStatus() : null;
                    if (Intrinsics.areEqual(checkInStatus, ResortCheckInStatus.CheckingIn.getValue()) || Intrinsics.areEqual(checkInStatus, ResortCheckInStatus.CHECKING_IN.getValue()) || Intrinsics.areEqual(checkInStatus, ResortCheckInStatus.CheckedIn.getValue()) || Intrinsics.areEqual(checkInStatus, ResortCheckInStatus.CHECKED_IN.getValue())) {
                        Resort resort4 = itineraryItem.getResort();
                        if ((resort4 == null || (resortCardViewModel = resort4.getResortCardViewModel()) == null || !resortCardViewModel.isMainCtaAvailable()) ? false : true) {
                            submenus.add(SubMenuType.DIGITAL_KEY);
                        }
                    } else if (Intrinsics.areEqual(checkInStatus, ResortCheckInStatus.BOOKED.getValue()) || Intrinsics.areEqual(checkInStatus, ResortCheckInStatus.Booked.getValue())) {
                        Resort resort5 = itineraryItem.getResort();
                        olciEligibilityStatus = resort5 != null ? resort5.getOlciEligibilityStatus() : null;
                        if (Intrinsics.areEqual(olciEligibilityStatus, OLCIEligibilityStatus.ACTIVE.getValue())) {
                            submenus.add(SubMenuType.START_CHECK_IN);
                        } else if (Intrinsics.areEqual(olciEligibilityStatus, OLCIEligibilityStatus.COMPLETED.getValue())) {
                            submenus.add(SubMenuType.UPDATE_CHECK_IN);
                        }
                    } else if (checkInStatus != null && (resort = itineraryItem.getResort()) != null) {
                        resort.getCheckInStatus();
                    }
                } else {
                    Resort resort6 = itineraryItem.getResort();
                    olciEligibilityStatus = resort6 != null ? resort6.getCheckInStatus() : null;
                    if (Intrinsics.areEqual(olciEligibilityStatus, AccommodationStatus.OLCI_ELIGIBLE.getStatus())) {
                        submenus.add(SubMenuType.START_CHECK_IN);
                    } else if (!Intrinsics.areEqual(olciEligibilityStatus, AccommodationStatus.OLCI_COMPLETE.getStatus())) {
                        if (Intrinsics.areEqual(olciEligibilityStatus, AccommodationStatus.ROOM_ASSIGNED.getStatus()) || Intrinsics.areEqual(olciEligibilityStatus, AccommodationStatus.ROOM_READY.getStatus()) || Intrinsics.areEqual(olciEligibilityStatus, AccommodationStatus.CHECKED_OUT.getStatus()) || Intrinsics.areEqual(olciEligibilityStatus, AccommodationStatus.OLCO_ELIGIBLE.getStatus())) {
                            submenus.add(SubMenuType.DIGITAL_KEY);
                        } else if (olciEligibilityStatus != null && (resort2 = itineraryItem.getResort()) != null) {
                            resort2.getCheckInStatus();
                        }
                    }
                }
                break;
            case ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS /* 5 */:
            case 6:
                if (itineraryItem.isExistingPlanItem()) {
                    SubMenuType subMenuType = SubMenuType.RESERVATION_DETAILS;
                    SubMenuType subMenuType2 = SubMenuType.VIEW_MENU;
                    SubMenuType subMenuType3 = SubMenuType.VIEW_PARTY;
                    SubMenuType subMenuType4 = SubMenuType.CHANGE_GUESTS;
                    SubMenuType subMenuType5 = SubMenuType.GET_DIRECTIONS;
                    List listListOf = CollectionsKt.listOf(new SubMenuType[]{subMenuType, subMenuType2, subMenuType3, subMenuType4, subMenuType5});
                    if (itineraryItem.getItemType() == ItineraryItem.ItemType.TSR || getDestinationCode() == DestinationCode.DLR || !z2) {
                        submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{subMenuType, subMenuType2, subMenuType4, subMenuType5}));
                    } else {
                        submenus.addAll(listListOf);
                    }
                } else if (!isPreArrival) {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.VIEW_MENU, SubMenuType.GET_DIRECTIONS, SubMenuType.REMOVE}));
                    addSwapRecommendationIfRequired(itineraryItem, submenus);
                } else {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REMOVE}));
                }
                break;
            case 7:
                VQTypeEnum vQTypeEnumDetermineVQTypeEnum = RecommenderItineraryUtils.Companion.determineVQTypeEnum(itineraryItem);
                switch (vQTypeEnumDetermineVQTypeEnum != null ? WhenMappings.$EnumSwitchMapping$0[vQTypeEnumDetermineVQTypeEnum.ordinal()] : -1) {
                    case MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX /* 1 */:
                        submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.VIEW_VIRTUAL_QUEUES, SubMenuType.REMOVE}));
                        break;
                    case ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS /* 2 */:
                        submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REMOVE, SubMenuType.GET_DIRECTIONS}));
                        break;
                    case 3:
                        if (getDestinationCode() == DestinationCode.DLR) {
                            submenus.add(SubMenuType.REDEEM);
                        } else {
                            ItineraryQueuePosition vqPosition = itineraryItem.getVqPosition();
                            if ((vqPosition == null || (queue = vqPosition.getQueue()) == null) ? false : Intrinsics.areEqual(queue.getShowRedeemBarcode(), Boolean.TRUE)) {
                                submenus.add(SubMenuType.REDEEM);
                            }
                        }
                        if (!z2) {
                            submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.CHANGE_GUESTS, SubMenuType.GET_DIRECTIONS}));
                        } else {
                            submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.VIEW_PARTY, SubMenuType.CHANGE_GUESTS, SubMenuType.GET_DIRECTIONS}));
                        }
                        break;
                    case 4:
                    case ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS /* 5 */:
                        if (!z2) {
                            submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.CHANGE_GUESTS, SubMenuType.GET_DIRECTIONS}));
                        } else {
                            submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.VIEW_PARTY, SubMenuType.CHANGE_GUESTS, SubMenuType.GET_DIRECTIONS}));
                        }
                        break;
                    case 6:
                    case 7:
                        submenus.addAll(CollectionsKt.listOf(SubMenuType.REMOVE));
                        break;
                    case 8:
                        submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.VIEW_VIRTUAL_QUEUES, SubMenuType.REMOVE_REMINDER, SubMenuType.GET_DIRECTIONS}));
                        break;
                    case 9:
                        submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.VIEW_VIRTUAL_QUEUES, SubMenuType.REMOVE_REMINDER}));
                        break;
                }
                break;
            case 8:
                if (!isPreArrival) {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REMOVE, SubMenuType.GET_DIRECTIONS}));
                    addSwapRecommendationIfRequired(itineraryItem, submenus);
                } else {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REMOVE}));
                }
                break;
            case 9:
                if (itineraryItem.isExistingPlanItem()) {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.GET_DIRECTIONS}));
                } else if (!isPreArrival) {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REMOVE, SubMenuType.GET_DIRECTIONS}));
                    addSwapRecommendationIfRequired(itineraryItem, submenus);
                } else {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REMOVE}));
                }
                break;
            case 10:
                if (!isPreArrival) {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REMOVE, SubMenuType.GET_DIRECTIONS}));
                    addSwapRecommendationIfRequired(itineraryItem, submenus);
                } else {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REMOVE}));
                }
                break;
            case 11:
                if (itineraryItem.isExistingPlanItem()) {
                    if (z2) {
                        submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.RESERVATION_DETAILS, SubMenuType.VIEW_PARTY, SubMenuType.GET_DIRECTIONS}));
                    } else {
                        submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.RESERVATION_DETAILS, SubMenuType.GET_DIRECTIONS}));
                    }
                    if (getDestinationCode() == DestinationCode.DLR && hasPrimaryCTA) {
                        submenus.add(2, SubMenuType.REDEEM);
                    }
                    boolean zB = getAppVersionUtils().b(this.recommenderThemer.getString(MerlinStringType.ItinerarySubmenuModifyPlanMinAppVersion), false);
                    if (Intrinsics.areEqual(itineraryItem.getCanModify(), Boolean.TRUE) && zB) {
                        submenus.add(1, SubMenuType.MODIFY_PLAN);
                    }
                } else if (!isPreArrival) {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REMOVE, SubMenuType.GET_DIRECTIONS}));
                    addSwapRecommendationIfRequired(itineraryItem, submenus);
                } else {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REMOVE}));
                }
                break;
            case 12:
                if (!itineraryItem.isExistingPlanItem()) {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REMOVE}));
                    addSwapRecommendationIfRequired(itineraryItem, submenus);
                } else {
                    if (z2) {
                        submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.RESERVATION_DETAILS, SubMenuType.VIEW_PARTY, SubMenuType.GET_DIRECTIONS}));
                    } else {
                        submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.RESERVATION_DETAILS, SubMenuType.GET_DIRECTIONS}));
                    }
                    boolean zB2 = getAppVersionUtils().b(this.recommenderThemer.getString(MerlinStringType.ItinerarySubmenuModifyPlanMinAppVersion), false);
                    if (Intrinsics.areEqual(itineraryItem.getCanModify(), Boolean.TRUE) && zB2) {
                        submenus.add(1, SubMenuType.MODIFY_PLAN);
                    }
                    if (getDestinationCode() == DestinationCode.DLR && hasPrimaryCTA) {
                        submenus.add(2, SubMenuType.REDEEM);
                    }
                }
                break;
            case 13:
                submenus.addAll(CollectionsKt.listOf(SubMenuType.EXPERIENCE_DETAILS));
                break;
            case 14:
                submenus.addAll(CollectionsKt.listOf(SubMenuType.EXPERIENCE_DETAILS));
                break;
            case 15:
                if (getDestinationCode() == DestinationCode.DLR && zBooleanValue) {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REDEEM}));
                } else {
                    submenus.addAll(CollectionsKt.listOf(SubMenuType.EXPERIENCE_DETAILS));
                }
                if (z2) {
                    submenus.addAll(CollectionsKt.listOf(SubMenuType.VIEW_PARTY));
                }
                if (!isPreArrival) {
                    Boolean multipleExperiences = itineraryItem.getMultipleExperiences();
                    Boolean bool = Boolean.TRUE;
                    if (!Intrinsics.areEqual(multipleExperiences, bool) && !Intrinsics.areEqual(itineraryItem.getMultipleParks(), bool)) {
                        submenus.addAll(CollectionsKt.listOf(SubMenuType.GET_DIRECTIONS));
                    }
                }
                break;
            case 16:
                submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REMOVE}));
                break;
            case 17:
                if (!isPreArrival) {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REMOVE, SubMenuType.GET_DIRECTIONS}));
                    addSwapRecommendationIfRequired(itineraryItem, submenus);
                } else {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.REMOVE}));
                }
                break;
            case 18:
                if (!z2) {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.GET_DIRECTIONS}));
                } else {
                    submenus.addAll(CollectionsKt.listOf(new SubMenuType[]{SubMenuType.EXPERIENCE_DETAILS, SubMenuType.VIEW_PARTY, SubMenuType.GET_DIRECTIONS}));
                }
                break;
        }
        if (getDestinationCode() == DestinationCode.DLR) {
            SubMenuType subMenuType6 = SubMenuType.GET_DIRECTIONS;
            if (submenus.contains(subMenuType6)) {
                submenus.remove(submenus.indexOf(subMenuType6));
            }
        }
        String completedRecommendationEnabledEntityTypes = this.recommenderThemer.getCompletedRecommendationEnabledEntityTypes();
        if (completedRecommendationEnabledEntityTypes == null) {
            completedRecommendationEnabledEntityTypes = "";
        }
        String experienceId = itineraryItem.getExperienceId();
        boolean zContains = (experienceId == null || (strEntityType = StringUtils.entityType(experienceId)) == null) ? false : StringsKt.contains(completedRecommendationEnabledEntityTypes, strEntityType, true);
        if (!isPreArrival && !itineraryItem.isExistingPlanItem() && zContains && itineraryItem.getItemType() != ItineraryItem.ItemType.VQ) {
            z = true;
        }
        if (z) {
            submenus.add(SubMenuType.MARK_RECOMMENDATION_COMPLETE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x03df  */
    /* JADX WARN: Code duplicated, block: B:107:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:109:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:110:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:112:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:117:0x040c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0420  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067 A[PHI: r3
  0x0067: PHI (r3v20 java.lang.String) = (r3v3 java.lang.String), (r3v22 java.lang.String) binds: [B:33:0x0075, B:26:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    private final String populateVQElements(ItineraryItem itineraryItem, List<SubMenuType> submenuTypes, UIRecommenderItem.Builder builder, boolean forDashboard) {
        String contentId;
        String str;
        String str2;
        String startTime;
        String nextScheduledOpenTime;
        String str3;
        ItineraryQueuePosition vqPosition;
        String positionIdHash;
        ItineraryItem.ItemType itemType;
        String value;
        ItineraryPlanTypeData itineraryPlanType;
        String redeemDeeplink;
        Queue queue;
        String queueId;
        Queue queue2;
        String name;
        Queue queue3;
        String name2;
        ItineraryPlanTypeData itineraryPlanType2 = this.recommenderThemer.getItineraryPlanType(String.valueOf(itineraryItem.getItemType()));
        String string = null;
        if (itineraryPlanType2 == null) {
            itineraryPlanType2 = null;
        }
        ItineraryQueuePosition vqPosition2 = itineraryItem.getVqPosition();
        if (vqPosition2 != null && (queue3 = vqPosition2.getQueue()) != null && (name2 = queue3.getName()) != null) {
            builder.name(name2);
        }
        Queue queue4 = itineraryItem.getQueue();
        if (queue4 != null && (name = queue4.getName()) != null) {
            builder.name(name);
        }
        RecommenderItineraryUtils.Companion companion = RecommenderItineraryUtils.Companion;
        VQTypeEnum vQTypeEnumDetermineVQTypeEnum = companion.determineVQTypeEnum(itineraryItem);
        if (!itineraryItem.isExistingPlanItem()) {
            builder.activityType(this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueRecommended));
        }
        String defaultVirtualQueueContentId = this.recommenderThemer.getDefaultVirtualQueueContentId();
        ItineraryQueuePosition vqPosition3 = itineraryItem.getVqPosition();
        if (vqPosition3 == null || (queue2 = vqPosition3.getQueue()) == null || (contentId = queue2.getContentId()) == null) {
            Queue queue5 = itineraryItem.getQueue();
            contentId = queue5 != null ? queue5.getContentId() : null;
            if (contentId != null) {
                defaultVirtualQueueContentId = contentId;
            }
        } else {
            defaultVirtualQueueContentId = contentId;
        }
        this.recommenderThemer.setCurrentVirtualQueueContent(defaultVirtualQueueContentId);
        String virtualQueueString = this.recommenderThemer.getVirtualQueueString(VQStringType.NonAttractionLocatedAt, defaultVirtualQueueContentId);
        String virtualQueueString2 = this.recommenderThemer.getVirtualQueueString(VQStringType.NonAttractionSubpark, defaultVirtualQueueContentId);
        if (StringsKt.isBlank(virtualQueueString) || StringsKt.isBlank(virtualQueueString2)) {
            str = null;
        } else {
            str = virtualQueueString + " " + virtualQueueString2;
        }
        String str4 = "";
        if (str == null || StringsKt.isBlank(str)) {
            str2 = "";
        } else {
            str2 = str + " \n";
        }
        switch (vQTypeEnumDetermineVQTypeEnum == null ? -1 : WhenMappings.$EnumSwitchMapping$0[vQTypeEnumDetermineVQTypeEnum.ordinal()]) {
            case MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX /* 1 */:
                builder.name(this.recommenderThemer.getString(MerlinStringType.ItineraryMultipleOptionsTitle));
                builder.avatarURL(RecommenderImageUtils.Companion.getImageUrl(itineraryPlanType2 != null ? itineraryPlanType2.getDefaultImage() : null, this.context));
                DateTimeRange arrivalTimeRange = itineraryItem.getArrivalTimeRange();
                if (arrivalTimeRange != null && (startTime = arrivalTimeRange.getStartTime()) != null) {
                    builder.statusDescription(this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueMultipleUpcomingReminderDescription, MapsKt.mapOf(TuplesKt.to("opentime", startTime))));
                }
                return null;
            case ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS /* 2 */:
                Queue queue6 = itineraryItem.getQueue();
                if (queue6 != null && (nextScheduledOpenTime = queue6.getNextScheduledOpenTime()) != null) {
                    builder.statusDescription(((Object) str2) + this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueSingleUpcomingReminderDescription, MapsKt.mapOf(TuplesKt.to("opentime", new SimpleDateFormat(RecommenderServiceConstants.TIME_DISPLAY_FORMAT, getTime().r()).format(new SimpleDateFormat(RecommenderServiceConstants.TIME_SERVER_FORMAT, getTime().r()).parse(nextScheduledOpenTime))))));
                }
                return null;
            case 3:
                String strUpdateVQStatusDescriptionBoardingGroupInfo = updateVQStatusDescriptionBoardingGroupInfo(itineraryItem.getVqPosition(), str2, defaultVirtualQueueContentId, vQTypeEnumDetermineVQTypeEnum);
                ItineraryQueuePosition vqPosition4 = itineraryItem.getVqPosition();
                String expiresAt = vqPosition4 != null ? vqPosition4.getExpiresAt() : null;
                if (expiresAt != null) {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RecommenderServiceConstants.TIME_DISPLAY_FORMAT, Locale.getDefault());
                    simpleDateFormat.setTimeZone(getTime().F());
                    str3 = ((Object) strUpdateVQStatusDescriptionBoardingGroupInfo) + this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueSummonedDescription, MapsKt.mapOf(TuplesKt.to("returntime", simpleDateFormat.format(companion.getVQProgressExpiresAtDate(expiresAt, getTime())))));
                } else {
                    str3 = ((Object) strUpdateVQStatusDescriptionBoardingGroupInfo) + this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueSummonedAnytimeDescription);
                }
                builder.statusDescription(str3);
                if (getDestinationCode() != DestinationCode.DLR) {
                    ItineraryQueuePosition vqPosition5 = itineraryItem.getVqPosition();
                    if ((vqPosition5 == null || (queue = vqPosition5.getQueue()) == null) ? false : Intrinsics.areEqual(queue.getShowRedeemBarcode(), Boolean.TRUE)) {
                        if (builder.getItemType() != null) {
                            vqPosition = itineraryItem.getVqPosition();
                            if (vqPosition != null) {
                                positionIdHash = vqPosition.getPositionIdHash();
                            } else {
                                positionIdHash = null;
                            }
                            if (positionIdHash == null) {
                                positionIdHash = "";
                            }
                            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("hash", positionIdHash));
                            RecommenderThemer recommenderThemer = this.recommenderThemer;
                            itemType = itineraryItem.getItemType();
                            if (itemType != null) {
                                value = "";
                            } else {
                                value = "";
                            }
                            itineraryPlanType = recommenderThemer.getItineraryPlanType(value);
                            if (itineraryPlanType != null) {
                                str4 = redeemDeeplink;
                            }
                            if (StringsKt.isBlank(str4)) {
                                str4 = REDEEM_DEEP_LINK;
                            }
                            builder.primaryCTA(this.recommenderThemer.getString(MerlinStringType.ItineraryRedeemCta), new DeepLinkNavigationEntry.b(this.recommenderThemer.getThemedString(str4, mapMapOf)).k());
                        }
                    }
                } else if (builder.getItemType() != null) {
                    vqPosition = itineraryItem.getVqPosition();
                    if (vqPosition != null) {
                        positionIdHash = vqPosition.getPositionIdHash();
                    } else {
                        positionIdHash = null;
                    }
                    if (positionIdHash == null) {
                        positionIdHash = "";
                    }
                    Map mapMapOf2 = MapsKt.mapOf(TuplesKt.to("hash", positionIdHash));
                    RecommenderThemer recommenderThemer2 = this.recommenderThemer;
                    itemType = itineraryItem.getItemType();
                    if (itemType != null || (value = itemType.getValue()) == null) {
                        value = "";
                    }
                    itineraryPlanType = recommenderThemer2.getItineraryPlanType(value);
                    if (itineraryPlanType != null && (redeemDeeplink = itineraryPlanType.getRedeemDeeplink()) != null) {
                        str4 = redeemDeeplink;
                    }
                    if (StringsKt.isBlank(str4)) {
                        str4 = REDEEM_DEEP_LINK;
                    }
                    builder.primaryCTA(this.recommenderThemer.getString(MerlinStringType.ItineraryRedeemCta), new DeepLinkNavigationEntry.b(this.recommenderThemer.getThemedString(str4, mapMapOf2)).k());
                }
                builder.virtualQueueProgressStatus(defaultVirtualQueueContentId, 5);
                return null;
            case 4:
                builder.statusDescription(updateVQStatusDescriptionBoardingGroupInfo(itineraryItem.getVqPosition(), str2, defaultVirtualQueueContentId, vQTypeEnumDetermineVQTypeEnum));
                UIRecommenderItem.StatusInfo statusInfo = new UIRecommenderItem.StatusInfo();
                statusInfo.setDescription(this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueBackupWarning));
                statusInfo.setIcon(this.recommenderThemer.getPeptasiaIcon(MerlinIconType.ItineraryVirtualQueueBackupIcon).toString());
                statusInfo.setIconColor(this.recommenderThemer.getString(MerlinStringType.ItineraryExpiredIconColor));
                statusInfo.setIconBackgroundColor(this.recommenderThemer.getString(MerlinStringType.ItineraryExpiredIconBackgroundColor));
                statusInfo.setUserAlertAnalyticsType(vQTypeEnumDetermineVQTypeEnum.name());
                builder.footer(statusInfo);
                return null;
            case ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS /* 5 */:
                builder.statusDescription(updateVQStatusDescriptionBoardingGroupInfo(itineraryItem.getVqPosition(), str2, defaultVirtualQueueContentId, vQTypeEnumDetermineVQTypeEnum));
                ItineraryQueuePosition vqPosition6 = itineraryItem.getVqPosition();
                if (vqPosition6 != null) {
                    Integer waitTimeUponReturn = vqPosition6.getWaitTimeUponReturn();
                    String estimatedReturnTime = vqPosition6.getEstimatedReturnTime();
                    Integer waitTime = vqPosition6.getWaitTime();
                    if (estimatedReturnTime != null && waitTimeUponReturn != null) {
                        String string2 = this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueEstimatedWaitTimeDescription, MapsKt.mapOf(TuplesKt.to("waittime", waitTimeUponReturn)));
                        builder.recommendedArrivalHeader(this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueTimeAndWaitHeader));
                        builder.recommendedArrivalTime(vqPosition6.getEstimatedReturnTime() + " | " + string2);
                        string = this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueTimeAccessibility, MapsKt.mapOf(TuplesKt.to("text", estimatedReturnTime))) + ", " + this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueWaitAccessibility, MapsKt.mapOf(TuplesKt.to("text", string2)));
                    } else if (estimatedReturnTime != null) {
                        builder.recommendedArrivalHeader(this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueTimeHeader));
                        builder.recommendedArrivalTime(vqPosition6.getEstimatedReturnTime());
                        string = this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueTimeAccessibility, MapsKt.mapOf(TuplesKt.to("text", estimatedReturnTime)));
                    } else if (waitTime != null) {
                        builder.recommendedArrivalHeader(this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueWaitHeader));
                        String string3 = this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueEstimatedWaitTimeDescription, MapsKt.mapOf(TuplesKt.to("waittime", waitTime)));
                        builder.recommendedArrivalTime(string3);
                        string = this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueWaitAccessibility, MapsKt.mapOf(TuplesKt.to("text", string3)));
                    }
                }
                builder.virtualQueueProgressStatus(defaultVirtualQueueContentId, INSTANCE.getVQProgressState(itineraryItem, getTime()));
                return string;
            case 6:
                if (!StringsKt.isBlank(str2)) {
                    builder.statusDescription(str2);
                }
                UIRecommenderItem.StatusInfo statusInfo2 = new UIRecommenderItem.StatusInfo();
                statusInfo2.setDescription(this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueExpiredWarning));
                statusInfo2.setIcon(this.recommenderThemer.getPeptasiaIcon(MerlinIconType.ItineraryExpiredIcon).toString());
                statusInfo2.setIconColor(this.recommenderThemer.getString(MerlinStringType.ItineraryExpiredIconColor));
                statusInfo2.setIconBackgroundColor(this.recommenderThemer.getString(MerlinStringType.ItineraryExpiredIconBackgroundColor));
                statusInfo2.setUserAlertAnalyticsType(vQTypeEnumDetermineVQTypeEnum.name());
                builder.footer(statusInfo2);
                return null;
            case 7:
                builder.statusDescription(updateVQStatusDescriptionBoardingGroupInfo(itineraryItem.getVqPosition(), str2, defaultVirtualQueueContentId, vQTypeEnumDetermineVQTypeEnum));
                UIRecommenderItem.StatusInfo statusInfo3 = new UIRecommenderItem.StatusInfo();
                statusInfo3.setDescription(this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueReleasedWarning));
                statusInfo3.setIcon(this.recommenderThemer.getPeptasiaIcon(MerlinIconType.ItineraryExpiredIcon).toString());
                statusInfo3.setIconColor(this.recommenderThemer.getString(MerlinStringType.ItineraryExpiredIconColor));
                statusInfo3.setIconBackgroundColor(this.recommenderThemer.getString(MerlinStringType.ItineraryExpiredIconBackgroundColor));
                statusInfo3.setUserAlertAnalyticsType(vQTypeEnumDetermineVQTypeEnum.name());
                builder.footer(statusInfo3);
                return null;
            case 8:
                builder.statusDescription(((Object) str2) + this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueSingleOpenReminderDescription));
                DeepLinkNavigationEntry.b bVar = new DeepLinkNavigationEntry.b(this.recommenderThemer.getString(MerlinStringType.JoinVirtualQueueDeepLink));
                String string4 = this.recommenderThemer.getString(MerlinStringType.JoinVirtualQueueDeepLinkQueueIdParam);
                Queue queue7 = itineraryItem.getQueue();
                if (queue7 != null && (queueId = queue7.getQueueId()) != null) {
                    str4 = queueId;
                }
                builder.primaryCTA(this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueSingleOpenPrimaryCta), bVar.i(string4, str4).k());
                return null;
            case 9:
                builder.name(this.recommenderThemer.getString(MerlinStringType.ItineraryMultipleOptionsTitle));
                builder.avatarURL(RecommenderImageUtils.Companion.getImageUrl(itineraryPlanType2 != null ? itineraryPlanType2.getDefaultImage() : null, this.context));
                builder.statusDescription(this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueMultipleOpenReminderDescription));
                builder.primaryCTA(this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueMultipleOpenPrimaryCta), new DeepLinkNavigationEntry.b(this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueMultipleOpenPrimaryCtaDeepLink)).k());
                return null;
            default:
                Unit unit = Unit.INSTANCE;
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0173  */
    /* JADX WARN: Code duplicated, block: B:103:0x0176  */
    /* JADX WARN: Code duplicated, block: B:108:0x018b  */
    /* JADX WARN: Code duplicated, block: B:111:0x018f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0191  */
    /* JADX WARN: Code duplicated, block: B:115:0x0198  */
    /* JADX WARN: Code duplicated, block: B:116:0x019d  */
    /* JADX WARN: Code duplicated, block: B:121:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:145:0x0208  */
    /* JADX WARN: Code duplicated, block: B:148:0x0219  */
    /* JADX WARN: Code duplicated, block: B:152:0x022e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0236  */
    /* JADX WARN: Code duplicated, block: B:164:0x0239 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0148  */
    /* JADX WARN: Code duplicated, block: B:95:0x015c  */
    /* JADX WARN: Code duplicated, block: B:96:0x015e  */
    private final void setSListBuildersForItineraryItem(ItineraryItem itineraryItem, List<SList1.Builder> sListItems, UIRecommenderItem.Builder uiRecommenderItem, String searchTime, Integer searchWindow) {
        SList1.ItinerarySListType itinerarySListType;
        String experienceId;
        int i;
        String strSubstringAfter$default;
        OldOnboardingViewModel oldOnboardingViewModel;
        List listEmptyList;
        OldOnboardingViewModel oldOnboardingViewModel2;
        boolean zAreEqual;
        String str;
        OldOnboardingViewModel oldOnboardingViewModel3;
        boolean zAreEqual2;
        r0 r0VarItineraryHasAllMustDos$recommender_lib_release;
        r0 r0VarHasOnboarded$recommender_lib_release;
        Resort resort;
        String checkInStatus;
        String str2;
        ItineraryItem itineraryItem2;
        String sListPartyInfo;
        SList1.Builder builder;
        int i2;
        List selectedMustDosIds;
        List listSplit$default;
        Object next;
        int iIntValue;
        int iIntValue2;
        List listSplit$default2;
        ItineraryItem.ItemType itemType = itineraryItem.getItemType();
        int i3 = 1;
        switch (itemType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[itemType.ordinal()]) {
            case MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX /* 1 */:
            case 6:
            case 19:
                itinerarySListType = SList1.ItinerarySListType.TSR;
                break;
            case ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS /* 2 */:
                itinerarySListType = SList1.ItinerarySListType.EEXP;
                break;
            case 3:
            case ScanAndGoConstantsKt.TOTAL_COLONS_IN_PAYMENT_METHODS_ANALYTICS /* 5 */:
            case 10:
            case 18:
            default:
                itinerarySListType = null;
                break;
            case 4:
                itinerarySListType = SList1.ItinerarySListType.RES;
                break;
            case 7:
                itinerarySListType = SList1.ItinerarySListType.VQ;
                break;
            case 8:
                Facility facility = uiRecommenderItem.getFacility();
                itinerarySListType = ((facility != null ? facility.getType() : null) == Facility.FacilityDataType.DINING || ((experienceId = itineraryItem.getExperienceId()) != null && StringsKt.contains$default(experienceId, "restaurant", false, 2, (Object) null))) ? SList1.ItinerarySListType.QSR : SList1.ItinerarySListType.SB;
                break;
            case 9:
                itinerarySListType = SList1.ItinerarySListType.MO;
                break;
            case 11:
                itinerarySListType = SList1.ItinerarySListType.EA;
                break;
            case 12:
                itinerarySListType = SList1.ItinerarySListType.LL;
                break;
            case 13:
                itinerarySListType = SList1.ItinerarySListType.NOTE;
                break;
            case 14:
                itinerarySListType = getDestinationCode() == DestinationCode.DLR ? SList1.ItinerarySListType.PR : SList1.ItinerarySListType.DPP;
                break;
            case 15:
                itinerarySListType = SList1.ItinerarySListType.NSFP;
                break;
            case 16:
                itinerarySListType = SList1.ItinerarySListType.AUDIO_TOUR;
                break;
            case 17:
                itinerarySListType = SList1.ItinerarySListType.QSR;
                break;
            case ManualEnterCodeViewModel.BARCODE_MAX_CHARS_LENGTH /* 20 */:
                itinerarySListType = SList1.ItinerarySListType.RA;
                break;
        }
        String experienceId2 = itineraryItem.getExperienceId();
        String str3 = (experienceId2 == null || (listSplit$default2 = StringsKt.split$default(experienceId2, new String[]{ScanAndGoConstantsKt.SEMI_COLON_CHARACTER}, false, 0, 6, (Object) null)) == null) ? null : (String) listSplit$default2.get(0);
        String string = this.recommenderThemer.getString(MerlinStringType.ItineraryAnalyticsBookedSection);
        if (itinerarySListType != null) {
            int i4 = WhenMappings.$EnumSwitchMapping$4[itinerarySListType.ordinal()];
        }
        Integer waitTime = itineraryItem.getWaitTime();
        Integer numValueOf = (waitTime == null || (iIntValue2 = waitTime.intValue()) <= 0) ? null : Integer.valueOf(iIntValue2);
        String strConvertTimeHHmmaaToHHmm = searchTime != null ? getDateTimeUtils().convertTimeHHmmaaToHHmm(searchTime, "hh:mma") : "";
        OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
        Integer numValueOf2 = (oldOnboardingViewModel4 == null || oldOnboardingViewModel4.isPreArrival$recommender_lib_release() || searchWindow == null || (iIntValue = searchWindow.intValue()) <= 0) ? null : Integer.valueOf(iIntValue);
        String startingAtPrice = itineraryItem.getStartingAtPrice();
        if (startingAtPrice != null && (listSplit$default = StringsKt.split$default(startingAtPrice, new String[]{" ", "/"}, false, 0, 6, (Object) null)) != null) {
            Iterator it = listSplit$default.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    i = i3;
                    String str4 = (String) next;
                    if (!StringsKt.contains$default(str4, "$", false, 2, (Object) null) || StringsKt.toFloatOrNull(StringsKt.substringAfter$default(str4, "$", (String) null, 2, (Object) null)) == null) {
                        i3 = i;
                    }
                } else {
                    i = i3;
                    next = null;
                }
            }
            String str5 = (String) next;
            strSubstringAfter$default = str5 != null ? StringsKt.substringAfter$default(str5, "$", (String) null, 2, (Object) null) : null;
            oldOnboardingViewModel = this.viewModel;
            if (oldOnboardingViewModel != null || (selectedMustDosIds = oldOnboardingViewModel.getSelectedMustDosIds()) == null || (listEmptyList = CollectionsKt.toList(selectedMustDosIds)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (CollectionsKt.contains(listEmptyList, itineraryItem.getExperienceId())) {
                str = "Y";
            } else {
                oldOnboardingViewModel2 = this.viewModel;
                if (oldOnboardingViewModel2 != null || (r0VarHasOnboarded$recommender_lib_release = oldOnboardingViewModel2.hasOnboarded$recommender_lib_release()) == null) {
                    zAreEqual = false;
                } else {
                    zAreEqual = Intrinsics.areEqual(r0VarHasOnboarded$recommender_lib_release.getValue(), Boolean.TRUE);
                }
                if (zAreEqual) {
                    str = "N";
                } else {
                    oldOnboardingViewModel3 = this.viewModel;
                    if (oldOnboardingViewModel3 != null || (r0VarItineraryHasAllMustDos$recommender_lib_release = oldOnboardingViewModel3.itineraryHasAllMustDos$recommender_lib_release()) == null) {
                        zAreEqual2 = false;
                    } else {
                        zAreEqual2 = Intrinsics.areEqual(r0VarItineraryHasAllMustDos$recommender_lib_release.getValue(), Boolean.TRUE);
                    }
                    if (zAreEqual2) {
                        str = "N";
                    } else {
                        str = "";
                    }
                }
            }
            resort = itineraryItem.getResort();
            if (resort != null) {
                checkInStatus = resort.getCheckInStatus();
            } else {
                checkInStatus = null;
            }
            str2 = (!Intrinsics.areEqual(checkInStatus, ResortCheckInStatus.BOOKED.getValue()) || itineraryItem.isExistingPlanItem()) ? "Y" : "N";
            if (itineraryItem.isExistingPlanItem() || !(itineraryItem.getItemType() == ItineraryItem.ItemType.EA || itineraryItem.getItemType() == ItineraryItem.ItemType.VQ)) {
                itineraryItem2 = itineraryItem;
                sListPartyInfo = "";
            } else {
                AnalyticsUtils analyticsUtils = getAnalyticsUtils();
                itineraryItem2 = itineraryItem;
                List<Guest> listBuildGuestList = buildGuestList(itineraryItem2, this.guests);
                OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
                sListPartyInfo = analyticsUtils.formatSListPartyInfo(listBuildGuestList, oldOnboardingViewModel5 != null ? oldOnboardingViewModel5.getPrimaryGuestId(this.guests) : null);
            }
            builder = new SList1.Builder();
            if (itinerarySListType == SList1.ItinerarySListType.NSFP || itineraryItem2.getItemSubType() == null) {
                builder.itinerarySListType(itinerarySListType);
            } else {
                ItineraryItem.ItemSubType itemSubType = itineraryItem2.getItemSubType();
                builder.type(itemSubType != null ? itemSubType.getValue() : null);
            }
            builder.searchTime(strConvertTimeHHmmaaToHHmm);
            builder.waitTime(numValueOf);
            builder.timeWindow(numValueOf2);
            builder.reservationCreationTime("");
            if (strSubstringAfter$default != null) {
                builder.displayPrice(strSubstringAfter$default);
            }
            sListItems.add(0, builder);
            i2 = 0;
            for (Object obj : sListItems) {
                int i5 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SList1.Builder builder2 = (SList1.Builder) obj;
                builder2.order(Integer.valueOf(i));
                builder2.oneSourceId(str3);
                builder2.subOrder(Integer.valueOf(i5));
                builder2.moduleTitle(uiRecommenderItem.getActivityType());
                builder2.section(string);
                builder2.mustDo(str);
                builder2.bookedEntitlementStatus(str2);
                builder2.partySizeMakeupData(sListPartyInfo);
                i2 = i5;
            }
            uiRecommenderItem.sListItems(sListItems);
        }
        i = 1;
        oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (CollectionsKt.contains(listEmptyList, itineraryItem.getExperienceId())) {
            str = "Y";
        } else {
            oldOnboardingViewModel2 = this.viewModel;
            if (oldOnboardingViewModel2 != null) {
                zAreEqual = false;
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                str = "N";
            } else {
                oldOnboardingViewModel3 = this.viewModel;
                if (oldOnboardingViewModel3 != null) {
                    zAreEqual2 = false;
                } else {
                    zAreEqual2 = false;
                }
                if (zAreEqual2) {
                    str = "N";
                } else {
                    str = "";
                }
            }
        }
        resort = itineraryItem.getResort();
        if (resort != null) {
            checkInStatus = resort.getCheckInStatus();
        } else {
            checkInStatus = null;
        }
        if (Intrinsics.areEqual(checkInStatus, ResortCheckInStatus.BOOKED.getValue())) {
        }
        if (itineraryItem.isExistingPlanItem()) {
            itineraryItem2 = itineraryItem;
            sListPartyInfo = "";
        } else {
            itineraryItem2 = itineraryItem;
            sListPartyInfo = "";
        }
        builder = new SList1.Builder();
        if (itinerarySListType == SList1.ItinerarySListType.NSFP) {
            builder.itinerarySListType(itinerarySListType);
        } else {
            builder.itinerarySListType(itinerarySListType);
        }
        builder.searchTime(strConvertTimeHHmmaaToHHmm);
        builder.waitTime(numValueOf);
        builder.timeWindow(numValueOf2);
        builder.reservationCreationTime("");
        if (strSubstringAfter$default != null) {
            builder.displayPrice(strSubstringAfter$default);
        }
        sListItems.add(0, builder);
        i2 = 0;
        while (r3.hasNext()) {
            int i6 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            SList1.Builder builder3 = (SList1.Builder) obj;
            builder3.order(Integer.valueOf(i));
            builder3.oneSourceId(str3);
            builder3.subOrder(Integer.valueOf(i6));
            builder3.moduleTitle(uiRecommenderItem.getActivityType());
            builder3.section(string);
            builder3.mustDo(str);
            builder3.bookedEntitlementStatus(str2);
            builder3.partySizeMakeupData(sListPartyInfo);
            i2 = i6;
        }
        uiRecommenderItem.sListItems(sListItems);
    }

    private final void updateDLRParkPass(ItineraryItem itineraryItem, UIRecommenderItem.Builder builder, boolean forDashboard) {
        r0 r0VarParkPassCount$recommender_lib_release;
        Integer num;
        Integer dcaCount;
        Integer dlCount;
        ParkPassTicketCount parkPassTicketCount = itineraryItem.getParkPassTicketCount();
        int iIntValue = 0;
        int iIntValue2 = (parkPassTicketCount == null || (dlCount = parkPassTicketCount.getDlCount()) == null) ? 0 : dlCount.intValue();
        ParkPassTicketCount parkPassTicketCount2 = itineraryItem.getParkPassTicketCount();
        int iIntValue3 = (parkPassTicketCount2 == null || (dcaCount = parkPassTicketCount2.getDcaCount()) == null) ? 0 : dcaCount.intValue();
        if (iIntValue2 > 0) {
            ItineraryParkHeaderData itineraryParkHeader = this.recommenderThemer.getItineraryParkHeader((String) StringsKt.split$default("330339;entityType=theme-park", new String[]{ScanAndGoConstantsKt.SEMI_COLON_CHARACTER}, false, 0, 6, (Object) null).get(0));
            MerlinStringType merlinStringType = iIntValue2 == 1 ? MerlinStringType.ItineraryGuestCountSingle : MerlinStringType.ItineraryGuestCountPlural;
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("count", Integer.valueOf(iIntValue2)));
            if (forDashboard) {
                builder.avatarURL(itineraryParkHeader != null ? itineraryParkHeader.getThumbnailUrl() : null);
            }
            builder.recommendedArrivalHeader(itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null);
            builder.recommendedArrivalTime(this.recommenderThemer.getString(merlinStringType, mapMapOf));
        }
        if (iIntValue3 > 0) {
            ItineraryParkHeaderData itineraryParkHeader2 = this.recommenderThemer.getItineraryParkHeader((String) StringsKt.split$default("336894;entityType=theme-park", new String[]{ScanAndGoConstantsKt.SEMI_COLON_CHARACTER}, false, 0, 6, (Object) null).get(0));
            MerlinStringType merlinStringType2 = iIntValue3 == 1 ? MerlinStringType.ItineraryGuestCountSingle : MerlinStringType.ItineraryGuestCountPlural;
            Map mapMapOf2 = MapsKt.mapOf(TuplesKt.to("count", Integer.valueOf(iIntValue3)));
            if (forDashboard) {
                builder.avatarURL(itineraryParkHeader2 != null ? itineraryParkHeader2.getThumbnailUrl() : null);
            }
            builder.showtimeReservationTimeHeader(itineraryParkHeader2 != null ? itineraryParkHeader2.getParkName() : null);
            builder.showtimeReservationTime(this.recommenderThemer.getString(merlinStringType2, mapMapOf2));
        }
        if (forDashboard && iIntValue2 > 0 && iIntValue3 > 0) {
            RecommenderThemer recommenderThemer = this.recommenderThemer;
            builder.avatarURL(recommenderThemer.getImageUrl(recommenderThemer.getString(MerlinStringType.ItineraryMultipleParksThumbnailUrl)));
        }
        Date startDate = ItineraryItemExtensionKt.getStartDate(itineraryItem, getTime());
        if (startDate != null) {
            boolean zL = getTime().L(startDate.getTime());
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if (oldOnboardingViewModel != null && (r0VarParkPassCount$recommender_lib_release = oldOnboardingViewModel.parkPassCount$recommender_lib_release()) != null && (num = (Integer) r0VarParkPassCount$recommender_lib_release.getValue()) != null) {
                iIntValue = num.intValue();
            }
            if (zL && iIntValue == 1) {
                if ((iIntValue3 != 0 || iIntValue2 <= 0) && (iIntValue3 <= 0 || iIntValue2 != 0)) {
                    return;
                }
                builder.recommendedArrivalHeader((String) null);
                builder.recommendedArrivalTime((String) null);
                builder.showtimeReservationTimeHeader((String) null);
                builder.showtimeReservationTime((String) null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:35:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:38:0x0104  */
    /* JADX WARN: Code duplicated, block: B:42:0x0129  */
    /* JADX WARN: Code duplicated, block: B:44:0x013b A[RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00c5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:37:0x00f1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x0129, please report this as an issue */
    private final String updateVQStatusDescriptionBoardingGroupInfo(ItineraryQueuePosition vqPosition, String currentStatusDescription, String vqContentId, VQTypeEnum vqTypeEnum) {
        Integer boardingGroup;
        int iIntValue;
        String boardingGroupDisplayName;
        String themedString;
        String virtualQueueString = this.recommenderThemer.getVirtualQueueString(VQStringType.PositionGroupLabel, vqContentId);
        String virtualQueueString2 = this.recommenderThemer.getVirtualQueueString(VQStringType.PositionBackgroupGroupLabel, vqContentId);
        int i = WhenMappings.$EnumSwitchMapping$0[vqTypeEnum.ordinal()];
        if (i != 4) {
            if (i == 7) {
                if ((vqPosition != null ? vqPosition.getBoardingGroupType() : null) == QueueBoardingGroupType.BACKUP) {
                    if (StringsKt.isBlank(virtualQueueString2)) {
                        virtualQueueString2 = this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueBackupGroupNumberTitle) + ": ";
                    }
                } else if (StringsKt.isBlank(virtualQueueString)) {
                    virtualQueueString = this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueGroupNumberTitle) + ": ";
                }
            } else if (StringsKt.isBlank(virtualQueueString)) {
                virtualQueueString = this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueGroupNumberTitle) + ": ";
            }
            if (vqPosition != null && (boardingGroup = vqPosition.getBoardingGroup()) != null && (iIntValue = boardingGroup.intValue()) != 0) {
                boardingGroupDisplayName = vqPosition.getBoardingGroupDisplayName();
                if (boardingGroupDisplayName != null) {
                    if (StringsKt.contains$default(virtualQueueString, "groupNumber", false, 2, (Object) null)) {
                        themedString = this.recommenderThemer.getThemedString(virtualQueueString, MapsKt.mapOf(TuplesKt.to("groupNumber", boardingGroupDisplayName)));
                    } else {
                        themedString = virtualQueueString + " " + vqPosition.getBoardingGroupDisplayName();
                    }
                } else if (StringsKt.contains$default(virtualQueueString, "groupNumber", false, 2, (Object) null)) {
                    themedString = this.recommenderThemer.getThemedString(virtualQueueString, MapsKt.mapOf(TuplesKt.to("groupNumber", Integer.valueOf(iIntValue))));
                } else {
                    themedString = virtualQueueString + " " + iIntValue;
                }
                currentStatusDescription = ((Object) currentStatusDescription) + themedString;
            }
            if (vqTypeEnum == VQTypeEnum.Summoned) {
                return currentStatusDescription;
            }
            return ((Object) currentStatusDescription) + " \n";
        }
        if (StringsKt.isBlank(virtualQueueString2)) {
            virtualQueueString2 = this.recommenderThemer.getString(MerlinStringType.ItineraryVirtualQueueBackupGroupNumberTitle) + ": ";
        }
        virtualQueueString = virtualQueueString2;
        if (vqPosition != null) {
            boardingGroupDisplayName = vqPosition.getBoardingGroupDisplayName();
            if (boardingGroupDisplayName != null) {
                if (StringsKt.contains$default(virtualQueueString, "groupNumber", false, 2, (Object) null)) {
                    themedString = virtualQueueString + " " + vqPosition.getBoardingGroupDisplayName();
                } else {
                    themedString = this.recommenderThemer.getThemedString(virtualQueueString, MapsKt.mapOf(TuplesKt.to("groupNumber", boardingGroupDisplayName)));
                }
            } else if (StringsKt.contains$default(virtualQueueString, "groupNumber", false, 2, (Object) null)) {
                themedString = virtualQueueString + " " + iIntValue;
            } else {
                themedString = this.recommenderThemer.getThemedString(virtualQueueString, MapsKt.mapOf(TuplesKt.to("groupNumber", Integer.valueOf(iIntValue))));
            }
            currentStatusDescription = ((Object) currentStatusDescription) + themedString;
        }
        if (vqTypeEnum == VQTypeEnum.Summoned) {
            return currentStatusDescription;
        }
        return ((Object) currentStatusDescription) + " \n";
    }

    @Nullable
    public final DeepLinkNavigationEntry genDeepLinkFromMerlinString(@NotNull MerlinStringType merlinStringType, @NotNull String sourceId) {
        Intrinsics.checkNotNullParameter(merlinStringType, "merlinStringType");
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        String string = this.recommenderThemer.getString(merlinStringType);
        if (StringsKt.isBlank(string)) {
            return null;
        }
        return new DeepLinkNavigationEntry.b(this.recommenderThemer.getThemedString(string, MapsKt.mapOf(TuplesKt.to("sourceId", sourceId)))).k();
    }

    @Nullable
    public final DeepLinkNavigationEntry genDeepLinkFromPlan(@NotNull ItineraryItem.ItemType type, @NotNull UIRecommenderItem.Builder builder, @NotNull String sourceId) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        ItineraryPlanTypeData itineraryPlanType = this.recommenderThemer.getItineraryPlanType(type.getValue());
        if (itineraryPlanType == null) {
            return null;
        }
        String detailDeepLinkURL = itineraryPlanType.getDetailDeepLinkURL();
        if (!StringsKt.isBlank(sourceId)) {
            detailDeepLinkURL = this.recommenderThemer.getThemedString(itineraryPlanType.getDetailDeepLinkURL(), MapsKt.mapOf(TuplesKt.to("sourceId", sourceId)));
        }
        return new DeepLinkNavigationEntry.b(detailDeepLinkURL).k();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    @NotNull
    public final UIRecommenderItem.StatusInfo generateFriendsAndFamilyFooter(boolean isCurrentPark, @Nullable ItineraryItem itineraryItem, @Nullable List<ItineraryItem> itineraryCacheItems) {
        RecommenderIndicatorType recommenderIndicatorType;
        if (itineraryCacheItems != null) {
            List<ItineraryItem> list = itineraryCacheItems;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(((ItineraryItem) it.next()).getSourceId(), itineraryItem != null ? itineraryItem.getSourceId() : null)) {
                            if (isCurrentPark) {
                                recommenderIndicatorType = RecommenderIndicatorType.FNF;
                            } else {
                                recommenderIndicatorType = RecommenderIndicatorType.FNF_PARK;
                            }
                        }
                    }
                }
            }
            recommenderIndicatorType = RecommenderIndicatorType.FNF_DISABLED;
        } else if (isCurrentPark) {
            recommenderIndicatorType = RecommenderIndicatorType.FNF_PARK;
        } else {
            recommenderIndicatorType = RecommenderIndicatorType.FNF;
        }
        UIRecommenderItem.StatusInfo statusInfo = new UIRecommenderItem.StatusInfo();
        ItineraryIndicatorData itineraryIndicator = this.recommenderThemer.getItineraryIndicator(recommenderIndicatorType);
        if (itineraryIndicator != null) {
            statusInfo.setDescription(itineraryIndicator.getDescription());
            statusInfo.setIcon(this.recommenderThemer.getSpannedTextForHtmlChar(itineraryIndicator.getIcon()).toString());
            statusInfo.setIconBackgroundColor(itineraryIndicator.getIconBackgroundColor());
            statusInfo.setIconColor(itineraryIndicator.getIconColor());
            String analyticsType = itineraryIndicator.getAnalyticsType();
            if (analyticsType == null) {
                analyticsType = itineraryIndicator.getIndicatorType();
            }
            statusInfo.setUserAlertAnalyticsType(analyticsType);
        }
        return statusInfo;
    }

    @NotNull
    public final List<SList1> generateSListItemsForItineraryItem(int order, @Nullable String sectionOverrideText, @NotNull UIRecommenderItem uiRecommenderItem, @Nullable String typeOverride, boolean isMustDos, @NotNull String partySize) {
        Intrinsics.checkNotNullParameter(uiRecommenderItem, "uiRecommenderItem");
        Intrinsics.checkNotNullParameter(partySize, "partySize");
        ArrayList arrayList = new ArrayList();
        List sListItems = uiRecommenderItem.getSListItems();
        if (sListItems != null) {
            int i = 0;
            for (Object obj : sListItems) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SList1.Builder builder = (SList1.Builder) obj;
                builder.order(Integer.valueOf(order));
                if (typeOverride != null) {
                    builder.itinerarySListTypes((List) null);
                    builder.type(typeOverride);
                }
                if (StringsKt.equals$default(uiRecommenderItem.getItemType(), ItineraryItem.ItemType.VQR.getValue(), false, 2, (Object) null)) {
                    builder.itinerarySListTypes((List) null).moduleTitle("Recommended Activity").section("Genie Recommendations for Your Day").oneSourceId(MULTIPLE).partySizeMakeupData(partySize).type("RA|JOIN_VQ_ALL");
                }
                if (sectionOverrideText != null) {
                    builder.section(sectionOverrideText);
                }
                if (!isMustDos || i <= 0) {
                    arrayList.add(builder.build());
                }
                i = i2;
            }
        }
        return arrayList;
    }

    @NotNull
    public final AnalyticsUtils getAnalyticsUtils() {
        AnalyticsUtils analyticsUtils = this.analyticsUtils;
        if (analyticsUtils != null) {
            return analyticsUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsUtils");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.a getAppVersionUtils() {
        com.disney.wdpro.commons.utils.a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @NotNull
    public final f getAuthenticationManager() {
        f fVar = this.authenticationManager;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    @NotNull
    public final j getCommonsEnvironment() {
        j jVar = this.commonsEnvironment;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonsEnvironment");
        return null;
    }

    @NotNull
    public final DateTimeUtils getDateTimeUtils() {
        DateTimeUtils dateTimeUtils = this.dateTimeUtils;
        if (dateTimeUtils != null) {
            return dateTimeUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dateTimeUtils");
        return null;
    }

    @NotNull
    public final DestinationCode getDestinationCode() {
        DestinationCode destinationCode = this.destinationCode;
        if (destinationCode != null) {
            return destinationCode;
        }
        Intrinsics.throwUninitializedPropertyAccessException("destinationCode");
        return null;
    }

    @NotNull
    public final FacilityManager getFacilityManager() {
        FacilityManager facilityManager = this.facilityManager;
        if (facilityManager != null) {
            return facilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    @Nullable
    public final List<ILinkedGuest> getGuests() {
        return this.guests;
    }

    @NotNull
    public final z getMealPeriodRepository() {
        z zVar = this.mealPeriodRepository;
        if (zVar != null) {
            return zVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mealPeriodRepository");
        return null;
    }

    @NotNull
    public final MyPlansDashboardRepository getMyPlansDashboardRepository() {
        MyPlansDashboardRepository myPlansDashboardRepository = this.myPlansDashboardRepository;
        if (myPlansDashboardRepository != null) {
            return myPlansDashboardRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myPlansDashboardRepository");
        return null;
    }

    @NotNull
    public final RecommenderVQStatusUseCase getRecommenderVQStatusUseCase() {
        RecommenderVQStatusUseCase recommenderVQStatusUseCase = this.recommenderVQStatusUseCase;
        if (recommenderVQStatusUseCase != null) {
            return recommenderVQStatusUseCase;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderVQStatusUseCase");
        return null;
    }

    @NotNull
    public final RecommenderEnvironment getResortHybridEnvironment() {
        RecommenderEnvironment recommenderEnvironment = this.resortHybridEnvironment;
        if (recommenderEnvironment != null) {
            return recommenderEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("resortHybridEnvironment");
        return null;
    }

    @NotNull
    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
        return null;
    }

    @Nullable
    public final List<String> getVqExistingQueueIds() {
        return this.vqExistingQueueIds;
    }

    public final void setAnalyticsUtils(@NotNull AnalyticsUtils analyticsUtils) {
        Intrinsics.checkNotNullParameter(analyticsUtils, "<set-?>");
        this.analyticsUtils = analyticsUtils;
    }

    public final void setAppVersionUtils(@NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setAuthenticationManager(@NotNull f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "<set-?>");
        this.authenticationManager = fVar;
    }

    public final void setCommonsEnvironment(@NotNull j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<set-?>");
        this.commonsEnvironment = jVar;
    }

    public final void setDateTimeUtils(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "<set-?>");
        this.dateTimeUtils = dateTimeUtils;
    }

    public final void setDestinationCode(@NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(destinationCode, "<set-?>");
        this.destinationCode = destinationCode;
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setMealPeriodRepository(@NotNull z zVar) {
        Intrinsics.checkNotNullParameter(zVar, "<set-?>");
        this.mealPeriodRepository = zVar;
    }

    public final void setMyPlansDashboardRepository(@NotNull MyPlansDashboardRepository myPlansDashboardRepository) {
        Intrinsics.checkNotNullParameter(myPlansDashboardRepository, "<set-?>");
        this.myPlansDashboardRepository = myPlansDashboardRepository;
    }

    public final void setRecommenderVQStatusUseCase(@NotNull RecommenderVQStatusUseCase recommenderVQStatusUseCase) {
        Intrinsics.checkNotNullParameter(recommenderVQStatusUseCase, "<set-?>");
        this.recommenderVQStatusUseCase = recommenderVQStatusUseCase;
    }

    public final void setResortHybridEnvironment(@NotNull RecommenderEnvironment recommenderEnvironment) {
        Intrinsics.checkNotNullParameter(recommenderEnvironment, "<set-?>");
        this.resortHybridEnvironment = recommenderEnvironment;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setVqExistingQueueIds(@Nullable List<String> list) {
        this.vqExistingQueueIds = list;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 139681. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // com.disney.wdpro.recommender.ui.model.transformer.ItineraryItemTransformer
    @org.jetbrains.annotations.Nullable
    public com.disney.wdpro.recommender.core.model.UIRecommenderItem transform(@org.jetbrains.annotations.Nullable com.disney.wdpro.recommender.services.model.ItineraryItem r64, boolean r65, boolean r66, @org.jetbrains.annotations.Nullable java.util.List<com.disney.wdpro.recommender.services.model.ItineraryItem> r67) {
        /*
            Method dump skipped, instruction units count: 13968
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.recommender.ui.model.transformer.ItineraryItemAdapterTransformer.transform(com.disney.wdpro.recommender.services.model.ItineraryItem, boolean, boolean, java.util.List):com.disney.wdpro.recommender.core.model.UIRecommenderItem");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ItineraryItemAdapterTransformer(@NotNull Context context, @NotNull RecommenderThemer recommenderThemer, @Nullable List<? extends ILinkedGuest> list, @Nullable OldOnboardingViewModel oldOnboardingViewModel, @NotNull o oVar, @Nullable RecommenderEntryPoint recommenderEntryPoint) {
        super(UIRecommenderItem.class);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.context = context;
        this.recommenderThemer = recommenderThemer;
        this.guests = list;
        this.viewModel = oldOnboardingViewModel;
        this.crashHelper = oVar;
        this.entryPoint = recommenderEntryPoint;
        this.vqReminderParks = new ArrayList();
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }
}
