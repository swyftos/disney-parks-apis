package com.disney.wdpro.smed_ui.ui.activities;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.smed_ui.R;
import com.disney.wdpro.smed_ui.databinding.ActivityWallPaperRedemptionBinding;
import com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsValue;
import com.disney.wdpro.smed_ui.utils.HarmonyConstantsKt;
import com.disney.wdpro.smed_ui.utils.Utils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.HarmonyResource;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.font.DisneyFonts;
import com.disney.wdpro.support.permission.AndPermission;
import com.disney.wdpro.support.permission.Permission;
import com.disney.wdpro.support.permission.PermissionUtils;
import com.disney.wdpro.support.permission.action.Action;
import com.disney.wdpro.support.permission.checker.DoubleChecker;
import com.disney.wdpro.support.util.AndroidVersionUtil;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.picasso.Picasso;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 22\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0014J\b\u0010#\u001a\u00020 H\u0014J\b\u0010$\u001a\u00020 H\u0002J(\u0010%\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010&\u001a\u0004\u0018\u00010\u00132\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*J\b\u0010+\u001a\u00020 H\u0002J\b\u0010,\u001a\u00020 H\u0002J\b\u0010-\u001a\u00020 H\u0002J\b\u0010.\u001a\u00020 H\u0002J\u001a\u0010/\u001a\u0004\u0018\u00010\u00162\u0006\u00100\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u0013H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u00020\u001aX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u00063"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/WallPaperActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "harmonyAnalyticsHelper", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "getHarmonyAnalyticsHelper", "()Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "setHarmonyAnalyticsHelper", "(Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;)V", "binding", "Lcom/disney/wdpro/smed_ui/databinding/ActivityWallPaperRedemptionBinding;", "downLoadUrl", "", "luckyDate", "saveBitmap", "Landroid/graphics/Bitmap;", "isPrepare", "", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "setBackGround", "loadWallPaperImage", "path", "imageView", "Landroid/widget/ImageView;", "id", "", "setAutoGraph", "setOnClickListener", "checkStorePermission", "showPermissionGuidanceDialog", "drawTextToBitmap", "bitmap", "text", "Companion", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WallPaperActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public ACPUtils acpUtils;
    private ActivityWallPaperRedemptionBinding binding;
    public Context context;

    @Inject
    public HarmonyAnalyticsHelper harmonyAnalyticsHelper;
    private boolean isPrepare;
    private Bitmap saveBitmap;
    private String downLoadUrl = "";
    private String luckyDate = "";

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/activities/WallPaperActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "downloadUrl", "", "recordDate", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, String downloadUrl, String recordDate) {
            Intent intent = new Intent(context, (Class<?>) WallPaperActivity.class);
            intent.putExtra(HarmonyConstantsKt.WALLPAPERIMAGEULR, downloadUrl);
            intent.putExtra(HarmonyConstantsKt.WALLPAPERDATE, recordDate);
            return intent;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkStorePermission() {
        if ((AndroidVersionUtil.isTiramisuOrAbove() || !PermissionUtils.storageGranted(getContext(), new DoubleChecker())) && !(AndroidVersionUtil.isTiramisuOrAbove() && PermissionUtils.imageGranted(getContext(), new DoubleChecker()))) {
            AndPermission.with(getApplicationContext()).permission((String[][]) Arrays.copyOf(new String[][]{AndroidVersionUtil.isTiramisuOrAbove() ? Permission.Group.IMAGE : Permission.Group.STORAGE}, 1)).onGranted(new Action() { // from class: com.disney.wdpro.smed_ui.ui.activities.WallPaperActivity$$ExternalSyntheticLambda2
                @Override // com.disney.wdpro.support.permission.action.Action
                public final void onAction(List list) {
                    WallPaperActivity.checkStorePermission$lambda$6(this.f$0, list);
                }
            }).onDenied(new Action() { // from class: com.disney.wdpro.smed_ui.ui.activities.WallPaperActivity$$ExternalSyntheticLambda3
                @Override // com.disney.wdpro.support.permission.action.Action
                public final void onAction(List list) {
                    WallPaperActivity.checkStorePermission$lambda$7(this.f$0, list);
                }
            }).setWithoutPermissionModel(true).start();
            return;
        }
        if (!this.isPrepare) {
            MulanBanner.from(getApplicationContext().getString(R.string.harmony_store_tip), this).setBannerType(MulanBanner.BannerType.SUCCESS).setAutoCancelTime(2000).show();
            return;
        }
        Utils utils = Utils.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Bitmap bitmap = this.saveBitmap;
        if (bitmap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveBitmap");
            bitmap = null;
        }
        utils.saveToLocal(applicationContext, bitmap, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void checkStorePermission$lambda$6(WallPaperActivity wallPaperActivity, List list) {
        if (!wallPaperActivity.isPrepare) {
            MulanBanner.from(wallPaperActivity.getApplicationContext().getString(R.string.harmony_store_tip), wallPaperActivity).setBannerType(MulanBanner.BannerType.SUCCESS).setAutoCancelTime(2000).show();
            return;
        }
        Utils utils = Utils.INSTANCE;
        Context applicationContext = wallPaperActivity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Bitmap bitmap = wallPaperActivity.saveBitmap;
        if (bitmap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveBitmap");
            bitmap = null;
        }
        utils.saveToLocal(applicationContext, bitmap, wallPaperActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void checkStorePermission$lambda$7(WallPaperActivity wallPaperActivity, List list) {
        Utils utils = Utils.INSTANCE;
        if (!utils.hasPermission(wallPaperActivity.getContext(), "android.permission.WRITE_EXTERNAL_STORAGE")) {
            if (AndPermission.hasAlwaysDeniedPermission(wallPaperActivity.getApplicationContext(), (List<String>) list)) {
                wallPaperActivity.showPermissionGuidanceDialog();
            }
        } else {
            if (!wallPaperActivity.isPrepare) {
                MulanBanner.from(wallPaperActivity.getApplicationContext().getString(R.string.harmony_store_tip), wallPaperActivity).setBannerType(MulanBanner.BannerType.SUCCESS).setAutoCancelTime(2000).show();
                return;
            }
            Context applicationContext = wallPaperActivity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            Bitmap bitmap = wallPaperActivity.saveBitmap;
            if (bitmap == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveBitmap");
                bitmap = null;
            }
            utils.saveToLocal(applicationContext, bitmap, wallPaperActivity);
        }
    }

    private final Bitmap drawTextToBitmap(Bitmap bitmap, String text) {
        Bitmap.Config config = bitmap != null ? bitmap.getConfig() : null;
        Paint paint = new Paint(1);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        paint.setColor(getResources().getColor(R.color.share_data_color));
        paint.setTextSize(Utils.INSTANCE.getPaintTextSize(paint, bitmap.getWidth() / 3, text));
        paint.setTypeface(DisneyFonts.getAvenirRomanTypeface(getContext()));
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCopy = bitmap.copy(config, true);
        Canvas canvas = new Canvas(bitmapCopy);
        Rect rect = new Rect();
        paint.getTextBounds(text, 0, text.length(), rect);
        float f = 2;
        canvas.drawText(text, (bitmapCopy.getWidth() / f) - (rect.width() / f), bitmapCopy.getHeight() * 0.882f, paint);
        this.saveBitmap = bitmapCopy;
        this.isPrepare = true;
        return bitmapCopy;
    }

    private final void setAutoGraph() {
        new Thread(new Runnable() { // from class: com.disney.wdpro.smed_ui.ui.activities.WallPaperActivity$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                WallPaperActivity.setAutoGraph$lambda$3(this.f$0);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAutoGraph$lambda$3(final WallPaperActivity wallPaperActivity) {
        ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding = null;
        try {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = Picasso.get().load(wallPaperActivity.downLoadUrl).get();
            ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding2 = wallPaperActivity.binding;
            if (activityWallPaperRedemptionBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityWallPaperRedemptionBinding2 = null;
            }
            AppCompatImageView appCompatImageView = activityWallPaperRedemptionBinding2.autoGraphImage;
            if (appCompatImageView != null) {
                appCompatImageView.post(new Runnable() { // from class: com.disney.wdpro.smed_ui.ui.activities.WallPaperActivity$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        WallPaperActivity.setAutoGraph$lambda$3$lambda$1(this.f$0, ref$ObjectRef);
                    }
                });
            }
        } catch (Exception e) {
            ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding3 = wallPaperActivity.binding;
            if (activityWallPaperRedemptionBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityWallPaperRedemptionBinding = activityWallPaperRedemptionBinding3;
            }
            ProgressBar progressBar = activityWallPaperRedemptionBinding.imageProgressBar;
            if (progressBar != null) {
                progressBar.post(new Runnable() { // from class: com.disney.wdpro.smed_ui.ui.activities.WallPaperActivity$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        WallPaperActivity.setAutoGraph$lambda$3$lambda$2(this.f$0);
                    }
                });
            }
            ExceptionHandler.normal(e).handleException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAutoGraph$lambda$3$lambda$1(WallPaperActivity wallPaperActivity, Ref$ObjectRef ref$ObjectRef) {
        ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding = wallPaperActivity.binding;
        ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding2 = null;
        if (activityWallPaperRedemptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWallPaperRedemptionBinding = null;
        }
        activityWallPaperRedemptionBinding.imageProgressBar.setVisibility(8);
        ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding3 = wallPaperActivity.binding;
        if (activityWallPaperRedemptionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWallPaperRedemptionBinding3 = null;
        }
        activityWallPaperRedemptionBinding3.savePicLinearLayout.setVisibility(0);
        int height = ((Bitmap) ref$ObjectRef.element).getHeight();
        int width = ((Bitmap) ref$ObjectRef.element).getWidth();
        Object element = ref$ObjectRef.element;
        Intrinsics.checkNotNullExpressionValue(element, "element");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(wallPaperActivity.drawTextToBitmap((Bitmap) element, wallPaperActivity.luckyDate));
        ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding4 = wallPaperActivity.binding;
        if (activityWallPaperRedemptionBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWallPaperRedemptionBinding4 = null;
        }
        ViewGroup.LayoutParams layoutParams = activityWallPaperRedemptionBinding4.autoGraphImage.getLayoutParams();
        Utils utils = Utils.INSTANCE;
        int screenRealWidth = utils.getScreenRealWidth(wallPaperActivity.getContext()) - utils.dipToPx(wallPaperActivity.getContext(), 88.0f);
        layoutParams.width = screenRealWidth;
        if (height == 0 || width == 0) {
            layoutParams.height = (int) (((double) screenRealWidth) * 1.627d);
        } else {
            layoutParams.height = (screenRealWidth * height) / width;
        }
        ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding5 = wallPaperActivity.binding;
        if (activityWallPaperRedemptionBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWallPaperRedemptionBinding5 = null;
        }
        activityWallPaperRedemptionBinding5.autoGraphImage.setLayoutParams(layoutParams);
        ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding6 = wallPaperActivity.binding;
        if (activityWallPaperRedemptionBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWallPaperRedemptionBinding2 = activityWallPaperRedemptionBinding6;
        }
        activityWallPaperRedemptionBinding2.autoGraphImage.setBackground(bitmapDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setAutoGraph$lambda$3$lambda$2(WallPaperActivity wallPaperActivity) {
        ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding = wallPaperActivity.binding;
        if (activityWallPaperRedemptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWallPaperRedemptionBinding = null;
        }
        activityWallPaperRedemptionBinding.imageProgressBar.setVisibility(8);
        MulanBanner.from(wallPaperActivity.getString(R.string.harmony_image_download_failed), wallPaperActivity).setBannerType(MulanBanner.BannerType.ERROR).cancelable().show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setBackGround() throws IOException {
        HarmonyResource.ResourceModel harmonyResFromDisk = getAcpUtils().getHarmonyResFromDisk(HarmonyResource.KeyType.WALLPAPER_BG_IMAGE.getKeyName());
        ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding = null;
        String localPath = harmonyResFromDisk != null ? harmonyResFromDisk.getLocalPath() : null;
        ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding2 = this.binding;
        if (activityWallPaperRedemptionBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWallPaperRedemptionBinding = activityWallPaperRedemptionBinding2;
        }
        AppCompatImageView resultRootView = activityWallPaperRedemptionBinding.resultRootView;
        Intrinsics.checkNotNullExpressionValue(resultRootView, "resultRootView");
        loadWallPaperImage(this, localPath, resultRootView, R.drawable.result_bg_image);
    }

    private final void setOnClickListener() {
        ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding = this.binding;
        ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding2 = null;
        if (activityWallPaperRedemptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWallPaperRedemptionBinding = null;
        }
        activityWallPaperRedemptionBinding.titleBackImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.WallPaperActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WallPaperActivity.setOnClickListener$lambda$4(this.f$0, view);
            }
        });
        ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding3 = this.binding;
        if (activityWallPaperRedemptionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWallPaperRedemptionBinding2 = activityWallPaperRedemptionBinding3;
        }
        activityWallPaperRedemptionBinding2.savePicLinearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.smed_ui.ui.activities.WallPaperActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WallPaperActivity.setOnClickListener$lambda$5(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void setOnClickListener$lambda$4(WallPaperActivity wallPaperActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        wallPaperActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setOnClickListener$lambda$5(WallPaperActivity wallPaperActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        wallPaperActivity.getHarmonyAnalyticsHelper().trackCTAClick(HarmonyAnalyticsValue.PAGE_WALLPAPER, HarmonyAnalyticsValue.CTA_DOWNLOAD_WALLPAPER);
        wallPaperActivity.checkStorePermission();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showPermissionGuidanceDialog() {
        Utils.INSTANCE.showPermissionGuidanceDialog(this);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final Context getContext() {
        Context context = this.context;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final HarmonyAnalyticsHelper getHarmonyAnalyticsHelper() {
        HarmonyAnalyticsHelper harmonyAnalyticsHelper = this.harmonyAnalyticsHelper;
        if (harmonyAnalyticsHelper != null) {
            return harmonyAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("harmonyAnalyticsHelper");
        return null;
    }

    public final void loadWallPaperImage(Context context, String path, ImageView imageView, int id) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        if (TextUtils.isEmpty(path)) {
            imageView.setImageResource(id);
            return;
        }
        FileInputStream fileInputStream = new FileInputStream(path);
        try {
            Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(fileInputStream);
            if (bitmapDecodeStream != null) {
                imageView.setImageBitmap(bitmapDecodeStream);
            } else {
                imageView.setImageResource(id);
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(fileInputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) throws IOException {
        super.onCreate(savedInstanceState);
        setContext(this);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.smed_ui.di.HarmonyUIComponentProvider");
        ((HarmonyUIComponentProvider) application).getHarmonyUIComponent().inject(this);
        getWindow().addFlags(8192);
        ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBindingInflate = ActivityWallPaperRedemptionBinding.inflate(getLayoutInflater());
        this.binding = activityWallPaperRedemptionBindingInflate;
        ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding = null;
        if (activityWallPaperRedemptionBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWallPaperRedemptionBindingInflate = null;
        }
        setContentView(activityWallPaperRedemptionBindingInflate.getRoot());
        String stringExtra = getIntent().getStringExtra(HarmonyConstantsKt.WALLPAPERIMAGEULR);
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.downLoadUrl = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(HarmonyConstantsKt.WALLPAPERDATE);
        String str = stringExtra2 != null ? stringExtra2 : "";
        this.luckyDate = str;
        this.luckyDate = Utils.INSTANCE.getDate(this, str);
        setBackGround();
        if (TextUtils.isEmpty(this.downLoadUrl)) {
            ActivityWallPaperRedemptionBinding activityWallPaperRedemptionBinding2 = this.binding;
            if (activityWallPaperRedemptionBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityWallPaperRedemptionBinding = activityWallPaperRedemptionBinding2;
            }
            activityWallPaperRedemptionBinding.imageProgressBar.setVisibility(8);
        } else {
            setAutoGraph();
        }
        setOnClickListener();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        getHarmonyAnalyticsHelper().trackPageView(HarmonyAnalyticsValue.PAGE_WALLPAPER);
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.context = context;
    }

    public final void setHarmonyAnalyticsHelper(HarmonyAnalyticsHelper harmonyAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(harmonyAnalyticsHelper, "<set-?>");
        this.harmonyAnalyticsHelper = harmonyAnalyticsHelper;
    }
}
