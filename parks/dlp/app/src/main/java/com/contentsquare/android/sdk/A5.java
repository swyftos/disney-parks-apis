package com.contentsquare.android.sdk;

import ch.qos.logback.core.joran.action.Action;
import com.contentsquare.android.api.model.CustomVar;
import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.communication.HeapInterface;
import com.contentsquare.android.core.features.config.Configuration;
import com.contentsquare.android.core.features.config.model.JsonConfig;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.core.utils.BuildInformation;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import com.contentsquare.android.internal.features.bridge.heap.HeapBridge;
import com.contentsquare.android.internal.features.initialize.CsApplicationModule;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@SourceDebugExtension({"SMAP\nSession.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Session.kt\ncom/contentsquare/android/analytics/internal/session/Session\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,348:1\n8676#2,2:349\n9358#2,4:351\n*S KotlinDebug\n*F\n+ 1 Session.kt\ncom/contentsquare/android/analytics/internal/session/Session\n*L\n339#1:349,2\n339#1:351,4\n*E\n"})
public final class A5 implements B5, PreferencesStore.PreferencesStoreListener {

    @NotNull
    public final L5 a;

    @NotNull
    public final C0184j b;

    @NotNull
    public final Configuration c;

    @NotNull
    public final BuildInformation d;

    @NotNull
    public final I1 e;

    @NotNull
    public final PreferencesStore f;

    @NotNull
    public final HeapBridge g;

    @NotNull
    public final Logger h;

    @Nullable
    public C0120c5.a i;
    public int j;
    public int k;
    public boolean l;
    public boolean m;

    public static final class a {
        public static final boolean a(AbstractC0134e.a aVar) {
            return aVar.a == 1;
        }

        public static final boolean b(AbstractC0134e.a aVar) {
            return aVar.a == 4;
        }

        public static boolean c(AbstractC0134e.a aVar) {
            return aVar.a == -2;
        }
    }

    @JvmOverloads
    public A5(@NotNull L5 l5, @NotNull M7 m7, @NotNull C0184j c0184j, @NotNull Configuration configuration, @NotNull BuildInformation buildInformation, @NotNull I1 i1, @NotNull PreferencesStore preferencesStore) {
        Intrinsics.checkNotNullParameter(l5, "sessionRestoreHelper");
        Intrinsics.checkNotNullParameter(m7, "userIdRestoreHelper");
        Intrinsics.checkNotNullParameter(c0184j, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(buildInformation, "buildInformation");
        Intrinsics.checkNotNullParameter(i1, "eventsStatusPrefsHelper");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        HeapBridge heapBridge = HeapBridge.INSTANCE;
        Intrinsics.checkNotNullParameter(l5, "sessionRestoreHelper");
        Intrinsics.checkNotNullParameter(m7, "userIdRestoreHelper");
        Intrinsics.checkNotNullParameter(c0184j, "analyticsPipeline");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(buildInformation, "buildInformation");
        Intrinsics.checkNotNullParameter(i1, "eventsStatusPrefsHelper");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        Intrinsics.checkNotNullParameter(heapBridge, "heapBridge");
        this.a = l5;
        this.b = c0184j;
        this.c = configuration;
        this.d = buildInformation;
        this.e = i1;
        this.f = preferencesStore;
        this.g = heapBridge;
        Logger logger = new Logger("Session");
        this.h = logger;
        this.j = l5.a.getInt(PreferencesKey.SCREEN_NUMBER, 0);
        PreferencesStore preferencesStore2 = l5.a;
        PreferencesKey preferencesKey = PreferencesKey.SESSION_ID;
        if (!preferencesStore2.contains(preferencesKey)) {
            l5.a.putInt(preferencesKey, 1);
        }
        this.k = l5.a.getInt(preferencesKey, 1);
        this.m = true;
        c0184j.h = this;
        preferencesStore.registerOnChangedListener(this);
        logger.i("Starting with user id: " + m7.a() + " session number: " + this.k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.contentsquare.android.sdk.B5
    @NotNull
    public final AbstractC0134e a(@NotNull AbstractC0134e abstractC0134e) {
        Map mapEmptyMap;
        Intrinsics.checkNotNullParameter(abstractC0134e, "actionEvent");
        if (abstractC0134e instanceof C0120c5) {
            this.h.d("Pushing screen view event: [ " + abstractC0134e + " ] through Heap");
            HeapBridge heapBridge = this.g;
            C0120c5 c0120c5 = (C0120c5) abstractC0134e;
            String str = c0120c5.n;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            long j = abstractC0134e.j;
            CustomVar[] customVarArr = c0120c5.o;
            if (customVarArr != null) {
                mapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(customVarArr.length), 16));
                for (CustomVar customVar : customVarArr) {
                    Pair pair = TuplesKt.to(customVar.getName(), customVar.getValue());
                    mapEmptyMap.put(pair.getFirst(), pair.getSecond());
                }
            } else {
                mapEmptyMap = null;
            }
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt.emptyMap();
            }
            heapBridge.onScreenViewEvent(str2, j, mapEmptyMap, c0120c5.p);
        }
        return abstractC0134e;
    }

    @Override // com.contentsquare.android.sdk.B5
    @NotNull
    public final AbstractC0134e.a<?> b(@NotNull AbstractC0134e.a<?> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "actionEventBuilder");
        if (a.b(aVar)) {
            this.h.d("incrementScreenNumber");
            L5 l5 = this.a;
            int i = this.j + 1;
            this.j = i;
            l5.a.putInt(PreferencesKey.SCREEN_NUMBER, i);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:52:0x009b  */
    @Override // com.contentsquare.android.sdk.B5
    @NotNull
    public final AbstractC0134e.a<?> c(@NotNull AbstractC0134e.a<?> aVar) {
        boolean z;
        C0120c5.a aVar2;
        boolean zD;
        CsApplicationModule csApplicationModule;
        Intrinsics.checkNotNullParameter(aVar, "actionEventBuilder");
        if (a.a(aVar) || a.b(aVar)) {
            this.m = false;
        } else if (aVar.a == 2) {
            this.m = true;
        }
        boolean z2 = this.l || aVar.a != 2;
        this.l = true;
        if (z2) {
            HeapBridge heapBridge = HeapBridge.INSTANCE;
            if (heapBridge.isHeapRegistered() && heapBridge.isInForeground() && !a.c(aVar)) {
                C0120c5.a aVar3 = aVar instanceof C0120c5.a ? (C0120c5.a) aVar : null;
                if (aVar3 == null || !aVar3.n) {
                    HeapInterface.HeapMetadata lastSavedHeapMetadata = heapBridge.getLastSavedHeapMetadata();
                    HeapInterface.HeapMetadata heapMetadataExtendOrCreateSession$library_release = heapBridge.extendOrCreateSession$library_release();
                    if (heapMetadataExtendOrCreateSession$library_release == null) {
                        zD = d(aVar);
                    } else {
                        zD = (lastSavedHeapMetadata == null || Intrinsics.areEqual(lastSavedHeapMetadata, heapMetadataExtendOrCreateSession$library_release)) ? false : true;
                        if (zD && !a.b(aVar) && !a.a(aVar) && (csApplicationModule = CsApplicationModule.getInstance()) != null) {
                            E1 eventsBuildersFactory = csApplicationModule.getEventsBuildersFactory();
                            Intrinsics.checkNotNullExpressionValue(eventsBuildersFactory, "it.eventsBuildersFactory");
                            C0296u2.a aVar4 = (C0296u2.a) E1.a(eventsBuildersFactory, -2);
                            aVar4.k = false;
                            this.b.a(aVar4);
                        }
                    }
                } else {
                    zD = d(aVar);
                }
            } else {
                zD = d(aVar);
            }
            if (zD) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            Intrinsics.checkNotNullParameter(aVar, "builder");
            if (C0322x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.UNIFIED_SESSION_DEFINITION) && !a.b(aVar) && !a.a(aVar) && !this.m && (aVar2 = this.i) != null) {
                this.b.a(aVar);
                long j = aVar.i - 1;
                aVar2.i = j;
                this.f.putLong(PreferencesKey.SCREEN_TIMESTAMP, j);
                aVar = aVar2;
            }
            L5 l5 = this.a;
            int i = this.k + 1;
            this.k = i;
            l5.a.putInt(PreferencesKey.SESSION_ID, i);
            this.j = 0;
            this.a.a.putInt(PreferencesKey.SCREEN_NUMBER, 0);
            this.f.putBoolean(PreferencesKey.FORGET_ME, false);
            this.h.i("Starting session number: " + this.k);
        }
        return aVar;
    }

    public final boolean d(AbstractC0134e.a<?> aVar) {
        PreferencesStore preferencesStore = this.e.a;
        PreferencesKey preferencesKey = PreferencesKey.LAST_EVENT_TIMESTAMP;
        long j = preferencesStore.getLong(preferencesKey, 0L);
        this.e.a.putLong(preferencesKey, aVar.i);
        JsonConfig.ProjectConfiguration projectConfig = this.c.getProjectConfig();
        if (j == 0 || projectConfig == null) {
            return false;
        }
        if (!C0322x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.UNIFIED_SESSION_DEFINITION) && !a.a(aVar) && aVar.a != 0 && !a.c(aVar)) {
            return false;
        }
        if (a.c(aVar)) {
            Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type com.contentsquare.android.analytics.internal.model.data.HeapSessionStartEvent.HeapSessionStartEventBuilder");
            return ((C0296u2.a) aVar).k;
        }
        if (aVar.a == 0) {
            PreferencesStore preferencesStore2 = this.f;
            PreferencesKey preferencesKey2 = PreferencesKey.LAST_APP_VERSION_NUMBER;
            long j2 = preferencesStore2.getLong(preferencesKey2, -1L);
            long applicationVersionCode = this.d.getApplicationVersionCode();
            if (j2 != applicationVersionCode) {
                this.f.putLong(preferencesKey2, applicationVersionCode);
            }
            boolean z = j2 != applicationVersionCode;
            PreferencesStore preferencesStore3 = this.f;
            PreferencesKey preferencesKey3 = PreferencesKey.LAST_SDK_VERSION_NUMBER;
            int i = preferencesStore3.getInt(preferencesKey3, -1);
            int sdkBuild = this.d.getSdkBuild();
            if (i != sdkBuild) {
                this.f.putInt(preferencesKey3, sdkBuild);
            }
            boolean z2 = i != sdkBuild;
            if (z || z2) {
                return true;
            }
        }
        return aVar.i - j >= ((long) (this.f.getBoolean(PreferencesKey.DEVELOPER_SESSION_TIMEOUT_TO_0, false) ? 500 : projectConfig.getSessionTimeout()));
    }

    @Override // com.contentsquare.android.core.features.preferences.PreferencesStore.PreferencesStoreListener
    public final void onPreferenceChanged(@NotNull PreferencesKey preferencesKey) {
        Intrinsics.checkNotNullParameter(preferencesKey, Action.KEY_ATTRIBUTE);
        PreferencesKey preferencesKey2 = PreferencesKey.SESSION_ID;
        if (preferencesKey != preferencesKey2 || this.f.contains(preferencesKey2)) {
            return;
        }
        L5 l5 = this.a;
        if (!l5.a.contains(preferencesKey2)) {
            l5.a.putInt(preferencesKey2, 1);
        }
        this.k = l5.a.getInt(preferencesKey2, 1);
        this.j = this.a.a.getInt(PreferencesKey.SCREEN_NUMBER, 0);
        this.h.i("Starting session number: " + this.k);
    }

    @Override // com.contentsquare.android.sdk.B5
    @Nullable
    public final AbstractC0134e.a<?> a(@NotNull AbstractC0134e.a<?> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "actionEventBuilder");
        if (a.c(aVar)) {
            C0120c5.a aVar2 = this.i;
            if (aVar2 == null || aVar2.n) {
                return null;
            }
            this.h.d("incrementScreenNumber");
            L5 l5 = this.a;
            int i = this.j + 1;
            this.j = i;
            l5.a.putInt(PreferencesKey.SCREEN_NUMBER, i);
            aVar2.h = this.k;
            aVar2.c = this.j;
            this.f.putLong(PreferencesKey.SCREEN_TIMESTAMP, aVar.i);
            return aVar2;
        }
        if (a.b(aVar)) {
            this.i = (C0120c5.a) aVar;
        }
        aVar.h = this.k;
        aVar.c = this.j;
        return aVar;
    }
}
