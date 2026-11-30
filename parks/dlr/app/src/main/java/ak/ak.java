package ak;

import android.app.Application;
import com.contentsquare.android.internal.core.telemetry.event.StatisticRecord;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nTelemetryTimeStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryTimeStorage.kt\ncom/contentsquare/android/internal/core/telemetry/storage/TelemetryTimeStorage\n+ 2 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,90:1\n113#2:91\n96#3:92\n215#4,2:93\n*S KotlinDebug\n*F\n+ 1 TelemetryTimeStorage.kt\ncom/contentsquare/android/internal/core/telemetry/storage/TelemetryTimeStorage\n*L\n35#1:91\n52#1:92\n82#1:93,2\n*E\n"})
public final class ak {

    @NotNull
    public final gj.h a;

    @NotNull
    public final cj.c b;

    @NotNull
    public final LinkedHashMap c;

    @NotNull
    public final String d;

    @NotNull
    public final String e;

    public ak(@NotNull gj.h hVar, @NotNull Application application) {
        Intrinsics.checkNotNullParameter(hVar, "fileStorageUtil");
        Intrinsics.checkNotNullParameter(application, "applicationContext");
        this.a = hVar;
        this.b = new cj.c("TelemetryTimeStorage");
        this.c = new LinkedHashMap();
        StringBuilder sb = new StringBuilder();
        sb.append(application.getFilesDir().getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("cs");
        sb.append(str);
        sb.append("telemetry");
        String string = sb.toString();
        this.d = string;
        this.e = string + str + "time";
    }

    public static void d(LinkedHashMap linkedHashMap, Map map) {
        Unit unit;
        for (Map.Entry entry : map.entrySet()) {
            StatisticRecord statisticRecord = (StatisticRecord) linkedHashMap.get(entry.getKey());
            if (statisticRecord != null) {
                Object key = entry.getKey();
                StatisticRecord.a aVar = StatisticRecord.Companion;
                StatisticRecord statisticRecord2 = (StatisticRecord) entry.getValue();
                aVar.getClass();
                linkedHashMap.put(key, StatisticRecord.a.a(statisticRecord2, statisticRecord));
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull Map map, @NotNull ContinuationImpl continuationImpl) {
        oj ojVar;
        if (continuationImpl instanceof oj) {
            ojVar = (oj) continuationImpl;
            int i = ojVar.s;
            if ((i & Integer.MIN_VALUE) != 0) {
                ojVar.s = i - Integer.MIN_VALUE;
            } else {
                ojVar = new oj(this, continuationImpl);
            }
        } else {
            ojVar = new oj(this, continuationImpl);
        }
        Object obj = ojVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = ojVar.s;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (map.isEmpty()) {
                    return Unit.INSTANCE;
                }
                if (this.c.isEmpty()) {
                    ojVar.o = this;
                    ojVar.p = map;
                    ojVar.s = 1;
                    if (b(ojVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = ojVar.p;
                this = ojVar.o;
                ResultKt.throwOnFailure(obj);
            }
            d(this.c, map);
            this.a.o(this.d);
            Json.Default r5 = Json.Default;
            LinkedHashMap linkedHashMap = this.c;
            r5.getSerializersModule();
            this.a.s(this.e, StringsKt.encodeToByteArray(r5.encodeToString(new LinkedHashMapSerializer(StringSerializer.INSTANCE, StatisticRecord.Companion.serializer()), linkedHashMap)), false);
        } catch (Exception e) {
            wd.a(this.b, "Failed to store Telemetry time event to file", e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object b(@NotNull ContinuationImpl continuationImpl) {
        zi ziVar;
        if (continuationImpl instanceof zi) {
            ziVar = (zi) continuationImpl;
            int i = ziVar.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                ziVar.q = i - Integer.MIN_VALUE;
            } else {
                ziVar = new zi(this, continuationImpl);
            }
        } else {
            ziVar = new zi(this, continuationImpl);
        }
        Object obj = ziVar.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = ziVar.q;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                if (!this.c.isEmpty()) {
                    return this.c;
                }
                List<String> listQ = this.a.q(this.e);
                if (!listQ.isEmpty() && StringsKt.trim(listQ.get(0)).toString().length() > 0) {
                    Json.Default r4 = Json.Default;
                    String str = listQ.get(0);
                    r4.getSerializersModule();
                    this.c.putAll((Map) r4.decodeFromString(new LinkedHashMapSerializer(StringSerializer.INSTANCE, StatisticRecord.Companion.serializer()), str));
                    return this.c;
                }
                return MapsKt.emptyMap();
            } catch (Exception e) {
                wd.a(this.b, "Failed to decode JSON from file", e);
                ziVar.q = 1;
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
        return MapsKt.emptyMap();
    }

    @Nullable
    public final Unit c() {
        try {
            this.c.clear();
            this.a.b(this.e);
        } catch (Exception e) {
            wd.a(this.b, "Failed to delete file from path", e);
        }
        return Unit.INSTANCE;
    }
}
