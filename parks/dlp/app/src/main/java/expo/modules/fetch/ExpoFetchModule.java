package expo.modules.fetch;

import android.util.Log;
import androidx.tracing.Trace;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.network.CookieJarContainer;
import com.facebook.react.modules.network.ForwardingCookieHandler;
import com.facebook.react.modules.network.OkHttpClientProvider;
import expo.modules.core.errors.ModuleDestroyedException;
import expo.modules.interfaces.permissions.PermissionsResponse;
import expo.modules.kotlin.AppContext;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.classcomponent.ClassComponentBuilder;
import expo.modules.kotlin.events.BasicEventListener;
import expo.modules.kotlin.events.EventListener;
import expo.modules.kotlin.events.EventName;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.Exceptions;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.functions.AsyncFunctionComponent;
import expo.modules.kotlin.functions.AsyncFunctionWithPromiseComponent;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.SyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.objects.PropertyComponentBuilderWithThis;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeProvider;
import expo.modules.kotlin.types.LazyKType;
import expo.modules.kotlin.types.ReturnType;
import expo.modules.kotlin.types.ReturnTypeProvider;
import expo.modules.kotlin.types.TypeConverterProvider;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okhttp3.JavaNetCookieJar;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\t\u001a\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lexpo/modules/fetch/ExpoFetchModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "client", "Lokhttp3/OkHttpClient;", "getClient", "()Lokhttp3/OkHttpClient;", "client$delegate", "Lkotlin/Lazy;", "cookieHandler", "Lcom/facebook/react/modules/network/ForwardingCookieHandler;", "getCookieHandler", "()Lcom/facebook/react/modules/network/ForwardingCookieHandler;", "cookieHandler$delegate", "cookieJarContainer", "Lcom/facebook/react/modules/network/CookieJarContainer;", "getCookieJarContainer", "()Lcom/facebook/react/modules/network/CookieJarContainer;", "cookieJarContainer$delegate", "reactContext", "Lcom/facebook/react/bridge/ReactContext;", "getReactContext", "()Lcom/facebook/react/bridge/ReactContext;", "moduleCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "getModuleCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "moduleCoroutineScope$delegate", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "Companion", "expo_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExpoFetchModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExpoFetchModule.kt\nexpo/modules/fetch/ExpoFetchModule\n+ 2 Module.kt\nexpo/modules/kotlin/modules/ModuleKt\n+ 3 ExpoTrace.kt\nexpo/modules/kotlin/tracing/ExpoTraceKt\n+ 4 Trace.kt\nandroidx/tracing/TraceKt\n+ 5 ModuleDefinitionBuilder.kt\nexpo/modules/kotlin/modules/InternalModuleDefinitionBuilder\n+ 6 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeKt\n+ 7 AnyType.kt\nexpo/modules/kotlin/types/AnyTypeProvider\n+ 8 ClassComponentBuilder.kt\nexpo/modules/kotlin/classcomponent/ClassComponentBuilder\n+ 9 ReturnType.kt\nexpo/modules/kotlin/types/ReturnTypeKt\n+ 10 ReturnType.kt\nexpo/modules/kotlin/types/ReturnTypeProvider\n+ 11 ObjectDefinitionBuilder.kt\nexpo/modules/kotlin/objects/ObjectDefinitionBuilder\n+ 12 UntypedAsyncFunctionComponent.kt\nexpo/modules/kotlin/functions/UntypedAsyncFunctionComponentKt\n+ 13 EnforceType.kt\nexpo/modules/kotlin/types/EnforceTypeKt\n+ 14 PropertyComponentBuilder.kt\nexpo/modules/kotlin/objects/PropertyComponentBuilderWithThis\n*L\n1#1,150:1\n61#2:151\n14#3:152\n25#3:153\n27#4,3:154\n31#4:601\n110#5,2:157\n124#5,2:159\n202#5,5:161\n207#5,3:178\n210#5,2:439\n202#5,5:441\n207#5,3:458\n210#5,2:599\n167#6,2:166\n158#6,8:170\n171#6,7:196\n168#6:203\n158#6,8:206\n176#6:214\n181#6,8:244\n168#6:252\n158#6,8:255\n189#6:263\n168#6:264\n158#6,8:265\n187#6:273\n171#6,7:394\n168#6:401\n158#6,8:404\n176#6:412\n171#6,7:417\n168#6:424\n158#6,8:427\n176#6:435\n167#6,2:446\n158#6,8:450\n171#6,7:462\n168#6:469\n158#6,8:472\n176#6:480\n207#6,10:489\n168#6:499\n158#6,8:502\n217#6:510\n168#6:511\n158#6,8:512\n218#6:520\n168#6:521\n158#6,8:522\n219#6:530\n168#6:531\n158#6,8:532\n215#6:540\n171#6,7:552\n168#6:559\n158#6,8:562\n176#6:570\n143#7,2:168\n143#7,2:204\n143#7,2:253\n143#7,2:402\n143#7,2:425\n143#7,2:448\n143#7,2:470\n143#7,2:500\n143#7,2:560\n88#8:181\n89#8,2:186\n185#8,2:303\n187#8,2:316\n185#8,2:318\n187#8,2:331\n185#8,2:333\n187#8,2:346\n185#8,2:348\n187#8,2:361\n185#8,2:363\n187#8,2:376\n185#8,2:378\n187#8,2:391\n96#8:461\n99#8,3:485\n20#9:182\n20#9:307\n20#9:322\n20#9:337\n20#9:352\n20#9:367\n20#9:382\n20#9:481\n13#10,3:183\n13#10,3:308\n13#10,3:323\n13#10,3:338\n13#10,3:353\n13#10,3:368\n13#10,3:383\n13#10,3:482\n243#11,8:188\n251#11,2:241\n259#11:243\n262#11,3:300\n272#11:393\n275#11,3:413\n272#11:416\n275#11,3:436\n347#11:488\n350#11,3:541\n243#11,8:544\n251#11,2:597\n13#12,6:215\n19#12,19:222\n13#12,6:274\n19#12,19:281\n13#12,6:571\n19#12,19:578\n11#13:221\n11#13:280\n11#13:577\n42#14,2:305\n46#14,5:311\n42#14,2:320\n46#14,5:326\n42#14,2:335\n46#14,5:341\n42#14,2:350\n46#14,5:356\n42#14,2:365\n46#14,5:371\n42#14,2:380\n46#14,5:386\n*S KotlinDebug\n*F\n+ 1 ExpoFetchModule.kt\nexpo/modules/fetch/ExpoFetchModule\n*L\n43#1:151\n43#1:152\n43#1:153\n43#1:154,3\n43#1:601\n46#1:157,2\n50#1:159,2\n61#1:161,5\n61#1:178,3\n61#1:439,2\n114#1:441,5\n114#1:458,3\n114#1:599,2\n61#1:166,2\n61#1:170,8\n66#1:196,7\n66#1:203\n66#1:206,8\n66#1:214\n70#1:244,8\n70#1:252\n70#1:255,8\n70#1:263\n70#1:264\n70#1:265,8\n70#1:273\n98#1:394,7\n98#1:401\n98#1:404,8\n98#1:412\n105#1:417,7\n105#1:424\n105#1:427,8\n105#1:435\n114#1:446,2\n114#1:450,8\n115#1:462,7\n115#1:469\n115#1:472,8\n115#1:480\n119#1:489,10\n119#1:499\n119#1:502,8\n119#1:510\n119#1:511\n119#1:512,8\n119#1:520\n119#1:521\n119#1:522,8\n119#1:530\n119#1:531\n119#1:532,8\n119#1:540\n140#1:552,7\n140#1:559\n140#1:562,8\n140#1:570\n61#1:168,2\n66#1:204,2\n70#1:253,2\n98#1:402,2\n105#1:425,2\n114#1:448,2\n115#1:470,2\n119#1:500,2\n140#1:560,2\n62#1:181\n62#1:186,2\n74#1:303,2\n74#1:316,2\n78#1:318,2\n78#1:331,2\n82#1:333,2\n82#1:346,2\n86#1:348,2\n86#1:361,2\n90#1:363,2\n90#1:376,2\n94#1:378,2\n94#1:391,2\n115#1:461\n115#1:485,3\n62#1:182\n74#1:307\n78#1:322\n82#1:337\n86#1:352\n90#1:367\n94#1:382\n115#1:481\n62#1:183,3\n74#1:308,3\n78#1:323,3\n82#1:338,3\n86#1:353,3\n90#1:368,3\n94#1:383,3\n115#1:482,3\n66#1:188,8\n66#1:241,2\n70#1:243\n70#1:300,3\n98#1:393\n98#1:413,3\n105#1:416\n105#1:436,3\n119#1:488\n119#1:541,3\n140#1:544,8\n140#1:597,2\n66#1:215,6\n66#1:222,19\n70#1:274,6\n70#1:281,19\n140#1:571,6\n140#1:578,19\n66#1:221\n70#1:280\n140#1:577\n74#1:305,2\n74#1:311,5\n78#1:320,2\n78#1:326,5\n82#1:335,2\n82#1:341,5\n86#1:350,2\n86#1:356,5\n90#1:365,2\n90#1:371,5\n94#1:380,2\n94#1:386,5\n*E\n"})
public final class ExpoFetchModule extends Module {
    private static final String TAG = ExpoFetchModule.class.getSimpleName();

    /* JADX INFO: renamed from: client$delegate, reason: from kotlin metadata */
    private final Lazy client = LazyKt.lazy(new Function0() { // from class: expo.modules.fetch.ExpoFetchModule$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExpoFetchModule.client_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: cookieHandler$delegate, reason: from kotlin metadata */
    private final Lazy cookieHandler = LazyKt.lazy(new Function0() { // from class: expo.modules.fetch.ExpoFetchModule$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExpoFetchModule.cookieHandler_delegate$lambda$1(this.f$0);
        }
    });

    /* JADX INFO: renamed from: cookieJarContainer$delegate, reason: from kotlin metadata */
    private final Lazy cookieJarContainer = LazyKt.lazy(new Function0() { // from class: expo.modules.fetch.ExpoFetchModule$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExpoFetchModule.cookieJarContainer_delegate$lambda$2(this.f$0);
        }
    });

    /* JADX INFO: renamed from: moduleCoroutineScope$delegate, reason: from kotlin metadata */
    private final Lazy moduleCoroutineScope = LazyKt.lazy(new Function0() { // from class: expo.modules.fetch.ExpoFetchModule$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ExpoFetchModule.moduleCoroutineScope_delegate$lambda$3(this.f$0);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public final OkHttpClient getClient() {
        return (OkHttpClient) this.client.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OkHttpClient client_delegate$lambda$0(ExpoFetchModule expoFetchModule) {
        return OkHttpClientProvider.createClient(expoFetchModule.getReactContext()).newBuilder().addInterceptor(new OkHttpFileUrlInterceptor(expoFetchModule.getReactContext())).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ForwardingCookieHandler cookieHandler_delegate$lambda$1(ExpoFetchModule expoFetchModule) {
        return new ForwardingCookieHandler(expoFetchModule.getReactContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ForwardingCookieHandler getCookieHandler() {
        return (ForwardingCookieHandler) this.cookieHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CookieJarContainer cookieJarContainer_delegate$lambda$2(ExpoFetchModule expoFetchModule) {
        CookieJarContainer cookieJarContainerCookieJar = expoFetchModule.getClient().cookieJar();
        Intrinsics.checkNotNull(cookieJarContainerCookieJar, "null cannot be cast to non-null type com.facebook.react.modules.network.CookieJarContainer");
        return cookieJarContainerCookieJar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CookieJarContainer getCookieJarContainer() {
        return (CookieJarContainer) this.cookieJarContainer.getValue();
    }

    private final ReactContext getReactContext() throws Exceptions.ReactContextLost {
        ReactContext reactContext = getAppContext().getReactContext();
        ReactContext reactContext2 = reactContext instanceof ReactContext ? reactContext : null;
        if (reactContext2 != null) {
            return reactContext2;
        }
        throw new Exceptions.ReactContextLost();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CoroutineScope getModuleCoroutineScope() {
        return (CoroutineScope) this.moduleCoroutineScope.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineScope moduleCoroutineScope_delegate$lambda$3(ExpoFetchModule expoFetchModule) {
        return CoroutineScopeKt.CoroutineScope(expoFetchModule.getAppContext().getModulesQueue().getCoroutineContext().plus(new CoroutineName("expo.modules.fetch.CoroutineScope")));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x06d6 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:104:0x06fb A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0702 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:108:0x070a A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0710 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0718 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:112:0x071e A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0726 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:115:0x072c A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:117:0x0734 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:118:0x073a A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:122:0x075a A[Catch: all -> 0x00e6, TRY_ENTER, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x027e A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:51:0x02e3 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0344 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:57:0x03a5 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0406 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0467 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:66:0x04b5 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:69:0x04f7 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0533 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0559 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:75:0x056e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0596 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:81:0x05bc A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:84:0x05fc A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0623 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:90:0x064a A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:91:0x065f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0678 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:95:0x068d  */
    /* JADX WARN: Code duplicated, block: B:98:0x06ae A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:99:0x06bd A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:3:0x005b, B:6:0x009d, B:8:0x00cb, B:12:0x00f2, B:14:0x0114, B:15:0x0128, B:17:0x013b, B:23:0x018f, B:25:0x01b1, B:26:0x01c3, B:28:0x01d8, B:29:0x01ea, B:31:0x01fd, B:46:0x0243, B:48:0x027e, B:49:0x0292, B:51:0x02e3, B:52:0x02f7, B:54:0x0344, B:55:0x0358, B:57:0x03a5, B:58:0x03b9, B:60:0x0406, B:61:0x041a, B:63:0x0467, B:64:0x047b, B:66:0x04b5, B:67:0x04c7, B:69:0x04f7, B:70:0x0509, B:72:0x0533, B:74:0x0559, B:76:0x0570, B:78:0x0596, B:79:0x05a8, B:81:0x05bc, B:82:0x05d0, B:84:0x05fc, B:85:0x060e, B:87:0x0623, B:88:0x0635, B:90:0x064a, B:92:0x0661, B:94:0x0678, B:96:0x068f, B:98:0x06ae, B:119:0x0740, B:99:0x06bd, B:101:0x06d6, B:102:0x06e8, B:104:0x06fb, B:106:0x0702, B:108:0x070a, B:109:0x0710, B:111:0x0718, B:112:0x071e, B:114:0x0726, B:115:0x072c, B:117:0x0734, B:118:0x073a, B:122:0x075a, B:123:0x0761, B:33:0x0206, B:35:0x020e, B:36:0x0214, B:38:0x021c, B:39:0x0222, B:41:0x022a, B:42:0x0230, B:44:0x0238, B:45:0x023e, B:18:0x014d, B:20:0x0166, B:22:0x0181, B:124:0x0762, B:125:0x0768), top: B:128:0x005b }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // expo.modules.kotlin.modules.Module
    @NotNull
    public ModuleDefinitionData definition() {
        AnyType anyType;
        AsyncFunctionComponent untypedAsyncFunctionComponent;
        Class cls;
        AsyncFunctionComponent stringAsyncFunctionComponent;
        AsyncFunctionComponent floatAsyncFunctionComponent;
        ReturnType returnType;
        ReturnType returnType2;
        ReturnType returnType3;
        ReturnType returnType4;
        ReturnType returnType5;
        ReturnType returnType6;
        TypeConverterProvider converters;
        AnyType anyType2;
        TypeConverterProvider converters2;
        AnyType anyType3;
        KClass orCreateKotlinClass;
        ClassComponentBuilder classComponentBuilder;
        Module module;
        AnyType anyType4;
        AnyType anyType5;
        TypeConverterProvider converters3;
        AnyType anyType6;
        ReturnType returnType7;
        TypeConverterProvider converters4;
        AnyType anyType7;
        AnyType anyType8;
        AnyType anyType9;
        AnyType anyType10;
        TypeConverterProvider converters5;
        AnyType anyType11;
        AnyType[] anyTypeArr;
        Function1<Object[], Unit> function1;
        AsyncFunctionComponent untypedAsyncFunctionComponent2;
        AsyncFunctionComponent asyncFunctionWithPromiseComponent;
        Class<Promise> cls2 = Promise.class;
        String str = "constructor";
        Trace.beginSection("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            ModuleDefinitionBuilder moduleDefinitionBuilder = new ModuleDefinitionBuilder(this);
            moduleDefinitionBuilder.Name("ExpoFetchModule");
            Map<EventName, EventListener> eventListeners = moduleDefinitionBuilder.getEventListeners();
            EventName eventName = EventName.MODULE_CREATE;
            eventListeners.put(eventName, new BasicEventListener(eventName, new Function0<Unit>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$$inlined$OnCreate$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.getCookieJarContainer().setCookieJar(new JavaNetCookieJar(this.this$0.getCookieHandler()));
                }
            }));
            Map<EventName, EventListener> eventListeners2 = moduleDefinitionBuilder.getEventListeners();
            EventName eventName2 = EventName.MODULE_DESTROY;
            eventListeners2.put(eventName2, new BasicEventListener(eventName2, new Function0<Unit>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$$inlined$OnDestroy$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.this$0.getCookieHandler().destroy();
                    this.this$0.getCookieJarContainer().removeCookieJar();
                    try {
                        CoroutineScopeKt.cancel(this.this$0.getModuleCoroutineScope(), new ModuleDestroyedException(null, 1, null));
                    } catch (IllegalStateException unused) {
                        Log.e(ExpoFetchModule.TAG, "The scope does not have a job in it");
                    }
                }
            }));
            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(NativeResponse.class);
            Module module2 = moduleDefinitionBuilder.getModule();
            if (module2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            AppContext appContext = module2.getAppContext();
            String simpleName = JvmClassMappingKt.getJavaClass(orCreateKotlinClass2).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            AnyTypeProvider anyTypeProvider = AnyTypeProvider.INSTANCE;
            KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(NativeResponse.class);
            Boolean bool = Boolean.FALSE;
            AnyType anyType12 = anyTypeProvider.getTypesMap().get(new Pair(orCreateKotlinClass3, bool));
            if (anyType12 == null) {
                anyType = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeResponse.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$$inlined$Class$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeResponse.class);
                    }
                }), null);
            } else {
                anyType = anyType12;
            }
            ClassComponentBuilder classComponentBuilder2 = new ClassComponentBuilder(appContext, simpleName, orCreateKotlinClass2, anyType, moduleDefinitionBuilder.getConverters());
            AnyType[] anyTypeArr2 = new AnyType[0];
            ReturnTypeProvider returnTypeProvider = ReturnTypeProvider.INSTANCE;
            ReturnType returnType8 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Object.class));
            if (returnType8 == null) {
                returnType8 = new ReturnType(Reflection.getOrCreateKotlinClass(Object.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Object.class), returnType8);
            }
            classComponentBuilder2.setConstructor(new SyncFunctionComponent("constructor", anyTypeArr2, returnType8, new Function1<Object[], Object>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$Constructor$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new NativeResponse(this.this$0.getAppContext(), this.this$0.getModuleCoroutineScope());
                }
            }));
            if (Intrinsics.areEqual(NativeResponse.class, cls2)) {
                untypedAsyncFunctionComponent = new AsyncFunctionWithPromiseComponent("startStreaming", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$AsyncFunction$1
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        ((NativeResponse) promise).startStreaming();
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
                cls2 = cls2;
                str = "constructor";
            } else {
                TypeConverterProvider converters6 = classComponentBuilder2.getConverters();
                AnyType anyType13 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeResponse.class), bool));
                if (anyType13 == null) {
                    anyType13 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeResponse.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$AsyncFunction$2
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(NativeResponse.class);
                        }
                    }), converters6);
                }
                untypedAsyncFunctionComponent = new UntypedAsyncFunctionComponent("startStreaming", new AnyType[]{anyType13}, new Function1<Object[], byte[]>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$AsyncFunction$3
                    @Override // kotlin.jvm.functions.Function1
                    public final byte[] invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        return ((NativeResponse) objArr[0]).startStreaming();
                    }
                });
            }
            classComponentBuilder2.getAsyncFunctions().put("startStreaming", untypedAsyncFunctionComponent);
            TypeConverterProvider converters7 = classComponentBuilder2.getConverters();
            AnyType anyType14 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeResponse.class), bool));
            if (anyType14 == null) {
                anyType14 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeResponse.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$AsyncFunction$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeResponse.class);
                    }
                }), converters7);
            }
            AnyType anyType15 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(r15), bool));
            if (anyType15 == null) {
                anyType15 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$AsyncFunction$5
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), converters7);
            }
            AnyType[] anyTypeArr3 = {anyType14, anyType15};
            Function1<Object[], Unit> function2 = new Function1<Object[], Unit>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$AsyncFunction$6
                @Override // kotlin.jvm.functions.Function1
                public final Unit invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Object obj = objArr[0];
                    ((NativeResponse) obj).cancelStreaming();
                    return Unit.INSTANCE;
                }
            };
            Class cls3 = Integer.TYPE;
            if (Intrinsics.areEqual(Unit.class, cls3)) {
                floatAsyncFunctionComponent = new IntAsyncFunctionComponent("cancelStreaming", anyTypeArr3, function2);
            } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                floatAsyncFunctionComponent = new BoolAsyncFunctionComponent("cancelStreaming", anyTypeArr3, function2);
            } else {
                if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                    if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                        floatAsyncFunctionComponent = new FloatAsyncFunctionComponent("cancelStreaming", anyTypeArr3, function2);
                    } else {
                        cls = r15;
                        stringAsyncFunctionComponent = Intrinsics.areEqual(Unit.class, cls) ? new StringAsyncFunctionComponent("cancelStreaming", anyTypeArr3, function2) : new UntypedAsyncFunctionComponent("cancelStreaming", anyTypeArr3, function2);
                    }
                    classComponentBuilder2.getAsyncFunctions().put("cancelStreaming", stringAsyncFunctionComponent);
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis = new PropertyComponentBuilderWithThis(classComponentBuilder2.getOwnerType().getKType(), "bodyUsed");
                    AnyType[] anyTypeArr4 = {new AnyType(propertyComponentBuilderWithThis.getThisType(), null, 2, 0 == true ? 1 : 0)};
                    returnType = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(r11));
                    if (returnType == null) {
                        returnType = new ReturnType(Reflection.getOrCreateKotlinClass(r11));
                        returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Boolean.class), returnType);
                    }
                    SyncFunctionComponent syncFunctionComponent = new SyncFunctionComponent("get", anyTypeArr4, returnType, new Function1<Object[], Object>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$Property$1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return Boolean.valueOf(((NativeResponse) it[0]).getBodyUsed());
                        }
                    });
                    syncFunctionComponent.setOwnerType(propertyComponentBuilderWithThis.getThisType());
                    syncFunctionComponent.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis.setGetter(syncFunctionComponent);
                    classComponentBuilder2.getProperties().put("bodyUsed", propertyComponentBuilderWithThis);
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis2 = new PropertyComponentBuilderWithThis(classComponentBuilder2.getOwnerType().getKType(), "_rawHeaders");
                    AnyType[] anyTypeArr5 = {new AnyType(propertyComponentBuilderWithThis2.getThisType(), null, 2, 0 == true ? 1 : 0)};
                    returnType2 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(List.class));
                    if (returnType2 == null) {
                        returnType2 = new ReturnType(Reflection.getOrCreateKotlinClass(List.class));
                        returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(List.class), returnType2);
                    }
                    SyncFunctionComponent syncFunctionComponent2 = new SyncFunctionComponent("get", anyTypeArr5, returnType2, new Function1<Object[], Object>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$Property$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            List<Pair<String, String>> headers;
                            Intrinsics.checkNotNullParameter(it, "it");
                            NativeResponseInit responseInit = ((NativeResponse) it[0]).getResponseInit();
                            return (responseInit == null || (headers = responseInit.getHeaders()) == null) ? CollectionsKt.emptyList() : headers;
                        }
                    });
                    syncFunctionComponent2.setOwnerType(propertyComponentBuilderWithThis2.getThisType());
                    syncFunctionComponent2.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis2.setGetter(syncFunctionComponent2);
                    classComponentBuilder2.getProperties().put("_rawHeaders", propertyComponentBuilderWithThis2);
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis3 = new PropertyComponentBuilderWithThis(classComponentBuilder2.getOwnerType().getKType(), PermissionsResponse.STATUS_KEY);
                    AnyType[] anyTypeArr6 = {new AnyType(propertyComponentBuilderWithThis3.getThisType(), null, 2, 0 == true ? 1 : 0)};
                    returnType3 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Integer.class));
                    if (returnType3 == null) {
                        returnType3 = new ReturnType(Reflection.getOrCreateKotlinClass(Integer.class));
                        returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Integer.class), returnType3);
                    }
                    SyncFunctionComponent syncFunctionComponent3 = new SyncFunctionComponent("get", anyTypeArr6, returnType3, new Function1<Object[], Object>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$Property$3
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            NativeResponseInit responseInit = ((NativeResponse) it[0]).getResponseInit();
                            return Integer.valueOf(responseInit != null ? responseInit.getStatus() : -1);
                        }
                    });
                    syncFunctionComponent3.setOwnerType(propertyComponentBuilderWithThis3.getThisType());
                    syncFunctionComponent3.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis3.setGetter(syncFunctionComponent3);
                    classComponentBuilder2.getProperties().put(PermissionsResponse.STATUS_KEY, propertyComponentBuilderWithThis3);
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis4 = new PropertyComponentBuilderWithThis(classComponentBuilder2.getOwnerType().getKType(), "statusText");
                    AnyType[] anyTypeArr7 = {new AnyType(propertyComponentBuilderWithThis4.getThisType(), null, 2, 0 == true ? 1 : 0)};
                    returnType4 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(cls));
                    if (returnType4 == null) {
                        returnType4 = new ReturnType(Reflection.getOrCreateKotlinClass(cls));
                        returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(cls), returnType4);
                    }
                    SyncFunctionComponent syncFunctionComponent4 = new SyncFunctionComponent("get", anyTypeArr7, returnType4, new Function1<Object[], Object>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$Property$4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            String statusText;
                            Intrinsics.checkNotNullParameter(it, "it");
                            NativeResponseInit responseInit = ((NativeResponse) it[0]).getResponseInit();
                            return (responseInit == null || (statusText = responseInit.getStatusText()) == null) ? "" : statusText;
                        }
                    });
                    syncFunctionComponent4.setOwnerType(propertyComponentBuilderWithThis4.getThisType());
                    syncFunctionComponent4.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis4.setGetter(syncFunctionComponent4);
                    classComponentBuilder2.getProperties().put("statusText", propertyComponentBuilderWithThis4);
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis5 = new PropertyComponentBuilderWithThis(classComponentBuilder2.getOwnerType().getKType(), "url");
                    AnyType[] anyTypeArr8 = {new AnyType(propertyComponentBuilderWithThis5.getThisType(), null, 2, 0 == true ? 1 : 0)};
                    returnType5 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(cls));
                    if (returnType5 == null) {
                        returnType5 = new ReturnType(Reflection.getOrCreateKotlinClass(cls));
                        returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(cls), returnType5);
                    }
                    SyncFunctionComponent syncFunctionComponent5 = new SyncFunctionComponent("get", anyTypeArr8, returnType5, new Function1<Object[], Object>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$Property$5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            String url;
                            Intrinsics.checkNotNullParameter(it, "it");
                            NativeResponseInit responseInit = ((NativeResponse) it[0]).getResponseInit();
                            return (responseInit == null || (url = responseInit.getUrl()) == null) ? "" : url;
                        }
                    });
                    syncFunctionComponent5.setOwnerType(propertyComponentBuilderWithThis5.getThisType());
                    syncFunctionComponent5.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis5.setGetter(syncFunctionComponent5);
                    classComponentBuilder2.getProperties().put("url", propertyComponentBuilderWithThis5);
                    PropertyComponentBuilderWithThis propertyComponentBuilderWithThis6 = new PropertyComponentBuilderWithThis(classComponentBuilder2.getOwnerType().getKType(), "redirected");
                    AnyType[] anyTypeArr9 = {new AnyType(propertyComponentBuilderWithThis6.getThisType(), null, 2, 0 == true ? 1 : 0)};
                    returnType6 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(r11));
                    if (returnType6 == null) {
                        returnType6 = new ReturnType(Reflection.getOrCreateKotlinClass(r11));
                        returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(r11), returnType6);
                    }
                    SyncFunctionComponent syncFunctionComponent6 = new SyncFunctionComponent("get", anyTypeArr9, returnType6, new Function1<Object[], Object>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$Property$6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            NativeResponseInit responseInit = ((NativeResponse) it[0]).getResponseInit();
                            return Boolean.valueOf(responseInit != null ? responseInit.getRedirected() : false);
                        }
                    });
                    syncFunctionComponent6.setOwnerType(propertyComponentBuilderWithThis6.getThisType());
                    syncFunctionComponent6.setCanTakeOwner(true);
                    propertyComponentBuilderWithThis6.setGetter(syncFunctionComponent6);
                    classComponentBuilder2.getProperties().put("redirected", propertyComponentBuilderWithThis6);
                    converters = classComponentBuilder2.getConverters();
                    anyType2 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeResponse.class), bool));
                    if (anyType2 == null) {
                        anyType2 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeResponse.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$AsyncFunctionWithPromise$1
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(NativeResponse.class);
                            }
                        }), converters);
                    }
                    classComponentBuilder2.getAsyncFunctions().put("arrayBuffer", new AsyncFunctionWithPromiseComponent("arrayBuffer", new AnyType[]{anyType2}, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$AsyncFunctionWithPromise$2
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Object[] objArr, final Promise promise) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            Intrinsics.checkNotNullParameter(promise, "promise");
                            final NativeResponse nativeResponse = (NativeResponse) objArr[0];
                            nativeResponse.waitForStates(CollectionsKt.listOf(ResponseState.BODY_COMPLETED), new Function1() { // from class: expo.modules.fetch.ExpoFetchModule$definition$1$3$10$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((ResponseState) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ResponseState it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    promise.resolve(nativeResponse.getSink().finalize());
                                }
                            });
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                            invoke2(objArr, promise);
                            return Unit.INSTANCE;
                        }
                    }));
                    converters2 = classComponentBuilder2.getConverters();
                    anyType3 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeResponse.class), bool));
                    if (anyType3 == null) {
                        anyType3 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeResponse.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$AsyncFunctionWithPromise$3
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(NativeResponse.class);
                            }
                        }), converters2);
                    }
                    classComponentBuilder2.getAsyncFunctions().put("text", new AsyncFunctionWithPromiseComponent("text", new AnyType[]{anyType3}, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$AsyncFunctionWithPromise$4
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Object[] objArr, final Promise promise) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            Intrinsics.checkNotNullParameter(promise, "promise");
                            final NativeResponse nativeResponse = (NativeResponse) objArr[0];
                            nativeResponse.waitForStates(CollectionsKt.listOf(ResponseState.BODY_COMPLETED), new Function1() { // from class: expo.modules.fetch.ExpoFetchModule$definition$1$3$11$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((ResponseState) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ResponseState it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    promise.resolve(new String(nativeResponse.getSink().finalize(), Charsets.UTF_8));
                                }
                            });
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                            invoke2(objArr, promise);
                            return Unit.INSTANCE;
                        }
                    }));
                    moduleDefinitionBuilder.getClassData().add(classComponentBuilder2.buildClass());
                    orCreateKotlinClass = Reflection.getOrCreateKotlinClass(NativeRequest.class);
                    module = moduleDefinitionBuilder.getModule();
                    if (module != null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    AppContext appContext2 = module.getAppContext();
                    String simpleName2 = JvmClassMappingKt.getJavaClass(orCreateKotlinClass).getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
                    anyType4 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeRequest.class), bool));
                    if (anyType4 == null) {
                        anyType5 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeRequest.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$$inlined$Class$2
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(NativeRequest.class);
                            }
                        }), null);
                    } else {
                        anyType5 = anyType4;
                    }
                    classComponentBuilder = new ClassComponentBuilder(appContext2, simpleName2, orCreateKotlinClass, anyType5, moduleDefinitionBuilder.getConverters());
                    converters3 = classComponentBuilder.getConverters();
                    anyType6 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeResponse.class), bool));
                    if (anyType6 == null) {
                        anyType6 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeResponse.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$Constructor$1
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(NativeResponse.class);
                            }
                        }), converters3);
                    }
                    AnyType[] anyTypeArr10 = {anyType6};
                    returnType7 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Object.class));
                    if (returnType7 == null) {
                        returnType7 = new ReturnType(Reflection.getOrCreateKotlinClass(Object.class));
                        returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Object.class), returnType7);
                    }
                    classComponentBuilder.setConstructor(new SyncFunctionComponent(str, anyTypeArr10, returnType7, new Function1<Object[], Object>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$Constructor$2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object[] objArr) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            return new NativeRequest(this.this$0.getAppContext(), (NativeResponse) objArr[0]);
                        }
                    }));
                    converters4 = classComponentBuilder.getConverters();
                    anyType7 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeRequest.class), bool));
                    if (anyType7 == null) {
                        anyType7 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeRequest.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$AsyncFunctionWithPromise$1
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(NativeRequest.class);
                            }
                        }), converters4);
                    }
                    anyType8 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(URL.class), bool));
                    if (anyType8 == null) {
                        anyType8 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(URL.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$AsyncFunctionWithPromise$2
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(URL.class);
                            }
                        }), converters4);
                    }
                    anyType9 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeRequestInit.class), bool));
                    if (anyType9 == null) {
                        anyType9 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeRequestInit.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$AsyncFunctionWithPromise$3
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.typeOf(NativeRequestInit.class);
                            }
                        }), converters4);
                    }
                    anyType10 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(byte[].class), Boolean.TRUE));
                    if (anyType10 == null) {
                        anyType10 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(byte[].class), true, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$AsyncFunctionWithPromise$4
                            @Override // kotlin.jvm.functions.Function0
                            public final KType invoke() {
                                return Reflection.nullableTypeOf(byte[].class);
                            }
                        }), converters4);
                    }
                    classComponentBuilder.getAsyncFunctions().put("start", new AsyncFunctionWithPromiseComponent("start", new AnyType[]{anyType7, anyType8, anyType9, anyType10}, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$AsyncFunctionWithPromise$5
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Object[] objArr, final Promise promise) {
                            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                            Intrinsics.checkNotNullParameter(promise, "promise");
                            Object obj = objArr[0];
                            Object obj2 = objArr[1];
                            Object obj3 = objArr[2];
                            byte[] bArr = (byte[]) objArr[3];
                            final NativeRequest nativeRequest = (NativeRequest) obj;
                            OkHttpClient client = this.this$0.getClient();
                            nativeRequest.start(client, (URL) obj2, (NativeRequestInit) obj3, bArr);
                            nativeRequest.getResponse().waitForStates(CollectionsKt.listOf((Object[]) new ResponseState[]{ResponseState.RESPONSE_RECEIVED, ResponseState.ERROR_RECEIVED}), new Function1() { // from class: expo.modules.fetch.ExpoFetchModule$definition$1$4$2$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                                    invoke((ResponseState) obj4);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(ResponseState state) {
                                    CodedException fetchUnknownException;
                                    CodedException unexpectedException;
                                    Intrinsics.checkNotNullParameter(state, "state");
                                    if (state == ResponseState.RESPONSE_RECEIVED) {
                                        promise.resolve();
                                        return;
                                    }
                                    if (state == ResponseState.ERROR_RECEIVED) {
                                        Promise promise2 = promise;
                                        Exception error = nativeRequest.getResponse().getError();
                                        if (error != null) {
                                            if (error instanceof CodedException) {
                                                fetchUnknownException = (CodedException) error;
                                            } else {
                                                if (error instanceof expo.modules.core.errors.CodedException) {
                                                    expo.modules.core.errors.CodedException codedException = (expo.modules.core.errors.CodedException) error;
                                                    String code = codedException.getCode();
                                                    Intrinsics.checkNotNullExpressionValue(code, "getCode(...)");
                                                    unexpectedException = new CodedException(code, codedException.getMessage(), codedException.getCause());
                                                } else {
                                                    unexpectedException = new UnexpectedException(error);
                                                }
                                                fetchUnknownException = unexpectedException;
                                            }
                                        } else {
                                            fetchUnknownException = new FetchUnknownException();
                                        }
                                        promise2.reject(fetchUnknownException);
                                    }
                                }
                            });
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                            invoke2(objArr, promise);
                            return Unit.INSTANCE;
                        }
                    }));
                    if (Intrinsics.areEqual(NativeRequest.class, cls2)) {
                        asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent("cancel", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$AsyncFunction$1
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(Object[] objArr, Promise promise) {
                                Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                                Intrinsics.checkNotNullParameter(promise, "promise");
                                ((NativeRequest) promise).cancel();
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                                invoke2(objArr, promise);
                                return Unit.INSTANCE;
                            }
                        });
                    } else {
                        converters5 = classComponentBuilder.getConverters();
                        anyType11 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeRequest.class), bool));
                        if (anyType11 == null) {
                            anyType11 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeRequest.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$AsyncFunction$2
                                @Override // kotlin.jvm.functions.Function0
                                public final KType invoke() {
                                    return Reflection.typeOf(NativeRequest.class);
                                }
                            }), converters5);
                        }
                        anyTypeArr = new AnyType[]{anyType11};
                        function1 = new Function1<Object[], Unit>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$AsyncFunction$3
                            @Override // kotlin.jvm.functions.Function1
                            public final Unit invoke(Object[] objArr) {
                                Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                                ((NativeRequest) objArr[0]).cancel();
                                return Unit.INSTANCE;
                            }
                        };
                        if (Intrinsics.areEqual(Unit.class, cls3)) {
                            untypedAsyncFunctionComponent2 = new IntAsyncFunctionComponent("cancel", anyTypeArr, function1);
                        } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                            untypedAsyncFunctionComponent2 = new BoolAsyncFunctionComponent("cancel", anyTypeArr, function1);
                        } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                            untypedAsyncFunctionComponent2 = new DoubleAsyncFunctionComponent("cancel", anyTypeArr, function1);
                        } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                            untypedAsyncFunctionComponent2 = new FloatAsyncFunctionComponent("cancel", anyTypeArr, function1);
                        } else if (Intrinsics.areEqual(Unit.class, cls)) {
                            untypedAsyncFunctionComponent2 = new StringAsyncFunctionComponent("cancel", anyTypeArr, function1);
                        } else {
                            untypedAsyncFunctionComponent2 = new UntypedAsyncFunctionComponent("cancel", anyTypeArr, function1);
                        }
                        asyncFunctionWithPromiseComponent = untypedAsyncFunctionComponent2;
                    }
                    classComponentBuilder.getAsyncFunctions().put("cancel", asyncFunctionWithPromiseComponent);
                    moduleDefinitionBuilder.getClassData().add(classComponentBuilder.buildClass());
                    ModuleDefinitionData moduleDefinitionDataBuildModule = moduleDefinitionBuilder.buildModule();
                    Trace.endSection();
                    return moduleDefinitionDataBuildModule;
                }
                floatAsyncFunctionComponent = new DoubleAsyncFunctionComponent("cancelStreaming", anyTypeArr3, function2);
            }
            stringAsyncFunctionComponent = floatAsyncFunctionComponent;
            cls = r15;
            classComponentBuilder2.getAsyncFunctions().put("cancelStreaming", stringAsyncFunctionComponent);
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis7 = new PropertyComponentBuilderWithThis(classComponentBuilder2.getOwnerType().getKType(), "bodyUsed");
            AnyType[] anyTypeArr11 = {new AnyType(propertyComponentBuilderWithThis7.getThisType(), null, 2, 0 == true ? 1 : 0)};
            returnType = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(r11));
            if (returnType == null) {
                returnType = new ReturnType(Reflection.getOrCreateKotlinClass(r11));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Boolean.class), returnType);
            }
            SyncFunctionComponent syncFunctionComponent7 = new SyncFunctionComponent("get", anyTypeArr11, returnType, new Function1<Object[], Object>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$Property$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.valueOf(((NativeResponse) it[0]).getBodyUsed());
                }
            });
            syncFunctionComponent7.setOwnerType(propertyComponentBuilderWithThis7.getThisType());
            syncFunctionComponent7.setCanTakeOwner(true);
            propertyComponentBuilderWithThis7.setGetter(syncFunctionComponent7);
            classComponentBuilder2.getProperties().put("bodyUsed", propertyComponentBuilderWithThis7);
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis8 = new PropertyComponentBuilderWithThis(classComponentBuilder2.getOwnerType().getKType(), "_rawHeaders");
            AnyType[] anyTypeArr12 = {new AnyType(propertyComponentBuilderWithThis8.getThisType(), null, 2, 0 == true ? 1 : 0)};
            returnType2 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(List.class));
            if (returnType2 == null) {
                returnType2 = new ReturnType(Reflection.getOrCreateKotlinClass(List.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(List.class), returnType2);
            }
            SyncFunctionComponent syncFunctionComponent8 = new SyncFunctionComponent("get", anyTypeArr12, returnType2, new Function1<Object[], Object>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$Property$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    List<Pair<String, String>> headers;
                    Intrinsics.checkNotNullParameter(it, "it");
                    NativeResponseInit responseInit = ((NativeResponse) it[0]).getResponseInit();
                    return (responseInit == null || (headers = responseInit.getHeaders()) == null) ? CollectionsKt.emptyList() : headers;
                }
            });
            syncFunctionComponent8.setOwnerType(propertyComponentBuilderWithThis8.getThisType());
            syncFunctionComponent8.setCanTakeOwner(true);
            propertyComponentBuilderWithThis8.setGetter(syncFunctionComponent8);
            classComponentBuilder2.getProperties().put("_rawHeaders", propertyComponentBuilderWithThis8);
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis9 = new PropertyComponentBuilderWithThis(classComponentBuilder2.getOwnerType().getKType(), PermissionsResponse.STATUS_KEY);
            AnyType[] anyTypeArr13 = {new AnyType(propertyComponentBuilderWithThis9.getThisType(), null, 2, 0 == true ? 1 : 0)};
            returnType3 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Integer.class));
            if (returnType3 == null) {
                returnType3 = new ReturnType(Reflection.getOrCreateKotlinClass(Integer.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Integer.class), returnType3);
            }
            SyncFunctionComponent syncFunctionComponent9 = new SyncFunctionComponent("get", anyTypeArr13, returnType3, new Function1<Object[], Object>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$Property$3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    NativeResponseInit responseInit = ((NativeResponse) it[0]).getResponseInit();
                    return Integer.valueOf(responseInit != null ? responseInit.getStatus() : -1);
                }
            });
            syncFunctionComponent9.setOwnerType(propertyComponentBuilderWithThis9.getThisType());
            syncFunctionComponent9.setCanTakeOwner(true);
            propertyComponentBuilderWithThis9.setGetter(syncFunctionComponent9);
            classComponentBuilder2.getProperties().put(PermissionsResponse.STATUS_KEY, propertyComponentBuilderWithThis9);
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis10 = new PropertyComponentBuilderWithThis(classComponentBuilder2.getOwnerType().getKType(), "statusText");
            AnyType[] anyTypeArr14 = {new AnyType(propertyComponentBuilderWithThis10.getThisType(), null, 2, 0 == true ? 1 : 0)};
            returnType4 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(cls));
            if (returnType4 == null) {
                returnType4 = new ReturnType(Reflection.getOrCreateKotlinClass(cls));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(cls), returnType4);
            }
            SyncFunctionComponent syncFunctionComponent10 = new SyncFunctionComponent("get", anyTypeArr14, returnType4, new Function1<Object[], Object>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$Property$4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    String statusText;
                    Intrinsics.checkNotNullParameter(it, "it");
                    NativeResponseInit responseInit = ((NativeResponse) it[0]).getResponseInit();
                    return (responseInit == null || (statusText = responseInit.getStatusText()) == null) ? "" : statusText;
                }
            });
            syncFunctionComponent10.setOwnerType(propertyComponentBuilderWithThis10.getThisType());
            syncFunctionComponent10.setCanTakeOwner(true);
            propertyComponentBuilderWithThis10.setGetter(syncFunctionComponent10);
            classComponentBuilder2.getProperties().put("statusText", propertyComponentBuilderWithThis10);
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis11 = new PropertyComponentBuilderWithThis(classComponentBuilder2.getOwnerType().getKType(), "url");
            AnyType[] anyTypeArr15 = {new AnyType(propertyComponentBuilderWithThis11.getThisType(), null, 2, 0 == true ? 1 : 0)};
            returnType5 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(cls));
            if (returnType5 == null) {
                returnType5 = new ReturnType(Reflection.getOrCreateKotlinClass(cls));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(cls), returnType5);
            }
            SyncFunctionComponent syncFunctionComponent11 = new SyncFunctionComponent("get", anyTypeArr15, returnType5, new Function1<Object[], Object>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$Property$5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    String url;
                    Intrinsics.checkNotNullParameter(it, "it");
                    NativeResponseInit responseInit = ((NativeResponse) it[0]).getResponseInit();
                    return (responseInit == null || (url = responseInit.getUrl()) == null) ? "" : url;
                }
            });
            syncFunctionComponent11.setOwnerType(propertyComponentBuilderWithThis11.getThisType());
            syncFunctionComponent11.setCanTakeOwner(true);
            propertyComponentBuilderWithThis11.setGetter(syncFunctionComponent11);
            classComponentBuilder2.getProperties().put("url", propertyComponentBuilderWithThis11);
            PropertyComponentBuilderWithThis propertyComponentBuilderWithThis12 = new PropertyComponentBuilderWithThis(classComponentBuilder2.getOwnerType().getKType(), "redirected");
            AnyType[] anyTypeArr16 = {new AnyType(propertyComponentBuilderWithThis12.getThisType(), null, 2, 0 == true ? 1 : 0)};
            returnType6 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(r11));
            if (returnType6 == null) {
                returnType6 = new ReturnType(Reflection.getOrCreateKotlinClass(r11));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(r11), returnType6);
            }
            SyncFunctionComponent syncFunctionComponent12 = new SyncFunctionComponent("get", anyTypeArr16, returnType6, new Function1<Object[], Object>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$Property$6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    NativeResponseInit responseInit = ((NativeResponse) it[0]).getResponseInit();
                    return Boolean.valueOf(responseInit != null ? responseInit.getRedirected() : false);
                }
            });
            syncFunctionComponent12.setOwnerType(propertyComponentBuilderWithThis12.getThisType());
            syncFunctionComponent12.setCanTakeOwner(true);
            propertyComponentBuilderWithThis12.setGetter(syncFunctionComponent12);
            classComponentBuilder2.getProperties().put("redirected", propertyComponentBuilderWithThis12);
            converters = classComponentBuilder2.getConverters();
            anyType2 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeResponse.class), bool));
            if (anyType2 == null) {
                anyType2 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeResponse.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$AsyncFunctionWithPromise$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeResponse.class);
                    }
                }), converters);
            }
            classComponentBuilder2.getAsyncFunctions().put("arrayBuffer", new AsyncFunctionWithPromiseComponent("arrayBuffer", new AnyType[]{anyType2}, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$AsyncFunctionWithPromise$2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object[] objArr, final Promise promise) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Intrinsics.checkNotNullParameter(promise, "promise");
                    final NativeResponse nativeResponse = (NativeResponse) objArr[0];
                    nativeResponse.waitForStates(CollectionsKt.listOf(ResponseState.BODY_COMPLETED), new Function1() { // from class: expo.modules.fetch.ExpoFetchModule$definition$1$3$10$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((ResponseState) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ResponseState it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            promise.resolve(nativeResponse.getSink().finalize());
                        }
                    });
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                    invoke2(objArr, promise);
                    return Unit.INSTANCE;
                }
            }));
            converters2 = classComponentBuilder2.getConverters();
            anyType3 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeResponse.class), bool));
            if (anyType3 == null) {
                anyType3 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeResponse.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$AsyncFunctionWithPromise$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeResponse.class);
                    }
                }), converters2);
            }
            classComponentBuilder2.getAsyncFunctions().put("text", new AsyncFunctionWithPromiseComponent("text", new AnyType[]{anyType3}, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$17$$inlined$AsyncFunctionWithPromise$4
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object[] objArr, final Promise promise) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Intrinsics.checkNotNullParameter(promise, "promise");
                    final NativeResponse nativeResponse = (NativeResponse) objArr[0];
                    nativeResponse.waitForStates(CollectionsKt.listOf(ResponseState.BODY_COMPLETED), new Function1() { // from class: expo.modules.fetch.ExpoFetchModule$definition$1$3$11$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((ResponseState) obj);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ResponseState it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            promise.resolve(new String(nativeResponse.getSink().finalize(), Charsets.UTF_8));
                        }
                    });
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                    invoke2(objArr, promise);
                    return Unit.INSTANCE;
                }
            }));
            moduleDefinitionBuilder.getClassData().add(classComponentBuilder2.buildClass());
            orCreateKotlinClass = Reflection.getOrCreateKotlinClass(NativeRequest.class);
            module = moduleDefinitionBuilder.getModule();
            if (module != null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            AppContext appContext3 = module.getAppContext();
            String simpleName3 = JvmClassMappingKt.getJavaClass(orCreateKotlinClass).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
            anyType4 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeRequest.class), bool));
            if (anyType4 == null) {
                anyType5 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeRequest.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$$inlined$Class$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeRequest.class);
                    }
                }), null);
            } else {
                anyType5 = anyType4;
            }
            classComponentBuilder = new ClassComponentBuilder(appContext3, simpleName3, orCreateKotlinClass, anyType5, moduleDefinitionBuilder.getConverters());
            converters3 = classComponentBuilder.getConverters();
            anyType6 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeResponse.class), bool));
            if (anyType6 == null) {
                anyType6 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeResponse.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$Constructor$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeResponse.class);
                    }
                }), converters3);
            }
            AnyType[] anyTypeArr17 = {anyType6};
            returnType7 = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Object.class));
            if (returnType7 == null) {
                returnType7 = new ReturnType(Reflection.getOrCreateKotlinClass(Object.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Object.class), returnType7);
            }
            classComponentBuilder.setConstructor(new SyncFunctionComponent(str, anyTypeArr17, returnType7, new Function1<Object[], Object>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$Constructor$2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] objArr) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    return new NativeRequest(this.this$0.getAppContext(), (NativeResponse) objArr[0]);
                }
            }));
            converters4 = classComponentBuilder.getConverters();
            anyType7 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeRequest.class), bool));
            if (anyType7 == null) {
                anyType7 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeRequest.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$AsyncFunctionWithPromise$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeRequest.class);
                    }
                }), converters4);
            }
            anyType8 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(URL.class), bool));
            if (anyType8 == null) {
                anyType8 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(URL.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$AsyncFunctionWithPromise$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(URL.class);
                    }
                }), converters4);
            }
            anyType9 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeRequestInit.class), bool));
            if (anyType9 == null) {
                anyType9 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeRequestInit.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$AsyncFunctionWithPromise$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(NativeRequestInit.class);
                    }
                }), converters4);
            }
            anyType10 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(byte[].class), Boolean.TRUE));
            if (anyType10 == null) {
                anyType10 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(byte[].class), true, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$AsyncFunctionWithPromise$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.nullableTypeOf(byte[].class);
                    }
                }), converters4);
            }
            classComponentBuilder.getAsyncFunctions().put("start", new AsyncFunctionWithPromiseComponent("start", new AnyType[]{anyType7, anyType8, anyType9, anyType10}, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$AsyncFunctionWithPromise$5
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object[] objArr, final Promise promise) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Intrinsics.checkNotNullParameter(promise, "promise");
                    Object obj = objArr[0];
                    Object obj2 = objArr[1];
                    Object obj3 = objArr[2];
                    byte[] bArr = (byte[]) objArr[3];
                    final NativeRequest nativeRequest = (NativeRequest) obj;
                    OkHttpClient client = this.this$0.getClient();
                    nativeRequest.start(client, (URL) obj2, (NativeRequestInit) obj3, bArr);
                    nativeRequest.getResponse().waitForStates(CollectionsKt.listOf((Object[]) new ResponseState[]{ResponseState.RESPONSE_RECEIVED, ResponseState.ERROR_RECEIVED}), new Function1() { // from class: expo.modules.fetch.ExpoFetchModule$definition$1$4$2$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj4) {
                            invoke((ResponseState) obj4);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ResponseState state) {
                            CodedException fetchUnknownException;
                            CodedException unexpectedException;
                            Intrinsics.checkNotNullParameter(state, "state");
                            if (state == ResponseState.RESPONSE_RECEIVED) {
                                promise.resolve();
                                return;
                            }
                            if (state == ResponseState.ERROR_RECEIVED) {
                                Promise promise2 = promise;
                                Exception error = nativeRequest.getResponse().getError();
                                if (error != null) {
                                    if (error instanceof CodedException) {
                                        fetchUnknownException = (CodedException) error;
                                    } else {
                                        if (error instanceof expo.modules.core.errors.CodedException) {
                                            expo.modules.core.errors.CodedException codedException = (expo.modules.core.errors.CodedException) error;
                                            String code = codedException.getCode();
                                            Intrinsics.checkNotNullExpressionValue(code, "getCode(...)");
                                            unexpectedException = new CodedException(code, codedException.getMessage(), codedException.getCause());
                                        } else {
                                            unexpectedException = new UnexpectedException(error);
                                        }
                                        fetchUnknownException = unexpectedException;
                                    }
                                } else {
                                    fetchUnknownException = new FetchUnknownException();
                                }
                                promise2.reject(fetchUnknownException);
                            }
                        }
                    });
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                    invoke2(objArr, promise);
                    return Unit.INSTANCE;
                }
            }));
            if (Intrinsics.areEqual(NativeRequest.class, cls2)) {
                asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent("cancel", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$AsyncFunction$1
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        ((NativeRequest) promise).cancel();
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                converters5 = classComponentBuilder.getConverters();
                anyType11 = anyTypeProvider.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(NativeRequest.class), bool));
                if (anyType11 == null) {
                    anyType11 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(NativeRequest.class), false, new Function0<KType>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$AsyncFunction$2
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(NativeRequest.class);
                        }
                    }), converters5);
                }
                anyTypeArr = new AnyType[]{anyType11};
                function1 = new Function1<Object[], Unit>() { // from class: expo.modules.fetch.ExpoFetchModule$definition$lambda$22$lambda$21$$inlined$AsyncFunction$3
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        ((NativeRequest) objArr[0]).cancel();
                        return Unit.INSTANCE;
                    }
                };
                if (Intrinsics.areEqual(Unit.class, cls3)) {
                    untypedAsyncFunctionComponent2 = new IntAsyncFunctionComponent("cancel", anyTypeArr, function1);
                } else if (Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                    untypedAsyncFunctionComponent2 = new BoolAsyncFunctionComponent("cancel", anyTypeArr, function1);
                } else if (Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                    untypedAsyncFunctionComponent2 = new DoubleAsyncFunctionComponent("cancel", anyTypeArr, function1);
                } else if (Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                    untypedAsyncFunctionComponent2 = new FloatAsyncFunctionComponent("cancel", anyTypeArr, function1);
                } else if (Intrinsics.areEqual(Unit.class, cls)) {
                    untypedAsyncFunctionComponent2 = new StringAsyncFunctionComponent("cancel", anyTypeArr, function1);
                } else {
                    untypedAsyncFunctionComponent2 = new UntypedAsyncFunctionComponent("cancel", anyTypeArr, function1);
                }
                asyncFunctionWithPromiseComponent = untypedAsyncFunctionComponent2;
            }
            classComponentBuilder.getAsyncFunctions().put("cancel", asyncFunctionWithPromiseComponent);
            moduleDefinitionBuilder.getClassData().add(classComponentBuilder.buildClass());
            ModuleDefinitionData moduleDefinitionDataBuildModule2 = moduleDefinitionBuilder.buildModule();
            Trace.endSection();
            return moduleDefinitionDataBuildModule2;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
