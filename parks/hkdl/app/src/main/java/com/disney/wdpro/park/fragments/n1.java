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
import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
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
import w00.o6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u001b\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0018\u0010*\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/disney/wdpro/park/fragments/n1;", "Lcp/b;", "Lc30/e;", "<init>", "()V", "", "A2", "", "name", "y2", "(Ljava/lang/String;)V", "", "isEnable", "B2", "(Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/lifecycle/u1$c;", "factory", "v2", "(Landroidx/lifecycle/u1$c;)Lc30/e;", "getAnalyticsPageName", "()Ljava/lang/String;", "onDestroyView", "Lb30/q;", "parkLibLocalizationUtils", "Lb30/q;", "w2", "()Lb30/q;", "setParkLibLocalizationUtils", "(Lb30/q;)V", "Lu10/o;", "binding", "Lu10/o;", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMapPermissionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MapPermissionFragment.kt\ncom/disney/wdpro/park/fragments/MapPermissionFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n1#2:167\n*E\n"})
public final class n1 extends cp.b<c30.e> {
    private u10.o binding;

    @Inject
    public ep.q parkLibLocalizationUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.fragments.n1$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0011R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0011¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/park/fragments/n1$a;", "", "<init>", "()V", "", "name", "d", "(Ljava/lang/String;)Ljava/lang/String;", "", "isEnable", "e", "(Z)Ljava/lang/String;", "f", "Lcom/disney/wdpro/park/fragments/n1;", "g", "()Lcom/disney/wdpro/park/fragments/n1;", "ANALYTICS_PAGE_STATE_KEY", "Ljava/lang/String;", "ANALYTICS_PAGE_STATE_LINK_CATEGORY", "ANALYTICS_PAGE_STATE_PAGE_DETAILNAME", "ANALYTICS_ACTION_LINK_DISMISS", "ANALYTICS_ACTION_TOGGLE_ENABLE", "ANALYTICS_ACTION_TOGGLE_DISABLE", "ANALYTICS_ACTION_TOGGLE_NAME_SUFFIX", "ANALYTICS_PERMISSION_PREFIX", "ANALYTICS_PERMISSION_ON", "ANALYTICS_PERMISSION_OFF", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String d(String name) {
            return name == null ? "Dismiss" : name;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String e(boolean isEnable) {
            return (isEnable ? "Enable" : "Disable") + " Maps Toggle";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String f(boolean isEnable) {
            String str = "MapsSharingPermission_" + (isEnable ? "ON" : "OFF");
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
            return str;
        }

        @JvmStatic
        public final n1 g() {
            return new n1();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/park/fragments/n1$b", "Lcom/disney/wdpro/support/util/URLSpanNotifier$a;", "", "URL", "", "a", "(Ljava/lang/String;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b implements URLSpanNotifier.a {
        b() {
        }

        public void a(String URL) {
            Intrinsics.checkNotNullParameter(URL, "URL");
            n1.this.y2(URL);
        }
    }

    private final void A2() {
        ((com.disney.wdpro.commons.f) this).analyticsHelper.d("content/permissions/maps/settings", n1.class.getSimpleName(), MapsKt.hashMapOf(new Pair[]{TuplesKt.to(MmdpAnalyticsConstants.KEY_LINK_CATEGORY, "MapPermissions"), TuplesKt.to("page.detailname", "Maps Permission Settings")}));
    }

    private final void B2(boolean isEnable) {
        Pair pair = TuplesKt.to(MmdpAnalyticsConstants.KEY_LINK_CATEGORY, "MapPermissions");
        Pair pair2 = TuplesKt.to("page.detailname", "Maps Permission Settings");
        Companion companion = INSTANCE;
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{pair, pair2, TuplesKt.to("permission.state", companion.f(isEnable))});
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b(companion.e(isEnable), mapHashMapOf);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x2(n1 n1Var, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        ((c30.e) n1Var.q2()).E(z);
        c30.e eVar = (c30.e) n1Var.q2();
        Context contextRequireContext = n1Var.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        eVar.H(contextRequireContext);
        n1Var.B2(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y2(String name) {
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to(MmdpAnalyticsConstants.KEY_LINK_CATEGORY, "MapPermissions"), TuplesKt.to("page.detailname", "Maps Permission Settings")});
        ((com.disney.wdpro.commons.f) this).analyticsHelper.b(INSTANCE.d(name), mapHashMapOf);
    }

    static /* synthetic */ void z2(n1 n1Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        n1Var.y2(str);
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        u10.o oVarC = u10.o.c(inflater, container, false);
        this.binding = oVarC;
        if (oVarC != null) {
            return oVarC.getRoot();
        }
        return null;
    }

    public void onDestroyView() {
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
        z2(this, null, 1, null);
        this.binding = null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    public void onViewCreated(View view, Bundle savedInstanceState) {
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
        u10.o oVar = this.binding;
        if (oVar != null && (switchCompat3 = oVar.googleMapPermissionToggle) != null) {
            switchCompat3.setOnCheckedChangeListener(null);
        }
        u10.o oVar2 = this.binding;
        if (oVar2 != null && (switchCompat2 = oVar2.googleMapPermissionToggle) != null) {
            switchCompat2.setChecked(((c30.e) q2()).G());
        }
        u10.o oVar3 = this.binding;
        if (oVar3 != null && (switchCompat = oVar3.googleMapPermissionToggle) != null) {
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.park.fragments.m1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    n1.x2(this.a, compoundButton, z);
                }
            });
        }
        FinderConfigurationModel.MapsToggleScreen mapsToggleScreenF = ((c30.e) q2()).F();
        if (mapsToggleScreenF == null || (strC = mapsToggleScreenF.getNavigationTitle()) == null) {
            strC = w2().c(o6.cb_permissions_privacyLegacyPermissionHeader);
        } else {
            if (strC.length() <= 0) {
                strC = null;
            }
            if (strC == null) {
                strC = w2().c(o6.cb_permissions_privacyLegacyPermissionHeader);
            }
        }
        u10.o oVar4 = this.binding;
        if (oVar4 != null && (snowballHeader2 = oVar4.toolbar) != null) {
            snowballHeader2.setHeaderTitle(strC);
        }
        u10.o oVar5 = this.binding;
        if (oVar5 != null && (snowballHeader = oVar5.toolbar) != null && (headerViewTitle = snowballHeader.getHeaderViewTitle()) != null) {
            headerViewTitle.setFocusable(true);
            headerViewTitle.setImportantForAccessibility(1);
        }
        if (mapsToggleScreenF == null || (strC2 = mapsToggleScreenF.getToggleTitle()) == null) {
            strC2 = w2().c(o6.cb_permissions_privacyLegacyPermissionToggleLabel);
        } else {
            if (strC2.length() <= 0) {
                strC2 = null;
            }
            if (strC2 == null) {
                strC2 = w2().c(o6.cb_permissions_privacyLegacyPermissionToggleLabel);
            }
        }
        u10.o oVar6 = this.binding;
        if (oVar6 != null && (textView = oVar6.googleMapPermissionToggleLabel) != null) {
            textView.setText(strC2);
        }
        if (mapsToggleScreenF == null || (strC3 = mapsToggleScreenF.getDescriptionText()) == null) {
            strC3 = w2().c(o6.cb_permissions_privacyLegacyPermissionDescription);
        } else {
            if (strC3.length() <= 0) {
                strC3 = null;
            }
            if (strC3 == null) {
                strC3 = w2().c(o6.cb_permissions_privacyLegacyPermissionDescription);
            }
        }
        u10.o oVar7 = this.binding;
        com.disney.wdpro.support.util.a.h(oVar7 != null ? oVar7.txtGoogleMapPermissionDescription : null, strC3, new b());
        A2();
    }

    /* JADX INFO: renamed from: v2, reason: merged with bridge method [inline-methods] */
    public c30.e p2(androidx.lifecycle.u1.c factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return (c30.e) androidx.lifecycle.v1.d(requireActivity(), factory).a(c30.e.class);
    }

    public final ep.q w2() {
        ep.q qVar = this.parkLibLocalizationUtils;
        if (qVar != null) {
            return qVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkLibLocalizationUtils");
        return null;
    }
}
