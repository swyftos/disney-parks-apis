package com.disney.wdpro.dine.mvvm.booking.search;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.SpannableString;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Property;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.dine.model.DineTime;
import com.disney.wdpro.dine.mvvm.booking.DineSearchActivityViewModel;
import com.disney.wdpro.dine.mvvm.booking.adapter.DineSearchResultsAdapter;
import com.disney.wdpro.dine.mvvm.booking.adapter.KTimeSliderAdapter;
import com.disney.wdpro.dine.mvvm.booking.adapter.KTimeSliderItem;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardDA;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardRecyclerModel;
import com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultTimeModel;
import com.disney.wdpro.dine.mvvm.common.model.CheckBoxExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.model.StringExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.DineDisneyCalendarView;
import com.disney.wdpro.dine.mvvm.common.view.KDineBaseFragment;
import com.disney.wdpro.dine.mvvm.common.view.ext.FragmentExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.KotlinExtKt;
import com.disney.wdpro.dine.mvvm.common.view.ext.ViewExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.viewmodel.CommonActivityViewModel;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.ui.databinding.FragmentDineBookingSearchBinding;
import com.disney.wdpro.dine.util.DineConstants;
import com.disney.wdpro.dine.util.DineCrashHelper;
import com.disney.wdpro.dine.util.DineViewUtils;
import com.disney.wdpro.dine.view.ElasticAppBarLayout;
import com.disney.wdpro.dine.view.ScrollAppBarLayoutAnimation;
import com.disney.wdpro.dine.view.SimpleDividerItemDecoration;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.dine.header.HeaderActions;
import com.disney.wdpro.dinecheckin.ext.ViewModelExtKt;
import com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchFragment;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import com.disney.wdpro.facility.model.WaitTimeStatus;
import com.disney.wdpro.queueit.QueueItEngineOptions;
import com.disney.wdpro.service.model.dining.explorer.ExplorerDiningProduct;
import com.disney.wdpro.support.calendar.DisneyCalendarView;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.StepperNumberPicker;
import com.google.android.material.appbar.AppBarLayout;
import java.io.Serializable;
import java.util.Calendar;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.uuid.Uuid;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000Ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\b*\u0002ö\u0001\u0018\u0000 ü\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002ü\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0005J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0019\u0010\u001a\u001a\u00020\u00192\b\b\u0001\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u0005J\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0005J\u001f\u0010-\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\u00062\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0006H\u0002¢\u0006\u0004\b3\u0010\u0005J\u000f\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b4\u0010\u0005J\u000f\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u0010\u0005J\u000f\u00107\u001a\u000206H\u0002¢\u0006\u0004\b7\u00108J\u0019\u0010;\u001a\u00020\u00062\b\u0010:\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\nH\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0006H\u0002¢\u0006\u0004\b@\u0010\u0005J5\u0010H\u001a\u00020\u00062\u0006\u0010B\u001a\u00020A2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020D0C2\u0006\u0010F\u001a\u0002092\u0006\u0010G\u001a\u000209H\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\nH\u0002¢\u0006\u0004\bK\u0010?J'\u0010L\u001a\u00020\u00062\u0006\u00100\u001a\u00020/2\u0006\u0010F\u001a\u0002092\u0006\u0010G\u001a\u000209H\u0002¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u000eH\u0002¢\u0006\u0004\bO\u0010\u0011J\u0017\u0010Q\u001a\u00020\u00062\u0006\u0010P\u001a\u00020\u000eH\u0002¢\u0006\u0004\bQ\u0010\u0011J\u0017\u0010S\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u000eH\u0002¢\u0006\u0004\bS\u0010\u0011J\u0017\u0010T\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u000eH\u0002¢\u0006\u0004\bT\u0010\u0011J%\u0010X\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u000e2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020V0CH\u0002¢\u0006\u0004\bX\u0010YJ\u000f\u0010Z\u001a\u00020\u0006H\u0002¢\u0006\u0004\bZ\u0010\u0005J\u000f\u0010[\u001a\u00020\u0006H\u0002¢\u0006\u0004\b[\u0010\u0005J\u000f\u0010\\\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\\\u0010\u0005J\u000f\u0010]\u001a\u00020\u0006H\u0002¢\u0006\u0004\b]\u0010\u0005J\u000f\u0010^\u001a\u00020\u0006H\u0002¢\u0006\u0004\b^\u0010\u0005J\u000f\u0010_\u001a\u00020\u0006H\u0002¢\u0006\u0004\b_\u0010\u0005J\u000f\u0010`\u001a\u00020\u0006H\u0002¢\u0006\u0004\b`\u0010\u0005J!\u0010b\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010a\u001a\u00020\u000eH\u0002¢\u0006\u0004\bb\u0010cJ\u000f\u0010d\u001a\u00020\u0006H\u0002¢\u0006\u0004\bd\u0010\u0005J-\u0010g\u001a\u00020\u00062\u0006\u0010U\u001a\u00020\u000e2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020V0C2\u0006\u0010f\u001a\u000209H\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010i\u001a\u00020\u00062\u0006\u0010a\u001a\u00020\u000eH\u0002¢\u0006\u0004\bi\u0010\u0011J\u0019\u0010k\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010jH\u0002¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020\u0006H\u0002¢\u0006\u0004\bm\u0010\u0005J\u0019\u0010p\u001a\u00020\u00062\b\u0010o\u001a\u0004\u0018\u00010nH\u0002¢\u0006\u0004\bp\u0010qJ\u0019\u0010t\u001a\u00020\u00062\b\u0010s\u001a\u0004\u0018\u00010rH\u0002¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u00020\u0006H\u0002¢\u0006\u0004\bv\u0010\u0005J\u000f\u0010w\u001a\u00020\u0006H\u0002¢\u0006\u0004\bw\u0010\u0005J\u0019\u0010z\u001a\u00020\u00062\b\u0010y\u001a\u0004\u0018\u00010xH\u0002¢\u0006\u0004\bz\u0010{J\u0019\u0010~\u001a\u00020\u00062\b\u0010}\u001a\u0004\u0018\u00010|H\u0002¢\u0006\u0004\b~\u0010\u007fJ\u001b\u0010\u0081\u0001\u001a\u00020\u00062\u0007\u0010\u0080\u0001\u001a\u000209H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001c\u0010\u0085\u0001\u001a\u00020\u00062\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001H\u0002¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u0019\u0010\u0087\u0001\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\nH\u0002¢\u0006\u0005\b\u0087\u0001\u0010?J\u0011\u0010\u0088\u0001\u001a\u00020\u0006H\u0002¢\u0006\u0005\b\u0088\u0001\u0010\u0005J\u001e\u0010\u008b\u0001\u001a\u00020\u00062\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J7\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u00012\b\u0010\u008e\u0001\u001a\u00030\u008d\u00012\n\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008f\u00012\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0016¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J(\u0010\u0095\u0001\u001a\u00020\u00062\b\u0010\u0094\u0001\u001a\u00030\u0091\u00012\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0016¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001e\u0010\u0097\u0001\u001a\u00020\u00062\n\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u0001H\u0016¢\u0006\u0006\b\u0097\u0001\u0010\u008c\u0001J\u0011\u0010\u0098\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0098\u0001\u0010\u0005J\u001c\u0010\u009a\u0001\u001a\u00020\u00062\b\u0010\u0099\u0001\u001a\u00030\u0089\u0001H\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u008c\u0001J\u0011\u0010\u009b\u0001\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u009b\u0001\u0010\u0005J$\u0010\u009e\u0001\u001a\u00020\u00062\u0007\u0010\u009c\u0001\u001a\u00020\n2\u0007\u0010\u009d\u0001\u001a\u00020DH\u0016¢\u0006\u0006\b\u009e\u0001\u0010\u009f\u0001J9\u0010¥\u0001\u001a\u00020\u00062\n\u0010¡\u0001\u001a\u0005\u0018\u00010 \u00012\b\u0010£\u0001\u001a\u00030¢\u00012\u0007\u0010¤\u0001\u001a\u00020V2\u0006\u0010J\u001a\u00020\nH\u0016¢\u0006\u0006\b¥\u0001\u0010¦\u0001J/\u0010\u0085\u0001\u001a\u00020\u00062\u0007\u0010¤\u0001\u001a\u00020V2\n\u0010¨\u0001\u001a\u0005\u0018\u00010§\u00012\u0006\u0010J\u001a\u00020\nH\u0016¢\u0006\u0006\b\u0085\u0001\u0010©\u0001J\u001b\u0010«\u0001\u001a\u00020\u00062\u0007\u0010ª\u0001\u001a\u00020VH\u0016¢\u0006\u0006\b«\u0001\u0010¬\u0001R\u001c\u0010®\u0001\u001a\u0005\u0018\u00010\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R*\u0010±\u0001\u001a\u00030°\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R1\u0010¹\u0001\u001a\n\u0012\u0005\u0012\u00030¸\u00010·\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R1\u0010À\u0001\u001a\n\u0012\u0005\u0012\u00030¿\u00010·\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÀ\u0001\u0010º\u0001\u001a\u0006\bÁ\u0001\u0010¼\u0001\"\u0006\bÂ\u0001\u0010¾\u0001R1\u0010Ä\u0001\u001a\n\u0012\u0005\u0012\u00030Ã\u00010·\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÄ\u0001\u0010º\u0001\u001a\u0006\bÅ\u0001\u0010¼\u0001\"\u0006\bÆ\u0001\u0010¾\u0001R*\u0010È\u0001\u001a\u00030Ç\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÈ\u0001\u0010É\u0001\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001R*\u0010Ï\u0001\u001a\u00030Î\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÏ\u0001\u0010Ð\u0001\u001a\u0006\bÑ\u0001\u0010Ò\u0001\"\u0006\bÓ\u0001\u0010Ô\u0001R!\u0010Ù\u0001\u001a\u00030Ã\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001R!\u0010Ý\u0001\u001a\u00030¸\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÚ\u0001\u0010Ö\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001R!\u0010á\u0001\u001a\u00030¿\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÞ\u0001\u0010Ö\u0001\u001a\u0006\bß\u0001\u0010à\u0001R\u0019\u0010â\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bâ\u0001\u0010ã\u0001R\u001a\u0010ä\u0001\u001a\u00030\u0091\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u001a\u0010ç\u0001\u001a\u00030æ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bç\u0001\u0010è\u0001R\u001a\u0010ê\u0001\u001a\u00030é\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bê\u0001\u0010ë\u0001R\u001a\u0010í\u0001\u001a\u00030ì\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bí\u0001\u0010î\u0001R\u001a\u0010ï\u0001\u001a\u00030ì\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bï\u0001\u0010î\u0001R\u0017\u0010G\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bG\u0010ð\u0001R\u0019\u0010ñ\u0001\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ð\u0001R\u0018\u0010ó\u0001\u001a\u00030ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bó\u0001\u0010ô\u0001R\u0018\u0010õ\u0001\u001a\u00030ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bõ\u0001\u0010ô\u0001R\u0018\u0010÷\u0001\u001a\u00030ö\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R\u0018\u0010û\u0001\u001a\u00030\u00ad\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bù\u0001\u0010ú\u0001¨\u0006ý\u0001"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFragment;", "Lcom/disney/wdpro/dine/mvvm/common/view/KDineBaseFragment;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderAdapter$OnTimeSelectedListener;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardDA$ActionListener;", "<init>", "()V", "", "initializeQueueIt", "onQueueComplete", "updateAvailableTimesScreenScrollingState", "", "resultCode", "onLoginResult", "(Ljava/lang/Integer;)V", "", "title", "onHeaderTitleChanged", "(Ljava/lang/String;)V", "setupPartySizeView", "Landroid/os/CountDownTimer;", "timer", "startCountdownTimer", "(Landroid/os/CountDownTimer;)V", "stopCountdownTimer", "textToAnnounce", "Landroid/view/View$AccessibilityDelegate;", "getAccessibilityDelegateToAnnounceText", "(I)Landroid/view/View$AccessibilityDelegate;", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$StartSearch;", "searchState", "onStartSearchState", "(Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState$StartSearch;)V", "Lcom/disney/wdpro/support/calendar/configurations/g;", "calendarConfiguration", "setupCalendarView", "(Lcom/disney/wdpro/support/calendar/configurations/g;)V", "adjustScrollFlagsForPartySize", "setScrollFlagsOnPartySizeWidgetContainer", "setScrollFlagsOnCalendarWidgetContainer", "scrollUpAppBarLayout", "clearSearchResults", "dismissAndClearResultsForCriteriaChange", "Landroid/widget/TextView;", "textView", "gravityValue", "changeTextViewLayoutGravity", "(Landroid/widget/TextView;I)V", "Lcom/disney/wdpro/dine/mvvm/booking/search/FetchingAvailabilityInfo;", "availabilityInfo", "showAvailabilityLoader", "(Lcom/disney/wdpro/dine/mvvm/booking/search/FetchingAvailabilityInfo;)V", "disableInputWidgets", "enableInputWidgets", "hideSearchResultsLoader", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "getRefreshResultsBannerListener", "()Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "show", "onLoadingMainState", "(Ljava/lang/Boolean;)V", "partySize", "onPartySizeSelectedState", "(I)V", "onPartySizeChangedPreSearchState", "Ljava/util/Calendar;", "selectedCalendar", "", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderItem;", "dineTimeList", "showAvailableTimesScreen", "showDinnerShowOptions", "onDateSelectedState", "(Ljava/util/Calendar;Ljava/util/List;ZZ)V", "position", "scrollToSelectedTime", "onLoadingResultsState", "(Lcom/disney/wdpro/dine/mvvm/booking/search/FetchingAvailabilityInfo;ZZ)V", "noSchedulesMessage", "onNoSchedulesFoundState", "noAvailabilityMessage", "onNoAvailabilityFoundState", "errorMessage", "onDeepLinkErrorState", "onAvailabilityErrorState", "titleHeader", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;", "searchResultList", "onResultsFoundState", "(Ljava/lang/String;Ljava/util/List;)V", "startTrackingResultsRecyclerViewScroll", "setRecyclerScroll", "initShowFilterAnimSet", "initHideFilterAnimSet", "animateShowFilterButton", "animateHideFilterButton", "onResultTimeSelectedState", "message", "onServiceErrorState", "(Ljava/lang/String;Ljava/lang/String;)V", "onFetchProfileFailState", "filteredResults", "isFiltered", "onFilteredResultsState", "(Ljava/lang/String;Ljava/util/List;Z)V", "onFilteredResultsEmptyState", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;", "onSearchStateChanged", "(Lcom/disney/wdpro/dine/mvvm/booking/search/SearchState;)V", "collapseAppBarLayout", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState;", "filterState", "onFilterStateChanged", "(Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFilterState;)V", "Lcom/disney/wdpro/dine/mvvm/booking/search/FilterIndicatorState;", "filterIndicatorState", "onFilterIndicatorStateChanged", "(Lcom/disney/wdpro/dine/mvvm/booking/search/FilterIndicatorState;)V", "showReservationView", "showWalkUpListView", "Lcom/disney/wdpro/dine/mvvm/booking/search/WalkUpState;", "walkUpState", "onWalkUpStateChanged", "(Lcom/disney/wdpro/dine/mvvm/booking/search/WalkUpState;)V", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchWalkUpState;", "searchWalkUpState", "onSearchWalkUpStateChanged", "(Lcom/disney/wdpro/dine/mvvm/booking/search/SearchWalkUpState;)V", "isEnableInputWidgets", "onLoadingState", "(Z)V", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "walkUpSearchResult", "onResultCardSelected", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;)V", "onShowWalkUpListState", "onHideWalkUpList", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "onDestroyView", "outState", "onSaveInstanceState", "onPause", "adapterPosition", "timeItem", "onTimeSelected", "(ILcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderItem;)V", "Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;", "product", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;", "searchResultTimeModel", "selectedResult", "onResultTimeSelected", "(Lcom/disney/wdpro/service/model/dining/explorer/ExplorerDiningProduct;Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultTimeModel;Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;I)V", "Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "waitTimeStatus", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;Lcom/disney/wdpro/facility/model/WaitTimeStatus;I)V", "item", "onViewAvailableOptionsSelected", "(Lcom/disney/wdpro/dine/mvvm/booking/adapter/SearchResultCardRecyclerModel;)V", "Lcom/disney/wdpro/dine/ui/databinding/FragmentDineBookingSearchBinding;", "_binding", "Lcom/disney/wdpro/dine/ui/databinding/FragmentDineBookingSearchBinding;", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "headerActions", "Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "getHeaderActions", "()Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;", "setHeaderActions", "(Lcom/disney/wdpro/dinecheckin/dine/header/HeaderActions;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/dine/mvvm/booking/DineSearchActivityViewModel;", "dineActivityViewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getDineActivityViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setDineActivityViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchViewModel;", "searchViewModelFactory", "getSearchViewModelFactory", "setSearchViewModelFactory", "Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "commonActivityViewModelFactory", "getCommonActivityViewModelFactory", "setCommonActivityViewModelFactory", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/analytics/k;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/k;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/k;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfiguration", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfiguration", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "commonActivityViewModel$delegate", "Lkotlin/Lazy;", "getCommonActivityViewModel", "()Lcom/disney/wdpro/dine/mvvm/common/viewmodel/CommonActivityViewModel;", "commonActivityViewModel", "dineActivityViewModel$delegate", "getDineActivityViewModel", "()Lcom/disney/wdpro/dine/mvvm/booking/DineSearchActivityViewModel;", "dineActivityViewModel", "dineSearchViewModel$delegate", "getDineSearchViewModel", "()Lcom/disney/wdpro/dine/mvvm/booking/search/SearchViewModel;", "dineSearchViewModel", "partySizeCountDownTimer", "Landroid/os/CountDownTimer;", "calendarHeaderView", "Landroid/view/View;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderAdapter;", "timeSliderAdapter", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/KTimeSliderAdapter;", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/DineSearchResultsAdapter;", "searchResultCardAdapter", "Lcom/disney/wdpro/dine/mvvm/booking/adapter/DineSearchResultsAdapter;", "Landroid/text/SpannableString;", "signLanguageAccessibilityInfo", "Landroid/text/SpannableString;", "signLanguageAccessibility", "Z", "shouldLoadPage", "Landroid/animation/AnimatorSet;", "hideFilterButtonAnimSet", "Landroid/animation/AnimatorSet;", "showFilterButtonAnimSet", "com/disney/wdpro/dine/mvvm/booking/search/SearchFragment$animatorListener$1", "animatorListener", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFragment$animatorListener$1;", "getBinding", "()Lcom/disney/wdpro/dine/ui/databinding/FragmentDineBookingSearchBinding;", "binding", "Companion", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchFragment.kt\ncom/disney/wdpro/dine/mvvm/booking/search/SearchFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$2\n+ 4 ViewModelExt.kt\ncom/disney/wdpro/dinecheckin/ext/ViewModelExtKt$getViewModel$1\n*L\n1#1,981:1\n41#2,2:982\n29#2:984\n43#2:985\n41#2,2:986\n29#2:988\n43#2:989\n41#2,2:990\n29#2:992\n43#2:993\n41#2,2:994\n29#2:996\n43#2:997\n41#2,2:998\n29#2:1000\n43#2:1001\n41#2,2:1002\n29#2:1004\n43#2:1005\n41#2,2:1006\n29#2:1008\n43#2:1009\n19#2,3:1010\n22#2:1014\n19#2,3:1015\n22#2:1019\n13#2,3:1020\n16#2:1024\n19#3:1013\n19#3:1018\n13#4:1023\n*S KotlinDebug\n*F\n+ 1 SearchFragment.kt\ncom/disney/wdpro/dine/mvvm/booking/search/SearchFragment\n*L\n190#1:982,2\n190#1:984\n190#1:985\n191#1:986,2\n191#1:988\n191#1:989\n192#1:990,2\n192#1:992\n192#1:993\n193#1:994,2\n193#1:996\n193#1:997\n194#1:998,2\n194#1:1000\n194#1:1001\n195#1:1002,2\n195#1:1004\n195#1:1005\n196#1:1006,2\n196#1:1008\n196#1:1009\n128#1:1010,3\n128#1:1014\n133#1:1015,3\n133#1:1019\n137#1:1020,3\n137#1:1024\n128#1:1013\n133#1:1018\n137#1:1023\n*E\n"})
public final class SearchFragment extends KDineBaseFragment implements KTimeSliderAdapter.OnTimeSelectedListener, SearchResultCardDA.ActionListener {

    @NotNull
    private static final String ARG_COMPLETION_DEEP_LINK = "ArgCompletionDeepLink";

    @NotNull
    private static final String ARG_DATE = "ArgDate";

    @NotNull
    private static final String ARG_DINE_TIME = "ArgDineTime";

    @NotNull
    private static final String ARG_FACILITY_ID = "ArgFacilityId";

    @NotNull
    private static final String ARG_IS_DEEP_LINK = "ArgIsDeepLink";

    @NotNull
    private static final String ARG_PARTY_SIZE = "ArgPartySize";

    @NotNull
    private static final String ARG_REQUEST_SIGN_LANGUAGE = "ArgRequestSignLanguage";

    @NotNull
    private static final String ARG_REQUEST_WHEELCHAIR = "ArgRequestWheelchair";

    @NotNull
    private static final String ARG_SHOW_AVAILABLE_TIMES_SCREEN = "ArgShowAvailableTimesScreen";
    private static final long COUNTDOWN_INTERVAL = 100;
    private static final long COUNTDOWN_TIME = 1000;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final boolean ENABLE_BANNER_RETRY = true;
    private static final long FILTER_BUTTON_ANIMATION_DURATION = 300;
    private static final long VIEW_ANIMATION_DELAYED_DURATION = 400;

    @Nullable
    private FragmentDineBookingSearchBinding _binding;

    @Inject
    public com.disney.wdpro.analytics.k analyticsHelper;
    private View calendarHeaderView;

    @Inject
    public com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> commonActivityViewModelFactory;

    @Inject
    public com.disney.wdpro.fnb.commons.k<DineSearchActivityViewModel> dineActivityViewModelFactory;

    @Inject
    public HeaderActions headerActions;
    private CountDownTimer partySizeCountDownTimer;

    @Inject
    public RemoteConfiguration remoteConfiguration;
    private DineSearchResultsAdapter searchResultCardAdapter;

    @Inject
    public com.disney.wdpro.fnb.commons.k<SearchViewModel> searchViewModelFactory;
    private boolean shouldLoadPage;
    private boolean showDinnerShowOptions;
    private SpannableString signLanguageAccessibility;
    private SpannableString signLanguageAccessibilityInfo;
    private KTimeSliderAdapter timeSliderAdapter;

    /* JADX INFO: renamed from: commonActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy commonActivityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.search.k
        public final Object invoke() {
            return SearchFragment.commonActivityViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: dineActivityViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dineActivityViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.search.l
        public final Object invoke() {
            return SearchFragment.dineActivityViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: dineSearchViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dineSearchViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.dine.mvvm.booking.search.m
        public final Object invoke() {
            return SearchFragment.dineSearchViewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final AnimatorSet hideFilterButtonAnimSet = new AnimatorSet();

    @NotNull
    private final AnimatorSet showFilterButtonAnimSet = new AnimatorSet();

    @NotNull
    private final SearchFragment$animatorListener$1 animatorListener = new Animator.AnimatorListener() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchFragment$animatorListener$1
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            if (this.this$0._binding != null) {
                View view = this.this$0.getBinding().hrDineSearchCalendarBottom;
                if (view != null) {
                    view.setVisibility(0);
                }
                TextView textView = this.this$0.getBinding().tvDineSearchAvailability;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                View view2 = this.this$0.getBinding().hrDineSearchAvailabilityBottom;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                TextView textView2 = this.this$0.getBinding().tvDineSearchAvailability;
                SearchFragment searchFragment = this.this$0;
                textView2.setText(searchFragment.getString(R.string.dine_booking_search_availability, new Object[]{Integer.valueOf(searchFragment.getDineSearchViewModel().getCalendarDays())}));
                View view3 = this.this$0.calendarHeaderView;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("calendarHeaderView");
                    view3 = null;
                }
                ViewExtensionsKt.setAccessibilityDelegateActions(view3, true, new Pair[0]);
                DisneyCalendarView disneyCalendarView = this.this$0.getBinding().cpvDineSearchCalendar;
                if (disneyCalendarView != null) {
                    ViewExtensionsKt.sendAccessibilityFocusDelayed(disneyCalendarView, 400L);
                }
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animator");
            if (this.this$0._binding != null) {
                DisneyCalendarView disneyCalendarView = this.this$0.getBinding().cpvDineSearchCalendar;
                if (disneyCalendarView != null) {
                    disneyCalendarView.setVisibility(0);
                }
                if (this.this$0.showDinnerShowOptions) {
                    this.this$0.getBinding().layoutDinnerShow.getRoot().setVisibility(0);
                    this.this$0.getBinding().layoutDinnerShow.seeAvailabilityButton.setEnabled(false);
                }
            }
        }
    };

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jw\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010!R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFragment$Companion;", "", "<init>", "()V", "COUNTDOWN_TIME", "", "COUNTDOWN_INTERVAL", "VIEW_ANIMATION_DELAYED_DURATION", "FILTER_BUTTON_ANIMATION_DURATION", "ENABLE_BANNER_RETRY", "", "ARG_FACILITY_ID", "", "ARG_PARTY_SIZE", "ARG_DATE", "ARG_COMPLETION_DEEP_LINK", "ARG_DINE_TIME", "ARG_IS_DEEP_LINK", "ARG_SHOW_AVAILABLE_TIMES_SCREEN", "ARG_REQUEST_SIGN_LANGUAGE", "ARG_REQUEST_WHEELCHAIR", "createInstance", "Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFragment;", "facilityId", "partySize", DineCrashHelper.DINE_RESERVATION_DATE, DineConstants.DEEP_LINK_COMPLETION_DEEP_LINK, "dineTime", "Lcom/disney/wdpro/dine/model/DineTime;", "isDeepLink", "showAvailableTimesScreen", "isSignLanguageRequested", "isWheelchairRequested", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dine/model/DineTime;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/disney/wdpro/dine/mvvm/booking/search/SearchFragment;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchFragment.kt\ncom/disney/wdpro/dine/mvvm/booking/search/SearchFragment$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,981:1\n1#2:982\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ SearchFragment createInstance$default(Companion companion, String str, String str2, String str3, String str4, DineTime dineTime, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            if ((i & 4) != 0) {
                str3 = null;
            }
            if ((i & 8) != 0) {
                str4 = null;
            }
            if ((i & 16) != 0) {
                dineTime = null;
            }
            if ((i & 32) != 0) {
                bool = Boolean.FALSE;
            }
            if ((i & 64) != 0) {
                bool2 = Boolean.FALSE;
            }
            if ((i & Uuid.SIZE_BITS) != 0) {
                bool3 = Boolean.FALSE;
            }
            if ((i & 256) != 0) {
                bool4 = Boolean.FALSE;
            }
            return companion.createInstance(str, str2, str3, str4, dineTime, bool, bool2, bool3, bool4);
        }

        @NotNull
        public final SearchFragment createInstance(@Nullable String facilityId, @Nullable String partySize, @Nullable String date, @Nullable String completionDeepLink, @Nullable DineTime dineTime, @Nullable Boolean isDeepLink, @Nullable Boolean showAvailableTimesScreen, @Nullable Boolean isSignLanguageRequested, @Nullable Boolean isWheelchairRequested) {
            Bundle bundle = new Bundle();
            bundle.putString(SearchFragment.ARG_FACILITY_ID, facilityId);
            bundle.putString(SearchFragment.ARG_PARTY_SIZE, partySize);
            bundle.putString(SearchFragment.ARG_DATE, date);
            bundle.putString(SearchFragment.ARG_COMPLETION_DEEP_LINK, completionDeepLink);
            bundle.putSerializable(SearchFragment.ARG_DINE_TIME, dineTime);
            Boolean bool = Boolean.TRUE;
            bundle.putBoolean(SearchFragment.ARG_IS_DEEP_LINK, Intrinsics.areEqual(isDeepLink, bool));
            bundle.putBoolean(SearchFragment.ARG_SHOW_AVAILABLE_TIMES_SCREEN, Intrinsics.areEqual(showAvailableTimesScreen, bool));
            bundle.putBoolean(SearchFragment.ARG_REQUEST_SIGN_LANGUAGE, Intrinsics.areEqual(isSignLanguageRequested, bool));
            bundle.putBoolean(SearchFragment.ARG_REQUEST_WHEELCHAIR, Intrinsics.areEqual(isWheelchairRequested, bool));
            SearchFragment searchFragment = new SearchFragment();
            searchFragment.setArguments(bundle);
            return searchFragment;
        }

        private Companion() {
        }
    }

    private final void adjustScrollFlagsForPartySize() {
        getBinding().snpDineSearchPartySize.post(new Runnable() { // from class: com.disney.wdpro.dine.mvvm.booking.search.b
            @Override // java.lang.Runnable
            public final void run() {
                this.a.setScrollFlagsOnPartySizeWidgetContainer();
            }
        });
    }

    private final void animateHideFilterButton() {
        if (this._binding == null || getBinding().ivFilterButton.getVisibility() != 0 || this.hideFilterButtonAnimSet.isRunning()) {
            return;
        }
        getBinding().ivFilterButton.post(new Runnable() { // from class: com.disney.wdpro.dine.mvvm.booking.search.g
            @Override // java.lang.Runnable
            public final void run() {
                SearchFragment.animateHideFilterButton$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateHideFilterButton$lambda$0(SearchFragment searchFragment) {
        searchFragment.hideFilterButtonAnimSet.start();
    }

    private final void animateShowFilterButton() {
        if (this._binding == null || getBinding().ivFilterButton.getVisibility() == 0 || this.showFilterButtonAnimSet.isRunning()) {
            return;
        }
        getBinding().ivFilterButton.postDelayed(new Runnable() { // from class: com.disney.wdpro.dine.mvvm.booking.search.j
            @Override // java.lang.Runnable
            public final void run() {
                SearchFragment.animateShowFilterButton$lambda$0(this.a);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateShowFilterButton$lambda$0(SearchFragment searchFragment) {
        searchFragment.showFilterButtonAnimSet.start();
    }

    private final void changeTextViewLayoutGravity(TextView textView, int gravityValue) {
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = gravityValue;
        textView.setLayoutParams(layoutParams2);
    }

    private final void clearSearchResults() {
        DineSearchResultsAdapter dineSearchResultsAdapter = this.searchResultCardAdapter;
        if (dineSearchResultsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultCardAdapter");
            dineSearchResultsAdapter = null;
        }
        dineSearchResultsAdapter.clearResults();
    }

    private final void collapseAppBarLayout() {
        setScrollFlagsOnPartySizeWidgetContainer();
        setScrollFlagsOnCalendarWidgetContainer();
        getBinding().ablDineAppBar.setExpanded(false, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CommonActivityViewModel commonActivityViewModel_delegate$lambda$0(SearchFragment searchFragment) {
        androidx.fragment.app.r rVarRequireActivity = searchFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (CommonActivityViewModel) v1.f(rVarRequireActivity, searchFragment.getCommonActivityViewModelFactory()).a(CommonActivityViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DineSearchActivityViewModel dineActivityViewModel_delegate$lambda$0(SearchFragment searchFragment) {
        androidx.fragment.app.r rVarRequireActivity = searchFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (DineSearchActivityViewModel) v1.f(rVarRequireActivity, searchFragment.getDineActivityViewModelFactory()).a(DineSearchActivityViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SearchViewModel dineSearchViewModel_delegate$lambda$0(SearchFragment searchFragment) {
        return (SearchViewModel) v1.d(searchFragment, searchFragment.getSearchViewModelFactory()).a(SearchViewModel.class);
    }

    private final void disableInputWidgets() {
        getBinding().vDineSearchPartySizeOpaqueLayer.setVisibility(0);
        getBinding().vDineSearchCalendarOpaqueLayer.setVisibility(0);
        getBinding().vDineSearchRecyclerTimeOpaqueLayer.setVisibility(0);
    }

    private final void dismissAndClearResultsForCriteriaChange() {
        getBinding().tvDineSearchNoResultsFound.setVisibility(8);
        TextView textView = getBinding().tvDineSearchNoResultsFound;
        Intrinsics.checkNotNullExpressionValue(textView, "tvDineSearchNoResultsFound");
        changeTextViewLayoutGravity(textView, 1);
        clearSearchResults();
        animateHideFilterButton();
        getDineSearchViewModel().hideWalkUpList();
    }

    private final void enableInputWidgets() {
        getBinding().vDineSearchPartySizeOpaqueLayer.setVisibility(8);
        getBinding().vDineSearchCalendarOpaqueLayer.setVisibility(8);
        getBinding().vDineSearchRecyclerTimeOpaqueLayer.setVisibility(8);
    }

    private final View.AccessibilityDelegate getAccessibilityDelegateToAnnounceText(final int textToAnnounce) {
        return new View.AccessibilityDelegate() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchFragment.getAccessibilityDelegateToAnnounceText.1
            @Override // android.view.View.AccessibilityDelegate
            public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                SearchFragment searchFragment = SearchFragment.this;
                info.setContentDescription(searchFragment.getString(textToAnnounce, new Object[]{Integer.valueOf(searchFragment.getBinding().snpDineSearchPartySize.getValue())}));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentDineBookingSearchBinding getBinding() {
        FragmentDineBookingSearchBinding fragmentDineBookingSearchBinding = this._binding;
        Intrinsics.checkNotNull(fragmentDineBookingSearchBinding);
        return fragmentDineBookingSearchBinding;
    }

    private final CommonActivityViewModel getCommonActivityViewModel() {
        return (CommonActivityViewModel) this.commonActivityViewModel.getValue();
    }

    private final DineSearchActivityViewModel getDineActivityViewModel() {
        return (DineSearchActivityViewModel) this.dineActivityViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SearchViewModel getDineSearchViewModel() {
        return (SearchViewModel) this.dineSearchViewModel.getValue();
    }

    private final ErrorBannerFragment.d getRefreshResultsBannerListener() {
        return new ErrorBannerFragment.d() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchFragment.getRefreshResultsBannerListener.1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
                SearchFragment.this.getDineSearchViewModel().onServiceErrorRetry();
            }
        };
    }

    private final void hideSearchResultsLoader() {
        getBinding().progressBarContainer.setVisibility(8);
        getBinding().dineSearchResultsRecyclerView.setImportantForAccessibility(2);
        getBinding().dineSearchResultsRecyclerView.setVisibility(0);
        getBinding().dineSearchResultsRecyclerView.setImportantForAccessibility(0);
        enableInputWidgets();
    }

    private final void initHideFilterAnimSet() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getBinding().ivFilterButton, "scaleX", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getBinding().ivFilterButton, "scaleY", 1.0f, 0.0f);
        this.hideFilterButtonAnimSet.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchFragment.initHideFilterAnimSet.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ImageView imageView;
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (SearchFragment.this._binding == null || (imageView = SearchFragment.this.getBinding().ivFilterButton) == null) {
                    return;
                }
                ViewExtensionsKt.setAsGone(imageView);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ImageView imageView;
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (SearchFragment.this._binding == null || (imageView = SearchFragment.this.getBinding().ivFilterButton) == null) {
                    return;
                }
                imageView.setClickable(false);
            }
        });
        this.hideFilterButtonAnimSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.hideFilterButtonAnimSet.setInterpolator(new LinearInterpolator());
        this.hideFilterButtonAnimSet.setDuration(300L);
    }

    private final void initShowFilterAnimSet() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getBinding().ivFilterButton, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getBinding().ivFilterButton, "scaleY", 0.0f, 1.0f);
        this.showFilterButtonAnimSet.addListener(new Animator.AnimatorListener() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchFragment.initShowFilterAnimSet.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ImageView imageView;
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (SearchFragment.this._binding == null || (imageView = SearchFragment.this.getBinding().ivFilterButton) == null) {
                    return;
                }
                imageView.setClickable(true);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ImageView imageView;
                Intrinsics.checkNotNullParameter(animator, "animator");
                if (SearchFragment.this._binding == null || (imageView = SearchFragment.this.getBinding().ivFilterButton) == null) {
                    return;
                }
                ViewExtensionsKt.setAsVisible(imageView);
            }
        });
        this.showFilterButtonAnimSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.showFilterButtonAnimSet.setInterpolator(new LinearInterpolator());
        this.showFilterButtonAnimSet.setDuration(300L);
    }

    private final void initializeQueueIt() {
        this.shouldLoadPage = false;
        onLoadingMainState(Boolean.TRUE);
        QueueItEngineOptions queueItEngineOptions = new QueueItEngineOptions();
        queueItEngineOptions.d(false);
        try {
            new com.disney.wdpro.queueit.h(getActivity(), RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "waitingRoomCustomerId"), RemoteConfigurationKt.getAsString(getRemoteConfiguration(), "dineReservationsWaitingRoomId"), (String) null, (String) null, new com.disney.wdpro.queueit.m() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchFragment$initializeQueueIt$queueItEngine$1
                protected void onError(com.disney.wdpro.queueit.a error, String errorMessage) {
                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                    this.this$0.onQueueComplete();
                }

                protected void onQueueActivityClosed() {
                    androidx.fragment.app.r activity = this.this$0.getActivity();
                    if (activity == null || this.this$0.shouldLoadPage) {
                        return;
                    }
                    activity.finish();
                }

                protected void onQueueDisabled(com.disney.wdpro.queueit.e queueDisabledInfo) {
                    if (queueDisabledInfo != null) {
                        queueDisabledInfo.a();
                    }
                    this.this$0.onQueueComplete();
                }

                protected void onQueueItUnavailable() {
                    this.this$0.onQueueComplete();
                }

                protected void onQueuePassed(com.disney.wdpro.queueit.n queuePassedInfo) {
                    Intrinsics.checkNotNullParameter(queuePassedInfo, "queuePassedInfo");
                    queuePassedInfo.a();
                    this.this$0.onQueueComplete();
                }

                protected void onQueueViewWillOpen() {
                }

                protected void onSessionRestart(com.disney.wdpro.queueit.h queueITEngine) {
                    Intrinsics.checkNotNullParameter(queueITEngine, "queueITEngine");
                    if (this.this$0.getActivity() != null) {
                        SearchFragment searchFragment = this.this$0;
                        try {
                            queueITEngine.e(searchFragment.getActivity());
                        } catch (com.disney.wdpro.queueit.i unused) {
                            Toast.makeText((Context) searchFragment.getActivity(), (CharSequence) "Please try again.", 1).show();
                        }
                    }
                }

                protected void onUserExited() {
                }

                protected void onWebViewClosed() {
                }
            }, queueItEngineOptions).e(getActivity());
        } catch (com.disney.wdpro.queueit.i e) {
            e.printStackTrace();
            Toast.makeText((Context) getActivity(), (CharSequence) "Please try again.", 1).show();
        }
    }

    private final void onAvailabilityErrorState(String errorMessage) {
        FragmentExtensionsKt.showBanner$default(this, errorMessage, getRefreshResultsBannerListener(), false, null, 12, null);
        hideSearchResultsLoader();
        clearSearchResults();
        getBinding().ivFilterButton.setVisibility(8);
    }

    private final void onDateSelectedState(final Calendar selectedCalendar, List<KTimeSliderItem> dineTimeList, boolean showAvailableTimesScreen, boolean showDinnerShowOptions) {
        com.disney.wdpro.support.dialog.c.e();
        KTimeSliderAdapter kTimeSliderAdapter = null;
        if (showAvailableTimesScreen) {
            this.showDinnerShowOptions = false;
            getBinding().flDineSearchPartySizeContainer.setVisibility(8);
            getBinding().flDineSearchCalendarContainer.setVisibility(8);
            getBinding().dineBookingSearchHorizontalScroll.llTimeContainer.setVisibility(8);
        } else if (showDinnerShowOptions) {
            dismissAndClearResultsForCriteriaChange();
            this.showDinnerShowOptions = true;
            getBinding().flDineSearchPartySizeContainer.setVisibility(0);
            getBinding().flDineSearchCalendarContainer.setVisibility(0);
            getBinding().layoutDinnerShow.getRoot().setVisibility(0);
            getBinding().dineBookingSearchHorizontalScroll.llTimeContainer.setVisibility(8);
            getBinding().layoutDinnerShow.seeAvailabilityButton.setEnabled(true);
            boolean z = com.disney.wdpro.support.calendar.d.a(Calendar.getInstance(), selectedCalendar) >= 14;
            getBinding().layoutDinnerShow.cbSignLanguage.setEnabled(z);
            getBinding().layoutDinnerShow.cbSignLanguage.setChecked(z && getBinding().layoutDinnerShow.cbSignLanguage.isChecked());
            if (z) {
                CheckBox checkBox = getBinding().layoutDinnerShow.cbSignLanguage;
                SpannableString spannableString = this.signLanguageAccessibility;
                if (spannableString == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("signLanguageAccessibility");
                    spannableString = null;
                }
                SpannableString spannableString2 = this.signLanguageAccessibilityInfo;
                if (spannableString2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("signLanguageAccessibilityInfo");
                    spannableString2 = null;
                }
                checkBox.setText(TextUtils.concat(spannableString, spannableString2));
            } else {
                String string = getString(R.string.dine_booking_search_sign_language);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                SpannableString spannableColoredText = StringExtensionsKt.getSpannableColoredText(string, R.color.h_grey, getContext());
                CheckBox checkBox2 = getBinding().layoutDinnerShow.cbSignLanguage;
                SpannableString spannableString3 = this.signLanguageAccessibilityInfo;
                if (spannableString3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("signLanguageAccessibilityInfo");
                    spannableString3 = null;
                }
                checkBox2.setText(TextUtils.concat(spannableColoredText, spannableString3));
            }
            DineSearchResultsAdapter dineSearchResultsAdapter = this.searchResultCardAdapter;
            if (dineSearchResultsAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchResultCardAdapter");
                dineSearchResultsAdapter = null;
            }
            dineSearchResultsAdapter.clearResults();
            RecyclerView recyclerView = getBinding().dineSearchResultsRecyclerView;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "dineSearchResultsRecyclerView");
            ViewExtensionsKt.setAsGone(recyclerView);
            getBinding().cpvDineSearchCalendar.post(new Runnable() { // from class: com.disney.wdpro.dine.mvvm.booking.search.c
                @Override // java.lang.Runnable
                public final void run() {
                    SearchFragment.onDateSelectedState$lambda$0(this.a, selectedCalendar);
                }
            });
            FrameLayout frameLayout = getBinding().dineBookingSearchHorizontalScroll.dineBookingSearchHorizontalScrollBottomSpace;
            frameLayout.setVisibility(0);
            frameLayout.getLayoutParams().height = getBinding().clDineSearchRootLayout.getHeight();
        } else {
            dismissAndClearResultsForCriteriaChange();
            this.showDinnerShowOptions = false;
            getBinding().flDineSearchPartySizeContainer.setVisibility(0);
            getBinding().flDineSearchCalendarContainer.setVisibility(0);
            getBinding().dineBookingSearchHorizontalScroll.llTimeContainer.setVisibility(0);
            getBinding().cpvDineSearchCalendar.post(new Runnable() { // from class: com.disney.wdpro.dine.mvvm.booking.search.d
                @Override // java.lang.Runnable
                public final void run() {
                    SearchFragment.onDateSelectedState$lambda$2(this.a, selectedCalendar);
                }
            });
            getBinding().dineBookingSearchHorizontalScroll.dineBookingSearchHorizontalScrollBottomSpace.getLayoutParams().height = getBinding().clDineSearchRootLayout.getHeight();
        }
        KTimeSliderAdapter kTimeSliderAdapter2 = this.timeSliderAdapter;
        if (kTimeSliderAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeSliderAdapter");
        } else {
            kTimeSliderAdapter = kTimeSliderAdapter2;
        }
        kTimeSliderAdapter.setItems(dineTimeList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDateSelectedState$lambda$0(SearchFragment searchFragment, Calendar calendar) {
        searchFragment.getBinding().cpvDineSearchCalendar.setSelectedDate(calendar);
        searchFragment.getBinding().dineBookingSearchHorizontalScroll.searchByTimeTitle.setVisibility(8);
        searchFragment.setScrollFlagsOnPartySizeWidgetContainer();
        searchFragment.setScrollFlagsOnCalendarWidgetContainer();
        searchFragment.scrollUpAppBarLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDateSelectedState$lambda$2(SearchFragment searchFragment, Calendar calendar) {
        searchFragment.getBinding().cpvDineSearchCalendar.setSelectedDate(calendar);
        searchFragment.setScrollFlagsOnPartySizeWidgetContainer();
        searchFragment.setScrollFlagsOnCalendarWidgetContainer();
        searchFragment.scrollUpAppBarLayout();
    }

    private final void onDeepLinkErrorState(String errorMessage) {
        FragmentExtensionsKt.showBanner$default(this, errorMessage, getRefreshResultsBannerListener(), true, null, 8, null);
        onLoadingMainState(Boolean.TRUE);
    }

    private final void onFetchProfileFailState() {
        enableInputWidgets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFilterIndicatorStateChanged(FilterIndicatorState filterIndicatorState) {
        if (filterIndicatorState instanceof FilterIndicatorState.Shown) {
            animateShowFilterButton();
            return;
        }
        if (filterIndicatorState instanceof FilterIndicatorState.Hidden) {
            animateHideFilterButton();
        } else if (filterIndicatorState instanceof FilterIndicatorState.Selected) {
            getBinding().ivFilterButton.setSelected(true);
        } else if (filterIndicatorState instanceof FilterIndicatorState.Unselected) {
            getBinding().ivFilterButton.setSelected(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFilterStateChanged(SearchFilterState filterState) {
        if (filterState instanceof SearchFilterState.FilterOpen) {
            LinearLayout linearLayout = getBinding().dineBookingSearchHorizontalScroll.llTimeContainer;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "llTimeContainer");
            ViewExtensionsKt.setAsGone(linearLayout);
            getDineSearchViewModel().onOpenFilter();
            return;
        }
        if (!(filterState instanceof SearchFilterState.FilterClose)) {
            if (filterState instanceof SearchFilterState.FilterApply) {
                getDineSearchViewModel().onApplyFilter(((SearchFilterState.FilterApply) filterState).getFilter());
                return;
            } else {
                if (filterState instanceof SearchFilterState.FilterClear) {
                    getDineSearchViewModel().onClearFilter();
                    return;
                }
                return;
            }
        }
        LinearLayout linearLayout2 = getBinding().dineBookingSearchHorizontalScroll.llTimeContainer;
        Intrinsics.checkNotNullExpressionValue(linearLayout2, "llTimeContainer");
        ViewExtensionsKt.setAsVisible(linearLayout2);
        getDineSearchViewModel().onCloseFilter();
        ImageView imageView = getBinding().ivFilterButton;
        Intrinsics.checkNotNullExpressionValue(imageView, "ivFilterButton");
        ViewExtensionsKt.sendAccessibilityFocusDelayed$default(imageView, 0L, 1, null);
    }

    private final void onFilteredResultsEmptyState(String message) {
        getBinding().tvDineSearchNoResultsFound.setText(message);
        getBinding().tvDineSearchNoResultsFound.setVisibility(this.showDinnerShowOptions ? 8 : 0);
        TextView textView = getBinding().tvDineSearchNoResultsFound;
        Intrinsics.checkNotNullExpressionValue(textView, "tvDineSearchNoResultsFound");
        ViewExtensionsKt.changeLinearLayoutGravity(textView, 8388611);
        DineSearchResultsAdapter dineSearchResultsAdapter = this.searchResultCardAdapter;
        if (dineSearchResultsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultCardAdapter");
            dineSearchResultsAdapter = null;
        }
        dineSearchResultsAdapter.clearResults();
    }

    private final void onFilteredResultsState(String titleHeader, List<SearchResultCardRecyclerModel> filteredResults, boolean isFiltered) {
        getBinding().ivFilterButton.setSelected(isFiltered);
        DineSearchResultsAdapter dineSearchResultsAdapter = this.searchResultCardAdapter;
        if (dineSearchResultsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultCardAdapter");
            dineSearchResultsAdapter = null;
        }
        dineSearchResultsAdapter.setSearchResults(titleHeader, filteredResults);
        getBinding().tvDineSearchNoResultsFound.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onHeaderTitleChanged(String title) {
        if (title == null) {
            getHeaderActions().updateTitle(getString(R.string.dine_booking_title));
        } else {
            getHeaderActions().updateTitle(title);
        }
    }

    private final void onHideWalkUpList() {
        FrameLayout frameLayout = getBinding().fragmentContainerWalkUpList;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "fragmentContainerWalkUpList");
        ViewExtensionsKt.setAsGone(frameLayout);
    }

    private final void onLoadingMainState(Boolean show) {
        if (show != null) {
            if (!show.booleanValue()) {
                getBinding().flBlockerView.getRoot().setVisibility(8);
                return;
            }
            getBinding().flBlockerView.getRoot().setVisibility(0);
            DineSearchResultsAdapter dineSearchResultsAdapter = this.searchResultCardAdapter;
            if (dineSearchResultsAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchResultCardAdapter");
                dineSearchResultsAdapter = null;
            }
            dineSearchResultsAdapter.clearResults();
        }
    }

    private final void onLoadingResultsState(FetchingAvailabilityInfo availabilityInfo, boolean showAvailableTimesScreen, boolean showDinnerShowOptions) {
        this.showDinnerShowOptions = showDinnerShowOptions;
        if (!showDinnerShowOptions) {
            if (!showAvailableTimesScreen) {
                collapseAppBarLayout();
            }
            showReservationView();
            getBinding().tvDineSearchNoResultsFound.setVisibility(8);
            TextView textView = getBinding().tvDineSearchNoResultsFound;
            Intrinsics.checkNotNullExpressionValue(textView, "tvDineSearchNoResultsFound");
            ViewExtensionsKt.changeLinearLayoutGravity(textView, 1);
            getBinding().ivFilterButton.setVisibility(8);
            com.disney.wdpro.support.dialog.c.e();
            showAvailabilityLoader(availabilityInfo);
            return;
        }
        NestedScrollView nestedScrollView = getBinding().progressBarContainer;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "progressBarContainer");
        ViewExtensionsKt.setAsGone(nestedScrollView);
        RecyclerView recyclerView = getBinding().dineSearchResultsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "dineSearchResultsRecyclerView");
        ViewExtensionsKt.setAsGone(recyclerView);
        TextView textView2 = getBinding().tvDineSearchNoResultsFound;
        Intrinsics.checkNotNullExpressionValue(textView2, "tvDineSearchNoResultsFound");
        ViewExtensionsKt.setAsGone(textView2);
        ImageView imageView = getBinding().ivFilterButton;
        Intrinsics.checkNotNullExpressionValue(imageView, "ivFilterButton");
        ViewExtensionsKt.setAsGone(imageView);
    }

    private final void onLoadingState(boolean isEnableInputWidgets) {
        getDineSearchViewModel().onLoadingState(isEnableInputWidgets);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLoginResult(Integer resultCode) {
        getDineSearchViewModel().onLoginResult(resultCode);
    }

    private final void onNoAvailabilityFoundState(String noAvailabilityMessage) {
        hideSearchResultsLoader();
        getBinding().tvDineSearchNoResultsFound.announceForAccessibility(noAvailabilityMessage);
        getBinding().tvDineSearchNoResultsFound.setText(noAvailabilityMessage);
        getBinding().tvDineSearchNoResultsFound.setVisibility(this.showDinnerShowOptions ? 8 : 0);
        TextView textView = getBinding().tvDineSearchNoResultsFound;
        Intrinsics.checkNotNullExpressionValue(textView, "tvDineSearchNoResultsFound");
        ViewExtensionsKt.changeLinearLayoutGravity(textView, 1);
        getBinding().ivFilterButton.setVisibility(8);
    }

    private final void onNoSchedulesFoundState(String noSchedulesMessage) {
        hideSearchResultsLoader();
        getBinding().tvDineSearchNoResultsFound.announceForAccessibility(noSchedulesMessage);
        getBinding().tvDineSearchNoResultsFound.setText(noSchedulesMessage);
        getBinding().tvDineSearchNoResultsFound.setVisibility(this.showDinnerShowOptions ? 8 : 0);
        TextView textView = getBinding().tvDineSearchNoResultsFound;
        Intrinsics.checkNotNullExpressionValue(textView, "tvDineSearchNoResultsFound");
        ViewExtensionsKt.changeLinearLayoutGravity(textView, 1);
        getBinding().ivFilterButton.setVisibility(8);
    }

    private final void onPartySizeChangedPreSearchState() {
        DisneyCalendarView disneyCalendarView = getBinding().cpvDineSearchCalendar;
        Intrinsics.checkNotNullExpressionValue(disneyCalendarView, "cpvDineSearchCalendar");
        ViewExtensionsKt.sendAccessibilityFocus(disneyCalendarView);
    }

    private final void onPartySizeSelectedState(int partySize) {
        getBinding().snpDineSearchPartySize.setValue(partySize);
        adjustScrollFlagsForPartySize();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getBinding().cpvDineSearchCalendar, (Property<DineDisneyCalendarView, Float>) View.ALPHA, 0.0f, 1.0f);
        objectAnimatorOfFloat.addListener(this.animatorListener);
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onQueueComplete() {
        this.shouldLoadPage = true;
        onLoadingMainState(Boolean.TRUE);
        getDineSearchViewModel().onQueueComplete();
    }

    private final void onResultTimeSelectedState() {
        disableInputWidgets();
        if (this._binding != null) {
            getBinding().ivFilterButton.setVisibility(8);
        }
        DineSearchResultsAdapter dineSearchResultsAdapter = this.searchResultCardAdapter;
        if (dineSearchResultsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultCardAdapter");
            dineSearchResultsAdapter = null;
        }
        dineSearchResultsAdapter.notifyDataSetChanged();
    }

    private final void onResultsFoundState(String titleHeader, List<SearchResultCardRecyclerModel> searchResultList) {
        if (this.showDinnerShowOptions) {
            return;
        }
        hideSearchResultsLoader();
        DineSearchResultsAdapter dineSearchResultsAdapter = this.searchResultCardAdapter;
        if (dineSearchResultsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultCardAdapter");
            dineSearchResultsAdapter = null;
        }
        dineSearchResultsAdapter.setSearchResults(titleHeader, searchResultList);
        setRecyclerScroll();
        getBinding().dineSearchResultsRecyclerView.announceForAccessibility(getString(R.string.dine_accessibility_dine_search_results_retrieved_text, new Object[]{Integer.valueOf(searchResultList.size())}));
        ImageView imageView = getBinding().ivFilterButton;
        Intrinsics.checkNotNullExpressionValue(imageView, "ivFilterButton");
        ViewExtensionsKt.sendAccessibilityEventDelayed$default(imageView, 8, 0L, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSearchStateChanged(SearchState searchState) {
        if (searchState instanceof SearchState.LoadingQueueIt) {
            initializeQueueIt();
            return;
        }
        if (searchState instanceof SearchState.LoadingMain) {
            onLoadingMainState(Boolean.TRUE);
            return;
        }
        if (searchState instanceof SearchState.StartSearch) {
            onStartSearchState((SearchState.StartSearch) searchState);
            return;
        }
        if (searchState instanceof SearchState.PartySizeSelected) {
            onPartySizeSelectedState(((SearchState.PartySizeSelected) searchState).getPartySize());
            return;
        }
        if (searchState instanceof SearchState.PartySizeChangedPreSearch) {
            onPartySizeChangedPreSearchState();
            return;
        }
        if (searchState instanceof SearchState.DateSelected) {
            SearchState.DateSelected dateSelected = (SearchState.DateSelected) searchState;
            onDateSelectedState(dateSelected.getSelectedCalendar(), dateSelected.getDineTimeList(), dateSelected.getShowAvailableTimesScreen(), dateSelected.getShowDinnerShowOptions());
            return;
        }
        if (searchState instanceof SearchState.LoadingResults) {
            SearchState.LoadingResults loadingResults = (SearchState.LoadingResults) searchState;
            onLoadingResultsState(loadingResults.getFetchingAvailabilityInfo(), loadingResults.getShowAvailableTimesScreen(), loadingResults.getShowDinnerShowOptions());
            return;
        }
        if (searchState instanceof SearchState.NoAvailabilityFound) {
            onNoAvailabilityFoundState(((SearchState.NoAvailabilityFound) searchState).getNoAvailabilityMessage());
            return;
        }
        if (searchState instanceof SearchState.NoSchedulesFound) {
            onNoSchedulesFoundState(((SearchState.NoSchedulesFound) searchState).getNoSchedulesMessage());
            return;
        }
        if (searchState instanceof SearchState.AvailabilityError) {
            onAvailabilityErrorState(((SearchState.AvailabilityError) searchState).getErrorMessage());
            return;
        }
        if (searchState instanceof SearchState.AvailabilitySuccess) {
            SearchState.AvailabilitySuccess availabilitySuccess = (SearchState.AvailabilitySuccess) searchState;
            onResultsFoundState(availabilitySuccess.getTitleHeader(), availabilitySuccess.getResults());
            return;
        }
        if (searchState instanceof SearchState.FilteredResults) {
            SearchState.FilteredResults filteredResults = (SearchState.FilteredResults) searchState;
            onFilteredResultsState(filteredResults.getTitleHeader(), filteredResults.getResults(), filteredResults.getIsFiltered());
            return;
        }
        if (searchState instanceof SearchState.FilteredResultsEmpty) {
            onFilteredResultsEmptyState(((SearchState.FilteredResultsEmpty) searchState).getMessage());
            return;
        }
        if (searchState instanceof SearchState.ResultTimeSelected) {
            onResultTimeSelectedState();
            return;
        }
        if (searchState instanceof SearchState.ServiceError) {
            SearchState.ServiceError serviceError = (SearchState.ServiceError) searchState;
            onServiceErrorState(serviceError.getErrorTitle(), serviceError.getErrorMessage());
            return;
        }
        if (searchState instanceof SearchState.FetchProfileFail) {
            onFetchProfileFailState();
            return;
        }
        if (searchState instanceof SearchState.ShowWalkUpList) {
            onShowWalkUpListState(((SearchState.ShowWalkUpList) searchState).getPartySize());
        } else if (searchState instanceof SearchState.HideWalkUpList) {
            onHideWalkUpList();
        } else if (searchState instanceof SearchState.DeepLinkError) {
            onDeepLinkErrorState(((SearchState.DeepLinkError) searchState).getErrorMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSearchWalkUpStateChanged(SearchWalkUpState searchWalkUpState) {
        if (searchWalkUpState instanceof SearchWalkUpState.InputWidgetsEnabled) {
            enableInputWidgets();
        } else if (searchWalkUpState instanceof SearchWalkUpState.InputWidgetsDisabled) {
            disableInputWidgets();
        }
    }

    private final void onServiceErrorState(String title, String message) {
        clearSearchResults();
        enableInputWidgets();
        FragmentExtensionsKt.showBanner$default(this, message, getRefreshResultsBannerListener(), false, title, 4, null);
    }

    private final void onShowWalkUpListState(int partySize) {
        collapseAppBarLayout();
        showWalkUpListView();
        getChildFragmentManager().r().v(R.id.fragment_container_walk_up_list, WalkUpSearchFragment.Companion.newInstance(partySize)).k();
    }

    private final void onStartSearchState(SearchState.StartSearch searchState) {
        enableInputWidgets();
        onLoadingMainState(Boolean.FALSE);
        setupCalendarView(searchState.getCalendarConfiguration());
        this.showDinnerShowOptions = false;
        if (searchState.getShowAvailableTimesScreen()) {
            getBinding().flDineSearchPartySizeContainer.setVisibility(8);
            getBinding().flDineSearchCalendarContainer.setVisibility(8);
            getBinding().dineBookingSearchHorizontalScroll.llTimeContainer.setVisibility(8);
        } else if (searchState.getShowDinnerShowOptions()) {
            this.showDinnerShowOptions = true;
            getBinding().dineSearchResultsRecyclerView.setVisibility(8);
            getBinding().dineBookingSearchHorizontalScroll.llTimeContainer.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(SearchFragment searchFragment, View view) {
        searchFragment.getDineActivityViewModel().onOpenFilter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(SearchFragment searchFragment, View view) {
        searchFragment.getDineSearchViewModel().navigateToDinnerShowAvailableTimes(searchFragment.getBinding().layoutDinnerShow.cbSignLanguage.isChecked(), searchFragment.getBinding().layoutDinnerShow.cbWheelChair.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onWalkUpStateChanged(WalkUpState walkUpState) {
        if (walkUpState instanceof WalkUpState.LoadingState) {
            onLoadingState(((WalkUpState.LoadingState) walkUpState).getIsEnableInputWidgets());
        } else if (walkUpState instanceof WalkUpState.ResultCardSelected) {
            onResultCardSelected(((WalkUpState.ResultCardSelected) walkUpState).getWalkUpSearchResult());
        }
    }

    private final void scrollToSelectedTime(int position) {
        WindowManager windowManager;
        LinearLayoutManager layoutManager = getBinding().dineBookingSearchHorizontalScroll.rvDineSearchTimeView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = layoutManager;
        androidx.fragment.app.r activity = getActivity();
        Display defaultDisplay = (activity == null || (windowManager = activity.getWindowManager()) == null) ? null : windowManager.getDefaultDisplay();
        Point point = new Point();
        if (defaultDisplay != null) {
            defaultDisplay.getSize(point);
        }
        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(position);
        if (viewFindViewByPosition == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getBinding().dineBookingSearchHorizontalScroll.rvDineSearchTimeView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i = point.x;
        int leftDecorationWidth = linearLayoutManager.getLeftDecorationWidth(viewFindViewByPosition);
        linearLayoutManager.scrollToPositionWithOffset(position, (((i - ((viewFindViewByPosition.getWidth() + leftDecorationWidth) + leftDecorationWidth)) - (getBinding().dineBookingSearchHorizontalScroll.rvDineSearchTimeView.getPaddingLeft() + getBinding().dineBookingSearchHorizontalScroll.rvDineSearchTimeView.getPaddingRight())) - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin)) / 2);
    }

    private final void scrollUpAppBarLayout() {
        int[] iArr = new int[2];
        getBinding().hrDineSearchPartySizeBottom.getLocationInWindow(iArr);
        int height = iArr[1] + getBinding().hrDineSearchPartySizeBottom.getHeight();
        ElasticAppBarLayout elasticAppBarLayout = getBinding().ablDineAppBar;
        Intrinsics.checkNotNullExpressionValue(elasticAppBarLayout, "ablDineAppBar");
        DisneyCalendarView disneyCalendarView = getBinding().cpvDineSearchCalendar;
        Intrinsics.checkNotNullExpressionValue(disneyCalendarView, "cpvDineSearchCalendar");
        CoordinatorLayout coordinatorLayout = getBinding().clDineSearchRootLayout;
        Intrinsics.checkNotNullExpressionValue(coordinatorLayout, "clDineSearchRootLayout");
        Animation scrollAppBarLayoutAnimation = new ScrollAppBarLayoutAnimation(elasticAppBarLayout, height, disneyCalendarView, coordinatorLayout);
        scrollAppBarLayoutAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchFragment.scrollUpAppBarLayout.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (SearchFragment.this._binding != null) {
                    if (SearchFragment.this.showDinnerShowOptions) {
                        TextView textView = SearchFragment.this.getBinding().layoutDinnerShow.tvAccessibilityOptions;
                        Intrinsics.checkNotNullExpressionValue(textView, "tvAccessibilityOptions");
                        ViewExtensionsKt.sendAccessibilityFocus(textView);
                    } else {
                        TextView textView2 = SearchFragment.this.getBinding().dineBookingSearchHorizontalScroll.searchByTimeTitle;
                        Intrinsics.checkNotNullExpressionValue(textView2, "searchByTimeTitle");
                        ViewExtensionsKt.sendAccessibilityFocus(textView2);
                    }
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }
        });
        getBinding().ablDineAppBar.startAnimation(scrollAppBarLayoutAnimation);
    }

    private final void setRecyclerScroll() {
        getBinding().dineSearchResultsRecyclerView.scrollToPosition(0);
        startTrackingResultsRecyclerViewScroll();
    }

    private final void setScrollFlagsOnCalendarWidgetContainer() {
        DineViewUtils.setAppBarLayoutChildScrollFlag(getBinding().flDineSearchCalendarContainer, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setScrollFlagsOnPartySizeWidgetContainer() {
        DineViewUtils.setAppBarLayoutChildScrollFlag(getBinding().flDineSearchPartySizeContainer, 1);
    }

    private final void setupCalendarView(com.disney.wdpro.support.calendar.configurations.g calendarConfiguration) {
        getBinding().cpvDineSearchCalendar.configure(calendarConfiguration);
        getBinding().cpvDineSearchCalendar.setOnDateSelectedListener(new DisneyCalendarView.e() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchFragment.setupCalendarView.1
            public boolean onDateSelected(Calendar selectedCalendar, n70.c calendarCategoryInformation) {
                if (selectedCalendar == null) {
                    return true;
                }
                SearchFragment.this.getDineSearchViewModel().onDateSelected(selectedCalendar);
                return true;
            }

            public void onNonSelectableDateTapped() {
            }

            public void onSelectionCleared() {
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View, com.disney.wdpro.dine.view.DineSearchStepperNumberPicker, com.disney.wdpro.dine.view.DineStepperNumberPicker, com.disney.wdpro.support.widget.StepperNumberPicker] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void setupPartySizeView() {
        ?? r0 = getBinding().snpDineSearchPartySize;
        r0.setDisplayText(getString(R.string.dine_party_size));
        r0.setDefaultValue(0);
        r0.setMaxValueSupported(20);
        r0.setMinValueSupported(1);
        r0.getDisplayText().setTextAlignment(2);
        r0.setMinusButtonClickListener(new StepperNumberPicker.b() { // from class: com.disney.wdpro.dine.mvvm.booking.search.h
            public final void onMinusButtonClicked() {
                SearchFragment.setupPartySizeView$lambda$0$0(this.a);
            }
        });
        r0.setPlusButtonClickListener(new StepperNumberPicker.c() { // from class: com.disney.wdpro.dine.mvvm.booking.search.i
            public final void onPlusButtonClicked() {
                SearchFragment.setupPartySizeView$lambda$0$1(this.a);
            }
        });
        View viewFindViewById = r0.findViewById(R.id.plus_button);
        if (viewFindViewById != null) {
            viewFindViewById.setAccessibilityDelegate(getAccessibilityDelegateToAnnounceText(R.string.dine_accessibility_party_size_plus));
        }
        View viewFindViewById2 = r0.findViewById(R.id.minus_button);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setAccessibilityDelegate(getAccessibilityDelegateToAnnounceText(R.string.dine_accessibility_party_size_minus));
        }
        this.partySizeCountDownTimer = new CountDownTimer() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchFragment.setupPartySizeView.2
            {
                super(1000L, SearchFragment.COUNTDOWN_INTERVAL);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                if (SearchFragment.this.getView() == null || SearchFragment.this.getBinding().snpDineSearchPartySize == null) {
                    return;
                }
                SearchFragment.this.getDineSearchViewModel().onPartySizeChanged(SearchFragment.this.getBinding().snpDineSearchPartySize.getValue());
            }

            @Override // android.os.CountDownTimer
            public void onTick(long tick) {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupPartySizeView$lambda$0$0(SearchFragment searchFragment) {
        CountDownTimer countDownTimer = searchFragment.partySizeCountDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partySizeCountDownTimer");
            countDownTimer = null;
        }
        searchFragment.startCountdownTimer(countDownTimer);
        searchFragment.getBinding().snpDineSearchPartySize.announceForAccessibility(searchFragment.getString(R.string.dine_accessibility_party_size_minus_button, new Object[]{Integer.valueOf(searchFragment.getBinding().snpDineSearchPartySize.getValue())}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupPartySizeView$lambda$0$1(SearchFragment searchFragment) {
        CountDownTimer countDownTimer = searchFragment.partySizeCountDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partySizeCountDownTimer");
            countDownTimer = null;
        }
        searchFragment.startCountdownTimer(countDownTimer);
        searchFragment.getBinding().snpDineSearchPartySize.announceForAccessibility(searchFragment.getString(R.string.dine_accessibility_party_size_plus_button, new Object[]{Integer.valueOf(searchFragment.getBinding().snpDineSearchPartySize.getValue())}));
    }

    private final void showAvailabilityLoader(FetchingAvailabilityInfo availabilityInfo) {
        FrameLayout frameLayout = getBinding().dineBookingSearchHorizontalScroll.dineBookingSearchHorizontalScrollBottomSpace;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "dineBookingSearchHorizontalScrollBottomSpace");
        ViewExtensionsKt.setAsGone(frameLayout);
        getBinding().progressBarContainer.setVisibility(0);
        updateAvailableTimesScreenScrollingState();
        getBinding().progressbarSearch.setMessage(availabilityInfo.getVisualMessage());
        getBinding().progressbarSearch.announceForAccessibility(availabilityInfo.getAccessibilityMessage());
        disableInputWidgets();
        getBinding().dineSearchResultsRecyclerView.setVisibility(8);
        clearSearchResults();
    }

    private final void showReservationView() {
        RecyclerView recyclerView = getBinding().dineSearchResultsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "dineSearchResultsRecyclerView");
        ViewExtensionsKt.setAsVisible(recyclerView);
        getDineSearchViewModel().hideWalkUpList();
    }

    private final void showWalkUpListView() {
        NestedScrollView nestedScrollView = getBinding().progressBarContainer;
        Intrinsics.checkNotNullExpressionValue(nestedScrollView, "progressBarContainer");
        ViewExtensionsKt.setAsGone(nestedScrollView);
        RecyclerView recyclerView = getBinding().dineSearchResultsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "dineSearchResultsRecyclerView");
        ViewExtensionsKt.setAsGone(recyclerView);
        TextView textView = getBinding().tvDineSearchNoResultsFound;
        Intrinsics.checkNotNullExpressionValue(textView, "tvDineSearchNoResultsFound");
        ViewExtensionsKt.setAsGone(textView);
        ImageView imageView = getBinding().ivFilterButton;
        Intrinsics.checkNotNullExpressionValue(imageView, "ivFilterButton");
        ViewExtensionsKt.setAsGone(imageView);
        FrameLayout frameLayout = getBinding().fragmentContainerWalkUpList;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "fragmentContainerWalkUpList");
        ViewExtensionsKt.setAsVisible(frameLayout);
        FrameLayout frameLayout2 = getBinding().dineBookingSearchHorizontalScroll.dineBookingSearchHorizontalScrollBottomSpace;
        Intrinsics.checkNotNullExpressionValue(frameLayout2, "dineBookingSearchHorizontalScrollBottomSpace");
        ViewExtensionsKt.setAsGone(frameLayout2);
    }

    private final void startCountdownTimer(CountDownTimer timer) {
        if (timer != null) {
            stopCountdownTimer(timer);
            timer.start();
        }
    }

    private final void startTrackingResultsRecyclerViewScroll() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        requireActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        final int i = displayMetrics.heightPixels;
        getBinding().ablDineAppBar.addOnOffsetChangedListener(new AppBarLayout.h() { // from class: com.disney.wdpro.dine.mvvm.booking.search.f
            public final void a(AppBarLayout appBarLayout, int i2) {
                SearchFragment.startTrackingResultsRecyclerViewScroll$lambda$0(this.a, i, appBarLayout, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startTrackingResultsRecyclerViewScroll$lambda$0(SearchFragment searchFragment, int i, AppBarLayout appBarLayout, int i2) {
        searchFragment.getDineSearchViewModel().onResultsScrollDetected(appBarLayout.getBottom() <= i);
    }

    private final void stopCountdownTimer(CountDownTimer timer) {
        if (timer != null) {
            timer.cancel();
        }
    }

    private final void updateAvailableTimesScreenScrollingState() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            getBinding().progressBarContainer.setNestedScrollingEnabled(!arguments.getBoolean(ARG_SHOW_AVAILABLE_TIMES_SCREEN));
        }
    }

    @NotNull
    public final com.disney.wdpro.analytics.k getAnalyticsHelper() {
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> getCommonActivityViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar = this.commonActivityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("commonActivityViewModelFactory");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<DineSearchActivityViewModel> getDineActivityViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<DineSearchActivityViewModel> kVar = this.dineActivityViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dineActivityViewModelFactory");
        return null;
    }

    @NotNull
    public final HeaderActions getHeaderActions() {
        HeaderActions headerActions = this.headerActions;
        if (headerActions != null) {
            return headerActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    @NotNull
    public final RemoteConfiguration getRemoteConfiguration() {
        RemoteConfiguration remoteConfiguration = this.remoteConfiguration;
        if (remoteConfiguration != null) {
            return remoteConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<SearchViewModel> getSearchViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<SearchViewModel> kVar = this.searchViewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("searchViewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        SingleLiveEventMediator<SearchState> searchStateLiveData$dine_ui_release = getDineSearchViewModel().getSearchStateLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, searchStateLiveData$dine_ui_release);
        searchStateLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchFragment$onActivityCreated$$inlined$reObserve$1
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onSearchStateChanged((SearchState) t);
            }
        });
        r0<String> facilityNameLiveData$dine_ui_release = getDineSearchViewModel().getFacilityNameLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, facilityNameLiveData$dine_ui_release);
        facilityNameLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchFragment$onActivityCreated$$inlined$reObserve$2
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onHeaderTitleChanged((String) t);
            }
        });
        com.disney.wdpro.commons.livedata.b<FilterIndicatorState> filterIndicatorLiveData$dine_ui_release = getDineSearchViewModel().getFilterIndicatorLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, filterIndicatorLiveData$dine_ui_release);
        filterIndicatorLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchFragment$onActivityCreated$$inlined$reObserve$3
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onFilterIndicatorStateChanged((FilterIndicatorState) t);
            }
        });
        com.disney.wdpro.commons.livedata.b<SearchWalkUpState> searchWalkUpStateLiveData$dine_ui_release = getDineSearchViewModel().getSearchWalkUpStateLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, searchWalkUpStateLiveData$dine_ui_release);
        searchWalkUpStateLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchFragment$onActivityCreated$$inlined$reObserve$4
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onSearchWalkUpStateChanged((SearchWalkUpState) t);
            }
        });
        r0<SearchFilterState> filterStateLiveData$dine_ui_release = getDineActivityViewModel().getFilterStateLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, filterStateLiveData$dine_ui_release);
        filterStateLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchFragment$onActivityCreated$$inlined$reObserve$5
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onFilterStateChanged((SearchFilterState) t);
            }
        });
        r0<WalkUpState> walkUpStateLiveData$dine_ui_release = getDineActivityViewModel().getWalkUpStateLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, walkUpStateLiveData$dine_ui_release);
        walkUpStateLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchFragment$onActivityCreated$$inlined$reObserve$6
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onWalkUpStateChanged((WalkUpState) t);
            }
        });
        m0<Integer> loginResultLiveData$dine_ui_release = getCommonActivityViewModel().getLoginResultLiveData$dine_ui_release();
        ViewModelExtKt.unObserve(this, loginResultLiveData$dine_ui_release);
        loginResultLiveData$dine_ui_release.observe(this, new s0() { // from class: com.disney.wdpro.dine.mvvm.booking.search.SearchFragment$onActivityCreated$$inlined$reObserve$7
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) {
                this.$receiver$inlined.onLoginResult((Integer) t);
            }
        });
        setupPartySizeView();
        initShowFilterAnimSet();
        initHideFilterAnimSet();
        if (savedInstanceState != null) {
            getDineSearchViewModel().onRestore$dine_ui_release(savedInstanceState);
            if (savedInstanceState.containsKey(SearchViewModel.PARTY_SIZE_KEY)) {
                getBinding().snpDineSearchPartySize.setValue(savedInstanceState.getInt(SearchViewModel.PARTY_SIZE_KEY));
                return;
            }
            return;
        }
        SearchViewModel dineSearchViewModel = getDineSearchViewModel();
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(ARG_FACILITY_ID) : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString(ARG_PARTY_SIZE) : null;
        Bundle arguments3 = getArguments();
        String string3 = arguments3 != null ? arguments3.getString(ARG_DATE) : null;
        Bundle arguments4 = getArguments();
        String string4 = arguments4 != null ? arguments4.getString(ARG_COMPLETION_DEEP_LINK) : null;
        Bundle arguments5 = getArguments();
        Serializable serializable = arguments5 != null ? arguments5.getSerializable(ARG_DINE_TIME) : null;
        DineTime dineTime = serializable instanceof DineTime ? (DineTime) serializable : null;
        Bundle arguments6 = getArguments();
        Boolean boolValueOf = arguments6 != null ? Boolean.valueOf(arguments6.getBoolean(ARG_IS_DEEP_LINK)) : null;
        Bundle arguments7 = getArguments();
        Boolean boolValueOf2 = arguments7 != null ? Boolean.valueOf(arguments7.getBoolean(ARG_SHOW_AVAILABLE_TIMES_SCREEN)) : null;
        Bundle arguments8 = getArguments();
        Boolean boolValueOf3 = arguments8 != null ? Boolean.valueOf(arguments8.getBoolean(ARG_REQUEST_SIGN_LANGUAGE)) : null;
        Bundle arguments9 = getArguments();
        dineSearchViewModel.startFlow(string, string2, string3, string4, dineTime, boolValueOf, boolValueOf2, boolValueOf3, arguments9 != null ? Boolean.valueOf(arguments9.getBoolean(ARG_REQUEST_WHEELCHAIR)) : null);
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getLifecycle().a(getDineSearchViewModel());
        this.timeSliderAdapter = new KTimeSliderAdapter(this);
        this.searchResultCardAdapter = new DineSearchResultsAdapter(this);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentDineBookingSearchBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    @Override // com.disney.wdpro.commons.f
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // com.disney.wdpro.commons.f
    public void onPause() {
        CountDownTimer countDownTimer = this.partySizeCountDownTimer;
        if (countDownTimer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("partySizeCountDownTimer");
            countDownTimer = null;
        }
        stopCountdownTimer(countDownTimer);
        super.onPause();
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardDA.ActionListener
    public void onResultCardSelected(@NotNull SearchResultCardRecyclerModel selectedResult, @Nullable WaitTimeStatus waitTimeStatus, int position) {
        Intrinsics.checkNotNullParameter(selectedResult, "selectedResult");
        getDineSearchViewModel().onResultCardSelected(selectedResult, position);
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardDA.ActionListener
    public void onResultTimeSelected(@Nullable ExplorerDiningProduct product, @NotNull SearchResultTimeModel searchResultTimeModel, @NotNull SearchResultCardRecyclerModel selectedResult, int position) {
        Intrinsics.checkNotNullParameter(searchResultTimeModel, "searchResultTimeModel");
        Intrinsics.checkNotNullParameter(selectedResult, "selectedResult");
        SearchViewModel dineSearchViewModel = getDineSearchViewModel();
        DineSearchResultsAdapter dineSearchResultsAdapter = this.searchResultCardAdapter;
        if (dineSearchResultsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultCardAdapter");
            dineSearchResultsAdapter = null;
        }
        dineSearchViewModel.onResultTimeSelected(product, searchResultTimeModel, selectedResult, dineSearchResultsAdapter.getSearchResultList(), position);
    }

    @Override // com.disney.wdpro.commons.f
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        getDineSearchViewModel().onSaveInstance$dine_ui_release(outState);
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.adapter.KTimeSliderAdapter.OnTimeSelectedListener
    public void onTimeSelected(int adapterPosition, @NotNull KTimeSliderItem timeItem) {
        Intrinsics.checkNotNullParameter(timeItem, "timeItem");
        scrollToSelectedTime(adapterPosition);
        getDineSearchViewModel().onTimeSelected(timeItem);
    }

    @Override // com.disney.wdpro.dine.mvvm.booking.adapter.SearchResultCardDA.ActionListener
    public void onViewAvailableOptionsSelected(@NotNull SearchResultCardRecyclerModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        getDineSearchViewModel().onViewAvailableOptionsSelected(item);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = getBinding().cpvDineSearchCalendar.findViewById(R.id.calendar_header);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.calendarHeaderView = viewFindViewById;
        RecyclerView recyclerView = getBinding().dineBookingSearchHorizontalScroll.rvDineSearchTimeView;
        KTimeSliderAdapter kTimeSliderAdapter = this.timeSliderAdapter;
        SpannableString spannableString = null;
        if (kTimeSliderAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timeSliderAdapter");
            kTimeSliderAdapter = null;
        }
        recyclerView.setAdapter(kTimeSliderAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.addItemDecoration(new SimpleDividerItemDecoration(recyclerView.getResources().getDimensionPixelSize(R.dimen.dine_modify_reservation_time_separator)));
        RecyclerView recyclerView2 = getBinding().dineSearchResultsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView2, "dineSearchResultsRecyclerView");
        DineSearchResultsAdapter dineSearchResultsAdapter = this.searchResultCardAdapter;
        if (dineSearchResultsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchResultCardAdapter");
            dineSearchResultsAdapter = null;
        }
        recyclerView2.setAdapter(dineSearchResultsAdapter);
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
        getBinding().ivFilterButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.search.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SearchFragment.onViewCreated$lambda$2(this.a, view2);
            }
        });
        getBinding().layoutDinnerShow.seeAvailabilityButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dine.mvvm.booking.search.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SearchFragment.onViewCreated$lambda$3(this.a, view2);
            }
        });
        String string = getString(R.string.dine_booking_search_sign_language);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.signLanguageAccessibility = StringExtensionsKt.getSpannableColoredText(string, R.color.sb_native_blue, getContext());
        String string2 = getString(R.string.dine_booking_search_sign_language_note);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.signLanguageAccessibilityInfo = StringExtensionsKt.getSpannableColoredText(string2, R.color.sb_native_blue, getContext());
        CheckBox checkBox = getBinding().layoutDinnerShow.cbSignLanguage;
        SpannableString spannableString2 = this.signLanguageAccessibility;
        if (spannableString2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signLanguageAccessibility");
            spannableString2 = null;
        }
        SpannableString spannableString3 = this.signLanguageAccessibilityInfo;
        if (spannableString3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("signLanguageAccessibilityInfo");
        } else {
            spannableString = spannableString3;
        }
        checkBox.setText(TextUtils.concat(spannableString2, spannableString));
        CheckBox checkBox2 = getBinding().layoutDinnerShow.cbWheelChair;
        Intrinsics.checkNotNullExpressionValue(checkBox2, "cbWheelChair");
        CheckBoxExtensionsKt.applyDisneyStyle(checkBox2);
    }

    public final void setAnalyticsHelper(@NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.analyticsHelper = kVar;
    }

    public final void setCommonActivityViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<CommonActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.commonActivityViewModelFactory = kVar;
    }

    public final void setDineActivityViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<DineSearchActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.dineActivityViewModelFactory = kVar;
    }

    public final void setHeaderActions(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }

    public final void setRemoteConfiguration(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<set-?>");
        this.remoteConfiguration = remoteConfiguration;
    }

    public final void setSearchViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<SearchViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.searchViewModelFactory = kVar;
    }

    private final void onResultCardSelected(WalkUpSearchResultDA.Model walkUpSearchResult) {
        getDineSearchViewModel().onResultCardSelected(walkUpSearchResult);
    }
}
