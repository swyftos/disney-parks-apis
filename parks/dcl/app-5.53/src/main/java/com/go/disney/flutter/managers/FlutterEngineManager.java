package com.go.disney.flutter.managers;

import android.content.Context;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import io.flutter.embedding.engine.FlutterEngine;
import io.flutter.embedding.engine.FlutterEngineCache;
import io.flutter.embedding.engine.FlutterEngineGroup;
import io.flutter.embedding.engine.dart.DartExecutor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FlutterEngineManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u0000 02\u00020\u0001:\u00010B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/go/disney/flutter/managers/FlutterEngineManager;", "", "Lio/flutter/embedding/engine/FlutterEngineGroup;", "engineGroup", "Lio/flutter/embedding/engine/FlutterEngine;", "engine", "Lio/flutter/embedding/engine/FlutterEngineCache;", "engineCache", "<init>", "(Lio/flutter/embedding/engine/FlutterEngineGroup;Lio/flutter/embedding/engine/FlutterEngine;Lio/flutter/embedding/engine/FlutterEngineCache;)V", "Landroid/content/Context;", "context", "", "warmUpDefaultEngine", "(Landroid/content/Context;)Z", "", "engineId", "Lio/flutter/embedding/engine/dart/DartExecutor$DartEntrypoint;", "entryPoint", "initialRoute", "createEngine", "(Landroid/content/Context;Ljava/lang/String;Lio/flutter/embedding/engine/dart/DartExecutor$DartEntrypoint;Ljava/lang/String;)Z", "", "tearDownDefaultEngine", "()V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lio/flutter/embedding/engine/FlutterEngineGroup;", "getEngineGroup", "()Lio/flutter/embedding/engine/FlutterEngineGroup;", "setEngineGroup", "(Lio/flutter/embedding/engine/FlutterEngineGroup;)V", "Lio/flutter/embedding/engine/FlutterEngine;", "getEngine", "()Lio/flutter/embedding/engine/FlutterEngine;", "setEngine", "(Lio/flutter/embedding/engine/FlutterEngine;)V", "Lio/flutter/embedding/engine/FlutterEngineCache;", "getEngineCache", "()Lio/flutter/embedding/engine/FlutterEngineCache;", "setEngineCache", "(Lio/flutter/embedding/engine/FlutterEngineCache;)V", "Companion", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class FlutterEngineManager {
    private FlutterEngine engine;
    private FlutterEngineCache engineCache;
    private FlutterEngineGroup engineGroup;

    public FlutterEngineManager() {
        this(null, null, null, 7, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlutterEngineManager)) {
            return false;
        }
        FlutterEngineManager flutterEngineManager = (FlutterEngineManager) other;
        return Intrinsics.areEqual(this.engineGroup, flutterEngineManager.engineGroup) && Intrinsics.areEqual(this.engine, flutterEngineManager.engine) && Intrinsics.areEqual(this.engineCache, flutterEngineManager.engineCache);
    }

    public int hashCode() {
        FlutterEngineGroup flutterEngineGroup = this.engineGroup;
        int iHashCode = (flutterEngineGroup == null ? 0 : flutterEngineGroup.hashCode()) * 31;
        FlutterEngine flutterEngine = this.engine;
        int iHashCode2 = (iHashCode + (flutterEngine == null ? 0 : flutterEngine.hashCode())) * 31;
        FlutterEngineCache flutterEngineCache = this.engineCache;
        return iHashCode2 + (flutterEngineCache != null ? flutterEngineCache.hashCode() : 0);
    }

    public String toString() {
        return "FlutterEngineManager(engineGroup=" + this.engineGroup + ", engine=" + this.engine + ", engineCache=" + this.engineCache + ")";
    }

    public FlutterEngineManager(FlutterEngineGroup flutterEngineGroup, FlutterEngine flutterEngine, FlutterEngineCache flutterEngineCache) {
        this.engineGroup = flutterEngineGroup;
        this.engine = flutterEngine;
        this.engineCache = flutterEngineCache;
    }

    public /* synthetic */ FlutterEngineManager(FlutterEngineGroup flutterEngineGroup, FlutterEngine flutterEngine, FlutterEngineCache flutterEngineCache, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : flutterEngineGroup, (i & 2) != 0 ? null : flutterEngine, (i & 4) != 0 ? null : flutterEngineCache);
    }

    public final FlutterEngine getEngine() {
        return this.engine;
    }

    public final boolean warmUpDefaultEngine(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.engineGroup != null) {
            if (FlutterEngineCache.getInstance().get("DclEngine") != null) {
                return false;
            }
            FlutterEngineGroup flutterEngineGroup = this.engineGroup;
            this.engine = flutterEngineGroup != null ? flutterEngineGroup.createAndRunDefaultEngine(context) : null;
            FlutterEngineCache.getInstance().put("DclEngine", this.engine);
            return true;
        }
        FlutterEngineGroup flutterEngineGroup2 = new FlutterEngineGroup(context);
        this.engineGroup = flutterEngineGroup2;
        this.engine = flutterEngineGroup2.createAndRunDefaultEngine(context);
        FlutterEngineCache.getInstance().put("DclEngine", this.engine);
        return true;
    }

    public final boolean createEngine(Context context, String engineId, DartExecutor.DartEntrypoint entryPoint, String initialRoute) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(engineId, "engineId");
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        Intrinsics.checkNotNullParameter(initialRoute, "initialRoute");
        FlutterEngineCache flutterEngineCache = FlutterEngineCache.getInstance();
        this.engineCache = flutterEngineCache;
        if (flutterEngineCache != null && flutterEngineCache.contains(engineId)) {
            return true;
        }
        FlutterEngineGroup flutterEngineGroup = this.engineGroup;
        FlutterEngine flutterEngineCreateAndRunEngine = flutterEngineGroup != null ? flutterEngineGroup.createAndRunEngine(context, entryPoint, initialRoute) : null;
        this.engine = flutterEngineCreateAndRunEngine;
        if (flutterEngineCreateAndRunEngine == null) {
            return false;
        }
        FlutterEngineCache.getInstance().put(engineId, this.engine);
        return true;
    }

    public final void tearDownDefaultEngine() {
        FlutterEngine flutterEngine;
        FlutterEngineCache flutterEngineCache = FlutterEngineCache.getInstance();
        this.engineCache = flutterEngineCache;
        if (flutterEngineCache != null && (flutterEngine = flutterEngineCache.get("DclEngine")) != null) {
            flutterEngine.destroy();
        }
        FlutterEngineCache flutterEngineCache2 = this.engineCache;
        if (flutterEngineCache2 != null) {
            flutterEngineCache2.remove("DclEngine");
        }
    }
}
