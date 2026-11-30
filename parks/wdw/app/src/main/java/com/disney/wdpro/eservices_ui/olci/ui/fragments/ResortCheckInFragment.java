package com.disney.wdpro.eservices_ui.olci.ui.fragments;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.f3;
import androidx.lifecycle.u1;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInArguments;
import com.disney.wdpro.eservices_ui.olci.ui.activities.ResortCheckInActivity;
import com.disney.wdpro.eservices_ui.olci.ui.navigation.CheckInNavigationKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000  2\u00020\u0001:\u0002! B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0003R\"\u0010\u0017\u001a\u00020\u00168\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ResortCheckInFragment;", "Lcom/disney/wdpro/commons/f;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Landroid/content/Intent;", "intent", "", "getCheckInSourceProcess", "(Landroid/content/Intent;)Ljava/lang/String;", "getAnalyticsPageName", "()Ljava/lang/String;", "", "finishOlciFlow", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory$resort_olci_release", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory$resort_olci_release", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ResortCheckInFragment$NavigationReviewHandler;", "navigationReviewHandler", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ResortCheckInFragment$NavigationReviewHandler;", "Companion", "NavigationReviewHandler", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResortCheckInFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortCheckInFragment.kt\ncom/disney/wdpro/eservices_ui/olci/ui/fragments/ResortCheckInFragment\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,115:1\n1282#2,6:116\n1282#2,6:122\n1282#2,6:128\n29#3:134\n*S KotlinDebug\n*F\n+ 1 ResortCheckInFragment.kt\ncom/disney/wdpro/eservices_ui/olci/ui/fragments/ResortCheckInFragment\n*L\n62#1:116,6\n70#1:122,6\n71#1:128,6\n64#1:134\n*E\n"})
public final class ResortCheckInFragment extends com.disney.wdpro.commons.f {

    @NotNull
    public static final String LOBBY_CHECK_IN = "LobbyCheckIn";

    @NotNull
    public static final String RESORT_ITEM_ARG = "resort_item_arg";

    @NotNull
    public static final String UNDEFINED = "Undefined";

    @Nullable
    private NavigationReviewHandler navigationReviewHandler;

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ResortCheckInFragment$Companion;", "", "<init>", "()V", "RESORT_ITEM_ARG", "", "LOBBY_CHECK_IN", "UNDEFINED", "newInstance", "Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ResortCheckInFragment;", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final ResortCheckInFragment newInstance(@Nullable ResortItem resortItem) {
            ResortCheckInFragment resortCheckInFragment = new ResortCheckInFragment();
            Bundle bundle = new Bundle();
            if (resortItem != null) {
                bundle.putSerializable("resort_item_arg", resortItem);
                resortCheckInFragment.setArguments(bundle);
            }
            return resortCheckInFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/fragments/ResortCheckInFragment$NavigationReviewHandler;", "", "finishOLCIFlow", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface NavigationReviewHandler {
        void finishOLCIFlow();
    }

    @JvmStatic
    @NotNull
    public static final ResortCheckInFragment newInstance(@Nullable ResortItem resortItem) {
        return INSTANCE.newInstance(resortItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0(final ResortCheckInFragment resortCheckInFragment, final String str, final ComposeView composeView, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1773819177, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.fragments.ResortCheckInFragment.onCreateView.<anonymous>.<anonymous> (ResortCheckInFragment.kt:51)");
            }
            ThemeKt.VistaTheme(v1.v.e(545761472, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.c0
                public final Object invoke(Object obj, Object obj2) {
                    return ResortCheckInFragment.onCreateView$lambda$0$0$0(this.a, str, composeView, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$0(final ResortCheckInFragment resortCheckInFragment, String str, final ComposeView composeView, n1.m mVar, int i) {
        Intent intent;
        Intent intent2;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(545761472, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.fragments.ResortCheckInFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (ResortCheckInFragment.kt:52)");
            }
            androidx.fragment.app.r activity = resortCheckInFragment.getActivity();
            String stringExtra = null;
            String stringExtra2 = (activity == null || (intent2 = activity.getIntent()) == null) ? null : intent2.getStringExtra(ResortCheckInActivity.EXTRA_RESERVATION_NUMBER);
            androidx.fragment.app.r activity2 = resortCheckInFragment.getActivity();
            String checkInSourceProcess = resortCheckInFragment.getCheckInSourceProcess(activity2 != null ? activity2.getIntent() : null);
            androidx.fragment.app.r activity3 = resortCheckInFragment.getActivity();
            if (activity3 != null && (intent = activity3.getIntent()) != null) {
                stringExtra = intent.getStringExtra(ResortCheckInActivity.EXTRA_PAGE_KEY);
            }
            CheckInArguments checkInArguments = new CheckInArguments(stringExtra2, checkInSourceProcess, str, stringExtra);
            boolean zP = mVar.P(composeView);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.z
                    public final Object invoke(Object obj) {
                        return ResortCheckInFragment.onCreateView$lambda$0$0$0$0$0(composeView, (String) obj);
                    }
                };
                mVar.G(objN);
            }
            Function1 function1 = (Function1) objN;
            boolean zP2 = mVar.P(resortCheckInFragment);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.a0
                    public final Object invoke() {
                        return ResortCheckInFragment.onCreateView$lambda$0$0$0$1$0(this.a);
                    }
                };
                mVar.G(objN2);
            }
            Function0 function0 = (Function0) objN2;
            boolean zP3 = mVar.P(resortCheckInFragment);
            Object objN3 = mVar.N();
            if (zP3 || objN3 == n1.m.a.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.b0
                    public final Object invoke() {
                        return ResortCheckInFragment.onCreateView$lambda$0$0$0$2$0(this.a);
                    }
                };
                mVar.G(objN3);
            }
            CheckInNavigationKt.CheckInNavigation(checkInArguments, function1, function0, (Function0) objN3, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$0$0$0(ComposeView composeView, String str) {
        Intrinsics.checkNotNullParameter(str, "url");
        try {
            composeView.getContext().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException unused) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$0$1$0(ResortCheckInFragment resortCheckInFragment) {
        androidx.fragment.app.r activity = resortCheckInFragment.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$0$0$2$0(ResortCheckInFragment resortCheckInFragment) {
        resortCheckInFragment.finishOlciFlow();
        return Unit.INSTANCE;
    }

    public final void finishOlciFlow() {
        NavigationReviewHandler navigationReviewHandler = this.navigationReviewHandler;
        if (navigationReviewHandler != null) {
            navigationReviewHandler.finishOLCIFlow();
        }
    }

    @Nullable
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Nullable
    public final String getCheckInSourceProcess(@Nullable Intent intent) {
        return (intent != null && intent.hasExtra(ResortCheckInActivity.EXTRA_LOBBY_CHECK_IN) && intent.getBooleanExtra(ResortCheckInActivity.EXTRA_LOBBY_CHECK_IN, false)) ? "LobbyCheckIn" : "Undefined";
    }

    @NotNull
    public final u1.c getViewModelFactory$resort_olci_release() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        String country;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_resort_checkin, container, false);
        final ComposeView composeViewFindViewById = viewInflate.findViewById(R.id.compose_view);
        Locale localeC = t4.g.a(requireContext().getResources().getConfiguration()).c(0);
        String lowerCase = null;
        String language = localeC != null ? localeC.getLanguage() : null;
        if (localeC != null && (country = localeC.getCountry()) != null) {
            lowerCase = country.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        final String str = language + "_" + lowerCase;
        Object context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.fragments.ResortCheckInFragment.NavigationReviewHandler");
        this.navigationReviewHandler = (NavigationReviewHandler) context;
        composeViewFindViewById.setViewCompositionStrategy(f3.d.b);
        composeViewFindViewById.setContent(v1.v.c(1773819177, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.fragments.y
            public final Object invoke(Object obj, Object obj2) {
                return ResortCheckInFragment.onCreateView$lambda$0$0(this.a, str, composeViewFindViewById, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }));
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public final void setViewModelFactory$resort_olci_release(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
