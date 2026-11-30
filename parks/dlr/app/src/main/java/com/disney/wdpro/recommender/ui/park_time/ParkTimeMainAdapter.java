package com.disney.wdpro.recommender.ui.park_time;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.collection.m1;
import androidx.fragment.app.r;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryDefaultParkHoursData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkHeaderData;
import com.disney.wdpro.recommender.core.analytics.onboarding.SelectParkAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.Slider;
import com.disney.wdpro.recommender.core.interfaces.ParkTimeActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import com.disney.wdpro.recommender.core.utils.DateTimeUtilsKt;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.domain.park_hopping_hours.model.ParkHoppingHours;
import com.disney.wdpro.recommender.domain.park_hopping_hours.usecase.RecommenderParkHoppingHoursUseCase;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.ui.common.SectionHeaderAdapter;
import com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.sticky_header.l;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000Ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u00052\u00020\u00062\u00020\u00072\u00020\bB\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!J'\u0010$\u001a\u0004\u0018\u00010\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020(2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001fH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001cH\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020(2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b/\u00100J'\u00103\u001a\u0002022\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b3\u00104J!\u00107\u001a\u00020(2\u0006\u00105\u001a\u0002022\b\b\u0002\u00106\u001a\u00020\u0015H\u0002¢\u0006\u0004\b7\u00108J\u0019\u0010:\u001a\u00020(2\b\b\u0002\u00109\u001a\u00020\u0015H\u0002¢\u0006\u0004\b:\u0010;J+\u0010?\u001a\u00020(2\b\u0010=\u001a\u0004\u0018\u00010<2\b\u0010>\u001a\u0004\u0018\u00010\u001a2\u0006\u00106\u001a\u00020\u0015H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020(H\u0002¢\u0006\u0004\bA\u0010BJ\u0013\u0010C\u001a\u00020\u001a*\u00020\u001aH\u0002¢\u0006\u0004\bC\u0010DJ3\u0010I\u001a\u00020(2\u0006\u0010E\u001a\u00020\u001a2\b\u0010F\u001a\u0004\u0018\u00010\u001a2\b\u0010G\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010H\u001a\u00020\u0015¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020(H\u0007¢\u0006\u0004\bK\u0010BJ\u0015\u0010L\u001a\u00020(2\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\bL\u0010MJ\u0015\u0010N\u001a\u00020(2\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\bN\u0010MJ\u0015\u0010O\u001a\u00020(2\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\bO\u0010MJ\u001d\u0010R\u001a\u00020(2\u0006\u0010P\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020\u000f¢\u0006\u0004\bR\u0010SJ\u001f\u0010V\u001a\u00020\u00022\u0006\u0010U\u001a\u00020T2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\bV\u0010WJ\u001f\u0010Y\u001a\u00020(2\u0006\u0010X\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\bY\u0010ZJ\u001f\u0010\\\u001a\u00020(2\u0006\u0010[\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\\\u0010]J\u001f\u0010^\u001a\u00020(2\u0006\u0010[\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b^\u0010]J\u000f\u0010_\u001a\u00020\u000fH\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\u000fH\u0016¢\u0006\u0004\ba\u0010`J\u0017\u0010b\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\bb\u0010\u0019J\u0017\u0010c\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\bc\u0010\u0019J\u0017\u0010d\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\bd\u0010\u0017J\r\u0010e\u001a\u00020(¢\u0006\u0004\be\u0010BJ\u000f\u0010f\u001a\u00020\u001aH\u0016¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020\u0015H\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010H\u001a\u00020\u0015H\u0016¢\u0006\u0004\bH\u0010iJ\u000f\u0010j\u001a\u00020\u0015H\u0016¢\u0006\u0004\bj\u0010iJ\u0015\u0010k\u001a\u00020(2\u0006\u0010j\u001a\u00020\u0015¢\u0006\u0004\bk\u0010;J\u001f\u0010o\u001a\u00020(2\u0006\u0010X\u001a\u00020l2\u0006\u0010n\u001a\u00020mH\u0016¢\u0006\u0004\bo\u0010pJ\u0019\u0010s\u001a\u00020(2\b\u0010r\u001a\u0004\u0018\u00010qH\u0016¢\u0006\u0004\bs\u0010tJ\u001d\u0010v\u001a\u00020(2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002020uH\u0016¢\u0006\u0004\bv\u0010wJ\u001d\u0010x\u001a\u00020(2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002020uH\u0016¢\u0006\u0004\bx\u0010wJ\u000f\u0010y\u001a\u00020(H\u0016¢\u0006\u0004\by\u0010BJ\r\u0010z\u001a\u00020\u001a¢\u0006\u0004\bz\u0010gJ\u001f\u0010}\u001a\u00020(2\u0006\u0010X\u001a\u00020{2\u0006\u0010n\u001a\u00020|H\u0016¢\u0006\u0004\b}\u0010~J!\u0010\u0081\u0001\u001a\u00020(2\u000f\u0010\u0080\u0001\u001a\n\u0012\u0004\u0012\u00020\u007f\u0018\u00010\u001e¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010\u0083\u0001R*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R*\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R(\u0010>\u001a\u00030\u0092\u00018\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b>\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R*\u0010\u0099\u0001\u001a\u00030\u0098\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R*\u0010 \u0001\u001a\u00030\u009f\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R*\u0010§\u0001\u001a\u00030¦\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b§\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001\"\u0006\b«\u0001\u0010¬\u0001R*\u0010®\u0001\u001a\u00030\u00ad\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R*\u0010µ\u0001\u001a\u00030´\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001\"\u0006\b¹\u0001\u0010º\u0001R*\u0010¼\u0001\u001a\u00030»\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R*\u0010Ã\u0001\u001a\u00030Â\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÃ\u0001\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0006\bÇ\u0001\u0010È\u0001R!\u0010É\u0001\u001a\n\u0012\u0004\u0012\u00020\u007f\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u0017\u0010Ë\u0001\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R-\u0010Î\u0001\u001a\t\u0012\u0004\u0012\u00020\u00110Í\u00018\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÎ\u0001\u0010Ê\u0001\u0012\u0005\bÑ\u0001\u0010B\u001a\u0006\bÏ\u0001\u0010Ð\u0001R\u001f\u0010Ô\u0001\u001a\n\u0012\u0005\u0012\u00030Ó\u00010Ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R\u0018\u0010×\u0001\u001a\u00030Ö\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R\u0017\u0010Ù\u0001\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u0018\u0010Û\u0001\u001a\u00030Ö\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010Ø\u0001R\u0018\u0010Ý\u0001\u001a\u00030Ü\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u0019\u0010ß\u0001\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R\u001c\u0010â\u0001\u001a\u0005\u0018\u00010á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R\u001c\u0010ä\u0001\u001a\u0005\u0018\u00010á\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010ã\u0001R\u001b\u0010å\u0001\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010æ\u0001R\u001b\u0010ç\u0001\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010æ\u0001R\u001c\u0010é\u0001\u001a\u0005\u0018\u00010è\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010ê\u0001R\u0017\u0010ë\u0001\u001a\u00020\u00158\u0002X\u0082D¢\u0006\b\n\u0006\bë\u0001\u0010à\u0001R\u0017\u0010H\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bH\u0010à\u0001R\u0017\u0010j\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bj\u0010à\u0001R\u0019\u0010ì\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bì\u0001\u0010Ì\u0001R\u0019\u0010í\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010Ì\u0001R\u0019\u0010î\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R\u0017\u0010'\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b'\u0010ï\u0001R\u0019\u0010ð\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010ï\u0001R\u0019\u0010ñ\u0001\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ï\u0001R\u001b\u0010ò\u0001\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bò\u0001\u0010ó\u0001R\u001b\u0010ô\u0001\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010ó\u0001R(\u0010õ\u0001\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bõ\u0001\u0010ö\u0001\u001a\u0005\b÷\u0001\u0010g\"\u0006\bø\u0001\u0010ù\u0001R\u0019\u0010F\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bF\u0010ö\u0001R\u0019\u0010G\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bG\u0010ó\u0001R\u001c\u0010û\u0001\u001a\u0005\u0018\u00010ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R$\u0010\u0080\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u001a\u0012\u0007\u0012\u0005\u0018\u00010Ó\u00010ý\u00018F¢\u0006\b\u001a\u0006\bþ\u0001\u0010ÿ\u0001¨\u0006\u0081\u0002"}, d2 = {"Lcom/disney/wdpro/recommender/ui/park_time/ParkTimeMainAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "Lcom/disney/wdpro/support/sticky_header/l;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/ui/park_time/ParkHopHeaderAdapter$ParkHopHeaderActions;", "Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleActions;", "Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkActions;", "Lcom/disney/wdpro/recommender/core/di/Slider$SliderUpdateInterface;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/interfaces/ParkTimeActions;", "actions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/interfaces/ParkTimeActions;)V", "", "viewType", "Lcom/disney/wdpro/commons/adapter/g;", "getStickyHeaderItem", "(I)Lcom/disney/wdpro/commons/adapter/g;", "position", "", "isStickyHeader", "(I)Z", "getStickyHeaderType", "(I)I", "", "facilityId", "Ljava/util/Date;", RecommenderServiceConstants.DATE, "", "", "getHoppingHours", "(Ljava/lang/String;Ljava/util/Date;)Ljava/util/List;", "Lcom/disney/wdpro/facility/model/Schedule;", "parkHours", "getParkHoppingHours", "(Ljava/util/List;Ljava/lang/String;)Lcom/disney/wdpro/facility/model/Schedule;", "proposedStartTime", RecommenderServiceConstants.END_TIME, "", "setStartTime", "(JJ)V", "resolveOperationalDate", "()Ljava/util/Date;", "isOperationalDayOf", "(Ljava/util/Date;)Z", "applyLeftThumbPosition", "(Ljava/lang/String;Ljava/util/Date;)V", "timeDif", "", "calculateSliderLeftPercent", "(Ljava/lang/String;JLjava/util/Date;)F", "percent", "isStartTime", "getTimeDisplayFromSliderPercent", "(FZ)V", "isLeftThumb", "setSliderTime", "(Z)V", "Landroid/view/View;", "accessibilityView", "time", "updateSliderTimeAccessibility", "(Landroid/view/View;Ljava/lang/String;Z)V", "resetSlider", "()V", "ensureFacilityIdFormat", "(Ljava/lang/String;)Ljava/lang/String;", RecommenderServiceConstants.PARK_ID, "lastOnboardedEndDateTime", "operationalDate", "showCurrentParkItem", "updateParkSelection", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Z)V", "dataSetChanged", "itemChanged", "(I)V", "itemRemoved", "itemInserted", "fromPosition", "toPosition", "itemMoved", "(II)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "holder", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;I)V", "viewHolder", "onBindStickyHeaderViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "onBindHeaderViewHolder", "getItemCount", "()I", "getNextHeaderOffset", "getItemViewType", "getHeaderType", "isHeader", "updateList", "getParkName", "()Ljava/lang/String;", "isCustomizingParkHours", "()Z", "hasOnboarded", "setHasOnboarded", "Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewHolder;", "Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewType;", ScanAndGoApiPathConstants.PATH_ITEM, "onSelectParkClicked", "(Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewHolder;Lcom/disney/wdpro/recommender/ui/park_time/SelectParkAdapter$SelectParkViewType;)V", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkHeaderData;", "currentParkHeaderData", "launchParkSelector", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkHeaderData;)V", "", "onLeftThumbUpdate", "([Ljava/lang/Float;)V", "onRightThumbUpdate", "onDrawDimensionsSet", "analyticsTimeRange", "Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleViewHolder;", "Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleViewType;", "onTimePeriodBound", "(Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleViewHolder;Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleViewType;)V", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/model/ParkHoppingHours;", "parkHoppingHours", "setHoppingHours", "(Ljava/util/List;)V", "Lcom/disney/wdpro/recommender/core/interfaces/ParkTimeActions;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getRecommenderThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setRecommenderThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "selectParkAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "getSelectParkAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;", "setSelectParkAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/SelectParkAnalytics;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "getLiveConfigurations", "()Lcom/disney/wdpro/commons/config/LiveConfigurations;", "setLiveConfigurations", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "setDateTimeUtils", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursUseCase;", "parkHoppingHoursUseCase", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursUseCase;", "getParkHoppingHoursUseCase", "()Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursUseCase;", "setParkHoppingHoursUseCase", "(Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursUseCase;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "getViewModel", "()Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "setViewModel", "(Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;)V", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "getParkAppConfiguration", "()Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "setParkAppConfiguration", "(Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "apiParkHoppingHours", "Ljava/util/List;", "nextHeaderOffset", "I", "", "items", "getItems", "()Ljava/util/List;", "getItems$annotations", "Landroidx/collection/m1;", "", "delegateAdapters", "Landroidx/collection/m1;", "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "parkHopHeaderViewItem", "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "parkSelectTimeToggleViewItem", "Lcom/disney/wdpro/recommender/ui/park_time/ParkSelectTimeToggleAdapter$ParkSelectTimeToggleViewType;", "selectParkHeaderViewItem", "Lcom/disney/wdpro/recommender/ui/park_time/SelectNextParkAdapter$SelectNextParkViewType;", "selectNextParkViewItem", "Lcom/disney/wdpro/recommender/ui/park_time/SelectNextParkAdapter$SelectNextParkViewType;", "customizingParkHours", "Z", "Landroid/widget/TextView;", "startTimeText", "Landroid/widget/TextView;", "endTimeText", "startTimeTextAccessibilityView", "Landroid/view/View;", "endTimeTextAccessibilityView", "Lcom/disney/wdpro/recommender/core/di/Slider;", "activeSlider", "Lcom/disney/wdpro/recommender/core/di/Slider;", "useTimeIncrements", "timeSelectIncrements", "minimumTime", RecommenderServiceConstants.START_TIME, "J", "selectedStartTime", "selectedEndTime", "startTimeServer", "Ljava/util/Date;", "endTimeServer", "selectedParkId", "Ljava/lang/String;", "getSelectedParkId", "setSelectedParkId", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facility/model/Facility;", "parkPassPark", "Lcom/disney/wdpro/facility/model/Facility;", "", "getSelectedParkHours", "()Ljava/util/Map;", "selectedParkHours", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkTimeMainAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkTimeMainAdapter.kt\ncom/disney/wdpro/recommender/ui/park_time/ParkTimeMainAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,779:1\n1878#2,3:780\n295#2,2:783\n295#2,2:785\n295#2,2:787\n1563#2:789\n1634#2,3:790\n1563#2:793\n1634#2,3:794\n295#2,2:797\n1563#2:799\n1634#2,3:800\n295#2,2:803\n295#2,2:805\n295#2,2:807\n295#2,2:809\n*S KotlinDebug\n*F\n+ 1 ParkTimeMainAdapter.kt\ncom/disney/wdpro/recommender/ui/park_time/ParkTimeMainAdapter\n*L\n302#1:780,3\n342#1:783,2\n351#1:785,2\n358#1:787,2\n412#1:789\n412#1:790,3\n448#1:793\n448#1:794,3\n469#1:797,2\n480#1:799\n480#1:800,3\n524#1:803,2\n526#1:805,2\n564#1:807,2\n566#1:809,2\n*E\n"})
public final class ParkTimeMainAdapter extends RecyclerView.h<AnimateRecyclerViewHolder> implements l<RecyclerView.g0>, ParkHopHeaderAdapter.ParkHopHeaderActions, ParkSelectTimeToggleAdapter.ParkSelectTimeToggleActions, SelectParkAdapter.SelectParkActions, Slider.SliderUpdateInterface {
    public static final int $stable = 8;

    @NotNull
    private final ParkTimeActions actions;

    @Nullable
    private Slider activeSlider;

    @Nullable
    private List<ParkHoppingHours> apiParkHoppingHours;
    private boolean customizingParkHours;

    @Inject
    public DateTimeUtils dateTimeUtils;

    @NotNull
    private final m1<Object> delegateAdapters;
    private long endTime;

    @Nullable
    private Date endTimeServer;

    @Nullable
    private TextView endTimeText;

    @Nullable
    private View endTimeTextAccessibilityView;

    @Inject
    public FacilityManager facilityManager;
    private boolean hasOnboarded;

    @NotNull
    private final List<g> items;

    @Nullable
    private String lastOnboardedEndDateTime;

    @Inject
    public LiveConfigurations liveConfigurations;
    private int minimumTime;
    private final int nextHeaderOffset;

    @Nullable
    private Date operationalDate;

    @Inject
    public MAParkAppConfiguration parkAppConfiguration;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem parkHopHeaderViewItem;

    @Inject
    public RecommenderParkHoppingHoursUseCase parkHoppingHoursUseCase;

    @Nullable
    private Facility parkPassPark;

    @NotNull
    private final ParkSelectTimeToggleAdapter.ParkSelectTimeToggleViewType parkSelectTimeToggleViewItem;

    @Inject
    public RecommenderThemer recommenderThemer;

    @NotNull
    private final SelectNextParkAdapter.SelectNextParkViewType selectNextParkViewItem;

    @Inject
    public SelectParkAnalytics selectParkAnalytics;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem selectParkHeaderViewItem;
    private long selectedEndTime;

    @NotNull
    private String selectedParkId;
    private long selectedStartTime;
    private boolean showCurrentParkItem;
    private long startTime;

    @Nullable
    private Date startTimeServer;

    @Nullable
    private TextView startTimeText;

    @Nullable
    private View startTimeTextAccessibilityView;

    @Inject
    public x time;
    private int timeSelectIncrements;
    private final boolean useTimeIncrements;

    @NotNull
    private OldOnboardingViewModel viewModel;

    @Inject
    public u1.c viewModelFactory;

    public ParkTimeMainAdapter(@NotNull Context context, @NotNull ParkTimeActions parkTimeActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parkTimeActions, "actions");
        this.actions = parkTimeActions;
        this.nextHeaderOffset = context.getResources().getDimensionPixelOffset(R.dimen.recommender_shadow_height) + context.getResources().getDimensionPixelOffset(R.dimen.recommender_hr_height);
        this.items = new ArrayList();
        m1<Object> m1Var = new m1<>(0, 1, (DefaultConstructorMarker) null);
        this.delegateAdapters = m1Var;
        SectionHeaderAdapter.SectionHeaderViewItem sectionHeaderViewItem = new SectionHeaderAdapter.SectionHeaderViewItem(10050, null, null, null, null, null, 62, null);
        this.parkHopHeaderViewItem = sectionHeaderViewItem;
        ParkSelectTimeToggleAdapter.ParkSelectTimeToggleViewType parkSelectTimeToggleViewType = new ParkSelectTimeToggleAdapter.ParkSelectTimeToggleViewType(this, this);
        this.parkSelectTimeToggleViewItem = parkSelectTimeToggleViewType;
        SectionHeaderAdapter.SectionHeaderViewItem sectionHeaderViewItem2 = new SectionHeaderAdapter.SectionHeaderViewItem(10052, null, null, null, null, null, 62, null);
        this.selectParkHeaderViewItem = sectionHeaderViewItem2;
        this.selectNextParkViewItem = new SelectNextParkAdapter.SelectNextParkViewType(this);
        this.useTimeIncrements = true;
        this.showCurrentParkItem = true;
        this.timeSelectIncrements = 900000;
        this.minimumTime = 14400000;
        this.selectedParkId = "";
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        this.viewModel = v1.f((r) context, getViewModelFactory()).a(OldOnboardingViewModel.class);
        m1Var.k(sectionHeaderViewItem.getViewType(), new ParkHopHeaderAdapter(getRecommenderThemer(), this));
        m1Var.k(parkSelectTimeToggleViewType.getViewType(), new ParkSelectTimeToggleAdapter(getRecommenderThemer()));
        m1Var.k(sectionHeaderViewItem2.getViewType(), new SelectParkHeaderAdapter(getRecommenderThemer()));
        m1Var.k(SelectParkAdapter.SELECT_PARK_VIEW_TYPE, new SelectParkAdapter(context));
        m1Var.k(SelectNextParkAdapter.SELECT_NEXT_PARK_VIEW_TYPE, new SelectNextParkAdapter(context));
        m1Var.k(TimePeriodAdapter.TIME_PERIOD_VIEW_TYPE, new TimePeriodAdapter());
    }

    private final void applyLeftThumbPosition(String facilityId, Date date) {
        long j = this.endTime - this.startTime;
        if (j <= 0) {
            return;
        }
        float fCalculateSliderLeftPercent = calculateSliderLeftPercent(facilityId, j, date);
        Slider slider = this.activeSlider;
        if (slider != null) {
            slider.setLeftThumbSlidePercent(fCalculateSliderLeftPercent);
        }
    }

    private final float calculateSliderLeftPercent(String facilityId, long timeDif, Date date) {
        return ParkTimeSliderPositionCalculator.INSTANCE.calculateSliderLeftPercent(facilityId, timeDif, isOperationalDayOf(date), this.startTime, this.endTime, this.minimumTime, this.timeSelectIncrements, getTime().i().getTimeInMillis(), this.apiParkHoppingHours);
    }

    private final String ensureFacilityIdFormat(String str) {
        if (StringsKt.endsWith$default(str, ";entityType=theme-park", false, 2, (Object) null)) {
            return str;
        }
        return str + ";entityType=theme-park";
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    private final List<Long> getHoppingHours(String facilityId, Date date) {
        Schedule hours;
        Object next;
        String facilityId2;
        List<ParkHoppingHours> list = this.apiParkHoppingHours;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                facilityId2 = ((ParkHoppingHours) next).getHours().getFacilityId();
                Intrinsics.checkNotNullExpressionValue(facilityId2, "getFacilityId(...)");
            } while (!StringsKt.startsWith$default(facilityId2, facilityId, false, 2, (Object) null));
            ParkHoppingHours parkHoppingHours = (ParkHoppingHours) next;
            if (parkHoppingHours != null) {
                hours = parkHoppingHours.getHours();
            } else {
                hours = null;
            }
        } else {
            hours = null;
        }
        ItineraryDefaultParkHoursData defaultParkHours = getRecommenderThemer().getDefaultParkHours(facilityId);
        if (hours != null) {
            return CollectionsKt.listOf(new Long[]{Long.valueOf(hours.getStartDate()), Long.valueOf(hours.getEndDate())});
        }
        List<String> listListOf = CollectionsKt.listOf(new String[]{defaultParkHours != null ? defaultParkHours.getParkHoppingStartTime() : null, defaultParkHours != null ? defaultParkHours.getParkHoppingEndTime() : null});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        for (String str : listListOf) {
            arrayList.add(str == null ? null : Long.valueOf(getDateTimeUtils().convertTimeStringtoTimeLong(date, str)));
        }
        return arrayList;
    }

    public static /* synthetic */ void getItems$annotations() {
    }

    private final Schedule getParkHoppingHours(List<Schedule> parkHours, String facilityId) {
        ParkHoppingHours parkHoppingHours;
        Object next;
        String facilityId2;
        List<ParkHoppingHours> list = this.apiParkHoppingHours;
        Object obj = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                facilityId2 = ((ParkHoppingHours) next).getHours().getFacilityId();
                Intrinsics.checkNotNullExpressionValue(facilityId2, "getFacilityId(...)");
            } while (!StringsKt.startsWith$default(facilityId2, facilityId, false, 2, (Object) null));
            parkHoppingHours = (ParkHoppingHours) next;
        } else {
            parkHoppingHours = null;
        }
        if (parkHoppingHours != null) {
            return parkHoppingHours.getHours();
        }
        for (Object obj2 : parkHours) {
            Schedule schedule = (Schedule) obj2;
            if (schedule.getType() == Schedule.ScheduleType.PARK_HOPPING && Intrinsics.areEqual(schedule.getFacilityId(), facilityId)) {
                obj = obj2;
                break;
            }
        }
        return (Schedule) obj;
    }

    private final g getStickyHeaderItem(int viewType) {
        if (viewType == this.parkHopHeaderViewItem.getViewType()) {
            return this.parkHopHeaderViewItem;
        }
        return null;
    }

    private final int getStickyHeaderType(int position) {
        if (position <= 0) {
            return -1;
        }
        int i = 0;
        for (Object obj : this.items) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            ((g) obj).getViewType();
            this.parkHopHeaderViewItem.getViewType();
            i = i2;
        }
        return -1;
    }

    private final void getTimeDisplayFromSliderPercent(float percent, boolean isStartTime) {
        long j = this.endTime;
        long j2 = this.startTime;
        float f = j - j2;
        long jRoundToInt = j2 + ((long) (f * percent));
        if (this.useTimeIncrements) {
            jRoundToInt = ((long) (this.timeSelectIncrements * MathKt.roundToInt((f / this.timeSelectIncrements) * percent))) + this.startTime;
        }
        Date dateJ = getTime().j(jRoundToInt);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getRecommenderThemer().getString(MerlinStringType.ParkTimeTimeDisplayFormat), Locale.getDefault());
        simpleDateFormat.setTimeZone(getTime().F());
        if (isStartTime) {
            TextView textView = this.startTimeText;
            if (textView != null) {
                textView.setText(simpleDateFormat.format(dateJ));
            }
            this.startTimeServer = dateJ;
            this.selectedStartTime = dateJ.getTime();
            View view = this.startTimeTextAccessibilityView;
            TextView textView2 = this.startTimeText;
            updateSliderTimeAccessibility(view, String.valueOf(textView2 != null ? textView2.getText() : null), isStartTime);
            return;
        }
        TextView textView3 = this.endTimeText;
        if (textView3 != null) {
            textView3.setText(simpleDateFormat.format(dateJ));
        }
        this.endTimeServer = dateJ;
        this.selectedEndTime = dateJ.getTime();
        View view2 = this.endTimeTextAccessibilityView;
        TextView textView4 = this.endTimeText;
        updateSliderTimeAccessibility(view2, String.valueOf(textView4 != null ? textView4.getText() : null), isStartTime);
    }

    static /* synthetic */ void getTimeDisplayFromSliderPercent$default(ParkTimeMainAdapter parkTimeMainAdapter, float f, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        parkTimeMainAdapter.getTimeDisplayFromSliderPercent(f, z);
    }

    private final boolean isOperationalDayOf(Date date) {
        return getDateTimeUtils().differenceBetweenDays(getDateTimeUtils().serverDayStart(date), getDateTimeUtils().serverTodayStart()) == 0;
    }

    private final boolean isStickyHeader(int position) {
        return position > 1;
    }

    private final void resetSlider() {
        onDrawDimensionsSet();
        Slider slider = this.activeSlider;
        if (slider != null) {
            slider.reset();
        }
    }

    private final Date resolveOperationalDate() {
        DateTimeUtils dateTimeUtils = getDateTimeUtils();
        Date itineraryDateOrSelectedDate$recommender_lib_release = this.operationalDate;
        if (itineraryDateOrSelectedDate$recommender_lib_release == null) {
            itineraryDateOrSelectedDate$recommender_lib_release = this.viewModel.getItineraryDateOrSelectedDate$recommender_lib_release();
        }
        return dateTimeUtils.serverDayStart(itineraryDateOrSelectedDate$recommender_lib_release);
    }

    private final void setSliderTime(boolean isLeftThumb) {
        float rightThumbSlidePercent;
        Slider slider = this.activeSlider;
        if (slider != null) {
            if (isLeftThumb) {
                Intrinsics.checkNotNull(slider);
                rightThumbSlidePercent = slider.getLeftThumbSlidePercent();
            } else {
                Intrinsics.checkNotNull(slider);
                rightThumbSlidePercent = slider.getRightThumbSlidePercent();
            }
            getTimeDisplayFromSliderPercent(rightThumbSlidePercent, isLeftThumb);
        }
    }

    static /* synthetic */ void setSliderTime$default(ParkTimeMainAdapter parkTimeMainAdapter, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        parkTimeMainAdapter.setSliderTime(z);
    }

    private final void setStartTime(long proposedStartTime, long endTime) {
        long jCalculateTrackStartTime = ParkTimeSliderPositionCalculator.INSTANCE.calculateTrackStartTime(proposedStartTime, endTime, this.minimumTime, this.timeSelectIncrements, isOperationalDayOf(resolveOperationalDate()), getTime().i().getTimeInMillis());
        this.startTime = jCalculateTrackStartTime;
        this.selectedStartTime = jCalculateTrackStartTime;
    }

    public static /* synthetic */ void updateParkSelection$default(ParkTimeMainAdapter parkTimeMainAdapter, String str, String str2, Date date, boolean z, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        parkTimeMainAdapter.updateParkSelection(str, str2, date, z);
    }

    private final void updateSliderTimeAccessibility(View accessibilityView, String time, boolean isStartTime) {
        com.disney.wdpro.support.util.b.z(accessibilityView, new String[]{isStartTime ? getRecommenderThemer().getString(MerlinStringType.ParkTimeAccessibilitySliderStart) : getRecommenderThemer().getString(MerlinStringType.ParkTimeAccessibilitySliderEnd), time, getRecommenderThemer().getString(MerlinStringType.ParkTimeAccessibilitySliderUpdateDescription, MapsKt.mapOf(TuplesKt.to("text", isStartTime ? getRecommenderThemer().getString(MerlinStringType.ParkTimeAccessibilityOneFinger) : getRecommenderThemer().getString(MerlinStringType.ParkTimeAccessibilityTwoFingers))))});
    }

    @NotNull
    public final String analyticsTimeRange() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("hh:mma", Locale.getDefault());
        simpleDateFormat.setTimeZone(getTime().F());
        return simpleDateFormat.format(Long.valueOf(this.selectedStartTime)) + ScanAndGoConstantsKt.DASH_SEPARATOR + simpleDateFormat.format(Long.valueOf(this.selectedEndTime));
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void dataSetChanged() {
        notifyDataSetChanged();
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
    public final FacilityManager getFacilityManager() {
        FacilityManager facilityManager = this.facilityManager;
        if (facilityManager != null) {
            return facilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    public int getHeaderType(int position) {
        if (isStickyHeader(position)) {
            return getStickyHeaderType(position);
        }
        return -1;
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        return this.items.get(position).getViewType();
    }

    @NotNull
    public final List<g> getItems() {
        return this.items;
    }

    @NotNull
    public final LiveConfigurations getLiveConfigurations() {
        LiveConfigurations liveConfigurations = this.liveConfigurations;
        if (liveConfigurations != null) {
            return liveConfigurations;
        }
        Intrinsics.throwUninitializedPropertyAccessException("liveConfigurations");
        return null;
    }

    public int getNextHeaderOffset() {
        return this.nextHeaderOffset;
    }

    @NotNull
    public final MAParkAppConfiguration getParkAppConfiguration() {
        MAParkAppConfiguration mAParkAppConfiguration = this.parkAppConfiguration;
        if (mAParkAppConfiguration != null) {
            return mAParkAppConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
        return null;
    }

    @NotNull
    public final RecommenderParkHoppingHoursUseCase getParkHoppingHoursUseCase() {
        RecommenderParkHoppingHoursUseCase recommenderParkHoppingHoursUseCase = this.parkHoppingHoursUseCase;
        if (recommenderParkHoppingHoursUseCase != null) {
            return recommenderParkHoppingHoursUseCase;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkHoppingHoursUseCase");
        return null;
    }

    @Override // com.disney.wdpro.recommender.ui.park_time.ParkHopHeaderAdapter.ParkHopHeaderActions
    @NotNull
    public String getParkName() {
        String name;
        Facility facility = this.parkPassPark;
        return (facility == null || (name = facility.getName()) == null) ? "" : name;
    }

    @NotNull
    public final RecommenderThemer getRecommenderThemer() {
        RecommenderThemer recommenderThemer = this.recommenderThemer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    @NotNull
    public final SelectParkAnalytics getSelectParkAnalytics() {
        SelectParkAnalytics selectParkAnalytics = this.selectParkAnalytics;
        if (selectParkAnalytics != null) {
            return selectParkAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectParkAnalytics");
        return null;
    }

    @NotNull
    public final Map<String, Object> getSelectedParkHours() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to(RecommenderServiceConstants.START_TIME, Long.valueOf(this.selectedStartTime)), TuplesKt.to("startTimeServer", this.startTimeServer), TuplesKt.to(RecommenderServiceConstants.END_TIME, Long.valueOf(this.selectedEndTime)), TuplesKt.to("endTimeServer", this.endTimeServer)});
    }

    @NotNull
    public final String getSelectedParkId() {
        return this.selectedParkId;
    }

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @NotNull
    public final OldOnboardingViewModel getViewModel() {
        return this.viewModel;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.recommender.ui.park_time.ParkHopHeaderAdapter.ParkHopHeaderActions
    /* JADX INFO: renamed from: hasOnboarded, reason: from getter */
    public boolean getHasOnboarded() {
        return this.hasOnboarded;
    }

    @Override // com.disney.wdpro.recommender.ui.park_time.ParkHopHeaderAdapter.ParkHopHeaderActions
    /* JADX INFO: renamed from: isCustomizingParkHours, reason: from getter */
    public boolean getCustomizingParkHours() {
        return this.customizingParkHours;
    }

    public boolean isHeader(int position) {
        return isStickyHeader(position);
    }

    public final void itemChanged(int position) {
        notifyItemChanged(position);
    }

    public final void itemInserted(int position) {
        notifyItemInserted(position);
    }

    public final void itemMoved(int fromPosition, int toPosition) {
        notifyItemMoved(fromPosition, toPosition);
    }

    public final void itemRemoved(int position) {
        notifyItemRemoved(position);
    }

    @Override // com.disney.wdpro.recommender.ui.park_time.SelectParkAdapter.SelectParkActions
    public void launchParkSelector(@Nullable ParkHeaderData currentParkHeaderData) {
        this.actions.launchParkSelectorPeekView(currentParkHeaderData);
    }

    public void onBindHeaderViewHolder(@NotNull RecyclerView.g0 viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        g stickyHeaderItem = getStickyHeaderItem(viewType);
        if (stickyHeaderItem != null) {
            Object objE = this.delegateAdapters.e(stickyHeaderItem.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((ViewTypeStickyHeaderDelegateAdapter) objE).onBindViewHolder(viewHolder, stickyHeaderItem);
        }
    }

    public void onBindStickyHeaderViewHolder(@NotNull RecyclerView.g0 viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        g stickyHeaderItem = getStickyHeaderItem(viewType);
        if (stickyHeaderItem != null) {
            Object objE = this.delegateAdapters.e(stickyHeaderItem.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((ViewTypeStickyHeaderDelegateAdapter) objE).onBindStickyHeaderViewHolder(viewHolder, stickyHeaderItem);
        }
    }

    public void onDrawDimensionsSet() {
        if (this.activeSlider != null) {
            float fMin = Math.min(this.minimumTime / (this.endTime - this.startTime), 1.0f);
            Slider slider = this.activeSlider;
            Intrinsics.checkNotNull(slider);
            Slider slider2 = this.activeSlider;
            Intrinsics.checkNotNull(slider2);
            int iIntValue = slider2.getGutterDimensions()[2].intValue();
            Slider slider3 = this.activeSlider;
            Intrinsics.checkNotNull(slider3);
            slider.setThumbSeparationDistance(fMin * (iIntValue - slider3.getGutterDimensions()[0].intValue()));
        }
    }

    public void onLeftThumbUpdate(@NotNull Float[] position) {
        Intrinsics.checkNotNullParameter(position, "position");
        View view = this.startTimeTextAccessibilityView;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            float fFloatValue = position[0].floatValue();
            View view2 = this.startTimeTextAccessibilityView;
            Intrinsics.checkNotNull(view2);
            view.setX(fFloatValue - (view2.getWidth() / 2));
            setSliderTime(true);
        }
    }

    public void onRightThumbUpdate(@NotNull Float[] position) {
        Intrinsics.checkNotNullParameter(position, "position");
        View view = this.endTimeTextAccessibilityView;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            float fFloatValue = position[0].floatValue();
            View view2 = this.endTimeTextAccessibilityView;
            Intrinsics.checkNotNull(view2);
            view.setX(fFloatValue - (view2.getWidth() / 2));
            setSliderTime(false);
        }
    }

    @Override // com.disney.wdpro.recommender.ui.park_time.SelectParkAdapter.SelectParkActions
    public void onSelectParkClicked(@NotNull SelectParkAdapter.SelectParkViewHolder holder, @NotNull SelectParkAdapter.SelectParkViewType item) {
        Object next;
        Schedule schedule;
        Date date;
        Object next2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        int size = this.items.size();
        for (int i = 0; i < size; i++) {
            if (this.items.get(i).getViewType() == 10053) {
                g gVar = this.items.get(i);
                Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.park_time.SelectParkAdapter.SelectParkViewType");
                ((SelectParkAdapter.SelectParkViewType) gVar).setSelected(false);
                if (Intrinsics.areEqual(item, this.items.get(i))) {
                    this.selectedParkId = ensureFacilityIdFormat(item.getParkHeaderData().getFacilityId());
                }
                item.setSelected(true);
                itemChanged(i);
            }
        }
        Date dateResolveOperationalDate = resolveOperationalDate();
        List parkHours = getFacilityManager().getParkHours(dateResolveOperationalDate);
        String str = this.selectedParkId;
        Facility facility = this.parkPassPark;
        if (Intrinsics.areEqual(str, facility != null ? facility.getId() : null)) {
            Iterator it = parkHours.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
                Schedule schedule2 = (Schedule) next2;
                if (schedule2.getType() == Schedule.ScheduleType.OPERATING && Intrinsics.areEqual(schedule2.getFacilityId(), this.selectedParkId)) {
                    break;
                }
            }
            schedule = (Schedule) next2;
        } else {
            Iterator it2 = parkHours.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                Schedule schedule3 = (Schedule) next;
                if (schedule3.getType() == Schedule.ScheduleType.PARK_HOPPING && Intrinsics.areEqual(schedule3.getFacilityId(), this.selectedParkId)) {
                    break;
                }
            }
            schedule = (Schedule) next;
        }
        if (schedule != null) {
            HashMap map = (HashMap) this.viewModel.passedInParkHoppingTimes$recommender_lib_release().getValue();
            List list = map != null ? (List) map.get(StringsKt.substringBefore$default(this.selectedParkId, ';', (String) null, 2, (Object) null)) : null;
            Long l = list != null ? (Long) CollectionsKt.firstOrNull(list) : null;
            Long l2 = list != null ? (Long) CollectionsKt.lastOrNull(list) : null;
            long jLongValue = l != null ? l.longValue() : schedule.getStartDate();
            String str2 = this.selectedParkId;
            Facility facility2 = this.parkPassPark;
            if (!Intrinsics.areEqual(str2, facility2 != null ? facility2.getId() : null)) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RecommenderServiceConstants.DATE_TIME_SERVER_FORMAT, Locale.getDefault());
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone(RecommenderServiceConstants.TIME_ZONE_ID_GMT));
                String str3 = this.lastOnboardedEndDateTime;
                if (str3 != null && (date = simpleDateFormat.parse(str3)) != null && date.getTime() > schedule.getStartDate()) {
                    jLongValue = date.getTime();
                }
            }
            long jLongValue2 = l2 != null ? l2.longValue() : schedule.getEndDate();
            setStartTime(jLongValue, jLongValue2);
            this.endTime = jLongValue2;
            this.selectedEndTime = jLongValue2;
            int i2 = (int) ((jLongValue2 - this.startTime) / ((long) this.timeSelectIncrements));
            Slider slider = this.activeSlider;
            if (slider != null) {
                slider.setInitialMaxIncrements(i2);
            }
            resetSlider();
            applyLeftThumbPosition(this.selectedParkId, dateResolveOperationalDate);
        }
    }

    @Override // com.disney.wdpro.recommender.ui.park_time.ParkSelectTimeToggleAdapter.ParkSelectTimeToggleActions
    public void onTimePeriodBound(@NotNull ParkSelectTimeToggleAdapter.ParkSelectTimeToggleViewHolder holder, @NotNull ParkSelectTimeToggleAdapter.ParkSelectTimeToggleViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        this.startTimeText = holder.getBinding().startTime;
        this.startTimeTextAccessibilityView = holder.getBinding().startTimeAccessibility;
        updateSliderTimeAccessibility(holder.getBinding().startTimeAccessibility, holder.getBinding().startTime.getText().toString(), true);
        this.endTimeText = holder.getBinding().endTime;
        this.endTimeTextAccessibilityView = holder.getBinding().endTimeAccessibility;
        updateSliderTimeAccessibility(holder.getBinding().endTimeAccessibility, holder.getBinding().endTime.getText().toString(), false);
        this.activeSlider = holder.getBinding().sliderView;
    }

    public final void setDateTimeUtils(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "<set-?>");
        this.dateTimeUtils = dateTimeUtils;
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setHasOnboarded(boolean hasOnboarded) {
        this.hasOnboarded = hasOnboarded;
    }

    public final void setHoppingHours(@Nullable List<ParkHoppingHours> parkHoppingHours) {
        this.apiParkHoppingHours = parkHoppingHours;
    }

    public final void setLiveConfigurations(@NotNull LiveConfigurations liveConfigurations) {
        Intrinsics.checkNotNullParameter(liveConfigurations, "<set-?>");
        this.liveConfigurations = liveConfigurations;
    }

    public final void setParkAppConfiguration(@NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "<set-?>");
        this.parkAppConfiguration = mAParkAppConfiguration;
    }

    public final void setParkHoppingHoursUseCase(@NotNull RecommenderParkHoppingHoursUseCase recommenderParkHoppingHoursUseCase) {
        Intrinsics.checkNotNullParameter(recommenderParkHoppingHoursUseCase, "<set-?>");
        this.parkHoppingHoursUseCase = recommenderParkHoppingHoursUseCase;
    }

    public final void setRecommenderThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.recommenderThemer = recommenderThemer;
    }

    public final void setSelectParkAnalytics(@NotNull SelectParkAnalytics selectParkAnalytics) {
        Intrinsics.checkNotNullParameter(selectParkAnalytics, "<set-?>");
        this.selectParkAnalytics = selectParkAnalytics;
    }

    public final void setSelectedParkId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectedParkId = str;
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModel(@NotNull OldOnboardingViewModel oldOnboardingViewModel) {
        Intrinsics.checkNotNullParameter(oldOnboardingViewModel, "<set-?>");
        this.viewModel = oldOnboardingViewModel;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    @Override // com.disney.wdpro.recommender.ui.park_time.ParkHopHeaderAdapter.ParkHopHeaderActions
    /* JADX INFO: renamed from: showCurrentParkItem, reason: from getter */
    public boolean getShowCurrentParkItem() {
        return this.showCurrentParkItem;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x030f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0104  */
    public final void updateList() {
        float fCalculateSliderLeftPercent;
        Object next;
        Object next2;
        int minimumPlanningWindow;
        ArrayList arrayList;
        String parkHoursEndTime;
        String parkHoursStartTime;
        Date date;
        ArrayList arrayList2;
        Date date2;
        Object next3;
        this.items.clear();
        this.items.add(this.parkHopHeaderViewItem);
        if (getShowCurrentParkItem()) {
            Date dateResolveOperationalDate = resolveOperationalDate();
            List<Schedule> parkHours = getFacilityManager().getParkHours(dateResolveOperationalDate);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(getRecommenderThemer().getString(MerlinStringType.ParkTimeTimeDisplayFormat), Locale.getDefault());
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(RecommenderServiceConstants.TIME_SERVER_FORMAT, Locale.getDefault());
            simpleDateFormat.setTimeZone(getTime().F());
            simpleDateFormat2.setTimeZone(getTime().F());
            List parkHeaders = getRecommenderThemer().getParkHeaders();
            if (parkHeaders != null) {
                Iterator it = parkHeaders.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!StringsKt.contains$default(this.selectedParkId, ((ParkHeaderData) next).getFacilityId(), false, 2, (Object) null));
                ParkHeaderData parkHeaderData = (ParkHeaderData) next;
                if (parkHeaderData != null) {
                    String strEnsureFacilityIdFormat = ensureFacilityIdFormat(parkHeaderData.getFacilityId());
                    HashMap map = (HashMap) this.viewModel.passedInParkHoppingTimes$recommender_lib_release().getValue();
                    if (map != null) {
                    }
                    Iterator<T> it2 = parkHours.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                        Schedule schedule = (Schedule) next2;
                        if (schedule.getType() == Schedule.ScheduleType.OPERATING && Intrinsics.areEqual(schedule.getFacilityId(), strEnsureFacilityIdFormat)) {
                            break;
                        }
                    }
                    Schedule schedule2 = (Schedule) next2;
                    Schedule parkHoppingHours = getParkHoppingHours(parkHours, strEnsureFacilityIdFormat);
                    List<ParkHoppingHours> list = this.apiParkHoppingHours;
                    if (list != null) {
                        Iterator<T> it3 = list.iterator();
                        do {
                            if (!it3.hasNext()) {
                                next3 = null;
                                break;
                            }
                            next3 = it3.next();
                        } while (!Intrinsics.areEqual(((ParkHoppingHours) next3).getFacilityId(), strEnsureFacilityIdFormat));
                        ParkHoppingHours parkHoppingHours2 = (ParkHoppingHours) next3;
                        if (parkHoppingHours2 != null) {
                            minimumPlanningWindow = parkHoppingHours2.getMinimumPlanningWindow();
                        } else {
                            minimumPlanningWindow = getRecommenderThemer().getInt(MerlinIntType.ParkTimeMinimumHourThreshold);
                        }
                    } else {
                        minimumPlanningWindow = getRecommenderThemer().getInt(MerlinIntType.ParkTimeMinimumHourThreshold);
                    }
                    this.minimumTime = minimumPlanningWindow * 3600000;
                    HashMap map2 = new HashMap();
                    int parkDaysToShow = getLiveConfigurations().getParkDaysToShow();
                    Date dateW = getTime().w();
                    Intrinsics.checkNotNullExpressionValue(dateW, "getNowTrimed(...)");
                    if (DateTimeUtilsKt.daysToDate(dateW, dateResolveOperationalDate) > parkDaysToShow || schedule2 == null || parkHoppingHours == null) {
                        List<Long> hoppingHours = getHoppingHours(parkHeaderData.getFacilityId(), dateResolveOperationalDate);
                        Long lValueOf = hoppingHours.get(0);
                        Long l = hoppingHours.get(1);
                        String str = this.selectedParkId;
                        Facility facility = this.parkPassPark;
                        if (!Intrinsics.areEqual(str, facility != null ? facility.getId() : null)) {
                            SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat(RecommenderServiceConstants.DATE_TIME_SERVER_FORMAT, getTime().r());
                            simpleDateFormat3.setTimeZone(TimeZone.getTimeZone(RecommenderServiceConstants.TIME_ZONE_ID_GMT));
                            String str2 = this.lastOnboardedEndDateTime;
                            if (str2 != null && (date = simpleDateFormat3.parse(str2)) != null && lValueOf != null) {
                                if (date.getTime() > lValueOf.longValue()) {
                                    lValueOf = Long.valueOf(date.getTime());
                                }
                            }
                        }
                        if (lValueOf != null && l != null) {
                            setStartTime(lValueOf.longValue(), l.longValue());
                            this.endTime = l.longValue();
                            this.selectedEndTime = l.longValue();
                        }
                        long j = this.endTime - this.startTime;
                        int i = (int) (j / ((long) this.timeSelectIncrements));
                        Slider slider = this.activeSlider;
                        if (slider != null) {
                            slider.setInitialMaxIncrements(i);
                        }
                        fCalculateSliderLeftPercent = calculateSliderLeftPercent(strEnsureFacilityIdFormat, j, dateResolveOperationalDate);
                        ItineraryDefaultParkHoursData defaultParkHours = getRecommenderThemer().getDefaultParkHours(parkHeaderData.getFacilityId());
                        this.startTimeServer = (defaultParkHours == null || (parkHoursStartTime = defaultParkHours.getParkHoursStartTime()) == null) ? null : getTime().j(getDateTimeUtils().convertTimeStringtoTimeLong(dateResolveOperationalDate, parkHoursStartTime));
                        ItineraryDefaultParkHoursData defaultParkHours2 = getRecommenderThemer().getDefaultParkHours(parkHeaderData.getFacilityId());
                        this.endTimeServer = (defaultParkHours2 == null || (parkHoursEndTime = defaultParkHours2.getParkHoursEndTime()) == null) ? null : getTime().j(getDateTimeUtils().convertTimeStringtoTimeLong(dateResolveOperationalDate, parkHoursEndTime));
                        RecommenderParkHoppingHoursUseCase parkHoppingHoursUseCase = getParkHoppingHoursUseCase();
                        List<ParkHoppingHours> list2 = this.apiParkHoppingHours;
                        if (list2 != null) {
                            List<ParkHoppingHours> list3 = list2;
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                            Iterator<T> it4 = list3.iterator();
                            while (it4.hasNext()) {
                                arrayList.add(((ParkHoppingHours) it4.next()).getHours());
                            }
                        } else {
                            arrayList = null;
                        }
                        parkHoppingHoursUseCase.invoke(strEnsureFacilityIdFormat, simpleDateFormat, map2, dateResolveOperationalDate, arrayList);
                    } else if (schedule2 != null) {
                        if (parkHoppingHours != null) {
                            long startDate = parkHoppingHours.getStartDate();
                            String str3 = this.selectedParkId;
                            Facility facility2 = this.parkPassPark;
                            if (!Intrinsics.areEqual(str3, facility2 != null ? facility2.getId() : null)) {
                                SimpleDateFormat simpleDateFormat4 = new SimpleDateFormat(RecommenderServiceConstants.DATE_TIME_SERVER_FORMAT, getTime().r());
                                simpleDateFormat4.setTimeZone(TimeZone.getTimeZone(RecommenderServiceConstants.TIME_ZONE_ID_GMT));
                                String str4 = this.lastOnboardedEndDateTime;
                                if (str4 != null && (date2 = simpleDateFormat4.parse(str4)) != null && date2.getTime() > parkHoppingHours.getStartDate()) {
                                    startDate = date2.getTime();
                                }
                            }
                            long endDate = parkHoppingHours.getEndDate();
                            setStartTime(startDate, endDate);
                            this.endTime = endDate;
                            this.selectedEndTime = endDate;
                            long j2 = endDate - this.startTime;
                            int i2 = (int) (j2 / ((long) this.timeSelectIncrements));
                            Slider slider2 = this.activeSlider;
                            if (slider2 != null) {
                                slider2.setInitialMaxIncrements(i2);
                            }
                            fCalculateSliderLeftPercent = calculateSliderLeftPercent(strEnsureFacilityIdFormat, j2, dateResolveOperationalDate);
                        } else {
                            fCalculateSliderLeftPercent = 0.0f;
                        }
                        this.startTimeServer = getTime().j(schedule2.getStartDate());
                        this.endTimeServer = getTime().j(schedule2.getEndDate());
                        RecommenderParkHoppingHoursUseCase parkHoppingHoursUseCase2 = getParkHoppingHoursUseCase();
                        List<ParkHoppingHours> list4 = this.apiParkHoppingHours;
                        if (list4 != null) {
                            List<ParkHoppingHours> list5 = list4;
                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list5, 10));
                            Iterator<T> it5 = list5.iterator();
                            while (it5.hasNext()) {
                                arrayList2.add(((ParkHoppingHours) it5.next()).getHours());
                            }
                        } else {
                            arrayList2 = null;
                        }
                        parkHoppingHoursUseCase2.invoke(strEnsureFacilityIdFormat, simpleDateFormat, map2, dateResolveOperationalDate, arrayList2);
                    } else {
                        fCalculateSliderLeftPercent = 0.0f;
                    }
                    this.items.add(new SelectParkAdapter.SelectParkViewType(parkHeaderData, this, map2, true));
                } else {
                    fCalculateSliderLeftPercent = 0.0f;
                }
            } else {
                fCalculateSliderLeftPercent = 0.0f;
            }
            this.parkSelectTimeToggleViewItem.setSelected(true);
        } else {
            this.items.add(this.selectNextParkViewItem);
            this.parkSelectTimeToggleViewItem.setSelected(false);
            fCalculateSliderLeftPercent = 0.0f;
        }
        this.items.add(this.parkSelectTimeToggleViewItem);
        resetSlider();
        Slider slider3 = this.activeSlider;
        if (slider3 != null) {
            slider3.setLeftThumbSlidePercent(fCalculateSliderLeftPercent);
        }
    }

    public final void updateParkSelection(@NotNull String parkId, @Nullable String lastOnboardedEndDateTime, @Nullable Date operationalDate, boolean showCurrentParkItem) {
        Intrinsics.checkNotNullParameter(parkId, RecommenderServiceConstants.PARK_ID);
        this.selectedParkId = parkId;
        if (!StringsKt.isBlank(parkId) && !StringsKt.contains$default(this.selectedParkId, ";entityType=theme-park", false, 2, (Object) null)) {
            this.selectedParkId = this.selectedParkId + ";entityType=theme-park";
        }
        this.lastOnboardedEndDateTime = lastOnboardedEndDateTime;
        this.operationalDate = operationalDate;
        this.parkPassPark = getFacilityManager().getFacility(this.selectedParkId);
        this.showCurrentParkItem = showCurrentParkItem;
        if (!showCurrentParkItem) {
            this.customizingParkHours = true;
        }
        updateList();
        dataSetChanged();
    }

    public void onBindViewHolder(@NotNull AnimateRecyclerViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        g gVar = this.items.get(position);
        holder.setAnimate(true);
        this.parkPassPark = getFacilityManager().getFacility(this.selectedParkId);
        this.minimumTime = getRecommenderThemer().getInt(MerlinIntType.ParkTimeMinimumHourThreshold) * 3600000;
        this.timeSelectIncrements = getRecommenderThemer().getInt(MerlinIntType.ParkTimeTimeIncrementMinutes) * 60000;
        Object objE = this.delegateAdapters.e(gVar.getViewType());
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        ((com.disney.wdpro.commons.adapter.c) objE).onBindViewHolder(holder, gVar);
    }

    @NotNull
    public AnimateRecyclerViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(viewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.g0 g0VarOnCreateViewHolder = ((com.disney.wdpro.commons.adapter.c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(g0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return (AnimateRecyclerViewHolder) g0VarOnCreateViewHolder;
    }
}
