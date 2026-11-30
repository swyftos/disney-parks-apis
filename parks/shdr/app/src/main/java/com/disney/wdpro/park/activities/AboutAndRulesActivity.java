package com.disney.wdpro.park.activities;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.core.app.ActivityCompat;
import com.disney.wdpro.commons.utils.AppVersionUtils;
import com.disney.wdpro.park.R;
import com.disney.wdpro.park.model.UpgradeAppEvent;
import com.disney.wdpro.park.settings.Settings;
import com.disney.wdpro.park.tangram.CommonDynamicActivity;
import com.disney.wdpro.park.tangram.CommonDynamicFragment;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.util.Utils;
import com.disney.wdpro.tangram_ui.fragment.BaseDynamicFragment;
import com.fort.andjni.JniLib0;
import com.networkbench.agent.impl.floatbtnmanager.ActionFloatingViewItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import com.squareup.otto.Subscribe;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 !2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0013H\u0016J\u0010\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\b\u0010\u001c\u001a\u00020\u000fH\u0002J\u0010\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u000fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0006\u0012\u0002\b\u00030\t8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/park/activities/AboutAndRulesActivity;", "Lcom/disney/wdpro/park/tangram/CommonDynamicActivity;", "<init>", "()V", "downloadManager", "Landroid/app/DownloadManager;", "downloadId", "", "settings", "Lcom/disney/wdpro/park/settings/Settings;", "getSettings", "()Lcom/disney/wdpro/park/settings/Settings;", "setSettings", "(Lcom/disney/wdpro/park/settings/Settings;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getCategoryValue", "", "getFragmentInstance", "Lcom/disney/wdpro/tangram_ui/fragment/BaseDynamicFragment;", "getStickyListenerId", "onUpgradeEvent", "event", "Lcom/disney/wdpro/park/model/UpgradeAppEvent;", "onCompleteReceiver", "Landroid/content/BroadcastReceiver;", "checkDownloadStatus", "forwardToAppUpgrade", ActionFloatingViewItem.a, "Landroid/app/Activity;", "exitApp", "Companion", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AboutAndRulesActivity extends CommonDynamicActivity {
    public static final String PAGE_CATEGORY_VALUE = "About Rules Page";
    private long downloadId;
    private DownloadManager downloadManager;
    private final BroadcastReceiver onCompleteReceiver = new BroadcastReceiver() { // from class: com.disney.wdpro.park.activities.AboutAndRulesActivity$onCompleteReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            PushAutoTrackHelper.onBroadcastReceiver(this, context, intent);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            if (intent.getLongExtra("extra_download_id", -1L) == this.this$0.downloadId) {
                DownloadManager downloadManager = this.this$0.downloadManager;
                if (downloadManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadManager");
                    downloadManager = null;
                }
                Utils.installApk(context, downloadManager.getUriForDownloadedFile(this.this$0.downloadId));
                this.this$0.exitApp();
            }
        }
    };

    @Inject
    public Settings<?> settings;

    private final void checkDownloadStatus() {
        int columnIndex;
        DownloadManager.Query query = new DownloadManager.Query();
        DownloadManager downloadManager = this.downloadManager;
        if (downloadManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadManager");
            downloadManager = null;
        }
        Cursor cursorQuery = downloadManager.query(query);
        while (cursorQuery != null) {
            try {
                try {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    int columnIndex2 = cursorQuery.getColumnIndex("status");
                    if (columnIndex2 != -1 && cursorQuery.getInt(columnIndex2) != 8 && (columnIndex = cursorQuery.getColumnIndex("_id")) != -1) {
                        long j = cursorQuery.getLong(columnIndex);
                        DownloadManager downloadManager2 = this.downloadManager;
                        if (downloadManager2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("downloadManager");
                            downloadManager2 = null;
                        }
                        downloadManager2.remove(j);
                    }
                } catch (Exception e) {
                    ExceptionHandler.normal(e).handleException();
                    cursorQuery.close();
                    return;
                }
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void exitApp() {
        ActivityCompat.finishAffinity(this);
        System.exit(0);
        throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
    }

    private final void forwardToAppUpgrade(Activity activity) {
        Utils.forwardToAppUpgrade(activity, getAcpUtils().getForceUpgradeUrl());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void onUpgradeEvent$lambda$0(AboutAndRulesActivity aboutAndRulesActivity, DialogInterface dialogInterface, int i) {
        if (Utils.isHarmonyOS()) {
            Utils.openHuaweiAppMarket(aboutAndRulesActivity);
            aboutAndRulesActivity.exitApp();
            SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
            return;
        }
        if (aboutAndRulesActivity.getAcpUtils().isForceUpgradeByWebsite()) {
            aboutAndRulesActivity.forwardToAppUpgrade(aboutAndRulesActivity);
            aboutAndRulesActivity.exitApp();
        } else {
            String forceUpgradeNotificationTitle = !TextUtils.isEmpty(aboutAndRulesActivity.getAcpUtils().getForceUpgradeNotificationTitle()) ? aboutAndRulesActivity.getAcpUtils().getForceUpgradeNotificationTitle() : aboutAndRulesActivity.getString(R.string.force_upgrade_notification_title);
            String forceUpgradeNotificationMessage = !TextUtils.isEmpty(aboutAndRulesActivity.getAcpUtils().getForceUpgradeNotificationMessage()) ? aboutAndRulesActivity.getAcpUtils().getForceUpgradeNotificationMessage() : aboutAndRulesActivity.getString(R.string.force_upgrade_notification_message);
            String forceUpgradeLoadingDialogMessage = !TextUtils.isEmpty(aboutAndRulesActivity.getAcpUtils().getForceUpgradeLoadingDialogMessage()) ? aboutAndRulesActivity.getAcpUtils().getForceUpgradeLoadingDialogMessage() : aboutAndRulesActivity.getString(R.string.force_upgrade_loading_dialog_message);
            ProgressDialog progressDialog = new ProgressDialog(aboutAndRulesActivity);
            progressDialog.setMessage(forceUpgradeLoadingDialogMessage);
            progressDialog.setCancelable(false);
            progressDialog.show();
            String selectedEnvironment = aboutAndRulesActivity.getSettings().getConfig().getSelectedEnvironment();
            Intrinsics.checkNotNullExpressionValue(selectedEnvironment, "getSelectedEnvironment(...)");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = selectedEnvironment.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            DownloadManager downloadManager = null;
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "production", false, 2, (Object) null) ? "https://shdr.cn/apk" : "https://shdr.cn/sapk"));
            request.setTitle(forceUpgradeNotificationTitle);
            request.setDescription(forceUpgradeNotificationMessage);
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "shdr-android-app.apk");
            DownloadManager downloadManager2 = aboutAndRulesActivity.downloadManager;
            if (downloadManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("downloadManager");
            } else {
                downloadManager = downloadManager2;
            }
            aboutAndRulesActivity.downloadId = downloadManager.enqueue(request);
        }
        SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i);
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity
    protected String getCategoryValue() {
        return PAGE_CATEGORY_VALUE;
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity
    protected BaseDynamicFragment getFragmentInstance() {
        return CommonDynamicFragment.INSTANCE.newInstance(PAGE_CATEGORY_VALUE);
    }

    public final Settings<?> getSettings() {
        Settings<?> settings = this.settings;
        if (settings != null) {
            return settings;
        }
        Intrinsics.throwUninitializedPropertyAccessException("settings");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseActivity, com.disney.wdpro.sticky.StickyEventListener
    public String getStickyListenerId() {
        return UpgradeAppEvent.UPGRADE_STICKY_EVENT;
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(AboutAndRulesActivity.class, this, savedInstanceState, 40);
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity, androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i);
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.disney.wdpro.park.tangram.CommonDynamicActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onUpgradeEvent(UpgradeAppEvent event) {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getEntry() != 1) {
            return;
        }
        if (!AppVersionUtils.isGooglePlayRelease(this)) {
            if (Utils.isHarmonyOS()) {
                i = R.string.force_upgrade_me_for_harmonyos_device;
            } else {
                i = getAcpUtils().isForceUpgradeByWebsite() ? R.string.force_upgrade_me_by_website_for_other_device : R.string.force_upgrade_me_for_other_device;
            }
            new AlertDialog.Builder(this).setMessage(i).setTitle(R.string.force_upgrade_title).setPositiveButton(R.string.update_now, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.park.activities.AboutAndRulesActivity$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    AboutAndRulesActivity.onUpgradeEvent$lambda$0(this.f$0, dialogInterface, i2);
                }
            }).setNegativeButton(com.disney.wdpro.support.R.string.dialog_cancel, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.park.activities.AboutAndRulesActivity$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    SensorsDataAutoTrackHelper.trackDialog(dialogInterface, i2);
                }
            }).setCancelable(false).show();
            return;
        }
        MulanStyleDialog.Builder builder = new MulanStyleDialog.Builder(this);
        builder.setMulanTitle(getString(R.string.force_upgrade_for_google_play_title));
        builder.setMulanMessage(getString(R.string.force_upgrade_for_google_play_message));
        builder.setPositiveButton(getString(R.string.force_upgrade_for_google_btn_goto_google_play));
        builder.setMulanCancelable(false);
        builder.setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.park.activities.AboutAndRulesActivity.onUpgradeEvent.1
            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onCancelTextClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onNegativeButtonClick() {
            }

            @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
            public void onPositiveButtonClick() {
                Utils.navigateToGooglePlayForUpdate(AboutAndRulesActivity.this);
                AboutAndRulesActivity.this.exitApp();
            }
        });
        builder.show();
    }

    public final void setSettings(Settings<?> settings) {
        Intrinsics.checkNotNullParameter(settings, "<set-?>");
        this.settings = settings;
    }
}
