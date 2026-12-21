package co.ujet.android.service.call;

import co.ujet.android.api.lib.ApiCallback;
import co.ujet.android.api.lib.ApiResponse;
import co.ujet.android.api.lib.HttpRequest;
import co.ujet.android.libs.logger.Logger;
import co.ujet.android.modulemanager.EntryPointFactory;
import co.ujet.android.modulemanager.entrypoints.call.CallTransportFactory;
import co.ujet.android.modulemanager.entrypoints.call.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"co/ujet/android/service/call/CallFactory$getAvailableVoipProvider$1", "Lco/ujet/android/api/lib/ApiCallback;", "", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nCallFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CallFactory.kt\nco/ujet/android/service/call/CallFactory$getAvailableVoipProvider$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,264:1\n1557#2:265\n1628#2,3:266\n37#3,2:269\n1#4:271\n*S KotlinDebug\n*F\n+ 1 CallFactory.kt\nco/ujet/android/service/call/CallFactory$getAvailableVoipProvider$1\n*L\n184#1:265\n184#1:266,3\n184#1:269,2\n*E\n"})
public final class CallFactory$getAvailableVoipProvider$1 implements ApiCallback<String[]> {
    public final /* synthetic */ CallFactory.VoipProviderCallback a;
    public final /* synthetic */ CallFactory b;

    public CallFactory$getAvailableVoipProvider$1(CallFactory.VoipProviderCallback voipProviderCallback, CallFactory callFactory) {
        this.a = voipProviderCallback;
        this.b = callFactory;
    }

    @Override // co.ujet.android.api.lib.ApiCallback
    public final void a(HttpRequest httpRequest, Throwable th) {
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(th, "throwable");
        this.a.c();
    }

    @Override // co.ujet.android.api.lib.ApiCallback
    public final void a(HttpRequest httpRequest, ApiResponse apiResponse) {
        Object next;
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(apiResponse, "response");
        if (apiResponse.a != 200) {
            Logger.f("Couldn't get enabled VoIP providers", new Object[0]);
            this.a.c();
            return;
        }
        String[] strArr = (String[]) apiResponse.c;
        if (strArr == null) {
            Logger.f("Failed to parse VoIP list body", new Object[0]);
            this.a.c();
            return;
        }
        List listProvideEntryPoints = EntryPointFactory.INSTANCE.provideEntryPoints(CallTransportFactory.class);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listProvideEntryPoints, 10));
        Iterator it = listProvideEntryPoints.iterator();
        while (it.hasNext()) {
            arrayList.add(((CallTransportFactory) it.next()).getTransportType());
        }
        String str = (String) CollectionsKt.firstOrNull(ArraysKt.intersect(strArr, ArraysKt.toSet(arrayList.toArray(new String[0]))));
        this.b.f.setPreferredVoipProvider(str);
        Iterator it2 = EntryPointFactory.INSTANCE.provideEntryPoints(CallTransportFactory.class).iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((CallTransportFactory) next).getTransportType(), str));
        CallTransportFactory callTransportFactory = (CallTransportFactory) next;
        if (callTransportFactory == null) {
            Logger.f("No VoIP provider available", new Object[0]);
            this.a.b();
        } else {
            Intrinsics.areEqual(this.b.f.getPreferredVoipProvider(), Constants.VOIP_PROVIDER_NEXMO);
            this.a.a(callTransportFactory);
        }
    }
}
