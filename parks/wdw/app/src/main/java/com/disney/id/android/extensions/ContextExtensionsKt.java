package com.disney.id.android.extensions;

import android.content.Context;
import android.content.res.Configuration;
import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007*\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\u0005\u001a\u00020\u0001H\u0000¨\u0006\t"}, d2 = {"fromResource", C4Constants.LogDomain.DEFAULT, "Landroid/content/Context;", "stringResourceId", C4Constants.LogDomain.DEFAULT, "languageCode", "fromResources", C4Constants.LogDomain.DEFAULT, "resourceIds", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nContextExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextExtensions.kt\ncom/disney/id/android/extensions/ContextExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,87:1\n1563#2:88\n1634#2,3:89\n*S KotlinDebug\n*F\n+ 1 ContextExtensions.kt\ncom/disney/id/android/extensions/ContextExtensionsKt\n*L\n70#1:88\n70#1:89,3\n*E\n"})
public final class ContextExtensionsKt {
    @NotNull
    public static final String fromResource(@NotNull Context context, int i, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "languageCode");
        Locale localeForLanguageTag = Locale.forLanguageTag(LocalizationHelper.INSTANCE.mapToCompatibleLanguageTag(str));
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(localeForLanguageTag);
        String string = context.createConfigurationContext(configuration).getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @NotNull
    public static final List<String> fromResources(@NotNull Context context, @NotNull List<Integer> list, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(list, "resourceIds");
        Intrinsics.checkNotNullParameter(str, "languageCode");
        Locale localeForLanguageTag = Locale.forLanguageTag(LocalizationHelper.INSTANCE.mapToCompatibleLanguageTag(str));
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(localeForLanguageTag);
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        List<Integer> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(contextCreateConfigurationContext.getString(((Number) it.next()).intValue()));
        }
        return arrayList;
    }
}
