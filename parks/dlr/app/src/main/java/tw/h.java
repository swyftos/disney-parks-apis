package tw;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.hawkeye.ui.hub.manage.HawkeyeManageScreenFragment;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.HawkeyePageTransformerConfiguration;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.MADefaultAccessibilityManager;
import com.disney.wdpro.ma.support.analytics.MACallingClass;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.banner.defaultimpl.MADefaultBannerFactory;
import com.disney.wdpro.ma.support.images.MADrawable;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000eJ6\u0010\u0018\u001a\u0011\u0012\u0004\u0012\u00020\u0016\u0012\u0002\b\u00030\u0015¢\u0006\u0002\b\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0001¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0001¢\u0006\u0004\b#\u0010$J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0001¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0007¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102¨\u00063"}, d2 = {"Ltw/h;", "", "Lvw/b;", "simpleMediaType", "Landroidx/appcompat/app/d;", "activity", "Landroidx/lifecycle/u;", "lifecycle", "<init>", "(Lvw/b;Landroidx/appcompat/app/d;Landroidx/lifecycle/u;)V", "Lwr/a;", "contentType", "Luw/d;", "i", "(Lwr/a;)Luw/d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/admission/adapter/a;", "admissionAdapter", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/mb/adapter/a;", "magicBandAssetAdapter", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/mep/adapter/a;", "mepAdapter", "Landroidx/recyclerview/widget/r;", "Lvw/a;", "Lkotlin/jvm/JvmSuppressWildcards;", "c", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/admission/adapter/a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/mb/adapter/a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/mep/adapter/a;)Landroidx/recyclerview/widget/r;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "g", "()Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "a", "()Lwr/a;", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "h", "()Lcom/disney/wdpro/ma/support/images/MADrawable;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/a;", "b", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/a;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "f", "(Landroid/content/Context;)Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "d", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "", "e", "()Ljava/lang/String;", "Lvw/b;", "Landroidx/appcompat/app/d;", "Landroidx/lifecycle/u;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h {
    public static final int $stable = 8;

    @NotNull
    private final androidx.appcompat.app.d activity;

    @NotNull
    private final androidx.lifecycle.u lifecycle;

    @NotNull
    private final vw.b simpleMediaType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[vw.b.values().length];
            try {
                iArr[vw.b.MAGIC_BAND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vw.b.ADMISSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[vw.b.MAIN_ENTRANCE_PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"tw/h$b", "Landroidx/viewpager2/widget/ViewPager2$k;", "Landroid/view/View;", "page", "", "position", "", "transformPage", "(Landroid/view/View;F)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements ViewPager2.k {
        b() {
        }

        public void transformPage(View page, float position) {
            Intrinsics.checkNotNullParameter(page, "page");
            page.setTranslationX(page.getTranslationX() - (position * 40.0f));
        }
    }

    public h(@NotNull vw.b bVar, @NotNull androidx.appcompat.app.d dVar, @NotNull androidx.lifecycle.u uVar) {
        Intrinsics.checkNotNullParameter(bVar, "simpleMediaType");
        Intrinsics.checkNotNullParameter(dVar, "activity");
        Intrinsics.checkNotNullParameter(uVar, "lifecycle");
        this.simpleMediaType = bVar;
        this.activity = dVar;
        this.lifecycle = uVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final wr.a a() throws NoWhenBranchMatchedException {
        int i = a.$EnumSwitchMapping$0[this.simpleMediaType.ordinal()];
        if (i == 1) {
            return wr.a.MAGIC_BAND;
        }
        if (i == 2) {
            return wr.a.ADMISSION;
        }
        if (i == 3) {
            return wr.a.MAIN_ENTRANCE_PASS;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final HawkeyePageTransformerConfiguration b() {
        return a.$EnumSwitchMapping$0[this.simpleMediaType.ordinal()] == 1 ? new HawkeyePageTransformerConfiguration(0, 0.76328695f, CollectionsKt.listOf(new b())) : new HawkeyePageTransformerConfiguration(0, 0.0f, null, 7, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final androidx.recyclerview.widget.r<vw.a, ?> c(@NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.admission.adapter.a admissionAdapter, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.mb.adapter.a magicBandAssetAdapter, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.mep.adapter.a mepAdapter) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(admissionAdapter, "admissionAdapter");
        Intrinsics.checkNotNullParameter(magicBandAssetAdapter, "magicBandAssetAdapter");
        Intrinsics.checkNotNullParameter(mepAdapter, "mepAdapter");
        int i = a.$EnumSwitchMapping$0[this.simpleMediaType.ordinal()];
        if (i == 1) {
            return magicBandAssetAdapter;
        }
        if (i == 2) {
            return admissionAdapter;
        }
        if (i == 3) {
            return mepAdapter;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final MABannerFactory d() {
        return new MADefaultBannerFactory(this.activity, this.lifecycle);
    }

    @MACallingClass
    @NotNull
    public final String e() {
        String simpleName = HawkeyeManageScreenFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @NotNull
    public final MAAccessibilityManager f(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        return new MADefaultAccessibilityManager((AccessibilityManager) systemService);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final HawkeyeGuestProduct.b g() throws NoWhenBranchMatchedException {
        int i = a.$EnumSwitchMapping$0[this.simpleMediaType.ordinal()];
        if (i == 1) {
            return HawkeyeGuestProduct.b.MAGIC_BAND;
        }
        if (i == 2) {
            return HawkeyeGuestProduct.b.ADMISSION_CARD;
        }
        if (i == 3) {
            return HawkeyeGuestProduct.b.MAIN_ENTRANCE_PASS;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final MADrawable h() throws NoWhenBranchMatchedException {
        int i = a.$EnumSwitchMapping$0[this.simpleMediaType.ordinal()];
        if (i == 1) {
            return new MADrawable.MADrawableRes(gu.j.no_magic_band);
        }
        if (i == 2 || i == 3) {
            return new MADrawable.MADrawableRes(gu.j.no_admission_card);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final uw.d i(@NotNull wr.a contentType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        return new uw.d(this.activity, contentType);
    }
}
