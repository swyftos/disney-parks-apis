package com.disney.wdpro.park.checklist;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.u;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.deeplink.g0;
import com.disney.wdpro.facility.flex.ImageDTO;
import com.disney.wdpro.facility.flex.ModuleDTO;
import com.disney.wdpro.facility.flex.TextDTO;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.park.checklist.a;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.AnimatedImageCardItem;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.HeroImageView;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.views.loading.LoadingView;
import com.disney.wdpro.support.widget.tabs.HyperionTabLayout;
import com.google.android.material.tabs.TabLayout;
import com.h6ah4i.android.widget.advrecyclerview.expandable.RecyclerViewExpandableItemManager;
import ep.q;
import f10.UiDto;
import g10.ChecklistModel;
import g10.Group;
import g10.Item;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import js.x;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import ln0.ChecklistError;
import ln0.m;
import ln0.n;
import u10.g;
import w00.m6;
import w00.o6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 }2\u00020\u0001:\u0001~B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u0017J\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J)\u0010+\u001a\u00020\u00062\b\u0010(\u001a\u0004\u0018\u00010\u00182\u0006\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u0015H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b/\u0010\u001dJ\u0011\u00100\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b0\u0010\u001dJ\u0019\u00102\u001a\u0004\u0018\u00010\u00182\u0006\u00101\u001a\u00020\u0015H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b4\u0010\u0003J\u000f\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u0010\u0003J\u000f\u00107\u001a\u00020\u0015H\u0002¢\u0006\u0004\b7\u0010\u0017J\u000f\u00108\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u0010\u0003J'\u0010<\u001a\u00020\u00062\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020:\u0018\u0001092\u0006\u0010;\u001a\u00020 H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0006H\u0002¢\u0006\u0004\b>\u0010\u0003J\u001f\u0010B\u001a\u00020\u00062\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020 H\u0002¢\u0006\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010L\u001a\u00020K8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010Z\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010a\u001a\u00020`8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR$\u0010g\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010\u0017\"\u0004\bj\u0010kR\u0016\u0010l\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010o\u001a\u00020n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010u\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010x\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010{\u001a\u00020z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|¨\u0006\u007f"}, d2 = {"Lcom/disney/wdpro/park/checklist/a;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStop", "onResume", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lcom/google/android/material/tabs/TabLayout$f;", "tab", "P2", "(Lcom/google/android/material/tabs/TabLayout$f;)Ljava/lang/String;", "N2", "()Lcom/google/android/material/tabs/TabLayout$f;", "O2", "A2", "", "showScreenError", "E2", "(Z)V", "Lg10/a;", "checklist", "R2", "(Lg10/a;)V", "uiTab", "title", "tabId", "b3", "(Lcom/google/android/material/tabs/TabLayout$f;Ljava/lang/String;Ljava/lang/String;)V", "F2", "(Lcom/google/android/material/tabs/TabLayout$f;)V", "I2", "H2", "id", "Q2", "(Ljava/lang/String;)Lcom/google/android/material/tabs/TabLayout$f;", "C2", "D2", "a3", "M2", "Z2", "", "Lg10/c;", "defaultCheckedState", "S2", "(Ljava/util/List;Z)V", "X2", "Lg10/d;", "item", "status", "V2", "(Lg10/d;Z)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "K2", "()Lcom/disney/wdpro/commons/config/LiveConfigurations;", "setLiveConfigurations$park_lib_release", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "Ljs/x;", "glueTextRepository", "Ljs/x;", "J2", "()Ljs/x;", "setGlueTextRepository", "(Ljs/x;)V", "Lb30/q;", "parkLibLocalizationUtils", "Lb30/q;", "L2", "()Lb30/q;", "setParkLibLocalizationUtils", "(Lb30/q;)V", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "G2", "()Landroid/view/accessibility/AccessibilityManager;", "setAccessibilityManager", "(Landroid/view/accessibility/AccessibilityManager;)V", "previousTabId", "Ljava/lang/String;", "getPreviousTabId", "setPreviousTabId", "(Ljava/lang/String;)V", "tabsInitialized", "Z", "Ld10/n;", "checklistViewModel", "Ld10/n;", "Lcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;", "expandableItemManager", "Lcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;", "Le10/c;", "checkListAdapter", "Le10/c;", "Lu10/g;", "binding", "Lu10/g;", "Landroid/view/View$OnClickListener;", "tabClickListener", "Landroid/view/View$OnClickListener;", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChecklistFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChecklistFragment.kt\ncom/disney/wdpro/park/checklist/ChecklistFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,525:1\n1#2:526\n1878#3,3:527\n*S KotlinDebug\n*F\n+ 1 ChecklistFragment.kt\ncom/disney/wdpro/park/checklist/ChecklistFragment\n*L\n234#1:527,3\n*E\n"})
public final class a extends com.disney.wdpro.commons.f {

    @Inject
    public AccessibilityManager accessibilityManager;
    private g binding;
    private e10.c checkListAdapter;
    private n checklistViewModel;
    private RecyclerViewExpandableItemManager expandableItemManager;

    @Inject
    public x glueTextRepository;

    @Inject
    public LiveConfigurations liveConfigurations;

    @Inject
    public q parkLibLocalizationUtils;
    private String previousTabId;
    private final View.OnClickListener tabClickListener = new View.OnClickListener() { // from class: d10.e
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a.Y2(this.a, view);
        }
    };
    private boolean tabsInitialized;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.checklist.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/park/checklist/a$a;", "", "<init>", "()V", "", "id", "Lcom/disney/wdpro/park/checklist/a;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/park/checklist/a;", "ID_ARGUMENT_ID", "Ljava/lang/String;", "", "ACCESSIBILITY_ANNOUNCEMENT_DELAY", "J", "ACCESSIBILITY_ANNOUNCEMENT_DELAY_LAST_ITEM", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final a a(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putString("argumentChecklistId", id);
            aVar.setArguments(bundle);
            return aVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/disney/wdpro/park/checklist/a$b", "Landroidx/recyclerview/widget/RecyclerView$v;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b extends RecyclerView.v {
        b() {
        }

        public void onScrolled(RecyclerView recyclerView, int dx, int dy2) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            a.this.Z2();
        }
    }

    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"com/disney/wdpro/park/checklist/a$c", "Le10/g;", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "", "itemId", "", "c", "(Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;)V", "Lg10/d;", "item", "", "status", "d", "(Lg10/d;Z)V", "Lg10/c;", "group", "isExpanded", "b", "(Lg10/c;Z)V", "a", "(Lg10/d;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class c implements e10.g {
        c() {
        }

        @Override // e10.g
        public void a(Item item) {
            Intrinsics.checkNotNullParameter(item, "item");
            String strO2 = a.this.O2();
            if (strO2 != null) {
                n nVar = a.this.checklistViewModel;
                if (nVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                    nVar = null;
                }
                nVar.getChecklistAnalytics().i(strO2, item.getId());
            }
        }

        @Override // e10.g
        public void b(Group group, boolean isExpanded) {
            Intrinsics.checkNotNullParameter(group, "group");
            String strO2 = a.this.O2();
            if (strO2 != null) {
                n nVar = a.this.checklistViewModel;
                if (nVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                    nVar = null;
                }
                nVar.T(strO2, group, isExpanded);
            }
        }

        @Override // e10.g
        public void c(CTA cta, String itemId) {
            Intrinsics.checkNotNullParameter(cta, "cta");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            Action.DeepLink action = cta.getAction();
            if (action instanceof Action.DeepLink) {
                Action.DeepLink deepLink = action;
                if (Patterns.WEB_URL.matcher(deepLink.getUrl()).matches()) {
                    ((com.disney.wdpro.commons.f) a.this).childNavigator.t(Uri.parse(deepLink.getUrl())).l().navigate();
                } else {
                    com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.f) a.this).childNavigator;
                    Context contextRequireContext = a.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    cVar.t(g0.a(contextRequireContext, deepLink.getUrl())).navigate();
                }
            } else if (action instanceof Action.MethodCall) {
                ((Action.MethodCall) action).getMethod().invoke();
            }
            String strO2 = a.this.O2();
            if (strO2 != null) {
                n nVar = a.this.checklistViewModel;
                if (nVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                    nVar = null;
                }
                nVar.getChecklistAnalytics().j(strO2, itemId);
            }
        }

        @Override // e10.g
        public void d(Item item, boolean status) {
            Intrinsics.checkNotNullParameter(item, "item");
            a.this.V2(item, status);
            n nVar = a.this.checklistViewModel;
            n nVar2 = null;
            if (nVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                nVar = null;
            }
            nVar.S(item, status);
            String strO2 = a.this.O2();
            if (strO2 != null) {
                n nVar3 = a.this.checklistViewModel;
                if (nVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                } else {
                    nVar2 = nVar3;
                }
                nVar2.getChecklistAnalytics().g(strO2, item.getId(), status);
            }
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/disney/wdpro/park/checklist/a$d", "Landroidx/recyclerview/widget/RecyclerView$u;", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroid/view/MotionEvent;", "e", "", "b", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "", "a", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", "disallowIntercept", "c", "(Z)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class d implements RecyclerView.u {
        final /* synthetic */ u80.e $itemDecorator;

        d(u80.e eVar) {
            this.$itemDecorator = eVar;
        }

        public void a(RecyclerView rv, MotionEvent e) {
            Intrinsics.checkNotNullParameter(rv, "rv");
            Intrinsics.checkNotNullParameter(e, "e");
        }

        public boolean b(RecyclerView rv, MotionEvent e) {
            Intrinsics.checkNotNullParameter(rv, "rv");
            Intrinsics.checkNotNullParameter(e, "e");
            return this.$itemDecorator.p(e);
        }

        public void c(boolean disallowIntercept) {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.checklist.ChecklistFragment$makeAnnouncementByItemChanged$1", f = "ChecklistFragment.kt", i = {}, l = {493}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $announcement;
        final /* synthetic */ long $announcementDelay;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.park.checklist.a$e$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.checklist.ChecklistFragment$makeAnnouncementByItemChanged$1$1", f = "ChecklistFragment.kt", i = {}, l = {494}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
        static final class C0023a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $announcement;
            final /* synthetic */ long $announcementDelay;
            int label;
            final /* synthetic */ a this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0023a(long j, a aVar, String str, Continuation<? super C0023a> continuation) {
                super(2, continuation);
                this.$announcementDelay = j;
                this.this$0 = aVar;
                this.$announcement = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0023a(this.$announcementDelay, this.this$0, this.$announcement, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j = this.$announcementDelay;
                    this.label = 1;
                    if (z0.b(j, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                AccessibilityManagerExtensionsKt.announceMessage$default(this.this$0.G2(), this.$announcement, 0, 2, (Object) null);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(long j, String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$announcementDelay = j;
            this.$announcement = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new e(this.$announcementDelay, this.$announcement, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                e0 viewLifecycleOwner = a.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                u.b bVar = u.b.RESUMED;
                C0023a c0023a = new C0023a(this.$announcementDelay, a.this, this.$announcement, null);
                this.label = 1;
                if (androidx.lifecycle.z0.b(viewLifecycleOwner, bVar, c0023a, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/disney/wdpro/park/checklist/a$f", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$f;", "tab", "", "onTabSelected", "(Lcom/google/android/material/tabs/TabLayout$f;)V", "onTabUnselected", "onTabReselected", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class f implements TabLayout.d {
        f() {
        }

        public void onTabReselected(TabLayout.f tab) {
            a.this.F2(tab);
        }

        public void onTabSelected(TabLayout.f tab) {
            a.this.F2(tab);
        }

        public void onTabUnselected(TabLayout.f tab) {
        }
    }

    private final void A2() {
        g gVar = this.binding;
        if (gVar != null) {
            gVar.loadingVw.A();
            LoadingView loadingView = gVar.loadingVw;
            Intrinsics.checkNotNullExpressionValue(loadingView, "loadingVw");
            LoadingView.s(loadingView, this, K2(), false, new Function0() { // from class: d10.f
                public final Object invoke() {
                    return a.B2(this.a);
                }
            }, 4, (Object) null);
            gVar.loadingVw.B();
            gVar.placeholderImage.placeholderTextView().setGravity(81);
            gVar.placeholderImage.placeholderTextView().setTextSize(60.0f);
            gVar.mainListRv.w(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B2(a aVar) {
        n nVar = aVar.checklistViewModel;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            nVar = null;
        }
        nVar.V(aVar.M2());
        return Unit.INSTANCE;
    }

    private final void C2() {
        ChecklistModel aVar;
        n nVar = this.checklistViewModel;
        n nVar2 = null;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            nVar = null;
        }
        Pair pair = (Pair) nVar.G().getValue();
        S2((pair == null || (aVar = (ChecklistModel) pair.getFirst()) == null) ? null : aVar.a(), true);
        String str = this.previousTabId;
        n nVar3 = this.checklistViewModel;
        if (nVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
        } else {
            nVar2 = nVar3;
        }
        if (Intrinsics.areEqual(str, nVar2.J())) {
            return;
        }
        a3();
        this.previousTabId = O2();
    }

    private final void D2() {
        ChecklistModel aVar;
        n nVar = this.checklistViewModel;
        n nVar2 = null;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            nVar = null;
        }
        Pair pair = (Pair) nVar.G().getValue();
        S2((pair == null || (aVar = (ChecklistModel) pair.getFirst()) == null) ? null : aVar.b(), false);
        String str = this.previousTabId;
        n nVar3 = this.checklistViewModel;
        if (nVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
        } else {
            nVar2 = nVar3;
        }
        if (Intrinsics.areEqual(str, nVar2.N())) {
            return;
        }
        a3();
        this.previousTabId = O2();
    }

    private final void E2(boolean showScreenError) {
        g gVar = this.binding;
        if (gVar != null) {
            if (!showScreenError) {
                gVar.loadingVw.setVisibility(8);
            } else {
                gVar.loadingVw.setVisibility(0);
                gVar.loadingVw.setContentState(LoadingView.b.ERROR);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F2(TabLayout.f tab) {
        if (tab != null) {
            Object objI = tab.i();
            n nVar = this.checklistViewModel;
            n nVar2 = null;
            if (nVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                nVar = null;
            }
            if (Intrinsics.areEqual(objI, nVar.N())) {
                D2();
                return;
            }
            n nVar3 = this.checklistViewModel;
            if (nVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            } else {
                nVar2 = nVar3;
            }
            if (Intrinsics.areEqual(objI, nVar2.J())) {
                C2();
            }
        }
    }

    private final TabLayout.f H2() {
        n nVar = this.checklistViewModel;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            nVar = null;
        }
        return Q2(nVar.J());
    }

    private final TabLayout.f I2() {
        n nVar = this.checklistViewModel;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            nVar = null;
        }
        return Q2(nVar.N());
    }

    private final String M2() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("argumentChecklistId") : null;
        return string == null ? "" : string;
    }

    private final TabLayout.f N2() {
        HyperionTabLayout hyperionTabLayout;
        g gVar = this.binding;
        if (gVar == null || (hyperionTabLayout = gVar.tabsVw) == null) {
            return null;
        }
        return hyperionTabLayout.B(hyperionTabLayout.getSelectedTabPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String O2() {
        TabLayout.f fVarN2 = N2();
        if (fVarN2 != null) {
            return P2(fVarN2);
        }
        return null;
    }

    private final String P2(TabLayout.f tab) {
        return (String) (tab != null ? tab.i() : null);
    }

    private final TabLayout.f Q2(String id) {
        HyperionTabLayout hyperionTabLayout;
        HyperionTabLayout hyperionTabLayout2;
        g gVar = this.binding;
        int i = 0;
        int tabCount = (gVar == null || (hyperionTabLayout2 = gVar.tabsVw) == null) ? 0 : hyperionTabLayout2.getTabCount();
        if (tabCount >= 0) {
            while (true) {
                g gVar2 = this.binding;
                TabLayout.f fVarB = (gVar2 == null || (hyperionTabLayout = gVar2.tabsVw) == null) ? null : hyperionTabLayout.B(i);
                if (Intrinsics.areEqual(fVarB != null ? fVarB.i() : null, id)) {
                    return fVarB;
                }
                if (i != tabCount) {
                    i++;
                }
            }
        }
        return null;
    }

    private final void R2(ChecklistModel checklist) {
        UiDto uiDtoC;
        if (checklist == null || (uiDtoC = checklist.getUi()) == null) {
            return;
        }
        uiDtoC.g();
    }

    private final void S2(List<Group> checklist, boolean defaultCheckedState) {
        ConstraintLayout constraintLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        RecyclerView recyclerView5;
        RecyclerView recyclerView6;
        RecyclerView recyclerView7;
        RecyclerView recyclerView8;
        ConstraintLayout constraintLayout2;
        ChecklistModel aVar;
        n nVar = this.checklistViewModel;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            nVar = null;
        }
        Pair pair = (Pair) nVar.G().getValue();
        UiDto uiDtoC = (pair == null || (aVar = (ChecklistModel) pair.getFirst()) == null) ? null : aVar.getUi();
        List<Group> list = checklist;
        if (list == null || list.isEmpty() || uiDtoC == null) {
            g gVar = this.binding;
            if (gVar != null && (recyclerView = gVar.mainListRv) != null) {
                recyclerView.setVisibility(4);
            }
            g gVar2 = this.binding;
            if (gVar2 != null && (constraintLayout = gVar2.placeholderContainer) != null) {
                constraintLayout.setVisibility(0);
            }
            if (uiDtoC != null) {
                uiDtoC.g();
                return;
            }
            return;
        }
        g gVar3 = this.binding;
        if (gVar3 != null && (constraintLayout2 = gVar3.placeholderContainer) != null) {
            constraintLayout2.setVisibility(8);
        }
        g gVar4 = this.binding;
        if (gVar4 != null && (recyclerView8 = gVar4.mainListRv) != null) {
            recyclerView8.setVisibility(0);
        }
        RecyclerViewExpandableItemManager recyclerViewExpandableItemManager = this.expandableItemManager;
        if (recyclerViewExpandableItemManager != null) {
            recyclerViewExpandableItemManager.r();
        }
        RecyclerViewExpandableItemManager recyclerViewExpandableItemManager2 = new RecyclerViewExpandableItemManager((Parcelable) null);
        this.expandableItemManager = recyclerViewExpandableItemManager2;
        g gVar5 = this.binding;
        if (gVar5 != null && (recyclerView7 = gVar5.mainListRv) != null) {
            recyclerViewExpandableItemManager2.a(recyclerView7);
        }
        g gVar6 = this.binding;
        if (gVar6 != null && (recyclerView6 = gVar6.mainListRv) != null) {
            recyclerView6.setItemAnimator((RecyclerView.n) null);
        }
        e10.c cVar = new e10.c(checklist, uiDtoC, defaultCheckedState, recyclerViewExpandableItemManager2, new c(), J2());
        this.checkListAdapter = cVar;
        cVar.setHasStableIds(true);
        e10.c cVar2 = this.checkListAdapter;
        if (cVar2 != null) {
            RecyclerView.h hVarD = recyclerViewExpandableItemManager2.d(cVar2);
            Intrinsics.checkNotNullExpressionValue(hVarD, "createWrappedAdapter(...)");
            g gVar7 = this.binding;
            if (gVar7 != null && (recyclerView5 = gVar7.mainListRv) != null) {
                recyclerView5.setAdapter(hVarD);
            }
        }
        recyclerViewExpandableItemManager2.e();
        g gVar8 = this.binding;
        if (gVar8 != null && (recyclerView2 = gVar8.mainListRv) != null && recyclerView2.getItemDecorationCount() == 0) {
            u80.e eVar = new u80.e(new u80.e.a() { // from class: d10.g
                public final boolean H(int i) {
                    return a.T2(i);
                }
            });
            eVar.o(new u80.e.b() { // from class: d10.h
                public final void a(int i) {
                    a.U2(this.a, i);
                }
            });
            g gVar9 = this.binding;
            if (gVar9 != null && (recyclerView4 = gVar9.mainListRv) != null) {
                recyclerView4.v(new d(eVar));
            }
            g gVar10 = this.binding;
            if (gVar10 != null && (recyclerView3 = gVar10.mainListRv) != null) {
                recyclerView3.s(eVar);
            }
        }
        X2();
        e10.c cVar3 = this.checkListAdapter;
        if (cVar3 != null) {
            cVar3.notifyDataSetChanged();
        }
        Z2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T2(int i) {
        return RecyclerViewExpandableItemManager.o(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U2(a aVar, int i) {
        e10.c cVar = aVar.checkListAdapter;
        if (cVar != null) {
            cVar.Y(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V2(Item item, boolean status) {
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(G2())) {
            n nVar = this.checklistViewModel;
            if (nVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                nVar = null;
            }
            String strR = nVar.R(status);
            n nVar2 = this.checklistViewModel;
            if (nVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                nVar2 = null;
            }
            String strR2 = nVar2.R(!status);
            n nVar3 = this.checklistViewModel;
            if (nVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                nVar3 = null;
            }
            Integer numO = nVar3.O(strR2);
            int iIntValue = numO != null ? numO.intValue() : 2;
            q qVarL2 = L2();
            int i = o6.cb_checkList_accessibilityChecklistItemHasBeenMoved;
            Text title = item.getTitle();
            String strD = qVarL2.d(i, title != null ? title.getText() : null, strR);
            long j = iIntValue > 1 ? 700L : 1500L;
            e0 viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            i.d(f0.a(viewLifecycleOwner), (CoroutineContext) null, (r0) null, new e(j, strD, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W2(a aVar, Pair pair) {
        UiDto uiDtoC;
        ImageDefinition imageDefinitionN;
        View view;
        ModuleDTO headerWithCopy;
        TextView textView;
        TextView textView2;
        g gVar;
        ConstraintLayout constraintLayout;
        HeroImageView heroImageView;
        ModuleDTO header;
        ImageDTO image;
        ChecklistModel aVar2 = (ChecklistModel) pair.getFirst();
        ChecklistError checklistError = (ChecklistError) pair.getSecond();
        n nVar = null;
        if (aVar2 != null) {
            UiDto uiDtoC2 = aVar2.getUi();
            if (uiDtoC2 == null || (header = uiDtoC2.getHeader()) == null || (image = header.getImage()) == null) {
                imageDefinitionN = null;
            } else {
                Context contextRequireContext = aVar.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                imageDefinitionN = v80.i.n(image, contextRequireContext, 0, 2, (Object) null);
            }
            AnimatedImageCardItem animatedImageCardItem = new AnimatedImageCardItem(CardItem.Module.HUB_IMAGE, (String) null, (String) null, (Text) null, 0L, (CardItem.Feature) null, (String) null, (String) null, imageDefinitionN, (Integer) null, 766, (DefaultConstructorMarker) null);
            g gVar2 = aVar.binding;
            if (gVar2 != null && (heroImageView = gVar2.headerImage) != null) {
                heroImageView.setImage(animatedImageCardItem, 0);
            }
            UiDto uiDtoC3 = aVar2.getUi();
            if (uiDtoC3 != null && (headerWithCopy = uiDtoC3.getHeaderWithCopy()) != null) {
                String backgroundColor = headerWithCopy.getBackgroundColor();
                if (backgroundColor != null && (gVar = aVar.binding) != null && (constraintLayout = gVar.headerVw) != null) {
                    ColorUI colorUI = new ColorUI(backgroundColor);
                    Context contextRequireContext2 = aVar.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    constraintLayout.setBackgroundColor(ColorUI.getColor$default(colorUI, contextRequireContext2, 0, 2, (Object) null));
                }
                g gVar3 = aVar.binding;
                if (gVar3 != null && (textView2 = gVar3.headerTitle) != null) {
                    TextDTO title = headerWithCopy.getTitle();
                    Context contextRequireContext3 = aVar.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                    com.disney.wdpro.park.checklist.b.a(textView2, title, contextRequireContext3);
                }
                g gVar4 = aVar.binding;
                if (gVar4 != null && (textView = gVar4.headerSubtitle) != null) {
                    TextDTO subtitle = headerWithCopy.getSubtitle();
                    Context contextRequireContext4 = aVar.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                    com.disney.wdpro.park.checklist.b.a(textView, subtitle, contextRequireContext4);
                }
            }
            g gVar5 = aVar.binding;
            if (gVar5 != null && (view = gVar5.backgroundView) != null) {
                UiDto uiDtoC4 = aVar2.getUi();
                if (uiDtoC4 != null) {
                    uiDtoC4.f();
                }
                ColorUI colorUI2 = new ColorUI((String) null);
                Context contextRequireContext5 = aVar.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
                view.setBackgroundColor(ColorUI.getColor$default(colorUI2, contextRequireContext5, 0, 2, (Object) null));
            }
        }
        if (checklistError == null) {
            aVar.E2(false);
            if (aVar.tabsInitialized) {
                aVar.F2(aVar.N2());
                TabLayout.f fVarI2 = aVar.I2();
                n nVar2 = aVar.checklistViewModel;
                if (nVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                    nVar2 = null;
                }
                n nVar3 = aVar.checklistViewModel;
                if (nVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                    nVar3 = null;
                }
                String strQ = nVar2.Q(nVar3.N());
                n nVar4 = aVar.checklistViewModel;
                if (nVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                    nVar4 = null;
                }
                aVar.b3(fVarI2, strQ, nVar4.N());
                TabLayout.f fVarH2 = aVar.H2();
                n nVar5 = aVar.checklistViewModel;
                if (nVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                    nVar5 = null;
                }
                n nVar6 = aVar.checklistViewModel;
                if (nVar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                    nVar6 = null;
                }
                String strQ2 = nVar5.Q(nVar6.J());
                n nVar7 = aVar.checklistViewModel;
                if (nVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                } else {
                    nVar = nVar7;
                }
                aVar.b3(fVarH2, strQ2, nVar.J());
            } else {
                aVar.R2(aVar2);
                aVar.tabsInitialized = true;
            }
        } else {
            if (checklistError.getSource() == m.Ui) {
                aVar.E2(true);
            } else if (aVar2 != null && (uiDtoC = aVar2.getUi()) != null) {
                uiDtoC.b();
            }
            checklistError.getException();
            Objects.toString(checklistError.getSource());
        }
        return Unit.INSTANCE;
    }

    private final void X2() {
        Set<String> setI;
        String strO2 = O2();
        n nVar = this.checklistViewModel;
        n nVar2 = null;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            nVar = null;
        }
        if (Intrinsics.areEqual(strO2, nVar.N())) {
            n nVar3 = this.checklistViewModel;
            if (nVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            } else {
                nVar2 = nVar3;
            }
            setI = nVar2.M();
        } else {
            n nVar4 = this.checklistViewModel;
            if (nVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            } else {
                nVar2 = nVar4;
            }
            setI = nVar2.I();
        }
        e10.c cVar = this.checkListAdapter;
        if (cVar != null) {
            cVar.N(setI);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y2(a aVar, View view) {
        String str = (String) view.getTag();
        if (str != null) {
            n nVar = aVar.checklistViewModel;
            if (nVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                nVar = null;
            }
            nVar.getChecklistAnalytics().h(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z2() {
        RecyclerViewExpandableItemManager recyclerViewExpandableItemManager;
        e10.c cVar;
        List<Item> listO;
        String strO2;
        RecyclerView recyclerView;
        g gVar = this.binding;
        n nVar = null;
        RecyclerView.q layoutManager = (gVar == null || (recyclerView = gVar.mainListRv) == null) ? null : recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1 || (recyclerViewExpandableItemManager = this.expandableItemManager) == null || recyclerViewExpandableItemManager.m() || (cVar = this.checkListAdapter) == null || (listO = cVar.O(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition)) == null || (strO2 = O2()) == null) {
                return;
            }
            n nVar2 = this.checklistViewModel;
            if (nVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            } else {
                nVar = nVar2;
            }
            nVar.W(strO2, listO);
        }
    }

    private final void a3() {
        String strO2 = O2();
        if (strO2 != null) {
            n nVar = this.checklistViewModel;
            if (nVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                nVar = null;
            }
            nVar.getChecklistAnalytics().l(strO2);
        }
    }

    private final void b3(TabLayout.f uiTab, String title, String tabId) {
        HyperionTabLayout hyperionTabLayout;
        if (uiTab != null) {
            n nVar = this.checklistViewModel;
            if (nVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                nVar = null;
            }
            String strK = nVar.K(tabId);
            g gVar = this.binding;
            if (gVar == null || (hyperionTabLayout = gVar.tabsVw) == null) {
                return;
            }
            hyperionTabLayout.Y(uiTab, title, strK);
        }
    }

    public final AccessibilityManager G2() {
        AccessibilityManager accessibilityManager = this.accessibilityManager;
        if (accessibilityManager != null) {
            return accessibilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        return null;
    }

    public final x J2() {
        x xVar = this.glueTextRepository;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextRepository");
        return null;
    }

    public final LiveConfigurations K2() {
        LiveConfigurations liveConfigurations = this.liveConfigurations;
        if (liveConfigurations != null) {
            return liveConfigurations;
        }
        Intrinsics.throwUninitializedPropertyAccessException("liveConfigurations");
        return null;
    }

    public final q L2() {
        q qVar = this.parkLibLocalizationUtils;
        if (qVar != null) {
            return qVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkLibLocalizationUtils");
        return null;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        n nVar = (n) v1.d(requireActivity(), getViewModelFactory()).a(n.class);
        this.checklistViewModel = nVar;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            nVar = null;
        }
        nVar.V(M2());
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        MotionLayout root;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        g gVarC = g.c(inflater, container, false);
        this.binding = gVarC;
        return (gVarC == null || (root = gVarC.getRoot()) == null) ? inflater.inflate(m6.fragment_checklist, container, false) : root;
    }

    public void onResume() {
        super.onResume();
        Z2();
    }

    public void onStop() {
        n nVar = this.checklistViewModel;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            nVar = null;
        }
        nVar.U();
        super.onStop();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        RecyclerView recyclerView;
        HyperionTabLayout hyperionTabLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        A2();
        g gVar = this.binding;
        if (gVar != null && (hyperionTabLayout = gVar.tabsVw) != null) {
            hyperionTabLayout.h(new f());
        }
        g gVar2 = this.binding;
        if (gVar2 != null && (recyclerView = gVar2.mainListRv) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        n nVar = this.checklistViewModel;
        if (nVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            nVar = null;
        }
        nVar.G().observe(getViewLifecycleOwner(), new com.disney.wdpro.park.checklist.b.a(new Function1() { // from class: d10.d
            public final Object invoke(Object obj) {
                return a.W2(this.a, (Pair) obj);
            }
        }));
    }
}
