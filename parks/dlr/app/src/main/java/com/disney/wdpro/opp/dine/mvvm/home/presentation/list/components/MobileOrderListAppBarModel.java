package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0018\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0014J\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0014J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0080\u0001\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u00042\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u0014J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u0012J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b*\u0010\u0014R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010\u0017R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b-\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b.\u0010\u0014R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010(\u001a\u0004\b/\u0010\u0014R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010(\u001a\u0004\b0\u0010\u0014R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u00101\u001a\u0004\b2\u0010\u001d¨\u00063"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListAppBarModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "navigationIcon", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "title", "subtitle", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onSubtitleClicked", "onNavigationIconClicked", "navigationIconContentDescription", "titleContentDescription", "subtitleContentDescription", "rightIcon", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lkotlin/jvm/functions/Function0;", "component5", "component6", "component7", "component8", "component9", "()Lkotlin/jvm/functions/Function2;", "copy", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListAppBarModel;", "toString", "hashCode", "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "I", "getNavigationIcon", "Ljava/lang/String;", "getTitle", "getSubtitle", "Lkotlin/jvm/functions/Function0;", "getOnSubtitleClicked", "getOnNavigationIconClicked", "getNavigationIconContentDescription", "getTitleContentDescription", "getSubtitleContentDescription", "Lkotlin/jvm/functions/Function2;", "getRightIcon", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderListAppBarModel {
    public static final int $stable = 0;
    private final int navigationIcon;

    @NotNull
    private final String navigationIconContentDescription;

    @NotNull
    private final Function0<Unit> onNavigationIconClicked;

    @NotNull
    private final Function0<Unit> onSubtitleClicked;

    @NotNull
    private final Function2<n1.m, Integer, Unit> rightIcon;

    @Nullable
    private final String subtitle;

    @NotNull
    private final String subtitleContentDescription;

    @NotNull
    private final String title;

    @NotNull
    private final String titleContentDescription;

    public MobileOrderListAppBarModel(int i, @NotNull String str, @Nullable String str2, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull Function2<? super n1.m, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(function0, "onSubtitleClicked");
        Intrinsics.checkNotNullParameter(function1, "onNavigationIconClicked");
        Intrinsics.checkNotNullParameter(str3, "navigationIconContentDescription");
        Intrinsics.checkNotNullParameter(str4, "titleContentDescription");
        Intrinsics.checkNotNullParameter(str5, "subtitleContentDescription");
        Intrinsics.checkNotNullParameter(function2, "rightIcon");
        this.navigationIcon = i;
        this.title = str;
        this.subtitle = str2;
        this.onSubtitleClicked = function0;
        this.onNavigationIconClicked = function1;
        this.navigationIconContentDescription = str3;
        this.titleContentDescription = str4;
        this.subtitleContentDescription = str5;
        this.rightIcon = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MobileOrderListAppBarModel copy$default(MobileOrderListAppBarModel mobileOrderListAppBarModel, int i, String str, String str2, Function0 function0, Function0 function1, String str3, String str4, String str5, Function2 function2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = mobileOrderListAppBarModel.navigationIcon;
        }
        if ((i2 & 2) != 0) {
            str = mobileOrderListAppBarModel.title;
        }
        if ((i2 & 4) != 0) {
            str2 = mobileOrderListAppBarModel.subtitle;
        }
        if ((i2 & 8) != 0) {
            function0 = mobileOrderListAppBarModel.onSubtitleClicked;
        }
        if ((i2 & 16) != 0) {
            function1 = mobileOrderListAppBarModel.onNavigationIconClicked;
        }
        if ((i2 & 32) != 0) {
            str3 = mobileOrderListAppBarModel.navigationIconContentDescription;
        }
        if ((i2 & 64) != 0) {
            str4 = mobileOrderListAppBarModel.titleContentDescription;
        }
        if ((i2 & 128) != 0) {
            str5 = mobileOrderListAppBarModel.subtitleContentDescription;
        }
        if ((i2 & 256) != 0) {
            function2 = mobileOrderListAppBarModel.rightIcon;
        }
        String str6 = str5;
        Function2 function3 = function2;
        String str7 = str3;
        String str8 = str4;
        Function0 function4 = function1;
        String str9 = str2;
        return mobileOrderListAppBarModel.copy(i, str, str9, function0, function4, str7, str8, str6, function3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getNavigationIcon() {
        return this.navigationIcon;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final Function0<Unit> component4() {
        return this.onSubtitleClicked;
    }

    @NotNull
    public final Function0<Unit> component5() {
        return this.onNavigationIconClicked;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNavigationIconContentDescription() {
        return this.navigationIconContentDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSubtitleContentDescription() {
        return this.subtitleContentDescription;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> component9() {
        return this.rightIcon;
    }

    @NotNull
    public final MobileOrderListAppBarModel copy(int navigationIcon, @NotNull String title, @Nullable String subtitle, @NotNull Function0<Unit> onSubtitleClicked, @NotNull Function0<Unit> onNavigationIconClicked, @NotNull String navigationIconContentDescription, @NotNull String titleContentDescription, @NotNull String subtitleContentDescription, @NotNull Function2<? super n1.m, ? super Integer, Unit> rightIcon) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onSubtitleClicked, "onSubtitleClicked");
        Intrinsics.checkNotNullParameter(onNavigationIconClicked, "onNavigationIconClicked");
        Intrinsics.checkNotNullParameter(navigationIconContentDescription, "navigationIconContentDescription");
        Intrinsics.checkNotNullParameter(titleContentDescription, "titleContentDescription");
        Intrinsics.checkNotNullParameter(subtitleContentDescription, "subtitleContentDescription");
        Intrinsics.checkNotNullParameter(rightIcon, "rightIcon");
        return new MobileOrderListAppBarModel(navigationIcon, title, subtitle, onSubtitleClicked, onNavigationIconClicked, navigationIconContentDescription, titleContentDescription, subtitleContentDescription, rightIcon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderListAppBarModel)) {
            return false;
        }
        MobileOrderListAppBarModel mobileOrderListAppBarModel = (MobileOrderListAppBarModel) other;
        return this.navigationIcon == mobileOrderListAppBarModel.navigationIcon && Intrinsics.areEqual(this.title, mobileOrderListAppBarModel.title) && Intrinsics.areEqual(this.subtitle, mobileOrderListAppBarModel.subtitle) && Intrinsics.areEqual(this.onSubtitleClicked, mobileOrderListAppBarModel.onSubtitleClicked) && Intrinsics.areEqual(this.onNavigationIconClicked, mobileOrderListAppBarModel.onNavigationIconClicked) && Intrinsics.areEqual(this.navigationIconContentDescription, mobileOrderListAppBarModel.navigationIconContentDescription) && Intrinsics.areEqual(this.titleContentDescription, mobileOrderListAppBarModel.titleContentDescription) && Intrinsics.areEqual(this.subtitleContentDescription, mobileOrderListAppBarModel.subtitleContentDescription) && Intrinsics.areEqual(this.rightIcon, mobileOrderListAppBarModel.rightIcon);
    }

    public final int getNavigationIcon() {
        return this.navigationIcon;
    }

    @NotNull
    public final String getNavigationIconContentDescription() {
        return this.navigationIconContentDescription;
    }

    @NotNull
    public final Function0<Unit> getOnNavigationIconClicked() {
        return this.onNavigationIconClicked;
    }

    @NotNull
    public final Function0<Unit> getOnSubtitleClicked() {
        return this.onSubtitleClicked;
    }

    @NotNull
    public final Function2<n1.m, Integer, Unit> getRightIcon() {
        return this.rightIcon;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getSubtitleContentDescription() {
        return this.subtitleContentDescription;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.navigationIcon) * 31) + this.title.hashCode()) * 31;
        String str = this.subtitle;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.onSubtitleClicked.hashCode()) * 31) + this.onNavigationIconClicked.hashCode()) * 31) + this.navigationIconContentDescription.hashCode()) * 31) + this.titleContentDescription.hashCode()) * 31) + this.subtitleContentDescription.hashCode()) * 31) + this.rightIcon.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderListAppBarModel(navigationIcon=" + this.navigationIcon + ", title=" + this.title + ", subtitle=" + this.subtitle + ", onSubtitleClicked=" + this.onSubtitleClicked + ", onNavigationIconClicked=" + this.onNavigationIconClicked + ", navigationIconContentDescription=" + this.navigationIconContentDescription + ", titleContentDescription=" + this.titleContentDescription + ", subtitleContentDescription=" + this.subtitleContentDescription + ", rightIcon=" + this.rightIcon + ")";
    }

    public /* synthetic */ MobileOrderListAppBarModel(int i, String str, String str2, Function0 function0, Function0 function1, String str3, String str4, String str5, Function2 function2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 58174 : i, str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.g0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function0, function1, (i2 & 32) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str3, (i2 & 64) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str4, (i2 & 128) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str5, (i2 & 256) != 0 ? ComposableSingletons$MobileOrderListAppBarKt.INSTANCE.m174getLambda$518309665$opp_dine_ui_release() : function2);
    }
}
