package com.disney.wdpro.recommender.core.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.itinerary_cache.model.contract.DashboardContract;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalBaseFragment;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ConflictData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.core.QueryParametersConstants;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.RecommenderStackActivity;
import com.disney.wdpro.recommender.core.analytics.GlobalAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.di.TransitionAnimationController;
import com.disney.wdpro.recommender.core.interfaces.ActivityActions;
import com.disney.wdpro.recommender.core.interfaces.ViewPageActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.MerlinBooleanType;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.themer.RecommenderThemerConstants;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.databinding.FragmentPreplanningBinding;
import com.disney.wdpro.recommender.services.model.AnimUtils;
import com.disney.wdpro.recommender.services.model.Conflict;
import com.disney.wdpro.recommender.services.model.ConflictType;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.GsonInterfaceAdapter;
import com.disney.wdpro.recommender.services.model.GuestType;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.PriorityOrderConstantsGenieCards;
import com.disney.wdpro.recommender.services.model.RecommenderAccessibilityUtils;
import com.disney.wdpro.recommender.services.model.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.services.model.RecommenderUserUtils;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.adapters.ViewPagerAdapter;
import com.disney.wdpro.recommender.ui.lottie.OnLampStateChangeListener;
import com.disney.wdpro.recommender.ui.utils.LockSwipeViewPager;
import com.disney.wdpro.service.business.DestinationCode;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000 \u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u0089\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0089\u0002B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J#\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0006J\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0006J\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00072\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\n¢\u0006\u0004\b*\u0010\u0018J-\u00102\u001a\u0004\u0018\u0001012\u0006\u0010,\u001a\u00020+2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b2\u00103J!\u00105\u001a\u00020\u00072\u0006\u00104\u001a\u0002012\b\u00100\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0007¢\u0006\u0004\b7\u0010\u0006J\r\u00108\u001a\u00020\u0007¢\u0006\u0004\b8\u0010\u0006J\r\u00109\u001a\u00020\u0007¢\u0006\u0004\b9\u0010\u0006J\u0015\u0010<\u001a\u00020\u00072\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0007¢\u0006\u0004\b>\u0010\u0006J\r\u0010?\u001a\u00020\u0007¢\u0006\u0004\b?\u0010\u0006J\r\u0010@\u001a\u00020\u0007¢\u0006\u0004\b@\u0010\u0006J\r\u0010A\u001a\u00020\u0007¢\u0006\u0004\bA\u0010\u0006J\u0015\u0010C\u001a\u00020\u00072\u0006\u0010B\u001a\u00020&¢\u0006\u0004\bC\u0010)J\r\u0010D\u001a\u00020\u0007¢\u0006\u0004\bD\u0010\u0006J\r\u0010E\u001a\u00020\u0007¢\u0006\u0004\bE\u0010\u0006J\r\u0010F\u001a\u00020\u0007¢\u0006\u0004\bF\u0010\u0006J%\u0010K\u001a\u00020\n2\u0006\u0010G\u001a\u00020\u00012\u0006\u0010H\u001a\u00020\u000f2\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0007H\u0016¢\u0006\u0004\bM\u0010\u0006J\u000f\u0010N\u001a\u00020\u0007H\u0016¢\u0006\u0004\bN\u0010\u0006J\u000f\u0010O\u001a\u00020\u0007H\u0016¢\u0006\u0004\bO\u0010\u0006J\u0017\u0010Q\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\nH\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\nH\u0016¢\u0006\u0004\bS\u0010\u0018J\u0015\u0010U\u001a\u00020\n2\u0006\u0010T\u001a\u00020\u0001¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\n¢\u0006\u0004\bW\u0010\u0018J\u001f\u0010Z\u001a\u00020\u00072\u0006\u0010X\u001a\u00020\u000f2\b\b\u0002\u0010Y\u001a\u00020\n¢\u0006\u0004\bZ\u0010[J\u0019\u0010]\u001a\u00020\u00072\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010/¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u0004\u0018\u00010\u000f2\u0006\u0010T\u001a\u00020\u0001¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\ba\u0010RJ\r\u0010b\u001a\u00020\u0007¢\u0006\u0004\bb\u0010\u0006J\u0015\u0010e\u001a\u00020\u00072\u0006\u0010d\u001a\u00020c¢\u0006\u0004\be\u0010fJ\u0015\u0010g\u001a\u00020\u00072\u0006\u0010d\u001a\u00020c¢\u0006\u0004\bg\u0010fJ\u0015\u0010h\u001a\u00020\u00072\u0006\u0010d\u001a\u00020c¢\u0006\u0004\bh\u0010fJ\r\u0010i\u001a\u00020\u0007¢\u0006\u0004\bi\u0010\u0006J\u001f\u0010l\u001a\u00020\u00072\u0010\b\u0002\u0010k\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010j¢\u0006\u0004\bl\u0010mJ\u001f\u0010o\u001a\u00020\u00072\u0010\b\u0002\u0010n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010j¢\u0006\u0004\bo\u0010mJ\r\u0010p\u001a\u00020\u0007¢\u0006\u0004\bp\u0010\u0006J\r\u0010q\u001a\u00020\n¢\u0006\u0004\bq\u0010\u0018J\r\u0010r\u001a\u00020\u0007¢\u0006\u0004\br\u0010\u0006J\u001b\u0010v\u001a\u00020\u00072\f\u0010u\u001a\b\u0012\u0004\u0012\u00020t0s¢\u0006\u0004\bv\u0010wJ\u0015\u0010y\u001a\u00020\u00072\u0006\u0010x\u001a\u00020&¢\u0006\u0004\by\u0010)J\u0015\u0010|\u001a\u00020\u00072\u0006\u0010{\u001a\u00020z¢\u0006\u0004\b|\u0010}J\r\u0010~\u001a\u00020\u0007¢\u0006\u0004\b~\u0010\u0006J\u001b\u0010\u0081\u0001\u001a\u00020\u00072\u0007\u0010\u0080\u0001\u001a\u00020\u007fH\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001b\u0010\u0084\u0001\u001a\u00020\u00072\u0007\u0010\u0083\u0001\u001a\u00020#H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J3\u0010\u0089\u0001\u001a\u00020\u00072\u0011\u0010\u0088\u0001\u001a\f\u0012\u0005\u0012\u00030\u0087\u0001\u0018\u00010\u0086\u00012\u000e\u0010u\u001a\n\u0012\u0004\u0012\u00020t\u0018\u00010s¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0011\u0010\u008b\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u008b\u0001\u0010\u0006J\u0011\u0010\u008c\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u008c\u0001\u0010\u0006J\u0017\u0010\u008d\u0001\u001a\u00020\u00072\u0006\u0010'\u001a\u00020&¢\u0006\u0005\b\u008d\u0001\u0010)J\u000f\u0010\u008e\u0001\u001a\u00020\u0007¢\u0006\u0005\b\u008e\u0001\u0010\u0006J\u000f\u0010\u008f\u0001\u001a\u00020\u0007¢\u0006\u0005\b\u008f\u0001\u0010\u0006J\u000f\u0010\u0090\u0001\u001a\u00020\u0007¢\u0006\u0005\b\u0090\u0001\u0010\u0006J\u000f\u0010\u0091\u0001\u001a\u00020\u0007¢\u0006\u0005\b\u0091\u0001\u0010\u0006J\u000f\u0010\u0092\u0001\u001a\u00020\u0007¢\u0006\u0005\b\u0092\u0001\u0010\u0006J\u000f\u0010\u0093\u0001\u001a\u00020\u0007¢\u0006\u0005\b\u0093\u0001\u0010\u0006J\u000f\u0010\u0094\u0001\u001a\u00020\u0007¢\u0006\u0005\b\u0094\u0001\u0010\u0006J\u000f\u0010\u0095\u0001\u001a\u00020\u0007¢\u0006\u0005\b\u0095\u0001\u0010\u0006J\u000f\u0010\u0096\u0001\u001a\u00020\u0007¢\u0006\u0005\b\u0096\u0001\u0010\u0006J\u000f\u0010\u0097\u0001\u001a\u00020\u0007¢\u0006\u0005\b\u0097\u0001\u0010\u0006J\u001a\u0010\u0098\u0001\u001a\u00020&2\b\u0010T\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u0011\u0010\u009a\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0005\b\u009a\u0001\u0010\u0006R*\u0010\u009c\u0001\u001a\u00030\u009b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R*\u0010£\u0001\u001a\u00030¢\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R*\u0010ª\u0001\u001a\u00030©\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R*\u0010±\u0001\u001a\u00030°\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R*\u0010¸\u0001\u001a\u00030·\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R*\u0010¿\u0001\u001a\u00030¾\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001\"\u0006\bÃ\u0001\u0010Ä\u0001R*\u0010Æ\u0001\u001a\u00030Å\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001\"\u0006\bÊ\u0001\u0010Ë\u0001R\u001c\u0010Í\u0001\u001a\u0005\u0018\u00010Ì\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R,\u0010Ð\u0001\u001a\u0005\u0018\u00010Ï\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÐ\u0001\u0010Ñ\u0001\u001a\u0006\bÒ\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R\u001c\u0010×\u0001\u001a\u0005\u0018\u00010Ö\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R)\u0010G\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bG\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001\"\u0006\bÜ\u0001\u0010Ý\u0001R*\u0010Þ\u0001\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÞ\u0001\u0010ß\u0001\u001a\u0006\bà\u0001\u0010á\u0001\"\u0005\bâ\u0001\u0010 R\u0019\u0010ã\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u0019\u0010å\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bå\u0001\u0010ä\u0001R,\u0010ç\u0001\u001a\u0005\u0018\u00010æ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bç\u0001\u0010è\u0001\u001a\u0006\bé\u0001\u0010ê\u0001\"\u0006\bë\u0001\u0010ì\u0001R+\u0010í\u0001\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bí\u0001\u0010Ù\u0001\u001a\u0006\bî\u0001\u0010Û\u0001\"\u0006\bï\u0001\u0010Ý\u0001R,\u0010ñ\u0001\u001a\u0005\u0018\u00010ð\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bñ\u0001\u0010ò\u0001\u001a\u0006\bó\u0001\u0010ô\u0001\"\u0006\bõ\u0001\u0010ö\u0001R\u001c\u0010ø\u0001\u001a\u0005\u0018\u00010÷\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0001\u0010ù\u0001R)\u0010ú\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bú\u0001\u0010û\u0001\u001a\u0006\bü\u0001\u0010ý\u0001\"\u0006\bþ\u0001\u0010ÿ\u0001R)\u0010\u0080\u0002\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0080\u0002\u0010û\u0001\u001a\u0006\b\u0081\u0002\u0010ý\u0001\"\u0006\b\u0082\u0002\u0010ÿ\u0001R!\u0010\u0088\u0002\u001a\u00030\u0083\u00028FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0084\u0002\u0010\u0085\u0002\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002¨\u0006\u008a\u0002"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lbn/a;", "Lcom/disney/wdpro/recommender/core/fragments/DownForMaintenanceFragment$MaintenanceListener;", "Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$ErrorListener;", "<init>", "()V", "", "setupViewObserving", "updateBackgroundProgressControlAccessibility", "", "advancingFromConflict", "skipNextPage", "advanceViewpager", "(ZZ)V", "", "pageValue", "isOnBackPressed", "validateDLRPages", "(IZ)I", "pageIndex", "isNextDLRPageValid", "(I)Z", "isVQEnabled", "()Z", "shouldSkipEA", "isEAEnabled", "showDownForMaintenanceFragment", "showConflictFragment", "Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$ErrorType;", RecommenderThemerConstants.TYPE, "showErrorFragment", "(Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$ErrorType;)V", "Lcom/disney/wdpro/recommender/services/model/ConflictType;", "conflictType", "Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment;", "createErrorFragment", "(Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$ErrorType;Lcom/disney/wdpro/recommender/services/model/ConflictType;)Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment;", "", "url", "navigateDeepLink", "(Ljava/lang/String;)V", "getHasSeenWelcomePage", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "showCharacter", "hideCharacter", "playIntro", "Lcom/disney/wdpro/recommender/ui/lottie/OnLampStateChangeListener;", "stateChangeListener", "playOutro", "(Lcom/disney/wdpro/recommender/ui/lottie/OnLampStateChangeListener;)V", "playIdle", "playSpecial", "pauseCharacter", "clearLampStateChangeListener", "message", "showLoader", "hideLoader", "hideFragmentTitle", "showFragmentTitle", "currentFragment", "currentPosition", "Lcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;", "newEntryPoint", "switchOnboardingState", "(Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;ILcom/disney/wdpro/recommender/core/di/RecommenderEntryPoint;)Z", "onResume", "onPause", "onDestroyView", "hidden", "onHiddenChanged", "(Z)V", "onBackPressed", "fragment", "isViewPagerOnFragment", "(Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;)Z", "isViewPagerOnGetGeniePlusFragment", "page", "isConflict", "goToPage", "(IZ)V", "args", "updateArguments", "(Landroid/os/Bundle;)V", "getMerlinStep", "(Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;)Ljava/lang/Integer;", "onContinuePressed", "exitFlow", "Lcom/google/android/material/bottomsheet/b;", "peekView", "showPeekView", "(Lcom/google/android/material/bottomsheet/b;)V", "showPeekViewNow", "hidePeekView", "showCurrentPage", "Lkotlin/Function0;", "fadeOutCallback", "fadeOut", "(Lkotlin/jvm/functions/Function0;)V", "fadeInCallback", "fadeIn", "navigateToExternalTest", "isDownForMaintenance", "checkConflicts", "", "Lcom/disney/wdpro/recommender/services/model/Conflict;", "conflicts", "conflictsCheck", "([Lcom/disney/wdpro/recommender/services/model/Conflict;)V", RecommenderThemerConstants.TEXT, "setFragmentName", "", "alpha", "setFragmentNameAlpha", "(F)V", "requestFragmentNameFocusForAccessibility", "Lcom/disney/wdpro/recommender/core/fragments/DownForMaintenanceFragment;", "downForMaintenanceFragment", "hideMaintenanceFragment", "(Lcom/disney/wdpro/recommender/core/fragments/DownForMaintenanceFragment;)V", "errorFragment", "hideErrorFragment", "(Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment;)V", "", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "guests", "showJamFragment", "(Ljava/util/List;[Lcom/disney/wdpro/recommender/services/model/Conflict;)V", "onClickCta1", "onClickCta2", "deepLinkNavigation", "retryGetPriorityExperiences", "retryLoadDateAndPark", "retryGetLinkedGuests", "retryPriorityExperienceSelection", "retryBuildItinerary", "retryGetVirtualQueues", "retryGetGeniePlus", "retryGetExpeditedAccess", "retryGetFlexExpeditedAccess", "retryGenerateItinerary", "getFragmentDisplayName", "(Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;)Ljava/lang/String;", "onMaintenanceCtaClicked", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "getDateTimeUtils", "()Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "setDateTimeUtils", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;)V", "Lcom/disney/wdpro/commons/j;", "commonsEnvironment", "Lcom/disney/wdpro/commons/j;", "getCommonsEnvironment", "()Lcom/disney/wdpro/commons/j;", "setCommonsEnvironment", "(Lcom/disney/wdpro/commons/j;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/analytics/GlobalAnalytics;", "globalAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/GlobalAnalytics;", "getGlobalAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/GlobalAnalytics;", "setGlobalAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/GlobalAnalytics;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/ui/adapters/ViewPagerAdapter;", "viewPagerAdapter", "Lcom/disney/wdpro/recommender/ui/adapters/ViewPagerAdapter;", "getViewPagerAdapter", "()Lcom/disney/wdpro/recommender/ui/adapters/ViewPagerAdapter;", "setViewPagerAdapter", "(Lcom/disney/wdpro/recommender/ui/adapters/ViewPagerAdapter;)V", "Lcom/disney/wdpro/recommender/core/di/TransitionAnimationController;", "transitionAnimationController", "Lcom/disney/wdpro/recommender/core/di/TransitionAnimationController;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "getCurrentFragment", "()Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "setCurrentFragment", "(Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;)V", "prevErrorType", "Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$ErrorType;", "getPrevErrorType", "()Lcom/disney/wdpro/recommender/core/fragments/ErrorFragment$ErrorType;", "setPrevErrorType", "hasSeenWelcomePage", "Z", "continueIfAuthenticated", "Lcom/disney/wdpro/recommender/core/fragments/LottieLoaderFragment;", "loaderFragment", "Lcom/disney/wdpro/recommender/core/fragments/LottieLoaderFragment;", "getLoaderFragment", "()Lcom/disney/wdpro/recommender/core/fragments/LottieLoaderFragment;", "setLoaderFragment", "(Lcom/disney/wdpro/recommender/core/fragments/LottieLoaderFragment;)V", "conflictFragment", "getConflictFragment", "setConflictFragment", "Lcom/disney/wdpro/recommender/core/fragments/LottieTransitionAnimationsFragment;", "uiFragment", "Lcom/disney/wdpro/recommender/core/fragments/LottieTransitionAnimationsFragment;", "getUiFragment", "()Lcom/disney/wdpro/recommender/core/fragments/LottieTransitionAnimationsFragment;", "setUiFragment", "(Lcom/disney/wdpro/recommender/core/fragments/LottieTransitionAnimationsFragment;)V", "Landroidx/viewpager/widget/ViewPager$j;", "pageChangeListener", "Landroidx/viewpager/widget/ViewPager$j;", "currentPage", "I", "getCurrentPage", "()I", "setCurrentPage", "(I)V", "previousPage", "getPreviousPage", "setPreviousPage", "Lcom/disney/wdpro/recommender/databinding/FragmentPreplanningBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/FragmentPreplanningBinding;", "binding", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nPrePlanningFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrePlanningFragment.kt\ncom/disney/wdpro/recommender/core/fragments/PrePlanningFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1396:1\n1869#2,2:1397\n1869#2,2:1400\n1#3:1399\n32#4,8:1402\n32#4,8:1410\n32#4,8:1418\n32#4,8:1426\n32#4,8:1436\n1400#5,2:1434\n*S KotlinDebug\n*F\n+ 1 PrePlanningFragment.kt\ncom/disney/wdpro/recommender/core/fragments/PrePlanningFragment\n*L\n218#1:1397,2\n375#1:1400,2\n908#1:1402,8\n912#1:1410,8\n916#1:1418,8\n928#1:1426,8\n957#1:1436,8\n942#1:1434,2\n*E\n"})
public final class PrePlanningFragment extends RecommenderBaseFragment implements bn.a, DownForMaintenanceFragment.MaintenanceListener, ErrorFragment.ErrorListener {
    private static final float ONE_ALPHA = 1.0f;
    private static final long VIEW_DELAY_POST = 150;
    private static final float ZERO_ALPHA = 0.0f;

    @Inject
    public com.disney.wdpro.commons.j commonsEnvironment;

    @Nullable
    private RecommenderBaseFragment conflictFragment;
    private boolean continueIfAuthenticated;

    @Nullable
    private RecommenderBaseFragment currentFragment;

    @Inject
    public DateTimeUtils dateTimeUtils;

    @Inject
    public FacilityManager facilityManager;

    @Inject
    public GlobalAnalytics globalAnalytics;
    private boolean hasSeenWelcomePage;

    @Nullable
    private LottieLoaderFragment loaderFragment;

    @Nullable
    private ViewPager.j pageChangeListener;

    @Nullable
    private ErrorFragment.ErrorType prevErrorType;
    private int previousPage;

    @Inject
    @Named("disney_shared_prefs")
    public SharedPreferences sharedPreferences;

    @Inject
    public com.disney.wdpro.commons.x time;

    @Nullable
    private TransitionAnimationController transitionAnimationController;

    @Nullable
    private LottieTransitionAnimationsFragment uiFragment;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;

    @Nullable
    private ViewPagerAdapter viewPagerAdapter;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(PrePlanningFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentPreplanningBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private int currentPage = 1;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, PrePlanningFragment$binding$2.INSTANCE);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment$Companion;", "", "<init>", "()V", "ZERO_ALPHA", "", "ONE_ALPHA", "VIEW_DELAY_POST", "", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/PrePlanningFragment;", "args", "Landroid/os/Bundle;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ PrePlanningFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        @NotNull
        public final PrePlanningFragment newInstance(@Nullable Bundle args) {
            PrePlanningFragment prePlanningFragment = new PrePlanningFragment();
            prePlanningFragment.setArguments(args);
            return prePlanningFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[RecommenderEntryPoint.values().length];
            try {
                iArr[RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_DayOf_Onboarded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_PreArrival.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_RopeDrop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RecommenderEntryPoint.Onboarding_ParkHopper.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DestinationCode.values().length];
            try {
                iArr2[DestinationCode.WDW.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[ErrorFragment.ErrorType.values().length];
            try {
                iArr3[ErrorFragment.ErrorType.VQ.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[ErrorFragment.ErrorType.VQnoRetry.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[ErrorFragment.ErrorType.Itinerary.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[ErrorFragment.ErrorType.PriorityExperiencesSelection.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[ErrorFragment.ErrorType.BuildItinerary.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[ErrorFragment.ErrorType.BuildRecommendations.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[ErrorFragment.ErrorType.Conflict.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[ErrorFragment.ErrorType.PriorityExperiences.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[ErrorFragment.ErrorType.DateAndPark.ordinal()] = 9;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[ErrorFragment.ErrorType.GetLinkedGuests.ordinal()] = 10;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[ErrorFragment.ErrorType.VQ_V3.ordinal()] = 11;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[ErrorFragment.ErrorType.EA.ordinal()] = 12;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[ErrorFragment.ErrorType.EAFlex.ordinal()] = 13;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[ErrorFragment.ErrorType.GeniePlus.ordinal()] = 14;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.fragments.PrePlanningFragment$hidePeekView$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.PrePlanningFragment$hidePeekView$1", f = "PrePlanningFragment.kt", i = {}, l = {681}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $delayInMs;
        int label;
        final /* synthetic */ PrePlanningFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(long j, PrePlanningFragment prePlanningFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$delayInMs = j;
            this.this$0 = prePlanningFragment;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$delayInMs, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.$delayInMs;
                this.label = 1;
                if (kotlinx.coroutines.z0.b(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.requestFragmentNameFocusForAccessibility();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0039  */
    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    private final void advanceViewpager(boolean advancingFromConflict, boolean skipNextPage) {
        int i;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release2;
        int i2 = skipNextPage ? 2 : 1;
        RecommenderBaseFragment recommenderBaseFragment = this.currentFragment;
        if (recommenderBaseFragment instanceof PreferencesFragment) {
            RecommenderEntryPoint recommenderEntryPoint = RecommenderEntryPoint.Onboarding_DayOf_Onboarded;
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if (recommenderEntryPoint != ((oldOnboardingViewModel == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release2 = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release2.getValue())) {
                RecommenderEntryPoint recommenderEntryPoint2 = RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded;
                OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
                if (recommenderEntryPoint2 == ((oldOnboardingViewModel2 == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel2.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue())) {
                    if (!isVQEnabled()) {
                        i = i2 + 1;
                        if (shouldSkipEA()) {
                            i2 += 2;
                        } else {
                            i2 = i;
                        }
                    }
                }
            } else if (!isVQEnabled()) {
                i = i2 + 1;
                if (shouldSkipEA()) {
                    i2 += 2;
                } else {
                    i2 = i;
                }
            }
        } else if (recommenderBaseFragment instanceof JoinVirtualQueueFragment) {
            if (shouldSkipEA()) {
                i2++;
            }
        } else if (recommenderBaseFragment instanceof GetGeniePlusFragment) {
            Intrinsics.checkNotNull(recommenderBaseFragment, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.GetGeniePlusFragment");
            ((GetGeniePlusFragment) recommenderBaseFragment).onCurrentPageDeactivate();
        }
        goToPage(validateDLRPages$default(this, getBinding().viewPager.getCurrentItem() + i2, false, 2, null), advancingFromConflict);
    }

    static /* synthetic */ void advanceViewpager$default(PrePlanningFragment prePlanningFragment, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        prePlanningFragment.advanceViewpager(z, z2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final ErrorFragment createErrorFragment(ErrorFragment.ErrorType type, ConflictType conflictType) throws NoWhenBranchMatchedException {
        String str;
        String str2;
        String str3;
        String str4;
        String errorPrimaryCta;
        String errorSecondaryCta;
        String errorDescription;
        switch (WhenMappings.$EnumSwitchMapping$2[type.ordinal()]) {
            case 1:
                return ErrorFragment.Companion.newInstance$default(ErrorFragment.INSTANCE, getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueUnavailableHeader), getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueUnavailableDescription), getRecommenderThemer().getString(MerlinStringType.UnavailableTryAgain), getRecommenderThemer().getString(MerlinStringType.UnavailableViewMyDay), type, null, 32, null);
            case 2:
                return ErrorFragment.Companion.newInstance$default(ErrorFragment.INSTANCE, getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueUnavailableRetryHeader), getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueUnavailableRetryDescription), getRecommenderThemer().getString(MerlinStringType.UnavailableViewMyDay), null, type, null, 40, null);
            case 3:
                return ErrorFragment.Companion.newInstance$default(ErrorFragment.INSTANCE, getRecommenderThemer().getString(MerlinStringType.ItineraryGenerateErrorHeader), getRecommenderThemer().getString(MerlinStringType.ItineraryGenerateErrorDescription), getRecommenderThemer().getString(MerlinStringType.ItineraryGenerateErrorTryAgain), getRecommenderThemer().getString(MerlinStringType.ItineraryGenerateErrorExitFlow), type, null, 32, null);
            case 4:
                return ErrorFragment.Companion.newInstance$default(ErrorFragment.INSTANCE, getRecommenderThemer().getString(MerlinStringType.PreferencesValidatePreferencesErrorTitle), getRecommenderThemer().getString(MerlinStringType.PreferencesValidatePreferencesErrorMessage), getRecommenderThemer().getString(MerlinStringType.PreferencesValidatePreferencesErrorTryAgain), getRecommenderThemer().getString(MerlinStringType.PreferencesContinueCta), type, null, 32, null);
            case 5:
            case 6:
                return ErrorFragment.Companion.newInstance$default(ErrorFragment.INSTANCE, getRecommenderThemer().getString(MerlinStringType.PreferencesValidatePreferencesErrorTitle), getRecommenderThemer().getString(MerlinStringType.PreferencesValidatePreferencesErrorMessage), getRecommenderThemer().getString(MerlinStringType.PreferencesValidatePreferencesErrorTryAgain), getRecommenderThemer().getString(MerlinStringType.PreferencesContinueCta), type, null, 32, null);
            case 7:
                String errorTitle = "";
                if (conflictType != null) {
                    ConflictData jAMConflict = getRecommenderThemer().getJAMConflict(conflictType);
                    if (jAMConflict != null) {
                        errorTitle = jAMConflict.getErrorTitle();
                        errorDescription = jAMConflict.getErrorDescription();
                        errorPrimaryCta = jAMConflict.getErrorPrimaryCta();
                        errorSecondaryCta = jAMConflict.getErrorSecondaryCta();
                    } else {
                        errorPrimaryCta = "";
                        errorSecondaryCta = null;
                        errorDescription = errorPrimaryCta;
                    }
                    str4 = errorSecondaryCta;
                    str2 = errorDescription;
                    str3 = errorPrimaryCta;
                    str = errorTitle;
                } else {
                    str = "";
                    str2 = str;
                    str3 = str2;
                    str4 = null;
                }
                return ErrorFragment.INSTANCE.newInstance(str, str2, str3, str4, type, conflictType);
            case 8:
                return ErrorFragment.Companion.newInstance$default(ErrorFragment.INSTANCE, getRecommenderThemer().getString(MerlinStringType.ExperiencesUnavailableHeader), getRecommenderThemer().getString(MerlinStringType.ExperiencesUnavailableDescription), getRecommenderThemer().getString(MerlinStringType.ExperiencesUnavailableTryAgain), getRecommenderThemer().getString(MerlinStringType.ExperiencesUnavailableClose), type, null, 32, null);
            case RecommenderConstants.RECOMMENDER_LEVEL /* 9 */:
                return ErrorFragment.Companion.newInstance$default(ErrorFragment.INSTANCE, getRecommenderThemer().getString(MerlinStringType.DateParkUnavailableHeader), getRecommenderThemer().getString(MerlinStringType.DateParkUnavailableDescription), getRecommenderThemer().getString(MerlinStringType.DateParkUnavailableTryAgain), getRecommenderThemer().getString(MerlinStringType.DateParkUnavailableClose), type, null, 32, null);
            case 10:
                return ErrorFragment.Companion.newInstance$default(ErrorFragment.INSTANCE, getRecommenderThemer().getString(MerlinStringType.CreatePartyUnavailableHeader), getRecommenderThemer().getString(MerlinStringType.CreatePartyUnavailableDescription), getRecommenderThemer().getString(MerlinStringType.CreatePartyUnavailableTryAgain), getRecommenderThemer().getString(MerlinStringType.CreatePartyUnavailableClose), type, null, 32, null);
            case PriorityOrderConstantsGenieCards.EXISTING_PLAN_VQ_ALL_DAY_BOARDING_ORDER_LEVEL /* 11 */:
                return ErrorFragment.Companion.newInstance$default(ErrorFragment.INSTANCE, getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueUnavailableHeader), getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueUnavailableDescription), getRecommenderThemer().getString(MerlinStringType.UnavailableTryAgain), getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueUnavailableSkip), type, null, 32, null);
            case 12:
                return ErrorFragment.Companion.newInstance$default(ErrorFragment.INSTANCE, getRecommenderThemer().getString(MerlinStringType.GetExpeditedAccessUnavailableHeader), getRecommenderThemer().getString(MerlinStringType.GetExpeditedAccessUnavailableDescription), getRecommenderThemer().getString(MerlinStringType.GetExpeditedAccessUnavailableTryAgain), getRecommenderThemer().getString(MerlinStringType.GetExpeditedAccessUnavailableSkip), type, null, 32, null);
            case 13:
                return ErrorFragment.Companion.newInstance$default(ErrorFragment.INSTANCE, getRecommenderThemer().getString(MerlinStringType.GetFlexExpeditedAccessUnavailableHeader), getRecommenderThemer().getString(MerlinStringType.GetFlexExpeditedAccessUnavailableDescription), getRecommenderThemer().getString(MerlinStringType.GetFlexExpeditedAccessUnavailableTryAgain), getRecommenderThemer().getString(MerlinStringType.GetFlexExpeditedAccessUnavailableSkip), type, null, 32, null);
            case 14:
                return ErrorFragment.Companion.newInstance$default(ErrorFragment.INSTANCE, getRecommenderThemer().getString(MerlinStringType.GetGeniePlusUnavailableHeader), getRecommenderThemer().getString(MerlinStringType.GetGeniePlusUnavailableDescription), getRecommenderThemer().getString(MerlinStringType.GetGeniePlusUnavailableTryAgain), getRecommenderThemer().getString(MerlinStringType.GetGeniePlusUnavailableSkip), type, null, 32, null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    static /* synthetic */ ErrorFragment createErrorFragment$default(PrePlanningFragment prePlanningFragment, ErrorFragment.ErrorType errorType, ConflictType conflictType, int i, Object obj) {
        if ((i & 2) != 0) {
            conflictType = null;
        }
        return prePlanningFragment.createErrorFragment(errorType, conflictType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void fadeIn$default(PrePlanningFragment prePlanningFragment, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        prePlanningFragment.fadeIn(function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void fadeOut$default(PrePlanningFragment prePlanningFragment, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        prePlanningFragment.fadeOut(function0);
    }

    public static /* synthetic */ void goToPage$default(PrePlanningFragment prePlanningFragment, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        prePlanningFragment.goToPage(i, z);
    }

    private final boolean isEAEnabled() {
        String str;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        String str2;
        List listSplit$default;
        androidx.lifecycle.r0<Boolean> r0VarSkipEAs$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (((oldOnboardingViewModel == null || (r0VarSkipEAs$recommender_lib_release = oldOnboardingViewModel.skipEAs$recommender_lib_release()) == null) ? false : Intrinsics.areEqual(r0VarSkipEAs$recommender_lib_release.getValue(), Boolean.TRUE)) || !getRecommenderThemer().getBoolean(MerlinBooleanType.EnableGetExpeditedAccess)) {
            return false;
        }
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 == null || (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel2.selectedParkId$recommender_lib_release()) == null || (str2 = (String) r0VarSelectedParkId$recommender_lib_release.getValue()) == null || (listSplit$default = StringsKt.split$default(str2, new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt.firstOrNull(listSplit$default)) == null) {
            str = "";
        }
        ItineraryParkHeaderData itineraryParkHeader = recommenderThemer.getItineraryParkHeader(str);
        if (itineraryParkHeader != null) {
            return itineraryParkHeader.getIsEAEnabled();
        }
        return false;
    }

    private final boolean isNextDLRPageValid(int pageIndex) {
        ViewPagerAdapter viewPagerAdapter = this.viewPagerAdapter;
        int count = viewPagerAdapter != null ? viewPagerAdapter.getCount() : 0;
        if (pageIndex >= 0 && pageIndex < count) {
            try {
                ViewPagerAdapter viewPagerAdapter2 = this.viewPagerAdapter;
                Fragment item = viewPagerAdapter2 != null ? viewPagerAdapter2.getItem(pageIndex) : null;
                return ((item instanceof JoinVirtualQueueFragment) || (item instanceof GetExpeditedAccessFragment) || (item instanceof GetFlexExpeditedAccessFragment) || (item instanceof GetGeniePlusFragment)) ? false : true;
            } catch (Exception e) {
                ((com.disney.wdpro.commons.f) this).crashHelper.recordHandledException(e);
            }
        }
        return false;
    }

    private final boolean isVQEnabled() {
        String str;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        String str2;
        List listSplit$default;
        androidx.lifecycle.r0<Boolean> r0VarSkipVQs$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (((oldOnboardingViewModel == null || (r0VarSkipVQs$recommender_lib_release = oldOnboardingViewModel.skipVQs$recommender_lib_release()) == null) ? false : Intrinsics.areEqual(r0VarSkipVQs$recommender_lib_release.getValue(), Boolean.TRUE)) || !getRecommenderThemer().getBoolean(MerlinBooleanType.EnableJoinVirtualQueues)) {
            return false;
        }
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 == null || (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel2.selectedParkId$recommender_lib_release()) == null || (str2 = (String) r0VarSelectedParkId$recommender_lib_release.getValue()) == null || (listSplit$default = StringsKt.split$default(str2, new String[]{RecommenderConstants.SEMI_COLON}, false, 0, 6, (Object) null)) == null || (str = (String) CollectionsKt.firstOrNull(listSplit$default)) == null) {
            str = "";
        }
        ItineraryParkHeaderData itineraryParkHeader = recommenderThemer.getItineraryParkHeader(str);
        if (itineraryParkHeader != null) {
            return itineraryParkHeader.getIsVQEnabled();
        }
        return false;
    }

    private final void navigateDeepLink(String url) {
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(url).k();
        ActivityActions activityActions = getActivityActions();
        if (activityActions != null) {
            activityActions.navigateTo(deepLinkNavigationEntryK);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void onContinuePressed$default(PrePlanningFragment prePlanningFragment, boolean z, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 1) != 0) {
            z = false;
        }
        prePlanningFragment.onContinuePressed(z);
    }

    private final void setupViewObserving() {
        androidx.lifecycle.r0<ErrorFragment.ErrorType> r0VarErrorType$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (r0VarErrorType$recommender_lib_release = oldOnboardingViewModel.errorType$recommender_lib_release()) == null) {
            return;
        }
        r0VarErrorType$recommender_lib_release.observe(getViewLifecycleOwner(), new PrePlanningFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.b3
            public final Object invoke(Object obj) {
                return PrePlanningFragment.setupViewObserving$lambda$0(this.a, (ErrorFragment.ErrorType) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$0(PrePlanningFragment prePlanningFragment, ErrorFragment.ErrorType errorType) {
        if (errorType != null && errorType != prePlanningFragment.prevErrorType) {
            prePlanningFragment.prevErrorType = errorType;
            prePlanningFragment.showErrorFragment(errorType);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    private final boolean shouldSkipEA() {
        androidx.lifecycle.r0<Boolean> r0VarHasEnteredPark$recommender_lib_release;
        boolean z;
        String str;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        androidx.lifecycle.r0<GuestType> r0VarGuestType$recommender_lib_release;
        if (WhenMappings.$EnumSwitchMapping$1[getDestinationCode().ordinal()] == 1) {
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if (((oldOnboardingViewModel == null || (r0VarGuestType$recommender_lib_release = oldOnboardingViewModel.guestType$recommender_lib_release()) == null) ? null : (GuestType) r0VarGuestType$recommender_lib_release.getValue()) != GuestType.RESORT_GUEST) {
                RecommenderItineraryUtils.Companion companion = RecommenderItineraryUtils.INSTANCE;
                OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
                if (oldOnboardingViewModel2 == null || (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel2.selectedParkId$recommender_lib_release()) == null || (str = (String) r0VarSelectedParkId$recommender_lib_release.getValue()) == null) {
                    str = "";
                }
                if (companion.isPreParkOpen(str, getFacilityManager(), getTime())) {
                    z = true;
                }
            }
            z = false;
        } else {
            OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
            if ((oldOnboardingViewModel3 == null || (r0VarHasEnteredPark$recommender_lib_release = oldOnboardingViewModel3.hasEnteredPark$recommender_lib_release()) == null) ? false : Intrinsics.areEqual(r0VarHasEnteredPark$recommender_lib_release.getValue(), Boolean.TRUE)) {
                z = false;
            } else {
                z = true;
            }
        }
        return !isEAEnabled() || z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void showConflictFragment() throws NoWhenBranchMatchedException {
        Conflict[] conflictArr;
        Conflict conflict;
        androidx.lifecycle.r0<Conflict[]> r0VarConflicts$recommender_lib_release;
        View view;
        View view2;
        int i = WhenMappings.$EnumSwitchMapping$0[getEntryPoint(this.viewModel).ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 5) {
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if (oldOnboardingViewModel == null || (r0VarConflicts$recommender_lib_release = oldOnboardingViewModel.conflicts$recommender_lib_release()) == null || (conflictArr = (Conflict[]) r0VarConflicts$recommender_lib_release.getValue()) == null) {
                conflictArr = new Conflict[0];
            }
            int length = conflictArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    conflict = null;
                    break;
                }
                conflict = conflictArr[i2];
                if (conflict.getConflictType() == ConflictType.NO_TICKET || conflict.getConflictType() == ConflictType.NO_PARK_PASS) {
                    break;
                } else {
                    i2++;
                }
            }
            if (conflict != null) {
                ErrorFragment errorFragmentCreateErrorFragment = createErrorFragment(ErrorFragment.ErrorType.Conflict, conflict.getConflictType());
                this.conflictFragment = errorFragmentCreateErrorFragment;
                Intrinsics.checkNotNull(errorFragmentCreateErrorFragment, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
                errorFragmentCreateErrorFragment.showFragment(this);
                hideLoader();
            }
        } else {
            ConflictFragment conflictFragmentNewInstance = ConflictFragment.INSTANCE.newInstance();
            this.conflictFragment = conflictFragmentNewInstance;
            Intrinsics.checkNotNull(conflictFragmentNewInstance, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ConflictFragment");
            if (!conflictFragmentNewInstance.isVisible()) {
                FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                androidx.fragment.app.n0 n0VarR = childFragmentManager.r();
                Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction()");
                n0VarR.v(R.id.problem_fragment_container, conflictFragmentNewInstance);
                n0VarR.l();
            }
        }
        RecommenderBaseFragment recommenderBaseFragment = this.currentFragment;
        if (recommenderBaseFragment != null && (view2 = recommenderBaseFragment.getView()) != null) {
            view2.setImportantForAccessibility(4);
        }
        if (getBinding().viewPager.isEnabled()) {
            getBinding().viewPager.setEnabled(false);
            LottieLoaderFragment lottieLoaderFragment = this.loaderFragment;
            if (lottieLoaderFragment != null && (view = lottieLoaderFragment.getView()) != null) {
                view.setImportantForAccessibility(4);
            }
        }
        if (this.conflictFragment instanceof ErrorFragment) {
            setFragmentName("");
            fadeOut$default(this, null, 1, null);
        } else {
            setFragmentName(getRecommenderThemer().getString(MerlinStringType.NotSoFastScreenTitle));
            fadeIn$default(this, null, 1, null);
        }
    }

    private final void showDownForMaintenanceFragment() {
        DownForMaintenanceFragment downForMaintenanceFragmentNewInstance = DownForMaintenanceFragment.INSTANCE.newInstance();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        androidx.fragment.app.n0 n0VarR = childFragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction()");
        n0VarR.v(R.id.problem_fragment_container, downForMaintenanceFragmentNewInstance);
        n0VarR.l();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    private final void showErrorFragment(ErrorFragment.ErrorType type) {
        ErrorFragment errorFragmentCreateErrorFragment$default;
        androidx.lifecycle.r0<Integer> r0VarLoadVQFailureCount$recommender_lib_release;
        Integer num;
        if (type != ErrorFragment.ErrorType.VQ) {
            errorFragmentCreateErrorFragment$default = createErrorFragment$default(this, type, null, 2, null);
        } else {
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if (((oldOnboardingViewModel == null || (r0VarLoadVQFailureCount$recommender_lib_release = oldOnboardingViewModel.loadVQFailureCount$recommender_lib_release()) == null || (num = (Integer) r0VarLoadVQFailureCount$recommender_lib_release.getValue()) == null) ? 0 : num.intValue()) >= getRecommenderThemer().getInt(MerlinIntType.LoadVQMaxFailureCount)) {
                errorFragmentCreateErrorFragment$default = createErrorFragment$default(this, ErrorFragment.ErrorType.VQnoRetry, null, 2, null);
            } else {
                errorFragmentCreateErrorFragment$default = createErrorFragment$default(this, type, null, 2, null);
            }
        }
        this.conflictFragment = errorFragmentCreateErrorFragment$default;
        Intrinsics.checkNotNull(errorFragmentCreateErrorFragment$default, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
        errorFragmentCreateErrorFragment$default.showFragment(this);
        TransitionAnimationController transitionAnimationController = this.transitionAnimationController;
        if (transitionAnimationController != null) {
            TransitionAnimationController.fadeIn$default(transitionAnimationController, null, 1, null);
        }
        hideLoader();
        setFragmentName("");
    }

    public static /* synthetic */ void updateArguments$default(PrePlanningFragment prePlanningFragment, Bundle bundle, int i, Object obj) {
        if ((i & 1) != 0) {
            bundle = null;
        }
        prePlanningFragment.updateArguments(bundle);
    }

    private final void updateBackgroundProgressControlAccessibility() {
        Pair pair = TuplesKt.to(RecommenderThemerConstants.CURRENT, Integer.valueOf(this.currentPage));
        ViewPagerAdapter viewPagerAdapter = this.viewPagerAdapter;
        Intrinsics.checkNotNull(viewPagerAdapter, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.adapters.ViewPagerAdapter");
        com.disney.wdpro.support.util.b.C(getBinding().viewPager, new String[]{getRecommenderThemer().getString(MerlinStringType.BackgroundProgressControlAccessibility, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to(RecommenderThemerConstants.TOTAL, String.valueOf(viewPagerAdapter.getCount()))}))});
    }

    private final int validateDLRPages(int pageValue, boolean isOnBackPressed) {
        int i;
        ViewPagerAdapter viewPagerAdapter = this.viewPagerAdapter;
        int count = viewPagerAdapter != null ? viewPagerAdapter.getCount() : 0;
        int i2 = count * 2;
        if (getDestinationCode() == DestinationCode.DLR) {
            i = pageValue;
            for (int i3 = 0; !isNextDLRPageValid(i) && i3 < i2; i3++) {
                if (!isOnBackPressed) {
                    i++;
                    if (i >= count) {
                        break;
                    }
                } else {
                    i--;
                    if (i < 0) {
                        break;
                    }
                }
            }
        } else {
            i = pageValue;
        }
        if (isNextDLRPageValid(i)) {
            return i;
        }
        ((com.disney.wdpro.commons.f) this).crashHelper.recordHandledException(new IllegalStateException("No valid page found within iteration limit. pageValue " + pageValue));
        if (isNextDLRPageValid(0)) {
            return 0;
        }
        IllegalStateException illegalStateException = new IllegalStateException("Page 0 is not valid.");
        ((com.disney.wdpro.commons.f) this).crashHelper.recordHandledException(illegalStateException);
        throw illegalStateException;
    }

    static /* synthetic */ int validateDLRPages$default(PrePlanningFragment prePlanningFragment, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return prePlanningFragment.validateDLRPages(i, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void checkConflicts() throws NoWhenBranchMatchedException {
        conflictsCheck(new Conflict[0]);
    }

    public final void clearLampStateChangeListener() {
        LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment = this.uiFragment;
        if (lottieTransitionAnimationsFragment != null) {
            lottieTransitionAnimationsFragment.clearListener();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void conflictsCheck(@NotNull Conflict[] conflicts) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(conflicts, "conflicts");
        if (conflicts.length != 0) {
            showConflictFragment();
        } else {
            RecommenderBaseFragment recommenderBaseFragment = this.conflictFragment;
            advanceViewpager$default(this, recommenderBaseFragment != null ? recommenderBaseFragment.isVisible() : false, false, 2, null);
        }
    }

    public final void deepLinkNavigation(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        navigateDeepLink(url);
    }

    public final void exitFlow() {
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) != null) {
            r0VarOnboardingFlowEntryPoint$recommender_lib_release.setValue((Object) null);
        }
        requireActivity().finish();
    }

    public final void fadeIn(@Nullable Function0<Unit> fadeInCallback) {
        TransitionAnimationController transitionAnimationController;
        if (!isAdded() || (transitionAnimationController = this.transitionAnimationController) == null) {
            return;
        }
        transitionAnimationController.fadeIn(fadeInCallback);
    }

    public final void fadeOut(@Nullable Function0<Unit> fadeOutCallback) {
        TransitionAnimationController transitionAnimationController;
        if (!isAdded() || (transitionAnimationController = this.transitionAnimationController) == null) {
            return;
        }
        transitionAnimationController.fadeOut(fadeOutCallback);
    }

    @NotNull
    public final FragmentPreplanningBinding getBinding() {
        return (FragmentPreplanningBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    @NotNull
    public final com.disney.wdpro.commons.j getCommonsEnvironment() {
        com.disney.wdpro.commons.j jVar = this.commonsEnvironment;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonsEnvironment");
        return null;
    }

    @Nullable
    public final RecommenderBaseFragment getConflictFragment() {
        return this.conflictFragment;
    }

    @Nullable
    public final RecommenderBaseFragment getCurrentFragment() {
        return this.currentFragment;
    }

    public final int getCurrentPage() {
        return this.currentPage;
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

    @NotNull
    public final String getFragmentDisplayName(@Nullable RecommenderBaseFragment fragment) {
        if ((fragment instanceof WelcomeFragment) || (fragment instanceof OpeningFragment)) {
            return "";
        }
        if (fragment instanceof DateParkSelectorFragment) {
            return getRecommenderThemer().getString(MerlinStringType.DateParkTitle);
        }
        if (fragment instanceof CreatePartyFragment) {
            return getRecommenderThemer().getString(MerlinStringType.CreatePartyScreenTitle);
        }
        if (fragment instanceof MustDoFragment) {
            return getRecommenderThemer().getString(MerlinStringType.ExperiencesScreenTitle);
        }
        if (fragment instanceof InterestsFragment) {
            return getRecommenderThemer().getString(MerlinStringType.InterestsScreenTitle);
        }
        if (fragment instanceof PreferencesFragment) {
            return getRecommenderThemer().getString(MerlinStringType.PreferencesScreenTitle);
        }
        if (fragment instanceof ParkTimeFragment) {
            return getRecommenderThemer().getString(MerlinStringType.ParkTimeScreenTitle);
        }
        if (fragment instanceof JoinVirtualQueueFragment) {
            return getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueScreenTitle);
        }
        if (fragment instanceof GetExpeditedAccessFragment) {
            return getRecommenderThemer().getString(MerlinStringType.GetExpeditedAccessScreenTitle);
        }
        return fragment instanceof GetFlexExpeditedAccessFragment ? getRecommenderThemer().getString(MerlinStringType.GetFlexExpeditedAccessScreenTitle) : "";
    }

    @NotNull
    public final GlobalAnalytics getGlobalAnalytics() {
        GlobalAnalytics globalAnalytics = this.globalAnalytics;
        if (globalAnalytics != null) {
            return globalAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("globalAnalytics");
        return null;
    }

    public final boolean getHasSeenWelcomePage() {
        return this.hasSeenWelcomePage;
    }

    @Nullable
    public final LottieLoaderFragment getLoaderFragment() {
        return this.loaderFragment;
    }

    @Nullable
    public final Integer getMerlinStep(@NotNull RecommenderBaseFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ViewPagerAdapter viewPagerAdapter = this.viewPagerAdapter;
        if (viewPagerAdapter != null) {
            return Integer.valueOf(viewPagerAdapter.getItemMerlinStep(fragment));
        }
        return null;
    }

    @Nullable
    public final ErrorFragment.ErrorType getPrevErrorType() {
        return this.prevErrorType;
    }

    public final int getPreviousPage() {
        return this.previousPage;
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

    @NotNull
    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @Nullable
    public final LottieTransitionAnimationsFragment getUiFragment() {
        return this.uiFragment;
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Nullable
    public final ViewPagerAdapter getViewPagerAdapter() {
        return this.viewPagerAdapter;
    }

    public final void goToPage(int page, boolean isConflict) {
        int i;
        int i2;
        int currentItem = getBinding().viewPager.getCurrentItem();
        if (currentItem == page) {
            return;
        }
        RecommenderBaseFragment recommenderBaseFragment = this.currentFragment;
        if (recommenderBaseFragment instanceof OpeningFragment) {
            Intrinsics.checkNotNull(recommenderBaseFragment, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.OpeningFragment");
            ((OpeningFragment) recommenderBaseFragment).hideFragment();
        }
        int i3 = 0;
        boolean z = page > currentItem;
        int iAbs = Math.abs(currentItem - page);
        int i4 = currentItem - 1;
        if (z) {
            i4 = currentItem + 1;
        }
        int i5 = i4;
        while (i3 < iAbs && i5 >= 0) {
            ViewPagerAdapter viewPagerAdapter = this.viewPagerAdapter;
            Integer numValueOf = viewPagerAdapter != null ? Integer.valueOf(viewPagerAdapter.getCount()) : null;
            Intrinsics.checkNotNull(numValueOf);
            if (i5 >= numValueOf.intValue()) {
                return;
            }
            if (i3 == iAbs - 1 && isAdded()) {
                if (isConflict) {
                    TransitionAnimationController transitionAnimationController = this.transitionAnimationController;
                    if (transitionAnimationController != null) {
                        transitionAnimationController.changePage(i5, z, false, false, true, this.conflictFragment);
                    }
                } else {
                    TransitionAnimationController transitionAnimationController2 = this.transitionAnimationController;
                    if (transitionAnimationController2 != null) {
                        TransitionAnimationController.changePage$default(transitionAnimationController2, i5, z, false, false, false, null, 48, null);
                    }
                }
            }
            if (z) {
                i2 = i5 + 1;
                i = i2;
            } else {
                i = i5 - 1;
                i2 = iAbs;
            }
            this.currentPage = i2;
            updateBackgroundProgressControlAccessibility();
            i3++;
            i5 = i;
        }
    }

    public final void hideCharacter() {
        LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment = this.uiFragment;
        if (lottieTransitionAnimationsFragment != null) {
            lottieTransitionAnimationsFragment.hideLamp();
        }
    }

    @Override // com.disney.wdpro.recommender.core.fragments.ErrorFragment.ErrorListener
    public void hideErrorFragment(@NotNull ErrorFragment errorFragment) {
        Intrinsics.checkNotNullParameter(errorFragment, "errorFragment");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        androidx.fragment.app.n0 n0VarR = childFragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction()");
        n0VarR.u(errorFragment);
        n0VarR.l();
    }

    public final void hideFragmentTitle() {
        setFragmentNameAlpha(AnimUtils.SCALE_DOWN);
        setFragmentName("");
    }

    public final void hideLoader() {
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (((oldOnboardingViewModel == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue()) != null) {
            LottieLoaderFragment lottieLoaderFragment = this.loaderFragment;
            if (lottieLoaderFragment != null) {
                lottieLoaderFragment.hideLoading();
            }
            showFragmentTitle();
        }
    }

    @Override // com.disney.wdpro.recommender.core.fragments.DownForMaintenanceFragment.MaintenanceListener
    public void hideMaintenanceFragment(@NotNull DownForMaintenanceFragment downForMaintenanceFragment) {
        Intrinsics.checkNotNullParameter(downForMaintenanceFragment, "downForMaintenanceFragment");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        androidx.fragment.app.n0 n0VarR = childFragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction()");
        n0VarR.u(downForMaintenanceFragment);
        n0VarR.l();
    }

    public final void hidePeekView(@NotNull com.google.android.material.bottomsheet.b peekView) {
        Intrinsics.checkNotNullParameter(peekView, "peekView");
        RecommenderStackActivity recommenderStackActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(recommenderStackActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderStackActivity");
        recommenderStackActivityRequireActivity.hidePeekView(peekView);
        if (com.disney.wdpro.support.util.b.u(requireContext()).w()) {
            androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(viewLifecycleOwner), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(1000L, this, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean isDownForMaintenance() throws NoWhenBranchMatchedException {
        LockSwipeViewPager viewPager;
        boolean z = getRecommenderThemer().getBoolean(MerlinBooleanType.IsDownForMaintenance);
        if (z) {
            TransitionAnimationController transitionAnimationController = this.transitionAnimationController;
            if (transitionAnimationController != null && (viewPager = transitionAnimationController.getViewPager()) != null) {
                viewPager.setAlpha(AnimUtils.SCALE_DOWN);
            }
            hideCharacter();
            setFragmentName("");
            showDownForMaintenanceFragment();
        }
        return z;
    }

    public final boolean isViewPagerOnFragment(@NotNull RecommenderBaseFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return Intrinsics.areEqual(this.currentFragment, fragment);
    }

    public final boolean isViewPagerOnGetGeniePlusFragment() {
        return this.currentFragment instanceof GetGeniePlusFragment;
    }

    public final void navigateToExternalTest() {
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b("mdx://external/test").i("forwardUrl", "mdx://merlin/onboarding?merlinStep=1").i("backUrl", "mdx://merlin/onboarding?backNav=true").l().k();
        ActivityActions activityActions = getActivityActions();
        if (activityActions != null) {
            activityActions.navigateTo(deepLinkNavigationEntryK);
        }
    }

    /* JADX WARN: Code duplicated, block: B:145:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:147:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:148:0x01db  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0156, code lost:
    
        if (((r4 != null ? r4.getFragmentWithPosition(r1 - 1) : null) instanceof com.disney.wdpro.recommender.core.fragments.WelcomeFragment) != false) goto L151;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onBackPressed() {
        androidx.lifecycle.r0<Boolean> r0VarHasEnteredPark$recommender_lib_release;
        boolean z;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        int i;
        androidx.lifecycle.r0<Boolean> r0VarShowParkHopToggle$recommender_lib_release;
        androidx.lifecycle.r0<Boolean> r0VarHasGeniePlus$recommender_lib_release;
        String str;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        androidx.lifecycle.r0<GuestType> r0VarGuestType$recommender_lib_release;
        getRecommenderThemer().refreshDocuments();
        if (isDownForMaintenance()) {
            exitFlow();
        }
        RecommenderEntryPoint entryPoint = getEntryPoint(this.viewModel);
        int currentItem = getBinding().viewPager.getCurrentItem();
        this.previousPage = currentItem;
        ViewPagerAdapter viewPagerAdapter = this.viewPagerAdapter;
        Integer numValueOf = viewPagerAdapter != null ? Integer.valueOf(viewPagerAdapter.getGenerateItineraryMerlinStep()) : null;
        if (WhenMappings.$EnumSwitchMapping$1[getDestinationCode().ordinal()] == 1) {
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if (((oldOnboardingViewModel == null || (r0VarGuestType$recommender_lib_release = oldOnboardingViewModel.guestType$recommender_lib_release()) == null) ? null : (GuestType) r0VarGuestType$recommender_lib_release.getValue()) != GuestType.RESORT_GUEST) {
                RecommenderItineraryUtils.Companion companion = RecommenderItineraryUtils.INSTANCE;
                OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
                if (oldOnboardingViewModel2 == null || (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel2.selectedParkId$recommender_lib_release()) == null || (str = (String) r0VarSelectedParkId$recommender_lib_release.getValue()) == null) {
                    str = "";
                }
                if (companion.isPreParkOpen(str, getFacilityManager(), getTime())) {
                    z = true;
                }
            }
            z = false;
        } else {
            OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
            if ((oldOnboardingViewModel3 == null || (r0VarHasEnteredPark$recommender_lib_release = oldOnboardingViewModel3.hasEnteredPark$recommender_lib_release()) == null) ? false : Intrinsics.areEqual(r0VarHasEnteredPark$recommender_lib_release.getValue(), Boolean.TRUE)) {
                z = false;
            } else {
                z = true;
            }
        }
        if (entryPoint == RecommenderEntryPoint.Onboarding_RopeDrop) {
            RecommenderBaseFragment recommenderBaseFragment = this.currentFragment;
            if (recommenderBaseFragment instanceof GetFlexExpeditedAccessFragment) {
                if (!isVQEnabled() && !isEAEnabled()) {
                    OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
                    if ((oldOnboardingViewModel4 == null || (r0VarHasGeniePlus$recommender_lib_release = oldOnboardingViewModel4.hasGeniePlus$recommender_lib_release()) == null) ? false : Intrinsics.areEqual(r0VarHasGeniePlus$recommender_lib_release.getValue(), Boolean.TRUE)) {
                        exitFlow();
                        return true;
                    }
                }
            } else if (recommenderBaseFragment instanceof GetGeniePlusFragment) {
                if (!isVQEnabled() && !isEAEnabled()) {
                    RecommenderBaseFragment recommenderBaseFragment2 = this.currentFragment;
                    Intrinsics.checkNotNull(recommenderBaseFragment2, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.GetGeniePlusFragment");
                    ((GetGeniePlusFragment) recommenderBaseFragment2).onCurrentPageDeactivate();
                    exitFlow();
                    return true;
                }
            } else if ((recommenderBaseFragment instanceof GetExpeditedAccessFragment) && !isVQEnabled()) {
                exitFlow();
                return true;
            }
        }
        if (numValueOf != null && currentItem == numValueOf.intValue() && entryPoint != RecommenderEntryPoint.Onboarding_ParkHopper && entryPoint != RecommenderEntryPoint.Onboarding_PreArrival && entryPoint != RecommenderEntryPoint.Onboarding_DayOf_Onboarded) {
            hideLoader();
            currentItem--;
        }
        if ((this.currentFragment instanceof GetExpeditedAccessFragment) && !isVQEnabled()) {
            currentItem--;
        }
        RecommenderBaseFragment recommenderBaseFragment3 = this.currentFragment;
        if (recommenderBaseFragment3 instanceof GetGeniePlusFragment) {
            if (entryPoint == RecommenderEntryPoint.GeniePlusStandalone) {
                Intrinsics.checkNotNull(recommenderBaseFragment3, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.GetGeniePlusFragment");
                ((GetGeniePlusFragment) recommenderBaseFragment3).onCurrentPageDeactivate();
                exitFlow();
                return true;
            }
            if (z) {
                currentItem--;
            }
        }
        if ((recommenderBaseFragment3 instanceof GetFlexExpeditedAccessFragment) && z) {
            currentItem--;
        }
        if (currentItem != 0) {
            if (this.hasSeenWelcomePage) {
                ViewPagerAdapter viewPagerAdapter2 = this.viewPagerAdapter;
            }
            RecommenderBaseFragment recommenderBaseFragment4 = this.conflictFragment;
            if (recommenderBaseFragment4 != null && recommenderBaseFragment4.isVisible()) {
                getGlobalAnalytics().trackBackPressedOnboarding();
                RecommenderBaseFragment recommenderBaseFragment5 = this.conflictFragment;
                if (recommenderBaseFragment5 != null) {
                    recommenderBaseFragment5.hideFragment();
                }
                if (this.conflictFragment instanceof DownForMaintenanceFragment) {
                    exitFlow();
                } else if (numValueOf != null && currentItem == numValueOf.intValue()) {
                    goToPage(currentItem - 1, true);
                } else {
                    showCurrentPage();
                }
                this.conflictFragment = null;
                return true;
            }
            DaggerOptionalBaseFragment daggerOptionalBaseFragment = this.currentFragment;
            if (daggerOptionalBaseFragment != null) {
                if (daggerOptionalBaseFragment instanceof ItineraryFragment) {
                    getGlobalAnalytics().trackBackPressedItinerary();
                } else if (entryPoint != RecommenderEntryPoint.GeniePlusStandalone) {
                    getGlobalAnalytics().trackBackPressedOnboarding();
                }
                if (daggerOptionalBaseFragment instanceof ViewPageActions) {
                    ((ViewPageActions) daggerOptionalBaseFragment).onCurrentPageDeactivate();
                }
            }
            if (this.currentFragment instanceof MustDoFragment) {
                OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
                if (!((oldOnboardingViewModel5 == null || (r0VarShowParkHopToggle$recommender_lib_release = oldOnboardingViewModel5.showParkHopToggle$recommender_lib_release()) == null) ? false : Intrinsics.areEqual(r0VarShowParkHopToggle$recommender_lib_release.getValue(), Boolean.TRUE))) {
                    i = currentItem - 2;
                } else if (this.currentFragment instanceof GetFlexExpeditedAccessFragment) {
                    i = currentItem - 2;
                } else {
                    i = currentItem - 1;
                }
            } else if (this.currentFragment instanceof GetFlexExpeditedAccessFragment) {
                i = currentItem - 2;
            } else {
                i = currentItem - 1;
            }
            goToPage(validateDLRPages(i, true), false);
            return true;
        }
        getGlobalAnalytics().trackClosed();
        OldOnboardingViewModel oldOnboardingViewModel6 = this.viewModel;
        if (oldOnboardingViewModel6 != null && (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel6.onboardingFlowEntryPoint$recommender_lib_release()) != null) {
            r0VarOnboardingFlowEntryPoint$recommender_lib_release.setValue((Object) null);
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.recommender.core.fragments.ErrorFragment.ErrorListener
    public void onClickCta1() throws NoWhenBranchMatchedException {
        ConflictData jAMConflict;
        RecommenderBaseFragment recommenderBaseFragment = this.conflictFragment;
        Intrinsics.checkNotNull(recommenderBaseFragment, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
        switch (WhenMappings.$EnumSwitchMapping$2[((ErrorFragment) recommenderBaseFragment).getType().ordinal()]) {
            case 1:
                onBackPressed();
                break;
            case 2:
                RecommenderBaseFragment recommenderBaseFragment2 = this.conflictFragment;
                Intrinsics.checkNotNull(recommenderBaseFragment2, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
                ((ErrorFragment) recommenderBaseFragment2).hideFragment();
                onContinuePressed(true);
                break;
            case 3:
                RecommenderBaseFragment recommenderBaseFragment3 = this.conflictFragment;
                if (recommenderBaseFragment3 != null) {
                    recommenderBaseFragment3.hideFragment();
                }
                this.prevErrorType = null;
                retryGenerateItinerary();
                break;
            case 4:
                RecommenderBaseFragment recommenderBaseFragment4 = this.conflictFragment;
                Intrinsics.checkNotNull(recommenderBaseFragment4, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
                ((ErrorFragment) recommenderBaseFragment4).hideFragment();
                this.prevErrorType = null;
                retryPriorityExperienceSelection();
                break;
            case 5:
                RecommenderBaseFragment recommenderBaseFragment5 = this.conflictFragment;
                Intrinsics.checkNotNull(recommenderBaseFragment5, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
                ((ErrorFragment) recommenderBaseFragment5).hideFragment();
                this.prevErrorType = null;
                retryBuildItinerary();
                break;
            case 7:
                RecommenderBaseFragment recommenderBaseFragment6 = this.conflictFragment;
                Intrinsics.checkNotNull(recommenderBaseFragment6, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
                ConflictType conflictType = ((ErrorFragment) recommenderBaseFragment6).getConflictType();
                if (conflictType != null && (jAMConflict = getRecommenderThemer().getJAMConflict(conflictType)) != null) {
                    String themedString = getRecommenderThemer().getThemedString(jAMConflict.getErrorPrimaryCtaDeeplink(), MapsKt.mapOf(TuplesKt.to("site", getCommonsEnvironment().getWebBaseUrl())));
                    DeepLinkNavigationEntry deepLinkNavigationEntryK = StringsKt.startsWith$default(themedString, RecommenderConstants.HTTP, false, 2, (Object) null) ? new DeepLinkNavigationEntry.b(themedString).l().k() : new DeepLinkNavigationEntry.b(themedString).k();
                    ActivityActions activityActions = getActivityActions();
                    if (activityActions != null) {
                        activityActions.navigateTo(deepLinkNavigationEntryK);
                    }
                    break;
                }
                break;
            case 8:
                RecommenderBaseFragment recommenderBaseFragment7 = this.conflictFragment;
                Intrinsics.checkNotNull(recommenderBaseFragment7, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
                ((ErrorFragment) recommenderBaseFragment7).hideFragment();
                this.prevErrorType = null;
                retryGetPriorityExperiences();
                break;
            case RecommenderConstants.RECOMMENDER_LEVEL /* 9 */:
                RecommenderBaseFragment recommenderBaseFragment8 = this.conflictFragment;
                Intrinsics.checkNotNull(recommenderBaseFragment8, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
                ((ErrorFragment) recommenderBaseFragment8).hideFragment();
                this.prevErrorType = null;
                retryLoadDateAndPark();
                break;
            case 10:
                RecommenderBaseFragment recommenderBaseFragment9 = this.conflictFragment;
                Intrinsics.checkNotNull(recommenderBaseFragment9, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
                ((ErrorFragment) recommenderBaseFragment9).hideFragment();
                this.prevErrorType = null;
                retryGetLinkedGuests();
                break;
            case PriorityOrderConstantsGenieCards.EXISTING_PLAN_VQ_ALL_DAY_BOARDING_ORDER_LEVEL /* 11 */:
                RecommenderBaseFragment recommenderBaseFragment10 = this.conflictFragment;
                Intrinsics.checkNotNull(recommenderBaseFragment10, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
                ((ErrorFragment) recommenderBaseFragment10).hideFragment();
                this.prevErrorType = null;
                retryGetVirtualQueues();
                break;
            case 12:
                RecommenderBaseFragment recommenderBaseFragment11 = this.conflictFragment;
                Intrinsics.checkNotNull(recommenderBaseFragment11, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
                ((ErrorFragment) recommenderBaseFragment11).hideFragment();
                this.prevErrorType = null;
                retryGetExpeditedAccess();
                break;
            case 13:
                RecommenderBaseFragment recommenderBaseFragment12 = this.conflictFragment;
                Intrinsics.checkNotNull(recommenderBaseFragment12, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
                ((ErrorFragment) recommenderBaseFragment12).hideFragment();
                this.prevErrorType = null;
                retryGetFlexExpeditedAccess();
                break;
            case 14:
                RecommenderBaseFragment recommenderBaseFragment13 = this.conflictFragment;
                Intrinsics.checkNotNull(recommenderBaseFragment13, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
                ((ErrorFragment) recommenderBaseFragment13).hideFragment();
                this.prevErrorType = null;
                retryGetGeniePlus();
                break;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.recommender.core.fragments.ErrorFragment.ErrorListener
    public void onClickCta2() throws NoWhenBranchMatchedException {
        ConflictData jAMConflict;
        RecommenderBaseFragment recommenderBaseFragment = this.conflictFragment;
        Intrinsics.checkNotNull(recommenderBaseFragment, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
        switch (WhenMappings.$EnumSwitchMapping$2[((ErrorFragment) recommenderBaseFragment).getType().ordinal()]) {
            case 1:
            case 14:
                RecommenderBaseFragment recommenderBaseFragment2 = this.conflictFragment;
                if (recommenderBaseFragment2 != null) {
                    recommenderBaseFragment2.hideFragment();
                }
                onContinuePressed(true);
                break;
            case 3:
            case 6:
            case RecommenderConstants.RECOMMENDER_LEVEL /* 9 */:
            case 10:
                RecommenderBaseFragment recommenderBaseFragment3 = this.conflictFragment;
                if (recommenderBaseFragment3 != null) {
                    recommenderBaseFragment3.hideFragment();
                }
                exitFlow();
                break;
            case 4:
            case 5:
                RecommenderBaseFragment recommenderBaseFragment4 = this.conflictFragment;
                if (recommenderBaseFragment4 != null) {
                    recommenderBaseFragment4.hideFragment();
                }
                String str = getRecommenderThemer().getDestinationCode() == DestinationCode.WDW ? RecommenderConstants.WDW_SCHEME : RecommenderConstants.DLR_SCHEME;
                DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(str + "://" + com.disney.wdpro.commons.deeplink.x.MY_GENIE_DAY.getLink()).i(QueryParametersConstants.QP_TAB, QueryParametersConstants.TAB_DAY).k();
                ActivityActions activityActions = getActivityActions();
                if (activityActions != null) {
                    activityActions.navigateTo(deepLinkNavigationEntryK);
                }
                exitFlow();
                break;
            case 7:
                RecommenderBaseFragment recommenderBaseFragment5 = this.conflictFragment;
                Intrinsics.checkNotNull(recommenderBaseFragment5, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
                ConflictType conflictType = ((ErrorFragment) recommenderBaseFragment5).getConflictType();
                if (conflictType != null && (jAMConflict = getRecommenderThemer().getJAMConflict(conflictType)) != null) {
                    navigateDeepLink(getRecommenderThemer().getThemedString(jAMConflict.getErrorSecondaryCtaDeeplink(), MapsKt.mapOf(TuplesKt.to("site", getCommonsEnvironment().getWebBaseUrl()))));
                    break;
                }
                break;
            case 8:
                onContinuePressed$default(this, false, 1, null);
                break;
            case PriorityOrderConstantsGenieCards.EXISTING_PLAN_VQ_ALL_DAY_BOARDING_ORDER_LEVEL /* 11 */:
            case 12:
            case 13:
                RecommenderBaseFragment recommenderBaseFragment6 = this.conflictFragment;
                if (recommenderBaseFragment6 != null) {
                    recommenderBaseFragment6.hideFragment();
                }
                onContinuePressed$default(this, false, 1, null);
                break;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onContinuePressed(boolean skipNextPage) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<Conflict[]> r0VarConflicts$recommender_lib_release;
        Conflict[] conflictArr;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        getRecommenderThemer().refreshDocuments();
        this.prevErrorType = null;
        if (!((com.disney.wdpro.commons.f) this).authenticationManager.isUserAuthenticated()) {
            this.continueIfAuthenticated = true;
            ActivityActions activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.interfaces.ActivityActions");
            activity.getBaseNavigator().o(LightBoxNavigationEntry.Companion.getBuilderForSignIn(this).build());
            return;
        }
        if (isDownForMaintenance()) {
            return;
        }
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (((oldOnboardingViewModel == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue()) == null) {
            return;
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (r0VarConflicts$recommender_lib_release = oldOnboardingViewModel2.conflicts$recommender_lib_release()) != null && (conflictArr = (Conflict[]) r0VarConflicts$recommender_lib_release.getValue()) != null) {
            if (!(conflictArr.length == 0)) {
                showConflictFragment();
                return;
            }
        }
        advanceViewpager$default(this, false, skipNextPage, 1, null);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((RecommenderComponentProvider) applicationContext).getRecommenderComponent().inject(this);
        this.viewModel = (OldOnboardingViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(OldOnboardingViewModel.class);
        return inflater.inflate(R.layout.fragment_preplanning, container, false);
    }

    public void onDestroyView() {
        ViewPager viewPagerFindViewById;
        View view = getView();
        if (view != null && (viewPagerFindViewById = view.findViewById(R.id.view_pager)) != null) {
            ViewPager.j jVar = this.pageChangeListener;
            if (jVar != null) {
                viewPagerFindViewById.removeOnPageChangeListener(jVar);
            }
            viewPagerFindViewById.setAdapter((androidx.viewpager.widget.a) null);
        }
        this.pageChangeListener = null;
        this.viewPagerAdapter = null;
        this.transitionAnimationController = null;
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
    }

    public void onHiddenChanged(boolean hidden) {
        super/*com.disney.wdpro.commons.f*/.onHiddenChanged(hidden);
        if (hidden) {
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if (oldOnboardingViewModel != null) {
                oldOnboardingViewModel.pause();
                return;
            }
            return;
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null) {
            oldOnboardingViewModel2.resume();
        }
    }

    @Override // com.disney.wdpro.recommender.core.fragments.DownForMaintenanceFragment.MaintenanceListener
    public void onMaintenanceCtaClicked() {
        exitFlow();
    }

    public void onPause() {
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null) {
            oldOnboardingViewModel.pause();
        }
        super/*com.disney.wdpro.commons.f*/.onPause();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onResume() throws NoWhenBranchMatchedException {
        OldOnboardingViewModel oldOnboardingViewModel;
        super/*com.disney.wdpro.commons.f*/.onResume();
        if (!isHidden() && (oldOnboardingViewModel = this.viewModel) != null) {
            oldOnboardingViewModel.resume();
        }
        if (this.continueIfAuthenticated && ((com.disney.wdpro.commons.f) this).authenticationManager.isUserAuthenticated()) {
            this.continueIfAuthenticated = false;
            onContinuePressed$default(this, false, 1, null);
        }
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        androidx.lifecycle.r0<Long> r0VarOnboardingStartTime$recommender_lib_release;
        androidx.lifecycle.r0<Float> r0VarOnboardingBatteryStart$recommender_lib_release;
        androidx.lifecycle.r0<Conflict[]> r0VarConflicts$recommender_lib_release;
        androidx.lifecycle.r0<Boolean> r0VarHasGeniePlus$recommender_lib_release;
        androidx.lifecycle.r0<Long> r0VarRopeDropStartTime$recommender_lib_release;
        androidx.lifecycle.r0<Float> r0VarRopeDropBatteryStart$recommender_lib_release;
        boolean z;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release2;
        androidx.lifecycle.r0<Set<String>> r0VarSelectedPriorityExperiences$recommender_lib_release;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        androidx.lifecycle.r0<Boolean> r0VarHasOnboarded$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupViewObserving();
        getRecommenderThemer().refreshDocuments();
        RecommenderUserUtils.Companion companion = RecommenderUserUtils.INSTANCE;
        AuthenticationManager authenticationManager = ((com.disney.wdpro.commons.f) this).authenticationManager;
        Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
        if (companion.isNewUser(authenticationManager, getSharedPreferences()) && (oldOnboardingViewModel2 = this.viewModel) != null) {
            oldOnboardingViewModel2.clearLocalPreferences(true);
        }
        RecommenderEntryPoint entryPoint = getEntryPoint(this.viewModel);
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 != null) {
            oldOnboardingViewModel3.updateOnboardingFlowState$recommender_lib_release(entryPoint);
        }
        Bundle arguments = getArguments();
        RecommenderBaseFragment registeredFragment = null;
        String string = arguments != null ? arguments.getString("date", null) : null;
        int i = 2;
        Date serverDate$default = string != null ? IDateTimeUtils.parseServerDate$default(getDateTimeUtils(), string, (String) null, 2, (Object) null) : getDateTimeUtils().serverTodayStart();
        OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
        if (oldOnboardingViewModel4 != null && (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel4.selectedDate$recommender_lib_release()) != null) {
            r0VarSelectedDate$recommender_lib_release.setValue(Long.valueOf(serverDate$default.getTime()));
        }
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("parkId", "") : null;
        if (string2 != null && (oldOnboardingViewModel = this.viewModel) != null && (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel.selectedParkId$recommender_lib_release()) != null) {
            r0VarSelectedParkId$recommender_lib_release.setValue(StringUtils.ensureFacilityIdFormatThemePark(string2));
        }
        Bundle arguments3 = getArguments();
        Boolean boolValueOf = arguments3 != null ? Boolean.valueOf(arguments3.getBoolean("hasOnboarded", false)) : null;
        OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
        if (oldOnboardingViewModel5 != null && (r0VarHasOnboarded$recommender_lib_release = oldOnboardingViewModel5.hasOnboarded$recommender_lib_release()) != null) {
            r0VarHasOnboarded$recommender_lib_release.setValue(boolValueOf);
        }
        OldOnboardingViewModel oldOnboardingViewModel6 = this.viewModel;
        if (((oldOnboardingViewModel6 == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel6.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue()) == RecommenderEntryPoint.Onboarding_RopeDrop) {
            Set<String> stringSet = getSharedPreferences().getStringSet(RecommenderConstants.SAVED_EXPERIENCES, SetsKt.emptySet());
            OldOnboardingViewModel oldOnboardingViewModel7 = this.viewModel;
            if (oldOnboardingViewModel7 != null && (r0VarSelectedPriorityExperiences$recommender_lib_release = oldOnboardingViewModel7.selectedPriorityExperiences$recommender_lib_release()) != null) {
                r0VarSelectedPriorityExperiences$recommender_lib_release.setValue(stringSet);
            }
            String string3 = getSharedPreferences().getString(RecommenderConstants.REC_GET_ITINERARY_CACHE, null);
            String string4 = getSharedPreferences().getString(RecommenderConstants.REC_GET_HOME_TILE_CACHE, null);
            String string5 = getSharedPreferences().getString(RecommenderConstants.REC_BUILD_ITINERARY_CACHE, null);
            if (string3 == null) {
                string3 = string4 == null ? string5 : string4;
            }
            if (string3 != null) {
                Gson gsonCreate = new GsonBuilder().registerTypeAdapter(ResortCardViewModel.class, new GsonInterfaceAdapter()).registerTypeAdapter(DashboardContract.class, new GsonInterfaceAdapter()).create();
                V1ItineraryResponse v1ItineraryResponse = (V1ItineraryResponse) (gsonCreate == null ? gsonCreate.fromJson(string3, V1ItineraryResponse.class) : GsonInstrumentation.fromJson(gsonCreate, string3, V1ItineraryResponse.class));
                OldOnboardingViewModel oldOnboardingViewModel8 = this.viewModel;
                if (oldOnboardingViewModel8 != null && (r0VarGuestsInParty$recommender_lib_release2 = oldOnboardingViewModel8.guestsInParty$recommender_lib_release()) != null) {
                    List guests = v1ItineraryResponse.getGuests();
                    r0VarGuestsInParty$recommender_lib_release2.setValue(guests != null ? CollectionsKt.filterNotNull(guests) : null);
                }
            }
            OldOnboardingViewModel oldOnboardingViewModel9 = this.viewModel;
            if (((oldOnboardingViewModel9 == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel9.guestsInParty$recommender_lib_release()) == null) ? null : (List) r0VarGuestsInParty$recommender_lib_release.getValue()) == null) {
                showErrorFragment(ErrorFragment.ErrorType.Itinerary);
                return;
            }
        }
        if (getSharedPreferences().contains(RecommenderConstants.WELCOME_PAGE_SEEN_TIME)) {
            long j = getSharedPreferences().getLong(RecommenderConstants.WELCOME_PAGE_SEEN_TIME, 0L);
            Calendar calendarI = getTime().i();
            calendarI.setTimeInMillis(j);
            Calendar calendarI2 = getTime().i();
            calendarI2.clear();
            calendarI2.set(calendarI.get(1), calendarI.get(2), calendarI.get(5));
            Calendar calendarI3 = getTime().i();
            Calendar calendarI4 = getTime().i();
            calendarI4.clear();
            calendarI4.set(calendarI3.get(1), calendarI3.get(2), calendarI3.get(5));
            if (TimeUnit.MILLISECONDS.toDays(calendarI4.getTimeInMillis() - calendarI2.getTimeInMillis()) >= getRecommenderThemer().getInt(MerlinIntType.WelcomeMaxDaysSinceWelcomeSeen)) {
                getSharedPreferences().edit().remove(RecommenderConstants.WELCOME_PAGE_SEEN_TIME).apply();
                z = false;
            } else {
                z = true;
            }
            this.hasSeenWelcomePage = z;
        } else {
            this.hasSeenWelcomePage = false;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ViewPagerAdapter viewPagerAdapter = new ViewPagerAdapter(childFragmentManager, contextRequireContext, this, entryPoint);
        this.viewPagerAdapter = viewPagerAdapter;
        if (!viewPagerAdapter.getItems().isEmpty()) {
            int count = viewPagerAdapter.getCount();
            for (Object obj : viewPagerAdapter.getItems()) {
                if ((obj instanceof GenerateItineraryFragment) || (obj instanceof ItineraryFragment) || (obj instanceof PlaceholderFragment)) {
                    count--;
                }
            }
            LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment = this.uiFragment;
            if (lottieTransitionAnimationsFragment != null) {
                LottieTransitionAnimationsFragment.updateTotalProgressSteps$default(lottieTransitionAnimationsFragment, count, 0, 2, null);
            }
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[entryPoint.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            Intent intent = requireActivity().getIntent();
            int intExtra = intent.getIntExtra("level", -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            OldOnboardingViewModel oldOnboardingViewModel10 = this.viewModel;
            if (oldOnboardingViewModel10 != null && (r0VarOnboardingBatteryStart$recommender_lib_release = oldOnboardingViewModel10.onboardingBatteryStart$recommender_lib_release()) != null) {
                r0VarOnboardingBatteryStart$recommender_lib_release.setValue(Float.valueOf(intExtra / intExtra2));
            }
            OldOnboardingViewModel oldOnboardingViewModel11 = this.viewModel;
            if (oldOnboardingViewModel11 != null && (r0VarOnboardingStartTime$recommender_lib_release = oldOnboardingViewModel11.onboardingStartTime$recommender_lib_release()) != null) {
                r0VarOnboardingStartTime$recommender_lib_release.setValue(Long.valueOf(System.nanoTime()));
            }
        } else if (i2 == 4) {
            Intent intent2 = requireActivity().getIntent();
            int intExtra3 = intent2.getIntExtra("level", -1);
            int intExtra4 = intent2.getIntExtra("scale", -1);
            OldOnboardingViewModel oldOnboardingViewModel12 = this.viewModel;
            if (oldOnboardingViewModel12 != null && (r0VarRopeDropBatteryStart$recommender_lib_release = oldOnboardingViewModel12.ropeDropBatteryStart$recommender_lib_release()) != null) {
                r0VarRopeDropBatteryStart$recommender_lib_release.setValue(Float.valueOf(intExtra3 / intExtra4));
            }
            OldOnboardingViewModel oldOnboardingViewModel13 = this.viewModel;
            if (oldOnboardingViewModel13 != null && (r0VarRopeDropStartTime$recommender_lib_release = oldOnboardingViewModel13.ropeDropStartTime$recommender_lib_release()) != null) {
                r0VarRopeDropStartTime$recommender_lib_release.setValue(Long.valueOf(System.nanoTime()));
            }
        }
        if (entryPoint != RecommenderEntryPoint.Onboarding_RopeDrop || isVQEnabled()) {
            i = 0;
        } else if (isEAEnabled()) {
            i = 1;
        } else {
            OldOnboardingViewModel oldOnboardingViewModel14 = this.viewModel;
            if ((oldOnboardingViewModel14 == null || (r0VarHasGeniePlus$recommender_lib_release = oldOnboardingViewModel14.hasGeniePlus$recommender_lib_release()) == null) ? false : Intrinsics.areEqual(r0VarHasGeniePlus$recommender_lib_release.getValue(), Boolean.TRUE)) {
                i = 3;
            }
        }
        ViewPagerAdapter viewPagerAdapter2 = this.viewPagerAdapter;
        Fragment item = viewPagerAdapter2 != null ? viewPagerAdapter2.getItem(i) : null;
        this.currentFragment = item instanceof RecommenderBaseFragment ? (RecommenderBaseFragment) item : null;
        getBinding().viewPager.setAdapter(this.viewPagerAdapter);
        ViewPager.j jVar = new ViewPager.j() { // from class: com.disney.wdpro.recommender.core.fragments.PrePlanningFragment.onViewCreated.4
            public void onPageScrollStateChanged(int state) {
            }

            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            public void onPageSelected(int position) {
                RecommenderBaseFragment registeredFragment2;
                PrePlanningFragment prePlanningFragment = PrePlanningFragment.this;
                ViewPagerAdapter viewPagerAdapter3 = prePlanningFragment.getViewPagerAdapter();
                if (viewPagerAdapter3 != null) {
                    LockSwipeViewPager lockSwipeViewPager = PrePlanningFragment.this.getBinding().viewPager;
                    Intrinsics.checkNotNullExpressionValue(lockSwipeViewPager, "viewPager");
                    registeredFragment2 = viewPagerAdapter3.getRegisteredFragment(lockSwipeViewPager, position);
                } else {
                    registeredFragment2 = null;
                }
                prePlanningFragment.setCurrentFragment(registeredFragment2);
                DaggerOptionalBaseFragment currentFragment = PrePlanningFragment.this.getCurrentFragment();
                if (currentFragment != null) {
                    PrePlanningFragment prePlanningFragment2 = PrePlanningFragment.this;
                    if (currentFragment instanceof ViewPageActions) {
                        ((ViewPageActions) currentFragment).onCurrentPageActivate();
                    }
                    prePlanningFragment2.showFragmentTitle();
                    if (com.disney.wdpro.support.util.b.u(prePlanningFragment2.requireContext()).w()) {
                        androidx.lifecycle.e0 viewLifecycleOwner = prePlanningFragment2.getViewLifecycleOwner();
                        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(viewLifecycleOwner), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new PrePlanningFragment$onViewCreated$4$onPageSelected$1$1(300L, prePlanningFragment2, null), 3, (Object) null);
                    }
                }
            }
        };
        this.pageChangeListener = jVar;
        getBinding().viewPager.addOnPageChangeListener(jVar);
        TextView textView = getBinding().fragmentNameDisplay;
        ViewPagerAdapter viewPagerAdapter3 = this.viewPagerAdapter;
        if (viewPagerAdapter3 != null) {
            LockSwipeViewPager lockSwipeViewPager = getBinding().viewPager;
            Intrinsics.checkNotNullExpressionValue(lockSwipeViewPager, "viewPager");
            registeredFragment = viewPagerAdapter3.getRegisteredFragment(lockSwipeViewPager, i);
        }
        textView.setText(getFragmentDisplayName(registeredFragment));
        androidx.fragment.app.r activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment2 = this.uiFragment;
        LockSwipeViewPager lockSwipeViewPager2 = getBinding().viewPager;
        Intrinsics.checkNotNullExpressionValue(lockSwipeViewPager2, "viewPager");
        TextView textView2 = getBinding().fragmentNameDisplay;
        Intrinsics.checkNotNullExpressionValue(textView2, "fragmentNameDisplay");
        com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) this).crashHelper;
        Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
        this.transitionAnimationController = new TransitionAnimationController(activity, lottieTransitionAnimationsFragment2, lockSwipeViewPager2, textView2, oVar);
        OldOnboardingViewModel oldOnboardingViewModel15 = this.viewModel;
        if (oldOnboardingViewModel15 != null && (r0VarConflicts$recommender_lib_release = oldOnboardingViewModel15.conflicts$recommender_lib_release()) != null) {
            r0VarConflicts$recommender_lib_release.setValue(new Conflict[0]);
        }
        if (i > 0) {
            getBinding().viewPager.setCurrentItem(i, true);
        }
        updateBackgroundProgressControlAccessibility();
    }

    public final void pauseCharacter() {
        LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment = this.uiFragment;
        if (lottieTransitionAnimationsFragment != null) {
            lottieTransitionAnimationsFragment.pauseCharacter();
        }
    }

    public final void playIdle() {
        LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment = this.uiFragment;
        if (lottieTransitionAnimationsFragment != null) {
            lottieTransitionAnimationsFragment.playIdle();
        }
    }

    public final void playIntro() {
        LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment = this.uiFragment;
        if (lottieTransitionAnimationsFragment != null) {
            lottieTransitionAnimationsFragment.playIntro();
        }
    }

    public final void playOutro(@NotNull OnLampStateChangeListener stateChangeListener) {
        Intrinsics.checkNotNullParameter(stateChangeListener, "stateChangeListener");
        LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment = this.uiFragment;
        if (lottieTransitionAnimationsFragment != null) {
            lottieTransitionAnimationsFragment.playOutro(stateChangeListener);
        }
    }

    public final void playSpecial() {
        LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment = this.uiFragment;
        if (lottieTransitionAnimationsFragment != null) {
            lottieTransitionAnimationsFragment.playSpecial();
        }
    }

    public final void requestFragmentNameFocusForAccessibility() {
        RecommenderAccessibilityUtils.Companion companion = RecommenderAccessibilityUtils.INSTANCE;
        TextView textView = getBinding().fragmentNameDisplay;
        Intrinsics.checkNotNullExpressionValue(textView, "fragmentNameDisplay");
        companion.requestAccessibilityFocus(textView);
    }

    public final void retryBuildItinerary() {
        RecommenderBaseFragment recommenderBaseFragment = this.currentFragment;
        if (recommenderBaseFragment != null) {
            GenerateItineraryFragment generateItineraryFragment = recommenderBaseFragment instanceof GenerateItineraryFragment ? (GenerateItineraryFragment) recommenderBaseFragment : null;
            if (generateItineraryFragment != null) {
                generateItineraryFragment.retryGenerateItinerary();
            }
        }
    }

    public final void retryGenerateItinerary() {
        RecommenderBaseFragment recommenderBaseFragment = this.currentFragment;
        if (recommenderBaseFragment == null || !(recommenderBaseFragment instanceof GenerateItineraryFragment)) {
            return;
        }
        Intrinsics.checkNotNull(recommenderBaseFragment, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.GenerateItineraryFragment");
        ((GenerateItineraryFragment) recommenderBaseFragment).retryGenerateItinerary();
    }

    public final void retryGetExpeditedAccess() {
        RecommenderBaseFragment recommenderBaseFragment = this.currentFragment;
        if (recommenderBaseFragment == null || !(recommenderBaseFragment instanceof GetExpeditedAccessFragment)) {
            return;
        }
        Intrinsics.checkNotNull(recommenderBaseFragment, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.GetExpeditedAccessFragment");
        ((GetExpeditedAccessFragment) recommenderBaseFragment).retryGetExpeditedAccess();
    }

    public final void retryGetFlexExpeditedAccess() {
        RecommenderBaseFragment recommenderBaseFragment = this.currentFragment;
        if (recommenderBaseFragment == null || !(recommenderBaseFragment instanceof GetFlexExpeditedAccessFragment)) {
            return;
        }
        Intrinsics.checkNotNull(recommenderBaseFragment, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.GetFlexExpeditedAccessFragment");
        ((GetFlexExpeditedAccessFragment) recommenderBaseFragment).retryGetFlexExpeditedAccess();
    }

    public final void retryGetGeniePlus() {
        RecommenderBaseFragment recommenderBaseFragment = this.currentFragment;
        if (recommenderBaseFragment == null || !(recommenderBaseFragment instanceof GetGeniePlusFragment)) {
            return;
        }
        Intrinsics.checkNotNull(recommenderBaseFragment, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.GetGeniePlusFragment");
        ((GetGeniePlusFragment) recommenderBaseFragment).retryGetGeniePlus();
    }

    public final void retryGetLinkedGuests() {
        RecommenderBaseFragment recommenderBaseFragment = this.currentFragment;
        if (recommenderBaseFragment == null || !(recommenderBaseFragment instanceof CreatePartyFragment)) {
            return;
        }
        Intrinsics.checkNotNull(recommenderBaseFragment, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.CreatePartyFragment");
        ((CreatePartyFragment) recommenderBaseFragment).retryGetLinkedGuests();
    }

    public final void retryGetPriorityExperiences() {
        RecommenderBaseFragment recommenderBaseFragment = this.currentFragment;
        if (recommenderBaseFragment == null || !(recommenderBaseFragment instanceof OpeningFragment)) {
            return;
        }
        Intrinsics.checkNotNull(recommenderBaseFragment, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.OpeningFragment");
        ((OpeningFragment) recommenderBaseFragment).retryGetExperiences();
    }

    public final void retryGetVirtualQueues() {
        RecommenderBaseFragment recommenderBaseFragment = this.currentFragment;
        if (recommenderBaseFragment == null || !(recommenderBaseFragment instanceof JoinVirtualQueueFragment)) {
            return;
        }
        Intrinsics.checkNotNull(recommenderBaseFragment, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.JoinVirtualQueueFragment");
        ((JoinVirtualQueueFragment) recommenderBaseFragment).retryGetVirtualQueues();
    }

    public final void retryLoadDateAndPark() {
        RecommenderBaseFragment recommenderBaseFragment = this.currentFragment;
        if (recommenderBaseFragment == null || !(recommenderBaseFragment instanceof WelcomeFragment)) {
            return;
        }
        Intrinsics.checkNotNull(recommenderBaseFragment, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.WelcomeFragment");
        ((WelcomeFragment) recommenderBaseFragment).retryLoadDateAndPark();
    }

    public final void retryPriorityExperienceSelection() {
        RecommenderBaseFragment recommenderBaseFragment = this.currentFragment;
        if (recommenderBaseFragment != null) {
            if (recommenderBaseFragment instanceof PreferencesFragment) {
                ((PreferencesFragment) recommenderBaseFragment).retryPriorityExperienceSelection();
            } else if (recommenderBaseFragment instanceof MustDoFragment) {
                ((MustDoFragment) recommenderBaseFragment).retryContinueButton();
            }
        }
    }

    public final void setCommonsEnvironment(@NotNull com.disney.wdpro.commons.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<set-?>");
        this.commonsEnvironment = jVar;
    }

    public final void setConflictFragment(@Nullable RecommenderBaseFragment recommenderBaseFragment) {
        this.conflictFragment = recommenderBaseFragment;
    }

    public final void setCurrentFragment(@Nullable RecommenderBaseFragment recommenderBaseFragment) {
        this.currentFragment = recommenderBaseFragment;
    }

    public final void setCurrentPage(int i) {
        this.currentPage = i;
    }

    public final void setDateTimeUtils(@NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "<set-?>");
        this.dateTimeUtils = dateTimeUtils;
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setFragmentName(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, RecommenderThemerConstants.TEXT);
        LottieLoaderFragment lottieLoaderFragment = this.loaderFragment;
        if (lottieLoaderFragment != null && (lottieLoaderFragment == null || lottieLoaderFragment.isLoadingVisible())) {
            text = null;
        }
        if (text == null) {
            text = "";
        }
        getBinding().fragmentNameDisplay.setText(text);
        getBinding().fragmentNameDisplay.setContentDescription(text);
        if (StringsKt.isBlank(text)) {
            return;
        }
        getBinding().fragmentNameDisplay.requestFocus();
    }

    public final void setFragmentNameAlpha(float alpha) {
        TextView textView = getBinding().fragmentNameDisplay;
        androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(viewLifecycleOwner), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new PrePlanningFragment$setFragmentNameAlpha$1$1(textView, alpha, null), 3, (Object) null);
    }

    public final void setGlobalAnalytics(@NotNull GlobalAnalytics globalAnalytics) {
        Intrinsics.checkNotNullParameter(globalAnalytics, "<set-?>");
        this.globalAnalytics = globalAnalytics;
    }

    public final void setLoaderFragment(@Nullable LottieLoaderFragment lottieLoaderFragment) {
        this.loaderFragment = lottieLoaderFragment;
    }

    public final void setPrevErrorType(@Nullable ErrorFragment.ErrorType errorType) {
        this.prevErrorType = errorType;
    }

    public final void setPreviousPage(int i) {
        this.previousPage = i;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setUiFragment(@Nullable LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment) {
        this.uiFragment = lottieTransitionAnimationsFragment;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void setViewPagerAdapter(@Nullable ViewPagerAdapter viewPagerAdapter) {
        this.viewPagerAdapter = viewPagerAdapter;
    }

    public final void showCharacter() {
        LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment = this.uiFragment;
        if (lottieTransitionAnimationsFragment != null) {
            lottieTransitionAnimationsFragment.showLamp();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showCurrentPage() {
        TransitionAnimationController transitionAnimationController;
        View view;
        if (!getBinding().viewPager.isEnabled()) {
            getBinding().viewPager.setEnabled(true);
            LottieLoaderFragment lottieLoaderFragment = this.loaderFragment;
            if (lottieLoaderFragment != null && (view = lottieLoaderFragment.getView()) != null) {
                view.setImportantForAccessibility(1);
            }
        }
        if (isAdded() && (transitionAnimationController = this.transitionAnimationController) != null) {
            TransitionAnimationController.changePage$default(transitionAnimationController, getBinding().viewPager.getCurrentItem(), false, false, false, false, null, 48, null);
        }
        RecommenderBaseFragment recommenderBaseFragment = this.currentFragment;
        if (recommenderBaseFragment != 0) {
            View view2 = recommenderBaseFragment.getView();
            if (view2 != null) {
                view2.setImportantForAccessibility(2);
            }
            if (recommenderBaseFragment instanceof ViewPageActions) {
                ((ViewPageActions) recommenderBaseFragment).onCurrentPageActivate();
            }
            setFragmentName(getFragmentDisplayName(recommenderBaseFragment));
        }
    }

    public final void showFragmentTitle() {
        setFragmentName(getFragmentDisplayName(this.currentFragment));
        setFragmentNameAlpha(1.0f);
    }

    public final void showJamFragment(@Nullable List<? extends ILinkedGuest> guests, @Nullable Conflict[] conflicts) {
        androidx.lifecycle.r0<Conflict[]> r0VarConflicts$recommender_lib_release;
        JAMFragment.Companion companion = JAMFragment.INSTANCE;
        if (guests == null) {
            guests = CollectionsKt.emptyList();
        }
        if (conflicts == null) {
            conflicts = new Conflict[0];
        }
        JAMFragment jAMFragmentNewInstance = companion.newInstance(guests, conflicts);
        this.conflictFragment = jAMFragmentNewInstance;
        Intrinsics.checkNotNull(jAMFragmentNewInstance, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.JAMFragment");
        if (!jAMFragmentNewInstance.isVisible()) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            androidx.fragment.app.n0 n0VarR = childFragmentManager.r();
            Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction()");
            n0VarR.v(R.id.problem_fragment_container, jAMFragmentNewInstance);
            n0VarR.l();
        }
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (r0VarConflicts$recommender_lib_release = oldOnboardingViewModel.conflicts$recommender_lib_release()) == null) {
            return;
        }
        r0VarConflicts$recommender_lib_release.setValue(new Conflict[0]);
    }

    public final void showLoader(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LottieLoaderFragment lottieLoaderFragment = this.loaderFragment;
        if (lottieLoaderFragment != null) {
            LottieLoaderFragment.showLoading$default(lottieLoaderFragment, message, false, 2, null);
        }
        hideFragmentTitle();
    }

    public final void showPeekView(@NotNull com.google.android.material.bottomsheet.b peekView) {
        Intrinsics.checkNotNullParameter(peekView, "peekView");
        RecommenderStackActivity recommenderStackActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(recommenderStackActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderStackActivity");
        recommenderStackActivityRequireActivity.showPeekView(peekView);
    }

    public final void showPeekViewNow(@NotNull com.google.android.material.bottomsheet.b peekView) {
        Intrinsics.checkNotNullParameter(peekView, "peekView");
        RecommenderStackActivity recommenderStackActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNull(recommenderStackActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.RecommenderStackActivity");
        recommenderStackActivityRequireActivity.showPeekViewNow(peekView);
    }

    public final boolean switchOnboardingState(@NotNull RecommenderBaseFragment currentFragment, int currentPosition, @NotNull RecommenderEntryPoint newEntryPoint) {
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        Intrinsics.checkNotNullParameter(currentFragment, "currentFragment");
        Intrinsics.checkNotNullParameter(newEntryPoint, "newEntryPoint");
        ViewPagerAdapter viewPagerAdapter = this.viewPagerAdapter;
        if (viewPagerAdapter == null) {
            return false;
        }
        boolean zSwitchOnboardingState = viewPagerAdapter.switchOnboardingState(currentFragment, currentPosition, newEntryPoint);
        if (zSwitchOnboardingState) {
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if (oldOnboardingViewModel != null && (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) != null) {
                r0VarOnboardingFlowEntryPoint$recommender_lib_release.setValue(newEntryPoint);
            }
            if (!viewPagerAdapter.getItems().isEmpty()) {
                int count = viewPagerAdapter.getCount();
                for (Object obj : viewPagerAdapter.getItems()) {
                    if ((obj instanceof GenerateItineraryFragment) || (obj instanceof ItineraryFragment) || (obj instanceof PlaceholderFragment)) {
                        count--;
                    }
                }
                LottieTransitionAnimationsFragment lottieTransitionAnimationsFragment = this.uiFragment;
                if (lottieTransitionAnimationsFragment != null) {
                    lottieTransitionAnimationsFragment.updateTotalProgressSteps(count, currentPosition);
                }
            }
        }
        return zSwitchOnboardingState;
    }

    public final void updateArguments(@Nullable Bundle args) {
        int i;
        if (args == null || (i = args.getInt("merlinStep", -1)) <= -1) {
            return;
        }
        goToPage(i, false);
    }
}
