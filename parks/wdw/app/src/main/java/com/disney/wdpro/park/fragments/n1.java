package com.disney.wdpro.park.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.park.z6;
import com.disney.wdpro.support.util.URLSpanNotifier;
import com.disney.wdpro.support.widget.SnowballHeader;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u001b\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/disney/wdpro/park/fragments/n1;", "Lcom/disney/wdpro/commons/viewmodels/b;", "Lcom/disney/wdpro/park/viewmodels/e;", "<init>", "()V", "", "q0", "", "name", "o0", "(Ljava/lang/String;)V", "", "isEnable", "r0", "(Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/lifecycle/u1$c;", "factory", "k0", "(Landroidx/lifecycle/u1$c;)Lcom/disney/wdpro/park/viewmodels/e;", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Lcom/disney/wdpro/park/util/o;", "parkLibLocalizationUtils", "Lcom/disney/wdpro/park/util/o;", "l0", "()Lcom/disney/wdpro/park/util/o;", "setParkLibLocalizationUtils", "(Lcom/disney/wdpro/park/util/o;)V", "Lg40/o;", "binding", "Lg40/o;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMapPermissionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapPermissionFragment.kt\ncom/disney/wdpro/park/fragments/MapPermissionFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1#2:167\n*E\n"})
public final class n1 extends com.disney.wdpro.commons.viewmodels.b<com.disney.wdpro.park.viewmodels.e> {

    @NotNull
    private static final String ANALYTICS_ACTION_LINK_DISMISS = "Dismiss";

    @NotNull
    private static final String ANALYTICS_ACTION_TOGGLE_DISABLE = "Disable";

    @NotNull
    private static final String ANALYTICS_ACTION_TOGGLE_ENABLE = "Enable";

    @NotNull
    private static final String ANALYTICS_ACTION_TOGGLE_NAME_SUFFIX = " Maps Toggle";

    @NotNull
    private static final String ANALYTICS_PAGE_STATE_KEY = "content/permissions/maps/settings";

    @NotNull
    private static final String ANALYTICS_PAGE_STATE_LINK_CATEGORY = "MapPermissions";

    @NotNull
    private static final String ANALYTICS_PAGE_STATE_PAGE_DETAILNAME = "Maps Permission Settings";

    @NotNull
    private static final String ANALYTICS_PERMISSION_OFF = "OFF";

    @NotNull
    private static final String ANALYTICS_PERMISSION_ON = "ON";

    @NotNull
    private static final String ANALYTICS_PERMISSION_PREFIX = "MapsSharingPermission_";

    @Nullable
    private g40.o binding;

    @Inject
    public com.disney.wdpro.dash.couchbase.o parkLibLocalizationUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.fragments.n1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0011R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/park/fragments/n1$a;", "", "<init>", "()V", "", "name", "d", "(Ljava/lang/String;)Ljava/lang/String;", "", "isEnable", "e", "(Z)Ljava/lang/String;", "f", "Lcom/disney/wdpro/park/fragments/n1;", "g", "()Lcom/disney/wdpro/park/fragments/n1;", "ANALYTICS_PAGE_STATE_KEY", "Ljava/lang/String;", "ANALYTICS_PAGE_STATE_LINK_CATEGORY", "ANALYTICS_PAGE_STATE_PAGE_DETAILNAME", "ANALYTICS_ACTION_LINK_DISMISS", "ANALYTICS_ACTION_TOGGLE_ENABLE", "ANALYTICS_ACTION_TOGGLE_DISABLE", "ANALYTICS_ACTION_TOGGLE_NAME_SUFFIX", "ANALYTICS_PERMISSION_PREFIX", "ANALYTICS_PERMISSION_ON", "ANALYTICS_PERMISSION_OFF", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String d(String name) {
            return name == null ? n1.ANALYTICS_ACTION_LINK_DISMISS : name;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String e(boolean isEnable) {
            return (isEnable ? n1.ANALYTICS_ACTION_TOGGLE_ENABLE : n1.ANALYTICS_ACTION_TOGGLE_DISABLE) + n1.ANALYTICS_ACTION_TOGGLE_NAME_SUFFIX;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String f(boolean isEnable) {
            String str = n1.ANALYTICS_PERMISSION_PREFIX + (isEnable ? n1.ANALYTICS_PERMISSION_ON : n1.ANALYTICS_PERMISSION_OFF);
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        @JvmStatic
        @NotNull
        public final n1 g() {
            return new n1();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/park/fragments/n1$b", "Lcom/disney/wdpro/support/util/URLSpanNotifier$a;", "", "URL", "", "onLinkClicked", "(Ljava/lang/String;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements URLSpanNotifier.a {
        b() {
        }

        public void onLinkClicked(String URL) {
            Intrinsics.checkNotNullParameter(URL, "URL");
            n1.this.o0(URL);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(n1 n1Var, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        ((com.disney.wdpro.park.viewmodels.e) n1Var.getViewModel()).r(z);
        com.disney.wdpro.park.viewmodels.e eVar = (com.disney.wdpro.park.viewmodels.e) n1Var.getViewModel();
        Context contextRequireContext = n1Var.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        eVar.u(contextRequireContext);
        n1Var.r0(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o0(String name) {
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", ANALYTICS_PAGE_STATE_LINK_CATEGORY), TuplesKt.to(com.disney.wdpro.park.analytics.a.PAGE_DETAILNAME, ANALYTICS_PAGE_STATE_PAGE_DETAILNAME)});
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b(INSTANCE.d(name), mapHashMapOf);
    }

    static /* synthetic */ void p0(n1 n1Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        n1Var.o0(str);
    }

    private final void q0() {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d(ANALYTICS_PAGE_STATE_KEY, n1.class.getSimpleName(), MapsKt.hashMapOf(new Pair[]{TuplesKt.to("link.category", ANALYTICS_PAGE_STATE_LINK_CATEGORY), TuplesKt.to(com.disney.wdpro.park.analytics.a.PAGE_DETAILNAME, ANALYTICS_PAGE_STATE_PAGE_DETAILNAME)}));
    }

    private final void r0(boolean isEnable) {
        Pair pair = TuplesKt.to("link.category", ANALYTICS_PAGE_STATE_LINK_CATEGORY);
        Pair pair2 = TuplesKt.to(com.disney.wdpro.park.analytics.a.PAGE_DETAILNAME, ANALYTICS_PAGE_STATE_PAGE_DETAILNAME);
        Companion companion = INSTANCE;
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{pair, pair2, TuplesKt.to(com.disney.wdpro.park.analytics.a.PERMISSION_STATE, companion.f(isEnable))});
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b(companion.e(isEnable), mapHashMapOf);
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.viewmodels.e getOrCreateViewModel(@NotNull androidx.lifecycle.u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (com.disney.wdpro.park.viewmodels.e) androidx.lifecycle.v1.f(requireActivity(), factory).a(com.disney.wdpro.park.viewmodels.e.class);
    }

    @NotNull
    public final com.disney.wdpro.dash.couchbase.o l0() {
        com.disney.wdpro.dash.couchbase.o oVar = this.parkLibLocalizationUtils;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkLibLocalizationUtils");
        return null;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        g40.o oVarC = g40.o.c(inflater, container, false);
        this.binding = oVarC;
        if (oVarC != null) {
            return oVarC.getRoot();
        }
        return null;
    }

    public void onDestroyView() {
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
        p0(this, null, 1, null);
        this.binding = null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        String strC;
        String strC2;
        String strC3;
        TextView textView;
        SnowballHeader snowballHeader;
        TextSwitcher headerViewTitle;
        SnowballHeader snowballHeader2;
        SwitchCompat switchCompat;
        SwitchCompat switchCompat2;
        SwitchCompat switchCompat3;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        g40.o oVar = this.binding;
        if (oVar != null && (switchCompat3 = oVar.googleMapPermissionToggle) != null) {
            switchCompat3.setOnCheckedChangeListener(null);
        }
        g40.o oVar2 = this.binding;
        if (oVar2 != null && (switchCompat2 = oVar2.googleMapPermissionToggle) != null) {
            switchCompat2.setChecked(((com.disney.wdpro.park.viewmodels.e) getViewModel()).t());
        }
        g40.o oVar3 = this.binding;
        if (oVar3 != null && (switchCompat = oVar3.googleMapPermissionToggle) != null) {
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.park.fragments.m1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    n1.m0(this.a, compoundButton, z);
                }
            });
        }
        FinderConfigurationModel.MapsToggleScreen mapsToggleScreenS = ((com.disney.wdpro.park.viewmodels.e) getViewModel()).s();
        if (mapsToggleScreenS == null || (strC = mapsToggleScreenS.getNavigationTitle()) == null) {
            strC = l0().c(z6.cb_permissions_privacyLegacyPermissionHeader);
        } else {
            if (strC.length() <= 0) {
                strC = null;
            }
            if (strC == null) {
                strC = l0().c(z6.cb_permissions_privacyLegacyPermissionHeader);
            }
        }
        g40.o oVar4 = this.binding;
        if (oVar4 != null && (snowballHeader2 = oVar4.toolbar) != null) {
            snowballHeader2.setHeaderTitle(strC);
        }
        g40.o oVar5 = this.binding;
        if (oVar5 != null && (snowballHeader = oVar5.toolbar) != null && (headerViewTitle = snowballHeader.getHeaderViewTitle()) != null) {
            headerViewTitle.setFocusable(true);
            headerViewTitle.setImportantForAccessibility(1);
        }
        if (mapsToggleScreenS == null || (strC2 = mapsToggleScreenS.getToggleTitle()) == null) {
            strC2 = l0().c(z6.cb_permissions_privacyLegacyPermissionToggleLabel);
        } else {
            if (strC2.length() <= 0) {
                strC2 = null;
            }
            if (strC2 == null) {
                strC2 = l0().c(z6.cb_permissions_privacyLegacyPermissionToggleLabel);
            }
        }
        g40.o oVar6 = this.binding;
        if (oVar6 != null && (textView = oVar6.googleMapPermissionToggleLabel) != null) {
            textView.setText(strC2);
        }
        if (mapsToggleScreenS == null || (strC3 = mapsToggleScreenS.getDescriptionText()) == null) {
            strC3 = l0().c(z6.cb_permissions_privacyLegacyPermissionDescription);
        } else {
            if (strC3.length() <= 0) {
                strC3 = null;
            }
            if (strC3 == null) {
                strC3 = l0().c(z6.cb_permissions_privacyLegacyPermissionDescription);
            }
        }
        g40.o oVar7 = this.binding;
        com.disney.wdpro.support.util.a0.j(oVar7 != null ? oVar7.txtGoogleMapPermissionDescription : null, strC3, new b());
        q0();
    }
}
