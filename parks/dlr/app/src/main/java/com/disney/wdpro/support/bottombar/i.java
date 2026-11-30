package com.disney.wdpro.support.bottombar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.secommerce.SpecialEventCommerceConstants;
import com.disney.wdpro.support.views.BottomBarImageView;
import com.google.android.material.tabs.TabLayout;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 W2\u00020\u00012\u00020\u0002:\u0003XYZB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0011\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J!\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u001dH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0013H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00052\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0005H\u0016¢\u0006\u0004\b0\u0010\u0004R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00103R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u0002010;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR(\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bF\u0010G\u0012\u0004\bL\u0010\u0004\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0018\u0010U\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006["}, d2 = {"Lcom/disney/wdpro/support/bottombar/i;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/support/bottombar/b;", "<init>", "()V", "", "e0", "", "index", "Lcom/disney/wdpro/support/bottombar/k;", "item", "itemCount", "Landroid/view/View;", "i0", "(ILcom/disney/wdpro/support/bottombar/k;I)Landroid/view/View;", "Landroid/content/Context;", "context", "j0", "(Lcom/disney/wdpro/support/bottombar/k;Landroid/content/Context;II)Landroid/view/View;", "", "g0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p0", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/disney/wdpro/support/bottombar/b$a;", "listener", "y", "(Lcom/disney/wdpro/support/bottombar/b$a;)V", "position", "g", "(I)V", "onDestroyView", "", "suppressBadgeIfSelected", "Z", "Lcom/disney/wdpro/support/bottombar/a;", "viewModel", "Lcom/disney/wdpro/support/bottombar/a;", "Lcom/disney/wdpro/support/bottombar/i$c;", "navigator", "Lcom/disney/wdpro/support/bottombar/i$c;", "shouldAnimateItems", "Lzm0/d0;", "wasBadgeSet", "Lzm0/d0;", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "getGlueTextUtil", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Lkotlinx/coroutines/l0;", "ioDispatcher", "Lkotlinx/coroutines/l0;", "h0", "()Lkotlinx/coroutines/l0;", "setIoDispatcher", "(Lkotlinx/coroutines/l0;)V", "getIoDispatcher$annotations", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lp70/b;", "binding", "Lp70/b;", "Companion", "c", "b", "a", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBottomNavigationFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomNavigationFragment.kt\ncom/disney/wdpro/support/bottombar/BottomNavigationFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,327:1\n1#2:328\n257#3,2:329\n257#3,2:331\n257#3,2:336\n311#3:338\n327#3,4:339\n312#3:343\n1878#4,3:333\n*S KotlinDebug\n*F\n+ 1 BottomNavigationFragment.kt\ncom/disney/wdpro/support/bottombar/BottomNavigationFragment\n*L\n256#1:329,2\n263#1:331,2\n145#1:336,2\n146#1:338\n146#1:339,4\n146#1:343\n140#1:333,3\n*E\n"})
public final class i extends com.disney.wdpro.commons.f implements com.disney.wdpro.support.bottombar.b {

    @NotNull
    public static final String ANIMATE_ITEMS = "ANIMATE_ITEMS";
    public static final long DOUBLE_TAP_PROTECTION = 700;

    @NotNull
    private static final String STATE_VIEWMODEL = "BottomBarViewModelState";

    @NotNull
    public static final String SUPPRESS_BADGE_IF_SELECTED = "SUPPRESS_BADGE_IF_SELECTED";
    public static final int TAB_ACTION_SHEET = 2;
    public static final int TAB_FINDER = 1;
    public static final int TAB_HOME = 0;
    public static final int TAB_MORE = 4;

    @NotNull
    public static final String TAB_POSITION = "TAB_POSITION";
    public static final int TAB_SEARCH = 3;
    private static int currentTabPosition;

    @Nullable
    private p70.b binding;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;

    @Inject
    public kotlinx.coroutines.l0 ioDispatcher;
    private boolean shouldAnimateItems;
    private boolean suppressBadgeIfSelected;
    private a viewModel;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private c navigator = new b();

    @NotNull
    private final zm0.d0<Boolean> wasBadgeSet = s0.a(Boolean.FALSE);

    /* JADX INFO: renamed from: com.disney.wdpro.support.bottombar.i$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bR(\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\f\u0010\r\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00138\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\rR\u0014\u0010\u001a\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\rR\u0014\u0010\u001b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\rR\u0014\u0010\u001c\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\rR\u0014\u0010\u001d\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\rR\u0014\u0010\u001f\u001a\u00020\u001e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/support/bottombar/i$a;", "", "<init>", "()V", "", "position", "", "animateItems", "suppressBadgeIfSelected", "Lcom/disney/wdpro/support/bottombar/i;", "b", "(IZZ)Lcom/disney/wdpro/support/bottombar/i;", "currentTabPosition", "I", "a", "()I", "setCurrentTabPosition", "(I)V", "getCurrentTabPosition$annotations", "", "STATE_VIEWMODEL", "Ljava/lang/String;", i.TAB_POSITION, i.ANIMATE_ITEMS, i.SUPPRESS_BADGE_IF_SELECTED, "TAB_HOME", "TAB_FINDER", "TAB_ACTION_SHEET", "TAB_SEARCH", "TAB_MORE", "", "DOUBLE_TAP_PROTECTION", "J", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ i c(Companion companion, int i, boolean z, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = companion.a();
            }
            if ((i2 & 2) != 0) {
                z = false;
            }
            if ((i2 & 4) != 0) {
                z2 = false;
            }
            return companion.b(i, z, z2);
        }

        public final int a() {
            return i.currentTabPosition;
        }

        @JvmOverloads
        @NotNull
        public final i b(int position, boolean animateItems, boolean suppressBadgeIfSelected) {
            i iVar = new i();
            Bundle bundle = new Bundle();
            bundle.putInt(i.TAB_POSITION, position);
            bundle.putBoolean(i.ANIMATE_ITEMS, animateItems);
            bundle.putBoolean(i.SUPPRESS_BADGE_IF_SELECTED, suppressBadgeIfSelected);
            iVar.setArguments(bundle);
            return iVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/support/bottombar/i$b;", "Lcom/disney/wdpro/support/bottombar/i$c;", "<init>", "(Lcom/disney/wdpro/support/bottombar/i;)V", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/support/bottombar/k;", "item", "", "a", "(Lkotlin/Pair;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b implements c {
        public b() {
        }

        @Override // com.disney.wdpro.support.bottombar.i.c
        public void a(@NotNull Pair<Integer, k> item) {
            Intrinsics.checkNotNullParameter(item, "item");
            int iIntValue = ((Number) item.getFirst()).intValue();
            IntentNavigationEntry navigationEntry = ((k) item.getSecond()).getNavigationEntry();
            if (navigationEntry instanceof IntentNavigationEntry) {
                Object target = navigationEntry.getTarget();
                Intrinsics.checkNotNull(target, "null cannot be cast to non-null type android.content.Intent");
                ((Intent) target).putExtra(i.TAB_POSITION, iIntValue);
            }
            im.b activity = i.this.getActivity();
            im.b bVar = activity instanceof im.b ? activity : null;
            if (bVar != null) {
                bVar.navigate((String) null, navigationEntry);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/bottombar/i$c;", "", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/support/bottombar/k;", "item", "", "a", "(Lkotlin/Pair;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface c {
        void a(@NotNull Pair<Integer, k> item);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.support.bottombar.BottomNavigationFragment$badgeListener$1$1$1", f = "BottomNavigationFragment.kt", i = {0}, l = {189}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isSet;
        final /* synthetic */ View $tab;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ i this$0;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final class a<T> implements zm0.j {
            final /* synthetic */ p0 $$this$launch;
            final /* synthetic */ boolean $isSet;
            final /* synthetic */ View $tab;
            final /* synthetic */ i this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.support.bottombar.i$d$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.support.bottombar.BottomNavigationFragment$badgeListener$1$1$1$1$1", f = "BottomNavigationFragment.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0005a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                final /* synthetic */ boolean $isSet;
                final /* synthetic */ View $tab;
                Object L$0;
                int label;
                final /* synthetic */ i this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0005a(boolean z, View view, i iVar, Continuation<? super C0005a> continuation) {
                    super(2, continuation);
                    this.$isSet = z;
                    this.$tab = view;
                    this.this$0 = iVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0005a(this.$isSet, this.$tab, this.this$0, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    AppCompatImageView appCompatImageView;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (this.$isSet && !((BottomBarImageView) this.$tab).isSelected()) {
                            AppCompatImageView appCompatImageView2 = (BottomBarImageView) this.$tab;
                            i iVar = this.this$0;
                            this.L$0 = appCompatImageView2;
                            this.label = 1;
                            Object objG0 = iVar.g0(this);
                            if (objG0 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            appCompatImageView = appCompatImageView2;
                            obj = objG0;
                        }
                        ((BottomBarImageView) this.$tab).setBadged(this.$isSet);
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    appCompatImageView = (BottomBarImageView) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    appCompatImageView.announceForAccessibility((CharSequence) obj);
                    com.disney.wdpro.support.bottombar.a aVar = this.this$0.viewModel;
                    if (aVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        aVar = null;
                    }
                    aVar.D();
                    ((BottomBarImageView) this.$tab).setBadged(this.$isSet);
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            a(p0 p0Var, i iVar, boolean z, View view) {
                this.$$this$launch = p0Var;
                this.this$0 = iVar;
                this.$isSet = z;
                this.$tab = view;
            }

            public final Object a(boolean z, Continuation<? super Unit> continuation) {
                if (z) {
                    kotlinx.coroutines.i.d(this.$$this$launch, androidx.lifecycle.f0.a(this.this$0).getCoroutineContext(), (r0) null, new C0005a(this.$isSet, this.$tab, this.this$0, null), 2, (Object) null);
                }
                return Unit.INSTANCE;
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((Boolean) obj).booleanValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(View view, i iVar, boolean z, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$tab = view;
            this.this$0 = iVar;
            this.$isSet = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.$tab, this.this$0, this.$isSet, continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!(this.$tab instanceof BottomBarImageView)) {
                    return Unit.INSTANCE;
                }
                zm0.d0 d0Var = this.this$0.wasBadgeSet;
                a aVar = new a(p0Var, this.this$0, this.$isSet, this.$tab);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (d0Var.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.support.bottombar.BottomNavigationFragment", f = "BottomNavigationFragment.kt", i = {1, 2, 2}, l = {279, 280, 281}, m = "getBadgeMessageForAccessibility", n = {"msgCountAsync", "msgCountAsync", "msgCountVPW"}, s = {"I$0", "I$0", "I$1"}, v = 1)
    static final class e extends ContinuationImpl {
        int I$0;
        int I$1;
        int label;
        /* synthetic */ Object result;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return i.this.g0(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/bottombar/i$f", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "view", "", "onDebouncedClick", "(Landroid/view/View;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f extends com.disney.wdpro.support.views.n {
        final /* synthetic */ int $index;
        final /* synthetic */ k $item;
        final /* synthetic */ i this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(k kVar, i iVar, int i) {
            super(700L);
            this.$item = kVar;
            this.this$0 = iVar;
            this.$index = i;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // com.disney.wdpro.support.views.n
        public void onDebouncedClick(View view) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(view, "view");
            String animationAsset = this.$item.getAnimationAsset();
            if (animationAsset != null && animationAsset.length() != 0 && (view instanceof LottieAnimationView)) {
                ((LottieAnimationView) view).l();
            }
            a aVar = this.this$0.viewModel;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar = null;
            }
            aVar.B(this.$index, true);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.support.bottombar.BottomNavigationFragment$getView$2", f = "BottomNavigationFragment.kt", i = {1}, l = {266, 267}, m = "invokeSuspend", n = {"badgeMessage"}, s = {"L$0"}, v = 1)
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $index;
        final /* synthetic */ k $item;
        final /* synthetic */ int $itemCount;
        final /* synthetic */ BottomBarImageView $view;
        Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.support.bottombar.BottomNavigationFragment$getView$2$1", f = "BottomNavigationFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $badgeMessage;
            final /* synthetic */ int $index;
            final /* synthetic */ k $item;
            final /* synthetic */ int $itemCount;
            final /* synthetic */ BottomBarImageView $view;
            int label;
            final /* synthetic */ i this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(BottomBarImageView bottomBarImageView, int i, k kVar, int i2, String str, i iVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$view = bottomBarImageView;
                this.$index = i;
                this.$item = kVar;
                this.$itemCount = i2;
                this.$badgeMessage = str;
                this.this$0 = iVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$view, this.$index, this.$item, this.$itemCount, this.$badgeMessage, this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$view.d(this.$index, this.$item, this.$itemCount, this.$badgeMessage);
                this.this$0.wasBadgeSet.setValue(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(BottomBarImageView bottomBarImageView, int i, k kVar, int i2, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$view = bottomBarImageView;
            this.$index = i;
            this.$item = kVar;
            this.$itemCount = i2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return i.this.new g(this.$view, this.$index, this.$item, this.$itemCount, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0059, code lost:
        
            if (kotlinx.coroutines.i.g(r12, r3, r11) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                i iVar = i.this;
                this.label = 1;
                obj = iVar.g0(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            String str = (String) obj;
            CoroutineContext coroutineContext = androidx.lifecycle.f0.a(i.this).getCoroutineContext();
            a aVar = new a(this.$view, this.$index, this.$item, this.$itemCount, str, i.this, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class h implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        h(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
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

    /* JADX INFO: renamed from: com.disney.wdpro.support.bottombar.i$i, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/support/bottombar/i$i", "Lcom/disney/wdpro/support/bottombar/i$c;", "Lkotlin/Pair;", "", "Lcom/disney/wdpro/support/bottombar/k;", "item", "", "a", "(Lkotlin/Pair;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0006i implements c {
        final /* synthetic */ com.disney.wdpro.support.bottombar.b.a $listener;

        C0006i(com.disney.wdpro.support.bottombar.b.a aVar) {
            this.$listener = aVar;
        }

        @Override // com.disney.wdpro.support.bottombar.i.c
        public void a(Pair<Integer, k> item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.$listener.a(((Number) item.getFirst()).intValue());
        }
    }

    private final void e0() {
        a aVar = this.viewModel;
        a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.u().removeObservers(getViewLifecycleOwner());
        a aVar3 = this.viewModel;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            aVar2 = aVar3;
        }
        manage(aVar2.u()).observe(getViewLifecycleOwner(), new h(new Function1() { // from class: com.disney.wdpro.support.bottombar.g
            public final Object invoke(Object obj) {
                return i.f0(this.a, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(i iVar, Boolean bool) {
        TabLayout tabLayout;
        TabLayout.f tabAt;
        p70.b bVar = iVar.binding;
        View viewE = (bVar == null || (tabLayout = bVar.bottomTabBar) == null || (tabAt = tabLayout.getTabAt(4)) == null) ? null : tabAt.e();
        boolean zAreEqual = Intrinsics.areEqual(bool, Boolean.TRUE);
        if (viewE != null) {
            kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(iVar), iVar.h0(), (r0) null, new d(viewE, iVar, zAreEqual, null), 2, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0093  */
    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g0(Continuation<? super String> continuation) {
        e eVar;
        int i;
        Integer num;
        int iIntValue;
        a aVar;
        Object objD;
        int i2;
        int i3;
        int iIntValue2;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i4 = eVar.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                eVar.label = i4 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objD2 = eVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = eVar.label;
        a aVar2 = null;
        if (i5 == 0) {
            ResultKt.throwOnFailure(objD2);
            a aVar3 = this.viewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar3 = null;
            }
            zm0.i<Integer> iVarV = aVar3.v(com.disney.wdpro.support.badging.j.BADGE_IN_LIVE_CHAT);
            eVar.label = 1;
            objD2 = zm0.k.D(iVarV, eVar);
            if (objD2 != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i5 == 1) {
            ResultKt.throwOnFailure(objD2);
        } else {
            if (i5 == 2) {
                i = eVar.I$0;
                ResultKt.throwOnFailure(objD2);
                num = (Integer) objD2;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                aVar = this.viewModel;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    aVar2 = aVar;
                }
                zm0.i<Integer> iVarV2 = aVar2.v(com.disney.wdpro.support.badging.j.BADGE_IN_NOTIFICATION_CENTER);
                eVar.I$0 = i;
                eVar.I$1 = iIntValue;
                eVar.label = 3;
                objD = zm0.k.D(iVarV2, eVar);
                if (objD != coroutine_suspended) {
                    i2 = iIntValue;
                    objD2 = objD;
                    i3 = i;
                }
                return coroutine_suspended;
            }
            if (i5 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = eVar.I$1;
            i3 = eVar.I$0;
            ResultKt.throwOnFailure(objD2);
        }
        Integer num2 = (Integer) objD2;
        iIntValue2 = i3 + i2 + (num2 != null ? num2.intValue() : 0);
        if (iIntValue2 > 0) {
            return "";
        }
        String string = getResources().getString(h70.l.badge_accessibility_text);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(com.disney.wdpro.commons.utils.m.a(string), Arrays.copyOf(new Object[]{Boxing.boxInt(iIntValue2), getResources().getQuantityString(h70.j.new_notification, iIntValue2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
        Integer num3 = (Integer) objD2;
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        a aVar4 = this.viewModel;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar4 = null;
        }
        zm0.i<Integer> iVarV3 = aVar4.v(com.disney.wdpro.support.badging.j.BADGE_IN_VPW);
        eVar.I$0 = iIntValue3;
        eVar.label = 2;
        Object objD3 = zm0.k.D(iVarV3, eVar);
        if (objD3 != coroutine_suspended) {
            i = iIntValue3;
            objD2 = objD3;
            num = (Integer) objD2;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            aVar = this.viewModel;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                aVar2 = aVar;
            }
            zm0.i<Integer> iVarV4 = aVar2.v(com.disney.wdpro.support.badging.j.BADGE_IN_NOTIFICATION_CENTER);
            eVar.I$0 = i;
            eVar.I$1 = iIntValue;
            eVar.label = 3;
            objD = zm0.k.D(iVarV4, eVar);
            if (objD != coroutine_suspended) {
                i2 = iIntValue;
                objD2 = objD;
                i3 = i;
                Integer num4 = (Integer) objD2;
                iIntValue2 = i3 + i2 + (num4 != null ? num4.intValue() : 0);
                if (iIntValue2 > 0) {
                    return "";
                }
                String string2 = getResources().getString(h70.l.badge_accessibility_text);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                String str2 = String.format(com.disney.wdpro.commons.utils.m.a(string2), Arrays.copyOf(new Object[]{Boxing.boxInt(iIntValue2), getResources().getQuantityString(h70.j.new_notification, iIntValue2)}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return str2;
            }
        }
        return coroutine_suspended;
    }

    private final View i0(int index, k item, int itemCount) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        View viewJ0 = j0(item, contextRequireContext, index, itemCount);
        viewJ0.setOnClickListener(new f(item, this, index));
        return viewJ0;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [android.view.View, androidx.appcompat.widget.AppCompatImageView, com.disney.wdpro.support.views.BottomBarImageView] */
    @SuppressLint({"InflateParams"})
    private final View j0(k item, Context context, int index, int itemCount) {
        String animationAsset = item.getAnimationAsset();
        if (animationAsset == null || animationAsset.length() == 0) {
            ?? bottomBarImageView = new BottomBarImageView(context);
            bottomBarImageView.setSuppressBadgeIfSelected(this.suppressBadgeIfSelected);
            bottomBarImageView.setId(h70.g.tab_icon);
            bottomBarImageView.setImageResource(item.getIcon());
            bottomBarImageView.setVisibility(item.getIsTabVisible() ? 0 : 8);
            if (index == 4) {
                kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), h0(), (r0) null, new g(bottomBarImageView, index, item, itemCount, null), 2, (Object) null);
                return bottomBarImageView;
            }
            BottomBarImageView.e(bottomBarImageView, index, item, itemCount, null, 8, null);
            return bottomBarImageView;
        }
        View viewInflate = LayoutInflater.from(context).inflate(h70.i.tab_animated_item_bottom, (ViewGroup) null);
        final LottieAnimationView lottieAnimationViewFindViewById = viewInflate.findViewById(h70.g.tab_animated_icon);
        lottieAnimationViewFindViewById.setAnimation(item.getAnimationAsset());
        lottieAnimationViewFindViewById.setScaleType(ImageView.ScaleType.FIT_CENTER);
        if (this.shouldAnimateItems) {
            lottieAnimationViewFindViewById.postDelayed(new Runnable() { // from class: com.disney.wdpro.support.bottombar.h
                @Override // java.lang.Runnable
                public final void run() {
                    i.k0(lottieAnimationViewFindViewById);
                }
            }, item.getAnimationDelay());
        }
        String string = viewInflate.getContext().getString(h70.l.accessibility_bottombar_format);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String strC = getGlueTextUtil().c(string);
        com.disney.wdpro.commons.utils.l glueTextUtil = getGlueTextUtil();
        String string2 = viewInflate.getContext().getString(item.getTxt());
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String strC2 = glueTextUtil.c(string2);
        com.disney.wdpro.commons.utils.l glueTextUtil2 = getGlueTextUtil();
        String string3 = viewInflate.getContext().getString(h70.l.cb_accessibility_tab_suffix);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String strC3 = glueTextUtil2.c(string3);
        Integer numValueOf = Integer.valueOf(index + 1);
        com.disney.wdpro.commons.utils.l glueTextUtil3 = getGlueTextUtil();
        String string4 = viewInflate.getContext().getString(h70.l.cb_accessibility_of_suffix);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String str = String.format(strC, Arrays.copyOf(new Object[]{strC2, strC3, numValueOf, glueTextUtil3.c(string4), Integer.valueOf(itemCount)}, 5));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (item.getAccessibilityHint() != -1) {
            str = str + SpecialEventCommerceConstants.COMMA_SPACE_SEPARATOR + viewInflate.getContext().getString(item.getAccessibilityHint());
        }
        viewInflate.setContentDescription(str);
        Intrinsics.checkNotNull(viewInflate);
        viewInflate.setVisibility(item.getIsTabVisible() ? 0 : 8);
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(p70.b bVar, i iVar, final View view, List list) {
        final TabLayout.TabView tabView;
        int selectedTabPosition = bVar.bottomTabBar.getSelectedTabPosition();
        bVar.bottomTabBar.removeAllTabs();
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final k kVar = (k) obj;
                TabLayout tabLayout = bVar.bottomTabBar;
                tabLayout.addTab(tabLayout.newTab(), selectedTabPosition == i);
                TabLayout.f tabAt = bVar.bottomTabBar.getTabAt(i);
                if (tabAt != null) {
                    tabAt.p(iVar.i0(i, kVar, list.size()));
                }
                TabLayout.f tabAt2 = bVar.bottomTabBar.getTabAt(i);
                if (tabAt2 != null && (tabView = tabAt2.i) != null) {
                    tabView.post(new Runnable() { // from class: com.disney.wdpro.support.bottombar.f
                        @Override // java.lang.Runnable
                        public final void run() {
                            i.m0(tabView, kVar, view);
                        }
                    });
                }
                i = i2;
            }
        }
        iVar.e0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(TabLayout.TabView tabView, k kVar, View view) {
        tabView.setVisibility(kVar.getIsTabVisible() ? 0 : 8);
        ViewGroup.LayoutParams layoutParams = tabView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        layoutParams.width = kVar.getIsTabVisible() ? view.getContext().getResources().getDimensionPixelSize(h70.d.default_tab_icon_size) : 0;
        tabView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n0(p70.b bVar, Pair pair) {
        View viewE;
        View viewE2;
        TabLayout.f tabAt = bVar.bottomTabBar.getTabAt(currentTabPosition);
        if (tabAt != null && (viewE2 = tabAt.e()) != null) {
            viewE2.setSelected(false);
        }
        Intrinsics.checkNotNull(pair);
        int iIntValue = ((Number) pair.getFirst()).intValue();
        currentTabPosition = iIntValue;
        TabLayout.f tabAt2 = bVar.bottomTabBar.getTabAt(iIntValue);
        if (tabAt2 != null && (viewE = tabAt2.e()) != null) {
            viewE.setSelected(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o0(i iVar, Pair pair) {
        Intrinsics.checkNotNull(pair);
        if (((Number) pair.getFirst()).intValue() == 2) {
            iVar.new b().a(pair);
        } else {
            iVar.navigator.a(pair);
        }
        return Unit.INSTANCE;
    }

    private final void p0() {
        TabLayout tabLayout;
        TabLayout.f tabAt;
        View viewE;
        TabLayout tabLayout2;
        TabLayout.f tabAt2;
        View viewE2;
        for (int i = 0; i < 2; i++) {
            p70.b bVar = this.binding;
            if (bVar != null && (tabLayout2 = bVar.bottomTabBar) != null && (tabAt2 = tabLayout2.getTabAt(i)) != null && (viewE2 = tabAt2.e()) != null) {
                viewE2.setSelected(false);
            }
        }
        for (int i2 = 3; i2 < 5; i2++) {
            p70.b bVar2 = this.binding;
            if (bVar2 != null && (tabLayout = bVar2.bottomTabBar) != null && (tabAt = tabLayout.getTabAt(i2)) != null && (viewE = tabAt.e()) != null) {
                viewE.setSelected(false);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.support.bottombar.b
    public void g(int position) throws NoWhenBranchMatchedException {
        TabLayout tabLayout;
        TabLayout.f tabAt;
        View viewE;
        p0();
        p70.b bVar = this.binding;
        if (bVar != null && (tabLayout = bVar.bottomTabBar) != null && (tabAt = tabLayout.getTabAt(position)) != null && (viewE = tabAt.e()) != null) {
            viewE.setSelected(true);
        }
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        aVar.B(position, false);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.l getGlueTextUtil() {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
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

    @NotNull
    public final kotlinx.coroutines.l0 h0() {
        kotlinx.coroutines.l0 l0Var = this.ioDispatcher;
        if (l0Var != null) {
            return l0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ioDispatcher");
        return null;
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.viewModel = (a) v1.f(requireActivity(), getViewModelFactory()).a(a.class);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        p70.b bVarC = p70.b.c(inflater, container, false);
        this.binding = bVarC;
        LinearLayout root = bVarC != null ? bVarC.getRoot() : null;
        return root != null ? root : inflater.inflate(h70.i.bottom_navigation_layout, container, false);
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        a aVar = this.viewModel;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar = null;
        }
        outState.putBundle(STATE_VIEWMODEL, aVar.saveState());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onViewCreated(@NotNull final View view, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        final p70.b bVar = this.binding;
        a aVar = null;
        if (bVar != null) {
            a aVar2 = this.viewModel;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar2 = null;
            }
            manage(aVar2.y()).observe(getViewLifecycleOwner(), new h(new Function1() { // from class: com.disney.wdpro.support.bottombar.c
                public final Object invoke(Object obj) {
                    return i.l0(bVar, this, view, (List) obj);
                }
            }));
            a aVar3 = this.viewModel;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                aVar3 = null;
            }
            manage(aVar3.C()).observe(getViewLifecycleOwner(), new h(new Function1() { // from class: com.disney.wdpro.support.bottombar.d
                public final Object invoke(Object obj) {
                    return i.n0(bVar, (Pair) obj);
                }
            }));
        }
        a aVar4 = this.viewModel;
        if (aVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            aVar4 = null;
        }
        manage(aVar4.z()).observe(getViewLifecycleOwner(), new h(new Function1() { // from class: com.disney.wdpro.support.bottombar.e
            public final Object invoke(Object obj) {
                return i.o0(this.a, (Pair) obj);
            }
        }));
        Bundle arguments = getArguments();
        this.shouldAnimateItems = arguments != null ? arguments.getBoolean(ANIMATE_ITEMS, false) : false;
        Bundle arguments2 = getArguments();
        this.suppressBadgeIfSelected = arguments2 != null ? arguments2.getBoolean(SUPPRESS_BADGE_IF_SELECTED, false) : false;
        if (savedInstanceState == null) {
            a aVar5 = this.viewModel;
            if (aVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                aVar = aVar5;
            }
            Bundle arguments3 = getArguments();
            aVar.B(arguments3 != null ? arguments3.getInt(TAB_POSITION, 0) : currentTabPosition, false);
            return;
        }
        Bundle bundle = savedInstanceState.getBundle(STATE_VIEWMODEL);
        if (bundle != null) {
            a aVar6 = this.viewModel;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                aVar = aVar6;
            }
            aVar.A(bundle);
        }
    }

    @Override // com.disney.wdpro.support.bottombar.b
    public void y(@NotNull com.disney.wdpro.support.bottombar.b.a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.navigator = new C0006i(listener);
    }
}
