package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.http.HttpConnection;
import com.contentsquare.android.core.features.http.HttpResponse;
import com.contentsquare.android.core.utils.FileStorageUtil;
import com.contentsquare.android.error.analysis.crash.CrashDataUploader;
import com.contentsquare.android.internal.features.srm.SrmJson$Payload;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.features.srm.StaticResourceManager$processResources$1", f = "StaticResourceManager.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStaticResourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticResourceManager.kt\ncom/contentsquare/android/internal/features/srm/StaticResourceManager$processResources$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,133:1\n1549#2:134\n1620#2,3:135\n766#2:138\n857#2,2:139\n*S KotlinDebug\n*F\n+ 1 StaticResourceManager.kt\ncom/contentsquare/android/internal/features/srm/StaticResourceManager$processResources$1\n*L\n65#1:134\n65#1:135,3\n81#1:138\n81#1:139,2\n*E\n"})
public final class L6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ M6 b;
    public final /* synthetic */ List<G6> c;
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L6(M6 m6, List<G6> list, int i, Continuation<? super L6> continuation) {
        super(2, continuation);
        this.b = m6;
        this.c = list;
        this.d = i;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new L6(this.b, this.c, this.d, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((CoroutineScope) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:26:0x0101 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0118  */
    /* JADX WARN: Code duplicated, block: B:30:0x011e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0127  */
    /* JADX WARN: Code duplicated, block: B:34:0x013f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0193 A[LOOP:2: B:38:0x018b->B:40:0x0193, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x0225  */
    /* JADX WARN: Code duplicated, block: B:50:0x0271  */
    /* JADX WARN: Code duplicated, block: B:53:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:56:0x02e4 A[LOOP:4: B:48:0x026b->B:56:0x02e4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0253 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x021f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x02b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x02dc A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x0193, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x0225, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x0271, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x02e4, please report this as an issue */
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objDecodeFromString;
        List list;
        ArrayList arrayList;
        M6 m6;
        M6 m7;
        C0376z6 c0376z6;
        LinkedHashMap linkedHashMap;
        String str;
        B6 b6;
        HttpResponse httpResponsePerformPostWithProto$default;
        Throwable exception;
        String stringResponse;
        byte[] fileContentAsBytes;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.b.f.d("Try to process " + this.c.size() + " resources.");
            List<G6> list2 = this.c;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((G6) it.next()).a);
            }
            B6 b7 = this.b.a;
            int i2 = this.d;
            b7.getClass();
            Intrinsics.checkNotNullParameter(arrayList2, "keys");
            SrmJson$Payload srmJson$Payload = new SrmJson$Payload(i2, arrayList2);
            Json.Default r4 = Json.Default;
            r4.getSerializersModule();
            String strEncodeToString = r4.encodeToString(SrmJson$Payload.Companion.serializer(), srmJson$Payload);
            HttpResponse httpResponsePerformPostWithJson$default = HttpConnection.performPostWithJson$default(b7.a, ((String) b7.d.getValue()) + "/exist", strEncodeToString, null, 4, null);
            Throwable exception2 = httpResponsePerformPostWithJson$default.getException();
            if (exception2 == null) {
                try {
                    String stringResponse2 = httpResponsePerformPostWithJson$default.getStringResponse();
                    if (stringResponse2 != null) {
                        r4.getSerializersModule();
                        objDecodeFromString = r4.decodeFromString(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), stringResponse2);
                    }
                } catch (SerializationException | IllegalArgumentException e) {
                    Q2.a(b7.c, "Failed to parse exist JSON response", e);
                }
                list = (List) objDecodeFromString;
                if (list == null) {
                    this.b.f.d("Retry mechanism will wait 10 seconds and try to process resources again");
                    this.a = 1;
                    if (DelayKt.delay(10000L, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (list.isEmpty()) {
                    this.b.b.a(arrayList2);
                } else {
                    this.b.b.a(arrayList2);
                    List<G6> list3 = this.c;
                    arrayList = new ArrayList();
                    for (Object obj2 : list3) {
                        if (list.contains(((G6) obj2).a)) {
                            arrayList.add(obj2);
                        }
                    }
                    this.b.f.d("Resources to cache: " + arrayList.size() + " elements");
                    m6 = this.b;
                    int i3 = this.d;
                    F6 f6 = m6.g;
                    f6.getClass();
                    Intrinsics.checkNotNullParameter(arrayList, "resourcesToSend");
                    for (byte[] bArr : SequencesKt.sequence(new E6(i3, f6, arrayList, null))) {
                        C0376z6 c0376z7 = m6.c;
                        c0376z7.getClass();
                        Intrinsics.checkNotNullParameter(bArr, "data");
                        String str2 = c0376z7.e + File.separator + c0376z7.b.currentTimeMillis() + '_' + c0376z7.d.incrementAndGet();
                        c0376z7.c.d("Storing srm file to path: " + str2 + ". Size: " + bArr.length);
                        c0376z7.a.mkdirs(c0376z7.e);
                        c0376z7.a.writeBytesToFile(str2, bArr, false);
                    }
                    m7 = this.b;
                    c0376z6 = m7.c;
                    List<String> listListFiles = c0376z6.a.listFiles(c0376z6.e, C0367y6.a);
                    c0376z6.c.d("Loading srm file from disk: " + listListFiles);
                    linkedHashMap = new LinkedHashMap();
                    for (String str3 : listListFiles) {
                        fileContentAsBytes = c0376z6.a.readFileContentAsBytes(c0376z6.e + File.separator + str3);
                        if (!Arrays.equals(fileContentAsBytes, FileStorageUtil.INSTANCE.getINVALID_FILE())) {
                            Pair pair = TuplesKt.to(str3, fileContentAsBytes);
                            linkedHashMap.put(pair.getFirst(), pair.getSecond());
                        }
                    }
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        str = (String) entry.getKey();
                        byte[] bArr2 = (byte[]) entry.getValue();
                        b6 = m7.a;
                        b6.getClass();
                        Intrinsics.checkNotNullParameter(bArr2, "data");
                        httpResponsePerformPostWithProto$default = HttpConnection.performPostWithProto$default(b6.a, ((String) b6.d.getValue()) + "/put", bArr2, CrashDataUploader.CRASH_EVENT_PROTOBUF_VERSION, null, 8, null);
                        exception = httpResponsePerformPostWithProto$default.getException();
                        if (exception != null) {
                            b6.c.e(exception, "Failed to send static resources at: " + ((String) b6.d.getValue()) + "/put");
                        } else {
                            stringResponse = httpResponsePerformPostWithProto$default.getStringResponse();
                            if (stringResponse == null) {
                                b6.c.d("Static resources successfully sent. SRM response: ".concat(stringResponse));
                                m7.f.d("File successfully sent to server: " + str);
                                C0376z6 c0376z8 = m7.c;
                                c0376z8.getClass();
                                Intrinsics.checkNotNullParameter(str, "filePath");
                                boolean zDeleteFileOrFolder = c0376z8.a.deleteFileOrFolder(c0376z8.e + File.separator + str);
                                c0376z8.c.d("Deleted srm file path: " + str + ". Success: " + zDeleteFileOrFolder);
                            }
                        }
                        m7.f.d("Something went wrong, a resources file could not be sent to the server.");
                    }
                }
                return Unit.INSTANCE;
            }
            b7.c.e(exception2, "Failed to request resources existence at: " + ((String) b7.d.getValue()) + "/exist");
            objDecodeFromString = null;
            list = (List) objDecodeFromString;
            if (list == null) {
                this.b.f.d("Retry mechanism will wait 10 seconds and try to process resources again");
                this.a = 1;
                if (DelayKt.delay(10000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (list.isEmpty()) {
                this.b.b.a(arrayList2);
            } else {
                this.b.b.a(arrayList2);
                List<G6> list4 = this.c;
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (list.contains(((G6) obj2).a)) {
                        arrayList.add(obj2);
                    }
                }
                this.b.f.d("Resources to cache: " + arrayList.size() + " elements");
                m6 = this.b;
                int i4 = this.d;
                F6 f7 = m6.g;
                f7.getClass();
                Intrinsics.checkNotNullParameter(arrayList, "resourcesToSend");
                while (r0.hasNext()) {
                    C0376z6 c0376z9 = m6.c;
                    c0376z9.getClass();
                    Intrinsics.checkNotNullParameter(bArr, "data");
                    String str4 = c0376z9.e + File.separator + c0376z9.b.currentTimeMillis() + '_' + c0376z9.d.incrementAndGet();
                    c0376z9.c.d("Storing srm file to path: " + str4 + ". Size: " + bArr.length);
                    c0376z9.a.mkdirs(c0376z9.e);
                    c0376z9.a.writeBytesToFile(str4, bArr, false);
                }
                m7 = this.b;
                c0376z6 = m7.c;
                List<String> listListFiles2 = c0376z6.a.listFiles(c0376z6.e, C0367y6.a);
                c0376z6.c.d("Loading srm file from disk: " + listListFiles2);
                linkedHashMap = new LinkedHashMap();
                while (r0.hasNext()) {
                    fileContentAsBytes = c0376z6.a.readFileContentAsBytes(c0376z6.e + File.separator + str3);
                    if (!Arrays.equals(fileContentAsBytes, FileStorageUtil.INSTANCE.getINVALID_FILE())) {
                        Pair pair2 = TuplesKt.to(str3, fileContentAsBytes);
                        linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
                    }
                }
                while (r14.hasNext()) {
                    str = (String) entry.getKey();
                    byte[] bArr3 = (byte[]) entry.getValue();
                    b6 = m7.a;
                    b6.getClass();
                    Intrinsics.checkNotNullParameter(bArr3, "data");
                    httpResponsePerformPostWithProto$default = HttpConnection.performPostWithProto$default(b6.a, ((String) b6.d.getValue()) + "/put", bArr3, CrashDataUploader.CRASH_EVENT_PROTOBUF_VERSION, null, 8, null);
                    exception = httpResponsePerformPostWithProto$default.getException();
                    if (exception != null) {
                        b6.c.e(exception, "Failed to send static resources at: " + ((String) b6.d.getValue()) + "/put");
                    } else {
                        stringResponse = httpResponsePerformPostWithProto$default.getStringResponse();
                        if (stringResponse == null) {
                            b6.c.d("Static resources successfully sent. SRM response: ".concat(stringResponse));
                            m7.f.d("File successfully sent to server: " + str);
                            C0376z6 c0376z10 = m7.c;
                            c0376z10.getClass();
                            Intrinsics.checkNotNullParameter(str, "filePath");
                            boolean zDeleteFileOrFolder2 = c0376z10.a.deleteFileOrFolder(c0376z10.e + File.separator + str);
                            c0376z10.c.d("Deleted srm file path: " + str + ". Success: " + zDeleteFileOrFolder2);
                        }
                    }
                    m7.f.d("Something went wrong, a resources file could not be sent to the server.");
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        M6 m8 = this.b;
        BuildersKt.launch$default(m8.h, (CoroutineContext) null, (CoroutineStart) null, new L6(m8, this.c, this.d, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
