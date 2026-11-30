package w60;

import android.content.Context;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.reservations_linking_ui.model.e;
import com.disney.wdpro.service.model.AgeBand;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import s60.h;

/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0019\u0010\u0006\u001a\u00020\u0000*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "c", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/reservations_linking_ui/model/e;", "Landroid/content/Context;", "context", "b", "(Lcom/disney/wdpro/reservations_linking_ui/model/e;Landroid/content/Context;)Ljava/lang/String;", "reservations-linking-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "StringUtil")
@SourceDebugExtension({"SMAP\nExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Extensions.kt\ncom/disney/wdpro/reservations_linking_ui/extension/StringUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,28:1\n1#2:29\n*E\n"})
public final class b {
    @NotNull
    public static final String b(@NotNull e eVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        String strA = eVar.a();
        if (Intrinsics.areEqual(strA, AgeBand.ADULT.getKey())) {
            return m.a(context.getResources().getString(h.common_adult_tag));
        }
        if (Intrinsics.areEqual(strA, AgeBand.CHILD.getKey())) {
            return m.a(context.getResources().getString(h.common_child_tag));
        }
        String strA2 = eVar.a();
        Intrinsics.checkNotNullExpressionValue(strA2, "getAgeGroup(...)");
        return strA2;
    }

    @NotNull
    public static final String c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return CollectionsKt.joinToString$default(StringsKt.split$default(str, new String[]{m60.a.EMPTY_VALUE_NOTIFICATIONS_PREF}, false, 0, 6, (Object) null), m60.a.EMPTY_VALUE_NOTIFICATIONS_PREF, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: w60.a
            public final Object invoke(Object obj) {
                return b.d((String) obj);
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() <= 0) {
            return lowerCase;
        }
        StringBuilder sb = new StringBuilder();
        char cCharAt = lowerCase.charAt(0);
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        sb.append((Object) CharsKt.uppercase(cCharAt, locale2));
        String strSubstring = lowerCase.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }
}
