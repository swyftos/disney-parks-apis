package expo.modules.filesystem;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import android.util.Log;
import androidx.core.content.FileProvider;
import androidx.documentfile.provider.DocumentFile;
import androidx.tracing.Trace;
import com.appdynamics.eumagent.runtime.networkrequests.OkHttp3;
import com.urbanairship.android.layout.environment.ThomasState;
import expo.modules.core.errors.ModuleDestroyedException;
import expo.modules.interfaces.filesystem.FilePermissionModuleInterface;
import expo.modules.interfaces.filesystem.Permission;
import expo.modules.interfaces.permissions.PermissionsResponse;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.events.BasicEventListener;
import expo.modules.kotlin.events.EventListener;
import expo.modules.kotlin.events.EventListenerWithSenderAndPayload;
import expo.modules.kotlin.events.EventName;
import expo.modules.kotlin.events.OnActivityResultPayload;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.functions.AsyncFunctionComponent;
import expo.modules.kotlin.functions.AsyncFunctionWithPromiseComponent;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeProvider;
import expo.modules.kotlin.types.LazyKType;
import expo.modules.kotlin.types.TypeConverterProvider;
import gherkin.GherkinLanguageConstants;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.math.BigInteger;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import okio.Source;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0005WXYZ[B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0012\u001a\u00020\u0013H\u0017J\f\u0010\u0014\u001a\u00020\u0015*\u00020\u0016H\u0002J\f\u0010\u0017\u001a\u00020\u0015*\u00020\u0016H\u0002J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u001a\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000eH\u0002J\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u0006\u0010 \u001a\u00020\u0016H\u0002J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010 \u001a\u00020\u0016H\u0002J \u0010\"\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u000eH\u0002J\u0018\u0010\"\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u001dH\u0002J\u0010\u0010%\u001a\u00020&2\u0006\u0010 \u001a\u00020\u0016H\u0002J\u0012\u0010'\u001a\u00020&2\b\u0010(\u001a\u0004\u0018\u00010\u000eH\u0003J \u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u00020\u001aH\u0002J(\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u000e2\u0006\u00104\u001a\u00020\u000e2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0002J \u00109\u001a\u00020:2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u00100\u001a\u00020\u001aH\u0002J\u0018\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020>H\u0082@¢\u0006\u0002\u0010?J\u0010\u0010C\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u001aH\u0002J\u0010\u0010D\u001a\u00020\u00152\u0006\u00100\u001a\u00020\u001aH\u0002J\u0010\u0010E\u001a\u00020F2\u0006\u00100\u001a\u00020\u001aH\u0002J\u0010\u0010G\u001a\u00020&2\u0006\u0010 \u001a\u00020\u0016H\u0002J\u0010\u0010H\u001a\u00020I2\u0006\u0010 \u001a\u00020\u0016H\u0002J\u0012\u0010J\u001a\u0004\u0018\u00010+2\u0006\u0010 \u001a\u00020\u0016H\u0002J\f\u0010K\u001a\u00020\u001a*\u00020\u0016H\u0002J\u0010\u0010N\u001a\u00020\u000e2\u0006\u0010O\u001a\u00020\u000eH\u0002J\u0010\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020&H\u0002J\u0010\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020VH\u0002R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010@\u001a\u0004\u0018\u00010\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0018\u0010L\u001a\u00020.*\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006\\"}, d2 = {"Lexpo/modules/filesystem/FileSystemModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "client", "Lokhttp3/OkHttpClient;", "dirPermissionsRequest", "Lexpo/modules/kotlin/Promise;", "taskHandlers", "", "", "Lexpo/modules/filesystem/FileSystemModule$TaskHandler;", "moduleCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "checkIfFileExists", "", "Landroid/net/Uri;", "checkIfFileDirExists", "ensureDirExists", "dir", "Ljava/io/File;", "permissionsForPath", "Ljava/util/EnumSet;", "Lexpo/modules/interfaces/filesystem/Permission;", "path", "permissionsForUri", "uri", "permissionsForSAFUri", "ensurePermission", "permission", "errorMsg", "openAssetInputStream", "Ljava/io/InputStream;", "openResourceInputStream", "resourceName", "transformFilesFromSAF", "documentFile", "Landroidx/documentfile/provider/DocumentFile;", "outputDir", "copy", "", "contentUriFromFile", "file", "createUploadRequest", "Lokhttp3/Request;", "url", "fileUriString", "options", "Lexpo/modules/filesystem/FileSystemUploadOptions;", "decorator", "Lexpo/modules/filesystem/RequestBodyDecorator;", "createRequestBody", "Lokhttp3/RequestBody;", "downloadResumableTask", "", "params", "Lexpo/modules/filesystem/FileSystemModule$DownloadResumableTaskParams;", "(Lexpo/modules/filesystem/FileSystemModule$DownloadResumableTaskParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "okHttpClient", "getOkHttpClient", "()Lokhttp3/OkHttpClient;", "md5", "forceDelete", "getFileSize", "", "getInputStream", "getOutputStream", "Ljava/io/OutputStream;", "getNearestSAFFile", "toFile", "isSAFUri", "(Landroid/net/Uri;)Z", "parseFileUri", "uriStr", "getInputStreamBytes", "", "inputStream", "translateHeaders", "Landroid/os/Bundle;", "headers", "Lokhttp3/Headers;", "DownloadResumableTaskParams", "TaskHandler", "DownloadTaskHandler", "ProgressResponseBody", "ProgressListener", "expo-file-system_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileSystemModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileSystemModule.kt\nexpo/modules/filesystem/FileSystemModule\n+ 2 Module.kt\nexpo/modules/kotlin/modules/ModuleKt\n+ 3 ExpoTrace.kt\nexpo/modules/kotlin/tracing/ExpoTraceKt\n+ 4 Trace.kt\nandroidx/tracing/TraceKt\n+ 5 ModuleDefinitionBuilder.kt\nexpo/modules/kotlin/modules/InternalModuleDefinitionBuilder\n+ 6 ObjectDefinitionBuilder.kt\nexpo/modules/kotlin/objects/ObjectDefinitionBuilder\n+ 7 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeKt\n+ 8 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeProvider\n+ 9 UntypedAsyncFunctionComponent.kt\nexpo/modules/kotlin/functions/UntypedAsyncFunctionComponentKt\n+ 10 EnforceType.kt\nexpo/modules/kotlin/types/EnforceTypeKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 13 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 14 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1128:1\n61#2:1129\n14#3:1130\n25#3:1131\n27#4,3:1132\n31#4:2262\n110#5,2:1135\n166#5,3:2257\n124#5,2:2260\n259#6:1137\n262#6,3:1193\n259#6:1196\n262#6,3:1253\n284#6:1256\n287#6,3:1324\n259#6:1327\n262#6,3:1384\n243#6,8:1387\n251#6,2:1440\n243#6,8:1442\n251#6,2:1495\n259#6:1497\n262#6,3:1554\n243#6,8:1557\n251#6,2:1610\n233#6:1612\n234#6,2:1639\n233#6:1641\n234#6,2:1668\n243#6,8:1670\n251#6,2:1723\n243#6,8:1725\n251#6,2:1778\n259#6:1780\n262#6,3:1837\n284#6:1840\n287#6,3:1908\n272#6:1911\n275#6,3:1931\n322#6:1934\n325#6,3:1976\n347#6:1979\n350#6,3:2032\n322#6:2035\n325#6,3:2077\n243#6,8:2080\n251#6,2:2133\n372#6:2135\n375#6,3:2199\n243#6,8:2202\n251#6,2:2255\n181#7,8:1138\n168#7:1146\n158#7,8:1149\n189#7:1157\n168#7:1158\n158#7,8:1159\n181#7,8:1197\n168#7:1205\n158#7,8:1208\n189#7:1216\n168#7:1217\n158#7,8:1218\n187#7:1226\n193#7,9:1257\n168#7:1266\n158#7,8:1269\n202#7:1277\n168#7:1278\n158#7,8:1279\n203#7:1287\n168#7:1288\n158#7,8:1289\n200#7:1297\n181#7,8:1328\n168#7:1336\n158#7,8:1339\n189#7:1347\n168#7:1348\n158#7,8:1349\n187#7:1357\n171#7,7:1395\n168#7:1402\n158#7,8:1405\n176#7:1413\n171#7,7:1450\n168#7:1457\n158#7,8:1460\n176#7:1468\n181#7,8:1498\n168#7:1506\n158#7,8:1509\n189#7:1517\n168#7:1518\n158#7,8:1519\n187#7:1527\n171#7,7:1565\n168#7:1572\n158#7,8:1575\n176#7:1583\n171#7,7:1678\n168#7:1685\n158#7,8:1688\n176#7:1696\n171#7,7:1733\n168#7:1740\n158#7,8:1743\n176#7:1751\n181#7,8:1781\n168#7:1789\n158#7,8:1792\n189#7:1800\n168#7:1801\n158#7,8:1802\n187#7:1810\n193#7,9:1841\n168#7:1850\n158#7,8:1853\n202#7:1861\n168#7:1862\n158#7,8:1863\n203#7:1871\n168#7:1872\n158#7,8:1873\n200#7:1881\n171#7,7:1912\n168#7:1919\n158#7,8:1922\n176#7:1930\n193#7,9:1935\n168#7:1944\n158#7,8:1947\n202#7:1955\n168#7:1956\n158#7,8:1957\n203#7:1965\n168#7:1966\n158#7,8:1967\n200#7:1975\n207#7,10:1980\n168#7:1990\n158#7,8:1993\n217#7:2001\n168#7:2002\n158#7,8:2003\n218#7:2011\n168#7:2012\n158#7,8:2013\n219#7:2021\n168#7:2022\n158#7,8:2023\n215#7:2031\n193#7,9:2036\n168#7:2045\n158#7,8:2048\n202#7:2056\n168#7:2057\n158#7,8:2058\n203#7:2066\n168#7:2067\n158#7,8:2068\n200#7:2076\n171#7,7:2088\n168#7:2095\n158#7,8:2098\n176#7:2106\n223#7,11:2136\n168#7:2147\n158#7,8:2150\n234#7:2158\n168#7:2159\n158#7,8:2160\n235#7:2168\n168#7:2169\n158#7,8:2170\n236#7:2178\n168#7:2179\n158#7,8:2180\n237#7:2188\n168#7:2189\n158#7,8:2190\n232#7:2198\n171#7,7:2210\n168#7:2217\n158#7,8:2220\n176#7:2228\n143#8,2:1147\n143#8,2:1206\n143#8,2:1267\n143#8,2:1337\n143#8,2:1403\n143#8,2:1458\n143#8,2:1507\n143#8,2:1573\n143#8,2:1686\n143#8,2:1741\n143#8,2:1790\n143#8,2:1851\n143#8,2:1920\n143#8,2:1945\n143#8,2:1991\n143#8,2:2046\n143#8,2:2096\n143#8,2:2148\n143#8,2:2218\n13#9,6:1167\n19#9,19:1174\n13#9,6:1227\n19#9,19:1234\n13#9,6:1298\n19#9,19:1305\n13#9,6:1358\n19#9,19:1365\n13#9,6:1414\n19#9,19:1421\n13#9,6:1469\n19#9,19:1476\n13#9,6:1528\n19#9,19:1535\n13#9,6:1584\n19#9,19:1591\n13#9,6:1613\n19#9,19:1620\n13#9,6:1642\n19#9,19:1649\n13#9,6:1697\n19#9,19:1704\n13#9,6:1752\n19#9,19:1759\n13#9,6:1811\n19#9,19:1818\n13#9,6:1882\n19#9,19:1889\n13#9,6:2107\n19#9,19:2114\n13#9,6:2229\n19#9,19:2236\n11#10:1173\n11#10:1233\n11#10:1304\n11#10:1364\n11#10:1420\n11#10:1475\n11#10:1534\n11#10:1590\n11#10:1619\n11#10:1648\n11#10:1703\n11#10:1758\n11#10:1817\n11#10:1888\n11#10:2113\n11#10:2235\n1#11:2263\n216#12,2:2264\n216#12,2:2266\n11165#13:2268\n11500#13,3:2269\n2737#14,7:2272\n*S KotlinDebug\n*F\n+ 1 FileSystemModule.kt\nexpo/modules/filesystem/FileSystemModule\n*L\n89#1:1129\n89#1:1130\n89#1:1131\n89#1:1132,3\n89#1:2262\n103#1:1135,2\n708#1:2257,3\n730#1:2260,2\n112#1:1137\n112#1:1193,3\n172#1:1196\n172#1:1253,3\n203#1:1256\n203#1:1324,3\n217#1:1327\n217#1:1384,3\n256#1:1387,8\n256#1:1440,2\n283#1:1442,8\n283#1:1495,2\n344#1:1497\n344#1:1554,3\n362#1:1557,8\n362#1:1610,2\n379#1:1612\n379#1:1639,2\n388#1:1641\n388#1:1668,2\n397#1:1670,8\n397#1:1723,2\n411#1:1725,8\n411#1:1778,2\n427#1:1780\n427#1:1837,3\n446#1:1840\n446#1:1908,3\n463#1:1911\n463#1:1931,3\n478#1:1934\n478#1:1976,3\n507#1:1979\n507#1:2032,3\n559#1:2035\n559#1:2077,3\n621#1:2080,8\n621#1:2133,2\n626#1:2135\n626#1:2199,3\n691#1:2202,8\n691#1:2255,2\n112#1:1138,8\n112#1:1146\n112#1:1149,8\n112#1:1157\n112#1:1158\n112#1:1159,8\n172#1:1197,8\n172#1:1205\n172#1:1208,8\n172#1:1216\n172#1:1217\n172#1:1218,8\n172#1:1226\n203#1:1257,9\n203#1:1266\n203#1:1269,8\n203#1:1277\n203#1:1278\n203#1:1279,8\n203#1:1287\n203#1:1288\n203#1:1289,8\n203#1:1297\n217#1:1328,8\n217#1:1336\n217#1:1339,8\n217#1:1347\n217#1:1348\n217#1:1349,8\n217#1:1357\n256#1:1395,7\n256#1:1402\n256#1:1405,8\n256#1:1413\n283#1:1450,7\n283#1:1457\n283#1:1460,8\n283#1:1468\n344#1:1498,8\n344#1:1506\n344#1:1509,8\n344#1:1517\n344#1:1518\n344#1:1519,8\n344#1:1527\n362#1:1565,7\n362#1:1572\n362#1:1575,8\n362#1:1583\n397#1:1678,7\n397#1:1685\n397#1:1688,8\n397#1:1696\n411#1:1733,7\n411#1:1740\n411#1:1743,8\n411#1:1751\n427#1:1781,8\n427#1:1789\n427#1:1792,8\n427#1:1800\n427#1:1801\n427#1:1802,8\n427#1:1810\n446#1:1841,9\n446#1:1850\n446#1:1853,8\n446#1:1861\n446#1:1862\n446#1:1863,8\n446#1:1871\n446#1:1872\n446#1:1873,8\n446#1:1881\n463#1:1912,7\n463#1:1919\n463#1:1922,8\n463#1:1930\n478#1:1935,9\n478#1:1944\n478#1:1947,8\n478#1:1955\n478#1:1956\n478#1:1957,8\n478#1:1965\n478#1:1966\n478#1:1967,8\n478#1:1975\n507#1:1980,10\n507#1:1990\n507#1:1993,8\n507#1:2001\n507#1:2002\n507#1:2003,8\n507#1:2011\n507#1:2012\n507#1:2013,8\n507#1:2021\n507#1:2022\n507#1:2023,8\n507#1:2031\n559#1:2036,9\n559#1:2045\n559#1:2048,8\n559#1:2056\n559#1:2057\n559#1:2058,8\n559#1:2066\n559#1:2067\n559#1:2068,8\n559#1:2076\n621#1:2088,7\n621#1:2095\n621#1:2098,8\n621#1:2106\n626#1:2136,11\n626#1:2147\n626#1:2150,8\n626#1:2158\n626#1:2159\n626#1:2160,8\n626#1:2168\n626#1:2169\n626#1:2170,8\n626#1:2178\n626#1:2179\n626#1:2180,8\n626#1:2188\n626#1:2189\n626#1:2190,8\n626#1:2198\n691#1:2210,7\n691#1:2217\n691#1:2220,8\n691#1:2228\n112#1:1147,2\n172#1:1206,2\n203#1:1267,2\n217#1:1337,2\n256#1:1403,2\n283#1:1458,2\n344#1:1507,2\n362#1:1573,2\n397#1:1686,2\n411#1:1741,2\n427#1:1790,2\n446#1:1851,2\n463#1:1920,2\n478#1:1945,2\n507#1:1991,2\n559#1:2046,2\n621#1:2096,2\n626#1:2148,2\n691#1:2218,2\n112#1:1167,6\n112#1:1174,19\n172#1:1227,6\n172#1:1234,19\n203#1:1298,6\n203#1:1305,19\n217#1:1358,6\n217#1:1365,19\n256#1:1414,6\n256#1:1421,19\n283#1:1469,6\n283#1:1476,19\n344#1:1528,6\n344#1:1535,19\n362#1:1584,6\n362#1:1591,19\n379#1:1613,6\n379#1:1620,19\n388#1:1642,6\n388#1:1649,19\n397#1:1697,6\n397#1:1704,19\n411#1:1752,6\n411#1:1759,19\n427#1:1811,6\n427#1:1818,19\n446#1:1882,6\n446#1:1889,19\n621#1:2107,6\n621#1:2114,19\n691#1:2229,6\n691#1:2236,19\n112#1:1173\n172#1:1233\n203#1:1304\n217#1:1364\n256#1:1420\n283#1:1475\n344#1:1534\n362#1:1590\n379#1:1619\n388#1:1648\n397#1:1703\n411#1:1758\n427#1:1817\n446#1:1888\n621#1:2113\n691#1:2235\n886#1:2264,2\n903#1:2266,2\n1049#1:2268\n1049#1:2269,3\n1049#1:2272,7\n*E\n"})
public class FileSystemModule extends Module {
    private OkHttpClient client;
    private Promise dirPermissionsRequest;
    private final Map taskHandlers = new HashMap();
    private final CoroutineScope moduleCoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault());

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bà\u0080\u0001\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lexpo/modules/filesystem/FileSystemModule$ProgressListener;", "", "update", "", "bytesRead", "", "contentLength", "done", "", "expo-file-system_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface ProgressListener {
        void update(long bytesRead, long contentLength, boolean done);
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FileSystemUploadType.values().length];
            try {
                iArr[FileSystemUploadType.BINARY_CONTENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FileSystemUploadType.MULTIPART.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Context getContext() throws Exceptions.AppContextLost {
        Context reactContext = getAppContext().getReactContext();
        if (reactContext != null) {
            return reactContext;
        }
        throw new Exceptions.AppContextLost();
    }

    @Override // expo.modules.kotlin.modules.Module
    @SuppressLint({"WrongConstant", "DiscouragedApi"})
    @NotNull
    public ModuleDefinitionData definition() {
        AsyncFunctionComponent stringAsyncFunctionComponent;
        AsyncFunctionComponent stringAsyncFunctionComponent2;
        AsyncFunctionComponent stringAsyncFunctionComponent3;
        AsyncFunctionComponent stringAsyncFunctionComponent4;
        AsyncFunctionComponent asyncFunctionWithPromiseComponent;
        AsyncFunctionComponent stringAsyncFunctionComponent5;
        AsyncFunctionComponent asyncFunctionWithPromiseComponent2;
        AsyncFunctionComponent stringAsyncFunctionComponent6;
        AsyncFunctionComponent stringAsyncFunctionComponent7;
        AsyncFunctionComponent asyncFunctionWithPromiseComponent3;
        AsyncFunctionComponent stringAsyncFunctionComponent8;
        AsyncFunctionComponent stringAsyncFunctionComponent9;
        AsyncFunctionComponent stringAsyncFunctionComponent10;
        AsyncFunctionComponent asyncFunctionWithPromiseComponent4;
        AsyncFunctionComponent stringAsyncFunctionComponent11;
        AsyncFunctionComponent asyncFunctionWithPromiseComponent5;
        AsyncFunctionComponent stringAsyncFunctionComponent12;
        AsyncFunctionComponent stringAsyncFunctionComponent13;
        AsyncFunctionComponent untypedAsyncFunctionComponent;
        AsyncFunctionComponent stringAsyncFunctionComponent14;
        AsyncFunctionComponent asyncFunctionWithPromiseComponent6;
        Trace.beginSection("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            final ModuleDefinitionBuilder moduleDefinitionBuilder = new ModuleDefinitionBuilder(this);
            moduleDefinitionBuilder.Name("ExponentFileSystem");
            moduleDefinitionBuilder.Constants(TuplesKt.to("documentDirectory", Uri.fromFile(getContext().getFilesDir()) + "/"), TuplesKt.to("cacheDirectory", Uri.fromFile(getContext().getCacheDir()) + "/"), TuplesKt.to("bundleDirectory", "asset:///"));
            moduleDefinitionBuilder.Events("expo-file-system.downloadProgress", "expo-file-system.uploadProgress");
            Map<EventName, EventListener> eventListeners = moduleDefinitionBuilder.getEventListeners();
            EventName eventName = EventName.MODULE_CREATE;
            eventListeners.put(eventName, new BasicEventListener(eventName, new Function0<Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$OnCreate$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    try {
                        FileSystemModule fileSystemModule = this.this$0;
                        File filesDir = fileSystemModule.getContext().getFilesDir();
                        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
                        fileSystemModule.ensureDirExists(filesDir);
                        FileSystemModule fileSystemModule2 = this.this$0;
                        File cacheDir = fileSystemModule2.getContext().getCacheDir();
                        Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
                        fileSystemModule2.ensureDirExists(cacheDir);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }));
            TypeConverterProvider converters = moduleDefinitionBuilder.getConverters();
            AnyTypeProvider anyTypeProvider = AnyTypeProvider.INSTANCE;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
            Boolean bool = Boolean.FALSE;
            AnyType anyType = anyTypeProvider.getTypesMap().get(new Pair(orCreateKotlinClass, bool));
            if (anyType == null) {
                anyType = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters);
            }
            AnyType anyType2 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(InfoOptions.class), bool));
            if (anyType2 == null) {
                anyType2 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(InfoOptions.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(InfoOptions.class);
                    }
                }), converters);
            }
            AnyType[] anyTypeArr = {anyType, anyType2};
            Function1<Object[], Bundle> function1 = new Function1<Object[], Bundle>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$3
                /* JADX WARN: Code duplicated, block: B:41:0x0134 A[Catch: FileNotFoundException -> 0x017f, TryCatch #0 {FileNotFoundException -> 0x017f, blocks: (B:27:0x00f9, B:29:0x00ff, B:34:0x010e, B:36:0x0114, B:43:0x013c, B:45:0x0162, B:47:0x0179, B:48:0x017e, B:37:0x0123, B:40:0x012a, B:41:0x0134), top: B:51:0x00f9 }] */
                @Override // kotlin.jvm.functions.Function1
                public final Bundle invoke(Object[] objArr) throws IOException {
                    Uri uri;
                    Bundle bundle;
                    InputStream inputStreamOpenResourceInputStream;
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj = objArr[0];
                    InfoOptions infoOptions = (InfoOptions) objArr[1];
                    String strSlashifyFilePath = FileSystemModuleKt.slashifyFilePath((String) obj);
                    Uri uri2 = Uri.parse(strSlashifyFilePath);
                    if (Intrinsics.areEqual(uri2.getScheme(), "file")) {
                        FileSystemModule fileSystemModule = this.this$0;
                        Intrinsics.checkNotNull(strSlashifyFilePath, "null cannot be cast to non-null type kotlin.String");
                        strSlashifyFilePath = fileSystemModule.parseFileUri(strSlashifyFilePath);
                        uri = Uri.parse(strSlashifyFilePath);
                    } else {
                        uri = uri2;
                    }
                    FileSystemModule fileSystemModule2 = this.this$0;
                    Intrinsics.checkNotNull(uri);
                    fileSystemModule2.ensurePermission(uri, Permission.READ);
                    if (Intrinsics.areEqual(uri2.getScheme(), "file")) {
                        FileSystemModule fileSystemModule3 = this.this$0;
                        Intrinsics.checkNotNull(uri);
                        File file = fileSystemModule3.toFile(uri);
                        if (file.exists()) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putBoolean("exists", true);
                            bundle2.putBoolean("isDirectory", file.isDirectory());
                            bundle2.putString("uri", Uri.fromFile(file).toString());
                            bundle2.putDouble("size", this.this$0.getFileSize(file));
                            bundle2.putDouble("modificationTime", file.lastModified() * 0.001d);
                            Boolean md5 = infoOptions.getMd5();
                            if (!Intrinsics.areEqual(md5, Boolean.TRUE)) {
                                md5 = null;
                            }
                            if (md5 == null) {
                                return bundle2;
                            }
                            bundle2.putString("md5", this.this$0.md5(file));
                            return bundle2;
                        }
                        bundle = new Bundle();
                        bundle.putBoolean("exists", false);
                        bundle.putBoolean("isDirectory", false);
                    } else if (Intrinsics.areEqual(uri2.getScheme(), "content") || Intrinsics.areEqual(uri2.getScheme(), "asset") || uri2.getScheme() == null) {
                        try {
                            String scheme = uri2.getScheme();
                            if (scheme == null) {
                                inputStreamOpenResourceInputStream = this.this$0.openResourceInputStream(strSlashifyFilePath);
                            } else {
                                int iHashCode = scheme.hashCode();
                                if (iHashCode != 93121264) {
                                    if (iHashCode == 951530617 && scheme.equals("content")) {
                                        inputStreamOpenResourceInputStream = this.this$0.getContext().getContentResolver().openInputStream(uri2);
                                    } else {
                                        inputStreamOpenResourceInputStream = this.this$0.openResourceInputStream(strSlashifyFilePath);
                                    }
                                } else if (!scheme.equals("asset")) {
                                    inputStreamOpenResourceInputStream = this.this$0.openResourceInputStream(strSlashifyFilePath);
                                } else {
                                    FileSystemModule fileSystemModule4 = this.this$0;
                                    Intrinsics.checkNotNull(uri2);
                                    inputStreamOpenResourceInputStream = fileSystemModule4.openAssetInputStream(uri2);
                                }
                            }
                            if (inputStreamOpenResourceInputStream == null) {
                                throw new FileNotFoundException();
                            }
                            Bundle bundle3 = new Bundle();
                            bundle3.putBoolean("exists", true);
                            bundle3.putBoolean("isDirectory", false);
                            bundle3.putString("uri", uri2.toString());
                            bundle3.putDouble("size", inputStreamOpenResourceInputStream.available());
                            if (Intrinsics.areEqual(infoOptions.getMd5(), Boolean.TRUE)) {
                                char[] cArrEncodeHex = Hex.encodeHex(DigestUtils.md5(inputStreamOpenResourceInputStream));
                                Intrinsics.checkNotNullExpressionValue(cArrEncodeHex, "encodeHex(...)");
                                bundle3.putString("md5", new String(cArrEncodeHex));
                            }
                            return bundle3;
                        } catch (FileNotFoundException unused) {
                            bundle = new Bundle();
                            bundle.putBoolean("exists", false);
                            bundle.putBoolean("isDirectory", false);
                        }
                    } else {
                        throw new IOException("Unsupported scheme for location '" + uri2 + "'.");
                    }
                    return bundle;
                }
            };
            Class cls = Integer.TYPE;
            if (Intrinsics.areEqual(Bundle.class, cls)) {
                stringAsyncFunctionComponent = new IntAsyncFunctionComponent("getInfoAsync", anyTypeArr, function1);
            } else if (Intrinsics.areEqual(Bundle.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent = new BoolAsyncFunctionComponent("getInfoAsync", anyTypeArr, function1);
            } else if (Intrinsics.areEqual(Bundle.class, Double.TYPE)) {
                stringAsyncFunctionComponent = new DoubleAsyncFunctionComponent("getInfoAsync", anyTypeArr, function1);
            } else if (Intrinsics.areEqual(Bundle.class, Float.TYPE)) {
                stringAsyncFunctionComponent = new FloatAsyncFunctionComponent("getInfoAsync", anyTypeArr, function1);
            } else {
                stringAsyncFunctionComponent = Intrinsics.areEqual(Bundle.class, String.class) ? new StringAsyncFunctionComponent("getInfoAsync", anyTypeArr, function1) : new UntypedAsyncFunctionComponent("getInfoAsync", anyTypeArr, function1);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getInfoAsync", stringAsyncFunctionComponent);
            TypeConverterProvider converters2 = moduleDefinitionBuilder.getConverters();
            AnyType anyType3 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType3 == null) {
                anyType3 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters2);
            }
            AnyType anyType4 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(ReadingOptions.class), bool));
            if (anyType4 == null) {
                anyType4 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(ReadingOptions.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(ReadingOptions.class);
                    }
                }), converters2);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("readAsStringAsync", new UntypedAsyncFunctionComponent("readAsStringAsync", new AnyType[]{anyType3, anyType4}, new Function1<Object[], String>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$6
                @Override // kotlin.jvm.functions.Function1
                public final String invoke(Object[] objArr) throws IOException {
                    String strEncodeToString;
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj = objArr[0];
                    ReadingOptions readingOptions = (ReadingOptions) objArr[1];
                    String str = (String) obj;
                    Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath(str));
                    FileSystemModule fileSystemModule = this.this$0;
                    Intrinsics.checkNotNull(uri);
                    fileSystemModule.ensurePermission(uri, Permission.READ);
                    if (readingOptions.getEncoding() == EncodingType.BASE64) {
                        InputStream inputStream = this.this$0.getInputStream(uri);
                        try {
                            if (readingOptions.getLength() != null && readingOptions.getPosition() != null) {
                                byte[] bArr = new byte[readingOptions.getLength().intValue()];
                                inputStream.skip(readingOptions.getPosition().intValue());
                                strEncodeToString = Base64.encodeToString(bArr, 0, inputStream.read(bArr, 0, readingOptions.getLength().intValue()), 2);
                            } else {
                                strEncodeToString = Base64.encodeToString(this.this$0.getInputStreamBytes(inputStream), 2);
                            }
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(inputStream, null);
                            return strEncodeToString;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(inputStream, th);
                                throw th2;
                            }
                        }
                    }
                    if (Intrinsics.areEqual(uri.getScheme(), "file")) {
                        return IOUtils.toString(new FileInputStream(this.this$0.toFile(uri)));
                    }
                    if (Intrinsics.areEqual(uri.getScheme(), "asset")) {
                        return IOUtils.toString(this.this$0.openAssetInputStream(uri));
                    }
                    if (uri.getScheme() == null) {
                        return IOUtils.toString(this.this$0.openResourceInputStream(str));
                    }
                    if (this.this$0.isSAFUri(uri)) {
                        return IOUtils.toString(this.this$0.getContext().getContentResolver().openInputStream(uri));
                    }
                    throw new IOException("Unsupported scheme for location '" + uri + "'.");
                }
            }));
            TypeConverterProvider converters3 = moduleDefinitionBuilder.getConverters();
            AnyType anyType5 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType5 == null) {
                anyType5 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$7
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters3);
            }
            AnyType anyType6 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType6 == null) {
                anyType6 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$8
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters3);
            }
            AnyType anyType7 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(r5), bool));
            if (anyType7 == null) {
                anyType7 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(WritingOptions.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$9
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(WritingOptions.class);
                    }
                }), converters3);
            }
            AnyType[] anyTypeArr2 = {anyType5, anyType6, anyType7};
            Function1<Object[], Unit> function2 = new Function1<Object[], Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$10
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws IOException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj = objArr[0];
                    Object obj2 = objArr[1];
                    WritingOptions writingOptions = (WritingOptions) objArr[2];
                    String str = (String) obj2;
                    Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath((String) obj));
                    FileSystemModule fileSystemModule = this.this$0;
                    Intrinsics.checkNotNull(uri);
                    fileSystemModule.ensurePermission(uri, Permission.WRITE);
                    EncodingType encoding = writingOptions.getEncoding();
                    OutputStream outputStream = this.this$0.getOutputStream(uri);
                    try {
                        if (encoding == EncodingType.BASE64) {
                            outputStream.write(Base64.decode(str, 0));
                        } else {
                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream);
                            try {
                                outputStreamWriter.write(str);
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(outputStreamWriter, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(outputStreamWriter, th);
                                    throw th2;
                                }
                            }
                        }
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(outputStream, null);
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            CloseableKt.closeFinally(outputStream, th3);
                            throw th4;
                        }
                    }
                }
            };
            if (Intrinsics.areEqual(Unit.class, cls)) {
                stringAsyncFunctionComponent2 = new IntAsyncFunctionComponent("writeAsStringAsync", anyTypeArr2, function2);
            } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent2 = new BoolAsyncFunctionComponent("writeAsStringAsync", anyTypeArr2, function2);
            } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                stringAsyncFunctionComponent2 = new DoubleAsyncFunctionComponent("writeAsStringAsync", anyTypeArr2, function2);
            } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                stringAsyncFunctionComponent2 = new FloatAsyncFunctionComponent("writeAsStringAsync", anyTypeArr2, function2);
            } else {
                stringAsyncFunctionComponent2 = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("writeAsStringAsync", anyTypeArr2, function2) : new UntypedAsyncFunctionComponent("writeAsStringAsync", anyTypeArr2, function2);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("writeAsStringAsync", stringAsyncFunctionComponent2);
            TypeConverterProvider converters4 = moduleDefinitionBuilder.getConverters();
            AnyType anyType8 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType8 == null) {
                anyType8 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$11
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters4);
            }
            AnyType anyType9 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(r4), bool));
            if (anyType9 == null) {
                anyType9 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(DeletingOptions.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$12
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(DeletingOptions.class);
                    }
                }), converters4);
            }
            AnyType[] anyTypeArr3 = {anyType8, anyType9};
            Function1<Object[], Unit> function3 = new Function1<Object[], Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$13
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws IOException, FileSystemFileNotFoundException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj = objArr[0];
                    DeletingOptions deletingOptions = (DeletingOptions) objArr[1];
                    Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath((String) obj));
                    Uri uriWithAppendedPath = Uri.withAppendedPath(uri, "..");
                    FileSystemModule fileSystemModule = this.this$0;
                    Intrinsics.checkNotNull(uriWithAppendedPath);
                    fileSystemModule.ensurePermission(uriWithAppendedPath, Permission.WRITE, "Location '" + uri + "' isn't deletable.");
                    if (Intrinsics.areEqual(uri.getScheme(), "file")) {
                        FileSystemModule fileSystemModule2 = this.this$0;
                        Intrinsics.checkNotNull(uri);
                        File file = fileSystemModule2.toFile(uri);
                        if (file.exists()) {
                            FileUtils.forceDelete(file);
                        } else if (!deletingOptions.getIdempotent()) {
                            throw new FileSystemFileNotFoundException(uri);
                        }
                    } else {
                        FileSystemModule fileSystemModule3 = this.this$0;
                        Intrinsics.checkNotNull(uri);
                        if (fileSystemModule3.isSAFUri(uri)) {
                            DocumentFile nearestSAFFile = this.this$0.getNearestSAFFile(uri);
                            if (nearestSAFFile != null && nearestSAFFile.exists()) {
                                nearestSAFFile.delete();
                            } else if (!deletingOptions.getIdempotent()) {
                                throw new FileSystemFileNotFoundException(uri);
                            }
                        } else {
                            throw new IOException("Unsupported scheme for location '" + uri + "'.");
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            if (Intrinsics.areEqual(Unit.class, cls)) {
                stringAsyncFunctionComponent3 = new IntAsyncFunctionComponent("deleteAsync", anyTypeArr3, function3);
            } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent3 = new BoolAsyncFunctionComponent("deleteAsync", anyTypeArr3, function3);
            } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                stringAsyncFunctionComponent3 = new DoubleAsyncFunctionComponent("deleteAsync", anyTypeArr3, function3);
            } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                stringAsyncFunctionComponent3 = new FloatAsyncFunctionComponent("deleteAsync", anyTypeArr3, function3);
            } else {
                stringAsyncFunctionComponent3 = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("deleteAsync", anyTypeArr3, function3) : new UntypedAsyncFunctionComponent("deleteAsync", anyTypeArr3, function3);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("deleteAsync", stringAsyncFunctionComponent3);
            if (Intrinsics.areEqual(RelocatingOptions.class, Promise.class)) {
                asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent("moveAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$14
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws FileSystemCannotMoveFileException, IOException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        RelocatingOptions relocatingOptions = (RelocatingOptions) promise;
                        Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath(relocatingOptions.getFrom()));
                        FileSystemModule fileSystemModule = this.this$0;
                        Uri uriWithAppendedPath = Uri.withAppendedPath(uri, "..");
                        Intrinsics.checkNotNullExpressionValue(uriWithAppendedPath, "withAppendedPath(...)");
                        Permission permission = Permission.WRITE;
                        fileSystemModule.ensurePermission(uriWithAppendedPath, permission, "Location '" + uri + "' isn't movable.");
                        Uri uri2 = Uri.parse(FileSystemModuleKt.slashifyFilePath(relocatingOptions.getTo()));
                        FileSystemModule fileSystemModule2 = this.this$0;
                        Intrinsics.checkNotNull(uri2);
                        fileSystemModule2.ensurePermission(uri2, permission);
                        if (Intrinsics.areEqual(uri.getScheme(), "file")) {
                            FileSystemModule fileSystemModule3 = this.this$0;
                            Intrinsics.checkNotNull(uri);
                            if (!fileSystemModule3.toFile(uri).renameTo(this.this$0.toFile(uri2))) {
                                throw new FileSystemCannotMoveFileException(uri, uri2);
                            }
                            return;
                        }
                        FileSystemModule fileSystemModule4 = this.this$0;
                        Intrinsics.checkNotNull(uri);
                        if (fileSystemModule4.isSAFUri(uri)) {
                            DocumentFile nearestSAFFile = this.this$0.getNearestSAFFile(uri);
                            if (nearestSAFFile != null && nearestSAFFile.exists()) {
                                this.this$0.transformFilesFromSAF(nearestSAFFile, this.this$0.toFile(uri2), false);
                                return;
                            }
                            throw new FileSystemCannotMoveFileException(uri, uri2);
                        }
                        throw new IOException("Unsupported scheme for location '" + uri + "'.");
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws FileSystemCannotMoveFileException, IOException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
                anyTypeProvider = anyTypeProvider;
            } else {
                TypeConverterProvider converters5 = moduleDefinitionBuilder.getConverters();
                AnyType anyType10 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(RelocatingOptions.class), bool));
                if (anyType10 == null) {
                    anyType10 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(RelocatingOptions.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$15
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(RelocatingOptions.class);
                        }
                    }), converters5);
                }
                AnyType[] anyTypeArr4 = {anyType10};
                Function1<Object[], Unit> function4 = new Function1<Object[], Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$16
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) throws FileSystemCannotMoveFileException, IOException {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        RelocatingOptions relocatingOptions = (RelocatingOptions) objArr[0];
                        Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath(relocatingOptions.getFrom()));
                        FileSystemModule fileSystemModule = this.this$0;
                        Uri uriWithAppendedPath = Uri.withAppendedPath(uri, "..");
                        Intrinsics.checkNotNullExpressionValue(uriWithAppendedPath, "withAppendedPath(...)");
                        Permission permission = Permission.WRITE;
                        fileSystemModule.ensurePermission(uriWithAppendedPath, permission, "Location '" + uri + "' isn't movable.");
                        Uri uri2 = Uri.parse(FileSystemModuleKt.slashifyFilePath(relocatingOptions.getTo()));
                        FileSystemModule fileSystemModule2 = this.this$0;
                        Intrinsics.checkNotNull(uri2);
                        fileSystemModule2.ensurePermission(uri2, permission);
                        if (Intrinsics.areEqual(uri.getScheme(), "file")) {
                            FileSystemModule fileSystemModule3 = this.this$0;
                            Intrinsics.checkNotNull(uri);
                            if (!fileSystemModule3.toFile(uri).renameTo(this.this$0.toFile(uri2))) {
                                throw new FileSystemCannotMoveFileException(uri, uri2);
                            }
                        } else {
                            FileSystemModule fileSystemModule4 = this.this$0;
                            Intrinsics.checkNotNull(uri);
                            if (fileSystemModule4.isSAFUri(uri)) {
                                DocumentFile nearestSAFFile = this.this$0.getNearestSAFFile(uri);
                                if (nearestSAFFile != null && nearestSAFFile.exists()) {
                                    this.this$0.transformFilesFromSAF(nearestSAFFile, this.this$0.toFile(uri2), false);
                                } else {
                                    throw new FileSystemCannotMoveFileException(uri, uri2);
                                }
                            } else {
                                throw new IOException("Unsupported scheme for location '" + uri + "'.");
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (Intrinsics.areEqual(Unit.class, cls)) {
                    stringAsyncFunctionComponent4 = new IntAsyncFunctionComponent("moveAsync", anyTypeArr4, function4);
                } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    stringAsyncFunctionComponent4 = new BoolAsyncFunctionComponent("moveAsync", anyTypeArr4, function4);
                } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                    stringAsyncFunctionComponent4 = new DoubleAsyncFunctionComponent("moveAsync", anyTypeArr4, function4);
                } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                    stringAsyncFunctionComponent4 = new FloatAsyncFunctionComponent("moveAsync", anyTypeArr4, function4);
                } else {
                    stringAsyncFunctionComponent4 = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("moveAsync", anyTypeArr4, function4) : new UntypedAsyncFunctionComponent("moveAsync", anyTypeArr4, function4);
                }
                asyncFunctionWithPromiseComponent = stringAsyncFunctionComponent4;
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("moveAsync", asyncFunctionWithPromiseComponent);
            if (Intrinsics.areEqual(RelocatingOptions.class, Promise.class)) {
                asyncFunctionWithPromiseComponent2 = new AsyncFunctionWithPromiseComponent("copyAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$17
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws IOException, FileSystemCopyFailedException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        RelocatingOptions relocatingOptions = (RelocatingOptions) promise;
                        Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath(relocatingOptions.getFrom()));
                        FileSystemModule fileSystemModule = this.this$0;
                        Intrinsics.checkNotNull(uri);
                        fileSystemModule.ensurePermission(uri, Permission.READ, "Location '" + uri + "' isn't readable.");
                        Uri uri2 = Uri.parse(FileSystemModuleKt.slashifyFilePath(relocatingOptions.getTo()));
                        FileSystemModule fileSystemModule2 = this.this$0;
                        Intrinsics.checkNotNull(uri2);
                        fileSystemModule2.ensurePermission(uri2, Permission.WRITE);
                        if (Intrinsics.areEqual(uri.getScheme(), "file")) {
                            File file = this.this$0.toFile(uri);
                            File file2 = this.this$0.toFile(uri2);
                            if (file.isDirectory()) {
                                FileUtils.copyDirectory(file, file2);
                                return;
                            } else {
                                FileUtils.copyFile(file, file2);
                                return;
                            }
                        }
                        if (this.this$0.isSAFUri(uri)) {
                            DocumentFile nearestSAFFile = this.this$0.getNearestSAFFile(uri);
                            if (nearestSAFFile != null && nearestSAFFile.exists()) {
                                this.this$0.transformFilesFromSAF(nearestSAFFile, this.this$0.toFile(uri2), true);
                                return;
                            }
                            throw new FileSystemCopyFailedException(uri);
                        }
                        if (Intrinsics.areEqual(uri.getScheme(), "content")) {
                            IOUtils.copy(this.this$0.getContext().getContentResolver().openInputStream(uri), new FileOutputStream(this.this$0.toFile(uri2)));
                            return;
                        }
                        if (Intrinsics.areEqual(uri.getScheme(), "asset")) {
                            IOUtils.copy(this.this$0.openAssetInputStream(uri), new FileOutputStream(this.this$0.toFile(uri2)));
                            return;
                        }
                        if (uri.getScheme() == null) {
                            IOUtils.copy(this.this$0.openResourceInputStream(relocatingOptions.getFrom()), new FileOutputStream(this.this$0.toFile(uri2)));
                            return;
                        }
                        throw new IOException("Unsupported scheme for location '" + uri + "'.");
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws IOException, FileSystemCopyFailedException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters6 = moduleDefinitionBuilder.getConverters();
                AnyType anyType11 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(RelocatingOptions.class), bool));
                if (anyType11 == null) {
                    anyType11 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(RelocatingOptions.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$18
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(RelocatingOptions.class);
                        }
                    }), converters6);
                }
                AnyType[] anyTypeArr5 = {anyType11};
                Function1<Object[], Object> function5 = new Function1<Object[], Object>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object[] objArr) throws IOException, FileSystemCopyFailedException {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        RelocatingOptions relocatingOptions = (RelocatingOptions) objArr[0];
                        Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath(relocatingOptions.getFrom()));
                        FileSystemModule fileSystemModule = this.this$0;
                        Intrinsics.checkNotNull(uri);
                        fileSystemModule.ensurePermission(uri, Permission.READ, "Location '" + uri + "' isn't readable.");
                        Uri uri2 = Uri.parse(FileSystemModuleKt.slashifyFilePath(relocatingOptions.getTo()));
                        FileSystemModule fileSystemModule2 = this.this$0;
                        Intrinsics.checkNotNull(uri2);
                        fileSystemModule2.ensurePermission(uri2, Permission.WRITE);
                        if (Intrinsics.areEqual(uri.getScheme(), "file")) {
                            File file = this.this$0.toFile(uri);
                            File file2 = this.this$0.toFile(uri2);
                            if (file.isDirectory()) {
                                FileUtils.copyDirectory(file, file2);
                                return Unit.INSTANCE;
                            }
                            FileUtils.copyFile(file, file2);
                            return Unit.INSTANCE;
                        }
                        if (this.this$0.isSAFUri(uri)) {
                            DocumentFile nearestSAFFile = this.this$0.getNearestSAFFile(uri);
                            if (nearestSAFFile != null && nearestSAFFile.exists()) {
                                this.this$0.transformFilesFromSAF(nearestSAFFile, this.this$0.toFile(uri2), true);
                                return Unit.INSTANCE;
                            }
                            throw new FileSystemCopyFailedException(uri);
                        }
                        if (Intrinsics.areEqual(uri.getScheme(), "content")) {
                            return Integer.valueOf(IOUtils.copy(this.this$0.getContext().getContentResolver().openInputStream(uri), new FileOutputStream(this.this$0.toFile(uri2))));
                        }
                        if (Intrinsics.areEqual(uri.getScheme(), "asset")) {
                            return Integer.valueOf(IOUtils.copy(this.this$0.openAssetInputStream(uri), new FileOutputStream(this.this$0.toFile(uri2))));
                        }
                        if (uri.getScheme() == null) {
                            return Integer.valueOf(IOUtils.copy(this.this$0.openResourceInputStream(relocatingOptions.getFrom()), new FileOutputStream(this.this$0.toFile(uri2))));
                        }
                        throw new IOException("Unsupported scheme for location '" + uri + "'.");
                    }
                };
                if (Intrinsics.areEqual(Object.class, cls)) {
                    stringAsyncFunctionComponent5 = new IntAsyncFunctionComponent("copyAsync", anyTypeArr5, function5);
                } else if (Intrinsics.areEqual(Object.class, Boolean.TYPE)) {
                    stringAsyncFunctionComponent5 = new BoolAsyncFunctionComponent("copyAsync", anyTypeArr5, function5);
                } else if (Intrinsics.areEqual(Object.class, Double.TYPE)) {
                    stringAsyncFunctionComponent5 = new DoubleAsyncFunctionComponent("copyAsync", anyTypeArr5, function5);
                } else if (Intrinsics.areEqual(Object.class, Float.TYPE)) {
                    stringAsyncFunctionComponent5 = new FloatAsyncFunctionComponent("copyAsync", anyTypeArr5, function5);
                } else {
                    stringAsyncFunctionComponent5 = Intrinsics.areEqual(Object.class, String.class) ? new StringAsyncFunctionComponent("copyAsync", anyTypeArr5, function5) : new UntypedAsyncFunctionComponent("copyAsync", anyTypeArr5, function5);
                }
                asyncFunctionWithPromiseComponent2 = stringAsyncFunctionComponent5;
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("copyAsync", asyncFunctionWithPromiseComponent2);
            TypeConverterProvider converters7 = moduleDefinitionBuilder.getConverters();
            AnyType anyType12 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType12 == null) {
                anyType12 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$20
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters7);
            }
            AnyType anyType13 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(MakeDirectoryOptions.class), bool));
            if (anyType13 == null) {
                anyType13 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(MakeDirectoryOptions.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$21
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(MakeDirectoryOptions.class);
                    }
                }), converters7);
            }
            AnyType[] anyTypeArr6 = {anyType12, anyType13};
            Function1<Object[], Unit> function6 = new Function1<Object[], Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$22
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) throws FileSystemCannotCreateDirectoryException, IOException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj = objArr[0];
                    MakeDirectoryOptions makeDirectoryOptions = (MakeDirectoryOptions) objArr[1];
                    Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath((String) obj));
                    FileSystemModule fileSystemModule = this.this$0;
                    Intrinsics.checkNotNull(uri);
                    fileSystemModule.ensurePermission(uri, Permission.WRITE);
                    if (!Intrinsics.areEqual(uri.getScheme(), "file")) {
                        throw new IOException("Unsupported scheme for location '" + uri + "'.");
                    }
                    File file = this.this$0.toFile(uri);
                    boolean zIsDirectory = file.isDirectory();
                    boolean intermediates = makeDirectoryOptions.getIntermediates();
                    if (!(intermediates ? file.mkdirs() : file.mkdir()) && (!intermediates || !zIsDirectory)) {
                        throw new FileSystemCannotCreateDirectoryException(uri);
                    }
                    return Unit.INSTANCE;
                }
            };
            if (Intrinsics.areEqual(Unit.class, cls)) {
                stringAsyncFunctionComponent6 = new IntAsyncFunctionComponent("makeDirectoryAsync", anyTypeArr6, function6);
            } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent6 = new BoolAsyncFunctionComponent("makeDirectoryAsync", anyTypeArr6, function6);
            } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                stringAsyncFunctionComponent6 = new DoubleAsyncFunctionComponent("makeDirectoryAsync", anyTypeArr6, function6);
            } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                stringAsyncFunctionComponent6 = new FloatAsyncFunctionComponent("makeDirectoryAsync", anyTypeArr6, function6);
            } else {
                stringAsyncFunctionComponent6 = Intrinsics.areEqual(Unit.class, String.class) ? new StringAsyncFunctionComponent("makeDirectoryAsync", anyTypeArr6, function6) : new UntypedAsyncFunctionComponent("makeDirectoryAsync", anyTypeArr6, function6);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("makeDirectoryAsync", stringAsyncFunctionComponent6);
            if (Intrinsics.areEqual(String.class, Promise.class)) {
                asyncFunctionWithPromiseComponent3 = new AsyncFunctionWithPromiseComponent("readDirectoryAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$23
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws IOException, FileSystemUnsupportedSchemeException, FileSystemCannotReadDirectoryException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath((String) promise));
                        FileSystemModule fileSystemModule = this.this$0;
                        Intrinsics.checkNotNull(uri);
                        fileSystemModule.ensurePermission(uri, Permission.READ);
                        if (!Intrinsics.areEqual(uri.getScheme(), "file")) {
                            if (this.this$0.isSAFUri(uri)) {
                                throw new FileSystemUnsupportedSchemeException();
                            }
                            throw new IOException("Unsupported scheme for location '" + uri + "'.");
                        }
                        File[] fileArrListFiles = this.this$0.toFile(uri).listFiles();
                        if (fileArrListFiles == null) {
                            throw new FileSystemCannotReadDirectoryException(uri);
                        }
                        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
                        int length = fileArrListFiles.length;
                        for (int i = 0; i < length; i++) {
                            File file = fileArrListFiles[i];
                            arrayList.add(file != null ? file.getName() : null);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws IOException, FileSystemUnsupportedSchemeException, FileSystemCannotReadDirectoryException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters8 = moduleDefinitionBuilder.getConverters();
                AnyType anyType14 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), Boolean.TRUE));
                if (anyType14 == null) {
                    anyType14 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), true, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$24
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.nullableTypeOf(String.class);
                        }
                    }), converters8);
                }
                AnyType[] anyTypeArr7 = {anyType14};
                Function1<Object[], List<? extends String>> function7 = new Function1<Object[], List<? extends String>>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$25
                    @Override // kotlin.jvm.functions.Function1
                    public final List<? extends String> invoke(Object[] objArr) throws IOException, FileSystemUnsupportedSchemeException, FileSystemCannotReadDirectoryException {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath((String) objArr[0]));
                        FileSystemModule fileSystemModule = this.this$0;
                        Intrinsics.checkNotNull(uri);
                        fileSystemModule.ensurePermission(uri, Permission.READ);
                        if (!Intrinsics.areEqual(uri.getScheme(), "file")) {
                            if (this.this$0.isSAFUri(uri)) {
                                throw new FileSystemUnsupportedSchemeException();
                            }
                            throw new IOException("Unsupported scheme for location '" + uri + "'.");
                        }
                        File[] fileArrListFiles = this.this$0.toFile(uri).listFiles();
                        if (fileArrListFiles == null) {
                            throw new FileSystemCannotReadDirectoryException(uri);
                        }
                        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
                        int length = fileArrListFiles.length;
                        for (int i = 0; i < length; i++) {
                            File file = fileArrListFiles[i];
                            arrayList.add(file != null ? file.getName() : null);
                        }
                        return arrayList;
                    }
                };
                if (Intrinsics.areEqual(List.class, cls)) {
                    stringAsyncFunctionComponent7 = new IntAsyncFunctionComponent("readDirectoryAsync", anyTypeArr7, function7);
                } else if (Intrinsics.areEqual(List.class, Boolean.TYPE)) {
                    stringAsyncFunctionComponent7 = new BoolAsyncFunctionComponent("readDirectoryAsync", anyTypeArr7, function7);
                } else if (Intrinsics.areEqual(List.class, Double.TYPE)) {
                    stringAsyncFunctionComponent7 = new DoubleAsyncFunctionComponent("readDirectoryAsync", anyTypeArr7, function7);
                } else if (Intrinsics.areEqual(List.class, Float.TYPE)) {
                    stringAsyncFunctionComponent7 = new FloatAsyncFunctionComponent("readDirectoryAsync", anyTypeArr7, function7);
                } else {
                    stringAsyncFunctionComponent7 = Intrinsics.areEqual(List.class, String.class) ? new StringAsyncFunctionComponent("readDirectoryAsync", anyTypeArr7, function7) : new UntypedAsyncFunctionComponent("readDirectoryAsync", anyTypeArr7, function7);
                }
                asyncFunctionWithPromiseComponent3 = stringAsyncFunctionComponent7;
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("readDirectoryAsync", asyncFunctionWithPromiseComponent3);
            AnyType[] anyTypeArr8 = new AnyType[0];
            Function1<Object[], Double> function8 = new Function1<Object[], Double>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$26
                @Override // kotlin.jvm.functions.Function1
                public final Double invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
                    return Double.valueOf(RangesKt.coerceAtMost(BigInteger.valueOf(statFs.getBlockCountLong()).multiply(BigInteger.valueOf(statFs.getBlockSizeLong())).doubleValue(), Math.pow(2.0d, 53.0d) - ((double) 1)));
                }
            };
            if (Intrinsics.areEqual(Double.class, cls)) {
                stringAsyncFunctionComponent8 = new IntAsyncFunctionComponent("getTotalDiskCapacityAsync", anyTypeArr8, function8);
            } else if (Intrinsics.areEqual(Double.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent8 = new BoolAsyncFunctionComponent("getTotalDiskCapacityAsync", anyTypeArr8, function8);
            } else if (Intrinsics.areEqual(Double.class, Double.TYPE)) {
                stringAsyncFunctionComponent8 = new DoubleAsyncFunctionComponent("getTotalDiskCapacityAsync", anyTypeArr8, function8);
            } else if (Intrinsics.areEqual(Double.class, Float.TYPE)) {
                stringAsyncFunctionComponent8 = new FloatAsyncFunctionComponent("getTotalDiskCapacityAsync", anyTypeArr8, function8);
            } else {
                stringAsyncFunctionComponent8 = Intrinsics.areEqual(Double.class, String.class) ? new StringAsyncFunctionComponent("getTotalDiskCapacityAsync", anyTypeArr8, function8) : new UntypedAsyncFunctionComponent("getTotalDiskCapacityAsync", anyTypeArr8, function8);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getTotalDiskCapacityAsync", stringAsyncFunctionComponent8);
            AnyType[] anyTypeArr9 = new AnyType[0];
            Function1<Object[], Double> function9 = new Function1<Object[], Double>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$27
                @Override // kotlin.jvm.functions.Function1
                public final Double invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
                    return Double.valueOf(RangesKt.coerceAtMost(BigInteger.valueOf(statFs.getAvailableBlocksLong()).multiply(BigInteger.valueOf(statFs.getBlockSizeLong())).doubleValue(), Math.pow(2.0d, 53.0d) - ((double) 1)));
                }
            };
            if (Intrinsics.areEqual(Double.class, cls)) {
                stringAsyncFunctionComponent9 = new IntAsyncFunctionComponent("getFreeDiskStorageAsync", anyTypeArr9, function9);
            } else if (Intrinsics.areEqual(Double.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent9 = new BoolAsyncFunctionComponent("getFreeDiskStorageAsync", anyTypeArr9, function9);
            } else if (Intrinsics.areEqual(Double.class, Double.TYPE)) {
                stringAsyncFunctionComponent9 = new DoubleAsyncFunctionComponent("getFreeDiskStorageAsync", anyTypeArr9, function9);
            } else if (Intrinsics.areEqual(Double.class, Float.TYPE)) {
                stringAsyncFunctionComponent9 = new FloatAsyncFunctionComponent("getFreeDiskStorageAsync", anyTypeArr9, function9);
            } else {
                stringAsyncFunctionComponent9 = Intrinsics.areEqual(Double.class, String.class) ? new StringAsyncFunctionComponent("getFreeDiskStorageAsync", anyTypeArr9, function9) : new UntypedAsyncFunctionComponent("getFreeDiskStorageAsync", anyTypeArr9, function9);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getFreeDiskStorageAsync", stringAsyncFunctionComponent9);
            if (Intrinsics.areEqual(String.class, Promise.class)) {
                asyncFunctionWithPromiseComponent4 = new AsyncFunctionWithPromiseComponent("getContentUriAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$28
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws FileSystemUnreadableDirectoryException, IOException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        String str = (String) promise;
                        Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath(str));
                        FileSystemModule fileSystemModule = this.this$0;
                        Intrinsics.checkNotNull(uri);
                        fileSystemModule.ensurePermission(uri, Permission.WRITE);
                        this.this$0.ensurePermission(uri, Permission.READ);
                        this.this$0.checkIfFileDirExists(uri);
                        if (Intrinsics.areEqual(uri.getScheme(), "file")) {
                            this.this$0.contentUriFromFile(this.this$0.toFile(uri)).toString();
                            return;
                        }
                        throw new FileSystemUnreadableDirectoryException(str);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws FileSystemUnreadableDirectoryException, IOException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters9 = moduleDefinitionBuilder.getConverters();
                AnyType anyType15 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
                if (anyType15 == null) {
                    anyType15 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$29
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(String.class);
                        }
                    }), converters9);
                }
                AnyType[] anyTypeArr10 = {anyType15};
                Function1<Object[], String> function10 = new Function1<Object[], String>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$30
                    @Override // kotlin.jvm.functions.Function1
                    public final String invoke(Object[] objArr) throws FileSystemUnreadableDirectoryException, IOException {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        String str = (String) objArr[0];
                        Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath(str));
                        FileSystemModule fileSystemModule = this.this$0;
                        Intrinsics.checkNotNull(uri);
                        fileSystemModule.ensurePermission(uri, Permission.WRITE);
                        this.this$0.ensurePermission(uri, Permission.READ);
                        this.this$0.checkIfFileDirExists(uri);
                        if (Intrinsics.areEqual(uri.getScheme(), "file")) {
                            return this.this$0.contentUriFromFile(this.this$0.toFile(uri)).toString();
                        }
                        throw new FileSystemUnreadableDirectoryException(str);
                    }
                };
                if (Intrinsics.areEqual(String.class, cls)) {
                    stringAsyncFunctionComponent10 = new IntAsyncFunctionComponent("getContentUriAsync", anyTypeArr10, function10);
                } else if (Intrinsics.areEqual(String.class, Boolean.TYPE)) {
                    stringAsyncFunctionComponent10 = new BoolAsyncFunctionComponent("getContentUriAsync", anyTypeArr10, function10);
                } else if (Intrinsics.areEqual(String.class, Double.TYPE)) {
                    stringAsyncFunctionComponent10 = new DoubleAsyncFunctionComponent("getContentUriAsync", anyTypeArr10, function10);
                } else if (Intrinsics.areEqual(String.class, Float.TYPE)) {
                    stringAsyncFunctionComponent10 = new FloatAsyncFunctionComponent("getContentUriAsync", anyTypeArr10, function10);
                } else {
                    stringAsyncFunctionComponent10 = Intrinsics.areEqual(String.class, String.class) ? new StringAsyncFunctionComponent("getContentUriAsync", anyTypeArr10, function10) : new UntypedAsyncFunctionComponent("getContentUriAsync", anyTypeArr10, function10);
                }
                asyncFunctionWithPromiseComponent4 = stringAsyncFunctionComponent10;
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("getContentUriAsync", asyncFunctionWithPromiseComponent4);
            if (Intrinsics.areEqual(String.class, Promise.class)) {
                asyncFunctionWithPromiseComponent5 = new AsyncFunctionWithPromiseComponent("readSAFDirectoryAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$31
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws IOException, FileSystemCannotReadDirectoryException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath((String) promise));
                        FileSystemModule fileSystemModule = this.this$0;
                        Intrinsics.checkNotNull(uri);
                        fileSystemModule.ensurePermission(uri, Permission.READ);
                        if (this.this$0.isSAFUri(uri)) {
                            DocumentFile documentFileFromTreeUri = DocumentFile.fromTreeUri(this.this$0.getContext(), uri);
                            if (documentFileFromTreeUri == null || !documentFileFromTreeUri.exists() || !documentFileFromTreeUri.isDirectory()) {
                                throw new FileSystemCannotReadDirectoryException(uri);
                            }
                            DocumentFile[] documentFileArrListFiles = documentFileFromTreeUri.listFiles();
                            Intrinsics.checkNotNullExpressionValue(documentFileArrListFiles, "listFiles(...)");
                            ArrayList arrayList = new ArrayList(documentFileArrListFiles.length);
                            for (DocumentFile documentFile : documentFileArrListFiles) {
                                arrayList.add(documentFile.getUri().toString());
                            }
                            return;
                        }
                        throw new IOException("The URI '" + uri + "' is not a Storage Access Framework URI. Try using FileSystem.readDirectoryAsync instead.");
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws IOException, FileSystemCannotReadDirectoryException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters10 = moduleDefinitionBuilder.getConverters();
                AnyType anyType16 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
                if (anyType16 == null) {
                    anyType16 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$32
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(String.class);
                        }
                    }), converters10);
                }
                AnyType[] anyTypeArr11 = {anyType16};
                Function1<Object[], List<? extends String>> function11 = new Function1<Object[], List<? extends String>>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$33
                    @Override // kotlin.jvm.functions.Function1
                    public final List<? extends String> invoke(Object[] objArr) throws IOException, FileSystemCannotReadDirectoryException {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath((String) objArr[0]));
                        FileSystemModule fileSystemModule = this.this$0;
                        Intrinsics.checkNotNull(uri);
                        fileSystemModule.ensurePermission(uri, Permission.READ);
                        if (this.this$0.isSAFUri(uri)) {
                            DocumentFile documentFileFromTreeUri = DocumentFile.fromTreeUri(this.this$0.getContext(), uri);
                            if (documentFileFromTreeUri == null || !documentFileFromTreeUri.exists() || !documentFileFromTreeUri.isDirectory()) {
                                throw new FileSystemCannotReadDirectoryException(uri);
                            }
                            DocumentFile[] documentFileArrListFiles = documentFileFromTreeUri.listFiles();
                            Intrinsics.checkNotNullExpressionValue(documentFileArrListFiles, "listFiles(...)");
                            ArrayList arrayList = new ArrayList(documentFileArrListFiles.length);
                            for (DocumentFile documentFile : documentFileArrListFiles) {
                                arrayList.add(documentFile.getUri().toString());
                            }
                            return arrayList;
                        }
                        throw new IOException("The URI '" + uri + "' is not a Storage Access Framework URI. Try using FileSystem.readDirectoryAsync instead.");
                    }
                };
                if (Intrinsics.areEqual(List.class, cls)) {
                    stringAsyncFunctionComponent11 = new IntAsyncFunctionComponent("readSAFDirectoryAsync", anyTypeArr11, function11);
                } else if (Intrinsics.areEqual(List.class, Boolean.TYPE)) {
                    stringAsyncFunctionComponent11 = new BoolAsyncFunctionComponent("readSAFDirectoryAsync", anyTypeArr11, function11);
                } else if (Intrinsics.areEqual(List.class, Double.TYPE)) {
                    stringAsyncFunctionComponent11 = new DoubleAsyncFunctionComponent("readSAFDirectoryAsync", anyTypeArr11, function11);
                } else if (Intrinsics.areEqual(List.class, Float.TYPE)) {
                    stringAsyncFunctionComponent11 = new FloatAsyncFunctionComponent("readSAFDirectoryAsync", anyTypeArr11, function11);
                } else {
                    stringAsyncFunctionComponent11 = Intrinsics.areEqual(List.class, String.class) ? new StringAsyncFunctionComponent("readSAFDirectoryAsync", anyTypeArr11, function11) : new UntypedAsyncFunctionComponent("readSAFDirectoryAsync", anyTypeArr11, function11);
                }
                asyncFunctionWithPromiseComponent5 = stringAsyncFunctionComponent11;
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("readSAFDirectoryAsync", asyncFunctionWithPromiseComponent5);
            TypeConverterProvider converters11 = moduleDefinitionBuilder.getConverters();
            AnyType anyType17 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType17 == null) {
                anyType17 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$34
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters11);
            }
            AnyType anyType18 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType18 == null) {
                anyType18 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$35
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters11);
            }
            AnyType[] anyTypeArr12 = {anyType17, anyType18};
            Function1<Object[], String> function12 = new Function1<Object[], String>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$36
                @Override // kotlin.jvm.functions.Function1
                public final String invoke(Object[] objArr) throws FileSystemCannotCreateDirectoryException, IOException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj = objArr[0];
                    String str = (String) objArr[1];
                    Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath((String) obj));
                    FileSystemModule fileSystemModule = this.this$0;
                    Intrinsics.checkNotNull(uri);
                    fileSystemModule.ensurePermission(uri, Permission.WRITE);
                    if (this.this$0.isSAFUri(uri)) {
                        DocumentFile nearestSAFFile = this.this$0.getNearestSAFFile(uri);
                        if (nearestSAFFile != null && !nearestSAFFile.isDirectory()) {
                            throw new FileSystemCannotCreateDirectoryException(uri);
                        }
                        DocumentFile documentFileCreateDirectory = nearestSAFFile != null ? nearestSAFFile.createDirectory(str) : null;
                        if (documentFileCreateDirectory == null) {
                            throw new FileSystemCannotCreateDirectoryException(null);
                        }
                        return documentFileCreateDirectory.getUri().toString();
                    }
                    throw new IOException("The URI '" + uri + "' is not a Storage Access Framework URI. Try using FileSystem.makeDirectoryAsync instead.");
                }
            };
            if (Intrinsics.areEqual(String.class, cls)) {
                stringAsyncFunctionComponent12 = new IntAsyncFunctionComponent("makeSAFDirectoryAsync", anyTypeArr12, function12);
            } else if (Intrinsics.areEqual(String.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent12 = new BoolAsyncFunctionComponent("makeSAFDirectoryAsync", anyTypeArr12, function12);
            } else if (Intrinsics.areEqual(String.class, Double.TYPE)) {
                stringAsyncFunctionComponent12 = new DoubleAsyncFunctionComponent("makeSAFDirectoryAsync", anyTypeArr12, function12);
            } else if (Intrinsics.areEqual(String.class, Float.TYPE)) {
                stringAsyncFunctionComponent12 = new FloatAsyncFunctionComponent("makeSAFDirectoryAsync", anyTypeArr12, function12);
            } else {
                stringAsyncFunctionComponent12 = Intrinsics.areEqual(String.class, String.class) ? new StringAsyncFunctionComponent("makeSAFDirectoryAsync", anyTypeArr12, function12) : new UntypedAsyncFunctionComponent("makeSAFDirectoryAsync", anyTypeArr12, function12);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("makeSAFDirectoryAsync", stringAsyncFunctionComponent12);
            TypeConverterProvider converters12 = moduleDefinitionBuilder.getConverters();
            AnyType anyType19 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType19 == null) {
                anyType19 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$37
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters12);
            }
            AnyType anyType20 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType20 == null) {
                anyType20 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$38
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters12);
            }
            AnyType anyType21 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType21 == null) {
                anyType21 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$39
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters12);
            }
            AnyType[] anyTypeArr13 = {anyType19, anyType20, anyType21};
            Function1<Object[], String> function13 = new Function1<Object[], String>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$40
                @Override // kotlin.jvm.functions.Function1
                public final String invoke(Object[] objArr) throws FileSystemCannotCreateFileException, IOException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj = objArr[0];
                    Object obj2 = objArr[1];
                    String str = (String) objArr[2];
                    String str2 = (String) obj2;
                    Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath((String) obj));
                    FileSystemModule fileSystemModule = this.this$0;
                    Intrinsics.checkNotNull(uri);
                    fileSystemModule.ensurePermission(uri, Permission.WRITE);
                    if (this.this$0.isSAFUri(uri)) {
                        DocumentFile nearestSAFFile = this.this$0.getNearestSAFFile(uri);
                        if (nearestSAFFile == null || !nearestSAFFile.isDirectory()) {
                            throw new FileSystemCannotCreateFileException(uri);
                        }
                        DocumentFile documentFileCreateFile = nearestSAFFile.createFile(str, str2);
                        if (documentFileCreateFile == null) {
                            throw new FileSystemCannotCreateFileException(null);
                        }
                        return documentFileCreateFile.getUri().toString();
                    }
                    throw new IOException("The URI '" + uri + "' is not a Storage Access Framework URI.");
                }
            };
            if (Intrinsics.areEqual(String.class, cls)) {
                stringAsyncFunctionComponent13 = new IntAsyncFunctionComponent("createSAFFileAsync", anyTypeArr13, function13);
            } else if (Intrinsics.areEqual(String.class, Boolean.TYPE)) {
                stringAsyncFunctionComponent13 = new BoolAsyncFunctionComponent("createSAFFileAsync", anyTypeArr13, function13);
            } else if (Intrinsics.areEqual(String.class, Double.TYPE)) {
                stringAsyncFunctionComponent13 = new DoubleAsyncFunctionComponent("createSAFFileAsync", anyTypeArr13, function13);
            } else if (Intrinsics.areEqual(String.class, Float.TYPE)) {
                stringAsyncFunctionComponent13 = new FloatAsyncFunctionComponent("createSAFFileAsync", anyTypeArr13, function13);
            } else {
                stringAsyncFunctionComponent13 = Intrinsics.areEqual(String.class, String.class) ? new StringAsyncFunctionComponent("createSAFFileAsync", anyTypeArr13, function13) : new UntypedAsyncFunctionComponent("createSAFFileAsync", anyTypeArr13, function13);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("createSAFFileAsync", stringAsyncFunctionComponent13);
            TypeConverterProvider converters13 = moduleDefinitionBuilder.getConverters();
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
            Boolean bool2 = Boolean.TRUE;
            AnyType anyType22 = anyTypeProvider.getTypesMap().get(new Pair(orCreateKotlinClass2, bool2));
            if (anyType22 == null) {
                anyType22 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), true, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.nullableTypeOf(String.class);
                    }
                }), converters13);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("requestDirectoryPermissionsAsync", new AsyncFunctionWithPromiseComponent("requestDirectoryPermissionsAsync", new AnyType[]{anyType22}, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object[] objArr, Promise promise) throws FileSystemPendingPermissionsRequestException {
                    Uri uri;
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Intrinsics.checkNotNullParameter(promise, "promise");
                    String str = (String) objArr[0];
                    if (this.this$0.dirPermissionsRequest != null) {
                        throw new FileSystemPendingPermissionsRequestException();
                    }
                    Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
                    if (str != null && (uri = Uri.parse(FileSystemModuleKt.slashifyFilePath(str))) != null) {
                        intent.putExtra("android.provider.extra.INITIAL_URI", uri);
                    }
                    this.this$0.dirPermissionsRequest = promise;
                    this.this$0.getAppContext().getThrowingActivity().startActivityForResult(intent, 5394);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws FileSystemPendingPermissionsRequestException {
                    invoke2(objArr, promise);
                    return Unit.INSTANCE;
                }
            }));
            TypeConverterProvider converters14 = moduleDefinitionBuilder.getConverters();
            AnyType anyType23 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType23 == null) {
                anyType23 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters14);
            }
            AnyType anyType24 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType24 == null) {
                anyType24 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters14);
            }
            AnyType anyType25 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemUploadOptions.class), bool));
            if (anyType25 == null) {
                anyType25 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemUploadOptions.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemUploadOptions.class);
                    }
                }), converters14);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("uploadAsync", new AsyncFunctionWithPromiseComponent("uploadAsync", new AnyType[]{anyType23, anyType24, anyType25}, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$6
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object[] objArr, final Promise promise) throws IOException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Intrinsics.checkNotNullParameter(promise, "promise");
                    Object obj = objArr[0];
                    Object obj2 = objArr[1];
                    FileSystemUploadOptions fileSystemUploadOptions = (FileSystemUploadOptions) objArr[2];
                    FileSystemModule fileSystemModule = this.this$0;
                    Request requestCreateUploadRequest = fileSystemModule.createUploadRequest((String) obj, (String) obj2, fileSystemUploadOptions, new RequestBodyDecorator() { // from class: expo.modules.filesystem.FileSystemModule$definition$1$17$request$1
                        @Override // expo.modules.filesystem.RequestBodyDecorator
                        public final RequestBody decorate(RequestBody requestBody) {
                            Intrinsics.checkNotNullParameter(requestBody, "requestBody");
                            return requestBody;
                        }
                    });
                    OkHttpClient okHttpClient = this.this$0.getOkHttpClient();
                    if (okHttpClient != null) {
                        Call callNewCall = okHttpClient.newCall(requestCreateUploadRequest);
                        final FileSystemModule fileSystemModule2 = this.this$0;
                        callNewCall.enqueue(new Callback() { // from class: expo.modules.filesystem.FileSystemModule$definition$1$17$1$1
                            public void onFailure(Call call, IOException e) {
                                Intrinsics.checkNotNullParameter(call, "call");
                                Intrinsics.checkNotNullParameter(e, "e");
                                Log.e(FileSystemModuleKt.TAG, String.valueOf(e.getMessage()));
                                Promise promise2 = promise;
                                String str = FileSystemModuleKt.TAG;
                                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                                promise2.reject(str, e.getMessage(), e);
                            }

                            public void onResponse(Call call, Response response) {
                                Intrinsics.checkNotNullParameter(call, "call");
                                Intrinsics.checkNotNullParameter(response, "response");
                                Bundle bundle = new Bundle();
                                FileSystemModule fileSystemModule3 = fileSystemModule2;
                                ResponseBody responseBodyBody = response.body();
                                bundle.putString("body", responseBodyBody != null ? responseBodyBody.string() : null);
                                bundle.putInt("status", response.code());
                                bundle.putBundle("headers", fileSystemModule3.translateHeaders(response.headers()));
                                response.close();
                                promise.resolve(bundle);
                            }
                        });
                        return;
                    }
                    promise.reject(new FileSystemOkHttpNullException());
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws IOException {
                    invoke2(objArr, promise);
                    return Unit.INSTANCE;
                }
            }));
            TypeConverterProvider converters15 = moduleDefinitionBuilder.getConverters();
            AnyType anyType26 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType26 == null) {
                anyType26 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$7
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters15);
            }
            AnyType anyType27 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType27 == null) {
                anyType27 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$8
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters15);
            }
            AnyType anyType28 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType28 == null) {
                anyType28 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$9
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters15);
            }
            AnyType anyType29 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(FileSystemUploadOptions.class), bool));
            if (anyType29 == null) {
                anyType29 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(FileSystemUploadOptions.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$10
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(FileSystemUploadOptions.class);
                    }
                }), converters15);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("uploadTaskStartAsync", new AsyncFunctionWithPromiseComponent("uploadTaskStartAsync", new AnyType[]{anyType26, anyType27, anyType28, anyType29}, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$11
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object[] objArr, final Promise promise) throws IOException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Intrinsics.checkNotNullParameter(promise, "promise");
                    Object obj = objArr[0];
                    Object obj2 = objArr[1];
                    Object obj3 = objArr[2];
                    FileSystemUploadOptions fileSystemUploadOptions = (FileSystemUploadOptions) objArr[3];
                    final String str = (String) obj3;
                    final FileSystemModule fileSystemModule = this.this$0;
                    final CountingRequestListener countingRequestListener = new CountingRequestListener() { // from class: expo.modules.filesystem.FileSystemModule$definition$1$18$progressListener$1
                        private long mLastUpdate = -1;

                        @Override // expo.modules.filesystem.CountingRequestListener
                        public void onProgress(long bytesWritten, long contentLength) {
                            Bundle bundle = new Bundle();
                            Bundle bundle2 = new Bundle();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (jCurrentTimeMillis > this.mLastUpdate + 100 || bytesWritten == contentLength) {
                                this.mLastUpdate = jCurrentTimeMillis;
                                bundle2.putDouble("totalBytesSent", bytesWritten);
                                bundle2.putDouble("totalBytesExpectedToSend", contentLength);
                                bundle.putString("uuid", str);
                                bundle.putBundle(ThomasState.DATA, bundle2);
                                fileSystemModule.sendEvent("expo-file-system.uploadProgress", bundle);
                            }
                        }
                    };
                    FileSystemModule fileSystemModule2 = this.this$0;
                    Request requestCreateUploadRequest = fileSystemModule2.createUploadRequest((String) obj, (String) obj2, fileSystemUploadOptions, new RequestBodyDecorator() { // from class: expo.modules.filesystem.FileSystemModule$definition$1$18$request$1
                        @Override // expo.modules.filesystem.RequestBodyDecorator
                        public final RequestBody decorate(RequestBody requestBody) {
                            Intrinsics.checkNotNullParameter(requestBody, "requestBody");
                            return new CountingRequestBody(requestBody, countingRequestListener);
                        }
                    });
                    OkHttpClient okHttpClient = this.this$0.getOkHttpClient();
                    Intrinsics.checkNotNull(okHttpClient);
                    Call callNewCall = okHttpClient.newCall(requestCreateUploadRequest);
                    this.this$0.taskHandlers.put(str, new FileSystemModule.TaskHandler(callNewCall));
                    final FileSystemModule fileSystemModule3 = this.this$0;
                    callNewCall.enqueue(new Callback() { // from class: expo.modules.filesystem.FileSystemModule$definition$1$18$1
                        public void onFailure(Call call, IOException e) {
                            Intrinsics.checkNotNullParameter(call, "call");
                            Intrinsics.checkNotNullParameter(e, "e");
                            if (!call.isCanceled()) {
                                Log.e(FileSystemModuleKt.TAG, String.valueOf(e.getMessage()));
                                Promise promise2 = promise;
                                String str2 = FileSystemModuleKt.TAG;
                                Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                                promise2.reject(str2, e.getMessage(), e);
                                return;
                            }
                            promise.resolve((Object) null);
                        }

                        public void onResponse(Call call, Response response) {
                            Intrinsics.checkNotNullParameter(call, "call");
                            Intrinsics.checkNotNullParameter(response, "response");
                            Bundle bundle = new Bundle();
                            ResponseBody responseBodyBody = response.body();
                            FileSystemModule fileSystemModule4 = fileSystemModule3;
                            bundle.putString("body", responseBodyBody != null ? responseBodyBody.string() : null);
                            bundle.putInt("status", response.code());
                            bundle.putBundle("headers", fileSystemModule4.translateHeaders(response.headers()));
                            response.close();
                            promise.resolve(bundle);
                        }
                    });
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws IOException {
                    invoke2(objArr, promise);
                    return Unit.INSTANCE;
                }
            }));
            TypeConverterProvider converters16 = moduleDefinitionBuilder.getConverters();
            AnyType anyType30 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType30 == null) {
                anyType30 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$12
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters16);
            }
            AnyType anyType31 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool2));
            if (anyType31 == null) {
                anyType31 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), true, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$13
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.nullableTypeOf(String.class);
                    }
                }), converters16);
            }
            AnyType anyType32 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(DownloadOptions.class), bool));
            if (anyType32 == null) {
                anyType32 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(DownloadOptions.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$14
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(DownloadOptions.class);
                    }
                }), converters16);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("downloadAsync", new AsyncFunctionWithPromiseComponent("downloadAsync", new AnyType[]{anyType30, anyType31, anyType32}, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$15
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object[] objArr, final Promise promise) throws IOException, Exceptions.AppContextLost {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Intrinsics.checkNotNullParameter(promise, "promise");
                    Object obj = objArr[0];
                    Object obj2 = objArr[1];
                    final DownloadOptions downloadOptions = (DownloadOptions) objArr[2];
                    String str = (String) obj;
                    final Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath((String) obj2));
                    FileSystemModule fileSystemModule = this.this$0;
                    Intrinsics.checkNotNull(uri);
                    fileSystemModule.ensurePermission(uri, Permission.WRITE);
                    this.this$0.checkIfFileDirExists(uri);
                    if (!StringsKt.contains$default(str, GherkinLanguageConstants.TITLE_KEYWORD_SEPARATOR, false, 2, (Object) null)) {
                        Context context = this.this$0.getContext();
                        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(context.getResources().getIdentifier(str, "raw", context.getPackageName()));
                        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                        BufferedSource bufferedSourceBuffer = Okio.buffer(Okio.source(inputStreamOpenRawResource));
                        File file = this.this$0.toFile(uri);
                        file.delete();
                        BufferedSink bufferedSinkBuffer = Okio.buffer(Okio.sink$default(file, false, 1, (Object) null));
                        bufferedSinkBuffer.writeAll(bufferedSourceBuffer);
                        bufferedSinkBuffer.close();
                        Bundle bundle = new Bundle();
                        bundle.putString("uri", Uri.fromFile(file).toString());
                        boolean md5 = downloadOptions.getMd5();
                        if ((md5 ? Boolean.valueOf(md5) : null) != null) {
                            bundle.putString("md5", this.this$0.md5(file));
                        }
                        promise.resolve(bundle);
                        return;
                    }
                    if (Intrinsics.areEqual("file", uri.getScheme())) {
                        Request.Builder builderUrl = new Request.Builder().url(str);
                        if (downloadOptions.getHeaders() != null) {
                            for (Map.Entry<String, String> entry : downloadOptions.getHeaders().entrySet()) {
                                builderUrl.addHeader(entry.getKey(), entry.getValue());
                            }
                        }
                        OkHttpClient okHttpClient = this.this$0.getOkHttpClient();
                        if (okHttpClient != null) {
                            OkHttp3.Request.Builder.build.Enter(builderUrl);
                            Call callNewCall = okHttpClient.newCall(builderUrl.build());
                            if (callNewCall != null) {
                                final FileSystemModule fileSystemModule2 = this.this$0;
                                callNewCall.enqueue(new Callback() { // from class: expo.modules.filesystem.FileSystemModule$definition$1$19$4
                                    public void onFailure(Call call, IOException e) {
                                        Intrinsics.checkNotNullParameter(call, "call");
                                        Intrinsics.checkNotNullParameter(e, "e");
                                        Log.e(FileSystemModuleKt.TAG, String.valueOf(e.getMessage()));
                                        Promise promise2 = promise;
                                        String str2 = FileSystemModuleKt.TAG;
                                        Intrinsics.checkNotNullExpressionValue(str2, "access$getTAG$p(...)");
                                        promise2.reject(str2, e.getMessage(), e);
                                    }

                                    public void onResponse(Call call, Response response) throws IOException {
                                        Intrinsics.checkNotNullParameter(call, "call");
                                        Intrinsics.checkNotNullParameter(response, "response");
                                        FileSystemModule fileSystemModule3 = fileSystemModule2;
                                        Uri uri2 = uri;
                                        Intrinsics.checkNotNull(uri2);
                                        File file2 = fileSystemModule3.toFile(uri2);
                                        file2.delete();
                                        BufferedSink bufferedSinkBuffer2 = Okio.buffer(Okio.sink$default(file2, false, 1, (Object) null));
                                        ResponseBody responseBodyBody = response.body();
                                        Intrinsics.checkNotNull(responseBodyBody);
                                        bufferedSinkBuffer2.writeAll(responseBodyBody.source());
                                        bufferedSinkBuffer2.close();
                                        Bundle bundle2 = new Bundle();
                                        FileSystemModule fileSystemModule4 = fileSystemModule2;
                                        DownloadOptions downloadOptions2 = downloadOptions;
                                        bundle2.putString("uri", Uri.fromFile(file2).toString());
                                        bundle2.putInt("status", response.code());
                                        bundle2.putBundle("headers", fileSystemModule4.translateHeaders(response.headers()));
                                        if (downloadOptions2.getMd5()) {
                                            bundle2.putString("md5", fileSystemModule4.md5(file2));
                                        }
                                        response.close();
                                        promise.resolve(bundle2);
                                    }
                                });
                                return;
                            }
                        }
                        promise.reject(new FileSystemOkHttpNullException());
                        return;
                    }
                    throw new IOException("Unsupported scheme for location '" + uri + "'.");
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws IOException, Exceptions.AppContextLost {
                    invoke2(objArr, promise);
                    return Unit.INSTANCE;
                }
            }));
            if (Intrinsics.areEqual(String.class, Promise.class)) {
                untypedAsyncFunctionComponent = new AsyncFunctionWithPromiseComponent("networkTaskCancelAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$41
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) {
                        Call call;
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        FileSystemModule.TaskHandler taskHandler = (FileSystemModule.TaskHandler) this.this$0.taskHandlers.get((String) promise);
                        if (taskHandler == null || (call = taskHandler.getCall()) == null) {
                            return;
                        }
                        call.cancel();
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters17 = moduleDefinitionBuilder.getConverters();
                AnyType anyType33 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
                if (anyType33 == null) {
                    anyType33 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$42
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(String.class);
                        }
                    }), converters17);
                }
                untypedAsyncFunctionComponent = new UntypedAsyncFunctionComponent("networkTaskCancelAsync", new AnyType[]{anyType33}, new Function1<Object[], Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$43
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) {
                        Call call;
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        FileSystemModule.TaskHandler taskHandler = (FileSystemModule.TaskHandler) this.this$0.taskHandlers.get((String) objArr[0]);
                        if (taskHandler == null || (call = taskHandler.getCall()) == null) {
                            return null;
                        }
                        call.cancel();
                        return Unit.INSTANCE;
                    }
                });
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("networkTaskCancelAsync", untypedAsyncFunctionComponent);
            TypeConverterProvider converters18 = moduleDefinitionBuilder.getConverters();
            AnyType anyType34 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType34 == null) {
                anyType34 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$16
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters18);
            }
            AnyType anyType35 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType35 == null) {
                anyType35 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$17
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters18);
            }
            AnyType anyType36 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
            if (anyType36 == null) {
                anyType36 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$18
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters18);
            }
            AnyType anyType37 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(DownloadOptions.class), bool));
            if (anyType37 == null) {
                anyType37 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(DownloadOptions.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$19
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(DownloadOptions.class);
                    }
                }), converters18);
            }
            AnyType anyType38 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool2));
            if (anyType38 == null) {
                anyType38 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), true, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$20
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.nullableTypeOf(String.class);
                    }
                }), converters18);
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("downloadResumableStartAsync", new AsyncFunctionWithPromiseComponent("downloadResumableStartAsync", new AnyType[]{anyType34, anyType35, anyType36, anyType37, anyType38}, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunctionWithPromise$21
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object[] objArr, Promise promise) throws IOException {
                    OkHttpClient.Builder builderNewBuilder;
                    OkHttpClient.Builder builderAddInterceptor;
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Intrinsics.checkNotNullParameter(promise, "promise");
                    Object obj = objArr[0];
                    Object obj2 = objArr[1];
                    Object obj3 = objArr[2];
                    Object obj4 = objArr[3];
                    final String str = (String) objArr[4];
                    DownloadOptions downloadOptions = (DownloadOptions) obj4;
                    final String str2 = (String) obj3;
                    String str3 = (String) obj;
                    Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath((String) obj2));
                    FileSystemModule fileSystemModule = this.this$0;
                    Intrinsics.checkNotNull(uri);
                    fileSystemModule.checkIfFileDirExists(uri);
                    if (!Intrinsics.areEqual(uri.getScheme(), "file")) {
                        throw new IOException("Unsupported scheme for location '" + uri + "'.");
                    }
                    final FileSystemModule fileSystemModule2 = this.this$0;
                    final FileSystemModule.ProgressListener progressListener = new FileSystemModule.ProgressListener() { // from class: expo.modules.filesystem.FileSystemModule$definition$1$21$progressListener$1
                        private long mLastUpdate = -1;

                        public final long getMLastUpdate() {
                            return this.mLastUpdate;
                        }

                        public final void setMLastUpdate(long j) {
                            this.mLastUpdate = j;
                        }

                        @Override // expo.modules.filesystem.FileSystemModule.ProgressListener
                        public void update(long bytesRead, long contentLength, boolean done) {
                            Bundle bundle = new Bundle();
                            Bundle bundle2 = new Bundle();
                            String str4 = str;
                            long j = bytesRead + (str4 != null ? Long.parseLong(str4) : 0L);
                            String str5 = str;
                            long j2 = contentLength + (str5 != null ? Long.parseLong(str5) : 0L);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (jCurrentTimeMillis > this.mLastUpdate + 100 || j == j2) {
                                this.mLastUpdate = jCurrentTimeMillis;
                                bundle2.putDouble("totalBytesWritten", j);
                                bundle2.putDouble("totalBytesExpectedToWrite", j2);
                                bundle.putString("uuid", str2);
                                bundle.putBundle(ThomasState.DATA, bundle2);
                                fileSystemModule2.sendEvent("expo-file-system.downloadProgress", bundle);
                            }
                        }
                    };
                    OkHttpClient okHttpClient = this.this$0.getOkHttpClient();
                    OkHttpClient okHttpClientBuild = (okHttpClient == null || (builderNewBuilder = okHttpClient.newBuilder()) == null || (builderAddInterceptor = builderNewBuilder.addInterceptor(new Interceptor() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$lambda$42$$inlined$-addInterceptor$1
                        @NotNull
                        public final Response intercept(@NotNull Interceptor.Chain chain) {
                            Intrinsics.checkNotNullParameter(chain, "chain");
                            Response responseProceed = chain.proceed(chain.request());
                            return responseProceed.newBuilder().body(new FileSystemModule.ProgressResponseBody(responseProceed.body(), progressListener)).build();
                        }
                    })) == null) ? null : builderAddInterceptor.build();
                    if (okHttpClientBuild == null) {
                        promise.reject(new FileSystemOkHttpNullException());
                        return;
                    }
                    Request.Builder builder = new Request.Builder();
                    if (str != null) {
                        builder.addHeader("Range", "bytes=" + str + "-");
                    }
                    if (downloadOptions.getHeaders() != null) {
                        for (Map.Entry<String, String> entry : downloadOptions.getHeaders().entrySet()) {
                            builder.addHeader(entry.getKey(), entry.getValue());
                        }
                    }
                    Request.Builder builderUrl = builder.url(str3);
                    OkHttp3.Request.Builder.build.Enter(builderUrl);
                    Call callNewCall = okHttpClientBuild.newCall(builderUrl.build());
                    this.this$0.taskHandlers.put(str2, new FileSystemModule.DownloadTaskHandler(uri, callNewCall));
                    BuildersKt.launch$default(this.this$0.moduleCoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new FileSystemModule$definition$1$21$3(this.this$0, new FileSystemModule.DownloadResumableTaskParams(downloadOptions, callNewCall, this.this$0.toFile(uri), str != null, promise), null), 3, (Object) null);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws IOException {
                    invoke2(objArr, promise);
                    return Unit.INSTANCE;
                }
            }));
            if (Intrinsics.areEqual(String.class, Promise.class)) {
                asyncFunctionWithPromiseComponent6 = new AsyncFunctionWithPromiseComponent("downloadResumablePauseAsync", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$44
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws FileSystemCannotFindTaskException, IOException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        String str = (String) promise;
                        FileSystemModule.TaskHandler taskHandler = (FileSystemModule.TaskHandler) this.this$0.taskHandlers.get(str);
                        if (taskHandler == null) {
                            throw new IOException("No download object available");
                        }
                        if (!(taskHandler instanceof FileSystemModule.DownloadTaskHandler)) {
                            throw new FileSystemCannotFindTaskException();
                        }
                        taskHandler.getCall().cancel();
                        this.this$0.taskHandlers.remove(str);
                        new Bundle().putString("resumeData", String.valueOf(this.this$0.toFile(((FileSystemModule.DownloadTaskHandler) taskHandler).getFileUri()).length()));
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws FileSystemCannotFindTaskException, IOException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters19 = moduleDefinitionBuilder.getConverters();
                AnyType anyType39 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), bool));
                if (anyType39 == null) {
                    anyType39 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$45
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(String.class);
                        }
                    }), converters19);
                }
                AnyType[] anyTypeArr14 = {anyType39};
                Function1<Object[], Bundle> function14 = new Function1<Object[], Bundle>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$AsyncFunction$46
                    @Override // kotlin.jvm.functions.Function1
                    public final Bundle invoke(Object[] objArr) throws FileSystemCannotFindTaskException, IOException {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        String str = (String) objArr[0];
                        FileSystemModule.TaskHandler taskHandler = (FileSystemModule.TaskHandler) this.this$0.taskHandlers.get(str);
                        if (taskHandler == null) {
                            throw new IOException("No download object available");
                        }
                        if (!(taskHandler instanceof FileSystemModule.DownloadTaskHandler)) {
                            throw new FileSystemCannotFindTaskException();
                        }
                        taskHandler.getCall().cancel();
                        this.this$0.taskHandlers.remove(str);
                        File file = this.this$0.toFile(((FileSystemModule.DownloadTaskHandler) taskHandler).getFileUri());
                        Bundle bundle = new Bundle();
                        bundle.putString("resumeData", String.valueOf(file.length()));
                        return bundle;
                    }
                };
                if (Intrinsics.areEqual(Bundle.class, cls)) {
                    stringAsyncFunctionComponent14 = new IntAsyncFunctionComponent("downloadResumablePauseAsync", anyTypeArr14, function14);
                } else if (Intrinsics.areEqual(Bundle.class, Boolean.TYPE)) {
                    stringAsyncFunctionComponent14 = new BoolAsyncFunctionComponent("downloadResumablePauseAsync", anyTypeArr14, function14);
                } else if (Intrinsics.areEqual(Bundle.class, Double.TYPE)) {
                    stringAsyncFunctionComponent14 = new DoubleAsyncFunctionComponent("downloadResumablePauseAsync", anyTypeArr14, function14);
                } else if (Intrinsics.areEqual(Bundle.class, Float.TYPE)) {
                    stringAsyncFunctionComponent14 = new FloatAsyncFunctionComponent("downloadResumablePauseAsync", anyTypeArr14, function14);
                } else {
                    stringAsyncFunctionComponent14 = Intrinsics.areEqual(Bundle.class, String.class) ? new StringAsyncFunctionComponent("downloadResumablePauseAsync", anyTypeArr14, function14) : new UntypedAsyncFunctionComponent("downloadResumablePauseAsync", anyTypeArr14, function14);
                }
                asyncFunctionWithPromiseComponent6 = stringAsyncFunctionComponent14;
            }
            moduleDefinitionBuilder.getAsyncFunctions().put("downloadResumablePauseAsync", asyncFunctionWithPromiseComponent6);
            Map<EventName, EventListener> eventListeners2 = moduleDefinitionBuilder.getEventListeners();
            EventName eventName2 = EventName.ON_ACTIVITY_RESULT;
            eventListeners2.put(eventName2, new EventListenerWithSenderAndPayload(eventName2, new Function2<Activity, OnActivityResultPayload, Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$OnActivityResult$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Activity activity, OnActivityResultPayload onActivityResultPayload) {
                    invoke2(activity, onActivityResultPayload);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Activity sender, OnActivityResultPayload payload) {
                    Intrinsics.checkNotNullParameter(sender, "sender");
                    Intrinsics.checkNotNullParameter(payload, "payload");
                    int requestCode = payload.getRequestCode();
                    int resultCode = payload.getResultCode();
                    Intent data = payload.getData();
                    if (requestCode != 5394 || this.this$0.dirPermissionsRequest == null) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    if (resultCode == -1 && data != null) {
                        Uri data2 = data.getData();
                        int flags = data.getFlags() & 3;
                        if (data2 != null) {
                            this.this$0.getAppContext().getThrowingActivity().getContentResolver().takePersistableUriPermission(data2, flags);
                        }
                        bundle.putBoolean(PermissionsResponse.GRANTED_KEY, true);
                        bundle.putString("directoryUri", String.valueOf(data2));
                    } else {
                        bundle.putBoolean(PermissionsResponse.GRANTED_KEY, false);
                    }
                    Promise promise = this.this$0.dirPermissionsRequest;
                    if (promise != null) {
                        promise.resolve(bundle);
                    }
                    this.this$0.dirPermissionsRequest = null;
                }
            }));
            Map<EventName, EventListener> eventListeners3 = moduleDefinitionBuilder.getEventListeners();
            EventName eventName3 = EventName.MODULE_DESTROY;
            eventListeners3.put(eventName3, new BasicEventListener(eventName3, new Function0<Unit>() { // from class: expo.modules.filesystem.FileSystemModule$definition$lambda$48$$inlined$OnDestroy$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    try {
                        CoroutineScopeKt.cancel(this.this$0.moduleCoroutineScope, new ModuleDestroyedException(null, 1, null));
                    } catch (IllegalStateException unused) {
                        Log.e(FileSystemModuleKt.TAG, "The scope does not have a job in it");
                    }
                }
            }));
            return moduleDefinitionBuilder.buildModule();
        } finally {
            Trace.endSection();
        }
    }

    private final void checkIfFileExists(Uri uri) throws IOException {
        File file = toFile(uri);
        if (file.exists()) {
            return;
        }
        throw new IOException("Directory for '" + file.getPath() + "' doesn't exist.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkIfFileDirExists(Uri uri) throws IOException {
        File file = toFile(uri);
        File parentFile = file.getParentFile();
        if (parentFile == null || !parentFile.exists()) {
            throw new IOException("Directory for '" + file.getPath() + "' doesn't exist. Please make sure directory '" + file.getParent() + "' exists before calling downloadAsync.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ensureDirExists(File dir) throws IOException {
        if (dir.isDirectory() || dir.mkdirs()) {
            return;
        }
        throw new IOException("Couldn't create directory '" + dir + "'");
    }

    private final EnumSet permissionsForPath(String path) {
        FilePermissionModuleInterface filePermission = getAppContext().getFilePermission();
        if (filePermission != null) {
            return filePermission.getPathPermissions(getContext(), path);
        }
        return null;
    }

    private final EnumSet permissionsForUri(Uri uri) {
        if (isSAFUri(uri)) {
            return permissionsForSAFUri(uri);
        }
        if (!Intrinsics.areEqual(uri.getScheme(), "content") && !Intrinsics.areEqual(uri.getScheme(), "asset")) {
            if (Intrinsics.areEqual(uri.getScheme(), "file")) {
                return permissionsForPath(uri.getPath());
            }
            return uri.getScheme() == null ? EnumSet.of(Permission.READ) : EnumSet.noneOf(Permission.class);
        }
        return EnumSet.of(Permission.READ);
    }

    private final EnumSet permissionsForSAFUri(Uri uri) {
        DocumentFile nearestSAFFile = getNearestSAFFile(uri);
        EnumSet enumSetNoneOf = EnumSet.noneOf(Permission.class);
        if (nearestSAFFile != null) {
            if (nearestSAFFile.canRead()) {
                enumSetNoneOf.add(Permission.READ);
            }
            if (nearestSAFFile.canWrite()) {
                enumSetNoneOf.add(Permission.WRITE);
            }
        }
        Intrinsics.checkNotNullExpressionValue(enumSetNoneOf, "apply(...)");
        return enumSetNoneOf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ensurePermission(Uri uri, Permission permission, String errorMsg) throws IOException {
        EnumSet enumSetPermissionsForUri = permissionsForUri(uri);
        if (enumSetPermissionsForUri == null || !enumSetPermissionsForUri.contains(permission)) {
            throw new IOException(errorMsg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ensurePermission(Uri uri, Permission permission) throws IOException {
        if (permission == Permission.READ) {
            ensurePermission(uri, permission, "Location '" + uri + "' isn't readable.");
        }
        if (permission == Permission.WRITE) {
            ensurePermission(uri, permission, "Location '" + uri + "' isn't writable.");
        }
        ensurePermission(uri, permission, "Location '" + uri + "' doesn't have permission '" + permission.name() + "'.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InputStream openAssetInputStream(Uri uri) throws IOException {
        String path = uri.getPath();
        if (path == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String strSubstring = path.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        InputStream inputStreamOpen = getContext().getAssets().open(strSubstring);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        return inputStreamOpen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InputStream openResourceInputStream(String resourceName) throws FileNotFoundException {
        int identifier = getContext().getResources().getIdentifier(resourceName, "raw", getContext().getPackageName());
        if (identifier == 0 && (identifier = getContext().getResources().getIdentifier(resourceName, "drawable", getContext().getPackageName())) == 0) {
            throw new FileNotFoundException("No resource found with the name '" + resourceName + "'");
        }
        InputStream inputStreamOpenRawResource = getContext().getResources().openRawResource(identifier);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
        return inputStreamOpenRawResource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void transformFilesFromSAF(DocumentFile documentFile, File outputDir, boolean copy) throws IOException {
        File file;
        if (documentFile.exists()) {
            if (!outputDir.isDirectory()) {
                File parentFile = outputDir.getParentFile();
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                    throw new IOException("Couldn't create folder in output dir.");
                }
            } else if (!outputDir.exists() && !outputDir.mkdirs()) {
                throw new IOException("Couldn't create folder in output dir.");
            }
            if (documentFile.isDirectory()) {
                for (DocumentFile documentFile2 : documentFile.listFiles()) {
                    Intrinsics.checkNotNull(documentFile2);
                    transformFilesFromSAF(documentFile2, outputDir, copy);
                }
                if (copy) {
                    return;
                }
                documentFile.delete();
                return;
            }
            String name = documentFile.getName();
            if (name != null) {
                if (outputDir.isDirectory()) {
                    file = new File(outputDir.getPath(), name);
                } else {
                    file = new File(outputDir.getPath());
                }
                InputStream inputStreamOpenInputStream = getContext().getContentResolver().openInputStream(documentFile.getUri());
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        IOUtils.copy(inputStreamOpenInputStream, fileOutputStream);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                        if (copy) {
                            return;
                        }
                        documentFile.delete();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(inputStreamOpenInputStream, th3);
                        throw th4;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Uri contentUriFromFile(File file) {
        Uri uriForFile = FileProvider.getUriForFile(getAppContext().getThrowingActivity().getApplication(), getAppContext().getThrowingActivity().getApplication().getPackageName() + ".FileSystemFileProvider", file);
        Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
        return uriForFile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Request createUploadRequest(String url, String fileUriString, FileSystemUploadOptions options, RequestBodyDecorator decorator) throws IOException {
        Uri uri = Uri.parse(FileSystemModuleKt.slashifyFilePath(fileUriString));
        Intrinsics.checkNotNull(uri);
        ensurePermission(uri, Permission.READ);
        checkIfFileExists(uri);
        Request.Builder builderUrl = new Request.Builder().url(url);
        Map<String, String> headers = options.getHeaders();
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                builderUrl.addHeader(entry.getKey(), entry.getValue());
            }
        }
        Request.Builder builderMethod = builderUrl.method(options.getHttpMethod().getValue(), createRequestBody(options, decorator, toFile(uri)));
        OkHttp3.Request.Builder.build.Enter(builderMethod);
        return builderMethod.build();
    }

    private final RequestBody createRequestBody(FileSystemUploadOptions options, RequestBodyDecorator decorator, File file) {
        int i = WhenMappings.$EnumSwitchMapping$0[options.getUploadType().ordinal()];
        if (i == 1) {
            return decorator.decorate(RequestBody.Companion.create(file, (MediaType) null));
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        MultipartBody.Builder type = new MultipartBody.Builder((String) null, 1, (DefaultConstructorMarker) null).setType(MultipartBody.FORM);
        Map<String, String> parameters = options.getParameters();
        if (parameters != null) {
            for (Map.Entry<String, String> entry : parameters.entrySet()) {
                type.addFormDataPart(entry.getKey(), entry.getValue().toString());
            }
        }
        String mimeType = options.getMimeType();
        if (mimeType == null) {
            mimeType = URLConnection.guessContentTypeFromName(file.getName());
            Intrinsics.checkNotNullExpressionValue(mimeType, "guessContentTypeFromName(...)");
        }
        String fieldName = options.getFieldName();
        if (fieldName == null) {
            fieldName = file.getName();
        }
        Intrinsics.checkNotNull(fieldName);
        type.addFormDataPart(fieldName, file.getName(), decorator.decorate(RequestBody.Companion.create(file, MediaType.Companion.parse(mimeType))));
        return type.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class DownloadResumableTaskParams {
        private final Call call;
        private final File file;
        private final boolean isResume;
        private final DownloadOptions options;
        private final Promise promise;

        public final DownloadOptions component1() {
            return this.options;
        }

        public final Call component2() {
            return this.call;
        }

        public final File component3() {
            return this.file;
        }

        public final boolean component4() {
            return this.isResume;
        }

        public final Promise component5() {
            return this.promise;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DownloadResumableTaskParams)) {
                return false;
            }
            DownloadResumableTaskParams downloadResumableTaskParams = (DownloadResumableTaskParams) obj;
            return Intrinsics.areEqual(this.options, downloadResumableTaskParams.options) && Intrinsics.areEqual(this.call, downloadResumableTaskParams.call) && Intrinsics.areEqual(this.file, downloadResumableTaskParams.file) && this.isResume == downloadResumableTaskParams.isResume && Intrinsics.areEqual(this.promise, downloadResumableTaskParams.promise);
        }

        public int hashCode() {
            return (((((((this.options.hashCode() * 31) + this.call.hashCode()) * 31) + this.file.hashCode()) * 31) + Boolean.hashCode(this.isResume)) * 31) + this.promise.hashCode();
        }

        public String toString() {
            return "DownloadResumableTaskParams(options=" + this.options + ", call=" + this.call + ", file=" + this.file + ", isResume=" + this.isResume + ", promise=" + this.promise + ")";
        }

        public DownloadResumableTaskParams(DownloadOptions options, Call call, File file, boolean z, Promise promise) {
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(promise, "promise");
            this.options = options;
            this.call = call;
            this.file = file;
            this.isResume = z;
            this.promise = promise;
        }
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemModule$downloadResumableTask$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ DownloadResumableTaskParams $params;
        int label;
        final /* synthetic */ FileSystemModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(DownloadResumableTaskParams downloadResumableTaskParams, FileSystemModule fileSystemModule, Continuation continuation) {
            super(2, continuation);
            this.$params = downloadResumableTaskParams;
            this.this$0 = fileSystemModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$params, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DownloadResumableTaskParams downloadResumableTaskParams = this.$params;
            DownloadOptions downloadOptionsComponent1 = downloadResumableTaskParams.component1();
            Call callComponent2 = downloadResumableTaskParams.component2();
            File fileComponent3 = downloadResumableTaskParams.component3();
            boolean zComponent4 = downloadResumableTaskParams.component4();
            Promise promiseComponent5 = downloadResumableTaskParams.component5();
            try {
                Response responseExecute = callComponent2.execute();
                ResponseBody responseBodyBody = responseExecute.body();
                Intrinsics.checkNotNull(responseBodyBody);
                BufferedInputStream bufferedInputStream = new BufferedInputStream(responseBodyBody.byteStream());
                FileOutputStream fileOutputStream = new FileOutputStream(fileComponent3, zComponent4);
                byte[] bArr = new byte[1024];
                Ref.IntRef intRef = new Ref.IntRef();
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    intRef.element = i;
                    if (i == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
                Bundle bundle = new Bundle();
                FileSystemModule fileSystemModule = this.this$0;
                bundle.putString("uri", Uri.fromFile(fileComponent3).toString());
                bundle.putInt("status", responseExecute.code());
                bundle.putBundle("headers", fileSystemModule.translateHeaders(responseExecute.headers()));
                Boolean boolBoxBoolean = Boxing.boxBoolean(downloadOptionsComponent1.getMd5());
                if (!boolBoxBoolean.booleanValue()) {
                    boolBoxBoolean = null;
                }
                if (boolBoxBoolean != null) {
                    bundle.putString("md5", fileSystemModule.md5(fileComponent3));
                }
                responseExecute.close();
                promiseComponent5.resolve(bundle);
            } catch (Exception e) {
                if (callComponent2.isCanceled()) {
                    promiseComponent5.resolve((Object) null);
                    return null;
                }
                String message = e.getMessage();
                if (message != null) {
                    Boxing.boxInt(Log.e(FileSystemModuleKt.TAG, message));
                }
                String str = FileSystemModuleKt.TAG;
                Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$p(...)");
                promiseComponent5.reject(str, e.getMessage(), e);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object downloadResumableTask(DownloadResumableTaskParams downloadResumableTaskParams, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(downloadResumableTaskParams, this, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class TaskHandler {
        private final Call call;

        public TaskHandler(Call call) {
            Intrinsics.checkNotNullParameter(call, "call");
            this.call = call;
        }

        public final Call getCall() {
            return this.call;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class DownloadTaskHandler extends TaskHandler {
        private final Uri fileUri;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DownloadTaskHandler(Uri fileUri, Call call) {
            super(call);
            Intrinsics.checkNotNullParameter(fileUri, "fileUri");
            Intrinsics.checkNotNullParameter(call, "call");
            this.fileUri = fileUri;
        }

        public final Uri getFileUri() {
            return this.fileUri;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class ProgressResponseBody extends ResponseBody {
        private BufferedSource bufferedSource;
        private final ProgressListener progressListener;
        private final ResponseBody responseBody;

        public ProgressResponseBody(ResponseBody responseBody, ProgressListener progressListener) {
            Intrinsics.checkNotNullParameter(progressListener, "progressListener");
            this.responseBody = responseBody;
            this.progressListener = progressListener;
        }

        public MediaType contentType() {
            ResponseBody responseBody = this.responseBody;
            if (responseBody != null) {
                return responseBody.contentType();
            }
            return null;
        }

        public long contentLength() {
            ResponseBody responseBody = this.responseBody;
            if (responseBody != null) {
                return responseBody.contentLength();
            }
            return -1L;
        }

        public BufferedSource source() {
            BufferedSource bufferedSource = this.bufferedSource;
            if (bufferedSource != null) {
                return bufferedSource;
            }
            ResponseBody responseBody = this.responseBody;
            Intrinsics.checkNotNull(responseBody);
            return Okio.buffer(source(responseBody.source()));
        }

        private final Source source(final Source source) {
            return new ForwardingSource(source) { // from class: expo.modules.filesystem.FileSystemModule$ProgressResponseBody$source$1
                private long totalBytesRead;

                public final long getTotalBytesRead() {
                    return this.totalBytesRead;
                }

                public final void setTotalBytesRead(long j) {
                    this.totalBytesRead = j;
                }

                public long read(Buffer sink, long byteCount) throws IOException {
                    Intrinsics.checkNotNullParameter(sink, "sink");
                    long j = super.read(sink, byteCount);
                    this.totalBytesRead += j != -1 ? j : 0L;
                    FileSystemModule.ProgressListener progressListener = this.progressListener;
                    long j2 = this.totalBytesRead;
                    ResponseBody responseBody = this.responseBody;
                    progressListener.update(j2, responseBody != null ? responseBody.contentLength() : -1L, j == -1);
                    return j;
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized OkHttpClient getOkHttpClient() {
        try {
            if (this.client == null) {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                this.client = builder.connectTimeout(60L, timeUnit).readTimeout(60L, timeUnit).writeTimeout(60L, timeUnit).build();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.client;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String md5(File file) {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            char[] cArrEncodeHex = Hex.encodeHex(DigestUtils.md5(fileInputStream));
            Intrinsics.checkNotNullExpressionValue(cArrEncodeHex, "encodeHex(...)");
            String str = new String(cArrEncodeHex);
            CloseableKt.closeFinally(fileInputStream, null);
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void forceDelete(File file) throws IOException {
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                throw new IOException("Failed to list contents of " + file);
            }
            IOException e = null;
            for (File file2 : fileArrListFiles) {
                try {
                    Intrinsics.checkNotNull(file2);
                    forceDelete(file2);
                } catch (IOException e2) {
                    e = e2;
                }
            }
            if (e != null) {
                throw e;
            }
            if (file.delete()) {
                return;
            }
            throw new IOException("Unable to delete directory " + file + ".");
        }
        if (file.delete()) {
            return;
        }
        throw new IOException("Unable to delete file: " + file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getFileSize(File file) {
        Object obj;
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return 0L;
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file2 : fileArrListFiles) {
            Intrinsics.checkNotNull(file2);
            arrayList.add(Long.valueOf(getFileSize(file2)));
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            while (it.hasNext()) {
                next = Long.valueOf(((Number) next).longValue() + ((Number) it.next()).longValue());
            }
            obj = next;
        } else {
            obj = null;
        }
        Long l = (Long) obj;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InputStream getInputStream(Uri uri) throws IOException {
        if (Intrinsics.areEqual(uri.getScheme(), "file")) {
            return new FileInputStream(toFile(uri));
        }
        if (Intrinsics.areEqual(uri.getScheme(), "asset")) {
            return openAssetInputStream(uri);
        }
        if (isSAFUri(uri)) {
            InputStream inputStreamOpenInputStream = getContext().getContentResolver().openInputStream(uri);
            Intrinsics.checkNotNull(inputStreamOpenInputStream);
            return inputStreamOpenInputStream;
        }
        throw new IOException("Unsupported scheme for location '" + uri + "'.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OutputStream getOutputStream(Uri uri) throws IOException {
        if (Intrinsics.areEqual(uri.getScheme(), "file")) {
            return new FileOutputStream(toFile(uri));
        }
        if (isSAFUri(uri)) {
            OutputStream outputStreamOpenOutputStream = getContext().getContentResolver().openOutputStream(uri);
            Intrinsics.checkNotNull(outputStreamOpenOutputStream);
            return outputStreamOpenOutputStream;
        }
        throw new IOException("Unsupported scheme for location '" + uri + "'.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DocumentFile getNearestSAFFile(Uri uri) {
        DocumentFile documentFileFromSingleUri = DocumentFile.fromSingleUri(getContext(), uri);
        return (documentFileFromSingleUri == null || !documentFileFromSingleUri.isFile()) ? DocumentFile.fromTreeUri(getContext(), uri) : documentFileFromSingleUri;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File toFile(Uri uri) throws IOException {
        if (uri.getPath() != null) {
            String path = uri.getPath();
            Intrinsics.checkNotNull(path);
            return new File(path);
        }
        throw new IOException("Invalid Uri: " + uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSAFUri(Uri uri) {
        if (!Intrinsics.areEqual(uri.getScheme(), "content")) {
            return false;
        }
        String host = uri.getHost();
        return host != null ? StringsKt.startsWith$default(host, "com.android.externalstorage", false, 2, (Object) null) : false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String parseFileUri(String uriStr) {
        String strSubstring = uriStr.substring(StringsKt.indexOf$default(uriStr, ':', 0, false, 6, (Object) null) + 3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] getInputStreamBytes(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException unused2) {
        }
        return byteArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle translateHeaders(Headers headers) {
        Bundle bundle = new Bundle();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            String strName = headers.name(i);
            if (bundle.containsKey(strName)) {
                bundle.putString(strName, bundle.getString(strName) + ", " + headers.value(i));
            } else {
                bundle.putString(strName, headers.value(i));
            }
        }
        return bundle;
    }
}
