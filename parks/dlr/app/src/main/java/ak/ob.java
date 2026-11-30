package ak;

import android.app.Application;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nTelemetryEventStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryEventStorage.kt\ncom/contentsquare/android/internal/core/telemetry/storage/TelemetryEventStorage\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 4 Json.kt\nkotlinx/serialization/json/Json\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1855#2,2:99\n2634#2:103\n113#3:101\n96#4:102\n1#5:104\n*S KotlinDebug\n*F\n+ 1 TelemetryEventStorage.kt\ncom/contentsquare/android/internal/core/telemetry/storage/TelemetryEventStorage\n*L\n49#1:99,2\n74#1:103\n57#1:101\n74#1:102\n74#1:104\n*E\n"})
public final class ob {

    @NotNull
    public final gj.h a;

    @NotNull
    public final String b;

    @NotNull
    public final cj.c c;

    @NotNull
    public final String d;

    @NotNull
    public final LinkedHashMap e;

    public ob(@NotNull gj.h hVar, @NotNull Application application, @NotNull String str) {
        Intrinsics.checkNotNullParameter(hVar, "fileStorageUtil");
        Intrinsics.checkNotNullParameter(application, "context");
        Intrinsics.checkNotNullParameter(str, "fileName");
        this.a = hVar;
        this.b = str;
        this.c = new cj.c("TelemetryEventStorage");
        StringBuilder sb = new StringBuilder();
        sb.append(application.getFilesDir().getAbsolutePath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("cs");
        sb.append(str2);
        sb.append("telemetry");
        this.d = sb.toString();
        this.e = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull List list, @NotNull ContinuationImpl continuationImpl) {
        bb bbVar;
        Unit unit;
        if (continuationImpl instanceof bb) {
            bbVar = (bb) continuationImpl;
            int i = bbVar.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                bbVar.s = i - Integer.MIN_VALUE;
            } else {
                bbVar = new bb(this, continuationImpl);
            }
        } else {
            bbVar = new bb(this, continuationImpl);
        }
        Object obj = bbVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bbVar.s;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (list.isEmpty()) {
                    return Unit.INSTANCE;
                }
                if (this.e.isEmpty()) {
                    bbVar.o = this;
                    bbVar.p = list;
                    bbVar.s = 1;
                    if (b(bbVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = bbVar.p;
                this = bbVar.o;
                ResultKt.throwOnFailure(obj);
            }
            for (com.contentsquare.android.internal.core.telemetry.event.a aVar : list) {
                com.contentsquare.android.internal.core.telemetry.event.a aVar2 = (com.contentsquare.android.internal.core.telemetry.event.a) this.e.get(aVar.getKey());
                if (aVar2 != null) {
                    this.e.put(aVar.getKey(), aVar2.b(aVar));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    this.e.put(aVar.getKey(), aVar);
                }
            }
            this.a.o(this.d);
            Json.Default r5 = Json.Default;
            List list2 = CollectionsKt.toList(this.e.values());
            r5.getSerializersModule();
            String strEncodeToString = r5.encodeToString(new ArrayListSerializer(com.contentsquare.android.internal.core.telemetry.event.a.Companion.serializer()), list2);
            gj.h hVar = this.a;
            String str = this.d + File.separator + this.b;
            byte[] bytes = strEncodeToString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            hVar.s(str, bytes, false);
        } catch (Exception e) {
            wd.a(this.c, "Failed to store Telemetry event to file", e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object b(@NotNull ContinuationImpl continuationImpl) {
        pa paVar;
        if (continuationImpl instanceof pa) {
            paVar = (pa) continuationImpl;
            int i = paVar.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                paVar.q = i - Integer.MIN_VALUE;
            } else {
                paVar = new pa(this, continuationImpl);
            }
        } else {
            paVar = new pa(this, continuationImpl);
        }
        Object obj = paVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = paVar.q;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                if (!this.e.isEmpty()) {
                    return CollectionsKt.toList(this.e.values());
                }
                List<String> listQ = this.a.q(this.d + File.separator + this.b);
                if (listQ.isEmpty()) {
                    return CollectionsKt.emptyList();
                }
                String string = StringsKt.trim(listQ.get(0)).toString();
                if (string.length() <= 0) {
                    return CollectionsKt.emptyList();
                }
                Json.Default r2 = Json.Default;
                r2.getSerializersModule();
                Iterable<com.contentsquare.android.internal.core.telemetry.event.a> iterable = (Iterable) r2.decodeFromString(new ArrayListSerializer(com.contentsquare.android.internal.core.telemetry.event.a.Companion.serializer()), string);
                for (com.contentsquare.android.internal.core.telemetry.event.a aVar : iterable) {
                    this.e.put(aVar.getKey(), aVar);
                }
                return (List) iterable;
            } catch (Exception e) {
                wd.a(this.c, "Failed to decode JSON from file", e);
                paVar.q = 1;
                if (c() == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return CollectionsKt.emptyList();
    }

    @Nullable
    public final Unit c() {
        try {
            this.e.clear();
            this.a.b(this.d + File.separator + this.b);
        } catch (Exception e) {
            wd.a(this.c, "Failed to delete file from path", e);
        }
        return Unit.INSTANCE;
    }
}
