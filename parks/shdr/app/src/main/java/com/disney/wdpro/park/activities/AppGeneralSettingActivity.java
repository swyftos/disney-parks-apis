package com.disney.wdpro.park.activities;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.app.NotificationManagerCompat;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.hybrid_framework.ui.HybridNavigationEntriesProvider;
import com.disney.wdpro.park.R;
import com.disney.wdpro.park.databinding.ActivityGeneralSettingBinding;
import com.disney.wdpro.park.manager.MyCenterUserInfoManager;
import com.disney.wdpro.park.model.UpdatePushStatusRequest;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.profile_ui.model.LoginAccountManager;
import com.disney.wdpro.service.model.UserBaseInfoResponse;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.GeneralSetting;
import com.disney.wdpro.support.acp.model.PersonalizedRecommendation;
import com.disney.wdpro.support.databinding.IncludeTitlebarLeftImageCenterTextBinding;
import com.disney.wdpro.support.dialog.MulanBanner;
import com.disney.wdpro.support.dialog.MulanStyleDialog;
import com.disney.wdpro.support.permission.Permission;
import com.disney.wdpro.support.permission.PermissionUtils;
import com.disney.wdpro.support.permission.checker.DoubleChecker;
import com.disney.wdpro.support.permission.checker.PermissionChecker;
import com.disney.wdpro.support.permission.checker.StandardChecker;
import com.disney.wdpro.support.util.AndroidVersionUtil;
import com.disney.wdpro.support.util.FastClick;
import com.disney.wdpro.support.util.JumpPermissionManager;
import com.disney.wdpro.support.views.GeneraItemLayout;
import com.fort.andjni.JniLib0;
import com.mobile.auth.gatewayauth.Constant;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u0000 [2\u00020\u0001:\u0002[\\B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u000105H\u0014J\b\u00106\u001a\u000203H\u0002J\u0018\u00107\u001a\u0002032\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020-H\u0002J\b\u0010;\u001a\u000203H\u0002J\"\u0010<\u001a\u0002032\u0006\u0010=\u001a\u00020-2\u0006\u0010>\u001a\u00020-2\b\u0010?\u001a\u0004\u0018\u00010@H\u0014J\u0010\u0010A\u001a\u0002032\u0006\u0010B\u001a\u00020CH\u0007J\u0010\u0010D\u001a\u0002032\u0006\u0010B\u001a\u00020EH\u0007J\b\u0010F\u001a\u000203H\u0014J6\u0010G\u001a\u0002032\u0006\u0010H\u001a\u00020I2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020L0K2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020N2\u0006\u0010P\u001a\u00020NH\u0002J+\u0010Q\u001a\u0002032\b\u0010R\u001a\u0004\u0018\u00010-2\b\u0010S\u001a\u0004\u0018\u00010-2\b\u0010T\u001a\u0004\u0018\u00010NH\u0002¢\u0006\u0002\u0010UJ\u0010\u0010V\u001a\u00020-2\u0006\u0010W\u001a\u00020NH\u0002J\u001c\u0010X\u001a\u0002032\b\u0010Y\u001a\u0004\u0018\u00010L2\b\u0010Z\u001a\u0004\u0018\u00010LH\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u000e\u0010(\u001a\u00020)X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020-X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020-X\u0082D¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000¨\u0006]"}, d2 = {"Lcom/disney/wdpro/park/activities/AppGeneralSettingActivity;", "Lcom/disney/wdpro/commons/BaseActivity;", "<init>", "()V", "profileManager", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "getProfileManager", "()Lcom/disney/wdpro/profile_ui/manager/ProfileManager;", "setProfileManager", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager;)V", "time", "Lcom/disney/wdpro/commons/Time;", "getTime", "()Lcom/disney/wdpro/commons/Time;", "setTime", "(Lcom/disney/wdpro/commons/Time;)V", "myCenterUserInfoManager", "Lcom/disney/wdpro/park/manager/MyCenterUserInfoManager;", "getMyCenterUserInfoManager", "()Lcom/disney/wdpro/park/manager/MyCenterUserInfoManager;", "setMyCenterUserInfoManager", "(Lcom/disney/wdpro/park/manager/MyCenterUserInfoManager;)V", "hybridNavigationEntriesProvider", "Lcom/disney/wdpro/hybrid_framework/ui/HybridNavigationEntriesProvider;", "getHybridNavigationEntriesProvider", "()Lcom/disney/wdpro/hybrid_framework/ui/HybridNavigationEntriesProvider;", "setHybridNavigationEntriesProvider", "(Lcom/disney/wdpro/hybrid_framework/ui/HybridNavigationEntriesProvider;)V", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "loginAccountManager", "Lcom/disney/wdpro/profile_ui/model/LoginAccountManager;", "getLoginAccountManager", "()Lcom/disney/wdpro/profile_ui/model/LoginAccountManager;", "setLoginAccountManager", "(Lcom/disney/wdpro/profile_ui/model/LoginAccountManager;)V", "viewBinding", "Lcom/disney/wdpro/park/databinding/ActivityGeneralSettingBinding;", "includeBinding", "Lcom/disney/wdpro/support/databinding/IncludeTitlebarLeftImageCenterTextBinding;", "notificationStatusChange", "", "delayTime", "fastClickTime", "permissionChecker", "Lcom/disney/wdpro/support/permission/checker/PermissionChecker;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initData", "onSwitchViewClick", "switch", "Landroidx/appcompat/widget/SwitchCompat;", "switchViewType", "initAcpConfig", "onActivityResult", Constant.LOGIN_ACTIVITY_REQUEST_CODE, com.unionpay.tsmservice.mini.data.Constant.KEY_RESULT_CODE, "data", "Landroid/content/Intent;", "updatePushStatus", "event", "Lcom/disney/wdpro/park/manager/MyCenterUserInfoManager$UpdatePushStatusEvent;", "onUserBaseInfo", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$UserBaseInfoEvent;", "onResume", "checkAndShowPermissionStatus", "itemLayout", "Lcom/disney/wdpro/support/views/GeneraItemLayout;", "permissions", "", "", "isNotification", "", "isLocation", "isImages", "initNotificationSwitch", "userDisneyOptIn", "userWaltDisneyOptIn", "userDisneyRecommendOptIn", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getCheckStatusInt", "status", "showMulanDialog", "title", "message", "Companion", "NotificationStatusChange", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppGeneralSettingActivity extends BaseActivity {
    public static final int CLICK_DISNEY_RECOMMEND_SWITCH = 3;
    public static final int CLICK_SHANGHAI_DISNEY_SWITCH = 1;
    public static final int CLICK_WALT_DISNEY_SWITCH = 2;

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public HybridNavigationEntriesProvider hybridNavigationEntriesProvider;
    private IncludeTitlebarLeftImageCenterTextBinding includeBinding;

    @Inject
    public LoginAccountManager loginAccountManager;

    @Inject
    public MyCenterUserInfoManager myCenterUserInfoManager;
    private PermissionChecker permissionChecker;

    @Inject
    public ProfileManager profileManager;

    @Inject
    public Time time;
    private ActivityGeneralSettingBinding viewBinding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String USER_DISNEY_NOTIFICATION_INTENT_KEY = "user_disney_notification_intent_key";
    private static final String USER_WALT_DISNEY_NOTIFICATION_INTENT_KEY = "user_walt_disney_notification_intent_key";
    private static final String USER_DISNEY_RECOMMEND_NOTIFICATION_INTENT_KEY = "user_disney_recommend_notification_intent_key";
    private int notificationStatusChange = NotificationStatusChange.NO_CHANGE.getCode();
    private final int delayTime = 3000;
    private final int fastClickTime = 1000;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/park/activities/AppGeneralSettingActivity$Companion;", "", "<init>", "()V", "USER_DISNEY_NOTIFICATION_INTENT_KEY", "", "getUSER_DISNEY_NOTIFICATION_INTENT_KEY", "()Ljava/lang/String;", "USER_WALT_DISNEY_NOTIFICATION_INTENT_KEY", "getUSER_WALT_DISNEY_NOTIFICATION_INTENT_KEY", "USER_DISNEY_RECOMMEND_NOTIFICATION_INTENT_KEY", "getUSER_DISNEY_RECOMMEND_NOTIFICATION_INTENT_KEY", "CLICK_SHANGHAI_DISNEY_SWITCH", "", "CLICK_WALT_DISNEY_SWITCH", "CLICK_DISNEY_RECOMMEND_SWITCH", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getUSER_DISNEY_NOTIFICATION_INTENT_KEY() {
            return AppGeneralSettingActivity.USER_DISNEY_NOTIFICATION_INTENT_KEY;
        }

        public final String getUSER_DISNEY_RECOMMEND_NOTIFICATION_INTENT_KEY() {
            return AppGeneralSettingActivity.USER_DISNEY_RECOMMEND_NOTIFICATION_INTENT_KEY;
        }

        public final String getUSER_WALT_DISNEY_NOTIFICATION_INTENT_KEY() {
            return AppGeneralSettingActivity.USER_WALT_DISNEY_NOTIFICATION_INTENT_KEY;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/park/activities/AppGeneralSettingActivity$NotificationStatusChange;", "", "code", "", "<init>", "(Ljava/lang/String;II)V", "NO_CHANGE", "CHANGE_SHANG_HAI_DISNEY", "CHANGE_WALT_DISNEY", "CHANGE_DISNEY_RECOMMEND", "getCode", "park-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum NotificationStatusChange {
        NO_CHANGE(0),
        CHANGE_SHANG_HAI_DISNEY(1),
        CHANGE_WALT_DISNEY(2),
        CHANGE_DISNEY_RECOMMEND(3);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final int code;

        NotificationStatusChange(int i) {
            this.code = i;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkAndShowPermissionStatus(GeneraItemLayout itemLayout, List<String> permissions, boolean isNotification, boolean isLocation, boolean isImages) {
        boolean zHasPermission;
        if (isNotification) {
            zHasPermission = NotificationManagerCompat.from(this).areNotificationsEnabled();
        } else if (isLocation) {
            zHasPermission = FinderUtils.INSTANCE.hasPermission(this, permissions.get(0));
        } else if (AndroidVersionUtil.isTiramisuOrAbove() && isImages) {
            zHasPermission = PermissionUtils.imageGranted(this, new DoubleChecker());
        } else {
            PermissionChecker permissionChecker = this.permissionChecker;
            if (permissionChecker == null) {
                Intrinsics.throwUninitializedPropertyAccessException("permissionChecker");
                permissionChecker = null;
            }
            zHasPermission = permissionChecker.hasPermission((Context) this, permissions);
        }
        GeneralSetting generalSetting = getAcpUtils().getGeneralSetting();
        if (generalSetting != null) {
            if (zHasPermission) {
                if (TextUtils.isEmpty(generalSetting.getAllowed())) {
                    itemLayout.setRightText(getString(R.string.system_permission_manager_Allowed));
                    return;
                } else {
                    itemLayout.setRightText(generalSetting.getAllowed());
                    return;
                }
            }
            if (TextUtils.isEmpty(generalSetting.getGoSetting())) {
                itemLayout.setRightText(getString(R.string.system_permission_manager_go_setting));
            } else {
                itemLayout.setRightText(generalSetting.getGoSetting());
            }
        }
    }

    private final int getCheckStatusInt(boolean status) {
        return status ? 1 : 0;
    }

    private final void initAcpConfig() {
        String strReplace$default;
        GeneralSetting generalSetting = getAcpUtils().getGeneralSetting();
        if (generalSetting != null) {
            ActivityGeneralSettingBinding activityGeneralSettingBinding = null;
            if (generalSetting.getPersonalizedRecommendation() == null) {
                ActivityGeneralSettingBinding activityGeneralSettingBinding2 = this.viewBinding;
                if (activityGeneralSettingBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityGeneralSettingBinding2 = null;
                }
                activityGeneralSettingBinding2.recommendNotificationLayout.setVisibility(8);
            } else {
                PersonalizedRecommendation personalizedRecommendation = generalSetting.getPersonalizedRecommendation();
                Intrinsics.checkNotNull(personalizedRecommendation);
                if (personalizedRecommendation.getToggleOn()) {
                    ActivityGeneralSettingBinding activityGeneralSettingBinding3 = this.viewBinding;
                    if (activityGeneralSettingBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                        activityGeneralSettingBinding3 = null;
                    }
                    activityGeneralSettingBinding3.recommendNotificationLayout.setVisibility(0);
                    String description = personalizedRecommendation.getDescription();
                    String strReplace$default2 = (description == null || (strReplace$default = StringsKt.replace$default(description, "<p>", "", false, 4, (Object) null)) == null) ? null : StringsKt.replace$default(strReplace$default, "</p>", "", false, 4, (Object) null);
                    ActivityGeneralSettingBinding activityGeneralSettingBinding4 = this.viewBinding;
                    if (activityGeneralSettingBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                        activityGeneralSettingBinding4 = null;
                    }
                    activityGeneralSettingBinding4.generaItemRecommendNotification.setItemViewTextWithHtml(personalizedRecommendation.getTitle(), strReplace$default2);
                } else {
                    ActivityGeneralSettingBinding activityGeneralSettingBinding5 = this.viewBinding;
                    if (activityGeneralSettingBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                        activityGeneralSettingBinding5 = null;
                    }
                    activityGeneralSettingBinding5.recommendNotificationLayout.setVisibility(8);
                }
            }
            if (!TextUtils.isEmpty(generalSetting.getMessageNotification())) {
                ActivityGeneralSettingBinding activityGeneralSettingBinding6 = this.viewBinding;
                if (activityGeneralSettingBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityGeneralSettingBinding6 = null;
                }
                activityGeneralSettingBinding6.notificationTitleTextView.setText(generalSetting.getMessageNotification());
            }
            PersonalizedRecommendation personalizedRecommendation2 = generalSetting.getPersonalizedRecommendation();
            if (TextUtils.isEmpty(personalizedRecommendation2 != null ? personalizedRecommendation2.getPersonalization() : null)) {
                ActivityGeneralSettingBinding activityGeneralSettingBinding7 = this.viewBinding;
                if (activityGeneralSettingBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityGeneralSettingBinding7 = null;
                }
                activityGeneralSettingBinding7.recommendTitleTextView.setVisibility(8);
            }
            ActivityGeneralSettingBinding activityGeneralSettingBinding8 = this.viewBinding;
            if (activityGeneralSettingBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                activityGeneralSettingBinding8 = null;
            }
            boolean itemViewTextWithHtml = activityGeneralSettingBinding8.generaItemShangHaiDisneyNotification.setItemViewTextWithHtml(generalSetting.getShangHaiDisneyMessageTitle(), generalSetting.getShangHaiDisneyMessageDescription());
            ActivityGeneralSettingBinding activityGeneralSettingBinding9 = this.viewBinding;
            if (activityGeneralSettingBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                activityGeneralSettingBinding9 = null;
            }
            boolean itemViewTextWithHtml2 = activityGeneralSettingBinding9.generaItemWaltDisneyNotification.setItemViewTextWithHtml(generalSetting.getWaltDisneyMessageTitle(), generalSetting.getWaltDisneyMessageDescription());
            if (!itemViewTextWithHtml && !itemViewTextWithHtml2) {
                ActivityGeneralSettingBinding activityGeneralSettingBinding10 = this.viewBinding;
                if (activityGeneralSettingBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityGeneralSettingBinding10 = null;
                }
                activityGeneralSettingBinding10.notificationLayout.setVisibility(8);
            } else if (!itemViewTextWithHtml2) {
                ActivityGeneralSettingBinding activityGeneralSettingBinding11 = this.viewBinding;
                if (activityGeneralSettingBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityGeneralSettingBinding11 = null;
                }
                activityGeneralSettingBinding11.generaItemShangHaiDisneyNotification.setViewLineShowStatus(false);
            }
            if (!TextUtils.isEmpty(generalSetting.getSystemPermissionSetting())) {
                ActivityGeneralSettingBinding activityGeneralSettingBinding12 = this.viewBinding;
                if (activityGeneralSettingBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityGeneralSettingBinding12 = null;
                }
                activityGeneralSettingBinding12.permissionTitleTextView.setText(generalSetting.getSystemPermissionSetting());
            }
            ActivityGeneralSettingBinding activityGeneralSettingBinding13 = this.viewBinding;
            if (activityGeneralSettingBinding13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                activityGeneralSettingBinding13 = null;
            }
            boolean itemViewTextWithHtml3 = activityGeneralSettingBinding13.generaItemLocationPermission.setItemViewTextWithHtml(generalSetting.getLocationPermissionTitle(), generalSetting.getLocationPermissionDescription());
            ActivityGeneralSettingBinding activityGeneralSettingBinding14 = this.viewBinding;
            if (activityGeneralSettingBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                activityGeneralSettingBinding14 = null;
            }
            boolean itemViewTextWithHtml4 = activityGeneralSettingBinding14.generaItemNotificationPermission.setItemViewTextWithHtml(generalSetting.getNotificationPermissionTitle(), generalSetting.getNotificationPermissionDescription());
            ActivityGeneralSettingBinding activityGeneralSettingBinding15 = this.viewBinding;
            if (activityGeneralSettingBinding15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                activityGeneralSettingBinding15 = null;
            }
            boolean itemViewTextWithHtml5 = activityGeneralSettingBinding15.generaItemCameraPermission.setItemViewTextWithHtml(generalSetting.getCameraPermissionTitle(), generalSetting.getCameraPermissionDescription());
            ActivityGeneralSettingBinding activityGeneralSettingBinding16 = this.viewBinding;
            if (activityGeneralSettingBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                activityGeneralSettingBinding16 = null;
            }
            boolean itemViewTextWithHtml6 = activityGeneralSettingBinding16.generaItemWritePermission.setItemViewTextWithHtml(generalSetting.getPhotoAlbumPermissionTitle(), generalSetting.getPhotoAlbumPermissionDescription());
            if (!itemViewTextWithHtml3 && !itemViewTextWithHtml4 && !itemViewTextWithHtml5 && !itemViewTextWithHtml6) {
                ActivityGeneralSettingBinding activityGeneralSettingBinding17 = this.viewBinding;
                if (activityGeneralSettingBinding17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                } else {
                    activityGeneralSettingBinding = activityGeneralSettingBinding17;
                }
                activityGeneralSettingBinding.permissionLayout.setVisibility(8);
                return;
            }
            if (!itemViewTextWithHtml4 && !itemViewTextWithHtml5 && !itemViewTextWithHtml6) {
                ActivityGeneralSettingBinding activityGeneralSettingBinding18 = this.viewBinding;
                if (activityGeneralSettingBinding18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                } else {
                    activityGeneralSettingBinding = activityGeneralSettingBinding18;
                }
                activityGeneralSettingBinding.generaItemLocationPermission.setViewLineShowStatus(false);
                return;
            }
            if (!itemViewTextWithHtml5 && !itemViewTextWithHtml6) {
                ActivityGeneralSettingBinding activityGeneralSettingBinding19 = this.viewBinding;
                if (activityGeneralSettingBinding19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                } else {
                    activityGeneralSettingBinding = activityGeneralSettingBinding19;
                }
                activityGeneralSettingBinding.generaItemNotificationPermission.setViewLineShowStatus(false);
                return;
            }
            if (itemViewTextWithHtml6) {
                return;
            }
            ActivityGeneralSettingBinding activityGeneralSettingBinding20 = this.viewBinding;
            if (activityGeneralSettingBinding20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                activityGeneralSettingBinding = activityGeneralSettingBinding20;
            }
            activityGeneralSettingBinding.generaItemCameraPermission.setViewLineShowStatus(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initData() {
        initNotificationSwitch(getLoginAccountManager().getShdrMktOptInStatus(), getLoginAccountManager().getShdrMktFamilyOptInStatus(), getLoginAccountManager().getRecommendToggleStatus());
        initAcpConfig();
        ActivityGeneralSettingBinding activityGeneralSettingBinding = this.viewBinding;
        ActivityGeneralSettingBinding activityGeneralSettingBinding2 = null;
        if (activityGeneralSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityGeneralSettingBinding = null;
        }
        onSwitchViewClick(activityGeneralSettingBinding.generaItemShangHaiDisneyNotification.getRightSwitchView(), 1);
        ActivityGeneralSettingBinding activityGeneralSettingBinding3 = this.viewBinding;
        if (activityGeneralSettingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityGeneralSettingBinding3 = null;
        }
        onSwitchViewClick(activityGeneralSettingBinding3.generaItemWaltDisneyNotification.getRightSwitchView(), 2);
        ActivityGeneralSettingBinding activityGeneralSettingBinding4 = this.viewBinding;
        if (activityGeneralSettingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityGeneralSettingBinding4 = null;
        }
        onSwitchViewClick(activityGeneralSettingBinding4.generaItemRecommendNotification.getRightSwitchView(), 3);
        IncludeTitlebarLeftImageCenterTextBinding includeTitlebarLeftImageCenterTextBinding = this.includeBinding;
        if (includeTitlebarLeftImageCenterTextBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("includeBinding");
            includeTitlebarLeftImageCenterTextBinding = null;
        }
        includeTitlebarLeftImageCenterTextBinding.titleCenterTextView.setText(getString(R.string.general_setting_title));
        IncludeTitlebarLeftImageCenterTextBinding includeTitlebarLeftImageCenterTextBinding2 = this.includeBinding;
        if (includeTitlebarLeftImageCenterTextBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("includeBinding");
            includeTitlebarLeftImageCenterTextBinding2 = null;
        }
        includeTitlebarLeftImageCenterTextBinding2.titleBackImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.activities.AppGeneralSettingActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppGeneralSettingActivity.initData$lambda$0(this.f$0, view);
            }
        });
        this.permissionChecker = new StandardChecker();
        ActivityGeneralSettingBinding activityGeneralSettingBinding5 = this.viewBinding;
        if (activityGeneralSettingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityGeneralSettingBinding5 = null;
        }
        activityGeneralSettingBinding5.generaItemLocationPermission.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.activities.AppGeneralSettingActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppGeneralSettingActivity.initData$lambda$1(this.f$0, view);
            }
        });
        ActivityGeneralSettingBinding activityGeneralSettingBinding6 = this.viewBinding;
        if (activityGeneralSettingBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityGeneralSettingBinding6 = null;
        }
        activityGeneralSettingBinding6.generaItemNotificationPermission.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.activities.AppGeneralSettingActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppGeneralSettingActivity.initData$lambda$2(this.f$0, view);
            }
        });
        ActivityGeneralSettingBinding activityGeneralSettingBinding7 = this.viewBinding;
        if (activityGeneralSettingBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityGeneralSettingBinding7 = null;
        }
        activityGeneralSettingBinding7.generaItemCameraPermission.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.activities.AppGeneralSettingActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppGeneralSettingActivity.initData$lambda$3(this.f$0, view);
            }
        });
        ActivityGeneralSettingBinding activityGeneralSettingBinding8 = this.viewBinding;
        if (activityGeneralSettingBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            activityGeneralSettingBinding2 = activityGeneralSettingBinding8;
        }
        activityGeneralSettingBinding2.generaItemWritePermission.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.activities.AppGeneralSettingActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppGeneralSettingActivity.initData$lambda$4(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initData$lambda$0(AppGeneralSettingActivity appGeneralSettingActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        appGeneralSettingActivity.finish();
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initData$lambda$1(AppGeneralSettingActivity appGeneralSettingActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        JumpPermissionManager.INSTANCE.goAppDetailSetting(appGeneralSettingActivity);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initData$lambda$2(AppGeneralSettingActivity appGeneralSettingActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        JumpPermissionManager.INSTANCE.goAppDetailSetting(appGeneralSettingActivity);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initData$lambda$3(AppGeneralSettingActivity appGeneralSettingActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        JumpPermissionManager.INSTANCE.goAppDetailSetting(appGeneralSettingActivity);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void initData$lambda$4(AppGeneralSettingActivity appGeneralSettingActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        JumpPermissionManager.INSTANCE.goAppDetailSetting(appGeneralSettingActivity);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final void initNotificationSwitch(Integer userDisneyOptIn, Integer userWaltDisneyOptIn, Boolean userDisneyRecommendOptIn) {
        ActivityGeneralSettingBinding activityGeneralSettingBinding = null;
        if (userDisneyOptIn == null || userDisneyOptIn.intValue() != 1) {
            ActivityGeneralSettingBinding activityGeneralSettingBinding2 = this.viewBinding;
            if (activityGeneralSettingBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                activityGeneralSettingBinding2 = null;
            }
            activityGeneralSettingBinding2.generaItemShangHaiDisneyNotification.setRightSwitch(false);
        } else {
            ActivityGeneralSettingBinding activityGeneralSettingBinding3 = this.viewBinding;
            if (activityGeneralSettingBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                activityGeneralSettingBinding3 = null;
            }
            activityGeneralSettingBinding3.generaItemShangHaiDisneyNotification.setRightSwitch(true);
        }
        if (userWaltDisneyOptIn == null || userWaltDisneyOptIn.intValue() != 1) {
            ActivityGeneralSettingBinding activityGeneralSettingBinding4 = this.viewBinding;
            if (activityGeneralSettingBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                activityGeneralSettingBinding4 = null;
            }
            activityGeneralSettingBinding4.generaItemWaltDisneyNotification.setRightSwitch(false);
        } else {
            ActivityGeneralSettingBinding activityGeneralSettingBinding5 = this.viewBinding;
            if (activityGeneralSettingBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                activityGeneralSettingBinding5 = null;
            }
            activityGeneralSettingBinding5.generaItemWaltDisneyNotification.setRightSwitch(true);
        }
        if (userDisneyRecommendOptIn != null) {
            boolean zBooleanValue = userDisneyRecommendOptIn.booleanValue();
            ActivityGeneralSettingBinding activityGeneralSettingBinding6 = this.viewBinding;
            if (activityGeneralSettingBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                activityGeneralSettingBinding = activityGeneralSettingBinding6;
            }
            activityGeneralSettingBinding.generaItemRecommendNotification.setRightSwitch(zBooleanValue);
        }
    }

    private final void onSwitchViewClick(final SwitchCompat switchCompat, final int switchViewType) {
        switchCompat.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.activities.AppGeneralSettingActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppGeneralSettingActivity.onSwitchViewClick$lambda$6$lambda$5(this.f$0, switchCompat, switchViewType, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @SensorsDataInstrumented
    public static final void onSwitchViewClick$lambda$6$lambda$5(AppGeneralSettingActivity appGeneralSettingActivity, SwitchCompat switchCompat, int i, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (FastClick.INSTANCE.isFastClick(appGeneralSettingActivity.fastClickTime)) {
            switchCompat.setChecked(!switchCompat.isChecked());
            MulanBanner.from(TextUtils.isEmpty(appGeneralSettingActivity.getAcpUtils().getGeneralSetting().getChangeNotificationStatusFrequently()) ? appGeneralSettingActivity.getString(com.disney.wdpro.support.R.string.message_notification_change_frequently) : appGeneralSettingActivity.getAcpUtils().getGeneralSetting().getChangeNotificationStatusFrequently(), appGeneralSettingActivity.getLocalClassName(), appGeneralSettingActivity).setAutoCancelTime(appGeneralSettingActivity.delayTime).show();
        } else {
            ActivityGeneralSettingBinding activityGeneralSettingBinding = null;
            if (!appGeneralSettingActivity.isUserLoggedIn()) {
                switchCompat.setChecked(!switchCompat.isChecked());
                appGeneralSettingActivity.navigator.navigateTo((NavigationEntry) appGeneralSettingActivity.getHybridNavigationEntriesProvider().getHybridLoginNavigationEntry(null));
            } else if (i == 1) {
                appGeneralSettingActivity.notificationStatusChange = NotificationStatusChange.CHANGE_SHANG_HAI_DISNEY.getCode();
                MyCenterUserInfoManager myCenterUserInfoManager = appGeneralSettingActivity.getMyCenterUserInfoManager();
                int checkStatusInt = appGeneralSettingActivity.getCheckStatusInt(switchCompat.isChecked());
                ActivityGeneralSettingBinding activityGeneralSettingBinding2 = appGeneralSettingActivity.viewBinding;
                if (activityGeneralSettingBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityGeneralSettingBinding2 = null;
                }
                int checkStatusInt2 = appGeneralSettingActivity.getCheckStatusInt(activityGeneralSettingBinding2.generaItemWaltDisneyNotification.getRightSwitchView().isChecked());
                ActivityGeneralSettingBinding activityGeneralSettingBinding3 = appGeneralSettingActivity.viewBinding;
                if (activityGeneralSettingBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                } else {
                    activityGeneralSettingBinding = activityGeneralSettingBinding3;
                }
                myCenterUserInfoManager.updatePushStatus(new UpdatePushStatusRequest(checkStatusInt, checkStatusInt2, activityGeneralSettingBinding.generaItemRecommendNotification.getRightSwitchView().isChecked(), null, null, 24, null));
            } else if (i == 2) {
                appGeneralSettingActivity.notificationStatusChange = NotificationStatusChange.CHANGE_WALT_DISNEY.getCode();
                MyCenterUserInfoManager myCenterUserInfoManager2 = appGeneralSettingActivity.getMyCenterUserInfoManager();
                ActivityGeneralSettingBinding activityGeneralSettingBinding4 = appGeneralSettingActivity.viewBinding;
                if (activityGeneralSettingBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityGeneralSettingBinding4 = null;
                }
                int checkStatusInt3 = appGeneralSettingActivity.getCheckStatusInt(activityGeneralSettingBinding4.generaItemShangHaiDisneyNotification.getRightSwitchView().isChecked());
                int checkStatusInt4 = appGeneralSettingActivity.getCheckStatusInt(switchCompat.isChecked());
                ActivityGeneralSettingBinding activityGeneralSettingBinding5 = appGeneralSettingActivity.viewBinding;
                if (activityGeneralSettingBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                } else {
                    activityGeneralSettingBinding = activityGeneralSettingBinding5;
                }
                myCenterUserInfoManager2.updatePushStatus(new UpdatePushStatusRequest(checkStatusInt3, checkStatusInt4, activityGeneralSettingBinding.generaItemRecommendNotification.getRightSwitchView().isChecked(), null, null, 24, null));
            } else if (i == 3) {
                appGeneralSettingActivity.notificationStatusChange = NotificationStatusChange.CHANGE_DISNEY_RECOMMEND.getCode();
                MyCenterUserInfoManager myCenterUserInfoManager3 = appGeneralSettingActivity.getMyCenterUserInfoManager();
                ActivityGeneralSettingBinding activityGeneralSettingBinding6 = appGeneralSettingActivity.viewBinding;
                if (activityGeneralSettingBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityGeneralSettingBinding6 = null;
                }
                int checkStatusInt5 = appGeneralSettingActivity.getCheckStatusInt(activityGeneralSettingBinding6.generaItemShangHaiDisneyNotification.getRightSwitchView().isChecked());
                ActivityGeneralSettingBinding activityGeneralSettingBinding7 = appGeneralSettingActivity.viewBinding;
                if (activityGeneralSettingBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                } else {
                    activityGeneralSettingBinding = activityGeneralSettingBinding7;
                }
                myCenterUserInfoManager3.updatePushStatus(new UpdatePushStatusRequest(checkStatusInt5, appGeneralSettingActivity.getCheckStatusInt(activityGeneralSettingBinding.generaItemWaltDisneyNotification.getRightSwitchView().isChecked()), switchCompat.isChecked(), null, null, 24, null));
            }
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showMulanDialog(String title, String message) {
        if (message != null) {
            new MulanStyleDialog.Builder(this).setMulanTitle(title).setMulanMessage(message).setMulanCancelable(false).setPositiveButton(getString(R.string.settings_pop_up_confirmed)).setMulanButtonClickListener(new MulanStyleDialog.ClickButtonListener() { // from class: com.disney.wdpro.park.activities.AppGeneralSettingActivity.showMulanDialog.1
                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onCancelTextClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onNegativeButtonClick() {
                }

                @Override // com.disney.wdpro.support.dialog.MulanStyleDialog.ClickButtonListener
                public void onPositiveButtonClick() {
                }
            }).show();
        }
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final HybridNavigationEntriesProvider getHybridNavigationEntriesProvider() {
        HybridNavigationEntriesProvider hybridNavigationEntriesProvider = this.hybridNavigationEntriesProvider;
        if (hybridNavigationEntriesProvider != null) {
            return hybridNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("hybridNavigationEntriesProvider");
        return null;
    }

    public final LoginAccountManager getLoginAccountManager() {
        LoginAccountManager loginAccountManager = this.loginAccountManager;
        if (loginAccountManager != null) {
            return loginAccountManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loginAccountManager");
        return null;
    }

    public final MyCenterUserInfoManager getMyCenterUserInfoManager() {
        MyCenterUserInfoManager myCenterUserInfoManager = this.myCenterUserInfoManager;
        if (myCenterUserInfoManager != null) {
            return myCenterUserInfoManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("myCenterUserInfoManager");
        return null;
    }

    public final ProfileManager getProfileManager() {
        ProfileManager profileManager = this.profileManager;
        if (profileManager != null) {
            return profileManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileManager");
        return null;
    }

    public final Time getTime() {
        Time time = this.time;
        if (time != null) {
            return time;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Integer num;
        if (resultCode == -1 && (num = BaseActivity.REQUEST_SIGNIN) != null && requestCode == num.intValue()) {
            if (isUserLoggedIn()) {
                getProfileManager().getUserBaseInfo();
            } else {
                this.notificationStatusChange = NotificationStatusChange.NO_CHANGE.getCode();
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(AppGeneralSettingActivity.class, this, savedInstanceState, 41);
    }

    @Override // com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        ActivityGeneralSettingBinding activityGeneralSettingBinding = this.viewBinding;
        ActivityGeneralSettingBinding activityGeneralSettingBinding2 = null;
        if (activityGeneralSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityGeneralSettingBinding = null;
        }
        GeneraItemLayout generaItemLocationPermission = activityGeneralSettingBinding.generaItemLocationPermission;
        Intrinsics.checkNotNullExpressionValue(generaItemLocationPermission, "generaItemLocationPermission");
        checkAndShowPermissionStatus(generaItemLocationPermission, CollectionsKt.mutableListOf("android.permission.ACCESS_FINE_LOCATION"), false, true, false);
        ActivityGeneralSettingBinding activityGeneralSettingBinding3 = this.viewBinding;
        if (activityGeneralSettingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityGeneralSettingBinding3 = null;
        }
        GeneraItemLayout generaItemCameraPermission = activityGeneralSettingBinding3.generaItemCameraPermission;
        Intrinsics.checkNotNullExpressionValue(generaItemCameraPermission, "generaItemCameraPermission");
        checkAndShowPermissionStatus(generaItemCameraPermission, CollectionsKt.mutableListOf(Permission.CAMERA), false, false, false);
        ActivityGeneralSettingBinding activityGeneralSettingBinding4 = this.viewBinding;
        if (activityGeneralSettingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            activityGeneralSettingBinding4 = null;
        }
        GeneraItemLayout generaItemWritePermission = activityGeneralSettingBinding4.generaItemWritePermission;
        Intrinsics.checkNotNullExpressionValue(generaItemWritePermission, "generaItemWritePermission");
        checkAndShowPermissionStatus(generaItemWritePermission, CollectionsKt.mutableListOf("android.permission.WRITE_EXTERNAL_STORAGE"), false, false, true);
        ActivityGeneralSettingBinding activityGeneralSettingBinding5 = this.viewBinding;
        if (activityGeneralSettingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            activityGeneralSettingBinding2 = activityGeneralSettingBinding5;
        }
        GeneraItemLayout generaItemNotificationPermission = activityGeneralSettingBinding2.generaItemNotificationPermission;
        Intrinsics.checkNotNullExpressionValue(generaItemNotificationPermission, "generaItemNotificationPermission");
        checkAndShowPermissionStatus(generaItemNotificationPermission, new ArrayList(), true, false, false);
    }

    @Subscribe
    public final void onUserBaseInfo(ProfileManager.UserBaseInfoEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.isSuccess()) {
            UserBaseInfoResponse.UserBaseInfoData payload = event.getPayload();
            initNotificationSwitch(Integer.valueOf(payload.getShdrMktOptIn()), Integer.valueOf(payload.getShdrMktFamilyOptIn()), Boolean.valueOf(payload.isPersonalizedOptIn()));
        }
    }

    public final void setAcpUtils(ACPUtils aCPUtils) {
        Intrinsics.checkNotNullParameter(aCPUtils, "<set-?>");
        this.acpUtils = aCPUtils;
    }

    public final void setHybridNavigationEntriesProvider(HybridNavigationEntriesProvider hybridNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(hybridNavigationEntriesProvider, "<set-?>");
        this.hybridNavigationEntriesProvider = hybridNavigationEntriesProvider;
    }

    public final void setLoginAccountManager(LoginAccountManager loginAccountManager) {
        Intrinsics.checkNotNullParameter(loginAccountManager, "<set-?>");
        this.loginAccountManager = loginAccountManager;
    }

    public final void setMyCenterUserInfoManager(MyCenterUserInfoManager myCenterUserInfoManager) {
        Intrinsics.checkNotNullParameter(myCenterUserInfoManager, "<set-?>");
        this.myCenterUserInfoManager = myCenterUserInfoManager;
    }

    public final void setProfileManager(ProfileManager profileManager) {
        Intrinsics.checkNotNullParameter(profileManager, "<set-?>");
        this.profileManager = profileManager;
    }

    public final void setTime(Time time) {
        Intrinsics.checkNotNullParameter(time, "<set-?>");
        this.time = time;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void updatePushStatus(MyCenterUserInfoManager.UpdatePushStatusEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ActivityGeneralSettingBinding activityGeneralSettingBinding = null;
        if (!event.isSuccess()) {
            if (this.notificationStatusChange == NotificationStatusChange.CHANGE_SHANG_HAI_DISNEY.getCode()) {
                ActivityGeneralSettingBinding activityGeneralSettingBinding2 = this.viewBinding;
                if (activityGeneralSettingBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityGeneralSettingBinding2 = null;
                }
                GeneraItemLayout generaItemLayout = activityGeneralSettingBinding2.generaItemShangHaiDisneyNotification;
                ActivityGeneralSettingBinding activityGeneralSettingBinding3 = this.viewBinding;
                if (activityGeneralSettingBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityGeneralSettingBinding3 = null;
                }
                generaItemLayout.setRightSwitch(!activityGeneralSettingBinding3.generaItemShangHaiDisneyNotification.getRightSwitchView().isChecked());
            }
            if (this.notificationStatusChange == NotificationStatusChange.CHANGE_WALT_DISNEY.getCode()) {
                ActivityGeneralSettingBinding activityGeneralSettingBinding4 = this.viewBinding;
                if (activityGeneralSettingBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityGeneralSettingBinding4 = null;
                }
                GeneraItemLayout generaItemLayout2 = activityGeneralSettingBinding4.generaItemWaltDisneyNotification;
                ActivityGeneralSettingBinding activityGeneralSettingBinding5 = this.viewBinding;
                if (activityGeneralSettingBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityGeneralSettingBinding5 = null;
                }
                generaItemLayout2.setRightSwitch(!activityGeneralSettingBinding5.generaItemWaltDisneyNotification.getRightSwitchView().isChecked());
            }
            if (this.notificationStatusChange == NotificationStatusChange.CHANGE_DISNEY_RECOMMEND.getCode()) {
                ActivityGeneralSettingBinding activityGeneralSettingBinding6 = this.viewBinding;
                if (activityGeneralSettingBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    activityGeneralSettingBinding6 = null;
                }
                boolean z = !activityGeneralSettingBinding6.generaItemRecommendNotification.getRightSwitchView().isChecked();
                ActivityGeneralSettingBinding activityGeneralSettingBinding7 = this.viewBinding;
                if (activityGeneralSettingBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                } else {
                    activityGeneralSettingBinding = activityGeneralSettingBinding7;
                }
                activityGeneralSettingBinding.generaItemRecommendNotification.setRightSwitch(z);
                getLoginAccountManager().updateRecommendToggleStatus(Boolean.valueOf(z));
            }
            MulanBanner.from(TextUtils.isEmpty(getAcpUtils().getGeneralSetting().getChangeNotificationStatusFailed()) ? getString(com.disney.wdpro.support.R.string.message_notification_change_failed) : getAcpUtils().getGeneralSetting().getChangeNotificationStatusFailed(), getLocalClassName(), this).setAutoCancelTime(this.delayTime).show();
        } else if (this.notificationStatusChange == NotificationStatusChange.CHANGE_DISNEY_RECOMMEND.getCode()) {
            ActivityGeneralSettingBinding activityGeneralSettingBinding8 = this.viewBinding;
            if (activityGeneralSettingBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                activityGeneralSettingBinding = activityGeneralSettingBinding8;
            }
            boolean zIsChecked = activityGeneralSettingBinding.generaItemRecommendNotification.getRightSwitchView().isChecked();
            PersonalizedRecommendation personalizedRecommendation = getAcpUtils().getGeneralSetting().getPersonalizedRecommendation();
            if (personalizedRecommendation != null) {
                if (zIsChecked && personalizedRecommendation.getRecommendOpenedPopupToggleOn()) {
                    String recommendOpenedPopupTitle = personalizedRecommendation.getRecommendOpenedPopupTitle();
                    if (recommendOpenedPopupTitle == null) {
                        recommendOpenedPopupTitle = getString(R.string.settings_turn_on_pop_up_title);
                        Intrinsics.checkNotNullExpressionValue(recommendOpenedPopupTitle, "getString(...)");
                    }
                    String recommendOpenedPopupContent = personalizedRecommendation.getRecommendOpenedPopupContent();
                    if (recommendOpenedPopupContent == null) {
                        recommendOpenedPopupContent = getString(R.string.settings_turn_on_pop_up_content);
                        Intrinsics.checkNotNullExpressionValue(recommendOpenedPopupContent, "getString(...)");
                    }
                    showMulanDialog(recommendOpenedPopupTitle, recommendOpenedPopupContent);
                }
                if (!zIsChecked && personalizedRecommendation.getRecommendClosedPopupToggleOn()) {
                    String recommendClosedPopupTitle = personalizedRecommendation.getRecommendClosedPopupTitle();
                    if (recommendClosedPopupTitle == null) {
                        recommendClosedPopupTitle = getString(R.string.settings_turn_off_pop_up_title);
                        Intrinsics.checkNotNullExpressionValue(recommendClosedPopupTitle, "getString(...)");
                    }
                    String recommendClosedPopupContent = personalizedRecommendation.getRecommendClosedPopupContent();
                    if (recommendClosedPopupContent == null) {
                        recommendClosedPopupContent = getString(R.string.settings_turn_off_pop_up_content);
                        Intrinsics.checkNotNullExpressionValue(recommendClosedPopupContent, "getString(...)");
                    }
                    showMulanDialog(recommendClosedPopupTitle, recommendClosedPopupContent);
                }
            }
        }
        this.notificationStatusChange = NotificationStatusChange.NO_CHANGE.getCode();
    }
}
