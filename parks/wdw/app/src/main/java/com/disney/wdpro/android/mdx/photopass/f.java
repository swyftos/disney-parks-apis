package com.disney.wdpro.android.mdx.photopass;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.android.mdx.application.MdxApplication;
import com.disney.wdpro.android.mdx.application.di.c5;
import com.disney.wdpro.base_sales_ui_lib.SalesLauncher;
import com.disney.wdpro.commons.deeplink.q0;
import com.disney.wdpro.commons.deeplink.r;
import com.disney.wdpro.photopass_plus.PhotoPassPlusLauncher;
import com.disney.wdpro.photopass_plus.models.CapturedMediaInfo;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryActivity;
import com.disney.wdpro.photopasslib.ui.PhotoPassEntries;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.GuestGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;

/* JADX INFO: loaded from: classes33.dex */
public class f {

    public static class a {
        private CapturedMediaInfo capturedMediaInfo;
        private IntentNavigationEntry confirmationExitNavigationEntry;
        private Context context;
        private IntentNavigationEntry homeNavigationEntry;
        private IntentNavigationEntry linkPassesEntry;
        private c5 mdxConfig;
        private boolean multiDayAlreadyPurchase;
        private IntentNavigationEntry pullDownNavigationEntry;

        public a(Context context, c5 c5Var) {
            this.context = context;
            this.mdxConfig = c5Var;
        }

        public Intent a() {
            PhotoPassPlusLauncher photoPassPlusLauncher = new PhotoPassPlusLauncher(this.context);
            SalesLauncher.setScreenshotEnabled(am.b.TICKET_SALES_ENABLE_SCREENSHOT.isActive(this.context));
            CapturedMediaInfo capturedMediaInfo = this.capturedMediaInfo;
            if (capturedMediaInfo != null) {
                photoPassPlusLauncher.forSpecificMedia(capturedMediaInfo);
            }
            if (this.multiDayAlreadyPurchase) {
                photoPassPlusLauncher.withMultiDayAlreadyPurchased();
            }
            MdxApplication applicationContext = this.context.getApplicationContext();
            if (this.mdxConfig.n0()) {
                photoPassPlusLauncher.forABTestingExperience(applicationContext.X());
            }
            photoPassPlusLauncher.withPullDownButtonNavigation(this.pullDownNavigationEntry).withLinkTicketNavigation(this.linkPassesEntry).withConfirmationExitNavigation(this.confirmationExitNavigationEntry).withHomeNavigation(this.homeNavigationEntry).withGuestGroup(GuestGroup.WDW).withProductCategoryType(ProductCategoryType.MEMORY_MAKER).withSellableOnDate(this.mdxConfig.B()).withNewRelicAnalyticsTracker(this.mdxConfig.v());
            return photoPassPlusLauncher.getIntent();
        }

        public a b(CapturedMediaInfo capturedMediaInfo) {
            this.capturedMediaInfo = capturedMediaInfo;
            return this;
        }

        public a c(IntentNavigationEntry intentNavigationEntry) {
            this.confirmationExitNavigationEntry = intentNavigationEntry;
            return this;
        }

        public a d(IntentNavigationEntry intentNavigationEntry) {
            this.homeNavigationEntry = intentNavigationEntry;
            return this;
        }

        public a e(boolean z) {
            this.multiDayAlreadyPurchase = z;
            return this;
        }

        public a f(IntentNavigationEntry intentNavigationEntry) {
            this.pullDownNavigationEntry = intentNavigationEntry;
            return this;
        }

        public a g(IntentNavigationEntry intentNavigationEntry) {
            this.linkPassesEntry = intentNavigationEntry;
            return this;
        }
    }

    public static IntentNavigationEntry a(Context context) {
        return new IntentNavigationEntry.b(g(context)).m();
    }

    public static IntentNavigationEntry b(Context context) {
        return new IntentNavigationEntry.b(g(context)).m();
    }

    public static IntentNavigationEntry c(Context context) {
        return new IntentNavigationEntry.b(GalleryActivity.createIntent(context)).m();
    }

    public static IntentNavigationEntry d(Context context) {
        return new IntentNavigationEntry.b(q0.c(q0.a(context, r.LINK_TO_ACCOUNT.getLink()))).sticky().w(com.disney.wdpro.aligator.d.STACK).withAnimations(new SlidingUpAnimation()).m();
    }

    public static Intent e(Context context, c5 c5Var) {
        return f(context, c5Var, null, false);
    }

    public static Intent f(Context context, c5 c5Var, CapturedMediaInfo capturedMediaInfo, boolean z) {
        return new a(context, c5Var).b(capturedMediaInfo).e(z).f(c(context)).c(a(context)).d(b(context)).g(d(context)).a();
    }

    private static Intent g(Context context) {
        return GalleryActivity.createIntent(context, PhotoPassEntries.PURCHASE_FLOW);
    }
}
