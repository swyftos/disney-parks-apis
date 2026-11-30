package tu;

import androidx.compose.runtime.Composer;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hz.u, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001d\u0010\u0012R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b!\u0010 R\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\"\u0010\u0012R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b#\u0010\u0012R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u001b\u001a\u0004\b$\u0010\u0012R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lhz/u;", "", "", "navigationIcon", "", "title", "subtitle", "Lkotlin/Function0;", "", "onSubtitleClicked", "onNavigationIconClicked", "navigationIconContentDescription", "titleContentDescription", "subtitleContentDescription", "rightIcon", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "c", "Ljava/lang/String;", "j", "h", "Lkotlin/jvm/functions/Function0;", "f", "()Lkotlin/jvm/functions/Function0;", "e", "d", "k", "i", "Lkotlin/jvm/functions/Function2;", "g", "()Lkotlin/jvm/functions/Function2;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderListAppBarModel {
    private final int navigationIcon;
    private final String navigationIconContentDescription;
    private final Function0<Unit> onNavigationIconClicked;
    private final Function0<Unit> onSubtitleClicked;
    private final Function2<Composer, Integer, Unit> rightIcon;
    private final String subtitle;
    private final String subtitleContentDescription;
    private final String title;
    private final String titleContentDescription;

    public MobileOrderListAppBarModel(int i, String str, String str2, Function0<Unit> function0, Function0<Unit> function1, String str3, String str4, String str5, Function2<? super Composer, ? super Integer, Unit> function2) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getNavigationIcon() {
        return this.navigationIcon;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getNavigationIconContentDescription() {
        return this.navigationIconContentDescription;
    }

    public final Function0<Unit> e() {
        return this.onNavigationIconClicked;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderListAppBarModel)) {
            return false;
        }
        MobileOrderListAppBarModel mobileOrderListAppBarModel = (MobileOrderListAppBarModel) other;
        return this.navigationIcon == mobileOrderListAppBarModel.navigationIcon && Intrinsics.areEqual(this.title, mobileOrderListAppBarModel.title) && Intrinsics.areEqual(this.subtitle, mobileOrderListAppBarModel.subtitle) && Intrinsics.areEqual(this.onSubtitleClicked, mobileOrderListAppBarModel.onSubtitleClicked) && Intrinsics.areEqual(this.onNavigationIconClicked, mobileOrderListAppBarModel.onNavigationIconClicked) && Intrinsics.areEqual(this.navigationIconContentDescription, mobileOrderListAppBarModel.navigationIconContentDescription) && Intrinsics.areEqual(this.titleContentDescription, mobileOrderListAppBarModel.titleContentDescription) && Intrinsics.areEqual(this.subtitleContentDescription, mobileOrderListAppBarModel.subtitleContentDescription) && Intrinsics.areEqual(this.rightIcon, mobileOrderListAppBarModel.rightIcon);
    }

    public final Function0<Unit> f() {
        return this.onSubtitleClicked;
    }

    public final Function2<Composer, Integer, Unit> g() {
        return this.rightIcon;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.navigationIcon) * 31) + this.title.hashCode()) * 31;
        String str = this.subtitle;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.onSubtitleClicked.hashCode()) * 31) + this.onNavigationIconClicked.hashCode()) * 31) + this.navigationIconContentDescription.hashCode()) * 31) + this.titleContentDescription.hashCode()) * 31) + this.subtitleContentDescription.hashCode()) * 31) + this.rightIcon.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getSubtitleContentDescription() {
        return this.subtitleContentDescription;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getTitleContentDescription() {
        return this.titleContentDescription;
    }

    public String toString() {
        return "MobileOrderListAppBarModel(navigationIcon=" + this.navigationIcon + ", title=" + this.title + ", subtitle=" + this.subtitle + ", onSubtitleClicked=" + this.onSubtitleClicked + ", onNavigationIconClicked=" + this.onNavigationIconClicked + ", navigationIconContentDescription=" + this.navigationIconContentDescription + ", titleContentDescription=" + this.titleContentDescription + ", subtitleContentDescription=" + this.subtitleContentDescription + ", rightIcon=" + this.rightIcon + ")";
    }

    public /* synthetic */ MobileOrderListAppBarModel(int i, String str, String str2, Function0 function0, Function0 function1, String str3, String str4, String str5, Function2 function2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 58174 : i, str, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? new Function0() { // from class: hz.t
            public final Object invoke() {
                return MobileOrderListAppBarModel.b();
            }
        } : function0, function1, (i2 & 32) != 0 ? "" : str3, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? l.INSTANCE.d() : function2);
    }
}
