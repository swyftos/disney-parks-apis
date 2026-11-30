package gj;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Base64;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u001a)\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000e\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0012\u001a\u00020\u0011*\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0014\u001a\u00020\u0011*\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0011\u0010\u0017\u001a\u00020\u0011*\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001b\u001a\u00020\u0011*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010 \u001a\u00020\u001f*\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\b \u0010!\u001a\u001b\u0010$\u001a\u00020\u0011*\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u0010¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010(\u001a\u00020\u001f*\u00020\u00112\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00110&¢\u0006\u0004\b(\u0010)\u001a#\u0010,\u001a\b\u0012\u0004\u0012\u00028\u00000&\"\u0004\b\u0000\u0010**\b\u0012\u0004\u0012\u00028\u00000+¢\u0006\u0004\b,\u0010-\u001a\u001b\u00100\u001a\u0004\u0018\u00010\u0011*\u00020.2\u0006\u0010/\u001a\u00020\u0011¢\u0006\u0004\b0\u00101\u001a\u001b\u00103\u001a\u0004\u0018\u000102*\u00020.2\u0006\u0010/\u001a\u00020\u0011¢\u0006\u0004\b3\u00104\u001a\u001b\u00105\u001a\u0004\u0018\u00010.*\u00020.2\u0006\u0010/\u001a\u00020\u0011¢\u0006\u0004\b5\u00106\u001a\u001b\u00107\u001a\u0004\u0018\u00010\u0010*\u00020.2\u0006\u0010/\u001a\u00020\u0011¢\u0006\u0004\b7\u00108¨\u00069"}, d2 = {"Landroid/graphics/Bitmap;", "bmp", ResidentOffersDataFactory.EMPTY_STRING, "posX", "posY", ResidentOffersDataFactory.EMPTY_STRING, "c", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;FF)V", "Landroid/graphics/Bitmap$Config;", "j", "(Landroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap$Config;", "Landroid/app/Application;", "Landroid/content/Intent;", "service", "m", "(Landroid/app/Application;Landroid/content/Intent;)V", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "o", "(I)Ljava/lang/String;", "n", "(Ljava/lang/String;)Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "p", "([B)Ljava/lang/String;", "Landroid/content/Context;", "resourceName", "k", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "baseClassName", ResidentOffersDataFactory.EMPTY_STRING, "h", "(Ljava/lang/Object;Ljava/lang/String;)Z", ResidentOffersDataFactory.EMPTY_STRING, "maxLine", "a", "(Ljava/lang/Throwable;I)Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "blockedVersions", "i", "(Ljava/lang/String;Ljava/util/List;)Z", "T", ResidentOffersDataFactory.EMPTY_STRING, "l", "(Ljava/lang/Iterable;)Ljava/util/List;", "Lorg/json/JSONObject;", "name", "g", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "f", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Long;", "e", "(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONObject;", "d", "(Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/Integer;", "core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Extensions.kt\ncom/contentsquare/android/core/utils/ExtensionsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,231:1\n13586#2,2:232\n1549#3:234\n1620#3,3:235\n*S KotlinDebug\n*F\n+ 1 Extensions.kt\ncom/contentsquare/android/core/utils/ExtensionsKt\n*L\n78#1:232,2\n136#1:234\n136#1:235,3\n*E\n"})
public final class g {
    @NotNull
    public static final String a(Throwable th2, int i) {
        Intrinsics.checkNotNullParameter(th2, "<this>");
        List listTake = CollectionsKt.take(StringsKt.lines(ExceptionsKt.stackTraceToString(th2)), i);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        Iterator it = listTake.iterator();
        while (it.hasNext()) {
            arrayList.add(((String) it.next()) + '\n');
        }
        return StringsKt.replace$default(arrayList.toString(), ",", ResidentOffersDataFactory.EMPTY_STRING, false, 4, (Object) null);
    }

    public static /* synthetic */ String b(Throwable th2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 50;
        }
        return a(th2, i);
    }

    public static final void c(Bitmap bitmap, Bitmap bitmap2, float f, float f2) {
        Intrinsics.checkNotNullParameter(bitmap, "<this>");
        Intrinsics.checkNotNullParameter(bitmap2, "bmp");
        new Canvas(bitmap).drawBitmap(bitmap2, f, f2, (Paint) null);
    }

    @Nullable
    public static final Integer d(JSONObject jSONObject, String str) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(str, "name");
        if (!jSONObject.has(str) || jSONObject.isNull(str)) {
            return null;
        }
        return Integer.valueOf(jSONObject.getInt(str));
    }

    @Nullable
    public static final JSONObject e(JSONObject jSONObject, String str) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(str, "name");
        if (!jSONObject.has(str) || jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.getJSONObject(str);
    }

    @Nullable
    public static final Long f(JSONObject jSONObject, String str) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(str, "name");
        if (!jSONObject.has(str) || jSONObject.isNull(str)) {
            return null;
        }
        return Long.valueOf(jSONObject.getLong(str));
    }

    @Nullable
    public static final String g(JSONObject jSONObject, String str) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(str, "name");
        if (!jSONObject.has(str) || jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.getString(str);
    }

    public static final boolean h(Object obj, String str) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(str, "baseClassName");
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (Intrinsics.areEqual(superclass.getSimpleName(), str)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean i(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(list, "blockedVersions");
        for (String str2 : list) {
            if (Intrinsics.areEqual(str, str2) || y.a(str2, str)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final Bitmap.Config j(Bitmap.Config config) {
        return config == null ? Bitmap.Config.ARGB_8888 : config;
    }

    @SuppressLint({"DiscouragedApi"})
    @NotNull
    public static final String k(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "resourceName");
        try {
            int identifier = context.getResources().getIdentifier(str, "string", context.getPackageName());
            String string = identifier != 0 ? context.getResources().getString(identifier) : ResidentOffersDataFactory.EMPTY_STRING;
            Intrinsics.checkNotNullExpressionValue(string, "{\n        val resourceId…       \"\"\n        }\n    }");
            return string;
        } catch (Resources.NotFoundException e) {
            new cj.c("Extension").f("Resource not found: " + e.getMessage());
            return ResidentOffersDataFactory.EMPTY_STRING;
        }
    }

    @NotNull
    public static final <T> List<T> l(Iterable<? extends T> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        if ((iterable instanceof Collection) && ((Collection) iterable).size() <= 1) {
            return CollectionsKt.toList(iterable);
        }
        List<T> mutableList = CollectionsKt.toMutableList(iterable);
        CollectionsKt.reverse(mutableList);
        return mutableList;
    }

    public static final void m(Application application, Intent intent) {
        Intrinsics.checkNotNullParameter(application, "<this>");
        Intrinsics.checkNotNullParameter(intent, "service");
        try {
            application.startService(intent);
        } catch (IllegalStateException unused) {
            String str = null;
            new cj.c(str, 1, str).j("Cannot open cs-in-app, please retry.");
        }
    }

    @NotNull
    public static final String n(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        String strEncodeToString = Base64.encodeToString(bytes, 0);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(this.toByteArray(), Base64.DEFAULT)");
        return strEncodeToString;
    }

    @NotNull
    public static final String o(int i) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.ROOT, "#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        return str;
    }

    @NotNull
    public static final String p(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append("0123456789ABCDEF".charAt((b >> 4) & 15));
            sb.append("0123456789ABCDEF".charAt(b & 15));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "hash.toString()");
        return string;
    }
}
