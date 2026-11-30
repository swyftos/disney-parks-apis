package p004i1;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\t\u001a\u00020\b*\u00020\u00002\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0002¢\u0006\u0004\b\f\u0010\r\" \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f*\n\u0010\u0011\"\u00020\u00052\u00020\u0005¨\u0006\u0012"}, d2 = {"", "minDigits", "maxDigits", "", "isGroupingUsed", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "locale", "", "b", "(IIIZLjava/util/Locale;)Ljava/lang/String;", "Ljava/text/NumberFormat;", "a", "(IIZLjava/util/Locale;)Ljava/text/NumberFormat;", "Ljava/util/WeakHashMap;", "Ljava/util/WeakHashMap;", "cachedFormatters", "CalendarLocale", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCalendarLocale.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarLocale.jvm.kt\nandroidx/compose/material3/CalendarLocale_jvmKt\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,64:1\n381#2,7:65\n*S KotlinDebug\n*F\n+ 1 CalendarLocale.jvm.kt\nandroidx/compose/material3/CalendarLocale_jvmKt\n*L\n56#1:65,7\n*E\n"})
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final WeakHashMap<String, NumberFormat> f12650a = new WeakHashMap<>();

    private static final NumberFormat a(int i6, int i7, boolean z5, Locale locale) {
        String str = i6 + '.' + i7 + '.' + z5 + '.' + locale.toLanguageTag();
        WeakHashMap<String, NumberFormat> weakHashMap = f12650a;
        NumberFormat integerInstance = weakHashMap.get(str);
        if (integerInstance == null) {
            integerInstance = NumberFormat.getIntegerInstance(locale);
            integerInstance.setGroupingUsed(z5);
            integerInstance.setMinimumIntegerDigits(i6);
            integerInstance.setMaximumIntegerDigits(i7);
            weakHashMap.put(str, integerInstance);
        }
        return integerInstance;
    }

    @NotNull
    public static final String b(int i6, int i7, int i8, boolean z5, @Nullable Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        return a(i7, i8, z5, locale).format(Integer.valueOf(i6));
    }

    public static /* synthetic */ String c(int i6, int i7, int i8, boolean z5, Locale locale, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i7 = 1;
        }
        if ((i9 & 2) != 0) {
            i8 = 40;
        }
        if ((i9 & 4) != 0) {
            z5 = false;
        }
        if ((i9 & 8) != 0) {
            locale = null;
        }
        return b(i6, i7, i8, z5, locale);
    }
}
