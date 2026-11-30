package com.disney.wdpro.myplanrevamp.adapters;

import android.animation.Animator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieListener;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.baidu.platform.comapi.map.MapController;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.RelatedTickets;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.adapters.FinderAdapterUtils;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.facilityui.fragments.ParkHoursFragment;
import com.disney.wdpro.facilityui.manager.FacilityUIManager;
import com.disney.wdpro.facilityui.manager.ParkHoursManager;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderDetailShowTimeItem;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.SchedulesAndWaitTimesWrapper;
import com.disney.wdpro.facilityui.util.DateTimeUtil;
import com.disney.wdpro.facilityui.util.FacilityConstantsKt;
import com.disney.wdpro.facilityui.util.PropertyUtil;
import com.disney.wdpro.facilityui.util.SchedulesFilter;
import com.disney.wdpro.facilityui.util.StatusType;
import com.disney.wdpro.myplanrevamp.constants.MyPlanConstants;
import com.disney.wdpro.myplanrevamp.databinding.CellMyplanFootAddItemBinding;
import com.disney.wdpro.myplanrevamp.databinding.CellMyplanNoItemLayoutBinding;
import com.disney.wdpro.myplanrevamp.databinding.CellMyplanPremierItemBinding;
import com.disney.wdpro.myplanrevamp.databinding.CellMyplanPurchasedItemBinding;
import com.disney.wdpro.myplanrevamp.databinding.CellMyplanWishItemBinding;
import com.disney.wdpro.myplanrevamp.model.CommonConfiguration;
import com.disney.wdpro.myplanrevamp.model.DisplayInfo;
import com.disney.wdpro.myplanrevamp.model.EarlyEntryItem;
import com.disney.wdpro.myplanrevamp.model.EntitlementType;
import com.disney.wdpro.myplanrevamp.model.Plan;
import com.disney.wdpro.myplanrevamp.model.PlanItem;
import com.disney.wdpro.myplanrevamp.model.PremierItem;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingConstants;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.utlis.CloseCopyUtils;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanFacilityAdapterUtils;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanListUtil;
import com.disney.wdpro.myplanrevamp.utlis.MyPlanReminderAdaptationFactory;
import com.disney.wdpro.myplanrevamp.utlis.ParkHoursUtils;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.MyPlanGengeralConfiguration;
import com.disney.wdpro.support.acp.model.MyPlanListPage;
import com.disney.wdpro.support.acp.model.NoFacilityView;
import com.disney.wdpro.support.acp.model.QRCodeArea;
import com.disney.wdpro.support.acp.model.ReminderSettingConfig;
import com.disney.wdpro.support.calendar.mulan_calender.util.DateUtil;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.support.util.ViewExtensionKt;
import com.disney.wdpro.support.views.SlidingUpPanelLayout;
import com.disney.wdpro.support.widget.CircleImageView;
import com.google.android.material.textview.MaterialTextView;
import com.google.common.collect.ArrayListMultimap;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u009e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 §\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004§\u0001¨\u0001Bq\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000e\u0010F\u001a\u00020\u00142\u0006\u0010G\u001a\u00020@J\u0018\u0010H\u001a\u00020\u00022\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\"H\u0016J\u0018\u0010L\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00022\u0006\u0010N\u001a\u00020\"H\u0016J&\u0010L\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00022\u0006\u0010N\u001a\u00020\"2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020P0\u0004H\u0016J\u0018\u0010Q\u001a\u00020\u00142\u0006\u0010M\u001a\u00020R2\u0006\u0010N\u001a\u00020\"H\u0002J\u0010\u0010S\u001a\u00020\u00142\u0006\u0010M\u001a\u00020TH\u0002J\u0010\u0010U\u001a\u00020\u00142\u0006\u0010M\u001a\u00020VH\u0002J(\u0010W\u001a\u00020\u00142\u0006\u0010M\u001a\u00020X2\u0006\u0010Y\u001a\u00020\u00052\u0006\u0010N\u001a\u00020\"2\u0006\u0010Z\u001a\u000200H\u0002J\u001c\u0010[\u001a\u00020\u00142\b\u0010\\\u001a\u0004\u0018\u00010]2\b\u0010^\u001a\u0004\u0018\u000108H\u0002J(\u0010_\u001a\u00020\u00142\u0006\u0010`\u001a\u00020R2\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020\"2\u0006\u0010N\u001a\u00020\"H\u0002J(\u0010d\u001a\u00020\u00142\u0006\u0010M\u001a\u00020e2\u0006\u0010Y\u001a\u00020\u00052\u0006\u0010c\u001a\u00020\"2\u0006\u0010N\u001a\u00020\"H\u0002J\b\u0010f\u001a\u00020\"H\u0016J\u0006\u0010g\u001a\u00020\u0014J\u001c\u0010h\u001a\u00020\u00142\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00050j2\u0006\u0010N\u001a\u00020\"J\u0016\u0010k\u001a\u00020\u00142\u0006\u0010l\u001a\u00020\"2\u0006\u0010m\u001a\u00020\"J\u0014\u0010n\u001a\u00020\u00142\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00050jJ\u0010\u0010o\u001a\u00020\u00142\b\u0010p\u001a\u0004\u0018\u00010qJ\u001e\u0010r\u001a\u00020\u00142\u000e\u0010i\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010j2\u0006\u0010/\u001a\u000200J&\u0010s\u001a\u00020\u00142\u0006\u0010A\u001a\u00020B2\u000e\u0010i\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010j2\u0006\u0010/\u001a\u000200J(\u0010s\u001a\u00020\u00142\u000e\u0010i\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010j2\u0006\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u000200J\u000e\u0010t\u001a\u00020\u00142\u0006\u00102\u001a\u000203J\u000e\u0010u\u001a\u00020\u00142\u0006\u00104\u001a\u000205J\u001a\u0010v\u001a\u00020\u00142\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020907J\u001a\u0010w\u001a\u00020\u00142\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020;07J\u001a\u0010x\u001a\u00020\u00142\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020807J\u000e\u0010y\u001a\u00020\u00142\u0006\u0010=\u001a\u00020>J\u000e\u0010z\u001a\u00020\u00142\u0006\u0010A\u001a\u00020BJ\u0018\u0010{\u001a\u0002082\u0006\u0010|\u001a\u0002082\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0018\u0010}\u001a\u0002082\u0006\u0010|\u001a\u0002082\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010~\u001a\u0002002\u0006\u0010\u007f\u001a\u00020bH\u0002J\u0011\u0010\u0080\u0001\u001a\u0002002\u0006\u0010\u007f\u001a\u00020bH\u0002J5\u0010\u0081\u0001\u001a\u0002002\u000e\u0010\u0082\u0001\u001a\t\u0012\u0005\u0012\u00030\u0083\u00010j2\u0007\u0010\u0084\u0001\u001a\u00020b2\b\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u0087\u0001\u001a\u000208H\u0002J\u001c\u0010\u0088\u0001\u001a\u0002002\b\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0007\u0010\u0089\u0001\u001a\u000208H\u0002J\u0011\u0010\u008a\u0001\u001a\u00020\"2\u0006\u0010N\u001a\u00020\"H\u0016J\u0011\u0010\u008d\u0001\u001a\u0002002\u0006\u0010N\u001a\u00020\"H\u0002J\u001a\u0010\u008e\u0001\u001a\u00020\u00142\u0007\u0010\u008f\u0001\u001a\u00020J2\u0006\u0010N\u001a\u00020\"H\u0002J\u001a\u0010\u0090\u0001\u001a\u00020\u00142\u0007\u0010\u0091\u0001\u001a\u00020]2\u0006\u0010N\u001a\u00020\"H\u0002J\u001b\u0010\u0092\u0001\u001a\u00020\u00142\b\u0010\u0093\u0001\u001a\u00030\u0094\u00012\u0006\u0010M\u001a\u00020\u0002H\u0002J/\u0010\u0095\u0001\u001a\u00020\u00142\b\u0010\u0096\u0001\u001a\u00030\u0097\u00012\b\u0010\u0098\u0001\u001a\u00030\u0099\u00012\b\u0010\u009a\u0001\u001a\u00030\u0099\u00012\u0006\u0010N\u001a\u00020\"H\u0002J'\u0010\u009b\u0001\u001a\u00020\u00142\b\u0010\u0096\u0001\u001a\u00030\u0097\u00012\b\u0010\u0098\u0001\u001a\u00030\u0099\u00012\b\u0010\u009a\u0001\u001a\u00030\u0099\u0001H\u0002J\u0013\u0010\u009c\u0001\u001a\u00020\u00142\b\u0010\u0096\u0001\u001a\u00030\u0097\u0001H\u0002J\u001a\u0010\u009d\u0001\u001a\u00020\u00142\u0007\u0010\u009e\u0001\u001a\u00020]2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u001d\u0010\u009f\u0001\u001a\u00020\u00142\b\u0010|\u001a\u0004\u0018\u0001082\b\u0010\u0085\u0001\u001a\u00030\u0086\u0001H\u0002J\u001c\u0010 \u0001\u001a\u00020\u00142\u0007\u0010¡\u0001\u001a\u00020\"2\b\u0010¢\u0001\u001a\u00030£\u0001H\u0002J(\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050j2\t\u0010¥\u0001\u001a\u0004\u0018\u00010B2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u001d\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050j2\f\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00050jH\u0002R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\"X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\"X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\"X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\"X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\"X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\"X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\"X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\"X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\"X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\"X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\"X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\"X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00106\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020907X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010:\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020;07X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010<\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020807X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010?\u001a\u0004\u0018\u00010@X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010BX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010C\u001a\u0004\u0018\u00010\"8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0017\u0010\u008b\u0001\u001a\u0002008BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006©\u0001"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanRevampAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", FacilityTypeSelectorFragment.ITEMS_ARGS, "", "Lcom/disney/wdpro/myplanrevamp/model/PlanItem;", "schedulesAndWaitTimesWrapper", "Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "schedulesFilter", "Lcom/disney/wdpro/facilityui/util/SchedulesFilter;", "time", "Lcom/disney/wdpro/commons/Time;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "dragStarter", "Lkotlin/Function1;", "", "slidingLayout", "Lcom/disney/wdpro/support/views/SlidingUpPanelLayout;", "myPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "context", "Landroid/content/Context;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/facilityui/model/SchedulesAndWaitTimesWrapper;Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;Lcom/disney/wdpro/facilityui/util/SchedulesFilter;Lcom/disney/wdpro/commons/Time;Lcom/disney/wdpro/support/acp/ACPUtils;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/support/views/SlidingUpPanelLayout;Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;Landroid/content/Context;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "normalType", "", "footAddType", "checkedInType", "purchasedType", "vipTourType", "stayCationType", "dreamDayDPAType", "earlyEntryType", "dreamDayEPEPType", "mh1PAType", "mh2PAType", "mh3PAType", "noDateType", "editMode", "", "onlyPurchased", "waitTimesEvent", "Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;", "schedulesEvent", "Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", "tickets", "Lcom/google/common/collect/ArrayListMultimap;", "", "Lcom/disney/wdpro/facility/model/RelatedTickets;", "facets", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "coupons", "parkHoursEvent", "Lcom/disney/wdpro/facilityui/manager/ParkHoursManager$ParkHoursEvent;", "clickListener", "Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanRevampAdapter$OnClickLister;", "plan", "Lcom/disney/wdpro/myplanrevamp/model/Plan;", "planWindow", "getPlanWindow", "()Ljava/lang/Integer;", "setOnClickListener", "listener", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "payloads", "", "handleWishItemDataBinding", "Lcom/disney/wdpro/myplanrevamp/adapters/WishItemHolder;", "handleFootAddViewDataBinding", "Lcom/disney/wdpro/myplanrevamp/adapters/FootAddHolder;", "handleEmptyPlanListDataBinding", "Lcom/disney/wdpro/myplanrevamp/adapters/EmptyPlanListHolder;", "handlePremierItemDataBinding", "Lcom/disney/wdpro/myplanrevamp/adapters/PremierItemHolder;", "planItem", "isVipTourItem", "setImageSrc", "imageView", "Landroid/widget/ImageView;", "url", "handelCheckedInItemDataBinding", "checkedInHolder", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "handlePurchasedItemDataBinding", "Lcom/disney/wdpro/myplanrevamp/adapters/PurchasedItemHolder;", "getItemCount", "resetList", "removeItem", "itemList", "", "moveItem", "fromPosition", "toPosition", "moveItemDone", "setSlidingLayoutPanelState", "panelState", "Lcom/disney/wdpro/support/views/SlidingUpPanelLayout$PanelState;", "editList", "addList", "setWaitTimes", "setSchedules", "setTickets", "setFacets", "setCoupons", "setParkHours", "setPlan", "getDiningOperatingTimes", "facilityId", "getEntShowTimes", "isMeetingAndGreet", MapController.ITEM_LAYER_TAG, "isInteractiveGames", "isPreArrivalItemHasCloseReason", FinderAnalyticsConstants.MAIN_MAP_LIST_SCREEN_TYPE, "Lcom/disney/wdpro/facilityui/fragments/ParkHoursFragment$ClosedFacilityItem;", "findItem", "binding", "Lcom/disney/wdpro/myplanrevamp/databinding/CellMyplanWishItemBinding;", "closeCopy", "setStatusLayoutAndWaitTimeLayout", "statusCopy", "getItemViewType", "isNoPlanItemStatus", "()Z", "isDeleteButtonVisible", "handleItemOnClick", "itemLayout", "handleItemRemove", "deleteView", "handleSortLongClick", "sortView", "Landroidx/cardview/widget/CardView;", "handleParkHourLayout", "layout", "Landroid/widget/LinearLayout;", "openParkHourTv", "Landroid/widget/TextView;", "openParkTv", "showParkHourLayout", "hideParkHourLayout", "handleCheckInIcon", "checkInImageView", "initReminderTipView", "setMarginTop", "topMargin", "constraintLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "transformAndSortItem", "planData", "itemListAddIndex", "Companion", "OnClickLister", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanRevampAdapter extends RecyclerView.Adapter {
    public static final String PAYLOAD_CHECK_IN = "payload_check_in";
    private ACPUtils acpUtils;
    private final int checkedInType;
    private OnClickLister clickListener;
    private Context context;
    private ArrayListMultimap<String, String> coupons;
    private final Function1 dragStarter;
    private final int dreamDayDPAType;
    private final int dreamDayEPEPType;
    private final int earlyEntryType;
    private boolean editMode;
    private ArrayListMultimap<String, FacilityFacet> facets;
    private FacilityStatusRule facilityStatusRule;
    private FacilityUIManager facilityUIManager;
    private final int footAddType;
    private List<PlanItem> items;
    private final int mh1PAType;
    private final int mh2PAType;
    private final int mh3PAType;
    private MyPlanTrackingHelper myPlanTrackingHelper;
    private final int noDateType;
    private final int normalType;
    private boolean onlyPurchased;
    private ParkHoursManager.ParkHoursEvent parkHoursEvent;
    private Plan plan;
    private final int purchasedType;
    private SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper;
    private SchedulesEvent schedulesEvent;
    private SchedulesFilter schedulesFilter;
    private SlidingUpPanelLayout slidingLayout;
    private final int stayCationType;
    private ArrayListMultimap<String, RelatedTickets> tickets;
    private Time time;
    private final int vipTourType;
    private WaitTimesEvent waitTimesEvent;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\t\u001a\u00020\u0003H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0018\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\u000e\u001a\u00020\u0003H&¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/MyPlanRevampAdapter$OnClickLister;", "", "onItemClick", "", "planItem", "Lcom/disney/wdpro/myplanrevamp/model/PlanItem;", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "", "onItemRemove", "onDSPItemClick", "onAddButtonClick", "isEmptyPlanList", "", "onCheckInClick", "onTemplateButtonClick", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnClickLister {
        void onAddButtonClick(boolean isEmptyPlanList);

        void onCheckInClick(PlanItem planItem, int position);

        void onDSPItemClick();

        void onItemClick(PlanItem planItem, int position);

        void onItemRemove(int position);

        void onTemplateButtonClick();
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EntitlementType.values().length];
            try {
                iArr[EntitlementType.DPA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntitlementType.AAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MyPlanRevampAdapter(List<PlanItem> items, SchedulesAndWaitTimesWrapper schedulesAndWaitTimesWrapper, FacilityStatusRule facilityStatusRule, FacilityUIManager facilityUIManager, SchedulesFilter schedulesFilter, Time time, ACPUtils acpUtils, Function1 dragStarter, SlidingUpPanelLayout slidingLayout, MyPlanTrackingHelper myPlanTrackingHelper, Context context) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(schedulesAndWaitTimesWrapper, "schedulesAndWaitTimesWrapper");
        Intrinsics.checkNotNullParameter(facilityStatusRule, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        Intrinsics.checkNotNullParameter(schedulesFilter, "schedulesFilter");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(dragStarter, "dragStarter");
        Intrinsics.checkNotNullParameter(slidingLayout, "slidingLayout");
        Intrinsics.checkNotNullParameter(myPlanTrackingHelper, "myPlanTrackingHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        this.items = items;
        this.dragStarter = dragStarter;
        this.slidingLayout = slidingLayout;
        this.myPlanTrackingHelper = myPlanTrackingHelper;
        this.footAddType = 1;
        this.checkedInType = 2;
        this.purchasedType = 3;
        this.vipTourType = 4;
        this.stayCationType = 5;
        this.dreamDayDPAType = 6;
        this.earlyEntryType = 7;
        this.dreamDayEPEPType = 8;
        this.mh1PAType = 9;
        this.mh2PAType = 10;
        this.mh3PAType = 11;
        this.noDateType = 12;
        ArrayListMultimap<String, RelatedTickets> arrayListMultimapCreate = ArrayListMultimap.create();
        Intrinsics.checkNotNullExpressionValue(arrayListMultimapCreate, "create(...)");
        this.tickets = arrayListMultimapCreate;
        ArrayListMultimap<String, FacilityFacet> arrayListMultimapCreate2 = ArrayListMultimap.create();
        Intrinsics.checkNotNullExpressionValue(arrayListMultimapCreate2, "create(...)");
        this.facets = arrayListMultimapCreate2;
        ArrayListMultimap<String, String> arrayListMultimapCreate3 = ArrayListMultimap.create();
        Intrinsics.checkNotNullExpressionValue(arrayListMultimapCreate3, "create(...)");
        this.coupons = arrayListMultimapCreate3;
        this.schedulesAndWaitTimesWrapper = schedulesAndWaitTimesWrapper;
        this.facilityStatusRule = facilityStatusRule;
        this.facilityUIManager = facilityUIManager;
        this.schedulesFilter = schedulesFilter;
        this.time = time;
        this.acpUtils = acpUtils;
        this.context = context;
    }

    public static /* synthetic */ void addList$default(MyPlanRevampAdapter myPlanRevampAdapter, List list, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        myPlanRevampAdapter.addList((List<PlanItem>) list, z, z2);
    }

    private final String getDiningOperatingTimes(String facilityId, Context context) {
        SchedulesFilter schedulesFilter = this.schedulesFilter;
        Date nowTrimed = this.time.getNowTrimed();
        SchedulesEvent schedulesEvent = this.schedulesEvent;
        Intrinsics.checkNotNull(schedulesEvent);
        List<Schedule> listFilterByDayAndType = schedulesFilter.filterByDayAndType(nowTrimed, schedulesEvent.getSchedulesForFacility(facilityId), Schedule.ScheduleType.OPERATING, Schedule.ScheduleType.SPECIAL_TICKETING_EVENT);
        ArrayList arrayList = new ArrayList();
        for (Schedule schedule : listFilterByDayAndType) {
            arrayList.add(context.getString(R.string.finder_detail_wait_time_format, DateTimeUtil.formatDate24Hour(context, this.time, schedule.getStartDate()), DateTimeUtil.formatDate24Hour(context, this.time, schedule.getEndDate())));
        }
        String strJoinList = FinderAdapterUtils.joinList(arrayList, " ");
        Intrinsics.checkNotNullExpressionValue(strJoinList, "joinList(...)");
        return strJoinList;
    }

    private final String getEntShowTimes(String facilityId, Context context) {
        SchedulesFilter schedulesFilter = this.schedulesFilter;
        Date nowTrimed = this.time.getNowTrimed();
        SchedulesEvent schedulesEvent = this.schedulesEvent;
        Intrinsics.checkNotNull(schedulesEvent);
        List<Schedule> listFilterByDayAndType = schedulesFilter.filterByDayAndType(nowTrimed, schedulesEvent.getSchedulesForFacility(facilityId), Schedule.ScheduleType.OPERATING, Schedule.ScheduleType.PERFORMANCE_TIME, Schedule.ScheduleType.SPECIAL_TICKETING_EVENT);
        Intrinsics.checkNotNullExpressionValue(listFilterByDayAndType, "filterByDayAndType(...)");
        List<FinderDetailShowTimeItem> listBuildShowTimeList = FinderAdapterUtils.buildShowTimeList(context, this.time, listFilterByDayAndType, this.facilityUIManager.findFacetsByFacilityId(facilityId));
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNull(listBuildShowTimeList);
        Iterator<FinderDetailShowTimeItem> it = listBuildShowTimeList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().getIsNextShowTime()) {
                break;
            }
            i++;
        }
        Iterator<FinderDetailShowTimeItem> it2 = (i != -1 ? listBuildShowTimeList.subList(i, listBuildShowTimeList.size()) : CollectionsKt.emptyList()).iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().getTimeText());
        }
        String strJoinList = FinderAdapterUtils.joinList(arrayList, "  |  ");
        Intrinsics.checkNotNullExpressionValue(strJoinList, "joinList(...)");
        return strJoinList;
    }

    private final Integer getPlanWindow() {
        DateUtil dateUtil = DateUtil.INSTANCE;
        Plan plan = this.plan;
        String serverTime = plan != null ? plan.getServerTime() : null;
        if (serverTime == null) {
            serverTime = "";
        }
        Plan plan2 = this.plan;
        String planDate = plan2 != null ? plan2.getPlanDate() : null;
        return dateUtil.calculateDateInterval(serverTime, planDate != null ? planDate : "");
    }

    private final void handelCheckedInItemDataBinding(final WishItemHolder checkedInHolder, FinderItem finderItem, int index, int position) {
        LinearLayout root = checkedInHolder.getBinding().openParkLl.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        TextView openParkHourTv = checkedInHolder.getBinding().openParkLl.openParkHourTv;
        Intrinsics.checkNotNullExpressionValue(openParkHourTv, "openParkHourTv");
        TextView openParkTv = checkedInHolder.getBinding().openParkLl.openParkTv;
        Intrinsics.checkNotNullExpressionValue(openParkTv, "openParkTv");
        handleParkHourLayout(root, openParkHourTv, openParkTv, position);
        checkedInHolder.getBinding().indexTv.setText(String.valueOf(index));
        CellMyplanWishItemBinding binding = checkedInHolder.getBinding();
        binding.deleteIv.setVisibility(8);
        binding.sortIv.setVisibility(8);
        binding.statusTv.setVisibility(8);
        binding.waitTimeLl.setVisibility(8);
        binding.leftWaitTimeTv.setVisibility(8);
        binding.subtitleTv.setVisibility(8);
        binding.dpaTag.setVisibility(8);
        binding.couponTag.setVisibility(8);
        binding.dspLayout.setVisibility(8);
        checkedInHolder.getBinding().deleteIv.setVisibility(isDeleteButtonVisible(position) ? 0 : 8);
        checkedInHolder.getBinding().rightFrameLayout.setVisibility(0);
        checkedInHolder.getBinding().sortIv.setVisibility(this.editMode ? 0 : 8);
        checkedInHolder.getBinding().reminderTipView.reminderTipLayout.setVisibility(8);
        initReminderTipView(null, checkedInHolder.getBinding());
        checkedInHolder.getBinding().nameTv.setText(finderItem.getName());
        checkedInHolder.getBinding().checkinLayout.setVisibility(8);
        boolean z = SharedPreferenceUtility.getBoolean(checkedInHolder.getBinding().getRoot().getContext(), MyPlanConstants.WISH_ITEM_ANIMATION_SHOULD_PLAYING, false);
        checkedInHolder.getBinding().checkinSuccessLav.setVisibility(z ? 0 : 8);
        if (z) {
            checkedInHolder.getBinding().checkedInIv.setVisibility(8);
            if (TextUtils.isEmpty(this.acpUtils.getMyPlanListPage().getCheckInAnimation())) {
                LottieAnimationView lottieAnimationView = checkedInHolder.getBinding().checkinSuccessLav;
                LanguageChangeManager languageChangeManager = LanguageChangeManager.INSTANCE;
                Context context = checkedInHolder.getBinding().getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                lottieAnimationView.setAnimation(languageChangeManager.isSimpleChinese(context) ? "checked_zh.json" : "checked_en.json");
            } else {
                checkedInHolder.getBinding().checkinSuccessLav.setAnimationFromUrl(this.acpUtils.getMyPlanListPage().getCheckInAnimation());
            }
            checkedInHolder.getBinding().checkinSuccessLav.setRepeatCount(0);
            checkedInHolder.getBinding().checkinSuccessLav.addAnimatorListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter.handelCheckedInItemDataBinding.2
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    checkedInHolder.getBinding().checkinSuccessLav.setVisibility(8);
                    checkedInHolder.getBinding().checkedInIv.setVisibility(0);
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }
            });
            checkedInHolder.getBinding().checkinSuccessLav.setFailureListener(new LottieListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter$$ExternalSyntheticLambda7
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    ((Throwable) obj).printStackTrace();
                }
            });
            checkedInHolder.getBinding().checkinSuccessLav.playAnimation();
            SharedPreferenceUtility.putBoolean(checkedInHolder.getBinding().getRoot().getContext(), MyPlanConstants.WISH_ITEM_ANIMATION_SHOULD_PLAYING, false);
        } else {
            checkedInHolder.getBinding().checkedInIv.setVisibility(0);
            checkedInHolder.getBinding().checkinSuccessLav.cancelAnimation();
        }
        MyPlanFacilityAdapterUtils myPlanFacilityAdapterUtils = MyPlanFacilityAdapterUtils.INSTANCE;
        TextView defaultPreviewTv = checkedInHolder.getBinding().defaultPreviewTv;
        Intrinsics.checkNotNullExpressionValue(defaultPreviewTv, "defaultPreviewTv");
        CircleImageView imageIv = checkedInHolder.getBinding().imageIv;
        Intrinsics.checkNotNullExpressionValue(imageIv, "imageIv");
        myPlanFacilityAdapterUtils.loadFacilityHeaderImage(defaultPreviewTv, imageIv, finderItem);
        ImageView checkedInIv = checkedInHolder.getBinding().checkedInIv;
        Intrinsics.checkNotNullExpressionValue(checkedInIv, "checkedInIv");
        Context context2 = checkedInHolder.getBinding().getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        handleCheckInIcon(checkedInIv, context2);
        CardView itemCardView = checkedInHolder.getBinding().itemCardView;
        Intrinsics.checkNotNullExpressionValue(itemCardView, "itemCardView");
        handleItemOnClick(itemCardView, position);
        ImageView deleteIv = checkedInHolder.getBinding().deleteIv;
        Intrinsics.checkNotNullExpressionValue(deleteIv, "deleteIv");
        handleItemRemove(deleteIv, position);
        CardView sortIv = checkedInHolder.getBinding().sortIv;
        Intrinsics.checkNotNullExpressionValue(sortIv, "sortIv");
        handleSortLongClick(sortIv, checkedInHolder);
    }

    private final void handleCheckInIcon(final ImageView checkInImageView, Context context) {
        MyPlanListPage myPlanListPage = this.acpUtils.getMyPlanListPage();
        String checkedInIcon = myPlanListPage != null ? myPlanListPage.getCheckedInIcon() : null;
        if (TextUtils.isEmpty(checkedInIcon)) {
            checkInImageView.setImageResource(com.disney.wdpro.myplanrevamp.R.drawable.icon_myplan_check_in);
        } else {
            Glide.with(context).load(checkedInIcon).listener(new RequestListener<Drawable>() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter.handleCheckInIcon.1
                @Override // com.bumptech.glide.request.RequestListener
                public boolean onLoadFailed(GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                    checkInImageView.setImageResource(com.disney.wdpro.myplanrevamp.R.drawable.icon_myplan_check_in);
                    return true;
                }

                @Override // com.bumptech.glide.request.RequestListener
                public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                    return false;
                }
            }).into(checkInImageView);
        }
    }

    private final void handleEmptyPlanListDataBinding(EmptyPlanListHolder holder) {
        String string;
        String noFacilityTitle;
        MyPlanListPage myPlanListPage;
        NoFacilityView noFacilityView;
        String createCustomTemplate;
        MyPlanListPage myPlanListPage2;
        NoFacilityView noFacilityView2;
        String chooseTemplate;
        MyPlanListPage myPlanListPage3;
        NoFacilityView noFacilityView3;
        MyPlanListPage myPlanListPage4;
        NoFacilityView noFacilityView4;
        NoFacilityView noFacilityView5;
        NoFacilityView noFacilityView6;
        ViewGroup.LayoutParams layoutParams = holder.getBinding().emptyPlanCl.getLayoutParams();
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        int screenRealHeight = densityUtils.getScreenRealHeight(this.context) - ((int) (((double) densityUtils.getScreenRealHeight(this.context)) * 0.39d));
        int screenRealHeight2 = densityUtils.getScreenRealHeight(this.context) - ((int) (((double) densityUtils.getScreenRealHeight(this.context)) * 0.56d));
        if (this.slidingLayout.getPanelState() == SlidingUpPanelLayout.PanelState.COLLAPSED) {
            screenRealHeight = screenRealHeight2;
        }
        layoutParams.height = screenRealHeight;
        TextView textView = holder.getBinding().closeParkHourTv;
        ParkHoursUtils parkHoursUtils = ParkHoursUtils.INSTANCE;
        if (TextUtils.isEmpty(parkHoursUtils.getCloseParkHourTime(this.context))) {
            string = this.context.getString(com.disney.wdpro.myplanrevamp.R.string.default_park_hours_display);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = parkHoursUtils.getCloseParkHourTime(this.context);
        }
        textView.setText(string);
        MyPlanListPage myPlanListPage5 = this.acpUtils.getMyPlanListPage();
        if (!TextUtils.isEmpty(myPlanListPage5 != null ? myPlanListPage5.getClosePark() : null)) {
            TextView textView2 = holder.getBinding().closeParkTv;
            MyPlanListPage myPlanListPage6 = this.acpUtils.getMyPlanListPage();
            textView2.setText(myPlanListPage6 != null ? myPlanListPage6.getClosePark() : null);
        }
        MyPlanListPage myPlanListPage7 = this.acpUtils.getMyPlanListPage();
        String noFacilityImage = (myPlanListPage7 == null || (noFacilityView6 = myPlanListPage7.getNoFacilityView()) == null) ? null : noFacilityView6.getNoFacilityImage();
        if (noFacilityImage != null && noFacilityImage.length() != 0) {
            Glide.with(this.context).load(noFacilityImage).into(holder.getBinding().noItemIv);
        }
        MaterialTextView materialTextView = holder.getBinding().noItemHintTv;
        MyPlanListPage myPlanListPage8 = this.acpUtils.getMyPlanListPage();
        String str = "";
        if (myPlanListPage8 == null || (noFacilityView5 = myPlanListPage8.getNoFacilityView()) == null || (noFacilityTitle = noFacilityView5.getNoFacilityTitle()) == null) {
            noFacilityTitle = "";
        }
        materialTextView.setText(noFacilityTitle);
        MyPlanGengeralConfiguration myPlanGengeralConfiguration = this.acpUtils.getMyPlanGengeralConfiguration();
        final Boolean boolValueOf = myPlanGengeralConfiguration != null ? Boolean.valueOf(myPlanGengeralConfiguration.getNoFacilityPageManualChooseButtonIsPrimary()) : null;
        Button button = holder.getBinding().positiveBtn;
        Boolean bool = Boolean.FALSE;
        if (!Intrinsics.areEqual(boolValueOf, bool) ? (myPlanListPage = this.acpUtils.getMyPlanListPage()) == null || (noFacilityView = myPlanListPage.getNoFacilityView()) == null || (createCustomTemplate = noFacilityView.getCreateCustomTemplate()) == null : (myPlanListPage4 = this.acpUtils.getMyPlanListPage()) == null || (noFacilityView4 = myPlanListPage4.getNoFacilityView()) == null || (createCustomTemplate = noFacilityView4.getChooseTemplate()) == null) {
            createCustomTemplate = "";
        }
        button.setText(createCustomTemplate);
        holder.getBinding().positiveBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanRevampAdapter.handleEmptyPlanListDataBinding$lambda$6(boolValueOf, this, view);
            }
        });
        Button button2 = holder.getBinding().neutralBtn;
        if (!Intrinsics.areEqual(boolValueOf, bool) ? !((myPlanListPage2 = this.acpUtils.getMyPlanListPage()) == null || (noFacilityView2 = myPlanListPage2.getNoFacilityView()) == null || (chooseTemplate = noFacilityView2.getChooseTemplate()) == null) : !((myPlanListPage3 = this.acpUtils.getMyPlanListPage()) == null || (noFacilityView3 = myPlanListPage3.getNoFacilityView()) == null || (chooseTemplate = noFacilityView3.getCreateCustomTemplate()) == null)) {
            str = chooseTemplate;
        }
        button2.setText(str);
        holder.getBinding().neutralBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanRevampAdapter.handleEmptyPlanListDataBinding$lambda$7(boolValueOf, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void handleEmptyPlanListDataBinding$lambda$6(Boolean bool, MyPlanRevampAdapter myPlanRevampAdapter, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            OnClickLister onClickLister = myPlanRevampAdapter.clickListener;
            if (onClickLister != null) {
                onClickLister.onTemplateButtonClick();
            }
        } else {
            OnClickLister onClickLister2 = myPlanRevampAdapter.clickListener;
            if (onClickLister2 != null) {
                onClickLister2.onAddButtonClick(true);
            }
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void handleEmptyPlanListDataBinding$lambda$7(Boolean bool, MyPlanRevampAdapter myPlanRevampAdapter, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            OnClickLister onClickLister = myPlanRevampAdapter.clickListener;
            if (onClickLister != null) {
                onClickLister.onAddButtonClick(true);
            }
        } else {
            OnClickLister onClickLister2 = myPlanRevampAdapter.clickListener;
            if (onClickLister2 != null) {
                onClickLister2.onTemplateButtonClick();
            }
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void handleFootAddViewDataBinding(FootAddHolder holder) {
        String addIcon;
        String string;
        if (this.items.isEmpty()) {
            LinearLayout root = holder.getFootBinding().openParkLl.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            hideParkHourLayout(root);
        } else {
            List<PlanItem> list = this.items;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (!((PlanItem) it.next()).isEarlyEntry()) {
                            LinearLayout root2 = holder.getFootBinding().openParkLl.getRoot();
                            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                            hideParkHourLayout(root2);
                        }
                    }
                }
            }
            LinearLayout root3 = holder.getFootBinding().openParkLl.getRoot();
            Intrinsics.checkNotNullExpressionValue(root3, "getRoot(...)");
            TextView openParkHourTv = holder.getFootBinding().openParkLl.openParkHourTv;
            Intrinsics.checkNotNullExpressionValue(openParkHourTv, "openParkHourTv");
            TextView openParkTv = holder.getFootBinding().openParkLl.openParkTv;
            Intrinsics.checkNotNullExpressionValue(openParkTv, "openParkTv");
            showParkHourLayout(root3, openParkHourTv, openParkTv);
        }
        holder.getFootBinding().addBtnLl.setVisibility(this.editMode ? 8 : 0);
        MyPlanListPage myPlanListPage = this.acpUtils.getMyPlanListPage();
        if (!TextUtils.isEmpty(myPlanListPage != null ? myPlanListPage.getAdd() : null)) {
            MaterialTextView materialTextView = holder.getFootBinding().addTv;
            MyPlanListPage myPlanListPage2 = this.acpUtils.getMyPlanListPage();
            materialTextView.setText(myPlanListPage2 != null ? myPlanListPage2.getAdd() : null);
        }
        MyPlanListPage myPlanListPage3 = this.acpUtils.getMyPlanListPage();
        if (myPlanListPage3 == null || (addIcon = myPlanListPage3.getAddIcon()) == null) {
            addIcon = "";
        }
        if (TextUtils.isEmpty(addIcon)) {
            holder.getFootBinding().addIv.setBackgroundResource(com.disney.wdpro.myplanrevamp.R.drawable.icon_add);
        } else {
            Intrinsics.checkNotNull(Glide.with(this.context).load(addIcon).into(holder.getFootBinding().addIv));
        }
        holder.getFootBinding().addBtn.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanRevampAdapter.handleFootAddViewDataBinding$lambda$5(this.f$0, view);
            }
        });
        TextView textView = holder.getFootBinding().closeParkHourTv;
        ParkHoursUtils parkHoursUtils = ParkHoursUtils.INSTANCE;
        if (TextUtils.isEmpty(parkHoursUtils.getCloseParkHourTime(this.context))) {
            string = this.context.getString(com.disney.wdpro.myplanrevamp.R.string.default_park_hours_display);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            string = parkHoursUtils.getCloseParkHourTime(this.context);
        }
        textView.setText(string);
        MyPlanListPage myPlanListPage4 = this.acpUtils.getMyPlanListPage();
        if (TextUtils.isEmpty(myPlanListPage4 != null ? myPlanListPage4.getClosePark() : null)) {
            return;
        }
        TextView textView2 = holder.getFootBinding().closeParkTv;
        MyPlanListPage myPlanListPage5 = this.acpUtils.getMyPlanListPage();
        textView2.setText(myPlanListPage5 != null ? myPlanListPage5.getClosePark() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void handleFootAddViewDataBinding$lambda$5(MyPlanRevampAdapter myPlanRevampAdapter, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnClickLister onClickLister = myPlanRevampAdapter.clickListener;
        if (onClickLister != null) {
            onClickLister.onAddButtonClick(false);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void handleItemOnClick(ViewGroup itemLayout, final int position) {
        itemLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanRevampAdapter.handleItemOnClick$lambda$15(this.f$0, position, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void handleItemOnClick$lambda$15(MyPlanRevampAdapter myPlanRevampAdapter, int i, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        OnClickLister onClickLister = myPlanRevampAdapter.clickListener;
        if (onClickLister != null) {
            onClickLister.onItemClick(myPlanRevampAdapter.items.get(i), i);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void handleItemRemove(ImageView deleteView, final int position) {
        ViewExtensionKt.setDebouncedOnClickListener$default(deleteView, 0L, new Function0() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return MyPlanRevampAdapter.handleItemRemove$lambda$16(this.f$0, position);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleItemRemove$lambda$16(MyPlanRevampAdapter myPlanRevampAdapter, int i) {
        OnClickLister onClickLister = myPlanRevampAdapter.clickListener;
        if (onClickLister != null) {
            onClickLister.onItemRemove(i);
        }
        return Unit.INSTANCE;
    }

    private final void handleParkHourLayout(LinearLayout layout, TextView openParkHourTv, TextView openParkTv, int position) {
        int iFindFirstNonEarlyEntryIndex = MyPlanListUtil.INSTANCE.findFirstNonEarlyEntryIndex(this.items);
        if (iFindFirstNonEarlyEntryIndex <= 0 || position != iFindFirstNonEarlyEntryIndex) {
            hideParkHourLayout(layout);
        } else {
            showParkHourLayout(layout, openParkHourTv, openParkTv);
        }
    }

    private final void handlePremierItemDataBinding(PremierItemHolder holder, PlanItem planItem, int position, boolean isVipTourItem) {
        LinearLayout root = holder.getBinding().openParkLl.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        TextView openParkHourTv = holder.getBinding().openParkLl.openParkHourTv;
        Intrinsics.checkNotNullExpressionValue(openParkHourTv, "openParkHourTv");
        TextView openParkTv = holder.getBinding().openParkLl.openParkTv;
        Intrinsics.checkNotNullExpressionValue(openParkTv, "openParkTv");
        handleParkHourLayout(root, openParkHourTv, openParkTv, position);
        holder.getBinding().indexTv.setVisibility(4);
        EarlyEntryItem earlyEntryItem = planItem.getEarlyEntryItem();
        DisplayInfo displayInfo = earlyEntryItem != null ? earlyEntryItem.getDisplayInfo() : null;
        if (displayInfo == null) {
            PremierItem premierItem = planItem.getPremierItem();
            displayInfo = premierItem != null ? premierItem.getDisplayInfo() : null;
        }
        if (displayInfo != null) {
            MaterialTextView materialTextView = holder.getBinding().titleTv;
            String cardTitle = displayInfo.getCardTitle();
            if (cardTitle == null) {
                cardTitle = "";
            }
            materialTextView.setText(cardTitle);
            MaterialTextView materialTextView2 = holder.getBinding().descriptionTv;
            String description = displayInfo.getDescription();
            if (description == null) {
                description = "";
            }
            materialTextView2.setText(description);
            MaterialTextView materialTextView3 = holder.getBinding().entitlementCountTv;
            String entitlementQuantityText = displayInfo.getEntitlementQuantityText();
            materialTextView3.setText(entitlementQuantityText != null ? entitlementQuantityText : "");
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            viewUtils.setTextViewColor(holder.getBinding().titleTv, displayInfo.getCardHeaderFontColor());
            viewUtils.setTextViewColor(holder.getBinding().entitlementCountTv, displayInfo.getCardHeaderFontColor());
            viewUtils.setTextViewColor(holder.getBinding().descriptionTv, displayInfo.getDescriptionFontColor());
            holder.getBinding().cardBgIv.setType(1).setCornerRadius(12).setBorderWidth(1.0f).setBorderColor(this.context.getColor(com.disney.wdpro.support.R.color.transparent));
            setImageSrc(holder.getBinding().cardBgIv, displayInfo.getBackgroundImage());
            setImageSrc(holder.getBinding().entitlementTagIv, displayInfo.getAvailableGuestIcon());
            setImageSrc(holder.getBinding().productIconIv, displayInfo.getProductIcon());
            holder.getBinding().strokeBgView.setBackgroundResource(isVipTourItem ? com.disney.wdpro.myplanrevamp.R.drawable.viptour_item_solid_bg : com.disney.wdpro.support.R.color.white);
        }
        CardView cardView = holder.getBinding().cardView;
        Intrinsics.checkNotNullExpressionValue(cardView, "cardView");
        handleItemOnClick(cardView, position);
    }

    private final void handlePurchasedItemDataBinding(final PurchasedItemHolder holder, PlanItem planItem, int index, int position) {
        int i;
        String subtitle;
        String description;
        String qrCodeIcon;
        String backgroundColor;
        QRCodeArea qrCodeArea;
        QRCodeArea qrCodeArea2;
        Integer entitlementQuantity;
        QRCodeArea qrCodeArea3;
        String membersIcon;
        QRCodeArea qrCodeArea4;
        String description2;
        String subtitle2;
        LinearLayout root = holder.getBinding().openParkLl.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        TextView openParkHourTv = holder.getBinding().openParkLl.openParkHourTv;
        Intrinsics.checkNotNullExpressionValue(openParkHourTv, "openParkHourTv");
        TextView openParkTv = holder.getBinding().openParkLl.openParkTv;
        Intrinsics.checkNotNullExpressionValue(openParkTv, "openParkTv");
        handleParkHourLayout(root, openParkHourTv, openParkTv, position);
        if (planItem.isEarlyEntry() || planItem.getItemNoIndex()) {
            holder.getBinding().indexTv.setVisibility(8);
        } else {
            holder.getBinding().indexTv.setVisibility(0);
            holder.getBinding().indexTv.setText(String.valueOf(index));
        }
        DisplayInfo displayInfo = planItem.getDisplayInfo();
        if (displayInfo != null) {
            ViewUtils viewUtils = ViewUtils.INSTANCE;
            String availableTimeCardHeaderText = displayInfo.getAvailableTimeCardHeaderText();
            Intrinsics.checkNotNull(availableTimeCardHeaderText);
            Pair pairSplitTimeRange = viewUtils.splitTimeRange(availableTimeCardHeaderText);
            String str = (String) pairSplitTimeRange.component1();
            String str2 = (String) pairSplitTimeRange.component2();
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                holder.getBinding().availableTimeTv.setText(displayInfo.getAvailableTimeCardHeaderText());
                holder.getBinding().availableTipTv.setVisibility(8);
            } else {
                holder.getBinding().availableTimeTv.setText(str);
                holder.getBinding().availableTipTv.setText(str2);
                holder.getBinding().availableTipTv.setVisibility(0);
            }
            holder.getBinding().cardTitleTv.setText("\u3000" + displayInfo.getCardHeaderTitle());
            String cardHeaderFontColor = displayInfo.getCardHeaderFontColor();
            if (!TextUtils.isEmpty(cardHeaderFontColor)) {
                viewUtils.setTextViewColor(holder.getBinding().availableTimeTv, cardHeaderFontColor);
                viewUtils.setTextViewColor(holder.getBinding().availableTipTv, cardHeaderFontColor);
                viewUtils.setTextViewColor(holder.getBinding().cardTitleTv, cardHeaderFontColor);
            }
        }
        DisplayInfo displayInfo2 = planItem.getDisplayInfo();
        String textColor = null;
        String backgroundImage = displayInfo2 != null ? displayInfo2.getBackgroundImage() : null;
        if (TextUtils.isEmpty(backgroundImage)) {
            EntitlementType entitlementType = planItem.getEntitlementType();
            int i2 = entitlementType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[entitlementType.ordinal()];
            if (i2 != 1) {
                i = i2 != 2 ? com.disney.wdpro.myplanrevamp.R.drawable.bg_other : com.disney.wdpro.myplanrevamp.R.drawable.bg_aap;
            } else {
                i = com.disney.wdpro.myplanrevamp.R.drawable.bg_dpa;
            }
            holder.getBinding().clBgView.setBackgroundResource(i);
        } else {
            Intrinsics.checkNotNull(Glide.with(this.context).load(backgroundImage).into(new CustomTarget<Drawable>() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter.handlePurchasedItemDataBinding.2
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(Drawable placeholder) {
                }

                public void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    holder.getBinding().clBgView.setBackground(resource);
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
                }
            }));
        }
        FinderItem finderItem = planItem.getFinderItem();
        if (finderItem != null) {
            MyPlanFacilityAdapterUtils myPlanFacilityAdapterUtils = MyPlanFacilityAdapterUtils.INSTANCE;
            TextView defaultPreviewTv = holder.getBinding().defaultPreviewTv;
            Intrinsics.checkNotNullExpressionValue(defaultPreviewTv, "defaultPreviewTv");
            CircleImageView imageIv = holder.getBinding().imageIv;
            Intrinsics.checkNotNullExpressionValue(imageIv, "imageIv");
            myPlanFacilityAdapterUtils.loadFacilityHeaderImage(defaultPreviewTv, imageIv, finderItem);
            holder.getBinding().nameTv.setText(finderItem.getName());
        }
        MaterialTextView materialTextView = holder.getBinding().subtitleTv;
        DisplayInfo displayInfo3 = planItem.getDisplayInfo();
        String str3 = "";
        if (displayInfo3 == null || (subtitle = displayInfo3.getSubtitle()) == null) {
            subtitle = "";
        }
        materialTextView.setText(subtitle);
        MaterialTextView materialTextView2 = holder.getBinding().descriptionTv;
        DisplayInfo displayInfo4 = planItem.getDisplayInfo();
        if (displayInfo4 == null || (description = displayInfo4.getDescription()) == null) {
            description = "";
        }
        materialTextView2.setText(description);
        Boolean checkIn = planItem.getCheckIn();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(checkIn, bool)) {
            holder.getBinding().checkedInIv.setVisibility(0);
            holder.getBinding().rightAreaLayout.setVisibility(8);
            holder.getBinding().subtitleTv.setVisibility(8);
            holder.getBinding().descriptionTv.setVisibility(8);
            ImageView checkedInIv = holder.getBinding().checkedInIv;
            Intrinsics.checkNotNullExpressionValue(checkedInIv, "checkedInIv");
            Context context = holder.getBinding().getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            handleCheckInIcon(checkedInIv, context);
        } else {
            holder.getBinding().checkedInIv.setVisibility(8);
            MaterialTextView materialTextView3 = holder.getBinding().subtitleTv;
            DisplayInfo displayInfo5 = planItem.getDisplayInfo();
            materialTextView3.setVisibility((displayInfo5 == null || (subtitle2 = displayInfo5.getSubtitle()) == null || subtitle2.length() <= 0) ? 8 : 0);
            MaterialTextView materialTextView4 = holder.getBinding().descriptionTv;
            DisplayInfo displayInfo6 = planItem.getDisplayInfo();
            materialTextView4.setVisibility((displayInfo6 == null || (description2 = displayInfo6.getDescription()) == null || description2.length() <= 0) ? 8 : 0);
            if (!Intrinsics.areEqual(planItem.getRightAreaVisible(), bool) || this.editMode) {
                holder.getBinding().rightAreaLayout.setVisibility(8);
            } else {
                holder.getBinding().rightAreaLayout.setVisibility(0);
                MyPlanListPage myPlanListPage = this.acpUtils.getMyPlanListPage();
                if (myPlanListPage == null || (qrCodeArea4 = myPlanListPage.getQrCodeArea()) == null || (qrCodeIcon = qrCodeArea4.getQrCodeIcon()) == null) {
                    qrCodeIcon = "";
                }
                if (!TextUtils.isEmpty(qrCodeIcon)) {
                    Glide.with(holder.getBinding().getRoot().getContext()).load(qrCodeIcon).into(holder.getBinding().qrcodeIcon);
                }
                holder.getBinding().qrcodeIcon.setVisibility(Intrinsics.areEqual(bool, planItem.getQRCodeIconVisible()) ? 0 : 8);
                MyPlanListPage myPlanListPage2 = this.acpUtils.getMyPlanListPage();
                if (myPlanListPage2 != null && (qrCodeArea3 = myPlanListPage2.getQrCodeArea()) != null && (membersIcon = qrCodeArea3.getMembersIcon()) != null) {
                    str3 = membersIcon;
                }
                if (!TextUtils.isEmpty(str3)) {
                    Glide.with(holder.getBinding().getRoot().getContext()).load(str3).into(holder.getBinding().membersIcon);
                }
                MaterialTextView materialTextView5 = holder.getBinding().countTv;
                DisplayInfo displayInfo7 = planItem.getDisplayInfo();
                materialTextView5.setText((displayInfo7 == null || (entitlementQuantity = displayInfo7.getEntitlementQuantity()) == null) ? null : entitlementQuantity.toString());
                ViewUtils viewUtils2 = ViewUtils.INSTANCE;
                MaterialTextView materialTextView6 = holder.getBinding().countTv;
                MyPlanListPage myPlanListPage3 = this.acpUtils.getMyPlanListPage();
                if (myPlanListPage3 != null && (qrCodeArea2 = myPlanListPage3.getQrCodeArea()) != null) {
                    textColor = qrCodeArea2.getTextColor();
                }
                viewUtils2.setTextViewColor(materialTextView6, textColor);
                Context context2 = this.context;
                MyPlanListPage myPlanListPage4 = this.acpUtils.getMyPlanListPage();
                if (myPlanListPage4 == null || (qrCodeArea = myPlanListPage4.getQrCodeArea()) == null || (backgroundColor = qrCodeArea.getBackgroundColor()) == null) {
                    backgroundColor = "#E5EFFD";
                }
                holder.getBinding().rightAreaLayout.setBackground(ViewUtils.createRoundRectDrawable$default(viewUtils2, context2, 0, backgroundColor, 2, null));
            }
        }
        holder.getBinding().sortIv.setVisibility(this.editMode ? 0 : 8);
        CardView sortIv = holder.getBinding().sortIv;
        Intrinsics.checkNotNullExpressionValue(sortIv, "sortIv");
        handleSortLongClick(sortIv, holder);
        CardView itemCardView = holder.getBinding().itemCardView;
        Intrinsics.checkNotNullExpressionValue(itemCardView, "itemCardView");
        handleItemOnClick(itemCardView, position);
    }

    private final void handleSortLongClick(CardView sortView, final RecyclerView.ViewHolder holder) {
        sortView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return MyPlanRevampAdapter.handleSortLongClick$lambda$17(this.f$0, holder, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean handleSortLongClick$lambda$17(MyPlanRevampAdapter myPlanRevampAdapter, RecyclerView.ViewHolder viewHolder, View view) {
        myPlanRevampAdapter.dragStarter.invoke(viewHolder);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x046b  */
    /* JADX WARN: Code duplicated, block: B:146:0x046f  */
    /* JADX WARN: Code duplicated, block: B:147:0x0478  */
    /* JADX WARN: Code duplicated, block: B:150:0x047f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0497  */
    /* JADX WARN: Code duplicated, block: B:268:0x073c  */
    /* JADX WARN: Code duplicated, block: B:297:? A[RETURN, SYNTHETIC] */
    private final void handleWishItemDataBinding(WishItemHolder holder, final int position) {
        SchedulesEvent schedulesEvent;
        Schedule.ScheduleType facilityScheduleType;
        WaitTimesEvent waitTimesEvent;
        SchedulesEvent schedulesEvent2;
        int i;
        String promptMessageForDSP;
        CommonConfiguration commonConfiguration;
        CommonConfiguration commonConfiguration2;
        CommonConfiguration commonConfiguration3;
        CommonConfiguration commonConfiguration4;
        List<ParkHoursFragment.ClosedFacilityItem> scheduleCloseEvents;
        List<ParkHoursFragment.ClosedFacilityItem> seasonCloseEvents;
        List<ParkHoursFragment.ClosedFacilityItem> eventCloseEvents;
        List<ParkHoursFragment.ClosedFacilityItem> castCloseEvents;
        List<ParkHoursFragment.ClosedFacilityItem> privateEvents;
        List<ParkHoursFragment.ClosedFacilityItem> otherCloseEvents;
        List<ParkHoursFragment.ClosedFacilityItem> weatherEvents;
        FinderItem finderItem = this.items.get(position).getFinderItem();
        Intrinsics.checkNotNull(finderItem);
        if (Intrinsics.areEqual(this.items.get(position).getCheckIn(), Boolean.TRUE)) {
            handelCheckedInItemDataBinding(holder, finderItem, this.items.get(position).getIndex(), position);
            return;
        }
        LinearLayout root = holder.getBinding().openParkLl.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        TextView openParkHourTv = holder.getBinding().openParkLl.openParkHourTv;
        Intrinsics.checkNotNullExpressionValue(openParkHourTv, "openParkHourTv");
        TextView openParkTv = holder.getBinding().openParkLl.openParkTv;
        Intrinsics.checkNotNullExpressionValue(openParkTv, "openParkTv");
        handleParkHourLayout(root, openParkHourTv, openParkTv, position);
        holder.getBinding().indexTv.setText(String.valueOf(this.items.get(position).getIndex()));
        CardView itemCardView = holder.getBinding().itemCardView;
        Intrinsics.checkNotNullExpressionValue(itemCardView, "itemCardView");
        handleItemOnClick(itemCardView, position);
        ImageView deleteIv = holder.getBinding().deleteIv;
        Intrinsics.checkNotNullExpressionValue(deleteIv, "deleteIv");
        handleItemRemove(deleteIv, position);
        CardView sortIv = holder.getBinding().sortIv;
        Intrinsics.checkNotNullExpressionValue(sortIv, "sortIv");
        handleSortLongClick(sortIv, holder);
        LanguageChangeManager languageChangeManager = LanguageChangeManager.INSTANCE;
        Context context = holder.getBinding().getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int i2 = languageChangeManager.isSimpleChinese(context) ? com.disney.wdpro.myplanrevamp.R.drawable.icon_checkin_zh : com.disney.wdpro.myplanrevamp.R.drawable.icon_checkin_en;
        if (this.editMode) {
            holder.getBinding().checkinLayout.setVisibility(8);
        } else {
            holder.getBinding().checkinLayout.setVisibility(0);
            Glide.with(holder.getBinding().getRoot().getContext()).load(this.acpUtils.getMyPlanListPage().getCheckInButtonIcon()).error(i2).placeholder(i2).into(holder.getBinding().checkinIconIv);
            LinearLayout checkinLayout = holder.getBinding().checkinLayout;
            Intrinsics.checkNotNullExpressionValue(checkinLayout, "checkinLayout");
            ViewExtensionKt.setDebouncedOnClickListener(checkinLayout, 3000L, new Function0() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: invoke */
                public final Object mo3339invoke() {
                    return MyPlanRevampAdapter.handleWishItemDataBinding$lambda$1(this.f$0, position);
                }
            });
        }
        holder.getBinding().nameTv.setText(finderItem.getName());
        MyPlanFacilityAdapterUtils myPlanFacilityAdapterUtils = MyPlanFacilityAdapterUtils.INSTANCE;
        TextView defaultPreviewTv = holder.getBinding().defaultPreviewTv;
        Intrinsics.checkNotNullExpressionValue(defaultPreviewTv, "defaultPreviewTv");
        CircleImageView imageIv = holder.getBinding().imageIv;
        Intrinsics.checkNotNullExpressionValue(imageIv, "imageIv");
        myPlanFacilityAdapterUtils.loadFacilityHeaderImage(defaultPreviewTv, imageIv, finderItem);
        CellMyplanWishItemBinding binding = holder.getBinding();
        binding.deleteIv.setVisibility(8);
        binding.sortIv.setVisibility(8);
        binding.statusTv.setVisibility(8);
        binding.waitTimeLl.setVisibility(8);
        binding.leftWaitTimeTv.setVisibility(8);
        binding.subtitleTv.setVisibility(8);
        binding.dpaTag.setVisibility(8);
        binding.couponTag.setVisibility(8);
        binding.dspLayout.setVisibility(8);
        binding.checkedInIv.setVisibility(8);
        holder.getBinding().deleteIv.setVisibility(isDeleteButtonVisible(position) ? 0 : 8);
        holder.getBinding().sortIv.setVisibility(this.editMode ? 0 : 8);
        holder.getBinding().rightFrameLayout.setVisibility(this.editMode ? 0 : 8);
        initReminderTipView(finderItem.getId(), holder.getBinding());
        Plan plan = this.plan;
        String strReplace$default = null;
        if (plan == null) {
            schedulesEvent = this.schedulesEvent;
            if (schedulesEvent != null) {
                facilityScheduleType = schedulesEvent.getFacilityScheduleType(finderItem.getId());
            } else {
                facilityScheduleType = null;
            }
            if (PropertyUtil.isScheduleClose(facilityScheduleType) || (this.schedulesAndWaitTimesWrapper.getWaitTimesEvent() != null && !this.facilityStatusRule.waitTimeDisplayable(finderItem, this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), this.schedulesEvent))) {
                if (setStatusLayoutAndWaitTimeLayout(holder.getBinding(), this.facilityStatusRule.getDetailStatus(finderItem, this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), this.schedulesEvent).toString())) {
                    return;
                }
            }
        } else {
            Boolean onDay = plan != null ? plan.getOnDay() : null;
            Intrinsics.checkNotNull(onDay);
            if (onDay.booleanValue()) {
                schedulesEvent = this.schedulesEvent;
                if (schedulesEvent != null) {
                    facilityScheduleType = schedulesEvent.getFacilityScheduleType(finderItem.getId());
                } else {
                    facilityScheduleType = null;
                }
                if (PropertyUtil.isScheduleClose(facilityScheduleType)) {
                    if (setStatusLayoutAndWaitTimeLayout(holder.getBinding(), this.facilityStatusRule.getDetailStatus(finderItem, this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), this.schedulesEvent).toString())) {
                        return;
                    }
                } else if (setStatusLayoutAndWaitTimeLayout(holder.getBinding(), this.facilityStatusRule.getDetailStatus(finderItem, this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), this.schedulesEvent).toString())) {
                    return;
                }
            } else {
                Plan plan2 = this.plan;
                if (TextUtils.isEmpty(plan2 != null ? plan2.getPlanDate() : null)) {
                    schedulesEvent = this.schedulesEvent;
                    if (schedulesEvent != null) {
                        facilityScheduleType = schedulesEvent.getFacilityScheduleType(finderItem.getId());
                    } else {
                        facilityScheduleType = null;
                    }
                    if (PropertyUtil.isScheduleClose(facilityScheduleType)) {
                        if (setStatusLayoutAndWaitTimeLayout(holder.getBinding(), this.facilityStatusRule.getDetailStatus(finderItem, this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), this.schedulesEvent).toString())) {
                            return;
                        }
                    } else if (setStatusLayoutAndWaitTimeLayout(holder.getBinding(), this.facilityStatusRule.getDetailStatus(finderItem, this.schedulesAndWaitTimesWrapper.getWaitTimesEvent(), this.schedulesEvent).toString())) {
                        return;
                    }
                } else {
                    ParkHoursManager.ParkHoursEvent parkHoursEvent = this.parkHoursEvent;
                    if (parkHoursEvent == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(parkHoursEvent);
                    List<ParkHoursFragment.ClosedFacilityItem> refurbs = parkHoursEvent.getRefurbs();
                    if (refurbs != null && (!refurbs.isEmpty())) {
                        CloseCopyUtils closeCopyUtils = CloseCopyUtils.INSTANCE;
                        Context context2 = holder.getBinding().getRoot().getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String preArrivalCloseCopy = closeCopyUtils.getPreArrivalCloseCopy(context2, StatusType.REFURBISHMENT_EVENT, this.acpUtils);
                        ParkHoursManager.ParkHoursEvent parkHoursEvent2 = this.parkHoursEvent;
                        List<ParkHoursFragment.ClosedFacilityItem> refurbs2 = parkHoursEvent2 != null ? parkHoursEvent2.getRefurbs() : null;
                        Intrinsics.checkNotNull(refurbs2);
                        if (isPreArrivalItemHasCloseReason(refurbs2, finderItem, holder.getBinding(), preArrivalCloseCopy)) {
                            return;
                        }
                    }
                    ParkHoursManager.ParkHoursEvent parkHoursEvent3 = this.parkHoursEvent;
                    if (parkHoursEvent3 != null && (weatherEvents = parkHoursEvent3.getWeatherEvents()) != null && (!weatherEvents.isEmpty())) {
                        CloseCopyUtils closeCopyUtils2 = CloseCopyUtils.INSTANCE;
                        Context context3 = holder.getBinding().getRoot().getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        String preArrivalCloseCopy2 = closeCopyUtils2.getPreArrivalCloseCopy(context3, StatusType.WEATHER_EVENT, this.acpUtils);
                        ParkHoursManager.ParkHoursEvent parkHoursEvent4 = this.parkHoursEvent;
                        List<ParkHoursFragment.ClosedFacilityItem> weatherEvents2 = parkHoursEvent4 != null ? parkHoursEvent4.getWeatherEvents() : null;
                        Intrinsics.checkNotNull(weatherEvents2);
                        if (isPreArrivalItemHasCloseReason(weatherEvents2, finderItem, holder.getBinding(), preArrivalCloseCopy2)) {
                            return;
                        }
                    }
                    ParkHoursManager.ParkHoursEvent parkHoursEvent5 = this.parkHoursEvent;
                    if (parkHoursEvent5 != null && (otherCloseEvents = parkHoursEvent5.getOtherCloseEvents()) != null && (!otherCloseEvents.isEmpty())) {
                        CloseCopyUtils closeCopyUtils3 = CloseCopyUtils.INSTANCE;
                        Context context4 = holder.getBinding().getRoot().getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        String preArrivalCloseCopy3 = closeCopyUtils3.getPreArrivalCloseCopy(context4, StatusType.OTHER_EVENT, this.acpUtils);
                        ParkHoursManager.ParkHoursEvent parkHoursEvent6 = this.parkHoursEvent;
                        List<ParkHoursFragment.ClosedFacilityItem> otherCloseEvents2 = parkHoursEvent6 != null ? parkHoursEvent6.getOtherCloseEvents() : null;
                        Intrinsics.checkNotNull(otherCloseEvents2);
                        if (isPreArrivalItemHasCloseReason(otherCloseEvents2, finderItem, holder.getBinding(), preArrivalCloseCopy3)) {
                            return;
                        }
                    }
                    ParkHoursManager.ParkHoursEvent parkHoursEvent7 = this.parkHoursEvent;
                    if (parkHoursEvent7 != null && (privateEvents = parkHoursEvent7.getPrivateEvents()) != null && (!privateEvents.isEmpty())) {
                        CloseCopyUtils closeCopyUtils4 = CloseCopyUtils.INSTANCE;
                        Context context5 = holder.getBinding().getRoot().getContext();
                        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                        String preArrivalCloseCopy4 = closeCopyUtils4.getPreArrivalCloseCopy(context5, StatusType.PRIVATE_EVENT, this.acpUtils);
                        ParkHoursManager.ParkHoursEvent parkHoursEvent8 = this.parkHoursEvent;
                        List<ParkHoursFragment.ClosedFacilityItem> privateEvents2 = parkHoursEvent8 != null ? parkHoursEvent8.getPrivateEvents() : null;
                        Intrinsics.checkNotNull(privateEvents2);
                        if (isPreArrivalItemHasCloseReason(privateEvents2, finderItem, holder.getBinding(), preArrivalCloseCopy4)) {
                            return;
                        }
                    }
                    ParkHoursManager.ParkHoursEvent parkHoursEvent9 = this.parkHoursEvent;
                    if (parkHoursEvent9 != null && (castCloseEvents = parkHoursEvent9.getCastCloseEvents()) != null && (!castCloseEvents.isEmpty())) {
                        CloseCopyUtils closeCopyUtils5 = CloseCopyUtils.INSTANCE;
                        Context context6 = holder.getBinding().getRoot().getContext();
                        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                        String preArrivalCloseCopy5 = closeCopyUtils5.getPreArrivalCloseCopy(context6, StatusType.CAST_EVENT, this.acpUtils);
                        ParkHoursManager.ParkHoursEvent parkHoursEvent10 = this.parkHoursEvent;
                        List<ParkHoursFragment.ClosedFacilityItem> castCloseEvents2 = parkHoursEvent10 != null ? parkHoursEvent10.getCastCloseEvents() : null;
                        Intrinsics.checkNotNull(castCloseEvents2);
                        if (isPreArrivalItemHasCloseReason(castCloseEvents2, finderItem, holder.getBinding(), preArrivalCloseCopy5)) {
                            return;
                        }
                    }
                    ParkHoursManager.ParkHoursEvent parkHoursEvent11 = this.parkHoursEvent;
                    if (parkHoursEvent11 != null && (eventCloseEvents = parkHoursEvent11.getEventCloseEvents()) != null && (!eventCloseEvents.isEmpty())) {
                        CloseCopyUtils closeCopyUtils6 = CloseCopyUtils.INSTANCE;
                        Context context7 = holder.getBinding().getRoot().getContext();
                        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                        String preArrivalCloseCopy6 = closeCopyUtils6.getPreArrivalCloseCopy(context7, StatusType.EVENT_EVENT, this.acpUtils);
                        ParkHoursManager.ParkHoursEvent parkHoursEvent12 = this.parkHoursEvent;
                        List<ParkHoursFragment.ClosedFacilityItem> eventCloseEvents2 = parkHoursEvent12 != null ? parkHoursEvent12.getEventCloseEvents() : null;
                        Intrinsics.checkNotNull(eventCloseEvents2);
                        if (isPreArrivalItemHasCloseReason(eventCloseEvents2, finderItem, holder.getBinding(), preArrivalCloseCopy6)) {
                            return;
                        }
                    }
                    ParkHoursManager.ParkHoursEvent parkHoursEvent13 = this.parkHoursEvent;
                    if (parkHoursEvent13 != null && (seasonCloseEvents = parkHoursEvent13.getSeasonCloseEvents()) != null && (!seasonCloseEvents.isEmpty())) {
                        CloseCopyUtils closeCopyUtils7 = CloseCopyUtils.INSTANCE;
                        Context context8 = holder.getBinding().getRoot().getContext();
                        Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                        String preArrivalCloseCopy7 = closeCopyUtils7.getPreArrivalCloseCopy(context8, StatusType.SEASON_EVENT, this.acpUtils);
                        ParkHoursManager.ParkHoursEvent parkHoursEvent14 = this.parkHoursEvent;
                        List<ParkHoursFragment.ClosedFacilityItem> seasonCloseEvents2 = parkHoursEvent14 != null ? parkHoursEvent14.getSeasonCloseEvents() : null;
                        Intrinsics.checkNotNull(seasonCloseEvents2);
                        if (isPreArrivalItemHasCloseReason(seasonCloseEvents2, finderItem, holder.getBinding(), preArrivalCloseCopy7)) {
                            return;
                        }
                    }
                    ParkHoursManager.ParkHoursEvent parkHoursEvent15 = this.parkHoursEvent;
                    if (parkHoursEvent15 != null && (scheduleCloseEvents = parkHoursEvent15.getScheduleCloseEvents()) != null && (!scheduleCloseEvents.isEmpty())) {
                        CloseCopyUtils closeCopyUtils8 = CloseCopyUtils.INSTANCE;
                        Context context9 = holder.getBinding().getRoot().getContext();
                        Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                        String preArrivalCloseCopy8 = closeCopyUtils8.getPreArrivalCloseCopy(context9, StatusType.SCHEDULE_EVENT, this.acpUtils);
                        ParkHoursManager.ParkHoursEvent parkHoursEvent16 = this.parkHoursEvent;
                        List<ParkHoursFragment.ClosedFacilityItem> scheduleCloseEvents2 = parkHoursEvent16 != null ? parkHoursEvent16.getScheduleCloseEvents() : null;
                        Intrinsics.checkNotNull(scheduleCloseEvents2);
                        if (isPreArrivalItemHasCloseReason(scheduleCloseEvents2, finderItem, holder.getBinding(), preArrivalCloseCopy8)) {
                            return;
                        }
                    }
                }
            }
        }
        Plan plan3 = this.plan;
        if (plan3 != null) {
            Boolean onDay2 = plan3 != null ? plan3.getOnDay() : null;
            Intrinsics.checkNotNull(onDay2);
            if (!onDay2.booleanValue()) {
                return;
            }
        }
        if (finderItem.getFacilityType().getType() == FacilityType.FacilityTypes.HOTELS || finderItem.getFacilityType().getType() == FacilityType.FacilityTypes.RECREATION || (waitTimesEvent = this.waitTimesEvent) == null || (schedulesEvent2 = this.schedulesEvent) == null) {
            return;
        }
        boolean zWaitTimeDisplayable = this.facilityStatusRule.waitTimeDisplayable(finderItem, waitTimesEvent, schedulesEvent2);
        String onDayCloseCopy = "";
        if (zWaitTimeDisplayable) {
            String waitTimeStringForFacility = this.schedulesAndWaitTimesWrapper.getWaitTimesEvent() != null ? this.schedulesAndWaitTimesWrapper.getWaitTimesEvent().getWaitTimeStringForFacility(finderItem.getId()) : "";
            holder.getBinding().statusTv.setVisibility(8);
            holder.getBinding().waitTimeLl.setVisibility(TextUtils.isEmpty(waitTimeStringForFacility) ? 8 : 0);
            holder.getBinding().waitTimeTv.setText(waitTimeStringForFacility);
            Context context10 = holder.getBinding().getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context10, "getContext(...)");
            holder.getBinding().leftWaitTimeTv.setVisibility(Intrinsics.areEqual(languageChangeManager.getAppLanguage(context10), "en") ? 8 : 0);
        }
        SchedulesEvent schedulesEvent3 = this.schedulesEvent;
        if (PropertyUtil.isScheduleClose(schedulesEvent3 != null ? schedulesEvent3.getFacilityScheduleType(finderItem.getId()) : null)) {
            CloseCopyUtils closeCopyUtils9 = CloseCopyUtils.INSTANCE;
            FacilityStatusRule facilityStatusRule = this.facilityStatusRule;
            ArrayListMultimap<String, FacilityFacet> arrayListMultimap = this.facets;
            WaitTimesEvent waitTimesEvent2 = this.waitTimesEvent;
            Intrinsics.checkNotNull(waitTimesEvent2);
            SchedulesEvent schedulesEvent4 = this.schedulesEvent;
            Intrinsics.checkNotNull(schedulesEvent4);
            onDayCloseCopy = closeCopyUtils9.getOnDayCloseCopy(facilityStatusRule, finderItem, arrayListMultimap, waitTimesEvent2, schedulesEvent4);
            if (setStatusLayoutAndWaitTimeLayout(holder.getBinding(), onDayCloseCopy)) {
                return;
            }
        }
        FacilityUIManager facilityUIManager = this.facilityUIManager;
        String str = onDayCloseCopy;
        FacilityStatusRule facilityStatusRule2 = this.facilityStatusRule;
        ArrayListMultimap<String, FacilityFacet> arrayListMultimap2 = this.facets;
        CharSequence showTimes = FinderAdapterUtils.getShowTimes(facilityUIManager, facilityStatusRule2, finderItem, arrayListMultimap2 != null ? arrayListMultimap2.get((Object) finderItem.getId()) : CollectionsKt.emptyList(), this.waitTimesEvent, this.schedulesEvent, TextUtils.isEmpty(str));
        Intrinsics.checkNotNull(showTimes);
        String strReplace$default2 = StringsKt.contains$default(showTimes, (CharSequence) Constants.STRIP_LINE, false, 2, (Object) null) ? StringsKt.replace$default(showTimes.toString(), ", ", "  ", false, 4, (Object) null) : StringsKt.replace$default(showTimes.toString(), ", ", "  |  ", false, 4, (Object) null);
        if (StringsKt.contains$default((CharSequence) strReplace$default2, (CharSequence) "...", false, 2, (Object) null)) {
            String id = finderItem.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            Context context11 = holder.getBinding().getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context11, "getContext(...)");
            strReplace$default2 = getEntShowTimes(id, context11);
        }
        if (strReplace$default2.length() == 0 && (finderItem.getFacilityType().getType() == FacilityType.FacilityTypes.DINING || finderItem.getFacilityType().getType() == FacilityType.FacilityTypes.SHOPPING)) {
            String id2 = finderItem.getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            Context context12 = holder.getBinding().getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context12, "getContext(...)");
            strReplace$default2 = getDiningOperatingTimes(id2, context12);
        }
        holder.getBinding().subtitleTv.setVisibility(strReplace$default2.length() > 0 ? 0 : 8);
        holder.getBinding().subtitleTv.setText(strReplace$default2);
        holder.getBinding().dpaTag.setVisibility((!PropertyUtil.isDPAFacility(this.tickets, finderItem.getId()) || (isMeetingAndGreet(finderItem) && isInteractiveGames(finderItem)) || this.editMode) ? 8 : 0);
        holder.getBinding().couponTag.setVisibility((!PropertyUtil.isCouponFacility(this.coupons, finderItem.getId()) || (isMeetingAndGreet(finderItem) && isInteractiveGames(finderItem)) || this.editMode) ? 8 : 0);
        String dSPTimeSlot = PropertyUtil.getDSPTimeSlot(finderItem.getId(), holder.getBinding().getRoot().getContext());
        Intrinsics.checkNotNullExpressionValue(dSPTimeSlot, "getDSPTimeSlot(...)");
        LinearLayout linearLayout = holder.getBinding().dspLayout;
        if (!TextUtils.isEmpty(dSPTimeSlot)) {
            Plan plan4 = this.plan;
            if (!TextUtils.isEmpty((plan4 == null || (commonConfiguration4 = plan4.getCommonConfiguration()) == null) ? null : commonConfiguration4.getPromptMessageForDSP())) {
                Plan plan5 = this.plan;
                if (!TextUtils.isEmpty((plan5 == null || (commonConfiguration3 = plan5.getCommonConfiguration()) == null) ? null : commonConfiguration3.getIconPictureForDSP())) {
                    Plan plan6 = this.plan;
                    i = (TextUtils.isEmpty((plan6 == null || (commonConfiguration2 = plan6.getCommonConfiguration()) == null) ? null : commonConfiguration2.getLandingPageLinkForDSP()) || this.editMode) ? 8 : 0;
                }
            }
        }
        linearLayout.setVisibility(i);
        holder.getBinding().dspLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanRevampAdapter.handleWishItemDataBinding$lambda$3(this.f$0, position, view);
            }
        });
        if (TextUtils.isEmpty(dSPTimeSlot)) {
            return;
        }
        RequestManager requestManagerWith = Glide.with(holder.getBinding().getRoot().getContext());
        Plan plan7 = this.plan;
        requestManagerWith.load((plan7 == null || (commonConfiguration = plan7.getCommonConfiguration()) == null) ? null : commonConfiguration.getIconPictureForDSP()).into(holder.getBinding().dspIconIv);
        MaterialTextView materialTextView = holder.getBinding().dspDescriptionTv;
        Plan plan8 = this.plan;
        Intrinsics.checkNotNull(plan8);
        CommonConfiguration commonConfiguration5 = plan8.getCommonConfiguration();
        if (commonConfiguration5 != null && (promptMessageForDSP = commonConfiguration5.getPromptMessageForDSP()) != null) {
            strReplace$default = StringsKt.replace$default(promptMessageForDSP, "%@", dSPTimeSlot, false, 4, (Object) null);
        }
        materialTextView.setText(strReplace$default);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleWishItemDataBinding$lambda$1(MyPlanRevampAdapter myPlanRevampAdapter, int i) {
        OnClickLister onClickLister = myPlanRevampAdapter.clickListener;
        if (onClickLister != null) {
            onClickLister.onCheckInClick(myPlanRevampAdapter.items.get(i), i);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void handleWishItemDataBinding$lambda$3(MyPlanRevampAdapter myPlanRevampAdapter, int i, View view) {
        EntitlementType entitlementType;
        NBSActionInstrumentation.onClickEventEnter(view);
        OnClickLister onClickLister = myPlanRevampAdapter.clickListener;
        if (onClickLister != null) {
            onClickLister.onDSPItemClick();
        }
        MyPlanTrackingHelper myPlanTrackingHelper = myPlanRevampAdapter.myPlanTrackingHelper;
        Boolean bool = Boolean.FALSE;
        Integer planWindow = myPlanRevampAdapter.getPlanWindow();
        String value = null;
        if (myPlanRevampAdapter.items.get(i).getEntitlementType() != EntitlementType.UNKNOWN && (entitlementType = myPlanRevampAdapter.items.get(i).getEntitlementType()) != null) {
            value = entitlementType.getValue();
        }
        MyPlanTrackingHelper.trackingPlanListItemClickEvent$default(myPlanTrackingHelper, MyPlanTrackingConstants.MYPLAN_DSP_RESERVATION_BANNER_NAME, bool, planWindow, value, myPlanRevampAdapter.items.get(i).getFacilityId(), false, 32, null);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void hideParkHourLayout(LinearLayout layout) {
        layout.setVisibility(8);
    }

    private final void initReminderTipView(String facilityId, CellMyplanWishItemBinding binding) {
        String string;
        String wishItemCardSetTimeReminder;
        if (facilityId == null || facilityId.length() == 0) {
            binding.reminderTipView.reminderTipLayout.setVisibility(8);
            ConstraintLayout itemLayoutConstraint = binding.itemLayoutConstraint;
            Intrinsics.checkNotNullExpressionValue(itemLayoutConstraint, "itemLayoutConstraint");
            setMarginTop(0, itemLayoutConstraint);
            return;
        }
        MyPlanReminderAdaptationFactory myPlanReminderAdaptationFactory = MyPlanReminderAdaptationFactory.INSTANCE;
        Context context = this.context;
        Time time = this.time;
        Plan plan = this.plan;
        String strFetchRecentShowTimeById = myPlanReminderAdaptationFactory.fetchRecentShowTimeById(context, time, facilityId, plan != null ? plan.getPlanDate() : null);
        if (strFetchRecentShowTimeById == null || strFetchRecentShowTimeById.length() == 0) {
            binding.reminderTipView.reminderTipLayout.setVisibility(8);
            ConstraintLayout itemLayoutConstraint2 = binding.itemLayoutConstraint;
            Intrinsics.checkNotNullExpressionValue(itemLayoutConstraint2, "itemLayoutConstraint");
            setMarginTop(0, itemLayoutConstraint2);
            return;
        }
        ReminderSettingConfig myPlanShowTimeReminderConfig = this.acpUtils.getMyPlanShowTimeReminderConfig();
        if (myPlanShowTimeReminderConfig == null || (wishItemCardSetTimeReminder = myPlanShowTimeReminderConfig.getWishItemCardSetTimeReminder()) == null || (string = StringsKt.replace$default(wishItemCardSetTimeReminder, "%@", strFetchRecentShowTimeById, false, 4, (Object) null)) == null) {
            string = this.context.getString(com.disney.wdpro.myplanrevamp.R.string.plan_list_item_reminder_tip_text, strFetchRecentShowTimeById);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        binding.reminderTipView.reminderTipLayout.setVisibility(0);
        Pair pairSplitTimeRange = ViewUtils.INSTANCE.splitTimeRange(string);
        String str = (String) pairSplitTimeRange.component1();
        String str2 = (String) pairSplitTimeRange.component2();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            binding.reminderTipView.reminderTipTv.setText(string);
            binding.reminderTipView.reminderSubTipTv.setVisibility(8);
        } else {
            binding.reminderTipView.reminderTipTv.setText(str);
            binding.reminderTipView.reminderSubTipTv.setText(str2);
            binding.reminderTipView.reminderSubTipTv.setVisibility(0);
        }
        ConstraintLayout itemLayoutConstraint3 = binding.itemLayoutConstraint;
        Intrinsics.checkNotNullExpressionValue(itemLayoutConstraint3, "itemLayoutConstraint");
        setMarginTop(-12, itemLayoutConstraint3);
    }

    private final boolean isDeleteButtonVisible(int position) {
        return this.editMode && Intrinsics.areEqual(this.items.get(position).getDeletable(), Boolean.TRUE) && this.items.get(position).isWishItem();
    }

    private final boolean isInteractiveGames(FinderItem item) {
        return item.getFacilityType().getType() == FacilityType.FacilityTypes.EVENTS;
    }

    private final boolean isMeetingAndGreet(FinderItem item) {
        return Intrinsics.areEqual(this.facilityUIManager.getDummyTypeByFacilityId(item.getId()), FacilityConstantsKt.CHARACTERS) && item.getFacilityType().getType() == FacilityType.FacilityTypes.ENTERTAINMENT;
    }

    private final boolean isNoPlanItemStatus() {
        return this.items.isEmpty() && !this.editMode;
    }

    private final boolean isPreArrivalItemHasCloseReason(List<? extends ParkHoursFragment.ClosedFacilityItem> list, FinderItem findItem, CellMyplanWishItemBinding binding, String closeCopy) {
        Iterator<? extends ParkHoursFragment.ClosedFacilityItem> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            if (Intrinsics.areEqual(it.next().getFacilityId(), findItem.getId())) {
                binding.statusTv.setText(closeCopy);
                binding.statusTv.setVisibility(TextUtils.isEmpty(closeCopy) ? 8 : 0);
                binding.waitTimeLl.setVisibility(8);
                if (!StringsKt.isBlank(closeCopy)) {
                    return true;
                }
            }
        }
    }

    private final List<PlanItem> itemListAddIndex(List<PlanItem> itemList) {
        List<PlanItem> mutableList = CollectionsKt.toMutableList((Collection) itemList);
        int i = 0;
        for (PlanItem planItem : mutableList) {
            if (!planItem.getItemNoIndex()) {
                i++;
                planItem.setIndex(i);
            }
        }
        return CollectionsKt.toList(mutableList);
    }

    private final void setImageSrc(ImageView imageView, String url) {
        if (imageView == null || url == null || url.length() == 0) {
            return;
        }
        Glide.with(imageView.getContext()).load(url).into(imageView);
    }

    private final void setMarginTop(int topMargin, ConstraintLayout constraintLayout) {
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = (int) (topMargin * this.context.getResources().getDisplayMetrics().density);
        constraintLayout.setLayoutParams(marginLayoutParams);
    }

    private final boolean setStatusLayoutAndWaitTimeLayout(CellMyplanWishItemBinding binding, String statusCopy) {
        binding.statusTv.setText(statusCopy);
        binding.statusTv.setVisibility(TextUtils.isEmpty(statusCopy) ? 8 : 0);
        binding.waitTimeLl.setVisibility(8);
        return !StringsKt.isBlank(statusCopy);
    }

    private final void showParkHourLayout(LinearLayout layout, TextView openParkHourTv, TextView openParkTv) {
        layout.setVisibility(0);
        String openParkHourTime = ParkHoursUtils.INSTANCE.getOpenParkHourTime(this.context);
        if (openParkHourTime.length() == 0) {
            openParkHourTime = this.context.getString(com.disney.wdpro.myplanrevamp.R.string.default_park_hours_display);
            Intrinsics.checkNotNullExpressionValue(openParkHourTime, "getString(...)");
        }
        openParkHourTv.setText(openParkHourTime);
        MyPlanListPage myPlanListPage = this.acpUtils.getMyPlanListPage();
        openParkTv.setText(myPlanListPage != null ? myPlanListPage.getOpenPark() : null);
    }

    private final List<PlanItem> transformAndSortItem(Plan planData, List<PlanItem> itemList) {
        List<PremierItem> premierItems;
        Object next;
        List<EarlyEntryItem> earlyEntryItems;
        Object next2;
        if (planData != null && (earlyEntryItems = planData.getEarlyEntryItems()) != null) {
            ArrayList<EarlyEntryItem> arrayList = new ArrayList();
            for (Object obj : earlyEntryItems) {
                if (((EarlyEntryItem) obj).getEntitlementType() == EntitlementType.DREAM_DAY_EPEP) {
                    arrayList.add(obj);
                }
            }
            for (EarlyEntryItem earlyEntryItem : arrayList) {
                String cardId = earlyEntryItem.getCardId();
                String facilityId = earlyEntryItem.getFacilityId();
                PlanItem planItem = new PlanItem(cardId, facilityId == null ? "" : facilityId, null, 0, null, earlyEntryItem.getRightAreaVisible(), earlyEntryItem.getQRCodeIconVisible(), null, earlyEntryItem.getEntitlementType(), earlyEntryItem.getCheckIn(), earlyEntryItem.getCanCheckIn(), earlyEntryItem.getDisplayInfo(), null, earlyEntryItem.getConfirmationNumber(), earlyEntryItem.getRedirectType(), null, 37020, null);
                planItem.setEarlyEntryItem(earlyEntryItem);
                Iterator<T> it = itemList.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (!Intrinsics.areEqual(((PlanItem) next2).getCardId(), planItem.getCardId()));
                if (((PlanItem) next2) == null) {
                    itemList.add(planItem);
                }
            }
        }
        if (planData != null && (premierItems = planData.getPremierItems()) != null) {
            for (PremierItem premierItem : premierItems) {
                String facilityId2 = premierItem.getFacilityId();
                PlanItem planItem2 = new PlanItem(premierItem.getCardId(), facilityId2 == null ? "" : facilityId2, null, 0, null, null, null, null, premierItem.getEntitlementType(), null, null, null, null, premierItem.getConfirmationNumber(), null, premierItem.getHybridRedirectLink(), 24316, null);
                planItem2.setPremierItem(premierItem);
                Iterator<T> it2 = itemList.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.areEqual(((PlanItem) next).getCardId(), planItem2.getCardId()));
                if (((PlanItem) next) == null) {
                    itemList.add(planItem2);
                }
            }
        }
        Comparator comparator = new Comparator() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter$$ExternalSyntheticLambda8
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return MyPlanRevampAdapter.transformAndSortItem$lambda$24((PlanItem) obj2, (PlanItem) obj3);
            }
        };
        Comparator comparator2 = new Comparator() { // from class: com.disney.wdpro.myplanrevamp.adapters.MyPlanRevampAdapter$$ExternalSyntheticLambda9
            @Override // java.util.Comparator
            public final int compare(Object obj2, Object obj3) {
                return MyPlanRevampAdapter.transformAndSortItem$lambda$25((PlanItem) obj2, (PlanItem) obj3);
            }
        };
        CollectionsKt.sortWith(itemList, comparator);
        CollectionsKt.sortWith(itemList, comparator2);
        return itemList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int transformAndSortItem$lambda$24(PlanItem planItem, PlanItem planItem2) {
        if (!planItem.getItemNoIndex() || planItem2.getItemNoIndex()) {
            return (planItem.getItemNoIndex() || !planItem2.getItemNoIndex()) ? 0 : 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int transformAndSortItem$lambda$25(PlanItem planItem, PlanItem planItem2) {
        if (!planItem.isEarlyEntry() || planItem2.isEarlyEntry()) {
            return (planItem.isEarlyEntry() || !planItem2.isEarlyEntry()) ? 0 : 1;
        }
        return -1;
    }

    public final void addList(Plan plan, List<PlanItem> itemList, boolean editMode) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        this.plan = plan;
        addList$default(this, itemList, editMode, false, 4, null);
    }

    public final void addList(List<PlanItem> itemList, boolean editMode, boolean onlyPurchased) {
        this.items.clear();
        List<PlanItem> list = itemList;
        this.items.addAll(itemListAddIndex(transformAndSortItem(this.plan, (list == null || list.isEmpty()) ? new ArrayList<>() : CollectionsKt.toMutableList((Collection) list))));
        this.editMode = editMode;
        this.onlyPurchased = onlyPurchased;
        notifyDataSetChanged();
    }

    public final void editList(List<PlanItem> itemList, boolean editMode) {
        this.items.clear();
        if (itemList != null) {
            this.items.addAll(itemList);
        }
        this.editMode = editMode;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.items.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (position == this.items.size() && isNoPlanItemStatus() && !this.onlyPurchased) {
            return this.noDateType;
        }
        if (position == this.items.size()) {
            return this.footAddType;
        }
        if (this.items.get(position).isVipTourItem()) {
            return this.vipTourType;
        }
        if (this.items.get(position).isStayCationItem()) {
            return this.stayCationType;
        }
        if (this.items.get(position).isDreamDayDPA()) {
            return this.dreamDayDPAType;
        }
        if (this.items.get(position).isMH1PAItem()) {
            return this.mh1PAType;
        }
        if (this.items.get(position).isMH2PAItem()) {
            return this.mh2PAType;
        }
        if (this.items.get(position).isMH3PAItem()) {
            return this.mh3PAType;
        }
        if (this.items.get(position).isDreamDayEPEP()) {
            return this.dreamDayEPEPType;
        }
        if (this.items.get(position).isEarlyEntry()) {
            return this.earlyEntryType;
        }
        return this.items.get(position).isPurchaseItem() ? this.purchasedType : this.normalType;
    }

    public final List<PlanItem> getItems() {
        return this.items;
    }

    public final void moveItem(int fromPosition, int toPosition) {
        this.items.add(toPosition, this.items.remove(fromPosition));
        notifyItemMoved(fromPosition, toPosition);
    }

    public final void moveItemDone(List<PlanItem> itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        List<PlanItem> listItemListAddIndex = itemListAddIndex(itemList);
        this.items.clear();
        this.items.addAll(listItemListAddIndex);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof WishItemHolder) {
            handleWishItemDataBinding((WishItemHolder) holder, position);
            return;
        }
        if (holder instanceof PurchasedItemHolder) {
            handlePurchasedItemDataBinding((PurchasedItemHolder) holder, this.items.get(position), this.items.get(position).getIndex(), position);
            return;
        }
        if (holder instanceof PremierItemHolder) {
            handlePremierItemDataBinding((PremierItemHolder) holder, this.items.get(position), position, this.items.get(position).isVipTourItem());
        } else if (holder instanceof FootAddHolder) {
            handleFootAddViewDataBinding((FootAddHolder) holder);
        } else if (holder instanceof EmptyPlanListHolder) {
            handleEmptyPlanListDataBinding((EmptyPlanListHolder) holder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position, List<Object> payloads) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, position);
            return;
        }
        if (holder instanceof WishItemHolder) {
            Iterator<T> it = payloads.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(PAYLOAD_CHECK_IN, it.next())) {
                    FinderItem finderItem = this.items.get(position).getFinderItem();
                    Intrinsics.checkNotNull(finderItem);
                    handelCheckedInItemDataBinding((WishItemHolder) holder, finderItem, this.items.get(position).getIndex(), position);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == this.footAddType) {
            CellMyplanFootAddItemBinding cellMyplanFootAddItemBindingInflate = CellMyplanFootAddItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(cellMyplanFootAddItemBindingInflate, "inflate(...)");
            return new FootAddHolder(cellMyplanFootAddItemBindingInflate);
        }
        if (viewType == this.noDateType) {
            CellMyplanNoItemLayoutBinding cellMyplanNoItemLayoutBindingInflate = CellMyplanNoItemLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(cellMyplanNoItemLayoutBindingInflate, "inflate(...)");
            return new EmptyPlanListHolder(cellMyplanNoItemLayoutBindingInflate);
        }
        if (viewType == this.vipTourType || viewType == this.stayCationType || viewType == this.dreamDayDPAType || viewType == this.dreamDayEPEPType) {
            CellMyplanPremierItemBinding cellMyplanPremierItemBindingInflate = CellMyplanPremierItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(cellMyplanPremierItemBindingInflate, "inflate(...)");
            return new PremierItemHolder(cellMyplanPremierItemBindingInflate);
        }
        if (viewType == this.purchasedType || viewType == this.mh1PAType || viewType == this.mh2PAType || viewType == this.mh3PAType || viewType == this.earlyEntryType) {
            CellMyplanPurchasedItemBinding cellMyplanPurchasedItemBindingInflate = CellMyplanPurchasedItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(cellMyplanPurchasedItemBindingInflate, "inflate(...)");
            return new PurchasedItemHolder(cellMyplanPurchasedItemBindingInflate);
        }
        CellMyplanWishItemBinding cellMyplanWishItemBindingInflate = CellMyplanWishItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(cellMyplanWishItemBindingInflate, "inflate(...)");
        return new WishItemHolder(cellMyplanWishItemBindingInflate);
    }

    public final void removeItem(List<PlanItem> itemList, int position) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        List<PlanItem> listItemListAddIndex = itemListAddIndex(itemList);
        this.items.clear();
        this.items.addAll(listItemListAddIndex);
        notifyItemRemoved(position);
        notifyItemRangeChanged(position, getItemCount() - position);
    }

    public final void resetList() {
        this.items.clear();
        notifyDataSetChanged();
    }

    public final void setCoupons(ArrayListMultimap<String, String> coupons) {
        Intrinsics.checkNotNullParameter(coupons, "coupons");
        this.coupons = coupons;
    }

    public final void setFacets(ArrayListMultimap<String, FacilityFacet> facets) {
        Intrinsics.checkNotNullParameter(facets, "facets");
        this.facets = facets;
    }

    public final void setItems(List<PlanItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public final void setOnClickListener(OnClickLister listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.clickListener = listener;
    }

    public final void setParkHours(ParkHoursManager.ParkHoursEvent parkHoursEvent) {
        Intrinsics.checkNotNullParameter(parkHoursEvent, "parkHoursEvent");
        this.parkHoursEvent = parkHoursEvent;
        notifyDataSetChanged();
    }

    public final void setPlan(Plan plan) {
        Intrinsics.checkNotNullParameter(plan, "plan");
        this.plan = plan;
        notifyDataSetChanged();
    }

    public final void setSchedules(SchedulesEvent schedulesEvent) {
        Intrinsics.checkNotNullParameter(schedulesEvent, "schedulesEvent");
        this.schedulesEvent = schedulesEvent;
        notifyDataSetChanged();
    }

    public final void setSlidingLayoutPanelState(SlidingUpPanelLayout.PanelState panelState) {
        if (panelState == null || !isNoPlanItemStatus()) {
            return;
        }
        notifyDataSetChanged();
    }

    public final void setTickets(ArrayListMultimap<String, RelatedTickets> tickets) {
        Intrinsics.checkNotNullParameter(tickets, "tickets");
        this.tickets = tickets;
    }

    public final void setWaitTimes(WaitTimesEvent waitTimesEvent) {
        Intrinsics.checkNotNullParameter(waitTimesEvent, "waitTimesEvent");
        this.waitTimesEvent = waitTimesEvent;
        Plan plan = this.plan;
        if (plan != null ? Intrinsics.areEqual(plan.getOnDay(), Boolean.TRUE) : false) {
            notifyDataSetChanged();
        }
    }
}
