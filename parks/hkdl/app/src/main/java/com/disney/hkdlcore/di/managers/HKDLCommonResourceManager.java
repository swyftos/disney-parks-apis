package com.disney.hkdlcore.di.managers;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.r0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.constants.CoreConstant;
import com.disney.hkdlcore.data.datasource.LocalPreferenceDataSource;
import com.disney.hkdlcore.data.model.Collectible;
import com.disney.hkdlcore.data.model.CollectibleConfigs;
import com.disney.hkdlcore.data.model.CollectibleMetadata;
import com.disney.hkdlcore.data.model.OnePlatformUiConfigKt;
import com.disney.hkdlcore.di.HKDLCoreConfig;
import com.disney.hkdlcore.di.interfaces.HKDLCoreEnvironmentProvider;
import com.disney.hkdlcore.domain.CommonResourceUseCase;
import com.disney.hkdlcore.domain.DataResourceUseCase;
import com.disney.hkdlcore.domain.TranslationUseCase;
import com.disney.hkdlcore.domain.entity.CollectibleConfigsPath;
import com.disney.hkdlcore.domain.entity.RedemptionLocationPropertyPath;
import com.disney.hkdlcore.models.responses.AreaCode;
import com.disney.hkdlcore.models.responses.Facility;
import com.disney.hkdlcore.models.responses.FacilityFile;
import com.disney.hkdlcore.models.responses.FeatureConfig;
import com.disney.hkdlcore.networks.NetworkClient;
import com.disney.hkdlcore.utilities.LocalFileUtils;
import com.disney.hkdlcore.utilities.LocaleUtility;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.adapters.Rfc3339DateJsonAdapter;
import com.squareup.moshi.q;
import com.squareup.moshi.s;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0003\u007f\u0080\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u0018J\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u0004\u0018\u00010\"*\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u0004\u0018\u00010!2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020!H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u0004\u0018\u00010!2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b*\u0010&J\u000f\u0010+\u001a\u00020\u0014H\u0002¢\u0006\u0004\b+\u0010\u0018J\u0010\u0010-\u001a\u00020,H\u0086@¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b/\u0010.J\u001e\u00102\u001a\u00020\u00142\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u001400H\u0086@¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\u0014¢\u0006\u0004\b4\u0010\u0018J\u0013\u00107\u001a\b\u0012\u0004\u0012\u00020605¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u0004\u0018\u00010!2\u0006\u00109\u001a\u00020!¢\u0006\u0004\b:\u0010;J\r\u0010=\u001a\u00020<¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b?\u0010@J\u0015\u0010C\u001a\u00020!2\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u000f\u0010F\u001a\u0004\u0018\u00010E¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020!¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u00142\b\u0010J\u001a\u0004\u0018\u00010!¢\u0006\u0004\bK\u0010LJ\u0019\u0010N\u001a\u00020\u00142\n\b\u0002\u0010M\u001a\u0004\u0018\u00010!¢\u0006\u0004\bN\u0010LJ\u0017\u0010P\u001a\u00020\u00142\b\u0010O\u001a\u0004\u0018\u00010!¢\u0006\u0004\bP\u0010LJ#\u0010Q\u001a\u00020\u00142\b\u0010M\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010O\u001a\u0004\u0018\u00010!¢\u0006\u0004\bQ\u0010RJ\u0010\u0010S\u001a\u00020\u0014H\u0086@¢\u0006\u0004\bS\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010T\u001a\u0004\bU\u0010VR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010WR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010XR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010YR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010ZR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010[\u001a\u0004\b\\\u0010]R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010^R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010_\u001a\u0004\b`\u0010aR%\u0010e\u001a\u0010\u0012\f\u0012\n d*\u0004\u0018\u00010c0c0b8\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\be\u0010gR\"\u0010h\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010I\"\u0004\bk\u0010LR\u001c\u0010l\u001a\b\u0012\u0004\u0012\u000206058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR2\u0010p\u001a\u001e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0nj\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!`o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010r\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010t\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\"\u0010w\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020!0v8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u001b\u0010~\u001a\u00020y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}¨\u0006\u0081\u0001"}, d2 = {"Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "networkManager", "Landroid/content/Context;", "context", "Lcom/disney/hkdlcore/di/interfaces/HKDLCoreEnvironmentProvider;", "env", "Lcom/disney/hkdlcore/di/HKDLCoreConfig;", "config", "Lcom/disney/hkdlcore/domain/DataResourceUseCase;", "dataResourceUseCase", "Lcom/disney/hkdlcore/domain/TranslationUseCase;", "translationUseCase", "Lcom/disney/hkdlcore/domain/CommonResourceUseCase;", "commonResourceUseCase", "Lqm/n;", "crashHelper", "<init>", "(Lcom/disney/hkdlcore/di/managers/NetworkManager;Landroid/content/Context;Lcom/disney/hkdlcore/di/interfaces/HKDLCoreEnvironmentProvider;Lcom/disney/hkdlcore/di/HKDLCoreConfig;Lcom/disney/hkdlcore/domain/DataResourceUseCase;Lcom/disney/hkdlcore/domain/TranslationUseCase;Lcom/disney/hkdlcore/domain/CommonResourceUseCase;Lqm/n;)V", C4Constants.LogDomain.DEFAULT, "removeFiles", "(Lcom/disney/hkdlcore/domain/DataResourceUseCase;Lcom/disney/hkdlcore/domain/TranslationUseCase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadLocalFileIntoApplicationMemory", "()V", "loadRawFileIntoApplicationMemory", "loadLocalStorageIntoApplicationMemory", "loadRawFileTranslation", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$ResourcePath;", "resourcePath", C4Constants.LogDomain.DEFAULT, "getRawResourceID", "(Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$ResourcePath;)I", C4Constants.LogDomain.DEFAULT, "Ljava/util/Date;", "parseDate", "(Ljava/lang/String;)Ljava/util/Date;", "readFileFromRaw", "(Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$ResourcePath;)Ljava/lang/String;", MethodChannelParams.DATA, "writeToMemory", "(Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$ResourcePath;Ljava/lang/String;)V", "readFromFileStorage", "loadLocalStorageTranslation", C4Constants.LogDomain.DEFAULT, "isVersionUpgrade", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onVersionUpgrade", "Lkotlin/Function0;", "coreInitCompletionHandler", "checkUpdate", "(Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteData", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/models/responses/AreaCode;", "getAreaCodeList", "()Ljava/util/List;", MethodChannelParams.FACILITY_ID, "getProductIdBy", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/hkdlcore/models/responses/FeatureConfig;", "getFeatureConfig", "()Lcom/disney/hkdlcore/models/responses/FeatureConfig;", "getArFilterToCollectableIdsMapping", "()Ljava/lang/Object;", "Lcom/disney/hkdlcore/di/managers/StandardRegexKey;", "key", "getStandardRegex", "(Lcom/disney/hkdlcore/di/managers/StandardRegexKey;)Ljava/lang/String;", "Lcom/disney/hkdlcore/data/model/CollectibleConfigs;", "getCollectibleConfigs", "()Lcom/disney/hkdlcore/data/model/CollectibleConfigs;", "getUDSBaseUrl", "()Ljava/lang/String;", "storePropertyUrl", "setStorePropertyUrl", "(Ljava/lang/String;)V", "storeCode", "addStorePropertyToLocalizationMap", "templateName", "addTemplatePropertyToLocalizationMap", "setPageDynamicProperties", "(Ljava/lang/String;Ljava/lang/String;)V", "updateVersionCode", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "getNetworkManager", "()Lcom/disney/hkdlcore/di/managers/NetworkManager;", "Landroid/content/Context;", "Lcom/disney/hkdlcore/di/interfaces/HKDLCoreEnvironmentProvider;", "Lcom/disney/hkdlcore/di/HKDLCoreConfig;", "Lcom/disney/hkdlcore/domain/DataResourceUseCase;", "Lcom/disney/hkdlcore/domain/TranslationUseCase;", "getTranslationUseCase", "()Lcom/disney/hkdlcore/domain/TranslationUseCase;", "Lcom/disney/hkdlcore/domain/CommonResourceUseCase;", "Lqm/n;", "getCrashHelper", "()Lqm/n;", "Landroidx/lifecycle/r0;", "Lcom/disney/hkdlcore/di/managers/CommonResourceStatus;", "kotlin.jvm.PlatformType", "isResourceUpdated", "Landroidx/lifecycle/r0;", "()Landroidx/lifecycle/r0;", "v2ProductMobileAppListLastUpdateTime", "Ljava/lang/String;", "getV2ProductMobileAppListLastUpdateTime", "setV2ProductMobileAppListLastUpdateTime", "areaCodeList", "Ljava/util/List;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "dictFacilityIdWithProductId", "Ljava/util/HashMap;", "featureConfig", "Lcom/disney/hkdlcore/models/responses/FeatureConfig;", "arFilterToCollectableIdsMapping", "Ljava/lang/Object;", C4Constants.LogDomain.DEFAULT, "mapOfStandardRegex", "Ljava/util/Map;", "Landroid/content/SharedPreferences;", "prefs$delegate", "Lkotlin/Lazy;", "getPrefs", "()Landroid/content/SharedPreferences;", "prefs", "LegacyUDSResourcePath", "ResourcePath", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Singleton
@Instrumented
@SourceDebugExtension({"SMAP\nHKDLCommonResourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLCommonResourceManager.kt\ncom/disney/hkdlcore/di/managers/HKDLCommonResourceManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,789:1\n1#2:790\n1563#3:791\n1634#3,3:792\n1563#3:795\n1634#3,3:796\n1563#3:799\n1634#3,3:800\n1563#3:803\n1634#3,3:804\n1563#3:807\n1634#3,3:808\n1563#3:811\n1634#3,3:812\n1563#3:815\n1634#3,2:816\n1563#3:818\n1634#3,3:819\n1636#3:822\n1563#3:823\n1634#3,3:824\n1563#3:827\n1634#3,3:828\n1869#3,2:831\n1869#3,2:833\n*S KotlinDebug\n*F\n+ 1 HKDLCommonResourceManager.kt\ncom/disney/hkdlcore/di/managers/HKDLCommonResourceManager\n*L\n516#1:791\n516#1:792,3\n519#1:795\n519#1:796,3\n521#1:799\n521#1:800,3\n531#1:803\n531#1:804,3\n534#1:807\n534#1:808,3\n537#1:811\n537#1:812,3\n538#1:815\n538#1:816,2\n540#1:818\n540#1:819,3\n538#1:822\n545#1:823\n545#1:824,3\n548#1:827\n548#1:828,3\n561#1:831,2\n731#1:833,2\n*E\n"})
public final class HKDLCommonResourceManager {
    public static final int $stable = 8;
    private Object arFilterToCollectableIdsMapping;
    private List<AreaCode> areaCodeList;
    private final CommonResourceUseCase commonResourceUseCase;
    private final HKDLCoreConfig config;
    private final Context context;
    private final n crashHelper;
    private final DataResourceUseCase dataResourceUseCase;
    private HashMap<String, String> dictFacilityIdWithProductId;
    private final HKDLCoreEnvironmentProvider env;
    private FeatureConfig featureConfig;
    private final r0<CommonResourceStatus> isResourceUpdated;
    private Map<String, String> mapOfStandardRegex;
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: prefs$delegate, reason: from kotlin metadata */
    private final Lazy prefs;
    private final TranslationUseCase translationUseCase;
    private String v2ProductMobileAppListLastUpdateTime;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\f\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$LegacyUDSResourcePath;", C4Constants.LogDomain.DEFAULT, "path", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPath", "()Ljava/lang/String;", "AREACODE", "POI", "CONFIG", "AR_FILTER_ID_TO_COLLECTABLE_IDS_MAPPING", "getFileName", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public enum LegacyUDSResourcePath {
        AREACODE("/configs/localization"),
        POI("/configs/poi"),
        CONFIG("/configs/mobile/feature-config"),
        AR_FILTER_ID_TO_COLLECTABLE_IDS_MAPPING("/configs/mobile/ar-filter-id-to-collectable-ids-mapping");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String path;

        LegacyUDSResourcePath(String str) {
            this.path = str;
        }

        public static EnumEntries<LegacyUDSResourcePath> getEntries() {
            return $ENTRIES;
        }

        public final String getFileName() {
            return ResourcePath.INSTANCE.getFileNameFromString(this.path);
        }

        public final String getPath() {
            return this.path;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0010\u001a\u00020\u0003J\u0006\u0010\u0011\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0013"}, d2 = {"Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$ResourcePath;", C4Constants.LogDomain.DEFAULT, "path", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPath", "()Ljava/lang/String;", "V2_PRODUCT_MOBILE_APP", "AREACODE", "CONFIG", "FACILITY", "ONE_PLATFORM_UI_CONFIG", "COLLECTABLES_UI_CONFIGS", "STANDARD_REGEX", "AR_FILTER_ID_TO_COLLECTABLE_IDS_MAPPING", "getFileName", "getPathWithLocale", "Companion", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nHKDLCommonResourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLCommonResourceManager.kt\ncom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$ResourcePath\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,789:1\n9037#2,2:790\n9297#2,4:792\n*S KotlinDebug\n*F\n+ 1 HKDLCommonResourceManager.kt\ncom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$ResourcePath\n*L\n112#1:790,2\n112#1:792,4\n*E\n"})
    public enum ResourcePath {
        V2_PRODUCT_MOBILE_APP("/v2/products?productChannel=MOBILE_APP"),
        AREACODE("/standard/area-code"),
        CONFIG("/hkdl-mobile/feature-config"),
        FACILITY("/hkdl-mobile/facility"),
        ONE_PLATFORM_UI_CONFIG("/one-platform/ui-configs"),
        COLLECTABLES_UI_CONFIGS("/collectables/ui-configs"),
        STANDARD_REGEX("/standard/regex"),
        AR_FILTER_ID_TO_COLLECTABLE_IDS_MAPPING("/hkdl-mobile/ar-filter-id-to-collectable-ids-mapping");

        public static final String POI_LOCATION_CONFIG_PATH = "/one-platform/poi-location/%s";
        public static final String STORE_PROPERTY_PATH = "/property/ui-%s/%s_store/property";
        private static final Map<String, ResourcePath> map;
        private final String path;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u0005J\n\u0010\f\u001a\u00020\u0005*\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$ResourcePath$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "STORE_PROPERTY_PATH", C4Constants.LogDomain.DEFAULT, "POI_LOCATION_CONFIG_PATH", "map", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$ResourcePath;", "fromString", "key", "getFileNameFromString", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final ResourcePath fromString(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return (ResourcePath) ResourcePath.map.get(key);
            }

            public final String getFileNameFromString(String str) {
                Intrinsics.checkNotNullParameter(str, "<this>");
                return StringsKt.replace$default(StringsKt.replace$default(str, "/", "_", false, 4, (Object) null), "-", "_", false, 4, (Object) null);
            }

            private Companion() {
            }
        }

        static {
            ResourcePath[] resourcePathArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(resourcePathArrValues.length), 16));
            for (ResourcePath resourcePath : resourcePathArrValues) {
                linkedHashMap.put(resourcePath.path, resourcePath);
            }
            map = linkedHashMap;
        }

        ResourcePath(String str) {
            this.path = str;
        }

        public static EnumEntries<ResourcePath> getEntries() {
            return $ENTRIES;
        }

        public final String getFileName() {
            if (this != V2_PRODUCT_MOBILE_APP) {
                return StringsKt.replace$default(StringsKt.replace$default(this.path, "/", "_", false, 4, (Object) null), "-", "_", false, 4, (Object) null);
            }
            return StringsKt.replace$default(StringsKt.replace$default(this.path, "/", "_", false, 4, (Object) null), "-", "_", false, 4, (Object) null) + "_" + StringsKt.replace$default(LocaleUtility.getLocale$default(LocaleUtility.INSTANCE, null, 1, null), "-", "_", false, 4, (Object) null);
        }

        public final String getPath() {
            return this.path;
        }

        public final String getPathWithLocale() {
            if (this != V2_PRODUCT_MOBILE_APP) {
                return this.path;
            }
            return this.path + "&language=" + LocaleUtility.getLocale$default(LocaleUtility.INSTANCE, null, 1, null);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResourcePath.values().length];
            try {
                iArr[ResourcePath.AREACODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ResourcePath.FACILITY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ResourcePath.CONFIG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ResourcePath.AR_FILTER_ID_TO_COLLECTABLE_IDS_MAPPING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ResourcePath.COLLECTABLES_UI_CONFIGS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ResourcePath.STANDARD_REGEX.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.di.managers.HKDLCommonResourceManager$checkUpdate$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.di.managers.HKDLCommonResourceManager$checkUpdate$2", f = "HKDLCommonResourceManager.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $coreInitCompletionHandler;
        int label;
        final /* synthetic */ HKDLCommonResourceManager this$0;

        /* JADX INFO: renamed from: com.disney.hkdlcore.di.managers.HKDLCommonResourceManager$checkUpdate$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlin/Result;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlin/Result;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlcore.di.managers.HKDLCommonResourceManager$checkUpdate$2$1", f = "HKDLCommonResourceManager.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {342, 349}, m = "invokeSuspend", n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u240", "runningTasks", "$i$a$-runCatching-HKDLCommonResourceManager$checkUpdate$2$1$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "runningTasks", "$i$a$-runCatching-HKDLCommonResourceManager$checkUpdate$2$1$1"}, s = {"L$0", "L$2", "L$3", "I$0", "L$0", "L$2", "L$3", "I$0"}, v = 1)
        @SourceDebugExtension({"SMAP\nHKDLCommonResourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLCommonResourceManager.kt\ncom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$checkUpdate$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,789:1\n1563#2:790\n1634#2,3:791\n1563#2:794\n1634#2,3:795\n1563#2:798\n1634#2,3:799\n1563#2:802\n1634#2,3:803\n1563#2:806\n1634#2,3:807\n*S KotlinDebug\n*F\n+ 1 HKDLCommonResourceManager.kt\ncom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$checkUpdate$2$1\n*L\n290#1:790\n290#1:791,3\n298#1:794\n298#1:795,3\n298#1:798\n298#1:799,3\n306#1:802\n306#1:803,3\n306#1:806\n306#1:807,3\n*E\n"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
            int I$0;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            final /* synthetic */ HKDLCommonResourceManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(HKDLCommonResourceManager hKDLCommonResourceManager, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = hKDLCommonResourceManager;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            /* JADX WARN: Code duplicated, block: B:50:0x0201  */
            public final Object invokeSuspend(Object obj) {
                Object obj2;
                HKDLCommonResourceManager hKDLCommonResourceManager;
                Throwable th;
                Object obj3;
                HKDLCommonResourceManager hKDLCommonResourceManager2;
                int i;
                p0 p0Var;
                List list;
                HKDLCommonResourceManager hKDLCommonResourceManager3;
                p0 p0Var2 = (p0) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                try {
                    if (i2 != 0) {
                        if (i2 == 1) {
                            i = this.I$0;
                            list = (List) this.L$3;
                            p0Var = (p0) this.L$2;
                            HKDLCommonResourceManager hKDLCommonResourceManager4 = (HKDLCommonResourceManager) this.L$1;
                            ResultKt.throwOnFailure(obj);
                            hKDLCommonResourceManager2 = hKDLCommonResourceManager4;
                        } else {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            hKDLCommonResourceManager3 = (HKDLCommonResourceManager) this.L$1;
                            ResultKt.throwOnFailure(obj);
                        }
                        hKDLCommonResourceManager3.isResourceUpdated().postValue(CommonResourceStatus.success);
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        hKDLCommonResourceManager = this.this$0;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            ExceptionsKt.stackTraceToString(th);
                            hKDLCommonResourceManager.getCrashHelper().recordHandledException(new Exception(th));
                            hKDLCommonResourceManager.isResourceUpdated().postValue(CommonResourceStatus.failure);
                        }
                        try {
                            this.this$0.loadLocalFileIntoApplicationMemory();
                            obj3 = Result.constructor-impl(Unit.INSTANCE);
                        } catch (Throwable th2) {
                            Result.Companion companion = Result.Companion;
                            obj3 = Result.constructor-impl(ResultKt.createFailure(th2));
                        }
                        return Result.box-impl(obj3);
                    }
                    ResultKt.throwOnFailure(obj);
                    hKDLCommonResourceManager2 = this.this$0;
                    Result.Companion companion2 = Result.Companion;
                    hKDLCommonResourceManager2.loadLocalFileIntoApplicationMemory();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(i.b(p0Var2, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new HKDLCommonResourceManager$checkUpdate$2$1$1$1(hKDLCommonResourceManager2, null), 3, (Object) null));
                    arrayList.add(i.b(p0Var2, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new HKDLCommonResourceManager$checkUpdate$2$1$1$2(hKDLCommonResourceManager2, null), 3, (Object) null));
                    arrayList.add(i.b(p0Var2, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new HKDLCommonResourceManager$checkUpdate$2$1$1$3(hKDLCommonResourceManager2, null), 3, (Object) null));
                    arrayList.add(i.b(p0Var2, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new HKDLCommonResourceManager$checkUpdate$2$1$1$4(hKDLCommonResourceManager2, null), 3, (Object) null));
                    arrayList.add(i.b(p0Var2, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new HKDLCommonResourceManager$checkUpdate$2$1$1$5(hKDLCommonResourceManager2, null), 3, (Object) null));
                    List<String> generalPropertyPaths = hKDLCommonResourceManager2.getTranslationUseCase().getGeneralPropertyPaths();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(generalPropertyPaths, 10));
                    Iterator<T> it = generalPropertyPaths.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(i.b(p0Var2, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new HKDLCommonResourceManager$checkUpdate$2$1$1$6$1(hKDLCommonResourceManager2, (String) it.next(), null), 3, (Object) null));
                    }
                    arrayList.addAll(arrayList2);
                    EnumEntries<RedemptionLocationPropertyPath> entries = RedemptionLocationPropertyPath.getEntries();
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
                    Iterator it2 = entries.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((RedemptionLocationPropertyPath) it2.next()).getPath());
                    }
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        arrayList4.add(i.b(p0Var2, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new HKDLCommonResourceManager$checkUpdate$2$1$1$8$1(hKDLCommonResourceManager2, (String) it3.next(), null), 3, (Object) null));
                    }
                    arrayList.addAll(arrayList4);
                    EnumEntries<CollectibleConfigsPath> entries2 = CollectibleConfigsPath.getEntries();
                    ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries2, 10));
                    Iterator it4 = entries2.iterator();
                    while (it4.hasNext()) {
                        arrayList5.add(((CollectibleConfigsPath) it4.next()).getPath());
                    }
                    ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
                    Iterator it5 = arrayList5.iterator();
                    while (it5.hasNext()) {
                        arrayList6.add(i.b(p0Var2, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new HKDLCommonResourceManager$checkUpdate$2$1$1$10$1(hKDLCommonResourceManager2, (String) it5.next(), null), 3, (Object) null));
                    }
                    arrayList.addAll(arrayList6);
                    arrayList.add(i.b(p0Var2, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new HKDLCommonResourceManager$checkUpdate$2$1$1$11(hKDLCommonResourceManager2, null), 3, (Object) null));
                    arrayList.add(i.b(p0Var2, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new HKDLCommonResourceManager$checkUpdate$2$1$1$12(hKDLCommonResourceManager2, null), 3, (Object) null));
                    this.L$0 = p0Var2;
                    this.L$1 = hKDLCommonResourceManager2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(arrayList);
                    i = 0;
                    this.I$0 = 0;
                    this.label = 1;
                    if (kotlinx.coroutines.f.a(arrayList, this) != coroutine_suspended) {
                        p0Var = p0Var2;
                        list = arrayList;
                    }
                    return coroutine_suspended;
                    DataResourceUseCase dataResourceUseCase = hKDLCommonResourceManager2.dataResourceUseCase;
                    this.L$0 = p0Var2;
                    this.L$1 = hKDLCommonResourceManager2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(list);
                    this.I$0 = i;
                    this.label = 2;
                    if (dataResourceUseCase.downloadOnePlatformUIConfig(this) != coroutine_suspended) {
                        hKDLCommonResourceManager3 = hKDLCommonResourceManager2;
                        hKDLCommonResourceManager3.isResourceUpdated().postValue(CommonResourceStatus.success);
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        hKDLCommonResourceManager = this.this$0;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            ExceptionsKt.stackTraceToString(th);
                            hKDLCommonResourceManager.getCrashHelper().recordHandledException(new Exception(th));
                            hKDLCommonResourceManager.isResourceUpdated().postValue(CommonResourceStatus.failure);
                        }
                        this.this$0.loadLocalFileIntoApplicationMemory();
                        obj3 = Result.constructor-impl(Unit.INSTANCE);
                        return Result.box-impl(obj3);
                    }
                    return coroutine_suspended;
                } catch (Throwable th3) {
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th3));
                }
            }

            public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Function0<Unit> function0, HKDLCommonResourceManager hKDLCommonResourceManager, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$coreInitCompletionHandler = function0;
            this.this$0 = hKDLCommonResourceManager;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$coreInitCompletionHandler, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0VarB = g1.b();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (i.g(l0VarB, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$coreInitCompletionHandler.invoke();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.di.managers.HKDLCommonResourceManager$deleteData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.di.managers.HKDLCommonResourceManager$deleteData$1", f = "HKDLCommonResourceManager.kt", i = {}, l = {372}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.hkdlcore.di.managers.HKDLCommonResourceManager$deleteData$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlcore.di.managers.HKDLCommonResourceManager$deleteData$1$1", f = "HKDLCommonResourceManager.kt", i = {}, l = {373}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00891 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ HKDLCommonResourceManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00891(HKDLCommonResourceManager hKDLCommonResourceManager, Continuation<? super C00891> continuation) {
                super(2, continuation);
                this.this$0 = hKDLCommonResourceManager;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00891(this.this$0, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    HKDLCommonResourceManager hKDLCommonResourceManager = this.this$0;
                    DataResourceUseCase dataResourceUseCase = hKDLCommonResourceManager.dataResourceUseCase;
                    TranslationUseCase translationUseCase = this.this$0.getTranslationUseCase();
                    this.label = 1;
                    if (hKDLCommonResourceManager.removeFiles(dataResourceUseCase, translationUseCase, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HKDLCommonResourceManager.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                l0 l0VarB = g1.b();
                C00891 c00891 = new C00891(HKDLCommonResourceManager.this, null);
                this.label = 1;
                if (i.g(l0VarB, c00891, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.di.managers.HKDLCommonResourceManager$isVersionUpgrade$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.di.managers.HKDLCommonResourceManager", f = "HKDLCommonResourceManager.kt", i = {0}, l = {163}, m = "isVersionUpgrade", n = {"currentVersionName"}, s = {"L$0"}, v = 1)
    static final class C03191 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C03191(Continuation<? super C03191> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HKDLCommonResourceManager.this.isVersionUpgrade(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.di.managers.HKDLCommonResourceManager$removeFiles$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.di.managers.HKDLCommonResourceManager", f = "HKDLCommonResourceManager.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8}, l = {513, 519, 522, 531, 534, 545, 550, 562, 563}, m = "removeFiles", n = {"dataResourceUseCase", "translationUseCase", "dataResourceUseCase", "translationUseCase", "resourcePathList", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "it", "$i$f$map", "$i$f$mapTo", "$i$a$-map-HKDLCommonResourceManager$removeFiles$uiCommonList$1", "dataResourceUseCase", "translationUseCase", "resourcePathList", "uiCommonList", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "it", "$i$f$map", "$i$f$mapTo", "$i$a$-map-HKDLCommonResourceManager$removeFiles$extraResourceList$1", "dataResourceUseCase", "translationUseCase", "resourcePathList", "uiCommonList", "extraResourceList", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "it", "$i$f$map", "$i$f$mapTo", "$i$a$-map-HKDLCommonResourceManager$removeFiles$generalPropertyList$1", "dataResourceUseCase", "translationUseCase", "resourcePathList", "uiCommonList", "extraResourceList", "generalPropertyList", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "it", "$i$f$map", "$i$f$mapTo", "$i$a$-map-HKDLCommonResourceManager$removeFiles$collectibleConfigsList$1", "dataResourceUseCase", "translationUseCase", "resourcePathList", "uiCommonList", "extraResourceList", "generalPropertyList", "collectibleConfigsList", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "it", "$i$f$map", "$i$f$mapTo", "$i$a$-map-HKDLCommonResourceManager$removeFiles$redemptionList$3", "dataResourceUseCase", "translationUseCase", "resourcePathList", "uiCommonList", "extraResourceList", "generalPropertyList", "collectibleConfigsList", "redemptionList", "legacyUdsResourcePathList", "dataResourceUseCase", "translationUseCase", "resourcePathList", "uiCommonList", "extraResourceList", "generalPropertyList", "collectibleConfigsList", "redemptionList", "legacyUdsResourcePathList", "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-HKDLCommonResourceManager$removeFiles$2", "dataResourceUseCase", "translationUseCase", "resourcePathList", "uiCommonList", "extraResourceList", "generalPropertyList", "collectibleConfigsList", "redemptionList", "legacyUdsResourcePathList", "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-HKDLCommonResourceManager$removeFiles$2"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$10", "L$11", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "L$12", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "L$12", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$11", "L$12", "I$0", "I$1"}, v = 1)
    static final class C03201 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C03201(Continuation<? super C03201> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HKDLCommonResourceManager.this.removeFiles(null, null, this);
        }
    }

    @Inject
    public HKDLCommonResourceManager(NetworkManager networkManager, Context context, HKDLCoreEnvironmentProvider hKDLCoreEnvironmentProvider, HKDLCoreConfig hKDLCoreConfig, DataResourceUseCase dataResourceUseCase, TranslationUseCase translationUseCase, CommonResourceUseCase commonResourceUseCase, n nVar) {
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hKDLCoreEnvironmentProvider, "env");
        Intrinsics.checkNotNullParameter(hKDLCoreConfig, "config");
        Intrinsics.checkNotNullParameter(dataResourceUseCase, "dataResourceUseCase");
        Intrinsics.checkNotNullParameter(translationUseCase, "translationUseCase");
        Intrinsics.checkNotNullParameter(commonResourceUseCase, "commonResourceUseCase");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.networkManager = networkManager;
        this.context = context;
        this.env = hKDLCoreEnvironmentProvider;
        this.config = hKDLCoreConfig;
        this.dataResourceUseCase = dataResourceUseCase;
        this.translationUseCase = translationUseCase;
        this.commonResourceUseCase = commonResourceUseCase;
        this.crashHelper = nVar;
        this.isResourceUpdated = new r0<>(CommonResourceStatus.loading);
        this.v2ProductMobileAppListLastUpdateTime = C4Constants.LogDomain.DEFAULT;
        this.areaCodeList = new ArrayList();
        this.dictFacilityIdWithProductId = new HashMap<>();
        this.featureConfig = new FeatureConfig(60, 300, 25, true, true, 7, 0, 30, CoreConstant.DEFAULT_PRODUCT_ORDER_API_VERSION, false, null);
        this.arFilterToCollectableIdsMapping = C4Constants.LogDomain.DEFAULT;
        this.mapOfStandardRegex = MapsKt.emptyMap();
        this.prefs = LazyKt.lazy(new Function0() { // from class: com.disney.hkdlcore.di.managers.a
            public final Object invoke() {
                return HKDLCommonResourceManager.prefs_delegate$lambda$0(this.a);
            }
        });
    }

    public static /* synthetic */ void addStorePropertyToLocalizationMap$default(HKDLCommonResourceManager hKDLCommonResourceManager, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        hKDLCommonResourceManager.addStorePropertyToLocalizationMap(str);
    }

    private final SharedPreferences getPrefs() {
        Object value = this.prefs.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPreferences) value;
    }

    private final int getRawResourceID(ResourcePath resourcePath) {
        switch (WhenMappings.$EnumSwitchMapping$0[resourcePath.ordinal()]) {
            case 1:
                return R.raw._webc_store_standard_area_code;
            case 2:
                return R.raw._webc_store_hkdl_mobile_facility;
            case 3:
                return R.raw._webc_store_hkdl_mobile_feature_config;
            case 4:
                return R.raw._webc_store_hkdl_mobile_ar_filter_id_to_collectable_ids_mapping;
            case 5:
                return R.raw._webc_store_collectables_ui_configs;
            case 6:
                return R.raw._webc_store_standard_regex;
            default:
                return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadLocalFileIntoApplicationMemory() {
        loadRawFileIntoApplicationMemory();
        loadLocalStorageIntoApplicationMemory();
    }

    private final void loadLocalStorageIntoApplicationMemory() {
        for (ResourcePath resourcePath : ResourcePath.getEntries()) {
            String fromFileStorage = readFromFileStorage(resourcePath);
            if (fromFileStorage == null) {
                fromFileStorage = C4Constants.LogDomain.DEFAULT;
            }
            if (fromFileStorage.length() > 0) {
                writeToMemory(resourcePath, fromFileStorage);
            }
        }
        ExtraResourcePath.INSTANCE.getAllResourceID();
        loadLocalStorageTranslation();
    }

    private final void loadLocalStorageTranslation() {
        Map<String, String> generalPropertyContent = this.translationUseCase.getGeneralPropertyContent();
        this.config.setGeneralLocalizations(generalPropertyContent);
        this.config.setLocalizations(generalPropertyContent);
    }

    private final void loadRawFileIntoApplicationMemory() {
        for (ResourcePath resourcePath : ResourcePath.getEntries()) {
            String fileFromRaw = readFileFromRaw(resourcePath);
            if (resourcePath != ResourcePath.V2_PRODUCT_MOBILE_APP && resourcePath != ResourcePath.ONE_PLATFORM_UI_CONFIG && fileFromRaw != null) {
                writeToMemory(resourcePath, fileFromRaw);
            }
        }
        loadRawFileTranslation();
    }

    private final void loadRawFileTranslation() {
        Map<String, String> mutableMap = MapsKt.toMutableMap(this.translationUseCase.loadLocalTranslation(this.context));
        this.config.setGeneralLocalizations(mutableMap);
        this.config.setLocalizations(mutableMap);
    }

    private final Date parseDate(String str) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSX").parse(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences prefs_delegate$lambda$0(HKDLCommonResourceManager hKDLCommonResourceManager) {
        return hKDLCommonResourceManager.context.getSharedPreferences("kSharedPreferences", 0);
    }

    private final String readFileFromRaw(ResourcePath resourcePath) {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            InputStream inputStreamOpenRawResource = this.context.getResources().openRawResource(getRawResourceID(resourcePath));
            Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), 8192);
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                obj = Result.constructor-impl(text);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        return (String) (Result.isFailure-impl(obj) ? null : obj);
    }

    private final String readFromFileStorage(ResourcePath resourcePath) {
        return LocalFileUtils.INSTANCE.readFile(this.context, resourcePath);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x0283  */
    /* JADX WARN: Code duplicated, block: B:34:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x02c4 -> B:35:0x02c9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x033c -> B:43:0x0341). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x03b7 -> B:51:0x03bc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x043b -> B:59:0x0440). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x054c -> B:79:0x0557). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x06e8 -> B:89:0x061f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object removeFiles(com.disney.hkdlcore.domain.DataResourceUseCase r19, com.disney.hkdlcore.domain.TranslationUseCase r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instruction units count: 1814
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.hkdlcore.di.managers.HKDLCommonResourceManager.removeFiles(com.disney.hkdlcore.domain.DataResourceUseCase, com.disney.hkdlcore.domain.TranslationUseCase, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ void setPageDynamicProperties$default(HKDLCommonResourceManager hKDLCommonResourceManager, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        hKDLCommonResourceManager.setPageDynamicProperties(str, str2);
    }

    private final void writeToMemory(ResourcePath resourcePath, String data) {
        Object obj;
        int i = WhenMappings.$EnumSwitchMapping$0[resourcePath.ordinal()];
        if (i == 1) {
            Type type = new TypeToken<List<? extends AreaCode>>() { // from class: com.disney.hkdlcore.di.managers.HKDLCommonResourceManager$writeToMemory$listType$1
            }.getType();
            Gson gsonCreate = new GsonBuilder().create();
            List<AreaCode> list = (List) (gsonCreate == null ? gsonCreate.fromJson(data, type) : GsonInstrumentation.fromJson(gsonCreate, data, type));
            Intrinsics.checkNotNull(list);
            this.areaCodeList = list;
            return;
        }
        if (i == 2) {
            Type type2 = new TypeToken<FacilityFile>() { // from class: com.disney.hkdlcore.di.managers.HKDLCommonResourceManager$writeToMemory$listType$2
            }.getType();
            Gson gsonCreate2 = new GsonBuilder().create();
            Object objFromJson = gsonCreate2 == null ? gsonCreate2.fromJson(data, type2) : GsonInstrumentation.fromJson(gsonCreate2, data, type2);
            this.dictFacilityIdWithProductId = new HashMap<>();
            for (Facility facility : ((FacilityFile) objFromJson).getFacility()) {
                this.dictFacilityIdWithProductId.put(facility.getFacilityId(), facility.getProductId());
            }
            return;
        }
        if (i == 3) {
            Type type3 = new TypeToken<FeatureConfig>() { // from class: com.disney.hkdlcore.di.managers.HKDLCommonResourceManager$writeToMemory$listType$3
            }.getType();
            Gson gsonCreate3 = new GsonBuilder().create();
            FeatureConfig featureConfig = (FeatureConfig) (gsonCreate3 == null ? gsonCreate3.fromJson(data, type3) : GsonInstrumentation.fromJson(gsonCreate3, data, type3));
            Intrinsics.checkNotNull(featureConfig);
            this.featureConfig = featureConfig;
            NetworkClient.Companion companion = NetworkClient.INSTANCE;
            Integer httpRequestTimeoutInSec = featureConfig.getHttpRequestTimeoutInSec();
            companion.setApiTimeoutSeconds(httpRequestTimeoutInSec != null ? httpRequestTimeoutInSec.intValue() : 30);
            FeatureConfig featureConfig2 = this.featureConfig;
            String productOrderApiVersion = featureConfig2.getProductOrderApiVersion();
            if (productOrderApiVersion == null) {
                productOrderApiVersion = CoreConstant.DEFAULT_PRODUCT_ORDER_API_VERSION;
            }
            featureConfig2.setProductOrderApiVersion(productOrderApiVersion);
            FeatureConfig featureConfig3 = this.featureConfig;
            String profileSvcVersion = featureConfig3.getProfileSvcVersion();
            if (profileSvcVersion == null) {
                profileSvcVersion = CoreConstant.DEFAULT_PROFILE_SVC_VERSION;
            }
            featureConfig3.setProfileSvcVersion(profileSvcVersion);
            return;
        }
        if (i == 4) {
            Type type4 = new TypeToken<Object>() { // from class: com.disney.hkdlcore.di.managers.HKDLCommonResourceManager$writeToMemory$type$1
            }.getType();
            Gson gsonCreate4 = new GsonBuilder().create();
            this.arFilterToCollectableIdsMapping = gsonCreate4 == null ? gsonCreate4.fromJson(data, type4) : GsonInstrumentation.fromJson(gsonCreate4, data, type4);
        } else {
            if (i != 6) {
                return;
            }
            try {
                Result.Companion companion2 = Result.Companion;
                Object objFromJson2 = GsonInstrumentation.fromJson(new Gson(), data, new TypeToken<Map<String, ? extends String>>() { // from class: com.disney.hkdlcore.di.managers.HKDLCommonResourceManager$writeToMemory$3$mapType$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                this.mapOfStandardRegex = (Map) objFromJson2;
                obj = Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion3 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            Throwable th2 = Result.exceptionOrNull-impl(obj);
            if (th2 != null) {
                th2.getLocalizedMessage();
            }
            Result.box-impl(obj);
        }
    }

    public final void addStorePropertyToLocalizationMap(String storeCode) {
        String storePropertyUrl = storeCode != null ? OnePlatformUiConfigKt.getStorePropertyUrl(storeCode) : null;
        Map<String, String> linkedHashMap = (storePropertyUrl == null || StringsKt.isBlank(storePropertyUrl)) ? new LinkedHashMap<>() : MapsKt.toMutableMap(this.translationUseCase.getPropertyContent(storePropertyUrl));
        this.config.setStoreLocalizations(linkedHashMap);
        HKDLCoreConfig hKDLCoreConfig = this.config;
        hKDLCoreConfig.setLocalizations(MapsKt.toMutableMap(MapsKt.plus(hKDLCoreConfig.getGeneralLocalizations(), linkedHashMap)));
    }

    public final void addTemplatePropertyToLocalizationMap(String templateName) {
        if (templateName != null) {
            Map<String, String> templateContent = this.dataResourceUseCase.getTemplateContent(templateName);
            Map mutableMap = templateContent != null ? MapsKt.toMutableMap(templateContent) : null;
            if (mutableMap != null) {
                HKDLCoreConfig hKDLCoreConfig = this.config;
                hKDLCoreConfig.setLocalizations(MapsKt.toMutableMap(MapsKt.plus(hKDLCoreConfig.getLocalizations(), mutableMap)));
            }
        }
    }

    public final Object checkUpdate(Function0<Unit> function0, Continuation<? super Unit> continuation) {
        i.d(q0.a(g1.b()), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass2(function0, this, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public final void deleteData() {
        i.d(q0.a(g1.b()), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    public final Object getArFilterToCollectableIdsMapping() {
        return this.arFilterToCollectableIdsMapping;
    }

    public final List<AreaCode> getAreaCodeList() {
        return this.areaCodeList;
    }

    public final CollectibleConfigs getCollectibleConfigs() {
        Object obj;
        Object objFromJson = null;
        try {
            Result.Companion companion = Result.Companion;
            String file = LocalFileUtils.INSTANCE.readFile(this.context, CollectibleConfigsPath.COLLECTIBLE_CONFIGS.getPath());
            if (file == null) {
                InputStream inputStreamOpenRawResource = this.context.getResources().openRawResource(R.raw._webc_store_collectible_configs);
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, Charsets.UTF_8), 8192);
                try {
                    String text = TextStreamsKt.readText(bufferedReader);
                    CloseableKt.closeFinally(bufferedReader, (Throwable) null);
                    file = text;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            JsonAdapter jsonAdapterD = new q.b().a(new com.squareup.moshi.kotlin.reflect.a()).c(Date.class, new Rfc3339DateJsonAdapter()).e().d(s.j(CollectibleConfigs.class, new Type[]{Collectible.class, CollectibleMetadata.class}));
            Intrinsics.checkNotNullExpressionValue(jsonAdapterD, "adapter(...)");
            objFromJson = jsonAdapterD.fromJson(file);
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th3));
        }
        Throwable th4 = Result.exceptionOrNull-impl(obj);
        if (th4 != null) {
            th4.getLocalizedMessage();
            this.crashHelper.recordHandledException(new Exception(th4));
        }
        return (CollectibleConfigs) objFromJson;
    }

    public final n getCrashHelper() {
        return this.crashHelper;
    }

    public final FeatureConfig getFeatureConfig() {
        return this.featureConfig;
    }

    public final NetworkManager getNetworkManager() {
        return this.networkManager;
    }

    public final String getProductIdBy(String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, MethodChannelParams.FACILITY_ID);
        return this.dictFacilityIdWithProductId.get(facilityId);
    }

    public final String getStandardRegex(StandardRegexKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.mapOfStandardRegex.getOrDefault(key.getName(), C4Constants.LogDomain.DEFAULT);
    }

    public final TranslationUseCase getTranslationUseCase() {
        return this.translationUseCase;
    }

    public final String getUDSBaseUrl() {
        return this.env.getHKDLBaseUrl() + "/";
    }

    public final String getV2ProductMobileAppListLastUpdateTime() {
        return this.v2ProductMobileAppListLastUpdateTime;
    }

    public final r0<CommonResourceStatus> isResourceUpdated() {
        return this.isResourceUpdated;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object isVersionUpgrade(Continuation<? super Boolean> continuation) {
        C03191 c03191;
        String str;
        if (continuation instanceof C03191) {
            c03191 = (C03191) continuation;
            int i = c03191.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03191.label = i - Integer.MIN_VALUE;
            } else {
                c03191 = new C03191(continuation);
            }
        } else {
            c03191 = new C03191(continuation);
        }
        Object obj = c03191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03191.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str2 = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0).versionName;
            DataResourceUseCase dataResourceUseCase = this.dataResourceUseCase;
            c03191.L$0 = str2;
            c03191.label = 1;
            Object sharedPreferenceData = dataResourceUseCase.getSharedPreferenceData(LocalPreferenceDataSource.APP_VERSION, c03191);
            if (sharedPreferenceData == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj = sharedPreferenceData;
            str = str2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c03191.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(!Intrinsics.areEqual((String) obj, str));
    }

    public final Object onVersionUpgrade(Continuation<? super Unit> continuation) {
        Object objRemoveFiles = removeFiles(this.dataResourceUseCase, this.translationUseCase, continuation);
        return objRemoveFiles == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemoveFiles : Unit.INSTANCE;
    }

    public final void setPageDynamicProperties(String storeCode, String templateName) {
        addStorePropertyToLocalizationMap(storeCode);
        addTemplatePropertyToLocalizationMap(templateName);
    }

    public final void setStorePropertyUrl(String storePropertyUrl) {
        this.config.setStorePropertyUrl(storePropertyUrl);
        if (storePropertyUrl != null) {
            this.config.setStoreLocalizations(MapsKt.toMutableMap(this.translationUseCase.getPropertyContent(storePropertyUrl)));
            HKDLCoreConfig hKDLCoreConfig = this.config;
            hKDLCoreConfig.setLocalizations(MapsKt.toMutableMap(MapsKt.plus(hKDLCoreConfig.getGeneralLocalizations(), this.config.getStoreLocalizations())));
        } else {
            this.config.setStoreLocalizations(new LinkedHashMap());
            HKDLCoreConfig hKDLCoreConfig2 = this.config;
            hKDLCoreConfig2.setLocalizations(hKDLCoreConfig2.getGeneralLocalizations());
        }
    }

    public final void setV2ProductMobileAppListLastUpdateTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.v2ProductMobileAppListLastUpdateTime = str;
    }

    public final Object updateVersionCode(Continuation<? super Unit> continuation) {
        Object obj;
        Object sharedPreferenceData;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0).versionName);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String str = (String) obj;
        return (str == null || (sharedPreferenceData = this.dataResourceUseCase.setSharedPreferenceData(LocalPreferenceDataSource.APP_VERSION, str, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : sharedPreferenceData;
    }
}
