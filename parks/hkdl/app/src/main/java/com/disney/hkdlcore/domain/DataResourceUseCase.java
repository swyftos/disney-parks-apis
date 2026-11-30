package com.disney.hkdlcore.domain;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.hkdlcore.constants.NetworkConstant;
import com.disney.hkdlcore.data.datasource.LocalFileDataSource;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.NetworkDomain;
import com.disney.hkdlcore.data.datasource.entity.NotModifiedError;
import com.disney.hkdlcore.data.model.OnePlatformListing;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlcore.data.model.OnePlatformUiConfigKt;
import com.disney.hkdlcore.data.repository.DataFileRepository;
import com.disney.hkdlcore.data.repository.PreferenceRepository;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlcore.domain.entity.UICommonPropertyPath;
import com.disney.hkdlcore.utilities.LocaleUtility;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.squareup.moshi.kotlin.reflect.a;
import com.squareup.moshi.q;
import com.squareup.moshi.s;
import java.io.File;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 N2\u00020\u0001:\u0001NB9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010\u0014J4\u0010\u0016\u001a\u0004\u0018\u00010\u0011\"\u0004\b\u0000\u0010\u00172\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00170\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0082@¢\u0006\u0002\u0010\u001cJ@\u0010\u001d\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\"\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u0004\u0018\u00010%H\u0082@¢\u0006\u0002\u0010&J\u001e\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110)0(*\u00020%H\u0002J(\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110)0(*\u00020%2\b\b\u0002\u0010+\u001a\u00020\u001bH\u0002J\u001e\u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110)0(*\u00020%H\u0002J\u001e\u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110)0(*\u00020%H\u0002J\u0018\u0010.\u001a\u0004\u0018\u00010\u00112\u0006\u0010/\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u00100J\u001c\u00101\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u0001022\u0006\u00103\u001a\u00020\u0011J\u001a\u00104\u001a\u0004\u0018\u00010\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u0011H\u0002J\u001a\u00106\u001a\u0004\u0018\u00010\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u0010/\u001a\u00020\u0011H\u0002J\u0018\u00107\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011H\u0002J\u0018\u00109\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011H\u0002J\u000e\u0010:\u001a\u00020;H\u0086@¢\u0006\u0002\u0010&J\u000e\u0010<\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010&J$\u0010=\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u0001022\u0006\u0010>\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u00100J\u0016\u0010?\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u00100J\u000e\u0010@\u001a\u00020\u001bH\u0086@¢\u0006\u0002\u0010&J\u0018\u0010A\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001e\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u00100J6\u0010B\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00112\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\"\u001a\u00020\u001bH\u0082@¢\u0006\u0002\u0010CJ\u0016\u0010D\u001a\u00020;2\u0006\u0010E\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u00100J\u0018\u0010F\u001a\u0004\u0018\u00010\u00112\u0006\u0010E\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u00100J\u001e\u0010G\u001a\u00020;2\u0006\u0010E\u001a\u00020\u00112\u0006\u0010H\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u0010IJ\u0016\u0010J\u001a\u00020;2\u0006\u0010\u001f\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u00100J\u000e\u0010K\u001a\u00020;H\u0086@¢\u0006\u0002\u0010&J\u0016\u0010L\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u00100J\u0018\u0010M\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0087@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006O"}, d2 = {"Lcom/disney/hkdlcore/domain/DataResourceUseCase;", C4Constants.LogDomain.DEFAULT, "applicationContext", "Landroid/content/Context;", "uiConfigUseCase", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "dataFileRepository", "Lcom/disney/hkdlcore/data/repository/DataFileRepository;", "preferenceRepository", "Lcom/disney/hkdlcore/data/repository/PreferenceRepository;", "localFileDataSource", "Lcom/disney/hkdlcore/data/datasource/LocalFileDataSource;", "networkManager", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlcore/domain/UiConfigUseCase;Lcom/disney/hkdlcore/data/repository/DataFileRepository;Lcom/disney/hkdlcore/data/repository/PreferenceRepository;Lcom/disney/hkdlcore/data/datasource/LocalFileDataSource;Lcom/disney/hkdlcore/di/managers/NetworkManager;)V", "downloadS3TaskJsonArray", C4Constants.LogDomain.DEFAULT, "resourcePath", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$ResourcePath;", "(Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$ResourcePath;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadS3Task", "downloadS3TaskInternal", "T", "responseType", "Ljava/lang/Class;", "isJsonFileDownload", C4Constants.LogDomain.DEFAULT, "(Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager$ResourcePath;Ljava/lang/Class;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadS3Path", "path", "fileName", "ifModifiedSince", "pathPrefix", "withWebcPrefix", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadOnePlatformUiConfig", "Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUiConfigStorePropertyUrlFilePathAndFileNameList", C4Constants.LogDomain.DEFAULT, "Lkotlin/Pair;", "getUiConfigPoiLocationConfigUrlFilePathAndFileNameList", "withLowerCasePoi", "getWaitTimeFilePathAndFileNameList", "getMyExperienceTemplateList", "getWaitTimeContent", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTemplateContent", C4Constants.LogDomain.DEFAULT, "templateName", "getWaitTimeURLPath", "locale", "getWaitTimeFilePath", "getTemplateURLPath", "template", "getTemplateFilePath", "removeOnePlatformUiConfigFile", C4Constants.LogDomain.DEFAULT, "downloadOnePlatformUIConfig", "downloadGeneralTranslationFiles", "remotePath", "downloadOfflinePropertyFiles", "downloadCommonPropertyFiles", "downloadFileByPath", "downloadFile", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeSharedPreferenceData", "key", "getSharedPreferenceData", "setSharedPreferenceData", "value", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeFile", "removeDownloadedResources", "formatFileName", "downloadS3TaskWithRetrofit", "Companion", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nDataResourceUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataResourceUseCase.kt\ncom/disney/hkdlcore/domain/DataResourceUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,608:1\n1617#2,9:609\n1869#2:618\n1870#2:620\n1626#2:621\n1617#2,9:622\n1869#2:631\n1870#2:633\n1626#2:634\n1563#2:635\n1634#2,3:636\n1617#2,9:639\n1869#2:648\n1870#2:650\n1626#2:651\n1563#2:652\n1634#2,2:653\n1617#2,9:655\n1869#2:664\n1870#2:666\n1626#2:667\n1636#2:668\n1563#2:669\n1634#2,3:670\n1563#2:673\n1634#2,3:674\n1563#2:677\n1634#2,3:678\n1563#2:681\n1634#2,2:682\n1563#2:684\n1634#2,3:685\n1636#2:688\n1252#2,4:691\n1563#2:695\n1634#2,3:696\n1563#2:699\n1634#2,3:700\n1252#2,4:705\n1563#2:709\n1634#2,3:710\n1#3:619\n1#3:632\n1#3:649\n1#3:665\n463#4:689\n413#4:690\n463#4:703\n413#4:704\n11561#5:713\n11896#5,3:714\n*S KotlinDebug\n*F\n+ 1 DataResourceUseCase.kt\ncom/disney/hkdlcore/domain/DataResourceUseCase\n*L\n221#1:609,9\n221#1:618\n221#1:620\n221#1:621\n247#1:622,9\n247#1:631\n247#1:633\n247#1:634\n254#1:635\n254#1:636,3\n265#1:639,9\n265#1:648\n265#1:650\n265#1:651\n267#1:652\n267#1:653,2\n268#1:655,9\n268#1:664\n268#1:666\n268#1:667\n267#1:668\n280#1:669\n280#1:670,3\n281#1:673\n281#1:674,3\n282#1:677\n282#1:678,3\n283#1:681\n283#1:682,2\n284#1:684\n284#1:685,3\n283#1:688\n367#1:691,4\n419#1:695\n419#1:696,3\n440#1:699\n440#1:700,3\n473#1:705,4\n486#1:709\n486#1:710,3\n221#1:619\n247#1:632\n265#1:649\n268#1:665\n367#1:689\n367#1:690\n473#1:703\n473#1:704\n509#1:713\n509#1:714,3\n*E\n"})
public final class DataResourceUseCase {
    public static final String TEMPLATE_PROPERTY_FILE_PATH = "/webc/store/property/%s/general/property%s.json";
    public static final String TEMPLATE_PROPERTY_URL_PATH = "%s/webc/store/property/%s/general/property.json";
    public static final String WAIT_TIME_PROPERTY_FILE_PATH = "/webc/store/property/wait-time-%s/label/property%s.json";
    public static final String WAIT_TIME_PROPERTY_URL_PATH = "%s/webc/store/property/wait-time-%s/label/property.json";
    private final Context applicationContext;
    private final DataFileRepository dataFileRepository;
    private final LocalFileDataSource localFileDataSource;
    private final NetworkManager networkManager;
    private final PreferenceRepository preferenceRepository;
    private final UiConfigUseCase uiConfigUseCase;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.hkdlcore.domain.DataResourceUseCase$downloadCommonPropertyFiles$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.domain.DataResourceUseCase", f = "DataResourceUseCase.kt", i = {0, 0}, l = {520}, m = "downloadCommonPropertyFiles", n = {"locale", "localePath"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataResourceUseCase.this.downloadCommonPropertyFiles(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.domain.DataResourceUseCase$downloadFile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.domain.DataResourceUseCase", f = "DataResourceUseCase.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {549, 553}, m = "downloadFile", n = {"path", "fileName", "pathPrefix", "withWebcPrefix", "path", "fileName", "pathPrefix", "ifModifiedSince", "withWebcPrefix"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0"}, v = 1)
    static final class C03211 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C03211(Continuation<? super C03211> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataResourceUseCase.this.downloadFile(null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.domain.DataResourceUseCase$downloadGeneralTranslationFiles$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.domain.DataResourceUseCase", f = "DataResourceUseCase.kt", i = {0, 0, 0, 0, 0}, l = {463}, m = "downloadGeneralTranslationFiles", n = {"remotePath", "locale", "localePath", "updatedRemotePath", "filePath"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class C03221 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C03221(Continuation<? super C03221> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataResourceUseCase.this.downloadGeneralTranslationFiles(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.domain.DataResourceUseCase$downloadOfflinePropertyFiles$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.domain.DataResourceUseCase", f = "DataResourceUseCase.kt", i = {0, 0}, l = {499}, m = "downloadOfflinePropertyFiles", n = {"remotePath", "locales"}, s = {"L$0", "L$1"}, v = 1)
    static final class C03231 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C03231(Continuation<? super C03231> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataResourceUseCase.this.downloadOfflinePropertyFiles(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.domain.DataResourceUseCase$downloadOnePlatformUIConfig$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.domain.DataResourceUseCase", f = "DataResourceUseCase.kt", i = {1, 1, 1, 1}, l = {426, 449}, m = "downloadOnePlatformUIConfig", n = {"uiConfig", "storePropertyConfigFileNamePathList", "poiLocationConfigFileNamePathList", "templateList"}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataResourceUseCase.this.downloadOnePlatformUIConfig(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.domain.DataResourceUseCase$downloadOnePlatformUiConfig$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.domain.DataResourceUseCase", f = "DataResourceUseCase.kt", i = {}, l = {204}, m = "downloadOnePlatformUiConfig", n = {}, s = {}, v = 1)
    static final class C03241 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C03241(Continuation<? super C03241> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataResourceUseCase.this.downloadOnePlatformUiConfig(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.domain.DataResourceUseCase$downloadS3Path$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.domain.DataResourceUseCase", f = "DataResourceUseCase.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {151, 170}, m = "downloadS3Path", n = {"path", "fileName", "ifModifiedSince", "pathPrefix", "withWebcPrefix", "path", "fileName", "ifModifiedSince", "pathPrefix", "response", "it", "withWebcPrefix", "$i$a$-let-DataResourceUseCase$downloadS3Path$2"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "I$0"}, v = 1)
    static final class C03251 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C03251(Continuation<? super C03251> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataResourceUseCase.this.downloadS3Path(null, null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.domain.DataResourceUseCase$downloadS3TaskInternal$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.domain.DataResourceUseCase", f = "DataResourceUseCase.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, l = {90, 93, 112}, m = "downloadS3TaskInternal", n = {"resourcePath", "responseType", "fileName", "isJsonFileDownload", "resourcePath", "responseType", "fileName", "ifModifiedSince", "isJsonFileDownload", "resourcePath", "responseType", "fileName", "ifModifiedSince", "response", "it", "isJsonFileDownload", "$i$a$-let-DataResourceUseCase$downloadS3TaskInternal$2"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "I$0"}, v = 1)
    static final class C03261<T> extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C03261(Continuation<? super C03261> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataResourceUseCase.this.downloadS3TaskInternal(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.domain.DataResourceUseCase$downloadS3TaskWithRetrofit$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.domain.DataResourceUseCase", f = "DataResourceUseCase.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {594, 597}, m = "downloadS3TaskWithRetrofit", n = {"resourcePath", "fileName", "localFile", "resourcePath", "fileName", "ifModifiedSince", "localFile"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C03271 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C03271(Continuation<? super C03271> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataResourceUseCase.this.downloadS3TaskWithRetrofit(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.domain.DataResourceUseCase$getWaitTimeContent$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlcore.domain.DataResourceUseCase$getWaitTimeContent$2", f = "DataResourceUseCase.kt", i = {0, 0, 0, 0, 0, 0}, l = {302}, m = "invokeSuspend", n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u240", "localPath", "filePath", "formattedFilePath", "$i$a$-runCatching-DataResourceUseCase$getWaitTimeContent$2$1"}, s = {"L$0", "L$2", "L$3", "L$4", "L$5", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nDataResourceUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataResourceUseCase.kt\ncom/disney/hkdlcore/domain/DataResourceUseCase$getWaitTimeContent$2\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,608:1\n463#2:609\n413#2:610\n1252#3,4:611\n*S KotlinDebug\n*F\n+ 1 DataResourceUseCase.kt\ncom/disney/hkdlcore/domain/DataResourceUseCase$getWaitTimeContent$2\n*L\n327#1:609\n327#1:610\n327#1:611,4\n*E\n"})
    static final class C03282 extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        final /* synthetic */ String $poiCode;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C03282(String str, Continuation<? super C03282> continuation) {
            super(2, continuation);
            this.$poiCode = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03282 c03282 = DataResourceUseCase.this.new C03282(this.$poiCode, continuation);
            c03282.L$0 = obj;
            return c03282;
        }

        /* JADX WARN: Code duplicated, block: B:42:0x0138  */
        /* JADX WARN: Code duplicated, block: B:49:0x014f  */
        /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            String fileByFilePath;
            DataResourceUseCase dataResourceUseCase;
            String str;
            String str2;
            Map map;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DataResourceUseCase dataResourceUseCase2 = DataResourceUseCase.this;
                    String str3 = this.$poiCode;
                    Result.Companion companion = Result.Companion;
                    LocaleUtility localeUtility = LocaleUtility.INSTANCE;
                    String waitTimeURLPath = dataResourceUseCase2.getWaitTimeURLPath(LocaleUtility.getLocale$default(localeUtility, null, 1, null), str3);
                    String locale$default = LocaleUtility.getLocale$default(localeUtility, null, 1, null);
                    String lowerCase = str3.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String waitTimeFilePath = dataResourceUseCase2.getWaitTimeFilePath(locale$default, lowerCase);
                    if (waitTimeURLPath == null || StringsKt.isBlank(waitTimeURLPath) || waitTimeFilePath == null || StringsKt.isBlank(waitTimeFilePath)) {
                        fileByFilePath = null;
                    } else {
                        String fileName = dataResourceUseCase2.dataFileRepository.formatFileName(waitTimeFilePath);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = dataResourceUseCase2;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(waitTimeURLPath);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(waitTimeFilePath);
                        this.L$5 = fileName;
                        this.I$0 = 0;
                        this.label = 1;
                        if (DataResourceUseCase.downloadFile$default(dataResourceUseCase2, waitTimeURLPath, fileName, null, false, this, 4, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        dataResourceUseCase = dataResourceUseCase2;
                        str = fileName;
                    }
                    ParameterizedType parameterizedTypeJ = s.j(Map.class, new Type[]{String.class, s.j(Map.class, new Type[]{String.class, String.class})});
                    if (fileByFilePath != null || (map = (Map) new q.b().a(new a()).e().d(parameterizedTypeJ).fromJson(fileByFilePath)) == null) {
                        str2 = null;
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
                        for (Object obj3 : map.entrySet()) {
                            Object key = ((Map.Entry) obj3).getKey();
                            String str4 = (String) ((Map) ((Map.Entry) obj3).getValue()).get("txt");
                            if (str4 == null) {
                                str4 = C4Constants.LogDomain.DEFAULT;
                            }
                            linkedHashMap.put(key, str4);
                        }
                        Collection collectionValues = linkedHashMap.values();
                        if (collectionValues != null) {
                            str2 = (String) CollectionsKt.firstOrNull(collectionValues);
                        } else {
                            str2 = null;
                        }
                    }
                    obj2 = Result.constructor-impl(str2);
                    if (Result.isFailure-impl(obj2)) {
                        return null;
                    }
                    return obj2;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$5;
                dataResourceUseCase = (DataResourceUseCase) this.L$1;
                ResultKt.throwOnFailure(obj);
                fileByFilePath = dataResourceUseCase.dataFileRepository.readFileByFilePath(str);
                ParameterizedType parameterizedTypeJ2 = s.j(Map.class, new Type[]{String.class, s.j(Map.class, new Type[]{String.class, String.class})});
                if (fileByFilePath != null) {
                    str2 = null;
                } else {
                    str2 = null;
                }
                obj2 = Result.constructor-impl(str2);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj2)) {
                return null;
            }
            return obj2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.hkdlcore.domain.DataResourceUseCase$removeOnePlatformUiConfigFile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlcore.domain.DataResourceUseCase", f = "DataResourceUseCase.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {420, 421}, m = "removeOnePlatformUiConfigFile", n = {"uiConfig", "storePropertyConfigFileNamePathList", "poiLocationConfigFileNamePathList", "oldPoiLocationConfigFileNamePathList", "waitTimePropertyList", "templateList", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "fileName", "$i$f$map", "$i$f$mapTo", "$i$a$-map-DataResourceUseCase$removeOnePlatformUiConfigFile$2", "uiConfig", "storePropertyConfigFileNamePathList", "poiLocationConfigFileNamePathList", "oldPoiLocationConfigFileNamePathList", "waitTimePropertyList", "templateList", "$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "fileName", "$i$f$map", "$i$f$mapTo", "$i$a$-map-DataResourceUseCase$removeOnePlatformUiConfigFile$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$10", "L$11", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$10", "L$11", "I$0", "I$1", "I$2"}, v = 1)
    static final class C03291 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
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

        C03291(Continuation<? super C03291> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataResourceUseCase.this.removeOnePlatformUiConfigFile(this);
        }
    }

    @Inject
    public DataResourceUseCase(Context context, UiConfigUseCase uiConfigUseCase, DataFileRepository dataFileRepository, PreferenceRepository preferenceRepository, LocalFileDataSource localFileDataSource, NetworkManager networkManager) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(uiConfigUseCase, "uiConfigUseCase");
        Intrinsics.checkNotNullParameter(dataFileRepository, "dataFileRepository");
        Intrinsics.checkNotNullParameter(preferenceRepository, "preferenceRepository");
        Intrinsics.checkNotNullParameter(localFileDataSource, "localFileDataSource");
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.applicationContext = context;
        this.uiConfigUseCase = uiConfigUseCase;
        this.dataFileRepository = dataFileRepository;
        this.preferenceRepository = preferenceRepository;
        this.localFileDataSource = localFileDataSource;
        this.networkManager = networkManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:31:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0081, code lost:
    
        if (r14 == r0) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object downloadFile(String str, String str2, String str3, boolean z, Continuation<? super String> continuation) throws NoWhenBranchMatchedException {
        C03211 c03211;
        String str4;
        String str5;
        DataResourceUseCase dataResourceUseCase;
        String str6;
        String str7;
        if (continuation instanceof C03211) {
            c03211 = (C03211) continuation;
            int i = c03211.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03211.label = i - Integer.MIN_VALUE;
            } else {
                c03211 = new C03211(continuation);
            }
        } else {
            c03211 = new C03211(continuation);
        }
        C03211 c03212 = c03211;
        Object preferenceString = c03212.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03212.label;
        if (i2 != 0) {
            if (i2 == 1) {
                z = c03212.Z$0;
                str3 = (String) c03212.L$2;
                str2 = (String) c03212.L$1;
                str = (String) c03212.L$0;
                ResultKt.throwOnFailure(preferenceString);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str6 = (String) c03212.L$1;
                ResultKt.throwOnFailure(preferenceString);
                dataResourceUseCase = this;
            }
            str7 = (String) preferenceString;
            if (str7 == null) {
                return null;
            }
            dataResourceUseCase.localFileDataSource.writeFile(str6, str7);
            return str7;
        }
        ResultKt.throwOnFailure(preferenceString);
        String file = this.localFileDataSource.readFile(this.applicationContext, str2);
        if (file == null || StringsKt.isBlank(file)) {
            str4 = null;
            str5 = str2;
            String str8 = str3;
            boolean z2 = z;
            c03212.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c03212.L$1 = str5;
            c03212.L$2 = SpillingKt.nullOutSpilledVariable(str8);
            c03212.L$3 = SpillingKt.nullOutSpilledVariable(str4);
            c03212.Z$0 = z2;
            c03212.label = 2;
            dataResourceUseCase = this;
            preferenceString = dataResourceUseCase.downloadS3Path(str, str5, str4, str8, z2, c03212);
            if (preferenceString != coroutine_suspended) {
                str6 = str5;
                str7 = (String) preferenceString;
                if (str7 == null) {
                    return null;
                }
                dataResourceUseCase.localFileDataSource.writeFile(str6, str7);
                return str7;
            }
        } else {
            PreferenceRepository preferenceRepository = this.preferenceRepository;
            c03212.L$0 = str;
            c03212.L$1 = str2;
            c03212.L$2 = str3;
            c03212.Z$0 = z;
            c03212.label = 1;
            preferenceString = preferenceRepository.getPreferenceString(str2, c03212);
        }
        return coroutine_suspended;
        str4 = (String) preferenceString;
        str5 = str2;
        String str9 = str3;
        boolean z3 = z;
        c03212.L$0 = SpillingKt.nullOutSpilledVariable(str);
        c03212.L$1 = str5;
        c03212.L$2 = SpillingKt.nullOutSpilledVariable(str9);
        c03212.L$3 = SpillingKt.nullOutSpilledVariable(str4);
        c03212.Z$0 = z3;
        c03212.label = 2;
        dataResourceUseCase = this;
        preferenceString = dataResourceUseCase.downloadS3Path(str, str5, str4, str9, z3, c03212);
        if (preferenceString != coroutine_suspended) {
            str6 = str5;
            str7 = (String) preferenceString;
            if (str7 == null) {
                return null;
            }
            dataResourceUseCase.localFileDataSource.writeFile(str6, str7);
            return str7;
        }
        return coroutine_suspended;
    }

    static /* synthetic */ Object downloadFile$default(DataResourceUseCase dataResourceUseCase, String str, String str2, String str3, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        String str4 = str3;
        if ((i & 8) != 0) {
            z = true;
        }
        return dataResourceUseCase.downloadFile(str, str2, str4, z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object downloadOnePlatformUiConfig(Continuation<? super OnePlatformUiConfig> continuation) {
        C03241 c03241;
        if (continuation instanceof C03241) {
            c03241 = (C03241) continuation;
            int i = c03241.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03241.label = i - Integer.MIN_VALUE;
            } else {
                c03241 = new C03241(continuation);
            }
        } else {
            c03241 = new C03241(continuation);
        }
        Object objDownloadS3Task = c03241.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03241.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDownloadS3Task);
            HKDLCommonResourceManager.ResourcePath resourcePath = HKDLCommonResourceManager.ResourcePath.ONE_PLATFORM_UI_CONFIG;
            c03241.label = 1;
            objDownloadS3Task = downloadS3Task(resourcePath, c03241);
            if (objDownloadS3Task == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDownloadS3Task);
        }
        String str = (String) objDownloadS3Task;
        if (str == null) {
            return null;
        }
        try {
            Type type = new TypeToken<OnePlatformUiConfig>() { // from class: com.disney.hkdlcore.domain.DataResourceUseCase$downloadOnePlatformUiConfig$fileDataType$1
            }.getType();
            Gson gsonCreate = new GsonBuilder().create();
            return gsonCreate == null ? gsonCreate.fromJson(str, type) : GsonInstrumentation.fromJson(gsonCreate, str, type);
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    public static /* synthetic */ Object downloadS3Path$default(DataResourceUseCase dataResourceUseCase, String str, String str2, String str3, String str4, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 8) != 0) {
            str4 = null;
        }
        String str5 = str4;
        if ((i & 16) != 0) {
            z = true;
        }
        return dataResourceUseCase.downloadS3Path(str, str2, str3, str5, z, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:33:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:38:0x0129  */
    /* JADX WARN: Code duplicated, block: B:41:0x0136  */
    /* JADX WARN: Code duplicated, block: B:43:0x013f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0175  */
    /* JADX WARN: Code duplicated, block: B:54:0x018c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0190  */
    /* JADX WARN: Code duplicated, block: B:58:0x019a  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x01af  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final <T> Object downloadS3TaskInternal(HKDLCommonResourceManager.ResourcePath resourcePath, Class<T> cls, boolean z, Continuation<? super String> continuation) throws NoWhenBranchMatchedException {
        C03261 c03261;
        HKDLCommonResourceManager.ResourcePath resourcePath2;
        Class<T> cls2;
        String str;
        boolean z2;
        String str2;
        String str3;
        Class<T> cls3;
        boolean z3;
        HKDLCommonResourceManager.ResourcePath resourcePath3;
        Map mapMapOf;
        String str4;
        String str5;
        int i;
        Object objRequestFile$default;
        HKDLCommonResourceManager.ResourcePath resourcePath4;
        Class<T> cls4;
        String str6;
        String str7;
        HttpResult httpResult;
        HttpResult.Failure failure;
        CustomError exception;
        Map<String, List<String>> headers;
        List<String> list;
        String str8;
        PreferenceRepository preferenceRepository;
        HttpResult httpResult2;
        String str9;
        if (continuation instanceof C03261) {
            c03261 = (C03261) continuation;
            int i2 = c03261.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03261.label = i2 - Integer.MIN_VALUE;
            } else {
                c03261 = new C03261(continuation);
            }
        } else {
            c03261 = new C03261(continuation);
        }
        C03261 c03262 = c03261;
        Object obj = c03262.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c03262.label;
        if (i3 != 0) {
            if (i3 == 1) {
                z3 = c03262.Z$0;
                str3 = (String) c03262.L$2;
                cls3 = (Class) c03262.L$1;
                resourcePath2 = (HKDLCommonResourceManager.ResourcePath) c03262.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i3 == 2) {
                    boolean z4 = c03262.Z$0;
                    str6 = (String) c03262.L$3;
                    str7 = (String) c03262.L$2;
                    cls4 = (Class) c03262.L$1;
                    HKDLCommonResourceManager.ResourcePath resourcePath5 = (HKDLCommonResourceManager.ResourcePath) c03262.L$0;
                    ResultKt.throwOnFailure(obj);
                    z2 = z4;
                    objRequestFile$default = obj;
                    i = 3;
                    resourcePath4 = resourcePath5;
                    httpResult = (HttpResult) objRequestFile$default;
                    if (!(httpResult instanceof HttpResult.Success)) {
                        if (!(httpResult instanceof HttpResult.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        failure = (HttpResult.Failure) httpResult;
                        if (failure.getException() instanceof NotModifiedError) {
                            resourcePath4.getPath();
                            return this.localFileDataSource.readFile(this.applicationContext, str7);
                        }
                        resourcePath4.getPath();
                        exception = failure.getException();
                        if (exception != null) {
                            exception.getLocalizedMessage();
                        }
                        return null;
                    }
                    headers = ((HttpResult.Success) httpResult).getHeaders();
                    if (headers != null && (list = headers.get(NetworkConstant.HEADER_LAST_MODIFIED)) != null && (str8 = (String) CollectionsKt.firstOrNull(list)) != null) {
                        preferenceRepository = this.preferenceRepository;
                        c03262.L$0 = resourcePath4;
                        c03262.L$1 = SpillingKt.nullOutSpilledVariable(cls4);
                        c03262.L$2 = str7;
                        c03262.L$3 = str6;
                        c03262.L$4 = httpResult;
                        c03262.L$5 = SpillingKt.nullOutSpilledVariable(str8);
                        c03262.Z$0 = z2;
                        c03262.I$0 = 0;
                        c03262.label = i;
                        if (preferenceRepository.setPreferenceString(str7, str8, c03262) != coroutine_suspended) {
                            httpResult2 = httpResult;
                            str9 = str7;
                        }
                        return coroutine_suspended;
                    }
                    String strValueOf = String.valueOf(((HttpResult.Success) httpResult).getData());
                    this.localFileDataSource.writeFile(str7, strValueOf);
                    resourcePath4.getPath();
                    return strValueOf;
                }
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                httpResult2 = (HttpResult) c03262.L$4;
                str9 = (String) c03262.L$2;
                resourcePath4 = (HKDLCommonResourceManager.ResourcePath) c03262.L$0;
                ResultKt.throwOnFailure(obj);
            }
            str7 = str9;
            httpResult = httpResult2;
            String strValueOf2 = String.valueOf(((HttpResult.Success) httpResult).getData());
            this.localFileDataSource.writeFile(str7, strValueOf2);
            resourcePath4.getPath();
            return strValueOf2;
        }
        ResultKt.throwOnFailure(obj);
        String fileName = resourcePath.getFileName();
        String file = this.localFileDataSource.readFile(this.applicationContext, fileName);
        if (file == null || StringsKt.isBlank(file)) {
            resourcePath2 = resourcePath;
            cls2 = cls;
            str = fileName;
            z2 = z;
            str2 = null;
            resourcePath3 = resourcePath2;
            NetworkManager networkManager = this.networkManager;
            NetworkDomain networkDomain = NetworkDomain.WEBC_STORE;
            String str10 = resourcePath3.getPath() + ".json";
            HTTPMethod hTTPMethod = HTTPMethod.GET;
            if (str2 != null) {
                mapMapOf = MapsKt.mapOf(TuplesKt.to(NetworkConstant.HEADER_IF_MODIFIED_SINCE, str2));
            } else {
                mapMapOf = null;
            }
            c03262.L$0 = resourcePath3;
            c03262.L$1 = SpillingKt.nullOutSpilledVariable(cls2);
            c03262.L$2 = str;
            c03262.L$3 = str2;
            c03262.Z$0 = z2;
            c03262.label = 2;
            str4 = str2;
            str5 = str;
            i = 3;
            objRequestFile$default = NetworkManager.requestFile$default(networkManager, networkDomain, null, str10, hTTPMethod, null, cls2, false, mapMapOf, z2, c03262, 82, null);
            if (objRequestFile$default != coroutine_suspended) {
                resourcePath4 = resourcePath3;
                cls4 = cls2;
                str6 = str4;
                str7 = str5;
                httpResult = (HttpResult) objRequestFile$default;
                if (!(httpResult instanceof HttpResult.Success)) {
                    if (!(httpResult instanceof HttpResult.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    failure = (HttpResult.Failure) httpResult;
                    if (failure.getException() instanceof NotModifiedError) {
                        resourcePath4.getPath();
                        return this.localFileDataSource.readFile(this.applicationContext, str7);
                    }
                    resourcePath4.getPath();
                    exception = failure.getException();
                    if (exception != null) {
                        exception.getLocalizedMessage();
                    }
                    return null;
                }
                headers = ((HttpResult.Success) httpResult).getHeaders();
                if (headers != null) {
                    preferenceRepository = this.preferenceRepository;
                    c03262.L$0 = resourcePath4;
                    c03262.L$1 = SpillingKt.nullOutSpilledVariable(cls4);
                    c03262.L$2 = str7;
                    c03262.L$3 = str6;
                    c03262.L$4 = httpResult;
                    c03262.L$5 = SpillingKt.nullOutSpilledVariable(str8);
                    c03262.Z$0 = z2;
                    c03262.I$0 = 0;
                    c03262.label = i;
                    if (preferenceRepository.setPreferenceString(str7, str8, c03262) != coroutine_suspended) {
                        httpResult2 = httpResult;
                        str9 = str7;
                        str7 = str9;
                        httpResult = httpResult2;
                    }
                }
                String strValueOf3 = String.valueOf(((HttpResult.Success) httpResult).getData());
                this.localFileDataSource.writeFile(str7, strValueOf3);
                resourcePath4.getPath();
                return strValueOf3;
            }
        } else {
            PreferenceRepository preferenceRepository2 = this.preferenceRepository;
            String fileName2 = resourcePath.getFileName();
            resourcePath2 = resourcePath;
            c03262.L$0 = resourcePath2;
            c03262.L$1 = cls;
            c03262.L$2 = fileName;
            c03262.Z$0 = z;
            c03262.label = 1;
            Object preferenceString = preferenceRepository2.getPreferenceString(fileName2, c03262);
            if (preferenceString != coroutine_suspended) {
                str3 = fileName;
                obj = preferenceString;
                cls3 = cls;
                z3 = z;
            }
        }
        return coroutine_suspended;
        z2 = z3;
        str = str3;
        cls2 = cls3;
        str2 = (String) obj;
        resourcePath3 = resourcePath2;
        NetworkManager networkManager2 = this.networkManager;
        NetworkDomain networkDomain2 = NetworkDomain.WEBC_STORE;
        String str11 = resourcePath3.getPath() + ".json";
        HTTPMethod hTTPMethod2 = HTTPMethod.GET;
        if (str2 != null) {
            mapMapOf = MapsKt.mapOf(TuplesKt.to(NetworkConstant.HEADER_IF_MODIFIED_SINCE, str2));
        } else {
            mapMapOf = null;
        }
        c03262.L$0 = resourcePath3;
        c03262.L$1 = SpillingKt.nullOutSpilledVariable(cls2);
        c03262.L$2 = str;
        c03262.L$3 = str2;
        c03262.Z$0 = z2;
        c03262.label = 2;
        str4 = str2;
        str5 = str;
        i = 3;
        objRequestFile$default = NetworkManager.requestFile$default(networkManager2, networkDomain2, null, str11, hTTPMethod2, null, cls2, false, mapMapOf, z2, c03262, 82, null);
        if (objRequestFile$default != coroutine_suspended) {
            resourcePath4 = resourcePath3;
            cls4 = cls2;
            str6 = str4;
            str7 = str5;
            httpResult = (HttpResult) objRequestFile$default;
            if (!(httpResult instanceof HttpResult.Success)) {
                if (!(httpResult instanceof HttpResult.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                failure = (HttpResult.Failure) httpResult;
                if (failure.getException() instanceof NotModifiedError) {
                    resourcePath4.getPath();
                    return this.localFileDataSource.readFile(this.applicationContext, str7);
                }
                resourcePath4.getPath();
                exception = failure.getException();
                if (exception != null) {
                    exception.getLocalizedMessage();
                }
                return null;
            }
            headers = ((HttpResult.Success) httpResult).getHeaders();
            if (headers != null) {
                preferenceRepository = this.preferenceRepository;
                c03262.L$0 = resourcePath4;
                c03262.L$1 = SpillingKt.nullOutSpilledVariable(cls4);
                c03262.L$2 = str7;
                c03262.L$3 = str6;
                c03262.L$4 = httpResult;
                c03262.L$5 = SpillingKt.nullOutSpilledVariable(str8);
                c03262.Z$0 = z2;
                c03262.I$0 = 0;
                c03262.label = i;
                if (preferenceRepository.setPreferenceString(str7, str8, c03262) != coroutine_suspended) {
                    httpResult2 = httpResult;
                    str9 = str7;
                    str7 = str9;
                    httpResult = httpResult2;
                }
            }
            String strValueOf4 = String.valueOf(((HttpResult.Success) httpResult).getData());
            this.localFileDataSource.writeFile(str7, strValueOf4);
            resourcePath4.getPath();
            return strValueOf4;
        }
        return coroutine_suspended;
    }

    private final List<Pair<String, String>> getMyExperienceTemplateList(OnePlatformUiConfig onePlatformUiConfig) {
        List<String> template = onePlatformUiConfig.getMyExperience().getTemplate();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(template, 10));
        Iterator<T> it = template.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(StringsKt.replace$default((String) it2.next(), "_", "-", false, 4, (Object) null));
        }
        ArrayList<String> arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add("ui-" + ((String) it3.next()));
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (String str : arrayList3) {
            List<String> allSupportedLocales$default = LocaleUtility.getAllSupportedLocales$default(LocaleUtility.INSTANCE, false, 1, null);
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(allSupportedLocales$default, 10));
            for (String str2 : allSupportedLocales$default) {
                arrayList5.add(TuplesKt.to(getTemplateURLPath(str2, str), this.dataFileRepository.formatFileName(getTemplateFilePath(str2, str))));
            }
            arrayList4.add(arrayList5);
        }
        return CollectionsKt.flatten(arrayList4);
    }

    private final String getTemplateFilePath(String locale, String template) {
        String str = "_";
        if (!StringsKt.isBlank(locale)) {
            str = "_" + locale;
        }
        String str2 = String.format(TEMPLATE_PROPERTY_FILE_PATH, Arrays.copyOf(new Object[]{template, str}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    private final String getTemplateURLPath(String locale, String template) {
        if (!StringsKt.isBlank(locale)) {
            locale = "/" + locale;
        }
        String str = String.format(TEMPLATE_PROPERTY_URL_PATH, Arrays.copyOf(new Object[]{locale, template}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final List<Pair<String, String>> getUiConfigPoiLocationConfigUrlFilePathAndFileNameList(OnePlatformUiConfig onePlatformUiConfig, boolean z) {
        List<OnePlatformListing> listings = onePlatformUiConfig.getListings();
        ArrayList<String> arrayList = new ArrayList();
        Iterator<T> it = listings.iterator();
        while (it.hasNext()) {
            String storeCode = ((OnePlatformListing) it.next()).getStoreCode();
            String str = null;
            String poiLocationConfigUrl = storeCode != null ? OnePlatformUiConfigKt.getPoiLocationConfigUrl(storeCode) : null;
            if (poiLocationConfigUrl != null && !StringsKt.isBlank(poiLocationConfigUrl)) {
                str = poiLocationConfigUrl;
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (String str2 : arrayList) {
            String fileName = this.dataFileRepository.formatFileName(str2);
            if (z) {
                fileName = fileName.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(fileName, "toLowerCase(...)");
            }
            arrayList2.add(TuplesKt.to(str2, fileName));
        }
        return arrayList2;
    }

    static /* synthetic */ List getUiConfigPoiLocationConfigUrlFilePathAndFileNameList$default(DataResourceUseCase dataResourceUseCase, OnePlatformUiConfig onePlatformUiConfig, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return dataResourceUseCase.getUiConfigPoiLocationConfigUrlFilePathAndFileNameList(onePlatformUiConfig, z);
    }

    private final List<Pair<String, String>> getUiConfigStorePropertyUrlFilePathAndFileNameList(OnePlatformUiConfig onePlatformUiConfig) {
        String str;
        List<OnePlatformListing> listings = onePlatformUiConfig.getListings();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listings.iterator();
        while (it.hasNext()) {
            String storeCode = ((OnePlatformListing) it.next()).getStoreCode();
            Pair pair = null;
            String storePropertyUrl = storeCode != null ? OnePlatformUiConfigKt.getStorePropertyUrl(storeCode) : null;
            if (storePropertyUrl != null && !StringsKt.isBlank(storePropertyUrl)) {
                String locale$default = LocaleUtility.getLocale$default(LocaleUtility.INSTANCE, null, 1, null);
                if (StringsKt.isBlank(locale$default)) {
                    str = C4Constants.LogDomain.DEFAULT;
                } else if (StringsKt.startsWith$default(storePropertyUrl, "/", false, 2, (Object) null)) {
                    str = "/" + locale$default;
                } else {
                    str = "/" + locale$default + "/";
                }
                pair = TuplesKt.to(str + storePropertyUrl, this.dataFileRepository.formatFileName(StringsKt.replace$default(storePropertyUrl, ".json", "_" + locale$default + ".json", false, 4, (Object) null)));
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getWaitTimeFilePath(String locale, String poiCode) {
        if (poiCode.length() == 0) {
            return null;
        }
        String lowerCase = poiCode.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = "_";
        if (!StringsKt.isBlank(locale)) {
            str = "_" + locale;
        }
        String str2 = String.format(WAIT_TIME_PROPERTY_FILE_PATH, Arrays.copyOf(new Object[]{lowerCase, str}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0066  */
    private final List<Pair<String, String>> getWaitTimeFilePathAndFileNameList(OnePlatformUiConfig onePlatformUiConfig) {
        Pair pair;
        List<OnePlatformListing> listings = onePlatformUiConfig.getListings();
        ArrayList<String> arrayList = new ArrayList();
        Iterator<T> it = listings.iterator();
        while (it.hasNext()) {
            String storeCode = ((OnePlatformListing) it.next()).getStoreCode();
            if (storeCode != null) {
                arrayList.add(storeCode);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (String str : arrayList) {
            List<String> allSupportedLocales$default = LocaleUtility.getAllSupportedLocales$default(LocaleUtility.INSTANCE, false, 1, null);
            ArrayList arrayList3 = new ArrayList();
            for (String str2 : allSupportedLocales$default) {
                String waitTimeURLPath = getWaitTimeURLPath(str2, str);
                if (waitTimeURLPath == null) {
                    pair = null;
                } else {
                    String lowerCase = str.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String waitTimeFilePath = getWaitTimeFilePath(str2, lowerCase);
                    if (waitTimeFilePath == null) {
                        pair = null;
                    } else {
                        pair = TuplesKt.to(waitTimeURLPath, this.dataFileRepository.formatFileName(waitTimeFilePath));
                    }
                }
                if (pair != null) {
                    arrayList3.add(pair);
                }
            }
            arrayList2.add(arrayList3);
        }
        return CollectionsKt.flatten(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getWaitTimeURLPath(String locale, String poiCode) {
        if (poiCode.length() == 0) {
            return null;
        }
        if (!StringsKt.isBlank(locale)) {
            locale = "/" + locale;
        }
        String lowerCase = poiCode.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = String.format(WAIT_TIME_PROPERTY_URL_PATH, Arrays.copyOf(new Object[]{locale, lowerCase}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object downloadCommonPropertyFiles(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        DataResourceUseCase dataResourceUseCase;
        String str;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
                dataResourceUseCase = this;
            } else {
                dataResourceUseCase = this;
                anonymousClass1 = dataResourceUseCase.new AnonymousClass1(continuation);
            }
        } else {
            dataResourceUseCase = this;
            anonymousClass1 = dataResourceUseCase.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String locale$default = LocaleUtility.getLocale$default(LocaleUtility.INSTANCE, null, 1, null);
            if (StringsKt.isBlank(locale$default)) {
                str = C4Constants.LogDomain.DEFAULT;
            } else {
                str = "/" + locale$default + "/";
            }
            String str2 = str;
            UICommonPropertyPath[] uICommonPropertyPathArrValues = UICommonPropertyPath.values();
            ArrayList arrayList = new ArrayList(uICommonPropertyPathArrValues.length);
            int length = uICommonPropertyPathArrValues.length;
            int i3 = 0;
            while (i3 < length) {
                arrayList.add(i.b(q0.a(g1.b()), (CoroutineContext) null, (r0) null, new DataResourceUseCase$downloadCommonPropertyFiles$2$1(uICommonPropertyPathArrValues[i3], locale$default, dataResourceUseCase, str2, null), 3, (Object) null));
                i3++;
                dataResourceUseCase = this;
            }
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(locale$default);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass1.label = 1;
            if (f.a(arrayList, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(true);
    }

    public final Object downloadFileByPath(String str, Continuation<? super String> continuation) {
        return downloadFile$default(this, str + ".json", this.dataFileRepository.formatFileName(str), null, false, continuation, 12, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object downloadGeneralTranslationFiles(String str, Continuation<? super Map<String, String>> continuation) {
        C03221 c03221;
        if (continuation instanceof C03221) {
            c03221 = (C03221) continuation;
            int i = c03221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03221.label = i - Integer.MIN_VALUE;
            } else {
                c03221 = new C03221(continuation);
            }
        } else {
            c03221 = new C03221(continuation);
        }
        C03221 c03222 = c03221;
        Object objDownloadFile$default = c03222.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03222.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDownloadFile$default);
            String locale$default = LocaleUtility.getLocale$default(LocaleUtility.INSTANCE, null, 1, null);
            String str2 = StringsKt.isBlank(locale$default) ? C4Constants.LogDomain.DEFAULT : "/" + locale$default + "/";
            String str3 = str + ".json";
            String str4 = str + "_" + locale$default + ".json";
            String fileName = this.dataFileRepository.formatFileName(str4);
            c03222.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c03222.L$1 = SpillingKt.nullOutSpilledVariable(locale$default);
            c03222.L$2 = SpillingKt.nullOutSpilledVariable(str2);
            c03222.L$3 = SpillingKt.nullOutSpilledVariable(str3);
            c03222.L$4 = SpillingKt.nullOutSpilledVariable(str4);
            c03222.label = 1;
            objDownloadFile$default = downloadFile$default(this, str3, fileName, str2, false, c03222, 8, null);
            if (objDownloadFile$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDownloadFile$default);
        }
        String str5 = (String) objDownloadFile$default;
        if (str5 == null) {
            return null;
        }
        try {
            Type type = new TypeToken<Map<String, ? extends Map<String, ? extends String>>>() { // from class: com.disney.hkdlcore.domain.DataResourceUseCase$downloadGeneralTranslationFiles$listType$1
            }.getType();
            Gson gsonCreate = new GsonBuilder().create();
            Object objFromJson = gsonCreate == null ? gsonCreate.fromJson(str5, type) : GsonInstrumentation.fromJson(gsonCreate, str5, type);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            Map map = (Map) objFromJson;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
            for (Object obj : map.entrySet()) {
                Object key = ((Map.Entry) obj).getKey();
                String str6 = (String) ((Map) ((Map.Entry) obj).getValue()).get("txt");
                if (str6 == null) {
                    str6 = C4Constants.LogDomain.DEFAULT;
                }
                linkedHashMap.put(key, str6);
            }
            return linkedHashMap;
        } catch (Exception e) {
            e.toString();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object downloadOfflinePropertyFiles(String str, Continuation<? super Boolean> continuation) {
        C03231 c03231;
        if (continuation instanceof C03231) {
            c03231 = (C03231) continuation;
            int i = c03231.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03231.label = i - Integer.MIN_VALUE;
            } else {
                c03231 = new C03231(continuation);
            }
        } else {
            c03231 = new C03231(continuation);
        }
        Object obj = c03231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03231.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            List allSupportedLocales$default = LocaleUtility.getAllSupportedLocales$default(LocaleUtility.INSTANCE, false, 1, null);
            List list = allSupportedLocales$default;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(i.b(q0.a(g1.b()), (CoroutineContext) null, (r0) null, new DataResourceUseCase$downloadOfflinePropertyFiles$2$1((String) it.next(), str, this, null), 3, (Object) null));
            }
            c03231.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c03231.L$1 = SpillingKt.nullOutSpilledVariable(allSupportedLocales$default);
            c03231.label = 1;
            if (f.a(arrayList, c03231) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ee, code lost:
    
        if (kotlinx.coroutines.f.a(r11, r2) == r3) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object downloadOnePlatformUIConfig(Continuation<? super Boolean> continuation) {
        AnonymousClass2 anonymousClass2;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            int i = anonymousClass2.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        } else {
            anonymousClass2 = new AnonymousClass2(continuation);
        }
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass2.label = 1;
            if (downloadOnePlatformUiConfig(anonymousClass2) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(true);
        OnePlatformUiConfig uiConfig = this.uiConfigUseCase.getUiConfig();
        if (uiConfig == null) {
            return Boxing.boxBoolean(false);
        }
        List<Pair<String, String>> uiConfigStorePropertyUrlFilePathAndFileNameList = getUiConfigStorePropertyUrlFilePathAndFileNameList(uiConfig);
        List uiConfigPoiLocationConfigUrlFilePathAndFileNameList$default = getUiConfigPoiLocationConfigUrlFilePathAndFileNameList$default(this, uiConfig, false, 1, null);
        List<Pair<String, String>> myExperienceTemplateList = getMyExperienceTemplateList(uiConfig);
        List<Pair> listPlus = CollectionsKt.plus(CollectionsKt.plus(uiConfigStorePropertyUrlFilePathAndFileNameList, uiConfigPoiLocationConfigUrlFilePathAndFileNameList$default), myExperienceTemplateList);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
        for (Pair pair : listPlus) {
            arrayList.add(i.b(q0.a(g1.b()), (CoroutineContext) null, (r0) null, new DataResourceUseCase$downloadOnePlatformUIConfig$3$1(this, (String) pair.component1(), (String) pair.component2(), null), 3, (Object) null));
        }
        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(uiConfig);
        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(uiConfigStorePropertyUrlFilePathAndFileNameList);
        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(uiConfigPoiLocationConfigUrlFilePathAndFileNameList$default);
        anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(myExperienceTemplateList);
        anonymousClass2.label = 2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:45:0x0116  */
    /* JADX WARN: Code duplicated, block: B:46:0x011b  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object downloadS3Path(String str, String str2, String str3, String str4, boolean z, Continuation<? super String> continuation) throws NoWhenBranchMatchedException {
        C03251 c03251;
        int i;
        String str5;
        String str6;
        Object obj;
        boolean z2;
        String str7;
        HttpResult httpResult;
        List<String> list;
        String str8;
        HttpResult httpResult2;
        String str9;
        JSONObject jSONObject;
        String string;
        String str10 = str3;
        if (continuation instanceof C03251) {
            c03251 = (C03251) continuation;
            int i2 = c03251.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03251.label = i2 - Integer.MIN_VALUE;
            } else {
                c03251 = new C03251(continuation);
            }
        } else {
            c03251 = new C03251(continuation);
        }
        C03251 c03252 = c03251;
        Object obj2 = c03252.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c03252.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj2);
            NetworkManager networkManager = this.networkManager;
            NetworkDomain networkDomain = z ? NetworkDomain.WEBC_STORE : NetworkDomain.NONE;
            HTTPMethod hTTPMethod = HTTPMethod.GET;
            Map mapMapOf = str10 != null ? MapsKt.mapOf(TuplesKt.to(NetworkConstant.HEADER_IF_MODIFIED_SINCE, str10)) : null;
            c03252.L$0 = str;
            c03252.L$1 = str2;
            c03252.L$2 = str10;
            c03252.L$3 = str4;
            c03252.Z$0 = z;
            c03252.label = 1;
            NetworkDomain networkDomain2 = networkDomain;
            i = 2;
            Object objRequestFile$default = NetworkManager.requestFile$default(networkManager, networkDomain2, str4, str, hTTPMethod, null, JSONObject.class, false, mapMapOf, false, c03252, 336, null);
            if (objRequestFile$default != coroutine_suspended) {
                str5 = str;
                str6 = str2;
                obj = objRequestFile$default;
                z2 = z;
                str7 = str4;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            boolean z3 = c03252.Z$0;
            str7 = (String) c03252.L$3;
            String str11 = (String) c03252.L$2;
            str6 = (String) c03252.L$1;
            str5 = (String) c03252.L$0;
            ResultKt.throwOnFailure(obj2);
            z2 = z3;
            str10 = str11;
            obj = obj2;
            i = 2;
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            httpResult2 = (HttpResult) c03252.L$4;
            str9 = (String) c03252.L$1;
            ResultKt.throwOnFailure(obj2);
        }
        httpResult = httpResult2;
        str6 = str9;
        jSONObject = (JSONObject) ((HttpResult.Success) httpResult).getData();
        if (jSONObject == null) {
            string = jSONObject.toString();
        } else {
            string = JSONObjectInstrumentation.toString(jSONObject);
        }
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.localFileDataSource.writeFile(str6, string);
        return string;
        httpResult = (HttpResult) obj;
        if (!(httpResult instanceof HttpResult.Success)) {
            if (!(httpResult instanceof HttpResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            HttpResult.Failure failure = (HttpResult.Failure) httpResult;
            if (failure.getException() instanceof NotModifiedError) {
                return this.localFileDataSource.readFile(this.applicationContext, str6);
            }
            CustomError exception = failure.getException();
            if (exception != null) {
                exception.getLocalizedMessage();
            }
            return null;
        }
        Map<String, List<String>> headers = ((HttpResult.Success) httpResult).getHeaders();
        if (headers != null && (list = headers.get(NetworkConstant.HEADER_LAST_MODIFIED)) != null && (str8 = (String) CollectionsKt.firstOrNull(list)) != null) {
            PreferenceRepository preferenceRepository = this.preferenceRepository;
            c03252.L$0 = str5;
            c03252.L$1 = str6;
            c03252.L$2 = str10;
            c03252.L$3 = str7;
            c03252.L$4 = httpResult;
            c03252.L$5 = SpillingKt.nullOutSpilledVariable(str8);
            c03252.Z$0 = z2;
            c03252.I$0 = 0;
            c03252.label = i;
            if (preferenceRepository.setPreferenceString(str6, str8, c03252) != coroutine_suspended) {
                httpResult2 = httpResult;
                str9 = str6;
                httpResult = httpResult2;
                str6 = str9;
            }
            return coroutine_suspended;
        }
        jSONObject = (JSONObject) ((HttpResult.Success) httpResult).getData();
        if (jSONObject == null) {
            string = jSONObject.toString();
        } else {
            string = JSONObjectInstrumentation.toString(jSONObject);
        }
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.localFileDataSource.writeFile(str6, string);
        return string;
    }

    public final Object downloadS3Task(HKDLCommonResourceManager.ResourcePath resourcePath, Continuation<? super String> continuation) {
        return downloadS3TaskInternal(resourcePath, JSONObject.class, true, continuation);
    }

    public final Object downloadS3TaskJsonArray(HKDLCommonResourceManager.ResourcePath resourcePath, Continuation<? super String> continuation) {
        return downloadS3TaskInternal(resourcePath, String.class, false, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008e, code lost:
    
        if (r3 == r0) goto L27;
     */
    @Deprecated(message = "Use retrofit on the future.")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object downloadS3TaskWithRetrofit(HKDLCommonResourceManager.ResourcePath resourcePath, Continuation<? super String> continuation) {
        C03271 c03271;
        String fileName;
        File file;
        String str;
        Object preferenceString;
        String str2;
        String str3;
        String str4;
        if (continuation instanceof C03271) {
            c03271 = (C03271) continuation;
            int i = c03271.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03271.label = i - Integer.MIN_VALUE;
            } else {
                c03271 = new C03271(continuation);
            }
        } else {
            c03271 = new C03271(continuation);
        }
        C03271 c03272 = c03271;
        Object objDownloadS3Path$default = c03272.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03272.label;
        if (i2 != 0) {
            if (i2 == 1) {
                File file2 = (File) c03272.L$2;
                fileName = (String) c03272.L$1;
                HKDLCommonResourceManager.ResourcePath resourcePath2 = (HKDLCommonResourceManager.ResourcePath) c03272.L$0;
                ResultKt.throwOnFailure(objDownloadS3Path$default);
                file = file2;
                resourcePath = resourcePath2;
                preferenceString = objDownloadS3Path$default;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = (String) c03272.L$1;
                ResultKt.throwOnFailure(objDownloadS3Path$default);
            }
            str4 = (String) objDownloadS3Path$default;
            if (str4 == null) {
                return null;
            }
            this.localFileDataSource.writeFile(str3, str4);
            return str4;
        }
        ResultKt.throwOnFailure(objDownloadS3Path$default);
        fileName = resourcePath.getFileName();
        file = new File(this.applicationContext.getFilesDir(), resourcePath.getFileName());
        if (file.exists()) {
            PreferenceRepository preferenceRepository = this.preferenceRepository;
            String fileName2 = resourcePath.getFileName();
            c03272.L$0 = resourcePath;
            c03272.L$1 = fileName;
            c03272.L$2 = SpillingKt.nullOutSpilledVariable(file);
            c03272.label = 1;
            preferenceString = preferenceRepository.getPreferenceString(fileName2, c03272);
        } else {
            str = null;
            str2 = fileName;
            DataFileRepository dataFileRepository = this.dataFileRepository;
            String str5 = resourcePath.getPath() + ".json";
            c03272.L$0 = SpillingKt.nullOutSpilledVariable(resourcePath);
            c03272.L$1 = str2;
            c03272.L$2 = SpillingKt.nullOutSpilledVariable(str);
            c03272.L$3 = SpillingKt.nullOutSpilledVariable(file);
            c03272.label = 2;
            objDownloadS3Path$default = DataFileRepository.downloadS3Path$default(dataFileRepository, str5, str2, str, null, false, c03272, 16, null);
            if (objDownloadS3Path$default != coroutine_suspended) {
                str3 = str2;
                str4 = (String) objDownloadS3Path$default;
                if (str4 == null) {
                    return null;
                }
                this.localFileDataSource.writeFile(str3, str4);
                return str4;
            }
        }
        return coroutine_suspended;
        str = (String) preferenceString;
        str2 = fileName;
        DataFileRepository dataFileRepository2 = this.dataFileRepository;
        String str6 = resourcePath.getPath() + ".json";
        c03272.L$0 = SpillingKt.nullOutSpilledVariable(resourcePath);
        c03272.L$1 = str2;
        c03272.L$2 = SpillingKt.nullOutSpilledVariable(str);
        c03272.L$3 = SpillingKt.nullOutSpilledVariable(file);
        c03272.label = 2;
        objDownloadS3Path$default = DataFileRepository.downloadS3Path$default(dataFileRepository2, str6, str2, str, null, false, c03272, 16, null);
        if (objDownloadS3Path$default != coroutine_suspended) {
            str3 = str2;
            str4 = (String) objDownloadS3Path$default;
            if (str4 == null) {
                return null;
            }
            this.localFileDataSource.writeFile(str3, str4);
            return str4;
        }
        return coroutine_suspended;
    }

    public final Object formatFileName(String str, Continuation<? super String> continuation) {
        return this.dataFileRepository.formatFileName(str);
    }

    public final Object getSharedPreferenceData(String str, Continuation<? super String> continuation) {
        return this.preferenceRepository.getPreferenceString(str, continuation);
    }

    public final Map<String, String> getTemplateContent(String templateName) {
        Object obj;
        Intrinsics.checkNotNullParameter(templateName, "templateName");
        LinkedHashMap linkedHashMap = null;
        String lowerCase = StringsKt.replace$default(StringsKt.replace$default(getTemplateFilePath(LocaleUtility.getLocale$default(LocaleUtility.INSTANCE, null, 1, null), "ui-" + templateName), "/", "_", false, 4, (Object) null), "-", "_", false, 4, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String fileByFilePath = this.dataFileRepository.readFileByFilePath(lowerCase);
        if (fileByFilePath != null && StringsKt.isBlank(fileByFilePath)) {
            return null;
        }
        if (fileByFilePath == null) {
            String strRemoveSuffix = StringsKt.removeSuffix(lowerCase, ".json");
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(this.dataFileRepository.getRawFileContent(strRemoveSuffix));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            fileByFilePath = (String) obj;
            if (fileByFilePath == null) {
                return null;
            }
        }
        Map map = (Map) new q.b().a(new a()).e().d(s.j(Map.class, new Type[]{String.class, s.j(Map.class, new Type[]{String.class, String.class})})).fromJson(fileByFilePath);
        if (map != null) {
            linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                String str = (String) ((Map) entry.getValue()).get("txt");
                if (str == null) {
                    str = C4Constants.LogDomain.DEFAULT;
                }
                linkedHashMap.put(key, str);
            }
        }
        return linkedHashMap;
    }

    public final Object getWaitTimeContent(String str, Continuation<? super String> continuation) {
        return i.g(g1.b(), new C03282(str, null), continuation);
    }

    public final Object removeDownloadedResources(Continuation<? super Unit> continuation) {
        this.localFileDataSource.removeDownloadedResources();
        return Unit.INSTANCE;
    }

    public final Object removeFile(String str, Continuation<? super Unit> continuation) {
        this.localFileDataSource.removeFile(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x014c  */
    /* JADX WARN: Code duplicated, block: B:26:0x01af  */
    /* JADX WARN: Code duplicated, block: B:30:0x0211  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0211 -> B:31:0x0221). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object removeOnePlatformUiConfigFile(kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instruction units count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.hkdlcore.domain.DataResourceUseCase.removeOnePlatformUiConfigFile(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object removeSharedPreferenceData(String str, Continuation<? super Unit> continuation) {
        Object objRemovePreferenceString = this.preferenceRepository.removePreferenceString(str, continuation);
        return objRemovePreferenceString == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRemovePreferenceString : Unit.INSTANCE;
    }

    public final Object setSharedPreferenceData(String str, String str2, Continuation<? super Unit> continuation) {
        Object preferenceString = this.preferenceRepository.setPreferenceString(str, str2, continuation);
        return preferenceString == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? preferenceString : Unit.INSTANCE;
    }
}
