package p40;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.disney.wdpro.profile_ui.utils.RecyclerViewConstants;
import com.disney.wdpro.recommender.ui.utils.LockSwipeViewPager;
import com.disney.wdpro.service.business.APIConstants;
import com.disney.wdpro.service.business.DestinationCode;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import s9.C0145e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 Â\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002Ã\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\u0006J#\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u0006J\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\n¢\u0006\u0004\b%\u0010\u0018J-\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010'\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b-\u0010.J!\u00100\u001a\u00020\u00072\u0006\u0010/\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010*H\u0016¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0007¢\u0006\u0004\b2\u0010\u0006J\r\u00103\u001a\u00020\u0007¢\u0006\u0004\b3\u0010\u0006J\r\u00104\u001a\u00020\u0007¢\u0006\u0004\b4\u0010\u0006J\u0015\u00107\u001a\u00020\u00072\u0006\u00106\u001a\u000205¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\u0007¢\u0006\u0004\b9\u0010\u0006J\r\u0010:\u001a\u00020\u0007¢\u0006\u0004\b:\u0010\u0006J\r\u0010;\u001a\u00020\u0007¢\u0006\u0004\b;\u0010\u0006J%\u0010@\u001a\u00020\n2\u0006\u0010<\u001a\u00020\u00012\u0006\u0010=\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0007H\u0016¢\u0006\u0004\bB\u0010\u0006J\u000f\u0010C\u001a\u00020\u0007H\u0016¢\u0006\u0004\bC\u0010\u0006J\u000f\u0010D\u001a\u00020\u0007H\u0016¢\u0006\u0004\bD\u0010\u0006J\u0017\u0010F\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\nH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\nH\u0016¢\u0006\u0004\bH\u0010\u0018J\u0015\u0010J\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u0001¢\u0006\u0004\bJ\u0010KJ\u001f\u0010N\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u000f2\b\b\u0002\u0010M\u001a\u00020\n¢\u0006\u0004\bN\u0010OJ\u0019\u0010Q\u001a\u00020\u00072\n\b\u0002\u0010P\u001a\u0004\u0018\u00010*¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\bS\u0010GJ\r\u0010T\u001a\u00020\u0007¢\u0006\u0004\bT\u0010\u0006J\u001f\u0010W\u001a\u00020\u00072\u0010\b\u0002\u0010V\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010U¢\u0006\u0004\bW\u0010XJ\u001f\u0010Z\u001a\u00020\u00072\u0010\b\u0002\u0010Y\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010U¢\u0006\u0004\bZ\u0010XJ\r\u0010[\u001a\u00020\n¢\u0006\u0004\b[\u0010\u0018J\u001b\u0010_\u001a\u00020\u00072\f\u0010^\u001a\b\u0012\u0004\u0012\u00020]0\\¢\u0006\u0004\b_\u0010`J\u0015\u0010c\u001a\u00020\u00072\u0006\u0010b\u001a\u00020a¢\u0006\u0004\bc\u0010dJ\u0015\u0010g\u001a\u00020\u00072\u0006\u0010f\u001a\u00020e¢\u0006\u0004\bg\u0010hJ\u0017\u0010k\u001a\u00020\u00072\u0006\u0010j\u001a\u00020iH\u0016¢\u0006\u0004\bk\u0010lJ\u0017\u0010n\u001a\u00020\u00072\u0006\u0010m\u001a\u00020\"H\u0016¢\u0006\u0004\bn\u0010oJ-\u0010s\u001a\u00020\u00072\u000e\u0010r\u001a\n\u0012\u0004\u0012\u00020q\u0018\u00010p2\u000e\u0010^\u001a\n\u0012\u0004\u0012\u00020]\u0018\u00010\\¢\u0006\u0004\bs\u0010tJ\u0017\u0010u\u001a\u00020a2\b\u0010I\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bu\u0010vR\"\u0010x\u001a\u00020w8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u0019\u0010\u007f\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R,\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001c\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R)\u0010<\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b<\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R*\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0005\b\u0094\u0001\u0010\u001fR\u0019\u0010\u0095\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0019\u0010\u0097\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0096\u0001R,\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R+\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009f\u0001\u0010\u008b\u0001\u001a\u0006\b \u0001\u0010\u008d\u0001\"\u0006\b¡\u0001\u0010\u008f\u0001R,\u0010£\u0001\u001a\u0005\u0018\u00010¢\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R\u001c\u0010ª\u0001\u001a\u0005\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R)\u0010¬\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¬\u0001\u0010\u00ad\u0001\u001a\u0006\b®\u0001\u0010¯\u0001\"\u0006\b°\u0001\u0010±\u0001R)\u0010²\u0001\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b²\u0001\u0010\u00ad\u0001\u001a\u0006\b³\u0001\u0010¯\u0001\"\u0006\b´\u0001\u0010±\u0001R!\u0010º\u0001\u001a\u00030µ\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001R*\u0010¼\u0001\u001a\u00030»\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001¨\u0006Ä\u0001"}, d2 = {"Lp40/u1;", "Li40/b;", "Lvo/a;", "Lp40/m$b;", "Lp40/q$b;", "<init>", "()V", "", "h3", "r3", "", "advancingFromConflict", "skipNextPage", "B2", "(ZZ)V", "", "pageValue", "isOnBackPressed", "s3", "(IZ)I", "pageIndex", "Y2", "(I)Z", "Z2", "()Z", "j3", "X2", "l3", "Lp40/q$c;", "type", "m3", "(Lp40/q$c;)V", "Li50/c;", "conflictType", "Lp40/q;", "F2", "(Lp40/q$c;Li50/c;)Lp40/q;", "S2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "k3", "V2", "d3", "Lb60/l;", "stateChangeListener", "e3", "(Lb60/l;)V", "D2", "hideLoader", "n3", "currentFragment", "currentPosition", "Lm40/c;", "newEntryPoint", "p3", "(Li40/b;ILm40/c;)Z", "onResume", "onPause", "onDestroyView", "hidden", "onHiddenChanged", "(Z)V", "onBackPressed", "fragment", "a3", "(Li40/b;)Z", "page", "isConflict", "U2", "(IZ)V", "args", "q3", "(Landroid/os/Bundle;)V", "b3", "H2", "Lkotlin/Function0;", "fadeOutCallback", "K2", "(Lkotlin/jvm/functions/Function0;)V", "fadeInCallback", "I2", "W2", "", "Li50/a;", "conflicts", "E2", "([Li50/a;)V", "", "text", "f3", "(Ljava/lang/String;)V", "", "alpha", "g3", "(F)V", "Lp40/m;", "downForMaintenanceFragment", "t1", "(Lp40/m;)V", "errorFragment", "c2", "(Lp40/q;)V", "", "Li50/m;", APIConstants.JsonKeys.GUESTS, "o3", "(Ljava/util/List;[Li50/a;)V", "R2", "(Li40/b;)Ljava/lang/String;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lz40/a;", "viewModel", "Lz40/a;", "Ll50/a;", "viewPagerAdapter", "Ll50/a;", "getViewPagerAdapter", "()Ll50/a;", "setViewPagerAdapter", "(Ll50/a;)V", "Lm40/h;", "transitionAnimationController", "Lm40/h;", "Li40/b;", "O2", "()Li40/b;", "setCurrentFragment", "(Li40/b;)V", "prevErrorType", "Lp40/q$c;", "getPrevErrorType", "()Lp40/q$c;", "setPrevErrorType", "hasSeenWelcomePage", "Z", "continueIfAuthenticated", "Lp40/a1;", "loaderFragment", "Lp40/a1;", "getLoaderFragment", "()Lp40/a1;", "setLoaderFragment", "(Lp40/a1;)V", "conflictFragment", "N2", "setConflictFragment", "Lp40/d1;", "uiFragment", "Lp40/d1;", "getUiFragment", "()Lp40/d1;", "setUiFragment", "(Lp40/d1;)V", "Landroidx/viewpager/widget/ViewPager$j;", "pageChangeListener", "Landroidx/viewpager/widget/ViewPager$j;", "currentPage", "I", "P2", "()I", "setCurrentPage", "(I)V", "previousPage", "T2", "setPreviousPage", "Lb50/t;", "binding$delegate", "Ly40/d;", "M2", "()Lb50/t;", "binding", "Ls40/a;", "facilityManager", "Ls40/a;", "Q2", "()Ls40/a;", "setFacilityManager", "(Ls40/a;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nPrePlanningFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrePlanningFragment.kt\ncom/disney/wdpro/recommender/core/fragments/PrePlanningFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,1396:1\n1869#2,2:1397\n1869#2,2:1400\n1#3:1399\n32#4,8:1402\n32#4,8:1410\n32#4,8:1418\n32#4,8:1426\n32#4,8:1436\n1400#5,2:1434\n*S KotlinDebug\n*F\n+ 1 PrePlanningFragment.kt\ncom/disney/wdpro/recommender/core/fragments/PrePlanningFragment\n*L\n218#1:1397,2\n375#1:1400,2\n908#1:1402,8\n912#1:1410,8\n916#1:1418,8\n928#1:1426,8\n957#1:1436,8\n942#1:1434,2\n*E\n"})
public final class u1 extends i40.b implements vo.a, m.b, q.b {
    private i40.b conflictFragment;
    private boolean continueIfAuthenticated;
    private i40.b currentFragment;
    private boolean hasSeenWelcomePage;
    private a1 loaderFragment;
    private ViewPager.j pageChangeListener;
    private q.c prevErrorType;
    private int previousPage;

    @Inject
    public com.disney.wdpro.commons.x time;
    private m40.h transitionAnimationController;
    private d1 uiFragment;
    private z40.a viewModel;
    private l50.a viewPagerAdapter;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(u1.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentPreplanningBinding;", 0))};
    public static final int $stable = 8;
    private int currentPage = 1;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final s9.d binding = C0145e.a(this, c.INSTANCE);

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[m40.c.values().length];
            try {
                iArr[m40.c.Onboarding_DayOf_NotOnboarded.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m40.c.Onboarding_DayOf_Onboarded.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m40.c.Onboarding_PreArrival.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[m40.c.Onboarding_RopeDrop.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[m40.c.Onboarding_ParkHopper.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DestinationCode.values().length];
            try {
                iArr2[DestinationCode.WDW.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[q.c.values().length];
            try {
                iArr3[q.c.VQ.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[q.c.VQnoRetry.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[q.c.Itinerary.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[q.c.PriorityExperiencesSelection.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[q.c.BuildItinerary.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[q.c.BuildRecommendations.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[q.c.Conflict.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[q.c.PriorityExperiences.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[q.c.DateAndPark.ordinal()] = 9;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[q.c.GetLinkedGuests.ordinal()] = 10;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[q.c.VQ_V3.ordinal()] = 11;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[q.c.EA.ordinal()] = 12;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[q.c.EAFlex.ordinal()] = 13;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[q.c.GeniePlus.ordinal()] = 14;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class c extends FunctionReferenceImpl implements Function1<View, b50.t> {
        public static final c INSTANCE = new c();

        c() {
            super(1, b50.t.class, "bind", "bind(Landroid/view/View;)Lcom/disney/wdpro/recommender/databinding/FragmentPreplanningBinding;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final b50.t invoke(View view) {
            Intrinsics.checkNotNullParameter(view, "p0");
            return b50.t.a(view);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class d implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        d(Function1 function1) {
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
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.PrePlanningFragment$setFragmentNameAlpha$1$1", f = "PrePlanningFragment.kt", i = {}, l = {896}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ float $alpha;
        final /* synthetic */ TextView $this_apply;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(TextView textView, float f, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$this_apply = textView;
            this.$alpha = f;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.$this_apply, this.$alpha, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.z0.b(150L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$this_apply.setAlpha(this.$alpha);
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
    private final void B2(boolean advancingFromConflict, boolean skipNextPage) {
        int i;
        androidx.lifecycle.r0<m40.c> r0VarL1;
        androidx.lifecycle.r0<m40.c> r0VarL2;
        int i2 = skipNextPage ? 2 : 1;
        i40.b bVar = this.currentFragment;
        if (bVar instanceof b2) {
            m40.c cVar = m40.c.Onboarding_DayOf_Onboarded;
            z40.a aVar = this.viewModel;
            if (cVar != ((aVar == null || (r0VarL2 = aVar.l1()) == null) ? null : (m40.c) r0VarL2.getValue())) {
                m40.c cVar2 = m40.c.Onboarding_DayOf_NotOnboarded;
                z40.a aVar2 = this.viewModel;
                if (cVar2 == ((aVar2 == null || (r0VarL1 = aVar2.l1()) == null) ? null : (m40.c) r0VarL1.getValue())) {
                    if (!Z2()) {
                        i = i2 + 1;
                        if (j3()) {
                            i2 += 2;
                        } else {
                            i2 = i;
                        }
                    }
                }
            } else if (!Z2()) {
                i = i2 + 1;
                if (j3()) {
                    i2 += 2;
                } else {
                    i2 = i;
                }
            }
        } else if (bVar instanceof y0) {
            if (j3()) {
                i2++;
            }
        } else if (bVar instanceof h0) {
            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.GetGeniePlusFragment");
            ((h0) bVar).N2();
        }
        U2(t3(this, M2().viewPager.getCurrentItem() + i2, false, 2, null), advancingFromConflict);
    }

    static /* synthetic */ void C2(u1 u1Var, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        u1Var.B2(z, z2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final q F2(q.c type, i50.c conflictType) throws NoWhenBranchMatchedException {
        switch (b.$EnumSwitchMapping$2[type.ordinal()]) {
            case 1:
                q.Companion aVar = q.INSTANCE;
                v2();
                x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            case 2:
                q.Companion aVar2 = q.INSTANCE;
                v2();
                x40.d dVar2 = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            case 3:
                q.Companion aVar3 = q.INSTANCE;
                v2();
                x40.d dVar3 = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            case 4:
                q.Companion aVar4 = q.INSTANCE;
                v2();
                x40.d dVar4 = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            case 5:
            case 6:
                q.Companion aVar5 = q.INSTANCE;
                v2();
                x40.d dVar5 = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            case 7:
                if (conflictType == null) {
                    return q.INSTANCE.a("", "", "", null, type, conflictType);
                }
                v2();
                throw null;
            case 8:
                q.Companion aVar6 = q.INSTANCE;
                v2();
                x40.d dVar6 = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            case 9:
                q.Companion aVar7 = q.INSTANCE;
                v2();
                x40.d dVar7 = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            case 10:
                q.Companion aVar8 = q.INSTANCE;
                v2();
                x40.d dVar8 = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            case 11:
                q.Companion aVar9 = q.INSTANCE;
                v2();
                x40.d dVar9 = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            case RecyclerViewConstants.VIEW_AVATAR_SELECTOR_TYPE /* 12 */:
                q.Companion aVar10 = q.INSTANCE;
                v2();
                x40.d dVar10 = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            case 13:
                q.Companion aVar11 = q.INSTANCE;
                v2();
                x40.d dVar11 = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            case 14:
                q.Companion aVar12 = q.INSTANCE;
                v2();
                x40.d dVar12 = x40.d.BackgroundBackgroundImageUrl;
                throw null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    static /* synthetic */ q G2(u1 u1Var, q.c cVar, i50.c cVar2, int i, Object obj) {
        if ((i & 2) != 0) {
            cVar2 = null;
        }
        return u1Var.F2(cVar, cVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void J2(u1 u1Var, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        u1Var.I2(function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void L2(u1 u1Var, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        u1Var.K2(function0);
    }

    private final boolean X2() {
        androidx.lifecycle.r0<Boolean> r0VarF1;
        z40.a aVar = this.viewModel;
        if ((aVar == null || (r0VarF1 = aVar.F1()) == null) ? false : Intrinsics.areEqual(r0VarF1.getValue(), Boolean.TRUE)) {
            return false;
        }
        v2();
        x40.a aVar2 = x40.a.DashboardAllowStatusUpdates;
        throw null;
    }

    private final boolean Y2(int pageIndex) {
        return pageIndex >= 0 && pageIndex < 0;
    }

    private final boolean Z2() {
        androidx.lifecycle.r0<Boolean> r0VarG1;
        z40.a aVar = this.viewModel;
        if ((aVar == null || (r0VarG1 = aVar.G1()) == null) ? false : Intrinsics.areEqual(r0VarG1.getValue(), Boolean.TRUE)) {
            return false;
        }
        v2();
        x40.a aVar2 = x40.a.DashboardAllowStatusUpdates;
        throw null;
    }

    public static /* synthetic */ void c3(u1 u1Var, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        u1Var.b3(z);
    }

    private final void h3() {
        androidx.lifecycle.r0<q.c> r0VarD0;
        z40.a aVar = this.viewModel;
        if (aVar == null || (r0VarD0 = aVar.d0()) == null) {
            return;
        }
        r0VarD0.observe(getViewLifecycleOwner(), new d(new Function1() { // from class: p40.t1
            public final Object invoke(Object obj) {
                return u1.i3(this.a, (q.c) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i3(u1 u1Var, q.c cVar) {
        if (cVar != null && cVar != u1Var.prevErrorType) {
            u1Var.prevErrorType = cVar;
            u1Var.m3(cVar);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    private final boolean j3() {
        androidx.lifecycle.r0<Boolean> r0VarV0;
        boolean z;
        String str;
        androidx.lifecycle.r0<String> r0VarB1;
        androidx.lifecycle.r0<i50.i> r0VarT0;
        if (b.$EnumSwitchMapping$1[s2().ordinal()] == 1) {
            z40.a aVar = this.viewModel;
            if (((aVar == null || (r0VarT0 = aVar.T0()) == null) ? null : (i50.i) r0VarT0.getValue()) != i50.i.RESORT_GUEST) {
                s9.i.Companion aVar2 = s9.i.INSTANCE;
                z40.a aVar3 = this.viewModel;
                if (aVar3 == null || (r0VarB1 = aVar3.B1()) == null || (str = (String) r0VarB1.getValue()) == null) {
                    str = "";
                }
                Q2();
                if (aVar2.d(str, null, getTime())) {
                    z = true;
                }
            }
            z = false;
        } else {
            z40.a aVar4 = this.viewModel;
            if ((aVar4 == null || (r0VarV0 = aVar4.V0()) == null) ? false : Intrinsics.areEqual(r0VarV0.getValue(), Boolean.TRUE)) {
                z = false;
            } else {
                z = true;
            }
        }
        return !X2() || z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void l3() throws NoWhenBranchMatchedException {
        i50.a[] aVarArr;
        i50.a aVar;
        androidx.lifecycle.r0<i50.a[]> r0VarB0;
        View view;
        View view2;
        int i = b.$EnumSwitchMapping$0[t2(this.viewModel).ordinal()];
        if (i == 1 || i == 2 || i == 3 || i == 5) {
            z40.a aVar2 = this.viewModel;
            if (aVar2 == null || (r0VarB0 = aVar2.b0()) == null || (aVarArr = (i50.a[]) r0VarB0.getValue()) == null) {
                aVarArr = new i50.a[0];
            }
            int length = aVarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    aVar = null;
                    break;
                }
                aVar = aVarArr[i2];
                if (aVar.getConflictType() == i50.c.NO_TICKET || aVar.getConflictType() == i50.c.NO_PARK_PASS) {
                    break;
                } else {
                    i2++;
                }
            }
            if (aVar != null) {
                q qVarF2 = F2(q.c.Conflict, aVar.getConflictType());
                this.conflictFragment = qVarF2;
                Intrinsics.checkNotNull(qVarF2, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
                qVarF2.K2(this);
                hideLoader();
            }
        } else {
            p40.b bVarA = p40.b.INSTANCE.a();
            this.conflictFragment = bVarA;
            Intrinsics.checkNotNull(bVarA, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ConflictFragment");
            if (!bVarA.isVisible()) {
                FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                androidx.fragment.app.m0 m0VarR = childFragmentManager.r();
                Intrinsics.checkNotNullExpressionValue(m0VarR, "beginTransaction()");
                m0VarR.v(b40.f.problem_fragment_container, bVarA);
                m0VarR.l();
            }
        }
        i40.b bVar = this.currentFragment;
        if (bVar != null && (view2 = bVar.getView()) != null) {
            view2.setImportantForAccessibility(4);
        }
        if (M2().viewPager.isEnabled()) {
            M2().viewPager.setEnabled(false);
            a1 a1Var = this.loaderFragment;
            if (a1Var != null && (view = a1Var.getView()) != null) {
                view.setImportantForAccessibility(4);
            }
        }
        if (this.conflictFragment instanceof q) {
            f3("");
            L2(this, null, 1, null);
        } else {
            v2();
            x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
    }

    private final void m3(q.c type) {
        androidx.lifecycle.r0<Integer> r0VarG1;
        if (type == q.c.VQ) {
            z40.a aVar = this.viewModel;
            if (aVar != null && (r0VarG1 = aVar.g1()) != null) {
            }
            v2();
            x40.c cVar = x40.c.BackgroundProgressActiveStarIdleStart;
            throw null;
        }
        q qVarG2 = G2(this, type, null, 2, null);
        this.conflictFragment = qVarG2;
        Intrinsics.checkNotNull(qVarG2, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.ErrorFragment");
        qVarG2.K2(this);
        hideLoader();
        f3("");
    }

    private final void r3() {
        Pair pair = TuplesKt.to("current", Integer.valueOf(this.currentPage));
        l50.a aVar = this.viewPagerAdapter;
        Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.adapters.ViewPagerAdapter");
        MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("total", String.valueOf(aVar.c()))});
        LockSwipeViewPager lockSwipeViewPager = M2().viewPager;
        v2();
        x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    private final int s3(int pageValue, boolean isOnBackPressed) {
        int i;
        int i2 = 0 * 2;
        if (s2() == DestinationCode.DLR) {
            i = pageValue;
            for (int i3 = 0; !Y2(i) && i3 < i2; i3++) {
                if (!isOnBackPressed) {
                    i++;
                    if (i >= 0) {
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
        if (Y2(i)) {
            return i;
        }
        ((com.disney.wdpro.commons.f) this).crashHelper.recordHandledException(new IllegalStateException("No valid page found within iteration limit. pageValue " + pageValue));
        if (Y2(0)) {
            return 0;
        }
        IllegalStateException illegalStateException = new IllegalStateException("Page 0 is not valid.");
        ((com.disney.wdpro.commons.f) this).crashHelper.recordHandledException(illegalStateException);
        throw illegalStateException;
    }

    static /* synthetic */ int t3(u1 u1Var, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return u1Var.s3(i, z);
    }

    public final void D2() {
        d1 d1Var = this.uiFragment;
        if (d1Var != null) {
            d1Var.E2();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void E2(i50.a[] conflicts) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(conflicts, "conflicts");
        if (conflicts.length != 0) {
            l3();
        } else {
            i40.b bVar = this.conflictFragment;
            C2(this, bVar != null ? bVar.isVisible() : false, false, 2, null);
        }
    }

    public final void H2() {
        androidx.lifecycle.r0<m40.c> r0VarL1;
        z40.a aVar = this.viewModel;
        if (aVar != null && (r0VarL1 = aVar.l1()) != null) {
            r0VarL1.setValue((Object) null);
        }
        requireActivity().finish();
    }

    public final void I2(Function0<Unit> fadeInCallback) {
        isAdded();
    }

    public final void K2(Function0<Unit> fadeOutCallback) {
        isAdded();
    }

    public final b50.t M2() {
        return (b50.t) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: renamed from: N2, reason: from getter */
    public final i40.b getConflictFragment() {
        return this.conflictFragment;
    }

    /* JADX INFO: renamed from: O2, reason: from getter */
    public final i40.b getCurrentFragment() {
        return this.currentFragment;
    }

    /* JADX INFO: renamed from: P2, reason: from getter */
    public final int getCurrentPage() {
        return this.currentPage;
    }

    public final s40.a Q2() {
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    public final String R2(i40.b fragment) {
        if ((fragment instanceof o2) || (fragment instanceof j1)) {
            return "";
        }
        if (fragment instanceof l) {
            v2();
            x40.d dVar = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        if (fragment instanceof h) {
            v2();
            x40.d dVar2 = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        if (fragment instanceof g1) {
            v2();
            x40.d dVar3 = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        if (fragment instanceof k0) {
            v2();
            x40.d dVar4 = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        if (fragment instanceof b2) {
            v2();
            x40.d dVar5 = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        if (fragment instanceof q1) {
            v2();
            x40.d dVar6 = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        if (fragment instanceof y0) {
            v2();
            x40.d dVar7 = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        if (fragment instanceof c0) {
            v2();
            x40.d dVar8 = x40.d.BackgroundBackgroundImageUrl;
            throw null;
        }
        if (!(fragment instanceof g0)) {
            return "";
        }
        v2();
        x40.d dVar9 = x40.d.BackgroundBackgroundImageUrl;
        throw null;
    }

    /* JADX INFO: renamed from: S2, reason: from getter */
    public final boolean getHasSeenWelcomePage() {
        return this.hasSeenWelcomePage;
    }

    /* JADX INFO: renamed from: T2, reason: from getter */
    public final int getPreviousPage() {
        return this.previousPage;
    }

    public final void U2(int page, boolean isConflict) {
        int i;
        int i2;
        int currentItem = M2().viewPager.getCurrentItem();
        if (currentItem == page) {
            return;
        }
        i40.b bVar = this.currentFragment;
        if (bVar instanceof j1) {
            Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.OpeningFragment");
            ((j1) bVar).w2();
        }
        int i3 = 0;
        boolean z = page > currentItem;
        int iAbs = Math.abs(currentItem - page);
        int i4 = currentItem - 1;
        if (z) {
            i4 = currentItem + 1;
        }
        while (i3 < iAbs && i4 >= 0) {
            Integer num = null;
            Intrinsics.checkNotNull((Object) null);
            if (i4 >= num.intValue()) {
                return;
            }
            if (i3 == iAbs - 1) {
                isAdded();
            }
            if (z) {
                i2 = i4 + 1;
                i = i2;
            } else {
                i = i4 - 1;
                i2 = iAbs;
            }
            this.currentPage = i2;
            r3();
            i3++;
            i4 = i;
        }
    }

    public final void V2() {
        d1 d1Var = this.uiFragment;
        if (d1Var != null) {
            d1Var.I2();
        }
    }

    public final boolean W2() {
        v2();
        x40.a aVar = x40.a.DashboardAllowStatusUpdates;
        throw null;
    }

    public final boolean a3(i40.b fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return Intrinsics.areEqual(this.currentFragment, fragment);
    }

    public final void b3(boolean skipNextPage) {
        v2();
        throw null;
    }

    @Override // p40.q.b
    public void c2(q errorFragment) {
        Intrinsics.checkNotNullParameter(errorFragment, "errorFragment");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        androidx.fragment.app.m0 m0VarR = childFragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(m0VarR, "beginTransaction()");
        m0VarR.u(errorFragment);
        m0VarR.l();
    }

    public final void d3() {
        d1 d1Var = this.uiFragment;
        if (d1Var != null) {
            d1Var.L2();
        }
    }

    public final void e3(b60.l stateChangeListener) {
        Intrinsics.checkNotNullParameter(stateChangeListener, "stateChangeListener");
        d1 d1Var = this.uiFragment;
        if (d1Var != null) {
            d1Var.M2(stateChangeListener);
        }
    }

    public final void f3(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        a1 a1Var = this.loaderFragment;
        if (a1Var != null && (a1Var == null || a1Var.C2())) {
            text = null;
        }
        if (text == null) {
            text = "";
        }
        M2().fragmentNameDisplay.setText(text);
        M2().fragmentNameDisplay.setContentDescription(text);
        if (StringsKt.isBlank(text)) {
            return;
        }
        M2().fragmentNameDisplay.requestFocus();
    }

    public final void g3(float alpha) {
        TextView textView = M2().fragmentNameDisplay;
        androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(viewLifecycleOwner), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(textView, alpha, null), 3, (Object) null);
    }

    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public final void hideLoader() {
        androidx.lifecycle.r0<m40.c> r0VarL1;
        z40.a aVar = this.viewModel;
        if (((aVar == null || (r0VarL1 = aVar.l1()) == null) ? null : (m40.c) r0VarL1.getValue()) != null) {
            a1 a1Var = this.loaderFragment;
            if (a1Var != null) {
                a1Var.hideLoading();
            }
            n3();
        }
    }

    public final void k3() {
        d1 d1Var = this.uiFragment;
        if (d1Var != null) {
            d1Var.P2();
        }
    }

    public final void n3() {
        f3(R2(this.currentFragment));
        g3(1.0f);
    }

    public final void o3(List<? extends i50.m> guests, i50.a[] conflicts) {
        androidx.lifecycle.r0<i50.a[]> r0VarB0;
        v0.Companion aVar = v0.INSTANCE;
        if (guests == null) {
            guests = CollectionsKt.emptyList();
        }
        if (conflicts == null) {
            conflicts = new i50.a[0];
        }
        v0 v0VarA = aVar.a(guests, conflicts);
        this.conflictFragment = v0VarA;
        Intrinsics.checkNotNull(v0VarA, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.fragments.JAMFragment");
        if (!v0VarA.isVisible()) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            androidx.fragment.app.m0 m0VarR = childFragmentManager.r();
            Intrinsics.checkNotNullExpressionValue(m0VarR, "beginTransaction()");
            m0VarR.v(b40.f.problem_fragment_container, v0VarA);
            m0VarR.l();
        }
        z40.a aVar2 = this.viewModel;
        if (aVar2 == null || (r0VarB0 = aVar2.b0()) == null) {
            return;
        }
        r0VarB0.setValue(new i50.a[0]);
    }

    public boolean onBackPressed() {
        v2();
        throw null;
    }

    @Override // i40.b
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        Object applicationContext = context != null ? context.getApplicationContext() : null;
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        ((m40.b) applicationContext).a();
        throw null;
    }

    public void onDestroyView() {
        ViewPager viewPagerFindViewById;
        View view = getView();
        if (view != null && (viewPagerFindViewById = view.findViewById(b40.f.view_pager)) != null) {
            ViewPager.j jVar = this.pageChangeListener;
            if (jVar != null) {
                viewPagerFindViewById.J(jVar);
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
            z40.a aVar = this.viewModel;
            if (aVar != null) {
                aVar.q1();
                return;
            }
            return;
        }
        z40.a aVar2 = this.viewModel;
        if (aVar2 != null) {
            aVar2.v1();
        }
    }

    public void onPause() {
        z40.a aVar = this.viewModel;
        if (aVar != null) {
            aVar.q1();
        }
        super/*com.disney.wdpro.commons.f*/.onPause();
    }

    public void onResume() {
        z40.a aVar;
        super/*com.disney.wdpro.commons.f*/.onResume();
        if (!isHidden() && (aVar = this.viewModel) != null) {
            aVar.v1();
        }
        if (this.continueIfAuthenticated && ((com.disney.wdpro.commons.f) this).authenticationManager.isUserAuthenticated()) {
            this.continueIfAuthenticated = false;
            c3(this, false, 1, null);
        }
    }

    @Override // i40.b
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        h3();
        v2();
        throw null;
    }

    public final boolean p3(i40.b currentFragment, int currentPosition, m40.c newEntryPoint) {
        Intrinsics.checkNotNullParameter(currentFragment, "currentFragment");
        Intrinsics.checkNotNullParameter(newEntryPoint, "newEntryPoint");
        return false;
    }

    public final void q3(Bundle args) {
        int i;
        if (args == null || (i = args.getInt("merlinStep", -1)) <= -1) {
            return;
        }
        U2(i, false);
    }

    @Override // p40.m.b
    public void t1(m downForMaintenanceFragment) {
        Intrinsics.checkNotNullParameter(downForMaintenanceFragment, "downForMaintenanceFragment");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        androidx.fragment.app.m0 m0VarR = childFragmentManager.r();
        Intrinsics.checkNotNullExpressionValue(m0VarR, "beginTransaction()");
        m0VarR.u(downForMaintenanceFragment);
        m0VarR.l();
    }
}
