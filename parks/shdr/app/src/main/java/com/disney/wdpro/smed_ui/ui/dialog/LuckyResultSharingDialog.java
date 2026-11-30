package com.disney.wdpro.smed_ui.ui.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.share_lib.ShareContent;
import com.disney.wdpro.share_lib.ShareOperation;
import com.disney.wdpro.share_lib.ShareType;
import com.disney.wdpro.smed_ui.R;
import com.disney.wdpro.smed_ui.databinding.DialogLuckyResultSharingBinding;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsHelper;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsValue;
import com.disney.wdpro.smed_ui.utils.FastBlurUtils;
import com.disney.wdpro.smed_ui.utils.Utils;
import com.disney.wdpro.support.acp.model.HarmonyShare;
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
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\u0018\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010\u0005J\f\u0010\"\u001a\u0004\u0018\u00010\u001a*\u00020\u0003J\b\u0010#\u001a\u00020\u0016H\u0002J\u001a\u0010$\u001a\u0004\u0018\u00010\u00112\u0006\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u0005H\u0002J\b\u0010'\u001a\u00020\u0016H\u0002J\b\u0010(\u001a\u00020\u0016H\u0002J\b\u0010)\u001a\u00020\u0016H\u0002J\b\u0010*\u001a\u0004\u0018\u00010+J\u0010\u0010,\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010-\u001a\u00020\u00162\u0006\u0010.\u001a\u00020\u001fH\u0002J\b\u0010/\u001a\u00020\u0016H\u0016J\b\u00100\u001a\u00020\u0016H\u0002R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/disney/wdpro/smed_ui/ui/dialog/LuckyResultSharingDialog;", "Landroid/app/Dialog;", "context", "Landroid/content/Context;", "path", "", "harmonyShare", "Lcom/disney/wdpro/support/acp/model/HarmonyShare;", "harmonyAnalyticsHelper", "Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/wdpro/support/acp/model/HarmonyShare;Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;)V", "getPath", "()Ljava/lang/String;", "getHarmonyAnalyticsHelper", "()Lcom/disney/wdpro/smed_ui/service/manager/HarmonyAnalyticsHelper;", "shareBitmap", "Landroid/graphics/Bitmap;", "shareDate", "binding", "Lcom/disney/wdpro/smed_ui/databinding/DialogLuckyResultSharingBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "scanForActivity", "Landroid/app/Activity;", "setShareTitle", "setBackGround", "getBitmapFromResource", "resId", "", "readLocalImage", FacialPassConstants.KEY_REQUEST_SOURCE, "getActivity", "setOnClickListener", "drawTextToBitmap", "bitmap", "text", "checkStorePermission", "showPermissionGuidanceDialog", "saveToLocal", "getFragmentByContext", "Landroidx/fragment/app/FragmentActivity;", "showScaledImage", "shareMagicPic", "channel", "onDetachedFromWindow", "showNetworkErrorBanner", "smed-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LuckyResultSharingDialog extends Dialog {
    private DialogLuckyResultSharingBinding binding;
    private final HarmonyAnalyticsHelper harmonyAnalyticsHelper;
    private final HarmonyShare harmonyShare;
    private final String path;
    private Bitmap shareBitmap;
    private String shareDate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LuckyResultSharingDialog(Context context, String str, HarmonyShare harmonyShare, HarmonyAnalyticsHelper harmonyAnalyticsHelper) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(harmonyShare, "harmonyShare");
        Intrinsics.checkNotNullParameter(harmonyAnalyticsHelper, "harmonyAnalyticsHelper");
        this.path = str;
        this.harmonyShare = harmonyShare;
        this.harmonyAnalyticsHelper = harmonyAnalyticsHelper;
        this.shareDate = "";
    }

    private final void checkStorePermission() {
        if ((AndroidVersionUtil.isTiramisuOrAbove() || !PermissionUtils.storageGranted(getContext(), new DoubleChecker())) && !(AndroidVersionUtil.isTiramisuOrAbove() && PermissionUtils.imageGranted(getContext(), new DoubleChecker()))) {
            AndPermission.with(getContext()).permission((String[][]) Arrays.copyOf(new String[][]{AndroidVersionUtil.isTiramisuOrAbove() ? Permission.Group.IMAGE : Permission.Group.STORAGE}, 1)).onGranted(new Action() { // from class: com.disney.wdpro.smed_ui.ui.dialog.LuckyResultSharingDialog$$ExternalSyntheticLambda4
                @Override // com.disney.wdpro.support.permission.action.Action
                public final void onAction(List list) {
                    this.f$0.saveToLocal();
                }
            }).onDenied(new Action() { // from class: com.disney.wdpro.smed_ui.ui.dialog.LuckyResultSharingDialog$$ExternalSyntheticLambda5
                @Override // com.disney.wdpro.support.permission.action.Action
                public final void onAction(List list) {
                    LuckyResultSharingDialog.checkStorePermission$lambda$6(this.f$0, list);
                }
            }).setWithoutPermissionModel(true).start();
        } else {
            saveToLocal();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkStorePermission$lambda$6(LuckyResultSharingDialog luckyResultSharingDialog, List list) {
        Utils utils = Utils.INSTANCE;
        Context context = luckyResultSharingDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (utils.hasPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            luckyResultSharingDialog.saveToLocal();
        } else if (AndPermission.hasAlwaysDeniedPermission(luckyResultSharingDialog.getContext(), (List<String>) list)) {
            luckyResultSharingDialog.showPermissionGuidanceDialog();
        }
    }

    private final Bitmap drawTextToBitmap(Bitmap bitmap, String text) {
        Bitmap.Config config = bitmap != null ? bitmap.getConfig() : null;
        Paint paint = new Paint(1);
        paint.setDither(true);
        paint.setFilterBitmap(true);
        if (TextUtils.isEmpty(this.harmonyShare.getDateFontColor())) {
            paint.setColor(getContext().getResources().getColor(R.color.share_data_color));
        } else {
            paint.setColor(Color.parseColor(this.harmonyShare.getDateFontColor()));
        }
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
        canvas.drawText(text, (bitmapCopy.getWidth() / f) - (rect.width() / f), bitmapCopy.getHeight() * 0.137f, paint);
        this.shareBitmap = bitmapCopy;
        return bitmapCopy;
    }

    private final Bitmap getBitmapFromResource(Context context, int resId) {
        Bitmap bitmapDecodeResource = NBSBitmapFactoryInstrumentation.decodeResource(context.getResources(), resId);
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeResource, "decodeResource(...)");
        return bitmapDecodeResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveToLocal() {
        FragmentActivity fragmentByContext = getFragmentByContext();
        if (fragmentByContext != null) {
            Utils utils = Utils.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Bitmap bitmap = this.shareBitmap;
            if (bitmap == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareBitmap");
                bitmap = null;
            }
            utils.saveToLocal(context, bitmap, fragmentByContext);
        }
    }

    private final Activity scanForActivity(Context context) {
        if (context == null) {
            return null;
        }
        if (!(context instanceof FragmentActivity) && !(context instanceof Activity)) {
            if (context instanceof ContextWrapper) {
                return scanForActivity(((ContextWrapper) context).getBaseContext());
            }
            return null;
        }
        return (Activity) context;
    }

    private final void setBackGround() throws IOException {
        DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding = null;
        if (TextUtils.isEmpty(this.path)) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Bitmap bitmapFromResource = getBitmapFromResource(context, R.drawable.share_image_placeholder);
            this.shareBitmap = bitmapFromResource;
            if (bitmapFromResource == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareBitmap");
                bitmapFromResource = null;
            }
            showScaledImage(bitmapFromResource);
        } else {
            readLocalImage(this.path);
        }
        DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding2 = this.binding;
        if (dialogLuckyResultSharingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogLuckyResultSharingBinding = dialogLuckyResultSharingBinding2;
        }
        dialogLuckyResultSharingBinding.sharingIconsLinearLayout.setVisibility(0);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ad  */
    private final void setOnClickListener() {
        DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding;
        DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding2 = this.binding;
        DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding3 = null;
        if (dialogLuckyResultSharingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogLuckyResultSharingBinding2 = null;
        }
        dialogLuckyResultSharingBinding2.sharingCloseImage.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.smed_ui.ui.dialog.LuckyResultSharingDialog$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LuckyResultSharingDialog.setOnClickListener$lambda$1(this.f$0, view);
            }
        });
        if (this.harmonyShare.getEnableWechat() == null || !Intrinsics.areEqual(this.harmonyShare.getEnableWechat(), Boolean.TRUE)) {
            DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding4 = this.binding;
            if (dialogLuckyResultSharingBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogLuckyResultSharingBinding4 = null;
            }
            dialogLuckyResultSharingBinding4.weChatLinearLayout.setVisibility(8);
        } else {
            DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding5 = this.binding;
            if (dialogLuckyResultSharingBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogLuckyResultSharingBinding5 = null;
            }
            dialogLuckyResultSharingBinding5.weChatLinearLayout.setVisibility(0);
        }
        if (this.harmonyShare.getEnableWechatMoment() == null || !Intrinsics.areEqual(this.harmonyShare.getEnableWechatMoment(), Boolean.TRUE)) {
            DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding6 = this.binding;
            if (dialogLuckyResultSharingBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogLuckyResultSharingBinding6 = null;
            }
            dialogLuckyResultSharingBinding6.friendsLinearLayout.setVisibility(8);
        } else {
            DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding7 = this.binding;
            if (dialogLuckyResultSharingBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogLuckyResultSharingBinding7 = null;
            }
            dialogLuckyResultSharingBinding7.friendsLinearLayout.setVisibility(0);
        }
        DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding8 = this.binding;
        if (dialogLuckyResultSharingBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogLuckyResultSharingBinding8 = null;
        }
        if (dialogLuckyResultSharingBinding8.weChatLinearLayout.getVisibility() != 0) {
            dialogLuckyResultSharingBinding = this.binding;
            if (dialogLuckyResultSharingBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogLuckyResultSharingBinding = null;
            }
            dialogLuckyResultSharingBinding.verticalLine.setVisibility(8);
        } else {
            DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding9 = this.binding;
            if (dialogLuckyResultSharingBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogLuckyResultSharingBinding9 = null;
            }
            if (dialogLuckyResultSharingBinding9.friendsLinearLayout.getVisibility() == 0) {
                DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding10 = this.binding;
                if (dialogLuckyResultSharingBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dialogLuckyResultSharingBinding10 = null;
                }
                dialogLuckyResultSharingBinding10.verticalLine.setVisibility(0);
            } else {
                dialogLuckyResultSharingBinding = this.binding;
                if (dialogLuckyResultSharingBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    dialogLuckyResultSharingBinding = null;
                }
                dialogLuckyResultSharingBinding.verticalLine.setVisibility(8);
            }
        }
        DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding11 = this.binding;
        if (dialogLuckyResultSharingBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogLuckyResultSharingBinding11 = null;
        }
        dialogLuckyResultSharingBinding11.weChatLinearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.smed_ui.ui.dialog.LuckyResultSharingDialog$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LuckyResultSharingDialog.setOnClickListener$lambda$2(this.f$0, view);
            }
        });
        DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding12 = this.binding;
        if (dialogLuckyResultSharingBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogLuckyResultSharingBinding12 = null;
        }
        dialogLuckyResultSharingBinding12.friendsLinearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.smed_ui.ui.dialog.LuckyResultSharingDialog$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LuckyResultSharingDialog.setOnClickListener$lambda$3(this.f$0, view);
            }
        });
        DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding13 = this.binding;
        if (dialogLuckyResultSharingBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogLuckyResultSharingBinding3 = dialogLuckyResultSharingBinding13;
        }
        dialogLuckyResultSharingBinding3.downloadLinearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.smed_ui.ui.dialog.LuckyResultSharingDialog$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LuckyResultSharingDialog.setOnClickListener$lambda$4(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setOnClickListener$lambda$1(LuckyResultSharingDialog luckyResultSharingDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        luckyResultSharingDialog.dismiss();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setOnClickListener$lambda$2(LuckyResultSharingDialog luckyResultSharingDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        luckyResultSharingDialog.harmonyAnalyticsHelper.trackCTAClick(HarmonyAnalyticsValue.PAGE_WALLPAPER_SHARING, HarmonyAnalyticsValue.CTA_SHARE_WECHAT_CHAT);
        luckyResultSharingDialog.shareMagicPic(0);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setOnClickListener$lambda$3(LuckyResultSharingDialog luckyResultSharingDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        luckyResultSharingDialog.harmonyAnalyticsHelper.trackCTAClick(HarmonyAnalyticsValue.PAGE_WALLPAPER_SHARING, HarmonyAnalyticsValue.CTA_SHARE_WECHAT_MOMENT);
        luckyResultSharingDialog.shareMagicPic(1);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setOnClickListener$lambda$4(LuckyResultSharingDialog luckyResultSharingDialog, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        luckyResultSharingDialog.harmonyAnalyticsHelper.trackCTAClick(HarmonyAnalyticsValue.PAGE_WALLPAPER_SHARING, HarmonyAnalyticsValue.CTA_SHARE_DOWNLOAD);
        luckyResultSharingDialog.checkStorePermission();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void setShareTitle() {
        if (TextUtils.isEmpty(this.harmonyShare.getShareTitle())) {
            return;
        }
        DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding = this.binding;
        if (dialogLuckyResultSharingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogLuckyResultSharingBinding = null;
        }
        dialogLuckyResultSharingBinding.sharingTitleText.setText(this.harmonyShare.getShareTitle());
    }

    private final void shareMagicPic(int channel) {
        ShareContent.Builder builder = new ShareContent.Builder();
        Bitmap bitmap = this.shareBitmap;
        if (bitmap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareBitmap");
            bitmap = null;
        }
        ShareOperation shareOperationNewInstance = ShareOperation.newInstance(getContext(), ShareType.WECHAT_SHARE_PIC, builder.setMiniProgramBackgroundImage(bitmap).build());
        shareOperationNewInstance.setScene(channel);
        shareOperationNewInstance.share();
    }

    private final void showNetworkErrorBanner() {
        if (getFragmentByContext() != null) {
            MulanBanner.from(getContext().getString(com.disney.wdpro.commons.R.string.common_no_internet_connection), "", getFragmentByContext()).setAutoCancelTime(2000).show();
        }
    }

    private final void showPermissionGuidanceDialog() {
        Utils utils = Utils.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        utils.showPermissionGuidanceDialog(context);
    }

    private final void showScaledImage(Bitmap shareBitmap) {
        int height = shareBitmap.getHeight();
        int width = shareBitmap.getWidth();
        BitmapDrawable bitmapDrawable = new BitmapDrawable(drawTextToBitmap(shareBitmap, this.shareDate));
        DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding = this.binding;
        DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding2 = null;
        if (dialogLuckyResultSharingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogLuckyResultSharingBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = dialogLuckyResultSharingBinding.sharingPictureImage.getLayoutParams();
        Utils utils = Utils.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int screenRealWidth = utils.getScreenRealWidth(context);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iDipToPx = screenRealWidth - utils.dipToPx(context2, 88.0f);
        layoutParams.width = iDipToPx;
        if (height == 0 || width == 0) {
            layoutParams.height = (int) (((double) iDipToPx) * 1.627d);
        } else {
            layoutParams.height = (iDipToPx * height) / width;
        }
        DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding3 = this.binding;
        if (dialogLuckyResultSharingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogLuckyResultSharingBinding3 = null;
        }
        dialogLuckyResultSharingBinding3.sharingPictureImage.setLayoutParams(layoutParams);
        DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding4 = this.binding;
        if (dialogLuckyResultSharingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            dialogLuckyResultSharingBinding2 = dialogLuckyResultSharingBinding4;
        }
        dialogLuckyResultSharingBinding2.sharingPictureImage.setImageDrawable(bitmapDrawable);
    }

    public final Activity getActivity(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        return getActivity(baseContext);
    }

    public final FragmentActivity getFragmentByContext() {
        if (scanForActivity(getContext()) == null || !(scanForActivity(getContext()) instanceof FragmentActivity)) {
            return null;
        }
        Object objScanForActivity = scanForActivity(getContext());
        Intrinsics.checkNotNull(objScanForActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        return (FragmentActivity) objScanForActivity;
    }

    public final HarmonyAnalyticsHelper getHarmonyAnalyticsHelper() {
        return this.harmonyAnalyticsHelper;
    }

    public final String getPath() {
        return this.path;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) throws IOException {
        super.onCreate(savedInstanceState);
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        DialogLuckyResultSharingBinding dialogLuckyResultSharingBindingInflate = DialogLuckyResultSharingBinding.inflate(getLayoutInflater());
        this.binding = dialogLuckyResultSharingBindingInflate;
        if (dialogLuckyResultSharingBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            dialogLuckyResultSharingBindingInflate = null;
        }
        setContentView(dialogLuckyResultSharingBindingInflate.getRoot());
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new BitmapDrawable(FastBlurUtils.INSTANCE.getBlurWithoutStatusBarBgDrawer(scanForActivity(getContext()))));
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setLayout(-1, -1);
        }
        this.shareDate = Utils.INSTANCE.getCurrentDate(getContext(), new Date());
        setShareTitle();
        setOnClickListener();
        setBackGround();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            Utils utils = Utils.INSTANCE;
            DialogLuckyResultSharingBinding dialogLuckyResultSharingBinding = this.binding;
            if (dialogLuckyResultSharingBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                dialogLuckyResultSharingBinding = null;
            }
            utils.releaseImageViewResource(dialogLuckyResultSharingBinding.sharingPictureImage);
        } catch (Exception e) {
            ExceptionHandler.normal(e);
        }
    }

    public final void readLocalImage(String source) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(source);
        try {
            Bitmap bitmapDecodeStream = NBSBitmapFactoryInstrumentation.decodeStream(fileInputStream);
            this.shareBitmap = bitmapDecodeStream;
            if (bitmapDecodeStream == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareBitmap");
                bitmapDecodeStream = null;
            }
            showScaledImage(bitmapDecodeStream);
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
}
