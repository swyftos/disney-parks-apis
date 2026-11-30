package com.disney.wdpro.recommender.core.themer;

import android.content.Context;
import android.text.Html;
import android.text.Spanned;
import com.disney.wdpro.dash.g;
import com.disney.wdpro.recommender.cms.database.RecommenderRepository;
import com.disney.wdpro.recommender.cms.database.dto.VirtualQueueDocument;
import com.disney.wdpro.recommender.cms.database.dto.model.BannerCopy;
import com.disney.wdpro.recommender.cms.database.dto.model.CompletedRecommendationAlertData;
import com.disney.wdpro.recommender.cms.database.dto.model.ConflictData;
import com.disney.wdpro.recommender.cms.database.dto.model.CreatePartyData;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardData;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardModuleData;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardTypeData;
import com.disney.wdpro.recommender.cms.database.dto.model.DateAndParkData;
import com.disney.wdpro.recommender.cms.database.dto.model.DatePickerErrorData;
import com.disney.wdpro.recommender.cms.database.dto.model.DinePlanData;
import com.disney.wdpro.recommender.cms.database.dto.model.DisplayableFacetData;
import com.disney.wdpro.recommender.cms.database.dto.model.DownForMaintenanceData;
import com.disney.wdpro.recommender.cms.database.dto.model.ExperienceCategoryData;
import com.disney.wdpro.recommender.cms.database.dto.model.ExperiencesData;
import com.disney.wdpro.recommender.cms.database.dto.model.GeniePlusData;
import com.disney.wdpro.recommender.cms.database.dto.model.GeniePlusFeaturePeekViewData;
import com.disney.wdpro.recommender.cms.database.dto.model.GeniePlusFeaturesData;
import com.disney.wdpro.recommender.cms.database.dto.model.GeniePlusUpsellBulletData;
import com.disney.wdpro.recommender.cms.database.dto.model.GetExpeditedAccessData;
import com.disney.wdpro.recommender.cms.database.dto.model.GetFlexExpeditedAccessData;
import com.disney.wdpro.recommender.cms.database.dto.model.GlobalsData;
import com.disney.wdpro.recommender.cms.database.dto.model.InterestCategoryData;
import com.disney.wdpro.recommender.cms.database.dto.model.InterestsData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryBannerData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryConflictTypeData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryDefaultParkHoursData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryIndicatorData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryPlanTypeData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItinerarySubmenuData;
import com.disney.wdpro.recommender.cms.database.dto.model.JoinVirtualQueueData;
import com.disney.wdpro.recommender.cms.database.dto.model.JustAMomentData;
import com.disney.wdpro.recommender.cms.database.dto.model.MediaFileData;
import com.disney.wdpro.recommender.cms.database.dto.model.MobileOrderPlanData;
import com.disney.wdpro.recommender.cms.database.dto.model.MustDosGroupTypeData;
import com.disney.wdpro.recommender.cms.database.dto.model.NotSoFastData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkHeaderData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkTimeData;
import com.disney.wdpro.recommender.cms.database.dto.model.PreferencesData;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderMaxRACardDisplayImpressionsConfig;
import com.disney.wdpro.recommender.cms.database.dto.model.RemovePlanData;
import com.disney.wdpro.recommender.cms.database.dto.model.StandbyPlanData;
import com.disney.wdpro.recommender.cms.database.dto.model.SwapExperienceData;
import com.disney.wdpro.recommender.cms.database.dto.model.TipData;
import com.disney.wdpro.recommender.cms.database.dto.model.VirtualQueuePlanData;
import com.disney.wdpro.recommender.cms.database.dto.model.WelcomeData;
import com.disney.wdpro.recommender.cms.database.dto.model.WhyThisData;
import com.disney.wdpro.recommender.cms.database.dto.model.virtualqueue.ProgressData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.fragments.InterestsFragment;
import com.disney.wdpro.recommender.services.model.AnimUtils;
import com.disney.wdpro.recommender.services.model.ConflictType;
import com.disney.wdpro.recommender.services.model.ModulesEnumsMapperKt;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import com.disney.wdpro.recommender.services.model.RecommenderIndicatorType;
import com.disney.wdpro.recommender.services.model.V3WhyThis;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.service.business.DestinationCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000ò\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u0000 ë\u00012\u00020\u0001:\u0002ë\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0012¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0012¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u0014J\u000f\u0010\u001f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001f\u0010\u000eJ\u001d\u0010#\u001a\u00020\"2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0 H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\fH\u0016¢\u0006\u0004\b%\u0010\u000eJ\u0017\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u000fH\u0016¢\u0006\u0004\b'\u0010\u0012J\u000f\u0010(\u001a\u00020\fH\u0016¢\u0006\u0004\b(\u0010\u000eJ!\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)2\b\b\u0002\u0010&\u001a\u00020\u000fH\u0016¢\u0006\u0004\b,\u0010-J!\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.2\b\b\u0002\u0010&\u001a\u00020\u000fH\u0016¢\u0006\u0004\b0\u00101J5\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020.2\b\b\u0002\u0010&\u001a\u00020\u000f2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000102H\u0016¢\u0006\u0004\b0\u00104J)\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0 2\u0006\u0010/\u001a\u0002052\b\b\u0002\u0010&\u001a\u00020\u000fH\u0016¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u0004\u0018\u00010\u000f2\u0006\u00108\u001a\u00020\u000fH\u0016¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\u0004\u0018\u00010;2\u0006\u00108\u001a\u00020\u000fH\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J+\u0010?\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020>2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000102H\u0016¢\u0006\u0004\b?\u0010AJ+\u0010C\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u000f2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000102H\u0016¢\u0006\u0004\bC\u0010DJ\u0017\u0010F\u001a\u00020)2\u0006\u0010/\u001a\u00020EH\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020I2\u0006\u0010/\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020\f2\u0006\u0010/\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NJ\u0011\u0010P\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\bP\u0010QJ'\u0010U\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020S02j\u0002`T2\u0006\u0010/\u001a\u00020RH\u0016¢\u0006\u0004\bU\u0010VJ+\u0010X\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020S\u0018\u000102j\u0004\u0018\u0001`T2\u0006\u0010W\u001a\u00020\u000fH\u0016¢\u0006\u0004\bX\u0010YJ\u0019\u0010[\u001a\u0004\u0018\u00010Z2\u0006\u0010W\u001a\u00020\u000fH\u0016¢\u0006\u0004\b[\u0010\\J\u0019\u0010`\u001a\u0004\u0018\u00010_2\u0006\u0010^\u001a\u00020]H\u0016¢\u0006\u0004\b`\u0010aJ\u0017\u0010b\u001a\n\u0012\u0004\u0012\u00020_\u0018\u00010 H\u0016¢\u0006\u0004\bb\u0010cJ\u0019\u0010d\u001a\u0004\u0018\u00010_2\u0006\u0010^\u001a\u00020]H\u0016¢\u0006\u0004\bd\u0010aJ\u0017\u0010f\u001a\n\u0012\u0004\u0012\u00020e\u0018\u00010 H\u0016¢\u0006\u0004\bf\u0010cJ\u0017\u0010h\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010 H\u0016¢\u0006\u0004\bh\u0010cJ\u0017\u0010j\u001a\n\u0012\u0004\u0012\u00020i\u0018\u00010 H\u0016¢\u0006\u0004\bj\u0010cJ\u0019\u0010l\u001a\u0004\u0018\u00010k2\u0006\u0010/\u001a\u00020\u000fH\u0016¢\u0006\u0004\bl\u0010mJ\u0019\u0010p\u001a\u0004\u0018\u00010o2\u0006\u0010/\u001a\u00020nH\u0016¢\u0006\u0004\bp\u0010qJ\u0019\u0010r\u001a\u0004\u0018\u00010o2\u0006\u0010/\u001a\u00020\u000fH\u0016¢\u0006\u0004\br\u0010sJ\u0017\u0010u\u001a\n\u0012\u0004\u0012\u00020t\u0018\u00010 H\u0016¢\u0006\u0004\bu\u0010cJ\u0019\u0010x\u001a\u0004\u0018\u00010w2\u0006\u0010v\u001a\u00020\u000fH\u0016¢\u0006\u0004\bx\u0010yJ\u0019\u0010{\u001a\u0004\u0018\u00010w2\u0006\u0010z\u001a\u00020\u000fH\u0016¢\u0006\u0004\b{\u0010yJ\u0019\u0010}\u001a\u0004\u0018\u00010w2\u0006\u0010|\u001a\u00020\u000fH\u0016¢\u0006\u0004\b}\u0010yJ\u001a\u0010\u007f\u001a\u0004\u0018\u00010~2\u0006\u0010/\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001a\u0010\u0082\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0081\u0001\u0018\u00010 H\u0016¢\u0006\u0005\b\u0082\u0001\u0010cJ\u001e\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00012\u0007\u0010/\u001a\u00030\u0083\u0001H\u0016¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001a\u0010\u0088\u0001\u001a\u000b\u0012\u0005\u0012\u00030\u0087\u0001\u0018\u00010 H\u0016¢\u0006\u0005\b\u0088\u0001\u0010cJ\u001b\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u000f2\u0006\u0010W\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u0089\u0001\u0010:J\u0013\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0005\b\u008a\u0001\u0010\u0014J\u0015\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008b\u0001H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001e\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00012\u0007\u0010\u008e\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001e\u0010\u0092\u0001\u001a\u0004\u0018\u00010t2\b\u0010/\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u0018\u0010\u0095\u0001\u001a\t\u0012\u0005\u0012\u00030\u0094\u00010 H\u0016¢\u0006\u0005\b\u0095\u0001\u0010cJ\u0018\u0010\u0097\u0001\u001a\t\u0012\u0005\u0012\u00030\u0096\u00010 H\u0016¢\u0006\u0005\b\u0097\u0001\u0010cJ\u0018\u0010\u0099\u0001\u001a\t\u0012\u0005\u0012\u00030\u0098\u00010 H\u0016¢\u0006\u0005\b\u0099\u0001\u0010cJ\u0015\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u0001H\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u001b\u0010\u009e\u0001\u001a\u00020;2\u0007\u0010/\u001a\u00030\u009d\u0001H\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J\u001a\u0010¡\u0001\u001a\u00020;2\u0007\u0010 \u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b¡\u0001\u0010=J\u001a\u0010£\u0001\u001a\u00020\u000f2\u0007\u0010¢\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b£\u0001\u0010:J\u001a\u0010¤\u0001\u001a\u00020\u000f2\u0007\u0010¢\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b¤\u0001\u0010:J\u001a\u0010¦\u0001\u001a\u000b\u0012\u0005\u0012\u00030¥\u0001\u0018\u00010 H\u0016¢\u0006\u0005\b¦\u0001\u0010cR\u0015\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0007\n\u0005\b\u0003\u0010§\u0001R\u0015\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0007\n\u0005\b\u0005\u0010¨\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0012X\u0092\u0004¢\u0006\u0007\n\u0005\b\u0007\u0010©\u0001R\u0015\u0010\t\u001a\u00020\b8\u0012X\u0092\u0004¢\u0006\u0007\n\u0005\b\t\u0010ª\u0001R\u001c\u0010¬\u0001\u001a\u0005\u0018\u00010«\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u001c\u0010¯\u0001\u001a\u0005\u0018\u00010®\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u001b\u0010±\u0001\u001a\u0004\u0018\u00010\u00198\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001c\u0010´\u0001\u001a\u0005\u0018\u00010³\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u001c\u0010·\u0001\u001a\u0005\u0018\u00010¶\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u001c\u0010º\u0001\u001a\u0005\u0018\u00010¹\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001c\u0010½\u0001\u001a\u0005\u0018\u00010¼\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R\u001c\u0010À\u0001\u001a\u0005\u0018\u00010¿\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u001c\u0010Ã\u0001\u001a\u0005\u0018\u00010Â\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u001b\u0010Å\u0001\u001a\u0004\u0018\u00010\u001c8\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u001c\u0010È\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u001c\u0010Ë\u0001\u001a\u0005\u0018\u00010Ê\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R\u001c\u0010Î\u0001\u001a\u0005\u0018\u00010Í\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u001c\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ð\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u001c\u0010Ô\u0001\u001a\u0005\u0018\u00010Ó\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u001c\u0010×\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R\u001c\u0010Ú\u0001\u001a\u0005\u0018\u00010Ù\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u001c\u0010Ý\u0001\u001a\u0005\u0018\u00010Ü\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R'\u0010á\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0005\u0012\u00030à\u00010ß\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\bá\u0001\u0010â\u0001R\u001c\u0010ã\u0001\u001a\u0005\u0018\u00010à\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u0017\u0010å\u0001\u001a\u00020\u000f8\u0012X\u0092D¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u0017\u0010ç\u0001\u001a\u00020\u000f8\u0012X\u0092D¢\u0006\b\n\u0006\bç\u0001\u0010æ\u0001R\u0017\u0010è\u0001\u001a\u00020\u000f8\u0012X\u0092D¢\u0006\b\n\u0006\bè\u0001\u0010æ\u0001R\u0017\u0010é\u0001\u001a\u00020\u000f8\u0012X\u0092D¢\u0006\b\n\u0006\bé\u0001\u0010æ\u0001R\u0017\u0010ê\u0001\u001a\u00020\u000f8\u0012X\u0092D¢\u0006\b\n\u0006\bê\u0001\u0010æ\u0001¨\u0006ì\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/cms/database/RecommenderRepository;", "recommenderRepository", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/cms/database/RecommenderRepository;Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;Lcom/disney/wdpro/service/business/DestinationCode;)V", "", "loadDocuments", "()Z", "", "queueContentId", "loadVirtualQueueDocument", "(Ljava/lang/String;)Z", "getDrawableFolder", "()Ljava/lang/String;", "getDefaultMerlinContentId", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardData;", "getDashboardDocumentResult", "()Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryData;", "getItineraryDocumentResult", "getDefaultVirtualQueueContentId", "refreshDocuments", "", "queueContentIds", "", "refreshVirtualQueueDocuments", "(Ljava/util/List;)V", "refreshGlobalDocuments", "contentId", "setCurrentVirtualQueueContent", "setCurrentVirtualQueueContentToDefault", "", "progressState", "Lcom/disney/wdpro/recommender/cms/database/dto/model/virtualqueue/ProgressData;", "getVirtualQueueProgressData", "(ILjava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/virtualqueue/ProgressData;", "Lcom/disney/wdpro/recommender/core/themer/VQStringType;", RecommenderThemerConstants.TYPE, "getVirtualQueueString", "(Lcom/disney/wdpro/recommender/core/themer/VQStringType;Ljava/lang/String;)Ljava/lang/String;", "", "replacements", "(Lcom/disney/wdpro/recommender/core/themer/VQStringType;Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "Lcom/disney/wdpro/recommender/core/themer/VQAnimUrlType;", "getAnimUrlList", "(Lcom/disney/wdpro/recommender/core/themer/VQAnimUrlType;Ljava/lang/String;)Ljava/util/List;", "key", "getExperienceDataStringForKey", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/text/Spanned;", "getExperienceDataPeptasiaForKey", "(Ljava/lang/String;)Landroid/text/Spanned;", "Lcom/disney/wdpro/recommender/core/themer/MerlinStringType;", "getString", "(Lcom/disney/wdpro/recommender/core/themer/MerlinStringType;)Ljava/lang/String;", "(Lcom/disney/wdpro/recommender/core/themer/MerlinStringType;Ljava/util/Map;)Ljava/lang/String;", "string", "getThemedString", "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "Lcom/disney/wdpro/recommender/core/themer/MerlinIntType;", "getInt", "(Lcom/disney/wdpro/recommender/core/themer/MerlinIntType;)I", "Lcom/disney/wdpro/recommender/core/themer/MerlinFloatType;", "", "getFloat", "(Lcom/disney/wdpro/recommender/core/themer/MerlinFloatType;)F", "Lcom/disney/wdpro/recommender/core/themer/MerlinBooleanType;", "getBoolean", "(Lcom/disney/wdpro/recommender/core/themer/MerlinBooleanType;)Z", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DatePickerErrorData;", "getDatePickerErrorData", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/DatePickerErrorData;", "Lcom/disney/wdpro/recommender/core/themer/MerlinImageType;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "getImage", "(Lcom/disney/wdpro/recommender/core/themer/MerlinImageType;)Ljava/util/Map;", RecommenderConstants.ID, "getFacetImage", "(Ljava/lang/String;)Ljava/util/Map;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;", "getDashboardType", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;", "Lcom/disney/wdpro/recommender/services/model/ConflictType;", "conflictType", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ConflictData;", "getConflict", "(Lcom/disney/wdpro/recommender/services/model/ConflictType;)Lcom/disney/wdpro/recommender/cms/database/dto/model/ConflictData;", "getJAMConflicts", "()Ljava/util/List;", "getJAMConflict", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DisplayableFacetData;", "getDisplayableFacets", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ExperienceCategoryData;", "getExperienceCategories", "Lcom/disney/wdpro/recommender/cms/database/dto/model/InterestCategoryData;", "getInterestCategories", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryConflictTypeData;", "getItineraryConflictType", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryConflictTypeData;", "Lcom/disney/wdpro/recommender/core/utils/RecommenderIndicatorType;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryIndicatorData;", "getItineraryIndicator", "(Lcom/disney/wdpro/recommender/core/utils/RecommenderIndicatorType;)Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryIndicatorData;", "getItineraryIndicatorByKey", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryIndicatorData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryBannerData;", "getItineraryBanner", "facilityId", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryParkHeaderData;", "getItineraryParkHeader", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryParkHeaderData;", "cmeParkPassId", "getItineraryParkHeaderFromCmeParkPassId", "parkPassId", "getItineraryParkHeaderFromParkPassId", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryPlanTypeData;", "getItineraryPlanType", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryPlanTypeData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MustDosGroupTypeData;", "getMustDosGroupTypes", "Lcom/disney/wdpro/recommender/services/model/V3WhyThis;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/WhyThisData;", "getItineraryWhyThis", "(Lcom/disney/wdpro/recommender/services/model/V3WhyThis;)Lcom/disney/wdpro/recommender/cms/database/dto/model/WhyThisData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkHeaderData;", "getParkHeaders", "getForecastedWaitMapping", "getCompletedRecommendationEnabledEntityTypes", "Lcom/disney/wdpro/recommender/cms/database/dto/model/CompletedRecommendationAlertData;", "getCompletedRecommendationAlertData", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/CompletedRecommendationAlertData;", "parkId", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryDefaultParkHoursData;", "getDefaultParkHours", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryDefaultParkHoursData;", "getGeniePlusBannerStateData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryBannerData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusFeaturePeekViewData;", "getGeniePlusFeaturesPeekViewData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardModuleData;", "getDashboardModulesData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/BannerCopy;", "getDashboardModulesV2Data", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderMaxRACardDisplayImpressionsConfig;", "getMaxRACardDisplayImpressionsData", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderMaxRACardDisplayImpressionsConfig;", "Lcom/disney/wdpro/recommender/core/themer/MerlinIconType;", "getPeptasiaIcon", "(Lcom/disney/wdpro/recommender/core/themer/MerlinIconType;)Landroid/text/Spanned;", "htmlChar", "getSpannedTextForHtmlChar", "file", "getImageUrl", "getLottieUrl", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusUpsellBulletData;", "getGeniePlusUpsellBullets", "Landroid/content/Context;", "Lcom/disney/wdpro/recommender/cms/database/RecommenderRepository;", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "Lcom/disney/wdpro/service/business/DestinationCode;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GlobalsData;", "globalsData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GlobalsData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/CreatePartyData;", "createPartyData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/CreatePartyData;", "dashboardData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DateAndParkData;", "dateAndParkData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DateAndParkData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ExperiencesData;", "experiencesData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ExperiencesData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusData;", "geniePlusData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GetExpeditedAccessData;", "getExpeditedAccessData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GetExpeditedAccessData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GetFlexExpeditedAccessData;", "getFlexExpeditedAccessData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GetFlexExpeditedAccessData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/InterestsData;", "interestsData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/InterestsData;", "itineraryData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/JoinVirtualQueueData;", "joinVirtualQueueData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/JoinVirtualQueueData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/JustAMomentData;", "justAMomentData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/JustAMomentData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/NotSoFastData;", "notSoFastData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/NotSoFastData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkTimeData;", "parkTimeData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkTimeData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/PreferencesData;", "preferencesData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/PreferencesData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RemovePlanData;", "removePlanData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RemovePlanData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/SwapExperienceData;", "swapExperienceData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/SwapExperienceData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/WelcomeData;", "welcomeData", "Lcom/disney/wdpro/recommender/cms/database/dto/model/WelcomeData;", "", "Lcom/disney/wdpro/recommender/cms/database/dto/VirtualQueueDocument;", "queueDocuments", "Ljava/util/Map;", "currentQueueDocument", "Lcom/disney/wdpro/recommender/cms/database/dto/VirtualQueueDocument;", "DRAWABLE_MDPI", "Ljava/lang/String;", "DRAWABLE_HDPI", "DRAWABLE_XHDPI", "DRAWABLE_XXHDPI", "DRAWABLE_XXXHDPI", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderThemer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderThemer.kt\ncom/disney/wdpro/recommender/core/themer/RecommenderThemer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1734:1\n1869#2,2:1735\n1617#2,9:1737\n1869#2:1746\n1870#2:1748\n1626#2:1749\n774#2:1750\n865#2,2:1751\n1617#2,9:1753\n1869#2:1762\n1870#2:1764\n1626#2:1765\n774#2:1766\n865#2,2:1767\n295#2,2:1769\n230#2,2:1771\n295#2,2:1773\n230#2,2:1775\n230#2,2:1777\n230#2,2:1779\n295#2,2:1781\n230#2,2:1783\n295#2,2:1785\n230#2,2:1787\n295#2,2:1789\n230#2,2:1791\n295#2,2:1793\n230#2,2:1795\n295#2,2:1797\n230#2,2:1799\n295#2,2:1801\n230#2,2:1803\n295#2,2:1807\n295#2,2:1809\n295#2,2:1811\n295#2,2:1813\n295#2,2:1815\n295#2,2:1817\n774#2:1819\n865#2,2:1820\n295#2,2:1822\n295#2,2:1824\n295#2,2:1826\n295#2,2:1828\n295#2,2:1830\n774#2:1832\n865#2,2:1833\n295#2,2:1835\n295#2,2:1837\n1#3:1747\n1#3:1763\n216#4,2:1805\n*S KotlinDebug\n*F\n+ 1 RecommenderThemer.kt\ncom/disney/wdpro/recommender/core/themer/RecommenderThemer\n*L\n138#1:1735,2\n394#1:1737,9\n394#1:1746\n394#1:1748\n394#1:1749\n394#1:1750\n394#1:1751,2\n402#1:1753,9\n402#1:1762\n402#1:1764\n402#1:1765\n402#1:1766\n402#1:1767,2\n1190#1:1769,2\n1192#1:1771,2\n1193#1:1773,2\n1194#1:1775,2\n1195#1:1777,2\n1196#1:1779,2\n1197#1:1781,2\n1198#1:1783,2\n1199#1:1785,2\n1200#1:1787,2\n1201#1:1789,2\n1202#1:1791,2\n1203#1:1793,2\n1204#1:1795,2\n1205#1:1797,2\n1206#1:1799,2\n1207#1:1801,2\n1209#1:1803,2\n1482#1:1807,2\n1486#1:1809,2\n1494#1:1811,2\n1510#1:1813,2\n1514#1:1815,2\n1518#1:1817,2\n1522#1:1819\n1522#1:1820,2\n1526#1:1822,2\n1530#1:1824,2\n1534#1:1826,2\n1538#1:1828,2\n1546#1:1830,2\n1571#1:1832\n1571#1:1833,2\n1572#1:1835,2\n1584#1:1837,2\n394#1:1747\n402#1:1763\n1351#1:1805,2\n*E\n"})
public class RecommenderThemer {

    @NotNull
    public static final String CLOSING_TOKEN = "]";

    @NotNull
    public static final String DRAWABLE_FOLDER_PLACEHOLDER = "[drawableFolder]";

    @NotNull
    public static final String HTTPS_PREFIX = "https:";

    @NotNull
    public static final String HTTP_PREFIX = "http:";

    @NotNull
    public static final String OPENING_TOKEN = "[";

    @NotNull
    private final String DRAWABLE_HDPI;

    @NotNull
    private final String DRAWABLE_MDPI;

    @NotNull
    private final String DRAWABLE_XHDPI;

    @NotNull
    private final String DRAWABLE_XXHDPI;

    @NotNull
    private final String DRAWABLE_XXXHDPI;

    @NotNull
    private final Context context;

    @Nullable
    private CreatePartyData createPartyData;

    @Nullable
    private VirtualQueueDocument currentQueueDocument;

    @Nullable
    private DashboardData dashboardData;

    @Nullable
    private DateAndParkData dateAndParkData;

    @NotNull
    private final DestinationCode destinationCode;

    @Nullable
    private ExperiencesData experiencesData;

    @Nullable
    private GeniePlusData geniePlusData;

    @Nullable
    private GetExpeditedAccessData getExpeditedAccessData;

    @Nullable
    private GetFlexExpeditedAccessData getFlexExpeditedAccessData;

    @Nullable
    private GlobalsData globalsData;

    @Nullable
    private InterestsData interestsData;

    @Nullable
    private ItineraryData itineraryData;

    @Nullable
    private JoinVirtualQueueData joinVirtualQueueData;

    @Nullable
    private JustAMomentData justAMomentData;

    @Nullable
    private NotSoFastData notSoFastData;

    @Nullable
    private ParkTimeData parkTimeData;

    @NotNull
    private final PicassoUtils picassoUtils;

    @Nullable
    private PreferencesData preferencesData;

    @NotNull
    private Map<String, VirtualQueueDocument> queueDocuments;

    @NotNull
    private final RecommenderRepository recommenderRepository;

    @Nullable
    private RemovePlanData removePlanData;

    @Nullable
    private SwapExperienceData swapExperienceData;

    @Nullable
    private WelcomeData welcomeData;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;
        public static final /* synthetic */ int[] $EnumSwitchMapping$7;

        static {
            int[] iArr = new int[VQStringType.values().length];
            try {
                iArr[VQStringType.NonAttractionHeight.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VQStringType.NonAttractionInfoLinkText.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VQStringType.NonAttractionInfoLinkUrl.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VQStringType.NonAttractionLocatedAt.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VQStringType.NonAttractionPark.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VQStringType.NonAttractionSubpark.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VQStringType.PositionGroupLabel.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[VQStringType.PositionBackgroupGroupLabel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VQAnimUrlType.values().length];
            try {
                iArr2[VQAnimUrlType.HumorAnimUrls.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[VQAnimUrlType.IdleAnimUrls.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[VQAnimUrlType.ProgressAnimUrls.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[VQAnimUrlType.ProgressBarAnimUrls.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[MerlinStringType.values().length];
            try {
                iArr3[MerlinStringType.BackgroundBackgroundImageUrl.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[MerlinStringType.BackgroundProgressControlCombinedStarAnimationUrl.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[MerlinStringType.BackgroundProgressControlAccessibility.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[MerlinStringType.ChatWithCastFooterPrompt.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[MerlinStringType.ChatWithCastFooterCta.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[MerlinStringType.ChatWithCastFooterCtaDeepLink.ordinal()] = 6;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[MerlinStringType.CommonAccessibilityAccessibility.ordinal()] = 7;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[MerlinStringType.CommonAccessibilityAlert.ordinal()] = 8;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[MerlinStringType.CommonAccessibilityButton.ordinal()] = 9;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[MerlinStringType.CommonAccessibilityChecked.ordinal()] = 10;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[MerlinStringType.CommonAccessibilityCheckbox.ordinal()] = 11;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr3[MerlinStringType.CommonAccessibilityHeading.ordinal()] = 12;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr3[MerlinStringType.CommonAccessibilityImage.ordinal()] = 13;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr3[MerlinStringType.CommonAccessibilitySelected.ordinal()] = 14;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr3[MerlinStringType.CommonAccessibilityTip.ordinal()] = 15;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr3[MerlinStringType.CommonAccessibilityUnchecked.ordinal()] = 16;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr3[MerlinStringType.CommonAgeAdultString.ordinal()] = 17;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr3[MerlinStringType.CommonAgeInfantString.ordinal()] = 18;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr3[MerlinStringType.CommonBaseAssetImageFolder.ordinal()] = 19;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr3[MerlinStringType.CommonBaseAssetLottieFolder.ordinal()] = 20;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr3[MerlinStringType.CommonBaseAssetUrl.ordinal()] = 21;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr3[MerlinStringType.CommonCancel.ordinal()] = 22;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr3[MerlinStringType.CommonClose.ordinal()] = 23;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr3[MerlinStringType.CommonContinue.ordinal()] = 24;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr3[MerlinStringType.CommonLottieLoader.ordinal()] = 25;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr3[MerlinStringType.CommonOk.ordinal()] = 26;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr3[MerlinStringType.CommonSkip.ordinal()] = 27;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyAnyoneElseHeader.ordinal()] = 28;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyHeader.ordinal()] = 29;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyDescription.ordinal()] = 30;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyJoinLoading.ordinal()] = 31;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyLoadingDescription.ordinal()] = 32;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyContinueCta.ordinal()] = 33;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyAccessibilityAddGuest.ordinal()] = 34;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyAccessibilityRemoveGuest.ordinal()] = 35;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyNotInPartyHeader.ordinal()] = 36;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyScreenTitle.ordinal()] = 37;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                iArr3[MerlinStringType.CreatePartySelectAllDescription.ordinal()] = 38;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyTransitionDescription.ordinal()] = 39;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyYourPartyHeader.ordinal()] = 40;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyYourPartyHeaderAccessibility.ordinal()] = 41;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyYourPartyHeaderNoCountAccessibility.ordinal()] = 42;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyYourPartySizeHeader.ordinal()] = 43;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyYourPartySingularHeaderAccessibility.ordinal()] = 44;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyYourPartySizeSubtitle.ordinal()] = 45;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyAccessibilityAllGuestsAdded.ordinal()] = 46;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyAccessibilityAllGuestsRemoved.ordinal()] = 47;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyGuestFirstLastName.ordinal()] = 48;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyGuestFirstLastSuffixName.ordinal()] = 49;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyPrimaryGuestFullName.ordinal()] = 50;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyGuestAge.ordinal()] = 51;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyGuestPass.ordinal()] = 52;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyGetLinkedGuestsErrorMessage.ordinal()] = 53;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyGetLinkedGuestsErrorTitle.ordinal()] = 54;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyPartySizeLimitErrorMessage.ordinal()] = 55;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyPartySizeLimitErrorTitle.ordinal()] = 56;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyValidatePartyErrorMessage.ordinal()] = 57;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyValidatePartyErrorTitle.ordinal()] = 58;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyNoTicketsDescription.ordinal()] = 59;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyNoTicketsHeader.ordinal()] = 60;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyNoValidGuestErrorMessage.ordinal()] = 61;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyNoValidGuestErrorTitle.ordinal()] = 62;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyLinkTicketsCta.ordinal()] = 63;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyLinkTicketsDeeplink.ordinal()] = 64;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyTicketDescription.ordinal()] = 65;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                iArr3[MerlinStringType.CreatePartySpecialEventDescription.ordinal()] = 66;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyPackageDescription.ordinal()] = 67;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyPackageTicketDescription.ordinal()] = 68;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyMixedParksErrorMessage.ordinal()] = 69;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyMixedParksErrorTitle.ordinal()] = 70;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyNotEligibleHeader.ordinal()] = 71;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyNotEligibleDescription.ordinal()] = 72;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyNotEligibleNoTicketDescription.ordinal()] = 73;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyNotEligibleNoTicketParkDescription.ordinal()] = 74;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyNotEligibleNoPassDescription.ordinal()] = 75;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyNotEligibleNoPassTimeDescription.ordinal()] = 76;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyNotEligibleNoParkHopperDescription.ordinal()] = 77;
            } catch (NoSuchFieldError unused89) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyNotEligibleUnknownDescription.ordinal()] = 78;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyUnavailableClose.ordinal()] = 79;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyUnavailableDescription.ordinal()] = 80;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyUnavailableHeader.ordinal()] = 81;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                iArr3[MerlinStringType.CreatePartyUnavailableTryAgain.ordinal()] = 82;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                iArr3[MerlinStringType.DashboardAccessibilityPlanCount.ordinal()] = 83;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                iArr3[MerlinStringType.DashboardAccessibilityTotalPlanCount.ordinal()] = 84;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                iArr3[MerlinStringType.DashboardAccessibilityTotalRecommendationCount.ordinal()] = 85;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                iArr3[MerlinStringType.DashboardMinAppVersion.ordinal()] = 86;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                iArr3[MerlinStringType.DashboardMinAppVersionV2.ordinal()] = 87;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                iArr3[MerlinStringType.DashboardNextPlansAnalyticsSubCardClickAction.ordinal()] = 88;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                iArr3[MerlinStringType.DashboardNextPlansGEXPStatusFormat.ordinal()] = 89;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                iArr3[MerlinStringType.DashboardNextPlansLinkTypeContent.ordinal()] = 90;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                iArr3[MerlinStringType.DashboardNextPlansLinkTypeFooterButton.ordinal()] = 91;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                iArr3[MerlinStringType.DashboardNextPlansLinkTypePrimaryButton.ordinal()] = 92;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                iArr3[MerlinStringType.DashboardNextPlansLinkTypeSecondaryButton.ordinal()] = 93;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                iArr3[MerlinStringType.DashboardNextPlansSListFormat.ordinal()] = 94;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                iArr3[MerlinStringType.DashboardNextPlansVQStatusFormat.ordinal()] = 95;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                iArr3[MerlinStringType.DashboardProgress0Url.ordinal()] = 96;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                iArr3[MerlinStringType.DashboardProgress1Url.ordinal()] = 97;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                iArr3[MerlinStringType.DashboardProgress2Url.ordinal()] = 98;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                iArr3[MerlinStringType.DashboardProgress3Url.ordinal()] = 99;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                iArr3[MerlinStringType.DashboardProgress4Url.ordinal()] = 100;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                iArr3[MerlinStringType.DashboardProgress5Url.ordinal()] = 101;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                iArr3[MerlinStringType.DashboardProgress0Accessibility.ordinal()] = 102;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                iArr3[MerlinStringType.DashboardProgress1Accessibility.ordinal()] = 103;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                iArr3[MerlinStringType.DashboardProgress2Accessibility.ordinal()] = 104;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                iArr3[MerlinStringType.DashboardProgress3Accessibility.ordinal()] = 105;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                iArr3[MerlinStringType.DashboardProgress4Accessibility.ordinal()] = 106;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                iArr3[MerlinStringType.DashboardProgress5Accessibility.ordinal()] = 107;
            } catch (NoSuchFieldError unused119) {
            }
            try {
                iArr3[MerlinStringType.DinePlanCancelWalkUpDescription.ordinal()] = 108;
            } catch (NoSuchFieldError unused120) {
            }
            try {
                iArr3[MerlinStringType.DinePlanWalkUpDinePrimaryCta.ordinal()] = 109;
            } catch (NoSuchFieldError unused121) {
            }
            try {
                iArr3[MerlinStringType.DinePlanWalkUpDinePrimaryCtaDeepLink.ordinal()] = 110;
            } catch (NoSuchFieldError unused122) {
            }
            try {
                iArr3[MerlinStringType.DinePlanWalkUpDineTimeAddedDescription.ordinal()] = 111;
            } catch (NoSuchFieldError unused123) {
            }
            try {
                iArr3[MerlinStringType.DinePlanCheckInPrimaryCta.ordinal()] = 112;
            } catch (NoSuchFieldError unused124) {
            }
            try {
                iArr3[MerlinStringType.DinePlanCheckInPrimaryCtaDeepLink.ordinal()] = 113;
            } catch (NoSuchFieldError unused125) {
            }
            try {
                iArr3[MerlinStringType.DinePlanCheckInPrimaryCtaDeepLinkParam.ordinal()] = 114;
            } catch (NoSuchFieldError unused126) {
            }
            try {
                iArr3[MerlinStringType.DinePlanCheckAvailabilityPrimaryCta.ordinal()] = 115;
            } catch (NoSuchFieldError unused127) {
            }
            try {
                iArr3[MerlinStringType.DinePlanCheckAvailabilityPrimaryCtaDeepLink.ordinal()] = 116;
            } catch (NoSuchFieldError unused128) {
            }
            try {
                iArr3[MerlinStringType.DownForMaintenanceDescription.ordinal()] = 117;
            } catch (NoSuchFieldError unused129) {
            }
            try {
                iArr3[MerlinStringType.DownForMaintenanceTitle.ordinal()] = 118;
            } catch (NoSuchFieldError unused130) {
            }
            try {
                iArr3[MerlinStringType.ErrorBannersGenericErrorMessage.ordinal()] = 119;
            } catch (NoSuchFieldError unused131) {
            }
            try {
                iArr3[MerlinStringType.ErrorBannersGenericErrorTitle.ordinal()] = 120;
            } catch (NoSuchFieldError unused132) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesAccessibilityCheckbox.ordinal()] = 121;
            } catch (NoSuchFieldError unused133) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesAccessibilityHeader.ordinal()] = 122;
            } catch (NoSuchFieldError unused134) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesAccessibilityHint.ordinal()] = 123;
            } catch (NoSuchFieldError unused135) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesAccessibilityHintSkip.ordinal()] = 124;
            } catch (NoSuchFieldError unused136) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesAccessibilityTab.ordinal()] = 125;
            } catch (NoSuchFieldError unused137) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesAttractionHeader.ordinal()] = 126;
            } catch (NoSuchFieldError unused138) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesClosedDescription.ordinal()] = 127;
            } catch (NoSuchFieldError unused139) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesDiningHeader.ordinal()] = 128;
            } catch (NoSuchFieldError unused140) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesEntertainmentHeader.ordinal()] = 129;
            } catch (NoSuchFieldError unused141) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesExperiencesHeader.ordinal()] = 130;
            } catch (NoSuchFieldError unused142) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesLoadingDescription.ordinal()] = 131;
            } catch (NoSuchFieldError unused143) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesMaxLimitErrorDescription.ordinal()] = 132;
            } catch (NoSuchFieldError unused144) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesTypeMaxLimitErrorDescription.ordinal()] = 133;
            } catch (NoSuchFieldError unused145) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesMaxLimitErrorHeader.ordinal()] = 134;
            } catch (NoSuchFieldError unused146) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesRefurbishmentDescription.ordinal()] = 135;
            } catch (NoSuchFieldError unused147) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesSaveCta.ordinal()] = 136;
            } catch (NoSuchFieldError unused148) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesSaveDescription.ordinal()] = 137;
            } catch (NoSuchFieldError unused149) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesSaveErrorMessage.ordinal()] = 138;
            } catch (NoSuchFieldError unused150) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesSaveErrorTitle.ordinal()] = 139;
            } catch (NoSuchFieldError unused151) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesScreenTitle.ordinal()] = 140;
            } catch (NoSuchFieldError unused152) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesSelectDescription.ordinal()] = 141;
            } catch (NoSuchFieldError unused153) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesSelectDescriptionV2.ordinal()] = 142;
            } catch (NoSuchFieldError unused154) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesSelectDescriptionFromTipboard.ordinal()] = 143;
            } catch (NoSuchFieldError unused155) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesSelectionsDescription.ordinal()] = 144;
            } catch (NoSuchFieldError unused156) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesSelectionsDescriptionSelected.ordinal()] = 145;
            } catch (NoSuchFieldError unused157) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesSelectionsHeader.ordinal()] = 146;
            } catch (NoSuchFieldError unused158) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesTransitionDescription.ordinal()] = 147;
            } catch (NoSuchFieldError unused159) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesUnavailableClose.ordinal()] = 148;
            } catch (NoSuchFieldError unused160) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesUnavailableDescription.ordinal()] = 149;
            } catch (NoSuchFieldError unused161) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesUnavailableHeader.ordinal()] = 150;
            } catch (NoSuchFieldError unused162) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesUnavailableTryAgain.ordinal()] = 151;
            } catch (NoSuchFieldError unused163) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesUnavailableExperiencesHeader.ordinal()] = 152;
            } catch (NoSuchFieldError unused164) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesVqAccessibility.ordinal()] = 153;
            } catch (NoSuchFieldError unused165) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesVqDescription.ordinal()] = 154;
            } catch (NoSuchFieldError unused166) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesHeaderCategoryLimit.ordinal()] = 155;
            } catch (NoSuchFieldError unused167) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesErrorTitle.ordinal()] = 156;
            } catch (NoSuchFieldError unused168) {
            }
            try {
                iArr3[MerlinStringType.ExperiencesErrorDescription.ordinal()] = 157;
            } catch (NoSuchFieldError unused169) {
            }
            try {
                iArr3[MerlinStringType.InterestsContinueCta.ordinal()] = 158;
            } catch (NoSuchFieldError unused170) {
            }
            try {
                iArr3[MerlinStringType.InterestsScreenTitle.ordinal()] = 159;
            } catch (NoSuchFieldError unused171) {
            }
            try {
                iArr3[MerlinStringType.InterestsSelectTitle.ordinal()] = 160;
            } catch (NoSuchFieldError unused172) {
            }
            try {
                iArr3[MerlinStringType.InterestsSelectDescription.ordinal()] = 161;
            } catch (NoSuchFieldError unused173) {
            }
            try {
                iArr3[MerlinStringType.InterestsSkipCta.ordinal()] = 162;
            } catch (NoSuchFieldError unused174) {
            }
            try {
                iArr3[MerlinStringType.InterestsMaxLimitErrorDescription.ordinal()] = 163;
            } catch (NoSuchFieldError unused175) {
            }
            try {
                iArr3[MerlinStringType.InterestsMaxLimitErrorHeader.ordinal()] = 164;
            } catch (NoSuchFieldError unused176) {
            }
            try {
                iArr3[MerlinStringType.GeniePlusFeaturesPeekViewHeaderTitle.ordinal()] = 165;
            } catch (NoSuchFieldError unused177) {
            }
            try {
                iArr3[MerlinStringType.GeniePlusFeaturesPeekViewItemAudioDeepLink.ordinal()] = 166;
            } catch (NoSuchFieldError unused178) {
            }
            try {
                iArr3[MerlinStringType.GeniePlusFeaturesPeekViewItemAudioTitle.ordinal()] = 167;
            } catch (NoSuchFieldError unused179) {
            }
            try {
                iArr3[MerlinStringType.GeniePlusFeaturesPeekViewItemPhotoDeepLink.ordinal()] = 168;
            } catch (NoSuchFieldError unused180) {
            }
            try {
                iArr3[MerlinStringType.GeniePlusFeaturesPeekViewItemPhotoTitle.ordinal()] = 169;
            } catch (NoSuchFieldError unused181) {
            }
            try {
                iArr3[MerlinStringType.GeniePlusFeaturePeekViewItemPhotoLensesDeepLink.ordinal()] = 170;
            } catch (NoSuchFieldError unused182) {
            }
            try {
                iArr3[MerlinStringType.GeniePlusFeaturePeekViewItemPhotoLensesMinAppVersion.ordinal()] = 171;
            } catch (NoSuchFieldError unused183) {
            }
            try {
                iArr3[MerlinStringType.GeniePlusFeaturePeekViewItemPhotoLensesTitle.ordinal()] = 172;
            } catch (NoSuchFieldError unused184) {
            }
            try {
                iArr3[MerlinStringType.GeniePlusFeaturesPeekViewUnavailableDialogTitle.ordinal()] = 173;
            } catch (NoSuchFieldError unused185) {
            }
            try {
                iArr3[MerlinStringType.GeniePlusFeaturesPeekViewUnavailableDialogMessage.ordinal()] = 174;
            } catch (NoSuchFieldError unused186) {
            }
            try {
                iArr3[MerlinStringType.GeniePlusFeaturesPeekViewUnavailableDialogCta.ordinal()] = 175;
            } catch (NoSuchFieldError unused187) {
            }
            try {
                iArr3[MerlinStringType.GeniePlusTilePriceMinAppVersion.ordinal()] = 176;
            } catch (NoSuchFieldError unused188) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessContinueCta.ordinal()] = 177;
            } catch (NoSuchFieldError unused189) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessHeaderTitle.ordinal()] = 178;
            } catch (NoSuchFieldError unused190) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessHeaderDescription.ordinal()] = 179;
            } catch (NoSuchFieldError unused191) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessNextAvailableReturnTime.ordinal()] = 180;
            } catch (NoSuchFieldError unused192) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessNoEAsMessage.ordinal()] = 181;
            } catch (NoSuchFieldError unused193) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessGetEACompletionDeepLink.ordinal()] = 182;
            } catch (NoSuchFieldError unused194) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessGetEACompletionDeepLinkParam.ordinal()] = 183;
            } catch (NoSuchFieldError unused195) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessGetEACtaAccessibility.ordinal()] = 184;
            } catch (NoSuchFieldError unused196) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessGetEADeepLink.ordinal()] = 185;
            } catch (NoSuchFieldError unused197) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessGetEADeepLinkAvailTimeFormat.ordinal()] = 186;
            } catch (NoSuchFieldError unused198) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessGetEADeepLinkAvailTimeParam.ordinal()] = 187;
            } catch (NoSuchFieldError unused199) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessGetEADeepLinkFacilityIdParam.ordinal()] = 188;
            } catch (NoSuchFieldError unused200) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessGetEADeepLinkProductIdParam.ordinal()] = 189;
            } catch (NoSuchFieldError unused201) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessLoadingMessage.ordinal()] = 190;
            } catch (NoSuchFieldError unused202) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessMustDoMessage.ordinal()] = 191;
            } catch (NoSuchFieldError unused203) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessNoWaitTimeDescription.ordinal()] = 192;
            } catch (NoSuchFieldError unused204) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessPurchaseButtonMessage.ordinal()] = 193;
            } catch (NoSuchFieldError unused205) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessPriceLabel.ordinal()] = 194;
            } catch (NoSuchFieldError unused206) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessPriceMessage.ordinal()] = 195;
            } catch (NoSuchFieldError unused207) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessRedeemPassBetween.ordinal()] = 196;
            } catch (NoSuchFieldError unused208) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessScreenTitle.ordinal()] = 197;
            } catch (NoSuchFieldError unused209) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessStandbyHeaderDescription.ordinal()] = 198;
            } catch (NoSuchFieldError unused210) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessStandbyHeaderTitle.ordinal()] = 199;
            } catch (NoSuchFieldError unused211) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessWaitTimeDescription.ordinal()] = 200;
            } catch (NoSuchFieldError unused212) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessWaitTimeDetail.ordinal()] = 201;
            } catch (NoSuchFieldError unused213) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessUnavailableDescription.ordinal()] = 202;
            } catch (NoSuchFieldError unused214) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessUnavailableHeader.ordinal()] = 203;
            } catch (NoSuchFieldError unused215) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessUnavailableSkip.ordinal()] = 204;
            } catch (NoSuchFieldError unused216) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessUnavailableTryAgain.ordinal()] = 205;
            } catch (NoSuchFieldError unused217) {
            }
            try {
                iArr3[MerlinStringType.GetExpeditedAccessVirtualQueueExperience.ordinal()] = 206;
            } catch (NoSuchFieldError unused218) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessContinueCta.ordinal()] = 207;
            } catch (NoSuchFieldError unused219) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessGetArrivalWindow.ordinal()] = 208;
            } catch (NoSuchFieldError unused220) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessGetEACta.ordinal()] = 209;
            } catch (NoSuchFieldError unused221) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessGetEACtaAccessibility.ordinal()] = 210;
            } catch (NoSuchFieldError unused222) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessGetEADeepLink.ordinal()] = 211;
            } catch (NoSuchFieldError unused223) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessGetEADeepLinkFacilityIdParam.ordinal()] = 212;
            } catch (NoSuchFieldError unused224) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessGetEACompletionDeepLinkParam.ordinal()] = 213;
            } catch (NoSuchFieldError unused225) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessGetEACompletionDeepLink.ordinal()] = 214;
            } catch (NoSuchFieldError unused226) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessGetEADeepLinkProductIdParam.ordinal()] = 215;
            } catch (NoSuchFieldError unused227) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessGetEADeepLinkAvailTimeFormat.ordinal()] = 216;
            } catch (NoSuchFieldError unused228) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessGetEADeepLinkAvailTimeParam.ordinal()] = 217;
            } catch (NoSuchFieldError unused229) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessGetEADetail.ordinal()] = 218;
            } catch (NoSuchFieldError unused230) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessHeaderTitle.ordinal()] = 219;
            } catch (NoSuchFieldError unused231) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessHeaderDescription.ordinal()] = 220;
            } catch (NoSuchFieldError unused232) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessLoadingMessage.ordinal()] = 221;
            } catch (NoSuchFieldError unused233) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessMustDoMessage.ordinal()] = 222;
            } catch (NoSuchFieldError unused234) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessNextAvailableReturnTime.ordinal()] = 223;
            } catch (NoSuchFieldError unused235) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessNoEAsMessage.ordinal()] = 224;
            } catch (NoSuchFieldError unused236) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessNoWaitTimeDescription.ordinal()] = 225;
            } catch (NoSuchFieldError unused237) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessPurchasePriceDetail.ordinal()] = 226;
            } catch (NoSuchFieldError unused238) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessRedeemPassBetween.ordinal()] = 227;
            } catch (NoSuchFieldError unused239) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessScreenTitle.ordinal()] = 228;
            } catch (NoSuchFieldError unused240) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessStandbyHeaderTitle.ordinal()] = 229;
            } catch (NoSuchFieldError unused241) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessStandbyHeaderDescription.ordinal()] = 230;
            } catch (NoSuchFieldError unused242) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessStandbyWaitDescription.ordinal()] = 231;
            } catch (NoSuchFieldError unused243) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessStandbyWaitDetail.ordinal()] = 232;
            } catch (NoSuchFieldError unused244) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessUnavailableDescription.ordinal()] = 233;
            } catch (NoSuchFieldError unused245) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessUnavailableHeader.ordinal()] = 234;
            } catch (NoSuchFieldError unused246) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessUnavailableSkip.ordinal()] = 235;
            } catch (NoSuchFieldError unused247) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessUnavailableTryAgain.ordinal()] = 236;
            } catch (NoSuchFieldError unused248) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusAudioDescription.ordinal()] = 237;
            } catch (NoSuchFieldError unused249) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusAudioTitle.ordinal()] = 238;
            } catch (NoSuchFieldError unused250) {
            }
            try {
                iArr3[MerlinStringType.GetDisneyGeniePlus.ordinal()] = 239;
            } catch (NoSuchFieldError unused251) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessDescription.ordinal()] = 240;
            } catch (NoSuchFieldError unused252) {
            }
            try {
                iArr3[MerlinStringType.GeniePlusExpeditedAccessHeaderMessage.ordinal()] = 241;
            } catch (NoSuchFieldError unused253) {
            }
            try {
                iArr3[MerlinStringType.GeniePlusExpeditedAccessHeaderTitle.ordinal()] = 242;
            } catch (NoSuchFieldError unused254) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessLink.ordinal()] = 243;
            } catch (NoSuchFieldError unused255) {
            }
            try {
                iArr3[MerlinStringType.GetFlexExpeditedAccessTitle.ordinal()] = 244;
            } catch (NoSuchFieldError unused256) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusHeaderDescription.ordinal()] = 245;
            } catch (NoSuchFieldError unused257) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusHeaderTitle.ordinal()] = 246;
            } catch (NoSuchFieldError unused258) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusHowToPurchaseDescriptionExistingReservation.ordinal()] = 247;
            } catch (NoSuchFieldError unused259) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusHowToPurchaseModifyPackage.ordinal()] = 248;
            } catch (NoSuchFieldError unused260) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusHowToPurchaseNonModifiableEntitlement.ordinal()] = 249;
            } catch (NoSuchFieldError unused261) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusHowToPurchaseNonModifiablePackage.ordinal()] = 250;
            } catch (NoSuchFieldError unused262) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusHowToPurchaseOffsitePackage.ordinal()] = 251;
            } catch (NoSuchFieldError unused263) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusHowToPurchaseDescriptionStackedEntitlements.ordinal()] = 252;
            } catch (NoSuchFieldError unused264) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusHowToPurchaseDescriptionThirdParty.ordinal()] = 253;
            } catch (NoSuchFieldError unused265) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusHowToPurchasePhoneNumberThirdParty.ordinal()] = 254;
            } catch (NoSuchFieldError unused266) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusHowToPurchaseDescriptionPackageLocked.ordinal()] = 255;
            } catch (NoSuchFieldError unused267) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusHowToPurchaseDescriptionMixedEntitlements.ordinal()] = 256;
            } catch (NoSuchFieldError unused268) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusHowToPurchaseTitle.ordinal()] = 257;
            } catch (NoSuchFieldError unused269) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusHowToUpgradeTitle.ordinal()] = 258;
            } catch (NoSuchFieldError unused270) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusLightningLaneTitle.ordinal()] = 259;
            } catch (NoSuchFieldError unused271) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusLoadingMessage.ordinal()] = 260;
            } catch (NoSuchFieldError unused272) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusMixedEntitlementsDeeplink.ordinal()] = 261;
            } catch (NoSuchFieldError unused273) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusModifyPackagesCta.ordinal()] = 262;
            } catch (NoSuchFieldError unused274) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusModifyPackagesDeeplink.ordinal()] = 263;
            } catch (NoSuchFieldError unused275) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusModifyTicketsCta.ordinal()] = 264;
            } catch (NoSuchFieldError unused276) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusPhotoLensesDescription.ordinal()] = 265;
            } catch (NoSuchFieldError unused277) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusPhotoLensesTitle.ordinal()] = 266;
            } catch (NoSuchFieldError unused278) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusPhotoDescription.ordinal()] = 267;
            } catch (NoSuchFieldError unused279) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusPhotoPassTitle.ordinal()] = 268;
            } catch (NoSuchFieldError unused280) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusPhotoTitle.ordinal()] = 269;
            } catch (NoSuchFieldError unused281) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusPrice.ordinal()] = 270;
            } catch (NoSuchFieldError unused282) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusPurchaseButtonMessage.ordinal()] = 271;
            } catch (NoSuchFieldError unused283) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusPurchaseButtonMessageThirdParty.ordinal()] = 272;
            } catch (NoSuchFieldError unused284) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusPurchaseButtonMixedEntitlements.ordinal()] = 273;
            } catch (NoSuchFieldError unused285) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusPurchaseButtonPackageLocked.ordinal()] = 274;
            } catch (NoSuchFieldError unused286) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusPurchaseButtonStackedEntitlements.ordinal()] = 275;
            } catch (NoSuchFieldError unused287) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusSkipButtonMessage.ordinal()] = 276;
            } catch (NoSuchFieldError unused288) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusStackedEntitlementsDeeplink.ordinal()] = 277;
            } catch (NoSuchFieldError unused289) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusTermsAndConditionsHeaderMessage.ordinal()] = 278;
            } catch (NoSuchFieldError unused290) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusTermsAndConditionsHeaderTitle.ordinal()] = 279;
            } catch (NoSuchFieldError unused291) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusTermsDescription.ordinal()] = 280;
            } catch (NoSuchFieldError unused292) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusTermsLink.ordinal()] = 281;
            } catch (NoSuchFieldError unused293) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusUnavailableDescription.ordinal()] = 282;
            } catch (NoSuchFieldError unused294) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusUnavailableHeader.ordinal()] = 283;
            } catch (NoSuchFieldError unused295) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusUnavailableSkip.ordinal()] = 284;
            } catch (NoSuchFieldError unused296) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusUnavailableTryAgain.ordinal()] = 285;
            } catch (NoSuchFieldError unused297) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusCardLickContextId.ordinal()] = 286;
            } catch (NoSuchFieldError unused298) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusItemDescription.ordinal()] = 287;
            } catch (NoSuchFieldError unused299) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusItemTitle.ordinal()] = 288;
            } catch (NoSuchFieldError unused300) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusStopSalesItemTitle.ordinal()] = 289;
            } catch (NoSuchFieldError unused301) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusItemDescriptionHasGeniePlus.ordinal()] = 290;
            } catch (NoSuchFieldError unused302) {
            }
            try {
                iArr3[MerlinStringType.GetGeniePlusItemTitleHasGeniePlus.ordinal()] = 291;
            } catch (NoSuchFieldError unused303) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsAdditionalCtaEllipsis.ordinal()] = 292;
            } catch (NoSuchFieldError unused304) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsBookedSection.ordinal()] = 293;
            } catch (NoSuchFieldError unused305) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsCountdownSection.ordinal()] = 294;
            } catch (NoSuchFieldError unused306) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsRecommendationSection.ordinal()] = 295;
            } catch (NoSuchFieldError unused307) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsContent.ordinal()] = 296;
            } catch (NoSuchFieldError unused308) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsDashboard.ordinal()] = 297;
            } catch (NoSuchFieldError unused309) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsHomescreen.ordinal()] = 298;
            } catch (NoSuchFieldError unused310) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsMultiple.ordinal()] = 299;
            } catch (NoSuchFieldError unused311) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsNote.ordinal()] = 300;
            } catch (NoSuchFieldError unused312) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsPrimaryButton.ordinal()] = 301;
            } catch (NoSuchFieldError unused313) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsPrimaryButtonEAOffer.ordinal()] = 302;
            } catch (NoSuchFieldError unused314) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsPrimaryCta.ordinal()] = 303;
            } catch (NoSuchFieldError unused315) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsSecondaryButton.ordinal()] = 304;
            } catch (NoSuchFieldError unused316) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsSecondaryCta.ordinal()] = 305;
            } catch (NoSuchFieldError unused317) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsVQBackup.ordinal()] = 306;
            } catch (NoSuchFieldError unused318) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsVQEmpty.ordinal()] = 307;
            } catch (NoSuchFieldError unused319) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsVQInQueue.ordinal()] = 308;
            } catch (NoSuchFieldError unused320) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsVQMultiple.ordinal()] = 309;
            } catch (NoSuchFieldError unused321) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsVQReleased.ordinal()] = 310;
            } catch (NoSuchFieldError unused322) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsVQSummoned.ordinal()] = 311;
            } catch (NoSuchFieldError unused323) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAnalyticsVQUnavail.ordinal()] = 312;
            } catch (NoSuchFieldError unused324) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAccessibilityActivity.ordinal()] = 313;
            } catch (NoSuchFieldError unused325) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAccessibilityDisclaimer.ordinal()] = 314;
            } catch (NoSuchFieldError unused326) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAccessibilityExistingPlan.ordinal()] = 315;
            } catch (NoSuchFieldError unused327) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAccessibilityExistingPlanEnd.ordinal()] = 316;
            } catch (NoSuchFieldError unused328) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAccessibilityExistingPlanHint.ordinal()] = 317;
            } catch (NoSuchFieldError unused329) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAccessibilityExistingPlanSingle.ordinal()] = 318;
            } catch (NoSuchFieldError unused330) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAccessibilityMoreOptions.ordinal()] = 319;
            } catch (NoSuchFieldError unused331) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAccessibilityPlan.ordinal()] = 320;
            } catch (NoSuchFieldError unused332) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAccessibilityPlanGuests.ordinal()] = 321;
            } catch (NoSuchFieldError unused333) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAccessibilityPlanGuestsHint.ordinal()] = 322;
            } catch (NoSuchFieldError unused334) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAccessibilityPlanGuestsSingle.ordinal()] = 323;
            } catch (NoSuchFieldError unused335) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAccessibilityPlanHint.ordinal()] = 324;
            } catch (NoSuchFieldError unused336) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAccessibilityPlanSingle.ordinal()] = 325;
            } catch (NoSuchFieldError unused337) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAccessibilityPtrLoadingMessage.ordinal()] = 326;
            } catch (NoSuchFieldError unused338) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAccessibilityTransitionHeader.ordinal()] = 327;
            } catch (NoSuchFieldError unused339) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAccessibilityTransitionHeaderSingle.ordinal()] = 328;
            } catch (NoSuchFieldError unused340) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAlertDescription.ordinal()] = 329;
            } catch (NoSuchFieldError unused341) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAlertTitle.ordinal()] = 330;
            } catch (NoSuchFieldError unused342) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAlsoIncludesDescription.ordinal()] = 331;
            } catch (NoSuchFieldError unused343) {
            }
            try {
                iArr3[MerlinStringType.ItineraryArrivalDescription.ordinal()] = 332;
            } catch (NoSuchFieldError unused344) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAvailableInDaysText.ordinal()] = 333;
            } catch (NoSuchFieldError unused345) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAvailableIn1DayText.ordinal()] = 334;
            } catch (NoSuchFieldError unused346) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAvailableNowHeaderText.ordinal()] = 335;
            } catch (NoSuchFieldError unused347) {
            }
            try {
                iArr3[MerlinStringType.ItineraryBookingTime.ordinal()] = 336;
            } catch (NoSuchFieldError unused348) {
            }
            try {
                iArr3[MerlinStringType.ItineraryBuyCta.ordinal()] = 337;
            } catch (NoSuchFieldError unused349) {
            }
            try {
                iArr3[MerlinStringType.ItineraryChangeParksFooterPrompt.ordinal()] = 338;
            } catch (NoSuchFieldError unused350) {
            }
            try {
                iArr3[MerlinStringType.ItineraryChangeParksFooterLink.ordinal()] = 339;
            } catch (NoSuchFieldError unused351) {
            }
            try {
                iArr3[MerlinStringType.ItineraryChangeParksFooterGradientStartColor.ordinal()] = 340;
            } catch (NoSuchFieldError unused352) {
            }
            try {
                iArr3[MerlinStringType.ItineraryChangeParksFooterGradientEndColor.ordinal()] = 341;
            } catch (NoSuchFieldError unused353) {
            }
            try {
                iArr3[MerlinStringType.ItineraryChangeParksFooterCreate.ordinal()] = 342;
            } catch (NoSuchFieldError unused354) {
            }
            try {
                iArr3[MerlinStringType.ItineraryChangeParksFooterSelect.ordinal()] = 343;
            } catch (NoSuchFieldError unused355) {
            }
            try {
                iArr3[MerlinStringType.ItineraryConfirmCta.ordinal()] = 344;
            } catch (NoSuchFieldError unused356) {
            }
            try {
                iArr3[MerlinStringType.ItineraryConflictDescription.ordinal()] = 345;
            } catch (NoSuchFieldError unused357) {
            }
            try {
                iArr3[MerlinStringType.ItineraryConflictHeader.ordinal()] = 346;
            } catch (NoSuchFieldError unused358) {
            }
            try {
                iArr3[MerlinStringType.ItineraryConflictIconBackgroundColor.ordinal()] = 347;
            } catch (NoSuchFieldError unused359) {
            }
            try {
                iArr3[MerlinStringType.ItineraryConflictIconColor.ordinal()] = 348;
            } catch (NoSuchFieldError unused360) {
            }
            try {
                iArr3[MerlinStringType.ItineraryDatePickerLinkEntitlementsLink.ordinal()] = 349;
            } catch (NoSuchFieldError unused361) {
            }
            try {
                iArr3[MerlinStringType.ItineraryDatePickerDateNotAvailableDescription.ordinal()] = 350;
            } catch (NoSuchFieldError unused362) {
            }
            try {
                iArr3[MerlinStringType.ItineraryDatePickerLoadingDescription.ordinal()] = 351;
            } catch (NoSuchFieldError unused363) {
            }
            try {
                iArr3[MerlinStringType.ItineraryDayDeepLink.ordinal()] = 352;
            } catch (NoSuchFieldError unused364) {
            }
            try {
                iArr3[MerlinStringType.ItineraryEditPreferencesCta.ordinal()] = 353;
            } catch (NoSuchFieldError unused365) {
            }
            try {
                iArr3[MerlinStringType.ItineraryEditPreferencesDeepLink.ordinal()] = 354;
            } catch (NoSuchFieldError unused366) {
            }
            try {
                iArr3[MerlinStringType.ItineraryEmptyItineraryDescription.ordinal()] = 355;
            } catch (NoSuchFieldError unused367) {
            }
            try {
                iArr3[MerlinStringType.ItineraryEmptyItineraryTitle.ordinal()] = 356;
            } catch (NoSuchFieldError unused368) {
            }
            try {
                iArr3[MerlinStringType.ItineraryErrorDescription.ordinal()] = 357;
            } catch (NoSuchFieldError unused369) {
            }
            try {
                iArr3[MerlinStringType.ItineraryErrorHeader.ordinal()] = 358;
            } catch (NoSuchFieldError unused370) {
            }
            try {
                iArr3[MerlinStringType.ItineraryErrorIconBackgroundColor.ordinal()] = 359;
            } catch (NoSuchFieldError unused371) {
            }
            try {
                iArr3[MerlinStringType.ItineraryErrorIconColor.ordinal()] = 360;
            } catch (NoSuchFieldError unused372) {
            }
            try {
                iArr3[MerlinStringType.ItineraryEstimatedWaitTimeTitle.ordinal()] = 361;
            } catch (NoSuchFieldError unused373) {
            }
            try {
                iArr3[MerlinStringType.ItineraryEndTimeDescription.ordinal()] = 362;
            } catch (NoSuchFieldError unused374) {
            }
            try {
                iArr3[MerlinStringType.ItineraryExistingPlanAccessibility.ordinal()] = 363;
            } catch (NoSuchFieldError unused375) {
            }
            try {
                iArr3[MerlinStringType.ItineraryExistingPlanBackgroundColor.ordinal()] = 364;
            } catch (NoSuchFieldError unused376) {
            }
            try {
                iArr3[MerlinStringType.ItineraryExistingPlanHeaderAccessibility.ordinal()] = 365;
            } catch (NoSuchFieldError unused377) {
            }
            try {
                iArr3[MerlinStringType.ItineraryExistingPlanHeaderLabel.ordinal()] = 366;
            } catch (NoSuchFieldError unused378) {
            }
            try {
                iArr3[MerlinStringType.ItineraryExistingPlanTagLabel.ordinal()] = 367;
            } catch (NoSuchFieldError unused379) {
            }
            try {
                iArr3[MerlinStringType.ItineraryExistingPlanTagLabelAccessibility.ordinal()] = 368;
            } catch (NoSuchFieldError unused380) {
            }
            try {
                iArr3[MerlinStringType.ItineraryExistingPlanTextColor.ordinal()] = 369;
            } catch (NoSuchFieldError unused381) {
            }
            try {
                iArr3[MerlinStringType.ItineraryExitFlowCta.ordinal()] = 370;
            } catch (NoSuchFieldError unused382) {
            }
            try {
                iArr3[MerlinStringType.ItineraryExperienceTimeDescription.ordinal()] = 371;
            } catch (NoSuchFieldError unused383) {
            }
            try {
                iArr3[MerlinStringType.ItineraryExpiredIconBackgroundColor.ordinal()] = 372;
            } catch (NoSuchFieldError unused384) {
            }
            try {
                iArr3[MerlinStringType.ItineraryExpiredIconColor.ordinal()] = 373;
            } catch (NoSuchFieldError unused385) {
            }
            try {
                iArr3[MerlinStringType.ItineraryExtraMagicHoursDescription.ordinal()] = 374;
            } catch (NoSuchFieldError unused386) {
            }
            try {
                iArr3[MerlinStringType.ItineraryExtraMagicHoursSummary.ordinal()] = 375;
            } catch (NoSuchFieldError unused387) {
            }
            try {
                iArr3[MerlinStringType.ItineraryFinderDetailsDeepLink.ordinal()] = 376;
            } catch (NoSuchFieldError unused388) {
            }
            try {
                iArr3[MerlinStringType.ItineraryForecastedWaitTimeTitle.ordinal()] = 377;
            } catch (NoSuchFieldError unused389) {
            }
            try {
                iArr3[MerlinStringType.ItineraryForecastedWaitTimeDescription.ordinal()] = 378;
            } catch (NoSuchFieldError unused390) {
            }
            try {
                iArr3[MerlinStringType.ItineraryFuturePlansFooterPrompt.ordinal()] = 379;
            } catch (NoSuchFieldError unused391) {
            }
            try {
                iArr3[MerlinStringType.ItineraryFuturePlansFooterLink.ordinal()] = 380;
            } catch (NoSuchFieldError unused392) {
            }
            try {
                iArr3[MerlinStringType.ItineraryGenerateErrorHeader.ordinal()] = 381;
            } catch (NoSuchFieldError unused393) {
            }
            try {
                iArr3[MerlinStringType.ItineraryGenerateErrorDescription.ordinal()] = 382;
            } catch (NoSuchFieldError unused394) {
            }
            try {
                iArr3[MerlinStringType.ItineraryGenerateErrorTryAgain.ordinal()] = 383;
            } catch (NoSuchFieldError unused395) {
            }
            try {
                iArr3[MerlinStringType.ItineraryGenerateErrorExitFlow.ordinal()] = 384;
            } catch (NoSuchFieldError unused396) {
            }
            try {
                iArr3[MerlinStringType.ItineraryGenericParkBGEndGradientColor.ordinal()] = 385;
            } catch (NoSuchFieldError unused397) {
            }
            try {
                iArr3[MerlinStringType.ItineraryGenericParkBGStartGradientColor.ordinal()] = 386;
            } catch (NoSuchFieldError unused398) {
            }
            try {
                iArr3[MerlinStringType.ItineraryGenericParkEndGradientColor.ordinal()] = 387;
            } catch (NoSuchFieldError unused399) {
            }
            try {
                iArr3[MerlinStringType.ItineraryGenericParkStartGradientColor.ordinal()] = 388;
            } catch (NoSuchFieldError unused400) {
            }
            try {
                iArr3[MerlinStringType.ItineraryGeniePlusStandaloneDeepLink.ordinal()] = 389;
            } catch (NoSuchFieldError unused401) {
            }
            try {
                iArr3[MerlinStringType.ItineraryTipBoardDeeplink.ordinal()] = 390;
            } catch (NoSuchFieldError unused402) {
            }
            try {
                iArr3[MerlinStringType.ItineraryGoBackDescription.ordinal()] = 391;
            } catch (NoSuchFieldError unused403) {
            }
            try {
                iArr3[MerlinStringType.ItineraryGoBackTitle.ordinal()] = 392;
            } catch (NoSuchFieldError unused404) {
            }
            try {
                iArr3[MerlinStringType.ItineraryGuestCountPlural.ordinal()] = 393;
            } catch (NoSuchFieldError unused405) {
            }
            try {
                iArr3[MerlinStringType.ItineraryGuestCountSingle.ordinal()] = 394;
            } catch (NoSuchFieldError unused406) {
            }
            try {
                iArr3[MerlinStringType.ItineraryLinkEntitlementsFooterPrompt.ordinal()] = 395;
            } catch (NoSuchFieldError unused407) {
            }
            try {
                iArr3[MerlinStringType.ItineraryLinkEntitlementsFooterLink.ordinal()] = 396;
            } catch (NoSuchFieldError unused408) {
            }
            try {
                iArr3[MerlinStringType.ItineraryLinkEntitlementsDeepLink.ordinal()] = 397;
            } catch (NoSuchFieldError unused409) {
            }
            try {
                iArr3[MerlinStringType.ItineraryLoadingDescription.ordinal()] = 398;
            } catch (NoSuchFieldError unused410) {
            }
            try {
                iArr3[MerlinStringType.ItineraryLocationHeader.ordinal()] = 399;
            } catch (NoSuchFieldError unused411) {
            }
            try {
                iArr3[MerlinStringType.ItineraryMapTitle.ordinal()] = 400;
            } catch (NoSuchFieldError unused412) {
            }
            try {
                iArr3[MerlinStringType.ItineraryManageParkPassCta.ordinal()] = 401;
            } catch (NoSuchFieldError unused413) {
            }
            try {
                iArr3[MerlinStringType.ItineraryManageParkPassDeeplink.ordinal()] = 402;
            } catch (NoSuchFieldError unused414) {
            }
            try {
                iArr3[MerlinStringType.ItineraryManagerParkPassDescription.ordinal()] = 403;
            } catch (NoSuchFieldError unused415) {
            }
            try {
                iArr3[MerlinStringType.ItineraryMultipleExperiencesTitle.ordinal()] = 404;
            } catch (NoSuchFieldError unused416) {
            }
            try {
                iArr3[MerlinStringType.ItineraryMultipleOptionsTitle.ordinal()] = 405;
            } catch (NoSuchFieldError unused417) {
            }
            try {
                iArr3[MerlinStringType.ItineraryMultipleParksDescription.ordinal()] = 406;
            } catch (NoSuchFieldError unused418) {
            }
            try {
                iArr3[MerlinStringType.ItineraryMultipleParksLottieUrl.ordinal()] = 407;
            } catch (NoSuchFieldError unused419) {
            }
            try {
                iArr3[MerlinStringType.ItineraryMultipleParksThumbnailUrl.ordinal()] = 408;
            } catch (NoSuchFieldError unused420) {
            }
            try {
                iArr3[MerlinStringType.ItineraryMultipleThemeParksDescription.ordinal()] = 409;
            } catch (NoSuchFieldError unused421) {
            }
            try {
                iArr3[MerlinStringType.ItineraryNotAvailableIconBackgroundColor.ordinal()] = 410;
            } catch (NoSuchFieldError unused422) {
            }
            try {
                iArr3[MerlinStringType.ItineraryNotAvailableIconColor.ordinal()] = 411;
            } catch (NoSuchFieldError unused423) {
            }
            try {
                iArr3[MerlinStringType.ItineraryNotAvailableIconText.ordinal()] = 412;
            } catch (NoSuchFieldError unused424) {
            }
            try {
                iArr3[MerlinStringType.ItineraryMyPlansDeepLink.ordinal()] = 413;
            } catch (NoSuchFieldError unused425) {
            }
            try {
                iArr3[MerlinStringType.ItineraryNoItinerarySlotsDescription.ordinal()] = 414;
            } catch (NoSuchFieldError unused426) {
            }
            try {
                iArr3[MerlinStringType.ItineraryNoItinerarySlotsTitle.ordinal()] = 415;
            } catch (NoSuchFieldError unused427) {
            }
            try {
                iArr3[MerlinStringType.ItineraryNoteHeader.ordinal()] = 416;
            } catch (NoSuchFieldError unused428) {
            }
            try {
                iArr3[MerlinStringType.ItineraryOnboardingDeepLink.ordinal()] = 417;
            } catch (NoSuchFieldError unused429) {
            }
            try {
                iArr3[MerlinStringType.ItineraryOnboardingLoadingDescription.ordinal()] = 418;
            } catch (NoSuchFieldError unused430) {
            }
            try {
                iArr3[MerlinStringType.ItineraryOnboardingThumbnailImageUrl.ordinal()] = 419;
            } catch (NoSuchFieldError unused431) {
            }
            try {
                iArr3[MerlinStringType.ItineraryParkCloseDescription.ordinal()] = 420;
            } catch (NoSuchFieldError unused432) {
            }
            try {
                iArr3[MerlinStringType.ItineraryParkHoursDescription.ordinal()] = 421;
            } catch (NoSuchFieldError unused433) {
            }
            try {
                iArr3[MerlinStringType.ItineraryParkHopperDeepLink.ordinal()] = 422;
            } catch (NoSuchFieldError unused434) {
            }
            try {
                iArr3[MerlinStringType.ItineraryParkHopperDeepLinkDateParam.ordinal()] = 423;
            } catch (NoSuchFieldError unused435) {
            }
            try {
                iArr3[MerlinStringType.ItineraryParkHopperDeepLinkParkIdParam.ordinal()] = 424;
            } catch (NoSuchFieldError unused436) {
            }
            try {
                iArr3[MerlinStringType.ItineraryPartyAgeDescription.ordinal()] = 425;
            } catch (NoSuchFieldError unused437) {
            }
            try {
                iArr3[MerlinStringType.ItineraryPartyDescription.ordinal()] = 426;
            } catch (NoSuchFieldError unused438) {
            }
            try {
                iArr3[MerlinStringType.ItineraryPartyMeDescription.ordinal()] = 427;
            } catch (NoSuchFieldError unused439) {
            }
            try {
                iArr3[MerlinStringType.ItineraryPlanHoursDescription.ordinal()] = 428;
            } catch (NoSuchFieldError unused440) {
            }
            try {
                iArr3[MerlinStringType.ItineraryPtrAccessibility.ordinal()] = 429;
            } catch (NoSuchFieldError unused441) {
            }
            try {
                iArr3[MerlinStringType.ItineraryPtrLastUpdatedDescription.ordinal()] = 430;
            } catch (NoSuchFieldError unused442) {
            }
            try {
                iArr3[MerlinStringType.ItineraryPtrLastUpdatedDescriptionForAnnouncement.ordinal()] = 431;
            } catch (NoSuchFieldError unused443) {
            }
            try {
                iArr3[MerlinStringType.ItineraryRecommendedReservationDescription.ordinal()] = 432;
            } catch (NoSuchFieldError unused444) {
            }
            try {
                iArr3[MerlinStringType.ItineraryRecommendationBackgroundImage.ordinal()] = 433;
            } catch (NoSuchFieldError unused445) {
            }
            try {
                iArr3[MerlinStringType.ItineraryRecommendationMultipleHeader.ordinal()] = 434;
            } catch (NoSuchFieldError unused446) {
            }
            try {
                iArr3[MerlinStringType.ItineraryRecommendationMultipleHeaderAccessibility.ordinal()] = 435;
            } catch (NoSuchFieldError unused447) {
            }
            try {
                iArr3[MerlinStringType.ItineraryRecommendationSingleHeader.ordinal()] = 436;
            } catch (NoSuchFieldError unused448) {
            }
            try {
                iArr3[MerlinStringType.ItineraryRecommendationSingleHeaderAccessibility.ordinal()] = 437;
            } catch (NoSuchFieldError unused449) {
            }
            try {
                iArr3[MerlinStringType.ItineraryRecommendationPlanAccessibility.ordinal()] = 438;
            } catch (NoSuchFieldError unused450) {
            }
            try {
                iArr3[MerlinStringType.ItineraryMustDoRecommendationAccessibility.ordinal()] = 439;
            } catch (NoSuchFieldError unused451) {
            }
            try {
                iArr3[MerlinStringType.ItineraryRecommendedArrivalTitle.ordinal()] = 440;
            } catch (NoSuchFieldError unused452) {
            }
            try {
                iArr3[MerlinStringType.ItineraryRedeemCta.ordinal()] = 441;
            } catch (NoSuchFieldError unused453) {
            }
            try {
                iArr3[MerlinStringType.ItineraryRedeemTimeDescription.ordinal()] = 442;
            } catch (NoSuchFieldError unused454) {
            }
            try {
                iArr3[MerlinStringType.ItineraryReloadDescription.ordinal()] = 443;
            } catch (NoSuchFieldError unused455) {
            }
            try {
                iArr3[MerlinStringType.ItineraryReminderPlanDescription.ordinal()] = 444;
            } catch (NoSuchFieldError unused456) {
            }
            try {
                iArr3[MerlinStringType.ItineraryReminderPlanOtherPlaceDescription.ordinal()] = 445;
            } catch (NoSuchFieldError unused457) {
            }
            try {
                iArr3[MerlinStringType.ItineraryReminderPlanSamePlaceDescription.ordinal()] = 446;
            } catch (NoSuchFieldError unused458) {
            }
            try {
                iArr3[MerlinStringType.ItineraryReservationDateDescription.ordinal()] = 447;
            } catch (NoSuchFieldError unused459) {
            }
            try {
                iArr3[MerlinStringType.ItineraryReservationDateHeader.ordinal()] = 448;
            } catch (NoSuchFieldError unused460) {
            }
            try {
                iArr3[MerlinStringType.ItineraryReservationDescription.ordinal()] = 449;
            } catch (NoSuchFieldError unused461) {
            }
            try {
                iArr3[MerlinStringType.ItineraryReturnAtTitle.ordinal()] = 450;
            } catch (NoSuchFieldError unused462) {
            }
            try {
                iArr3[MerlinStringType.ItineraryReturnTimeTitle.ordinal()] = 451;
            } catch (NoSuchFieldError unused463) {
            }
            try {
                iArr3[MerlinStringType.ItineraryScreenTitle.ordinal()] = 452;
            } catch (NoSuchFieldError unused464) {
            }
            try {
                iArr3[MerlinStringType.ItineraryShowtimeDescription.ordinal()] = 453;
            } catch (NoSuchFieldError unused465) {
            }
            try {
                iArr3[MerlinStringType.ItineraryShowtimeSubtypes.ordinal()] = 454;
            } catch (NoSuchFieldError unused466) {
            }
            try {
                iArr3[MerlinStringType.ItineraryStartOverCta.ordinal()] = 455;
            } catch (NoSuchFieldError unused467) {
            }
            try {
                iArr3[MerlinStringType.ItineraryStartTimeDescription.ordinal()] = 456;
            } catch (NoSuchFieldError unused468) {
            }
            try {
                iArr3[MerlinStringType.ItineraryPriceDescription.ordinal()] = 457;
            } catch (NoSuchFieldError unused469) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySuggestedArrivalTitle.ordinal()] = 458;
            } catch (NoSuchFieldError unused470) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySuggestedArrivalNotAReservationTitle.ordinal()] = 459;
            } catch (NoSuchFieldError unused471) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySuggestedStartTimeTitle.ordinal()] = 460;
            } catch (NoSuchFieldError unused472) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySummaryChangeDateLink.ordinal()] = 461;
            } catch (NoSuchFieldError unused473) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySummaryDescription.ordinal()] = 462;
            } catch (NoSuchFieldError unused474) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySummaryParkDescription.ordinal()] = 463;
            } catch (NoSuchFieldError unused475) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySwitchParkDescription.ordinal()] = 464;
            } catch (NoSuchFieldError unused476) {
            }
            try {
                iArr3[MerlinStringType.ItineraryTimeoutDescription.ordinal()] = 465;
            } catch (NoSuchFieldError unused477) {
            }
            try {
                iArr3[MerlinStringType.ItineraryTimeoutTitle.ordinal()] = 466;
            } catch (NoSuchFieldError unused478) {
            }
            try {
                iArr3[MerlinStringType.ItineraryTransitionDescription.ordinal()] = 467;
            } catch (NoSuchFieldError unused479) {
            }
            try {
                iArr3[MerlinStringType.ItineraryUpsellCta.ordinal()] = 468;
            } catch (NoSuchFieldError unused480) {
            }
            try {
                iArr3[MerlinStringType.ItineraryUpsellIconBackgroundColor.ordinal()] = 469;
            } catch (NoSuchFieldError unused481) {
            }
            try {
                iArr3[MerlinStringType.ItineraryUpsellIconColor.ordinal()] = 470;
            } catch (NoSuchFieldError unused482) {
            }
            try {
                iArr3[MerlinStringType.ItineraryUpsellDescription.ordinal()] = 471;
            } catch (NoSuchFieldError unused483) {
            }
            try {
                iArr3[MerlinStringType.ItineraryUpsellDescriptionNoTime.ordinal()] = 472;
            } catch (NoSuchFieldError unused484) {
            }
            try {
                iArr3[MerlinStringType.ItineraryUpsellVQCta.ordinal()] = 473;
            } catch (NoSuchFieldError unused485) {
            }
            try {
                iArr3[MerlinStringType.ItineraryUpsellVQDescription.ordinal()] = 474;
            } catch (NoSuchFieldError unused486) {
            }
            try {
                iArr3[MerlinStringType.ItineraryUpsellVQDescriptionNoTime.ordinal()] = 475;
            } catch (NoSuchFieldError unused487) {
            }
            try {
                iArr3[MerlinStringType.ItineraryValidDatesDescription.ordinal()] = 476;
            } catch (NoSuchFieldError unused488) {
            }
            try {
                iArr3[MerlinStringType.ItineraryValidOnDescription.ordinal()] = 477;
            } catch (NoSuchFieldError unused489) {
            }
            try {
                iArr3[MerlinStringType.ItineraryArriveAnytimeAfterDescription.ordinal()] = 478;
            } catch (NoSuchFieldError unused490) {
            }
            try {
                iArr3[MerlinStringType.ItineraryValidOnDescriptionFormat.ordinal()] = 479;
            } catch (NoSuchFieldError unused491) {
            }
            try {
                iArr3[MerlinStringType.ItineraryDateAndStartTimeFormat.ordinal()] = 480;
            } catch (NoSuchFieldError unused492) {
            }
            try {
                iArr3[MerlinStringType.ItineraryArriveBetweenDescription.ordinal()] = 481;
            } catch (NoSuchFieldError unused493) {
            }
            try {
                iArr3[MerlinStringType.ItineraryArriveBetweenDescriptionFormat.ordinal()] = 482;
            } catch (NoSuchFieldError unused494) {
            }
            try {
                iArr3[MerlinStringType.ItineraryValidStartingDescription.ordinal()] = 483;
            } catch (NoSuchFieldError unused495) {
            }
            try {
                iArr3[MerlinStringType.ItineraryValidThroughDescription.ordinal()] = 484;
            } catch (NoSuchFieldError unused496) {
            }
            try {
                iArr3[MerlinStringType.ItineraryViewMapCta.ordinal()] = 485;
            } catch (NoSuchFieldError unused497) {
            }
            try {
                iArr3[MerlinStringType.ItineraryViewMapDeepLink.ordinal()] = 486;
            } catch (NoSuchFieldError unused498) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueGroupNumberTitle.ordinal()] = 487;
            } catch (NoSuchFieldError unused499) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueBackupGroupNumberTitle.ordinal()] = 488;
            } catch (NoSuchFieldError unused500) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueBackupWarning.ordinal()] = 489;
            } catch (NoSuchFieldError unused501) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueDashboardAnalyticsContentIdExpired.ordinal()] = 490;
            } catch (NoSuchFieldError unused502) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueDashboardAnalyticsContentIdOpen.ordinal()] = 491;
            } catch (NoSuchFieldError unused503) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueDashboardAnalyticsContentIdSummoned.ordinal()] = 492;
            } catch (NoSuchFieldError unused504) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueDashboardAnalyticsContentIdUpcoming.ordinal()] = 493;
            } catch (NoSuchFieldError unused505) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueDefaultQueueContentId.ordinal()] = 494;
            } catch (NoSuchFieldError unused506) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueReleasedWarning.ordinal()] = 495;
            } catch (NoSuchFieldError unused507) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueExpiredWarning.ordinal()] = 496;
            } catch (NoSuchFieldError unused508) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueEstimatedReturnTitle.ordinal()] = 497;
            } catch (NoSuchFieldError unused509) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueEstimatedWaitTimeTitle.ordinal()] = 498;
            } catch (NoSuchFieldError unused510) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueEstimatedWaitTimeDescription.ordinal()] = 499;
            } catch (NoSuchFieldError unused511) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueSingleOpenReminderDescription.ordinal()] = 500;
            } catch (NoSuchFieldError unused512) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueSingleOpenPrimaryCta.ordinal()] = 501;
            } catch (NoSuchFieldError unused513) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueSingleOpenPrimaryCtaDeepLink.ordinal()] = 502;
            } catch (NoSuchFieldError unused514) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueSingleUpcomingReminderDescription.ordinal()] = 503;
            } catch (NoSuchFieldError unused515) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueModuleContextAnalyticsBackup.ordinal()] = 504;
            } catch (NoSuchFieldError unused516) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueModuleContextAnalyticsExpired.ordinal()] = 505;
            } catch (NoSuchFieldError unused517) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueModuleContextAnalyticsInProgress.ordinal()] = 506;
            } catch (NoSuchFieldError unused518) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueModuleContextAnalyticsOpenMultiple.ordinal()] = 507;
            } catch (NoSuchFieldError unused519) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueModuleContextAnalyticsOpenSingle.ordinal()] = 508;
            } catch (NoSuchFieldError unused520) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueModuleContextAnalyticsReleased.ordinal()] = 509;
            } catch (NoSuchFieldError unused521) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueModuleContextAnalyticsSummoned.ordinal()] = 510;
            } catch (NoSuchFieldError unused522) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueModuleContextAnalyticsUpcomingMultiple.ordinal()] = 511;
            } catch (NoSuchFieldError unused523) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueModuleContextAnalyticsUpcomingSingle.ordinal()] = 512;
            } catch (NoSuchFieldError unused524) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueMultipleOpenReminderDescription.ordinal()] = 513;
            } catch (NoSuchFieldError unused525) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueMultipleOpenPrimaryCta.ordinal()] = 514;
            } catch (NoSuchFieldError unused526) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueMultipleOpenPrimaryCtaDeepLink.ordinal()] = 515;
            } catch (NoSuchFieldError unused527) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueMultipleUpcomingReminderDescription.ordinal()] = 516;
            } catch (NoSuchFieldError unused528) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueMultipleUpcomingPrimaryCta.ordinal()] = 517;
            } catch (NoSuchFieldError unused529) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueMultipleUpcomingPrimaryCtaDeepLink.ordinal()] = 518;
            } catch (NoSuchFieldError unused530) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueRecommended.ordinal()] = 519;
            } catch (NoSuchFieldError unused531) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueSummonedAnytimeDescription.ordinal()] = 520;
            } catch (NoSuchFieldError unused532) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueSummonedDescription.ordinal()] = 521;
            } catch (NoSuchFieldError unused533) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueTimeAndWaitHeader.ordinal()] = 522;
            } catch (NoSuchFieldError unused534) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueTimeAccessibility.ordinal()] = 523;
            } catch (NoSuchFieldError unused535) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueTimeHeader.ordinal()] = 524;
            } catch (NoSuchFieldError unused536) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueWaitAccessibility.ordinal()] = 525;
            } catch (NoSuchFieldError unused537) {
            }
            try {
                iArr3[MerlinStringType.ItineraryVirtualQueueWaitHeader.ordinal()] = 526;
            } catch (NoSuchFieldError unused538) {
            }
            try {
                iArr3[MerlinStringType.ItineraryWarningDescription.ordinal()] = 527;
            } catch (NoSuchFieldError unused539) {
            }
            try {
                iArr3[MerlinStringType.ItineraryWhyThisCta.ordinal()] = 528;
            } catch (NoSuchFieldError unused540) {
            }
            try {
                iArr3[MerlinStringType.ItineraryItemTypeMobileOrder.ordinal()] = 529;
            } catch (NoSuchFieldError unused541) {
            }
            try {
                iArr3[MerlinStringType.ItineraryItemTypeQuickService.ordinal()] = 530;
            } catch (NoSuchFieldError unused542) {
            }
            try {
                iArr3[MerlinStringType.ItineraryItemTypeTableService.ordinal()] = 531;
            } catch (NoSuchFieldError unused543) {
            }
            try {
                iArr3[MerlinStringType.ItineraryEecTypeCheckAvailabilityPrimaryCtaDeepLink.ordinal()] = 532;
            } catch (NoSuchFieldError unused544) {
            }
            try {
                iArr3[MerlinStringType.ItineraryEecTypeCheckAvailabilityPrimaryCta.ordinal()] = 533;
            } catch (NoSuchFieldError unused545) {
            }
            try {
                iArr3[MerlinStringType.ItineraryRecommendationsDisclaimerFooterText.ordinal()] = 534;
            } catch (NoSuchFieldError unused546) {
            }
            try {
                iArr3[MerlinStringType.ItineraryRecommendationsDisclaimerFooterSingularText.ordinal()] = 535;
            } catch (NoSuchFieldError unused547) {
            }
            try {
                iArr3[MerlinStringType.ItineraryRecommendationsDisclaimerFooterIconBackgroundColor.ordinal()] = 536;
            } catch (NoSuchFieldError unused548) {
            }
            try {
                iArr3[MerlinStringType.ItineraryRecommendationsDisclaimerFooterIconColor.ordinal()] = 537;
            } catch (NoSuchFieldError unused549) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAddToMustDoCta.ordinal()] = 538;
            } catch (NoSuchFieldError unused550) {
            }
            try {
                iArr3[MerlinStringType.ItineraryMustDosCollapseListCta.ordinal()] = 539;
            } catch (NoSuchFieldError unused551) {
            }
            try {
                iArr3[MerlinStringType.ItineraryMustDosParkSeparatorCaption.ordinal()] = 540;
            } catch (NoSuchFieldError unused552) {
            }
            try {
                iArr3[MerlinStringType.ItineraryMustDosUpdateCheckInDeepLink.ordinal()] = 541;
            } catch (NoSuchFieldError unused553) {
            }
            try {
                iArr3[MerlinStringType.ItineraryMustDosDigitalKeyDeepLink.ordinal()] = 542;
            } catch (NoSuchFieldError unused554) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAddMustDoErrorHeader.ordinal()] = 543;
            } catch (NoSuchFieldError unused555) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAddMustDoErrorDescription.ordinal()] = 544;
            } catch (NoSuchFieldError unused556) {
            }
            try {
                iArr3[MerlinStringType.ItineraryCompletedRecommendationErrorBannerHeader.ordinal()] = 545;
            } catch (NoSuchFieldError unused557) {
            }
            try {
                iArr3[MerlinStringType.ItineraryCompletedRecommendationErrorBannerMessage.ordinal()] = 546;
            } catch (NoSuchFieldError unused558) {
            }
            try {
                iArr3[MerlinStringType.ItineraryRemovePlanErrorHeader.ordinal()] = 547;
            } catch (NoSuchFieldError unused559) {
            }
            try {
                iArr3[MerlinStringType.ItineraryRemovePlanErrorDescription.ordinal()] = 548;
            } catch (NoSuchFieldError unused560) {
            }
            try {
                iArr3[MerlinStringType.ItineraryCompletedRecommendationEnabledEntityTypes.ordinal()] = 549;
            } catch (NoSuchFieldError unused561) {
            }
            try {
                iArr3[MerlinStringType.ItineraryUnknownResortGuest.ordinal()] = 550;
            } catch (NoSuchFieldError unused562) {
            }
            try {
                iArr3[MerlinStringType.MobileOrderArrivalHeader.ordinal()] = 551;
            } catch (NoSuchFieldError unused563) {
            }
            try {
                iArr3[MerlinStringType.MobileOrderCheckStatusCta.ordinal()] = 552;
            } catch (NoSuchFieldError unused564) {
            }
            try {
                iArr3[MerlinStringType.MobileOrderRecommendedArrivalHeader.ordinal()] = 553;
            } catch (NoSuchFieldError unused565) {
            }
            try {
                iArr3[MerlinStringType.MobileOrderExpiredDescription.ordinal()] = 554;
            } catch (NoSuchFieldError unused566) {
            }
            try {
                iArr3[MerlinStringType.MobileOrderMyOrdersCta.ordinal()] = 555;
            } catch (NoSuchFieldError unused567) {
            }
            try {
                iArr3[MerlinStringType.MobileOrderMyOrdersDeeplink.ordinal()] = 556;
            } catch (NoSuchFieldError unused568) {
            }
            try {
                iArr3[MerlinStringType.MobileOrderPrepareOrderDeeplink.ordinal()] = 557;
            } catch (NoSuchFieldError unused569) {
            }
            try {
                iArr3[MerlinStringType.MobileOrderOrderStatusDeeplink.ordinal()] = 558;
            } catch (NoSuchFieldError unused570) {
            }
            try {
                iArr3[MerlinStringType.MobileOrderPlaceOrderCta.ordinal()] = 559;
            } catch (NoSuchFieldError unused571) {
            }
            try {
                iArr3[MerlinStringType.MobileOrderPlaceOrderDeeplink.ordinal()] = 560;
            } catch (NoSuchFieldError unused572) {
            }
            try {
                iArr3[MerlinStringType.MobileOrderShowCheckOrderStatusStates.ordinal()] = 561;
            } catch (NoSuchFieldError unused573) {
            }
            try {
                iArr3[MerlinStringType.MobileOrderShowEarlyOrderStatusStates.ordinal()] = 562;
            } catch (NoSuchFieldError unused574) {
            }
            try {
                iArr3[MerlinStringType.MobileOrderShowExpiredStatusStates.ordinal()] = 563;
            } catch (NoSuchFieldError unused575) {
            }
            try {
                iArr3[MerlinStringType.MobileOrderShowPlaceOrderStatusStates.ordinal()] = 564;
            } catch (NoSuchFieldError unused576) {
            }
            try {
                iArr3[MerlinStringType.MobileOrderStatusImage.ordinal()] = 565;
            } catch (NoSuchFieldError unused577) {
            }
            try {
                iArr3[MerlinStringType.MobileOrderStatusImageAccessibility.ordinal()] = 566;
            } catch (NoSuchFieldError unused578) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubMenuPlanDurationDescription.ordinal()] = 567;
            } catch (NoSuchFieldError unused579) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubMenuRemovePlanRemoveTitle.ordinal()] = 568;
            } catch (NoSuchFieldError unused580) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubMenuRemovePlanRemoveDescription.ordinal()] = 569;
            } catch (NoSuchFieldError unused581) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubMenuRemovePlanCancelCta.ordinal()] = 570;
            } catch (NoSuchFieldError unused582) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubMenuRemovePlanConfirmCta.ordinal()] = 571;
            } catch (NoSuchFieldError unused583) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuCancelWalkUpDeeplink.ordinal()] = 572;
            } catch (NoSuchFieldError unused584) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuCancelWalkUpDescription.ordinal()] = 573;
            } catch (NoSuchFieldError unused585) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuChangeGuestsDescription.ordinal()] = 574;
            } catch (NoSuchFieldError unused586) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuChangeGuestsVQDeeplink.ordinal()] = 575;
            } catch (NoSuchFieldError unused587) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuGetDirectionsDeeplink.ordinal()] = 576;
            } catch (NoSuchFieldError unused588) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuGetDirectionsDescription.ordinal()] = 577;
            } catch (NoSuchFieldError unused589) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuModifyPartyDescription.ordinal()] = 578;
            } catch (NoSuchFieldError unused590) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuRedeemDescription.ordinal()] = 579;
            } catch (NoSuchFieldError unused591) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuRemovePlanDescription.ordinal()] = 580;
            } catch (NoSuchFieldError unused592) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuRemoveReminderDescription.ordinal()] = 581;
            } catch (NoSuchFieldError unused593) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuSwapPlanDescription.ordinal()] = 582;
            } catch (NoSuchFieldError unused594) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuViewDetailsDescription.ordinal()] = 583;
            } catch (NoSuchFieldError unused595) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuViewMenuDeeplink.ordinal()] = 584;
            } catch (NoSuchFieldError unused596) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuViewMenuDescription.ordinal()] = 585;
            } catch (NoSuchFieldError unused597) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuViewPartyHeaderAccessibility.ordinal()] = 586;
            } catch (NoSuchFieldError unused598) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuViewPartyGuestAccessibility.ordinal()] = 587;
            } catch (NoSuchFieldError unused599) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuViewPartyDescription.ordinal()] = 588;
            } catch (NoSuchFieldError unused600) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuViewReservationDetailsDescription.ordinal()] = 589;
            } catch (NoSuchFieldError unused601) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuViewVirtualQueuesDescription.ordinal()] = 590;
            } catch (NoSuchFieldError unused602) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuViewUpdateCheckInDescription.ordinal()] = 591;
            } catch (NoSuchFieldError unused603) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuViewDigitalKeyDescription.ordinal()] = 592;
            } catch (NoSuchFieldError unused604) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuMarkRecommendationCompleteDescription.ordinal()] = 593;
            } catch (NoSuchFieldError unused605) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuModifyPlanDescription.ordinal()] = 594;
            } catch (NoSuchFieldError unused606) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuModifyPlanDeeplink.ordinal()] = 595;
            } catch (NoSuchFieldError unused607) {
            }
            try {
                iArr3[MerlinStringType.ItinerarySubmenuModifyPlanMinAppVersion.ordinal()] = 596;
            } catch (NoSuchFieldError unused608) {
            }
            try {
                iArr3[MerlinStringType.ItineraryMustDosBeginCheckIn.ordinal()] = 597;
            } catch (NoSuchFieldError unused609) {
            }
            try {
                iArr3[MerlinStringType.ItineraryMustDosStartCheckIn.ordinal()] = 598;
            } catch (NoSuchFieldError unused610) {
            }
            try {
                iArr3[MerlinStringType.ItineraryMustDosDigitalKey.ordinal()] = 599;
            } catch (NoSuchFieldError unused611) {
            }
            try {
                iArr3[MerlinStringType.ItineraryAudioTourPrimaryCta.ordinal()] = 600;
            } catch (NoSuchFieldError unused612) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceAccessibilityHeader.ordinal()] = 601;
            } catch (NoSuchFieldError unused613) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceAccessibilityOption.ordinal()] = 602;
            } catch (NoSuchFieldError unused614) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceAccessibilityPlanUpdated.ordinal()] = 603;
            } catch (NoSuchFieldError unused615) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceTryAgainCta.ordinal()] = 604;
            } catch (NoSuchFieldError unused616) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceGoBackCta.ordinal()] = 605;
            } catch (NoSuchFieldError unused617) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceLoadingDescription.ordinal()] = 606;
            } catch (NoSuchFieldError unused618) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceScreenTitle.ordinal()] = 607;
            } catch (NoSuchFieldError unused619) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceSelectExperienceCta.ordinal()] = 608;
            } catch (NoSuchFieldError unused620) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceSwapDescription.ordinal()] = 609;
            } catch (NoSuchFieldError unused621) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceSwapIndexDescription.ordinal()] = 610;
            } catch (NoSuchFieldError unused622) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceTransitionDescription.ordinal()] = 611;
            } catch (NoSuchFieldError unused623) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceSwappingTransitionDescription.ordinal()] = 612;
            } catch (NoSuchFieldError unused624) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceGetSwapsErrorHeader.ordinal()] = 613;
            } catch (NoSuchFieldError unused625) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceGetSwapsNoneHeader.ordinal()] = 614;
            } catch (NoSuchFieldError unused626) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceGetSwapsNoneDescription.ordinal()] = 615;
            } catch (NoSuchFieldError unused627) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceSwapErrorHeader.ordinal()] = 616;
            } catch (NoSuchFieldError unused628) {
            }
            try {
                iArr3[MerlinStringType.SwapExperienceSwapRetryDescription.ordinal()] = 617;
            } catch (NoSuchFieldError unused629) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueConfirmPartyCta.ordinal()] = 618;
            } catch (NoSuchFieldError unused630) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueContinueCta.ordinal()] = 619;
            } catch (NoSuchFieldError unused631) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueHeaderTitle.ordinal()] = 620;
            } catch (NoSuchFieldError unused632) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueHeaderTitleWait.ordinal()] = 621;
            } catch (NoSuchFieldError unused633) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueHeaderDescriptionConfirmParty.ordinal()] = 622;
            } catch (NoSuchFieldError unused634) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueHeaderDescriptionPreConfirmParty.ordinal()] = 623;
            } catch (NoSuchFieldError unused635) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueHeaderDescriptionRopeDrop.ordinal()] = 624;
            } catch (NoSuchFieldError unused636) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueHeaderDescription.ordinal()] = 625;
            } catch (NoSuchFieldError unused637) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueHeaderDescriptionWait.ordinal()] = 626;
            } catch (NoSuchFieldError unused638) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueJoinCta.ordinal()] = 627;
            } catch (NoSuchFieldError unused639) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueJoinCtaAccessibility.ordinal()] = 628;
            } catch (NoSuchFieldError unused640) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueCompletionDeepLink.ordinal()] = 629;
            } catch (NoSuchFieldError unused641) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueCompletionDeepLinkParam.ordinal()] = 630;
            } catch (NoSuchFieldError unused642) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueDeepLink.ordinal()] = 631;
            } catch (NoSuchFieldError unused643) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueDeepLinkQueueIdParam.ordinal()] = 632;
            } catch (NoSuchFieldError unused644) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueLoadingMessage.ordinal()] = 633;
            } catch (NoSuchFieldError unused645) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueMustDoMessage.ordinal()] = 634;
            } catch (NoSuchFieldError unused646) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueNoQueuesMessage.ordinal()] = 635;
            } catch (NoSuchFieldError unused647) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueuePTRHeaderMessage.ordinal()] = 636;
            } catch (NoSuchFieldError unused648) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueQuickFlowErrorBannerText.ordinal()] = 637;
            } catch (NoSuchFieldError unused649) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueQuickFlowErrorBannerTitle.ordinal()] = 638;
            } catch (NoSuchFieldError unused650) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueQuickFlowLoadingText.ordinal()] = 639;
            } catch (NoSuchFieldError unused651) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueQuickFlowUnavailableText.ordinal()] = 640;
            } catch (NoSuchFieldError unused652) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueConfirmationDeepLink.ordinal()] = 641;
            } catch (NoSuchFieldError unused653) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueConfirmationJsonResponseParam.ordinal()] = 642;
            } catch (NoSuchFieldError unused654) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueScreenTitle.ordinal()] = 643;
            } catch (NoSuchFieldError unused655) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueStandbyHeaderDescription.ordinal()] = 644;
            } catch (NoSuchFieldError unused656) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueStandbyHeaderTitle.ordinal()] = 645;
            } catch (NoSuchFieldError unused657) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueWaitTimeDescription.ordinal()] = 646;
            } catch (NoSuchFieldError unused658) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueWaitTimeDetail.ordinal()] = 647;
            } catch (NoSuchFieldError unused659) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueUnavailableHeader.ordinal()] = 648;
            } catch (NoSuchFieldError unused660) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueUnavailableDescription.ordinal()] = 649;
            } catch (NoSuchFieldError unused661) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueUnavailableRetryHeader.ordinal()] = 650;
            } catch (NoSuchFieldError unused662) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueUnavailableRetryDescription.ordinal()] = 651;
            } catch (NoSuchFieldError unused663) {
            }
            try {
                iArr3[MerlinStringType.JoinVirtualQueueUnavailableSkip.ordinal()] = 652;
            } catch (NoSuchFieldError unused664) {
            }
            try {
                iArr3[MerlinStringType.JustAMomentRemoveGuest.ordinal()] = 653;
            } catch (NoSuchFieldError unused665) {
            }
            try {
                iArr3[MerlinStringType.JustAMomentRemoveAccessibility.ordinal()] = 654;
            } catch (NoSuchFieldError unused666) {
            }
            try {
                iArr3[MerlinStringType.JustAMomentConfirmTitle.ordinal()] = 655;
            } catch (NoSuchFieldError unused667) {
            }
            try {
                iArr3[MerlinStringType.JustAMomentConfirmNo.ordinal()] = 656;
            } catch (NoSuchFieldError unused668) {
            }
            try {
                iArr3[MerlinStringType.JustAMomentConfirmYes.ordinal()] = 657;
            } catch (NoSuchFieldError unused669) {
            }
            try {
                iArr3[MerlinStringType.JustAMomentAllSetHeader.ordinal()] = 658;
            } catch (NoSuchFieldError unused670) {
            }
            try {
                iArr3[MerlinStringType.JustAMomentAllSetIconColor.ordinal()] = 659;
            } catch (NoSuchFieldError unused671) {
            }
            try {
                iArr3[MerlinStringType.JustAMomentConflictIconColor.ordinal()] = 660;
            } catch (NoSuchFieldError unused672) {
            }
            try {
                iArr3[MerlinStringType.JustAMomentValidatePartyErrorMessage.ordinal()] = 661;
            } catch (NoSuchFieldError unused673) {
            }
            try {
                iArr3[MerlinStringType.JustAMomentValidatePartyErrorTitle.ordinal()] = 662;
            } catch (NoSuchFieldError unused674) {
            }
            try {
                iArr3[MerlinStringType.NotSoFastScreenTitle.ordinal()] = 663;
            } catch (NoSuchFieldError unused675) {
            }
            try {
                iArr3[MerlinStringType.ConflictNoParkPassTitle.ordinal()] = 664;
            } catch (NoSuchFieldError unused676) {
            }
            try {
                iArr3[MerlinStringType.ConflictNoParkPassDescription.ordinal()] = 665;
            } catch (NoSuchFieldError unused677) {
            }
            try {
                iArr3[MerlinStringType.ConflictInvalidAdmissionTitle.ordinal()] = 666;
            } catch (NoSuchFieldError unused678) {
            }
            try {
                iArr3[MerlinStringType.ConflictInvalidAdmissionDescription.ordinal()] = 667;
            } catch (NoSuchFieldError unused679) {
            }
            try {
                iArr3[MerlinStringType.ConflictNoTicketTitle.ordinal()] = 668;
            } catch (NoSuchFieldError unused680) {
            }
            try {
                iArr3[MerlinStringType.ConflictNoTicketDescription.ordinal()] = 669;
            } catch (NoSuchFieldError unused681) {
            }
            try {
                iArr3[MerlinStringType.ConflictInvalidParkPassTimeTitle.ordinal()] = 670;
            } catch (NoSuchFieldError unused682) {
            }
            try {
                iArr3[MerlinStringType.ConflictInvalidParkPassTimeDescription.ordinal()] = 671;
            } catch (NoSuchFieldError unused683) {
            }
            try {
                iArr3[MerlinStringType.ConflictInvalidParkTicketTitle.ordinal()] = 672;
            } catch (NoSuchFieldError unused684) {
            }
            try {
                iArr3[MerlinStringType.ConflictInvalidParkTicketDescription.ordinal()] = 673;
            } catch (NoSuchFieldError unused685) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeAccessibilityOneFinger.ordinal()] = 674;
            } catch (NoSuchFieldError unused686) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeAccessibilityParkHours.ordinal()] = 675;
            } catch (NoSuchFieldError unused687) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeAccessibilitySliderEnd.ordinal()] = 676;
            } catch (NoSuchFieldError unused688) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeAccessibilitySliderStart.ordinal()] = 677;
            } catch (NoSuchFieldError unused689) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeAccessibilitySliderUpdateDescription.ordinal()] = 678;
            } catch (NoSuchFieldError unused690) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeAccessibilityTwoFingers.ordinal()] = 679;
            } catch (NoSuchFieldError unused691) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeContinueCta.ordinal()] = 680;
            } catch (NoSuchFieldError unused692) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeChangeParkCta.ordinal()] = 681;
            } catch (NoSuchFieldError unused693) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeExtraMagicHoursDescription.ordinal()] = 682;
            } catch (NoSuchFieldError unused694) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeFormattedHoursDescription.ordinal()] = 683;
            } catch (NoSuchFieldError unused695) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeParkHeaderFirstPassDescription.ordinal()] = 684;
            } catch (NoSuchFieldError unused696) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeParkHeaderAdditionalPassDescription.ordinal()] = 685;
            } catch (NoSuchFieldError unused697) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeParkFirstPassHeaderTitle.ordinal()] = 686;
            } catch (NoSuchFieldError unused698) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeParkAdditionalPassHeaderTitle.ordinal()] = 687;
            } catch (NoSuchFieldError unused699) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeParkHopDescription.ordinal()] = 688;
            } catch (NoSuchFieldError unused700) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeParkHopTitle.ordinal()] = 689;
            } catch (NoSuchFieldError unused701) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeParkHopperHoursDescription.ordinal()] = 690;
            } catch (NoSuchFieldError unused702) {
            }
            try {
                iArr3[MerlinStringType.ParkTimePeekViewSelectParkTitle.ordinal()] = 691;
            } catch (NoSuchFieldError unused703) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeScreenTitle.ordinal()] = 692;
            } catch (NoSuchFieldError unused704) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeSelectParkDescription.ordinal()] = 693;
            } catch (NoSuchFieldError unused705) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeSelectParkTitle.ordinal()] = 694;
            } catch (NoSuchFieldError unused706) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeSelectTimeDescription.ordinal()] = 695;
            } catch (NoSuchFieldError unused707) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeSelectTimeTitle.ordinal()] = 696;
            } catch (NoSuchFieldError unused708) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeSelectNextParkCta.ordinal()] = 697;
            } catch (NoSuchFieldError unused709) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeSelectNextParkIconColor.ordinal()] = 698;
            } catch (NoSuchFieldError unused710) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeTimeDisplayFormat.ordinal()] = 699;
            } catch (NoSuchFieldError unused711) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeTransitionDescription.ordinal()] = 700;
            } catch (NoSuchFieldError unused712) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeValidateParkHopPartyErrorMessage.ordinal()] = 701;
            } catch (NoSuchFieldError unused713) {
            }
            try {
                iArr3[MerlinStringType.ParkTimeValidateParkHopPartyErrorTitle.ordinal()] = 702;
            } catch (NoSuchFieldError unused714) {
            }
            try {
                iArr3[MerlinStringType.PreferencesContinueCta.ordinal()] = 703;
            } catch (NoSuchFieldError unused715) {
            }
            try {
                iArr3[MerlinStringType.PreferencesContinueRopeDropCta.ordinal()] = 704;
            } catch (NoSuchFieldError unused716) {
            }
            try {
                iArr3[MerlinStringType.PreferencesAccessibilityDescription.ordinal()] = 705;
            } catch (NoSuchFieldError unused717) {
            }
            try {
                iArr3[MerlinStringType.PreferencesAccessibilityTitle.ordinal()] = 706;
            } catch (NoSuchFieldError unused718) {
            }
            try {
                iArr3[MerlinStringType.PreferencesHeightDescription.ordinal()] = 707;
            } catch (NoSuchFieldError unused719) {
            }
            try {
                iArr3[MerlinStringType.PreferencesHeightTitle.ordinal()] = 708;
            } catch (NoSuchFieldError unused720) {
            }
            try {
                iArr3[MerlinStringType.PreferencesPageDescription.ordinal()] = 709;
            } catch (NoSuchFieldError unused721) {
            }
            try {
                iArr3[MerlinStringType.PreferencesPageTitle.ordinal()] = 710;
            } catch (NoSuchFieldError unused722) {
            }
            try {
                iArr3[MerlinStringType.PreferencesScreenTitle.ordinal()] = 711;
            } catch (NoSuchFieldError unused723) {
            }
            try {
                iArr3[MerlinStringType.PreferencesSaveLoaderText.ordinal()] = 712;
            } catch (NoSuchFieldError unused724) {
            }
            try {
                iArr3[MerlinStringType.PreferencesValidatePreferencesErrorMessage.ordinal()] = 713;
            } catch (NoSuchFieldError unused725) {
            }
            try {
                iArr3[MerlinStringType.PreferencesValidatePreferencesErrorTitle.ordinal()] = 714;
            } catch (NoSuchFieldError unused726) {
            }
            try {
                iArr3[MerlinStringType.PreferencesValidatePreferencesErrorTryAgain.ordinal()] = 715;
            } catch (NoSuchFieldError unused727) {
            }
            try {
                iArr3[MerlinStringType.StandbyPlanCurrentWaitAccessibility.ordinal()] = 716;
            } catch (NoSuchFieldError unused728) {
            }
            try {
                iArr3[MerlinStringType.StandbyPlanForecastedWaitAccessibility.ordinal()] = 717;
            } catch (NoSuchFieldError unused729) {
            }
            try {
                iArr3[MerlinStringType.StandbyPlanForecastedWaitCta.ordinal()] = 718;
            } catch (NoSuchFieldError unused730) {
            }
            try {
                iArr3[MerlinStringType.StandbyPlanTimeAndCurrentWaitHeader.ordinal()] = 719;
            } catch (NoSuchFieldError unused731) {
            }
            try {
                iArr3[MerlinStringType.StandbyPlanTimeAndForecastedWaitHeader.ordinal()] = 720;
            } catch (NoSuchFieldError unused732) {
            }
            try {
                iArr3[MerlinStringType.StandbyPlanTimeAccessibility.ordinal()] = 721;
            } catch (NoSuchFieldError unused733) {
            }
            try {
                iArr3[MerlinStringType.StandbyPlanTimeHeader.ordinal()] = 722;
            } catch (NoSuchFieldError unused734) {
            }
            try {
                iArr3[MerlinStringType.UnavailableTryAgain.ordinal()] = 723;
            } catch (NoSuchFieldError unused735) {
            }
            try {
                iArr3[MerlinStringType.UnavailableViewMyDay.ordinal()] = 724;
            } catch (NoSuchFieldError unused736) {
            }
            try {
                iArr3[MerlinStringType.WelcomeHeader.ordinal()] = 725;
            } catch (NoSuchFieldError unused737) {
            }
            try {
                iArr3[MerlinStringType.WelcomeBullet1Description.ordinal()] = 726;
            } catch (NoSuchFieldError unused738) {
            }
            try {
                iArr3[MerlinStringType.Bullet1Accessibility.ordinal()] = 727;
            } catch (NoSuchFieldError unused739) {
            }
            try {
                iArr3[MerlinStringType.WelcomeBullet2Description.ordinal()] = 728;
            } catch (NoSuchFieldError unused740) {
            }
            try {
                iArr3[MerlinStringType.Bullet2Accessibility.ordinal()] = 729;
            } catch (NoSuchFieldError unused741) {
            }
            try {
                iArr3[MerlinStringType.WelcomeBullet3Description.ordinal()] = 730;
            } catch (NoSuchFieldError unused742) {
            }
            try {
                iArr3[MerlinStringType.Bullet3Accessibility.ordinal()] = 731;
            } catch (NoSuchFieldError unused743) {
            }
            try {
                iArr3[MerlinStringType.WelcomeCharacterAnimationUrl.ordinal()] = 732;
            } catch (NoSuchFieldError unused744) {
            }
            try {
                iArr3[MerlinStringType.WelcomeContinueCta.ordinal()] = 733;
            } catch (NoSuchFieldError unused745) {
            }
            try {
                iArr3[MerlinStringType.WelcomeSkipCta.ordinal()] = 734;
            } catch (NoSuchFieldError unused746) {
            }
            try {
                iArr3[MerlinStringType.WelcomeSkipCtaDeeplinkUrl.ordinal()] = 735;
            } catch (NoSuchFieldError unused747) {
            }
            try {
                iArr3[MerlinStringType.WelcomeTipBoardDeepLink.ordinal()] = 736;
            } catch (NoSuchFieldError unused748) {
            }
            try {
                iArr3[MerlinStringType.WelcomeDescription.ordinal()] = 737;
            } catch (NoSuchFieldError unused749) {
            }
            try {
                iArr3[MerlinStringType.WelcomeAccessibilityGenieLamp.ordinal()] = 738;
            } catch (NoSuchFieldError unused750) {
            }
            try {
                iArr3[MerlinStringType.DateParkLoadingDescription.ordinal()] = 739;
            } catch (NoSuchFieldError unused751) {
            }
            try {
                iArr3[MerlinStringType.DateParkTitle.ordinal()] = 740;
            } catch (NoSuchFieldError unused752) {
            }
            try {
                iArr3[MerlinStringType.DateParkSelectADate.ordinal()] = 741;
            } catch (NoSuchFieldError unused753) {
            }
            try {
                iArr3[MerlinStringType.DateParkSelectADateDetails.ordinal()] = 742;
            } catch (NoSuchFieldError unused754) {
            }
            try {
                iArr3[MerlinStringType.DateParkSelectAPark.ordinal()] = 743;
            } catch (NoSuchFieldError unused755) {
            }
            try {
                iArr3[MerlinStringType.DateParkSelectAParkDetails.ordinal()] = 744;
            } catch (NoSuchFieldError unused756) {
            }
            try {
                iArr3[MerlinStringType.DateParkUnavailableClose.ordinal()] = 745;
            } catch (NoSuchFieldError unused757) {
            }
            try {
                iArr3[MerlinStringType.DateParkUnavailableDescription.ordinal()] = 746;
            } catch (NoSuchFieldError unused758) {
            }
            try {
                iArr3[MerlinStringType.DateParkUnavailableHeader.ordinal()] = 747;
            } catch (NoSuchFieldError unused759) {
            }
            try {
                iArr3[MerlinStringType.DateParkUnavailableTryAgain.ordinal()] = 748;
            } catch (NoSuchFieldError unused760) {
            }
            try {
                iArr3[MerlinStringType.DateParkMissingParkSelectionErrorTitle.ordinal()] = 749;
            } catch (NoSuchFieldError unused761) {
            }
            try {
                iArr3[MerlinStringType.DateParkMissingParkSelectionErrorMessage.ordinal()] = 750;
            } catch (NoSuchFieldError unused762) {
            }
            try {
                iArr3[MerlinStringType.DateParkTimeSliderTitle.ordinal()] = 751;
            } catch (NoSuchFieldError unused763) {
            }
            try {
                iArr3[MerlinStringType.DateParkTimeSliderDescription.ordinal()] = 752;
            } catch (NoSuchFieldError unused764) {
            }
            try {
                iArr3[MerlinStringType.DateParkTimeSliderDisclaimer.ordinal()] = 753;
            } catch (NoSuchFieldError unused765) {
            }
            try {
                iArr3[MerlinStringType.DateParkTimeSliderIconColor.ordinal()] = 754;
            } catch (NoSuchFieldError unused766) {
            }
            try {
                iArr3[MerlinStringType.DateParkTimeSliderBackgroundColor.ordinal()] = 755;
            } catch (NoSuchFieldError unused767) {
            }
            try {
                iArr3[MerlinStringType.ParkSelectorSelectPark.ordinal()] = 756;
            } catch (NoSuchFieldError unused768) {
            }
            try {
                iArr3[MerlinStringType.ParkSelectorPlusSign.ordinal()] = 757;
            } catch (NoSuchFieldError unused769) {
            }
            try {
                iArr3[MerlinStringType.MustDoSkip.ordinal()] = 758;
            } catch (NoSuchFieldError unused770) {
            }
            try {
                iArr3[MerlinStringType.MustDoVirtualQueue.ordinal()] = 759;
            } catch (NoSuchFieldError unused771) {
            }
            try {
                iArr3[MerlinStringType.MustDoMobileOrder.ordinal()] = 760;
            } catch (NoSuchFieldError unused772) {
            }
            try {
                iArr3[MerlinStringType.MustDoHeight.ordinal()] = 761;
            } catch (NoSuchFieldError unused773) {
            }
            try {
                iArr3[MerlinStringType.MustDoQuickServiceRestaurant.ordinal()] = 762;
            } catch (NoSuchFieldError unused774) {
            }
            try {
                iArr3[MerlinStringType.MustDoExpeditedAccess.ordinal()] = 763;
            } catch (NoSuchFieldError unused775) {
            }
            try {
                iArr3[MerlinStringType.MustDoCasualDining.ordinal()] = 764;
            } catch (NoSuchFieldError unused776) {
            }
            try {
                iArr3[MerlinStringType.MustDoSpecialAndUniqueDining.ordinal()] = 765;
            } catch (NoSuchFieldError unused777) {
            }
            try {
                iArr3[MerlinStringType.MustDoEaFlexable.ordinal()] = 766;
            } catch (NoSuchFieldError unused778) {
            }
            try {
                iArr3[MerlinStringType.MustDoFineDining.ordinal()] = 767;
            } catch (NoSuchFieldError unused779) {
            }
            try {
                iArr3[MerlinStringType.MustDoDiningIcon.ordinal()] = 768;
            } catch (NoSuchFieldError unused780) {
            }
            try {
                iArr3[MerlinStringType.MustDoFineDiningIcon.ordinal()] = 769;
            } catch (NoSuchFieldError unused781) {
            }
            try {
                iArr3[MerlinStringType.MustDoCharacterDiningIcon.ordinal()] = 770;
            } catch (NoSuchFieldError unused782) {
            }
            try {
                iArr3[MerlinStringType.MustDoCharacterDiningText.ordinal()] = 771;
            } catch (NoSuchFieldError unused783) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[MerlinIntType.values().length];
            try {
                iArr4[MerlinIntType.BackgroundProgressActiveStarIdleStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused784) {
            }
            try {
                iArr4[MerlinIntType.BackgroundProgressActiveStarIdleEnd.ordinal()] = 2;
            } catch (NoSuchFieldError unused785) {
            }
            try {
                iArr4[MerlinIntType.BackgroundProgressStarIdleStart.ordinal()] = 3;
            } catch (NoSuchFieldError unused786) {
            }
            try {
                iArr4[MerlinIntType.BackgroundProgressStarIdleEnd.ordinal()] = 4;
            } catch (NoSuchFieldError unused787) {
            }
            try {
                iArr4[MerlinIntType.BackgroundProgressActivateStarStart.ordinal()] = 5;
            } catch (NoSuchFieldError unused788) {
            }
            try {
                iArr4[MerlinIntType.BackgroundProgressExtinguishStar.ordinal()] = 6;
            } catch (NoSuchFieldError unused789) {
            }
            try {
                iArr4[MerlinIntType.BackgroundProgressMoveForward.ordinal()] = 7;
            } catch (NoSuchFieldError unused790) {
            }
            try {
                iArr4[MerlinIntType.CreatePartyPartySizeLimit.ordinal()] = 8;
            } catch (NoSuchFieldError unused791) {
            }
            try {
                iArr4[MerlinIntType.DinePlanCheckInEarlyBufferMinutes.ordinal()] = 9;
            } catch (NoSuchFieldError unused792) {
            }
            try {
                iArr4[MerlinIntType.DinePlanCheckInLateBufferMinutes.ordinal()] = 10;
            } catch (NoSuchFieldError unused793) {
            }
            try {
                iArr4[MerlinIntType.DashboardCacheTimeSeconds.ordinal()] = 11;
            } catch (NoSuchFieldError unused794) {
            }
            try {
                iArr4[MerlinIntType.DashboardMaxPlanCount.ordinal()] = 12;
            } catch (NoSuchFieldError unused795) {
            }
            try {
                iArr4[MerlinIntType.DashboardStatusUpdateMinutes.ordinal()] = 13;
            } catch (NoSuchFieldError unused796) {
            }
            try {
                iArr4[MerlinIntType.DashboardTimeDriftMinutes.ordinal()] = 14;
            } catch (NoSuchFieldError unused797) {
            }
            try {
                iArr4[MerlinIntType.GetExpeditedAccessNoEAsDelayMilliseconds.ordinal()] = 15;
            } catch (NoSuchFieldError unused798) {
            }
            try {
                iArr4[MerlinIntType.GetFlexExpeditedAccessNoEAsDelayMilliseconds.ordinal()] = 16;
            } catch (NoSuchFieldError unused799) {
            }
            try {
                iArr4[MerlinIntType.ExperiencesAccessibilitySkipDurationMilliseconds.ordinal()] = 17;
            } catch (NoSuchFieldError unused800) {
            }
            try {
                iArr4[MerlinIntType.ItineraryCacheTimeSeconds.ordinal()] = 18;
            } catch (NoSuchFieldError unused801) {
            }
            try {
                iArr4[MerlinIntType.ItineraryMustDosCollapsedListMaxItems.ordinal()] = 19;
            } catch (NoSuchFieldError unused802) {
            }
            try {
                iArr4[MerlinIntType.ItineraryMaxRecommendationsNumber.ordinal()] = 20;
            } catch (NoSuchFieldError unused803) {
            }
            try {
                iArr4[MerlinIntType.ItineraryDefaultRecommendationsSelectionLimit.ordinal()] = 21;
            } catch (NoSuchFieldError unused804) {
            }
            try {
                iArr4[MerlinIntType.InterestsSelectionLimit.ordinal()] = 22;
            } catch (NoSuchFieldError unused805) {
            }
            try {
                iArr4[MerlinIntType.ParkTimeMinimumHourThreshold.ordinal()] = 23;
            } catch (NoSuchFieldError unused806) {
            }
            try {
                iArr4[MerlinIntType.ParkTimeTimeIncrementMinutes.ordinal()] = 24;
            } catch (NoSuchFieldError unused807) {
            }
            try {
                iArr4[MerlinIntType.RedemptionEarlyGracePeriod.ordinal()] = 25;
            } catch (NoSuchFieldError unused808) {
            }
            try {
                iArr4[MerlinIntType.RedemptionLateGracePeriod.ordinal()] = 26;
            } catch (NoSuchFieldError unused809) {
            }
            try {
                iArr4[MerlinIntType.StandbyPlanCurrentWaitBufferMinutes.ordinal()] = 27;
            } catch (NoSuchFieldError unused810) {
            }
            try {
                iArr4[MerlinIntType.JoinVirtualQueueNoQueuesDelayMilliseconds.ordinal()] = 28;
            } catch (NoSuchFieldError unused811) {
            }
            try {
                iArr4[MerlinIntType.WelcomeCharacterIntroStartFrame.ordinal()] = 29;
            } catch (NoSuchFieldError unused812) {
            }
            try {
                iArr4[MerlinIntType.WelcomeCharacterIntroEndFrame.ordinal()] = 30;
            } catch (NoSuchFieldError unused813) {
            }
            try {
                iArr4[MerlinIntType.WelcomeCharacterIdleStartFrame.ordinal()] = 31;
            } catch (NoSuchFieldError unused814) {
            }
            try {
                iArr4[MerlinIntType.WelcomeCharacterIdleEndFrame.ordinal()] = 32;
            } catch (NoSuchFieldError unused815) {
            }
            try {
                iArr4[MerlinIntType.WelcomeCharacterSpecialStartFrame.ordinal()] = 33;
            } catch (NoSuchFieldError unused816) {
            }
            try {
                iArr4[MerlinIntType.WelcomeCharacterSpecialEndFrame.ordinal()] = 34;
            } catch (NoSuchFieldError unused817) {
            }
            try {
                iArr4[MerlinIntType.WelcomeCharacterOutroStartFrame.ordinal()] = 35;
            } catch (NoSuchFieldError unused818) {
            }
            try {
                iArr4[MerlinIntType.WelcomeCharacterOutroEndFrame.ordinal()] = 36;
            } catch (NoSuchFieldError unused819) {
            }
            try {
                iArr4[MerlinIntType.WelcomeMaxDaysSinceWelcomeSeen.ordinal()] = 37;
            } catch (NoSuchFieldError unused820) {
            }
            try {
                iArr4[MerlinIntType.LoadVQMaxFailureCount.ordinal()] = 38;
            } catch (NoSuchFieldError unused821) {
            }
            try {
                iArr4[MerlinIntType.GetGeniePlusPackagePrice.ordinal()] = 39;
            } catch (NoSuchFieldError unused822) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[MerlinFloatType.values().length];
            try {
                iArr5[MerlinFloatType.ItineraryVirtualQueueLottieAspectRatio.ordinal()] = 1;
            } catch (NoSuchFieldError unused823) {
            }
            try {
                iArr5[MerlinFloatType.MobileOrderStatusImageAspectRatio.ordinal()] = 2;
            } catch (NoSuchFieldError unused824) {
            }
            try {
                iArr5[MerlinFloatType.WelcomeCharacterSpecialDelay.ordinal()] = 3;
            } catch (NoSuchFieldError unused825) {
            }
            try {
                iArr5[MerlinFloatType.WelcomeCharacterSpecialThreshold.ordinal()] = 4;
            } catch (NoSuchFieldError unused826) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[MerlinBooleanType.values().length];
            try {
                iArr6[MerlinBooleanType.DashboardAllowStatusUpdates.ordinal()] = 1;
            } catch (NoSuchFieldError unused827) {
            }
            try {
                iArr6[MerlinBooleanType.DashboardAllowTimedUpdates.ordinal()] = 2;
            } catch (NoSuchFieldError unused828) {
            }
            try {
                iArr6[MerlinBooleanType.DashboardEnableDisplayingUpsellForStandby.ordinal()] = 3;
            } catch (NoSuchFieldError unused829) {
            }
            try {
                iArr6[MerlinBooleanType.DashboardEnableDisplayingUpsellForVirtualQueue.ordinal()] = 4;
            } catch (NoSuchFieldError unused830) {
            }
            try {
                iArr6[MerlinBooleanType.EnableDisplayingUpsell.ordinal()] = 5;
            } catch (NoSuchFieldError unused831) {
            }
            try {
                iArr6[MerlinBooleanType.GetFlexEAPassCompletionDeepLinkOnUpsell.ordinal()] = 6;
            } catch (NoSuchFieldError unused832) {
            }
            try {
                iArr6[MerlinBooleanType.GetGeniePlusEnableTicketModFlow.ordinal()] = 7;
            } catch (NoSuchFieldError unused833) {
            }
            try {
                iArr6[MerlinBooleanType.GetGeniePlusShouldShowPricing.ordinal()] = 8;
            } catch (NoSuchFieldError unused834) {
            }
            try {
                iArr6[MerlinBooleanType.ItineraryEnableDisplayingUpsellForStandby.ordinal()] = 9;
            } catch (NoSuchFieldError unused835) {
            }
            try {
                iArr6[MerlinBooleanType.ItineraryEnableDisplayingUpsellForVirtualQueue.ordinal()] = 10;
            } catch (NoSuchFieldError unused836) {
            }
            try {
                iArr6[MerlinBooleanType.EnableJoinVirtualQueues.ordinal()] = 11;
            } catch (NoSuchFieldError unused837) {
            }
            try {
                iArr6[MerlinBooleanType.EnableGetExpeditedAccess.ordinal()] = 12;
            } catch (NoSuchFieldError unused838) {
            }
            try {
                iArr6[MerlinBooleanType.IsDownForMaintenance.ordinal()] = 13;
            } catch (NoSuchFieldError unused839) {
            }
            try {
                iArr6[MerlinBooleanType.UseQuickFlow.ordinal()] = 14;
            } catch (NoSuchFieldError unused840) {
            }
            try {
                iArr6[MerlinBooleanType.WelcomeCharacterEnableSpecial.ordinal()] = 15;
            } catch (NoSuchFieldError unused841) {
            }
            try {
                iArr6[MerlinBooleanType.TipEnableDayOfExisting.ordinal()] = 16;
            } catch (NoSuchFieldError unused842) {
            }
            try {
                iArr6[MerlinBooleanType.TipEnableDayOfRecommendation.ordinal()] = 17;
            } catch (NoSuchFieldError unused843) {
            }
            try {
                iArr6[MerlinBooleanType.TipEnablePreArrivalExisting.ordinal()] = 18;
            } catch (NoSuchFieldError unused844) {
            }
            try {
                iArr6[MerlinBooleanType.TipEnablePreArrivalRecommendation.ordinal()] = 19;
            } catch (NoSuchFieldError unused845) {
            }
            try {
                iArr6[MerlinBooleanType.DisableOnboarding.ordinal()] = 20;
            } catch (NoSuchFieldError unused846) {
            }
            $EnumSwitchMapping$5 = iArr6;
            int[] iArr7 = new int[MerlinImageType.values().length];
            try {
                iArr7[MerlinImageType.GeniePlusAudioImage.ordinal()] = 1;
            } catch (NoSuchFieldError unused847) {
            }
            try {
                iArr7[MerlinImageType.GeniePlusExpeditedAccessImage.ordinal()] = 2;
            } catch (NoSuchFieldError unused848) {
            }
            try {
                iArr7[MerlinImageType.GeniePlusLogo.ordinal()] = 3;
            } catch (NoSuchFieldError unused849) {
            }
            try {
                iArr7[MerlinImageType.GeniePlusPhotoImage.ordinal()] = 4;
            } catch (NoSuchFieldError unused850) {
            }
            try {
                iArr7[MerlinImageType.GeniePlusPhotoLensesImage.ordinal()] = 5;
            } catch (NoSuchFieldError unused851) {
            }
            try {
                iArr7[MerlinImageType.ItineraryGenericParkHeaderGraphic.ordinal()] = 6;
            } catch (NoSuchFieldError unused852) {
            }
            try {
                iArr7[MerlinImageType.ItineraryGenericParkHeaderImage.ordinal()] = 7;
            } catch (NoSuchFieldError unused853) {
            }
            try {
                iArr7[MerlinImageType.ItineraryParkHopperBanner.ordinal()] = 8;
            } catch (NoSuchFieldError unused854) {
            }
            try {
                iArr7[MerlinImageType.ItineraryUpgradePostPurchaseBanner.ordinal()] = 9;
            } catch (NoSuchFieldError unused855) {
            }
            try {
                iArr7[MerlinImageType.ItineraryUpgradePrePurchaseBanner.ordinal()] = 10;
            } catch (NoSuchFieldError unused856) {
            }
            $EnumSwitchMapping$6 = iArr7;
            int[] iArr8 = new int[MerlinIconType.values().length];
            try {
                iArr8[MerlinIconType.CreatePartyGuestPassIcon.ordinal()] = 1;
            } catch (NoSuchFieldError unused857) {
            }
            try {
                iArr8[MerlinIconType.CreatePartyLinkTicketsIcon.ordinal()] = 2;
            } catch (NoSuchFieldError unused858) {
            }
            try {
                iArr8[MerlinIconType.CreatePartyTicketIcon.ordinal()] = 3;
            } catch (NoSuchFieldError unused859) {
            }
            try {
                iArr8[MerlinIconType.CreatePartyPassIcon.ordinal()] = 4;
            } catch (NoSuchFieldError unused860) {
            }
            try {
                iArr8[MerlinIconType.CreatePartySpecialEventIcon.ordinal()] = 5;
            } catch (NoSuchFieldError unused861) {
            }
            try {
                iArr8[MerlinIconType.CreatePartyPackageIcon.ordinal()] = 6;
            } catch (NoSuchFieldError unused862) {
            }
            try {
                iArr8[MerlinIconType.CreatePartyDasVoucherIcon.ordinal()] = 7;
            } catch (NoSuchFieldError unused863) {
            }
            try {
                iArr8[MerlinIconType.CreatePartyResortIcon.ordinal()] = 8;
            } catch (NoSuchFieldError unused864) {
            }
            try {
                iArr8[MerlinIconType.DateParkTimeSliderDisclaimerIcon.ordinal()] = 9;
            } catch (NoSuchFieldError unused865) {
            }
            try {
                iArr8[MerlinIconType.ExperiencesUnavailableExperiencesIcon.ordinal()] = 10;
            } catch (NoSuchFieldError unused866) {
            }
            try {
                iArr8[MerlinIconType.ExperiencesVqIcon.ordinal()] = 11;
            } catch (NoSuchFieldError unused867) {
            }
            try {
                iArr8[MerlinIconType.MustDoVqIcon.ordinal()] = 12;
            } catch (NoSuchFieldError unused868) {
            }
            try {
                iArr8[MerlinIconType.MustDoMobileOrder.ordinal()] = 13;
            } catch (NoSuchFieldError unused869) {
            }
            try {
                iArr8[MerlinIconType.MustDoExpeditedAccess.ordinal()] = 14;
            } catch (NoSuchFieldError unused870) {
            }
            try {
                iArr8[MerlinIconType.MustDoExpeditedAccessFlex.ordinal()] = 15;
            } catch (NoSuchFieldError unused871) {
            }
            try {
                iArr8[MerlinIconType.MustDoHeight.ordinal()] = 16;
            } catch (NoSuchFieldError unused872) {
            }
            try {
                iArr8[MerlinIconType.MustDoVirtualQueue.ordinal()] = 17;
            } catch (NoSuchFieldError unused873) {
            }
            try {
                iArr8[MerlinIconType.MustDoQuickServiceRestaurant.ordinal()] = 18;
            } catch (NoSuchFieldError unused874) {
            }
            try {
                iArr8[MerlinIconType.MustDoCasualDining.ordinal()] = 19;
            } catch (NoSuchFieldError unused875) {
            }
            try {
                iArr8[MerlinIconType.MustDoSpecialAndUniqueDining.ordinal()] = 20;
            } catch (NoSuchFieldError unused876) {
            }
            try {
                iArr8[MerlinIconType.ItineraryAlertIcon.ordinal()] = 21;
            } catch (NoSuchFieldError unused877) {
            }
            try {
                iArr8[MerlinIconType.ItineraryConflictIcon.ordinal()] = 22;
            } catch (NoSuchFieldError unused878) {
            }
            try {
                iArr8[MerlinIconType.ItineraryEditPreferencesIcon.ordinal()] = 23;
            } catch (NoSuchFieldError unused879) {
            }
            try {
                iArr8[MerlinIconType.ItineraryErrorIcon.ordinal()] = 24;
            } catch (NoSuchFieldError unused880) {
            }
            try {
                iArr8[MerlinIconType.ItineraryExpiredIcon.ordinal()] = 25;
            } catch (NoSuchFieldError unused881) {
            }
            try {
                iArr8[MerlinIconType.ItineraryNotAvailableIcon.ordinal()] = 26;
            } catch (NoSuchFieldError unused882) {
            }
            try {
                iArr8[MerlinIconType.ItineraryParkCloseIcon.ordinal()] = 27;
            } catch (NoSuchFieldError unused883) {
            }
            try {
                iArr8[MerlinIconType.ItineraryRecommendationsDisclaimerFooterIcon.ordinal()] = 28;
            } catch (NoSuchFieldError unused884) {
            }
            try {
                iArr8[MerlinIconType.ItineraryReminderPlanIcon.ordinal()] = 29;
            } catch (NoSuchFieldError unused885) {
            }
            try {
                iArr8[MerlinIconType.ItineraryRemoveCancelIcon.ordinal()] = 30;
            } catch (NoSuchFieldError unused886) {
            }
            try {
                iArr8[MerlinIconType.ItineraryRemoveConfirmIcon.ordinal()] = 31;
            } catch (NoSuchFieldError unused887) {
            }
            try {
                iArr8[MerlinIconType.ItineraryUpsellIcon.ordinal()] = 32;
            } catch (NoSuchFieldError unused888) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuCancelWalkUpIcon.ordinal()] = 33;
            } catch (NoSuchFieldError unused889) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuChangeGuestsIcon.ordinal()] = 34;
            } catch (NoSuchFieldError unused890) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuGetDirectionsIcon.ordinal()] = 35;
            } catch (NoSuchFieldError unused891) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuModifyPartyIcon.ordinal()] = 36;
            } catch (NoSuchFieldError unused892) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuRedeemIcon.ordinal()] = 37;
            } catch (NoSuchFieldError unused893) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuRemovePlanIcon.ordinal()] = 38;
            } catch (NoSuchFieldError unused894) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuRemoveReminderIcon.ordinal()] = 39;
            } catch (NoSuchFieldError unused895) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuSwapPlanIcon.ordinal()] = 40;
            } catch (NoSuchFieldError unused896) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuViewDetailsIcon.ordinal()] = 41;
            } catch (NoSuchFieldError unused897) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuViewMenuIcon.ordinal()] = 42;
            } catch (NoSuchFieldError unused898) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuViewPartyIcon.ordinal()] = 43;
            } catch (NoSuchFieldError unused899) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuViewReservationDetailsIcon.ordinal()] = 44;
            } catch (NoSuchFieldError unused900) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuViewVirtualQueuesIcon.ordinal()] = 45;
            } catch (NoSuchFieldError unused901) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuDigitalKeyIcon.ordinal()] = 46;
            } catch (NoSuchFieldError unused902) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuResortCheckInIcon.ordinal()] = 47;
            } catch (NoSuchFieldError unused903) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuMarkRecommendationCompleteIcon.ordinal()] = 48;
            } catch (NoSuchFieldError unused904) {
            }
            try {
                iArr8[MerlinIconType.ItinerarySubmenuModifyPlanIcon.ordinal()] = 49;
            } catch (NoSuchFieldError unused905) {
            }
            try {
                iArr8[MerlinIconType.ItineraryViewMapIcon.ordinal()] = 50;
            } catch (NoSuchFieldError unused906) {
            }
            try {
                iArr8[MerlinIconType.ItineraryVirtualQueueBackupIcon.ordinal()] = 51;
            } catch (NoSuchFieldError unused907) {
            }
            try {
                iArr8[MerlinIconType.JoinVirtualQueueMustDoIcon.ordinal()] = 52;
            } catch (NoSuchFieldError unused908) {
            }
            try {
                iArr8[MerlinIconType.JoinVirtualQueueQuickFlowErrorIcon.ordinal()] = 53;
            } catch (NoSuchFieldError unused909) {
            }
            try {
                iArr8[MerlinIconType.JustAMomentAllSetIcon.ordinal()] = 54;
            } catch (NoSuchFieldError unused910) {
            }
            try {
                iArr8[MerlinIconType.JustAMomentConflictIcon.ordinal()] = 55;
            } catch (NoSuchFieldError unused911) {
            }
            try {
                iArr8[MerlinIconType.GeniePlusFeaturesPeekViewItemAudioIcon.ordinal()] = 56;
            } catch (NoSuchFieldError unused912) {
            }
            try {
                iArr8[MerlinIconType.GeniePlusFeaturesPeekViewItemPhotoIcon.ordinal()] = 57;
            } catch (NoSuchFieldError unused913) {
            }
            try {
                iArr8[MerlinIconType.GeniePlusFeaturePeekViewItemPhotoLensesIcon.ordinal()] = 58;
            } catch (NoSuchFieldError unused914) {
            }
            try {
                iArr8[MerlinIconType.GetExpeditedAccessMustDoIcon.ordinal()] = 59;
            } catch (NoSuchFieldError unused915) {
            }
            try {
                iArr8[MerlinIconType.GetFlexExpeditedAccessMustDoIcon.ordinal()] = 60;
            } catch (NoSuchFieldError unused916) {
            }
            try {
                iArr8[MerlinIconType.GetGeniePlusItemIcon.ordinal()] = 61;
            } catch (NoSuchFieldError unused917) {
            }
            try {
                iArr8[MerlinIconType.SelectParkNextParkIcon.ordinal()] = 62;
            } catch (NoSuchFieldError unused918) {
            }
            try {
                iArr8[MerlinIconType.WelcomeBullet1Icon.ordinal()] = 63;
            } catch (NoSuchFieldError unused919) {
            }
            try {
                iArr8[MerlinIconType.WelcomeBullet2Icon.ordinal()] = 64;
            } catch (NoSuchFieldError unused920) {
            }
            try {
                iArr8[MerlinIconType.WelcomeBullet3Icon.ordinal()] = 65;
            } catch (NoSuchFieldError unused921) {
            }
            try {
                iArr8[MerlinIconType.WelcomeCharacterPauseIcon.ordinal()] = 66;
            } catch (NoSuchFieldError unused922) {
            }
            try {
                iArr8[MerlinIconType.WelcomeCharacterPlayIcon.ordinal()] = 67;
            } catch (NoSuchFieldError unused923) {
            }
            $EnumSwitchMapping$7 = iArr8;
        }
    }

    public RecommenderThemer(@NotNull Context context, @NotNull RecommenderRepository recommenderRepository, @NotNull PicassoUtils picassoUtils, @NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recommenderRepository, "recommenderRepository");
        Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        this.context = context;
        this.recommenderRepository = recommenderRepository;
        this.picassoUtils = picassoUtils;
        this.destinationCode = destinationCode;
        this.queueDocuments = new LinkedHashMap();
        this.DRAWABLE_MDPI = RecommenderConstants.DRAWABLE_MDPI;
        this.DRAWABLE_HDPI = RecommenderConstants.DRAWABLE_HDPI;
        this.DRAWABLE_XHDPI = RecommenderConstants.DRAWABLE_XHDPI;
        this.DRAWABLE_XXHDPI = RecommenderConstants.DRAWABLE_XXHDPI;
        this.DRAWABLE_XXXHDPI = RecommenderConstants.DRAWABLE_XXXHDPI;
    }

    public static /* synthetic */ List getAnimUrlList$default(RecommenderThemer recommenderThemer, VQAnimUrlType vQAnimUrlType, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAnimUrlList");
        }
        if ((i & 2) != 0) {
            str = "";
        }
        return recommenderThemer.getAnimUrlList(vQAnimUrlType, str);
    }

    private String getDrawableFolder() {
        double d = this.context.getResources().getDisplayMetrics().density;
        if (d < 1.5d) {
            return this.DRAWABLE_MDPI;
        }
        if (d < 2.0d) {
            return this.DRAWABLE_HDPI;
        }
        if (d < 3.0d) {
            return this.DRAWABLE_XHDPI;
        }
        if (d < 4.0d) {
            return this.DRAWABLE_XXHDPI;
        }
        return d >= 4.0d ? this.DRAWABLE_XXXHDPI : this.DRAWABLE_HDPI;
    }

    public static /* synthetic */ ProgressData getVirtualQueueProgressData$default(RecommenderThemer recommenderThemer, int i, String str, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getVirtualQueueProgressData");
        }
        if ((i2 & 2) != 0) {
            str = "";
        }
        return recommenderThemer.getVirtualQueueProgressData(i, str);
    }

    public static /* synthetic */ String getVirtualQueueString$default(RecommenderThemer recommenderThemer, VQStringType vQStringType, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getVirtualQueueString");
        }
        if ((i & 2) != 0) {
            str = "";
        }
        return recommenderThemer.getVirtualQueueString(vQStringType, str);
    }

    private boolean loadDocuments() {
        boolean z;
        GlobalsData globalsData = this.recommenderRepository.getGlobalsData(getDefaultMerlinContentId() + RecommenderConstants.GLOBALS_DOCUMENT);
        if (globalsData != null) {
            this.globalsData = globalsData;
            z = true;
        } else {
            z = false;
        }
        CreatePartyData createPartyData = this.recommenderRepository.getCreatePartyData(getDefaultMerlinContentId() + RecommenderConstants.CREATE_PARTY_DOCUMENT);
        if (createPartyData != null) {
            this.createPartyData = createPartyData;
        } else {
            z = false;
        }
        DashboardData dashboardData = this.recommenderRepository.getDashboardData(getDefaultMerlinContentId() + "dashboard");
        if (dashboardData != null) {
            this.dashboardData = dashboardData;
        } else {
            z = false;
        }
        DateAndParkData dateAndParkData = this.recommenderRepository.getDateAndParkData(getDefaultMerlinContentId() + RecommenderConstants.DATE_AND_PARK_DOCUMENT);
        if (dateAndParkData != null) {
            this.dateAndParkData = dateAndParkData;
        } else {
            z = false;
        }
        ExperiencesData experiencesData = this.recommenderRepository.getExperiencesData(getDefaultMerlinContentId() + RecommenderConstants.EXPERIENCES_DOCUMENT);
        if (experiencesData != null) {
            this.experiencesData = experiencesData;
        } else {
            z = false;
        }
        GetExpeditedAccessData getExpeditedAccessData = this.recommenderRepository.getGetExpeditedAccessData(getDefaultMerlinContentId() + RecommenderConstants.GET_EXPEDITED_ACCESS_DOCUMENT);
        if (getExpeditedAccessData != null) {
            this.getExpeditedAccessData = getExpeditedAccessData;
        } else {
            z = false;
        }
        GetFlexExpeditedAccessData getFlexExpeditedAccessData = this.recommenderRepository.getGetFlexExpeditedAccessData(getDefaultMerlinContentId() + RecommenderConstants.GET_FLEX_EXPEDITED_ACCESS_DOCUMENT);
        if (getFlexExpeditedAccessData != null) {
            this.getFlexExpeditedAccessData = getFlexExpeditedAccessData;
        } else {
            z = false;
        }
        GeniePlusData geniePlusData = this.recommenderRepository.getGeniePlusData(getDefaultMerlinContentId() + RecommenderConstants.GENIE_PLUS_DOCUMENT);
        if (geniePlusData != null) {
            this.geniePlusData = geniePlusData;
        } else {
            z = false;
        }
        InterestsData interestsData = this.recommenderRepository.getInterestsData(getDefaultMerlinContentId() + RecommenderConstants.INTERESTS_DOCUMENT);
        if (interestsData != null) {
            this.interestsData = interestsData;
        } else {
            z = false;
        }
        ItineraryData itineraryData = this.recommenderRepository.getItineraryData(getDefaultMerlinContentId() + RecommenderConstants.ITINERARY_DOCUMENT);
        if (itineraryData != null) {
            this.itineraryData = itineraryData;
        } else {
            z = false;
        }
        JoinVirtualQueueData joinVirtualQueueData = this.recommenderRepository.getJoinVirtualQueueData(getDefaultMerlinContentId() + RecommenderConstants.JOIN_VIRTUAL_QUEUE_DOCUMENT);
        if (joinVirtualQueueData != null) {
            this.joinVirtualQueueData = joinVirtualQueueData;
        } else {
            z = false;
        }
        JustAMomentData justAMomentData = this.recommenderRepository.getJustAMomentData(getDefaultMerlinContentId() + RecommenderConstants.JUST_A_MOMENT_DOCUMENT);
        if (justAMomentData != null) {
            this.justAMomentData = justAMomentData;
        } else {
            z = false;
        }
        NotSoFastData notSoFastData = this.recommenderRepository.getNotSoFastData(getDefaultMerlinContentId() + RecommenderConstants.NOT_SO_FAST_DOCUMENT);
        if (notSoFastData != null) {
            this.notSoFastData = notSoFastData;
        } else {
            z = false;
        }
        ParkTimeData parkTimeData = this.recommenderRepository.getParkTimeData(getDefaultMerlinContentId() + RecommenderConstants.PARK_TIME_DOCUMENT);
        if (parkTimeData != null) {
            this.parkTimeData = parkTimeData;
        } else {
            z = false;
        }
        PreferencesData preferencesData = this.recommenderRepository.getPreferencesData(getDefaultMerlinContentId() + RecommenderConstants.PREFERENCES_DOCUMENT);
        if (preferencesData != null) {
            this.preferencesData = preferencesData;
        } else {
            z = false;
        }
        RemovePlanData removePlanData = this.recommenderRepository.getRemovePlanData(getDefaultMerlinContentId() + RecommenderConstants.REMOVE_PLAN_DOCUMENT);
        if (removePlanData != null) {
            this.removePlanData = removePlanData;
        } else {
            z = false;
        }
        SwapExperienceData swapExperienceData = this.recommenderRepository.getSwapExperienceData(getDefaultMerlinContentId() + RecommenderConstants.SWAP_EXPERIENCE_DOCUMENT);
        if (swapExperienceData != null) {
            this.swapExperienceData = swapExperienceData;
        } else {
            z = false;
        }
        WelcomeData welcomeData = this.recommenderRepository.getWelcomeData(getDefaultMerlinContentId() + RecommenderConstants.WELCOME_DOCUMENT);
        if (welcomeData == null) {
            return false;
        }
        this.welcomeData = welcomeData;
        return z;
    }

    private boolean loadVirtualQueueDocument(String queueContentId) {
        VirtualQueueDocument virtualQueueInfo = this.recommenderRepository.getVirtualQueueInfo(queueContentId);
        if (virtualQueueInfo == null) {
            return false;
        }
        this.queueDocuments.put(queueContentId, virtualQueueInfo);
        return true;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:35:0x0086 A[PHI: r0
  0x0086: PHI (r0v13 java.util.ArrayList) = (r0v9 java.util.ArrayList), (r0v17 java.util.ArrayList) binds: [B:55:0x00e1, B:33:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    @NotNull
    public List<String> getAnimUrlList(@NotNull VQAnimUrlType type, @NotNull String contentId) throws NoWhenBranchMatchedException {
        List<String> humorAnimUrls;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        if (StringsKt.isBlank(contentId)) {
            setCurrentVirtualQueueContentToDefault();
        } else {
            setCurrentVirtualQueueContent(contentId);
        }
        VirtualQueueDocument virtualQueueDocument = this.currentQueueDocument;
        if (virtualQueueDocument != null) {
            int i = WhenMappings.$EnumSwitchMapping$1[type.ordinal()];
            if (i == 1) {
                humorAnimUrls = virtualQueueDocument.getPosition().getHumorAnimUrls();
            } else if (i != 2) {
                humorAnimUrls = null;
                if (i == 3) {
                    List<ProgressData> progress = virtualQueueDocument.getPosition().getProgress();
                    if (progress != null) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<T> it = progress.iterator();
                        while (it.hasNext()) {
                            String animUrl = ((ProgressData) it.next()).getAnimUrl();
                            if (animUrl != null) {
                                arrayList2.add(animUrl);
                            }
                        }
                        arrayList = new ArrayList();
                        for (Object obj : arrayList2) {
                            if (((String) obj).length() > 0) {
                                arrayList.add(obj);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        humorAnimUrls = arrayList;
                    }
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    List<ProgressData> progress2 = virtualQueueDocument.getPosition().getProgress();
                    if (progress2 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator<T> it2 = progress2.iterator();
                        while (it2.hasNext()) {
                            String barAnimUrl = ((ProgressData) it2.next()).getBarAnimUrl();
                            if (barAnimUrl != null) {
                                arrayList3.add(barAnimUrl);
                            }
                        }
                        arrayList = new ArrayList();
                        for (Object obj2 : arrayList3) {
                            if (((String) obj2).length() > 0) {
                                arrayList.add(obj2);
                            }
                        }
                    } else {
                        arrayList = null;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        humorAnimUrls = arrayList;
                    }
                }
            } else {
                humorAnimUrls = virtualQueueDocument.getPosition().getIdleAnimUrls();
            }
            if (humorAnimUrls == null) {
                humorAnimUrls = !StringsKt.isBlank(contentId) ? getAnimUrlList(type, "") : CollectionsKt.emptyList();
            }
            List<String> list = CollectionsKt.toList(humorAnimUrls);
            if (list != null) {
                return list;
            }
        }
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public boolean getBoolean(@NotNull MerlinBooleanType type) throws NoWhenBranchMatchedException {
        DownForMaintenanceData downForMaintenanceData;
        TipData tipData;
        TipData tipData2;
        TipData tipData3;
        TipData tipData4;
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        Boolean boolValueOf = null;
        switch (WhenMappings.$EnumSwitchMapping$5[type.ordinal()]) {
            case 1:
                DashboardData dashboardData = this.dashboardData;
                if (dashboardData != null) {
                    boolValueOf = Boolean.valueOf(dashboardData.getAllowStatusUpdates());
                }
                break;
            case 2:
                DashboardData dashboardData2 = this.dashboardData;
                if (dashboardData2 != null) {
                    boolValueOf = Boolean.valueOf(dashboardData2.getAllowTimedUpdates());
                }
                break;
            case 3:
                DashboardData dashboardData3 = this.dashboardData;
                if (dashboardData3 != null) {
                    boolValueOf = Boolean.valueOf(dashboardData3.getEnableDisplayingUpsellForStandby());
                }
                break;
            case 4:
                DashboardData dashboardData4 = this.dashboardData;
                if (dashboardData4 != null) {
                    boolValueOf = Boolean.valueOf(dashboardData4.getEnableDisplayingUpsellForVirtualQueue());
                }
                break;
            case 5:
                ItineraryData itineraryData = this.itineraryData;
                if (itineraryData != null) {
                    boolValueOf = Boolean.valueOf(itineraryData.getEnableDisplayingUpsell());
                }
                break;
            case 6:
                GetFlexExpeditedAccessData getFlexExpeditedAccessData = this.getFlexExpeditedAccessData;
                if (getFlexExpeditedAccessData != null) {
                    boolValueOf = Boolean.valueOf(getFlexExpeditedAccessData.getPassCompletionDeepLinkOnUpsell());
                }
                break;
            case 7:
                GeniePlusData geniePlusData = this.geniePlusData;
                if (geniePlusData != null) {
                    boolValueOf = Boolean.valueOf(geniePlusData.getEnableTicketModFlow());
                }
                break;
            case 8:
                GeniePlusData geniePlusData2 = this.geniePlusData;
                if (geniePlusData2 != null) {
                    boolValueOf = Boolean.valueOf(geniePlusData2.getShouldShowPricing());
                }
                break;
            case RecommenderConstants.RECOMMENDER_LEVEL /* 9 */:
                ItineraryData itineraryData2 = this.itineraryData;
                if (itineraryData2 != null) {
                    boolValueOf = Boolean.valueOf(itineraryData2.getEnableDisplayingUpsellForStandby());
                }
                break;
            case 10:
                ItineraryData itineraryData3 = this.itineraryData;
                if (itineraryData3 != null) {
                    boolValueOf = Boolean.valueOf(itineraryData3.getEnableDisplayingUpsellForVirtualQueue());
                }
                break;
            case PriorityOrderConstantsGenieCards.EXISTING_PLAN_VQ_ALL_DAY_BOARDING_ORDER_LEVEL /* 11 */:
                GlobalsData globalsData = this.globalsData;
                if (globalsData != null) {
                    boolValueOf = Boolean.valueOf(globalsData.getEnableJoinVirtualQueue());
                }
                break;
            case 12:
                GlobalsData globalsData2 = this.globalsData;
                if (globalsData2 != null) {
                    boolValueOf = Boolean.valueOf(globalsData2.getEnableGetExpeditedAccess());
                }
                break;
            case 13:
                GlobalsData globalsData3 = this.globalsData;
                if (globalsData3 != null && (downForMaintenanceData = globalsData3.getDownForMaintenanceData()) != null) {
                    boolValueOf = Boolean.valueOf(downForMaintenanceData.getIsDownForMaintenance());
                }
                break;
            case 14:
                JoinVirtualQueueData joinVirtualQueueData = this.joinVirtualQueueData;
                if (joinVirtualQueueData != null) {
                    boolValueOf = Boolean.valueOf(joinVirtualQueueData.getUseQuickFlow());
                }
                break;
            case 15:
                WelcomeData welcomeData = this.welcomeData;
                if (welcomeData != null) {
                    boolValueOf = Boolean.valueOf(welcomeData.getCharacterEnableSpecial());
                }
                break;
            case 16:
                ItineraryData itineraryData4 = this.itineraryData;
                if (itineraryData4 != null && (tipData = itineraryData4.getTipData()) != null) {
                    boolValueOf = Boolean.valueOf(tipData.getEnableDayOfExisting());
                }
                break;
            case 17:
                ItineraryData itineraryData5 = this.itineraryData;
                if (itineraryData5 != null && (tipData2 = itineraryData5.getTipData()) != null) {
                    boolValueOf = Boolean.valueOf(tipData2.getEnableDayOfRecommendation());
                }
                break;
            case 18:
                ItineraryData itineraryData6 = this.itineraryData;
                if (itineraryData6 != null && (tipData3 = itineraryData6.getTipData()) != null) {
                    boolValueOf = Boolean.valueOf(tipData3.getEnablePreArrivalExisting());
                }
                break;
            case 19:
                ItineraryData itineraryData7 = this.itineraryData;
                if (itineraryData7 != null && (tipData4 = itineraryData7.getTipData()) != null) {
                    boolValueOf = Boolean.valueOf(tipData4.getEnablePreArrivalRecommendation());
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_ONBOARD_PREARRIVAL /* 20 */:
                GlobalsData globalsData4 = this.globalsData;
                if (globalsData4 != null) {
                    boolValueOf = Boolean.valueOf(globalsData4.getDisableOnboarding());
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Nullable
    public CompletedRecommendationAlertData getCompletedRecommendationAlertData() {
        ItineraryData itineraryData = this.itineraryData;
        if (itineraryData != null) {
            return itineraryData.getCompletedRecommendationAlertData();
        }
        return null;
    }

    @Nullable
    public String getCompletedRecommendationEnabledEntityTypes() {
        ItineraryData itineraryData = this.itineraryData;
        if (itineraryData != null) {
            return itineraryData.getCompletedRecommendationEnabledEntityTypes();
        }
        return null;
    }

    @Nullable
    public ConflictData getConflict(@NotNull ConflictType conflictType) {
        List<ConflictData> conflicts;
        Intrinsics.checkNotNullParameter(conflictType, "conflictType");
        NotSoFastData notSoFastData = this.notSoFastData;
        Object obj = null;
        if (notSoFastData == null || (conflicts = notSoFastData.getConflicts()) == null) {
            return null;
        }
        for (Object obj2 : conflicts) {
            if (((ConflictData) obj2).getType() == ModulesEnumsMapperKt.mapConflictTypeEnumServicesToCMS(conflictType)) {
                obj = obj2;
                break;
            }
        }
        return (ConflictData) obj;
    }

    @NotNull
    public g<DashboardData> getDashboardDocumentResult() {
        return this.recommenderRepository.getDashboardDocumentResult(getDefaultMerlinContentId() + "dashboard");
    }

    @NotNull
    public List<DashboardModuleData> getDashboardModulesData() {
        List<DashboardModuleData> modules;
        DashboardData dashboardData = this.dashboardData;
        return (dashboardData == null || (modules = dashboardData.getModules()) == null) ? CollectionsKt.emptyList() : modules;
    }

    @NotNull
    public List<BannerCopy> getDashboardModulesV2Data() {
        Object next;
        List<BannerCopy> sectionsV2;
        Iterator<T> it = getDashboardModulesData().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((DashboardModuleData) next).getConfigurations().getModuleId(), "com.disney.dashboard.module.genieoffer"));
        DashboardModuleData dashboardModuleData = (DashboardModuleData) next;
        return (dashboardModuleData == null || (sectionsV2 = dashboardModuleData.getSectionsV2()) == null) ? CollectionsKt.emptyList() : sectionsV2;
    }

    @Nullable
    public DashboardTypeData getDashboardType(@NotNull String id) {
        List<DashboardTypeData> dashboardTypes;
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        DashboardData dashboardData = this.dashboardData;
        Object obj = null;
        if (dashboardData == null || (dashboardTypes = dashboardData.getDashboardTypes()) == null) {
            return null;
        }
        for (Object obj2 : dashboardTypes) {
            if (Intrinsics.areEqual(((DashboardTypeData) obj2).getId(), id)) {
                obj = obj2;
                break;
            }
        }
        return (DashboardTypeData) obj;
    }

    @Nullable
    public DatePickerErrorData getDatePickerErrorData() {
        ItineraryData itineraryData = this.itineraryData;
        if (itineraryData != null) {
            return itineraryData.getDatePickerErrorData();
        }
        return null;
    }

    @NotNull
    public String getDefaultMerlinContentId() {
        return this.destinationCode == DestinationCode.DLR ? RecommenderConstants.INSTANCE.getDEFAULT_MERLIN_CONTENT_ID_DLR() : RecommenderConstants.INSTANCE.getDEFAULT_MERLIN_CONTENT_ID_WDW();
    }

    @Nullable
    public ItineraryDefaultParkHoursData getDefaultParkHours(@NotNull String parkId) {
        Map<String, ItineraryDefaultParkHoursData> defaultCustomParkHours;
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        ItineraryData itineraryData = this.itineraryData;
        if (itineraryData == null || (defaultCustomParkHours = itineraryData.getDefaultCustomParkHours()) == null) {
            return null;
        }
        return defaultCustomParkHours.get(parkId);
    }

    @NotNull
    public String getDefaultVirtualQueueContentId() {
        return getString(MerlinStringType.ItineraryVirtualQueueDefaultQueueContentId);
    }

    @NotNull
    public DestinationCode getDestinationCode() {
        return this.destinationCode;
    }

    @Nullable
    public List<DisplayableFacetData> getDisplayableFacets() {
        ExperiencesData experiencesData = this.experiencesData;
        if (experiencesData != null) {
            return experiencesData.getDisplayableFacets();
        }
        return null;
    }

    @Nullable
    public List<ExperienceCategoryData> getExperienceCategories() {
        ExperiencesData experiencesData = this.experiencesData;
        if (experiencesData != null) {
            return experiencesData.getCategoriesV2();
        }
        return null;
    }

    @Nullable
    public Spanned getExperienceDataPeptasiaForKey(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ExperiencesData experiencesData = this.experiencesData;
        if (experiencesData == null) {
            return null;
        }
        for (KProperty1 kProperty1 : KClasses.getMemberProperties(Reflection.getOrCreateKotlinClass(ExperiencesData.class))) {
            if (Intrinsics.areEqual(kProperty1.getName(), key)) {
                Object obj = kProperty1.get(experiencesData);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                return getSpannedTextForHtmlChar((String) obj);
            }
        }
        return null;
    }

    @Nullable
    public String getExperienceDataStringForKey(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        ExperiencesData experiencesData = this.experiencesData;
        if (experiencesData == null) {
            return null;
        }
        for (KProperty1 kProperty1 : KClasses.getMemberProperties(Reflection.getOrCreateKotlinClass(ExperiencesData.class))) {
            if (Intrinsics.areEqual(kProperty1.getName(), key)) {
                Object obj = kProperty1.get(experiencesData);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                return (String) obj;
            }
        }
        return null;
    }

    @Nullable
    public Map<String, MediaFileData> getFacetImage(@NotNull String id) {
        Map<String, Map<String, MediaFileData>> facetMapping;
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        InterestsData interestsData = this.interestsData;
        if (interestsData == null || (facetMapping = interestsData.getFacetMapping()) == null || !facetMapping.containsKey(id)) {
            return null;
        }
        InterestsData interestsData2 = this.interestsData;
        Intrinsics.checkNotNull(interestsData2);
        return interestsData2.getFacetMapping().get(id);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public float getFloat(@NotNull MerlinFloatType type) throws NoWhenBranchMatchedException {
        VirtualQueuePlanData virtualQueuePlanData;
        MobileOrderPlanData mobileOrderPlanData;
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        int i = WhenMappings.$EnumSwitchMapping$4[type.ordinal()];
        Float fValueOf = null;
        if (i == 1) {
            ItineraryData itineraryData = this.itineraryData;
            if (itineraryData != null && (virtualQueuePlanData = itineraryData.getVirtualQueuePlanData()) != null) {
                fValueOf = Float.valueOf(virtualQueuePlanData.getLottieAspectRatio());
            }
        } else if (i == 2) {
            ItineraryData itineraryData2 = this.itineraryData;
            if (itineraryData2 != null && (mobileOrderPlanData = itineraryData2.getMobileOrderPlanData()) != null) {
                fValueOf = Float.valueOf(mobileOrderPlanData.getStatusImageAspectRatio());
            }
        } else if (i == 3) {
            WelcomeData welcomeData = this.welcomeData;
            if (welcomeData != null) {
                fValueOf = Float.valueOf(welcomeData.getCharacterSpecialDelay());
            }
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            WelcomeData welcomeData2 = this.welcomeData;
            if (welcomeData2 != null) {
                fValueOf = Float.valueOf(welcomeData2.getCharacterSpecialThreshold());
            }
        }
        return fValueOf != null ? fValueOf.floatValue() : AnimUtils.SCALE_DOWN;
    }

    @Nullable
    public String getForecastedWaitMapping(@NotNull String id) {
        Map<String, String> forecastedWaitMapping;
        Intrinsics.checkNotNullParameter(id, RecommenderConstants.ID);
        ItineraryData itineraryData = this.itineraryData;
        if (itineraryData == null || (forecastedWaitMapping = itineraryData.getForecastedWaitMapping()) == null) {
            return null;
        }
        return forecastedWaitMapping.get(id);
    }

    @Nullable
    public ItineraryBannerData getGeniePlusBannerStateData(@Nullable String type) {
        List<ItineraryBannerData> banners;
        ItineraryData itineraryData = this.itineraryData;
        Object obj = null;
        if (itineraryData == null || (banners = itineraryData.getBanners()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : banners) {
            if (Intrinsics.areEqual(((ItineraryBannerData) obj2).getGroup(), "GeniePlus")) {
                arrayList.add(obj2);
            }
        }
        for (Object obj3 : arrayList) {
            if (Intrinsics.areEqual(((ItineraryBannerData) obj3).getState(), type)) {
                obj = obj3;
                break;
            }
        }
        return (ItineraryBannerData) obj;
    }

    @NotNull
    public List<GeniePlusFeaturePeekViewData> getGeniePlusFeaturesPeekViewData() {
        List<GeniePlusFeaturePeekViewData> serviceFeatures;
        GeniePlusData geniePlusData = this.geniePlusData;
        return (geniePlusData == null || (serviceFeatures = geniePlusData.getServiceFeatures()) == null) ? CollectionsKt.emptyList() : serviceFeatures;
    }

    @Nullable
    public List<GeniePlusUpsellBulletData> getGeniePlusUpsellBullets() {
        GeniePlusData geniePlusData = this.geniePlusData;
        if (geniePlusData != null) {
            return geniePlusData.getUpsellContentBullets();
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public Map<String, MediaFileData> getImage(@NotNull MerlinImageType type) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        Map<String, MediaFileData> audioImage = null;
        switch (WhenMappings.$EnumSwitchMapping$6[type.ordinal()]) {
            case 1:
                GeniePlusData geniePlusData = this.geniePlusData;
                if (geniePlusData != null) {
                    audioImage = geniePlusData.getAudioImage();
                }
                break;
            case 2:
                GeniePlusData geniePlusData2 = this.geniePlusData;
                if (geniePlusData2 != null) {
                    audioImage = geniePlusData2.getExpeditedAccessImage();
                }
                break;
            case 3:
                GeniePlusData geniePlusData3 = this.geniePlusData;
                if (geniePlusData3 != null) {
                    audioImage = geniePlusData3.getLogo();
                }
                break;
            case 4:
                GeniePlusData geniePlusData4 = this.geniePlusData;
                if (geniePlusData4 != null) {
                    audioImage = geniePlusData4.getPhotoImage();
                }
                break;
            case 5:
                GeniePlusData geniePlusData5 = this.geniePlusData;
                if (geniePlusData5 != null) {
                    audioImage = geniePlusData5.getPhotoLensesImage();
                }
                break;
            case 6:
                ItineraryData itineraryData = this.itineraryData;
                if (itineraryData != null) {
                    audioImage = itineraryData.getGenericParkHeaderGraphic();
                }
                break;
            case 7:
                ItineraryData itineraryData2 = this.itineraryData;
                if (itineraryData2 != null) {
                    audioImage = itineraryData2.getGenericParkHeaderImage();
                }
                break;
            case 8:
                ItineraryData itineraryData3 = this.itineraryData;
                if (itineraryData3 != null) {
                    audioImage = itineraryData3.getParkHopperBanner();
                }
                break;
            case RecommenderConstants.RECOMMENDER_LEVEL /* 9 */:
                ItineraryData itineraryData4 = this.itineraryData;
                if (itineraryData4 != null) {
                    audioImage = itineraryData4.getUpgradePostPurchaseBanner();
                }
                break;
            case 10:
                ItineraryData itineraryData5 = this.itineraryData;
                if (itineraryData5 != null) {
                    audioImage = itineraryData5.getUpgradePrePurchaseBanner();
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return audioImage == null ? MapsKt.emptyMap() : audioImage;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public String getImageUrl(@NotNull String file) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (StringsKt.startsWith$default(file, HTTP_PREFIX, false, 2, (Object) null) || StringsKt.startsWith$default(file, HTTPS_PREFIX, false, 2, (Object) null)) {
            return StringsKt.contains$default(file, "[drawableFolder]", false, 2, (Object) null) ? StringsKt.replace$default(file, "[drawableFolder]", getDrawableFolder(), false, 4, (Object) null) : file;
        }
        return getString(MerlinStringType.CommonBaseAssetUrl) + getString(MerlinStringType.CommonBaseAssetImageFolder) + getDrawableFolder() + RecommenderConstants.SLASH + file;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public int getInt(@NotNull MerlinIntType type) throws NoWhenBranchMatchedException {
        DinePlanData dinePlanData;
        DinePlanData dinePlanData2;
        StandbyPlanData standbyPlanData;
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        Integer numValueOf = null;
        switch (WhenMappings.$EnumSwitchMapping$3[type.ordinal()]) {
            case 1:
                GlobalsData globalsData = this.globalsData;
                if (globalsData != null) {
                    numValueOf = Integer.valueOf(globalsData.getProgressActiveStarIdleStart());
                }
                break;
            case 2:
                GlobalsData globalsData2 = this.globalsData;
                if (globalsData2 != null) {
                    numValueOf = Integer.valueOf(globalsData2.getProgressActiveStarIdleEnd());
                }
                break;
            case 3:
                GlobalsData globalsData3 = this.globalsData;
                if (globalsData3 != null) {
                    numValueOf = Integer.valueOf(globalsData3.getProgressStarIdleStart());
                }
                break;
            case 4:
                GlobalsData globalsData4 = this.globalsData;
                if (globalsData4 != null) {
                    numValueOf = Integer.valueOf(globalsData4.getProgressStarIdleEnd());
                }
                break;
            case 5:
                GlobalsData globalsData5 = this.globalsData;
                if (globalsData5 != null) {
                    numValueOf = Integer.valueOf(globalsData5.getProgressActivateStarStart());
                }
                break;
            case 6:
                GlobalsData globalsData6 = this.globalsData;
                if (globalsData6 != null) {
                    numValueOf = Integer.valueOf(globalsData6.getProgressExtinguishStar());
                }
                break;
            case 7:
                GlobalsData globalsData7 = this.globalsData;
                if (globalsData7 != null) {
                    numValueOf = Integer.valueOf(globalsData7.getProgressMoveForward());
                }
                break;
            case 8:
                CreatePartyData createPartyData = this.createPartyData;
                if (createPartyData != null) {
                    numValueOf = Integer.valueOf(createPartyData.getPartySizeLimit());
                }
                break;
            case RecommenderConstants.RECOMMENDER_LEVEL /* 9 */:
                ItineraryData itineraryData = this.itineraryData;
                if (itineraryData != null && (dinePlanData = itineraryData.getDinePlanData()) != null) {
                    numValueOf = Integer.valueOf(dinePlanData.getCheckInEarlyBufferMinutes());
                }
                break;
            case 10:
                ItineraryData itineraryData2 = this.itineraryData;
                if (itineraryData2 != null && (dinePlanData2 = itineraryData2.getDinePlanData()) != null) {
                    numValueOf = Integer.valueOf(dinePlanData2.getCheckInLateBufferMinutes());
                }
                break;
            case PriorityOrderConstantsGenieCards.EXISTING_PLAN_VQ_ALL_DAY_BOARDING_ORDER_LEVEL /* 11 */:
                DashboardData dashboardData = this.dashboardData;
                if (dashboardData != null) {
                    numValueOf = Integer.valueOf(dashboardData.getCacheTimeSeconds());
                }
                break;
            case 12:
                DashboardData dashboardData2 = this.dashboardData;
                if (dashboardData2 != null) {
                    numValueOf = Integer.valueOf(dashboardData2.getMaxPlanCount());
                }
                break;
            case 13:
                DashboardData dashboardData3 = this.dashboardData;
                if (dashboardData3 != null) {
                    numValueOf = Integer.valueOf(dashboardData3.getStatusUpdateMinutes());
                }
                break;
            case 14:
                DashboardData dashboardData4 = this.dashboardData;
                if (dashboardData4 != null) {
                    numValueOf = Integer.valueOf(dashboardData4.getTimeDriftMinutes());
                }
                break;
            case 15:
                GetExpeditedAccessData getExpeditedAccessData = this.getExpeditedAccessData;
                if (getExpeditedAccessData != null) {
                    numValueOf = Integer.valueOf(getExpeditedAccessData.getNoEAsDelayMilliseconds());
                }
                break;
            case 16:
                GetFlexExpeditedAccessData getFlexExpeditedAccessData = this.getFlexExpeditedAccessData;
                if (getFlexExpeditedAccessData != null) {
                    numValueOf = Integer.valueOf(getFlexExpeditedAccessData.getNoEAsDelayMilliseconds());
                }
                break;
            case 17:
                ExperiencesData experiencesData = this.experiencesData;
                if (experiencesData != null) {
                    numValueOf = Integer.valueOf(experiencesData.getAccessibilitySkipDurationMilliseconds());
                }
                break;
            case 18:
                ItineraryData itineraryData3 = this.itineraryData;
                if (itineraryData3 != null) {
                    numValueOf = Integer.valueOf(itineraryData3.getCacheTimeSeconds());
                }
                break;
            case 19:
                ItineraryData itineraryData4 = this.itineraryData;
                if (itineraryData4 != null) {
                    numValueOf = Integer.valueOf(itineraryData4.getMustDosCollapsedListMaxItems());
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_ONBOARD_PREARRIVAL /* 20 */:
                ItineraryData itineraryData5 = this.itineraryData;
                if (itineraryData5 != null) {
                    numValueOf = Integer.valueOf(itineraryData5.getMaxRecommendationsNumber());
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_ONBOARD_CHANGED_PARK_PASS /* 21 */:
                ItineraryData itineraryData6 = this.itineraryData;
                if (itineraryData6 != null) {
                    numValueOf = Integer.valueOf(itineraryData6.getDefaultSelectionLimit());
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_ONBOARD_DAY_OF /* 22 */:
                InterestsData interestsData = this.interestsData;
                if (interestsData != null) {
                    numValueOf = Integer.valueOf(interestsData.getSelectionLimit());
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_JOIN_VQ_ALL /* 23 */:
                ParkTimeData parkTimeData = this.parkTimeData;
                if (parkTimeData != null) {
                    numValueOf = Integer.valueOf(parkTimeData.getMinimumHourThreshold());
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_JOIN_VQ_INDIVIDUAL_EA /* 24 */:
                ParkTimeData parkTimeData2 = this.parkTimeData;
                if (parkTimeData2 != null) {
                    numValueOf = Integer.valueOf(parkTimeData2.getTimeIncrementMinutes());
                }
                break;
            case 25:
                ItineraryData itineraryData7 = this.itineraryData;
                if (itineraryData7 != null) {
                    numValueOf = Integer.valueOf(itineraryData7.getRedemptionEarlyGracePeriod());
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_JOIN_VQ_INDIVIDUAL_EA_GENIE_PLUS /* 26 */:
                ItineraryData itineraryData8 = this.itineraryData;
                if (itineraryData8 != null) {
                    numValueOf = Integer.valueOf(itineraryData8.getRedemptionLateGracePeriod());
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_INDIVIDUAL_EA_GENIE_PLUS /* 27 */:
                ItineraryData itineraryData9 = this.itineraryData;
                if (itineraryData9 != null && (standbyPlanData = itineraryData9.getStandbyPlanData()) != null) {
                    numValueOf = Integer.valueOf(standbyPlanData.getCurrentWaitBufferMinutes());
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_NEXT_GENIE_PLUS /* 28 */:
                JoinVirtualQueueData joinVirtualQueueData = this.joinVirtualQueueData;
                if (joinVirtualQueueData != null) {
                    numValueOf = Integer.valueOf(joinVirtualQueueData.getNoQueuesDelayMilliseconds());
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_BOOK_DINE_EEC /* 29 */:
                WelcomeData welcomeData = this.welcomeData;
                if (welcomeData != null) {
                    numValueOf = Integer.valueOf(welcomeData.getCharacterIntroStartFrame());
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_JOIN_VQ_RESORT /* 30 */:
                WelcomeData welcomeData2 = this.welcomeData;
                if (welcomeData2 != null) {
                    numValueOf = Integer.valueOf(welcomeData2.getCharacterIntroEndFrame());
                }
                break;
            case 31:
                WelcomeData welcomeData3 = this.welcomeData;
                if (welcomeData3 != null) {
                    numValueOf = Integer.valueOf(welcomeData3.getCharacterIdleStartFrame());
                }
                break;
            case 32:
                WelcomeData welcomeData4 = this.welcomeData;
                if (welcomeData4 != null) {
                    numValueOf = Integer.valueOf(welcomeData4.getCharacterIdleEndFrame());
                }
                break;
            case 33:
                WelcomeData welcomeData5 = this.welcomeData;
                if (welcomeData5 != null) {
                    numValueOf = Integer.valueOf(welcomeData5.getCharacterSpecialStartFrame());
                }
                break;
            case 34:
                WelcomeData welcomeData6 = this.welcomeData;
                if (welcomeData6 != null) {
                    numValueOf = Integer.valueOf(welcomeData6.getCharacterSpecialEndFrame());
                }
                break;
            case PriorityOrderConstantsGenieCards.NON_STANDARD_GNI_SINGLE_EXP_ORDER_LEVEL /* 35 */:
                WelcomeData welcomeData7 = this.welcomeData;
                if (welcomeData7 != null) {
                    numValueOf = Integer.valueOf(welcomeData7.getCharacterOutroStartFrame());
                }
                break;
            case 36:
                WelcomeData welcomeData8 = this.welcomeData;
                if (welcomeData8 != null) {
                    numValueOf = Integer.valueOf(welcomeData8.getCharacterOutroEndFrame());
                }
                break;
            case 37:
                WelcomeData welcomeData9 = this.welcomeData;
                if (welcomeData9 != null) {
                    numValueOf = Integer.valueOf(welcomeData9.getMaxDaysSinceWelcomeSeen());
                }
                break;
            case 38:
                JoinVirtualQueueData joinVirtualQueueData2 = this.joinVirtualQueueData;
                if (joinVirtualQueueData2 != null) {
                    numValueOf = Integer.valueOf(joinVirtualQueueData2.getLoadVQMaxFailureCount());
                }
                break;
            case 39:
                GeniePlusData geniePlusData = this.geniePlusData;
                if (geniePlusData != null) {
                    numValueOf = Integer.valueOf(geniePlusData.getPackagePrice());
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Nullable
    public List<InterestCategoryData> getInterestCategories() {
        InterestsData interestsData = this.interestsData;
        if (interestsData != null) {
            return interestsData.getCategories();
        }
        return null;
    }

    @Nullable
    public List<ItineraryBannerData> getItineraryBanner() {
        List<ItineraryBannerData> banners;
        ItineraryData itineraryData = this.itineraryData;
        if (itineraryData == null || (banners = itineraryData.getBanners()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : banners) {
            if (!((ItineraryBannerData) obj).getHide()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Nullable
    public ItineraryConflictTypeData getItineraryConflictType(@NotNull String type) {
        List<ItineraryConflictTypeData> conflictTypes;
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        ItineraryData itineraryData = this.itineraryData;
        Object obj = null;
        if (itineraryData == null || (conflictTypes = itineraryData.getConflictTypes()) == null) {
            return null;
        }
        for (Object obj2 : conflictTypes) {
            if (Intrinsics.areEqual(((ItineraryConflictTypeData) obj2).getConflictType(), type)) {
                obj = obj2;
                break;
            }
        }
        return (ItineraryConflictTypeData) obj;
    }

    @NotNull
    public g<ItineraryData> getItineraryDocumentResult() {
        return this.recommenderRepository.getItineraryDocumentResult(getDefaultMerlinContentId() + RecommenderConstants.ITINERARY_DOCUMENT);
    }

    @Nullable
    public ItineraryIndicatorData getItineraryIndicator(@NotNull RecommenderIndicatorType type) {
        List<ItineraryIndicatorData> indicators;
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        ItineraryData itineraryData = this.itineraryData;
        Object obj = null;
        if (itineraryData == null || (indicators = itineraryData.getIndicators()) == null) {
            return null;
        }
        for (Object obj2 : indicators) {
            if (Intrinsics.areEqual(((ItineraryIndicatorData) obj2).getIndicatorType(), type.getValue())) {
                obj = obj2;
                break;
            }
        }
        return (ItineraryIndicatorData) obj;
    }

    @Nullable
    public ItineraryIndicatorData getItineraryIndicatorByKey(@NotNull String type) {
        List<ItineraryIndicatorData> indicators;
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        ItineraryData itineraryData = this.itineraryData;
        Object obj = null;
        if (itineraryData == null || (indicators = itineraryData.getIndicators()) == null) {
            return null;
        }
        for (Object obj2 : indicators) {
            if (Intrinsics.areEqual(((ItineraryIndicatorData) obj2).getIndicatorType(), type)) {
                obj = obj2;
                break;
            }
        }
        return (ItineraryIndicatorData) obj;
    }

    @Nullable
    public ItineraryParkHeaderData getItineraryParkHeader(@NotNull String facilityId) {
        List<ItineraryParkHeaderData> parkHeader;
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        ItineraryData itineraryData = this.itineraryData;
        Object obj = null;
        if (itineraryData == null || (parkHeader = itineraryData.getParkHeader()) == null) {
            return null;
        }
        for (Object obj2 : parkHeader) {
            if (Intrinsics.areEqual(((ItineraryParkHeaderData) obj2).getFacilityId(), facilityId)) {
                obj = obj2;
                break;
            }
        }
        return (ItineraryParkHeaderData) obj;
    }

    @Nullable
    public ItineraryParkHeaderData getItineraryParkHeaderFromCmeParkPassId(@NotNull String cmeParkPassId) {
        List<ItineraryParkHeaderData> parkHeader;
        Intrinsics.checkNotNullParameter(cmeParkPassId, "cmeParkPassId");
        ItineraryData itineraryData = this.itineraryData;
        Object obj = null;
        if (itineraryData == null || (parkHeader = itineraryData.getParkHeader()) == null) {
            return null;
        }
        for (Object obj2 : parkHeader) {
            if (Intrinsics.areEqual(((ItineraryParkHeaderData) obj2).getCmeParkPassId(), cmeParkPassId)) {
                obj = obj2;
                break;
            }
        }
        return (ItineraryParkHeaderData) obj;
    }

    @Nullable
    public ItineraryParkHeaderData getItineraryParkHeaderFromParkPassId(@NotNull String parkPassId) {
        List<ItineraryParkHeaderData> parkHeader;
        Intrinsics.checkNotNullParameter(parkPassId, "parkPassId");
        ItineraryData itineraryData = this.itineraryData;
        Object obj = null;
        if (itineraryData == null || (parkHeader = itineraryData.getParkHeader()) == null) {
            return null;
        }
        for (Object obj2 : parkHeader) {
            if (Intrinsics.areEqual(((ItineraryParkHeaderData) obj2).getFacilityId(), parkPassId)) {
                obj = obj2;
                break;
            }
        }
        return (ItineraryParkHeaderData) obj;
    }

    @Nullable
    public ItineraryPlanTypeData getItineraryPlanType(@NotNull String type) {
        List<ItineraryPlanTypeData> planType;
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        ItineraryData itineraryData = this.itineraryData;
        Object obj = null;
        if (itineraryData == null || (planType = itineraryData.getPlanType()) == null) {
            return null;
        }
        for (Object obj2 : planType) {
            if (Intrinsics.areEqual(((ItineraryPlanTypeData) obj2).getType(), type)) {
                obj = obj2;
                break;
            }
        }
        return (ItineraryPlanTypeData) obj;
    }

    @Nullable
    public WhyThisData getItineraryWhyThis(@NotNull V3WhyThis type) {
        List<WhyThisData> whyThis;
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        ItineraryData itineraryData = this.itineraryData;
        Object obj = null;
        if (itineraryData == null || (whyThis = itineraryData.getWhyThis()) == null) {
            return null;
        }
        for (Object obj2 : whyThis) {
            if (Intrinsics.areEqual(((WhyThisData) obj2).getReasonType(), type.getValue())) {
                obj = obj2;
                break;
            }
        }
        return (WhyThisData) obj;
    }

    @Nullable
    public ConflictData getJAMConflict(@NotNull ConflictType conflictType) {
        List<ConflictData> conflicts;
        Intrinsics.checkNotNullParameter(conflictType, "conflictType");
        JustAMomentData justAMomentData = this.justAMomentData;
        Object obj = null;
        if (justAMomentData == null || (conflicts = justAMomentData.getConflicts()) == null) {
            return null;
        }
        for (Object obj2 : conflicts) {
            if (((ConflictData) obj2).getType() == ModulesEnumsMapperKt.mapConflictTypeEnumServicesToCMS(conflictType)) {
                obj = obj2;
                break;
            }
        }
        return (ConflictData) obj;
    }

    @Nullable
    public List<ConflictData> getJAMConflicts() {
        JustAMomentData justAMomentData = this.justAMomentData;
        if (justAMomentData != null) {
            return justAMomentData.getConflicts();
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public String getLottieUrl(@NotNull String file) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(file, "file");
        if (StringsKt.startsWith$default(file, HTTP_PREFIX, false, 2, (Object) null) || StringsKt.startsWith$default(file, HTTPS_PREFIX, false, 2, (Object) null)) {
            return file;
        }
        return getString(MerlinStringType.CommonBaseAssetUrl) + getString(MerlinStringType.CommonBaseAssetLottieFolder) + RecommenderConstants.SLASH + file;
    }

    @Nullable
    public RecommenderMaxRACardDisplayImpressionsConfig getMaxRACardDisplayImpressionsData() {
        DashboardData dashboardData = this.dashboardData;
        if (dashboardData != null) {
            return dashboardData.getMaxRACardDisplayImpressionsTypes();
        }
        return null;
    }

    @Nullable
    public List<MustDosGroupTypeData> getMustDosGroupTypes() {
        ItineraryData itineraryData = this.itineraryData;
        if (itineraryData != null) {
            return itineraryData.getMustDoGroupTypes();
        }
        return null;
    }

    @Nullable
    public List<ParkHeaderData> getParkHeaders() {
        ParkTimeData parkTimeData = this.parkTimeData;
        if (parkTimeData != null) {
            return parkTimeData.getParkHeaders();
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public Spanned getPeptasiaIcon(@NotNull MerlinIconType type) throws NoWhenBranchMatchedException {
        ItinerarySubmenuData submenuData;
        ItinerarySubmenuData submenuData2;
        ItinerarySubmenuData submenuData3;
        ItinerarySubmenuData submenuData4;
        ItinerarySubmenuData submenuData5;
        ItinerarySubmenuData submenuData6;
        ItinerarySubmenuData submenuData7;
        ItinerarySubmenuData submenuData8;
        ItinerarySubmenuData submenuData9;
        ItinerarySubmenuData submenuData10;
        ItinerarySubmenuData submenuData11;
        ItinerarySubmenuData submenuData12;
        ItinerarySubmenuData submenuData13;
        ItinerarySubmenuData submenuData14;
        ItinerarySubmenuData submenuData15;
        ItinerarySubmenuData submenuData16;
        ItinerarySubmenuData submenuData17;
        VirtualQueuePlanData virtualQueuePlanData;
        GeniePlusFeaturesData features;
        GeniePlusFeaturesData features2;
        GeniePlusFeaturesData features3;
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        String guestPassIcon = null;
        switch (WhenMappings.$EnumSwitchMapping$7[type.ordinal()]) {
            case 1:
                CreatePartyData createPartyData = this.createPartyData;
                if (createPartyData != null) {
                    guestPassIcon = createPartyData.getGuestPassIcon();
                }
                break;
            case 2:
                CreatePartyData createPartyData2 = this.createPartyData;
                if (createPartyData2 != null) {
                    guestPassIcon = createPartyData2.getLinkTicketsIcon();
                }
                break;
            case 3:
                CreatePartyData createPartyData3 = this.createPartyData;
                if (createPartyData3 != null) {
                    guestPassIcon = createPartyData3.getTicketIcon();
                }
                break;
            case 4:
                CreatePartyData createPartyData4 = this.createPartyData;
                if (createPartyData4 != null) {
                    guestPassIcon = createPartyData4.getPassIcon();
                }
                break;
            case 5:
                CreatePartyData createPartyData5 = this.createPartyData;
                if (createPartyData5 != null) {
                    guestPassIcon = createPartyData5.getSpecialEventIcon();
                }
                break;
            case 6:
                CreatePartyData createPartyData6 = this.createPartyData;
                if (createPartyData6 != null) {
                    guestPassIcon = createPartyData6.getPackageIcon();
                }
                break;
            case 7:
                CreatePartyData createPartyData7 = this.createPartyData;
                if (createPartyData7 != null) {
                    guestPassIcon = createPartyData7.getDasVoucherIcon();
                }
                break;
            case 8:
                CreatePartyData createPartyData8 = this.createPartyData;
                if (createPartyData8 != null) {
                    guestPassIcon = createPartyData8.getResortIcon();
                }
                break;
            case RecommenderConstants.RECOMMENDER_LEVEL /* 9 */:
                DateAndParkData dateAndParkData = this.dateAndParkData;
                if (dateAndParkData != null) {
                    guestPassIcon = dateAndParkData.getSelectParkTimeSliderDisclaimerIcon();
                }
                break;
            case 10:
                ExperiencesData experiencesData = this.experiencesData;
                if (experiencesData != null) {
                    guestPassIcon = experiencesData.getUnavailableExperiencesIcon();
                }
                break;
            case PriorityOrderConstantsGenieCards.EXISTING_PLAN_VQ_ALL_DAY_BOARDING_ORDER_LEVEL /* 11 */:
                ExperiencesData experiencesData2 = this.experiencesData;
                if (experiencesData2 != null) {
                    guestPassIcon = experiencesData2.getVqIcon();
                }
                break;
            case 12:
                ExperiencesData experiencesData3 = this.experiencesData;
                if (experiencesData3 != null) {
                    guestPassIcon = experiencesData3.getVqIcon();
                }
                break;
            case 13:
                ExperiencesData experiencesData4 = this.experiencesData;
                if (experiencesData4 != null) {
                    guestPassIcon = experiencesData4.getMobileOrderIcon();
                }
                break;
            case 14:
                ExperiencesData experiencesData5 = this.experiencesData;
                if (experiencesData5 != null) {
                    guestPassIcon = experiencesData5.getEaIcon();
                }
                break;
            case 15:
                ExperiencesData experiencesData6 = this.experiencesData;
                if (experiencesData6 != null) {
                    guestPassIcon = experiencesData6.getEaFlexIcon();
                }
                break;
            case 16:
                ExperiencesData experiencesData7 = this.experiencesData;
                if (experiencesData7 != null) {
                    guestPassIcon = experiencesData7.getHeightIcon();
                }
                break;
            case 17:
                ExperiencesData experiencesData8 = this.experiencesData;
                if (experiencesData8 != null) {
                    guestPassIcon = experiencesData8.getVqIcon();
                }
                break;
            case 18:
                ExperiencesData experiencesData9 = this.experiencesData;
                if (experiencesData9 != null) {
                    guestPassIcon = experiencesData9.getQuickServiceRestaurantIcon();
                }
                break;
            case 19:
                ExperiencesData experiencesData10 = this.experiencesData;
                if (experiencesData10 != null) {
                    guestPassIcon = experiencesData10.getCasualDiningIcon();
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_ONBOARD_PREARRIVAL /* 20 */:
                ExperiencesData experiencesData11 = this.experiencesData;
                if (experiencesData11 != null) {
                    guestPassIcon = experiencesData11.getSpecialAndUniqueDiningIcon();
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_ONBOARD_CHANGED_PARK_PASS /* 21 */:
                ItineraryData itineraryData = this.itineraryData;
                if (itineraryData != null) {
                    guestPassIcon = itineraryData.getAlertIcon();
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_ONBOARD_DAY_OF /* 22 */:
                ItineraryData itineraryData2 = this.itineraryData;
                if (itineraryData2 != null) {
                    guestPassIcon = itineraryData2.getConflictIcon();
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_JOIN_VQ_ALL /* 23 */:
                ItineraryData itineraryData3 = this.itineraryData;
                if (itineraryData3 != null) {
                    guestPassIcon = itineraryData3.getEditPreferencesIcon();
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_JOIN_VQ_INDIVIDUAL_EA /* 24 */:
                ItineraryData itineraryData4 = this.itineraryData;
                if (itineraryData4 != null) {
                    guestPassIcon = itineraryData4.getErrorIcon();
                }
                break;
            case 25:
                ItineraryData itineraryData5 = this.itineraryData;
                if (itineraryData5 != null) {
                    guestPassIcon = itineraryData5.getExpiredIcon();
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_JOIN_VQ_INDIVIDUAL_EA_GENIE_PLUS /* 26 */:
                ItineraryData itineraryData6 = this.itineraryData;
                if (itineraryData6 != null) {
                    guestPassIcon = itineraryData6.getNotAvailableIcon();
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_INDIVIDUAL_EA_GENIE_PLUS /* 27 */:
                ItineraryData itineraryData7 = this.itineraryData;
                if (itineraryData7 != null) {
                    guestPassIcon = itineraryData7.getParkCloseIcon();
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_NEXT_GENIE_PLUS /* 28 */:
                ItineraryData itineraryData8 = this.itineraryData;
                if (itineraryData8 != null) {
                    guestPassIcon = itineraryData8.getDisclaimerFooterIcon();
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_BOOK_DINE_EEC /* 29 */:
                ItineraryData itineraryData9 = this.itineraryData;
                if (itineraryData9 != null) {
                    guestPassIcon = itineraryData9.getReminderPlanIcon();
                }
                break;
            case PriorityOrderConstantsGenieCards.RECOMMENDED_ACTIVITY_JOIN_VQ_RESORT /* 30 */:
                ItineraryData itineraryData10 = this.itineraryData;
                if (itineraryData10 != null) {
                    guestPassIcon = itineraryData10.getRemoveCancelIcon();
                }
                break;
            case 31:
                ItineraryData itineraryData11 = this.itineraryData;
                if (itineraryData11 != null) {
                    guestPassIcon = itineraryData11.getRemoveConfirmIcon();
                }
                break;
            case 32:
                ItineraryData itineraryData12 = this.itineraryData;
                if (itineraryData12 != null) {
                    guestPassIcon = itineraryData12.getUpsellIcon();
                }
                break;
            case 33:
                ItineraryData itineraryData13 = this.itineraryData;
                if (itineraryData13 != null && (submenuData = itineraryData13.getSubmenuData()) != null) {
                    guestPassIcon = submenuData.getCancelWalkUpIcon();
                }
                break;
            case 34:
                ItineraryData itineraryData14 = this.itineraryData;
                if (itineraryData14 != null && (submenuData2 = itineraryData14.getSubmenuData()) != null) {
                    guestPassIcon = submenuData2.getChangeGuestsIcon();
                }
                break;
            case PriorityOrderConstantsGenieCards.NON_STANDARD_GNI_SINGLE_EXP_ORDER_LEVEL /* 35 */:
                ItineraryData itineraryData15 = this.itineraryData;
                if (itineraryData15 != null && (submenuData3 = itineraryData15.getSubmenuData()) != null) {
                    guestPassIcon = submenuData3.getGetDirectionsIcon();
                }
                break;
            case 36:
                ItineraryData itineraryData16 = this.itineraryData;
                if (itineraryData16 != null && (submenuData4 = itineraryData16.getSubmenuData()) != null) {
                    guestPassIcon = submenuData4.getModifyPartyIcon();
                }
                break;
            case 37:
                ItineraryData itineraryData17 = this.itineraryData;
                if (itineraryData17 != null && (submenuData5 = itineraryData17.getSubmenuData()) != null) {
                    guestPassIcon = submenuData5.getRedeemIcon();
                }
                break;
            case 38:
                ItineraryData itineraryData18 = this.itineraryData;
                if (itineraryData18 != null && (submenuData6 = itineraryData18.getSubmenuData()) != null) {
                    guestPassIcon = submenuData6.getRemovePlanIcon();
                }
                break;
            case 39:
                ItineraryData itineraryData19 = this.itineraryData;
                if (itineraryData19 != null && (submenuData7 = itineraryData19.getSubmenuData()) != null) {
                    guestPassIcon = submenuData7.getRemoveReminderIcon();
                }
                break;
            case PriorityOrderConstantsGenieCards.NON_STANDARD_GNI_MULTIPLE_EXP_ORDER_LEVEL /* 40 */:
                ItineraryData itineraryData20 = this.itineraryData;
                if (itineraryData20 != null && (submenuData8 = itineraryData20.getSubmenuData()) != null) {
                    guestPassIcon = submenuData8.getSwapPlanIcon();
                }
                break;
            case 41:
                ItineraryData itineraryData21 = this.itineraryData;
                if (itineraryData21 != null && (submenuData9 = itineraryData21.getSubmenuData()) != null) {
                    guestPassIcon = submenuData9.getViewDetailsIcon();
                }
                break;
            case 42:
                ItineraryData itineraryData22 = this.itineraryData;
                if (itineraryData22 != null && (submenuData10 = itineraryData22.getSubmenuData()) != null) {
                    guestPassIcon = submenuData10.getViewMenuIcon();
                }
                break;
            case 43:
                ItineraryData itineraryData23 = this.itineraryData;
                if (itineraryData23 != null && (submenuData11 = itineraryData23.getSubmenuData()) != null) {
                    guestPassIcon = submenuData11.getViewPartyIcon();
                }
                break;
            case 44:
                ItineraryData itineraryData24 = this.itineraryData;
                if (itineraryData24 != null && (submenuData12 = itineraryData24.getSubmenuData()) != null) {
                    guestPassIcon = submenuData12.getViewReservationDetailsIcon();
                }
                break;
            case InterestsFragment.MARGIN_PROGRESS_BOTTOM /* 45 */:
                ItineraryData itineraryData25 = this.itineraryData;
                if (itineraryData25 != null && (submenuData13 = itineraryData25.getSubmenuData()) != null) {
                    guestPassIcon = submenuData13.getViewVirtualQueuesIcon();
                }
                break;
            case 46:
                ItineraryData itineraryData26 = this.itineraryData;
                if (itineraryData26 != null && (submenuData14 = itineraryData26.getSubmenuData()) != null) {
                    guestPassIcon = submenuData14.getDigitalKeyIcon();
                }
                break;
            case 47:
                ItineraryData itineraryData27 = this.itineraryData;
                if (itineraryData27 != null && (submenuData15 = itineraryData27.getSubmenuData()) != null) {
                    guestPassIcon = submenuData15.getResortCheckInIcon();
                }
                break;
            case 48:
                ItineraryData itineraryData28 = this.itineraryData;
                if (itineraryData28 != null && (submenuData16 = itineraryData28.getSubmenuData()) != null) {
                    guestPassIcon = submenuData16.getCompletedRecommendationIcon();
                }
                break;
            case 49:
                ItineraryData itineraryData29 = this.itineraryData;
                if (itineraryData29 != null && (submenuData17 = itineraryData29.getSubmenuData()) != null) {
                    guestPassIcon = submenuData17.getModifyPlanIcon();
                }
                break;
            case 50:
                ItineraryData itineraryData30 = this.itineraryData;
                if (itineraryData30 != null) {
                    guestPassIcon = itineraryData30.getViewMapIcon();
                }
                break;
            case 51:
                ItineraryData itineraryData31 = this.itineraryData;
                if (itineraryData31 != null && (virtualQueuePlanData = itineraryData31.getVirtualQueuePlanData()) != null) {
                    guestPassIcon = virtualQueuePlanData.getBackupIcon();
                }
                break;
            case 52:
                JoinVirtualQueueData joinVirtualQueueData = this.joinVirtualQueueData;
                if (joinVirtualQueueData != null) {
                    guestPassIcon = joinVirtualQueueData.getMustDoIcon();
                }
                break;
            case 53:
                JoinVirtualQueueData joinVirtualQueueData2 = this.joinVirtualQueueData;
                if (joinVirtualQueueData2 != null) {
                    guestPassIcon = joinVirtualQueueData2.getQuickFlowLoadingErrorIcon();
                }
                break;
            case 54:
                JustAMomentData justAMomentData = this.justAMomentData;
                if (justAMomentData != null) {
                    guestPassIcon = justAMomentData.getAllSetIcon();
                }
                break;
            case 55:
                JustAMomentData justAMomentData2 = this.justAMomentData;
                if (justAMomentData2 != null) {
                    guestPassIcon = justAMomentData2.getConflictIcon();
                }
                break;
            case 56:
                GeniePlusData geniePlusData = this.geniePlusData;
                if (geniePlusData != null && (features = geniePlusData.getFeatures()) != null) {
                    guestPassIcon = features.getPeekViewItemAudioIcon();
                }
                break;
            case 57:
                GeniePlusData geniePlusData2 = this.geniePlusData;
                if (geniePlusData2 != null && (features2 = geniePlusData2.getFeatures()) != null) {
                    guestPassIcon = features2.getPeekViewItemPhotoIcon();
                }
                break;
            case 58:
                GeniePlusData geniePlusData3 = this.geniePlusData;
                if (geniePlusData3 != null && (features3 = geniePlusData3.getFeatures()) != null) {
                    guestPassIcon = features3.getPeekViewItemPhotoLensesIcon();
                }
                break;
            case 59:
                GetExpeditedAccessData getExpeditedAccessData = this.getExpeditedAccessData;
                if (getExpeditedAccessData != null) {
                    guestPassIcon = getExpeditedAccessData.getMustDoIcon();
                }
                break;
            case PriorityOrderConstantsGenieCards.NON_STANDARD_ADR_AGSR_MULTIPLE_EXP_ORDER_LEVEL /* 60 */:
                GetFlexExpeditedAccessData getFlexExpeditedAccessData = this.getFlexExpeditedAccessData;
                if (getFlexExpeditedAccessData != null) {
                    guestPassIcon = getFlexExpeditedAccessData.getMustDoIcon();
                }
                break;
            case 61:
                GeniePlusData geniePlusData4 = this.geniePlusData;
                if (geniePlusData4 != null) {
                    guestPassIcon = geniePlusData4.getItemIcon();
                }
                break;
            case 62:
                ParkTimeData parkTimeData = this.parkTimeData;
                if (parkTimeData != null) {
                    guestPassIcon = parkTimeData.getSelectNextParkIcon();
                }
                break;
            case 63:
                WelcomeData welcomeData = this.welcomeData;
                if (welcomeData != null) {
                    guestPassIcon = welcomeData.getBullet1Icon();
                }
                break;
            case 64:
                WelcomeData welcomeData2 = this.welcomeData;
                if (welcomeData2 != null) {
                    guestPassIcon = welcomeData2.getBullet2Icon();
                }
                break;
            case 65:
                WelcomeData welcomeData3 = this.welcomeData;
                if (welcomeData3 != null) {
                    guestPassIcon = welcomeData3.getBullet3Icon();
                }
                break;
            case 66:
                WelcomeData welcomeData4 = this.welcomeData;
                if (welcomeData4 != null) {
                    guestPassIcon = welcomeData4.getCharacterPauseIcon();
                }
                break;
            case 67:
                WelcomeData welcomeData5 = this.welcomeData;
                if (welcomeData5 != null) {
                    guestPassIcon = welcomeData5.getCharacterPlayIcon();
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (guestPassIcon == null) {
            guestPassIcon = "";
        }
        return getSpannedTextForHtmlChar(guestPassIcon);
    }

    @NotNull
    public Spanned getSpannedTextForHtmlChar(@NotNull String htmlChar) {
        Intrinsics.checkNotNullParameter(htmlChar, "htmlChar");
        Spanned spannedFromHtml = Html.fromHtml(htmlChar, 0);
        Intrinsics.checkNotNull(spannedFromHtml);
        return spannedFromHtml;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:2837:0x2506  */
    /* JADX WARN: Code duplicated, block: B:2839:0x2512 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:2840:0x2513 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:334:0x044e A[PHI: r10
  0x044e: PHI (r10v65 java.lang.String) = 
  (r10v10 java.lang.String)
  (r10v18 java.lang.String)
  (r10v32 java.lang.String)
  (r10v40 java.lang.String)
  (r10v48 java.lang.String)
  (r10v56 java.lang.String)
  (r10v64 java.lang.String)
  (r10v73 java.lang.String)
 binds: [B:556:0x07a8, B:528:0x073d, B:474:0x0666, B:446:0x05fb, B:418:0x0590, B:390:0x0525, B:362:0x04ba, B:333:0x044c] A[DONT_GENERATE, DONT_INLINE]] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v5 java.lang.Object, still in use, count: 2, list:
          (r3v5 java.lang.Object) from 0x07a0: PHI (r3 I:??) = (r3v2 java.lang.Object), (r3v5 java.lang.Object) binds: [B:552:0x079f, B:2890:0x07a0] A[DONT_GENERATE, DONT_INLINE]
          (r3v5 java.lang.Object) from 0x0790: CHECK_CAST (com.disney.wdpro.recommender.cms.database.dto.model.ConflictData) (r3v5 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @org.jetbrains.annotations.NotNull
    public java.lang.String getString(@org.jetbrains.annotations.NotNull com.disney.wdpro.recommender.core.themer.MerlinStringType r10) throws kotlin.NoWhenBranchMatchedException {
        /*
            Method dump skipped, instruction units count: 11038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.recommender.core.themer.RecommenderThemer.getString(com.disney.wdpro.recommender.core.themer.MerlinStringType):java.lang.String");
    }

    @NotNull
    public String getThemedString(@NotNull String string, @NotNull Map<String, ? extends Object> replacements) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(replacements, "replacements");
        String strReplace$default = string;
        for (Map.Entry<String, ? extends Object> entry : replacements.entrySet()) {
            strReplace$default = StringsKt.replace$default(strReplace$default, "[" + ((Object) entry.getKey()) + "]", entry.getValue().toString(), false, 4, (Object) null);
        }
        return strReplace$default;
    }

    @NotNull
    public ProgressData getVirtualQueueProgressData(int progressState, @NotNull String contentId) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        if (StringsKt.isBlank(contentId)) {
            setCurrentVirtualQueueContentToDefault();
        } else {
            setCurrentVirtualQueueContent(contentId);
        }
        VirtualQueueDocument virtualQueueDocument = this.currentQueueDocument;
        if (virtualQueueDocument != null) {
            List<ProgressData> progress = virtualQueueDocument.getPosition().getProgress();
            ProgressData virtualQueueProgressData = progress != null ? (ProgressData) CollectionsKt.getOrNull(progress, progressState) : null;
            if (virtualQueueProgressData == null) {
                if (StringsKt.isBlank(contentId)) {
                    new ProgressData();
                } else {
                    virtualQueueProgressData = getVirtualQueueProgressData(progressState, "");
                    Unit unit = Unit.INSTANCE;
                }
            }
            if (virtualQueueProgressData != null) {
                return virtualQueueProgressData;
            }
        }
        return new ProgressData();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public String getVirtualQueueString(@NotNull VQStringType type, @NotNull String contentId) throws NoWhenBranchMatchedException {
        String heightRestrictions;
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        if (StringsKt.isBlank(contentId)) {
            setCurrentVirtualQueueContentToDefault();
        } else {
            setCurrentVirtualQueueContent(contentId);
        }
        VirtualQueueDocument virtualQueueDocument = this.currentQueueDocument;
        if (virtualQueueDocument == null) {
            return "";
        }
        switch (WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                heightRestrictions = virtualQueueDocument.getNonAttractionEvent().getHeightRestrictions();
                break;
            case 2:
                heightRestrictions = virtualQueueDocument.getNonAttractionEvent().getInfoLinkText();
                break;
            case 3:
                heightRestrictions = virtualQueueDocument.getNonAttractionEvent().getInfoLinkUrl();
                break;
            case 4:
                heightRestrictions = virtualQueueDocument.getNonAttractionEvent().getLocatedAt();
                break;
            case 5:
                heightRestrictions = virtualQueueDocument.getNonAttractionEvent().getPark();
                break;
            case 6:
                heightRestrictions = virtualQueueDocument.getNonAttractionEvent().getSubpark();
                break;
            case 7:
                heightRestrictions = virtualQueueDocument.getPosition().getGroup();
                break;
            case 8:
                heightRestrictions = virtualQueueDocument.getPosition().getBackupGroup();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String str = heightRestrictions;
        if (str != null) {
            StringsKt.replace$default(str, "&amp;", "&", false, 4, (Object) null);
        }
        return str == null ? "" : str;
    }

    public boolean refreshDocuments() {
        return loadDocuments();
    }

    public boolean refreshGlobalDocuments() {
        GlobalsData globalsData = this.recommenderRepository.getGlobalsData(getDefaultMerlinContentId() + RecommenderConstants.GLOBALS_DOCUMENT);
        if (globalsData == null) {
            return false;
        }
        this.globalsData = globalsData;
        return true;
    }

    public void refreshVirtualQueueDocuments(@NotNull List<String> queueContentIds) {
        Intrinsics.checkNotNullParameter(queueContentIds, "queueContentIds");
        Iterator<T> it = queueContentIds.iterator();
        while (it.hasNext()) {
            loadVirtualQueueDocument((String) it.next());
        }
        loadVirtualQueueDocument(getDefaultVirtualQueueContentId());
    }

    public boolean setCurrentVirtualQueueContent(@NotNull String contentId) {
        String baseAssetPath;
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        if (this.queueDocuments.containsKey(contentId) || loadVirtualQueueDocument(contentId)) {
            this.currentQueueDocument = this.queueDocuments.get(contentId);
        } else if (!Intrinsics.areEqual(contentId, getDefaultVirtualQueueContentId())) {
            setCurrentVirtualQueueContent(getDefaultVirtualQueueContentId());
        }
        VirtualQueueDocument virtualQueueDocument = this.currentQueueDocument;
        if (virtualQueueDocument != null && (baseAssetPath = virtualQueueDocument.getCommon().getBaseAssetPath()) != null) {
            this.picassoUtils.setBaseVirtualQueueAssetPath(baseAssetPath);
        }
        return this.currentQueueDocument != null;
    }

    public boolean setCurrentVirtualQueueContentToDefault() {
        return setCurrentVirtualQueueContent(getDefaultVirtualQueueContentId());
    }

    public static /* synthetic */ String getVirtualQueueString$default(RecommenderThemer recommenderThemer, VQStringType vQStringType, String str, Map map, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getVirtualQueueString");
        }
        if ((i & 2) != 0) {
            str = "";
        }
        return recommenderThemer.getVirtualQueueString(vQStringType, str, map);
    }

    @NotNull
    public String getVirtualQueueString(@NotNull VQStringType type, @NotNull String contentId, @NotNull Map<String, ? extends Object> replacements) {
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(replacements, "replacements");
        return getThemedString(getVirtualQueueString(type, contentId), replacements);
    }

    @NotNull
    public String getString(@NotNull MerlinStringType type, @NotNull Map<String, ? extends Object> replacements) {
        Intrinsics.checkNotNullParameter(type, RecommenderThemerConstants.TYPE);
        Intrinsics.checkNotNullParameter(replacements, "replacements");
        return getThemedString(getString(type), replacements);
    }
}
