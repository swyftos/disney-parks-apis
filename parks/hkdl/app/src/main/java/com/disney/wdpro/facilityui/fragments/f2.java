package com.disney.wdpro.facilityui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.facilityui.views.FinderBottomSheetBehavior;
import com.disney.wdpro.support.views.loading.LoadingView;
import com.disney.wdpro.support.widget.DrawerPillButton;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ts.LoadingState;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 h2\u00020\u00012\u00020\u0002:\u0001iB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u001b\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J#\u0010\u0016\u001a\u00020\u00052\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u0013\"\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010 \u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u0017\u0010(\u001a\u00020\u00052\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020&H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.JM\u00105\u001a\u00020\u00052\n\b\u0002\u0010/\u001a\u0004\u0018\u00010,2\u0006\u00100\u001a\u00020&2\u0006\u00101\u001a\u00020,2\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020,\u0018\u0001022\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020,\u0018\u000102¢\u0006\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R<\u0010D\u001a\u001c\u0012\t\u0012\u00070,¢\u0006\u0002\bB\u0012\r\u0012\u000b\u0012\u0002\b\u00030C¢\u0006\u0002\bB0A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010K\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010U\u001a\u00020T8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bU\u0010VR\u001c\u0010X\u001a\b\u0012\u0002\b\u0003\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u001c\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010]\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010_\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010a\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010`R\u0016\u0010b\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010g\u001a\u0004\u0018\u00010d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\be\u0010f¨\u0006j"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/f2;", "Lcom/disney/wdpro/commons/f;", "Lvo/a;", "<init>", "()V", "", "D2", "H2", "x2", "", "bottomSheetState", "Q2", "(I)V", "N2", "Lz80/b;", "loadingViewConfiguration", "E2", "(Lz80/b;)V", "P2", "", "Landroid/view/View;", "views", "z2", "([Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "", "hidden", "onHiddenChanged", "(Z)V", "onBackPressed", "()Z", "", "getAnalyticsPageName", "()Ljava/lang/String;", "facilityId", "showList", "category", "", "filterNameList", "filterIdList", "O2", "(Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Liu/c2;", "genericMapViewModel", "Liu/c2;", "", "Lkotlin/jvm/JvmSuppressWildcards;", "Ljava/lang/Class;", "headerProvider", "Ljava/util/Map;", "B2", "()Ljava/util/Map;", "setHeaderProvider", "(Ljava/util/Map;)V", "Lbp/l;", "glueTextUtil", "Lbp/l;", "A2", "()Lbp/l;", "setGlueTextUtil", "(Lbp/l;)V", "Lcom/disney/wdpro/facilityui/fragments/v2;", "genericMapFragment", "Lcom/disney/wdpro/facilityui/fragments/v2;", "Lcom/disney/wdpro/facilityui/fragments/m3;", "genericMapListFragment", "Lcom/disney/wdpro/facilityui/fragments/m3;", "Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior;", "finderBottomSheetBehavior", "Lcom/disney/wdpro/facilityui/views/FinderBottomSheetBehavior;", "contentViews", "[Landroid/view/View;", "Lrs/i;", "binding", "Lrs/i;", "mapType", "Ljava/lang/String;", "categoryId", "withLoadingScreen", "Z", "Lx80/b;", "C2", "()Lx80/b;", "tabGradientState", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenericMapCompositeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericMapCompositeFragment.kt\ncom/disney/wdpro/facilityui/fragments/GenericMapCompositeFragment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,332:1\n14060#2,2:333\n*S KotlinDebug\n*F\n+ 1 GenericMapCompositeFragment.kt\ncom/disney/wdpro/facilityui/fragments/GenericMapCompositeFragment\n*L\n285#1:333,2\n*E\n"})
public final class f2 extends com.disney.wdpro.commons.f implements vo.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private rs.i binding;
    private String categoryId;
    private View[] contentViews;
    private FinderBottomSheetBehavior<?> finderBottomSheetBehavior;
    private v2 genericMapFragment;
    private m3 genericMapListFragment;
    private iu.c2 genericMapViewModel;

    @Inject
    public bp.l glueTextUtil;

    @Inject
    public Map<String, Class<?>> headerProvider;
    private String mapType;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    private boolean withLoadingScreen;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.fragments.f2$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/f2$a;", "", "<init>", "()V", "", "mapType", "categoryId", "", "withLoadingScreen", "Lcom/disney/wdpro/facilityui/fragments/f2;", "a", "(Ljava/lang/String;Ljava/lang/String;Z)Lcom/disney/wdpro/facilityui/fragments/f2;", "", "state", "Lx80/b;", "gradientState", "", "c", "(ILx80/b;)V", "CATEGORY_ID", "Ljava/lang/String;", "EMPTY_STRING", "WITH_LOADING_SCREEN", "HEADER", "MAP_SCREEN_REPORTER_KEY", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ f2 b(Companion companion, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = "";
            }
            if ((i & 4) != 0) {
                z = false;
            }
            return companion.a(str, str2, z);
        }

        public final f2 a(String mapType, String categoryId, boolean withLoadingScreen) {
            f2 f2Var = new f2();
            Bundle bundle = new Bundle();
            bundle.putString("map_type", mapType);
            bundle.putString("category_id", categoryId);
            bundle.putBoolean("with_loading_screen", withLoadingScreen);
            f2Var.setArguments(bundle);
            return f2Var;
        }

        public final void c(int state, x80.b gradientState) {
            Intrinsics.checkNotNullParameter(gradientState, "gradientState");
            if (state == 5) {
                gradientState.c("finder", false);
            } else {
                gradientState.c("finder", true);
            }
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoadingView.b.values().length];
            try {
                iArr[LoadingView.b.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoadingView.b.LOADED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoadingView.b.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/disney/wdpro/facilityui/fragments/f2$c", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior$g;", "Landroid/view/View;", "bottomSheet", "", "newState", "", "onStateChanged", "(Landroid/view/View;I)V", "", "slideOffset", "onSlide", "(Landroid/view/View;F)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends BottomSheetBehavior.g {
        c() {
        }

        public void onSlide(View bottomSheet, float slideOffset) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            iu.c2 c2Var = f2.this.genericMapViewModel;
            if (c2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var = null;
            }
            c2Var.O0(slideOffset);
        }

        public void onStateChanged(View bottomSheet, int newState) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            iu.c2 c2Var = f2.this.genericMapViewModel;
            if (c2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var = null;
            }
            c2Var.P0(newState);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/facilityui/fragments/f2$d", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "", "onDebouncedClick", "(Landroid/view/View;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends com.disney.wdpro.support.views.n {
        d() {
        }

        public void onDebouncedClick(View v) {
            iu.c2 c2Var = f2.this.genericMapViewModel;
            if (c2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var = null;
            }
            c2Var.Z0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class e implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        e(Function1 function1) {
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

    public f2() {
        setScreenKey("finderKey");
        setScreenNameAutoSent(false);
    }

    private final x80.b C2() {
        x80.a aVarRequireActivity = requireActivity();
        x80.a aVar = aVarRequireActivity instanceof x80.a ? aVarRequireActivity : null;
        if (aVar != null) {
            return aVar.V0();
        }
        return null;
    }

    private final void D2() {
        DrawerPillButton drawerPillButton;
        View view;
        rs.i iVar = this.binding;
        if (iVar != null && (view = iVar.listFragmentContainerView) != null) {
            this.finderBottomSheetBehavior = FinderBottomSheetBehavior.INSTANCE.b(view);
        }
        androidx.fragment.app.m0 m0VarR = getChildFragmentManager().r();
        Map<String, Class<?>> mapB2 = B2();
        Bundle arguments = getArguments();
        m3 m3Var = null;
        Class<?> cls = mapB2.get(arguments != null ? arguments.getString("map_type") : null);
        Class<?> cls2 = cls instanceof Class ? cls : null;
        if (cls2 != null) {
            m0VarR.d(ls.j2.headerFragmentContainerView, cls2, (Bundle) null, "header");
        }
        Fragment fragmentN0 = getChildFragmentManager().n0(ls.j2.mapFragmentContainerView);
        if (fragmentN0 == null) {
            v2 v2VarB = v2.Companion.b(v2.INSTANCE, false, false, false, false, false, false, false, null, null, 511, null);
            this.genericMapFragment = v2VarB;
            int i = ls.j2.mapFragmentContainerView;
            if (v2VarB == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapFragment");
                v2VarB = null;
            }
            Intrinsics.checkNotNull(m0VarR.b(i, v2VarB));
        } else {
            this.genericMapFragment = (v2) fragmentN0;
        }
        Fragment fragmentN1 = getChildFragmentManager().n0(ls.j2.listFragmentContainerView);
        if (fragmentN1 == null) {
            m3 m3VarA = m3.INSTANCE.a(iu.c2.class);
            this.genericMapListFragment = m3VarA;
            int i2 = ls.j2.listFragmentContainerView;
            if (m3VarA == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapListFragment");
            } else {
                m3Var = m3VarA;
            }
            Intrinsics.checkNotNull(m0VarR.b(i2, m3Var));
        } else {
            this.genericMapListFragment = (m3) fragmentN1;
        }
        m0VarR.k();
        rs.i iVar2 = this.binding;
        if (iVar2 == null || (drawerPillButton = iVar2.buttonShowList) == null) {
            return;
        }
        drawerPillButton.setOnClickListener(new d());
    }

    private final void E2(z80.b loadingViewConfiguration) {
        f2 f2Var;
        LoadingView loadingView;
        LoadingView loadingView2;
        if (!this.withLoadingScreen) {
            iu.c2 c2Var = this.genericMapViewModel;
            if (c2Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
                c2Var = null;
            }
            c2Var.I0(this.categoryId);
            return;
        }
        if (loadingViewConfiguration != null) {
            rs.i iVar = this.binding;
            if (iVar == null || (loadingView2 = iVar.loadingVw) == null) {
                f2Var = this;
            } else {
                f2Var = this;
                LoadingView.u(loadingView2, f2Var, loadingViewConfiguration, false, new Function0() { // from class: com.disney.wdpro.facilityui.fragments.z1
                    public final Object invoke() {
                        return f2.G2(this.a);
                    }
                }, 4, (Object) null);
            }
            rs.i iVar2 = f2Var.binding;
            if (iVar2 == null || (loadingView = iVar2.loadingVw) == null) {
                return;
            }
            loadingView.B();
        }
    }

    static /* synthetic */ void F2(f2 f2Var, z80.b bVar, int i, Object obj) {
        if ((i & 1) != 0) {
            bVar = null;
        }
        f2Var.E2(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G2(f2 f2Var) {
        iu.c2 c2Var = f2Var.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        c2Var.I0(f2Var.categoryId);
        return Unit.INSTANCE;
    }

    private final void H2() {
        iu.c2 c2Var = this.genericMapViewModel;
        iu.c2 c2Var2 = null;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        c2Var.M1().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.a2
            public final Object invoke(Object obj) {
                return f2.I2(this.a, (Boolean) obj);
            }
        }));
        iu.c2 c2Var3 = this.genericMapViewModel;
        if (c2Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var3 = null;
        }
        manage(c2Var3.X()).observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.b2
            public final Object invoke(Object obj) {
                return f2.J2(this.a, (Integer) obj);
            }
        }));
        iu.c2 c2Var4 = this.genericMapViewModel;
        if (c2Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var4 = null;
        }
        manage(c2Var4.K0()).observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.c2
            public final Object invoke(Object obj) {
                return f2.K2(this.a, (LoadingState) obj);
            }
        }));
        iu.c2 c2Var5 = this.genericMapViewModel;
        if (c2Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
        } else {
            c2Var2 = c2Var5;
        }
        c2Var2.y0().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.d2
            public final Object invoke(Object obj) {
                return f2.L2(this.a, (Unit) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I2(f2 f2Var, Boolean bool) {
        DrawerPillButton drawerPillButton;
        rs.i iVar = f2Var.binding;
        if (iVar != null && (drawerPillButton = iVar.buttonShowList) != null) {
            drawerPillButton.setVisibility(Intrinsics.areEqual(bool, Boolean.TRUE) ? 0 : 8);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J2(f2 f2Var, Integer num) {
        Intrinsics.checkNotNull(num);
        f2Var.Q2(num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K2(f2 f2Var, LoadingState loadingState) {
        LoadingView loadingView;
        if (f2Var.withLoadingScreen) {
            rs.i iVar = f2Var.binding;
            View[] viewArr = null;
            if (((iVar == null || (loadingView = iVar.loadingVw) == null) ? null : loadingView.getContentState()) == null) {
                f2Var.E2(loadingState.getLoadingViewConfiguration());
            } else if (loadingState.getHeaderLoaded() && loadingState.getDataLoaded()) {
                View[] viewArr2 = f2Var.contentViews;
                if (viewArr2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentViews");
                } else {
                    viewArr = viewArr2;
                }
                f2Var.z2((View[]) Arrays.copyOf(viewArr, viewArr.length));
            } else {
                f2Var.P2(loadingState.getLoadingViewConfiguration());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L2(f2 f2Var, Unit unit) {
        x0 x0VarO0 = f2Var.getChildFragmentManager().o0("header");
        x0 x0Var = x0VarO0 instanceof x0 ? x0VarO0 : null;
        int iU1 = x0Var != null ? x0Var.U1() - x0Var.E0() : 0;
        FrameLayout frameLayout = (FrameLayout) f2Var.requireView().findViewById(ls.j2.mapFragmentContainerView);
        ViewGroup.LayoutParams layoutParams = frameLayout != null ? frameLayout.getLayoutParams() : null;
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.b) layoutParams).setMargins(0, -iU1, 0, 0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M2(DrawerPillButton drawerPillButton, Integer num) {
        ViewGroup.LayoutParams layoutParams = drawerPillButton.getLayoutParams();
        ConstraintLayout.b bVar = layoutParams instanceof ConstraintLayout.b ? (ConstraintLayout.b) layoutParams : null;
        if (bVar != null) {
            Intrinsics.checkNotNull(num);
            ((ViewGroup.MarginLayoutParams) bVar).bottomMargin = num.intValue();
        }
        drawerPillButton.setLayoutParams(bVar);
        return Unit.INSTANCE;
    }

    private final void N2() {
        LoadingView loadingView;
        LoadingView loadingView2;
        rs.i iVar = this.binding;
        if (iVar == null || !this.withLoadingScreen) {
            return;
        }
        View view = iVar.headerFragmentContainerView;
        Intrinsics.checkNotNullExpressionValue(view, "headerFragmentContainerView");
        View view2 = iVar.mapFragmentContainerView;
        Intrinsics.checkNotNullExpressionValue(view2, "mapFragmentContainerView");
        View view3 = iVar.listFragmentContainerView;
        Intrinsics.checkNotNullExpressionValue(view3, "listFragmentContainerView");
        this.contentViews = new View[]{view, view2, view3};
        rs.i iVar2 = this.binding;
        if (iVar2 != null && (loadingView2 = iVar2.loadingVw) != null) {
            loadingView2.A();
        }
        rs.i iVar3 = this.binding;
        if (iVar3 != null && (loadingView = iVar3.loadingVw) != null) {
            loadingView.setVisibility(8);
        }
        View[] viewArr = this.contentViews;
        if (viewArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentViews");
            viewArr = null;
        }
        for (View view4 : viewArr) {
            view4.setVisibility(8);
        }
    }

    private final void P2(z80.b loadingViewConfiguration) {
        rs.i iVar;
        LoadingView loadingView;
        LoadingView loadingView2;
        rs.i iVar2 = this.binding;
        if (((iVar2 == null || (loadingView2 = iVar2.loadingVw) == null) ? null : loadingView2.getContentState()) != LoadingView.b.LOADING || loadingViewConfiguration == null || (iVar = this.binding) == null || (loadingView = iVar.loadingVw) == null) {
            return;
        }
        loadingView.E(loadingViewConfiguration);
    }

    private final void Q2(int bottomSheetState) {
        DrawerPillButton drawerPillButton;
        DrawerPillButton drawerPillButton2;
        CharSequence text;
        DrawerPillButton drawerPillButton3;
        DrawerPillButton drawerPillButton4;
        DrawerPillButton drawerPillButton5;
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior = this.finderBottomSheetBehavior;
        if (finderBottomSheetBehavior != null) {
            finderBottomSheetBehavior.Z0(bottomSheetState);
        }
        bp.l lVarA2 = A2();
        String string = getString(ls.n2.cb_finder_menu_show_list_icon);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strQ = v80.b0.q(getContext(), lVarA2.c(string), ls.n2.icon_show_list);
        rs.i iVar = this.binding;
        if (iVar != null && (drawerPillButton5 = iVar.buttonShowList) != null) {
            Intrinsics.checkNotNull(strQ);
            drawerPillButton5.i(strQ, com.disney.wdpro.support.widget.h.LEFT);
        }
        if (bottomSheetState == 5) {
            rs.i iVar2 = this.binding;
            if (iVar2 != null && (drawerPillButton4 = iVar2.buttonShowList) != null) {
                drawerPillButton4.setVisibility(0);
            }
            rs.i iVar3 = this.binding;
            if (iVar3 != null && (drawerPillButton3 = iVar3.buttonShowList) != null) {
                bp.l lVarA3 = A2();
                String string2 = getString(ls.n2.cb_finder_menu_show_list);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                drawerPillButton3.setText(lVarA3.c(string2));
            }
        } else {
            rs.i iVar4 = this.binding;
            if (iVar4 != null && (drawerPillButton = iVar4.buttonShowList) != null) {
                drawerPillButton.setVisibility(8);
            }
        }
        rs.i iVar5 = this.binding;
        String string3 = null;
        DrawerPillButton drawerPillButton6 = iVar5 != null ? iVar5.buttonShowList : null;
        if (iVar5 != null && (drawerPillButton2 = iVar5.buttonShowList) != null && (text = drawerPillButton2.getText()) != null) {
            string3 = text.toString();
        }
        v80.b.e(drawerPillButton6, string3);
        x80.b bVarC2 = C2();
        if (bVarC2 != null) {
            INSTANCE.c(bottomSheetState, bVarC2);
        }
    }

    private final void x2() {
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior = this.finderBottomSheetBehavior;
        if (finderBottomSheetBehavior != null) {
            finderBottomSheetBehavior.c0(new c());
        }
        FinderBottomSheetBehavior<?> finderBottomSheetBehavior2 = this.finderBottomSheetBehavior;
        if (finderBottomSheetBehavior2 != null) {
            finderBottomSheetBehavior2.p1(new Function0() { // from class: com.disney.wdpro.facilityui.fragments.e2
                public final Object invoke() {
                    return f2.y2(this.a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y2(f2 f2Var) {
        iu.c2 c2Var = f2Var.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        iu.c2.f0(c2Var, false, 1, null);
        return Unit.INSTANCE;
    }

    private final void z2(View... views) {
        rs.i iVar;
        LoadingView loadingView;
        LoadingView loadingView2;
        rs.i iVar2 = this.binding;
        LoadingView.b contentState = (iVar2 == null || (loadingView2 = iVar2.loadingVw) == null) ? null : loadingView2.getContentState();
        if ((contentState == null ? -1 : b.$EnumSwitchMapping$0[contentState.ordinal()]) != 1 || (iVar = this.binding) == null || (loadingView = iVar.loadingVw) == null) {
            return;
        }
        LoadingView.y(loadingView, (View[]) Arrays.copyOf(views, views.length), 0L, (Function0) null, 6, (Object) null);
    }

    public final bp.l A2() {
        bp.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    public final Map<String, Class<?>> B2() {
        Map<String, Class<?>> map = this.headerProvider;
        if (map != null) {
            return map;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerProvider");
        return null;
    }

    public final void O2(String facilityId, boolean showList, String category, List<String> filterNameList, List<String> filterIdList) {
        Intrinsics.checkNotNullParameter(category, "category");
        iu.c2 c2Var = this.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        c2Var.J1(facilityId, showList, category, filterNameList, filterIdList);
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // vo.a
    public boolean onBackPressed() {
        v2 v2Var = this.genericMapFragment;
        if (v2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapFragment");
            v2Var = null;
        }
        return v2Var.onBackPressed();
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle savedInstanceState) throws Exception {
        super.onCreate(savedInstanceState);
        this.genericMapViewModel = (iu.c2) androidx.lifecycle.v1.d(requireActivity(), getViewModelFactory()).a(iu.c2.class);
        Bundle arguments = getArguments();
        this.mapType = arguments != null ? arguments.getString("map_type") : null;
        Bundle arguments2 = getArguments();
        this.categoryId = arguments2 != null ? arguments2.getString("category_id") : null;
        Bundle arguments3 = getArguments();
        this.withLoadingScreen = arguments3 != null ? arguments3.getBoolean("with_loading_screen") : false;
        if (this.mapType == null) {
            throw new Exception("MapType could not be null");
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        ConstraintLayout root;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        rs.i iVarC = rs.i.c(inflater, container, false);
        this.binding = iVarC;
        return (iVarC == null || (root = iVarC.getRoot()) == null) ? inflater.inflate(ls.l2.fragment_generic_map_composite, container, false) : root;
    }

    @Override // com.disney.wdpro.commons.f
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {
            return;
        }
        iu.c2 c2Var = this.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        c2Var.d1();
    }

    @Override // com.disney.wdpro.commons.f
    public void onResume() {
        super.onResume();
        if (isHidden()) {
            return;
        }
        iu.c2 c2Var = this.genericMapViewModel;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        c2Var.d1();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        final DrawerPillButton drawerPillButton;
        Intrinsics.checkNotNullParameter(view, "view");
        D2();
        H2();
        iu.c2 c2Var = this.genericMapViewModel;
        iu.c2 c2Var2 = null;
        if (c2Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
            c2Var = null;
        }
        String str = this.mapType;
        Intrinsics.checkNotNull(str);
        c2Var.o1(str);
        x2();
        N2();
        F2(this, null, 1, null);
        iu.c2 c2Var3 = this.genericMapViewModel;
        if (c2Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("genericMapViewModel");
        } else {
            c2Var2 = c2Var3;
        }
        c2Var2.A0(this.binding);
        rs.i iVar = this.binding;
        if (iVar == null || (drawerPillButton = iVar.buttonShowList) == null) {
            return;
        }
        s70.e0.a aVar = s70.e0.Companion;
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        aVar.a(rVarRequireActivity).E().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.facilityui.fragments.y1
            public final Object invoke(Object obj) {
                return f2.M2(drawerPillButton, (Integer) obj);
            }
        }));
    }
}
