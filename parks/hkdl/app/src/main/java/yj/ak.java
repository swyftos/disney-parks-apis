package yj;

import android.app.Application;
import androidx.recyclerview.widget.LinearLayoutManager;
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

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@SourceDebugExtension({"SMAP\nTelemetryTimeStorage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelemetryTimeStorage.kt\ncom/contentsquare/android/internal/core/telemetry/storage/TelemetryTimeStorage\n+ 2 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,90:1\n113#2:91\n96#3:92\n215#4,2:93\n*S KotlinDebug\n*F\n+ 1 TelemetryTimeStorage.kt\ncom/contentsquare/android/internal/core/telemetry/storage/TelemetryTimeStorage\n*L\n35#1:91\n52#1:92\n82#1:93,2\n*E\n"})
public final class ak {
    public final ej.h a;
    public final aj.c b;
    public final LinkedHashMap c;
    public final String d;
    public final String e;

    public ak(ej.h hVar, Application application) {
        Intrinsics.checkNotNullParameter(hVar, "fileStorageUtil");
        Intrinsics.checkNotNullParameter(application, "applicationContext");
        this.a = hVar;
        this.b = new aj.c("TelemetryTimeStorage");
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
    public final Object a(Map map, ContinuationImpl continuationImpl) {
        oj ojVar;
        if (continuationImpl instanceof oj) {
            ojVar = (oj) continuationImpl;
            int i = ojVar.n;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                ojVar.n = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                ojVar = new oj(this, continuationImpl);
            }
        } else {
            ojVar = new oj(this, continuationImpl);
        }
        Object obj = ojVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = ojVar.n;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (map.isEmpty()) {
                    return Unit.INSTANCE;
                }
                if (this.c.isEmpty()) {
                    ojVar.j = this;
                    ojVar.k = map;
                    ojVar.n = 1;
                    if (b(ojVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                map = ojVar.k;
                this = ojVar.j;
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
    public final Object b(ContinuationImpl continuationImpl) {
        zi ziVar;
        if (continuationImpl instanceof zi) {
            ziVar = (zi) continuationImpl;
            int i = ziVar.l;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                ziVar.l = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                ziVar = new zi(this, continuationImpl);
            }
        } else {
            ziVar = new zi(this, continuationImpl);
        }
        Object obj = ziVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = ziVar.l;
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
                ziVar.l = 1;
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
