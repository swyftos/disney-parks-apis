package com.disney.wdpro.facilityui.maps.provider;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.m0;
import androidx.lifecycle.q1;
import androidx.lifecycle.s0;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.facility.model.FinderConfigurationModel;
import com.disney.wdpro.facilityui.f2;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.util.h0;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.util.URLSpanNotifier;
import com.disney.wdpro.support.util.e0;
import com.disney.wdpro.support.util.r;
import com.disney.wdpro.support.util.z;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.p;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 A2\u00020\u0001:\u0002BCB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\"\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0017H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0017H\u0016¢\u0006\u0004\b&\u0010%J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u001d\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00105\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00107\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010;R\u001c\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006D"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/e;", "Lcom/disney/wdpro/facilityui/maps/provider/l;", "Lyn/p;", "finderConfigurationRepository", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lyn/p;Lcom/disney/wdpro/analytics/k;)V", "", "title", "", "j", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/facilityui/maps/a$a;", "displayMode", "i", "(Lcom/disney/wdpro/facilityui/maps/a$a;)V", "Lcom/disney/wdpro/facility/model/FinderConfigurationModel$MapUnavailableConfig;", "mapUnavailableConfig", "Landroid/content/Context;", "context", "h", "(Lcom/disney/wdpro/facility/model/FinderConfigurationModel$MapUnavailableConfig;Landroid/content/Context;)V", "", "viewToShow", "viewToHide", "Landroid/view/View;", "k", "(II)Landroid/view/View;", "Landroid/os/Bundle;", "savedInstanceState", "view", "Landroidx/lifecycle/e0;", "lifecycleOwner", "onCreate", "(Landroid/os/Bundle;Landroid/view/View;Landroidx/lifecycle/e0;)V", "mapLayoutResourceId", "()I", "detailMapResourceId", "", "showLocateMe", "()Z", ImagesContract.URL, "f", "(Ljava/lang/String;Landroid/content/Context;)V", "Lyn/p;", "Lcom/disney/wdpro/analytics/k;", "Landroid/view/ViewGroup;", "rootView", "Landroid/view/ViewGroup;", "Lcom/airbnb/lottie/LottieAnimationView;", "backgroundImageVw", "Lcom/airbnb/lottie/LottieAnimationView;", "backgroundImagePlaceholderVw", "Landroid/view/View;", "headerImageVw", "headerImagePlaceholderVw", "Landroid/widget/TextView;", "titleTextVw", "Landroid/widget/TextView;", "descriptionTextVw", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/facility/model/FinderConfigurationModel;", "finderConfigurationModel", "Landroidx/lifecycle/m0;", "Companion", "b", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenericMapUnavailableMapProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericMapUnavailableMapProvider.kt\ncom/disney/wdpro/facilityui/maps/provider/GenericMapUnavailableMapProvider\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,243:1\n29#2:244\n*S KotlinDebug\n*F\n+ 1 GenericMapUnavailableMapProvider.kt\ncom/disney/wdpro/facilityui/maps/provider/GenericMapUnavailableMapProvider\n*L\n195#1:244\n*E\n"})
public final class e extends l {

    @NotNull
    private static final String ANALYTICS_MAP_PAGE = "MapPermissions";

    @NotNull
    private static final String ANALYTICS_PAGE_DETAIL_NAME = "Maps Opted Out";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String UNAVAILABLE_MAP_ACTION = "content/permissions/maps/optedout";

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @Nullable
    private View backgroundImagePlaceholderVw;

    @Nullable
    private LottieAnimationView backgroundImageVw;

    @Nullable
    private TextView descriptionTextVw;

    @NotNull
    private final m0<FinderConfigurationModel> finderConfigurationModel;

    @NotNull
    private final p finderConfigurationRepository;

    @Nullable
    private View headerImagePlaceholderVw;

    @Nullable
    private LottieAnimationView headerImageVw;

    @Nullable
    private ViewGroup rootView;

    @Nullable
    private TextView titleTextVw;

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.maps.provider.e$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/e$a;", "", "<init>", "()V", "", "alertMessage", "", "b", "(Ljava/lang/String;)Ljava/util/Map;", "UNAVAILABLE_MAP_ACTION", "Ljava/lang/String;", "ANALYTICS_PAGE_DETAIL_NAME", "ANALYTICS_MAP_PAGE", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, String> b(String alertMessage) {
            return MapsKt.mapOf(new Pair[]{TuplesKt.to(AnalyticsConstants.LINK_CATEGORY, e.ANALYTICS_MAP_PAGE), TuplesKt.to("page.detailname", e.ANALYTICS_PAGE_DETAIL_NAME), TuplesKt.to(AnalyticsConstants.ERROR_DIALOG_ALERT_MESSAGE, alertMessage)});
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.maps.provider.e$b, reason: from toString */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/provider/e$b;", "", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "backgroundImage", "headerImage", "Lcom/disney/wdpro/support/dashboard/Text;", "title", "description", "<init>", "(Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "a", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "c", "Lcom/disney/wdpro/support/dashboard/Text;", "d", "()Lcom/disney/wdpro/support/dashboard/Text;", "b", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class UIModel {

        @Nullable
        private final ImageDefinition backgroundImage;

        @Nullable
        private final Text description;

        @Nullable
        private final ImageDefinition headerImage;

        @Nullable
        private final Text title;

        public UIModel(@Nullable ImageDefinition imageDefinition, @Nullable ImageDefinition imageDefinition2, @Nullable Text text, @Nullable Text text2) {
            this.backgroundImage = imageDefinition;
            this.headerImage = imageDefinition2;
            this.title = text;
            this.description = text2;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final ImageDefinition getBackgroundImage() {
            return this.backgroundImage;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final Text getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final ImageDefinition getHeaderImage() {
            return this.headerImage;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final Text getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UIModel)) {
                return false;
            }
            UIModel uIModel = (UIModel) other;
            return Intrinsics.areEqual(this.backgroundImage, uIModel.backgroundImage) && Intrinsics.areEqual(this.headerImage, uIModel.headerImage) && Intrinsics.areEqual(this.title, uIModel.title) && Intrinsics.areEqual(this.description, uIModel.description);
        }

        public int hashCode() {
            ImageDefinition imageDefinition = this.backgroundImage;
            int iHashCode = (imageDefinition == null ? 0 : imageDefinition.hashCode()) * 31;
            ImageDefinition imageDefinition2 = this.headerImage;
            int iHashCode2 = (iHashCode + (imageDefinition2 == null ? 0 : imageDefinition2.hashCode())) * 31;
            Text text = this.title;
            int iHashCode3 = (iHashCode2 + (text == null ? 0 : text.hashCode())) * 31;
            Text text2 = this.description;
            return iHashCode3 + (text2 != null ? text2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "UIModel(backgroundImage=" + this.backgroundImage + ", headerImage=" + this.headerImage + ", title=" + this.title + ", description=" + this.description + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.disney.wdpro.facilityui.maps.a.EnumC0015a.values().length];
            try {
                iArr[com.disney.wdpro.facilityui.maps.a.EnumC0015a.MINI_MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.disney.wdpro.facilityui.maps.a.EnumC0015a.FULL_MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/facilityui/maps/provider/e$d", "Lcom/disney/wdpro/support/util/URLSpanNotifier$a;", "", ImagesContract.URL, "", "onLinkClicked", "(Ljava/lang/String;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements URLSpanNotifier.a {
        final /* synthetic */ Context $context;

        d(Context context) {
            this.$context = context;
        }

        public void onLinkClicked(String url) {
            Intrinsics.checkNotNullParameter(url, ImagesContract.URL);
            e.this.f(url, this.$context);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.facilityui.maps.provider.e$e, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class C0018e implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        C0018e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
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

    @Inject
    public e(@NotNull p pVar, @NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(pVar, "finderConfigurationRepository");
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.finderConfigurationRepository = pVar;
        this.analyticsHelper = kVar;
        com.disney.wdpro.dash.g gVarA = pVar.a();
        Intrinsics.checkNotNullExpressionValue(gVarA, "getFinderConfiguration(...)");
        this.finderConfigurationModel = q1.g(h0.a(gVarA), new Function1() { // from class: com.disney.wdpro.facilityui.maps.provider.d
            public final Object invoke(Object obj) {
                return e.e((com.disney.wdpro.dash.g) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FinderConfigurationModel e(com.disney.wdpro.dash.g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "it");
        if (gVar.z0()) {
            return (FinderConfigurationModel) CollectionsKt.firstOrNull(gVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit g(com.disney.wdpro.facilityui.maps.a.EnumC0015a enumC0015a, e eVar, ViewGroup viewGroup, FinderConfigurationModel finderConfigurationModel) throws NoWhenBranchMatchedException {
        FinderConfigurationModel.MapUnavailableConfig mapUnavailableSmall;
        if (finderConfigurationModel != null) {
            FinderConfigurationModel.FinderStrings strings = finderConfigurationModel.getStrings();
            int i = c.$EnumSwitchMapping$0[enumC0015a.ordinal()];
            if (i == 1) {
                mapUnavailableSmall = strings.getMapUnavailableSmall();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                mapUnavailableSmall = strings.getMapUnavailableLarge();
            }
            eVar.i(enumC0015a);
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            eVar.h(mapUnavailableSmall, context);
        }
        return Unit.INSTANCE;
    }

    private final void h(FinderConfigurationModel.MapUnavailableConfig mapUnavailableConfig, Context context) {
        TextView textView;
        if (mapUnavailableConfig != null) {
            UIModel uIModel = new UIModel(com.disney.wdpro.support.util.k.n(mapUnavailableConfig.getBackgroundImage(), context, 0, 2, (Object) null), com.disney.wdpro.support.util.k.n(mapUnavailableConfig.getHeaderImage(), context, 0, 2, (Object) null), com.disney.wdpro.support.util.k.s(mapUnavailableConfig.getTitle(), (String) null, 1, (Object) null), com.disney.wdpro.support.util.k.s(mapUnavailableConfig.getDescription(), (String) null, 1, (Object) null));
            ImageDefinition backgroundImage = uIModel.getBackgroundImage();
            if (backgroundImage != null) {
                View view = this.backgroundImagePlaceholderVw;
                if (view != null) {
                    view.setBackgroundColor(e0.b(context, backgroundImage.getPlaceHolderPeptasiaBackgroundColorHex(), f2.grey));
                }
                LottieAnimationView lottieAnimationView = this.backgroundImageVw;
                if (lottieAnimationView != null) {
                    r.j(context, lottieAnimationView, backgroundImage, (Integer) null, (Drawable) null, (com.disney.wdpro.support.util.p) null, false, 120, (Object) null);
                }
            }
            ImageDefinition headerImage = uIModel.getHeaderImage();
            if (headerImage != null) {
                View view2 = this.headerImagePlaceholderVw;
                if (view2 != null) {
                    view2.setBackgroundColor(e0.b(context, headerImage.getPlaceHolderPeptasiaBackgroundColorHex(), f2.grey));
                }
                LottieAnimationView lottieAnimationView2 = this.headerImageVw;
                if (lottieAnimationView2 != null) {
                    r.j(context, lottieAnimationView2, headerImage, (Integer) null, (Drawable) null, (com.disney.wdpro.support.util.p) null, false, 120, (Object) null);
                }
            }
            Text title = uIModel.getTitle();
            if (title != null && (textView = this.titleTextVw) != null) {
                textView.setText(title.getText());
                String accessibilityText = title.getAccessibilityText();
                if (accessibilityText == null) {
                    accessibilityText = title.getText();
                }
                textView.setContentDescription(accessibilityText);
            }
            Text description = uIModel.getDescription();
            if (description != null) {
                z.h(this.descriptionTextVw, description.getText(), new d(context));
                TextView textView2 = this.descriptionTextVw;
                if (textView2 != null) {
                    textView2.setMovementMethod(LinkMovementMethod.getInstance());
                    textView2.setContentDescription(description.getAccessibilityText());
                }
            }
            Text title2 = uIModel.getTitle();
            if (title2 != null) {
                j(title2.getText());
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void i(com.disney.wdpro.facilityui.maps.a.EnumC0015a displayMode) throws NoWhenBranchMatchedException {
        View viewK;
        int i = c.$EnumSwitchMapping$0[displayMode.ordinal()];
        if (i == 1) {
            viewK = k(j2.map_unavailable_small_wrapper, j2.map_unavailable_large_wrapper);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            viewK = k(j2.map_unavailable_large_wrapper, j2.map_unavailable_small_wrapper);
        }
        if (viewK != null) {
            ViewGroup viewGroup = this.rootView;
            if (viewGroup != null) {
                this.backgroundImageVw = viewGroup.findViewById(j2.background_image_vw);
                this.backgroundImagePlaceholderVw = viewGroup.findViewById(j2.background_image_placeholder_vw);
            }
            this.headerImageVw = viewK.findViewById(j2.header_image_vw);
            this.headerImagePlaceholderVw = viewK.findViewById(j2.header_image_placeholder_vw);
            this.titleTextVw = (TextView) viewK.findViewById(j2.title_txt_vw);
            this.descriptionTextVw = (TextView) viewK.findViewById(j2.description_txt_vw);
        }
    }

    private final void j(String title) {
        this.analyticsHelper.d(UNAVAILABLE_MAP_ACTION, e.class.getName(), INSTANCE.b(title));
    }

    private final View k(int viewToShow, int viewToHide) {
        View viewFindViewById;
        View viewFindViewById2;
        ViewGroup viewGroup = this.rootView;
        if (viewGroup != null && (viewFindViewById2 = viewGroup.findViewById(viewToHide)) != null) {
            viewFindViewById2.setVisibility(8);
        }
        ViewGroup viewGroup2 = this.rootView;
        if (viewGroup2 == null || (viewFindViewById = viewGroup2.findViewById(viewToShow)) == null) {
            return null;
        }
        viewFindViewById.setVisibility(0);
        return viewFindViewById;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.b
    public int detailMapResourceId() {
        return l2.fragment_map_unavailable;
    }

    public final void f(@NotNull String url, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(url, ImagesContract.URL);
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public int mapLayoutResourceId() {
        return l2.fragment_map_unavailable;
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.h
    public void onCreate(@Nullable Bundle savedInstanceState, @Nullable View view, @Nullable androidx.lifecycle.e0 lifecycleOwner) {
        final com.disney.wdpro.facilityui.maps.a.EnumC0015a enumC0015aMapDisplayMode;
        if (lifecycleOwner != null) {
            ViewGroup viewGroup = null;
            com.disney.wdpro.facilityui.maps.a aVar = lifecycleOwner instanceof com.disney.wdpro.facilityui.maps.a ? (com.disney.wdpro.facilityui.maps.a) lifecycleOwner : null;
            if (aVar == null || (enumC0015aMapDisplayMode = aVar.mapDisplayMode()) == null) {
                enumC0015aMapDisplayMode = com.disney.wdpro.facilityui.maps.a.EnumC0015a.MINI_MAP;
            }
            final ViewGroup viewGroup2 = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup2 != null) {
                this.finderConfigurationModel.observe(lifecycleOwner, new C0018e(new Function1() { // from class: com.disney.wdpro.facilityui.maps.provider.c
                    public final Object invoke(Object obj) {
                        return e.g(enumC0015aMapDisplayMode, this, viewGroup2, (FinderConfigurationModel) obj);
                    }
                }));
                viewGroup = viewGroup2;
            }
            this.rootView = viewGroup;
        }
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.b
    public boolean showLocateMe() {
        return false;
    }
}
