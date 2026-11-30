package p40;

import a50.AddMustDoAttempt;
import a50.GetAlternateItineraryItemsAttempt;
import a50.GetPersonalScheduleItemAttempt;
import a50.RemoveItineraryItemAttempt;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.ma.orion.hub.OrionHubActions;
import com.disney.wdpro.ma.orion.hub.OrionHubTabType;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.service.analytics.new_relic.NewRelicUtils;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import i50.ItineraryItem;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import s9.C0145e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ª\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00022\u00020\u00022\u00020\u00022\u00020\u00052\u00020\u00022\u00020\u00022\u00020\u0006:\u0002«\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\bJ#\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\bJ\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\bJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001f\u0010 J-\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020\t2\u0006\u0010*\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\tH\u0016¢\u0006\u0004\b-\u0010\bJ\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010\bJ\u0017\u0010/\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b1\u0010\u001aJ\u0017\u00102\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0017¢\u0006\u0004\b2\u0010\u001aJ\u000f\u00103\u001a\u00020\tH\u0016¢\u0006\u0004\b3\u0010\bJ\u0019\u00105\u001a\u00020\t2\b\u00104\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b5\u0010\u0016J\u0019\u00106\u001a\u00020\t2\b\u00104\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b6\u0010\u0016J!\u00109\u001a\u00020\t2\u0010\u00108\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u000107H\u0016¢\u0006\u0004\b9\u0010:J)\u0010@\u001a\u00020\t2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\rH\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\tH\u0016¢\u0006\u0004\bD\u0010\bR(\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bF\u0010G\u0012\u0004\bL\u0010\b\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR(\u0010d\u001a\b\u0012\u0004\u0012\u00020c0b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010k\u001a\u00020j8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\u001b\u0010u\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u0018\u0010w\u001a\u0004\u0018\u00010v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010y\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0018\u0010{\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001e\u0010\u0082\u0001\u001a\u00020}8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0019\u0010\u0089\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R'\u0010\u008b\u0001\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u008b\u0001\u0010z\u001a\u0005\b\u008c\u0001\u0010C\"\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001b\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0019\u0010\u0091\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008a\u0001R\u001c\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001b\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0090\u0001R\u001b\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0090\u0001R\u001c\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0097\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0018\u0010\u009a\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010zR\u0019\u0010\u009b\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u008a\u0001R*\u0010\u009d\u0001\u001a\u00030\u009c\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R*\u0010¤\u0001\u001a\u00030£\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001¨\u0006¬\u0001"}, d2 = {"Lp40/u0;", "Li40/b;", "", "Lu50/d;", "Lu50/b;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lvo/a;", "<init>", "()V", "", "startLoading", "e3", "c3", "", "useCache", "Ljava/util/Date;", APIConstants.UrlParams.DATE, "n3", "(ZLjava/util/Date;)V", "", VirtualQueueConstants.PARK_ID_PARAM, "V2", "(Ljava/lang/String;)V", "Lw40/m;", "item", "Z2", "(Lw40/m;)V", "O2", "W2", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "b0", "(Ljava/util/Date;)V", "a3", "b3", "N2", "tag", "onErrorBannerDismiss", "onErrorBannerRetry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "Y2", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onBackPressed", "()Z", "G0", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "getSharedPreferences$annotations", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Ly40/a;", "dateTimeUtils", "Ly40/a;", "Q2", "()Ly40/a;", "setDateTimeUtils", "(Ly40/a;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lw50/c;", "myDayViewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "S2", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setMyDayViewModelFactory$recommender_lib_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lz40/b;", "recommenderSubMenuSharedViewModel", "Lz40/b;", "getRecommenderSubMenuSharedViewModel", "()Lz40/b;", "d3", "(Lz40/b;)V", "myDayViewModel$delegate", "Lkotlin/Lazy;", "R2", "()Lw50/c;", "myDayViewModel", "Lz40/a;", "viewModel", "Lz40/a;", "isInitialLoad", "Z", "isRefreshUserTriggered", "Ljava/lang/Boolean;", "Lb50/l;", "binding$delegate", "Ly40/d;", "P2", "()Lb50/l;", "binding", "Lw50/a;", "itineraryAdapter", "Lw50/a;", "Lq40/h;", "swapExperiencesModalFragment", "Lq40/h;", "fragmentTitle", "Ljava/lang/String;", "preventScrolling", "getPreventScrolling", "setPreventScrolling", "(Z)V", "currentSelectedUIRecommenderItem", "Lw40/m;", NewRelicUtils.ATTRIBUTE_ITINERARY_ID, "Lcom/google/android/material/bottomsheet/b;", "currentPeekView", "Lcom/google/android/material/bottomsheet/b;", "recommenderItemToSwap", "recommenderItemToRemove", "Lp40/a1;", "loaderFragment", "Lp40/a1;", "gettingPersonalScheduleItem", "siteScheme", "Lk40/e;", "swapExperienceAnalytics", "Lk40/e;", "U2", "()Lk40/e;", "setSwapExperienceAnalytics", "(Lk40/e;)V", "Li40/c;", "recommenderConfiguration", "Li40/c;", "T2", "()Li40/c;", "setRecommenderConfiguration", "(Li40/c;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nItineraryFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItineraryFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ItineraryFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,2267:1\n106#2,15:2268\n1#3:2283\n1#3:2303\n1563#4:2284\n1634#4,3:2285\n774#4:2288\n865#4,2:2289\n295#4,2:2291\n1617#4,9:2293\n1869#4:2302\n1870#4:2304\n1626#4:2305\n1400#5,2:2306\n*S KotlinDebug\n*F\n+ 1 ItineraryFragment.kt\ncom/disney/wdpro/recommender/core/fragments/ItineraryFragment\n*L\n252#1:2268,15\n775#1:2303\n2015#1:2284\n2015#1:2285,3\n2072#1:2288\n2072#1:2289,2\n2114#1:2291,2\n775#1:2293,9\n775#1:2302\n775#1:2304\n775#1:2305\n835#1:2306,2\n*E\n"})
public final class u0 extends i40.b implements u50.d, u50.b, ErrorBannerFragment.d, vo.a {

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding;
    private com.google.android.material.bottomsheet.b currentPeekView;
    private w40.m currentSelectedUIRecommenderItem;

    @Inject
    public s9.a dateTimeUtils;
    private String fragmentTitle;
    private boolean gettingPersonalScheduleItem;
    private boolean isInitialLoad;
    private Boolean isRefreshUserTriggered;
    private w50.a itineraryAdapter;
    private String itineraryId;
    private a1 loaderFragment;

    /* JADX INFO: renamed from: myDayViewModel$delegate, reason: from kotlin metadata */
    private final Lazy myDayViewModel;

    @Inject
    public MAViewModelFactory<w50.c> myDayViewModelFactory;
    private boolean preventScrolling;
    private w40.m recommenderItemToRemove;
    private w40.m recommenderItemToSwap;
    public z40.b recommenderSubMenuSharedViewModel;

    @Inject
    public SharedPreferences sharedPreferences;
    private String siteScheme;
    private q40.h swapExperiencesModalFragment;

    @Inject
    public com.disney.wdpro.commons.x time;
    private z40.a viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(u0.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentItineraryBinding;", 0))};
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<View, b50.l> {
        public static final b INSTANCE = new b();

        b() {
            super(1, b50.l.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentItineraryBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.l invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.l.a(view);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"p40/u0$c", "Landroidx/recyclerview/widget/RecyclerView$v;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "newState", "", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends RecyclerView.v {
        c() {
        }

        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (newState == 0) {
                ((com.disney.wdpro.commons.f) u0.this).crashHelper.sendBreadcrumb("my day scrolling to idle");
            } else if (newState == 1) {
                ((com.disney.wdpro.commons.f) u0.this).crashHelper.sendBreadcrumb("my day scrolling dragging");
            } else {
                if (newState != 2) {
                    return;
                }
                ((com.disney.wdpro.commons.f) u0.this).crashHelper.sendBreadcrumb("my day scrolling settling");
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeGeniePlusReminder$1", f = "ItineraryFragment.kt", i = {}, l = {1647}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ w40.m $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(w40.m mVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$item = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u0.this.new d(this.$item, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                w50.a unused = u0.this.itineraryAdapter;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeItemFromItinerary$1", f = "ItineraryFragment.kt", i = {}, l = {1322}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ w40.m $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(w40.m mVar, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$item = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u0.this.new e(this.$item, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                w50.a unused = u0.this.itineraryAdapter;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            u0.this.N2();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeItemFromItinerary$2", f = "ItineraryFragment.kt", i = {}, l = {1337}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ w40.m $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(w40.m mVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$item = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u0.this.new f(this.$item, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                w50.a unused = u0.this.itineraryAdapter;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeItemFromItinerary$4", f = "ItineraryFragment.kt", i = {}, l = {1345}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ w40.m $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(w40.m mVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$item = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u0.this.new g(this.$item, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                w50.a unused = u0.this.itineraryAdapter;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$removeVQReminder$2", f = "ItineraryFragment.kt", i = {}, l = {1632}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ w40.m $item;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(w40.m mVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.$item = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u0.this.new h(this.$item, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                w50.a unused = u0.this.itineraryAdapter;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class i implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        i(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$setupViewObserving$10$1$2", f = "ItineraryFragment.kt", i = {}, l = {1016}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ a50.j $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(a50.j jVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.$request = jVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u0.this.new j(this.$request, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                w50.a unused = u0.this.itineraryAdapter;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            u0.this.O2();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$setupViewObserving$2", f = "ItineraryFragment.kt", i = {}, l = {721}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final class a<T> implements ln0.j {
            final /* synthetic */ u0 this$0;

            a(u0 u0Var) {
                this.this$0 = u0Var;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(y50.c cVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                if (cVar instanceof y50.c.NavigateToDeeplink) {
                    String deeplink = ((y50.c.NavigateToDeeplink) cVar).getDeeplink();
                    try {
                        Uri uri = Uri.parse(deeplink);
                        if (StringsKt.equals$default(uri.getQueryParameter("tab"), "tip", false, 2, (Object) null)) {
                            this.this$0.V2(uri.getQueryParameter(VirtualQueueConstants.PARK_ID_PARAM));
                            return Unit.INSTANCE;
                        }
                        this.this$0.Y2(StringsKt.startsWith$default(deeplink, "http", false, 2, (Object) null) ? new DeepLinkNavigationEntry.b(deeplink).l().k() : new DeepLinkNavigationEntry.b(deeplink).k());
                    } catch (Exception e) {
                        ((com.disney.wdpro.commons.f) this.this$0).crashHelper.recordHandledException(e);
                        return Unit.INSTANCE;
                    }
                } else {
                    if (!(cVar instanceof y50.c.b)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    w50.a unused = this.this$0.itineraryAdapter;
                }
                return Unit.INSTANCE;
            }
        }

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u0.this.new k(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i iVarW = ln0.k.W(u0.this.R2().n0());
                a aVar = new a(u0.this);
                this.label = 1;
                if (iVarW.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$setupViewObserving$6$1$2", f = "ItineraryFragment.kt", i = {}, l = {911}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ RemoveItineraryItemAttempt $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(RemoveItineraryItemAttempt removeItineraryItemAttempt, Continuation<? super l> continuation) {
            super(2, continuation);
            this.$request = removeItineraryItemAttempt;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u0.this.new l(this.$request, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                w50.a unused = u0.this.itineraryAdapter;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            u0.this.O2();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.ItineraryFragment$setupViewObserving$7$1$2", f = "ItineraryFragment.kt", i = {}, l = {942}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class m extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ a50.m $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(a50.m mVar, Continuation<? super m> continuation) {
            super(2, continuation);
            this.$request = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return u0.this.new m(this.$request, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                w50.a unused = u0.this.itineraryAdapter;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            u0.this.O2();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$5\n*L\n1#1,222:1\n*E\n"})
    public static final class n extends Lambda implements Function0<Fragment> {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Fragment m296invoke() {
            return this.$this_viewModels;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/x1;", "invoke", "()Landroidx/lifecycle/x1;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$owner$4\n*L\n1#1,222:1\n*E\n"})
    public static final class o extends Lambda implements Function0<androidx.lifecycle.x1> {
        final /* synthetic */ Function0 $ownerProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Function0 function0) {
            super(0);
            this.$ownerProducer = function0;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.x1 m297invoke() {
            return (androidx.lifecycle.x1) this.$ownerProducer.invoke();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/w1;", "invoke", "()Landroidx/lifecycle/w1;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$6\n*L\n1#1,222:1\n*E\n"})
    public static final class p extends Lambda implements Function0<androidx.lifecycle.w1> {
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(Lazy lazy) {
            super(0);
            this.$owner$delegate = lazy;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.w1 m298invoke() {
            return androidx.fragment.app.r0.a(this.$owner$delegate).getViewModelStore();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Lt5/a;", "invoke", "()Lt5/a;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$7\n*L\n1#1,222:1\n*E\n"})
    public static final class q extends Lambda implements Function0<t5.a> {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(Function0 function0, Lazy lazy) {
            super(0);
            this.$extrasProducer = function0;
            this.$owner$delegate = lazy;
        }

        public final t5.a invoke() {
            t5.a aVar;
            Function0 function0 = this.$extrasProducer;
            if (function0 != null && (aVar = (t5.a) function0.invoke()) != null) {
                return aVar;
            }
            androidx.lifecycle.s sVarA = androidx.fragment.app.r0.a(this.$owner$delegate);
            androidx.lifecycle.s sVar = sVarA instanceof androidx.lifecycle.s ? sVarA : null;
            return sVar != null ? sVar.getDefaultViewModelCreationExtras() : t5.a.b.c;
        }
    }

    public u0() {
        Function0 function0 = new Function0() { // from class: p40.l0
            public final Object invoke() {
                return u0.X2(this.a);
            }
        };
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new o(new n(this)));
        this.myDayViewModel = androidx.fragment.app.r0.b(this, Reflection.getOrCreateKotlinClass(w50.c.class), new p(lazy), new q(null, lazy), function0);
        this.isInitialLoad = true;
        this.binding = C0145e.a(this, b.INSTANCE);
        this.fragmentTitle = "";
        this.preventScrolling = true;
        this.itineraryId = "";
        this.siteScheme = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O2() {
    }

    private final b50.l P2() {
        return (b50.l) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final w50.c R2() {
        return (w50.c) this.myDayViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V2(String parkId) {
        OrionHubActions activity = getActivity();
        OrionHubActions orionHubActions = activity instanceof OrionHubActions ? activity : null;
        if (orionHubActions != null) {
            orionHubActions.switchTab(OrionHubTabType.TIP_BOARD, parkId);
        }
    }

    private final void W2() {
        androidx.lifecycle.r0<String> r0VarB1;
        String str;
        List listSplit$default;
        new LinkedHashMap();
        v2();
        z40.a aVar = this.viewModel;
        if (aVar != null && (r0VarB1 = aVar.B1()) != null && (str = (String) r0VarB1.getValue()) != null && (listSplit$default = StringsKt.split$default(str, new String[]{Constants.SEMICOLON_STRING}, false, 0, 6, (Object) null)) != null) {
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.u1.c X2(u0 u0Var) {
        return u0Var.S2();
    }

    private final void Z2(w40.m item) {
        N2();
        Set<String> stringSet = getSharedPreferences().getStringSet("geniePlusReminderCardRemovals", new LinkedHashSet());
        if (stringSet != null) {
            stringSet.add(item.getId());
        }
        getSharedPreferences().edit().putStringSet("geniePlusReminderCardRemovals", stringSet).apply();
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(item, null), 3, (Object) null);
    }

    private final void c3() {
        androidx.lifecycle.r0<i50.l> r0VarB1;
        i50.l lVar;
        androidx.lifecycle.r0<List<i50.m>> r0VarF1;
        List list;
        androidx.lifecycle.r0<i50.l> r0VarB2;
        z40.a aVar = this.viewModel;
        if (((aVar == null || (r0VarB2 = aVar.b1()) == null) ? null : (i50.l) r0VarB2.getValue()) == null) {
            w50.c.p0(R2(), true, null, 2, null);
            z40.a aVar2 = this.viewModel;
            if (aVar2 != null) {
                aVar2.t0();
                return;
            }
            return;
        }
        z40.a aVar3 = this.viewModel;
        if (aVar3 == null || (r0VarB1 = aVar3.b1()) == null || (lVar = (i50.l) r0VarB1.getValue()) == null) {
            return;
        }
        this.itineraryId = lVar.getId();
        int size = 0;
        this.preventScrolling = false;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("numPlans", Integer.valueOf(lVar.getItems().size()));
        z40.a aVar4 = this.viewModel;
        if (aVar4 != null && (r0VarF1 = aVar4.f1()) != null && (list = (List) r0VarF1.getValue()) != null) {
            size = list.size();
        }
        linkedHashMap.put("numGuests", Integer.valueOf(size));
        s9.g gVar = s9.g.INSTANCE;
        qm.n nVar = ((com.disney.wdpro.commons.f) this).crashHelper;
        Intrinsics.checkNotNullExpressionValue(nVar, "crashHelper");
        RecyclerView recyclerView = P2().itineraryRvContent;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "itineraryRvContent");
        gVar.b(nVar, "ItineraryScreen", recyclerView, linkedHashMap);
    }

    private final void e3() {
        androidx.lifecycle.m0<a50.e<a50.j>> m0VarC0;
        androidx.lifecycle.m0<a50.e<GetPersonalScheduleItemAttempt>> m0VarR0;
        androidx.lifecycle.m0<a50.e<AddMustDoAttempt>> m0VarH0;
        androidx.lifecycle.m0<a50.e<a50.m>> m0VarK0;
        androidx.lifecycle.m0<a50.e<RemoveItineraryItemAttempt>> m0VarJ0;
        androidx.lifecycle.m0<a50.e<a50.n>> m0VarP0;
        androidx.lifecycle.m0<a50.e<GetAlternateItineraryItemsAttempt>> m0VarP1;
        androidx.lifecycle.r0<i50.l> r0VarB1;
        i50.l lVar;
        R2().r0().observe(getViewLifecycleOwner(), new i(new Function1() { // from class: p40.m0
            public final Object invoke(Object obj) {
                return u0.f3(this.a, (y50.b) obj);
            }
        }));
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new k(null), 3, (Object) null);
        z40.a aVar = this.viewModel;
        if (aVar != null) {
            aVar.v1();
        }
        R2().x0();
        z40.a aVar2 = this.viewModel;
        if (aVar2 != null && (r0VarB1 = aVar2.b1()) != null && (lVar = (i50.l) r0VarB1.getValue()) != null) {
            this.itineraryId = lVar.getId();
            this.preventScrolling = false;
            P2().pullToRefreshContainer.E();
        }
        z40.a aVar3 = this.viewModel;
        if (aVar3 != null && (m0VarP1 = aVar3.p0()) != null) {
            m0VarP1.observe(getViewLifecycleOwner(), new i(new Function1() { // from class: p40.n0
                public final Object invoke(Object obj) {
                    return u0.g3(this.a, (a50.e) obj);
                }
            }));
        }
        z40.a aVar4 = this.viewModel;
        if (aVar4 != null && (m0VarP0 = aVar4.P0()) != null) {
            m0VarP0.observe(getViewLifecycleOwner(), new i(new Function1() { // from class: p40.o0
                public final Object invoke(Object obj) {
                    return u0.h3(this.a, (a50.e) obj);
                }
            }));
        }
        z40.a aVar5 = this.viewModel;
        if (aVar5 != null && (m0VarJ0 = aVar5.J0()) != null) {
            m0VarJ0.observe(getViewLifecycleOwner(), new i(new Function1() { // from class: p40.p0
                public final Object invoke(Object obj) {
                    return u0.i3(this.a, (a50.e) obj);
                }
            }));
        }
        z40.a aVar6 = this.viewModel;
        if (aVar6 != null && (m0VarK0 = aVar6.K0()) != null) {
            m0VarK0.observe(getViewLifecycleOwner(), new i(new Function1() { // from class: p40.q0
                public final Object invoke(Object obj) {
                    return u0.j3(this.a, (a50.e) obj);
                }
            }));
        }
        z40.a aVar7 = this.viewModel;
        if (aVar7 != null && (m0VarH0 = aVar7.h0()) != null) {
            m0VarH0.observe(getViewLifecycleOwner(), new i(new Function1() { // from class: p40.r0
                public final Object invoke(Object obj) {
                    return u0.k3(this.a, (a50.e) obj);
                }
            }));
        }
        z40.a aVar8 = this.viewModel;
        if (aVar8 != null && (m0VarR0 = aVar8.r0()) != null) {
            m0VarR0.observe(getViewLifecycleOwner(), new i(new Function1() { // from class: p40.s0
                public final Object invoke(Object obj) {
                    return u0.l3(this.a, (a50.e) obj);
                }
            }));
        }
        z40.a aVar9 = this.viewModel;
        if (aVar9 == null || (m0VarC0 = aVar9.C0()) == null) {
            return;
        }
        m0VarC0.observe(getViewLifecycleOwner(), new i(new Function1() { // from class: p40.t0
            public final Object invoke(Object obj) {
                return u0.m3(this.a, (a50.e) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit f3(u0 u0Var, y50.b bVar) throws NoWhenBranchMatchedException {
        String id;
        androidx.lifecycle.r0<List<i50.m>> r0VarF1;
        List list;
        List<ItineraryItem> items;
        if (bVar instanceof y50.b.a) {
            u0Var.W2();
            a1 a1Var = u0Var.loaderFragment;
            if (a1Var != null) {
                a1Var.hideLoading();
            }
            u0Var.P2().pullToRefreshContainer.E();
            w50.a aVar = u0Var.itineraryAdapter;
        } else if (bVar instanceof y50.b.C0075b) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            y50.b.C0075b c0075b = (y50.b.C0075b) bVar;
            i50.l lVarA = c0075b.a();
            linkedHashMap.put("numPlans", Integer.valueOf((lVarA == null || (items = lVarA.getItems()) == null) ? 0 : items.size()));
            z40.a aVar2 = u0Var.viewModel;
            linkedHashMap.put("numGuests", Integer.valueOf((aVar2 == null || (r0VarF1 = aVar2.f1()) == null || (list = (List) r0VarF1.getValue()) == null) ? 0 : list.size()));
            s9.g gVar = s9.g.INSTANCE;
            qm.n nVar = ((com.disney.wdpro.commons.f) u0Var).crashHelper;
            Intrinsics.checkNotNullExpressionValue(nVar, "crashHelper");
            RecyclerView recyclerView = u0Var.P2().itineraryRvContent;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "itineraryRvContent");
            gVar.b(nVar, "ItineraryScreen", recyclerView, linkedHashMap);
            a1 a1Var2 = u0Var.loaderFragment;
            if (a1Var2 != null) {
                a1Var2.hideLoading();
            }
            i50.l lVarA2 = c0075b.a();
            if (lVarA2 == null || (id = lVarA2.getId()) == null) {
                id = "";
            }
            u0Var.itineraryId = id;
            u0Var.preventScrolling = false;
            u0Var.P2().pullToRefreshContainer.E();
            w50.a aVar3 = u0Var.itineraryAdapter;
        } else {
            if (!Intrinsics.areEqual(bVar, y50.b.c.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            u0Var.Y2(LightBoxNavigationEntry.INSTANCE.getBuilderForSignIn(u0Var).build());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g3(u0 u0Var, a50.e eVar) {
        q40.h hVar;
        androidx.lifecycle.r0<List<i50.m>> r0VarF1;
        GetAlternateItineraryItemsAttempt getAlternateItineraryItemsAttempt = (GetAlternateItineraryItemsAttempt) eVar.a();
        if (getAlternateItineraryItemsAttempt != null) {
            if (Intrinsics.areEqual(getAlternateItineraryItemsAttempt.b().getValue(), Boolean.TRUE)) {
                ItineraryItem[] itineraryItemArr = (ItineraryItem[]) getAlternateItineraryItemsAttempt.a().getValue();
                if (itineraryItemArr != null && (hVar = u0Var.swapExperiencesModalFragment) != null) {
                    hVar.s2(u0Var);
                    ArrayList<w40.m> arrayList = new ArrayList<>();
                    List<ItineraryItem> list = ArraysKt.toList(itineraryItemArr);
                    ArrayList arrayList2 = new ArrayList();
                    for (ItineraryItem itineraryItem : list) {
                        Context contextRequireContext = u0Var.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        u0Var.v2();
                        z40.a aVar = u0Var.viewModel;
                        List list2 = (aVar == null || (r0VarF1 = aVar.f1()) == null) ? null : (List) r0VarF1.getValue();
                        z40.a aVar2 = u0Var.viewModel;
                        qm.n nVar = ((com.disney.wdpro.commons.f) u0Var).crashHelper;
                        Intrinsics.checkNotNullExpressionValue(nVar, "crashHelper");
                        w40.m mVarB = d60.b.b(new d60.a(contextRequireContext, null, list2, aVar2, nVar, u0Var.t2(u0Var.viewModel)), itineraryItem, false, false, null, 14, null);
                        if (mVarB != null) {
                            arrayList2.add(mVarB);
                        }
                    }
                    arrayList.addAll(arrayList2);
                    if (arrayList.isEmpty()) {
                        u0Var.v2();
                        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
                        throw null;
                    }
                    hVar.p2(arrayList);
                }
            } else {
                q40.h hVar2 = u0Var.swapExperiencesModalFragment;
                if (hVar2 != null) {
                    hVar2.s2(u0Var);
                    u0Var.v2();
                    x40.d dVar2 = x40.d.BackgroundBackgroundImageUrl;
                    throw null;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h3(u0 u0Var, a50.e eVar) {
        ItineraryItem itineraryItem;
        androidx.lifecycle.r0<List<i50.m>> r0VarF1;
        a50.n nVar = (a50.n) eVar.a();
        if (nVar != null) {
            if (nVar.getErrorMessage() != null) {
                w50.a aVar = u0Var.itineraryAdapter;
                q40.h hVar = u0Var.swapExperiencesModalFragment;
                if (hVar != null) {
                    hVar.s2(u0Var);
                    u0Var.v2();
                    x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
                    throw null;
                }
            } else {
                ItineraryItem[] updatedItineraryItems = nVar.getUpdatedItineraryItems();
                if (updatedItineraryItems != null) {
                    int length = updatedItineraryItems.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            itineraryItem = null;
                            break;
                        }
                        ItineraryItem itineraryItem2 = updatedItineraryItems[i2];
                        if (!itineraryItem2.getIsExistingPlanItem()) {
                            String experienceId = itineraryItem2.getExperienceId();
                            w40.m mVar = u0Var.recommenderItemToSwap;
                            if (Intrinsics.areEqual(experienceId, mVar != null ? mVar.getFacilityId() : null)) {
                                itineraryItem = itineraryItem2;
                                break;
                            }
                        }
                        i2++;
                    }
                    if (itineraryItem == null) {
                        w50.a aVar2 = u0Var.itineraryAdapter;
                        q40.h hVar2 = u0Var.swapExperiencesModalFragment;
                        if (hVar2 != null) {
                            hVar2.s2(u0Var);
                            u0Var.v2();
                            x40.d dVar2 = x40.d.BackgroundBackgroundImageUrl;
                            throw null;
                        }
                    } else if (u0Var.currentSelectedUIRecommenderItem != null) {
                        w50.a aVar3 = u0Var.itineraryAdapter;
                        z40.a aVar4 = u0Var.viewModel;
                        List list = (aVar4 == null || (r0VarF1 = aVar4.f1()) == null) ? null : (List) r0VarF1.getValue();
                        if (list != null) {
                            Context contextRequireContext = u0Var.requireContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                            u0Var.v2();
                            z40.a aVar5 = u0Var.viewModel;
                            qm.n nVar2 = ((com.disney.wdpro.commons.f) u0Var).crashHelper;
                            Intrinsics.checkNotNullExpressionValue(nVar2, "crashHelper");
                            if (d60.b.b(new d60.a(contextRequireContext, null, list, aVar5, nVar2, u0Var.t2(u0Var.viewModel)), itineraryItem, false, false, null, 14, null) != null) {
                                u0Var.U2();
                                throw null;
                            }
                        }
                        u0Var.N2();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i3(u0 u0Var, a50.e eVar) {
        androidx.lifecycle.r0<String> r0VarB1;
        String str;
        u0Var.N2();
        RemoveItineraryItemAttempt removeItineraryItemAttempt = (RemoveItineraryItemAttempt) eVar.a();
        if (removeItineraryItemAttempt != null) {
            if (removeItineraryItemAttempt.getError() != null) {
                z40.a aVar = u0Var.viewModel;
                if (aVar != null && (r0VarB1 = aVar.B1()) != null && (str = (String) r0VarB1.getValue()) != null) {
                    StringsKt.substringBefore$default(str, ';', (String) null, 2, (Object) null);
                }
                u0Var.v2();
                throw null;
            }
            u0Var.recommenderItemToRemove = null;
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(u0Var), (CoroutineContext) null, (kotlinx.coroutines.r0) null, u0Var.new l(removeItineraryItemAttempt, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j3(u0 u0Var, a50.e eVar) {
        androidx.lifecycle.r0<String> r0VarB1;
        String str;
        u0Var.N2();
        a50.m mVar = (a50.m) eVar.a();
        if (mVar != null) {
            if (mVar.getError() != null) {
                z40.a aVar = u0Var.viewModel;
                if (aVar != null && (r0VarB1 = aVar.B1()) != null && (str = (String) r0VarB1.getValue()) != null) {
                    StringsKt.substringBefore$default(str, Constants.SEMICOLON_STRING, (String) null, 2, (Object) null);
                }
                u0Var.v2();
                throw null;
            }
            u0Var.recommenderItemToRemove = null;
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(u0Var), (CoroutineContext) null, (kotlinx.coroutines.r0) null, u0Var.new m(mVar, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k3(u0 u0Var, a50.e eVar) {
        androidx.lifecycle.r0<String> r0VarB1;
        String str;
        AddMustDoAttempt addMustDoAttempt = (AddMustDoAttempt) eVar.a();
        if (addMustDoAttempt != null) {
            if (addMustDoAttempt.getError() != null) {
                z40.a aVar = u0Var.viewModel;
                if (aVar != null && (r0VarB1 = aVar.B1()) != null && (str = (String) r0VarB1.getValue()) != null) {
                    StringsKt.substringBefore$default(str, Constants.SEMICOLON_STRING, (String) null, 2, (Object) null);
                }
                u0Var.v2();
                throw null;
            }
            if (addMustDoAttempt.getItineraryItemId() != null) {
                w50.a aVar2 = u0Var.itineraryAdapter;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l3(u0 u0Var, a50.e eVar) {
        GetPersonalScheduleItemAttempt getPersonalScheduleItemAttempt = (GetPersonalScheduleItemAttempt) eVar.a();
        if (getPersonalScheduleItemAttempt != null) {
            if (getPersonalScheduleItemAttempt.getError() != null) {
                u0Var.gettingPersonalScheduleItem = false;
                u0Var.N2();
            } else if (u0Var.gettingPersonalScheduleItem && getPersonalScheduleItemAttempt.getPersonalScheduleItem() != null) {
                u0Var.T2();
                throw null;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m3(u0 u0Var, a50.e eVar) {
        u0Var.N2();
        a50.j jVar = (a50.j) eVar.a();
        if (jVar != null) {
            if (jVar.getError() != null) {
                u0Var.v2();
                x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            }
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(u0Var), (CoroutineContext) null, (kotlinx.coroutines.r0) null, u0Var.new j(jVar, null), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    private final void n3(boolean useCache, Date date) {
        P2().pullToRefreshContainer.setEnabled(false);
        P2().pullToRefreshContainer.H();
        this.isRefreshUserTriggered = Boolean.TRUE;
        R2().o0(useCache, date);
        z40.a aVar = this.viewModel;
        if (aVar != null) {
            aVar.t0();
        }
    }

    static /* synthetic */ void o3(u0 u0Var, boolean z, Date date, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            date = null;
        }
        u0Var.n3(z, date);
    }

    private final void startLoading() {
        P2().pullToRefreshContainer.H();
        this.isRefreshUserTriggered = Boolean.TRUE;
        w50.c.p0(R2(), false, null, 3, null);
        z40.a aVar = this.viewModel;
        if (aVar != null) {
            aVar.t0();
        }
    }

    @Override // u50.d
    public void G0() {
        this.swapExperiencesModalFragment = null;
    }

    public void N2() {
        com.google.android.material.bottomsheet.b bVar = this.currentPeekView;
        if (bVar == null || !bVar.isVisible()) {
            return;
        }
        bVar.dismiss();
    }

    public final s9.a Q2() {
        Intrinsics.throwUninitializedPropertyAccessException("dateTimeUtils");
        return null;
    }

    public final MAViewModelFactory<w50.c> S2() {
        MAViewModelFactory<w50.c> mAViewModelFactory = this.myDayViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myDayViewModelFactory");
        return null;
    }

    public final i40.c T2() {
        Intrinsics.throwUninitializedPropertyAccessException("recommenderConfiguration");
        return null;
    }

    public final k40.e U2() {
        Intrinsics.throwUninitializedPropertyAccessException("swapExperienceAnalytics");
        return null;
    }

    public void Y2(NavigationEntry<? extends Object> navigationEntry) {
        if (navigationEntry != null) {
            com.disney.wdpro.commons.d dVarRequireActivity = requireActivity();
            com.disney.wdpro.commons.d dVar = dVarRequireActivity instanceof com.disney.wdpro.commons.d ? dVarRequireActivity : null;
            if (dVar != null) {
                dVar.setTitle("");
                dVar.navigate("", navigationEntry);
            }
        }
    }

    public void a3(w40.m item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.recommenderItemToRemove = item;
        String itemType = item.getItemType();
        if (Intrinsics.areEqual(itemType, ItineraryItem.b.RA.getValue())) {
            z40.a aVar = this.viewModel;
            if (aVar != null) {
                aVar.R();
            }
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(item, null), 3, (Object) null);
            O2();
            return;
        }
        if (Intrinsics.areEqual(itemType, ItineraryItem.b.VQ.getValue())) {
            b3(item);
            return;
        }
        if (Intrinsics.areEqual(itemType, ItineraryItem.b.GENIE_REMINDER.getValue())) {
            Z2(item);
            return;
        }
        if (Intrinsics.areEqual(itemType, ItineraryItem.b.RECOMMENDED_ACTIVITIES.getValue())) {
            N2();
            item.getRecommenderRAActivityContent();
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new f(item, null), 3, (Object) null);
        } else if (Intrinsics.areEqual(itemType, ItineraryItem.b.BUNDLE_BANNER.getValue())) {
            N2();
            item.getBundleBannerContent();
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new g(item, null), 3, (Object) null);
        } else {
            z40.a aVar2 = this.viewModel;
            if (aVar2 != null) {
                aVar2.t1(item.getId());
            }
        }
    }

    @Override // u50.b
    public void b0(Date date) {
        Intrinsics.checkNotNullParameter(date, APIConstants.UrlParams.DATE);
        z40.a aVar = this.viewModel;
        if (aVar != null) {
            aVar.J1(date);
        }
        n3(false, date);
    }

    @SuppressLint({"MutatingSharedPrefs"})
    public void b3(w40.m item) {
        Intrinsics.checkNotNullParameter(item, "item");
        N2();
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new h(item, null), 3, (Object) null);
    }

    public final void d3(z40.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.recommenderSubMenuSharedViewModel = bVar;
    }

    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
        return null;
    }

    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        androidx.lifecycle.r0<i50.l> r0VarB1;
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 3000 && (resultCode == -1 || resultCode == 3001)) {
            z40.a aVar = this.viewModel;
            if (((aVar == null || (r0VarB1 = aVar.b1()) == null) ? null : (i50.l) r0VarB1.getValue()) == null) {
                c3();
                return;
            } else {
                o3(this, true, null, 2, null);
                return;
            }
        }
        if ((requestCode == 2001 && resultCode == 10) || (requestCode == 1002 && resultCode == 1003)) {
            startLoading();
        }
    }

    public boolean onBackPressed() {
        u1 prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            return prePlanningFragment.onBackPressed();
        }
        return true;
    }

    @Override // i40.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.viewModel = (z40.a) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(z40.a.class);
        d3((z40.b) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(z40.b.class));
        return inflater.inflate(b40.h.fragment_itinerary, container, false);
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerDismiss(String tag) {
        this.recommenderItemToRemove = null;
    }

    @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.d
    public void onErrorBannerRetry(String tag) {
        w40.m mVar = this.currentSelectedUIRecommenderItem;
        if (mVar != null) {
            mVar.getId();
        }
        w40.m mVar2 = this.recommenderItemToRemove;
        if (mVar2 == null) {
            o3(this, true, null, 2, null);
        } else if (mVar2 != null) {
            a3(mVar2);
        }
    }

    public void onPause() {
        androidx.lifecycle.r0<Float> r0VarC1;
        androidx.lifecycle.r0<Long> r0VarD1;
        s9.g gVar = s9.g.INSTANCE;
        qm.n nVar = ((com.disney.wdpro.commons.f) this).crashHelper;
        Intrinsics.checkNotNullExpressionValue(nVar, "crashHelper");
        z40.a aVar = this.viewModel;
        Float f2 = null;
        Long l2 = (aVar == null || (r0VarD1 = aVar.d1()) == null) ? null : (Long) r0VarD1.getValue();
        z40.a aVar2 = this.viewModel;
        if (aVar2 != null && (r0VarC1 = aVar2.c1()) != null) {
            f2 = (Float) r0VarC1.getValue();
        }
        Intent intent = requireActivity().getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        gVar.a(nVar, "RecommenderItineraryTime", l2, f2, intent);
        super/*com.disney.wdpro.commons.f*/.onPause();
    }

    public void onResume() {
        boolean z;
        androidx.lifecycle.r0<i50.l> r0VarB1;
        androidx.lifecycle.r0<Long> r0VarD1;
        androidx.lifecycle.r0<Float> r0VarC1;
        Intent intent = requireActivity().getIntent();
        int intExtra = intent.getIntExtra("level", -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        z40.a aVar = this.viewModel;
        if (aVar != null && (r0VarC1 = aVar.c1()) != null) {
            r0VarC1.setValue(Float.valueOf(intExtra / intExtra2));
        }
        z40.a aVar2 = this.viewModel;
        if (aVar2 != null && (r0VarD1 = aVar2.d1()) != null) {
            r0VarD1.setValue(Long.valueOf(System.nanoTime()));
        }
        boolean z2 = true;
        if (getSharedPreferences().getBoolean(VirtualQueueConstants.HAS_REMOVED_GUESTS, false)) {
            z40.a aVar3 = this.viewModel;
            if (((aVar3 == null || (r0VarB1 = aVar3.b1()) == null) ? null : (i50.l) r0VarB1.getValue()) == null) {
                c3();
                z = false;
            } else {
                o3(this, false, null, 2, null);
                z = true;
            }
            getSharedPreferences().edit().remove(VirtualQueueConstants.HAS_REMOVED_GUESTS).apply();
        } else {
            z = false;
        }
        s9.j.Companion companion = s9.j.INSTANCE;
        AuthenticationManager authenticationManager = ((com.disney.wdpro.commons.f) this).authenticationManager;
        Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
        if (companion.a(authenticationManager, getSharedPreferences())) {
            z40.a aVar4 = this.viewModel;
            if (aVar4 != null) {
                aVar4.a0(true);
            }
            R2().B0();
            getSharedPreferences().edit().putString("recommenderLastUserId", ((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid()).apply();
        }
        OrionHubActions activity = getActivity();
        OrionHubActions orionHubActions = activity instanceof OrionHubActions ? activity : null;
        if (orionHubActions != null) {
            LocalDate displayDate = orionHubActions.getDisplayDate();
            if (displayDate != null) {
                z40.a aVar5 = this.viewModel;
                if (aVar5 != null) {
                    String string = displayDate.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    aVar5.I1(string);
                }
                s9.a aVarQ2 = Q2();
                String string2 = displayDate.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                n3(false, k50.a.a(aVarQ2, string2, null, 2, null));
                z = true;
            }
            if (!orionHubActions.shouldRefreshPlans() || getSharedPreferences().getBoolean("recommenderExternalRefreshPlans", false) || getSharedPreferences().getBoolean("ignoreRefresh", false)) {
                z2 = z;
            } else {
                getSharedPreferences().edit().putBoolean("recommenderExternalRefreshPlans", true).apply();
                o3(this, false, null, 2, null);
            }
            z = z2;
        }
        if (!z) {
            o3(this, false, null, 2, null);
        }
        getSharedPreferences().edit().putBoolean("ignoreRefresh", false).apply();
        super/*com.disney.wdpro.commons.f*/.onResume();
    }

    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        e3();
        s9.j.Companion companion = s9.j.INSTANCE;
        AuthenticationManager authenticationManager = ((com.disney.wdpro.commons.f) this).authenticationManager;
        Intrinsics.checkNotNullExpressionValue(authenticationManager, "authenticationManager");
        if (companion.a(authenticationManager, getSharedPreferences())) {
            z40.a aVar = this.viewModel;
            if (aVar != null) {
                aVar.a0(true);
            }
            R2().B0();
            getSharedPreferences().edit().putString("recommenderLastUserId", ((com.disney.wdpro.commons.f) this).authenticationManager.getUserSwid()).apply();
        }
        P2().itineraryRvContent.w(new c());
        this.isInitialLoad = true;
        v2();
        throw null;
    }

    @Override // i40.b
    protected void x2(m40.b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.x2(provider);
        provider.a();
        throw null;
    }
}
