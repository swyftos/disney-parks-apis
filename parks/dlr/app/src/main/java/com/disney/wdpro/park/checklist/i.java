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
import com.disney.wdpro.commons.deeplink.o0;
import com.disney.wdpro.facility.flex.ColorsDTO;
import com.disney.wdpro.facility.flex.ImageDTO;
import com.disney.wdpro.facility.flex.ModuleDTO;
import com.disney.wdpro.facility.flex.TextDTO;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.activities.HubCampaignActivity;
import com.disney.wdpro.park.fragments.f1;
import com.disney.wdpro.park.y6;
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
import java.util.List;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p30.ListItemStylesDto;
import p30.MediaOptions;
import p30.MessageDto;
import p30.TabDataDto;
import p30.TabDto;
import p30.UiDto;
import p30.t;
import q30.ChecklistModel;
import q30.Group;
import q30.Item;
import yn.w;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u0088\u00012\u00020\u0001:\u0002\u0089\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J+\u0010\u001b\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\"\u0010 J)\u0010%\u001a\u00020\r2\b\u0010#\u001a\u0004\u0018\u00010\u00042\u0006\u0010$\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b'\u0010(J\u0011\u0010)\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b)\u0010\nJ\u0011\u0010*\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b*\u0010\nJ\u0019\u0010,\u001a\u0004\u0018\u00010\u00042\u0006\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010\u0003J\u000f\u0010/\u001a\u00020\rH\u0002¢\u0006\u0004\b/\u0010\u0003J\u000f\u00100\u001a\u00020\rH\u0002¢\u0006\u0004\b0\u0010\u0003J\u000f\u00101\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u0010\fJ\u000f\u00102\u001a\u00020\rH\u0002¢\u0006\u0004\b2\u0010\u0003J'\u00106\u001a\u00020\r2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001032\u0006\u00105\u001a\u00020\u000fH\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\rH\u0002¢\u0006\u0004\b8\u0010\u0003J\u001f\u0010<\u001a\u00020\r2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\u000fH\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010@\u001a\u00020\r2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\b@\u0010AJ-\u0010G\u001a\u0004\u0018\u00010F2\u0006\u0010C\u001a\u00020B2\b\u0010E\u001a\u0004\u0018\u00010D2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bG\u0010HJ!\u0010J\u001a\u00020\r2\u0006\u0010I\u001a\u00020F2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\rH\u0016¢\u0006\u0004\bL\u0010\u0003J\u000f\u0010M\u001a\u00020\rH\u0016¢\u0006\u0004\bM\u0010\u0003J\u000f\u0010N\u001a\u00020\u0006H\u0016¢\u0006\u0004\bN\u0010\fR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010W\u001a\u00020V8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010e\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR$\u0010r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010\f\"\u0004\bu\u0010vR\u0016\u0010w\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0016\u0010z\u001a\u00020y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bz\u0010{R\u0018\u0010}\u001a\u0004\u0018\u00010|8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u001b\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0086\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u008a\u0001"}, d2 = {"Lcom/disney/wdpro/park/checklist/i;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Lcom/google/android/material/tabs/TabLayout$f;", "tab", "", "w0", "(Lcom/google/android/material/tabs/TabLayout$f;)Ljava/lang/String;", "u0", "()Lcom/google/android/material/tabs/TabLayout$f;", "v0", "()Ljava/lang/String;", "", "f0", "", "showScreenError", "l0", "(Z)V", "Lq30/a;", p30.a.DOC_TYPE_VALUE, "y0", "(Lq30/a;)V", HubCampaignActivity.TAB_ID, "", "position", "currentTabId", "F0", "(Ljava/lang/String;ILjava/lang/String;)Z", "Lp30/n;", "errorData", "j0", "(Lp30/n;)V", "data", "k0", "uiTab", "title", "L0", "(Lcom/google/android/material/tabs/TabLayout$f;Ljava/lang/String;Ljava/lang/String;)V", "m0", "(Lcom/google/android/material/tabs/TabLayout$f;)V", "p0", "o0", "id", "x0", "(Ljava/lang/String;)Lcom/google/android/material/tabs/TabLayout$f;", "h0", "i0", "J0", "t0", "H0", "", "Lq30/c;", "defaultCheckedState", "z0", "(Ljava/util/List;Z)V", "E0", "Lq30/d;", "item", com.disney.wdpro.park.analytics.a.STATUS, "C0", "(Lq30/d;Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStop", "onResume", "getAnalyticsPageName", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "r0", "()Lcom/disney/wdpro/commons/config/LiveConfigurations;", "setLiveConfigurations$park_lib_release", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)V", "Lyn/w;", "glueTextRepository", "Lyn/w;", "q0", "()Lyn/w;", "setGlueTextRepository", "(Lyn/w;)V", "Lcom/disney/wdpro/park/util/o;", "parkLibLocalizationUtils", "Lcom/disney/wdpro/park/util/o;", "s0", "()Lcom/disney/wdpro/park/util/o;", "setParkLibLocalizationUtils", "(Lcom/disney/wdpro/park/util/o;)V", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "n0", "()Landroid/view/accessibility/AccessibilityManager;", "setAccessibilityManager", "(Landroid/view/accessibility/AccessibilityManager;)V", "previousTabId", "Ljava/lang/String;", "getPreviousTabId", "setPreviousTabId", "(Ljava/lang/String;)V", "tabsInitialized", "Z", "Lcom/disney/wdpro/park/checklist/p;", "checklistViewModel", "Lcom/disney/wdpro/park/checklist/p;", "Lcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;", "expandableItemManager", "Lcom/h6ah4i/android/widget/advrecyclerview/expandable/RecyclerViewExpandableItemManager;", "Lcom/disney/wdpro/park/checklist/adapters/c;", "checkListAdapter", "Lcom/disney/wdpro/park/checklist/adapters/c;", "Ls30/g;", "binding", "Ls30/g;", "Landroid/view/View$OnClickListener;", "tabClickListener", "Landroid/view/View$OnClickListener;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChecklistFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChecklistFragment.kt\ncom/disney/wdpro/park/checklist/ChecklistFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,525:1\n1#2:526\n1878#3,3:527\n*S KotlinDebug\n*F\n+ 1 ChecklistFragment.kt\ncom/disney/wdpro/park/checklist/ChecklistFragment\n*L\n234#1:527,3\n*E\n"})
public final class i extends com.disney.wdpro.commons.f {
    private static final long ACCESSIBILITY_ANNOUNCEMENT_DELAY = 700;
    private static final long ACCESSIBILITY_ANNOUNCEMENT_DELAY_LAST_ITEM = 1500;

    @NotNull
    private static final String ID_ARGUMENT_ID = "argumentChecklistId";

    @Inject
    public AccessibilityManager accessibilityManager;

    @Nullable
    private s30.g binding;

    @Nullable
    private com.disney.wdpro.park.checklist.adapters.c checkListAdapter;
    private p checklistViewModel;

    @Nullable
    private RecyclerViewExpandableItemManager expandableItemManager;

    @Inject
    public w glueTextRepository;

    @Inject
    public LiveConfigurations liveConfigurations;

    @Inject
    public com.disney.wdpro.dash.couchbase.o parkLibLocalizationUtils;

    @Nullable
    private String previousTabId;

    @NotNull
    private final View.OnClickListener tabClickListener = new View.OnClickListener() { // from class: com.disney.wdpro.park.checklist.e
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            i.G0(this.a, view);
        }
    };
    private boolean tabsInitialized;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.checklist.i$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/park/checklist/i$a;", "", "<init>", "()V", "", "id", "Lcom/disney/wdpro/park/checklist/i;", "a", "(Ljava/lang/String;)Lcom/disney/wdpro/park/checklist/i;", "ID_ARGUMENT_ID", "Ljava/lang/String;", "", "ACCESSIBILITY_ANNOUNCEMENT_DELAY", "J", "ACCESSIBILITY_ANNOUNCEMENT_DELAY_LAST_ITEM", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final i a(@NotNull String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            i iVar = new i();
            Bundle bundle = new Bundle();
            bundle.putString(i.ID_ARGUMENT_ID, id);
            iVar.setArguments(bundle);
            return iVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/disney/wdpro/park/checklist/i$b", "Landroidx/recyclerview/widget/RecyclerView$v;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "dx", "dy", "", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends RecyclerView.v {
        b() {
        }

        public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            i.this.H0();
        }
    }

    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"com/disney/wdpro/park/checklist/i$c", "Lcom/disney/wdpro/park/checklist/adapters/g;", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "", "itemId", "", "d", "(Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;)V", "Lq30/d;", "item", "", com.disney.wdpro.park.analytics.a.STATUS, "b", "(Lq30/d;Z)V", "Lq30/c;", "group", "isExpanded", "c", "(Lq30/c;Z)V", "a", "(Lq30/d;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements com.disney.wdpro.park.checklist.adapters.g {
        c() {
        }

        @Override // com.disney.wdpro.park.checklist.adapters.g
        public void a(Item item) {
            Intrinsics.checkNotNullParameter(item, "item");
            String strV0 = i.this.v0();
            if (strV0 != null) {
                p pVar = i.this.checklistViewModel;
                if (pVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                    pVar = null;
                }
                pVar.getChecklistAnalytics().i(strV0, item.getId());
            }
        }

        @Override // com.disney.wdpro.park.checklist.adapters.g
        public void b(Item item, boolean status) {
            Intrinsics.checkNotNullParameter(item, "item");
            i.this.C0(item, status);
            p pVar = i.this.checklistViewModel;
            p pVar2 = null;
            if (pVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                pVar = null;
            }
            pVar.F(item, status);
            String strV0 = i.this.v0();
            if (strV0 != null) {
                p pVar3 = i.this.checklistViewModel;
                if (pVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                } else {
                    pVar2 = pVar3;
                }
                pVar2.getChecklistAnalytics().g(strV0, item.getId(), status);
            }
        }

        @Override // com.disney.wdpro.park.checklist.adapters.g
        public void c(Group group, boolean isExpanded) {
            Intrinsics.checkNotNullParameter(group, "group");
            String strV0 = i.this.v0();
            if (strV0 != null) {
                p pVar = i.this.checklistViewModel;
                if (pVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                    pVar = null;
                }
                pVar.G(strV0, group, isExpanded);
            }
        }

        @Override // com.disney.wdpro.park.checklist.adapters.g
        public void d(CTA cta, String itemId) {
            Intrinsics.checkNotNullParameter(cta, "cta");
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            Action.DeepLink action = cta.getAction();
            if (action instanceof Action.DeepLink) {
                Action.DeepLink deepLink = action;
                if (Patterns.WEB_URL.matcher(deepLink.getUrl()).matches()) {
                    ((com.disney.wdpro.commons.f) i.this).childNavigator.t(Uri.parse(deepLink.getUrl())).l().navigate();
                } else {
                    com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.f) i.this).childNavigator;
                    Context contextRequireContext = i.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    cVar.t(o0.a(contextRequireContext, deepLink.getUrl())).navigate();
                }
            } else if (action instanceof Action.MethodCall) {
                ((Action.MethodCall) action).getMethod().invoke();
            }
            String strV0 = i.this.v0();
            if (strV0 != null) {
                p pVar = i.this.checklistViewModel;
                if (pVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                    pVar = null;
                }
                pVar.getChecklistAnalytics().j(strV0, itemId);
            }
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/disney/wdpro/park/checklist/i$d", "Landroidx/recyclerview/widget/RecyclerView$u;", "Landroidx/recyclerview/widget/RecyclerView;", "rv", "Landroid/view/MotionEvent;", "e", "", "onInterceptTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)Z", "", "onTouchEvent", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/MotionEvent;)V", "disallowIntercept", "onRequestDisallowInterceptTouchEvent", "(Z)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements RecyclerView.u {
        final /* synthetic */ com.disney.wdpro.support.sticky_header.e $itemDecorator;

        d(com.disney.wdpro.support.sticky_header.e eVar) {
            this.$itemDecorator = eVar;
        }

        public boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
            Intrinsics.checkNotNullParameter(rv, "rv");
            Intrinsics.checkNotNullParameter(e, "e");
            return this.$itemDecorator.k(e);
        }

        public void onRequestDisallowInterceptTouchEvent(boolean disallowIntercept) {
        }

        public void onTouchEvent(RecyclerView rv, MotionEvent e) {
            Intrinsics.checkNotNullParameter(rv, "rv");
            Intrinsics.checkNotNullParameter(e, "e");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.park.checklist.ChecklistFragment$makeAnnouncementByItemChanged$1", f = "ChecklistFragment.kt", i = {}, l = {493}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $announcement;
        final /* synthetic */ long $announcementDelay;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.park.checklist.ChecklistFragment$makeAnnouncementByItemChanged$1$1", f = "ChecklistFragment.kt", i = {}, l = {494}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $announcement;
            final /* synthetic */ long $announcementDelay;
            int label;
            final /* synthetic */ i this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(long j, i iVar, String str, Continuation<? super a> continuation) {
                super(2, continuation);
                this.$announcementDelay = j;
                this.this$0 = iVar;
                this.$announcement = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.$announcementDelay, this.this$0, this.$announcement, continuation);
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
                AccessibilityManagerExtensionsKt.announceMessage$default(this.this$0.n0(), this.$announcement, 0, 2, (Object) null);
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
            return i.this.new e(this.$announcementDelay, this.$announcement, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                e0 viewLifecycleOwner = i.this.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                u.b bVar = u.b.RESUMED;
                a aVar = new a(this.$announcementDelay, i.this, this.$announcement, null);
                this.label = 1;
                if (androidx.lifecycle.z0.b(viewLifecycleOwner, bVar, aVar, this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/disney/wdpro/park/checklist/i$f", "Lcom/google/android/material/tabs/TabLayout$d;", "Lcom/google/android/material/tabs/TabLayout$f;", "tab", "", "onTabSelected", "(Lcom/google/android/material/tabs/TabLayout$f;)V", "onTabUnselected", "onTabReselected", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class f implements TabLayout.d {
        f() {
        }

        public void onTabReselected(TabLayout.f tab) {
            i.this.m0(tab);
        }

        public void onTabSelected(TabLayout.f tab) {
            i.this.m0(tab);
        }

        public void onTabUnselected(TabLayout.f tab) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A0(int i) {
        return RecyclerViewExpandableItemManager.o(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B0(i iVar, int i) {
        com.disney.wdpro.park.checklist.adapters.c cVar = iVar.checkListAdapter;
        if (cVar != null) {
            cVar.Y(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C0(Item item, boolean status) {
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(n0())) {
            p pVar = this.checklistViewModel;
            if (pVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                pVar = null;
            }
            String strE = pVar.E(status);
            p pVar2 = this.checklistViewModel;
            if (pVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                pVar2 = null;
            }
            String strE2 = pVar2.E(!status);
            p pVar3 = this.checklistViewModel;
            if (pVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                pVar3 = null;
            }
            Integer numB = pVar3.B(strE2);
            int iIntValue = numB != null ? numB.intValue() : 2;
            com.disney.wdpro.dash.couchbase.o oVarS0 = s0();
            int i = a7.cb_checkList_accessibilityChecklistItemHasBeenMoved;
            Text title = item.getTitle();
            String strD = oVarS0.d(i, title != null ? title.getText() : null, strE);
            long j = iIntValue > 1 ? ACCESSIBILITY_ANNOUNCEMENT_DELAY : ACCESSIBILITY_ANNOUNCEMENT_DELAY_LAST_ITEM;
            e0 viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            kotlinx.coroutines.i.d(f0.a(viewLifecycleOwner), (CoroutineContext) null, (r0) null, new e(j, strD, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D0(i iVar, Pair pair) {
        UiDto sVarC;
        MessageDto messageDtoB;
        ImageDefinition imageDefinitionN;
        View view;
        ListItemStylesDto lVarF;
        ModuleDTO moduleDTOD;
        TextView textView;
        TextView textView2;
        s30.g gVar;
        ConstraintLayout constraintLayout;
        HeroImageView heroImageView;
        ModuleDTO moduleDTOC;
        ImageDTO image;
        ChecklistModel aVar = (ChecklistModel) pair.getFirst();
        ChecklistError checklistError = (ChecklistError) pair.getSecond();
        p pVar = null;
        if (aVar != null) {
            UiDto sVarC2 = aVar.getUi();
            if (sVarC2 == null || (moduleDTOC = sVarC2.getHeader()) == null || (image = moduleDTOC.getImage()) == null) {
                imageDefinitionN = null;
            } else {
                Context contextRequireContext = iVar.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                imageDefinitionN = com.disney.wdpro.support.util.k.n(image, contextRequireContext, 0, 2, (Object) null);
            }
            AnimatedImageCardItem animatedImageCardItem = new AnimatedImageCardItem(CardItem.Module.HUB_IMAGE, (String) null, (String) null, (Text) null, 0L, (CardItem.Feature) null, (String) null, (String) null, imageDefinitionN, (Integer) null, 766, (DefaultConstructorMarker) null);
            s30.g gVar2 = iVar.binding;
            if (gVar2 != null && (heroImageView = gVar2.headerImage) != null) {
                heroImageView.setImage(animatedImageCardItem, 0);
            }
            UiDto sVarC3 = aVar.getUi();
            if (sVarC3 != null && (moduleDTOD = sVarC3.getHeaderWithCopy()) != null) {
                String backgroundColor = moduleDTOD.getBackgroundColor();
                if (backgroundColor != null && (gVar = iVar.binding) != null && (constraintLayout = gVar.headerVw) != null) {
                    ColorUI colorUI = new ColorUI(backgroundColor);
                    Context contextRequireContext2 = iVar.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                    constraintLayout.setBackgroundColor(ColorUI.getColor$default(colorUI, contextRequireContext2, 0, 2, (Object) null));
                }
                s30.g gVar3 = iVar.binding;
                if (gVar3 != null && (textView2 = gVar3.headerTitle) != null) {
                    TextDTO title = moduleDTOD.getTitle();
                    Context contextRequireContext3 = iVar.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
                    j.a(textView2, title, contextRequireContext3);
                }
                s30.g gVar4 = iVar.binding;
                if (gVar4 != null && (textView = gVar4.headerSubtitle) != null) {
                    TextDTO subtitle = moduleDTOD.getSubtitle();
                    Context contextRequireContext4 = iVar.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "requireContext(...)");
                    j.a(textView, subtitle, contextRequireContext4);
                }
            }
            s30.g gVar5 = iVar.binding;
            if (gVar5 != null && (view = gVar5.backgroundView) != null) {
                UiDto sVarC4 = aVar.getUi();
                ColorUI colorUI2 = new ColorUI((sVarC4 == null || (lVarF = sVarC4.getListItemStyles()) == null) ? null : lVarF.getBackgroundColor());
                Context contextRequireContext5 = iVar.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "requireContext(...)");
                view.setBackgroundColor(ColorUI.getColor$default(colorUI2, contextRequireContext5, 0, 2, (Object) null));
            }
        }
        if (checklistError == null) {
            iVar.l0(false);
            if (iVar.tabsInitialized) {
                iVar.m0(iVar.u0());
                TabLayout.f fVarP0 = iVar.p0();
                p pVar2 = iVar.checklistViewModel;
                if (pVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                    pVar2 = null;
                }
                p pVar3 = iVar.checklistViewModel;
                if (pVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                    pVar3 = null;
                }
                String strD = pVar2.D(pVar3.A());
                p pVar4 = iVar.checklistViewModel;
                if (pVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                    pVar4 = null;
                }
                iVar.L0(fVarP0, strD, pVar4.A());
                TabLayout.f fVarO0 = iVar.o0();
                p pVar5 = iVar.checklistViewModel;
                if (pVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                    pVar5 = null;
                }
                p pVar6 = iVar.checklistViewModel;
                if (pVar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                    pVar6 = null;
                }
                String strD2 = pVar5.D(pVar6.w());
                p pVar7 = iVar.checklistViewModel;
                if (pVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                } else {
                    pVar = pVar7;
                }
                iVar.L0(fVarO0, strD2, pVar.w());
            } else {
                iVar.y0(aVar);
                iVar.tabsInitialized = true;
            }
        } else {
            if (checklistError.getSource() == o.Ui) {
                iVar.l0(true);
            } else if (aVar != null && (sVarC = aVar.getUi()) != null && (messageDtoB = sVarC.getErrorMessage()) != null) {
                iVar.j0(messageDtoB);
            }
            checklistError.getException();
            Objects.toString(checklistError.getSource());
        }
        return Unit.INSTANCE;
    }

    private final void E0() {
        Set<String> setV;
        String strV0 = v0();
        p pVar = this.checklistViewModel;
        p pVar2 = null;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            pVar = null;
        }
        if (Intrinsics.areEqual(strV0, pVar.A())) {
            p pVar3 = this.checklistViewModel;
            if (pVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            } else {
                pVar2 = pVar3;
            }
            setV = pVar2.z();
        } else {
            p pVar4 = this.checklistViewModel;
            if (pVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            } else {
                pVar2 = pVar4;
            }
            setV = pVar2.v();
        }
        com.disney.wdpro.park.checklist.adapters.c cVar = this.checkListAdapter;
        if (cVar != null) {
            cVar.N(setV);
        }
    }

    private final boolean F0(String tabId, int position, String currentTabId) {
        if (currentTabId != null) {
            return Intrinsics.areEqual(tabId, currentTabId);
        }
        return position == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G0(i iVar, View view) {
        String str = (String) view.getTag();
        if (str != null) {
            p pVar = iVar.checklistViewModel;
            if (pVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                pVar = null;
            }
            pVar.getChecklistAnalytics().h(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H0() {
        RecyclerViewExpandableItemManager recyclerViewExpandableItemManager;
        com.disney.wdpro.park.checklist.adapters.c cVar;
        List<Item> listO;
        String strV0;
        RecyclerView recyclerView;
        s30.g gVar = this.binding;
        p pVar = null;
        RecyclerView.q layoutManager = (gVar == null || (recyclerView = gVar.mainListRv) == null) ? null : recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1 || (recyclerViewExpandableItemManager = this.expandableItemManager) == null || recyclerViewExpandableItemManager.m() || (cVar = this.checkListAdapter) == null || (listO = cVar.O(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition)) == null || (strV0 = v0()) == null) {
                return;
            }
            p pVar2 = this.checklistViewModel;
            if (pVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            } else {
                pVar = pVar2;
            }
            pVar.K(strV0, listO);
        }
    }

    private final void J0() {
        String strV0 = v0();
        if (strV0 != null) {
            p pVar = this.checklistViewModel;
            if (pVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                pVar = null;
            }
            pVar.getChecklistAnalytics().l(strV0);
        }
    }

    private final void L0(TabLayout.f uiTab, String title, String tabId) {
        HyperionTabLayout hyperionTabLayout;
        if (uiTab != null) {
            p pVar = this.checklistViewModel;
            if (pVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                pVar = null;
            }
            String strX = pVar.x(tabId);
            s30.g gVar = this.binding;
            if (gVar == null || (hyperionTabLayout = gVar.tabsVw) == null) {
                return;
            }
            hyperionTabLayout.b(uiTab, title, strX);
        }
    }

    private final void f0() {
        s30.g gVar = this.binding;
        if (gVar != null) {
            gVar.loadingVw.t();
            LoadingView loadingView = gVar.loadingVw;
            Intrinsics.checkNotNullExpressionValue(loadingView, "loadingVw");
            LoadingView.k(loadingView, this, r0(), false, new Function0() { // from class: com.disney.wdpro.park.checklist.f
                public final Object invoke() {
                    return i.g0(this.a);
                }
            }, 4, (Object) null);
            gVar.loadingVw.u();
            gVar.placeholderImage.placeholderTextView().setGravity(81);
            gVar.placeholderImage.placeholderTextView().setTextSize(60.0f);
            gVar.mainListRv.addOnScrollListener(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(i iVar) {
        p pVar = iVar.checklistViewModel;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            pVar = null;
        }
        pVar.J(iVar.t0());
        return Unit.INSTANCE;
    }

    private final void h0() {
        ChecklistModel aVar;
        p pVar = this.checklistViewModel;
        p pVar2 = null;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            pVar = null;
        }
        Pair pair = (Pair) pVar.t().getValue();
        z0((pair == null || (aVar = (ChecklistModel) pair.getFirst()) == null) ? null : aVar.a(), true);
        String str = this.previousTabId;
        p pVar3 = this.checklistViewModel;
        if (pVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
        } else {
            pVar2 = pVar3;
        }
        if (Intrinsics.areEqual(str, pVar2.w())) {
            return;
        }
        J0();
        this.previousTabId = v0();
    }

    private final void i0() {
        ChecklistModel aVar;
        p pVar = this.checklistViewModel;
        p pVar2 = null;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            pVar = null;
        }
        Pair pair = (Pair) pVar.t().getValue();
        z0((pair == null || (aVar = (ChecklistModel) pair.getFirst()) == null) ? null : aVar.b(), false);
        String str = this.previousTabId;
        p pVar3 = this.checklistViewModel;
        if (pVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
        } else {
            pVar2 = pVar3;
        }
        if (Intrinsics.areEqual(str, pVar2.A())) {
            return;
        }
        J0();
        this.previousTabId = v0();
    }

    private final void j0(MessageDto errorData) {
        RecyclerView recyclerView;
        HyperionTabLayout hyperionTabLayout;
        l0(false);
        s30.g gVar = this.binding;
        if (gVar != null && (hyperionTabLayout = gVar.tabsVw) != null) {
            hyperionTabLayout.setVisibility(8);
        }
        s30.g gVar2 = this.binding;
        if (gVar2 != null && (recyclerView = gVar2.mainListRv) != null) {
            recyclerView.setVisibility(4);
        }
        k0(errorData);
        p pVar = this.checklistViewModel;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            pVar = null;
        }
        pVar.H();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    private final void k0(MessageDto data) {
        s30.g gVar;
        HeroImageView heroImageView;
        TextView textView;
        TextView textView2;
        Unit unit;
        HeroImageView heroImageView2;
        HeroImageView heroImageView3;
        ConstraintLayout constraintLayout;
        s30.g gVar2 = this.binding;
        if (gVar2 != null && (constraintLayout = gVar2.placeholderContainer) != null) {
            constraintLayout.setVisibility(0);
        }
        MediaOptions mediaOptions = data.getMediaOptions();
        if (mediaOptions != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            ImageDefinition imageDefinitionC = t.c(mediaOptions, contextRequireContext, 0, null, 6, null);
            if (imageDefinitionC == null) {
                gVar = this.binding;
                if (gVar != null && (heroImageView = gVar.placeholderImage) != null) {
                    heroImageView.setVisibility(4);
                }
            } else {
                s30.g gVar3 = this.binding;
                if (gVar3 != null && (heroImageView3 = gVar3.placeholderImage) != null) {
                    heroImageView3.setVisibility(0);
                }
                AnimatedImageCardItem animatedImageCardItem = new AnimatedImageCardItem(CardItem.Module.HUB_IMAGE, (String) null, (String) null, (Text) null, 0L, (CardItem.Feature) null, (String) null, (String) null, imageDefinitionC, (Integer) null, 766, (DefaultConstructorMarker) null);
                s30.g gVar4 = this.binding;
                if (gVar4 == null || (heroImageView2 = gVar4.placeholderImage) == null) {
                    unit = null;
                } else {
                    heroImageView2.setImage(animatedImageCardItem, 0);
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    gVar = this.binding;
                    if (gVar != null) {
                        heroImageView.setVisibility(4);
                    }
                }
            }
        } else {
            gVar = this.binding;
            if (gVar != null) {
                heroImageView.setVisibility(4);
            }
        }
        s30.g gVar5 = this.binding;
        if (gVar5 != null && (textView2 = gVar5.placeholderTitle) != null) {
            TextDTO title = data.getTitle();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            j.a(textView2, title, contextRequireContext2);
        }
        s30.g gVar6 = this.binding;
        if (gVar6 == null || (textView = gVar6.placeholderSubtitle) == null) {
            return;
        }
        TextDTO subtitle = data.getSubtitle();
        Context contextRequireContext3 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "requireContext(...)");
        j.a(textView, subtitle, contextRequireContext3);
    }

    private final void l0(boolean showScreenError) {
        s30.g gVar = this.binding;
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
    public final void m0(TabLayout.f tab) {
        if (tab != null) {
            Object objI = tab.i();
            p pVar = this.checklistViewModel;
            p pVar2 = null;
            if (pVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                pVar = null;
            }
            if (Intrinsics.areEqual(objI, pVar.A())) {
                i0();
                return;
            }
            p pVar3 = this.checklistViewModel;
            if (pVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            } else {
                pVar2 = pVar3;
            }
            if (Intrinsics.areEqual(objI, pVar2.w())) {
                h0();
            }
        }
    }

    private final TabLayout.f o0() {
        p pVar = this.checklistViewModel;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            pVar = null;
        }
        return x0(pVar.w());
    }

    private final TabLayout.f p0() {
        p pVar = this.checklistViewModel;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            pVar = null;
        }
        return x0(pVar.A());
    }

    private final String t0() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(ID_ARGUMENT_ID) : null;
        return string == null ? "" : string;
    }

    private final TabLayout.f u0() {
        HyperionTabLayout hyperionTabLayout;
        s30.g gVar = this.binding;
        if (gVar == null || (hyperionTabLayout = gVar.tabsVw) == null) {
            return null;
        }
        return hyperionTabLayout.getTabAt(hyperionTabLayout.getSelectedTabPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String v0() {
        TabLayout.f fVarU0 = u0();
        if (fVarU0 != null) {
            return w0(fVarU0);
        }
        return null;
    }

    private final String w0(TabLayout.f tab) {
        return (String) (tab != null ? tab.i() : null);
    }

    private final TabLayout.f x0(String id) {
        HyperionTabLayout hyperionTabLayout;
        HyperionTabLayout hyperionTabLayout2;
        s30.g gVar = this.binding;
        int i = 0;
        int tabCount = (gVar == null || (hyperionTabLayout2 = gVar.tabsVw) == null) ? 0 : hyperionTabLayout2.getTabCount();
        if (tabCount >= 0) {
            while (true) {
                s30.g gVar2 = this.binding;
                TabLayout.f tabAt = (gVar2 == null || (hyperionTabLayout = gVar2.tabsVw) == null) ? null : hyperionTabLayout.getTabAt(i);
                if (Intrinsics.areEqual(tabAt != null ? tabAt.i() : null, id)) {
                    return tabAt;
                }
                if (i != tabCount) {
                    i++;
                }
            }
        }
        return null;
    }

    private final void y0(ChecklistModel checklist) {
        UiDto sVarC;
        TabDataDto tabDataDtoG;
        s30.g gVar;
        HyperionTabLayout hyperionTabLayout;
        HyperionTabLayout hyperionTabLayout2;
        if (checklist == null || (sVarC = checklist.getUi()) == null || (tabDataDtoG = sVarC.getTabData()) == null || (gVar = this.binding) == null || (hyperionTabLayout = gVar.tabsVw) == null) {
            return;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ColorsDTO tabActive = tabDataDtoG.getTabActive();
        String textColor = tabActive != null ? tabActive.getTextColor() : null;
        ColorsDTO tabInactive = tabDataDtoG.getTabInactive();
        String textColor2 = tabInactive != null ? tabInactive.getTextColor() : null;
        ColorsDTO tabActive2 = tabDataDtoG.getTabActive();
        String backgroundColor = tabActive2 != null ? tabActive2.getBackgroundColor() : null;
        ColorsDTO tabInactive2 = tabDataDtoG.getTabInactive();
        String backgroundColor2 = tabInactive2 != null ? tabInactive2.getBackgroundColor() : null;
        ColorsDTO tabActive3 = tabDataDtoG.getTabActive();
        String dividerColor = tabActive3 != null ? tabActive3.getDividerColor() : null;
        ColorsDTO tabInactive3 = tabDataDtoG.getTabInactive();
        f1.a(hyperionTabLayout, contextRequireContext, textColor, textColor2, backgroundColor, backgroundColor2, dividerColor, tabInactive3 != null ? tabInactive3.getDividerColor() : null);
        this.previousTabId = v0();
        hyperionTabLayout.removeAllTabs();
        int i = 0;
        for (Object obj : tabDataDtoG.c()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TabDto tabDto = (TabDto) obj;
            p pVar = this.checklistViewModel;
            if (pVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                pVar = null;
            }
            String strD = pVar.D(tabDto.getId());
            TabLayout.f fVarNewTab = hyperionTabLayout.newTab();
            Intrinsics.checkNotNullExpressionValue(fVarNewTab, "newTab(...)");
            fVarNewTab.t(tabDto.getId());
            fVarNewTab.i.setTag(tabDto.getId());
            TabLayout.TabView tabView = fVarNewTab.i;
            Intrinsics.checkNotNullExpressionValue(tabView, "view");
            ViewExtensionsKt.setOnDebouncedClickListener(tabView, this.tabClickListener);
            p pVar2 = this.checklistViewModel;
            if (pVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
                pVar2 = null;
            }
            hyperionTabLayout.i(fVarNewTab, strD, pVar2.x(tabDto.getId()));
            fVarNewTab.u(strD);
            hyperionTabLayout.addTab(fVarNewTab, F0(tabDto.getId(), i, this.previousTabId));
            i = i2;
        }
        s30.g gVar2 = this.binding;
        if (gVar2 == null || (hyperionTabLayout2 = gVar2.tabsVw) == null) {
            return;
        }
        hyperionTabLayout2.setVisibility(0);
    }

    private final void z0(List<Group> checklist, boolean defaultCheckedState) {
        TabDataDto tabDataDtoG;
        List<TabDto> listC;
        MessageDto emptyMessage;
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
        p pVar = this.checklistViewModel;
        Object obj = null;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            pVar = null;
        }
        Pair pair = (Pair) pVar.t().getValue();
        UiDto sVarC = (pair == null || (aVar = (ChecklistModel) pair.getFirst()) == null) ? null : aVar.getUi();
        List<Group> list = checklist;
        if (list == null || list.isEmpty() || sVarC == null) {
            s30.g gVar = this.binding;
            if (gVar != null && (recyclerView = gVar.mainListRv) != null) {
                recyclerView.setVisibility(4);
            }
            s30.g gVar2 = this.binding;
            if (gVar2 != null && (constraintLayout = gVar2.placeholderContainer) != null) {
                constraintLayout.setVisibility(0);
            }
            if (sVarC == null || (tabDataDtoG = sVarC.getTabData()) == null || (listC = tabDataDtoG.c()) == null) {
                return;
            }
            for (Object obj2 : listC) {
                if (Intrinsics.areEqual(((TabDto) obj2).getId(), v0())) {
                    obj = obj2;
                    break;
                }
            }
            TabDto tabDto = (TabDto) obj;
            if (tabDto == null || (emptyMessage = tabDto.getEmptyMessage()) == null) {
                return;
            }
            k0(emptyMessage);
            return;
        }
        s30.g gVar3 = this.binding;
        if (gVar3 != null && (constraintLayout2 = gVar3.placeholderContainer) != null) {
            constraintLayout2.setVisibility(8);
        }
        s30.g gVar4 = this.binding;
        if (gVar4 != null && (recyclerView8 = gVar4.mainListRv) != null) {
            recyclerView8.setVisibility(0);
        }
        RecyclerViewExpandableItemManager recyclerViewExpandableItemManager = this.expandableItemManager;
        if (recyclerViewExpandableItemManager != null) {
            recyclerViewExpandableItemManager.r();
        }
        RecyclerViewExpandableItemManager recyclerViewExpandableItemManager2 = new RecyclerViewExpandableItemManager((Parcelable) null);
        this.expandableItemManager = recyclerViewExpandableItemManager2;
        s30.g gVar5 = this.binding;
        if (gVar5 != null && (recyclerView7 = gVar5.mainListRv) != null) {
            recyclerViewExpandableItemManager2.a(recyclerView7);
        }
        s30.g gVar6 = this.binding;
        if (gVar6 != null && (recyclerView6 = gVar6.mainListRv) != null) {
            recyclerView6.setItemAnimator((RecyclerView.n) null);
        }
        com.disney.wdpro.park.checklist.adapters.c cVar = new com.disney.wdpro.park.checklist.adapters.c(checklist, sVarC, defaultCheckedState, recyclerViewExpandableItemManager2, new c(), q0());
        this.checkListAdapter = cVar;
        cVar.setHasStableIds(true);
        com.disney.wdpro.park.checklist.adapters.c cVar2 = this.checkListAdapter;
        if (cVar2 != null) {
            RecyclerView.h hVarD = recyclerViewExpandableItemManager2.d(cVar2);
            Intrinsics.checkNotNullExpressionValue(hVarD, "createWrappedAdapter(...)");
            s30.g gVar7 = this.binding;
            if (gVar7 != null && (recyclerView5 = gVar7.mainListRv) != null) {
                recyclerView5.setAdapter(hVarD);
            }
        }
        recyclerViewExpandableItemManager2.e();
        s30.g gVar8 = this.binding;
        if (gVar8 != null && (recyclerView2 = gVar8.mainListRv) != null && recyclerView2.getItemDecorationCount() == 0) {
            com.disney.wdpro.support.sticky_header.e eVar = new com.disney.wdpro.support.sticky_header.e(new com.disney.wdpro.support.sticky_header.e.a() { // from class: com.disney.wdpro.park.checklist.g
                public final boolean isPinnedViewType(int i) {
                    return i.A0(i);
                }
            });
            eVar.j(new com.disney.wdpro.support.sticky_header.e.b() { // from class: com.disney.wdpro.park.checklist.h
                public final void a(int i) {
                    i.B0(this.a, i);
                }
            });
            s30.g gVar9 = this.binding;
            if (gVar9 != null && (recyclerView4 = gVar9.mainListRv) != null) {
                recyclerView4.addOnItemTouchListener(new d(eVar));
            }
            s30.g gVar10 = this.binding;
            if (gVar10 != null && (recyclerView3 = gVar10.mainListRv) != null) {
                recyclerView3.addItemDecoration(eVar);
            }
        }
        E0();
        com.disney.wdpro.park.checklist.adapters.c cVar3 = this.checkListAdapter;
        if (cVar3 != null) {
            cVar3.notifyDataSetChanged();
        }
        H0();
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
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
    public final AccessibilityManager n0() {
        AccessibilityManager accessibilityManager = this.accessibilityManager;
        if (accessibilityManager != null) {
            return accessibilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessibilityManager");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        p pVar = (p) v1.f(requireActivity(), getViewModelFactory()).a(p.class);
        this.checklistViewModel = pVar;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            pVar = null;
        }
        pVar.J(t0());
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        MotionLayout root;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        s30.g gVarC = s30.g.c(inflater, container, false);
        this.binding = gVarC;
        return (gVarC == null || (root = gVarC.getRoot()) == null) ? inflater.inflate(y6.fragment_checklist, container, false) : root;
    }

    public void onResume() {
        super.onResume();
        H0();
    }

    public void onStop() {
        p pVar = this.checklistViewModel;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            pVar = null;
        }
        pVar.I();
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView recyclerView;
        HyperionTabLayout hyperionTabLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        f0();
        s30.g gVar = this.binding;
        if (gVar != null && (hyperionTabLayout = gVar.tabsVw) != null) {
            hyperionTabLayout.addOnTabSelectedListener(new f());
        }
        s30.g gVar2 = this.binding;
        if (gVar2 != null && (recyclerView = gVar2.mainListRv) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        p pVar = this.checklistViewModel;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("checklistViewModel");
            pVar = null;
        }
        pVar.t().observe(getViewLifecycleOwner(), new j.a(new Function1() { // from class: com.disney.wdpro.park.checklist.d
            public final Object invoke(Object obj) {
                return i.D0(this.a, (Pair) obj);
            }
        }));
    }

    @NotNull
    public final w q0() {
        w wVar = this.glueTextRepository;
        if (wVar != null) {
            return wVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextRepository");
        return null;
    }

    @NotNull
    public final LiveConfigurations r0() {
        LiveConfigurations liveConfigurations = this.liveConfigurations;
        if (liveConfigurations != null) {
            return liveConfigurations;
        }
        Intrinsics.throwUninitializedPropertyAccessException("liveConfigurations");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.dash.couchbase.o s0() {
        com.disney.wdpro.dash.couchbase.o oVar = this.parkLibLocalizationUtils;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkLibLocalizationUtils");
        return null;
    }
}
