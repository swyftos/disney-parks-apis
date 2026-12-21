package co.ujet.android.libs.logger;

import android.content.Context;
import android.os.Build;
import co.ujet.android.api.lib.Authenticator;
import co.ujet.android.api.lib.HttpCallback;
import co.ujet.android.api.lib.HttpProcessor;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.api.lib.HttpResponse;
import co.ujet.android.api.request.LogsRequest;
import co.ujet.android.clean.util.AppExecutors;
import co.ujet.android.common.log.LogQueue;
import co.ujet.android.common.log.UjetLogEntity;
import co.ujet.android.common.util.StringUtil;
import co.ujet.android.data.LocalRepository;
import co.ujet.android.data.model.Call;
import co.ujet.android.data.model.Chat;
import co.ujet.android.internal.Configuration;
import co.ujet.android.internal.Injection;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.entrypoints.call.CallTransportFactory;
import co.ujet.android.modulemanager.entrypoints.chat.ChatTransportFactory;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/libs/logger/UjetLogger;", "", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class UjetLogger {
    public final AppExecutors a;
    public final LocalRepository b;
    public final String c;
    public final LogQueue d;
    public String e;
    public String f;
    public String g;
    public String h;
    public boolean i;
    public final int j;
    public int k;
    public final int l;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/libs/logger/UjetLogger$Companion;", "", "", "LOG_MAX_COUNT", "I", "LOG_MAX_RETRY_COUNT", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public UjetLogger(Context context, Configuration configuration, AppExecutors appExecutors, LocalRepository localRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(appExecutors, "appExecutors");
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        this.a = appExecutors;
        this.b = localRepository;
        this.c = configuration.h;
        this.d = new LogQueue();
        this.f = localRepository.getSubdomain();
        Authenticator authenticatorC = Injection.c(context);
        this.i = true;
        this.j = 100;
        this.k = 100;
        this.l = 10;
        authenticatorC.k.readLock().lock();
        try {
            String str = authenticatorC.i;
            authenticatorC.k.readLock().unlock();
            this.g = str;
            authenticatorC.k.readLock().lock();
            try {
                String str2 = authenticatorC.j;
                authenticatorC.k.readLock().unlock();
                this.h = str2;
            } catch (Throwable th) {
                authenticatorC.k.readLock().unlock();
                throw th;
            }
        } catch (Throwable th2) {
            authenticatorC.k.readLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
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
    public final void a(String str, String str2, Throwable th) {
        UjetLogEntity ujetLogEntityA;
        String transportType;
        String transportVersion;
        Intrinsics.checkNotNullParameter(str, "logLevel");
        Intrinsics.checkNotNullParameter(str2, "message");
        UjetLogEntity ujetLogEntityA2 = new UjetLogEntity(str, str2).a("app_version", this.c).a("throwable", StringUtil.a(th)).a("company", this.f).a("end_user_id", this.e);
        if (Intrinsics.areEqual(AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, str) || th != null) {
            ujetLogEntityA2.a("android_sdk", Integer.valueOf(Build.VERSION.SDK_INT));
        }
        Call call = this.b.getCall();
        if (call == null) {
            Chat chat = this.b.getChat();
            if (chat != null) {
                String strValueOf = String.valueOf(chat.getId());
                ChatTransportFactory chatTransportFactory = (ChatTransportFactory) EntryPointFactory.INSTANCE.provideEntryPoint(ChatTransportFactory.class);
                ujetLogEntityA = ujetLogEntityA2.a("chat_id", strValueOf).a("tracker_id", "chat_" + strValueOf);
                transportType = chatTransportFactory.getTransportType();
                transportVersion = chatTransportFactory.getTransportVersion();
            }
            this.d.a(ujetLogEntityA2);
            if (((ArrayList) this.d.b()).size() >= this.k) {
                a();
            }
        }
        String strValueOf2 = String.valueOf(call.getId());
        CallTransportFactory callTransportFactory = (CallTransportFactory) EntryPointFactory.INSTANCE.provideEntryPoint(CallTransportFactory.class);
        ujetLogEntityA = ujetLogEntityA2.a("call_id", strValueOf2).a("tracker_id", "call_" + strValueOf2);
        transportType = callTransportFactory.getTransportType();
        transportVersion = callTransportFactory.getTransportVersion();
        ujetLogEntityA.a(transportType, transportVersion);
        this.d.a(ujetLogEntityA2);
        if (((ArrayList) this.d.b()).size() >= this.k) {
            a();
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [co.ujet.android.libs.logger.UjetLogger$sendLogs$1, java.lang.Object] */
    public final synchronized void a() {
        try {
            final ArrayList arrayList = (ArrayList) this.d.b();
            if (!arrayList.isEmpty() && this.i) {
                String str = this.g;
                String str2 = this.h;
                ?? r3 = new Function2<String, String, Unit>() { // from class: co.ujet.android.libs.logger.UjetLogger$sendLogs$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    public final Object invoke(Object obj, Object obj2) {
                        String str3 = (String) obj;
                        String str4 = (String) obj2;
                        Intrinsics.checkNotNullParameter(str3, "proxyUrl");
                        Intrinsics.checkNotNullParameter(str4, "proxyAuthToken");
                        this.a.a(arrayList, str3, str4, new Function0<Unit>() { // from class: co.ujet.android.libs.logger.UjetLogger$sendLogs$1.1
                            public final Object invoke() {
                                Logger.a("Logs sent successfully!", new Object[0]);
                                return Unit.INSTANCE;
                            }
                        }, new Function0<Unit>() { // from class: co.ujet.android.libs.logger.UjetLogger$sendLogs$1.2
                            public final Object invoke() {
                                Logger.a("ERROR: Failed to send the log to the Logger Proxy", new Object[0]);
                                return Unit.INSTANCE;
                            }
                        });
                        return Unit.INSTANCE;
                    }
                };
                Intrinsics.checkNotNullParameter(this, "<this>");
                Intrinsics.checkNotNullParameter((Object) r3, "block");
                if (((Unit) ((str == null || str2 == null) ? null : r3.invoke(str, str2))) == null) {
                    Logger.a("ERROR: Invalid Logger Proxy details", new Object[0]);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void a(final List list, String str, String str2, final Function0 function0, final Function0 function1) {
        Intrinsics.checkNotNullParameter(list, "logs");
        Intrinsics.checkNotNullParameter(str, "proxyUrl");
        Intrinsics.checkNotNullParameter(str2, "proxyAuthToken");
        Intrinsics.checkNotNullParameter(function0, "onSuccess");
        Intrinsics.checkNotNullParameter(function1, "onFail");
        Pair pair = TuplesKt.to("Authorization", "Bearer " + str2);
        this.d.a();
        this.a.a().execute(new HttpProcessor(new HttpRequest.Builder(str + "/log").a((String) pair.getFirst(), (String) pair.getSecond()).a(new LogsRequest(list).a()).a(), false, new HttpCallback() { // from class: co.ujet.android.libs.logger.UjetLogger$sendLogsToServer$httpProcessor$1
            @Override // co.ujet.android.api.lib.HttpCallback
            public final void a(HttpRequest httpRequest, IOException iOException) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(iOException, "exception");
                LogQueue logQueue = this.d;
                List list2 = list;
                synchronized (logQueue) {
                    Intrinsics.checkNotNullParameter(list2, "logEntities");
                    logQueue.a.addAll(0, list2);
                }
                UjetLogger ujetLogger = this;
                int i = ujetLogger.k;
                int i2 = ujetLogger.l;
                int i3 = ujetLogger.j;
                if (i >= i2 * i3) {
                    ujetLogger.d.a(i3);
                } else {
                    ujetLogger.k = i + i3;
                }
                function1.invoke();
            }

            @Override // co.ujet.android.api.lib.HttpCallback
            public final void a(HttpRequest httpRequest, HttpResponse httpResponse) {
                Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
                Intrinsics.checkNotNullParameter(httpResponse, "response");
                function0.invoke();
            }
        }));
    }
}
