package com.disney.wdpro.android.mdx.morescreen.landing;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import bn.b;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commons.deeplink.q0;
import com.disney.wdpro.commons.deeplink.r;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.resort.ui.activities.ResortReservationDetailsActivity;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.h;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vk.g;
import vk.i;
import vl.e;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 72\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010(\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/disney/wdpro/android/mdx/morescreen/landing/a;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lvl/e;", "viewModel", "Lvl/e;", "k0", "()Lvl/e;", "o0", "(Lvl/e;)V", "Lbn/b;", "navigator", "Lbn/b;", "getNavigator", "()Lbn/b;", "setNavigator", "(Lbn/b;)V", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "landingLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "", "spinnerStartedAtElapsed", "J", "Ljava/lang/Runnable;", "pendingAfterMinVisible", "Ljava/lang/Runnable;", "Companion", "a", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortReservationLandingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortReservationLandingFragment.kt\ncom/disney/wdpro/android/mdx/morescreen/landing/ResortReservationLandingFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1#2:184\n*E\n"})
public final class a extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String MANUAL_ENTRY = "manual_entry";
    private static final long MIN_SPINNER_VISIBLE_MS = 350;

    @Nullable
    private VistaRadialLoader landingLoader;

    @Nullable
    private b navigator;

    @Nullable
    private Runnable pendingAfterMinVisible;
    private long spinnerStartedAtElapsed;
    public e viewModel;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: com.disney.wdpro.android.mdx.morescreen.landing.a$a, reason: collision with other inner class name and from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/android/mdx/morescreen/landing/a$a;", "", "<init>", "()V", "Lcom/disney/wdpro/android/mdx/morescreen/landing/a;", "a", "()Lcom/disney/wdpro/android/mdx/morescreen/landing/a;", "", "MANUAL_ENTRY", "Ljava/lang/String;", "", "MIN_SPINNER_VISIBLE_MS", "J", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final a a() {
            return new a();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(final a aVar, View view, final ResortItem resortItem) {
        Runnable runnable = aVar.pendingAfterMinVisible;
        if (runnable != null) {
            view.removeCallbacks(runnable);
        }
        long jCoerceAtLeast = RangesKt.coerceAtLeast(MIN_SPINNER_VISIBLE_MS - (SystemClock.elapsedRealtime() - aVar.spinnerStartedAtElapsed), 0L);
        Runnable runnable2 = new Runnable() { // from class: vl.b
            @Override // java.lang.Runnable
            public final void run() {
                com.disney.wdpro.android.mdx.morescreen.landing.a.m0(this.a, resortItem);
            }
        };
        aVar.pendingAfterMinVisible = runnable2;
        if (jCoerceAtLeast > 0) {
            view.postDelayed(runnable2, jCoerceAtLeast);
        } else {
            runnable2.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(a aVar, ResortItem resortItem) {
        IntentNavigationEntry intentNavigationEntryM;
        if (aVar.isAdded()) {
            VistaRadialLoader vistaRadialLoader = aVar.landingLoader;
            if (vistaRadialLoader != null) {
                vistaRadialLoader.stop();
            }
            if (resortItem != null) {
                ResortReservationDetailsActivity.Companion companion = ResortReservationDetailsActivity.Companion;
                Context contextRequireContext = aVar.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                Intent intentCreateIntentForReservation = companion.createIntentForReservation(contextRequireContext, resortItem.getReservationNumber(), (NavigationEntry) null, (Boolean) null, Boolean.TRUE);
                intentCreateIntentForReservation.addFlags(65536);
                intentNavigationEntryM = new IntentNavigationEntry.b(intentCreateIntentForReservation).m();
            } else {
                Context contextRequireContext2 = aVar.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                String string = new Uri.Builder().appendEncodedPath(r.LINK_TO_ACCOUNT.getLink()).appendQueryParameter("tab", MANUAL_ENTRY).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                intentNavigationEntryM = new IntentNavigationEntry.b(q0.c(q0.a(contextRequireContext2, string))).withAnimations(new com.disney.wdpro.support.anim.f()).m();
            }
            b bVar = aVar.navigator;
            if (bVar != null) {
                bVar.navigate((String) null, intentNavigationEntryM);
            }
            aVar.requireActivity().overridePendingTransition(0, 0);
            aVar.requireActivity().finish();
            aVar.pendingAfterMinVisible = null;
        }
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
    public final e k0() {
        e eVar = this.viewModel;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void o0(@NotNull e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.viewModel = eVar;
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        b activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.commons.navigation.NavigationExecutor");
        this.navigator = activity;
        o0((e) v1.f(requireActivity(), getViewModelFactory()).a(e.class));
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(i.fragment_resort_reservation_landing, container, false);
    }

    public void onDestroyView() {
        View view;
        Runnable runnable = this.pendingAfterMinVisible;
        if (runnable != null && (view = getView()) != null) {
            view.removeCallbacks(runnable);
        }
        this.pendingAfterMinVisible = null;
        VistaRadialLoader vistaRadialLoader = this.landingLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        this.landingLoader = null;
        super.onDestroyView();
    }

    public void onViewCreated(@NotNull final View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        VistaRadialLoader vistaRadialLoaderFindViewById = view.findViewById(g.resort_reservation_landing_loader);
        vistaRadialLoaderFindViewById.i(new com.disney.wdpro.support.radial_spinner.g((String) null, new com.disney.wdpro.support.radial_spinner.i(GlueTextUtilKt.asEServicesGlueText(requireContext().getString(R.string.retrieving_reservation)), (String) null, (Integer) null, 6, (DefaultConstructorMarker) null), h.LARGE, com.disney.wdpro.support.radial_spinner.f.STACKED, d.LOTTIE, (Function0) null, (Function0) null, 97, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("ResortReservationLandingScreen", a.class.getName(), t.c.ESERVICES, t.b.FULL, MapsKt.emptyMap()));
        this.spinnerStartedAtElapsed = SystemClock.elapsedRealtime();
        vistaRadialLoaderFindViewById.u();
        this.landingLoader = vistaRadialLoaderFindViewById;
        k0().s().observe(getViewLifecycleOwner(), new s0() { // from class: vl.a
            public final void onChanged(Object obj) {
                com.disney.wdpro.android.mdx.morescreen.landing.a.l0(this.a, view, (ResortItem) obj);
            }
        });
    }
}
