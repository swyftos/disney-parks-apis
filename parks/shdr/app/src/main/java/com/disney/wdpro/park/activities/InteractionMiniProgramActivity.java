package com.disney.wdpro.park.activities;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.park.R;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.MiniProgramLink;
import com.disney.wdpro.support.acp.model.MiniProgramLinkItem;
import com.disney.wdpro.support.activities.SwipeToDismissActivity;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.DisneyAlertDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.fort.andjni.JniLib0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.picasso.Picasso;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0017H\u0014J\b\u0010\u001b\u001a\u00020\u0017H\u0014J\b\u0010\u001c\u001a\u00020\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u0017H\u0002J\b\u0010\u001f\u001a\u00020\u0017H\u0002J\b\u0010 \u001a\u00020\u0017H\u0002J\b\u0010!\u001a\u00020\u0017H\u0002J\b\u0010\"\u001a\u00020\u0017H\u0002J\b\u0010#\u001a\u00020\u0017H\u0002J\b\u0010$\u001a\u00020\u0017H\u0002J\b\u0010%\u001a\u00020\u0017H\u0002J\b\u0010&\u001a\u00020\u0017H\u0002J\b\u0010'\u001a\u00020\u0017H\u0002J\b\u0010(\u001a\u00020\u0017H\u0002J\u0010\u0010)\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020+H\u0002J\u0012\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020+H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0011j\b\u0012\u0004\u0012\u00020\u0012`\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/disney/wdpro/park/activities/InteractionMiniProgramActivity;", "Lcom/disney/wdpro/support/activities/SwipeToDismissActivity;", "<init>", "()V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "appConfig", "Lcom/disney/wdpro/support/AppConfiguration;", "getAppConfig", "()Lcom/disney/wdpro/support/AppConfiguration;", "setAppConfig", "(Lcom/disney/wdpro/support/AppConfiguration;)V", "urls", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "linkDetailData", "Lcom/disney/wdpro/support/acp/model/MiniProgramLinkItem;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onDismiss", "getLayoutResourceId", "", "initData", "setOnClickListener", "showNoticeDialog", "jumpMiniProgram", "sendPopUpTrackAction", "sendCancelTrackAction", "sendSureTrackAction", "sendTrackState", "sendDismissTrackAction", "sendBuyTrackAction", "setMiniProgramInteractionImage", "getScreenRealWidth", "context", "Landroid/content/Context;", "getDisplay", "Landroid/view/Display;", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InteractionMiniProgramActivity extends SwipeToDismissActivity {
    private static final int BANNER_AUTO_CANCEL_TIME = 3000;
    private static final String BANNER_TAG = "InteractionMiniProgramActivity";
    private static final String CATEGORY_VALUE = "FinderDetail";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String LINK_DETAIL = "link_detail";
    private static final String TRACK_BUY_KEY = "BuyOnMiniProgram";
    private static final String TRACK_CANCEL_KEY = "AlertView_GoToMiniProgram_Cancel";
    private static final String TRACK_CATEGORY = "link.category";
    private static final String TRACK_DISMISS_KEY = "Dismiss";
    private static final String TRACK_ID = "onesourceid";
    private static final String TRACK_PAGE_NAME = "page.detailname";
    private static final String TRACK_POP_KEY = "AlertView_GoToMiniProgram";
    private static final String TRACK_STATE = "content/finder/detail";
    private static final String TRACK_SURE_KEY = "AlertView_GoToMiniProgram_Ok";
    private static final String TRACK_TYPE = "view.type";
    private static final String TYPE_VALUE = "Detail";

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public AppConfiguration appConfig;
    private MiniProgramLinkItem linkDetailData;
    private ArrayList<String> urls = new ArrayList<>();

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/park/activities/InteractionMiniProgramActivity$Companion;", "", "<init>", "()V", "LINK_DETAIL", "", "BANNER_AUTO_CANCEL_TIME", "", "BANNER_TAG", "TRACK_STATE", "TRACK_POP_KEY", "TRACK_CANCEL_KEY", "TRACK_SURE_KEY", "TRACK_DISMISS_KEY", "TRACK_BUY_KEY", "TRACK_CATEGORY", "TRACK_PAGE_NAME", "TRACK_ID", "TRACK_TYPE", "CATEGORY_VALUE", "TYPE_VALUE", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "data", "Lcom/disney/wdpro/support/acp/model/MiniProgramLinkItem;", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createIntent(Context context, MiniProgramLinkItem data) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(data, "data");
            Intent intentPutExtra = new Intent(context, (Class<?>) InteractionMiniProgramActivity.class).putExtra(InteractionMiniProgramActivity.LINK_DETAIL, data);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            return intentPutExtra;
        }
    }

    private final Display getDisplay(Context context) {
        WindowManager windowManager;
        if (context instanceof Activity) {
            windowManager = ((Activity) context).getWindowManager();
            Intrinsics.checkNotNull(windowManager);
        } else {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            windowManager = (WindowManager) systemService;
        }
        return windowManager.getDefaultDisplay();
    }

    private final int getScreenRealWidth(Context context) {
        Display display = getDisplay(context);
        if (display == null) {
            return 0;
        }
        Point point = new Point();
        display.getRealSize(point);
        return point.x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initData() {
        Serializable serializableExtra = getIntent().getSerializableExtra(LINK_DETAIL);
        Intrinsics.checkNotNull(serializableExtra, "null cannot be cast to non-null type com.disney.wdpro.support.acp.model.MiniProgramLinkItem");
        this.linkDetailData = (MiniProgramLinkItem) serializableExtra;
        SnowballHeader snowballHeader = (SnowballHeader) findViewById(R.id.snowball_header);
        MiniProgramLinkItem miniProgramLinkItem = this.linkDetailData;
        MiniProgramLinkItem miniProgramLinkItem2 = null;
        if (miniProgramLinkItem == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkDetailData");
            miniProgramLinkItem = null;
        }
        String title = miniProgramLinkItem.getTitle();
        if (title == null) {
            title = "";
        }
        snowballHeader.setHeaderTitle(title);
        MiniProgramLinkItem miniProgramLinkItem3 = this.linkDetailData;
        if (miniProgramLinkItem3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkDetailData");
            miniProgramLinkItem3 = null;
        }
        int size = miniProgramLinkItem3.getImages().size();
        for (int i = 0; i < size; i++) {
            ArrayList<String> arrayList = this.urls;
            MiniProgramLinkItem miniProgramLinkItem4 = this.linkDetailData;
            if (miniProgramLinkItem4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkDetailData");
                miniProgramLinkItem4 = null;
            }
            arrayList.add(miniProgramLinkItem4.getImages().get(i));
        }
        if (this.urls.size() > 0 && !TextUtils.isEmpty(this.urls.get(0))) {
            setMiniProgramInteractionImage();
        }
        MiniProgramLinkItem miniProgramLinkItem5 = this.linkDetailData;
        if (miniProgramLinkItem5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linkDetailData");
        } else {
            miniProgramLinkItem2 = miniProgramLinkItem5;
        }
        ((TextView) findViewById(R.id.termTextView)).setText(Html.fromHtml(miniProgramLinkItem2.getDescription()));
        ((TextView) findViewById(R.id.termTextView)).setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void jumpMiniProgram() {
        String string = getString(com.disney.wdpro.share_lib.R.string.wechat_app_key);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(this, string);
        Intrinsics.checkNotNullExpressionValue(iwxapiCreateWXAPI, "createWXAPI(...)");
        if (iwxapiCreateWXAPI.isWXAppInstalled()) {
            WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
            MiniProgramLinkItem miniProgramLinkItem = this.linkDetailData;
            if (miniProgramLinkItem == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkDetailData");
                miniProgramLinkItem = null;
            }
            MiniProgramLink link = miniProgramLinkItem.getLink();
            req.userName = link != null ? link.getId() : null;
            MiniProgramLinkItem miniProgramLinkItem2 = this.linkDetailData;
            if (miniProgramLinkItem2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkDetailData");
                miniProgramLinkItem2 = null;
            }
            MiniProgramLink link2 = miniProgramLinkItem2.getLink();
            if (!TextUtils.isEmpty(link2 != null ? link2.getPath() : null)) {
                String str = "&tracking_id=Android_" + getAppConfig().getAppVersionName();
                MiniProgramLinkItem miniProgramLinkItem3 = this.linkDetailData;
                if (miniProgramLinkItem3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("linkDetailData");
                    miniProgramLinkItem3 = null;
                }
                MiniProgramLink link3 = miniProgramLinkItem3.getLink();
                req.path = (link3 != null ? link3.getPath() : null) + str;
            }
            req.miniprogramType = 0;
            iwxapiCreateWXAPI.sendReq(req);
        } else {
            Banner.from(getString(R.string.interaction_mini_program_check_wx_install), BANNER_TAG, this).setAutoCancelTime(3000).show();
        }
        sendSureTrackAction();
    }

    private final void sendBuyTrackAction() {
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        if (defaultContext != null) {
            defaultContext.put("link.category", "FinderDetail");
        }
        MiniProgramLinkItem miniProgramLinkItem = null;
        if (defaultContext != null) {
            MiniProgramLinkItem miniProgramLinkItem2 = this.linkDetailData;
            if (miniProgramLinkItem2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkDetailData");
                miniProgramLinkItem2 = null;
            }
            String title = miniProgramLinkItem2.getTitle();
            if (title == null) {
                title = "";
            }
            defaultContext.put("page.detailname", title);
        }
        if (defaultContext != null) {
            MiniProgramLinkItem miniProgramLinkItem3 = this.linkDetailData;
            if (miniProgramLinkItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkDetailData");
            } else {
                miniProgramLinkItem = miniProgramLinkItem3;
            }
            String id = miniProgramLinkItem.getId();
            defaultContext.put("onesourceid", id != null ? id : "");
        }
        if (defaultContext != null) {
            defaultContext.put("view.type", "Detail");
        }
        this.analyticsHelper.trackAction(TRACK_BUY_KEY, defaultContext);
    }

    private final void sendCancelTrackAction() {
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        if (defaultContext != null) {
            defaultContext.put("link.category", "FinderDetail");
        }
        this.analyticsHelper.trackAction(TRACK_CANCEL_KEY, defaultContext);
    }

    private final void sendDismissTrackAction() {
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        if (defaultContext != null) {
            defaultContext.put("link.category", "FinderDetail");
        }
        this.analyticsHelper.trackAction("Dismiss", defaultContext);
    }

    private final void sendPopUpTrackAction() {
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        if (defaultContext != null) {
            defaultContext.put("link.category", "FinderDetail");
        }
        this.analyticsHelper.trackAction(TRACK_POP_KEY, defaultContext);
    }

    private final void sendSureTrackAction() {
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        if (defaultContext != null) {
            defaultContext.put("link.category", "FinderDetail");
        }
        this.analyticsHelper.trackAction(TRACK_SURE_KEY, defaultContext);
    }

    private final void sendTrackState() {
        Map defaultContext = this.analyticsHelper.getDefaultContext();
        MiniProgramLinkItem miniProgramLinkItem = null;
        if (defaultContext != null) {
            MiniProgramLinkItem miniProgramLinkItem2 = this.linkDetailData;
            if (miniProgramLinkItem2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkDetailData");
                miniProgramLinkItem2 = null;
            }
            String title = miniProgramLinkItem2.getTitle();
            if (title == null) {
                title = "";
            }
            defaultContext.put("page.detailname", title);
        }
        if (defaultContext != null) {
            MiniProgramLinkItem miniProgramLinkItem3 = this.linkDetailData;
            if (miniProgramLinkItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("linkDetailData");
            } else {
                miniProgramLinkItem = miniProgramLinkItem3;
            }
            String id = miniProgramLinkItem.getId();
            defaultContext.put("onesourceid", id != null ? id : "");
        }
        if (defaultContext != null) {
            defaultContext.put("view.type", "Detail");
        }
        this.analyticsHelper.trackStateWithSTEM("content/finder/detail", InteractionMiniProgramActivity.class.getSimpleName(), defaultContext);
    }

    private final void setMiniProgramInteractionImage() {
        new Thread(new Runnable() { // from class: com.disney.wdpro.park.activities.InteractionMiniProgramActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                InteractionMiniProgramActivity.setMiniProgramInteractionImage$lambda$4(this.f$0);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setMiniProgramInteractionImage$lambda$4(final InteractionMiniProgramActivity interactionMiniProgramActivity) {
        try {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = Picasso.get().load(interactionMiniProgramActivity.urls.get(0)).get();
            ImageView imageView = (ImageView) interactionMiniProgramActivity.findViewById(R.id.interactionImageView);
            if (imageView != null) {
                imageView.post(new Runnable() { // from class: com.disney.wdpro.park.activities.InteractionMiniProgramActivity$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        InteractionMiniProgramActivity.setMiniProgramInteractionImage$lambda$4$lambda$3(ref$ObjectRef, interactionMiniProgramActivity);
                    }
                });
            }
        } catch (Exception e) {
            ((ImageView) interactionMiniProgramActivity.findViewById(R.id.interactionImageView)).setVisibility(4);
            ExceptionHandler.normal(e).handleException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void setMiniProgramInteractionImage$lambda$4$lambda$3(Ref$ObjectRef ref$ObjectRef, InteractionMiniProgramActivity interactionMiniProgramActivity) {
        int height = ((Bitmap) ref$ObjectRef.element).getHeight();
        int width = ((Bitmap) ref$ObjectRef.element).getWidth();
        ViewGroup.LayoutParams layoutParams = ((ImageView) interactionMiniProgramActivity.findViewById(R.id.interactionImageView)).getLayoutParams();
        int screenRealWidth = interactionMiniProgramActivity.getScreenRealWidth(interactionMiniProgramActivity);
        layoutParams.width = screenRealWidth;
        layoutParams.height = (screenRealWidth * height) / width;
        ((ImageView) interactionMiniProgramActivity.findViewById(R.id.interactionImageView)).setLayoutParams(layoutParams);
        ((ImageView) interactionMiniProgramActivity.findViewById(R.id.interactionImageView)).setImageBitmap((Bitmap) ref$ObjectRef.element);
    }

    private final void setOnClickListener() {
        ((Button) findViewById(R.id.interactionButton)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.activities.InteractionMiniProgramActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InteractionMiniProgramActivity.setOnClickListener$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void setOnClickListener$lambda$0(InteractionMiniProgramActivity interactionMiniProgramActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        interactionMiniProgramActivity.sendBuyTrackAction();
        interactionMiniProgramActivity.showNoticeDialog();
        interactionMiniProgramActivity.sendPopUpTrackAction();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showNoticeDialog() {
        new DisneyAlertDialog.Builder(this).setTitle(getString(R.string.interaction_mini_program_dialog_tip)).setMessage(getString(R.string.interaction_mini_program_dialog_alert)).setNegativeButton(getString(R.string.interaction_mini_program_dialog_cancel), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.park.activities.InteractionMiniProgramActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                InteractionMiniProgramActivity.showNoticeDialog$lambda$1(this.f$0, dialogInterface, i);
            }
        }).setPositiveButton(getString(R.string.interaction_mini_program_dialog_sure), new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.park.activities.InteractionMiniProgramActivity$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                InteractionMiniProgramActivity.showNoticeDialog$lambda$2(this.f$0, dialogInterface, i);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void showNoticeDialog$lambda$1(InteractionMiniProgramActivity interactionMiniProgramActivity, DialogInterface dialogInterface, int i) {
        interactionMiniProgramActivity.sendCancelTrackAction();
        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void showNoticeDialog$lambda$2(InteractionMiniProgramActivity interactionMiniProgramActivity, DialogInterface dialogInterface, int i) {
        interactionMiniProgramActivity.jumpMiniProgram();
        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final AppConfiguration getAppConfig() {
        AppConfiguration appConfiguration = this.appConfig;
        if (appConfiguration != null) {
            return appConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appConfig");
        return null;
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity
    protected int getLayoutResourceId() {
        return R.layout.activity_mini_program_interaction;
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(InteractionMiniProgramActivity.class, this, savedInstanceState, 42);
    }

    @Override // com.disney.wdpro.support.activities.SwipeToDismissActivity
    protected void onDismiss() {
        super.onDismiss();
        sendDismissTrackAction();
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        sendTrackState();
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setAppConfig(AppConfiguration appConfiguration) {
        Intrinsics.checkNotNullParameter(appConfiguration, "<set-?>");
        this.appConfig = appConfiguration;
    }
}
