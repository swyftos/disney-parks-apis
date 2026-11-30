package com.disney.wdpro.family_and_friends_ui.flutter;

import android.util.Log;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001J\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\u0006\u0010\f\u001a\u00020\rJ\u001a\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedApiPigeonUtils;", "", "<init>", "()V", "createConnectionError", "Lcom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedPigeonError;", "channelName", "", "wrapResult", "", "result", "wrapError", "exception", "", "deepEquals", "", "a", "b", "family-and-friends-flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProfileEmbedApi.g.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileEmbedApi.g.kt\ncom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedApiPigeonUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,522:1\n1740#2,3:523\n1740#2,3:526\n168#3,3:529\n*S KotlinDebug\n*F\n+ 1 ProfileEmbedApi.g.kt\ncom/disney/wdpro/family_and_friends_ui/flutter/ProfileEmbedApiPigeonUtils\n*L\n57#1:523,3\n61#1:526,3\n64#1:529,3\n*E\n"})
final class ProfileEmbedApiPigeonUtils {

    @NotNull
    public static final ProfileEmbedApiPigeonUtils INSTANCE = new ProfileEmbedApiPigeonUtils();

    private ProfileEmbedApiPigeonUtils() {
    }

    @NotNull
    public final ProfileEmbedPigeonError createConnectionError(@NotNull String channelName) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        return new ProfileEmbedPigeonError("channel-error", "Unable to establish connection on channel: '" + channelName + "'.", "");
    }

    public final boolean deepEquals(@Nullable Object a, @Nullable Object b) {
        if ((a instanceof byte[]) && (b instanceof byte[])) {
            return Arrays.equals((byte[]) a, (byte[]) b);
        }
        if ((a instanceof int[]) && (b instanceof int[])) {
            return Arrays.equals((int[]) a, (int[]) b);
        }
        if ((a instanceof long[]) && (b instanceof long[])) {
            return Arrays.equals((long[]) a, (long[]) b);
        }
        if ((a instanceof double[]) && (b instanceof double[])) {
            return Arrays.equals((double[]) a, (double[]) b);
        }
        if ((a instanceof Object[]) && (b instanceof Object[])) {
            Object[] objArr = (Object[]) a;
            Object[] objArr2 = (Object[]) b;
            if (objArr.length == objArr2.length) {
                Collection indices = ArraysKt.getIndices(objArr);
                if (!(indices instanceof Collection) || !indices.isEmpty()) {
                    IntIterator it = indices.iterator();
                    while (it.hasNext()) {
                        int iNextInt = it.nextInt();
                        if (!INSTANCE.deepEquals(objArr[iNextInt], objArr2[iNextInt])) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        if ((a instanceof List) && (b instanceof List)) {
            List list = (List) a;
            List list2 = (List) b;
            if (list.size() == list2.size()) {
                Collection indices2 = CollectionsKt.getIndices((Collection) a);
                if (!(indices2 instanceof Collection) || !indices2.isEmpty()) {
                    IntIterator it2 = indices2.iterator();
                    while (it2.hasNext()) {
                        int iNextInt2 = it2.nextInt();
                        if (!INSTANCE.deepEquals(list.get(iNextInt2), list2.get(iNextInt2))) {
                        }
                    }
                }
                return true;
            }
            return false;
        }
        if (!(a instanceof Map) || !(b instanceof Map)) {
            return Intrinsics.areEqual(a, b);
        }
        Map map = (Map) a;
        Map map2 = (Map) b;
        if (map.size() == map2.size()) {
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    if (!map2.containsKey(entry.getKey()) || !INSTANCE.deepEquals(entry.getValue(), map2.get(entry.getKey()))) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @NotNull
    public final List<Object> wrapError(@NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (exception instanceof ProfileEmbedPigeonError) {
            ProfileEmbedPigeonError profileEmbedPigeonError = (ProfileEmbedPigeonError) exception;
            return CollectionsKt.listOf(new Object[]{profileEmbedPigeonError.getCode(), profileEmbedPigeonError.getMessage(), profileEmbedPigeonError.getDetails()});
        }
        return CollectionsKt.listOf(new String[]{exception.getClass().getSimpleName(), exception.toString(), "Cause: " + exception.getCause() + ", Stacktrace: " + Log.getStackTraceString(exception)});
    }

    @NotNull
    public final List<Object> wrapResult(@Nullable Object result) {
        return CollectionsKt.listOf(result);
    }
}
