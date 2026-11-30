package com.disney.wdpro.glimmer.ui.main;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.NotificationManagerCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.LanguageChangeManager;
import com.disney.wdpro.commons.utils.ActivityManager;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.glimmer.R$id;
import com.disney.wdpro.glimmer.R$layout;
import com.disney.wdpro.glimmer.R$string;
import com.disney.wdpro.glimmer.action.GlimmerAction;
import com.disney.wdpro.glimmer.action.GlimmerActionConstants;
import com.disney.wdpro.glimmer.action.listener.GlimmerListener;
import com.disney.wdpro.glimmer.action.model.AccessTokenCallbackData;
import com.disney.wdpro.glimmer.action.model.AccessTokenCallbackModel;
import com.disney.wdpro.glimmer.action.model.DownloadDirData;
import com.disney.wdpro.glimmer.action.model.DownloadDirModel;
import com.disney.wdpro.glimmer.action.model.GYROPositionData;
import com.disney.wdpro.glimmer.action.model.GYROPositionModel;
import com.disney.wdpro.glimmer.action.model.GetLanguageData;
import com.disney.wdpro.glimmer.action.model.GetLanguageModel;
import com.disney.wdpro.glimmer.action.model.GetNotificationStatusData;
import com.disney.wdpro.glimmer.action.model.GetNotificationStatusModel;
import com.disney.wdpro.glimmer.action.model.GetStorageData;
import com.disney.wdpro.glimmer.action.model.GetStorageModel;
import com.disney.wdpro.glimmer.action.model.GlimmerTrackingModel;
import com.disney.wdpro.glimmer.action.model.NativeBaseInfoData;
import com.disney.wdpro.glimmer.action.model.NativeBaseInfoModel;
import com.disney.wdpro.glimmer.action.model.OpenGiftData;
import com.disney.wdpro.glimmer.action.model.OpenGiftModel;
import com.disney.wdpro.glimmer.action.model.OpenUploadMemoryAuthModel;
import com.disney.wdpro.glimmer.action.model.OpenUploadMemoryAuthResultData;
import com.disney.wdpro.glimmer.action.model.OpenUploadMemoryAuthResultModel;
import com.disney.wdpro.glimmer.action.model.PicturePathData;
import com.disney.wdpro.glimmer.action.model.PicturePathModel;
import com.disney.wdpro.glimmer.action.model.ShareGlimmerDataModel;
import com.disney.wdpro.glimmer.action.model.TicketBindingData;
import com.disney.wdpro.glimmer.action.model.TicketBindingModel;
import com.disney.wdpro.glimmer.action.model.VideoBackData;
import com.disney.wdpro.glimmer.action.model.VideoBackModel;
import com.disney.wdpro.glimmer.action.model.VideoCallbackData;
import com.disney.wdpro.glimmer.action.model.VideoCallbackModel;
import com.disney.wdpro.glimmer.di.GlimmerNavigationEntriesProvider;
import com.disney.wdpro.glimmer.di.GlimmerProvider;
import com.disney.wdpro.glimmer.manager.CocosJSManager;
import com.disney.wdpro.glimmer.manager.GlimmerAcpManager;
import com.disney.wdpro.glimmer.model.GlimmerShareData;
import com.disney.wdpro.glimmer.model.GlimmerShareResponse;
import com.disney.wdpro.glimmer.service.GlimmerEnvironment;
import com.disney.wdpro.glimmer.service.GlimmerService;
import com.disney.wdpro.glimmer.ui.base.GlimmerBaseActivity;
import com.disney.wdpro.glimmer.utils.GlimmerAnalyticsUtils;
import com.disney.wdpro.glimmer.utils.GlimmerBannerManager;
import com.disney.wdpro.glimmer.utils.GlimmerShareManager;
import com.disney.wdpro.glimmer.utils.GlimmerUtils;
import com.disney.wdpro.glimmer.widget.CustomVideoPlayView;
import com.disney.wdpro.glimmer.widget.GlimmerEntryView;
import com.disney.wdpro.glimmer.widget.dialog.GlimmerWebViewDialog;
import com.disney.wdpro.glimmer.widget.share.ShareIndexCardView;
import com.disney.wdpro.glimmer.widget.share.ShareRewardCardView;
import com.disney.wdpro.glimmer.widget.share.ShareStarCardView;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.media_player_lib.player.VideoView;
import com.disney.wdpro.mstemplate.bean.Template;
import com.disney.wdpro.mstemplate.common.Constant;
import com.disney.wdpro.mstemplate.ui.template.TemplatePreviewActivity;
import com.disney.wdpro.park.analytics.ParkLibAnalyticsConstants;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.share_lib.ShareUIUtils;
import com.disney.wdpro.share_lib.entity.ShareCategoriesCode;
import com.disney.wdpro.share_lib.entity.ShareChannelCode;
import com.disney.wdpro.share_lib.entity.ShareDataModel;
import com.disney.wdpro.share_lib.entity.ShareDataType;
import com.disney.wdpro.share_lib.entity.ShareResourceType;
import com.disney.wdpro.smed_ui.service.manager.HarmonyAnalyticsValue;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.acp.ACPAPIClient;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.GlimmerIntroVideo;
import com.disney.wdpro.support.acp.model.Properties;
import com.disney.wdpro.support.permission.AndPermission;
import com.disney.wdpro.support.permission.Permission;
import com.disney.wdpro.support.permission.PermissionUtils;
import com.disney.wdpro.support.permission.action.Action;
import com.disney.wdpro.support.permission.checker.StandardChecker;
import com.disney.wdpro.support.permission.model.PermissionModel;
import com.disney.wdpro.support.permission.setting.SystemSetting;
import com.disney.wdpro.support.util.AndroidVersionUtil;
import com.disney.wdpro.support.util.NetworkStateUtils;
import com.fort.andjni.JniLib0;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.sf.ui.view.UIProperty;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 à\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002à\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\b2\u0006\u0010\r\u001a\u00020 2\u0006\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\u0005J\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\u0005J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u0014H\u0002¢\u0006\u0004\b&\u0010\u001aJ\u000f\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\u0005J\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\u0005J\u0017\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u0014H\u0002¢\u0006\u0004\b+\u0010\u001aJ\u0017\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u0014H\u0002¢\u0006\u0004\b-\u0010\u001aJ\u000f\u0010.\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010\u0005J#\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000201002\u0006\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00106\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u000104H\u0014¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\bH\u0014¢\u0006\u0004\b8\u0010\u0005J\u0019\u0010:\u001a\u00020\b2\b\u00109\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b:\u0010;J!\u0010?\u001a\u00020\b2\b\u0010=\u001a\u0004\u0018\u00010<2\u0006\u0010>\u001a\u00020\u0014H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\bH\u0016¢\u0006\u0004\bA\u0010\u0005J!\u0010D\u001a\u00020\b2\b\u0010B\u001a\u0004\u0018\u00010<2\u0006\u0010C\u001a\u00020\u0014H\u0016¢\u0006\u0004\bD\u0010@J\u0019\u0010F\u001a\u00020\b2\b\u0010E\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\b2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020\b2\u0006\u0010L\u001a\u000201H\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\bH\u0016¢\u0006\u0004\bO\u0010\u0005J\u000f\u0010P\u001a\u00020\bH\u0016¢\u0006\u0004\bP\u0010\u0005J\u000f\u0010Q\u001a\u00020\bH\u0016¢\u0006\u0004\bQ\u0010\u0005J\u000f\u0010R\u001a\u00020\bH\u0016¢\u0006\u0004\bR\u0010\u0005J\u0017\u0010S\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010W\u001a\u00020\b2\u0006\u0010V\u001a\u00020UH\u0017¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020\b2\u0006\u0010Y\u001a\u00020<H\u0016¢\u0006\u0004\bZ\u0010GJ\u0017\u0010[\u001a\u00020\b2\u0006\u0010Y\u001a\u00020<H\u0016¢\u0006\u0004\b[\u0010GJ\u000f\u0010\\\u001a\u00020\bH\u0016¢\u0006\u0004\b\\\u0010\u0005J\u000f\u0010]\u001a\u00020\bH\u0016¢\u0006\u0004\b]\u0010\u0005J\u0017\u0010_\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020^H\u0016¢\u0006\u0004\b_\u0010`J\u000f\u0010a\u001a\u00020\bH\u0016¢\u0006\u0004\ba\u0010\u0005J\u0017\u0010c\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020bH\u0016¢\u0006\u0004\bc\u0010dJ\u0019\u0010f\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bf\u0010gJ\u000f\u0010h\u001a\u00020\bH\u0014¢\u0006\u0004\bh\u0010\u0005J\u0017\u0010k\u001a\u00020\b2\u0006\u0010j\u001a\u00020iH\u0016¢\u0006\u0004\bk\u0010lJ\u0011\u0010n\u001a\u0004\u0018\u00010mH\u0016¢\u0006\u0004\bn\u0010oJ\u000f\u0010p\u001a\u00020\bH\u0014¢\u0006\u0004\bp\u0010\u0005J\u000f\u0010q\u001a\u00020\bH\u0014¢\u0006\u0004\bq\u0010\u0005J\u000f\u0010r\u001a\u00020\u0000H\u0016¢\u0006\u0004\br\u0010sJ!\u0010w\u001a\u00020\b2\b\u0010u\u001a\u0004\u0018\u00010t2\u0006\u0010v\u001a\u000201H\u0016¢\u0006\u0004\bw\u0010xJ!\u0010{\u001a\u00020\u00142\u0006\u0010y\u001a\u0002012\b\u0010\r\u001a\u0004\u0018\u00010zH\u0016¢\u0006\u0004\b{\u0010|RE\u0010\u0080\u0001\u001a\u001e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020~0}j\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020~`\u007f8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R*\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R*\u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R*\u0010\u0095\u0001\u001a\u00030\u0094\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R*\u0010\u009c\u0001\u001a\u00030\u009b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R*\u0010£\u0001\u001a\u00030¢\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R*\u0010ª\u0001\u001a\u00030©\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R*\u0010±\u0001\u001a\u00030°\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R*\u0010¸\u0001\u001a\u00030·\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001\"\u0006\b¼\u0001\u0010½\u0001R*\u0010¿\u0001\u001a\u00030¾\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¿\u0001\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001\"\u0006\bÃ\u0001\u0010Ä\u0001R\u0017\u0010:\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b:\u0010Å\u0001R\u0019\u0010Æ\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010Å\u0001R\u0017\u0010O\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bO\u0010Å\u0001R\u001c\u0010È\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u0019\u0010Ê\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÊ\u0001\u0010Å\u0001R\u0017\u0010>\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b>\u0010Å\u0001R\u0019\u0010Ë\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Å\u0001R\u001a\u0010Í\u0001\u001a\u00030Ì\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u001a\u0010Ð\u0001\u001a\u00030Ï\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u0019\u0010Ò\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u001a\u0010Õ\u0001\u001a\u00030Ô\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u0019\u0010×\u0001\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R'\u0010Û\u0001\u001a\u0012\u0012\r\u0012\u000b Ú\u0001*\u0004\u0018\u00010H0H0Ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R'\u0010Ý\u0001\u001a\u0012\u0012\r\u0012\u000b Ú\u0001*\u0004\u0018\u00010H0H0Ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010Ü\u0001R'\u0010Þ\u0001\u001a\u0012\u0012\r\u0012\u000b Ú\u0001*\u0004\u0018\u00010H0H0Ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010Ü\u0001R'\u0010ß\u0001\u001a\u0012\u0012\r\u0012\u000b Ú\u0001*\u0004\u0018\u00010H0H0Ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010Ü\u0001¨\u0006á\u0001"}, d2 = {"Lcom/disney/wdpro/glimmer/ui/main/GlimmerMainActivity;", "Lcom/disney/wdpro/glimmer/ui/base/GlimmerBaseActivity;", "Lcom/disney/wdpro/glimmer/action/listener/GlimmerListener;", "Landroid/hardware/SensorEventListener;", "<init>", "()V", "Landroid/net/Uri;", "selectedImageUri", "", "albumResultSuccess", "(Landroid/net/Uri;)V", "albumResultCancel", "Lcom/disney/wdpro/glimmer/service/GlimmerService$UserSharaPostEvent;", "event", "Lcom/disney/wdpro/glimmer/action/model/ShareGlimmerDataModel;", "model", "onSharePosterDataEvent", "(Lcom/disney/wdpro/glimmer/service/GlimmerService$UserSharaPostEvent;Lcom/disney/wdpro/glimmer/action/model/ShareGlimmerDataModel;)V", "Landroid/view/View;", "view", "", "shareGeneral", "showSharePage", "(Landroid/view/View;Z)V", "savePicture", "shareToUser", "(Z)V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/share_lib/entity/ShareDataModel;", "buildShareDataModel", "(Landroid/content/Context;Landroid/view/View;Z)Lcom/disney/wdpro/share_lib/entity/ShareDataModel;", "Lcom/disney/wdpro/glimmer/service/GlimmerService$UserShareEvent;", "onUserShareEvent", "(Lcom/disney/wdpro/glimmer/service/GlimmerService$UserShareEvent;Z)V", "checkAlbumPermission", "openAlbum", "isOpen", "onSwitchSensor", "initLoadView", "initVideoView", "videoBackLogic", ParkLibAnalyticsConstants.SKIP, "videoCallBack", "back", "videoBack", "closeVideoView", "uri", "Lkotlin/Pair;", "", "getImageDimensions", "(Landroid/net/Uri;)Lkotlin/Pair;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "initView", "switch", "changeGYROStatus", "(Ljava/lang/Boolean;)V", "", "url", "needControl", "playVideo", "(Ljava/lang/String;Z)V", "appLanguageCallback", "businessCode", "tokenExpiredType", "navigateToLoginPageWithBusinessCode", "accessToken", "accessTokenCallback", "(Ljava/lang/String;)V", "Landroid/content/Intent;", "intent", "launchActivity", "(Landroid/content/Intent;)V", "id", "navigateToSystemAlbum", "(I)V", "cocosEngineCompleted", "nativeBaseInfo", "backToLandingPage", "removeLandingPage", "prepareShareActivities", "(Lcom/disney/wdpro/glimmer/action/model/ShareGlimmerDataModel;)V", "Lcom/disney/wdpro/mstemplate/bean/Template;", "template", "navigateToVideoTemplate", "(Lcom/disney/wdpro/mstemplate/bean/Template;)V", ConfigurationName.KEY, "transferStorageData", "transferStorageDataAndRemove", Constants.LOGOUT, "fetchNotificationStatus", "Lcom/disney/wdpro/glimmer/action/model/OpenUploadMemoryAuthModel;", "openUploadMemoryAuthDialog", "(Lcom/disney/wdpro/glimmer/action/model/OpenUploadMemoryAuthModel;)V", "fetchDownloadDir", "Lcom/disney/wdpro/glimmer/action/model/GlimmerTrackingModel;", "onGlimmerTracking", "(Lcom/disney/wdpro/glimmer/action/model/GlimmerTrackingModel;)V", "Landroid/hardware/SensorEvent;", "onSensorChanged", "(Landroid/hardware/SensorEvent;)V", "onResume", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Landroid/content/res/Resources;", "getResources", "()Landroid/content/res/Resources;", "onPause", "onDestroy", "getGlimmerActivity", "()Lcom/disney/wdpro/glimmer/ui/main/GlimmerMainActivity;", "Landroid/hardware/Sensor;", "sensor", "accuracy", "onAccuracyChanged", "(Landroid/hardware/Sensor;I)V", "keyCode", "Landroid/view/KeyEvent;", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "Ljava/util/HashMap;", "Lcom/disney/wdpro/glimmer/action/GlimmerAction;", "Lkotlin/collections/HashMap;", "actionMap", "Ljava/util/HashMap;", "getActionMap", "()Ljava/util/HashMap;", "setActionMap", "(Ljava/util/HashMap;)V", "Lcom/disney/wdpro/glimmer/manager/CocosJSManager;", "cocosJSManager", "Lcom/disney/wdpro/glimmer/manager/CocosJSManager;", "getCocosJSManager", "()Lcom/disney/wdpro/glimmer/manager/CocosJSManager;", "setCocosJSManager", "(Lcom/disney/wdpro/glimmer/manager/CocosJSManager;)V", "Lcom/disney/wdpro/glimmer/di/GlimmerNavigationEntriesProvider;", "navigationEntriesProvider", "Lcom/disney/wdpro/glimmer/di/GlimmerNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/glimmer/di/GlimmerNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/glimmer/di/GlimmerNavigationEntriesProvider;)V", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "getAuthenticationManager", "()Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "setAuthenticationManager", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/disney/wdpro/support/acp/ACPUtils;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "getAcpUtils", "()Lcom/disney/wdpro/support/acp/ACPUtils;", "setAcpUtils", "(Lcom/disney/wdpro/support/acp/ACPUtils;)V", "Lcom/disney/wdpro/glimmer/di/GlimmerProvider;", "glimmerProvider", "Lcom/disney/wdpro/glimmer/di/GlimmerProvider;", "getGlimmerProvider", "()Lcom/disney/wdpro/glimmer/di/GlimmerProvider;", "setGlimmerProvider", "(Lcom/disney/wdpro/glimmer/di/GlimmerProvider;)V", "Lcom/disney/wdpro/glimmer/service/GlimmerService;", "glimmerService", "Lcom/disney/wdpro/glimmer/service/GlimmerService;", "getGlimmerService", "()Lcom/disney/wdpro/glimmer/service/GlimmerService;", "setGlimmerService", "(Lcom/disney/wdpro/glimmer/service/GlimmerService;)V", "Lcom/disney/wdpro/support/acp/ACPAPIClient;", "acpapiClient", "Lcom/disney/wdpro/support/acp/ACPAPIClient;", "getAcpapiClient", "()Lcom/disney/wdpro/support/acp/ACPAPIClient;", "setAcpapiClient", "(Lcom/disney/wdpro/support/acp/ACPAPIClient;)V", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "setAnalyticsHelper", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "Lcom/disney/wdpro/glimmer/service/GlimmerEnvironment;", "glimmerEnvironment", "Lcom/disney/wdpro/glimmer/service/GlimmerEnvironment;", "getGlimmerEnvironment", "()Lcom/disney/wdpro/glimmer/service/GlimmerEnvironment;", "setGlimmerEnvironment", "(Lcom/disney/wdpro/glimmer/service/GlimmerEnvironment;)V", "Z", "isFirst", "Lcom/disney/wdpro/glimmer/widget/GlimmerEntryView;", "glimmerEntryView", "Lcom/disney/wdpro/glimmer/widget/GlimmerEntryView;", "killStatusSet", "shareSuccess", "Lcom/disney/wdpro/glimmer/widget/CustomVideoPlayView;", "customVideoView", "Lcom/disney/wdpro/glimmer/widget/CustomVideoPlayView;", "Lcom/disney/wdpro/support/permission/setting/SystemSetting;", "systemSetting", "Lcom/disney/wdpro/support/permission/setting/SystemSetting;", "loadingLayout", "Landroid/view/View;", "Lcom/disney/wdpro/glimmer/widget/dialog/GlimmerWebViewDialog;", "webViewDialog", "Lcom/disney/wdpro/glimmer/widget/dialog/GlimmerWebViewDialog;", "pictureId", "I", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "loginResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "albumResultLauncher", "videoTemplateLauncher", "ticketBindingLauncher", "Companion", "glimmer-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class GlimmerMainActivity extends GlimmerBaseActivity implements GlimmerListener, SensorEventListener {

    @Inject
    public ACPUtils acpUtils;

    @Inject
    public ACPAPIClient acpapiClient;

    @Inject
    public HashMap<String, GlimmerAction> actionMap;
    private final ActivityResultLauncher albumResultLauncher;

    @Inject
    public AnalyticsHelper analyticsHelper;

    @Inject
    public AuthenticationManager authenticationManager;
    private boolean changeGYROStatus;
    private boolean cocosEngineCompleted;

    @Inject
    public CocosJSManager cocosJSManager;
    private CustomVideoPlayView customVideoView;
    private GlimmerEntryView glimmerEntryView;

    @Inject
    public GlimmerEnvironment glimmerEnvironment;

    @Inject
    public GlimmerProvider glimmerProvider;

    @Inject
    public GlimmerService glimmerService;
    private boolean killStatusSet;
    private View loadingLayout;
    private final ActivityResultLauncher loginResultLauncher;

    @Inject
    public GlimmerNavigationEntriesProvider navigationEntriesProvider;
    private boolean needControl;
    private boolean shareSuccess;
    private SystemSetting systemSetting;
    private final ActivityResultLauncher ticketBindingLauncher;
    private final ActivityResultLauncher videoTemplateLauncher;
    private GlimmerWebViewDialog webViewDialog;
    private boolean isFirst = true;
    private int pictureId = -1;

    /* JADX INFO: renamed from: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$onUserShareEvent$1, reason: invalid class name and case insensitive filesystem */
    static final class C03651 extends SuspendLambda implements Function2 {
        int label;

        C03651(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GlimmerMainActivity.this.new C03651(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GlimmerMainActivity.this.getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getNAVIGATE_TO_SHARE_C(), "");
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$playVideo$1, reason: invalid class name and case insensitive filesystem */
    static final class C03671 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $needControl;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03671(String str, boolean z, Continuation continuation) {
            super(2, continuation);
            this.$url = str;
            this.$needControl = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(GlimmerMainActivity glimmerMainActivity, boolean z) {
            View view = glimmerMainActivity.loadingLayout;
            CustomVideoPlayView customVideoPlayView = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingLayout");
                view = null;
            }
            view.setVisibility(8);
            CustomVideoPlayView customVideoPlayView2 = glimmerMainActivity.customVideoView;
            if (customVideoPlayView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
            } else {
                customVideoPlayView = customVideoPlayView2;
            }
            customVideoPlayView.showSkip();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GlimmerMainActivity.this.new C03671(this.$url, this.$needControl, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CustomVideoPlayView customVideoPlayView;
            GlimmerIntroVideo glimmerIntroVideo;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!NetworkStateUtils.INSTANCE.checkNetworkAvailable(GlimmerMainActivity.this)) {
                GlimmerBannerManager companion = GlimmerBannerManager.Companion.getInstance();
                GlimmerMainActivity glimmerMainActivity = GlimmerMainActivity.this;
                Properties glimmerContentProperties = glimmerMainActivity.getAcpUtils().getGlimmerContentProperties();
                companion.showErrorBanner(glimmerMainActivity, (glimmerContentProperties == null || (glimmerIntroVideo = glimmerContentProperties.getGlimmerIntroVideo()) == null) ? null : glimmerIntroVideo.getNetworkError());
            }
            CustomVideoPlayView customVideoPlayView2 = GlimmerMainActivity.this.customVideoView;
            if (customVideoPlayView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
                customVideoPlayView2 = null;
            }
            customVideoPlayView2.setVisibility(0);
            View view = GlimmerMainActivity.this.loadingLayout;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingLayout");
                view = null;
            }
            view.setVisibility(0);
            CustomVideoPlayView customVideoPlayView3 = GlimmerMainActivity.this.customVideoView;
            if (customVideoPlayView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
                customVideoPlayView3 = null;
            }
            customVideoPlayView3.hideSkip();
            CustomVideoPlayView customVideoPlayView4 = GlimmerMainActivity.this.customVideoView;
            if (customVideoPlayView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
                customVideoPlayView = null;
            } else {
                customVideoPlayView = customVideoPlayView4;
            }
            final GlimmerMainActivity glimmerMainActivity2 = GlimmerMainActivity.this;
            customVideoPlayView.downloadVideoAndPlay(glimmerMainActivity2, this.$url, "sky_night_video", this.$needControl, new Function1() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$playVideo$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return GlimmerMainActivity.C03671.invokeSuspend$lambda$0(glimmerMainActivity2, ((Boolean) obj2).booleanValue());
                }
            });
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$prepareShareActivities$1, reason: invalid class name and case insensitive filesystem */
    static final class C03681 extends SuspendLambda implements Function2 {
        final /* synthetic */ ShareGlimmerDataModel $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03681(ShareGlimmerDataModel shareGlimmerDataModel, Continuation continuation) {
            super(2, continuation);
            this.$model = shareGlimmerDataModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GlimmerMainActivity.this.new C03681(this.$model, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            View view = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                GlimmerMainActivity$prepareShareActivities$1$event$1 glimmerMainActivity$prepareShareActivities$1$event$1 = new GlimmerMainActivity$prepareShareActivities$1$event$1(GlimmerMainActivity.this, this.$model, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, glimmerMainActivity$prepareShareActivities$1$event$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GlimmerService.UserSharaPostEvent userSharaPostEvent = (GlimmerService.UserSharaPostEvent) obj;
            View view2 = GlimmerMainActivity.this.loadingLayout;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingLayout");
            } else {
                view = view2;
            }
            view.setVisibility(8);
            GlimmerMainActivity.this.onSharePosterDataEvent(userSharaPostEvent, this.$model);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$shareToUser$1, reason: invalid class name and case insensitive filesystem */
    static final class C03691 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $savePicture;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03691(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$savePicture = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return GlimmerMainActivity.this.new C03691(this.$savePicture, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C03691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                GlimmerMainActivity$shareToUser$1$event$1 glimmerMainActivity$shareToUser$1$event$1 = new GlimmerMainActivity$shareToUser$1$event$1(GlimmerMainActivity.this, this.$savePicture, null);
                this.label = 1;
                obj = BuildersKt.withContext(io2, glimmerMainActivity$shareToUser$1$event$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GlimmerMainActivity.this.onUserShareEvent((GlimmerService.UserShareEvent) obj, this.$savePicture);
            return Unit.INSTANCE;
        }
    }

    public GlimmerMainActivity() {
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts$StartActivityForResult(), new ActivityResultCallback() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$$ExternalSyntheticLambda1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                GlimmerMainActivity.loginResultLauncher$lambda$0(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.loginResultLauncher = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts$StartActivityForResult(), new ActivityResultCallback() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$$ExternalSyntheticLambda2
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                GlimmerMainActivity.albumResultLauncher$lambda$1(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.albumResultLauncher = activityResultLauncherRegisterForActivityResult2;
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult3 = registerForActivityResult(new ActivityResultContracts$StartActivityForResult(), new ActivityResultCallback() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$$ExternalSyntheticLambda3
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                GlimmerMainActivity.videoTemplateLauncher$lambda$2(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult3, "registerForActivityResult(...)");
        this.videoTemplateLauncher = activityResultLauncherRegisterForActivityResult3;
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult4 = registerForActivityResult(new ActivityResultContracts$StartActivityForResult(), new ActivityResultCallback() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$$ExternalSyntheticLambda4
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                GlimmerMainActivity.ticketBindingLauncher$lambda$4(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult4, "registerForActivityResult(...)");
        this.ticketBindingLauncher = activityResultLauncherRegisterForActivityResult4;
    }

    private final void albumResultCancel() {
        PicturePathModel picturePathModel = new PicturePathModel(new PicturePathData(0, null, 0, 0));
        picturePathModel.setResultCode(1001);
        getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getNAVIGATE_TO_SYSTEM_ALBUM_C(), picturePathModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void albumResultLauncher$lambda$1(GlimmerMainActivity glimmerMainActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            Intent data = activityResult.getData();
            glimmerMainActivity.albumResultSuccess(data != null ? data.getData() : null);
        } else if (activityResult.getResultCode() == 0) {
            glimmerMainActivity.albumResultCancel();
        }
    }

    private final void albumResultSuccess(Uri selectedImageUri) {
        if (selectedImageUri != null) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new GlimmerMainActivity$albumResultSuccess$1$1(selectedImageUri, this, null), 3, null);
        }
    }

    private final ShareDataModel buildShareDataModel(Context context, View view, final boolean shareGeneral) {
        this.shareSuccess = false;
        ShareDataModel shareDataModel = new ShareDataModel(ShareDataType.BITMAP);
        shareDataModel.setShareMenuTitle(getAcpUtils().getGlimmerShare().getShareToText());
        shareDataModel.setOnShareSuccess(new Function0() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return GlimmerMainActivity.buildShareDataModel$lambda$7(this.f$0);
            }
        });
        shareDataModel.setOnShareItemClick(new Function1() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GlimmerMainActivity.buildShareDataModel$lambda$8(this.f$0, shareGeneral, (String) obj);
            }
        });
        shareDataModel.setOnSavePictureSuccess(new Function0() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return GlimmerMainActivity.buildShareDataModel$lambda$9(this.f$0);
            }
        });
        shareDataModel.setLayoutView(view);
        shareDataModel.setShareResourceType(ShareResourceType.GLIMMER);
        shareDataModel.setChannelMethods(ShareUIUtils.getChannelMethodsForCodeStr(context, ShareCategoriesCode.Glimmer.getCode()));
        return shareDataModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildShareDataModel$lambda$7(GlimmerMainActivity glimmerMainActivity) {
        glimmerMainActivity.shareSuccess = true;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildShareDataModel$lambda$8(GlimmerMainActivity glimmerMainActivity, boolean z, String channel) {
        String str;
        Intrinsics.checkNotNullParameter(channel, "channel");
        if (Intrinsics.areEqual(channel, ShareChannelCode.WeChatMoments.getCode())) {
            str = HarmonyAnalyticsValue.CTA_SHARE_WECHAT_MOMENT;
        } else {
            str = Intrinsics.areEqual(channel, ShareChannelCode.Save.getCode()) ? "save" : ConstantsAPI.Token.WX_TOKEN_PLATFORMID_VALUE;
        }
        GlimmerAnalyticsUtils glimmerAnalyticsUtils = GlimmerAnalyticsUtils.INSTANCE;
        glimmerAnalyticsUtils.trackWithCTAClick(glimmerMainActivity.getAnalyticsHelper(), glimmerAnalyticsUtils.withCTAName(z ? glimmerAnalyticsUtils.createShareGenera() : glimmerAnalyticsUtils.createShareDraw(), str));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildShareDataModel$lambda$9(GlimmerMainActivity glimmerMainActivity) {
        glimmerMainActivity.shareSuccess = false;
        glimmerMainActivity.shareToUser(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void checkAlbumPermission() {
        String privacyAlbumAlertText = getAcpUtils().getPrivacyAlbumAlertText();
        if (privacyAlbumAlertText == null) {
            privacyAlbumAlertText = getString(R.string.album_permissions);
            Intrinsics.checkNotNullExpressionValue(privacyAlbumAlertText, "getString(...)");
        }
        String privacyAlbumAlertMessage = getAcpUtils().getPrivacyAlbumAlertMessage();
        if (privacyAlbumAlertMessage == null) {
            privacyAlbumAlertMessage = getString(R.string.album_permissions_msg);
            Intrinsics.checkNotNullExpressionValue(privacyAlbumAlertMessage, "getString(...)");
        }
        PermissionModel permissionModel = new PermissionModel(privacyAlbumAlertText, privacyAlbumAlertMessage);
        if (AndroidVersionUtil.isTiramisuOrAbove() && PermissionUtils.imageGranted(this, new StandardChecker())) {
            openAlbum();
        } else if (PermissionUtils.storageGranted(this, new StandardChecker())) {
            openAlbum();
        } else {
            AndPermission.with((Activity) this).permission(AndroidVersionUtil.isTiramisuOrAbove() ? Permission.Group.IMAGE : Permission.Group.STORAGE).setPermissionChecker(new StandardChecker()).onGranted(new Action() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$$ExternalSyntheticLambda5
                @Override // com.disney.wdpro.support.permission.action.Action
                public final void onAction(List list) {
                    this.f$0.openAlbum();
                }
            }).onDenied(new Action() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$$ExternalSyntheticLambda6
                @Override // com.disney.wdpro.support.permission.action.Action
                public final void onAction(List list) {
                    GlimmerMainActivity.checkAlbumPermission$lambda$12(this.f$0, list);
                }
            }).displayTipDialog(permissionModel).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void checkAlbumPermission$lambda$12(GlimmerMainActivity glimmerMainActivity, List list) {
        if (AndPermission.hasAlwaysDeniedPermission(glimmerMainActivity.getBaseContext(), (List<String>) list)) {
            SystemSetting systemSetting = glimmerMainActivity.systemSetting;
            if (systemSetting == null) {
                Intrinsics.throwUninitializedPropertyAccessException("systemSetting");
                systemSetting = null;
            }
            String privacyAlbumAlertText = glimmerMainActivity.getAcpUtils().getPrivacyAlbumAlertText();
            if (privacyAlbumAlertText == null) {
                privacyAlbumAlertText = glimmerMainActivity.getString(R.string.album_permissions);
                Intrinsics.checkNotNullExpressionValue(privacyAlbumAlertText, "getString(...)");
            }
            String privacyAlbumAlertMessage = glimmerMainActivity.getAcpUtils().getPrivacyAlbumAlertMessage();
            if (privacyAlbumAlertMessage == null) {
                privacyAlbumAlertMessage = glimmerMainActivity.getString(R.string.album_permissions_setting);
                Intrinsics.checkNotNullExpressionValue(privacyAlbumAlertMessage, "getString(...)");
            }
            systemSetting.showSetting(privacyAlbumAlertText, privacyAlbumAlertMessage);
        }
    }

    private final void closeVideoView() {
        View view = this.loadingLayout;
        CustomVideoPlayView customVideoPlayView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingLayout");
            view = null;
        }
        view.setVisibility(8);
        CustomVideoPlayView customVideoPlayView2 = this.customVideoView;
        if (customVideoPlayView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
            customVideoPlayView2 = null;
        }
        customVideoPlayView2.cancelCurrentDownload();
        CustomVideoPlayView customVideoPlayView3 = this.customVideoView;
        if (customVideoPlayView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
            customVideoPlayView3 = null;
        }
        customVideoPlayView3.getVideoPlayerView().release();
        CustomVideoPlayView customVideoPlayView4 = this.customVideoView;
        if (customVideoPlayView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
        } else {
            customVideoPlayView = customVideoPlayView4;
        }
        customVideoPlayView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final Pair getImageDimensions(Uri uri) throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream != null) {
            try {
                NBSBitmapFactoryInstrumentation.decodeStream(inputStreamOpenInputStream, null, options);
                CloseableKt.closeFinally(inputStreamOpenInputStream, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStreamOpenInputStream, th);
                    throw th2;
                }
            }
        }
        return TuplesKt.to(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initLoadView() {
        View view = null;
        View viewInflate = LayoutInflater.from(this).inflate(R$layout.layout_loading_view, (ViewGroup) null);
        this.loadingLayout = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingLayout");
            viewInflate = null;
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewInflate.findViewById(R$id.loading_image);
        FrameLayout rootView = getRootView();
        View view2 = this.loadingLayout;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingLayout");
        } else {
            view = view2;
        }
        rootView.addView(view);
        GlimmerAcpManager glimmerAcpManagerWith = GlimmerAcpManager.Companion.with();
        ACPUtils acpUtils = getAcpUtils();
        Intrinsics.checkNotNull(appCompatImageView);
        glimmerAcpManagerWith.showLoadingView(acpUtils, appCompatImageView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initVideoView() {
        String string;
        CustomVideoPlayView customVideoPlayView = new CustomVideoPlayView(this, null, 0, 6, null);
        this.customVideoView = customVideoPlayView;
        GlimmerIntroVideo glimmerIntroVideo = getAcpUtils().getGlimmerContentProperties().getGlimmerIntroVideo();
        if (glimmerIntroVideo == null || (string = glimmerIntroVideo.getSkip()) == null) {
            string = getString(R$string.glimmer_video_skip);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        customVideoPlayView.setSkipText(string);
        CustomVideoPlayView customVideoPlayView2 = this.customVideoView;
        CustomVideoPlayView customVideoPlayView3 = null;
        if (customVideoPlayView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
            customVideoPlayView2 = null;
        }
        customVideoPlayView2.setOnButtonClickListener(new CustomVideoPlayView.OnButtonClickListener() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity.initVideoView.1
            @Override // com.disney.wdpro.glimmer.widget.CustomVideoPlayView.OnButtonClickListener
            public void onSkipClick() {
                if (!GlimmerMainActivity.this.needControl) {
                    GlimmerAnalyticsUtils glimmerAnalyticsUtils = GlimmerAnalyticsUtils.INSTANCE;
                    glimmerAnalyticsUtils.trackWithCTAClick(GlimmerMainActivity.this.getAnalyticsHelper(), glimmerAnalyticsUtils.withCTAName(glimmerAnalyticsUtils.createNightSkyVideo(), ParkLibAnalyticsConstants.SKIP));
                }
                GlimmerMainActivity.this.videoCallBack(true);
            }
        });
        CustomVideoPlayView customVideoPlayView4 = this.customVideoView;
        if (customVideoPlayView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
            customVideoPlayView4 = null;
        }
        customVideoPlayView4.getVideoPlayerView().addOnStateChangeListener(new VideoView.OnStateChangeListener() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity.initVideoView.2
            @Override // com.disney.wdpro.media_player_lib.player.VideoView.OnStateChangeListener
            public void onPlayStateChanged(int i) {
                if (i != 5 || GlimmerMainActivity.this.needControl) {
                    return;
                }
                GlimmerMainActivity.this.videoCallBack(false);
            }

            @Override // com.disney.wdpro.media_player_lib.player.VideoView.OnStateChangeListener
            public void onPlayerStateChanged(int i) {
            }
        });
        CustomVideoPlayView customVideoPlayView5 = this.customVideoView;
        if (customVideoPlayView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
            customVideoPlayView5 = null;
        }
        RelativeLayout backLayout = customVideoPlayView5.getBackLayout();
        backLayout.setVisibility(0);
        backLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GlimmerMainActivity.initVideoView$lambda$15$lambda$14(this.f$0, view);
            }
        });
        FrameLayout rootView = getRootView();
        CustomVideoPlayView customVideoPlayView6 = this.customVideoView;
        if (customVideoPlayView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
            customVideoPlayView6 = null;
        }
        rootView.addView(customVideoPlayView6);
        this.glimmerEntryView = new GlimmerEntryView(this, null, 0, 6, null);
        getRootView().addView(this.glimmerEntryView);
        CustomVideoPlayView customVideoPlayView7 = this.customVideoView;
        if (customVideoPlayView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
        } else {
            customVideoPlayView3 = customVideoPlayView7;
        }
        customVideoPlayView3.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initVideoView$lambda$15$lambda$14(GlimmerMainActivity glimmerMainActivity, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (!glimmerMainActivity.needControl) {
            GlimmerAnalyticsUtils glimmerAnalyticsUtils = GlimmerAnalyticsUtils.INSTANCE;
            glimmerAnalyticsUtils.trackWithCTAClick(glimmerMainActivity.getAnalyticsHelper(), glimmerAnalyticsUtils.withCTAName(glimmerAnalyticsUtils.createNightSkyVideo(), "back"));
        }
        View view2 = glimmerMainActivity.loadingLayout;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingLayout");
            view2 = null;
        }
        if (view2.getVisibility() == 8) {
            glimmerMainActivity.videoBackLogic();
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void loginResultLauncher$lambda$0(GlimmerMainActivity glimmerMainActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(glimmerMainActivity), null, null, new GlimmerMainActivity$loginResultLauncher$1$1(glimmerMainActivity, null), 3, null);
        } else if (activityResult.getResultCode() == 0) {
            ActivityManager.getInstance().clearTop(GlimmerMainActivity.class, false);
            glimmerMainActivity.startActivity((Intent) glimmerMainActivity.getNavigationEntriesProvider().getHybridNavigationEntry(glimmerMainActivity.getAcpUtils().getGlimmerH5Links().getKnowMoreAbout10thCelebration(), false).getTarget());
            glimmerMainActivity.accessTokenCallback("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:55:0x010e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0113  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onSharePosterDataEvent(GlimmerService.UserSharaPostEvent event, ShareGlimmerDataModel model) {
        List<? extends GlimmerShareData> data;
        View root;
        String cardName;
        if (event.isSuccess()) {
            GlimmerShareResponse glimmerShareResponse = (GlimmerShareResponse) event.getPayload();
            Boolean success = glimmerShareResponse != null ? glimmerShareResponse.getSuccess() : null;
            Intrinsics.checkNotNull(success);
            if (success.booleanValue()) {
                GlimmerShareResponse glimmerShareResponse2 = (GlimmerShareResponse) event.getPayload();
                List<? extends GlimmerShareData> data2 = glimmerShareResponse2 != null ? glimmerShareResponse2.getData() : null;
                if (data2 != null && !data2.isEmpty()) {
                    GlimmerShareResponse glimmerShareResponse3 = (GlimmerShareResponse) event.getPayload();
                    if (glimmerShareResponse3 == null || (data = glimmerShareResponse3.getData()) == null) {
                        return;
                    }
                    boolean z = false;
                    GlimmerShareData glimmerShareData = data.get(0);
                    if (glimmerShareData != null) {
                        String shareType = model.getShareType();
                        int iHashCode = shareType.hashCode();
                        if (iHashCode != -765797838) {
                            if (iHashCode != 2061072) {
                                if (iHashCode == 69808306 && shareType.equals("INDEX")) {
                                    GlimmerAnalyticsUtils glimmerAnalyticsUtils = GlimmerAnalyticsUtils.INSTANCE;
                                    glimmerAnalyticsUtils.trackWithPageView(getAnalyticsHelper(), glimmerAnalyticsUtils.createShareGenera());
                                    ShareIndexCardView shareIndexCardView = new ShareIndexCardView(this);
                                    shareIndexCardView.showData(new ShareIndexCardView.ShareIndexModel(model.getProfileName(), model.getStarName(), glimmerShareData.getImageTypeTitle1(this), glimmerShareData.getImageTypeTitle2(this), glimmerShareData.getImageTypeThumbnails(this)));
                                    root = shareIndexCardView.getBinding().getRoot();
                                    z = true;
                                }
                            } else if (shareType.equals("CARD")) {
                                GlimmerAnalyticsUtils glimmerAnalyticsUtils2 = GlimmerAnalyticsUtils.INSTANCE;
                                glimmerAnalyticsUtils2.trackWithPageView(getAnalyticsHelper(), glimmerAnalyticsUtils2.createShareDraw());
                                ShareRewardCardView shareRewardCardView = new ShareRewardCardView(this);
                                switch (model.getEntranceType()) {
                                    case "birthdayCard":
                                    case "rollingStarRewardDetail":
                                    case "gameCardDetail":
                                        cardName = getAcpUtils().getGlimmerShare().getShareMagicCardText();
                                        break;
                                    case "constellationCardDetail":
                                        cardName = getAcpUtils().getGlimmerShare().getShareConstellationCardText();
                                        break;
                                    default:
                                        cardName = model.getCardName();
                                        break;
                                }
                                shareRewardCardView.showData(new ShareRewardCardView.ShareRewardModel(model.getProfileName(), glimmerShareData.getImageTypeTitle1(this), glimmerShareData.getImageTypeTitle2(this), cardName, model.getCardName(), model.getCardImage(), glimmerShareData.getImageTypeThumbnails(this)));
                                root = shareRewardCardView.getBinding().getRoot();
                            }
                            root = new View(this);
                        } else if (shareType.equals("STAR_GROUP")) {
                            GlimmerAnalyticsUtils glimmerAnalyticsUtils3 = GlimmerAnalyticsUtils.INSTANCE;
                            glimmerAnalyticsUtils3.trackWithPageView(getAnalyticsHelper(), glimmerAnalyticsUtils3.createShareGenera());
                            ShareStarCardView shareStarCardView = new ShareStarCardView(this);
                            shareStarCardView.showData(new ShareStarCardView.ShareStarModel(model.getProfileName(), glimmerShareData.getImageTypeTitle1(this), glimmerShareData.getImageTypeTitle2(this), glimmerShareData.getImageTypeThumbnails(this), Integer.valueOf(model.getBrightStarCount())));
                            root = shareStarCardView.getBinding().getRoot();
                            z = true;
                        } else {
                            root = new View(this);
                        }
                        showSharePage(root, z);
                        return;
                    }
                    return;
                }
            }
        }
        GlimmerBannerManager.Companion.getInstance().showErrorBanner(this, getAcpUtils().getGlimmerShare().getShareFailureText());
    }

    private final void onSwitchSensor(boolean isOpen) {
        if (isOpen) {
            SensorManager sensorManager = getSensorManager();
            if (sensorManager != null) {
                sensorManager.registerListener(this, getGyroscopeSensor(), 1);
                return;
            }
            return;
        }
        SensorManager sensorManager2 = getSensorManager();
        if (sensorManager2 != null) {
            sensorManager2.unregisterListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onUserShareEvent(GlimmerService.UserShareEvent event, boolean savePicture) {
        if (!savePicture) {
            GlimmerBannerManager.Companion.getInstance().showSuccessBanner(this, getAcpUtils().getGlimmerShare().getShareSuccessText());
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C03651(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openAlbum() {
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setType("image/*");
        this.albumResultLauncher.launch(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void shareToUser(boolean savePicture) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C03691(savePicture, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void showSharePage(View view, boolean shareGeneral) {
        GlimmerShareManager.Companion.getInstance().showSharePage(this, getAcpUtils(), buildShareDataModel(this, view, shareGeneral), new ShareUIUtils.ShareUICallbackInterface() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity.showSharePage.1
            /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context, com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity] */
            @Override // com.disney.wdpro.share_lib.ShareUIUtils.ShareUICallbackInterface
            public void onLinkClick(String linkUrl) {
                Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
                ?? r2 = GlimmerMainActivity.this;
                r2.startActivity((Intent) r2.getNavigationEntriesProvider().getHybridNavigationEntry(linkUrl, true).getTarget());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ticketBindingLauncher$lambda$4(GlimmerMainActivity glimmerMainActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            glimmerMainActivity.getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getNAVIGATE_TO_BINDING_TICKETS_C(), new TicketBindingModel(new TicketBindingData("")));
        }
    }

    private final void videoBack(boolean back) {
        closeVideoView();
        getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getPLAY_VIDEO_CALLBACK(), new VideoBackModel(new VideoBackData(back)));
    }

    private final void videoBackLogic() {
        CustomVideoPlayView customVideoPlayView = this.customVideoView;
        if (customVideoPlayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
            customVideoPlayView = null;
        }
        if (customVideoPlayView.getVideoPlayerView().getCurrentPlayState() == 5) {
            videoBack(false);
        } else {
            videoBack(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void videoCallBack(boolean skip) {
        closeVideoView();
        getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getPLAY_VIDEO_CALLBACK(), new VideoCallbackModel(new VideoCallbackData(skip)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void videoTemplateLauncher$lambda$2(GlimmerMainActivity glimmerMainActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            Intent data = activityResult.getData();
            glimmerMainActivity.getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getNAVIGATE_TO_TEMPLATE_VIDEO_C(), new OpenGiftModel(new OpenGiftData(data != null ? Boolean.valueOf(data.getBooleanExtra(Constant.TEMPLATE_OPEN_GIFT, false)) : null)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void accessTokenCallback(String accessToken) {
        AccessTokenCallbackModel accessTokenCallbackModel = new AccessTokenCallbackModel(null, 1, 0 == true ? 1 : 0);
        if (accessToken == null || accessToken.length() == 0) {
            accessTokenCallbackModel.setResultCode(1001);
            accessTokenCallbackModel.setData(new AccessTokenCallbackData(""));
        } else {
            accessTokenCallbackModel.setResultCode(0);
            accessTokenCallbackModel.setData(new AccessTokenCallbackData(accessToken));
        }
        getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getGET_ACCESS_TOKEN_C(), accessTokenCallbackModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void appLanguageCallback() {
        getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getGET_LANGUAGE_C(), new GetLanguageModel(new GetLanguageData(LanguageChangeManager.INSTANCE.getAppLanguage(this))));
    }

    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void backToLandingPage() {
        GlimmerEntryView glimmerEntryView = this.glimmerEntryView;
        if (glimmerEntryView != null) {
            glimmerEntryView.backToLanding();
        }
    }

    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void changeGYROStatus(Boolean bool) {
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        this.changeGYROStatus = zBooleanValue;
        onSwitchSensor(zBooleanValue);
    }

    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void cocosEngineCompleted() {
        this.cocosEngineCompleted = true;
        GlimmerEntryView glimmerEntryView = this.glimmerEntryView;
        if (glimmerEntryView != null) {
            glimmerEntryView.handlerStarFlowLogic(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void fetchDownloadDir() {
        DownloadDirData downloadDirData = new DownloadDirData(getFilesDir().getAbsolutePath() + "/glimmer/bin");
        new File(downloadDirData.getPath()).mkdirs();
        getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getGET_DOWNLOAD_DIR_C(), new DownloadDirModel(downloadDirData));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void fetchNotificationStatus() {
        getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getGET_NOTIFICATION_STATUS_C(), new GetNotificationStatusModel(new GetNotificationStatusData(NotificationManagerCompat.from(this).areNotificationsEnabled())));
    }

    public final ACPUtils getAcpUtils() {
        ACPUtils aCPUtils = this.acpUtils;
        if (aCPUtils != null) {
            return aCPUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpUtils");
        return null;
    }

    public final ACPAPIClient getAcpapiClient() {
        ACPAPIClient aCPAPIClient = this.acpapiClient;
        if (aCPAPIClient != null) {
            return aCPAPIClient;
        }
        Intrinsics.throwUninitializedPropertyAccessException("acpapiClient");
        return null;
    }

    public final HashMap getActionMap() {
        HashMap<String, GlimmerAction> map = this.actionMap;
        if (map != null) {
            return map;
        }
        Intrinsics.throwUninitializedPropertyAccessException("actionMap");
        return null;
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        if (analyticsHelper != null) {
            return analyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    public final AuthenticationManager getAuthenticationManager() {
        AuthenticationManager authenticationManager = this.authenticationManager;
        if (authenticationManager != null) {
            return authenticationManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("authenticationManager");
        return null;
    }

    public final CocosJSManager getCocosJSManager() {
        CocosJSManager cocosJSManager = this.cocosJSManager;
        if (cocosJSManager != null) {
            return cocosJSManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cocosJSManager");
        return null;
    }

    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public GlimmerMainActivity getGlimmerActivity() {
        return this;
    }

    public final GlimmerEnvironment getGlimmerEnvironment() {
        GlimmerEnvironment glimmerEnvironment = this.glimmerEnvironment;
        if (glimmerEnvironment != null) {
            return glimmerEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glimmerEnvironment");
        return null;
    }

    public final GlimmerProvider getGlimmerProvider() {
        GlimmerProvider glimmerProvider = this.glimmerProvider;
        if (glimmerProvider != null) {
            return glimmerProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glimmerProvider");
        return null;
    }

    public final GlimmerService getGlimmerService() {
        GlimmerService glimmerService = this.glimmerService;
        if (glimmerService != null) {
            return glimmerService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glimmerService");
        return null;
    }

    public final GlimmerNavigationEntriesProvider getNavigationEntriesProvider() {
        GlimmerNavigationEntriesProvider glimmerNavigationEntriesProvider = this.navigationEntriesProvider;
        if (glimmerNavigationEntriesProvider != null) {
            return glimmerNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntriesProvider");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Resources getResources() {
        Resources resources = super/*android.content.Context*/.getResources();
        try {
            Configuration configuration = new Configuration();
            configuration.setToDefaults();
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            return resources;
        } catch (Exception e) {
            e.getMessage();
            return resources;
        }
    }

    @Override // com.disney.wdpro.glimmer.ui.base.GlimmerBaseActivity, com.cocos.lib.CocosActivity
    protected void initView() {
        super.initView();
        CocosJSManager cocosJSManager = getCocosJSManager();
        HashMap actionMap = getActionMap();
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        cocosJSManager.registerJSCallback(actionMap, this, lifecycle);
        initVideoView();
        initLoadView();
    }

    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void launchActivity(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.ticketBindingLauncher.launch(intent);
    }

    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void logout() {
        getAuthenticationManager().logout();
    }

    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void nativeBaseInfo() {
        Uri uri = Uri.parse(getGlimmerEnvironment().getZBaseV1Service());
        getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getNATIVE_BASE_INFO_C(), new NativeBaseInfoModel(new NativeBaseInfoData(GlimmerUtils.INSTANCE.getBaseEnvName(getGlimmerProvider().getCurrentEnvironment()), getAuthenticationManager().getUserSwid(), uri.getScheme() + "://" + uri.getHost())));
    }

    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void navigateToLoginPageWithBusinessCode(String businessCode, boolean tokenExpiredType) {
        Object target = getNavigationEntriesProvider().getHybridLoginNavigationEntry(businessCode).getTarget();
        Intrinsics.checkNotNullExpressionValue(target, "getTarget(...)");
        Intent intent = (Intent) target;
        intent.putExtra("com.disney.wdpro.android.mdx.guest.refresh", tokenExpiredType);
        this.loginResultLauncher.launch(intent);
    }

    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void navigateToSystemAlbum(int id) {
        this.pictureId = id;
        checkAlbumPermission();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void navigateToVideoTemplate(Template template) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intent intent = new Intent((Context) this, (Class<?>) TemplatePreviewActivity.class);
        intent.putExtra("template", template);
        this.videoTemplateLauncher.launch(intent);
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.glimmer.ui.base.GlimmerBaseActivity, com.google.androidgamesdk.GameActivity, androidx.fragment.app.FragmentActivity
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        getResources();
        super.onConfigurationChanged(newConfig);
        LanguageChangeManager.INSTANCE.updateLocale(this);
    }

    @Override // com.cocos.lib.CocosActivity, com.google.androidgamesdk.GameActivity, androidx.fragment.app.FragmentActivity
    protected void onCreate(Bundle savedInstanceState) {
        JniLib0.cV(GlimmerMainActivity.class, this, savedInstanceState, 22);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.glimmer.ui.base.GlimmerBaseActivity, com.cocos.lib.CocosActivity, com.google.androidgamesdk.GameActivity, androidx.fragment.app.FragmentActivity
    protected void onDestroy() {
        super.onDestroy();
        ActivityManager.getInstance().removeActivity(this);
        GlimmerEntryView glimmerEntryView = this.glimmerEntryView;
        if (glimmerEntryView != null) {
            glimmerEntryView.videoOnRelease();
        }
        getCocosJSManager().unregisterJSCallback();
        CustomVideoPlayView customVideoPlayView = this.customVideoView;
        CustomVideoPlayView customVideoPlayView2 = null;
        if (customVideoPlayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
            customVideoPlayView = null;
        }
        customVideoPlayView.getVideoPlayerView().release();
        CustomVideoPlayView customVideoPlayView3 = this.customVideoView;
        if (customVideoPlayView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
        } else {
            customVideoPlayView2 = customVideoPlayView3;
        }
        customVideoPlayView2.cancelCurrentDownload();
        if (this.killStatusSet) {
            getGlimmerProvider().setKillStatus(true);
        }
    }

    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void onGlimmerTracking(GlimmerTrackingModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        GlimmerAnalyticsUtils.INSTANCE.trackWithCocos(getAnalyticsHelper(), model.getEvent(), model.getData());
    }

    @Override // com.google.androidgamesdk.GameActivity
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4) {
            return super.onKeyDown(keyCode, event);
        }
        CustomVideoPlayView customVideoPlayView = this.customVideoView;
        if (customVideoPlayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
            customVideoPlayView = null;
        }
        if (customVideoPlayView.getVisibility() == 0) {
            videoBackLogic();
            return false;
        }
        getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getON_BACK_PRESSED_C(), "");
        return false;
    }

    @Override // com.disney.wdpro.glimmer.ui.base.GlimmerBaseActivity, com.cocos.lib.CocosActivity, com.google.androidgamesdk.GameActivity, androidx.fragment.app.FragmentActivity
    protected void onPause() {
        super.onPause();
        if (this.cocosEngineCompleted) {
            getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getAPP_HIDE_C(), "");
        }
        GlimmerEntryView glimmerEntryView = this.glimmerEntryView;
        if (glimmerEntryView != null) {
            glimmerEntryView.videoOnPause();
        }
        CustomVideoPlayView customVideoPlayView = this.customVideoView;
        if (customVideoPlayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
            customVideoPlayView = null;
        }
        customVideoPlayView.getVideoPlayerView().pause();
        if (this.changeGYROStatus) {
            onSwitchSensor(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.glimmer.ui.base.GlimmerBaseActivity, com.cocos.lib.CocosActivity, com.google.androidgamesdk.GameActivity, androidx.fragment.app.FragmentActivity
    protected void onResume() {
        super.onResume();
        if (this.cocosEngineCompleted) {
            getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getAPP_SHOW_C(), "");
        }
        if (this.shareSuccess) {
            this.shareSuccess = false;
            shareToUser(false);
        }
        GlimmerEntryView glimmerEntryView = this.glimmerEntryView;
        if (glimmerEntryView != null) {
            glimmerEntryView.videoOnResume();
        }
        CustomVideoPlayView customVideoPlayView = this.customVideoView;
        if (customVideoPlayView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("customVideoView");
            customVideoPlayView = null;
        }
        customVideoPlayView.getVideoPlayerView().resume();
        if (!this.isFirst && this.changeGYROStatus) {
            onSwitchSensor(true);
        }
        LanguageChangeManager.INSTANCE.updateLocale(this);
        this.isFirst = false;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent event) {
        Sensor sensor;
        if (event == null || (sensor = event.sensor) == null || sensor.getType() != 11) {
            return;
        }
        float[] fArr = event.values;
        getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getROTATE_DATE_C(), new GYROPositionModel(new GYROPositionData(fArr[3], fArr[0], fArr[1], fArr[2])));
    }

    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void openUploadMemoryAuthDialog(final OpenUploadMemoryAuthModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        GlimmerWebViewDialog glimmerWebViewDialog = new GlimmerWebViewDialog(model.getUrl());
        this.webViewDialog = glimmerWebViewDialog;
        glimmerWebViewDialog.show(getSupportFragmentManager(), "");
        GlimmerWebViewDialog glimmerWebViewDialog2 = this.webViewDialog;
        if (glimmerWebViewDialog2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webViewDialog");
            glimmerWebViewDialog2 = null;
        }
        glimmerWebViewDialog2.setOnDeepLinkResultListener(new GlimmerWebViewDialog.OnDeepLinkResultListener() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity.openUploadMemoryAuthDialog.1
            @Override // com.disney.wdpro.glimmer.widget.dialog.GlimmerWebViewDialog.OnDeepLinkResultListener
            public void onDeepLinkResult(String result) {
                Intrinsics.checkNotNullParameter(result, "result");
                GlimmerWebViewDialog glimmerWebViewDialog3 = GlimmerMainActivity.this.webViewDialog;
                if (glimmerWebViewDialog3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webViewDialog");
                    glimmerWebViewDialog3 = null;
                }
                glimmerWebViewDialog3.dismiss();
                OpenUploadMemoryAuthResultData openUploadMemoryAuthResultData = new OpenUploadMemoryAuthResultData(model.getConstellationId(), model.getPicUniqueId(), null, 4, null);
                if (!Intrinsics.areEqual(result, UIProperty.action_type_close) && Intrinsics.areEqual(result, "confirm")) {
                    openUploadMemoryAuthResultData.setAuthorize(Boolean.TRUE);
                } else {
                    openUploadMemoryAuthResultData.setAuthorize(Boolean.FALSE);
                }
                GlimmerMainActivity.this.getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getOPEN_UPLOAD_MEMORY_AUTH_C(), new OpenUploadMemoryAuthResultModel(openUploadMemoryAuthResultData));
            }
        });
    }

    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void playVideo(String url, boolean needControl) {
        this.needControl = needControl;
        if (!needControl) {
            GlimmerAnalyticsUtils glimmerAnalyticsUtils = GlimmerAnalyticsUtils.INSTANCE;
            glimmerAnalyticsUtils.trackWithPageView(getAnalyticsHelper(), glimmerAnalyticsUtils.createNightSkyVideo());
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new C03671(url, needControl, null), 2, null);
    }

    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void prepareShareActivities(ShareGlimmerDataModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        View view = this.loadingLayout;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingLayout");
            view = null;
        }
        view.setVisibility(0);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C03681(model, null), 3, null);
    }

    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void removeLandingPage() {
        GlimmerEntryView glimmerEntryView = this.glimmerEntryView;
        if (glimmerEntryView != null) {
            glimmerEntryView.videoOnRelease();
        }
        getRootView().removeView(this.glimmerEntryView);
        this.glimmerEntryView = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void transferStorageData(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getGET_STORAGE_C(), new GetStorageModel(new GetStorageData(SharedPreferenceUtility.getString(this, key, ""))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.glimmer.action.listener.GlimmerListener
    public void transferStorageDataAndRemove(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        getCocosJSManager().sendToScript(GlimmerActionConstants.INSTANCE.getGET_STORAGE_AND_REMOVE_C(), new GetStorageModel(new GetStorageData(SharedPreferenceUtility.getString(this, key, ""))));
        SharedPreferenceUtility.putString(this, key, "");
    }
}
