package com.adobe.marketing.mobile.assurance.internal.ui.floatingbutton;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableKt;
import com.adobe.marketing.mobile.MobileCore;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.R;
import com.adobe.marketing.mobile.assurance.internal.ui.AssuranceActivity;
import com.adobe.marketing.mobile.services.AppContextService;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.services.ui.FloatingButton;
import com.adobe.marketing.mobile.services.ui.Presentable;
import com.adobe.marketing.mobile.services.ui.PresentationError;
import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonEventListener;
import com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonSettings;
import com.adobe.marketing.mobile.util.DefaultPresentationUtilityProvider;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AssuranceFloatingButton.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\"B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\r\u0010\u0015\u001a\u00020\u0016H\u0000¢\u0006\u0002\b\u0017J\r\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001aJ\r\u0010\u001b\u001a\u00020\u0016H\u0000¢\u0006\u0002\b\u001cJ\r\u0010\u001d\u001a\u00020\u0016H\u0000¢\u0006\u0002\b\u001eJ\u0015\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0019H\u0000¢\u0006\u0002\b!R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/floatingbutton/AssuranceFloatingButton;", "", "appContextService", "Lcom/adobe/marketing/mobile/services/AppContextService;", "(Lcom/adobe/marketing/mobile/services/AppContextService;)V", "backupGraphic", "Landroid/graphics/Bitmap;", "floatingButtonEventListener", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonEventListener;", "floatingButtonPresentable", "Lcom/adobe/marketing/mobile/services/ui/Presentable;", "Lcom/adobe/marketing/mobile/services/ui/FloatingButton;", "floatingButtonPresentation", "floatingButtonSettings", "Lcom/adobe/marketing/mobile/services/ui/floatingbutton/FloatingButtonSettings;", "initialGraphic", "getGraphic", "context", "Landroid/content/Context;", "resource", "", "hide", "", "hide$assurance_phoneRelease", "isActive", "", "isActive$assurance_phoneRelease", "remove", "remove$assurance_phoneRelease", "show", "show$assurance_phoneRelease", "updateGraphic", "connected", "updateGraphic$assurance_phoneRelease", "Companion", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class AssuranceFloatingButton {
    private static final Companion Companion = new Companion(null);
    private static final float GRAPHIC_CORNER_RADIUS = 10.0f;
    private static final int GRAPHIC_HEIGHT_DP = 80;
    private static final int GRAPHIC_WIDTH_DP = 80;
    private static final String LOG_TAG = "AssuranceFloatingButton";
    private final Bitmap backupGraphic;
    private final FloatingButtonEventListener floatingButtonEventListener;
    private final Presentable<FloatingButton> floatingButtonPresentable;
    private final FloatingButton floatingButtonPresentation;
    private final FloatingButtonSettings floatingButtonSettings;
    private final Bitmap initialGraphic;

    public AssuranceFloatingButton(AppContextService appContextService) {
        Intrinsics.checkNotNullParameter(appContextService, "appContextService");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(1, 1, Bitmap.Config.ARGB_8888)");
        this.backupGraphic = bitmapCreateBitmap;
        Bitmap graphic = getGraphic(appContextService.getApplicationContext(), R.drawable.ic_assurance_active);
        this.initialGraphic = graphic;
        FloatingButtonSettings floatingButtonSettingsBuild = new FloatingButtonSettings.Builder().height(80).width(80).cornerRadius(GRAPHIC_CORNER_RADIUS).initialGraphic(graphic).build();
        this.floatingButtonSettings = floatingButtonSettingsBuild;
        FloatingButtonEventListener floatingButtonEventListener = new FloatingButtonEventListener() { // from class: com.adobe.marketing.mobile.assurance.internal.ui.floatingbutton.AssuranceFloatingButton$floatingButtonEventListener$1
            @Override // com.adobe.marketing.mobile.services.ui.PresentationEventListener
            public void onDismiss(Presentable<FloatingButton> presentable) {
                Intrinsics.checkNotNullParameter(presentable, "presentable");
            }

            @Override // com.adobe.marketing.mobile.services.ui.PresentationEventListener
            public void onError(Presentable<FloatingButton> presentable, PresentationError error) {
                Intrinsics.checkNotNullParameter(presentable, "presentable");
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // com.adobe.marketing.mobile.services.ui.PresentationEventListener
            public void onHide(Presentable<FloatingButton> presentable) {
                Intrinsics.checkNotNullParameter(presentable, "presentable");
            }

            @Override // com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonEventListener
            public void onPanDetected(Presentable<FloatingButton> presentable) {
                Intrinsics.checkNotNullParameter(presentable, "presentable");
            }

            @Override // com.adobe.marketing.mobile.services.ui.PresentationEventListener
            public void onShow(Presentable<FloatingButton> presentable) {
                Intrinsics.checkNotNullParameter(presentable, "presentable");
            }

            @Override // com.adobe.marketing.mobile.services.ui.floatingbutton.FloatingButtonEventListener
            public void onTapDetected(Presentable<FloatingButton> presentable) {
                Unit unit;
                Intrinsics.checkNotNullParameter(presentable, "presentable");
                Application application = MobileCore.getApplication();
                Intent intent = new Intent(application, (Class<?>) AssuranceActivity.class);
                intent.addFlags(ArrayPool.STANDARD_BUFFER_SIZE_BYTES);
                intent.addFlags(131072);
                intent.addFlags(268435456);
                if (application != null) {
                    application.startActivity(intent);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    Log.debug("Assurance", "AssuranceFloatingButton", "Failed to launch Assurance activity on floating button tap. Host application is null", new Object[0]);
                }
            }
        };
        this.floatingButtonEventListener = floatingButtonEventListener;
        FloatingButton floatingButton = new FloatingButton(floatingButtonSettingsBuild, floatingButtonEventListener);
        this.floatingButtonPresentation = floatingButton;
        this.floatingButtonPresentable = ServiceProvider.getInstance().getUIService().create(floatingButton, new DefaultPresentationUtilityProvider());
    }

    /* JADX INFO: compiled from: AssuranceFloatingButton.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/ui/floatingbutton/AssuranceFloatingButton$Companion;", "", "()V", "GRAPHIC_CORNER_RADIUS", "", "GRAPHIC_HEIGHT_DP", "", "GRAPHIC_WIDTH_DP", "LOG_TAG", "", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final void show$assurance_phoneRelease() {
        this.floatingButtonPresentable.show();
    }

    public final void hide$assurance_phoneRelease() {
        this.floatingButtonPresentable.hide();
    }

    public final void remove$assurance_phoneRelease() {
        this.floatingButtonPresentable.dismiss();
    }

    public final boolean isActive$assurance_phoneRelease() {
        return this.floatingButtonPresentable.getState() != Presentable.State.DETACHED;
    }

    public final void updateGraphic$assurance_phoneRelease(boolean connected) {
        Unit unit;
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext != null) {
            ((FloatingButton) this.floatingButtonPresentable.getFloatingButton()).getEventHandler().updateGraphic(getGraphic(applicationContext, connected ? R.drawable.ic_assurance_active : R.drawable.ic_assurance_inactive));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            Log.debug("Assurance", LOG_TAG, "Failed to update Assurance floating button graphic. Application context is null", new Object[0]);
        }
    }

    private final Bitmap getGraphic(Context context, int resource) {
        if (context == null) {
            Log.debug("Assurance", LOG_TAG, "Failed to get Assurance floating button graphic. Application context is null", new Object[0]);
            return this.backupGraphic;
        }
        Drawable drawable = AppCompatResources.getDrawable(context, resource);
        if (drawable == null) {
            Log.debug("Assurance", LOG_TAG, "Failed to get Assurance floating button graphic. Drawable is null", new Object[0]);
            return this.backupGraphic;
        }
        return DrawableKt.toBitmap$default(drawable, 0, 0, (Bitmap.Config) null, 7, (Object) null);
    }
}
