package com.disney.wdpro.recommender.core.manager.dashboard;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardTypeData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryPlanTypeData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.AnalyticsUtils;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderRACardAnalyticsConstants;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.model.MediaType;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinBooleanType;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.services.model.DateTimeRange;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.EAExperience;
import com.disney.wdpro.recommender.services.model.GuestName;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.ItineraryQueuePosition;
import com.disney.wdpro.recommender.services.model.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.services.model.Resort;
import com.disney.wdpro.recommender.services.model.ResortCheckInStatus;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.recommender.services.model.VQTypeEnum;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.ktx.ItineraryItemExtensionKt;
import com.disney.wdpro.recommender.ui.model.transformer.ItineraryItemAdapterTransformer;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.service.model.itinerary.Guest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b<\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010%\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b)\b\u0007\u0018\u0000 Å\u00012\u00020\u0001:\u0002Å\u0001B\u008d\u0001\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J%\u0010(\u001a\u00020'2\u0006\u0010#\u001a\u00020\"2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b(\u0010)J3\u0010-\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010\n2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$2\b\b\u0002\u0010,\u001a\u00020\u0007H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020'H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020%2\u0006\u00101\u001a\u00020\u0005H\u0002¢\u0006\u0004\b2\u00103J)\u00106\u001a\u00020'2\u0006\u00101\u001a\u00020\u00052\u0006\u00104\u001a\u00020%2\b\b\u0002\u00105\u001a\u00020\u0007H\u0002¢\u0006\u0004\b6\u00107J)\u0010;\u001a\u00020'2\u0006\u00109\u001a\u0002082\u0006\u00104\u001a\u00020%2\b\u0010:\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b;\u0010<J)\u0010=\u001a\u00020\n2\u0006\u00109\u001a\u0002082\u0006\u00104\u001a\u00020%2\b\u0010:\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b=\u0010>J/\u0010C\u001a\b\u0012\u0004\u0012\u00020B0\u00022\b\u0010?\u001a\u0004\u0018\u00010\u00032\u000e\u0010A\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010\u0002H\u0002¢\u0006\u0004\bC\u0010DJ\u0015\u0010F\u001a\u00020B2\u0006\u0010E\u001a\u00020@¢\u0006\u0004\bF\u0010GR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010H\u001a\u0004\bI\u0010JR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010K\u001a\u0004\bL\u0010MR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010N\u001a\u0004\b\b\u0010OR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010N\u001a\u0004\bP\u0010OR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010Q\u001a\u0004\bR\u0010SR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010T\u001a\u0004\bU\u0010VR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010W\u001a\u0004\bX\u0010YR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010ZR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010[\u001a\u0004\b\\\u0010]R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010^\u001a\u0004\b_\u0010`R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010a\u001a\u0004\bb\u0010cR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010d\u001a\u0004\be\u0010fR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010g\u001a\u0004\bh\u0010iR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010H\u001a\u0004\bj\u0010JR\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010k\u001a\u0004\bl\u0010mR\u0018\u0010n\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010QR\u0018\u0010o\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010QR\u0018\u0010p\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010QR\u0018\u0010q\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010QR\u001c\u0010r\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010HR\u0018\u0010s\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010QR\u0018\u0010t\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010QR\u0018\u0010u\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010QR\u0018\u0010v\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010QR\u0018\u0010w\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010QR\u0018\u0010x\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010QR\u0018\u0010y\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010QR\u0018\u0010z\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010QR\u0018\u0010{\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010QR\u0018\u0010|\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010QR\u0018\u0010}\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010QR\u0018\u0010~\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010QR'\u0010\u0080\u0001\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0018\u0010\u0082\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010QR\u0018\u0010\u0083\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010NR\u001a\u0010\u0084\u0001\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010QR \u0010\u0085\u0001\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010HR(\u0010\u0087\u0001\u001a\u0011\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0081\u0001R\u001a\u0010\u0089\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001a\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008a\u0001R*\u0010\u008d\u0001\u001a\u00030\u008c\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001a\u0010\u0094\u0001\u001a\u00030\u0093\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0017\u0010*\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010SR\u0018\u0010\u0098\u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0097\u0001\u0010SR\u0018\u0010\u009a\u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0099\u0001\u0010SR\u0018\u0010\u009c\u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u0010SR\u001c\u0010+\u001a\t\u0012\u0005\u0012\u00030\u009d\u00010$8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010JR\u0018\u0010 \u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010SR\u0018\u0010¢\u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010SR\u0018\u0010¤\u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b£\u0001\u0010SR\u0018\u0010¦\u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010SR\u0018\u0010¨\u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b§\u0001\u0010SR\u0018\u0010ª\u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b©\u0001\u0010SR\u0018\u0010¬\u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b«\u0001\u0010SR\u0018\u0010®\u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u00ad\u0001\u0010SR\u0018\u0010°\u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¯\u0001\u0010SR\u0018\u0010²\u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b±\u0001\u0010SR\u0018\u0010´\u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b³\u0001\u0010SR\u0018\u0010¶\u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bµ\u0001\u0010SR%\u0010¹\u0001\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u007f8VX\u0096\u0004¢\u0006\b\u001a\u0006\b·\u0001\u0010¸\u0001R\u0016\u0010»\u0001\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bº\u0001\u0010SR\u0017\u0010¾\u0001\u001a\u00020\u00078VX\u0096\u0004¢\u0006\b\u001a\u0006\b¼\u0001\u0010½\u0001R\u0018\u0010À\u0001\u001a\u0004\u0018\u00010\n8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¿\u0001\u0010SR\u001e\u0010Â\u0001\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÁ\u0001\u0010JR%\u0010Ä\u0001\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u007f8VX\u0096\u0004¢\u0006\b\u001a\u0006\bÃ\u0001\u0010¸\u0001¨\u0006Æ\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDataModelImpl;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDataModel;", "", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "itineraryItems", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;", "dashboardTypeData", "", "isLoggedIn", "hasOnboarded", "", "drawableFolder", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "recommendedActivities", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;ZZLjava/lang/String;Landroid/content/Context;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/recommender/core/manager/FacilityManager;Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;Lcom/disney/wdpro/commons/utils/a;Ljava/util/List;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemAdapterTransformer;", "transformer", "", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModelImpl;", "cardDataModels", "", "addRACard", "(Lcom/disney/wdpro/recommender/ui/model/transformer/ItineraryItemAdapterTransformer;Ljava/util/List;)V", "title", "cards", "canOutput", "logCardDetails", "(Ljava/lang/String;Ljava/util/List;Z)V", "updateRecommendationCardsSectionTitles", "()V", "data", "generateOnboardingCard", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;)Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModelImpl;", "card", "isOnboardingCard", "configureAnalytics", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModelImpl;Z)V", "Lcom/disney/wdpro/recommender/core/model/SList1$Builder;", "sList1", "uiRecommenderItem", "completeSlistbuilderWitouthOrder", "(Lcom/disney/wdpro/recommender/core/model/SList1$Builder;Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModelImpl;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)V", "getSListString", "(Lcom/disney/wdpro/recommender/core/model/SList1$Builder;Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModelImpl;Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;)Ljava/lang/String;", "itineraryItem", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "linkedGuests", "Lcom/disney/wdpro/service/model/itinerary/Guest;", "buildGuestList", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;Ljava/util/List;)Ljava/util/List;", "linkedGuest", "toGuest", "(Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;)Lcom/disney/wdpro/service/model/itinerary/Guest;", "Ljava/util/List;", "getItineraryItems", "()Ljava/util/List;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;", "getDashboardTypeData", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardTypeData;", "Z", "()Z", "getHasOnboarded", "Ljava/lang/String;", "getDrawableFolder", "()Ljava/lang/String;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "getViewModel", "()Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils", "()Lcom/disney/wdpro/commons/utils/a;", "getRecommendedActivities", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper", "()Lcom/disney/wdpro/analytics/o;", "_title", "_titleAccessibility", "_subtitle", "_subtitleAccessibility", "_cards", "_backgroundGradientStart", "_backgroundGradientEnd", "_topBackgroundImageUrl", "_topBackgroundImageType", "_middleBackgroundImageUrl", "_middleBackgroundImageType", "_bottomBackgroundImageUrl", "_bottomBackgroundImageType", "_secondaryCTATitle", "_secondaryCTADeeplink", "_secondaryCTAAccessibility", "_secondaryCTAAnalytics", "", "_secondaryCTAAnalyticsData", "Ljava/util/Map;", "_minAppVersion", "_darkMode", "_cardStateAnalytics", "_analyticsSListValues", "", "_analyticsListData", "", "analyticsSListSubOrder", "I", "recommenderModuleIndex", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "analyticsUtils", "Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "getAnalyticsUtils", "()Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;", "setAnalyticsUtils", "(Lcom/disney/wdpro/recommender/core/analytics/AnalyticsUtils;)V", "Lcom/disney/wdpro/recommender/core/manager/dashboard/DashboardAnalyticsDataProvider;", "dashboardAnalyticsDataProvider", "Lcom/disney/wdpro/recommender/core/manager/dashboard/DashboardAnalyticsDataProvider;", "getTitle", "getTitleAccessibility", "titleAccessibility", "getSubtitle", "subtitle", "getSubtitleAccessibility", "subtitleAccessibility", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModel;", "getCards", "getBackgroundGradientStart", "backgroundGradientStart", "getBackgroundGradientEnd", "backgroundGradientEnd", "getTopBackgroundImageUrl", "topBackgroundImageUrl", "getTopBackgroundImageType", "topBackgroundImageType", "getMiddleBackgroundImageType", "middleBackgroundImageType", "getMiddleBackgroundImageUrl", "middleBackgroundImageUrl", "getBottomBackgroundImageUrl", "bottomBackgroundImageUrl", "getBottomBackgroundImageType", "bottomBackgroundImageType", "getSecondaryCTATitle", "secondaryCTATitle", "getSecondaryCTADeeplink", "secondaryCTADeeplink", "getSecondaryCTAAccessibilty", "secondaryCTAAccessibilty", "getSecondardCTAAnalytics", "secondardCTAAnalytics", "getSecondaryCTAAnalyticsData", "()Ljava/util/Map;", "secondaryCTAAnalyticsData", "getMinAppVersion", "minAppVersion", "getDarkMode", "()Ljava/lang/Boolean;", "darkMode", "getCardStateAnalytics", "cardStateAnalytics", "getAnalyticsSListValues", "analyticsSListValues", "getAnalyticsListData", "analyticsListData", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderGenieNextPlanDataModelImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderGenieNextPlanDataModelImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDataModelImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,969:1\n774#2:970\n865#2,2:971\n1617#2,9:973\n1869#2:982\n1870#2:984\n1626#2:985\n1563#2:986\n1634#2,3:987\n774#2:990\n865#2,2:991\n774#2:994\n865#2,2:995\n1878#2,3:997\n827#2:1000\n855#2,2:1001\n1056#2:1003\n1563#2:1004\n1634#2,3:1005\n1788#2,4:1008\n1788#2,4:1012\n1878#2,3:1016\n1869#2,2:1019\n1374#2:1021\n1460#2,5:1022\n1563#2:1027\n1634#2,3:1028\n360#2,7:1031\n1563#2:1038\n1634#2,3:1039\n1869#2:1042\n1870#2:1047\n1878#2,3:1048\n295#2,2:1051\n1563#2:1053\n1634#2,3:1054\n774#2:1057\n865#2,2:1058\n1563#2:1060\n1634#2,3:1061\n1#3:983\n1#3:993\n126#4:1043\n153#4,3:1044\n*S KotlinDebug\n*F\n+ 1 RecommenderGenieNextPlanDataModelImpl.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDataModelImpl\n*L\n255#1:970\n255#1:971,2\n255#1:973,9\n255#1:982\n255#1:984\n255#1:985\n257#1:986\n257#1:987,3\n269#1:990\n269#1:991,2\n273#1:994\n273#1:995,2\n275#1:997,3\n282#1:1000\n282#1:1001,2\n288#1:1003\n316#1:1004\n316#1:1005,3\n339#1:1008,4\n340#1:1012,4\n343#1:1016,3\n385#1:1019,2\n389#1:1021\n389#1:1022,5\n400#1:1027\n400#1:1028,3\n425#1:1031,7\n428#1:1038\n428#1:1039,3\n448#1:1042\n448#1:1047\n473#1:1048,3\n845#1:1051,2\n922#1:1053\n922#1:1054,3\n925#1:1057\n925#1:1058,2\n926#1:1060\n926#1:1061,3\n255#1:983\n452#1:1043\n452#1:1044,3\n*E\n"})
public final class RecommenderGenieNextPlanDataModelImpl implements RecommenderGenieNextPlanDataModel {

    @NotNull
    private static final String CONTENT_ID_DASHBOARD_MODULE_STAND_BY_UP_SELL = "com.disney.dashboard.module.standbyupsell";

    @NotNull
    private static final String DISCOVERY_SOURCE_DASHBOARD = "Dashboard";

    @NotNull
    private static final String DISCOVERY_SOURCE_HOME_SCREEN = "Homescreen";

    @NotNull
    public static final String DRAWABLE_FOLDER = "[drawableFolder]";

    @NotNull
    private static final String EVENT_223 = "event223";

    @NotNull
    private static final String S_LIST_MY_GENIE_DAY_ALL = "MyGenieDay:MyGenieDay:All";

    @Nullable
    private Map<String, String> _analyticsListData;

    @Nullable
    private List<String> _analyticsSListValues;

    @Nullable
    private String _backgroundGradientEnd;

    @Nullable
    private String _backgroundGradientStart;

    @Nullable
    private String _bottomBackgroundImageType;

    @Nullable
    private String _bottomBackgroundImageUrl;

    @Nullable
    private String _cardStateAnalytics;

    @NotNull
    private List<RecommenderGenieCardDataModelImpl> _cards;
    private boolean _darkMode;

    @Nullable
    private String _middleBackgroundImageType;

    @Nullable
    private String _middleBackgroundImageUrl;

    @NotNull
    private String _minAppVersion;

    @Nullable
    private String _secondaryCTAAccessibility;

    @Nullable
    private String _secondaryCTAAnalytics;

    @Nullable
    private Map<String, String> _secondaryCTAAnalyticsData;

    @Nullable
    private String _secondaryCTADeeplink;

    @Nullable
    private String _secondaryCTATitle;

    @Nullable
    private String _subtitle;

    @Nullable
    private String _subtitleAccessibility;

    @Nullable
    private String _title;

    @Nullable
    private String _titleAccessibility;

    @Nullable
    private String _topBackgroundImageType;

    @Nullable
    private String _topBackgroundImageUrl;
    private int analyticsSListSubOrder;

    @Inject
    public AnalyticsUtils analyticsUtils;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final Context context;

    @NotNull
    private final o crashHelper;
    private DashboardAnalyticsDataProvider dashboardAnalyticsDataProvider;

    @Nullable
    private final DashboardTypeData dashboardTypeData;

    @NotNull
    private final IDateTimeUtils dateTimeUtils;

    @NotNull
    private final String drawableFolder;

    @NotNull
    private final FacilityManager facilityManager;
    private final boolean hasOnboarded;
    private final boolean isLoggedIn;

    @NotNull
    private final List<ItineraryItem> itineraryItems;

    @NotNull
    private final PicassoUtils picassoUtils;

    @NotNull
    private final List<UIRecommenderItem> recommendedActivities;
    private int recommenderModuleIndex;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final x time;

    @NotNull
    private final OldOnboardingViewModel viewModel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final Map<String, String> mapper = MapsKt.mapOf(new Pair[]{TuplesKt.to("imageurl", "STATIC"), TuplesKt.to("imagename", "STATIC"), TuplesKt.to("lottiename", "ANIMATION"), TuplesKt.to("lottieurl", "ANIMATION"), TuplesKt.to("peptasiaicon", "PEPTASIA"), TuplesKt.to("gifname", "GIF"), TuplesKt.to("gifUrl", "GIF")});

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDataModelImpl$Companion;", "", "<init>", "()V", "S_LIST_MY_GENIE_DAY_ALL", "", "CONTENT_ID_DASHBOARD_MODULE_STAND_BY_UP_SELL", "DISCOVERY_SOURCE_DASHBOARD", "DISCOVERY_SOURCE_HOME_SCREEN", "EVENT_223", "mapper", "", "getMapper", "()Ljava/util/Map;", "DRAWABLE_FOLDER", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Map<String, String> getMapper() {
            return RecommenderGenieNextPlanDataModelImpl.mapper;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ItineraryItem.ItemType.values().length];
            try {
                iArr[ItineraryItem.ItemType.VQ.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ItineraryItem.ItemType.STANDBY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public RecommenderGenieNextPlanDataModelImpl(@NotNull List<ItineraryItem> list, @Nullable DashboardTypeData dashboardTypeData, boolean z, boolean z2, @NotNull String str, @NotNull Context context, @NotNull x xVar, @NotNull IDateTimeUtils iDateTimeUtils, @NotNull RecommenderThemer recommenderThemer, @NotNull FacilityManager facilityManager, @NotNull OldOnboardingViewModel oldOnboardingViewModel, @NotNull PicassoUtils picassoUtils, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull List<? extends UIRecommenderItem> list2, @NotNull o oVar) throws NoWhenBranchMatchedException {
        Object obj;
        int i;
        int i2;
        Object obj2;
        String itemType;
        String strEnsureColorFormat;
        Intrinsics.checkNotNullParameter(list, "itineraryItems");
        Intrinsics.checkNotNullParameter(str, "drawableFolder");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(iDateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(facilityManager, "facilityManager");
        Intrinsics.checkNotNullParameter(oldOnboardingViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(picassoUtils, "picassoUtils");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(list2, "recommendedActivities");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.itineraryItems = list;
        this.dashboardTypeData = dashboardTypeData;
        this.isLoggedIn = z;
        this.hasOnboarded = z2;
        this.drawableFolder = str;
        this.context = context;
        this.time = xVar;
        this.dateTimeUtils = iDateTimeUtils;
        this.recommenderThemer = recommenderThemer;
        this.facilityManager = facilityManager;
        this.viewModel = oldOnboardingViewModel;
        this.picassoUtils = picassoUtils;
        this.appVersionUtils = aVar;
        this.recommendedActivities = list2;
        this.crashHelper = oVar;
        this._cards = new ArrayList();
        this._minAppVersion = "";
        this.recommenderModuleIndex = 1;
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((RecommenderComponentProvider) applicationContext).getRecommenderComponent().inject(this);
        if (dashboardTypeData != null) {
            this._title = dashboardTypeData.getTitle();
            this._subtitle = dashboardTypeData.getSubtitle();
            String backgroundGradientStart = dashboardTypeData.getBackgroundGradientStart();
            this._backgroundGradientStart = (backgroundGradientStart == null || (strEnsureColorFormat = RecommenderItineraryUtils.INSTANCE.ensureColorFormat(backgroundGradientStart, false)) == null) ? "" : strEnsureColorFormat;
            String backgroundGradientEnd = dashboardTypeData.getBackgroundGradientEnd();
            this._backgroundGradientEnd = backgroundGradientEnd != null ? RecommenderItineraryUtils.INSTANCE.ensureColorFormat(backgroundGradientEnd, false) : null;
            boolean zAreEqual = Intrinsics.areEqual(dashboardTypeData.getShowSecondaryCTA(), Boolean.TRUE);
            String str2 = S_LIST_MY_GENIE_DAY_ALL;
            String str3 = "s.list1";
            if (zAreEqual) {
                this._secondaryCTATitle = dashboardTypeData.getSecondaryCTATitle();
                this._secondaryCTADeeplink = dashboardTypeData.getSecondaryCTADeeplink();
                String secondaryCTAAccessibility = dashboardTypeData.getSecondaryCTAAccessibility();
                this._secondaryCTAAccessibility = (secondaryCTAAccessibility == null || secondaryCTAAccessibility.length() == 0) ? dashboardTypeData.getSecondaryCTATitle() : dashboardTypeData.getSecondaryCTAAccessibility();
                this._secondaryCTAAnalytics = dashboardTypeData.getSecondaryCTAAnalytics();
                String analyticsContentId = dashboardTypeData.getAnalyticsContentId();
                if (analyticsContentId != null) {
                    this._secondaryCTAAnalyticsData = MapsKt.mapOf(new Pair[]{TuplesKt.to("contentid", analyticsContentId), TuplesKt.to("s.list1", S_LIST_MY_GENIE_DAY_ALL), TuplesKt.to("status", recommenderThemer.getString(MerlinStringType.DashboardNextPlansGEXPStatusFormat, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.ONBOARDING_STATUS, z2 ? "Onboarded" : "NotOnboarded"))))});
                    Unit unit = Unit.INSTANCE;
                }
            }
            String bottomBackgroundImageUrl = dashboardTypeData.getBottomBackgroundImageUrl();
            if (bottomBackgroundImageUrl != null) {
                this._bottomBackgroundImageType = RecommenderItineraryUtils.INSTANCE.convertIOSImageTypeToAndroid(dashboardTypeData.getBottomBackgroundImageType());
                if (Intrinsics.areEqual(dashboardTypeData.getBottomBackgroundImageType(), MediaType.LOTTIE_URL.getType())) {
                    this._bottomBackgroundImageUrl = recommenderThemer.getLottieUrl(bottomBackgroundImageUrl);
                } else if (Intrinsics.areEqual(dashboardTypeData.getBottomBackgroundImageType(), MediaType.IMAGE_URL.getType())) {
                    this._bottomBackgroundImageUrl = recommenderThemer.getImageUrl(bottomBackgroundImageUrl);
                }
                Unit unit2 = Unit.INSTANCE;
            }
            String middleBackgroundImageUrl = dashboardTypeData.getMiddleBackgroundImageUrl();
            if (middleBackgroundImageUrl != null) {
                this._middleBackgroundImageType = RecommenderItineraryUtils.INSTANCE.convertIOSImageTypeToAndroid(dashboardTypeData.getMiddleBackgroundImageType());
                if (Intrinsics.areEqual(dashboardTypeData.getMiddleBackgroundImageType(), MediaType.LOTTIE_URL.getType())) {
                    this._middleBackgroundImageUrl = recommenderThemer.getLottieUrl(middleBackgroundImageUrl);
                } else if (Intrinsics.areEqual(dashboardTypeData.getMiddleBackgroundImageType(), MediaType.IMAGE_URL.getType())) {
                    this._middleBackgroundImageUrl = recommenderThemer.getImageUrl(middleBackgroundImageUrl);
                }
                Unit unit3 = Unit.INSTANCE;
            }
            String topBackgroundImageUrl = dashboardTypeData.getTopBackgroundImageUrl();
            if (topBackgroundImageUrl != null) {
                this._topBackgroundImageType = RecommenderItineraryUtils.INSTANCE.convertIOSImageTypeToAndroid(dashboardTypeData.getTopBackgroundImageType());
                if (Intrinsics.areEqual(dashboardTypeData.getTopBackgroundImageType(), MediaType.LOTTIE_URL.getType())) {
                    this._topBackgroundImageUrl = recommenderThemer.getLottieUrl(topBackgroundImageUrl);
                } else if (Intrinsics.areEqual(dashboardTypeData.getTopBackgroundImageType(), MediaType.IMAGE_URL.getType())) {
                    this._topBackgroundImageUrl = recommenderThemer.getImageUrl(topBackgroundImageUrl);
                }
                Unit unit4 = Unit.INSTANCE;
            }
            this._minAppVersion = dashboardTypeData.getMinAppVersion();
            this._darkMode = dashboardTypeData.getDarkMode();
            String cardStateAnalytics = dashboardTypeData.getCardStateAnalytics();
            this._cardStateAnalytics = (cardStateAnalytics == null && (cardStateAnalytics = dashboardTypeData.getAnalyticsListValue()) == null) ? str2 : cardStateAnalytics;
            String strDetermineDashboardGuestEntitlementAnalytics$recommender_lib_release = getAnalyticsUtils().determineDashboardGuestEntitlementAnalytics$recommender_lib_release(oldOnboardingViewModel);
            Map<String, String> map = this._analyticsListData;
            if (map == null || map.isEmpty()) {
                this._analyticsListData = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("entitlements", strDetermineDashboardGuestEntitlementAnalytics$recommender_lib_release)});
                Unit unit5 = Unit.INSTANCE;
            } else {
                Map<String, String> map2 = this._analyticsListData;
                if (map2 != null) {
                    map2.put("entitlements", strDetermineDashboardGuestEntitlementAnalytics$recommender_lib_release);
                }
            }
            boolean z3 = recommenderThemer.getBoolean(MerlinBooleanType.DisableOnboarding);
            if (z) {
                this._cards = new ArrayList();
                int i3 = recommenderThemer.getInt(MerlinIntType.DashboardMaxPlanCount);
                List list3 = (List) oldOnboardingViewModel.linkedGuests$recommender_lib_release().getValue();
                Object obj3 = RecommenderThemerConstants.TEXT;
                ItineraryItemAdapterTransformer itineraryItemAdapterTransformer = new ItineraryItemAdapterTransformer(context, recommenderThemer, list3, oldOnboardingViewModel, oVar, (RecommenderEntryPoint) null, 32, (DefaultConstructorMarker) null);
                List<RecommenderGenieCardDataModelImpl> arrayList = new ArrayList<>();
                if (!list.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj4 : list) {
                        ItineraryItem itineraryItem = (ItineraryItem) obj4;
                        if (itineraryItem.isExistingPlanItem() && RecommenderItineraryUtils.INSTANCE.determineVQTypeEnum(itineraryItem) != VQTypeEnum.Expired) {
                            arrayList2.add(obj4);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ItineraryQueuePosition vqPosition = ((ItineraryItem) it.next()).getVqPosition();
                        String queueId = vqPosition != null ? vqPosition.getQueueId() : null;
                        if (queueId != null) {
                            arrayList3.add(queueId);
                        }
                    }
                    itineraryItemAdapterTransformer.setVqExistingQueueIds(arrayList3);
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(this.itineraryItems, 10));
                    for (Iterator it2 = r1.iterator(); it2.hasNext(); it2 = it2) {
                        ItineraryItem itineraryItem2 = (ItineraryItem) it2.next();
                        arrayList4.add(new RecommenderGenieCardDataModelImpl(itineraryItem2, this.context, this.recommenderThemer, this.drawableFolder, this.facilityManager, this.picassoUtils, this.time, this.dateTimeUtils, itineraryItemAdapterTransformer, itineraryItem2.getExperienceId(), null, this.dashboardTypeData, RecommenderConstants.ITINERARY_SUMMARY_PARK_VIEW_TYPE, null));
                    }
                    arrayList.addAll(arrayList4);
                    Collections.sort(arrayList, RecommenderItineraryUtils.INSTANCE.sortRecommenderGenieCardDataModels());
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj5 : arrayList) {
                        com.disney.wdpro.commons.utils.a aVar2 = this.appVersionUtils;
                        RecommenderThemer recommenderThemer2 = this.recommenderThemer;
                        UIRecommenderItem uiRecommenderItem = ((RecommenderGenieCardDataModelImpl) obj5).get_uiRecommenderItem();
                        ItineraryPlanTypeData itineraryPlanType = recommenderThemer2.getItineraryPlanType((uiRecommenderItem == null || (itemType = uiRecommenderItem.getItemType()) == null) ? "" : itemType);
                        if (aVar2.b(itineraryPlanType != null ? itineraryPlanType.getMinAppVersion() : null, false)) {
                            arrayList5.add(obj5);
                        }
                    }
                    List mutableList = CollectionsKt.toMutableList(arrayList5);
                    List list4 = mutableList;
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj6 : list4) {
                        UIRecommenderItem uiRecommenderItem2 = ((RecommenderGenieCardDataModelImpl) obj6).get_uiRecommenderItem();
                        if (Intrinsics.areEqual(uiRecommenderItem2 != null ? uiRecommenderItem2.getItemType() : null, ItineraryItem.ItemType.PP.getValue())) {
                            arrayList6.add(obj6);
                        }
                    }
                    if (!arrayList6.isEmpty()) {
                        int i4 = 0;
                        for (Object obj7 : arrayList6) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            mutableList.remove((RecommenderGenieCardDataModelImpl) obj7);
                            i4 = i5;
                        }
                        mutableList.addAll(0, arrayList6);
                    }
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj8 : list4) {
                        RecommenderGenieCardDataModelImpl recommenderGenieCardDataModelImpl = (RecommenderGenieCardDataModelImpl) obj8;
                        UIRecommenderItem uiRecommenderItem3 = recommenderGenieCardDataModelImpl.get_uiRecommenderItem();
                        if (Intrinsics.areEqual(uiRecommenderItem3 != null ? uiRecommenderItem3.getItemType() : null, ItineraryItem.ItemType.NON_STANDARD.getValue())) {
                            UIRecommenderItem uiRecommenderItem4 = recommenderGenieCardDataModelImpl.get_uiRecommenderItem();
                            if ((uiRecommenderItem4 != null ? uiRecommenderItem4.getStartDate() : null) != null) {
                                UIRecommenderItem uiRecommenderItem5 = recommenderGenieCardDataModelImpl.get_uiRecommenderItem();
                                if ((uiRecommenderItem5 != null ? uiRecommenderItem5.getEndDate() : null) != null) {
                                }
                            }
                        }
                        UIRecommenderItem uiRecommenderItem6 = recommenderGenieCardDataModelImpl.get_uiRecommenderItem();
                        if (!Intrinsics.areEqual(uiRecommenderItem6 != null ? uiRecommenderItem6.getItemType() : null, ItineraryItem.ItemType.RESORT.getValue())) {
                            arrayList7.add(obj8);
                        }
                    }
                    mutableList.clear();
                    mutableList.addAll(arrayList7);
                    arrayList = CollectionsKt.toMutableList(CollectionsKt.sortedWith(mutableList, new Comparator() { // from class: com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModelImpl$_init_$lambda$0$$inlined$sortedBy$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            ItineraryQueuePosition vqPosition2;
                            Integer boardingGroup;
                            ItineraryQueuePosition vqPosition3;
                            Integer boardingGroup2;
                            UIRecommenderItem uIRecommenderItem = ((RecommenderGenieCardDataModelImpl) t).get_uiRecommenderItem();
                            ItineraryItem itineraryItem3 = uIRecommenderItem != null ? uIRecommenderItem.getItineraryItem() : null;
                            ItineraryItem.ItemType itemType2 = itineraryItem3 != null ? itineraryItem3.getItemType() : null;
                            ItineraryItem.ItemType itemType3 = ItineraryItem.ItemType.NON_STANDARD;
                            boolean z4 = true;
                            Boolean boolValueOf = Boolean.valueOf((itemType2 == itemType3 && RecommenderItineraryUtils.INSTANCE.isDateTimeRangeAllDay(itineraryItem3, this.this$0.getTime(), this.this$0.getCrashHelper())) || (itineraryItem3 != null && (vqPosition3 = itineraryItem3.getVqPosition()) != null && (boardingGroup2 = vqPosition3.getBoardingGroup()) != null && boardingGroup2.intValue() == 0));
                            UIRecommenderItem uIRecommenderItem2 = ((RecommenderGenieCardDataModelImpl) t2).get_uiRecommenderItem();
                            ItineraryItem itineraryItem4 = uIRecommenderItem2 != null ? uIRecommenderItem2.getItineraryItem() : null;
                            boolean z5 = (itineraryItem4 != null ? itineraryItem4.getItemType() : null) == itemType3 && RecommenderItineraryUtils.INSTANCE.isDateTimeRangeAllDay(itineraryItem4, this.this$0.getTime(), this.this$0.getCrashHelper());
                            boolean z6 = (itineraryItem4 == null || (vqPosition2 = itineraryItem4.getVqPosition()) == null || (boardingGroup = vqPosition2.getBoardingGroup()) == null || boardingGroup.intValue() != 0) ? false : true;
                            if (!z5 && !z6) {
                                z4 = false;
                            }
                            return ComparisonsKt.compareValues(boolValueOf, Boolean.valueOf(z4));
                        }
                    }));
                    addRACard(itineraryItemAdapterTransformer, arrayList);
                    this._cards = CollectionsKt.toMutableList(CollectionsKt.take(arrayList, i3));
                    updateRecommendationCardsSectionTitles();
                }
                if (this.itineraryItems.isEmpty() && !this.recommendedActivities.isEmpty()) {
                    addRACard(itineraryItemAdapterTransformer, arrayList);
                    this._cards = CollectionsKt.toMutableList(CollectionsKt.take(arrayList, i3));
                    updateRecommendationCardsSectionTitles();
                }
                if (this._cards.isEmpty() && !this.recommenderThemer.getBoolean(MerlinBooleanType.IsDownForMaintenance) && !Intrinsics.areEqual(this.dashboardTypeData.getId(), RecommenderConstants.DASHBOARD_NEXT_PLANS_NOT_LOGGED_IN)) {
                    List<UIRecommenderItem> list5 = this.recommendedActivities;
                    ArrayList arrayList8 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                    Iterator<T> it3 = list5.iterator();
                    while (it3.hasNext()) {
                        arrayList8.add(new RecommenderGenieCardDataModelImpl(null, this.context, this.recommenderThemer, this.drawableFolder, this.facilityManager, this.picassoUtils, this.time, this.dateTimeUtils, itineraryItemAdapterTransformer, null, (UIRecommenderItem) it3.next(), this.dashboardTypeData));
                    }
                    if (!arrayList8.isEmpty()) {
                        this._cards.addAll(arrayList8);
                        updateRecommendationCardsSectionTitles();
                    }
                }
                if (this._cards.isEmpty()) {
                    obj = obj3;
                    if (!z3) {
                        RecommenderGenieCardDataModelImpl recommenderGenieCardDataModelImplGenerateOnboardingCard = generateOnboardingCard(dashboardTypeData);
                        this._cards.clear();
                        this._cards.add(recommenderGenieCardDataModelImplGenerateOnboardingCard);
                    }
                } else {
                    List<RecommenderGenieCardDataModelImpl> list6 = this._cards;
                    if ((list6 instanceof Collection) && list6.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator<T> it4 = list6.iterator();
                        i = 0;
                        while (it4.hasNext()) {
                            UIRecommenderItem uiRecommenderItem7 = ((RecommenderGenieCardDataModelImpl) it4.next()).get_uiRecommenderItem();
                            if (uiRecommenderItem7 != null && uiRecommenderItem7.getIsExistingPlanItem() && (i = i + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    List<RecommenderGenieCardDataModelImpl> list7 = this._cards;
                    if ((list7 instanceof Collection) && list7.isEmpty()) {
                        i2 = 0;
                    } else {
                        Iterator<T> it5 = list7.iterator();
                        i2 = 0;
                        while (it5.hasNext()) {
                            if (((RecommenderGenieCardDataModelImpl) it5.next()).get_cardType() == GenieCardType.rightAligned && (i2 = i2 + 1) < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    int i6 = 1;
                    int i7 = 1;
                    int i8 = 0;
                    for (Object obj9 : this._cards) {
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        RecommenderGenieCardDataModelImpl recommenderGenieCardDataModelImpl2 = (RecommenderGenieCardDataModelImpl) obj9;
                        if (recommenderGenieCardDataModelImpl2.get_cardType() == GenieCardType.rightAligned) {
                            obj2 = obj3;
                            recommenderGenieCardDataModelImpl2.updatePlanAccessibility(this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to(obj2, this.recommenderThemer.getString(MerlinStringType.DashboardAccessibilityTotalRecommendationCount, MapsKt.mapOf(new Pair[]{TuplesKt.to(RecommenderThemerConstants.INSTANCE, Integer.valueOf(i6)), TuplesKt.to(RecommenderThemerConstants.TOTAL, Integer.valueOf(i2))})) + recommenderGenieCardDataModelImpl2.get_planAccessibility()))));
                            i6++;
                        } else {
                            obj2 = obj3;
                        }
                        UIRecommenderItem uiRecommenderItem8 = recommenderGenieCardDataModelImpl2.get_uiRecommenderItem();
                        if (uiRecommenderItem8 != null && uiRecommenderItem8.getIsExistingPlanItem()) {
                            recommenderGenieCardDataModelImpl2.updatePlanAccessibility(this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to(obj2, this.recommenderThemer.getString(MerlinStringType.DashboardAccessibilityTotalPlanCount, MapsKt.mapOf(new Pair[]{TuplesKt.to(RecommenderThemerConstants.INSTANCE, Integer.valueOf(i7)), TuplesKt.to(RecommenderThemerConstants.TOTAL, Integer.valueOf(i))})) + recommenderGenieCardDataModelImpl2.get_planAccessibility()))));
                            i7++;
                        }
                        i8 = i9;
                        obj3 = obj2;
                    }
                    obj = obj3;
                }
                logCardDetails(dashboardTypeData.getTitle(), this._cards, false);
            } else {
                if (!z3) {
                    this._cards.add(generateOnboardingCard(dashboardTypeData));
                }
                obj = RecommenderThemerConstants.TEXT;
            }
            this.dashboardAnalyticsDataProvider = new DashboardAnalyticsDataProvider(this.recommenderThemer, this._cards);
            for (RecommenderGenieCardDataModelImpl recommenderGenieCardDataModelImpl3 : this._cards) {
                configureAnalytics(dashboardTypeData, recommenderGenieCardDataModelImpl3, recommenderGenieCardDataModelImpl3.get_isOnboardingCard());
            }
            List<RecommenderGenieCardDataModelImpl> list8 = this._cards;
            ArrayList arrayList9 = new ArrayList();
            for (RecommenderGenieCardDataModelImpl recommenderGenieCardDataModelImpl4 : list8) {
                Map<String, String> map3 = recommenderGenieCardDataModelImpl4.get_moduleDeeplinkAnalyticsData$recommender_lib_release();
                if (map3 == null && (map3 = recommenderGenieCardDataModelImpl4.get_primaryCTAAnalyticsData$recommender_lib_release()) == null) {
                    map3 = recommenderGenieCardDataModelImpl4.get_secondaryCTAAnalyticsData$recommender_lib_release();
                }
                String str4 = str3;
                String str5 = map3 != null ? map3.get(str4) : null;
                Map<String, String> map4 = recommenderGenieCardDataModelImpl4.get_footerCTAAnalyticsData$recommender_lib_release();
                CollectionsKt.addAll(arrayList9, CollectionsKt.listOfNotNull(new String[]{str5, map4 != null ? map4.get(str4) : null}));
                str3 = str4;
            }
            ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList9, 10));
            Iterator it6 = arrayList9.iterator();
            while (it6.hasNext()) {
                arrayList10.add(StringsKt.removePrefix((String) it6.next(), this.recommenderModuleIndex + RecommenderConstants.COLON));
            }
            this._analyticsSListValues = arrayList10;
            String str6 = this._title;
            if (str6 != null) {
                this._titleAccessibility = this.recommenderThemer.getString(MerlinStringType.CommonAccessibilityHeading, MapsKt.mapOf(TuplesKt.to(obj, this._cards.isEmpty() ? str6 : str6 + ", " + this.recommenderThemer.getString(MerlinStringType.DashboardAccessibilityPlanCount, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.COUNT, Integer.valueOf(this._cards.size())))))));
                Unit unit6 = Unit.INSTANCE;
            }
        }
    }

    private final void addRACard(ItineraryItemAdapterTransformer transformer, List<RecommenderGenieCardDataModelImpl> cardDataModels) {
        List<UIRecommenderItem> list;
        Iterator<RecommenderGenieCardDataModelImpl> it = cardDataModels.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            UIRecommenderItem uiRecommenderItem = it.next().get_uiRecommenderItem();
            if (Intrinsics.areEqual(uiRecommenderItem != null ? uiRecommenderItem.getItemType() : null, ItineraryItem.ItemType.PP.getValue())) {
                break;
            } else {
                i++;
            }
        }
        if (this.recommenderThemer.getBoolean(MerlinBooleanType.IsDownForMaintenance) || (list = this.recommendedActivities) == null) {
            return;
        }
        List<UIRecommenderItem> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList.add(new RecommenderGenieCardDataModelImpl(null, this.context, this.recommenderThemer, this.drawableFolder, this.facilityManager, this.picassoUtils, this.time, this.dateTimeUtils, transformer, null, (UIRecommenderItem) it2.next(), this.dashboardTypeData));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        cardDataModels.addAll(i != -1 ? i + 1 : 0, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x007f A[LOOP:2: B:29:0x0079->B:31:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0047 A[SYNTHETIC] */
    private final List<Guest> buildGuestList(ItineraryItem itineraryItem, List<? extends ILinkedGuest> linkedGuests) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        boolean zContains;
        String[] guestIds;
        String[] guestIds2;
        ArrayList arrayList3 = null;
        if (itineraryItem == null || (guestIds2 = itineraryItem.getGuestIds()) == null) {
            if (linkedGuests != null) {
                arrayList = new ArrayList();
                while (r8.hasNext()) {
                    ILinkedGuest iLinkedGuest = (ILinkedGuest) obj;
                    if (itineraryItem != null || (guestIds = itineraryItem.getGuestIds()) == null) {
                        zContains = false;
                    } else {
                        zContains = ArraysKt.contains(guestIds, iLinkedGuest.getGuestId());
                    }
                    if (zContains) {
                        arrayList.add(obj);
                    }
                }
                arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(toGuest((ILinkedGuest) it.next()));
                }
                arrayList3 = arrayList2;
            }
        } else if (guestIds2.length == 0) {
            if (linkedGuests != null) {
                List<? extends ILinkedGuest> list = linkedGuests;
                arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(toGuest((ILinkedGuest) it2.next()));
                }
            }
        } else if (linkedGuests != null) {
            arrayList = new ArrayList();
            for (Object obj : linkedGuests) {
                ILinkedGuest iLinkedGuest2 = (ILinkedGuest) obj;
                if (itineraryItem != null) {
                    zContains = false;
                } else {
                    zContains = false;
                }
                if (zContains) {
                    arrayList.add(obj);
                }
            }
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(toGuest((ILinkedGuest) it.next()));
            }
            arrayList3 = arrayList2;
        }
        return arrayList3 == null ? CollectionsKt.emptyList() : arrayList3;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    /* JADX WARN: Code duplicated, block: B:82:0x018a  */
    private final void completeSlistbuilderWitouthOrder(SList1.Builder sList1, RecommenderGenieCardDataModelImpl card, UIRecommenderItem uiRecommenderItem) throws NoWhenBranchMatchedException {
        String string;
        ItineraryItem itineraryItem;
        String str;
        String str2;
        List listSplit$default;
        String strSubstringAfter$default;
        List listEmptyList;
        String str3;
        List listSplit$default2;
        Object next;
        int iIntValue;
        this.analyticsSListSubOrder++;
        if (this.viewModel.isPreArrival$recommender_lib_release()) {
            String recommendedActivityType = uiRecommenderItem != null ? uiRecommenderItem.getRecommendedActivityType() : null;
            if (recommendedActivityType == null || recommendedActivityType.length() == 0) {
                string = SList1.SECTION_FUTURE_PLANS;
            } else {
                string = this.recommenderThemer.getString(MerlinStringType.ItineraryAnalyticsRecommendationSection);
            }
        } else {
            string = this.recommenderThemer.getString(MerlinStringType.ItineraryAnalyticsRecommendationSection);
        }
        if (uiRecommenderItem == null || (itineraryItem = uiRecommenderItem.getItineraryItem()) == null) {
            sList1.oneSourceId("multiple");
        } else {
            String types = sList1.getTypes();
            if (Intrinsics.areEqual(types, SList1.ItinerarySListType.RES.getValue())) {
                str = "Resort Stay";
            } else if (Intrinsics.areEqual(types, SList1.ItinerarySListType.TSR.getValue()) || Intrinsics.areEqual(types, SList1.ItinerarySListType.MO.getValue())) {
                str = "Dining";
            } else if (Intrinsics.areEqual(types, SList1.ItinerarySListType.PR.getValue())) {
                str = "Park Reservation";
            } else if (Intrinsics.areEqual(types, SList1.ItinerarySListType.DPP.getValue())) {
                str = "Park Pass";
            } else if (Intrinsics.areEqual(types, SList1.ItinerarySListType.LL.getValue()) || Intrinsics.areEqual(types, SList1.ItinerarySListType.EA.getValue()) || Intrinsics.areEqual(types, SList1.ItinerarySListType.NSFP.getValue()) || Intrinsics.areEqual(types, SList1.ItinerarySListType.EEXP.getValue())) {
                str = "Experience";
            } else if (Intrinsics.areEqual(types, SList1.ItinerarySListType.AUDIO_TOUR.getValue())) {
                str = "Audio Tour";
            } else {
                str = Intrinsics.areEqual(types, SList1.ItinerarySListType.VQ.getValue()) ? "VQ" : "";
            }
            if (Intrinsics.areEqual(itineraryItem.getMultipleExperiences(), Boolean.TRUE)) {
                str2 = "multiple";
            } else {
                String experienceId = itineraryItem.getExperienceId();
                str2 = (experienceId == null || (listSplit$default = StringsKt.split$default(experienceId, new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null)) == null) ? null : (String) listSplit$default.get(0);
            }
            if (itineraryItem.isExistingPlanItem()) {
                string = StringsKt.removeSuffix(((Object) this.recommenderThemer.getString(MerlinStringType.ItineraryAnalyticsBookedSection)) + RecommenderConstants.SPACE + str, RecommenderConstants.SPACE);
            }
            Integer waitTime = itineraryItem.getWaitTime();
            Integer numValueOf = (waitTime == null || (iIntValue = waitTime.intValue()) <= 0) ? null : Integer.valueOf(iIntValue);
            String startingAtPrice = itineraryItem.getStartingAtPrice();
            if (startingAtPrice == null || (listSplit$default2 = StringsKt.split$default(startingAtPrice, new String[]{RecommenderConstants.SPACE, RecommenderConstants.SLASH}, false, 0, 6, (Object) null)) == null) {
                strSubstringAfter$default = null;
            } else {
                Iterator it = listSplit$default2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    String str4 = (String) next;
                    if (StringsKt.contains$default(str4, RecommenderConstants.DOLLAR_SYMBOL, false, 2, (Object) null) && StringsKt.toFloatOrNull(StringsKt.substringAfter$default(str4, RecommenderConstants.DOLLAR_SYMBOL, (String) null, 2, (Object) null)) != null) {
                        break;
                    }
                }
                String str5 = (String) next;
                if (str5 != null) {
                    strSubstringAfter$default = StringsKt.substringAfter$default(str5, RecommenderConstants.DOLLAR_SYMBOL, (String) null, 2, (Object) null);
                } else {
                    strSubstringAfter$default = null;
                }
            }
            List<String> selectedMustDosIds = this.viewModel.getSelectedMustDosIds();
            if (selectedMustDosIds == null || (listEmptyList = CollectionsKt.toList(selectedMustDosIds)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (CollectionsKt.contains(listEmptyList, itineraryItem.getExperienceId())) {
                str3 = "Y";
            } else {
                Object value = this.viewModel.hasOnboarded$recommender_lib_release().getValue();
                Boolean bool = Boolean.TRUE;
                str3 = (Intrinsics.areEqual(value, bool) || Intrinsics.areEqual(this.viewModel.itineraryHasAllMustDos$recommender_lib_release().getValue(), bool)) ? "N" : "";
            }
            Resort resort = itineraryItem.getResort();
            String str6 = (Intrinsics.areEqual(resort != null ? resort.getCheckInStatus() : null, ResortCheckInStatus.BOOKED.getValue()) || itineraryItem.isExistingPlanItem()) ? "Y" : "N";
            if (Intrinsics.areEqual(itineraryItem.getMultipleExperiences(), Boolean.TRUE)) {
                String upperCase = "multiple".toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                sList1.type(upperCase);
            }
            sList1.oneSourceId(str2);
            sList1.mustDo(str3);
            sList1.bookedEntitlementStatus(str6);
            sList1.waitTime(numValueOf);
            sList1.reservationCreationTime("");
            if (strSubstringAfter$default != null) {
                sList1.displayPrice(strSubstringAfter$default);
            }
        }
        List<? extends ILinkedGuest> list = (List) this.viewModel.linkedGuests$recommender_lib_release().getValue();
        String sListPartyInfo = getAnalyticsUtils().formatSListPartyInfo(buildGuestList(uiRecommenderItem != null ? uiRecommenderItem.getItineraryItem() : null, list), this.viewModel.getPrimaryGuestId(list));
        String recommendedActivityType2 = uiRecommenderItem != null ? uiRecommenderItem.getRecommendedActivityType() : null;
        if (recommendedActivityType2 == null || recommendedActivityType2.length() == 0) {
            sList1.segmentation(SList1.SEGMENTATION_ALL);
        } else {
            sList1.type(RecommenderRACardAnalyticsConstants.RA_TYPE + (uiRecommenderItem != null ? uiRecommenderItem.getRecommendedActivityType() : null));
        }
        sList1.moduleTitle(card.get_header());
        sList1.subOrder(Integer.valueOf(this.analyticsSListSubOrder));
        sList1.section(string);
        sList1.partySizeMakeupData(sListPartyInfo);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:127:0x0215  */
    /* JADX WARN: Code duplicated, block: B:129:0x021b  */
    /* JADX WARN: Code duplicated, block: B:136:0x0237  */
    /* JADX WARN: Code duplicated, block: B:137:0x023c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0243  */
    /* JADX WARN: Code duplicated, block: B:141:0x024a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0255  */
    /* JADX WARN: Code duplicated, block: B:145:0x0260  */
    /* JADX WARN: Code duplicated, block: B:147:0x026d  */
    /* JADX WARN: Code duplicated, block: B:149:0x027f  */
    /* JADX WARN: Code duplicated, block: B:152:0x02af  */
    /* JADX WARN: Code duplicated, block: B:156:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:158:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:165:0x02d6 A[PHI: r14
  0x02d6: PHI (r14v13 java.lang.String) = (r14v10 java.lang.String), (r14v11 java.lang.String), (r14v14 java.lang.String) binds: [B:170:0x02e5, B:173:0x02ed, B:163:0x02d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:177:0x0305  */
    /* JADX WARN: Code duplicated, block: B:179:0x0308  */
    /* JADX WARN: Code duplicated, block: B:182:0x0314  */
    /* JADX WARN: Code duplicated, block: B:183:0x0319  */
    /* JADX WARN: Code duplicated, block: B:186:0x0320  */
    private final void configureAnalytics(DashboardTypeData data, RecommenderGenieCardDataModelImpl card, boolean isOnboardingCard) throws NoWhenBranchMatchedException {
        DashboardAnalyticsDataProvider dashboardAnalyticsDataProvider;
        Object obj;
        RecommenderGenieCardDataModelImpl recommenderGenieCardDataModelImpl;
        Object obj2;
        SList1.Builder builder;
        String str;
        List<SList1.Builder> sListItems;
        EAExperience upsell;
        Object objValueOf;
        List<SList1.Builder> sListItems2;
        Date startDate;
        Date dateW;
        String strReplace$default;
        ItineraryItem itineraryItem;
        String startTime;
        String str2;
        String itemType;
        Map<String, String> analyticsContext;
        Map<String, String> analyticsContext2;
        String str3;
        String footerDescription;
        UIRecommenderItem uIRecommenderItem;
        DashboardAnalyticsDataProvider dashboardAnalyticsDataProvider2 = this.dashboardAnalyticsDataProvider;
        if (dashboardAnalyticsDataProvider2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dashboardAnalyticsDataProvider");
            dashboardAnalyticsDataProvider = null;
        } else {
            dashboardAnalyticsDataProvider = dashboardAnalyticsDataProvider2;
        }
        CardAnalyticsDataProvider cardAnalyticsDataProvider = new CardAnalyticsDataProvider(card, dashboardAnalyticsDataProvider, this.recommenderThemer, this.viewModel, this.hasOnboarded);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str4 = this.hasOnboarded ? "Onboarded" : "NotOnboarded";
        String string = this.recommenderThemer.getString(MerlinStringType.DashboardNextPlansAnalyticsSubCardClickAction);
        UIRecommenderItem uIRecommenderItem2 = card.get_uiRecommenderItem$recommender_lib_release();
        String itemType2 = ((uIRecommenderItem2 != null ? uIRecommenderItem2.getItemType() : null) == null || (uIRecommenderItem = card.get_uiRecommenderItem$recommender_lib_release()) == null) ? null : uIRecommenderItem.getItemType();
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (itemType2 == null) {
            itemType2 = "";
        }
        ItineraryPlanTypeData itineraryPlanType = recommenderThemer.getItineraryPlanType(itemType2);
        linkedHashMap.put("link.category", "Dashboard");
        String title = card.get_title();
        linkedHashMap.put("page.detailname", title != null ? title : "");
        String backgroundImageUrl = card.get_backgroundImageUrl();
        if (backgroundImageUrl != null) {
            linkedHashMap.put("assetid", StringsKt.substringAfterLast$default(backgroundImageUrl, RecommenderConstants.SLASH, (String) null, 2, (Object) null));
            Unit unit = Unit.INSTANCE;
        }
        String str5 = str4;
        if (isOnboardingCard) {
            obj = "search.date";
            String onboardingAnalyticsContentId = data.getOnboardingAnalyticsContentId();
            if (onboardingAnalyticsContentId != null) {
                linkedHashMap.put("contentid", onboardingAnalyticsContentId);
                recommenderGenieCardDataModelImpl = card;
                recommenderGenieCardDataModelImpl.set_dynamicModuleId$recommender_lib_release(onboardingAnalyticsContentId);
                Unit unit2 = Unit.INSTANCE;
            } else {
                recommenderGenieCardDataModelImpl = card;
            }
            recommenderGenieCardDataModelImpl.set_analyticsListValue$recommender_lib_release(S_LIST_MY_GENIE_DAY_ALL);
            linkedHashMap.put("status", this.recommenderThemer.getString(MerlinStringType.DashboardNextPlansGEXPStatusFormat, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.ONBOARDING_STATUS, str5))));
            obj2 = "s.list1";
            linkedHashMap.put(obj2, this.recommenderThemer.getString(MerlinStringType.DashboardNextPlansSListFormat, MapsKt.mapOf(new Pair[]{TuplesKt.to(RecommenderThemerConstants.MODULE_TYPE, RecommenderThemerConstants.MY_GENIE_DAY), TuplesKt.to(RecommenderThemerConstants.MODULE_TITLE, RecommenderThemerConstants.MY_GENIE_DAY)})));
            linkedHashMap.put("booking.window", StringUtils.STRING_ZERO);
            String str6 = new SimpleDateFormat("MM/dd/yyyy", Locale.getDefault()).format(new Date());
            Intrinsics.checkNotNull(str6);
            linkedHashMap.put("booking.date", str6);
        } else {
            if (itineraryPlanType != null) {
                linkedHashMap.put("contentid", itineraryPlanType.getDashboardAnalyticsContentId());
                card.set_dynamicModuleId$recommender_lib_release(itineraryPlanType.getDashboardAnalyticsContentId());
                String dashboardAnalyticsModuleTitle = itineraryPlanType.getDashboardAnalyticsModuleTitle();
                card.set_analyticsListValue$recommender_lib_release(S_LIST_MY_GENIE_DAY_ALL);
            }
            String status = cardAnalyticsDataProvider.getStatus();
            String contentId = cardAnalyticsDataProvider.getContentId();
            String moduleContext = cardAnalyticsDataProvider.getModuleContext();
            String park = cardAnalyticsDataProvider.getPark();
            if (contentId != null) {
            }
            if (moduleContext != null) {
            }
            if (park != null) {
                UIRecommenderItem uiRecommenderItem = card.get_uiRecommenderItem();
                if (!Intrinsics.areEqual(uiRecommenderItem != null ? uiRecommenderItem.getItemType() : null, "PP")) {
                    linkedHashMap.put("park", park);
                }
                Unit unit3 = Unit.INSTANCE;
            }
            UIRecommenderItem uiRecommenderItem2 = card.get_uiRecommenderItem();
            if (StringsKt.equals(uiRecommenderItem2 != null ? uiRecommenderItem2.getItemType() : null, "VQ", true) && (footerDescription = card.get_footerDescription()) != null) {
                ItineraryItem itineraryItem2 = card.getItineraryItem();
                if ((itineraryItem2 != null ? itineraryItem2.getUpsell() : null) == null) {
                    linkedHashMap.put("alert.message", footerDescription);
                }
                Unit unit4 = Unit.INSTANCE;
            }
            String thumbnailUrl = card.get_thumbnailUrl();
            if (thumbnailUrl != null) {
            }
            linkedHashMap.put("status", status);
            linkedHashMap.put("flow.name", "Homepage");
            UIRecommenderItem uiRecommenderItem3 = card.get_uiRecommenderItem();
            String itemType3 = uiRecommenderItem3 != null ? uiRecommenderItem3.getItemType() : null;
            if (itemType3 != null) {
                switch (itemType3) {
                    case "ENTERTAINMENT":
                    case "FLEX_EA":
                    case "EA":
                    case "MO":
                    case "RA":
                    case "VQ":
                    case "DAS":
                    case "EEC":
                    case "MOR":
                    case "NBI":
                    case "TSR":
                    case "NDRE":
                    case "WUDP":
                    case "EEC_R":
                    case "ATTRACTION":
                    case "NON_STANDARD":
                    case "DINE_PACKAGE":
                        UIRecommenderItem uiRecommenderItem4 = card.get_uiRecommenderItem();
                        if (uiRecommenderItem4 != null && (analyticsContext2 = uiRecommenderItem4.getAnalyticsContext()) != null && (str3 = analyticsContext2.get("onesourceid")) != null) {
                        }
                        UIRecommenderItem uiRecommenderItem5 = card.get_uiRecommenderItem();
                        if (uiRecommenderItem5 != null) {
                            startDate = uiRecommenderItem5.getStartDate();
                        } else {
                            startDate = null;
                        }
                        ItineraryItem itineraryItem3 = card.getItineraryItem();
                        if (itineraryItem3 != null) {
                            dateW = ItineraryItemExtensionKt.getStartDate(itineraryItem3, this.time);
                        } else {
                            dateW = null;
                        }
                        int iDaysBetweenTodayAnd = DateTimeUtilsKt.daysBetweenTodayAnd(this.time, dateW);
                        if (iDaysBetweenTodayAnd > 0) {
                        } else {
                            linkedHashMap.put("search.windowdays", StringUtils.STRING_ZERO);
                            Integer numDetermineSearchWindowFromStartDate$recommender_lib_release = getAnalyticsUtils().determineSearchWindowFromStartDate$recommender_lib_release(startDate);
                            if (numDetermineSearchWindowFromStartDate$recommender_lib_release != null) {
                            }
                        }
                        if (dateW == null) {
                            dateW = this.time.w();
                        }
                        DateTimeUtils dateTimeUtils = new DateTimeUtils(this.time);
                        long time = dateW.getTime();
                        TimeZone timeZoneF = this.time.F();
                        Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
                        String serverDate = dateTimeUtils.formatServerDate(time, "MM/dd/yyyy", timeZoneF);
                        obj = "search.date";
                        UIRecommenderItem uiRecommenderItem6 = card.get_uiRecommenderItem();
                        if (uiRecommenderItem6 != null || (analyticsContext = uiRecommenderItem6.getAnalyticsContext()) == null || (strReplace$default = analyticsContext.get("search.time")) == null) {
                            UIRecommenderItem uiRecommenderItem7 = card.get_uiRecommenderItem();
                            if (uiRecommenderItem7 != null || (itineraryItem = uiRecommenderItem7.getItineraryItem()) == null) {
                                strReplace$default = null;
                            } else {
                                DateTimeRange arrivalTimeRange = itineraryItem.getArrivalTimeRange();
                                if (arrivalTimeRange == null || (startTime = arrivalTimeRange.getStartTime()) == null) {
                                    DateTimeRange experienceTimeRange = itineraryItem.getExperienceTimeRange();
                                    startTime = experienceTimeRange != null ? experienceTimeRange.getStartTime() : null;
                                    if (startTime != null) {
                                        str2 = startTime;
                                    } else {
                                        DateTimeRange validDateRange = itineraryItem.getValidDateRange();
                                        if (validDateRange != null) {
                                            startTime = validDateRange.getStartTime();
                                            str2 = startTime;
                                        } else {
                                            str2 = null;
                                        }
                                    }
                                } else {
                                    str2 = startTime;
                                }
                                if (str2 != null) {
                                    strReplace$default = StringsKt.replace$default(str2, RecommenderConstants.SPACE, "", false, 4, (Object) null);
                                } else {
                                    strReplace$default = null;
                                }
                            }
                        }
                        if (strReplace$default != null) {
                        }
                        UIRecommenderItem uiRecommenderItem8 = card.get_uiRecommenderItem();
                        if (uiRecommenderItem8 != null) {
                            itemType = uiRecommenderItem8.getItemType();
                        } else {
                            itemType = null;
                        }
                        if (Intrinsics.areEqual(itemType, "MOR")) {
                            linkedHashMap.remove("status");
                            linkedHashMap.remove("park");
                            linkedHashMap.put("module.context", "recommendation");
                        }
                        break;
                    default:
                        obj = "search.date";
                        break;
                }
            } else {
                obj = "search.date";
            }
            recommenderGenieCardDataModelImpl = card;
            obj2 = "s.list1";
        }
        UIRecommenderItem uiRecommenderItem9 = recommenderGenieCardDataModelImpl.get_uiRecommenderItem();
        if (uiRecommenderItem9 == null || (sListItems2 = uiRecommenderItem9.getSListItems()) == null || (builder = sListItems2.get(0)) == null) {
            builder = new SList1.Builder();
        }
        completeSlistbuilderWitouthOrder(builder, recommenderGenieCardDataModelImpl, recommenderGenieCardDataModelImpl.get_uiRecommenderItem());
        UIRecommenderItem uiRecommenderItem10 = recommenderGenieCardDataModelImpl.get_uiRecommenderItem();
        String recommendedActivityType = uiRecommenderItem10 != null ? uiRecommenderItem10.getRecommendedActivityType() : null;
        if (recommendedActivityType != null && recommendedActivityType.length() != 0) {
            this._cardStateAnalytics = builder.build().toString();
        }
        linkedHashMap.put(obj2, builder.order(Integer.valueOf(this.recommenderModuleIndex)).build().toString());
        if (recommenderGenieCardDataModelImpl.get_moduleDeeplink() != null) {
            linkedHashMap.put("link.type", this.recommenderThemer.getString(MerlinStringType.DashboardNextPlansLinkTypeContent));
            str = string;
            recommenderGenieCardDataModelImpl.set_moduleDeeplinkAnalyticsAction$recommender_lib_release(str);
            recommenderGenieCardDataModelImpl.set_moduleDeeplinkAnalyticsData$recommender_lib_release(MapsKt.toMutableMap(linkedHashMap));
            Unit unit5 = Unit.INSTANCE;
        } else {
            str = string;
        }
        if (recommenderGenieCardDataModelImpl.get_primaryCTADeeplink() != null) {
            linkedHashMap.put("link.type", this.recommenderThemer.getString(MerlinStringType.DashboardNextPlansLinkTypePrimaryButton) + recommenderGenieCardDataModelImpl.get_primaryCTATitle());
            recommenderGenieCardDataModelImpl.set_primaryCTAAnalyticsAction$recommender_lib_release(str);
            recommenderGenieCardDataModelImpl.set_primaryCTAAnalyticsData$recommender_lib_release(MapsKt.toMutableMap(linkedHashMap));
            Unit unit6 = Unit.INSTANCE;
        }
        if (recommenderGenieCardDataModelImpl.get_secondaryCTADeeplink() != null) {
            linkedHashMap.put("link.type", this.recommenderThemer.getString(MerlinStringType.DashboardNextPlansLinkTypeSecondaryButton) + recommenderGenieCardDataModelImpl.get_secondaryCTATitle());
            recommenderGenieCardDataModelImpl.set_secondaryCTAAnalyticsAction$recommender_lib_release(str);
            recommenderGenieCardDataModelImpl.set_secondaryCTAAnalyticsData$recommender_lib_release(MapsKt.toMutableMap(linkedHashMap));
            Unit unit7 = Unit.INSTANCE;
        }
        if (recommenderGenieCardDataModelImpl.get_footerCTADeeplink() != null) {
            linkedHashMap.put("link.type", this.recommenderThemer.getString(MerlinStringType.DashboardNextPlansLinkTypeFooterButton) + recommenderGenieCardDataModelImpl.get_footerCTATitle());
            recommenderGenieCardDataModelImpl.set_footerCTAAnalyticsAction$recommender_lib_release(str);
            ItineraryItem itineraryItem4 = recommenderGenieCardDataModelImpl.getItineraryItem();
            if (itineraryItem4 != null && (upsell = itineraryItem4.getUpsell()) != null) {
                String str7 = new SimpleDateFormat("MM/dd/yyyy", Locale.US).format(this.time.w());
                Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                linkedHashMap.put(obj, str7);
                linkedHashMap.put("fastpass.window", StringUtils.STRING_ZERO);
                linkedHashMap.put("contentid", CONTENT_ID_DASHBOARD_MODULE_STAND_BY_UP_SELL);
                ItineraryItem.ItemType itemType4 = recommenderGenieCardDataModelImpl.getItineraryItem().getItemType();
                int i = itemType4 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[itemType4.ordinal()];
                if (i == 1) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("EA");
                    sb.append(RecommenderConstants.SEMI_COLON);
                    sb.append(upsell.getProductId());
                    sb.append(RecommenderConstants.SEMI_COLON);
                    sb.append(StringUtils.STRING_ONE);
                    sb.append(RecommenderConstants.SEMI_COLON);
                    sb.append(upsell.getPricePerPerson());
                    sb.append(RecommenderConstants.SEMI_COLON);
                    sb.append("event223=" + upsell.getPricePerPerson());
                    String string2 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    linkedHashMap.put("&&products", string2);
                    linkedHashMap.put("product.price", String.valueOf(upsell.getPricePerPerson()));
                    Float pricePerPerson = upsell.getPricePerPerson();
                    if (pricePerPerson != null) {
                        float fFloatValue = pricePerPerson.floatValue();
                        String[] guestIds = recommenderGenieCardDataModelImpl.getItineraryItem().getGuestIds();
                        objValueOf = Float.valueOf(fFloatValue * (guestIds != null ? guestIds.length : 0));
                    } else {
                        objValueOf = 0;
                    }
                    linkedHashMap.put("&&events", String.valueOf(objValueOf));
                    linkedHashMap.put("discovery.source", "Dashboard");
                } else if (i != 2) {
                    Unit unit8 = Unit.INSTANCE;
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("EA");
                    sb2.append(RecommenderConstants.SEMI_COLON);
                    sb2.append(upsell.getProductId());
                    sb2.append(RecommenderConstants.SEMI_COLON);
                    sb2.append(StringUtils.STRING_ONE);
                    sb2.append(RecommenderConstants.SEMI_COLON);
                    sb2.append(upsell.getPricePerPerson());
                    sb2.append(RecommenderConstants.SEMI_COLON);
                    sb2.append("event223=" + upsell.getPricePerPerson());
                    String string3 = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    linkedHashMap.put("&&products", string3);
                    linkedHashMap.put("&&events", EVENT_223);
                    linkedHashMap.put("discovery.source", DISCOVERY_SOURCE_HOME_SCREEN);
                }
            }
            UIRecommenderItem uiRecommenderItem11 = recommenderGenieCardDataModelImpl.get_uiRecommenderItem();
            if (uiRecommenderItem11 != null && (sListItems = uiRecommenderItem11.getSListItems()) != null) {
                if (sListItems.size() > 1) {
                    linkedHashMap.put(obj2, getSListString(sListItems.get(1), recommenderGenieCardDataModelImpl, recommenderGenieCardDataModelImpl.get_uiRecommenderItem()));
                }
                Unit unit9 = Unit.INSTANCE;
            }
            recommenderGenieCardDataModelImpl.set_footerCTAAnalyticsData$recommender_lib_release(MapsKt.toMutableMap(linkedHashMap));
            Unit unit10 = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void configureAnalytics$default(RecommenderGenieNextPlanDataModelImpl recommenderGenieNextPlanDataModelImpl, DashboardTypeData dashboardTypeData, RecommenderGenieCardDataModelImpl recommenderGenieCardDataModelImpl, boolean z, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 4) != 0) {
            z = false;
        }
        recommenderGenieNextPlanDataModelImpl.configureAnalytics(dashboardTypeData, recommenderGenieCardDataModelImpl, z);
    }

    private final RecommenderGenieCardDataModelImpl generateOnboardingCard(DashboardTypeData data) {
        RecommenderGenieCardDataModelImpl recommenderGenieCardDataModelImpl = new RecommenderGenieCardDataModelImpl(null, this.context, this.recommenderThemer, this.drawableFolder, this.facilityManager, this.picassoUtils, this.time, this.dateTimeUtils, null, null, null, this.dashboardTypeData, 1792, null);
        recommenderGenieCardDataModelImpl.set_cardType$recommender_lib_release(GenieCardType.onboarding);
        recommenderGenieCardDataModelImpl.set_title$recommender_lib_release(data.getOnboardingTitle());
        Boolean onboardingDarkMode = data.getOnboardingDarkMode();
        if (onboardingDarkMode == null) {
            onboardingDarkMode = Boolean.FALSE;
        }
        recommenderGenieCardDataModelImpl.set_darkMode$recommender_lib_release(onboardingDarkMode);
        recommenderGenieCardDataModelImpl.set_cardId$recommender_lib_release("");
        recommenderGenieCardDataModelImpl.set_minAppVersion$recommender_lib_release(get_minAppVersion());
        recommenderGenieCardDataModelImpl.set_subtitle$recommender_lib_release(data.getOnboardingSubtitle());
        recommenderGenieCardDataModelImpl.set_primaryCTATitle$recommender_lib_release(data.getOnboardingPrimaryCTATitle());
        recommenderGenieCardDataModelImpl.set_secondaryCTATitle$recommender_lib_release(data.getOnboardingSecondaryCTATitle());
        recommenderGenieCardDataModelImpl.set_primaryCTADeeplink$recommender_lib_release(data.getOnboardingPrimaryCTADeeplink());
        recommenderGenieCardDataModelImpl.set_moduleDeeplink$recommender_lib_release(data.getOnboardingPrimaryCTADeeplink());
        recommenderGenieCardDataModelImpl.set_secondaryCTADeeplink$recommender_lib_release(data.getOnboardingSecondaryCTADeeplink());
        String onboardingBackgroundGradientStart = data.getOnboardingBackgroundGradientStart();
        recommenderGenieCardDataModelImpl.set_backgroundGradientStart$recommender_lib_release(onboardingBackgroundGradientStart != null ? RecommenderItineraryUtils.INSTANCE.ensureColorFormat(onboardingBackgroundGradientStart, false) : null);
        String onboardingBackgroundGradientEnd = data.getOnboardingBackgroundGradientEnd();
        recommenderGenieCardDataModelImpl.set_backgroundGradientEnd$recommender_lib_release(onboardingBackgroundGradientEnd != null ? RecommenderItineraryUtils.INSTANCE.ensureColorFormat(onboardingBackgroundGradientEnd, false) : null);
        recommenderGenieCardDataModelImpl.set_backgroundImageType$recommender_lib_release(RecommenderItineraryUtils.INSTANCE.convertIOSImageTypeToAndroid(data.getOnboardingBackgroundImageType()));
        if (Intrinsics.areEqual(data.getOnboardingBackgroundImageType(), MediaType.LOTTIE_URL.getType())) {
            RecommenderThemer recommenderThemer = this.recommenderThemer;
            String onboardingBackgroundImageUrl = data.getOnboardingBackgroundImageUrl();
            recommenderGenieCardDataModelImpl.set_backgroundImageUrl$recommender_lib_release(recommenderThemer.getLottieUrl(onboardingBackgroundImageUrl != null ? onboardingBackgroundImageUrl : ""));
        } else if (Intrinsics.areEqual(data.getOnboardingBackgroundImageType(), MediaType.IMAGE_URL.getType())) {
            RecommenderThemer recommenderThemer2 = this.recommenderThemer;
            String onboardingBackgroundImageUrl2 = data.getOnboardingBackgroundImageUrl();
            recommenderGenieCardDataModelImpl.set_backgroundImageUrl$recommender_lib_release(recommenderThemer2.getImageUrl(onboardingBackgroundImageUrl2 != null ? onboardingBackgroundImageUrl2 : ""));
        }
        recommenderGenieCardDataModelImpl.generatePlanAccessibility();
        recommenderGenieCardDataModelImpl.set_isOnboardingCard$recommender_lib_release(true);
        return recommenderGenieCardDataModelImpl;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getSListString(SList1.Builder sList1, RecommenderGenieCardDataModelImpl card, UIRecommenderItem uiRecommenderItem) throws NoWhenBranchMatchedException {
        completeSlistbuilderWitouthOrder(sList1, card, uiRecommenderItem);
        sList1.order(Integer.valueOf(this.recommenderModuleIndex));
        return sList1.build().toString();
    }

    private final void logCardDetails(String title, List<RecommenderGenieCardDataModelImpl> cards, boolean canOutput) {
        ArrayList arrayList;
        if (canOutput && cards != null) {
            for (RecommenderGenieCardDataModelImpl recommenderGenieCardDataModelImpl : cards) {
                recommenderGenieCardDataModelImpl.get_title();
                recommenderGenieCardDataModelImpl.get_cardType().name();
                recommenderGenieCardDataModelImpl.get_subtitle();
                recommenderGenieCardDataModelImpl.get_analyticsListValue();
                Map<String, String> moduleDeeplinkAnalyticsData = recommenderGenieCardDataModelImpl.getModuleDeeplinkAnalyticsData();
                if (moduleDeeplinkAnalyticsData != null) {
                    arrayList = new ArrayList(moduleDeeplinkAnalyticsData.size());
                    for (Map.Entry<String, String> entry : moduleDeeplinkAnalyticsData.entrySet()) {
                        arrayList.add(((Object) entry.getKey()) + " : " + ((Object) entry.getValue()));
                    }
                } else {
                    arrayList = null;
                }
                recommenderGenieCardDataModelImpl.get_primaryCTAAccessibility();
                recommenderGenieCardDataModelImpl.get_secondaryCTAAccessibility();
                List<GenieDashboardCellCardItemDescription> description = recommenderGenieCardDataModelImpl.getDescription();
                recommenderGenieCardDataModelImpl.get_footerCTAAccessibility();
                Objects.toString(arrayList);
                Objects.toString(description);
            }
        }
    }

    static /* synthetic */ void logCardDetails$default(RecommenderGenieNextPlanDataModelImpl recommenderGenieNextPlanDataModelImpl, String str, List list, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        recommenderGenieNextPlanDataModelImpl.logCardDetails(str, list, z);
    }

    private final void updateRecommendationCardsSectionTitles() {
        int i = 0;
        for (Object obj : this._cards) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RecommenderGenieCardDataModelImpl recommenderGenieCardDataModelImpl = (RecommenderGenieCardDataModelImpl) obj;
            GenieCardType cardType = recommenderGenieCardDataModelImpl.get_cardType();
            GenieCardType genieCardType = GenieCardType.rightAligned;
            if (cardType == genieCardType) {
                RecommenderGenieCardDataModelImpl recommenderGenieCardDataModelImpl2 = (RecommenderGenieCardDataModelImpl) CollectionsKt.getOrNull(this._cards, i - 1);
                RecommenderGenieCardDataModelImpl recommenderGenieCardDataModelImpl3 = (RecommenderGenieCardDataModelImpl) CollectionsKt.getOrNull(this._cards, i2);
                if (recommenderGenieCardDataModelImpl2 == null || recommenderGenieCardDataModelImpl2.get_cardType() == GenieCardType.fullWidth) {
                    if (recommenderGenieCardDataModelImpl3 == null || recommenderGenieCardDataModelImpl3.get_cardType() != genieCardType) {
                        recommenderGenieCardDataModelImpl.updateSectionTitle(this.recommenderThemer.getString(MerlinStringType.ItineraryRecommendationSingleHeader));
                        recommenderGenieCardDataModelImpl.addSectionFooter(this.recommenderThemer.getString(MerlinStringType.ItineraryRecommendationsDisclaimerFooterSingularText));
                    } else {
                        recommenderGenieCardDataModelImpl.updateSectionTitle(this.recommenderThemer.getString(MerlinStringType.ItineraryRecommendationMultipleHeader, MapsKt.mapOf(TuplesKt.to(RecommenderThemerConstants.COUNT, Integer.valueOf(i2)))));
                    }
                } else if (recommenderGenieCardDataModelImpl3 == null || recommenderGenieCardDataModelImpl3.get_cardType() != genieCardType) {
                    recommenderGenieCardDataModelImpl.addSectionFooter(this.recommenderThemer.getString(MerlinStringType.ItineraryRecommendationsDisclaimerFooterText));
                }
            }
            i = i2;
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    public Map<String, String> getAnalyticsListData() {
        Map<String, String> map = this._analyticsListData;
        if (map != null) {
            return MapsKt.toMap(map);
        }
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    public List<String> getAnalyticsSListValues() {
        return this._analyticsSListValues;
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
        return this.appVersionUtils;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getBackgroundGradientEnd, reason: from getter */
    public String get_backgroundGradientEnd() {
        return this._backgroundGradientEnd;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getBackgroundGradientStart, reason: from getter */
    public String get_backgroundGradientStart() {
        return this._backgroundGradientStart;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getBottomBackgroundImageType, reason: from getter */
    public String get_bottomBackgroundImageType() {
        return this._bottomBackgroundImageType;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getBottomBackgroundImageUrl, reason: from getter */
    public String get_bottomBackgroundImageUrl() {
        return this._bottomBackgroundImageUrl;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getCardStateAnalytics, reason: from getter */
    public String get_cardStateAnalytics() {
        return this._cardStateAnalytics;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @NotNull
    public List<RecommenderGenieCardDataModel> getCards() {
        return CollectionsKt.toMutableList(this._cards);
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final o getCrashHelper() {
        return this.crashHelper;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @NotNull
    public Boolean getDarkMode() {
        return Boolean.valueOf(this._darkMode);
    }

    @Nullable
    public final DashboardTypeData getDashboardTypeData() {
        return this.dashboardTypeData;
    }

    @NotNull
    public final String getDrawableFolder() {
        return this.drawableFolder;
    }

    @NotNull
    public final FacilityManager getFacilityManager() {
        return this.facilityManager;
    }

    public final boolean getHasOnboarded() {
        return this.hasOnboarded;
    }

    @NotNull
    public final List<ItineraryItem> getItineraryItems() {
        return this.itineraryItems;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getMiddleBackgroundImageType, reason: from getter */
    public String get_middleBackgroundImageType() {
        return this._middleBackgroundImageType;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getMiddleBackgroundImageUrl, reason: from getter */
    public String get_middleBackgroundImageUrl() {
        return this._middleBackgroundImageUrl;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @NotNull
    /* JADX INFO: renamed from: getMinAppVersion, reason: from getter */
    public String get_minAppVersion() {
        return this._minAppVersion;
    }

    @NotNull
    public final PicassoUtils getPicassoUtils() {
        return this.picassoUtils;
    }

    @NotNull
    public final List<UIRecommenderItem> getRecommendedActivities() {
        return this.recommendedActivities;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        return this.recommenderThemer;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondardCTAAnalytics, reason: from getter */
    public String get_secondaryCTAAnalytics() {
        return this._secondaryCTAAnalytics;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondaryCTAAccessibilty, reason: from getter */
    public String get_secondaryCTAAccessibility() {
        return this._secondaryCTAAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    public Map<String, String> getSecondaryCTAAnalyticsData() {
        return this._secondaryCTAAnalyticsData;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondaryCTADeeplink, reason: from getter */
    public String get_secondaryCTADeeplink() {
        return this._secondaryCTADeeplink;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getSecondaryCTATitle, reason: from getter */
    public String get_secondaryCTATitle() {
        return this._secondaryCTATitle;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getSubtitle, reason: from getter */
    public String get_subtitle() {
        return this._subtitle;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getSubtitleAccessibility, reason: from getter */
    public String get_subtitleAccessibility() {
        return this._subtitleAccessibility;
    }

    @NotNull
    public final x getTime() {
        return this.time;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getTitle, reason: from getter */
    public String get_title() {
        return this._title;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getTitleAccessibility, reason: from getter */
    public String get_titleAccessibility() {
        return this._titleAccessibility;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getTopBackgroundImageType, reason: from getter */
    public String get_topBackgroundImageType() {
        return this._topBackgroundImageType;
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel
    @Nullable
    /* JADX INFO: renamed from: getTopBackgroundImageUrl, reason: from getter */
    public String get_topBackgroundImageUrl() {
        return this._topBackgroundImageUrl;
    }

    @NotNull
    public final OldOnboardingViewModel getViewModel() {
        return this.viewModel;
    }

    /* JADX INFO: renamed from: isLoggedIn, reason: from getter */
    public final boolean getIsLoggedIn() {
        return this.isLoggedIn;
    }

    public final void setAnalyticsUtils(@NotNull AnalyticsUtils analyticsUtils) {
        Intrinsics.checkNotNullParameter(analyticsUtils, "<set-?>");
        this.analyticsUtils = analyticsUtils;
    }

    @NotNull
    public final Guest toGuest(@NotNull ILinkedGuest linkedGuest) {
        String firstName;
        String lastName;
        Intrinsics.checkNotNullParameter(linkedGuest, "linkedGuest");
        Guest.Builder builderGuestId = new Guest.Builder().guestId(linkedGuest.getGuestId());
        GuestName guestName = linkedGuest.getGuestName();
        String str = "";
        if (guestName == null || (firstName = guestName.getFirstName()) == null) {
            firstName = "";
        }
        Guest.Builder builderFirstName = builderGuestId.firstName(firstName);
        GuestName guestName2 = linkedGuest.getGuestName();
        if (guestName2 != null && (lastName = guestName2.getLastName()) != null) {
            str = lastName;
        }
        Guest.Builder builderLastName = builderFirstName.lastName(str);
        ILinkedGuest.Type type = linkedGuest.getType();
        Guest.Builder builderGuestType = builderLastName.guestType(type != null ? type.getValue() : null);
        String age = linkedGuest.getAge();
        if (age != null) {
            String strVerifyAgeString = StringUtils.verifyAgeString(age);
            builderGuestType.ageGroup(strVerifyAgeString);
            try {
                builderGuestType.age(Integer.parseInt(StringsKt.removeSuffix(strVerifyAgeString, "+")));
            } catch (Exception unused) {
                builderGuestType.age(0);
            }
        }
        Guest guestBuild = builderGuestType.build();
        Intrinsics.checkNotNullExpressionValue(guestBuild, "build(...)");
        return guestBuild;
    }
}
