package ak;

import com.assaabloy.mobilekeys.api.ble.ReaderScanningParams;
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
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(c = "com.contentsquare.android.internal.features.srm.StaticResourceManager$processResources$1", f = "StaticResourceManager.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nStaticResourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StaticResourceManager.kt\ncom/contentsquare/android/internal/features/srm/StaticResourceManager$processResources$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,133:1\n1549#2:134\n1620#2,3:135\n766#2:138\n857#2,2:139\n*S KotlinDebug\n*F\n+ 1 StaticResourceManager.kt\ncom/contentsquare/android/internal/features/srm/StaticResourceManager$processResources$1\n*L\n65#1:134\n65#1:135,3\n81#1:138\n81#1:139,2\n*E\n"})
public final class c0 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    public int o;
    public final /* synthetic */ m0 p;
    public final /* synthetic */ List<lm> q;
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(m0 m0Var, List<lm> list, int i, Continuation<? super c0> continuation) {
        super(2, continuation);
        this.p = m0Var;
        this.q = list;
        this.r = i;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new c0(this.p, this.q, this.r, continuation);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((kotlinx.coroutines.p0) obj, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:30:0x010a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0121  */
    /* JADX WARN: Code duplicated, block: B:34:0x0127  */
    /* JADX WARN: Code duplicated, block: B:35:0x0130  */
    /* JADX WARN: Code duplicated, block: B:38:0x0148  */
    /* JADX WARN: Code duplicated, block: B:44:0x019c A[LOOP:2: B:42:0x0194->B:44:0x019c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x022e  */
    /* JADX WARN: Code duplicated, block: B:54:0x027a  */
    /* JADX WARN: Code duplicated, block: B:57:0x02df  */
    /* JADX WARN: Code duplicated, block: B:60:0x02ed A[LOOP:4: B:52:0x0274->B:60:0x02ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x025c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0228 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x02c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x02e5 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x019c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:48:0x022e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x027a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x02ed, please report this as an issue */
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objDecodeFromString;
        List list;
        ArrayList arrayList;
        m0 m0Var;
        m0 m0Var2;
        yi yiVar;
        LinkedHashMap linkedHashMap;
        String str;
        zj zjVar;
        bj.d dVarI;
        Throwable exception;
        String stringResponse;
        byte[] bArrP;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.o;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.p.f.f("Try to process " + this.q.size() + " resources.");
            List<lm> list2 = this.q;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(((lm) it.next()).a);
            }
            zj zjVar2 = this.p.a;
            int i2 = this.r;
            zjVar2.getClass();
            Intrinsics.checkNotNullParameter(arrayList2, "keys");
            SrmJson$Payload srmJson$Payload = new SrmJson$Payload(i2, arrayList2);
            Json.Default r0 = Json.Default;
            r0.getSerializersModule();
            String strEncodeToString = r0.encodeToString(SrmJson$Payload.Companion.serializer(), srmJson$Payload);
            bj.d dVarG = bj.a.g(zjVar2.a, ((String) zjVar2.d.getValue()) + "/exist", strEncodeToString, null, 4, null);
            Throwable exception2 = dVarG.getException();
            if (exception2 == null) {
                try {
                    String stringResponse2 = dVarG.getStringResponse();
                    if (stringResponse2 != null) {
                        r0.getSerializersModule();
                        objDecodeFromString = r0.decodeFromString(BuiltinSerializersKt.getNullable(new ArrayListSerializer(StringSerializer.INSTANCE)), stringResponse2);
                    }
                } catch (IllegalArgumentException e) {
                    wd.a(zjVar2.c, "Failed to parse exist JSON response", e);
                } catch (SerializationException e2) {
                    wd.a(zjVar2.c, "Failed to parse exist JSON response", e2);
                }
                list = (List) objDecodeFromString;
                if (list == null) {
                    this.p.f.f("Retry mechanism will wait 10 seconds and try to process resources again");
                    this.o = 1;
                    if (kotlinx.coroutines.z0.b(ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (list.isEmpty()) {
                    this.p.b.c(arrayList2);
                } else {
                    this.p.b.c(arrayList2);
                    List<lm> list3 = this.q;
                    arrayList = new ArrayList();
                    for (Object obj2 : list3) {
                        if (list.contains(((lm) obj2).a)) {
                            arrayList.add(obj2);
                        }
                    }
                    this.p.f.f("Resources to cache: " + arrayList.size() + " elements");
                    m0Var = this.p;
                    int i3 = this.r;
                    am amVar = m0Var.g;
                    amVar.getClass();
                    Intrinsics.checkNotNullParameter(arrayList, "resourcesToSend");
                    for (byte[] bArr : SequencesKt.sequence(new ql(i3, amVar, arrayList, null))) {
                        yi yiVar2 = m0Var.c;
                        yiVar2.getClass();
                        Intrinsics.checkNotNullParameter(bArr, "data");
                        String str2 = yiVar2.e + File.separator + yiVar2.b.a() + '_' + yiVar2.d.incrementAndGet();
                        yiVar2.c.f("Storing srm file to path: " + str2 + ". Size: " + bArr.length);
                        yiVar2.a.o(yiVar2.e);
                        yiVar2.a.s(str2, bArr, false);
                    }
                    m0Var2 = this.p;
                    yiVar = m0Var2.c;
                    List<String> listM = yiVar.a.m(yiVar.e, li.l);
                    yiVar.c.f("Loading srm file from disk: " + listM);
                    linkedHashMap = new LinkedHashMap();
                    for (String str3 : listM) {
                        bArrP = yiVar.a.p(yiVar.e + File.separator + str3);
                        if (!Arrays.equals(bArrP, gj.h.INSTANCE.a())) {
                            Pair pair = TuplesKt.to(str3, bArrP);
                            linkedHashMap.put(pair.getFirst(), pair.getSecond());
                        }
                    }
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        str = (String) entry.getKey();
                        byte[] bArr2 = (byte[]) entry.getValue();
                        zjVar = m0Var2.a;
                        zjVar.getClass();
                        Intrinsics.checkNotNullParameter(bArr2, "data");
                        dVarI = bj.a.i(zjVar.a, ((String) zjVar.d.getValue()) + "/put", bArr2, "1", null, 8, null);
                        exception = dVarI.getException();
                        if (exception != null) {
                            zjVar.c.i(exception, "Failed to send static resources at: " + ((String) zjVar.d.getValue()) + "/put");
                        } else {
                            stringResponse = dVarI.getStringResponse();
                            if (stringResponse == null) {
                                zjVar.c.f("Static resources successfully sent. SRM response: ".concat(stringResponse));
                                m0Var2.f.f("File successfully sent to server: " + str);
                                yi yiVar3 = m0Var2.c;
                                yiVar3.getClass();
                                Intrinsics.checkNotNullParameter(str, "filePath");
                                boolean zB = yiVar3.a.b(yiVar3.e + File.separator + str);
                                yiVar3.c.f("Deleted srm file path: " + str + ". Success: " + zB);
                            }
                        }
                        m0Var2.f.f("Something went wrong, a resources file could not be sent to the server.");
                    }
                }
                return Unit.INSTANCE;
            }
            zjVar2.c.i(exception2, "Failed to request resources existence at: " + ((String) zjVar2.d.getValue()) + "/exist");
            objDecodeFromString = null;
            list = (List) objDecodeFromString;
            if (list == null) {
                this.p.f.f("Retry mechanism will wait 10 seconds and try to process resources again");
                this.o = 1;
                if (kotlinx.coroutines.z0.b(ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (list.isEmpty()) {
                this.p.b.c(arrayList2);
            } else {
                this.p.b.c(arrayList2);
                List<lm> list4 = this.q;
                arrayList = new ArrayList();
                while (r0.hasNext()) {
                    if (list.contains(((lm) obj2).a)) {
                        arrayList.add(obj2);
                    }
                }
                this.p.f.f("Resources to cache: " + arrayList.size() + " elements");
                m0Var = this.p;
                int i4 = this.r;
                am amVar2 = m0Var.g;
                amVar2.getClass();
                Intrinsics.checkNotNullParameter(arrayList, "resourcesToSend");
                while (r0.hasNext()) {
                    yi yiVar4 = m0Var.c;
                    yiVar4.getClass();
                    Intrinsics.checkNotNullParameter(bArr, "data");
                    String str4 = yiVar4.e + File.separator + yiVar4.b.a() + '_' + yiVar4.d.incrementAndGet();
                    yiVar4.c.f("Storing srm file to path: " + str4 + ". Size: " + bArr.length);
                    yiVar4.a.o(yiVar4.e);
                    yiVar4.a.s(str4, bArr, false);
                }
                m0Var2 = this.p;
                yiVar = m0Var2.c;
                List<String> listM2 = yiVar.a.m(yiVar.e, li.l);
                yiVar.c.f("Loading srm file from disk: " + listM2);
                linkedHashMap = new LinkedHashMap();
                while (r0.hasNext()) {
                    bArrP = yiVar.a.p(yiVar.e + File.separator + str3);
                    if (!Arrays.equals(bArrP, gj.h.INSTANCE.a())) {
                        Pair pair2 = TuplesKt.to(str3, bArrP);
                        linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
                    }
                }
                while (r15.hasNext()) {
                    str = (String) entry.getKey();
                    byte[] bArr3 = (byte[]) entry.getValue();
                    zjVar = m0Var2.a;
                    zjVar.getClass();
                    Intrinsics.checkNotNullParameter(bArr3, "data");
                    dVarI = bj.a.i(zjVar.a, ((String) zjVar.d.getValue()) + "/put", bArr3, "1", null, 8, null);
                    exception = dVarI.getException();
                    if (exception != null) {
                        zjVar.c.i(exception, "Failed to send static resources at: " + ((String) zjVar.d.getValue()) + "/put");
                    } else {
                        stringResponse = dVarI.getStringResponse();
                        if (stringResponse == null) {
                            zjVar.c.f("Static resources successfully sent. SRM response: ".concat(stringResponse));
                            m0Var2.f.f("File successfully sent to server: " + str);
                            yi yiVar5 = m0Var2.c;
                            yiVar5.getClass();
                            Intrinsics.checkNotNullParameter(str, "filePath");
                            boolean zB2 = yiVar5.a.b(yiVar5.e + File.separator + str);
                            yiVar5.c.f("Deleted srm file path: " + str + ". Success: " + zB2);
                        }
                    }
                    m0Var2.f.f("Something went wrong, a resources file could not be sent to the server.");
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        m0 m0Var3 = this.p;
        kotlinx.coroutines.i.d(m0Var3.h, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new c0(m0Var3, this.q, this.r, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
