package com.contentsquare.android.internal.features.srm;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.FileStorageUtil;
import com.contentsquare.android.core.utils.SystemInstantiable;
import com.contentsquare.android.sdk.D6;
import com.contentsquare.android.sdk.Q2;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.ThreadPoolDispatcherKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@SourceDebugExtension({"SMAP\nSrmKeysCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SrmKeysCache.kt\ncom/contentsquare/android/internal/features/srm/SrmKeysCache\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n+ 4 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n*L\n1#1,153:1\n766#2:154\n857#2,2:155\n1549#2:159\n1620#2,3:160\n1549#2:163\n1620#2,3:164\n96#3:157\n113#4:158\n*S KotlinDebug\n*F\n+ 1 SrmKeysCache.kt\ncom/contentsquare/android/internal/features/srm/SrmKeysCache\n*L\n65#1:154\n65#1:155,2\n108#1:159\n108#1:160,3\n118#1:163\n118#1:164,3\n77#1:157\n101#1:158\n*E\n"})
public final class SrmKeysCache {

    @NotNull
    public final FileStorageUtil a;

    @NotNull
    public final SystemInstantiable b;
    public final int c;

    @NotNull
    public final LinkedHashSet d;

    @NotNull
    public final String e;

    @NotNull
    public final String f;
    public int g;

    @NotNull
    public final CoroutineScope h;

    @NotNull
    public final Logger i;

    @JvmOverloads
    public SrmKeysCache(@NotNull FileStorageUtil fileStorageUtil, @NotNull String str) {
        Intrinsics.checkNotNullParameter(fileStorageUtil, "fileStorageUtil");
        Intrinsics.checkNotNullParameter(str, "filesLocation");
        SystemInstantiable systemInstantiable = new SystemInstantiable();
        Intrinsics.checkNotNullParameter(fileStorageUtil, "fileStorageUtil");
        Intrinsics.checkNotNullParameter(str, "filesLocation");
        Intrinsics.checkNotNullParameter(systemInstantiable, "systemInstantiable");
        this.a = fileStorageUtil;
        this.b = systemInstantiable;
        this.c = 10;
        this.d = new LinkedHashSet();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("cs");
        sb.append(str2);
        sb.append("srm");
        String string = sb.toString();
        this.e = string;
        this.f = string + str2 + "SrmCachedKeys.json";
        this.h = CoroutineScopeKt.CoroutineScope(ThreadPoolDispatcherKt.newSingleThreadContext("SrmKeysCache-BackgroundThread"));
        this.i = new Logger("SrmKeysCache");
    }

    public static final void a(SrmKeysCache srmKeysCache) {
        List list;
        Logger logger;
        String str;
        synchronized (srmKeysCache) {
            String str2 = new String(srmKeysCache.a.readFileContentAsBytes(srmKeysCache.f), Charsets.UTF_8);
            list = null;
            if (str2.length() != 0) {
                try {
                    Json.Default r1 = Json.Default;
                    r1.getSerializersModule();
                    list = (List) r1.decodeFromString(new ArrayListSerializer(Key.Companion.serializer()), str2);
                } catch (IllegalArgumentException e) {
                    e = e;
                    logger = srmKeysCache.i;
                    str = "Failed to parse keys from storage";
                    Q2.a(logger, str, e);
                    srmKeysCache.a();
                } catch (SerializationException e2) {
                    e = e2;
                    logger = srmKeysCache.i;
                    str = "Failed to parse keys from storage";
                    Q2.a(logger, str, e);
                    srmKeysCache.a();
                }
            }
        }
        if (list != null) {
            long jCurrentTimeMillis = srmKeysCache.b.currentTimeMillis() - 2592000000L;
            LinkedHashSet linkedHashSet = srmKeysCache.d;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Key) obj).b > jCurrentTimeMillis) {
                    arrayList.add(obj);
                }
            }
            CollectionsKt.addAll(linkedHashSet, arrayList);
            srmKeysCache.i.d("Loaded " + srmKeysCache.d.size() + " keys from disk.");
        }
    }

    @Serializable
    public static final class Key {

        @NotNull
        public static final a Companion = new a();

        @NotNull
        public final String a;
        public final long b;

        public static final class a {
            @NotNull
            public final KSerializer<Key> serializer() {
                return SrmKeysCache$Key$$serializer.INSTANCE;
            }
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
        public Key(int i, String str, long j) {
            if (3 != (i & 3)) {
                SrmKeysCache$Key$$serializer.INSTANCE.getClass();
                PluginExceptionsKt.throwMissingFieldException(i, 3, SrmKeysCache$Key$$serializer.a);
            }
            this.a = str;
            this.b = j;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!Intrinsics.areEqual(Key.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.contentsquare.android.internal.features.srm.SrmKeysCache.Key");
            return Intrinsics.areEqual(this.a, ((Key) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Key(key=" + this.a + ", additionTime=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
        }

        public Key(@NotNull String str, long j) {
            Intrinsics.checkNotNullParameter(str, Action.KEY_ATTRIBUTE);
            this.a = str;
            this.b = j;
        }
    }

    public final synchronized void a() {
        Logger logger;
        String str;
        try {
            if (this.a.deleteFileOrFolder(this.f)) {
                logger = this.i;
                str = this.f + " deleted from disk successfully";
            } else {
                logger = this.i;
                str = this.f + " deletion failed";
            }
            logger.d(str);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(@NotNull ArrayList arrayList) {
        try {
            Intrinsics.checkNotNullParameter(arrayList, "keysToAdd");
            int size = this.d.size();
            LinkedHashSet linkedHashSet = this.d;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(new Key((String) it.next(), this.b.currentTimeMillis()));
            }
            CollectionsKt.addAll(linkedHashSet, arrayList2);
            this.i.d("Added " + arrayList.size() + " new keys.");
            int size2 = (this.d.size() - size) + this.g;
            this.g = size2;
            if (size2 >= this.c) {
                this.g = 0;
                BuildersKt.launch$default(this.h, (CoroutineContext) null, (CoroutineStart) null, new D6(this, null), 3, (Object) null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
