package com.disney.wdpro.eservices_ui.resort.detail;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.j0;
import androidx.lifecycle.d0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.databinding.FragmentResortBinding;
import com.disney.wdpro.eservices_ui.olci.utils.QRValidationUtils;
import com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider;
import com.disney.wdpro.eservices_ui.resort.dto.Color;
import com.disney.wdpro.eservices_ui.resort.dto.FacilityDetails;
import com.disney.wdpro.eservices_ui.resort.dto.FlippersColors;
import com.disney.wdpro.eservices_ui.resort.mvp.model.ResortReservationModel;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.OnErrorListener;
import com.disney.wdpro.eservices_ui.resort.ui.views.ResortContentPager;
import com.disney.wdpro.eservices_ui.resort.utils.DatesUtilsKt;
import com.disney.wdpro.eservices_ui.resort.utils.ValidationUtilsKt;
import com.disney.wdpro.facilityui.manager.k;
import com.disney.wdpro.facilityui.o2;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import com.looksery.sdk.touch.Gestures;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import io.flutter.FlutterInjector;
import io.flutter.embedding.android.FlutterView;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineCache;
import io.flutter.embedding.engine.dart.DartExecutor;
import io.flutter.embedding.engine.loader.FlutterLoader;
import io.flutter.embedding.engine.systemchannels.LifecycleChannel;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u0000 \u0087\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0002\u0087\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0012¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0012¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\tH\u0012¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0012¢\u0006\u0004\b\u0011\u0010\u0012J-\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0010H\u0012¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0012¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010 H\u0012¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010#H\u0012¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\tH\u0012¢\u0006\u0004\b&\u0010\u0006J\u0019\u0010(\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0010H\u0012¢\u0006\u0004\b(\u0010\u001dJ\u000f\u0010)\u001a\u00020\tH\u0012¢\u0006\u0004\b)\u0010\u0006J!\u0010.\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010-\u001a\u00020,H\u0012¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\tH\u0012¢\u0006\u0004\b0\u0010\u0006J\u0017\u00103\u001a\u00020\t2\u0006\u00102\u001a\u000201H\u0012¢\u0006\u0004\b3\u00104J!\u00107\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u00020\u0015H\u0012¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\tH\u0012¢\u0006\u0004\b9\u0010\u0006J\u0017\u0010;\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u0015H\u0012¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u0015H\u0012¢\u0006\u0004\b=\u0010<J\u0017\u0010>\u001a\u00020\t2\u0006\u0010:\u001a\u00020\u0015H\u0012¢\u0006\u0004\b>\u0010<J\u0017\u0010A\u001a\u00020\u00022\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\tH\u0016¢\u0006\u0004\bC\u0010\u0006J-\u0010J\u001a\u0004\u0018\u0001052\u0006\u0010E\u001a\u00020D2\b\u0010G\u001a\u0004\u0018\u00010F2\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bJ\u0010KJ!\u0010L\u001a\u00020\t2\u0006\u0010\b\u001a\u0002052\b\u0010I\u001a\u0004\u0018\u00010HH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\tH\u0016¢\u0006\u0004\bN\u0010\u0006J\u000f\u0010O\u001a\u00020\tH\u0016¢\u0006\u0004\bO\u0010\u0006J\u000f\u0010P\u001a\u00020\tH\u0016¢\u0006\u0004\bP\u0010\u0006J\u000f\u0010Q\u001a\u00020\tH\u0016¢\u0006\u0004\bQ\u0010\u0006J\u0017\u0010T\u001a\u00020\t2\u0006\u0010S\u001a\u00020RH\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0010H\u0016¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\u0015H\u0016¢\u0006\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0016@\u0016X\u0097.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010l\u001a\u0004\u0018\u00010k8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010o\u001a\u00020n8\u0012@\u0012X\u0092.¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010q\u001a\u00020n8\u0012@\u0012X\u0092.¢\u0006\u0006\n\u0004\bq\u0010pR\u0018\u0010s\u001a\u0004\u0018\u00010r8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0018\u0010v\u001a\u0004\u0018\u00010u8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010y\u001a\u0004\u0018\u00010x8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010|\u001a\u0004\u0018\u00010{8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0018\u00102\u001a\u0004\u0018\u0001018\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b2\u0010~R\u001b\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f8\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0019\u0010\u0085\u0001\u001a\u00020\u00158\u0012@\u0012X\u0092\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001¨\u0006\u0088\u0001"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailFragment;", "Lcom/disney/wdpro/commons/viewmodels/b;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel;", "Landroidx/lifecycle/d0;", "Lbn/a;", "<init>", "()V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "view", "", "initializeFlutterEngine", "(Landroidx/constraintlayout/widget/ConstraintLayout;)V", "loadMethodChannelListener", "loadObservers", "Ljava/util/Date;", "date", "", "transformToLocaleDate", "(Ljava/util/Date;)Ljava/lang/String;", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$CountdownStates$OnSuccess;", "state", "", "validateDateTime", "", "", "createLoadedStateMap", "(Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$CountdownStates$OnSuccess;Z)Ljava/util/Map;", "resortImageUrl", "showResortImage", "(Ljava/lang/String;)V", "validateCountdownMap", "(Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$CountdownStates$OnSuccess;)V", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$CountdownStates;", "handleCountdownStateChange", "(Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$CountdownStates;)V", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ResortStates;", "handleStateChange", "(Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel$ResortStates;)V", "restoreResortDetailLayoutIfMapDismissed", "imageUrl", "loadResortImage", "loadResortImageWithError", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resortReservationModel", "", "tabSelected", "populateScreen", "(Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;I)V", "setupTabLayout", "Lcom/google/android/material/tabs/TabLayout;", "tabLayout", "setTabSelectedListener", "(Lcom/google/android/material/tabs/TabLayout;)V", "Landroid/view/View;", "clickable", "setParentClickable", "(Landroid/view/View;Z)V", "showMap", "expanded", "expandAppBarLayout", "(Z)V", "expandResortImage", "expandTabLayout", "Landroidx/lifecycle/u1$c;", "factory", "getOrCreateViewModel", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailViewModel;", "injectThis", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onResume", "restoreLayoutAfterMapDismissed", "onPause", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "onBackPressed", "()Z", "Lcom/disney/wdpro/facilityui/manager/k;", "facetCategoryConfig", "Lcom/disney/wdpro/facilityui/manager/k;", "getFacetCategoryConfig", "()Lcom/disney/wdpro/facilityui/manager/k;", "setFacetCategoryConfig", "(Lcom/disney/wdpro/facilityui/manager/k;)V", "Lcom/disney/wdpro/eservices_ui/olci/utils/QRValidationUtils;", "qrValidationUtils", "Lcom/disney/wdpro/eservices_ui/olci/utils/QRValidationUtils;", "getQrValidationUtils", "()Lcom/disney/wdpro/eservices_ui/olci/utils/QRValidationUtils;", "setQrValidationUtils", "(Lcom/disney/wdpro/eservices_ui/olci/utils/QRValidationUtils;)V", "Lio/flutter/embedding/android/FlutterView;", "flutterView", "Lio/flutter/embedding/android/FlutterView;", "Lio/flutter/embedding/engine/FlutterEngine;", "flutterEngine", "Lio/flutter/embedding/engine/FlutterEngine;", "Lio/flutter/plugin/common/MethodChannel;", "methodChannel", "Lio/flutter/plugin/common/MethodChannel;", "countdownMethodChannel", "Landroid/widget/ImageView;", "resortImage", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "resortImageTextView", "Landroid/widget/TextView;", "Lcom/disney/wdpro/eservices_ui/resort/ui/views/ResortContentPager;", "resortContentPager", "Lcom/disney/wdpro/eservices_ui/resort/ui/views/ResortContentPager;", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "Lcom/google/android/material/appbar/AppBarLayout;", "Lcom/google/android/material/tabs/TabLayout;", "Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/OnErrorListener;", "onErrorListener", "Lcom/disney/wdpro/eservices_ui/resort/ui/fragments/listeners/OnErrorListener;", "Lcom/disney/wdpro/eservices_ui/databinding/FragmentResortBinding;", "binding", "Lcom/disney/wdpro/eservices_ui/databinding/FragmentResortBinding;", "updateCheckoutClicked", "Z", "Companion", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortDetailFragment.kt\ncom/disney/wdpro/eservices_ui/resort/detail/ResortDetailFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,565:1\n1#2:566\n*E\n"})
public class ResortDetailFragment extends com.disney.wdpro.commons.viewmodels.b<ResortDetailViewModel> implements d0, bn.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String E_SERVICES_ENTRY_POINT = "eServices";

    @NotNull
    public static final String E_SERVICES_METHOD_CHANNEL = "com.disney.flutter.eServices";
    private static final long FOCUS_DELAY = 100;

    @NotNull
    public static final String LOAD_COUNTDOWN_VIEW = "countdown";

    @NotNull
    public static final String LOAD_STATE_METHOD = "loadState";

    @NotNull
    public static final String METHOD_CHANNEL_NAME = "com.disney.countdown.channel";

    @NotNull
    public static final String RESORT_DETAIL = "resort_detail";

    @NotNull
    public static final String RESORT_DETAIL_SHOW_LOADER = "resort_detail_show_loader";

    @NotNull
    public static final String RESORT_RESERVATION_MODEL_PARAM = "resort_reservation_model_param";

    @NotNull
    public static final String RESORT_RESERVATION_NUMBER_PARAM = "resort_reservation_number_param";

    @NotNull
    public static final String RESORT_RESERVATION_PRIORITIZATION = "resort_reservation_prioritization";

    @NotNull
    private static final String TAG;

    @Nullable
    private AppBarLayout appBarLayout;

    @Nullable
    private FragmentResortBinding binding;
    private MethodChannel countdownMethodChannel;

    @Inject
    public k facetCategoryConfig;

    @Nullable
    private FlutterEngine flutterEngine;

    @Nullable
    private FlutterView flutterView;
    private MethodChannel methodChannel;

    @Nullable
    private OnErrorListener onErrorListener;

    @Inject
    public QRValidationUtils qrValidationUtils;

    @Nullable
    private ResortContentPager resortContentPager;

    @Nullable
    private ImageView resortImage;

    @Nullable
    private TextView resortImageTextView;

    @Nullable
    private TabLayout tabLayout;
    private boolean updateCheckoutClicked;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0017\u001a\u00020\u0018H\u0007J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\u0011\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailFragment$Companion;", "", "<init>", "()V", "RESORT_RESERVATION_MODEL_PARAM", "", "RESORT_RESERVATION_NUMBER_PARAM", "RESORT_RESERVATION_PRIORITIZATION", "RESORT_DETAIL", "RESORT_DETAIL_SHOW_LOADER", "LOAD_STATE_METHOD", "LOAD_COUNTDOWN_VIEW", "METHOD_CHANNEL_NAME", "E_SERVICES_METHOD_CHANNEL", "E_SERVICES_ENTRY_POINT", "FOCUS_DELAY", "", "TAG", "getTAG", "()Ljava/lang/String;", "newInstance", "Lcom/disney/wdpro/eservices_ui/resort/detail/ResortDetailFragment;", "reservationNumber", "reservationPrioritization", "", "resortReservationModel", "Lcom/disney/wdpro/eservices_ui/resort/mvp/model/ResortReservationModel;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getTAG() {
            return ResortDetailFragment.TAG;
        }

        @JvmStatic
        @NotNull
        public final ResortDetailFragment newInstance(@Nullable String reservationNumber, boolean reservationPrioritization) {
            ResortDetailFragment resortDetailFragment = new ResortDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putString(ResortDetailFragment.RESORT_RESERVATION_NUMBER_PARAM, reservationNumber);
            bundle.putBoolean("resort_reservation_prioritization", reservationPrioritization);
            resortDetailFragment.setArguments(bundle);
            return resortDetailFragment;
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final ResortDetailFragment newInstance(@Nullable ResortReservationModel resortReservationModel) {
            ResortDetailFragment resortDetailFragment = new ResortDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable(ResortDetailFragment.RESORT_RESERVATION_MODEL_PARAM, resortReservationModel);
            resortDetailFragment.setArguments(bundle);
            return resortDetailFragment;
        }
    }

    static {
        String simpleName = ResortDetailFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    private Map<String, Object> createLoadedStateMap(ResortDetailViewModel.CountdownStates.OnSuccess state, boolean validateDateTime) {
        Color hinge;
        FlippersColors flippersColors;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (validateDateTime) {
            if (getQrValidationUtils().isFutureDayOfReservation(state.getStartDateTime()) && !getQrValidationUtils().isTomorrowReservation(state.getStartDateTime())) {
                Date startDateTime = state.getStartDateTime();
                Intrinsics.checkNotNull(startDateTime);
                linkedHashMap.put("dateTime", transformToLocaleDate(startDateTime));
            }
            Calendar calendar = Calendar.getInstance();
            Date startDateTime2 = state.getStartDateTime();
            Intrinsics.checkNotNull(startDateTime2);
            calendar.setTime(startDateTime2);
            Intrinsics.checkNotNullExpressionValue(calendar, "apply(...)");
            Calendar calendar2 = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance(...)");
            linkedHashMap.put("countdownMessage", DatesUtilsKt.isEqualTo(calendar, calendar2) ? state.getCountdownModel().getArrivalDayMessage() : state.getCountdownModel().getPreArrivalDayMessage());
        } else {
            long jCalculateDifferenceInDays = getQrValidationUtils().calculateDifferenceInDays(state.getStartDateTime());
            linkedHashMap.put("daysCount", Long.valueOf(jCalculateDifferenceInDays));
            linkedHashMap.put("daysMessage", state.getCountdownModel().getDaysMessage());
            linkedHashMap.put("validateDateTime", Boolean.FALSE);
            linkedHashMap.put("countdownMessage", jCalculateDifferenceInDays <= 0 ? state.getCountdownModel().getArrivalDayMessage() : state.getCountdownModel().getPreArrivalDayMessage());
        }
        FacilityDetails facility = state.getFacility();
        if ((facility != null ? facility.getBackgroundImage() : null) != null) {
            linkedHashMap.put("backgroundImage", state.getFacility().getBackgroundImage().getSrc());
        }
        FacilityDetails facility2 = state.getFacility();
        if ((facility2 != null ? facility2.getBackgroundColor() : null) != null) {
            linkedHashMap.put("backgroundColor", state.getFacility().getBackgroundColor());
        }
        FacilityDetails facility3 = state.getFacility();
        if ((facility3 != null ? facility3.getLottie() : null) != null) {
            linkedHashMap.put("lottie", state.getFacility().getLottie().toMap());
        }
        FacilityDetails facility4 = state.getFacility();
        linkedHashMap.put("flipperAlignment", facility4 != null ? facility4.getFlipperAlignment() : null);
        FacilityDetails facility5 = state.getFacility();
        linkedHashMap.put("flippersColor", (facility5 == null || (flippersColors = facility5.getFlippersColors()) == null) ? null : flippersColors.toMap());
        FacilityDetails facility6 = state.getFacility();
        linkedHashMap.put("hinge", (facility6 == null || (hinge = facility6.getHinge()) == null) ? null : hinge.toMap());
        FacilityDetails facility7 = state.getFacility();
        if ((facility7 != null ? facility7.getFlipperBoxBackgroundImage() : null) != null) {
            linkedHashMap.put("flipperBoxBackgroundImage", state.getFacility().getFlipperBoxBackgroundImage().getSrc());
        }
        FacilityDetails facility8 = state.getFacility();
        if ((facility8 != null ? facility8.getFlipperBoxPadding() : null) != null) {
            linkedHashMap.put("flipperBoxPadding", state.getFacility().getFlipperBoxPadding().toMap());
            return linkedHashMap;
        }
        linkedHashMap.put("flipperBoxPadding", MapsKt.mapOf(new Pair[]{TuplesKt.to("left", "15.0"), TuplesKt.to("top", "27.0")}));
        return linkedHashMap;
    }

    private void expandAppBarLayout(boolean expanded) {
        expandResortImage(expanded);
        expandTabLayout(!expanded);
    }

    private void expandResortImage(boolean expanded) {
        AppBarLayout appBarLayout = this.appBarLayout;
        if (appBarLayout != null) {
            appBarLayout.setExpanded(expanded, false);
        }
    }

    private void expandTabLayout(boolean expanded) {
        TabLayout tabLayout = this.tabLayout;
        if (tabLayout != null) {
            tabLayout.setVisibility(expanded ? 0 : 8);
        }
    }

    private void handleCountdownStateChange(ResortDetailViewModel.CountdownStates state) {
        if (!(state instanceof ResortDetailViewModel.CountdownStates.OnSuccess)) {
            if (state instanceof ResortDetailViewModel.CountdownStates.OnError) {
                showResortImage(((ResortDetailViewModel.CountdownStates.OnError) state).getResortImageUrl());
                return;
            }
            return;
        }
        ResortDetailViewModel.CountdownStates.OnSuccess onSuccess = (ResortDetailViewModel.CountdownStates.OnSuccess) state;
        if (!onSuccess.getCountdownModel().getCountdownEnabled()) {
            showResortImage(onSuccess.getResortImageUrl());
        } else if (onSuccess.getIsOnGoingReservation() || (onSuccess.getShouldShowFacility() && onSuccess.getFacility() != null)) {
            showResortImage(onSuccess.getResortImageUrl());
        } else {
            validateCountdownMap(onSuccess);
        }
    }

    private void handleStateChange(ResortDetailViewModel.ResortStates state) {
        if (state instanceof ResortDetailViewModel.ResortStates.LoadedState) {
            ResortDetailViewModel.ResortStates.LoadedState loadedState = (ResortDetailViewModel.ResortStates.LoadedState) state;
            populateScreen(loadedState.getReservationModel(), loadedState.getTabSelectedIndex());
        } else if (state instanceof ResortDetailViewModel.ResortStates.OnShowMapView) {
            showMap();
        }
    }

    private void initializeFlutterEngine(ConstraintLayout view) {
        FlutterLoader flutterLoader = FlutterInjector.instance().flutterLoader();
        Intrinsics.checkNotNullExpressionValue(flutterLoader, "flutterLoader(...)");
        Context context = view != null ? view.getContext() : null;
        Intrinsics.checkNotNull(context);
        FlutterEngine flutterEngine = new FlutterEngine(context);
        flutterEngine.getLifecycleChannel().appIsResumed();
        flutterEngine.getDartExecutor().executeDartEntrypoint(new DartExecutor.DartEntrypoint(flutterLoader.findAppBundlePath(), E_SERVICES_ENTRY_POINT));
        this.methodChannel = new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), E_SERVICES_METHOD_CHANNEL);
        this.countdownMethodChannel = new MethodChannel(flutterEngine.getDartExecutor().getBinaryMessenger(), METHOD_CHANNEL_NAME);
        FlutterEngineCache.getInstance().put("engine_id", flutterEngine);
        MethodChannel methodChannel = this.methodChannel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("methodChannel");
            methodChannel = null;
        }
        methodChannel.invokeMethod(LOAD_COUNTDOWN_VIEW, (Object) null);
        this.flutterEngine = FlutterEngineCache.getInstance().get("engine_id");
    }

    private void loadMethodChannelListener() {
        MethodChannel methodChannel = this.countdownMethodChannel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countdownMethodChannel");
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: com.disney.wdpro.eservices_ui.resort.detail.c
            public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
                ResortDetailFragment.loadMethodChannelListener$lambda$0(this.a, methodCall, result);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadMethodChannelListener$lambda$0(ResortDetailFragment resortDetailFragment, MethodCall methodCall, MethodChannel.Result result) {
        Intrinsics.checkNotNullParameter(methodCall, "call");
        Intrinsics.checkNotNullParameter(result, "result");
        ResortDetailViewModel resortDetailViewModel = (ResortDetailViewModel) resortDetailFragment.getViewModel();
        String str = methodCall.method;
        Intrinsics.checkNotNullExpressionValue(str, "method");
        resortDetailViewModel.logCountdownClockErrorEvents(str, methodCall.arguments);
        result.success(Boolean.TRUE);
    }

    private void loadObservers() {
        ((ResortDetailViewModel) getViewModel()).getResortStatesLiveData().removeObservers(this);
        ((ResortDetailViewModel) getViewModel()).getCountdownStatesLiveData().removeObservers(this);
        ((ResortDetailViewModel) getViewModel()).getResortStatesLiveData().observe(getViewLifecycleOwner(), new ResortDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.detail.d
            public final Object invoke(Object obj) {
                return ResortDetailFragment.loadObservers$lambda$0(this.a, (ResortDetailViewModel.ResortStates) obj);
            }
        }));
        ((ResortDetailViewModel) getViewModel()).getCountdownStatesLiveData().observe(getViewLifecycleOwner(), new ResortDetailFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.eservices_ui.resort.detail.e
            public final Object invoke(Object obj) {
                return ResortDetailFragment.loadObservers$lambda$1(this.a, (ResortDetailViewModel.CountdownStates) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadObservers$lambda$0(ResortDetailFragment resortDetailFragment, ResortDetailViewModel.ResortStates resortStates) {
        resortDetailFragment.handleStateChange(resortStates);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadObservers$lambda$1(ResortDetailFragment resortDetailFragment, ResortDetailViewModel.CountdownStates countdownStates) {
        resortDetailFragment.handleCountdownStateChange(countdownStates);
        return Unit.INSTANCE;
    }

    private void loadResortImage(String imageUrl) {
        Picasso.get().load(imageUrl).fit().into(this.resortImage, new Callback() { // from class: com.disney.wdpro.eservices_ui.resort.detail.ResortDetailFragment.loadResortImage.1
            public void onError(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                TextView textView = ResortDetailFragment.this.resortImageTextView;
                if (textView != null) {
                    textView.setText(o2.finder_no_image_available);
                }
            }

            public void onSuccess() {
            }
        });
    }

    private void loadResortImageWithError() {
        TextView textView = this.resortImageTextView;
        if (textView != null) {
            textView.setText(o2.finder_no_image_available);
        }
    }

    @JvmStatic
    @NotNull
    public static final ResortDetailFragment newInstance(@Nullable ResortReservationModel resortReservationModel) {
        return INSTANCE.newInstance(resortReservationModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0(ResortDetailFragment resortDetailFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (!bundle.getBoolean(RESORT_DETAIL_SHOW_LOADER)) {
            ((ResortDetailViewModel) resortDetailFragment.getViewModel()).onDismissLoading();
        } else {
            resortDetailFragment.updateCheckoutClicked = true;
            ((ResortDetailViewModel) resortDetailFragment.getViewModel()).onShowLoading();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.View, com.disney.wdpro.eservices_ui.resort.ui.views.ResortContentPager] */
    private void populateScreen(ResortReservationModel resortReservationModel, int tabSelected) {
        final TabLayout.f tabAt;
        TabLayout tabLayout;
        TabLayout.f tabAt2;
        ?? r0 = this.resortContentPager;
        if (r0 != 0) {
            r0.setData(resortReservationModel, getFacetCategoryConfig());
            r0.setVisibility(0);
        }
        AppBarLayout appBarLayout = this.appBarLayout;
        if (appBarLayout != null) {
            appBarLayout.setVisibility(0);
        }
        ViewPager viewPager = this.resortContentPager;
        if (viewPager != null) {
            viewPager.setVisibility(0);
        }
        setupTabLayout();
        if (tabSelected != 0 && (tabLayout = this.tabLayout) != null && (tabAt2 = tabLayout.getTabAt(tabSelected)) != null) {
            tabAt2.n();
        }
        TabLayout tabLayout2 = this.tabLayout;
        if (tabLayout2 != null) {
            tabAt = tabLayout2.getTabAt(tabLayout2 != null ? tabLayout2.getSelectedTabPosition() : -1);
        } else {
            tabAt = null;
        }
        if (tabAt != null) {
            View viewF = tabAt.f();
            if (viewF != null) {
                viewF.postDelayed(new Runnable() { // from class: com.disney.wdpro.eservices_ui.resort.detail.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        ResortDetailFragment.populateScreen$lambda$1(tabAt);
                    }
                }, FOCUS_DELAY);
            }
            setParentClickable(tabAt.f(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateScreen$lambda$1(TabLayout.f fVar) {
        View viewF = fVar.f();
        if (viewF != null) {
            viewF.sendAccessibilityEvent(Gestures.TYPE_LONG_PRESS);
        }
    }

    private void restoreResortDetailLayoutIfMapDismissed() {
        TabLayout tabLayout;
        if (requireActivity().getSupportFragmentManager().y0() == 0 && (tabLayout = this.tabLayout) != null && tabLayout.getVisibility() == 8) {
            expandAppBarLayout(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setParentClickable(View view, boolean clickable) {
        if (view == null) {
            return;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            ((View) parent).setClickable(clickable);
        }
    }

    private void setTabSelectedListener(TabLayout tabLayout) {
        tabLayout.addOnTabSelectedListener(new TabLayout.d() { // from class: com.disney.wdpro.eservices_ui.resort.detail.ResortDetailFragment.setTabSelectedListener.1
            public void onTabReselected(TabLayout.f tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            public void onTabSelected(TabLayout.f tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                View viewF = tab.f();
                TextView textView = viewF instanceof TextView ? (TextView) viewF : null;
                if (textView != null) {
                    textView.setText(tab.k());
                    textView.setTextAppearance(R.style.ResortContent_Tabs_Selected);
                    ResortDetailFragment.this.setParentClickable(textView, false);
                }
            }

            public void onTabUnselected(TabLayout.f tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                View viewF = tab.f();
                TextView textView = viewF instanceof TextView ? (TextView) viewF : null;
                if (textView != null) {
                    textView.setText(tab.k());
                    textView.setTextAppearance(R.style.ResortContent_Tabs);
                    ResortDetailFragment.this.setParentClickable(textView, true);
                }
            }
        });
    }

    private void setupTabLayout() {
        TabLayout tabLayout = this.tabLayout;
        int tabCount = tabLayout != null ? tabLayout.getTabCount() : 0;
        int i = 0;
        while (i < tabCount) {
            TabLayout tabLayout2 = this.tabLayout;
            TabLayout.f tabAt = tabLayout2 != null ? tabLayout2.getTabAt(i) : null;
            if (tabAt != null) {
                AppCompatTextView appCompatTextViewInflate = LayoutInflater.from(getContext()).inflate(R.layout.resort_content_tab_item, (ViewGroup) this.tabLayout, false);
                Intrinsics.checkNotNull(appCompatTextViewInflate, "null cannot be cast to non-null type androidx.appcompat.widget.AppCompatTextView");
                AppCompatTextView appCompatTextView = appCompatTextViewInflate;
                appCompatTextView.setText(tabAt.k());
                appCompatTextView.setContentDescription(tabAt.e());
                TabLayout tabLayout3 = this.tabLayout;
                appCompatTextView.setTextAppearance((tabLayout3 == null || i != tabLayout3.getSelectedTabPosition()) ? R.style.ResortContent_Tabs : R.style.ResortContent_Tabs_Selected);
                appCompatTextView.setImportantForAccessibility(2);
                tabAt.q(appCompatTextView);
            }
            i++;
        }
        final TabLayout tabLayout4 = this.tabLayout;
        if (tabLayout4 != null) {
            tabLayout4.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.eservices_ui.resort.detail.ResortDetailFragment$setupTabLayout$1$1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    View viewF;
                    ViewTreeObserver viewTreeObserver = tabLayout4.getViewTreeObserver();
                    if (viewTreeObserver != null) {
                        viewTreeObserver.removeOnGlobalLayoutListener(this);
                    }
                    int tabCount2 = tabLayout4.getTabCount();
                    for (int i2 = 0; i2 < tabCount2; i2++) {
                        TabLayout.f tabAt2 = tabLayout4.getTabAt(i2);
                        if (tabAt2 != null && (viewF = tabAt2.f()) != null) {
                            viewF.setImportantForAccessibility(1);
                        }
                    }
                    ResortContentPager resortContentPager = this.resortContentPager;
                    Fragment currentFragment = resortContentPager != null ? resortContentPager.getCurrentFragment() : null;
                    if (currentFragment instanceof TabFragment) {
                        ((TabFragment) currentFragment).onTabSelected();
                    }
                }
            });
            setTabSelectedListener(tabLayout4);
        }
    }

    private void showMap() {
        expandAppBarLayout(false);
    }

    private void showResortImage(String resortImageUrl) {
        FlutterView flutterView = this.flutterView;
        if (flutterView != null) {
            flutterView.setVisibility(8);
        }
        if (resortImageUrl == null || resortImageUrl.length() == 0) {
            loadResortImageWithError();
        } else {
            loadResortImage(resortImageUrl);
        }
    }

    private String transformToLocaleDate(Date date) {
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private void validateCountdownMap(ResortDetailViewModel.CountdownStates.OnSuccess state) {
        Map<String, Object> mapCreateLoadedStateMap = createLoadedStateMap(state, false);
        if (!ValidationUtilsKt.validateCountdownMap(mapCreateLoadedStateMap)) {
            showResortImage(state.getResortImageUrl());
            return;
        }
        ImageView imageView = this.resortImage;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView = this.resortImageTextView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        MethodChannel methodChannel = this.countdownMethodChannel;
        if (methodChannel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countdownMethodChannel");
            methodChannel = null;
        }
        methodChannel.invokeMethod(LOAD_STATE_METHOD, mapCreateLoadedStateMap);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public k getFacetCategoryConfig() {
        k kVar = this.facetCategoryConfig;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facetCategoryConfig");
        return null;
    }

    @NotNull
    public QRValidationUtils getQrValidationUtils() {
        QRValidationUtils qRValidationUtils = this.qrValidationUtils;
        if (qRValidationUtils != null) {
            return qRValidationUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("qrValidationUtils");
        return null;
    }

    public void injectThis() {
        Object applicationContext = requireActivity().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.resort.component.ResortUIComponentProvider");
        ((ResortUIComponentProvider) applicationContext).getResortUiComponent().inject(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        try {
            this.onErrorListener = context instanceof OnErrorListener ? (OnErrorListener) context : null;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context + " must implement OnErrorListener");
        }
    }

    public boolean onBackPressed() {
        TabLayout tabLayout = this.tabLayout;
        if (tabLayout == null || tabLayout.getVisibility() != 8) {
            return false;
        }
        expandAppBarLayout(true);
        ResortContentPager resortContentPager = this.resortContentPager;
        Fragment currentFragment = resortContentPager != null ? resortContentPager.getCurrentFragment() : null;
        if (currentFragment instanceof bn.a) {
            ((bn.a) currentFragment).onBackPressed();
        }
        return true;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        TabLayout tabLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentResortBinding fragmentResortBindingInflate = FragmentResortBinding.inflate(inflater, container, false);
        this.binding = fragmentResortBindingInflate;
        ConstraintLayout root = fragmentResortBindingInflate != null ? fragmentResortBindingInflate.getRoot() : null;
        FragmentResortBinding fragmentResortBinding = this.binding;
        this.resortImage = fragmentResortBinding != null ? fragmentResortBinding.finderDetailImage : null;
        this.resortImageTextView = fragmentResortBinding != null ? fragmentResortBinding.finderDetailImagePlaceholderText : null;
        this.flutterView = fragmentResortBinding != null ? fragmentResortBinding.flutterView : null;
        initializeFlutterEngine(root);
        FragmentResortBinding fragmentResortBinding2 = this.binding;
        ResortContentPager resortContentPager = fragmentResortBinding2 != null ? fragmentResortBinding2.resortInfoViewPager : null;
        this.resortContentPager = resortContentPager;
        if (resortContentPager != null) {
            resortContentPager.setFragmentManager(getChildFragmentManager());
        }
        FragmentResortBinding fragmentResortBinding3 = this.binding;
        this.appBarLayout = fragmentResortBinding3 != null ? fragmentResortBinding3.appBarLayout : null;
        TabLayout tabLayout2 = fragmentResortBinding3 != null ? fragmentResortBinding3.tabLayout : null;
        this.tabLayout = tabLayout2;
        if (tabLayout2 != null) {
            tabLayout2.setupWithViewPager(this.resortContentPager);
        }
        FragmentResortBinding fragmentResortBinding4 = this.binding;
        if (fragmentResortBinding4 != null && (tabLayout = fragmentResortBinding4.tabLayout) != null) {
            tabLayout.setupWithViewPager(fragmentResortBinding4 != null ? fragmentResortBinding4.resortInfoViewPager : null);
        }
        getChildFragmentManager().L1(RESORT_DETAIL, this, new j0() { // from class: com.disney.wdpro.eservices_ui.resort.detail.b
            public final void a(String str, Bundle bundle) {
                ResortDetailFragment.onCreateView$lambda$0(this.a, str, bundle);
            }
        });
        return root;
    }

    public void onDestroyView() {
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
        this.binding = null;
        FlutterView flutterView = this.flutterView;
        if (flutterView != null) {
            flutterView.detachFromFlutterEngine();
        }
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine != null) {
            flutterEngine.destroy();
        }
    }

    public void onPause() {
        LifecycleChannel lifecycleChannel;
        super/*com.disney.wdpro.commons.f*/.onPause();
        ResortDetailViewModel resortDetailViewModel = (ResortDetailViewModel) getViewModel();
        TabLayout tabLayout = this.tabLayout;
        resortDetailViewModel.setTabSelected(tabLayout != null ? tabLayout.getSelectedTabPosition() : -1);
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine != null && (lifecycleChannel = flutterEngine.getLifecycleChannel()) != null) {
            lifecycleChannel.appIsInactive();
        }
        expandTabLayout(true);
    }

    public void onResume() {
        int[] locationOnScreen;
        super/*com.disney.wdpro.commons.f*/.onResume();
        restoreResortDetailLayoutIfMapDismissed();
        if (!this.updateCheckoutClicked && !((ResortDetailViewModel) getViewModel()).shouldSkipSetDataOnResume()) {
            ((ResortDetailViewModel) getViewModel()).setData(getArguments());
        }
        FlutterEngine flutterEngine = this.flutterEngine;
        if (flutterEngine != null) {
            flutterEngine.getLifecycleChannel().appIsResumed();
            FlutterView flutterView = this.flutterView;
            if (flutterView != null) {
                flutterView.attachToFlutterEngine(flutterEngine);
            }
        }
        ResortContentPager resortContentPager = this.resortContentPager;
        Fragment currentFragment = resortContentPager != null ? resortContentPager.getCurrentFragment() : null;
        ResortReservationDetailFragment resortReservationDetailFragment = currentFragment instanceof ResortReservationDetailFragment ? (ResortReservationDetailFragment) currentFragment : null;
        boolean z = true;
        if (resortReservationDetailFragment != null && (locationOnScreen = resortReservationDetailFragment.getLocationOnScreen()) != null && locationOnScreen.equals(new int[]{0, 0})) {
            z = false;
        }
        expandResortImage(z);
        this.updateCheckoutClicked = false;
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        loadObservers();
        loadMethodChannelListener();
    }

    public void restoreLayoutAfterMapDismissed() {
        restoreResortDetailLayoutIfMapDismissed();
    }

    public void setFacetCategoryConfig(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.facetCategoryConfig = kVar;
    }

    public void setQrValidationUtils(@NotNull QRValidationUtils qRValidationUtils) {
        Intrinsics.checkNotNullParameter(qRValidationUtils, "<set-?>");
        this.qrValidationUtils = qRValidationUtils;
    }

    @JvmStatic
    @NotNull
    public static final ResortDetailFragment newInstance(@Nullable String str, boolean z) {
        return INSTANCE.newInstance(str, z);
    }

    @NotNull
    /* JADX INFO: renamed from: getOrCreateViewModel, reason: merged with bridge method [inline-methods] */
    public ResortDetailViewModel m326getOrCreateViewModel(@NotNull u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (ResortDetailViewModel) v1.f(requireActivity(), factory).a(ResortDetailViewModel.class);
    }
}
